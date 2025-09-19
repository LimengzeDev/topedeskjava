package com.bumptech.glide.integration.concurrent;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.FutureTarget;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Executors;
import com.google.common.base.Function;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.Executor;

public final class GlideFutures {
   private GlideFutures() {
   }

   public static ListenableFuture<Void> preload(RequestManager var0, RequestBuilder<?> var1, Executor var2) {
      return submitAndExecute(var0, var1, new ResourceConsumer() {
         public void act(Object var1) {
         }
      }, var2);
   }

   public static <T> ListenableFuture<T> submit(RequestBuilder<T> var0) {
      return transformFromTargetAndResult(submitInternal(var0));
   }

   public static <T> ListenableFuture<Void> submitAndExecute(RequestManager var0, RequestBuilder<T> var1, ResourceConsumer<T> var2, Executor var3) {
      return FluentFuture.from(submitInternal(var1)).transform(new Function<TargetAndResult<T>, Void>(var2, var0) {
         final ResourceConsumer val$action;
         final RequestManager val$requestManager;

         {
            this.val$action = var1;
            this.val$requestManager = var2;
         }

         public Void apply(TargetAndResult<T> var1) {
            try {
               this.val$action.act(var1.result);
            } finally {
               this.val$requestManager.clear(var1.target);
            }

            return null;
         }
      }, var3);
   }

   private static <T> ListenableFuture<TargetAndResult<T>> submitInternal(RequestBuilder<T> var0) {
      return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver<TargetAndResult<T>>(var0) {
         final RequestBuilder val$requestBuilder;

         {
            this.val$requestBuilder = var1;
         }

         public Object attachCompleter(CallbackToFutureAdapter.Completer<TargetAndResult<T>> var1) {
            GlideLoadingListener var2 = new GlideLoadingListener(var1);
            FutureTarget var3 = this.val$requestBuilder.addListener(var2).submit();
            var1.addCancellationListener(new Runnable(this, var3) {
               final <undefinedtype> this$0;
               final FutureTarget val$futureTarget;

               {
                  this.this$0 = var1;
                  this.val$futureTarget = var2;
               }

               public void run() {
                  this.val$futureTarget.cancel(true);
               }
            }, MoreExecutors.directExecutor());
            return var3;
         }
      });
   }

   private static <T> ListenableFuture<T> transformFromTargetAndResult(ListenableFuture<TargetAndResult<T>> var0) {
      return Futures.transform(var0, new Function<TargetAndResult<T>, T>() {
         public T apply(TargetAndResult<T> var1) {
            return var1.result;
         }
      }, Executors.directExecutor());
   }

   private static final class GlideLoadingListener<T> implements RequestListener<T> {
      private final CallbackToFutureAdapter.Completer<TargetAndResult<T>> completer;

      GlideLoadingListener(CallbackToFutureAdapter.Completer<TargetAndResult<T>> var1) {
         this.completer = var1;
      }

      public boolean onLoadFailed(GlideException var1, Object var2, Target<T> var3, boolean var4) {
         CallbackToFutureAdapter.Completer var5 = this.completer;
         if (var1 == null) {
            var1 = new RuntimeException("Unknown error");
         }

         var5.setException((Throwable)var1);
         return true;
      }

      public boolean onResourceReady(T var1, Object var2, Target<T> var3, DataSource var4, boolean var5) {
         try {
            CallbackToFutureAdapter.Completer var8 = this.completer;
            TargetAndResult var9 = new TargetAndResult(var3, var1);
            var8.set(var9);
         } catch (Throwable var7) {
            this.completer.setException(var7);
            return true;
         }

         return true;
      }
   }

   public interface ResourceConsumer<T> {
      void act(T var1);
   }

   private static final class TargetAndResult<T> {
      private final T result;
      private final Target<T> target;

      TargetAndResult(Target<T> var1, T var2) {
         this.target = var1;
         this.result = var2;
      }
   }
}
