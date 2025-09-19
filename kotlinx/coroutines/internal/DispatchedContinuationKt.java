package kotlinx.coroutines.internal;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.CompletionStateKt;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DispatchedTask;
import kotlinx.coroutines.EventLoop;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.ThreadLocalEventLoop;
import kotlinx.coroutines.UndispatchedCoroutine;

@Metadata(
   d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\u0006\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0082\b\u001aU\u0010\u0011\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0012*\b\u0012\u0004\u0012\u0002H\u00120\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00120\u00152%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0017H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a\u0012\u0010\u001d\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00100\bH\u0000\"\u0016\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u0016\u0010\u0004\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"},
   d2 = {"REUSABLE_CLAIMED", "Lkotlinx/coroutines/internal/Symbol;", "getREUSABLE_CLAIMED$annotations", "()V", "UNDEFINED", "getUNDEFINED$annotations", "executeUnconfined", "", "Lkotlinx/coroutines/internal/DispatchedContinuation;", "contState", "", "mode", "", "doYield", "block", "Lkotlin/Function0;", "", "resumeCancellableWith", "T", "Lkotlin/coroutines/Continuation;", "result", "Lkotlin/Result;", "onCancellation", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "yieldUndispatched", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class DispatchedContinuationKt {
   public static final Symbol REUSABLE_CLAIMED = new Symbol("REUSABLE_CLAIMED");
   private static final Symbol UNDEFINED = new Symbol("UNDEFINED");

   // $FF: synthetic method
   public static final Symbol access$getUNDEFINED$p() {
      return UNDEFINED;
   }

   private static final boolean executeUnconfined(DispatchedContinuation<?> var0, Object var1, int var2, boolean var3, Function0<Unit> var4) {
      boolean var7 = DebugKt.getASSERTIONS_ENABLED();
      boolean var6 = false;
      if (var7) {
         boolean var5;
         if (var2 != -1) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (!var5) {
            throw new AssertionError();
         }
      }

      EventLoop var8 = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
      if (var3 && var8.isUnconfinedQueueEmpty()) {
         return false;
      } else {
         if (var8.isUnconfinedLoopActive()) {
            var0._state = var1;
            var0.resumeMode = var2;
            var8.dispatchUnconfined((DispatchedTask)var0);
            var3 = true;
         } else {
            DispatchedTask var22 = (DispatchedTask)var0;
            var8.incrementUseCount(true);

            label225: {
               Throwable var10000;
               label214: {
                  boolean var10001;
                  try {
                     var4.invoke();
                  } catch (Throwable var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label214;
                  }

                  while(true) {
                     try {
                        var3 = var8.processUnconfinedEvent();
                     } catch (Throwable var20) {
                        var10000 = var20;
                        var10001 = false;
                        break;
                     }

                     if (!var3) {
                        InlineMarker.finallyStart(1);
                        break label225;
                     }
                  }
               }

               Throwable var23 = var10000;
               boolean var12 = false;

               try {
                  var12 = true;
                  var22.handleFatalException(var23, (Throwable)null);
                  var12 = false;
               } finally {
                  if (var12) {
                     InlineMarker.finallyStart(1);
                     var8.decrementUseCount(true);
                     InlineMarker.finallyEnd(1);
                  }
               }

               InlineMarker.finallyStart(1);
            }

            var8.decrementUseCount(true);
            InlineMarker.finallyEnd(1);
            var3 = var6;
         }

         return var3;
      }
   }

   // $FF: synthetic method
   static boolean executeUnconfined$default(DispatchedContinuation var0, Object var1, int var2, boolean var3, Function0 var4, int var5, Object var6) {
      boolean var7 = false;
      if ((var5 & 4) != 0) {
         var3 = false;
      }

      if (DebugKt.getASSERTIONS_ENABLED()) {
         boolean var23;
         if (var2 != -1) {
            var23 = true;
         } else {
            var23 = false;
         }

         if (!var23) {
            throw new AssertionError();
         }
      }

      EventLoop var24 = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
      if (var3 && var24.isUnconfinedQueueEmpty()) {
         return false;
      } else {
         if (var24.isUnconfinedLoopActive()) {
            var0._state = var1;
            var0.resumeMode = var2;
            var24.dispatchUnconfined((DispatchedTask)var0);
            var3 = true;
         } else {
            DispatchedTask var21 = (DispatchedTask)var0;
            var24.incrementUseCount(true);

            label241: {
               Throwable var10000;
               label229: {
                  boolean var10001;
                  try {
                     var4.invoke();
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label229;
                  }

                  while(true) {
                     try {
                        var3 = var24.processUnconfinedEvent();
                     } catch (Throwable var19) {
                        var10000 = var19;
                        var10001 = false;
                        break;
                     }

                     if (!var3) {
                        InlineMarker.finallyStart(1);
                        break label241;
                     }
                  }
               }

               Throwable var22 = var10000;
               boolean var11 = false;

               try {
                  var11 = true;
                  var21.handleFatalException(var22, (Throwable)null);
                  var11 = false;
               } finally {
                  if (var11) {
                     InlineMarker.finallyStart(1);
                     var24.decrementUseCount(true);
                     InlineMarker.finallyEnd(1);
                  }
               }

               InlineMarker.finallyStart(1);
            }

            var24.decrementUseCount(true);
            InlineMarker.finallyEnd(1);
            var3 = var7;
         }

         return var3;
      }
   }

   // $FF: synthetic method
   public static void getREUSABLE_CLAIMED$annotations() {
   }

   // $FF: synthetic method
   private static void getUNDEFINED$annotations() {
   }

   public static final <T> void resumeCancellableWith(Continuation<? super T> var0, Object var1, Function1<? super Throwable, Unit> var2) {
      if (var0 instanceof DispatchedContinuation) {
         DispatchedContinuation var6 = (DispatchedContinuation)var0;
         Object var7 = CompletionStateKt.toState(var1, var2);
         if (var6.dispatcher.isDispatchNeeded(var6.getContext())) {
            var6._state = var7;
            var6.resumeMode = 1;
            var6.dispatcher.dispatch(var6.getContext(), (Runnable)var6);
         } else {
            DebugKt.getASSERTIONS_ENABLED();
            EventLoop var159 = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
            if (var159.isUnconfinedLoopActive()) {
               var6._state = var7;
               var6.resumeMode = 1;
               var159.dispatchUnconfined((DispatchedTask)var6);
            } else {
               DispatchedTask var5 = (DispatchedTask)var6;
               var159.incrementUseCount(true);

               Throwable var10000;
               label1372: {
                  boolean var10001;
                  Job var155;
                  try {
                     var155 = (Job)var6.getContext().get((CoroutineContext.Key)Job.Key);
                  } catch (Throwable var154) {
                     var10000 = var154;
                     var10001 = false;
                     break label1372;
                  }

                  boolean var3;
                  label1358: {
                     label1357: {
                        if (var155 != null) {
                           try {
                              if (!var155.isActive()) {
                                 CancellationException var156 = var155.getCancellationException();
                                 var6.cancelCompletedResult$kotlinx_coroutines_core(var7, (Throwable)var156);
                                 Continuation var161 = (Continuation)var6;
                                 Result.Companion var8 = Result.Companion;
                                 var161.resumeWith(Result.constructor-impl(ResultKt.createFailure((Throwable)var156)));
                                 break label1357;
                              }
                           } catch (Throwable var153) {
                              var10000 = var153;
                              var10001 = false;
                              break label1372;
                           }
                        }

                        var3 = false;
                        break label1358;
                     }

                     var3 = true;
                  }

                  if (!var3) {
                     UndispatchedCoroutine var157;
                     CoroutineContext var162;
                     Object var163;
                     label1373: {
                        try {
                           var0 = var6.continuation;
                           var163 = var6.countOrElement;
                           var162 = var0.getContext();
                           var163 = ThreadContextKt.updateThreadContext(var162, var163);
                           if (var163 != ThreadContextKt.NO_THREAD_ELEMENTS) {
                              var157 = CoroutineContextKt.updateUndispatchedCompletion(var0, var162, var163);
                              break label1373;
                           }
                        } catch (Throwable var152) {
                           var10000 = var152;
                           var10001 = false;
                           break label1372;
                        }

                        try {
                           var157 = (UndispatchedCoroutine)null;
                        } catch (Throwable var151) {
                           var10000 = var151;
                           var10001 = false;
                           break label1372;
                        }

                        var157 = null;
                     }

                     try {
                        var6.continuation.resumeWith(var1);
                        Unit var158 = Unit.INSTANCE;
                     } finally {
                        label1332: {
                           if (var157 != null) {
                              try {
                                 if (!var157.clearThreadContext()) {
                                    break label1332;
                                 }
                              } catch (Throwable var148) {
                                 var10000 = var148;
                                 var10001 = false;
                                 break label1372;
                              }
                           }

                           try {
                              ThreadContextKt.restoreThreadContext(var162, var163);
                           } catch (Throwable var147) {
                              var10000 = var147;
                              var10001 = false;
                              break label1372;
                           }
                        }

                        try {
                           ;
                        } catch (Throwable var146) {
                           var10000 = var146;
                           var10001 = false;
                           break label1372;
                        }
                     }
                  }

                  while(true) {
                     boolean var4;
                     try {
                        var4 = var159.processUnconfinedEvent();
                     } catch (Throwable var149) {
                        var10000 = var149;
                        var10001 = false;
                        break;
                     }

                     if (!var4) {
                        return;
                     }
                  }
               }

               Throwable var160 = var10000;

               try {
                  var5.handleFatalException(var160, (Throwable)null);
               } finally {
                  var159.decrementUseCount(true);
               }
            }
         }
      } else {
         var0.resumeWith(var1);
      }

   }

   // $FF: synthetic method
   public static void resumeCancellableWith$default(Continuation var0, Object var1, Function1 var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      resumeCancellableWith(var0, var1, var2);
   }

   public static final boolean yieldUndispatched(DispatchedContinuation<? super Unit> var0) {
      Unit var4 = Unit.INSTANCE;
      DebugKt.getASSERTIONS_ENABLED();
      EventLoop var3 = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
      boolean var2 = var3.isUnconfinedQueueEmpty();
      boolean var1 = false;
      if (!var2) {
         if (var3.isUnconfinedLoopActive()) {
            var0._state = var4;
            var0.resumeMode = 1;
            var3.dispatchUnconfined((DispatchedTask)var0);
            var1 = true;
         } else {
            DispatchedTask var18 = (DispatchedTask)var0;
            var3.incrementUseCount(true);

            Throwable var10000;
            label135: {
               boolean var10001;
               try {
                  var0.run();
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label135;
               }

               while(true) {
                  try {
                     var2 = var3.processUnconfinedEvent();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break;
                  }

                  if (!var2) {
                     return var1;
                  }
               }
            }

            Throwable var17 = var10000;

            try {
               var18.handleFatalException(var17, (Throwable)null);
            } finally {
               var3.decrementUseCount(true);
            }
         }
      }

      return var1;
   }
}
