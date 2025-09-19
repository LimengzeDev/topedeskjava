package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.scheduling.Task;
import kotlinx.coroutines.scheduling.TaskContext;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000e\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0010¢\u0006\u0002\b\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0002\b\u0014J\u001f\u0010\u0015\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0013\u001a\u0004\u0018\u00010\u000eH\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010J\u0006\u0010\u001b\u001a\u00020\fJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u000eH ¢\u0006\u0002\b\u001dR\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX \u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"},
   d2 = {"Lkotlinx/coroutines/DispatchedTask;", "T", "Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/SchedulerTask;", "resumeMode", "", "(I)V", "delegate", "Lkotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "cancelCompletedResult", "", "takenState", "", "cause", "", "cancelCompletedResult$kotlinx_coroutines_core", "getExceptionalResult", "state", "getExceptionalResult$kotlinx_coroutines_core", "getSuccessfulResult", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "handleFatalException", "exception", "finallyException", "run", "takeState", "takeState$kotlinx_coroutines_core", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class DispatchedTask<T> extends Task {
   public int resumeMode;

   public DispatchedTask(int var1) {
      this.resumeMode = var1;
   }

   public void cancelCompletedResult$kotlinx_coroutines_core(Object var1, Throwable var2) {
   }

   public abstract Continuation<T> getDelegate$kotlinx_coroutines_core();

   public Throwable getExceptionalResult$kotlinx_coroutines_core(Object var1) {
      boolean var2 = var1 instanceof CompletedExceptionally;
      Object var3 = null;
      CompletedExceptionally var4;
      if (var2) {
         var4 = (CompletedExceptionally)var1;
      } else {
         var4 = null;
      }

      Throwable var5;
      if (var4 == null) {
         var5 = (Throwable)var3;
      } else {
         var5 = var4.cause;
      }

      return var5;
   }

   public <T> T getSuccessfulResult$kotlinx_coroutines_core(Object var1) {
      return var1;
   }

   public final void handleFatalException(Throwable var1, Throwable var2) {
      if (var1 != null || var2 != null) {
         if (var1 != null && var2 != null) {
            kotlin.ExceptionsKt.addSuppressed(var1, var2);
         }

         Throwable var3 = var1;
         if (var1 == null) {
            var3 = var2;
         }

         StringBuilder var4 = new StringBuilder();
         var4.append("Fatal exception in coroutines machinery for ");
         var4.append(this);
         var4.append(". Please read KDoc to 'handleFatalException' method and report this incident to maintainers");
         String var5 = var4.toString();
         Intrinsics.checkNotNull(var3);
         CoroutinesInternalError var6 = new CoroutinesInternalError(var5, var3);
         CoroutineExceptionHandlerKt.handleCoroutineException(this.getDelegate$kotlinx_coroutines_core().getContext(), (Throwable)var6);
      }
   }

   public final void run() {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         boolean var1;
         if (this.resumeMode != -1) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            throw new AssertionError();
         }
      }

      TaskContext var4 = this.taskContext;

      Object var352;
      Result.Companion var357;
      DispatchedTask var359;
      Result.Companion var360;
      label3175: {
         Throwable var10000;
         Throwable var358;
         label3160: {
            CoroutineContext var5;
            Object var6;
            Continuation var7;
            boolean var10001;
            UndispatchedCoroutine var353;
            label3161: {
               try {
                  DispatchedContinuation var2 = (DispatchedContinuation)this.getDelegate$kotlinx_coroutines_core();
                  var7 = var2.continuation;
                  var352 = var2.countOrElement;
                  var5 = var7.getContext();
                  var6 = ThreadContextKt.updateThreadContext(var5, var352);
                  if (var6 != ThreadContextKt.NO_THREAD_ELEMENTS) {
                     var353 = CoroutineContextKt.updateUndispatchedCompletion(var7, var5, var6);
                     break label3161;
                  }
               } catch (Throwable var351) {
                  var10000 = var351;
                  var10001 = false;
                  break label3160;
               }

               try {
                  var353 = (UndispatchedCoroutine)null;
               } catch (Throwable var350) {
                  var10000 = var350;
                  var10001 = false;
                  break label3160;
               }

               var353 = null;
            }

            label3162: {
               label3163: {
                  CoroutineContext var3;
                  Object var8;
                  Throwable var9;
                  try {
                     var3 = var7.getContext();
                     var8 = this.takeState$kotlinx_coroutines_core();
                     var9 = this.getExceptionalResult$kotlinx_coroutines_core(var8);
                  } catch (Throwable var349) {
                     var10000 = var349;
                     var10001 = false;
                     break label3163;
                  }

                  Job var354;
                  label3134: {
                     if (var9 == null) {
                        try {
                           if (DispatchedTaskKt.isCancellableMode(this.resumeMode)) {
                              var354 = (Job)var3.get((CoroutineContext.Key)Job.Key);
                              break label3134;
                           }
                        } catch (Throwable var348) {
                           var10000 = var348;
                           var10001 = false;
                           break label3163;
                        }
                     }

                     var354 = null;
                  }

                  label3164: {
                     label3169: {
                        if (var354 != null) {
                           label3168: {
                              CancellationException var356;
                              label3170: {
                                 try {
                                    if (var354.isActive()) {
                                       break label3168;
                                    }

                                    var356 = var354.getCancellationException();
                                    this.cancelCompletedResult$kotlinx_coroutines_core(var8, (Throwable)var356);
                                    Result.Companion var362 = Result.Companion;
                                    if (!DebugKt.getRECOVER_STACK_TRACES() || !(var7 instanceof CoroutineStackFrame)) {
                                       break label3170;
                                    }
                                 } catch (Throwable var347) {
                                    var10000 = var347;
                                    var10001 = false;
                                    break label3163;
                                 }

                                 try {
                                    var358 = StackTraceRecoveryKt.access$recoverFromStackFrame((Throwable)var356, (CoroutineStackFrame)var7);
                                    break label3169;
                                 } catch (Throwable var346) {
                                    var10000 = var346;
                                    var10001 = false;
                                    break label3163;
                                 }
                              }

                              try {
                                 var358 = (Throwable)var356;
                                 break label3169;
                              } catch (Throwable var345) {
                                 var10000 = var345;
                                 var10001 = false;
                                 break label3163;
                              }
                           }
                        }

                        if (var9 != null) {
                           try {
                              var360 = Result.Companion;
                              var7.resumeWith(Result.constructor-impl(ResultKt.createFailure(var9)));
                           } catch (Throwable var343) {
                              var10000 = var343;
                              var10001 = false;
                              break label3163;
                           }
                        } else {
                           try {
                              var8 = this.getSuccessfulResult$kotlinx_coroutines_core(var8);
                              var360 = Result.Companion;
                              var7.resumeWith(Result.constructor-impl(var8));
                           } catch (Throwable var342) {
                              var10000 = var342;
                              var10001 = false;
                              break label3163;
                           }
                        }
                        break label3164;
                     }

                     try {
                        var7.resumeWith(Result.constructor-impl(ResultKt.createFailure(var358)));
                     } catch (Throwable var344) {
                        var10000 = var344;
                        var10001 = false;
                        break label3163;
                     }
                  }

                  label3098:
                  try {
                     Unit var361 = Unit.INSTANCE;
                     break label3162;
                  } catch (Throwable var341) {
                     var10000 = var341;
                     var10001 = false;
                     break label3098;
                  }
               }

               label3087: {
                  var358 = var10000;
                  if (var353 != null) {
                     try {
                        if (!var353.clearThreadContext()) {
                           break label3087;
                        }
                     } catch (Throwable var338) {
                        var10000 = var338;
                        var10001 = false;
                        break label3160;
                     }
                  }

                  try {
                     ThreadContextKt.restoreThreadContext(var5, var6);
                  } catch (Throwable var337) {
                     var10000 = var337;
                     var10001 = false;
                     break label3160;
                  }
               }

               try {
                  throw var358;
               } catch (Throwable var336) {
                  var10000 = var336;
                  var10001 = false;
                  break label3160;
               }
            }

            if (var353 != null) {
               try {
                  if (!var353.clearThreadContext()) {
                     break label3175;
                  }
               } catch (Throwable var340) {
                  var10000 = var340;
                  var10001 = false;
                  break label3160;
               }
            }

            label3090:
            try {
               ThreadContextKt.restoreThreadContext(var5, var6);
               break label3175;
            } catch (Throwable var339) {
               var10000 = var339;
               var10001 = false;
               break label3090;
            }
         }

         var358 = var10000;

         label3070:
         try {
            var357 = Result.Companion;
            var359 = (DispatchedTask)this;
            var4.afterTask();
            var352 = Result.constructor-impl(Unit.INSTANCE);
         } catch (Throwable var334) {
            Result.Companion var355 = Result.Companion;
            var352 = Result.constructor-impl(ResultKt.createFailure(var334));
            break label3070;
         }

         this.handleFatalException(var358, Result.exceptionOrNull-impl(var352));
         return;
      }

      label3074:
      try {
         var357 = Result.Companion;
         var359 = (DispatchedTask)this;
         var4.afterTask();
         var352 = Result.constructor-impl(Unit.INSTANCE);
      } catch (Throwable var335) {
         var360 = Result.Companion;
         var352 = Result.constructor-impl(ResultKt.createFailure(var335));
         break label3074;
      }

      this.handleFatalException((Throwable)null, Result.exceptionOrNull-impl(var352));
   }

   public abstract Object takeState$kotlinx_coroutines_core();
}
