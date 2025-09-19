package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.internal.ThreadContextKt;

@Metadata(
   d1 = {"\u0000>\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0002\u001a8\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\f0\u0012H\u0080\b¢\u0006\u0002\u0010\u0013\u001a4\u0010\u0014\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\u0006\u0010\u0015\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\f0\u0012H\u0080\b¢\u0006\u0002\u0010\u0016\u001a\f\u0010\u0017\u001a\u00020\n*\u00020\u0003H\u0002\u001a\u0014\u0010\u0018\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0003H\u0007\u001a\u0014\u0010\u0018\u001a\u00020\u0003*\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u0003H\u0007\u001a\u0013\u0010\u001b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001c*\u00020\u001dH\u0080\u0010\u001a(\u0010\u001e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001c*\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0015\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006 "},
   d2 = {"DEBUG_THREAD_NAME_SEPARATOR", "", "coroutineName", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineName", "(Lkotlin/coroutines/CoroutineContext;)Ljava/lang/String;", "foldCopies", "originalContext", "appendContext", "isNewCoroutine", "", "withContinuationContext", "T", "continuation", "Lkotlin/coroutines/Continuation;", "countOrElement", "", "block", "Lkotlin/Function0;", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "withCoroutineContext", "context", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "hasCopyableElements", "newCoroutineContext", "addedContext", "Lkotlinx/coroutines/CoroutineScope;", "undispatchedCompletion", "Lkotlinx/coroutines/UndispatchedCoroutine;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "updateUndispatchedCompletion", "oldValue", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class CoroutineContextKt {
   private static final String DEBUG_THREAD_NAME_SEPARATOR = " @";

   private static final CoroutineContext foldCopies(CoroutineContext var0, CoroutineContext var1, boolean var2) {
      boolean var4 = hasCopyableElements(var0);
      boolean var3 = hasCopyableElements(var1);
      if (!var4 && !var3) {
         return var0.plus(var1);
      } else {
         Ref.ObjectRef var5 = new Ref.ObjectRef();
         var5.element = var1;
         var0 = (CoroutineContext)var0.fold(EmptyCoroutineContext.INSTANCE, (Function2)(new Function2<CoroutineContext, CoroutineContext.Element, CoroutineContext>(var5, var2) {
            final boolean $isNewCoroutine;
            final Ref.ObjectRef<CoroutineContext> $leftoverContext;

            {
               this.$leftoverContext = var1;
               this.$isNewCoroutine = var2;
            }

            public final CoroutineContext invoke(CoroutineContext var1, CoroutineContext.Element var2) {
               if (!(var2 instanceof CopyableThreadContextElement)) {
                  return var1.plus((CoroutineContext)var2);
               } else {
                  CoroutineContext.Element var5 = ((CoroutineContext)this.$leftoverContext.element).get(var2.getKey());
                  if (var5 == null) {
                     boolean var3 = this.$isNewCoroutine;
                     CopyableThreadContextElement var7 = (CopyableThreadContextElement)var2;
                     CopyableThreadContextElement var6 = var7;
                     if (var3) {
                        var6 = var7.copyForChild();
                     }

                     return var1.plus((CoroutineContext)var6);
                  } else {
                     Ref.ObjectRef var4 = this.$leftoverContext;
                     var4.element = ((CoroutineContext)var4.element).minusKey(var2.getKey());
                     return var1.plus(((CopyableThreadContextElement)var2).mergeForChild(var5));
                  }
               }
            }
         }));
         if (var3) {
            var5.element = ((CoroutineContext)var5.element).fold(EmptyCoroutineContext.INSTANCE, (Function2)null.INSTANCE);
         }

         return var0.plus((CoroutineContext)var5.element);
      }
   }

   public static final String getCoroutineName(CoroutineContext var0) {
      if (!DebugKt.getDEBUG()) {
         return null;
      } else {
         CoroutineId var2 = (CoroutineId)var0.get((CoroutineContext.Key)CoroutineId.Key);
         if (var2 == null) {
            return null;
         } else {
            CoroutineName var1 = (CoroutineName)var0.get((CoroutineContext.Key)CoroutineName.Key);
            String var3 = "coroutine";
            if (var1 != null) {
               String var4 = var1.getName();
               if (var4 != null) {
                  var3 = var4;
               }
            }

            StringBuilder var5 = new StringBuilder();
            var5.append(var3);
            var5.append('#');
            var5.append(var2.getId());
            return var5.toString();
         }
      }
   }

   private static final boolean hasCopyableElements(CoroutineContext var0) {
      return (Boolean)var0.fold(false, (Function2)null.INSTANCE);
   }

   public static final CoroutineContext newCoroutineContext(CoroutineContext var0, CoroutineContext var1) {
      return !hasCopyableElements(var1) ? var0.plus(var1) : foldCopies(var0, var1, false);
   }

   public static final CoroutineContext newCoroutineContext(CoroutineScope var0, CoroutineContext var1) {
      CoroutineContext var2 = foldCopies(var0.getCoroutineContext(), var1, true);
      CoroutineContext var3;
      if (DebugKt.getDEBUG()) {
         var3 = var2.plus((CoroutineContext)(new CoroutineId(DebugKt.getCOROUTINE_ID().incrementAndGet())));
      } else {
         var3 = var2;
      }

      var1 = var3;
      if (var2 != Dispatchers.getDefault()) {
         var1 = var3;
         if (var2.get((CoroutineContext.Key)ContinuationInterceptor.Key) == null) {
            var1 = var3.plus((CoroutineContext)Dispatchers.getDefault());
         }
      }

      return var1;
   }

   public static final UndispatchedCoroutine<?> undispatchedCompletion(CoroutineStackFrame var0) {
      CoroutineStackFrame var1;
      do {
         if (var0 instanceof DispatchedCoroutine) {
            return null;
         }

         var1 = var0.getCallerFrame();
         if (var1 == null) {
            return null;
         }

         var0 = var1;
      } while(!(var1 instanceof UndispatchedCoroutine));

      return (UndispatchedCoroutine)var1;
   }

   public static final UndispatchedCoroutine<?> updateUndispatchedCompletion(Continuation<?> var0, CoroutineContext var1, Object var2) {
      if (!(var0 instanceof CoroutineStackFrame)) {
         return null;
      } else {
         boolean var3;
         if (var1.get((CoroutineContext.Key)UndispatchedMarker.INSTANCE) != null) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            return null;
         } else {
            UndispatchedCoroutine var4 = undispatchedCompletion((CoroutineStackFrame)var0);
            if (var4 != null) {
               var4.saveThreadContext(var1, var2);
            }

            return var4;
         }
      }
   }

   public static final <T> T withContinuationContext(Continuation<?> var0, Object var1, Function0<? extends T> var2) {
      CoroutineContext var3 = var0.getContext();
      var1 = ThreadContextKt.updateThreadContext(var3, var1);
      UndispatchedCoroutine var7;
      if (var1 != ThreadContextKt.NO_THREAD_ELEMENTS) {
         var7 = updateUndispatchedCompletion(var0, var3, var1);
      } else {
         var7 = null;
         UndispatchedCoroutine var4 = (UndispatchedCoroutine)null;
      }

      Object var8;
      try {
         var8 = var2.invoke();
      } finally {
         InlineMarker.finallyStart(1);
         if (var7 == null || var7.clearThreadContext()) {
            ThreadContextKt.restoreThreadContext(var3, var1);
         }

         InlineMarker.finallyEnd(1);
      }

      return var8;
   }

   public static final <T> T withCoroutineContext(CoroutineContext var0, Object var1, Function0<? extends T> var2) {
      var1 = ThreadContextKt.updateThreadContext(var0, var1);

      Object var5;
      try {
         var5 = var2.invoke();
      } finally {
         InlineMarker.finallyStart(1);
         ThreadContextKt.restoreThreadContext(var0, var1);
         InlineMarker.finallyEnd(1);
      }

      return var5;
   }
}
