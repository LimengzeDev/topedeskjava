package retrofit2;

import java.lang.reflect.Method;
import kotlin.KotlinNullPointerException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\u001e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u0003H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0004\u001a+\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0003H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a+\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0007\"\b\b\u0000\u0010\u0001*\u00020\u0002*\b\u0012\u0004\u0012\u0002H\u00010\u0003H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0004\u001a\u001a\u0010\b\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001*\u00020\tH\u0086\b¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"},
   d2 = {"await", "T", "", "Lretrofit2/Call;", "(Lretrofit2/Call;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitNullable", "awaitResponse", "Lretrofit2/Response;", "create", "Lretrofit2/Retrofit;", "(Lretrofit2/Retrofit;)Ljava/lang/Object;", "retrofit"},
   k = 2,
   mv = {1, 1, 13}
)
public final class KotlinExtensions {
   public static final <T> Object await(Call<T> var0, Continuation<? super T> var1) {
      CancellableContinuationImpl var2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var1), 1);
      CancellableContinuation var3 = (CancellableContinuation)var2;
      var3.invokeOnCancellation((Function1)(new Function1<Throwable, Unit>(var0) {
         final Call $this_await$inlined;

         {
            this.$this_await$inlined = var1;
         }

         public final void invoke(Throwable var1) {
            this.$this_await$inlined.cancel();
         }
      }));
      var0.enqueue((Callback)(new Callback<T>(var3) {
         final CancellableContinuation $continuation;

         {
            this.$continuation = var1;
         }

         public void onFailure(Call<T> var1, Throwable var2) {
            Intrinsics.checkParameterIsNotNull(var1, "call");
            Intrinsics.checkParameterIsNotNull(var2, "t");
            Continuation var3 = (Continuation)this.$continuation;
            Result.Companion var4 = Result.Companion;
            var3.resumeWith(Result.constructor-impl(ResultKt.createFailure(var2)));
         }

         public void onResponse(Call<T> var1, Response<T> var2) {
            Intrinsics.checkParameterIsNotNull(var1, "call");
            Intrinsics.checkParameterIsNotNull(var2, "response");
            Continuation var6;
            if (var2.isSuccessful()) {
               Object var7 = var2.body();
               if (var7 == null) {
                  Object var4 = var1.request().tag(Invocation.class);
                  if (var4 == null) {
                     Intrinsics.throwNpe();
                  }

                  Intrinsics.checkExpressionValueIsNotNull(var4, "call.request().tag(Invocation::class.java)!!");
                  Method var3 = ((Invocation)var4).method();
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Response from ");
                  Intrinsics.checkExpressionValueIsNotNull(var3, "method");
                  Class var9 = var3.getDeclaringClass();
                  Intrinsics.checkExpressionValueIsNotNull(var9, "method.declaringClass");
                  var5.append(var9.getName());
                  var5.append('.');
                  var5.append(var3.getName());
                  var5.append(" was null but response body type was declared as non-null");
                  KotlinNullPointerException var12 = new KotlinNullPointerException(var5.toString());
                  var6 = (Continuation)this.$continuation;
                  Result.Companion var10 = Result.Companion;
                  var6.resumeWith(Result.constructor-impl(ResultKt.createFailure((Throwable)var12)));
               } else {
                  Continuation var13 = (Continuation)this.$continuation;
                  Result.Companion var8 = Result.Companion;
                  var13.resumeWith(Result.constructor-impl(var7));
               }
            } else {
               var6 = (Continuation)this.$continuation;
               Throwable var11 = (Throwable)(new HttpException(var2));
               Result.Companion var14 = Result.Companion;
               var6.resumeWith(Result.constructor-impl(ResultKt.createFailure(var11)));
            }

         }
      }));
      Object var4 = var2.getResult();
      if (var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var1);
      }

      return var4;
   }

   public static final <T> Object awaitNullable(Call<T> var0, Continuation<? super T> var1) {
      CancellableContinuationImpl var2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var1), 1);
      CancellableContinuation var3 = (CancellableContinuation)var2;
      var3.invokeOnCancellation((Function1)(new Function1<Throwable, Unit>(var0) {
         final Call $this_await$inlined;

         {
            this.$this_await$inlined = var1;
         }

         public final void invoke(Throwable var1) {
            this.$this_await$inlined.cancel();
         }
      }));
      var0.enqueue((Callback)(new Callback<T>(var3) {
         final CancellableContinuation $continuation;

         {
            this.$continuation = var1;
         }

         public void onFailure(Call<T> var1, Throwable var2) {
            Intrinsics.checkParameterIsNotNull(var1, "call");
            Intrinsics.checkParameterIsNotNull(var2, "t");
            Continuation var4 = (Continuation)this.$continuation;
            Result.Companion var3 = Result.Companion;
            var4.resumeWith(Result.constructor-impl(ResultKt.createFailure(var2)));
         }

         public void onResponse(Call<T> var1, Response<T> var2) {
            Intrinsics.checkParameterIsNotNull(var1, "call");
            Intrinsics.checkParameterIsNotNull(var2, "response");
            Continuation var4;
            Result.Companion var5;
            if (var2.isSuccessful()) {
               var4 = (Continuation)this.$continuation;
               Object var3 = var2.body();
               var5 = Result.Companion;
               var4.resumeWith(Result.constructor-impl(var3));
            } else {
               var4 = (Continuation)this.$continuation;
               Throwable var6 = (Throwable)(new HttpException(var2));
               var5 = Result.Companion;
               var4.resumeWith(Result.constructor-impl(ResultKt.createFailure(var6)));
            }

         }
      }));
      Object var4 = var2.getResult();
      if (var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var1);
      }

      return var4;
   }

   public static final <T> Object awaitResponse(Call<T> var0, Continuation<? super Response<T>> var1) {
      CancellableContinuationImpl var2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var1), 1);
      CancellableContinuation var3 = (CancellableContinuation)var2;
      var3.invokeOnCancellation((Function1)(new Function1<Throwable, Unit>(var0) {
         final Call $this_awaitResponse$inlined;

         {
            this.$this_awaitResponse$inlined = var1;
         }

         public final void invoke(Throwable var1) {
            this.$this_awaitResponse$inlined.cancel();
         }
      }));
      var0.enqueue((Callback)(new Callback<T>(var3) {
         final CancellableContinuation $continuation;

         {
            this.$continuation = var1;
         }

         public void onFailure(Call<T> var1, Throwable var2) {
            Intrinsics.checkParameterIsNotNull(var1, "call");
            Intrinsics.checkParameterIsNotNull(var2, "t");
            Continuation var4 = (Continuation)this.$continuation;
            Result.Companion var3 = Result.Companion;
            var4.resumeWith(Result.constructor-impl(ResultKt.createFailure(var2)));
         }

         public void onResponse(Call<T> var1, Response<T> var2) {
            Intrinsics.checkParameterIsNotNull(var1, "call");
            Intrinsics.checkParameterIsNotNull(var2, "response");
            Continuation var4 = (Continuation)this.$continuation;
            Result.Companion var3 = Result.Companion;
            var4.resumeWith(Result.constructor-impl(var2));
         }
      }));
      Object var4 = var2.getResult();
      if (var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var1);
      }

      return var4;
   }

   private static final <T> T create(Retrofit var0) {
      Intrinsics.reifiedOperationMarker(4, "T");
      return var0.create(Object.class);
   }
}
