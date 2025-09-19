package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzi<TResult> implements zzq<TResult> {
   private final Object mLock = new Object();
   private final Executor zzd;
   private OnCompleteListener<TResult> zzl;

   public zzi(Executor var1, OnCompleteListener<TResult> var2) {
      this.zzd = var1;
      this.zzl = var2;
   }

   // $FF: synthetic method
   static Object zza(zzi var0) {
      return var0.mLock;
   }

   // $FF: synthetic method
   static OnCompleteListener zzb(zzi var0) {
      return var0.zzl;
   }

   public final void cancel() {
      // $FF: Couldn't be decompiled
   }

   public final void onComplete(Task<TResult> var1) {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label137: {
         try {
            if (this.zzl == null) {
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label137;
         }

         try {
            ;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label137;
         }

         this.zzd.execute(new zzj(this, var1));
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
