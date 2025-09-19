package kotlinx.coroutines.intrinsics;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.JobSupportKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.ThreadContextKt;

@Metadata(
   d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00042\u001a\u0010\u0005\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0082\b\u001a>\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\t\u001aR\u0010\b\u001a\u00020\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0002*\u001e\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\u0006\u0010\f\u001a\u0002H\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\r\u001a>\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\t\u001aR\u0010\u000e\u001a\u00020\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0002*\u001e\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b2\u0006\u0010\f\u001a\u0002H\n2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\r\u001aY\u0010\u000f\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0006\u0010\f\u001a\u0002H\n2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0002\b\u0011H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aY\u0010\u0013\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0006\u0010\f\u001a\u0002H\n2'\u0010\u0005\u001a#\b\u0001\u0012\u0004\u0012\u0002H\n\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000b¢\u0006\u0002\b\u0011H\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a?\u0010\u0014\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00062\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0019H\u0082\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"},
   d2 = {"startDirect", "", "T", "completion", "Lkotlin/coroutines/Continuation;", "block", "Lkotlin/Function1;", "", "startCoroutineUndispatched", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V", "R", "Lkotlin/Function2;", "receiver", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "startCoroutineUnintercepted", "startUndispatchedOrReturn", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/internal/ScopeCoroutine;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "startUndispatchedOrReturnIgnoreTimeout", "undispatchedResult", "shouldThrow", "", "", "startBlock", "Lkotlin/Function0;", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class UndispatchedKt {
   public static final <T> void startCoroutineUndispatched(Function1<? super Continuation<? super T>, ? extends Object> var0, Continuation<? super T> var1) {
      Continuation var2 = DebugProbesKt.probeCoroutineCreated(var1);

      Object var22;
      Result.Companion var25;
      label178: {
         Throwable var10000;
         label168: {
            boolean var10001;
            Object var3;
            CoroutineContext var24;
            try {
               var24 = var1.getContext();
               var3 = ThreadContextKt.updateThreadContext(var24, (Object)null);
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label168;
            }

            try {
               var22 = ((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity(var0, 1)).invoke(var2);
               break label178;
            } finally {
               label162:
               try {
                  ThreadContextKt.restoreThreadContext(var24, var3);
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label162;
               }
            }
         }

         Throwable var23 = var10000;
         var25 = Result.Companion;
         var2.resumeWith(Result.constructor-impl(ResultKt.createFailure(var23)));
         return;
      }

      if (var22 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         var25 = Result.Companion;
         var2.resumeWith(Result.constructor-impl(var22));
      }

   }

   public static final <R, T> void startCoroutineUndispatched(Function2<? super R, ? super Continuation<? super T>, ? extends Object> var0, R var1, Continuation<? super T> var2) {
      Continuation var3 = DebugProbesKt.probeCoroutineCreated(var2);

      Object var23;
      Result.Companion var25;
      label178: {
         Throwable var10000;
         label168: {
            CoroutineContext var4;
            boolean var10001;
            Object var26;
            try {
               var4 = var2.getContext();
               var26 = ThreadContextKt.updateThreadContext(var4, (Object)null);
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label168;
            }

            try {
               var23 = ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity(var0, 2)).invoke(var1, var3);
               break label178;
            } finally {
               label162:
               try {
                  ThreadContextKt.restoreThreadContext(var4, var26);
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label162;
               }
            }
         }

         Throwable var24 = var10000;
         var25 = Result.Companion;
         var3.resumeWith(Result.constructor-impl(ResultKt.createFailure(var24)));
         return;
      }

      if (var23 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         var25 = Result.Companion;
         var3.resumeWith(Result.constructor-impl(var23));
      }

   }

   public static final <T> void startCoroutineUnintercepted(Function1<? super Continuation<? super T>, ? extends Object> var0, Continuation<? super T> var1) {
      var1 = DebugProbesKt.probeCoroutineCreated(var1);

      Object var6;
      try {
         var6 = ((Function1)TypeIntrinsics.beforeCheckcastToFunctionOfArity(var0, 1)).invoke(var1);
      } catch (Throwable var4) {
         Result.Companion var5 = Result.Companion;
         var1.resumeWith(Result.constructor-impl(ResultKt.createFailure(var4)));
         return;
      }

      if (var6 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         Result.Companion var2 = Result.Companion;
         var1.resumeWith(Result.constructor-impl(var6));
      }

   }

   public static final <R, T> void startCoroutineUnintercepted(Function2<? super R, ? super Continuation<? super T>, ? extends Object> var0, R var1, Continuation<? super T> var2) {
      var2 = DebugProbesKt.probeCoroutineCreated(var2);

      Object var5;
      Result.Companion var6;
      try {
         var5 = ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity(var0, 2)).invoke(var1, var2);
      } catch (Throwable var4) {
         var6 = Result.Companion;
         var2.resumeWith(Result.constructor-impl(ResultKt.createFailure(var4)));
         return;
      }

      if (var5 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         var6 = Result.Companion;
         var2.resumeWith(Result.constructor-impl(var5));
      }

   }

   private static final <T> void startDirect(Continuation<? super T> var0, Function1<? super Continuation<? super T>, ? extends Object> var1) {
      var0 = DebugProbesKt.probeCoroutineCreated(var0);

      Object var2;
      Result.Companion var5;
      try {
         var2 = var1.invoke(var0);
      } catch (Throwable var4) {
         var5 = Result.Companion;
         var0.resumeWith(Result.constructor-impl(ResultKt.createFailure(var4)));
         return;
      }

      if (var2 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         var5 = Result.Companion;
         var0.resumeWith(Result.constructor-impl(var2));
      }

   }

   public static final <T, R> Object startUndispatchedOrReturn(ScopeCoroutine<? super T> var0, R var1, Function2<? super R, ? super Continuation<? super T>, ? extends Object> var2) {
      label59:
      try {
         var1 = ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity(var2, 2)).invoke(var1, (Continuation)var0);
      } catch (Throwable var4) {
         var1 = new CompletedExceptionally(var4, false, 2, (DefaultConstructorMarker)null);
         break label59;
      }

      Object var5;
      if (var1 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      } else {
         var1 = var0.makeCompletingOnce$kotlinx_coroutines_core(var1);
         if (var1 == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         } else {
            if (var1 instanceof CompletedExceptionally) {
               CompletedExceptionally var8 = (CompletedExceptionally)var1;
               Throwable var7 = var8.cause;
               Throwable var10 = var8.cause;
               Continuation var9 = var0.uCont;
               Throwable var6 = var10;
               if (DebugKt.getRECOVER_STACK_TRACES()) {
                  if (!(var9 instanceof CoroutineStackFrame)) {
                     var6 = var10;
                  } else {
                     var6 = StackTraceRecoveryKt.access$recoverFromStackFrame(var10, (CoroutineStackFrame)var9);
                  }
               }

               throw var6;
            }

            var5 = JobSupportKt.unboxState(var1);
         }
      }

      return var5;
   }

   public static final <T, R> Object startUndispatchedOrReturnIgnoreTimeout(ScopeCoroutine<? super T> var0, R var1, Function2<? super R, ? super Continuation<? super T>, ? extends Object> var2) {
      boolean var3 = false;

      label111:
      try {
         var1 = ((Function2)TypeIntrinsics.beforeCheckcastToFunctionOfArity(var2, 2)).invoke(var1, (Continuation)var0);
      } catch (Throwable var6) {
         var1 = new CompletedExceptionally(var6, false, 2, (DefaultConstructorMarker)null);
         break label111;
      }

      Object var7;
      if (var1 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      } else {
         Object var9 = var0.makeCompletingOnce$kotlinx_coroutines_core(var1);
         if (var9 == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         } else {
            if (!(var9 instanceof CompletedExceptionally)) {
               var9 = JobSupportKt.unboxState(var9);
            } else {
               CompletedExceptionally var11 = (CompletedExceptionally)var9;
               Throwable var4 = var11.cause;
               if (!(var4 instanceof TimeoutCancellationException) || ((TimeoutCancellationException)var4).coroutine != var0) {
                  var3 = true;
               }

               Throwable var8;
               Throwable var10;
               Continuation var12;
               if (var3) {
                  var10 = var11.cause;
                  var12 = var0.uCont;
                  var8 = var10;
                  if (DebugKt.getRECOVER_STACK_TRACES()) {
                     if (!(var12 instanceof CoroutineStackFrame)) {
                        var8 = var10;
                     } else {
                        var8 = StackTraceRecoveryKt.access$recoverFromStackFrame(var10, (CoroutineStackFrame)var12);
                     }
                  }

                  throw var8;
               }

               var9 = var1;
               if (var1 instanceof CompletedExceptionally) {
                  var10 = ((CompletedExceptionally)var1).cause;
                  var12 = var0.uCont;
                  var8 = var10;
                  if (DebugKt.getRECOVER_STACK_TRACES()) {
                     if (!(var12 instanceof CoroutineStackFrame)) {
                        var8 = var10;
                     } else {
                        var8 = StackTraceRecoveryKt.access$recoverFromStackFrame(var10, (CoroutineStackFrame)var12);
                     }
                  }

                  throw var8;
               }
            }

            var7 = var9;
         }
      }

      return var7;
   }

   private static final <T> Object undispatchedResult(ScopeCoroutine<? super T> var0, Function1<? super Throwable, Boolean> var1, Function0<? extends Object> var2) {
      Object var9;
      label87:
      try {
         var9 = var2.invoke();
      } catch (Throwable var5) {
         var9 = new CompletedExceptionally(var5, false, 2, (DefaultConstructorMarker)null);
         break label87;
      }

      if (var9 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         return IntrinsicsKt.getCOROUTINE_SUSPENDED();
      } else {
         Object var3 = var0.makeCompletingOnce$kotlinx_coroutines_core(var9);
         if (var3 == JobSupportKt.COMPLETING_WAITING_CHILDREN) {
            return IntrinsicsKt.getCOROUTINE_SUSPENDED();
         } else {
            Object var7;
            if (var3 instanceof CompletedExceptionally) {
               CompletedExceptionally var10 = (CompletedExceptionally)var3;
               Throwable var6;
               Throwable var8;
               Continuation var11;
               if ((Boolean)var1.invoke(var10.cause)) {
                  var8 = var10.cause;
                  var11 = var0.uCont;
                  var6 = var8;
                  if (DebugKt.getRECOVER_STACK_TRACES()) {
                     if (!(var11 instanceof CoroutineStackFrame)) {
                        var6 = var8;
                     } else {
                        var6 = StackTraceRecoveryKt.access$recoverFromStackFrame(var8, (CoroutineStackFrame)var11);
                     }
                  }

                  throw var6;
               }

               var7 = var9;
               if (var9 instanceof CompletedExceptionally) {
                  var8 = ((CompletedExceptionally)var9).cause;
                  var11 = var0.uCont;
                  var6 = var8;
                  if (DebugKt.getRECOVER_STACK_TRACES()) {
                     if (!(var11 instanceof CoroutineStackFrame)) {
                        var6 = var8;
                     } else {
                        var6 = StackTraceRecoveryKt.access$recoverFromStackFrame(var8, (CoroutineStackFrame)var11);
                     }
                  }

                  throw var6;
               }
            } else {
               var7 = JobSupportKt.unboxState(var3);
            }

            return var7;
         }
      }
   }
}
