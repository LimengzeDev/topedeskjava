package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.DispatchedContinuationKt;

@Metadata(
   d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0000\u001a\u00020\u0001H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0003"},
   d2 = {"yield", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class YieldKt {
   public static final Object yield(Continuation<? super Unit> var0) {
      CoroutineContext var2 = var0.getContext();
      JobKt.ensureActive(var2);
      Continuation var1 = IntrinsicsKt.intercepted(var0);
      DispatchedContinuation var4;
      if (var1 instanceof DispatchedContinuation) {
         var4 = (DispatchedContinuation)var1;
      } else {
         var4 = null;
      }

      Object var5;
      if (var4 == null) {
         var5 = Unit.INSTANCE;
      } else {
         label30: {
            if (var4.dispatcher.isDispatchNeeded(var2)) {
               var4.dispatchYield$kotlinx_coroutines_core(var2, Unit.INSTANCE);
            } else {
               YieldContext var3 = new YieldContext();
               var4.dispatchYield$kotlinx_coroutines_core(var2.plus((CoroutineContext)var3), Unit.INSTANCE);
               if (var3.dispatcherWasUnconfined) {
                  if (DispatchedContinuationKt.yieldUndispatched(var4)) {
                     var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  } else {
                     var5 = Unit.INSTANCE;
                  }
                  break label30;
               }
            }

            var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         }
      }

      if (var5 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var0);
      }

      return var5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var5 : Unit.INSTANCE;
   }
}
