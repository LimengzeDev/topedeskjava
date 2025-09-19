package io.netty.handler.traffic;

import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.Attribute;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.AbstractCollection;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

@ChannelHandler.Sharable
public class GlobalChannelTrafficShapingHandler extends AbstractTrafficShapingHandler {
   private static final float DEFAULT_ACCELERATION = -0.1F;
   private static final float DEFAULT_DEVIATION = 0.1F;
   private static final float DEFAULT_SLOWDOWN = 0.4F;
   private static final float MAX_DEVIATION = 0.4F;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(GlobalChannelTrafficShapingHandler.class);
   private volatile float accelerationFactor;
   final ConcurrentMap<Integer, PerChannel> channelQueues = PlatformDependent.newConcurrentHashMap();
   private final AtomicLong cumulativeReadBytes = new AtomicLong();
   private final AtomicLong cumulativeWrittenBytes = new AtomicLong();
   private volatile float maxDeviation;
   volatile long maxGlobalWriteSize = 419430400L;
   private final AtomicLong queuesSize = new AtomicLong();
   private volatile long readChannelLimit;
   private volatile boolean readDeviationActive;
   private volatile float slowDownFactor;
   private volatile long writeChannelLimit;
   private volatile boolean writeDeviationActive;

   public GlobalChannelTrafficShapingHandler(ScheduledExecutorService var1) {
      this.createGlobalTrafficCounter(var1);
   }

   public GlobalChannelTrafficShapingHandler(ScheduledExecutorService var1, long var2) {
      super(var2);
      this.createGlobalTrafficCounter(var1);
   }

   public GlobalChannelTrafficShapingHandler(ScheduledExecutorService var1, long var2, long var4, long var6, long var8) {
      super(var2, var4);
      this.writeChannelLimit = var6;
      this.readChannelLimit = var8;
      this.createGlobalTrafficCounter(var1);
   }

   public GlobalChannelTrafficShapingHandler(ScheduledExecutorService var1, long var2, long var4, long var6, long var8, long var10) {
      super(var2, var4, var10);
      this.writeChannelLimit = var6;
      this.readChannelLimit = var8;
      this.createGlobalTrafficCounter(var1);
   }

   public GlobalChannelTrafficShapingHandler(ScheduledExecutorService var1, long var2, long var4, long var6, long var8, long var10, long var12) {
      super(var2, var4, var10, var12);
      this.createGlobalTrafficCounter(var1);
      this.writeChannelLimit = var6;
      this.readChannelLimit = var8;
   }

   private long computeBalancedWait(float var1, float var2, long var3) {
      if (var2 == 0.0F) {
         return var3;
      } else {
         var1 /= var2;
         long var5;
         if (var1 > this.maxDeviation) {
            if (var1 < 1.0F - this.maxDeviation) {
               return var3;
            }

            var2 = this.slowDownFactor;
            var1 = var2;
            var5 = var3;
            if (var3 < 10L) {
               var5 = 10L;
               var1 = var2;
            }
         } else {
            var1 = this.accelerationFactor;
            var5 = var3;
         }

         return (long)((float)var5 * var1);
      }
   }

   private void computeDeviationCumulativeBytes() {
      Iterator var20 = this.channelQueues.values().iterator();
      long var12 = Long.MAX_VALUE;
      long var8 = 0L;
      long var2 = 0L;
      long var4 = Long.MAX_VALUE;

      while(var20.hasNext()) {
         PerChannel var21 = (PerChannel)var20.next();
         long var14 = var21.channelTrafficCounter.cumulativeWrittenBytes();
         long var6 = var8;
         if (var8 < var14) {
            var6 = var14;
         }

         long var10 = var12;
         if (var12 > var14) {
            var10 = var14;
         }

         var14 = var21.channelTrafficCounter.cumulativeReadBytes();
         long var16 = var2;
         if (var2 < var14) {
            var16 = var14;
         }

         var12 = var10;
         var8 = var6;
         var2 = var16;
         if (var4 > var14) {
            var4 = var14;
            var12 = var10;
            var8 = var6;
            var2 = var16;
         }
      }

      int var1 = this.channelQueues.size();
      boolean var19 = false;
      boolean var22;
      if (var1 > 1) {
         var22 = true;
      } else {
         var22 = false;
      }

      boolean var18;
      if (var22 && var4 < var2 / 2L) {
         var18 = true;
      } else {
         var18 = false;
      }

      this.readDeviationActive = var18;
      var18 = var19;
      if (var22) {
         var18 = var19;
         if (var12 < var8 / 2L) {
            var18 = true;
         }
      }

      this.writeDeviationActive = var18;
      this.cumulativeWrittenBytes.set(var8);
      this.cumulativeReadBytes.set(var2);
   }

   private PerChannel getOrSetPerChannel(ChannelHandlerContext var1) {
      Integer var4 = var1.channel().hashCode();
      PerChannel var3 = (PerChannel)this.channelQueues.get(var4);
      PerChannel var2 = var3;
      if (var3 == null) {
         var2 = new PerChannel();
         var2.messagesQueue = new ArrayDeque();
         StringBuilder var5 = new StringBuilder();
         var5.append("ChannelTC");
         var5.append(var1.channel().hashCode());
         var2.channelTrafficCounter = new TrafficCounter(this, (ScheduledExecutorService)null, var5.toString(), this.checkInterval);
         var2.queueSize = 0L;
         var2.lastReadTimestamp = TrafficCounter.milliSecondFromNano();
         var2.lastWriteTimestamp = var2.lastReadTimestamp;
         this.channelQueues.put(var4, var2);
      }

      return var2;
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
                     var2.channelTrafficCounter.bytesRealWriteFlowControl(var5);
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

   public float accelerationFactor() {
      return this.accelerationFactor;
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      long var10 = this.calculateSize(var2);
      long var14 = TrafficCounter.milliSecondFromNano();
      long var6 = 0L;
      if (var10 > 0L) {
         long var8 = this.trafficCounter.readTimeToWait(var10, this.getReadLimit(), this.maxTime, var14);
         int var3 = var1.channel().hashCode();
         PerChannel var16 = (PerChannel)this.channelQueues.get(var3);
         long var4 = var6;
         if (var16 != null) {
            var10 = var16.channelTrafficCounter.readTimeToWait(var10, this.readChannelLimit, this.maxTime, var14);
            if (this.readDeviationActive) {
               var4 = var16.channelTrafficCounter.cumulativeReadBytes();
               long var12 = this.cumulativeReadBytes.get();
               if (var4 <= 0L) {
                  var4 = var6;
               }

               var6 = var12;
               if (var12 < var4) {
                  var6 = var4;
               }

               var4 = this.computeBalancedWait((float)var4, (float)var6, var10);
            } else {
               var4 = var10;
            }
         }

         var6 = var4;
         if (var4 < var8) {
            var6 = var8;
         }

         var4 = this.checkWaitReadTime(var1, var6, var14);
         if (var4 >= 10L) {
            Channel var21 = var1.channel();
            ChannelConfig var18 = var21.config();
            InternalLogger var19 = logger;
            if (var19.isDebugEnabled()) {
               StringBuilder var17 = new StringBuilder();
               var17.append("Read Suspend: ");
               var17.append(var4);
               var17.append(':');
               var17.append(var18.isAutoRead());
               var17.append(':');
               var17.append(isHandlerActive(var1));
               var19.debug(var17.toString());
            }

            if (var18.isAutoRead() && isHandlerActive(var1)) {
               var18.setAutoRead(false);
               var21.attr(READ_SUSPENDED).set(true);
               Attribute var20 = var21.attr(REOPEN_TASK);
               Runnable var23 = (Runnable)var20.get();
               Object var22 = var23;
               if (var23 == null) {
                  var22 = new AbstractTrafficShapingHandler.ReopenReadTimerTask(var1);
                  var20.set(var22);
               }

               var1.executor().schedule((Runnable)var22, var4, TimeUnit.MILLISECONDS);
               if (var19.isDebugEnabled()) {
                  StringBuilder var24 = new StringBuilder();
                  var24.append("Suspend final status => ");
                  var24.append(var18.isAutoRead());
                  var24.append(':');
                  var24.append(isHandlerActive(var1));
                  var24.append(" will reopened at: ");
                  var24.append(var4);
                  var19.debug(var24.toString());
               }
            }
         }
      }

      this.informReadOperation(var1, var14);
      var1.fireChannelRead(var2);
   }

   public Collection<TrafficCounter> channelTrafficCounters() {
      return new AbstractCollection<TrafficCounter>(this) {
         final GlobalChannelTrafficShapingHandler this$0;

         {
            this.this$0 = var1;
         }

         public Iterator<TrafficCounter> iterator() {
            return new Iterator<TrafficCounter>(this) {
               final Iterator<PerChannel> iter;
               final <undefinedtype> this$1;

               {
                  this.this$1 = var1;
                  this.iter = var1.this$0.channelQueues.values().iterator();
               }

               public boolean hasNext() {
                  return this.iter.hasNext();
               }

               public TrafficCounter next() {
                  return ((PerChannel)this.iter.next()).channelTrafficCounter;
               }

               public void remove() {
                  throw new UnsupportedOperationException();
               }
            };
         }

         public int size() {
            return this.this$0.channelQueues.size();
         }
      };
   }

   protected long checkWaitReadTime(ChannelHandlerContext var1, long var2, long var4) {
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

   public void configureChannel(long var1, long var3) {
      this.writeChannelLimit = var1;
      this.readChannelLimit = var3;
      var1 = TrafficCounter.milliSecondFromNano();
      Iterator var5 = this.channelQueues.values().iterator();

      while(var5.hasNext()) {
         ((PerChannel)var5.next()).channelTrafficCounter.resetAccounting(var1);
      }

   }

   void createGlobalTrafficCounter(ScheduledExecutorService var1) {
      this.setMaxDeviation(0.1F, 0.4F, -0.1F);
      if (var1 != null) {
         GlobalChannelTrafficCounter var2 = new GlobalChannelTrafficCounter(this, var1, "GlobalChannelTC", this.checkInterval);
         this.setTrafficCounter(var2);
         var2.start();
      } else {
         throw new IllegalArgumentException("Executor must not be null");
      }
   }

   protected void doAccounting(TrafficCounter var1) {
      this.computeDeviationCumulativeBytes();
      super.doAccounting(var1);
   }

   public long getMaxGlobalWriteSize() {
      return this.maxGlobalWriteSize;
   }

   public long getReadChannelLimit() {
      return this.readChannelLimit;
   }

   public long getWriteChannelLimit() {
      return this.writeChannelLimit;
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.getOrSetPerChannel(var1);
      this.trafficCounter.resetCumulativeTime();
      super.handlerAdded(var1);
   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      this.trafficCounter.resetCumulativeTime();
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
                  label472: {
                     Iterator var7;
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

                           ToSend var51 = (ToSend)var7.next();
                           long var3 = this.calculateSize(var51.toSend);
                           this.trafficCounter.bytesRealWriteFlowControl(var3);
                           var5.channelTrafficCounter.bytesRealWriteFlowControl(var3);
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

                  Iterator var52;
                  try {
                     this.queuesSize.addAndGet(-var5.queueSize);
                     var52 = var5.messagesQueue.iterator();
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label474;
                  }

                  label466:
                  while(true) {
                     try {
                        ToSend var53;
                        do {
                           if (!var52.hasNext()) {
                              break label466;
                           }

                           var53 = (ToSend)var52.next();
                        } while(!(var53.toSend instanceof ByteBuf));

                        ((ByteBuf)var53.toSend).release();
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

   protected void informReadOperation(ChannelHandlerContext var1, long var2) {
      int var4 = var1.channel().hashCode();
      PerChannel var5 = (PerChannel)this.channelQueues.get(var4);
      if (var5 != null) {
         var5.lastReadTimestamp = var2;
      }

   }

   public float maxDeviation() {
      return this.maxDeviation;
   }

   protected long maximumCumulativeReadBytes() {
      return this.cumulativeReadBytes.get();
   }

   protected long maximumCumulativeWrittenBytes() {
      return this.cumulativeWrittenBytes.get();
   }

   public long queuesSize() {
      return this.queuesSize.get();
   }

   public final void release() {
      this.trafficCounter.stop();
   }

   public void setMaxDeviation(float var1, float var2, float var3) {
      if (!(var1 > 0.4F)) {
         if (!(var2 < 0.0F)) {
            if (!(var3 > 0.0F)) {
               this.maxDeviation = var1;
               this.accelerationFactor = var3 + 1.0F;
               this.slowDownFactor = var2 + 1.0F;
            } else {
               throw new IllegalArgumentException("accelerationFactor must be <= 0");
            }
         } else {
            throw new IllegalArgumentException("slowDownFactor must be >= 0");
         }
      } else {
         throw new IllegalArgumentException("maxDeviation must be <= 0.4");
      }
   }

   public void setMaxGlobalWriteSize(long var1) {
      if (var1 > 0L) {
         this.maxGlobalWriteSize = var1;
      } else {
         throw new IllegalArgumentException("maxGlobalWriteSize must be positive");
      }
   }

   public void setReadChannelLimit(long var1) {
      this.readChannelLimit = var1;
      var1 = TrafficCounter.milliSecondFromNano();
      Iterator var3 = this.channelQueues.values().iterator();

      while(var3.hasNext()) {
         ((PerChannel)var3.next()).channelTrafficCounter.resetAccounting(var1);
      }

   }

   public void setWriteChannelLimit(long var1) {
      this.writeChannelLimit = var1;
      var1 = TrafficCounter.milliSecondFromNano();
      Iterator var3 = this.channelQueues.values().iterator();

      while(var3.hasNext()) {
         ((PerChannel)var3.next()).channelTrafficCounter.resetAccounting(var1);
      }

   }

   public float slowDownFactor() {
      return this.slowDownFactor;
   }

   protected void submitWrite(ChannelHandlerContext var1, Object var2, long var3, long var5, long var7, ChannelPromise var9) {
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
                     var11.channelTrafficCounter.bytesRealWriteFlowControl(var3);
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
         final GlobalChannelTrafficShapingHandler this$0;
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

   public String toString() {
      StringBuilder var1 = new StringBuilder(340);
      var1.append(super.toString());
      var1.append(" Write Channel Limit: ");
      var1.append(this.writeChannelLimit);
      var1.append(" Read Channel Limit: ");
      var1.append(this.readChannelLimit);
      return var1.toString();
   }

   protected int userDefinedWritabilityIndex() {
      return 3;
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      long var17 = this.calculateSize(var2);
      long var15 = TrafficCounter.milliSecondFromNano();
      long var7 = 0L;
      if (var17 > 0L) {
         long var9 = this.trafficCounter.writeTimeToWait(var17, this.getWriteLimit(), this.maxTime, var15);
         int var4 = var1.channel().hashCode();
         PerChannel var19 = (PerChannel)this.channelQueues.get(var4);
         long var5 = var7;
         if (var19 != null) {
            long var11 = var19.channelTrafficCounter.writeTimeToWait(var17, this.writeChannelLimit, this.maxTime, var15);
            if (this.writeDeviationActive) {
               var5 = var19.channelTrafficCounter.cumulativeWrittenBytes();
               long var13 = this.cumulativeWrittenBytes.get();
               if (var5 <= 0L) {
                  var5 = var7;
               }

               if (var13 < var5) {
                  var7 = var5;
               } else {
                  var7 = var13;
               }

               var5 = this.computeBalancedWait((float)var5, (float)var7, var11);
            } else {
               var5 = var11;
            }
         }

         if (var5 < var9) {
            var5 = var9;
         }

         if (var5 >= 10L) {
            InternalLogger var20 = logger;
            if (var20.isDebugEnabled()) {
               StringBuilder var21 = new StringBuilder();
               var21.append("Write suspend: ");
               var21.append(var5);
               var21.append(':');
               var21.append(var1.channel().config().isAutoRead());
               var21.append(':');
               var21.append(isHandlerActive(var1));
               var20.debug(var21.toString());
            }

            this.submitWrite(var1, var2, var17, var5, var15, var3);
            return;
         }
      }

      this.submitWrite(var1, var2, var17, 0L, var15, var3);
   }

   static final class PerChannel {
      TrafficCounter channelTrafficCounter;
      long lastReadTimestamp;
      long lastWriteTimestamp;
      ArrayDeque<ToSend> messagesQueue;
      long queueSize;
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
