package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzc<TResult, TContinuationResult> implements zzq<TResult> {
   private final Executor zzd;
   private final Continuation<TResult, TContinuationResult> zze;
   private final zzu<TContinuationResult> zzf;

   public zzc(Executor var1, Continuation<TResult, TContinuationResult> var2, zzu<TContinuationResult> var3) {
      this.zzd = var1;
      this.zze = var2;
      this.zzf = var3;
   }

   // $FF: synthetic method
   static zzu zza(zzc var0) {
      return var0.zzf;
   }

   // $FF: synthetic method
   static Continuation zzb(zzc var0) {
      return var0.zze;
   }

   public final void cancel() {
      throw new UnsupportedOperationException();
   }

   public final void onComplete(Task<TResult> var1) {
      this.zzd.execute(new zzd(this, var1));
   }
}
