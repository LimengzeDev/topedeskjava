package com.google.android.gms.tasks;

final class zzb implements OnSuccessListener<Void> {
   private final OnTokenCanceledListener zzb;

   zzb(zza var1, OnTokenCanceledListener var2) {
      this.zzb = var2;
   }

   // $FF: synthetic method
   public final void onSuccess(Object var1) {
      this.zzb.onCanceled();
   }
}
