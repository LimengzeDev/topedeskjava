package io.netty.channel.pool;

import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.EventLoop;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.ThrowableUtil;
import java.util.Deque;

public class SimpleChannelPool implements ChannelPool {
   static final boolean $assertionsDisabled = false;
   private static final IllegalStateException FULL_EXCEPTION = (IllegalStateException)ThrowableUtil.unknownStackTrace(new IllegalStateException("ChannelPool full"), SimpleChannelPool.class, "releaseAndOffer(...)");
   private static final AttributeKey<SimpleChannelPool> POOL_KEY = AttributeKey.newInstance("channelPool");
   private final Bootstrap bootstrap;
   private final Deque<Channel> deque;
   private final ChannelPoolHandler handler;
   private final ChannelHealthChecker healthCheck;
   private final boolean lastRecentUsed;
   private final boolean releaseHealthCheck;

   public SimpleChannelPool(Bootstrap var1, ChannelPoolHandler var2) {
      this(var1, var2, ChannelHealthChecker.ACTIVE);
   }

   public SimpleChannelPool(Bootstrap var1, ChannelPoolHandler var2, ChannelHealthChecker var3) {
      this(var1, var2, var3, true);
   }

   public SimpleChannelPool(Bootstrap var1, ChannelPoolHandler var2, ChannelHealthChecker var3, boolean var4) {
      this(var1, var2, var3, var4, true);
   }

   public SimpleChannelPool(Bootstrap var1, ChannelPoolHandler var2, ChannelHealthChecker var3, boolean var4, boolean var5) {
      this.deque = PlatformDependent.newConcurrentDeque();
      this.handler = (ChannelPoolHandler)ObjectUtil.checkNotNull(var2, "handler");
      this.healthCheck = (ChannelHealthChecker)ObjectUtil.checkNotNull(var3, "healthCheck");
      this.releaseHealthCheck = var4;
      var1 = ((Bootstrap)ObjectUtil.checkNotNull(var1, "bootstrap")).clone();
      this.bootstrap = var1;
      var1.handler(new ChannelInitializer<Channel>(this, var2) {
         static final boolean $assertionsDisabled = false;
         final SimpleChannelPool this$0;
         final ChannelPoolHandler val$handler;

         {
            this.this$0 = var1;
            this.val$handler = var2;
         }

         protected void initChannel(Channel var1) throws Exception {
            this.val$handler.channelCreated(var1);
         }
      });
      this.lastRecentUsed = var5;
   }

   private Future<Channel> acquireHealthyFromPoolOrNew(Promise<Channel> var1) {
      Throwable var10000;
      label345: {
         Channel var2;
         boolean var10001;
         try {
            var2 = this.pollChannel();
         } catch (Throwable var45) {
            var10000 = var45;
            var10001 = false;
            break label345;
         }

         if (var2 == null) {
            label329: {
               label328: {
                  ChannelFuture var50;
                  try {
                     Bootstrap var47 = this.bootstrap.clone();
                     var47.attr(POOL_KEY, this);
                     var50 = this.connectChannel(var47);
                     if (var50.isDone()) {
                        this.notifyConnect(var50, var1);
                        break label328;
                     }
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break label329;
                  }

                  try {
                     ChannelFutureListener var48 = new ChannelFutureListener(this, var1) {
                        final SimpleChannelPool this$0;
                        final Promise val$promise;

                        {
                           this.this$0 = var1;
                           this.val$promise = var2;
                        }

                        public void operationComplete(ChannelFuture var1) throws Exception {
                           this.this$0.notifyConnect(var1, this.val$promise);
                        }
                     };
                     var50.addListener(var48);
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label329;
                  }
               }

               label319:
               try {
                  return var1;
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label319;
               }
            }
         } else {
            label346: {
               EventLoop var3;
               try {
                  var3 = var2.eventLoop();
                  if (var3.inEventLoop()) {
                     this.doHealthCheck(var2, var1);
                     return var1;
                  }
               } catch (Throwable var46) {
                  var10000 = var46;
                  var10001 = false;
                  break label346;
               }

               label331:
               try {
                  Runnable var4 = new Runnable(this, var2, var1) {
                     final SimpleChannelPool this$0;
                     final Channel val$ch;
                     final Promise val$promise;

                     {
                        this.this$0 = var1;
                        this.val$ch = var2;
                        this.val$promise = var3;
                     }

                     public void run() {
                        this.this$0.doHealthCheck(this.val$ch, this.val$promise);
                     }
                  };
                  var3.execute(var4);
                  return var1;
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label331;
               }
            }
         }
      }

      Throwable var49 = var10000;
      var1.tryFailure(var49);
      return var1;
   }

   private static void closeAndFail(Channel var0, Throwable var1, Promise<?> var2) {
      closeChannel(var0);
      var2.tryFailure(var1);
   }

   private static void closeChannel(Channel var0) {
      var0.attr(POOL_KEY).getAndSet((Object)null);
      var0.close();
   }

   private void doHealthCheck(Channel var1, Promise<Channel> var2) {
      Future var3 = this.healthCheck.isHealthy(var1);
      if (var3.isDone()) {
         this.notifyHealthCheck(var3, var1, var2);
      } else {
         var3.addListener(new FutureListener<Boolean>(this, var1, var2) {
            final SimpleChannelPool this$0;
            final Channel val$ch;
            final Promise val$promise;

            {
               this.this$0 = var1;
               this.val$ch = var2;
               this.val$promise = var3;
            }

            public void operationComplete(Future<Boolean> var1) throws Exception {
               this.this$0.notifyHealthCheck(var1, this.val$ch, this.val$promise);
            }
         });
      }

   }

   private void doHealthCheckOnRelease(Channel var1, Promise<Void> var2) throws Exception {
      Future var3 = this.healthCheck.isHealthy(var1);
      if (var3.isDone()) {
         this.releaseAndOfferIfHealthy(var1, var2, var3);
      } else {
         var3.addListener(new FutureListener<Boolean>(this, var1, var2, var3) {
            final SimpleChannelPool this$0;
            final Channel val$channel;
            final Future val$f;
            final Promise val$promise;

            {
               this.this$0 = var1;
               this.val$channel = var2;
               this.val$promise = var3;
               this.val$f = var4;
            }

            public void operationComplete(Future<Boolean> var1) throws Exception {
               this.this$0.releaseAndOfferIfHealthy(this.val$channel, this.val$promise, this.val$f);
            }
         });
      }

   }

   private void doReleaseChannel(Channel var1, Promise<Void> var2) {
      if (var1.attr(POOL_KEY).getAndSet((Object)null) != this) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Channel ");
         var3.append(var1);
         var3.append(" was not acquired from this ChannelPool");
         closeAndFail(var1, new IllegalArgumentException(var3.toString()), var2);
      } else {
         try {
            if (this.releaseHealthCheck) {
               this.doHealthCheckOnRelease(var1, var2);
            } else {
               this.releaseAndOffer(var1, var2);
            }
         } catch (Throwable var5) {
            closeAndFail(var1, var5, var2);
            return;
         }
      }

   }

   private void notifyConnect(ChannelFuture var1, Promise<Channel> var2) {
      if (var1.isSuccess()) {
         Channel var3 = var1.channel();
         if (!var2.trySuccess(var3)) {
            this.release(var3);
         }
      } else {
         var2.tryFailure(var1.cause());
      }

   }

   private void notifyHealthCheck(Future<Boolean> var1, Channel var2, Promise<Channel> var3) {
      if (var1.isSuccess()) {
         if ((Boolean)var1.getNow()) {
            try {
               var2.attr(POOL_KEY).set(this);
               this.handler.channelAcquired(var2);
               var3.setSuccess(var2);
            } catch (Throwable var5) {
               closeAndFail(var2, var5, var3);
               return;
            }
         } else {
            closeChannel(var2);
            this.acquireHealthyFromPoolOrNew(var3);
         }
      } else {
         closeChannel(var2);
         this.acquireHealthyFromPoolOrNew(var3);
      }

   }

   private void releaseAndOffer(Channel var1, Promise<Void> var2) throws Exception {
      if (this.offerChannel(var1)) {
         this.handler.channelReleased(var1);
         var2.setSuccess((Object)null);
      } else {
         closeAndFail(var1, FULL_EXCEPTION, var2);
      }

   }

   private void releaseAndOfferIfHealthy(Channel var1, Promise<Void> var2, Future<Boolean> var3) throws Exception {
      if ((Boolean)var3.getNow()) {
         this.releaseAndOffer(var1, var2);
      } else {
         this.handler.channelReleased(var1);
         var2.setSuccess((Object)null);
      }

   }

   public final Future<Channel> acquire() {
      return this.acquire(this.bootstrap.config().group().next().newPromise());
   }

   public Future<Channel> acquire(Promise<Channel> var1) {
      ObjectUtil.checkNotNull(var1, "promise");
      return this.acquireHealthyFromPoolOrNew(var1);
   }

   protected Bootstrap bootstrap() {
      return this.bootstrap;
   }

   public void close() {
      while(true) {
         Channel var1 = this.pollChannel();
         if (var1 == null) {
            return;
         }

         var1.close();
      }
   }

   protected ChannelFuture connectChannel(Bootstrap var1) {
      return var1.connect();
   }

   protected ChannelPoolHandler handler() {
      return this.handler;
   }

   protected ChannelHealthChecker healthChecker() {
      return this.healthCheck;
   }

   protected boolean offerChannel(Channel var1) {
      return this.deque.offer(var1);
   }

   protected Channel pollChannel() {
      Object var1;
      if (this.lastRecentUsed) {
         var1 = this.deque.pollLast();
      } else {
         var1 = this.deque.pollFirst();
      }

      return (Channel)var1;
   }

   public final Future<Void> release(Channel var1) {
      return this.release(var1, var1.eventLoop().newPromise());
   }

   public Future<Void> release(Channel var1, Promise<Void> var2) {
      ObjectUtil.checkNotNull(var1, "channel");
      ObjectUtil.checkNotNull(var2, "promise");

      try {
         EventLoop var4 = var1.eventLoop();
         if (var4.inEventLoop()) {
            this.doReleaseChannel(var1, var2);
         } else {
            Runnable var3 = new Runnable(this, var1, var2) {
               final SimpleChannelPool this$0;
               final Channel val$channel;
               final Promise val$promise;

               {
                  this.this$0 = var1;
                  this.val$channel = var2;
                  this.val$promise = var3;
               }

               public void run() {
                  this.this$0.doReleaseChannel(this.val$channel, this.val$promise);
               }
            };
            var4.execute(var3);
         }
      } catch (Throwable var6) {
         closeAndFail(var1, var6, var2);
         return var2;
      }

      return var2;
   }

   protected boolean releaseHealthCheck() {
      return this.releaseHealthCheck;
   }
}
