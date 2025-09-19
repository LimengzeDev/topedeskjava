package io.netty.handler.traffic;

import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class GlobalChannelTrafficCounter extends TrafficCounter {
   public GlobalChannelTrafficCounter(GlobalChannelTrafficShapingHandler var1, ScheduledExecutorService var2, String var3, long var4) {
      super(var1, var2, var3, var4);
      if (var2 == null) {
         throw new IllegalArgumentException("Executor must not be null");
      }
   }

   public void resetCumulativeTime() {
      Iterator var1 = ((GlobalChannelTrafficShapingHandler)this.trafficShapingHandler).channelQueues.values().iterator();

      while(var1.hasNext()) {
         ((GlobalChannelTrafficShapingHandler.PerChannel)var1.next()).channelTrafficCounter.resetCumulativeTime();
      }

      super.resetCumulativeTime();
   }

   public void start() {
      synchronized(this){}

      Throwable var10000;
      label132: {
         boolean var1;
         boolean var10001;
         try {
            var1 = this.monitorActive;
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label132;
         }

         if (var1) {
            return;
         }

         long var2;
         try {
            this.lastTime.set(milliSecondFromNano());
            var2 = this.checkInterval.get();
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label132;
         }

         if (var2 > 0L) {
            try {
               this.monitorActive = true;
               MixedTrafficMonitoringTask var17 = new MixedTrafficMonitoringTask((GlobalChannelTrafficShapingHandler)this.trafficShapingHandler, this);
               this.monitor = var17;
               this.scheduledFuture = this.executor.schedule(this.monitor, var2, TimeUnit.MILLISECONDS);
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label132;
            }
         }

         return;
      }

      Throwable var4 = var10000;
      throw var4;
   }

   public void stop() {
      synchronized(this){}

      Throwable var10000;
      label90: {
         boolean var1;
         boolean var10001;
         try {
            var1 = this.monitorActive;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label90;
         }

         if (!var1) {
            return;
         }

         label81:
         try {
            this.monitorActive = false;
            this.resetAccounting(milliSecondFromNano());
            this.trafficShapingHandler.doAccounting(this);
            if (this.scheduledFuture != null) {
               this.scheduledFuture.cancel(true);
            }

            return;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label81;
         }
      }

      Throwable var2 = var10000;
      throw var2;
   }

   private static class MixedTrafficMonitoringTask implements Runnable {
      private final TrafficCounter counter;
      private final GlobalChannelTrafficShapingHandler trafficShapingHandler1;

      MixedTrafficMonitoringTask(GlobalChannelTrafficShapingHandler var1, TrafficCounter var2) {
         this.trafficShapingHandler1 = var1;
         this.counter = var2;
      }

      public void run() {
         if (this.counter.monitorActive) {
            long var1 = TrafficCounter.milliSecondFromNano();
            this.counter.resetAccounting(var1);
            Iterator var3 = this.trafficShapingHandler1.channelQueues.values().iterator();

            while(var3.hasNext()) {
               ((GlobalChannelTrafficShapingHandler.PerChannel)var3.next()).channelTrafficCounter.resetAccounting(var1);
            }

            this.trafficShapingHandler1.doAccounting(this.counter);
            TrafficCounter var4 = this.counter;
            var4.scheduledFuture = var4.executor.schedule(this, this.counter.checkInterval.get(), TimeUnit.MILLISECONDS);
         }
      }
   }
}
