package io.netty.handler.traffic;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.util.Attribute;
import io.netty.util.AttributeKey;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.concurrent.TimeUnit;

public abstract class AbstractTrafficShapingHandler extends ChannelDuplexHandler {
   static final int CHANNEL_DEFAULT_USER_DEFINED_WRITABILITY_INDEX = 1;
   public static final long DEFAULT_CHECK_INTERVAL = 1000L;
   static final long DEFAULT_MAX_SIZE = 4194304L;
   public static final long DEFAULT_MAX_TIME = 15000L;
   static final int GLOBALCHANNEL_DEFAULT_USER_DEFINED_WRITABILITY_INDEX = 3;
   static final int GLOBAL_DEFAULT_USER_DEFINED_WRITABILITY_INDEX = 2;
   static final long MINIMAL_WAIT = 10L;
   static final AttributeKey<Boolean> READ_SUSPENDED;
   static final AttributeKey<Runnable> REOPEN_TASK;
   private static final InternalLogger logger;
   protected volatile long checkInterval;
   protected volatile long maxTime;
   volatile long maxWriteDelay;
   volatile long maxWriteSize;
   private volatile long readLimit;
   protected TrafficCounter trafficCounter;
   final int userDefinedWritabilityIndex;
   private volatile long writeLimit;

   static {
      Class var0 = AbstractTrafficShapingHandler.class;
      logger = InternalLoggerFactory.getInstance(var0);
      StringBuilder var1 = new StringBuilder();
      var1.append(var0.getName());
      var1.append(".READ_SUSPENDED");
      READ_SUSPENDED = AttributeKey.valueOf(var1.toString());
      var1 = new StringBuilder();
      var1.append(var0.getName());
      var1.append(".REOPEN_TASK");
      REOPEN_TASK = AttributeKey.valueOf(var1.toString());
   }

   protected AbstractTrafficShapingHandler() {
      this(0L, 0L, 1000L, 15000L);
   }

   protected AbstractTrafficShapingHandler(long var1) {
      this(0L, 0L, var1, 15000L);
   }

   protected AbstractTrafficShapingHandler(long var1, long var3) {
      this(var1, var3, 1000L, 15000L);
   }

   protected AbstractTrafficShapingHandler(long var1, long var3, long var5) {
      this(var1, var3, var5, 15000L);
   }

   protected AbstractTrafficShapingHandler(long var1, long var3, long var5, long var7) {
      this.maxTime = 15000L;
      this.checkInterval = 1000L;
      this.maxWriteDelay = 4000L;
      this.maxWriteSize = 4194304L;
      if (var7 > 0L) {
         this.userDefinedWritabilityIndex = this.userDefinedWritabilityIndex();
         this.writeLimit = var1;
         this.readLimit = var3;
         this.checkInterval = var5;
         this.maxTime = var7;
      } else {
         throw new IllegalArgumentException("maxTime must be positive");
      }
   }

   protected static boolean isHandlerActive(ChannelHandlerContext var0) {
      Boolean var2 = (Boolean)var0.channel().attr(READ_SUSPENDED).get();
      boolean var1;
      if (var2 != null && !Boolean.FALSE.equals(var2)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected long calculateSize(Object var1) {
      int var2;
      if (var1 instanceof ByteBuf) {
         var2 = ((ByteBuf)var1).readableBytes();
      } else {
         if (!(var1 instanceof ByteBufHolder)) {
            return -1L;
         }

         var2 = ((ByteBufHolder)var1).content().readableBytes();
      }

      return (long)var2;
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      long var5 = this.calculateSize(var2);
      long var3 = TrafficCounter.milliSecondFromNano();
      if (var5 > 0L) {
         var5 = this.checkWaitReadTime(var1, this.trafficCounter.readTimeToWait(var5, this.readLimit, this.maxTime, var3), var3);
         if (var5 >= 10L) {
            Channel var8 = var1.channel();
            ChannelConfig var10 = var8.config();
            InternalLogger var9 = logger;
            StringBuilder var7;
            if (var9.isDebugEnabled()) {
               var7 = new StringBuilder();
               var7.append("Read suspend: ");
               var7.append(var5);
               var7.append(':');
               var7.append(var10.isAutoRead());
               var7.append(':');
               var7.append(isHandlerActive(var1));
               var9.debug(var7.toString());
            }

            if (var10.isAutoRead() && isHandlerActive(var1)) {
               var10.setAutoRead(false);
               var8.attr(READ_SUSPENDED).set(true);
               Attribute var11 = var8.attr(REOPEN_TASK);
               Runnable var13 = (Runnable)var11.get();
               Object var12 = var13;
               if (var13 == null) {
                  var12 = new ReopenReadTimerTask(var1);
                  var11.set(var12);
               }

               var1.executor().schedule((Runnable)var12, var5, TimeUnit.MILLISECONDS);
               if (var9.isDebugEnabled()) {
                  var7 = new StringBuilder();
                  var7.append("Suspend final status => ");
                  var7.append(var10.isAutoRead());
                  var7.append(':');
                  var7.append(isHandlerActive(var1));
                  var7.append(" will reopened at: ");
                  var7.append(var5);
                  var9.debug(var7.toString());
               }
            }
         }
      }

      this.informReadOperation(var1, var3);
      var1.fireChannelRead(var2);
   }

   public void channelRegistered(ChannelHandlerContext var1) throws Exception {
      this.setUserDefinedWritability(var1, true);
      super.channelRegistered(var1);
   }

   long checkWaitReadTime(ChannelHandlerContext var1, long var2, long var4) {
      return var2;
   }

   void checkWriteSuspend(ChannelHandlerContext var1, long var2, long var4) {
      if (var4 > this.maxWriteSize || var2 > this.maxWriteDelay) {
         this.setUserDefinedWritability(var1, false);
      }

   }

   public void configure(long var1) {
      this.checkInterval = var1;
      TrafficCounter var3 = this.trafficCounter;
      if (var3 != null) {
         var3.configure(this.checkInterval);
      }

   }

   public void configure(long var1, long var3) {
      this.writeLimit = var1;
      this.readLimit = var3;
      TrafficCounter var5 = this.trafficCounter;
      if (var5 != null) {
         var5.resetAccounting(TrafficCounter.milliSecondFromNano());
      }

   }

   public void configure(long var1, long var3, long var5) {
      this.configure(var1, var3);
      this.configure(var5);
   }

   protected void doAccounting(TrafficCounter var1) {
   }

   public long getCheckInterval() {
      return this.checkInterval;
   }

   public long getMaxTimeWait() {
      return this.maxTime;
   }

   public long getMaxWriteDelay() {
      return this.maxWriteDelay;
   }

   public long getMaxWriteSize() {
      return this.maxWriteSize;
   }

   public long getReadLimit() {
      return this.readLimit;
   }

   public long getWriteLimit() {
      return this.writeLimit;
   }

   void informReadOperation(ChannelHandlerContext var1, long var2) {
   }

   public void read(ChannelHandlerContext var1) {
      if (isHandlerActive(var1)) {
         var1.read();
      }

   }

   void releaseReadSuspended(ChannelHandlerContext var1) {
      Channel var2 = var1.channel();
      var2.attr(READ_SUSPENDED).set(false);
      var2.config().setAutoRead(true);
   }

   void releaseWriteSuspended(ChannelHandlerContext var1) {
      this.setUserDefinedWritability(var1, true);
   }

   public void setCheckInterval(long var1) {
      this.checkInterval = var1;
      TrafficCounter var3 = this.trafficCounter;
      if (var3 != null) {
         var3.configure(var1);
      }

   }

   public void setMaxTimeWait(long var1) {
      if (var1 > 0L) {
         this.maxTime = var1;
      } else {
         throw new IllegalArgumentException("maxTime must be positive");
      }
   }

   public void setMaxWriteDelay(long var1) {
      if (var1 > 0L) {
         this.maxWriteDelay = var1;
      } else {
         throw new IllegalArgumentException("maxWriteDelay must be positive");
      }
   }

   public void setMaxWriteSize(long var1) {
      this.maxWriteSize = var1;
   }

   public void setReadLimit(long var1) {
      this.readLimit = var1;
      TrafficCounter var3 = this.trafficCounter;
      if (var3 != null) {
         var3.resetAccounting(TrafficCounter.milliSecondFromNano());
      }

   }

   void setTrafficCounter(TrafficCounter var1) {
      this.trafficCounter = var1;
   }

   void setUserDefinedWritability(ChannelHandlerContext var1, boolean var2) {
      ChannelOutboundBuffer var3 = var1.channel().unsafe().outboundBuffer();
      if (var3 != null) {
         var3.setUserDefinedWritability(this.userDefinedWritabilityIndex, var2);
      }

   }

   public void setWriteLimit(long var1) {
      this.writeLimit = var1;
      TrafficCounter var3 = this.trafficCounter;
      if (var3 != null) {
         var3.resetAccounting(TrafficCounter.milliSecondFromNano());
      }

   }

   abstract void submitWrite(ChannelHandlerContext var1, Object var2, long var3, long var5, long var7, ChannelPromise var9);

   @Deprecated
   protected void submitWrite(ChannelHandlerContext var1, Object var2, long var3, ChannelPromise var5) {
      this.submitWrite(var1, var2, this.calculateSize(var2), var3, TrafficCounter.milliSecondFromNano(), var5);
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder(290);
      var2.append("TrafficShaping with Write Limit: ");
      var2.append(this.writeLimit);
      var2.append(" Read Limit: ");
      var2.append(this.readLimit);
      var2.append(" CheckInterval: ");
      var2.append(this.checkInterval);
      var2.append(" maxDelay: ");
      var2.append(this.maxWriteDelay);
      var2.append(" maxSize: ");
      var2.append(this.maxWriteSize);
      var2.append(" and Counter: ");
      TrafficCounter var1 = this.trafficCounter;
      if (var1 != null) {
         var2.append(var1);
      } else {
         var2.append("none");
      }

      return var2.toString();
   }

   public TrafficCounter trafficCounter() {
      return this.trafficCounter;
   }

   protected int userDefinedWritabilityIndex() {
      return 1;
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      long var4 = this.calculateSize(var2);
      long var6 = TrafficCounter.milliSecondFromNano();
      if (var4 > 0L) {
         long var8 = this.trafficCounter.writeTimeToWait(var4, this.writeLimit, this.maxTime, var6);
         if (var8 >= 10L) {
            InternalLogger var10 = logger;
            if (var10.isDebugEnabled()) {
               StringBuilder var11 = new StringBuilder();
               var11.append("Write suspend: ");
               var11.append(var8);
               var11.append(':');
               var11.append(var1.channel().config().isAutoRead());
               var11.append(':');
               var11.append(isHandlerActive(var1));
               var10.debug(var11.toString());
            }

            this.submitWrite(var1, var2, var4, var8, var6, var3);
            return;
         }
      }

      this.submitWrite(var1, var2, var4, 0L, var6, var3);
   }

   static final class ReopenReadTimerTask implements Runnable {
      final ChannelHandlerContext ctx;

      ReopenReadTimerTask(ChannelHandlerContext var1) {
         this.ctx = var1;
      }

      public void run() {
         Channel var3 = this.ctx.channel();
         ChannelConfig var2 = var3.config();
         boolean var1 = var2.isAutoRead();
         Boolean var4 = false;
         InternalLogger var9;
         StringBuilder var10;
         if (!var1 && AbstractTrafficShapingHandler.isHandlerActive(this.ctx)) {
            if (AbstractTrafficShapingHandler.logger.isDebugEnabled()) {
               var9 = AbstractTrafficShapingHandler.logger;
               var10 = new StringBuilder();
               var10.append("Not unsuspend: ");
               var10.append(var2.isAutoRead());
               var10.append(':');
               var10.append(AbstractTrafficShapingHandler.isHandlerActive(this.ctx));
               var9.debug(var10.toString());
            }

            var3.attr(AbstractTrafficShapingHandler.READ_SUSPENDED).set(var4);
         } else {
            if (AbstractTrafficShapingHandler.logger.isDebugEnabled()) {
               if (var2.isAutoRead() && !AbstractTrafficShapingHandler.isHandlerActive(this.ctx)) {
                  var9 = AbstractTrafficShapingHandler.logger;
                  var10 = new StringBuilder();
                  var10.append("Unsuspend: ");
                  var10.append(var2.isAutoRead());
                  var10.append(':');
                  var10.append(AbstractTrafficShapingHandler.isHandlerActive(this.ctx));
                  var9.debug(var10.toString());
               } else {
                  InternalLogger var6 = AbstractTrafficShapingHandler.logger;
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Normal unsuspend: ");
                  var5.append(var2.isAutoRead());
                  var5.append(':');
                  var5.append(AbstractTrafficShapingHandler.isHandlerActive(this.ctx));
                  var6.debug(var5.toString());
               }
            }

            var3.attr(AbstractTrafficShapingHandler.READ_SUSPENDED).set(var4);
            var2.setAutoRead(true);
            var3.read();
         }

         if (AbstractTrafficShapingHandler.logger.isDebugEnabled()) {
            InternalLogger var8 = AbstractTrafficShapingHandler.logger;
            StringBuilder var7 = new StringBuilder();
            var7.append("Unsuspend final status => ");
            var7.append(var2.isAutoRead());
            var7.append(':');
            var7.append(AbstractTrafficShapingHandler.isHandlerActive(this.ctx));
            var8.debug(var7.toString());
         }

      }
   }
}
