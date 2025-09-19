package com.google.android.gms.tasks;

final class zzs implements OnTokenCanceledListener {
   private final TaskCompletionSource zzv;

   zzs(TaskCompletionSource var1) {
      this.zzv = var1;
   }

   public final void onCanceled() {
      TaskCompletionSource.zza(this.zzv).zza();
   }
}
