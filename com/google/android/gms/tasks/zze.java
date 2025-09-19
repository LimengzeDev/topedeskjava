package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zze<TResult, TContinuationResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TContinuationResult>, zzq<TResult> {
   private final Executor zzd;
   private final Continuation<TResult, Task<TContinuationResult>> zze;
   private final zzu<TContinuationResult> zzf;

   public zze(Executor var1, Continuation<TResult, Task<TContinuationResult>> var2, zzu<TContinuationResult> var3) {
      this.zzd = var1;
      this.zze = var2;
      this.zzf = var3;
   }

   // $FF: synthetic method
   static Continuation zza(zze var0) {
      return var0.zze;
   }

   // $FF: synthetic method
   static zzu zzb(zze var0) {
      return var0.zzf;
   }

   public final void cancel() {
      throw new UnsupportedOperationException();
   }

   public final void onCanceled() {
      this.zzf.zza();
   }

   public final void onComplete(Task<TResult> var1) {
      this.zzd.execute(new zzf(this, var1));
   }

   public final void onFailure(Exception var1) {
      this.zzf.setException(var1);
   }

   public final void onSuccess(TContinuationResult var1) {
      this.zzf.setResult(var1);
   }
}
