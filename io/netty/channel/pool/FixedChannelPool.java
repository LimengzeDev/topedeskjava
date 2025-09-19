package io.netty.channel.pool;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.ThrowableUtil;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class FixedChannelPool extends SimpleChannelPool {
   static final boolean $assertionsDisabled = false;
   private static final IllegalStateException FULL_EXCEPTION;
   static final IllegalStateException POOL_CLOSED_ON_ACQUIRE_EXCEPTION;
   static final IllegalStateException POOL_CLOSED_ON_RELEASE_EXCEPTION;
   private static final TimeoutException TIMEOUT_EXCEPTION;
   private final long acquireTimeoutNanos;
   private int acquiredChannelCount;
   private boolean closed;
   private final EventExecutor executor;
   private final int maxConnections;
   private final int maxPendingAcquires;
   private int pendingAcquireCount;
   private final Queue<AcquireTask> pendingAcquireQueue;
   private final Runnable timeoutTask;

   static {
      Class var0 = FixedChannelPool.class;
      FULL_EXCEPTION = (IllegalStateException)ThrowableUtil.unknownStackTrace(new IllegalStateException("Too many outstanding acquire operations"), var0, "acquire0(...)");
      TIMEOUT_EXCEPTION = (TimeoutException)ThrowableUtil.unknownStackTrace(new TimeoutException("Acquire operation took longer then configured maximum time"), var0, "<init>(...)");
      POOL_CLOSED_ON_RELEASE_EXCEPTION = (IllegalStateException)ThrowableUtil.unknownStackTrace(new IllegalStateException("FixedChannelPooled was closed"), var0, "release(...)");
      POOL_CLOSED_ON_ACQUIRE_EXCEPTION = (IllegalStateException)ThrowableUtil.unknownStackTrace(new IllegalStateException("FixedChannelPooled was closed"), var0, "acquire0(...)");
   }

   public FixedChannelPool(Bootstrap var1, ChannelPoolHandler var2, int var3) {
      this(var1, var2, var3, Integer.MAX_VALUE);
   }

   public FixedChannelPool(Bootstrap var1, ChannelPoolHandler var2, int var3, int var4) {
      this(var1, var2, ChannelHealthChecker.ACTIVE, (AcquireTimeoutAction)null, -1L, var3, var4);
   }

   public FixedChannelPool(Bootstrap var1, ChannelPoolHandler var2, ChannelHealthChecker var3, AcquireTimeoutAction var4, long var5, int var7, int var8) {
      this(var1, var2, var3, var4, var5, var7, var8, true);
   }

   public FixedChannelPool(Bootstrap var1, ChannelPoolHandler var2, ChannelHealthChecker var3, AcquireTimeoutAction var4, long var5, int var7, int var8, boolean var9) {
      this(var1, var2, var3, var4, var5, var7, var8, var9, true);
   }

   public FixedChannelPool(Bootstrap var1, ChannelPoolHandler var2, ChannelHealthChecker var3, AcquireTimeoutAction var4, long var5, int var7, int var8, boolean var9, boolean var10) {
      super(var1, var2, var3, var9, var10);
      this.pendingAcquireQueue = new ArrayDeque();
      StringBuilder var12;
      if (var7 >= 1) {
         if (var8 < 1) {
            var12 = new StringBuilder();
            var12.append("maxPendingAcquires: ");
            var12.append(var8);
            var12.append(" (expected: >= 1)");
            throw new IllegalArgumentException(var12.toString());
         } else {
            if (var4 == null && var5 == -1L) {
               this.timeoutTask = null;
               this.acquireTimeoutNanos = -1L;
            } else {
               if (var4 == null && var5 != -1L) {
                  throw new NullPointerException("action");
               }

               if (var4 != null && var5 < 0L) {
                  var12 = new StringBuilder();
                  var12.append("acquireTimeoutMillis: ");
                  var12.append(var5);
                  var12.append(" (expected: >= 0)");
                  throw new IllegalArgumentException(var12.toString());
               }

               this.acquireTimeoutNanos = TimeUnit.MILLISECONDS.toNanos(var5);
               int var11 = null.$SwitchMap$io$netty$channel$pool$FixedChannelPool$AcquireTimeoutAction[var4.ordinal()];
               if (var11 != 1) {
                  if (var11 != 2) {
                     throw new Error();
                  }

                  this.timeoutTask = new TimeoutTask(this) {
                     final FixedChannelPool this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void onTimeout(AcquireTask var1) {
                        var1.acquired();
                        this.this$0.acquire(var1.promise);
                     }
                  };
               } else {
                  this.timeoutTask = new TimeoutTask(this) {
                     final FixedChannelPool this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void onTimeout(AcquireTask var1) {
                        var1.promise.setFailure(FixedChannelPool.TIMEOUT_EXCEPTION);
                     }
                  };
               }
            }

            this.executor = var1.config().group().next();
            this.maxConnections = var7;
            this.maxPendingAcquires = var8;
         }
      } else {
         var12 = new StringBuilder();
         var12.append("maxConnections: ");
         var12.append(var7);
         var12.append(" (expected: >= 1)");
         throw new IllegalArgumentException(var12.toString());
      }
   }

   // $FF: synthetic method
   static int access$1108(FixedChannelPool var0) {
      int var1 = var0.acquiredChannelCount++;
      return var1;
   }

   // $FF: synthetic method
   static int access$906(FixedChannelPool var0) {
      int var1 = var0.pendingAcquireCount - 1;
      var0.pendingAcquireCount = var1;
      return var1;
   }

   private void acquire0(Promise<Channel> var1) {
      if (this.closed) {
         var1.setFailure(POOL_CLOSED_ON_ACQUIRE_EXCEPTION);
      } else {
         if (this.acquiredChannelCount < this.maxConnections) {
            Promise var2 = this.executor.newPromise();
            AcquireListener var3 = new AcquireListener(this, var1);
            var3.acquired();
            var2.addListener(var3);
            super.acquire(var2);
         } else if (this.pendingAcquireCount >= this.maxPendingAcquires) {
            var1.setFailure(FULL_EXCEPTION);
         } else {
            AcquireTask var5 = new AcquireTask(this, var1);
            if (this.pendingAcquireQueue.offer(var5)) {
               ++this.pendingAcquireCount;
               Runnable var4 = this.timeoutTask;
               if (var4 != null) {
                  var5.timeoutFuture = this.executor.schedule(var4, this.acquireTimeoutNanos, TimeUnit.NANOSECONDS);
               }
            } else {
               var1.setFailure(FULL_EXCEPTION);
            }
         }

      }
   }

   private void decrementAndRunTaskQueue() {
      --this.acquiredChannelCount;
      this.runTaskQueue();
   }

   private void runTaskQueue() {
      while(true) {
         if (this.acquiredChannelCount < this.maxConnections) {
            AcquireTask var1 = (AcquireTask)this.pendingAcquireQueue.poll();
            if (var1 != null) {
               ScheduledFuture var2 = var1.timeoutFuture;
               if (var2 != null) {
                  var2.cancel(false);
               }

               --this.pendingAcquireCount;
               var1.acquired();
               super.acquire(var1.promise);
               continue;
            }
         }

         return;
      }
   }

   public Future<Channel> acquire(Promise<Channel> var1) {
      try {
         if (this.executor.inEventLoop()) {
            this.acquire0(var1);
         } else {
            EventExecutor var3 = this.executor;
            Runnable var2 = new Runnable(this, var1) {
               final FixedChannelPool this$0;
               final Promise val$promise;

               {
                  this.this$0 = var1;
                  this.val$promise = var2;
               }

               public void run() {
                  this.this$0.acquire0(this.val$promise);
               }
            };
            var3.execute(var2);
         }
      } catch (Throwable var5) {
         var1.setFailure(var5);
         return var1;
      }

      return var1;
   }

   public void close() {
      this.executor.execute(new Runnable(this) {
         final FixedChannelPool this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            if (!this.this$0.closed) {
               this.this$0.closed = true;

               while(true) {
                  AcquireTask var1 = (AcquireTask)this.this$0.pendingAcquireQueue.poll();
                  if (var1 == null) {
                     this.this$0.acquiredChannelCount = 0;
                     this.this$0.pendingAcquireCount = 0;
                     this.this$0.close();
                     break;
                  }

                  ScheduledFuture var2 = var1.timeoutFuture;
                  if (var2 != null) {
                     var2.cancel(false);
                  }

                  var1.promise.setFailure(new ClosedChannelException());
               }
            }

         }
      });
   }

   public Future<Void> release(Channel var1, Promise<Void> var2) {
      ObjectUtil.checkNotNull(var2, "promise");
      super.release(var1, this.executor.newPromise().addListener(new FutureListener<Void>(this, var1, var2) {
         static final boolean $assertionsDisabled = false;
         final FixedChannelPool this$0;
         final Channel val$channel;
         final Promise val$promise;

         {
            this.this$0 = var1;
            this.val$channel = var2;
            this.val$promise = var3;
         }

         public void operationComplete(Future<Void> var1) throws Exception {
            if (this.this$0.closed) {
               this.val$channel.close();
               this.val$promise.setFailure(FixedChannelPool.POOL_CLOSED_ON_RELEASE_EXCEPTION);
            } else {
               if (var1.isSuccess()) {
                  this.this$0.decrementAndRunTaskQueue();
                  this.val$promise.setSuccess((Object)null);
               } else {
                  if (!(var1.cause() instanceof IllegalArgumentException)) {
                     this.this$0.decrementAndRunTaskQueue();
                  }

                  this.val$promise.setFailure(var1.cause());
               }

            }
         }
      }));
      return var2;
   }

   private class AcquireListener implements FutureListener<Channel> {
      static final boolean $assertionsDisabled = false;
      protected boolean acquired;
      private final Promise<Channel> originalPromise;
      final FixedChannelPool this$0;

      AcquireListener(FixedChannelPool var1, Promise var2) {
         this.this$0 = var1;
         this.originalPromise = var2;
      }

      public void acquired() {
         if (!this.acquired) {
            FixedChannelPool.access$1108(this.this$0);
            this.acquired = true;
         }
      }

      public void operationComplete(Future<Channel> var1) throws Exception {
         if (this.this$0.closed) {
            if (var1.isSuccess()) {
               ((Channel)var1.getNow()).close();
            }

            this.originalPromise.setFailure(FixedChannelPool.POOL_CLOSED_ON_ACQUIRE_EXCEPTION);
         } else {
            if (var1.isSuccess()) {
               this.originalPromise.setSuccess(var1.getNow());
            } else {
               if (this.acquired) {
                  this.this$0.decrementAndRunTaskQueue();
               } else {
                  this.this$0.runTaskQueue();
               }

               this.originalPromise.setFailure(var1.cause());
            }

         }
      }
   }

   private final class AcquireTask extends AcquireListener {
      final long expireNanoTime;
      final Promise<Channel> promise;
      final FixedChannelPool this$0;
      ScheduledFuture<?> timeoutFuture;

      public AcquireTask(FixedChannelPool var1, Promise var2) {
         super(var1, var2);
         this.this$0 = var1;
         this.expireNanoTime = System.nanoTime() + var1.acquireTimeoutNanos;
         this.promise = var1.executor.newPromise().addListener(this);
      }
   }

   public static enum AcquireTimeoutAction {
      private static final AcquireTimeoutAction[] $VALUES;
      FAIL,
      NEW;

      static {
         AcquireTimeoutAction var1 = new AcquireTimeoutAction("NEW", 0);
         NEW = var1;
         AcquireTimeoutAction var0 = new AcquireTimeoutAction("FAIL", 1);
         FAIL = var0;
         $VALUES = new AcquireTimeoutAction[]{var1, var0};
      }
   }

   private abstract class TimeoutTask implements Runnable {
      static final boolean $assertionsDisabled = false;
      final FixedChannelPool this$0;

      private TimeoutTask(FixedChannelPool var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      TimeoutTask(FixedChannelPool var1, Object var2) {
         this(var1);
      }

      public abstract void onTimeout(AcquireTask var1);

      public final void run() {
         long var1 = System.nanoTime();

         while(true) {
            AcquireTask var3 = (AcquireTask)this.this$0.pendingAcquireQueue.peek();
            if (var3 == null || var1 - var3.expireNanoTime < 0L) {
               return;
            }

            this.this$0.pendingAcquireQueue.remove();
            FixedChannelPool.access$906(this.this$0);
            this.onTimeout(var3);
         }
      }
   }
}
