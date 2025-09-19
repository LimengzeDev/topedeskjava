package io.reactivex.internal.schedulers;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class SchedulerPoolFactory {
   static final Map<ScheduledThreadPoolExecutor, Object> POOLS = new ConcurrentHashMap();
   public static final boolean PURGE_ENABLED;
   static final String PURGE_ENABLED_KEY = "rx2.purge-enabled";
   public static final int PURGE_PERIOD_SECONDS;
   static final String PURGE_PERIOD_SECONDS_KEY = "rx2.purge-period-seconds";
   static final AtomicReference<ScheduledExecutorService> PURGE_THREAD = new AtomicReference();

   static {
      Properties var0 = System.getProperties();
      PurgeProperties var1 = new PurgeProperties();
      var1.load(var0);
      PURGE_ENABLED = var1.purgeEnable;
      PURGE_PERIOD_SECONDS = var1.purgePeriod;
      start();
   }

   private SchedulerPoolFactory() {
      throw new IllegalStateException("No instances!");
   }

   public static ScheduledExecutorService create(ThreadFactory var0) {
      ScheduledExecutorService var1 = Executors.newScheduledThreadPool(1, var0);
      tryPutIntoPool(PURGE_ENABLED, var1);
      return var1;
   }

   public static void shutdown() {
      ScheduledExecutorService var0 = (ScheduledExecutorService)PURGE_THREAD.getAndSet((Object)null);
      if (var0 != null) {
         var0.shutdownNow();
      }

      POOLS.clear();
   }

   public static void start() {
      tryStart(PURGE_ENABLED);
   }

   static void tryPutIntoPool(boolean var0, ScheduledExecutorService var1) {
      if (var0 && var1 instanceof ScheduledThreadPoolExecutor) {
         ScheduledThreadPoolExecutor var2 = (ScheduledThreadPoolExecutor)var1;
         POOLS.put(var2, var1);
      }

   }

   static void tryStart(boolean var0) {
      if (var0) {
         while(true) {
            AtomicReference var4 = PURGE_THREAD;
            ScheduledExecutorService var3 = (ScheduledExecutorService)var4.get();
            if (var3 != null) {
               return;
            }

            ScheduledExecutorService var2 = Executors.newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge"));
            if (var4.compareAndSet(var3, var2)) {
               ScheduledTask var5 = new ScheduledTask();
               int var1 = PURGE_PERIOD_SECONDS;
               var2.scheduleAtFixedRate(var5, (long)var1, (long)var1, TimeUnit.SECONDS);
               return;
            }

            var2.shutdownNow();
         }
      }
   }

   static final class PurgeProperties {
      boolean purgeEnable;
      int purgePeriod;

      void load(Properties var1) {
         if (var1.containsKey("rx2.purge-enabled")) {
            this.purgeEnable = Boolean.parseBoolean(var1.getProperty("rx2.purge-enabled"));
         } else {
            this.purgeEnable = true;
         }

         if (this.purgeEnable && var1.containsKey("rx2.purge-period-seconds")) {
            try {
               this.purgePeriod = Integer.parseInt(var1.getProperty("rx2.purge-period-seconds"));
            } catch (NumberFormatException var2) {
               this.purgePeriod = 1;
            }
         } else {
            this.purgePeriod = 1;
         }

      }
   }

   static final class ScheduledTask implements Runnable {
      public void run() {
         Iterator var2 = (new ArrayList(SchedulerPoolFactory.POOLS.keySet())).iterator();

         while(var2.hasNext()) {
            ScheduledThreadPoolExecutor var1 = (ScheduledThreadPoolExecutor)var2.next();
            if (var1.isShutdown()) {
               SchedulerPoolFactory.POOLS.remove(var1);
            } else {
               var1.purge();
            }
         }

      }
   }
}
