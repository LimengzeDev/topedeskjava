package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzf implements Runnable {
   private final Task zzg;
   private final zze zzi;

   zzf(zze var1, Task var2) {
      this.zzi = var1;
      this.zzg = var2;
   }

   public final void run() {
      Task var1;
      try {
         var1 = (Task)zze.zza(this.zzi).then(this.zzg);
      } catch (RuntimeExecutionException var2) {
         if (var2.getCause() instanceof Exception) {
            zze.zzb(this.zzi).setException((Exception)var2.getCause());
            return;
         }

         zze.zzb(this.zzi).setException(var2);
         return;
      } catch (Exception var3) {
         zze.zzb(this.zzi).setException(var3);
         return;
      }

      if (var1 == null) {
         this.zzi.onFailure(new NullPointerException("Continuation returned null"));
      } else {
         var1.addOnSuccessListener((Executor)TaskExecutors.zzw, this.zzi);
         var1.addOnFailureListener((Executor)TaskExecutors.zzw, this.zzi);
         var1.addOnCanceledListener((Executor)TaskExecutors.zzw, this.zzi);
      }
   }
}
