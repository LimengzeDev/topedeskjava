package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.ThreadContextKt;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0012\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0014J\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bR\"\u0010\b\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"},
   d2 = {"Lkotlinx/coroutines/UndispatchedCoroutine;", "T", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "context", "Lkotlin/coroutines/CoroutineContext;", "uCont", "Lkotlin/coroutines/Continuation;", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)V", "threadStateToRecover", "Ljava/lang/ThreadLocal;", "Lkotlin/Pair;", "", "afterResume", "", "state", "clearThreadContext", "", "saveThreadContext", "oldValue", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class UndispatchedCoroutine<T> extends ScopeCoroutine<T> {
   private ThreadLocal<Pair<CoroutineContext, Object>> threadStateToRecover;

   public UndispatchedCoroutine(CoroutineContext var1, Continuation<? super T> var2) {
      CoroutineContext var3 = var1;
      if (var1.get((CoroutineContext.Key)UndispatchedMarker.INSTANCE) == null) {
         var3 = var1.plus((CoroutineContext)UndispatchedMarker.INSTANCE);
      }

      super(var3, var2);
      this.threadStateToRecover = new ThreadLocal();
   }

   protected void afterResume(Object var1) {
      Pair var3 = (Pair)this.threadStateToRecover.get();
      Unit var2 = null;
      if (var3 != null) {
         ThreadContextKt.restoreThreadContext((CoroutineContext)var3.component1(), var3.component2());
         this.threadStateToRecover.set((Object)null);
      }

      Object var5 = CompletionStateKt.recoverResult(var1, this.uCont);
      Continuation var8 = this.uCont;
      CoroutineContext var10 = var8.getContext();
      Object var4 = ThreadContextKt.updateThreadContext(var10, (Object)null);
      UndispatchedCoroutine var9;
      if (var4 != ThreadContextKt.NO_THREAD_ELEMENTS) {
         var9 = CoroutineContextKt.updateUndispatchedCompletion(var8, var10, var4);
      } else {
         var9 = (UndispatchedCoroutine)null;
         var9 = var2;
      }

      try {
         this.uCont.resumeWith(var5);
         var2 = Unit.INSTANCE;
      } finally {
         if (var9 == null || var9.clearThreadContext()) {
            ThreadContextKt.restoreThreadContext(var10, var4);
         }

      }

   }

   public final boolean clearThreadContext() {
      if (this.threadStateToRecover.get() == null) {
         return false;
      } else {
         this.threadStateToRecover.set((Object)null);
         return true;
      }
   }

   public final void saveThreadContext(CoroutineContext var1, Object var2) {
      this.threadStateToRecover.set(TuplesKt.to(var1, var2));
   }
}
