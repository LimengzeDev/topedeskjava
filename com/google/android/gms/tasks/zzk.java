package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzk<TResult> implements zzq<TResult> {
   private final Object mLock = new Object();
   private final Executor zzd;
   private OnFailureListener zzn;

   public zzk(Executor var1, OnFailureListener var2) {
      this.zzd = var1;
      this.zzn = var2;
   }

   // $FF: synthetic method
   static Object zza(zzk var0) {
      return var0.mLock;
   }

   // $FF: synthetic method
   static OnFailureListener zzb(zzk var0) {
      return var0.zzn;
   }

   public final void cancel() {
      // $FF: Couldn't be decompiled
   }

   public final void onComplete(Task<TResult> var1) {
      Throwable var10000;
      boolean var10001;
      label173: {
         if (!var1.isSuccessful() && !var1.isCanceled()) {
            Object var2 = this.mLock;
            synchronized(var2){}

            try {
               if (this.zzn == null) {
                  return;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label173;
            }

            try {
               ;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label173;
            }

            this.zzd.execute(new zzl(this, var1));
         }

         return;
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }
}
