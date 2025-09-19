package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.util.Recycler;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.PromiseNotificationUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

public final class ChannelOutboundBuffer {
   static final boolean $assertionsDisabled = false;
   static final int CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD;
   private static final FastThreadLocal<ByteBuffer[]> NIO_BUFFERS;
   private static final AtomicLongFieldUpdater<ChannelOutboundBuffer> TOTAL_PENDING_SIZE_UPDATER;
   private static final AtomicIntegerFieldUpdater<ChannelOutboundBuffer> UNWRITABLE_UPDATER;
   private static final InternalLogger logger;
   private final Channel channel;
   private volatile Runnable fireChannelWritabilityChangedTask;
   private int flushed;
   private Entry flushedEntry;
   private boolean inFail;
   private int nioBufferCount;
   private long nioBufferSize;
   private Entry tailEntry;
   private volatile long totalPendingSize;
   private Entry unflushedEntry;
   private volatile int unwritable;

   static {
      Class var0 = ChannelOutboundBuffer.class;
      CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD = SystemPropertyUtil.getInt("io.netty.transport.outboundBufferEntrySizeOverhead", 96);
      logger = InternalLoggerFactory.getInstance(var0);
      NIO_BUFFERS = new FastThreadLocal<ByteBuffer[]>() {
         protected ByteBuffer[] initialValue() throws Exception {
            return new ByteBuffer[1024];
         }
      };
      TOTAL_PENDING_SIZE_UPDATER = AtomicLongFieldUpdater.newUpdater(var0, "totalPendingSize");
      UNWRITABLE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(var0, "unwritable");
   }

   ChannelOutboundBuffer(AbstractChannel var1) {
      this.channel = var1;
   }

   private void clearNioBuffers() {
      int var1 = this.nioBufferCount;
      if (var1 > 0) {
         this.nioBufferCount = 0;
         Arrays.fill((Object[])NIO_BUFFERS.get(), 0, var1, (Object)null);
      }

   }

   private void clearUserDefinedWritability(int var1) {
      int var3 = writabilityMask(var1);

      int var2;
      do {
         var1 = this.unwritable;
         var2 = var1 | var3;
      } while(!UNWRITABLE_UPDATER.compareAndSet(this, var1, var2));

      if (var1 == 0 && var2 != 0) {
         this.fireChannelWritabilityChanged(true);
      }

   }

   private void decrementPendingOutboundBytes(long var1, boolean var3, boolean var4) {
      if (var1 != 0L) {
         var1 = TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, -var1);
         if (var4 && var1 < (long)this.channel.config().getWriteBufferLowWaterMark()) {
            this.setWritable(var3);
         }

      }
   }

   private static ByteBuffer[] expandNioBufferArray(ByteBuffer[] var0, int var1, int var2) {
      int var3 = var0.length;

      int var4;
      do {
         var4 = var3 << 1;
         if (var4 < 0) {
            throw new IllegalStateException();
         }

         var3 = var4;
      } while(var1 > var4);

      ByteBuffer[] var5 = new ByteBuffer[var4];
      System.arraycopy(var0, 0, var5, 0, var2);
      return var5;
   }

   private void fireChannelWritabilityChanged(boolean var1) {
      ChannelPipeline var4 = this.channel.pipeline();
      if (var1) {
         Runnable var3 = this.fireChannelWritabilityChangedTask;
         Runnable var2 = var3;
         if (var3 == null) {
            var2 = new Runnable(this, var4) {
               final ChannelOutboundBuffer this$0;
               final ChannelPipeline val$pipeline;

               {
                  this.this$0 = var1;
                  this.val$pipeline = var2;
               }

               public void run() {
                  this.val$pipeline.fireChannelWritabilityChanged();
               }
            };
            this.fireChannelWritabilityChangedTask = var2;
         }

         this.channel.eventLoop().execute(var2);
      } else {
         var4.fireChannelWritabilityChanged();
      }

   }

   private void incrementPendingOutboundBytes(long var1, boolean var3) {
      if (var1 != 0L) {
         if (TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, var1) > (long)this.channel.config().getWriteBufferHighWaterMark()) {
            this.setUnwritable(var3);
         }

      }
   }

   private boolean isFlushedEntry(Entry var1) {
      boolean var2;
      if (var1 != null && var1 != this.unflushedEntry) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean remove0(Throwable var1, boolean var2) {
      Entry var4 = this.flushedEntry;
      if (var4 == null) {
         this.clearNioBuffers();
         return false;
      } else {
         Object var5 = var4.msg;
         ChannelPromise var6 = var4.promise;
         int var3 = var4.pendingSize;
         this.removeEntry(var4);
         if (!var4.cancelled) {
            ReferenceCountUtil.safeRelease(var5);
            safeFail(var6, var1);
            this.decrementPendingOutboundBytes((long)var3, false, var2);
         }

         var4.recycle();
         return true;
      }
   }

   private void removeEntry(Entry var1) {
      int var2 = this.flushed - 1;
      this.flushed = var2;
      if (var2 == 0) {
         this.flushedEntry = null;
         if (var1 == this.tailEntry) {
            this.tailEntry = null;
            this.unflushedEntry = null;
         }
      } else {
         this.flushedEntry = var1.next;
      }

   }

   private static void safeFail(ChannelPromise var0, Throwable var1) {
      InternalLogger var2;
      if (var0 instanceof VoidChannelPromise) {
         var2 = null;
      } else {
         var2 = logger;
      }

      PromiseNotificationUtil.tryFailure(var0, var1, var2);
   }

   private static void safeSuccess(ChannelPromise var0) {
      InternalLogger var1;
      if (var0 instanceof VoidChannelPromise) {
         var1 = null;
      } else {
         var1 = logger;
      }

      PromiseNotificationUtil.trySuccess(var0, (Object)null, var1);
   }

   private void setUnwritable(boolean var1) {
      int var2;
      int var3;
      do {
         var3 = this.unwritable;
         var2 = var3 | 1;
      } while(!UNWRITABLE_UPDATER.compareAndSet(this, var3, var2));

      if (var3 == 0 && var2 != 0) {
         this.fireChannelWritabilityChanged(var1);
      }

   }

   private void setUserDefinedWritability(int var1) {
      var1 = writabilityMask(var1);

      int var2;
      int var3;
      do {
         var2 = this.unwritable;
         var3 = var2 & ~var1;
      } while(!UNWRITABLE_UPDATER.compareAndSet(this, var2, var3));

      if (var2 != 0 && var3 == 0) {
         this.fireChannelWritabilityChanged(true);
      }

   }

   private void setWritable(boolean var1) {
      int var2;
      int var3;
      do {
         var3 = this.unwritable;
         var2 = var3 & -2;
      } while(!UNWRITABLE_UPDATER.compareAndSet(this, var3, var2));

      if (var3 != 0 && var2 == 0) {
         this.fireChannelWritabilityChanged(var1);
      }

   }

   private static long total(Object var0) {
      if (var0 instanceof ByteBuf) {
         return (long)((ByteBuf)var0).readableBytes();
      } else if (var0 instanceof FileRegion) {
         return ((FileRegion)var0).count();
      } else {
         return var0 instanceof ByteBufHolder ? (long)((ByteBufHolder)var0).content().readableBytes() : -1L;
      }
   }

   private static int writabilityMask(int var0) {
      if (var0 >= 1 && var0 <= 31) {
         return 1 << var0;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("index: ");
         var1.append(var0);
         var1.append(" (expected: 1~31)");
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public void addFlush() {
      Entry var2 = this.unflushedEntry;
      if (var2 != null) {
         Entry var1 = var2;
         if (this.flushedEntry == null) {
            this.flushedEntry = var2;
            var1 = var2;
         }

         do {
            ++this.flushed;
            if (!var1.promise.setUncancellable()) {
               this.decrementPendingOutboundBytes((long)var1.cancel(), false, true);
            }

            var2 = var1.next;
            var1 = var2;
         } while(var2 != null);

         this.unflushedEntry = null;
      }

   }

   public void addMessage(Object var1, int var2, ChannelPromise var3) {
      Entry var5 = ChannelOutboundBuffer.Entry.newInstance(var1, var2, total(var1), var3);
      Entry var4 = this.tailEntry;
      if (var4 == null) {
         this.flushedEntry = null;
         this.tailEntry = var5;
      } else {
         var4.next = var5;
         this.tailEntry = var5;
      }

      if (this.unflushedEntry == null) {
         this.unflushedEntry = var5;
      }

      this.incrementPendingOutboundBytes((long)var5.pendingSize, false);
   }

   public long bytesBeforeUnwritable() {
      long var1 = (long)this.channel.config().getWriteBufferHighWaterMark() - this.totalPendingSize;
      if (var1 > 0L) {
         if (!this.isWritable()) {
            var1 = 0L;
         }

         return var1;
      } else {
         return 0L;
      }
   }

   public long bytesBeforeWritable() {
      long var1 = this.totalPendingSize - (long)this.channel.config().getWriteBufferLowWaterMark();
      if (var1 > 0L) {
         if (this.isWritable()) {
            var1 = 0L;
         }

         return var1;
      } else {
         return 0L;
      }
   }

   void close(Throwable var1, boolean var2) {
      if (this.inFail) {
         this.channel.eventLoop().execute(new Runnable(this, var1, var2) {
            final ChannelOutboundBuffer this$0;
            final boolean val$allowChannelOpen;
            final Throwable val$cause;

            {
               this.this$0 = var1;
               this.val$cause = var2;
               this.val$allowChannelOpen = var3;
            }

            public void run() {
               this.this$0.close(this.val$cause, this.val$allowChannelOpen);
            }
         });
      } else {
         this.inFail = true;
         if (!var2 && this.channel.isOpen()) {
            throw new IllegalStateException("close() must be invoked after the channel is closed.");
         } else if (this.isEmpty()) {
            Throwable var10000;
            label174: {
               boolean var10001;
               Entry var4;
               try {
                  var4 = this.unflushedEntry;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label174;
               }

               while(true) {
                  if (var4 == null) {
                     this.inFail = false;
                     this.clearNioBuffers();
                     return;
                  }

                  try {
                     int var3 = var4.pendingSize;
                     TOTAL_PENDING_SIZE_UPDATER.addAndGet(this, (long)(-var3));
                     if (!var4.cancelled) {
                        ReferenceCountUtil.safeRelease(var4.msg);
                        safeFail(var4.promise, var1);
                     }
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break;
                  }

                  try {
                     var4 = var4.recycleAndGetNext();
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break;
                  }
               }
            }

            var1 = var10000;
            this.inFail = false;
            throw var1;
         } else {
            throw new IllegalStateException("close() must be invoked after all flushed writes are handled.");
         }
      }
   }

   void close(ClosedChannelException var1) {
      this.close(var1, false);
   }

   public Object current() {
      Entry var1 = this.flushedEntry;
      return var1 == null ? null : var1.msg;
   }

   void decrementPendingOutboundBytes(long var1) {
      this.decrementPendingOutboundBytes(var1, true, true);
   }

   void failFlushed(Throwable var1, boolean var2) {
      if (!this.inFail) {
         Throwable var10000;
         label74: {
            boolean var10001;
            try {
               this.inFail = true;
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label74;
            }

            while(true) {
               boolean var3;
               try {
                  var3 = this.remove0(var1, var2);
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }

               if (!var3) {
                  this.inFail = false;
                  return;
               }
            }
         }

         var1 = var10000;
         this.inFail = false;
         throw var1;
      }
   }

   public void forEachFlushedMessage(MessageProcessor var1) throws Exception {
      Objects.requireNonNull(var1, "processor");
      Entry var3 = this.flushedEntry;
      Entry var2 = var3;
      if (var3 != null) {
         do {
            if (!var2.cancelled && !var1.processMessage(var2.msg)) {
               return;
            }

            var3 = var2.next;
            var2 = var3;
         } while(this.isFlushedEntry(var3));

      }
   }

   public boolean getUserDefinedWritability(int var1) {
      int var2 = this.unwritable;
      boolean var3;
      if ((writabilityMask(var1) & var2) == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   void incrementPendingOutboundBytes(long var1) {
      this.incrementPendingOutboundBytes(var1, true);
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.flushed == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isWritable() {
      boolean var1;
      if (this.unwritable == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public int nioBufferCount() {
      return this.nioBufferCount;
   }

   public long nioBufferSize() {
      return this.nioBufferSize;
   }

   public ByteBuffer[] nioBuffers() {
      return this.nioBuffers(Integer.MAX_VALUE, 2147483647L);
   }

   public ByteBuffer[] nioBuffers(int var1, long var2) {
      long var9 = 0L;
      InternalThreadLocalMap var17 = InternalThreadLocalMap.get();
      ByteBuffer[] var14 = (ByteBuffer[])NIO_BUFFERS.get(var17);
      Entry var15 = this.flushedEntry;
      int var4 = 0;

      int var5;
      long var11;
      ByteBuffer[] var13;
      while(true) {
         var11 = var9;
         var13 = var14;
         var5 = var4;
         if (!this.isFlushedEntry(var15)) {
            break;
         }

         var11 = var9;
         var13 = var14;
         var5 = var4;
         if (!(var15.msg instanceof ByteBuf)) {
            break;
         }

         var11 = var9;
         ByteBuffer[] var16 = var14;
         var5 = var4;
         if (!var15.cancelled) {
            ByteBuf var18 = (ByteBuf)var15.msg;
            int var7 = var18.readerIndex();
            int var8 = var18.writerIndex() - var7;
            var11 = var9;
            var16 = var14;
            var5 = var4;
            if (var8 > 0) {
               var11 = (long)var8;
               if (var2 - var11 < var9 && var4 != 0) {
                  var11 = var9;
                  var13 = var14;
                  var5 = var4;
                  break;
               }

               var9 += var11;
               int var6 = var15.count;
               var5 = var6;
               if (var6 == -1) {
                  var5 = var18.nioBufferCount();
                  var15.count = var5;
               }

               var6 = Math.min(var1, var4 + var5);
               var13 = var14;
               if (var6 > var14.length) {
                  var13 = expandNioBufferArray(var14, var6, var4);
                  NIO_BUFFERS.set(var17, var13);
               }

               ByteBuffer var20;
               if (var5 == 1) {
                  var20 = var15.buf;
                  ByteBuffer var19 = var20;
                  if (var20 == null) {
                     var19 = var18.internalNioBuffer(var7, var8);
                     var15.buf = var19;
                  }

                  var13[var4] = var19;
                  ++var4;
               } else {
                  var16 = var15.bufs;
                  var14 = var16;
                  if (var16 == null) {
                     var14 = var18.nioBuffers();
                     var15.bufs = var14;
                  }

                  var6 = 0;
                  var5 = var4;

                  while(true) {
                     var4 = var5;
                     if (var6 >= var14.length) {
                        break;
                     }

                     var4 = var5;
                     if (var5 >= var1) {
                        break;
                     }

                     var20 = var14[var6];
                     if (var20 == null) {
                        var4 = var5;
                        break;
                     }

                     if (var20.hasRemaining()) {
                        var13[var5] = var20;
                        ++var5;
                     }

                     ++var6;
                  }
               }

               var11 = var9;
               var16 = var13;
               var5 = var4;
               if (var4 == var1) {
                  var11 = var9;
                  var5 = var4;
                  break;
               }
            }
         }

         var15 = var15.next;
         var9 = var11;
         var14 = var16;
         var4 = var5;
      }

      this.nioBufferCount = var5;
      this.nioBufferSize = var11;
      return var13;
   }

   public void progress(long var1) {
      Entry var4 = this.flushedEntry;
      ChannelPromise var3 = var4.promise;
      if (var3 instanceof ChannelProgressivePromise) {
         var1 += var4.progress;
         var4.progress = var1;
         ((ChannelProgressivePromise)var3).tryProgress(var1, var4.total);
      }

   }

   @Deprecated
   public void recycle() {
   }

   public boolean remove() {
      Entry var2 = this.flushedEntry;
      if (var2 == null) {
         this.clearNioBuffers();
         return false;
      } else {
         Object var3 = var2.msg;
         ChannelPromise var4 = var2.promise;
         int var1 = var2.pendingSize;
         this.removeEntry(var2);
         if (!var2.cancelled) {
            ReferenceCountUtil.safeRelease(var3);
            safeSuccess(var4);
            this.decrementPendingOutboundBytes((long)var1, false, true);
         }

         var2.recycle();
         return true;
      }
   }

   public boolean remove(Throwable var1) {
      return this.remove0(var1, true);
   }

   public void removeBytes(long var1) {
      while(true) {
         Object var8 = this.current();
         if (var8 instanceof ByteBuf) {
            ByteBuf var9 = (ByteBuf)var8;
            int var3 = var9.readerIndex();
            long var6 = (long)(var9.writerIndex() - var3);
            if (var6 <= var1) {
               long var4 = var1;
               if (var1 != 0L) {
                  this.progress(var6);
                  var4 = var1 - var6;
               }

               this.remove();
               var1 = var4;
               continue;
            }

            if (var1 != 0L) {
               var9.readerIndex(var3 + (int)var1);
               this.progress(var1);
            }
         }

         this.clearNioBuffers();
         return;
      }
   }

   public void setUserDefinedWritability(int var1, boolean var2) {
      if (var2) {
         this.setUserDefinedWritability(var1);
      } else {
         this.clearUserDefinedWritability(var1);
      }

   }

   public int size() {
      return this.flushed;
   }

   public long totalPendingWriteBytes() {
      return this.totalPendingSize;
   }

   static final class Entry {
      private static final Recycler<Entry> RECYCLER = new Recycler<Entry>() {
         protected Entry newObject(Recycler.Handle<Entry> var1) {
            return new Entry(var1);
         }
      };
      ByteBuffer buf;
      ByteBuffer[] bufs;
      boolean cancelled;
      int count;
      private final Recycler.Handle<Entry> handle;
      Object msg;
      Entry next;
      int pendingSize;
      long progress;
      ChannelPromise promise;
      long total;

      private Entry(Recycler.Handle<Entry> var1) {
         this.count = -1;
         this.handle = var1;
      }

      // $FF: synthetic method
      Entry(Recycler.Handle var1, Object var2) {
         this(var1);
      }

      static Entry newInstance(Object var0, int var1, long var2, ChannelPromise var4) {
         Entry var5 = (Entry)RECYCLER.get();
         var5.msg = var0;
         var5.pendingSize = var1 + ChannelOutboundBuffer.CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD;
         var5.total = var2;
         var5.promise = var4;
         return var5;
      }

      int cancel() {
         if (!this.cancelled) {
            this.cancelled = true;
            int var1 = this.pendingSize;
            ReferenceCountUtil.safeRelease(this.msg);
            this.msg = Unpooled.EMPTY_BUFFER;
            this.pendingSize = 0;
            this.total = 0L;
            this.progress = 0L;
            this.bufs = null;
            this.buf = null;
            return var1;
         } else {
            return 0;
         }
      }

      void recycle() {
         this.next = null;
         this.bufs = null;
         this.buf = null;
         this.msg = null;
         this.promise = null;
         this.progress = 0L;
         this.total = 0L;
         this.pendingSize = 0;
         this.count = -1;
         this.cancelled = false;
         this.handle.recycle(this);
      }

      Entry recycleAndGetNext() {
         Entry var1 = this.next;
         this.recycle();
         return var1;
      }
   }

   public interface MessageProcessor {
      boolean processMessage(Object var1) throws Exception;
   }
}
