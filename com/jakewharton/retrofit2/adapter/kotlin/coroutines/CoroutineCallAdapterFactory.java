package com.jakewharton.retrofit2.adapter.kotlin.coroutines;

import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import retrofit2.Call;
import retrofit2.CallAdapter;
import retrofit2.Callback;
import retrofit2.HttpException;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.CallAdapter.Factory;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0003\r\u000e\u000fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096\u0002¢\u0006\u0002\u0010\f¨\u0006\u0010"},
   d2 = {"Lcom/jakewharton/retrofit2/adapter/kotlin/coroutines/CoroutineCallAdapterFactory;", "Lretrofit2/CallAdapter$Factory;", "()V", "get", "Lretrofit2/CallAdapter;", "returnType", "Ljava/lang/reflect/Type;", "annotations", "", "", "retrofit", "Lretrofit2/Retrofit;", "(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Lretrofit2/Retrofit;)Lretrofit2/CallAdapter;", "BodyCallAdapter", "Companion", "ResponseCallAdapter", "retrofit2-kotlin-coroutine-adapter"},
   k = 1,
   mv = {1, 1, 13}
)
public final class CoroutineCallAdapterFactory extends CallAdapter.Factory {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);

   private CoroutineCallAdapterFactory() {
   }

   // $FF: synthetic method
   public CoroutineCallAdapterFactory(DefaultConstructorMarker var1) {
      this();
   }

   // $FF: synthetic method
   public static final Type access$getParameterUpperBound$s572770538(int var0, ParameterizedType var1) {
      return Factory.getParameterUpperBound(var0, var1);
   }

   // $FF: synthetic method
   public static final Class access$getRawType$s572770538(Type var0) {
      return Factory.getRawType(var0);
   }

   @JvmStatic
   public static final CoroutineCallAdapterFactory create() {
      return Companion.create();
   }

   public CallAdapter<?, ?> get(Type var1, Annotation[] var2, Retrofit var3) {
      Intrinsics.checkParameterIsNotNull(var1, "returnType");
      Intrinsics.checkParameterIsNotNull(var2, "annotations");
      Intrinsics.checkParameterIsNotNull(var3, "retrofit");
      if (Intrinsics.areEqual(Deferred.class, access$getRawType$s572770538(var1)) ^ true) {
         return null;
      } else if (var1 instanceof ParameterizedType) {
         var1 = access$getParameterUpperBound$s572770538(0, (ParameterizedType)var1);
         CallAdapter var4;
         if (Intrinsics.areEqual(access$getRawType$s572770538(var1), Response.class)) {
            if (!(var1 instanceof ParameterizedType)) {
               throw (Throwable)(new IllegalStateException("Response must be parameterized as Response<Foo> or Response<out Foo>"));
            }

            var1 = access$getParameterUpperBound$s572770538(0, (ParameterizedType)var1);
            Intrinsics.checkExpressionValueIsNotNull(var1, "getParameterUpperBound(0, responseType)");
            var4 = (CallAdapter)(new ResponseCallAdapter(var1));
         } else {
            Intrinsics.checkExpressionValueIsNotNull(var1, "responseType");
            var4 = (CallAdapter)(new BodyCallAdapter(var1));
         }

         return var4;
      } else {
         throw (Throwable)(new IllegalStateException("Deferred return type must be parameterized as Deferred<Foo> or Deferred<out Foo>"));
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00030\u0002B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0016J\b\u0010\u0004\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"},
      d2 = {"Lcom/jakewharton/retrofit2/adapter/kotlin/coroutines/CoroutineCallAdapterFactory$BodyCallAdapter;", "T", "Lretrofit2/CallAdapter;", "Lkotlinx/coroutines/Deferred;", "responseType", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Type;)V", "adapt", "call", "Lretrofit2/Call;", "retrofit2-kotlin-coroutine-adapter"},
      k = 1,
      mv = {1, 1, 13}
   )
   private static final class BodyCallAdapter<T> implements CallAdapter<T, Deferred<? extends T>> {
      private final Type responseType;

      public BodyCallAdapter(Type var1) {
         Intrinsics.checkParameterIsNotNull(var1, "responseType");
         super();
         this.responseType = var1;
      }

      public Deferred<T> adapt(Call<T> var1) {
         Intrinsics.checkParameterIsNotNull(var1, "call");
         CompletableDeferred var2 = CompletableDeferredKt.CompletableDeferred$default((Job)null, 1, (Object)null);
         var2.invokeOnCompletion((Function1)(new Function1<Throwable, Unit>(var2, var1) {
            final Call $call;
            final CompletableDeferred $deferred;

            {
               this.$deferred = var1;
               this.$call = var2;
            }

            public final void invoke(Throwable var1) {
               if (this.$deferred.isCancelled()) {
                  this.$call.cancel();
               }

            }
         }));
         var1.enqueue((Callback)(new Callback<T>(var2) {
            final CompletableDeferred $deferred;

            {
               this.$deferred = var1;
            }

            public void onFailure(Call<T> var1, Throwable var2) {
               Intrinsics.checkParameterIsNotNull(var1, "call");
               Intrinsics.checkParameterIsNotNull(var2, "t");
               this.$deferred.completeExceptionally(var2);
            }

            public void onResponse(Call<T> var1, Response<T> var2) {
               Intrinsics.checkParameterIsNotNull(var1, "call");
               Intrinsics.checkParameterIsNotNull(var2, "response");
               if (var2.isSuccessful()) {
                  CompletableDeferred var3 = this.$deferred;
                  Object var4 = var2.body();
                  if (var4 == null) {
                     Intrinsics.throwNpe();
                  }

                  var3.complete(var4);
               } else {
                  this.$deferred.completeExceptionally((Throwable)(new HttpException(var2)));
               }

            }
         }));
         return (Deferred)var2;
      }

      public Type responseType() {
         return this.responseType;
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u0004H\u0087\u0002¢\u0006\u0002\b\u0005¨\u0006\u0006"},
      d2 = {"Lcom/jakewharton/retrofit2/adapter/kotlin/coroutines/CoroutineCallAdapterFactory$Companion;", "", "()V", "invoke", "Lcom/jakewharton/retrofit2/adapter/kotlin/coroutines/CoroutineCallAdapterFactory;", "create", "retrofit2-kotlin-coroutine-adapter"},
      k = 1,
      mv = {1, 1, 13}
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      @JvmStatic
      public final CoroutineCallAdapterFactory create() {
         return new CoroutineCallAdapterFactory((DefaultConstructorMarker)null);
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u001a\u0012\u0004\u0012\u0002H\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00040\u00030\u0002B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\"\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
      d2 = {"Lcom/jakewharton/retrofit2/adapter/kotlin/coroutines/CoroutineCallAdapterFactory$ResponseCallAdapter;", "T", "Lretrofit2/CallAdapter;", "Lkotlinx/coroutines/Deferred;", "Lretrofit2/Response;", "responseType", "Ljava/lang/reflect/Type;", "(Ljava/lang/reflect/Type;)V", "adapt", "call", "Lretrofit2/Call;", "retrofit2-kotlin-coroutine-adapter"},
      k = 1,
      mv = {1, 1, 13}
   )
   private static final class ResponseCallAdapter<T> implements CallAdapter<T, Deferred<? extends Response<T>>> {
      private final Type responseType;

      public ResponseCallAdapter(Type var1) {
         Intrinsics.checkParameterIsNotNull(var1, "responseType");
         super();
         this.responseType = var1;
      }

      public Deferred<Response<T>> adapt(Call<T> var1) {
         Intrinsics.checkParameterIsNotNull(var1, "call");
         CompletableDeferred var2 = CompletableDeferredKt.CompletableDeferred$default((Job)null, 1, (Object)null);
         var2.invokeOnCompletion((Function1)(new Function1<Throwable, Unit>(var2, var1) {
            final Call $call;
            final CompletableDeferred $deferred;

            {
               this.$deferred = var1;
               this.$call = var2;
            }

            public final void invoke(Throwable var1) {
               if (this.$deferred.isCancelled()) {
                  this.$call.cancel();
               }

            }
         }));
         var1.enqueue((Callback)(new Callback<T>(var2) {
            final CompletableDeferred $deferred;

            {
               this.$deferred = var1;
            }

            public void onFailure(Call<T> var1, Throwable var2) {
               Intrinsics.checkParameterIsNotNull(var1, "call");
               Intrinsics.checkParameterIsNotNull(var2, "t");
               this.$deferred.completeExceptionally(var2);
            }

            public void onResponse(Call<T> var1, Response<T> var2) {
               Intrinsics.checkParameterIsNotNull(var1, "call");
               Intrinsics.checkParameterIsNotNull(var2, "response");
               this.$deferred.complete(var2);
            }
         }));
         return (Deferred)var2;
      }

      public Type responseType() {
         return this.responseType;
      }
   }
}
