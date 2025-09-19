package com.google.android.gms.common.providers;

import java.util.concurrent.ScheduledExecutorService;

public class PooledExecutorsProvider {
   private static PooledExecutorFactory zzey;

   private PooledExecutorsProvider() {
   }

   public static PooledExecutorFactory getInstance() {
      Class var0 = PooledExecutorsProvider.class;
      synchronized(var0){}

      PooledExecutorFactory var4;
      try {
         if (zzey == null) {
            zza var1 = new zza();
            zzey = var1;
         }

         var4 = zzey;
      } finally {
         ;
      }

      return var4;
   }

   public interface PooledExecutorFactory {
      ScheduledExecutorService newSingleThreadScheduledExecutor();
   }
}
