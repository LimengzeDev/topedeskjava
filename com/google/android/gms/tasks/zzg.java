package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzg<TResult> implements zzq<TResult> {
   private final Object mLock = new Object();
   private final Executor zzd;
   private OnCanceledListener zzj;

   public zzg(Executor var1, OnCanceledListener var2) {
      this.zzd = var1;
      this.zzj = var2;
   }

   // $FF: synthetic method
   static Object zza(zzg var0) {
      return var0.mLock;
   }

   // $FF: synthetic method
   static OnCanceledListener zzb(zzg var0) {
      return var0.zzj;
   }

   public final void cancel() {
      // $FF: Couldn't be decompiled
   }

   public final void onComplete(Task var1) {
      if (var1.isCanceled()) {
         Object var2 = this.mLock;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label167: {
            try {
               if (this.zzj == null) {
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

            this.zzd.execute(new zzh(this));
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
