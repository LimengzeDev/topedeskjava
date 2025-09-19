package io.netty.handler.traffic;

import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.internal.PlatformDependent;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

@ChannelHandler.Sharable
public class GlobalTrafficShapingHandler extends AbstractTrafficShapingHandler {
   private final ConcurrentMap<Integer, PerChannel> channelQueues = PlatformDependent.newConcurrentHashMap();
   long maxGlobalWriteSize = 419430400L;
   private final AtomicLong queuesSize = new AtomicLong();

   public GlobalTrafficShapingHandler(EventExecutor var1) {
      this.createGlobalTrafficCounter(var1);
   }

   public GlobalTrafficShapingHandler(ScheduledExecutorService var1, long var2) {
      super(var2);
      this.createGlobalTrafficCounter(var1);
   }

   public GlobalTrafficShapingHandler(ScheduledExecutorService var1, long var2, long var4) {
      super(var2, var4);
      this.createGlobalTrafficCounter(var1);
   }

   public GlobalTrafficShapingHandler(ScheduledExecutorService var1, long var2, long var4, long var6) {
      super(var2, var4, var6);
      this.createGlobalTrafficCounter(var1);
   }

   public GlobalTrafficShapingHandler(ScheduledExecutorService var1, long var2, long var4, long var6, long var8) {
      super(var2, var4, var6, var8);
      this.createGlobalTrafficCounter(var1);
   }

   private PerChannel getOrSetPerChannel(ChannelHandlerContext var1) {
      Integer var3 = var1.channel().hashCode();
      PerChannel var2 = (PerChannel)this.channelQueues.get(var3);
      PerChannel var4 = var2;
      if (var2 == null) {
         var4 = new PerChannel();
         var4.messagesQueue = new ArrayDeque();
         var4.queueSize = 0L;
         var4.lastReadTimestamp = TrafficCounter.milliSecondFromNano();
         var4.lastWriteTimestamp = var4.lastReadTimestamp;
         this.channelQueues.put(var3, var4);
      }

      return var4;
   }

   private void sendAllValid(ChannelHandlerContext var1, PerChannel var2, long var3) {
      synchronized(var2){}

      label419: {
         Throwable var10000;
         boolean var10001;
         label420: {
            ToSend var7;
            try {
               var7 = (ToSend)var2.messagesQueue.pollFirst();
            } catch (Throwable var48) {
               var10000 = var48;
               var10001 = false;
               break label420;
            }

            while(var7 != null) {
               try {
                  if (var7.relativeTimeAction <= var3) {
                     long var5 = var7.size;
                     this.trafficCounter.bytesRealWriteFlowControl(var5);
                     var2.queueSize -= var5;
                     this.queuesSize.addAndGet(-var5);
                     var1.write(var7.toSend, var7.promise);
                     var2.lastWriteTimestamp = var3;
                     var7 = (ToSend)var2.messagesQueue.pollFirst();
                     continue;
                  }
               } catch (Throwable var49) {
                  var10000 = var49;
                  var10001 = false;
                  break label420;
               }

               try {
                  var2.messagesQueue.addFirst(var7);
                  break;
               } catch (Throwable var47) {
                  var10000 = var47;
                  var10001 = false;
                  break label420;
               }
            }

            try {
               if (var2.messagesQueue.isEmpty()) {
                  this.releaseWriteSuspended(var1);
               }
            } catch (Throwable var46) {
               var10000 = var46;
               var10001 = false;
               break label420;
            }

            label395:
            try {
               break label419;
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label395;
            }
         }

         while(true) {
            Throwable var50 = var10000;

            try {
               throw var50;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               continue;
            }
         }
      }

      var1.flush();
   }

   long checkWaitReadTime(ChannelHandlerContext var1, long var2, long var4) {
      int var6 = var1.channel().hashCode();
      PerChannel var9 = (PerChannel)this.channelQueues.get(var6);
      long var7 = var2;
      if (var9 != null) {
         var7 = var2;
         if (var2 > this.maxTime) {
            var7 = var2;
            if (var4 + var2 - var9.lastReadTimestamp > this.maxTime) {
               var7 = this.maxTime;
            }
         }
      }

      return var7;
   }

   void createGlobalTrafficCounter(ScheduledExecutorService var1) {
      Objects.requireNonNull(var1, "executor");
      TrafficCounter var2 = new TrafficCounter(this, var1, "GlobalTC", this.checkInterval);
      this.setTrafficCounter(var2);
      var2.start();
   }

   public long getMaxGlobalWriteSize() {
      return this.maxGlobalWriteSize;
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.getOrSetPerChannel(var1);
      super.handlerAdded(var1);
   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      Channel var6 = var1.channel();
      int var2 = var6.hashCode();
      PerChannel var5 = (PerChannel)this.channelQueues.remove(var2);
      if (var5 != null) {
         label481: {
            synchronized(var5){}

            Throwable var10000;
            boolean var10001;
            label474: {
               label480: {
                  Iterator var7;
                  ToSend var51;
                  label472: {
                     try {
                        if (!var6.isActive()) {
                           break label472;
                        }

                        var7 = var5.messagesQueue.iterator();
                     } catch (Throwable var49) {
                        var10000 = var49;
                        var10001 = false;
                        break label474;
                     }

                     while(true) {
                        try {
                           if (!var7.hasNext()) {
                              break label480;
                           }

                           var51 = (ToSend)var7.next();
                           long var3 = this.calculateSize(var51.toSend);
                           this.trafficCounter.bytesRealWriteFlowControl(var3);
                           var5.queueSize -= var3;
                           this.queuesSize.addAndGet(-var3);
                           var1.write(var51.toSend, var51.promise);
                        } catch (Throwable var47) {
                           var10000 = var47;
                           var10001 = false;
                           break label474;
                        }
                     }
                  }

                  try {
                     this.queuesSize.addAndGet(-var5.queueSize);
                     var7 = var5.messagesQueue.iterator();
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label474;
                  }

                  label466:
                  while(true) {
                     try {
                        do {
                           if (!var7.hasNext()) {
                              break label466;
                           }

                           var51 = (ToSend)var7.next();
                        } while(!(var51.toSend instanceof ByteBuf));

                        ((ByteBuf)var51.toSend).release();
                     } catch (Throwable var48) {
                        var10000 = var48;
                        var10001 = false;
                        break label474;
                     }
                  }
               }

               label449:
               try {
                  var5.messagesQueue.clear();
                  break label481;
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label449;
               }
            }

            while(true) {
               Throwable var50 = var10000;

               try {
                  throw var50;
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  continue;
               }
            }
         }
      }

      this.releaseWriteSuspended(var1);
      this.releaseReadSuspended(var1);
      super.handlerRemoved(var1);
   }

   void informReadOperation(ChannelHandlerContext var1, long var2) {
      int var4 = var1.channel().hashCode();
      PerChannel var5 = (PerChannel)this.channelQueues.get(var4);
      if (var5 != null) {
         var5.lastReadTimestamp = var2;
      }

   }

   public long queuesSize() {
      return this.queuesSize.get();
   }

   public final void release() {
      this.trafficCounter.stop();
   }

   public void setMaxGlobalWriteSize(long var1) {
      this.maxGlobalWriteSize = var1;
   }

   void submitWrite(ChannelHandlerContext var1, Object var2, long var3, long var5, long var7, ChannelPromise var9) {
      int var10 = var1.channel().hashCode();
      PerChannel var12 = (PerChannel)this.channelQueues.get(var10);
      PerChannel var11 = var12;
      if (var12 == null) {
         var11 = this.getOrSetPerChannel(var1);
      }

      boolean var44;
      ToSend var45;
      label407: {
         Throwable var10000;
         boolean var10001;
         label410: {
            synchronized(var11){}
            if (var5 == 0L) {
               try {
                  if (var11.messagesQueue.isEmpty()) {
                     this.trafficCounter.bytesRealWriteFlowControl(var3);
                     var1.write(var2, var9);
                     var11.lastWriteTimestamp = var7;
                     return;
                  }
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label410;
               }
            }

            try {
               if (var5 > this.maxTime && var7 + var5 - var11.lastWriteTimestamp > this.maxTime) {
                  var5 = this.maxTime;
               }
            } catch (Throwable var41) {
               var10000 = var41;
               var10001 = false;
               break label410;
            }

            label388: {
               label387: {
                  try {
                     var45 = new ToSend(var5 + var7, var2, var3, var9);
                     var11.messagesQueue.addLast(var45);
                     var11.queueSize += var3;
                     this.queuesSize.addAndGet(var3);
                     this.checkWriteSuspend(var1, var5, var11.queueSize);
                     if (this.queuesSize.get() > this.maxGlobalWriteSize) {
                        break label387;
                     }
                  } catch (Throwable var40) {
                     var10000 = var40;
                     var10001 = false;
                     break label410;
                  }

                  var44 = false;
                  break label388;
               }

               var44 = true;
            }

            label381:
            try {
               break label407;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               break label381;
            }
         }

         while(true) {
            Throwable var43 = var10000;

            try {
               throw var43;
            } catch (Throwable var38) {
               var10000 = var38;
               var10001 = false;
               continue;
            }
         }
      }

      if (var44) {
         this.setUserDefinedWritability(var1, false);
      }

      var3 = var45.relativeTimeAction;
      var1.executor().schedule(new Runnable(this, var1, var11, var3) {
         final GlobalTrafficShapingHandler this$0;
         final ChannelHandlerContext val$ctx;
         final PerChannel val$forSchedule;
         final long val$futureNow;

         {
            this.this$0 = var1;
            this.val$ctx = var2;
            this.val$forSchedule = var3;
            this.val$futureNow = var4;
         }

         public void run() {
            this.this$0.sendAllValid(this.val$ctx, this.val$forSchedule, this.val$futureNow);
         }
      }, var5, TimeUnit.MILLISECONDS);
   }

   protected int userDefinedWritabilityIndex() {
      return 2;
   }

   private static final class PerChannel {
      long lastReadTimestamp;
      long lastWriteTimestamp;
      ArrayDeque<ToSend> messagesQueue;
      long queueSize;

      private PerChannel() {
      }

      // $FF: synthetic method
      PerChannel(Object var1) {
         this();
      }
   }

   private static final class ToSend {
      final ChannelPromise promise;
      final long relativeTimeAction;
      final long size;
      final Object toSend;

      private ToSend(long var1, Object var3, long var4, ChannelPromise var6) {
         this.relativeTimeAction = var1;
         this.toSend = var3;
         this.size = var4;
         this.promise = var6;
      }

      // $FF: synthetic method
      ToSend(long var1, Object var3, long var4, ChannelPromise var6, Object var7) {
         this(var1, var3, var4, var6);
      }
   }
}
