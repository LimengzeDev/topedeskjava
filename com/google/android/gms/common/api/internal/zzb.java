package com.google.android.gms.common.api.internal;

import android.os.Bundle;

final class zzb implements Runnable {
   private final LifecycleCallback zzbi;
   private final String zzbj;
   private final zza zzbk;

   zzb(zza var1, LifecycleCallback var2, String var3) {
      this.zzbk = var1;
      this.zzbi = var2;
      this.zzbj = var3;
   }

   public final void run() {
      if (zza.zza(this.zzbk) > 0) {
         LifecycleCallback var2 = this.zzbi;
         Bundle var1;
         if (zza.zzb(this.zzbk) != null) {
            var1 = zza.zzb(this.zzbk).getBundle(this.zzbj);
         } else {
            var1 = null;
         }

         var2.onCreate(var1);
      }

      if (zza.zza(this.zzbk) >= 2) {
         this.zzbi.onStart();
      }

      if (zza.zza(this.zzbk) >= 3) {
         this.zzbi.onResume();
      }

      if (zza.zza(this.zzbk) >= 4) {
         this.zzbi.onStop();
      }

      if (zza.zza(this.zzbk) >= 5) {
         this.zzbi.onDestroy();
      }

   }
}
