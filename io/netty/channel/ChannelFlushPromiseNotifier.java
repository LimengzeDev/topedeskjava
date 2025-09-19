package io.netty.channel;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.Queue;

public final class ChannelFlushPromiseNotifier {
   private final Queue<FlushCheckpoint> flushCheckpoints;
   private final boolean tryNotify;
   private long writeCounter;

   public ChannelFlushPromiseNotifier() {
      this(false);
   }

   public ChannelFlushPromiseNotifier(boolean var1) {
      this.flushCheckpoints = new ArrayDeque();
      this.tryNotify = var1;
   }

   private void notifyPromises0(Throwable var1) {
      if (this.flushCheckpoints.isEmpty()) {
         this.writeCounter = 0L;
      } else {
         long var2 = this.writeCounter;

         while(true) {
            FlushCheckpoint var4 = (FlushCheckpoint)this.flushCheckpoints.peek();
            if (var4 == null) {
               this.writeCounter = 0L;
               break;
            }

            if (var4.flushCheckpoint() > var2) {
               if (var2 > 0L && this.flushCheckpoints.size() == 1) {
                  this.writeCounter = 0L;
                  var4.flushCheckpoint(var4.flushCheckpoint() - var2);
               }
               break;
            }

            this.flushCheckpoints.remove();
            ChannelPromise var6 = var4.promise();
            if (var1 == null) {
               if (this.tryNotify) {
                  var6.trySuccess();
               } else {
                  var6.setSuccess();
               }
            } else if (this.tryNotify) {
               var6.tryFailure(var1);
            } else {
               var6.setFailure(var1);
            }
         }

         var2 = this.writeCounter;
         if (var2 >= 549755813888L) {
            this.writeCounter = 0L;
            Iterator var7 = this.flushCheckpoints.iterator();

            while(var7.hasNext()) {
               FlushCheckpoint var5 = (FlushCheckpoint)var7.next();
               var5.flushCheckpoint(var5.flushCheckpoint() - var2);
            }
         }

      }
   }

   @Deprecated
   public ChannelFlushPromiseNotifier add(ChannelPromise var1, int var2) {
      return this.add(var1, (long)var2);
   }

   public ChannelFlushPromiseNotifier add(ChannelPromise var1, long var2) {
      Objects.requireNonNull(var1, "promise");
      if (var2 >= 0L) {
         var2 += this.writeCounter;
         if (var1 instanceof FlushCheckpoint) {
            FlushCheckpoint var5 = (FlushCheckpoint)var1;
            var5.flushCheckpoint(var2);
            this.flushCheckpoints.add(var5);
         } else {
            this.flushCheckpoints.add(new DefaultFlushCheckpoint(var2, var1));
         }

         return this;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("pendingDataSize must be >= 0 but was ");
         var4.append(var2);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public ChannelFlushPromiseNotifier increaseWriteCounter(long var1) {
      if (var1 >= 0L) {
         this.writeCounter += var1;
         return this;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("delta must be >= 0 but was ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   @Deprecated
   public ChannelFlushPromiseNotifier notifyFlushFutures() {
      return this.notifyPromises();
   }

   @Deprecated
   public ChannelFlushPromiseNotifier notifyFlushFutures(Throwable var1) {
      return this.notifyPromises(var1);
   }

   @Deprecated
   public ChannelFlushPromiseNotifier notifyFlushFutures(Throwable var1, Throwable var2) {
      return this.notifyPromises(var1, var2);
   }

   public ChannelFlushPromiseNotifier notifyPromises() {
      this.notifyPromises0((Throwable)null);
      return this;
   }

   public ChannelFlushPromiseNotifier notifyPromises(Throwable var1) {
      this.notifyPromises();

      while(true) {
         FlushCheckpoint var2 = (FlushCheckpoint)this.flushCheckpoints.poll();
         if (var2 == null) {
            return this;
         }

         if (this.tryNotify) {
            var2.promise().tryFailure(var1);
         } else {
            var2.promise().setFailure(var1);
         }
      }
   }

   public ChannelFlushPromiseNotifier notifyPromises(Throwable var1, Throwable var2) {
      this.notifyPromises0(var1);

      while(true) {
         FlushCheckpoint var3 = (FlushCheckpoint)this.flushCheckpoints.poll();
         if (var3 == null) {
            return this;
         }

         if (this.tryNotify) {
            var3.promise().tryFailure(var2);
         } else {
            var3.promise().setFailure(var2);
         }
      }
   }

   public long writeCounter() {
      return this.writeCounter;
   }

   private static class DefaultFlushCheckpoint implements FlushCheckpoint {
      private long checkpoint;
      private final ChannelPromise future;

      DefaultFlushCheckpoint(long var1, ChannelPromise var3) {
         this.checkpoint = var1;
         this.future = var3;
      }

      public long flushCheckpoint() {
         return this.checkpoint;
      }

      public void flushCheckpoint(long var1) {
         this.checkpoint = var1;
      }

      public ChannelPromise promise() {
         return this.future;
      }
   }

   interface FlushCheckpoint {
      long flushCheckpoint();

      void flushCheckpoint(long var1);

      ChannelPromise promise();
   }
}
