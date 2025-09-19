package io.netty.handler.traffic;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public class TrafficCounter {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(TrafficCounter.class);
   final AtomicLong checkInterval = new AtomicLong(1000L);
   private final AtomicLong cumulativeReadBytes = new AtomicLong();
   private final AtomicLong cumulativeWrittenBytes = new AtomicLong();
   private final AtomicLong currentReadBytes = new AtomicLong();
   private final AtomicLong currentWrittenBytes = new AtomicLong();
   final ScheduledExecutorService executor;
   private long lastCumulativeTime;
   private volatile long lastReadBytes;
   private long lastReadThroughput;
   private volatile long lastReadingTime;
   final AtomicLong lastTime = new AtomicLong();
   private long lastWriteThroughput;
   private volatile long lastWritingTime;
   private volatile long lastWrittenBytes;
   Runnable monitor;
   volatile boolean monitorActive;
   final String name;
   private long readingTime;
   private long realWriteThroughput;
   private final AtomicLong realWrittenBytes = new AtomicLong();
   volatile ScheduledFuture<?> scheduledFuture;
   final AbstractTrafficShapingHandler trafficShapingHandler;
   private long writingTime;

   public TrafficCounter(AbstractTrafficShapingHandler var1, ScheduledExecutorService var2, String var3, long var4) {
      if (var1 != null) {
         Objects.requireNonNull(var3, "name");
         this.trafficShapingHandler = var1;
         this.executor = var2;
         this.name = var3;
         this.init(var4);
      } else {
         throw new IllegalArgumentException("trafficShapingHandler");
      }
   }

   public TrafficCounter(ScheduledExecutorService var1, String var2, long var3) {
      Objects.requireNonNull(var2, "name");
      this.trafficShapingHandler = null;
      this.executor = var1;
      this.name = var2;
      this.init(var3);
   }

   private void init(long var1) {
      this.lastCumulativeTime = System.currentTimeMillis();
      long var3 = milliSecondFromNano();
      this.writingTime = var3;
      this.readingTime = var3;
      this.lastWritingTime = var3;
      this.lastReadingTime = this.writingTime;
      this.configure(var1);
   }

   public static long milliSecondFromNano() {
      return System.nanoTime() / 1000000L;
   }

   void bytesRealWriteFlowControl(long var1) {
      this.realWrittenBytes.addAndGet(var1);
   }

   void bytesRecvFlowControl(long var1) {
      this.currentReadBytes.addAndGet(var1);
      this.cumulativeReadBytes.addAndGet(var1);
   }

   void bytesWriteFlowControl(long var1) {
      this.currentWrittenBytes.addAndGet(var1);
      this.cumulativeWrittenBytes.addAndGet(var1);
   }

   public long checkInterval() {
      return this.checkInterval.get();
   }

   public void configure(long var1) {
      var1 = var1 / 10L * 10L;
      if (this.checkInterval.getAndSet(var1) != var1) {
         if (var1 <= 0L) {
            this.stop();
            this.lastTime.set(milliSecondFromNano());
         } else {
            this.start();
         }
      }

   }

   public long cumulativeReadBytes() {
      return this.cumulativeReadBytes.get();
   }

   public long cumulativeWrittenBytes() {
      return this.cumulativeWrittenBytes.get();
   }

   public long currentReadBytes() {
      return this.currentReadBytes.get();
   }

   public long currentWrittenBytes() {
      return this.currentWrittenBytes.get();
   }

   public long getRealWriteThroughput() {
      return this.realWriteThroughput;
   }

   public AtomicLong getRealWrittenBytes() {
      return this.realWrittenBytes;
   }

   public long lastCumulativeTime() {
      return this.lastCumulativeTime;
   }

   public long lastReadBytes() {
      return this.lastReadBytes;
   }

   public long lastReadThroughput() {
      return this.lastReadThroughput;
   }

   public long lastTime() {
      return this.lastTime.get();
   }

   public long lastWriteThroughput() {
      return this.lastWriteThroughput;
   }

   public long lastWrittenBytes() {
      return this.lastWrittenBytes;
   }

   public String name() {
      return this.name;
   }

   @Deprecated
   public long readTimeToWait(long var1, long var3, long var5) {
      return this.readTimeToWait(var1, var3, var5, milliSecondFromNano());
   }

   public long readTimeToWait(long var1, long var3, long var5, long var7) {
      this.bytesRecvFlowControl(var1);
      if (var1 != 0L && var3 != 0L) {
         var1 = this.lastTime.get();
         long var13 = this.currentReadBytes.get();
         long var9 = this.readingTime;
         long var15 = this.lastReadBytes;
         long var11 = var7 - var1;
         var1 = Math.max(this.lastReadingTime - var1, 0L);
         StringBuilder var17;
         InternalLogger var18;
         if (var11 > 10L) {
            var3 = 1000L * var13 / var3 - var11 + var1;
            if (var3 > 10L) {
               var18 = logger;
               if (var18.isDebugEnabled()) {
                  var17 = new StringBuilder();
                  var17.append("Time: ");
                  var17.append(var3);
                  var17.append(':');
                  var17.append(var13);
                  var17.append(':');
                  var17.append(var11);
                  var17.append(':');
                  var17.append(var1);
                  var18.debug(var17.toString());
               }

               var1 = var3;
               if (var3 > var5) {
                  var1 = var3;
                  if (var7 + var3 - var9 > var5) {
                     var1 = var5;
                  }
               }

               this.readingTime = Math.max(var9, var7 + var1);
               return var1;
            }

            this.readingTime = Math.max(var9, var7);
         } else {
            var13 += var15;
            var11 += this.checkInterval.get();
            var3 = 1000L * var13 / var3 - var11 + var1;
            if (var3 > 10L) {
               var18 = logger;
               if (var18.isDebugEnabled()) {
                  var17 = new StringBuilder();
                  var17.append("Time: ");
                  var17.append(var3);
                  var17.append(':');
                  var17.append(var13);
                  var17.append(':');
                  var17.append(var11);
                  var17.append(':');
                  var17.append(var1);
                  var18.debug(var17.toString());
               }

               var1 = var3;
               if (var3 > var5) {
                  var1 = var3;
                  if (var7 + var3 - var9 > var5) {
                     var1 = var5;
                  }
               }

               this.readingTime = Math.max(var9, var7 + var1);
               return var1;
            }

            this.readingTime = Math.max(var9, var7);
         }

         return 0L;
      } else {
         return 0L;
      }
   }

   void resetAccounting(long var1) {
      synchronized(this){}

      Throwable var10000;
      label148: {
         boolean var10001;
         long var3;
         try {
            var3 = this.lastTime.getAndSet(var1);
         } catch (Throwable var18) {
            var10000 = var18;
            var10001 = false;
            break label148;
         }

         var1 -= var3;
         if (var1 == 0L) {
            return;
         }

         try {
            InternalLogger var5 = logger;
            if (var5.isDebugEnabled() && var1 > this.checkInterval() << 1) {
               StringBuilder var6 = new StringBuilder();
               var6.append("Acct schedule not ok: ");
               var6.append(var1);
               var6.append(" > 2*");
               var6.append(this.checkInterval());
               var6.append(" from ");
               var6.append(this.name);
               var5.debug(var6.toString());
            }
         } catch (Throwable var17) {
            var10000 = var17;
            var10001 = false;
            break label148;
         }

         label136:
         try {
            this.lastReadBytes = this.currentReadBytes.getAndSet(0L);
            this.lastWrittenBytes = this.currentWrittenBytes.getAndSet(0L);
            this.lastReadThroughput = this.lastReadBytes * 1000L / var1;
            this.lastWriteThroughput = this.lastWrittenBytes * 1000L / var1;
            this.realWriteThroughput = this.realWrittenBytes.getAndSet(0L) * 1000L / var1;
            this.lastWritingTime = Math.max(this.lastWritingTime, this.writingTime);
            this.lastReadingTime = Math.max(this.lastReadingTime, this.readingTime);
            return;
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label136;
         }
      }

      Throwable var19 = var10000;
      throw var19;
   }

   public void resetCumulativeTime() {
      this.lastCumulativeTime = System.currentTimeMillis();
      this.cumulativeReadBytes.set(0L);
      this.cumulativeWrittenBytes.set(0L);
   }

   public void start() {
      synchronized(this){}

      Throwable var10000;
      label140: {
         boolean var1;
         boolean var10001;
         try {
            var1 = this.monitorActive;
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label140;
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
            break label140;
         }

         if (var2 > 0L) {
            try {
               if (this.executor != null) {
                  this.monitorActive = true;
                  TrafficMonitoringTask var17 = new TrafficMonitoringTask(this);
                  this.monitor = var17;
                  this.scheduledFuture = this.executor.schedule(var17, var2, TimeUnit.MILLISECONDS);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label140;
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
      label210: {
         boolean var1;
         boolean var10001;
         try {
            var1 = this.monitorActive;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label210;
         }

         if (!var1) {
            return;
         }

         AbstractTrafficShapingHandler var2;
         try {
            this.monitorActive = false;
            this.resetAccounting(milliSecondFromNano());
            var2 = this.trafficShapingHandler;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label210;
         }

         if (var2 != null) {
            try {
               var2.doAccounting(this);
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label210;
            }
         }

         try {
            if (this.scheduledFuture != null) {
               this.scheduledFuture.cancel(true);
            }
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            break label210;
         }

         return;
      }

      Throwable var23 = var10000;
      throw var23;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(165);
      var1.append("Monitor ");
      var1.append(this.name);
      var1.append(" Current Speed Read: ");
      var1.append(this.lastReadThroughput >> 10);
      var1.append(" KB/s, ");
      var1.append("Asked Write: ");
      var1.append(this.lastWriteThroughput >> 10);
      var1.append(" KB/s, ");
      var1.append("Real Write: ");
      var1.append(this.realWriteThroughput >> 10);
      var1.append(" KB/s, ");
      var1.append("Current Read: ");
      var1.append(this.currentReadBytes.get() >> 10);
      var1.append(" KB, ");
      var1.append("Current asked Write: ");
      var1.append(this.currentWrittenBytes.get() >> 10);
      var1.append(" KB, ");
      var1.append("Current real Write: ");
      var1.append(this.realWrittenBytes.get() >> 10);
      var1.append(" KB");
      return var1.toString();
   }

   @Deprecated
   public long writeTimeToWait(long var1, long var3, long var5) {
      return this.writeTimeToWait(var1, var3, var5, milliSecondFromNano());
   }

   public long writeTimeToWait(long var1, long var3, long var5, long var7) {
      this.bytesWriteFlowControl(var1);
      if (var1 != 0L && var3 != 0L) {
         long var13 = this.lastTime.get();
         long var11 = this.currentWrittenBytes.get();
         long var15 = this.lastWrittenBytes;
         long var9 = this.writingTime;
         var1 = Math.max(this.lastWritingTime - var13, 0L);
         var13 = var7 - var13;
         InternalLogger var17;
         StringBuilder var18;
         if (var13 > 10L) {
            var3 = 1000L * var11 / var3 - var13 + var1;
            if (var3 > 10L) {
               var17 = logger;
               if (var17.isDebugEnabled()) {
                  var18 = new StringBuilder();
                  var18.append("Time: ");
                  var18.append(var3);
                  var18.append(':');
                  var18.append(var11);
                  var18.append(':');
                  var18.append(var13);
                  var18.append(':');
                  var18.append(var1);
                  var17.debug(var18.toString());
               }

               var1 = var3;
               if (var3 > var5) {
                  var1 = var3;
                  if (var7 + var3 - var9 > var5) {
                     var1 = var5;
                  }
               }

               this.writingTime = Math.max(var9, var7 + var1);
               return var1;
            }

            this.writingTime = Math.max(var9, var7);
         } else {
            var11 += var15;
            var13 += this.checkInterval.get();
            var3 = 1000L * var11 / var3 - var13 + var1;
            if (var3 > 10L) {
               var17 = logger;
               if (var17.isDebugEnabled()) {
                  var18 = new StringBuilder();
                  var18.append("Time: ");
                  var18.append(var3);
                  var18.append(':');
                  var18.append(var11);
                  var18.append(':');
                  var18.append(var13);
                  var18.append(':');
                  var18.append(var1);
                  var17.debug(var18.toString());
               }

               var1 = var3;
               if (var3 > var5) {
                  var1 = var3;
                  if (var7 + var3 - var9 > var5) {
                     var1 = var5;
                  }
               }

               this.writingTime = Math.max(var9, var7 + var1);
               return var1;
            }

            this.writingTime = Math.max(var9, var7);
         }

         return 0L;
      } else {
         return 0L;
      }
   }

   private final class TrafficMonitoringTask implements Runnable {
      final TrafficCounter this$0;

      private TrafficMonitoringTask(TrafficCounter var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      TrafficMonitoringTask(TrafficCounter var1, Object var2) {
         this(var1);
      }

      public void run() {
         if (this.this$0.monitorActive) {
            this.this$0.resetAccounting(TrafficCounter.milliSecondFromNano());
            if (this.this$0.trafficShapingHandler != null) {
               this.this$0.trafficShapingHandler.doAccounting(this.this$0);
            }

            TrafficCounter var1 = this.this$0;
            var1.scheduledFuture = var1.executor.schedule(this, this.this$0.checkInterval.get(), TimeUnit.MILLISECONDS);
         }
      }
   }
}
