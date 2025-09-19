package kotlinx.coroutines;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.ranges.RangesKt;
import kotlin.time.Duration;

@Metadata(
   d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0005\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a\u0019\u0010\u0000\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a!\u0010\u0000\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0086@ø\u0001\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000b\u001a\u0019\u0010\u000f\u001a\u00020\n*\u00020\rH\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"},
   d2 = {"delay", "Lkotlinx/coroutines/Delay;", "Lkotlin/coroutines/CoroutineContext;", "getDelay", "(Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/Delay;", "awaitCancellation", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "timeMillis", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "duration", "Lkotlin/time/Duration;", "delay-VtjQ1oo", "toDelayMillis", "toDelayMillis-LRDsOJo", "(J)J", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class DelayKt {
   public static final Object awaitCancellation(Continuation<?> var0) {
      Object var5;
      label27: {
         if (var0 instanceof <undefinedtype>) {
            <undefinedtype> var2 = (<undefinedtype>)var0;
            if ((var2.label & Integer.MIN_VALUE) != 0) {
               var2.label += Integer.MIN_VALUE;
               var5 = var2;
               break label27;
            }
         }

         var5 = new ContinuationImpl(var0) {
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return DelayKt.awaitCancellation((Continuation)this);
            }
         };
      }

      Object var3 = ((<undefinedtype>)var5).result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var1 = ((<undefinedtype>)var5).label;
      if (var1 != 0) {
         if (var1 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         ResultKt.throwOnFailure(var3);
      } else {
         ResultKt.throwOnFailure(var3);
         ((<undefinedtype>)var5).label = 1;
         var0 = (Continuation)var5;
         CancellableContinuationImpl var7 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var0), 1);
         var7.initCancellability();
         CancellableContinuation var4 = (CancellableContinuation)var7;
         var3 = var7.getResult();
         if (var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(var0);
         }

         if (var3 == var6) {
            return var6;
         }
      }

      throw new KotlinNothingValueException();
   }

   public static final Object delay(long var0, Continuation<? super Unit> var2) {
      if (var0 <= 0L) {
         return Unit.INSTANCE;
      } else {
         CancellableContinuationImpl var4 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var2), 1);
         var4.initCancellability();
         CancellableContinuation var3 = (CancellableContinuation)var4;
         if (var0 < Long.MAX_VALUE) {
            getDelay(var3.getContext()).scheduleResumeAfterDelay(var0, var3);
         }

         Object var5 = var4.getResult();
         if (var5 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(var2);
         }

         return var5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var5 : Unit.INSTANCE;
      }
   }

   public static final Object delay_VtjQ1oo/* $FF was: delay-VtjQ1oo*/(long var0, Continuation<? super Unit> var2) {
      Object var3 = delay(toDelayMillis-LRDsOJo(var0), var2);
      return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
   }

   public static final Delay getDelay(CoroutineContext var0) {
      CoroutineContext.Element var2 = var0.get((CoroutineContext.Key)ContinuationInterceptor.Key);
      Delay var3;
      if (var2 instanceof Delay) {
         var3 = (Delay)var2;
      } else {
         var3 = null;
      }

      Delay var1 = var3;
      if (var3 == null) {
         var1 = DefaultExecutorKt.getDefaultDelay();
      }

      return var1;
   }

   public static final long toDelayMillis_LRDsOJo/* $FF was: toDelayMillis-LRDsOJo*/(long var0) {
      if (Duration.compareTo-LRDsOJo(var0, Duration.Companion.getZERO-UwyO8pc()) > 0) {
         var0 = RangesKt.coerceAtLeast(Duration.getInWholeMilliseconds-impl(var0), 1L);
      } else {
         var0 = 0L;
      }

      return var0;
   }
}
