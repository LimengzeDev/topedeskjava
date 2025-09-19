package com.google.android.gms.tasks;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class Tasks {
   private Tasks() {
   }

   public static <TResult> TResult await(Task<TResult> var0) throws ExecutionException, InterruptedException {
      Preconditions.checkNotMainThread();
      Preconditions.checkNotNull(var0, "Task must not be null");
      if (var0.isComplete()) {
         return zzb(var0);
      } else {
         zza var1 = new zza((zzv)null);
         zza(var0, var1);
         var1.await();
         return zzb(var0);
      }
   }

   public static <TResult> TResult await(Task<TResult> var0, long var1, TimeUnit var3) throws ExecutionException, InterruptedException, TimeoutException {
      Preconditions.checkNotMainThread();
      Preconditions.checkNotNull(var0, "Task must not be null");
      Preconditions.checkNotNull(var3, "TimeUnit must not be null");
      if (var0.isComplete()) {
         return zzb(var0);
      } else {
         zza var4 = new zza((zzv)null);
         zza(var0, var4);
         if (var4.await(var1, var3)) {
            return zzb(var0);
         } else {
            throw new TimeoutException("Timed out waiting for Task");
         }
      }
   }

   public static <TResult> Task<TResult> call(Callable<TResult> var0) {
      return call(TaskExecutors.MAIN_THREAD, var0);
   }

   public static <TResult> Task<TResult> call(Executor var0, Callable<TResult> var1) {
      Preconditions.checkNotNull(var0, "Executor must not be null");
      Preconditions.checkNotNull(var1, "Callback must not be null");
      zzu var2 = new zzu();
      var0.execute(new zzv(var2, var1));
      return var2;
   }

   public static <TResult> Task<TResult> forCanceled() {
      zzu var0 = new zzu();
      var0.zza();
      return var0;
   }

   public static <TResult> Task<TResult> forException(Exception var0) {
      zzu var1 = new zzu();
      var1.setException(var0);
      return var1;
   }

   public static <TResult> Task<TResult> forResult(TResult var0) {
      zzu var1 = new zzu();
      var1.setResult(var0);
      return var1;
   }

   public static Task<Void> whenAll(Collection<? extends Task<?>> var0) {
      if (var0.isEmpty()) {
         return forResult((Object)null);
      } else {
         Iterator var1 = var0.iterator();

         while(var1.hasNext()) {
            Objects.requireNonNull((Task)var1.next(), "null tasks are not accepted");
         }

         zzu var4 = new zzu();
         zzc var2 = new zzc(var0.size(), var4);
         Iterator var3 = var0.iterator();

         while(var3.hasNext()) {
            zza((Task)var3.next(), var2);
         }

         return var4;
      }
   }

   public static Task<Void> whenAll(Task<?>... var0) {
      return var0.length == 0 ? forResult((Object)null) : whenAll((Collection)Arrays.asList(var0));
   }

   public static Task<List<Task<?>>> whenAllComplete(Collection<? extends Task<?>> var0) {
      return whenAll(var0).continueWithTask(new zzx(var0));
   }

   public static Task<List<Task<?>>> whenAllComplete(Task<?>... var0) {
      return whenAllComplete((Collection)Arrays.asList(var0));
   }

   public static <TResult> Task<List<TResult>> whenAllSuccess(Collection<? extends Task<?>> var0) {
      return whenAll(var0).continueWith(new zzw(var0));
   }

   public static <TResult> Task<List<TResult>> whenAllSuccess(Task<?>... var0) {
      return whenAllSuccess((Collection)Arrays.asList(var0));
   }

   private static void zza(Task<?> var0, zzb var1) {
      var0.addOnSuccessListener((Executor)TaskExecutors.zzw, var1);
      var0.addOnFailureListener((Executor)TaskExecutors.zzw, var1);
      var0.addOnCanceledListener((Executor)TaskExecutors.zzw, var1);
   }

   private static <TResult> TResult zzb(Task<TResult> var0) throws ExecutionException {
      if (var0.isSuccessful()) {
         return var0.getResult();
      } else if (var0.isCanceled()) {
         throw new CancellationException("Task is already canceled");
      } else {
         throw new ExecutionException(var0.getException());
      }
   }

   private static final class zza implements zzb {
      private final CountDownLatch zzaf;

      private zza() {
         this.zzaf = new CountDownLatch(1);
      }

      // $FF: synthetic method
      zza(zzv var1) {
         this();
      }

      public final void await() throws InterruptedException {
         this.zzaf.await();
      }

      public final boolean await(long var1, TimeUnit var3) throws InterruptedException {
         return this.zzaf.await(var1, var3);
      }

      public final void onCanceled() {
         this.zzaf.countDown();
      }

      public final void onFailure(Exception var1) {
         this.zzaf.countDown();
      }

      public final void onSuccess(Object var1) {
         this.zzaf.countDown();
      }
   }

   interface zzb extends OnCanceledListener, OnFailureListener, OnSuccessListener<Object> {
   }

   private static final class zzc implements zzb {
      private final Object mLock = new Object();
      private final zzu<Void> zza;
      private Exception zzab;
      private final int zzag;
      private int zzah;
      private int zzai;
      private int zzaj;
      private boolean zzak;

      public zzc(int var1, zzu<Void> var2) {
         this.zzag = var1;
         this.zza = var2;
      }

      private final void zzf() {
         if (this.zzah + this.zzai + this.zzaj == this.zzag) {
            if (this.zzab != null) {
               zzu var3 = this.zza;
               int var1 = this.zzai;
               int var2 = this.zzag;
               StringBuilder var4 = new StringBuilder(54);
               var4.append(var1);
               var4.append(" out of ");
               var4.append(var2);
               var4.append(" underlying tasks failed");
               var3.setException(new ExecutionException(var4.toString(), this.zzab));
               return;
            }

            if (this.zzak) {
               this.zza.zza();
               return;
            }

            this.zza.setResult((Object)null);
         }

      }

      public final void onCanceled() {
         // $FF: Couldn't be decompiled
      }

      public final void onFailure(Exception param1) {
         // $FF: Couldn't be decompiled
      }

      public final void onSuccess(Object param1) {
         // $FF: Couldn't be decompiled
      }
   }
}
