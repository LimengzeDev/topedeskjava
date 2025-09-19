package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"},
   d2 = {"await", "R", "Lcom/google/common/util/concurrent/ListenableFuture;", "(Lcom/google/common/util/concurrent/ListenableFuture;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "work-runtime-ktx_release"},
   k = 2,
   mv = {1, 1, 16}
)
public final class ListenableFutureKt {
   public static final <R> Object await(ListenableFuture<R> var0, Continuation<? super R> var1) {
      Object var4;
      if (var0.isDone()) {
         try {
            var4 = var0.get();
            return var4;
         } catch (ExecutionException var3) {
            Throwable var5 = var3.getCause();
            if (var5 == null) {
               var5 = (Throwable)var3;
            }

            throw var5;
         }
      } else {
         CancellableContinuationImpl var2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var1), 1);
         var0.addListener((Runnable)(new Runnable((CancellableContinuation)var2, var0) {
            final CancellableContinuation $cancellableContinuation;
            final ListenableFuture $this_await$inlined;

            public {
               this.$cancellableContinuation = var1;
               this.$this_await$inlined = var2;
            }

            public final void run() {
               Result.Companion var2;
               try {
                  Continuation var6 = (Continuation)this.$cancellableContinuation;
                  Object var7 = this.$this_await$inlined.get();
                  var2 = Result.Companion;
                  var6.resumeWith(Result.constructor-impl(var7));
               } catch (Throwable var5) {
                  label41: {
                     Throwable var1 = var5.getCause();
                     if (var1 == null) {
                        var1 = var5;
                     }

                     if (var5 instanceof CancellationException) {
                        this.$cancellableContinuation.cancel(var1);
                     } else {
                        Continuation var3 = (Continuation)this.$cancellableContinuation;
                        var2 = Result.Companion;
                        var3.resumeWith(Result.constructor-impl(ResultKt.createFailure(var1)));
                     }
                     break label41;
                  }
               }

            }
         }), (Executor)DirectExecutor.INSTANCE);
         var4 = var2.getResult();
         if (var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(var1);
         }

         return var4;
      }
   }

   private static final Object await$$forInline(ListenableFuture var0, Continuation var1) {
      Object var4;
      if (var0.isDone()) {
         try {
            var4 = var0.get();
            return var4;
         } catch (ExecutionException var3) {
            Throwable var5 = var3.getCause();
            if (var5 == null) {
               var5 = (Throwable)var3;
            }

            throw var5;
         }
      } else {
         InlineMarker.mark(0);
         CancellableContinuationImpl var2 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var1), 1);
         var0.addListener((Runnable)(new Runnable((CancellableContinuation)var2, var0) {
            final CancellableContinuation $cancellableContinuation;
            final ListenableFuture $this_await$inlined;

            public {
               this.$cancellableContinuation = var1;
               this.$this_await$inlined = var2;
            }

            public final void run() {
               Result.Companion var2;
               try {
                  Continuation var6 = (Continuation)this.$cancellableContinuation;
                  Object var7 = this.$this_await$inlined.get();
                  var2 = Result.Companion;
                  var6.resumeWith(Result.constructor-impl(var7));
               } catch (Throwable var5) {
                  label41: {
                     Throwable var1 = var5.getCause();
                     if (var1 == null) {
                        var1 = var5;
                     }

                     if (var5 instanceof CancellationException) {
                        this.$cancellableContinuation.cancel(var1);
                     } else {
                        Continuation var3 = (Continuation)this.$cancellableContinuation;
                        var2 = Result.Companion;
                        var3.resumeWith(Result.constructor-impl(ResultKt.createFailure(var1)));
                     }
                     break label41;
                  }
               }

            }
         }), (Executor)DirectExecutor.INSTANCE);
         var4 = var2.getResult();
         if (var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(var1);
         }

         InlineMarker.mark(1);
         return var4;
      }
   }
}
