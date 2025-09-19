package com.google.android.gms.tasks;

final class zzh implements Runnable {
   private final zzg zzk;

   zzh(zzg var1) {
      this.zzk = var1;
   }

   public final void run() {
      Object var1 = zzg.zza(this.zzk);
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (zzg.zzb(this.zzk) != null) {
               zzg.zzb(this.zzk).onCanceled();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }
}
