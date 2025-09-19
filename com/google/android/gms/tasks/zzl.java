package com.google.android.gms.tasks;

final class zzl implements Runnable {
   private final Task zzg;
   private final zzk zzo;

   zzl(zzk var1, Task var2) {
      this.zzo = var1;
      this.zzg = var2;
   }

   public final void run() {
      Object var1 = zzk.zza(this.zzo);
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (zzk.zzb(this.zzo) != null) {
               zzk.zzb(this.zzo).onFailure(this.zzg.getException());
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
