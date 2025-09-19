package kotlinx.coroutines.internal;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletedWithCancellation;
import kotlinx.coroutines.CompletionStateKt;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.DispatchedTask;
import kotlinx.coroutines.EventLoop;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.ThreadLocalEventLoop;
import kotlinx.coroutines.UndispatchedCoroutine;

@Metadata(
   d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000O2\u00060?j\u0002`@2\b\u0012\u0004\u0012\u00028\u00000\u0004B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ!\u0010\u0011\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\n\u0018\u00010\u001bj\u0004\u0018\u0001`\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\b¢\u0006\u0004\b$\u0010\nJH\u0010+\u001a\u00020\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%2%\b\b\u0010*\u001a\u001f\u0012\u0013\u0012\u00110\r¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\b\u0018\u00010'H\u0086\bø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u001a\u0010.\u001a\u00020\u001f2\b\u0010-\u001a\u0004\u0018\u00010\u000bH\u0086\b¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0086\bø\u0001\u0000¢\u0006\u0004\b0\u00101J \u00102\u001a\u00020\b2\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016ø\u0001\u0000¢\u0006\u0004\b2\u00101J\u0011\u00105\u001a\u0004\u0018\u00010\u000bH\u0010¢\u0006\u0004\b3\u00104J\u000f\u00107\u001a\u000206H\u0016¢\u0006\u0004\b7\u00108J\u001b\u0010:\u001a\u0004\u0018\u00010\r2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u000309¢\u0006\u0004\b:\u0010;R\u001e\u0010<\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0081\u000e¢\u0006\f\n\u0004\b<\u0010=\u0012\u0004\b>\u0010\nR\u001c\u0010C\u001a\n\u0018\u00010?j\u0004\u0018\u0001`@8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010\u0016\u001a\u00020\u00158\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010FR\u0014\u0010G\u001a\u00020\u000b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\bG\u0010=R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010KR\u001a\u0010M\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006N"},
   d2 = {"Lkotlinx/coroutines/internal/DispatchedContinuation;", "T", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "Lkotlin/coroutines/Continuation;", "continuation", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/coroutines/Continuation;)V", "", "awaitReusability", "()V", "", "takenState", "", "cause", "cancelCompletedResult$kotlinx_coroutines_core", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "cancelCompletedResult", "Lkotlinx/coroutines/CancellableContinuationImpl;", "claimReusableCancellableContinuation", "()Lkotlinx/coroutines/CancellableContinuationImpl;", "Lkotlin/coroutines/CoroutineContext;", "context", "value", "dispatchYield$kotlinx_coroutines_core", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Object;)V", "dispatchYield", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "", "isReusable", "()Z", "postponeCancellation", "(Ljava/lang/Throwable;)Z", "release", "Lkotlin/Result;", "result", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onCancellation", "resumeCancellableWith", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "state", "resumeCancelled", "(Ljava/lang/Object;)Z", "resumeUndispatchedWith", "(Ljava/lang/Object;)V", "resumeWith", "takeState$kotlinx_coroutines_core", "()Ljava/lang/Object;", "takeState", "", "toString", "()Ljava/lang/String;", "Lkotlinx/coroutines/CancellableContinuation;", "tryReleaseClaimedContinuation", "(Lkotlinx/coroutines/CancellableContinuation;)Ljava/lang/Throwable;", "_state", "Ljava/lang/Object;", "get_state$kotlinx_coroutines_core$annotations", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/Continuation;", "countOrElement", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "delegate", "Lkotlinx/coroutines/CoroutineDispatcher;", "getReusableCancellableContinuation", "reusableCancellableContinuation", "kotlinx-coroutines-core", "Lkotlinx/coroutines/DispatchedTask;"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DispatchedContinuation<T> extends DispatchedTask<T> implements CoroutineStackFrame, Continuation<T> {
   private static final AtomicReferenceFieldUpdater _reusableCancellableContinuation$FU = AtomicReferenceFieldUpdater.newUpdater(DispatchedContinuation.class, Object.class, "_reusableCancellableContinuation");
   private volatile Object _reusableCancellableContinuation;
   public Object _state;
   public final Continuation<T> continuation;
   public final Object countOrElement;
   public final CoroutineDispatcher dispatcher;

   public DispatchedContinuation(CoroutineDispatcher var1, Continuation<? super T> var2) {
      super(-1);
      this.dispatcher = var1;
      this.continuation = var2;
      this._state = DispatchedContinuationKt.access$getUNDEFINED$p();
      this.countOrElement = ThreadContextKt.threadContextElements(this.getContext());
      this._reusableCancellableContinuation = null;
   }

   private final CancellableContinuationImpl<?> getReusableCancellableContinuation() {
      Object var1 = this._reusableCancellableContinuation;
      CancellableContinuationImpl var2;
      if (var1 instanceof CancellableContinuationImpl) {
         var2 = (CancellableContinuationImpl)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   // $FF: synthetic method
   public static void get_state$kotlinx_coroutines_core$annotations() {
   }

   public final void awaitReusability() {
      while(this._reusableCancellableContinuation == DispatchedContinuationKt.REUSABLE_CLAIMED) {
      }

   }

   public void cancelCompletedResult$kotlinx_coroutines_core(Object var1, Throwable var2) {
      if (var1 instanceof CompletedWithCancellation) {
         ((CompletedWithCancellation)var1).onCancellation.invoke(var2);
      }

   }

   public final CancellableContinuationImpl<T> claimReusableCancellableContinuation() {
      while(true) {
         Object var1 = this._reusableCancellableContinuation;
         if (var1 == null) {
            this._reusableCancellableContinuation = DispatchedContinuationKt.REUSABLE_CLAIMED;
            return null;
         }

         if (var1 instanceof CancellableContinuationImpl) {
            if (ExternalSyntheticBackportWithForwarding0.m(_reusableCancellableContinuation$FU, this, var1, DispatchedContinuationKt.REUSABLE_CLAIMED)) {
               return (CancellableContinuationImpl)var1;
            }
         } else if (var1 != DispatchedContinuationKt.REUSABLE_CLAIMED && !(var1 instanceof Throwable)) {
            throw new IllegalStateException(Intrinsics.stringPlus("Inconsistent state ", var1).toString());
         }
      }
   }

   public final void dispatchYield$kotlinx_coroutines_core(CoroutineContext var1, T var2) {
      this._state = var2;
      this.resumeMode = 1;
      this.dispatcher.dispatchYield(var1, (Runnable)this);
   }

   public CoroutineStackFrame getCallerFrame() {
      Continuation var1 = this.continuation;
      CoroutineStackFrame var2;
      if (var1 instanceof CoroutineStackFrame) {
         var2 = (CoroutineStackFrame)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   public CoroutineContext getContext() {
      return this.continuation.getContext();
   }

   public Continuation<T> getDelegate$kotlinx_coroutines_core() {
      return (Continuation)this;
   }

   public StackTraceElement getStackTraceElement() {
      return null;
   }

   public final boolean isReusable() {
      boolean var1;
      if (this._reusableCancellableContinuation != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean postponeCancellation(Throwable var1) {
      while(true) {
         Object var2 = this._reusableCancellableContinuation;
         if (Intrinsics.areEqual((Object)var2, (Object)DispatchedContinuationKt.REUSABLE_CLAIMED)) {
            if (ExternalSyntheticBackportWithForwarding0.m(_reusableCancellableContinuation$FU, this, DispatchedContinuationKt.REUSABLE_CLAIMED, var1)) {
               return true;
            }
         } else {
            if (var2 instanceof Throwable) {
               return true;
            }

            if (ExternalSyntheticBackportWithForwarding0.m(_reusableCancellableContinuation$FU, this, var2, (Object)null)) {
               return false;
            }
         }
      }
   }

   public final void release() {
      this.awaitReusability();
      CancellableContinuationImpl var1 = this.getReusableCancellableContinuation();
      if (var1 != null) {
         var1.detachChild$kotlinx_coroutines_core();
      }

   }

   public final void resumeCancellableWith(Object var1, Function1<? super Throwable, Unit> var2) {
      Object var7 = CompletionStateKt.toState(var1, var2);
      if (this.dispatcher.isDispatchNeeded(this.getContext())) {
         this._state = var7;
         this.resumeMode = 1;
         this.dispatcher.dispatch(this.getContext(), (Runnable)this);
      } else {
         DebugKt.getASSERTIONS_ENABLED();
         EventLoop var5 = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
         if (var5.isUnconfinedLoopActive()) {
            this._state = var7;
            this.resumeMode = 1;
            var5.dispatchUnconfined((DispatchedTask)this);
         } else {
            DispatchedTask var6 = (DispatchedTask)this;
            var5.incrementUseCount(true);

            label1959: {
               Throwable var10000;
               label1960: {
                  boolean var10001;
                  Job var232;
                  try {
                     var232 = (Job)this.getContext().get((CoroutineContext.Key)Job.Key);
                  } catch (Throwable var229) {
                     var10000 = var229;
                     var10001 = false;
                     break label1960;
                  }

                  boolean var3;
                  label1946: {
                     label1945: {
                        if (var232 != null) {
                           try {
                              if (!var232.isActive()) {
                                 CancellationException var233 = var232.getCancellationException();
                                 this.cancelCompletedResult$kotlinx_coroutines_core(var7, (Throwable)var233);
                                 Continuation var8 = (Continuation)this;
                                 Result.Companion var236 = Result.Companion;
                                 var8.resumeWith(Result.constructor-impl(ResultKt.createFailure((Throwable)var233)));
                                 break label1945;
                              }
                           } catch (Throwable var228) {
                              var10000 = var228;
                              var10001 = false;
                              break label1960;
                           }
                        }

                        var3 = false;
                        break label1946;
                     }

                     var3 = true;
                  }

                  if (!var3) {
                     UndispatchedCoroutine var235;
                     CoroutineContext var237;
                     Object var238;
                     label1961: {
                        try {
                           Continuation var234 = this.continuation;
                           var238 = this.countOrElement;
                           var237 = var234.getContext();
                           var238 = ThreadContextKt.updateThreadContext(var237, var238);
                           if (var238 != ThreadContextKt.NO_THREAD_ELEMENTS) {
                              var235 = CoroutineContextKt.updateUndispatchedCompletion(var234, var237, var238);
                              break label1961;
                           }
                        } catch (Throwable var227) {
                           var10000 = var227;
                           var10001 = false;
                           break label1960;
                        }

                        try {
                           var235 = (UndispatchedCoroutine)null;
                        } catch (Throwable var226) {
                           var10000 = var226;
                           var10001 = false;
                           break label1960;
                        }

                        var235 = null;
                     }

                     try {
                        this.continuation.resumeWith(var1);
                        Unit var230 = Unit.INSTANCE;
                     } finally {
                        try {
                           InlineMarker.finallyStart(1);
                        } catch (Throwable var223) {
                           var10000 = var223;
                           var10001 = false;
                           break label1960;
                        }

                        label1916: {
                           if (var235 != null) {
                              try {
                                 if (!var235.clearThreadContext()) {
                                    break label1916;
                                 }
                              } catch (Throwable var222) {
                                 var10000 = var222;
                                 var10001 = false;
                                 break label1960;
                              }
                           }

                           try {
                              ThreadContextKt.restoreThreadContext(var237, var238);
                           } catch (Throwable var221) {
                              var10000 = var221;
                              var10001 = false;
                              break label1960;
                           }
                        }

                        try {
                           InlineMarker.finallyEnd(1);
                        } catch (Throwable var220) {
                           var10000 = var220;
                           var10001 = false;
                           break label1960;
                        }
                     }
                  }

                  while(true) {
                     boolean var4;
                     try {
                        var4 = var5.processUnconfinedEvent();
                     } catch (Throwable var224) {
                        var10000 = var224;
                        var10001 = false;
                        break;
                     }

                     if (!var4) {
                        InlineMarker.finallyStart(1);
                        break label1959;
                     }
                  }
               }

               Throwable var231 = var10000;
               boolean var24 = false;

               try {
                  var24 = true;
                  var6.handleFatalException(var231, (Throwable)null);
                  var24 = false;
               } finally {
                  if (var24) {
                     InlineMarker.finallyStart(1);
                     var5.decrementUseCount(true);
                     InlineMarker.finallyEnd(1);
                  }
               }

               InlineMarker.finallyStart(1);
            }

            var5.decrementUseCount(true);
            InlineMarker.finallyEnd(1);
         }
      }

   }

   public final boolean resumeCancelled(Object var1) {
      Job var2 = (Job)this.getContext().get((CoroutineContext.Key)Job.Key);
      if (var2 != null && !var2.isActive()) {
         Throwable var5 = (Throwable)var2.getCancellationException();
         this.cancelCompletedResult$kotlinx_coroutines_core(var1, var5);
         Continuation var4 = (Continuation)this;
         Result.Companion var3 = Result.Companion;
         var4.resumeWith(Result.constructor-impl(ResultKt.createFailure(var5)));
         return true;
      } else {
         return false;
      }
   }

   public final void resumeUndispatchedWith(Object var1) {
      Continuation var2 = this.continuation;
      Object var4 = this.countOrElement;
      CoroutineContext var3 = var2.getContext();
      var4 = ThreadContextKt.updateThreadContext(var3, var4);
      UndispatchedCoroutine var9;
      if (var4 != ThreadContextKt.NO_THREAD_ELEMENTS) {
         var9 = CoroutineContextKt.updateUndispatchedCompletion(var2, var3, var4);
      } else {
         var9 = null;
         UndispatchedCoroutine var5 = (UndispatchedCoroutine)null;
      }

      try {
         this.continuation.resumeWith(var1);
         Unit var8 = Unit.INSTANCE;
      } finally {
         InlineMarker.finallyStart(1);
         if (var9 == null || var9.clearThreadContext()) {
            ThreadContextKt.restoreThreadContext(var3, var4);
         }

         InlineMarker.finallyEnd(1);
      }

   }

   public void resumeWith(Object var1) {
      CoroutineContext var2 = this.continuation.getContext();
      Object var3 = CompletionStateKt.toState$default(var1, (Function1)null, 1, (Object)null);
      if (this.dispatcher.isDispatchNeeded(var2)) {
         this._state = var3;
         this.resumeMode = 0;
         this.dispatcher.dispatch(var2, (Runnable)this);
      } else {
         DebugKt.getASSERTIONS_ENABLED();
         EventLoop var48 = ThreadLocalEventLoop.INSTANCE.getEventLoop$kotlinx_coroutines_core();
         if (var48.isUnconfinedLoopActive()) {
            this._state = var3;
            this.resumeMode = 0;
            var48.dispatchUnconfined((DispatchedTask)this);
         } else {
            DispatchedTask var49 = (DispatchedTask)this;
            var48.incrementUseCount(true);

            Throwable var10000;
            label359: {
               Object var4;
               CoroutineContext var5;
               boolean var10001;
               try {
                  var5 = this.getContext();
                  var4 = ThreadContextKt.updateThreadContext(var5, this.countOrElement);
               } catch (Throwable var45) {
                  var10000 = var45;
                  var10001 = false;
                  break label359;
               }

               try {
                  this.continuation.resumeWith(var1);
                  Unit var46 = Unit.INSTANCE;
               } finally {
                  try {
                     ThreadContextKt.restoreThreadContext(var5, var4);
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label359;
                  }
               }

               label345:
               try {
                  while(var48.processUnconfinedEvent()) {
                  }

                  return;
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label345;
               }
            }

            Throwable var47 = var10000;

            try {
               var49.handleFatalException(var47, (Throwable)null);
            } finally {
               var48.decrementUseCount(true);
            }
         }
      }

   }

   public Object takeState$kotlinx_coroutines_core() {
      Object var2 = this._state;
      if (DebugKt.getASSERTIONS_ENABLED()) {
         boolean var1;
         if (var2 != DispatchedContinuationKt.access$getUNDEFINED$p()) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            throw new AssertionError();
         }
      }

      this._state = DispatchedContinuationKt.access$getUNDEFINED$p();
      return var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DispatchedContinuation[");
      var1.append(this.dispatcher);
      var1.append(", ");
      var1.append(DebugStringsKt.toDebugString(this.continuation));
      var1.append(']');
      return var1.toString();
   }

   public final Throwable tryReleaseClaimedContinuation(CancellableContinuation<?> var1) {
      while(true) {
         Object var2 = this._reusableCancellableContinuation;
         if (var2 == DispatchedContinuationKt.REUSABLE_CLAIMED) {
            if (!ExternalSyntheticBackportWithForwarding0.m(_reusableCancellableContinuation$FU, this, DispatchedContinuationKt.REUSABLE_CLAIMED, var1)) {
               continue;
            }

            return null;
         }

         if (var2 instanceof Throwable) {
            if (ExternalSyntheticBackportWithForwarding0.m(_reusableCancellableContinuation$FU, this, var2, (Object)null)) {
               return (Throwable)var2;
            }

            throw new IllegalArgumentException("Failed requirement.".toString());
         }

         throw new IllegalStateException(Intrinsics.stringPlus("Inconsistent state ", var2).toString());
      }
   }
}
