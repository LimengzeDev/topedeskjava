package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.OptionalPendingResult;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.TransformedResult;
import java.util.concurrent.TimeUnit;

public final class OptionalPendingResultImpl<R extends Result> extends OptionalPendingResult<R> {
   private final BasePendingResult<R> zajq;

   public OptionalPendingResultImpl(PendingResult<R> var1) {
      this.zajq = (BasePendingResult)var1;
   }

   public final void addStatusListener(PendingResult.StatusListener var1) {
      this.zajq.addStatusListener(var1);
   }

   public final R await() {
      return this.zajq.await();
   }

   public final R await(long var1, TimeUnit var3) {
      return this.zajq.await(var1, var3);
   }

   public final void cancel() {
      this.zajq.cancel();
   }

   public final R get() {
      if (this.isDone()) {
         return this.await(0L, TimeUnit.MILLISECONDS);
      } else {
         throw new IllegalStateException("Result is not available. Check that isDone() returns true before calling get().");
      }
   }

   public final boolean isCanceled() {
      return this.zajq.isCanceled();
   }

   public final boolean isDone() {
      return this.zajq.isReady();
   }

   public final void setResultCallback(ResultCallback<? super R> var1) {
      this.zajq.setResultCallback(var1);
   }

   public final void setResultCallback(ResultCallback<? super R> var1, long var2, TimeUnit var4) {
      this.zajq.setResultCallback(var1, var2, var4);
   }

   public final <S extends Result> TransformedResult<S> then(ResultTransform<? super R, ? extends S> var1) {
      return this.zajq.then(var1);
   }

   public final Integer zam() {
      return this.zajq.zam();
   }
}
