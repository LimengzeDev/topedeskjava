package com.google.android.gms.tasks;

final class zzd implements Runnable {
   private final Task zzg;
   private final zzc zzh;

   zzd(zzc var1, Task var2) {
      this.zzh = var1;
      this.zzg = var2;
   }

   public final void run() {
      if (this.zzg.isCanceled()) {
         zzc.zza(this.zzh).zza();
      } else {
         Object var1;
         try {
            var1 = zzc.zzb(this.zzh).then(this.zzg);
         } catch (RuntimeExecutionException var2) {
            if (var2.getCause() instanceof Exception) {
               zzc.zza(this.zzh).setException((Exception)var2.getCause());
               return;
            }

            zzc.zza(this.zzh).setException(var2);
            return;
         } catch (Exception var3) {
            zzc.zza(this.zzh).setException(var3);
            return;
         }

         zzc.zza(this.zzh).setResult(var1);
      }
   }
}
