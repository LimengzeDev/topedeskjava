package io.netty.channel;

import io.netty.util.Recycler;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.PromiseCombiner;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.Objects;

public final class PendingWriteQueue {
   static final boolean $assertionsDisabled = false;
   private static final int PENDING_WRITE_OVERHEAD = SystemPropertyUtil.getInt("io.netty.transport.pendingWriteSizeOverhead", 64);
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(PendingWriteQueue.class);
   private long bytes;
   private final ChannelHandlerContext ctx;
   private PendingWrite head;
   private int size;
   private PendingWrite tail;
   private final PendingBytesTracker tracker;

   public PendingWriteQueue(ChannelHandlerContext var1) {
      this.tracker = PendingBytesTracker.newTracker(var1.channel());
      this.ctx = var1;
   }

   private void assertEmpty() {
   }

   private void recycle(PendingWrite var1, boolean var2) {
      PendingWrite var5 = var1.next;
      long var3 = var1.size;
      if (var2) {
         if (var5 == null) {
            this.tail = null;
            this.head = null;
            this.size = 0;
            this.bytes = 0L;
         } else {
            this.head = var5;
            --this.size;
            this.bytes -= var3;
         }
      }

      var1.recycle();
      this.tracker.decrementPendingOutboundBytes(var3);
   }

   private static void safeFail(ChannelPromise var0, Throwable var1) {
      if (!(var0 instanceof VoidChannelPromise) && !var0.tryFailure(var1)) {
         logger.warn("Failed to mark a promise as failure because it's done already: {}", var0, var1);
      }

   }

   private int size(Object var1) {
      int var3 = this.tracker.size(var1);
      int var2 = var3;
      if (var3 < 0) {
         var2 = 0;
      }

      return var2 + PENDING_WRITE_OVERHEAD;
   }

   public void add(Object var1, ChannelPromise var2) {
      Objects.requireNonNull(var1, "msg");
      Objects.requireNonNull(var2, "promise");
      int var3 = this.size(var1);
      PendingWrite var5 = PendingWriteQueue.PendingWrite.newInstance(var1, var3, var2);
      PendingWrite var4 = this.tail;
      if (var4 == null) {
         this.head = var5;
         this.tail = var5;
      } else {
         var4.next = var5;
         this.tail = var5;
      }

      ++this.size;
      this.bytes += (long)var3;
      this.tracker.incrementPendingOutboundBytes(var5.size);
   }

   public long bytes() {
      return this.bytes;
   }

   public Object current() {
      PendingWrite var1 = this.head;
      return var1 == null ? null : var1.msg;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.head == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public ChannelPromise remove() {
      PendingWrite var2 = this.head;
      if (var2 == null) {
         return null;
      } else {
         ChannelPromise var1 = var2.promise;
         ReferenceCountUtil.safeRelease(var2.msg);
         this.recycle(var2, true);
         return var1;
      }
   }

   public void removeAndFail(Throwable var1) {
      Objects.requireNonNull(var1, "cause");
      PendingWrite var2 = this.head;
      if (var2 != null) {
         ReferenceCountUtil.safeRelease(var2.msg);
         safeFail(var2.promise, var1);
         this.recycle(var2, true);
      }
   }

   public void removeAndFailAll(Throwable var1) {
      Objects.requireNonNull(var1, "cause");

      while(true) {
         PendingWrite var2 = this.head;
         if (var2 == null) {
            this.assertEmpty();
            return;
         }

         this.tail = null;
         this.head = null;
         this.size = 0;

         PendingWrite var3;
         for(this.bytes = 0L; var2 != null; var2 = var3) {
            var3 = var2.next;
            ReferenceCountUtil.safeRelease(var2.msg);
            ChannelPromise var4 = var2.promise;
            this.recycle(var2, false);
            safeFail(var4, var1);
         }
      }
   }

   public ChannelFuture removeAndWrite() {
      PendingWrite var1 = this.head;
      if (var1 == null) {
         return null;
      } else {
         Object var2 = var1.msg;
         ChannelPromise var3 = var1.promise;
         this.recycle(var1, true);
         return this.ctx.write(var2, var3);
      }
   }

   public ChannelFuture removeAndWriteAll() {
      if (this.isEmpty()) {
         return null;
      } else {
         ChannelPromise var3 = this.ctx.newPromise();
         PromiseCombiner var4 = new PromiseCombiner();

         label309: {
            Throwable var10000;
            label308:
            while(true) {
               PendingWrite var1;
               boolean var10001;
               try {
                  var1 = this.head;
               } catch (Throwable var36) {
                  var10000 = var36;
                  var10001 = false;
                  break;
               }

               if (var1 != null) {
                  try {
                     this.tail = null;
                     this.head = null;
                     this.size = 0;
                     this.bytes = 0L;
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break;
                  }

                  PendingWrite var2;
                  for(; var1 != null; var1 = var2) {
                     Object var5;
                     ChannelPromise var6;
                     try {
                        var2 = var1.next;
                        var5 = var1.msg;
                        var6 = var1.promise;
                        this.recycle(var1, false);
                        if (!(var6 instanceof VoidChannelPromise)) {
                           var4.add((Promise)var6);
                        }
                     } catch (Throwable var33) {
                        var10000 = var33;
                        var10001 = false;
                        break label308;
                     }

                     try {
                        this.ctx.write(var5, var6);
                     } catch (Throwable var32) {
                        var10000 = var32;
                        var10001 = false;
                        break label308;
                     }
                  }
               } else {
                  try {
                     var4.finish(var3);
                     break label309;
                  } catch (Throwable var35) {
                     var10000 = var35;
                     var10001 = false;
                     break;
                  }
               }
            }

            Throwable var37 = var10000;
            var3.setFailure(var37);
         }

         this.assertEmpty();
         return var3;
      }
   }

   public int size() {
      return this.size;
   }

   static final class PendingWrite {
      private static final Recycler<PendingWrite> RECYCLER = new Recycler<PendingWrite>() {
         protected PendingWrite newObject(Recycler.Handle<PendingWrite> var1) {
            return new PendingWrite(var1);
         }
      };
      private final Recycler.Handle<PendingWrite> handle;
      private Object msg;
      private PendingWrite next;
      private ChannelPromise promise;
      private long size;

      private PendingWrite(Recycler.Handle<PendingWrite> var1) {
         this.handle = var1;
      }

      // $FF: synthetic method
      PendingWrite(Recycler.Handle var1, Object var2) {
         this(var1);
      }

      static PendingWrite newInstance(Object var0, int var1, ChannelPromise var2) {
         PendingWrite var3 = (PendingWrite)RECYCLER.get();
         var3.size = (long)var1;
         var3.msg = var0;
         var3.promise = var2;
         return var3;
      }

      private void recycle() {
         this.size = 0L;
         this.next = null;
         this.msg = null;
         this.promise = null;
         this.handle.recycle(this);
      }
   }
}
