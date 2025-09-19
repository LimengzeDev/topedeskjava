package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzm<TResult> implements zzq<TResult> {
   private final Object mLock = new Object();
   private final Executor zzd;
   private OnSuccessListener<? super TResult> zzp;

   public zzm(Executor var1, OnSuccessListener<? super TResult> var2) {
      this.zzd = var1;
      this.zzp = var2;
   }

   // $FF: synthetic method
   static Object zza(zzm var0) {
      return var0.mLock;
   }

   // $FF: synthetic method
   static OnSuccessListener zzb(zzm var0) {
      return var0.zzp;
   }

   public final void cancel() {
      // $FF: Couldn't be decompiled
   }

   public final void onComplete(Task<TResult> var1) {
      if (var1.isSuccessful()) {
         Object var2 = this.mLock;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label167: {
            try {
               if (this.zzp == null) {
                  return;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label167;
            }

            try {
               ;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label167;
            }

            this.zzd.execute(new zzn(this, var1));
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
}
