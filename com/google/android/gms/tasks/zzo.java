package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzo<TResult, TContinuationResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TContinuationResult>, zzq<TResult> {
   private final Executor zzd;
   private final zzu<TContinuationResult> zzf;
   private final SuccessContinuation<TResult, TContinuationResult> zzr;

   public zzo(Executor var1, SuccessContinuation<TResult, TContinuationResult> var2, zzu<TContinuationResult> var3) {
      this.zzd = var1;
      this.zzr = var2;
      this.zzf = var3;
   }

   // $FF: synthetic method
   static SuccessContinuation zza(zzo var0) {
      return var0.zzr;
   }

   public final void cancel() {
      throw new UnsupportedOperationException();
   }

   public final void onCanceled() {
      this.zzf.zza();
   }

   public final void onComplete(Task<TResult> var1) {
      this.zzd.execute(new zzp(this, var1));
   }

   public final void onFailure(Exception var1) {
      this.zzf.setException(var1);
   }

   public final void onSuccess(TContinuationResult var1) {
      this.zzf.setResult(var1);
   }
}
