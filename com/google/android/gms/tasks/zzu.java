package com.google.android.gms.tasks;

import android.app.Activity;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

final class zzu<TResult> extends Task<TResult> {
   private final Object mLock = new Object();
   private TResult zzaa;
   private Exception zzab;
   private final zzr<TResult> zzx = new zzr();
   private boolean zzy;
   private volatile boolean zzz;

   private final void zzb() {
      Preconditions.checkState(this.zzy, "Task is not yet complete");
   }

   private final void zzc() {
      Preconditions.checkState(this.zzy ^ true, "Task is already complete");
   }

   private final void zzd() {
      if (this.zzz) {
         throw new CancellationException("Task is already canceled.");
      }
   }

   private final void zze() {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label137: {
         try {
            if (!this.zzy) {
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

         this.zzx.zza((Task)this);
         return;
      }

      while(true) {
         Throwable var1 = var10000;

         try {
            throw var1;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public final Task<TResult> addOnCanceledListener(Activity var1, OnCanceledListener var2) {
      zzg var3 = new zzg(TaskExecutors.MAIN_THREAD, var2);
      this.zzx.zza((zzq)var3);
      zzu.zza.zza(var1).zzb(var3);
      this.zze();
      return this;
   }

   public final Task<TResult> addOnCanceledListener(OnCanceledListener var1) {
      return this.addOnCanceledListener(TaskExecutors.MAIN_THREAD, var1);
   }

   public final Task<TResult> addOnCanceledListener(Executor var1, OnCanceledListener var2) {
      this.zzx.zza((zzq)(new zzg(var1, var2)));
      this.zze();
      return this;
   }

   public final Task<TResult> addOnCompleteListener(Activity var1, OnCompleteListener<TResult> var2) {
      zzi var3 = new zzi(TaskExecutors.MAIN_THREAD, var2);
      this.zzx.zza((zzq)var3);
      zzu.zza.zza(var1).zzb(var3);
      this.zze();
      return this;
   }

   public final Task<TResult> addOnCompleteListener(OnCompleteListener<TResult> var1) {
      return this.addOnCompleteListener(TaskExecutors.MAIN_THREAD, var1);
   }

   public final Task<TResult> addOnCompleteListener(Executor var1, OnCompleteListener<TResult> var2) {
      this.zzx.zza((zzq)(new zzi(var1, var2)));
      this.zze();
      return this;
   }

   public final Task<TResult> addOnFailureListener(Activity var1, OnFailureListener var2) {
      zzk var3 = new zzk(TaskExecutors.MAIN_THREAD, var2);
      this.zzx.zza((zzq)var3);
      zzu.zza.zza(var1).zzb(var3);
      this.zze();
      return this;
   }

   public final Task<TResult> addOnFailureListener(OnFailureListener var1) {
      return this.addOnFailureListener(TaskExecutors.MAIN_THREAD, var1);
   }

   public final Task<TResult> addOnFailureListener(Executor var1, OnFailureListener var2) {
      this.zzx.zza((zzq)(new zzk(var1, var2)));
      this.zze();
      return this;
   }

   public final Task<TResult> addOnSuccessListener(Activity var1, OnSuccessListener<? super TResult> var2) {
      zzm var3 = new zzm(TaskExecutors.MAIN_THREAD, var2);
      this.zzx.zza((zzq)var3);
      zzu.zza.zza(var1).zzb(var3);
      this.zze();
      return this;
   }

   public final Task<TResult> addOnSuccessListener(OnSuccessListener<? super TResult> var1) {
      return this.addOnSuccessListener(TaskExecutors.MAIN_THREAD, var1);
   }

   public final Task<TResult> addOnSuccessListener(Executor var1, OnSuccessListener<? super TResult> var2) {
      this.zzx.zza((zzq)(new zzm(var1, var2)));
      this.zze();
      return this;
   }

   public final <TContinuationResult> Task<TContinuationResult> continueWith(Continuation<TResult, TContinuationResult> var1) {
      return this.continueWith(TaskExecutors.MAIN_THREAD, var1);
   }

   public final <TContinuationResult> Task<TContinuationResult> continueWith(Executor var1, Continuation<TResult, TContinuationResult> var2) {
      zzu var3 = new zzu();
      this.zzx.zza((zzq)(new zzc(var1, var2, var3)));
      this.zze();
      return var3;
   }

   public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Continuation<TResult, Task<TContinuationResult>> var1) {
      return this.continueWithTask(TaskExecutors.MAIN_THREAD, var1);
   }

   public final <TContinuationResult> Task<TContinuationResult> continueWithTask(Executor var1, Continuation<TResult, Task<TContinuationResult>> var2) {
      zzu var3 = new zzu();
      this.zzx.zza((zzq)(new zze(var1, var2, var3)));
      this.zze();
      return var3;
   }

   public final Exception getException() {
      // $FF: Couldn't be decompiled
   }

   public final TResult getResult() {
      Object var1 = this.mLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            this.zzb();
            this.zzd();
            if (this.zzab == null) {
               Object var16 = this.zzaa;
               return var16;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label116:
         try {
            RuntimeExecutionException var15 = new RuntimeExecutionException(this.zzab);
            throw var15;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label116;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public final <X extends Throwable> TResult getResult(Class<X> var1) throws X {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label204: {
         label203: {
            try {
               this.zzb();
               this.zzd();
               if (!var1.isInstance(this.zzab)) {
                  if (this.zzab != null) {
                     break label203;
                  }

                  Object var23 = this.zzaa;
                  return var23;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label204;
            }

            try {
               throw (Throwable)var1.cast(this.zzab);
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label204;
            }
         }

         label192:
         try {
            RuntimeExecutionException var25 = new RuntimeExecutionException(this.zzab);
            throw var25;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label192;
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   public final boolean isCanceled() {
      return this.zzz;
   }

   public final boolean isComplete() {
      // $FF: Couldn't be decompiled
   }

   public final boolean isSuccessful() {
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label158: {
         boolean var1;
         label157: {
            label156: {
               try {
                  if (this.zzy && !this.zzz && this.zzab == null) {
                     break label156;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label158;
               }

               var1 = false;
               break label157;
            }

            var1 = true;
         }

         label146:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label146;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(SuccessContinuation<TResult, TContinuationResult> var1) {
      return this.onSuccessTask(TaskExecutors.MAIN_THREAD, var1);
   }

   public final <TContinuationResult> Task<TContinuationResult> onSuccessTask(Executor var1, SuccessContinuation<TResult, TContinuationResult> var2) {
      zzu var3 = new zzu();
      this.zzx.zza((zzq)(new zzo(var1, var2, var3)));
      this.zze();
      return var3;
   }

   public final void setException(Exception param1) {
      // $FF: Couldn't be decompiled
   }

   public final void setResult(TResult param1) {
      // $FF: Couldn't be decompiled
   }

   public final boolean trySetException(Exception var1) {
      Preconditions.checkNotNull(var1, "Exception must not be null");
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label137: {
         try {
            if (this.zzy) {
               return false;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label137;
         }

         try {
            this.zzy = true;
            this.zzab = var1;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label137;
         }

         this.zzx.zza((Task)this);
         return true;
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

   public final boolean trySetResult(TResult var1) {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label137: {
         try {
            if (this.zzy) {
               return false;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label137;
         }

         try {
            this.zzy = true;
            this.zzaa = var1;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label137;
         }

         this.zzx.zza((Task)this);
         return true;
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

   public final boolean zza() {
      Object var1 = this.mLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label137: {
         try {
            if (this.zzy) {
               return false;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label137;
         }

         try {
            this.zzy = true;
            this.zzz = true;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label137;
         }

         this.zzx.zza((Task)this);
         return true;
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   private static class zza extends LifecycleCallback {
      private final List<WeakReference<zzq<?>>> zzac = new ArrayList();

      private zza(LifecycleFragment var1) {
         super(var1);
         this.mLifecycleFragment.addCallback("TaskOnStopCallback", this);
      }

      public static zza zza(Activity var0) {
         LifecycleFragment var2 = getFragment(var0);
         zza var1 = (zza)var2.getCallbackOrNull("TaskOnStopCallback", zza.class);
         zza var3 = var1;
         if (var1 == null) {
            var3 = new zza(var2);
         }

         return var3;
      }

      public void onStop() {
         List var1 = this.zzac;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label277: {
            Iterator var3;
            try {
               var3 = this.zzac.iterator();
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label277;
            }

            while(true) {
               zzq var2;
               try {
                  if (!var3.hasNext()) {
                     break;
                  }

                  var2 = (zzq)((WeakReference)var3.next()).get();
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label277;
               }

               if (var2 != null) {
                  try {
                     var2.cancel();
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label277;
                  }
               }
            }

            label259:
            try {
               this.zzac.clear();
               return;
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               break label259;
            }
         }

         while(true) {
            Throwable var34 = var10000;

            try {
               throw var34;
            } catch (Throwable var29) {
               var10000 = var29;
               var10001 = false;
               continue;
            }
         }
      }

      public final <T> void zzb(zzq<T> param1) {
         // $FF: Couldn't be decompiled
      }
   }
}
