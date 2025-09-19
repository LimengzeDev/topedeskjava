package com.google.android.gms.tasks;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

final class zzp implements Runnable {
   private final Task zzg;
   private final zzo zzs;

   zzp(zzo var1, Task var2) {
      this.zzs = var1;
      this.zzg = var2;
   }

   public final void run() {
      Task var1;
      try {
         var1 = zzo.zza(this.zzs).then(this.zzg.getResult());
      } catch (RuntimeExecutionException var2) {
         if (var2.getCause() instanceof Exception) {
            this.zzs.onFailure((Exception)var2.getCause());
            return;
         }

         this.zzs.onFailure(var2);
         return;
      } catch (CancellationException var3) {
         this.zzs.onCanceled();
         return;
      } catch (Exception var4) {
         this.zzs.onFailure(var4);
         return;
      }

      if (var1 == null) {
         this.zzs.onFailure(new NullPointerException("Continuation returned null"));
      } else {
         var1.addOnSuccessListener((Executor)TaskExecutors.zzw, this.zzs);
         var1.addOnFailureListener((Executor)TaskExecutors.zzw, this.zzs);
         var1.addOnCanceledListener((Executor)TaskExecutors.zzw, this.zzs);
      }
   }
}
