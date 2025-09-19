package com.google.android.gms.common.api.internal;

import android.os.Bundle;

final class zzd implements Runnable {
   private final LifecycleCallback zzbi;
   private final String zzbj;
   private final zzc zzbl;

   zzd(zzc var1, LifecycleCallback var2, String var3) {
      this.zzbl = var1;
      this.zzbi = var2;
      this.zzbj = var3;
   }

   public final void run() {
      if (zzc.zza(this.zzbl) > 0) {
         LifecycleCallback var2 = this.zzbi;
         Bundle var1;
         if (zzc.zzb(this.zzbl) != null) {
            var1 = zzc.zzb(this.zzbl).getBundle(this.zzbj);
         } else {
            var1 = null;
         }

         var2.onCreate(var1);
      }

      if (zzc.zza(this.zzbl) >= 2) {
         this.zzbi.onStart();
      }

      if (zzc.zza(this.zzbl) >= 3) {
         this.zzbi.onResume();
      }

      if (zzc.zza(this.zzbl) >= 4) {
         this.zzbi.onStop();
      }

      if (zzc.zza(this.zzbl) >= 5) {
         this.zzbi.onDestroy();
      }

   }
}
