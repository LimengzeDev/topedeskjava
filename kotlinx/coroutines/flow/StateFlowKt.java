package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.internal.Symbol;

@Metadata(
   d1 = {"\u0000@\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0000\u0010\b2\u0006\u0010\t\u001a\u0002H\b¢\u0006\u0002\u0010\n\u001a6\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\b0\f\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000\u001a2\u0010\u0014\u001a\u0002H\b\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\u00072\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\b0\u0016H\u0086\b¢\u0006\u0002\u0010\u0017\u001a-\u0010\u0018\u001a\u00020\u0019\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\u00072\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\b0\u0016H\u0086\b\u001a2\u0010\u001a\u001a\u0002H\b\"\u0004\b\u0000\u0010\b*\b\u0012\u0004\u0012\u0002H\b0\u00072\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\b0\u0016H\u0086\b¢\u0006\u0002\u0010\u0017\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003¨\u0006\u001b"},
   d2 = {"NONE", "Lkotlinx/coroutines/internal/Symbol;", "getNONE$annotations", "()V", "PENDING", "getPENDING$annotations", "MutableStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "T", "value", "(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;", "fuseStateFlow", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/StateFlow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "getAndUpdate", "function", "Lkotlin/Function1;", "(Lkotlinx/coroutines/flow/MutableStateFlow;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "update", "", "updateAndGet", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class StateFlowKt {
   private static final Symbol NONE = new Symbol("NONE");
   private static final Symbol PENDING = new Symbol("PENDING");

   public static final <T> MutableStateFlow<T> MutableStateFlow(T var0) {
      Object var1 = var0;
      if (var0 == null) {
         var1 = NullSurrogateKt.NULL;
      }

      return (MutableStateFlow)(new StateFlowImpl(var1));
   }

   // $FF: synthetic method
   public static final Symbol access$getNONE$p() {
      return NONE;
   }

   // $FF: synthetic method
   public static final Symbol access$getPENDING$p() {
      return PENDING;
   }

   public static final <T> Flow<T> fuseStateFlow(StateFlow<? extends T> var0, CoroutineContext var1, int var2, BufferOverflow var3) {
      boolean var6 = DebugKt.getASSERTIONS_ENABLED();
      boolean var5 = true;
      boolean var4;
      if (var6) {
         if (var2 != -1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            throw new AssertionError();
         }
      }

      if (var2 >= 0 && var2 < 2) {
         var4 = var5;
      } else {
         var4 = false;
      }

      return (var4 || var2 == -2) && var3 == BufferOverflow.DROP_OLDEST ? (Flow)var0 : SharedFlowKt.fuseSharedFlow((SharedFlow)var0, var1, var2, var3);
   }

   public static final <T> T getAndUpdate(MutableStateFlow<T> var0, Function1<? super T, ? extends T> var1) {
      Object var2;
      do {
         var2 = var0.getValue();
      } while(!var0.compareAndSet(var2, var1.invoke(var2)));

      return var2;
   }

   // $FF: synthetic method
   private static void getNONE$annotations() {
   }

   // $FF: synthetic method
   private static void getPENDING$annotations() {
   }

   public static final <T> void update(MutableStateFlow<T> var0, Function1<? super T, ? extends T> var1) {
      Object var2;
      do {
         var2 = var0.getValue();
      } while(!var0.compareAndSet(var2, var1.invoke(var2)));

   }

   public static final <T> T updateAndGet(MutableStateFlow<T> var0, Function1<? super T, ? extends T> var1) {
      Object var2;
      Object var3;
      do {
         var2 = var0.getValue();
         var3 = var1.invoke(var2);
      } while(!var0.compareAndSet(var2, var3));

      return var3;
   }
}
