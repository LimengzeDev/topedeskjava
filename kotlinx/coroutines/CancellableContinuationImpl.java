package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.internal.Symbol;

@Metadata(
   d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\t\u0012\u0004\u0012\u00028\u00000\u008a\u00012\t\u0012\u0004\u0012\u00028\u00000\u008b\u00012\u00060tj\u0002`uB\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0012\u001a\u00020\u00112'\u0010\u000e\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0014j\u0002`\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0018J\u001e\u0010\u001b\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u0019H\u0082\b¢\u0006\u0004\b\u001b\u0010\u001cJ8\u0010\u001e\u001a\u00020\u00112!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u00142\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001e\u0010\u0018J\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b \u0010!J!\u0010%\u001a\u00020\u00112\b\u0010\"\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u001f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b&\u0010!J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010,\u001a\u00020\u0011H\u0000¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020\u0011H\u0002¢\u0006\u0004\b-\u0010+J\u0017\u0010/\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b/\u00100J\u0017\u00103\u001a\u00020\u000f2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b3\u00104J\u001b\u00108\u001a\u0004\u0018\u00010\u000f2\b\u00105\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b6\u00107J\u0011\u00109\u001a\u0004\u0018\u00010\bH\u0001¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\n\u0018\u00010;j\u0004\u0018\u0001`<H\u0016¢\u0006\u0004\b=\u0010>J\u001f\u0010A\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u00105\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b?\u0010@J\u000f\u0010B\u001a\u00020\u0011H\u0016¢\u0006\u0004\bB\u0010+J\u0011\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bD\u0010EJ8\u0010F\u001a\u00020\u00112'\u0010\u000e\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0014j\u0002`\u0017H\u0016¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\u001fH\u0002¢\u0006\u0004\bH\u0010IJ8\u0010J\u001a\u00020\r2'\u0010\u000e\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0014j\u0002`\u0017H\u0002¢\u0006\u0004\bJ\u0010KJB\u0010L\u001a\u00020\u00112'\u0010\u000e\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\u0014j\u0002`\u00172\b\u00105\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010O\u001a\u00020NH\u0014¢\u0006\u0004\bO\u0010PJ\u0017\u0010S\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\bQ\u0010RJ\u000f\u0010T\u001a\u00020\u0011H\u0002¢\u0006\u0004\bT\u0010+J\u000f\u0010U\u001a\u00020\u001fH\u0001¢\u0006\u0004\bU\u0010IJ<\u0010W\u001a\u00020\u00112\u0006\u0010V\u001a\u00028\u00002#\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0014H\u0016¢\u0006\u0004\bW\u0010XJH\u0010Y\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042%\b\u0002\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0014H\u0002¢\u0006\u0004\bY\u0010ZJ \u0010]\u001a\u00020\u00112\f\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000[H\u0016ø\u0001\u0000¢\u0006\u0004\b]\u0010)JZ\u0010`\u001a\u0004\u0018\u00010\b2\u0006\u00105\u001a\u00020^2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042#\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00142\b\u0010_\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b`\u0010aJ\u0011\u0010c\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\bb\u0010:J\u000f\u0010d\u001a\u00020NH\u0016¢\u0006\u0004\bd\u0010PJ\u000f\u0010e\u001a\u00020\u001fH\u0002¢\u0006\u0004\be\u0010IJ#\u0010e\u001a\u0004\u0018\u00010\b2\u0006\u0010V\u001a\u00028\u00002\b\u0010_\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\be\u0010fJH\u0010e\u001a\u0004\u0018\u00010\b2\u0006\u0010V\u001a\u00028\u00002\b\u0010_\u001a\u0004\u0018\u00010\b2#\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0014H\u0016¢\u0006\u0004\be\u0010gJJ\u0010i\u001a\u0004\u0018\u00010h2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010_\u001a\u0004\u0018\u00010\b2#\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0014H\u0002¢\u0006\u0004\bi\u0010jJ\u0019\u0010l\u001a\u0004\u0018\u00010\b2\u0006\u0010k\u001a\u00020\u000fH\u0016¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020\u001fH\u0002¢\u0006\u0004\bn\u0010IJ\u001b\u0010p\u001a\u00020\u0011*\u00020o2\u0006\u0010V\u001a\u00028\u0000H\u0016¢\u0006\u0004\bp\u0010qJ\u001b\u0010r\u001a\u00020\u0011*\u00020o2\u0006\u0010k\u001a\u00020\u000fH\u0016¢\u0006\u0004\br\u0010sR\u001c\u0010x\u001a\n\u0018\u00010tj\u0004\u0018\u0001`u8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bv\u0010wR\u001a\u0010z\u001a\u00020y8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0000X\u0080\u0004¢\u0006\r\n\u0004\b\u0003\u0010~\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0016\u0010\u0081\u0001\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010IR\u0016\u0010\u0082\u0001\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010IR\u0016\u0010\u0083\u0001\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010IR\u001b\u0010\u0084\u0001\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0017\u00105\u001a\u0004\u0018\u00010\b8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010:R\u0016\u0010\u0088\u0001\u001a\u00020N8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010P\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0089\u0001"},
   d2 = {"Lkotlinx/coroutines/CancellableContinuationImpl;", "T", "Lkotlin/coroutines/Continuation;", "delegate", "", "resumeMode", "<init>", "(Lkotlin/coroutines/Continuation;I)V", "", "proposedUpdate", "", "alreadyResumedError", "(Ljava/lang/Object;)Ljava/lang/Void;", "Lkotlinx/coroutines/CancelHandler;", "handler", "", "cause", "", "callCancelHandler", "(Lkotlinx/coroutines/CancelHandler;Ljava/lang/Throwable;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Throwable;)V", "Lkotlin/Function0;", "block", "callCancelHandlerSafely", "(Lkotlin/jvm/functions/Function0;)V", "onCancellation", "callOnCancellation", "", "cancel", "(Ljava/lang/Throwable;)Z", "takenState", "cancelCompletedResult$kotlinx_coroutines_core", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "cancelCompletedResult", "cancelLater", "token", "completeResume", "(Ljava/lang/Object;)V", "detachChild$kotlinx_coroutines_core", "()V", "detachChild", "detachChildIfNonResuable", "mode", "dispatchResume", "(I)V", "Lkotlinx/coroutines/Job;", "parent", "getContinuationCancellationCause", "(Lkotlinx/coroutines/Job;)Ljava/lang/Throwable;", "state", "getExceptionalResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "getExceptionalResult", "getResult", "()Ljava/lang/Object;", "Ljava/lang/StackTraceElement;", "Lkotlinx/coroutines/internal/StackTraceElement;", "getStackTraceElement", "()Ljava/lang/StackTraceElement;", "getSuccessfulResult$kotlinx_coroutines_core", "(Ljava/lang/Object;)Ljava/lang/Object;", "getSuccessfulResult", "initCancellability", "Lkotlinx/coroutines/DisposableHandle;", "installParentHandle", "()Lkotlinx/coroutines/DisposableHandle;", "invokeOnCancellation", "(Lkotlin/jvm/functions/Function1;)V", "isReusable", "()Z", "makeCancelHandler", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/CancelHandler;", "multipleHandlersError", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)V", "", "nameString", "()Ljava/lang/String;", "parentCancelled$kotlinx_coroutines_core", "(Ljava/lang/Throwable;)V", "parentCancelled", "releaseClaimedReusableContinuation", "resetStateReusable", "value", "resume", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "resumeImpl", "(Ljava/lang/Object;ILkotlin/jvm/functions/Function1;)V", "Lkotlin/Result;", "result", "resumeWith", "Lkotlinx/coroutines/NotCompleted;", "idempotent", "resumedState", "(Lkotlinx/coroutines/NotCompleted;Ljava/lang/Object;ILkotlin/jvm/functions/Function1;Ljava/lang/Object;)Ljava/lang/Object;", "takeState$kotlinx_coroutines_core", "takeState", "toString", "tryResume", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lkotlinx/coroutines/internal/Symbol;", "tryResumeImpl", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/internal/Symbol;", "exception", "tryResumeWithException", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "trySuspend", "Lkotlinx/coroutines/CoroutineDispatcher;", "resumeUndispatched", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Object;)V", "resumeUndispatchedWithException", "(Lkotlinx/coroutines/CoroutineDispatcher;Ljava/lang/Throwable;)V", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "Lkotlin/coroutines/Continuation;", "getDelegate$kotlinx_coroutines_core", "()Lkotlin/coroutines/Continuation;", "isActive", "isCancelled", "isCompleted", "parentHandle", "Lkotlinx/coroutines/DisposableHandle;", "getState$kotlinx_coroutines_core", "getStateDebugRepresentation", "stateDebugRepresentation", "kotlinx-coroutines-core", "Lkotlinx/coroutines/DispatchedTask;", "Lkotlinx/coroutines/CancellableContinuation;"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class CancellableContinuationImpl<T> extends DispatchedTask<T> implements CancellableContinuation<T>, CoroutineStackFrame {
   private static final AtomicIntegerFieldUpdater _decision$FU;
   private static final AtomicReferenceFieldUpdater _state$FU;
   private volatile int _decision;
   private volatile Object _state;
   private final CoroutineContext context;
   private final Continuation<T> delegate;
   private DisposableHandle parentHandle;

   static {
      Class var0 = CancellableContinuationImpl.class;
      _decision$FU = AtomicIntegerFieldUpdater.newUpdater(var0, "_decision");
      _state$FU = AtomicReferenceFieldUpdater.newUpdater(var0, Object.class, "_state");
   }

   public CancellableContinuationImpl(Continuation<? super T> var1, int var2) {
      super(var2);
      this.delegate = var1;
      if (DebugKt.getASSERTIONS_ENABLED()) {
         boolean var3;
         if (var2 != -1) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            throw new AssertionError();
         }
      }

      this.context = var1.getContext();
      this._decision = 0;
      this._state = Active.INSTANCE;
   }

   private final Void alreadyResumedError(Object var1) {
      throw new IllegalStateException(Intrinsics.stringPlus("Already resumed, but proposed with update ", var1).toString());
   }

   private final void callCancelHandler(Function1<? super Throwable, Unit> var1, Throwable var2) {
      try {
         var1.invoke(var2);
      } catch (Throwable var4) {
         CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), (Throwable)(new CompletionHandlerException(Intrinsics.stringPlus("Exception in invokeOnCancellation handler for ", this), var4)));
         return;
      }

   }

   private final void callCancelHandlerSafely(Function0<Unit> var1) {
      try {
         var1.invoke();
      } catch (Throwable var3) {
         CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), (Throwable)(new CompletionHandlerException(Intrinsics.stringPlus("Exception in invokeOnCancellation handler for ", this), var3)));
         return;
      }

   }

   private final boolean cancelLater(Throwable var1) {
      return !this.isReusable() ? false : ((DispatchedContinuation)this.delegate).postponeCancellation(var1);
   }

   private final void detachChildIfNonResuable() {
      if (!this.isReusable()) {
         this.detachChild$kotlinx_coroutines_core();
      }

   }

   private final void dispatchResume(int var1) {
      if (!this.tryResume()) {
         DispatchedTaskKt.dispatch((DispatchedTask)this, var1);
      }
   }

   private final String getStateDebugRepresentation() {
      Object var1 = this.getState$kotlinx_coroutines_core();
      String var2;
      if (var1 instanceof NotCompleted) {
         var2 = "Active";
      } else if (var1 instanceof CancelledContinuation) {
         var2 = "Cancelled";
      } else {
         var2 = "Completed";
      }

      return var2;
   }

   private final DisposableHandle installParentHandle() {
      Job var1 = (Job)this.getContext().get((CoroutineContext.Key)Job.Key);
      if (var1 == null) {
         return null;
      } else {
         DisposableHandle var2 = Job.DefaultImpls.invokeOnCompletion$default(var1, true, false, (Function1)((CompletionHandlerBase)(new ChildContinuation(this))), 2, (Object)null);
         this.parentHandle = var2;
         return var2;
      }
   }

   private final boolean isReusable() {
      boolean var1;
      if (DispatchedTaskKt.isReusableMode(this.resumeMode) && ((DispatchedContinuation)this.delegate).isReusable()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private final CancelHandler makeCancelHandler(Function1<? super Throwable, Unit> var1) {
      CancelHandler var2;
      if (var1 instanceof CancelHandler) {
         var2 = (CancelHandler)var1;
      } else {
         var2 = (CancelHandler)(new InvokeOnCancel(var1));
      }

      return var2;
   }

   private final void multipleHandlersError(Function1<? super Throwable, Unit> var1, Object var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("It's prohibited to register multiple handlers, tried to register ");
      var3.append(var1);
      var3.append(", already has ");
      var3.append(var2);
      throw new IllegalStateException(var3.toString().toString());
   }

   private final void releaseClaimedReusableContinuation() {
      Continuation var2 = this.delegate;
      boolean var1 = var2 instanceof DispatchedContinuation;
      Object var3 = null;
      DispatchedContinuation var4;
      if (var1) {
         var4 = (DispatchedContinuation)var2;
      } else {
         var4 = null;
      }

      Throwable var5;
      if (var4 == null) {
         var5 = (Throwable)var3;
      } else {
         var5 = var4.tryReleaseClaimedContinuation((CancellableContinuation)this);
      }

      if (var5 != null) {
         this.detachChild$kotlinx_coroutines_core();
         this.cancel(var5);
      }
   }

   private final void resumeImpl(Object var1, int var2, Function1<? super Throwable, Unit> var3) {
      while(true) {
         Object var5 = this._state;
         if (var5 instanceof NotCompleted) {
            Object var6 = this.resumedState((NotCompleted)var5, var1, var2, var3, (Object)null);
            if (!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var5, var6)) {
               continue;
            }

            this.detachChildIfNonResuable();
            this.dispatchResume(var2);
            return;
         }

         if (var5 instanceof CancelledContinuation) {
            CancelledContinuation var4 = (CancelledContinuation)var5;
            if (var4.makeResumed()) {
               if (var3 != null) {
                  this.callOnCancellation(var3, var4.cause);
               }

               return;
            }
         }

         this.alreadyResumedError(var1);
         throw new KotlinNothingValueException();
      }
   }

   // $FF: synthetic method
   static void resumeImpl$default(CancellableContinuationImpl var0, Object var1, int var2, Function1 var3, int var4, Object var5) {
      if (var5 == null) {
         if ((var4 & 4) != 0) {
            var3 = null;
         }

         var0.resumeImpl(var1, var2, var3);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
      }
   }

   private final Object resumedState(NotCompleted var1, Object var2, int var3, Function1<? super Throwable, Unit> var4, Object var5) {
      Object var8;
      if (var2 instanceof CompletedExceptionally) {
         boolean var7 = DebugKt.getASSERTIONS_ENABLED();
         boolean var6 = true;
         boolean var10;
         if (var7) {
            if (var5 == null) {
               var10 = true;
            } else {
               var10 = false;
            }

            if (!var10) {
               throw new AssertionError();
            }
         }

         var8 = var2;
         if (DebugKt.getASSERTIONS_ENABLED()) {
            if (var4 == null) {
               var10 = var6;
            } else {
               var10 = false;
            }

            if (!var10) {
               throw new AssertionError();
            }

            var8 = var2;
         }
      } else if (!DispatchedTaskKt.isCancellableMode(var3) && var5 == null) {
         var8 = var2;
      } else {
         if (var4 == null && (!(var1 instanceof CancelHandler) || var1 instanceof BeforeResumeCancelHandler)) {
            var8 = var2;
            if (var5 == null) {
               return var8;
            }
         }

         CancelHandler var9;
         if (var1 instanceof CancelHandler) {
            var9 = (CancelHandler)var1;
         } else {
            var9 = null;
         }

         var8 = new CompletedContinuation(var2, var9, var4, var5, (Throwable)null, 16, (DefaultConstructorMarker)null);
      }

      return var8;
   }

   private final boolean tryResume() {
      do {
         int var1 = this._decision;
         if (var1 != 0) {
            if (var1 == 1) {
               return false;
            }

            throw new IllegalStateException("Already resumed".toString());
         }
      } while(!_decision$FU.compareAndSet(this, 0, 2));

      return true;
   }

   private final Symbol tryResumeImpl(Object var1, Object var2, Function1<? super Throwable, Unit> var3) {
      while(true) {
         Object var6 = this._state;
         Object var5;
         if (var6 instanceof NotCompleted) {
            var5 = this.resumedState((NotCompleted)var6, var1, this.resumeMode, var3, var2);
            if (!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var6, var5)) {
               continue;
            }

            this.detachChildIfNonResuable();
            return CancellableContinuationImplKt.RESUME_TOKEN;
         }

         boolean var4 = var6 instanceof CompletedContinuation;
         var5 = null;
         Symbol var8 = (Symbol)var5;
         if (var4) {
            if (var2 != null) {
               CompletedContinuation var9 = (CompletedContinuation)var6;
               if (var9.idempotentResume == var2) {
                  if (DebugKt.getASSERTIONS_ENABLED() && !Intrinsics.areEqual(var9.result, var1)) {
                     throw new AssertionError();
                  }

                  var8 = CancellableContinuationImplKt.RESUME_TOKEN;
                  return var8;
               }
            }

            Symbol var7 = (Symbol)null;
            var8 = (Symbol)var5;
         }

         return var8;
      }
   }

   private final boolean trySuspend() {
      do {
         int var1 = this._decision;
         if (var1 != 0) {
            if (var1 == 2) {
               return false;
            }

            throw new IllegalStateException("Already suspended".toString());
         }
      } while(!_decision$FU.compareAndSet(this, 0, 1));

      return true;
   }

   public final void callCancelHandler(CancelHandler var1, Throwable var2) {
      try {
         var1.invoke(var2);
      } catch (Throwable var4) {
         CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), (Throwable)(new CompletionHandlerException(Intrinsics.stringPlus("Exception in invokeOnCancellation handler for ", this), var4)));
         return;
      }

   }

   public final void callOnCancellation(Function1<? super Throwable, Unit> var1, Throwable var2) {
      try {
         var1.invoke(var2);
      } catch (Throwable var4) {
         CoroutineExceptionHandlerKt.handleCoroutineException(this.getContext(), (Throwable)(new CompletionHandlerException(Intrinsics.stringPlus("Exception in resume onCancellation handler for ", this), var4)));
         return;
      }

   }

   public boolean cancel(Throwable var1) {
      boolean var2;
      Object var3;
      CancelledContinuation var6;
      do {
         var3 = this._state;
         if (!(var3 instanceof NotCompleted)) {
            return false;
         }

         Continuation var4 = (Continuation)this;
         var2 = var3 instanceof CancelHandler;
         var6 = new CancelledContinuation(var4, var1, var2);
      } while(!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var3, var6));

      CancelHandler var5;
      if (var2) {
         var5 = (CancelHandler)var3;
      } else {
         var5 = null;
      }

      if (var5 != null) {
         this.callCancelHandler(var5, var1);
      }

      this.detachChildIfNonResuable();
      this.dispatchResume(this.resumeMode);
      return true;
   }

   public void cancelCompletedResult$kotlinx_coroutines_core(Object var1, Throwable var2) {
      while(true) {
         Object var4 = this._state;
         if (!(var4 instanceof NotCompleted)) {
            if (var4 instanceof CompletedExceptionally) {
               return;
            }

            if (var4 instanceof CompletedContinuation) {
               CompletedContinuation var5 = (CompletedContinuation)var4;
               if (var5.getCancelled() ^ true) {
                  CompletedContinuation var3 = CompletedContinuation.copy$default(var5, (Object)null, (CancelHandler)null, (Function1)null, (Object)null, var2, 15, (Object)null);
                  if (!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var4, var3)) {
                     continue;
                  }

                  var5.invokeHandlers(this, var2);
                  return;
               }

               throw new IllegalStateException("Must be called at most once".toString());
            }

            if (!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var4, new CompletedContinuation(var4, (CancelHandler)null, (Function1)null, (Object)null, var2, 14, (DefaultConstructorMarker)null))) {
               continue;
            }

            return;
         }

         throw new IllegalStateException("Not completed".toString());
      }
   }

   public void completeResume(Object var1) {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         boolean var2;
         if (var1 == CancellableContinuationImplKt.RESUME_TOKEN) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            throw new AssertionError();
         }
      }

      this.dispatchResume(this.resumeMode);
   }

   public final void detachChild$kotlinx_coroutines_core() {
      DisposableHandle var1 = this.parentHandle;
      if (var1 != null) {
         var1.dispose();
         this.parentHandle = (DisposableHandle)NonDisposableHandle.INSTANCE;
      }
   }

   public CoroutineStackFrame getCallerFrame() {
      Continuation var1 = this.delegate;
      CoroutineStackFrame var2;
      if (var1 instanceof CoroutineStackFrame) {
         var2 = (CoroutineStackFrame)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   public CoroutineContext getContext() {
      return this.context;
   }

   public Throwable getContinuationCancellationCause(Job var1) {
      return (Throwable)var1.getCancellationException();
   }

   public final Continuation<T> getDelegate$kotlinx_coroutines_core() {
      return this.delegate;
   }

   public Throwable getExceptionalResult$kotlinx_coroutines_core(Object var1) {
      Throwable var2 = super.getExceptionalResult$kotlinx_coroutines_core(var1);
      Throwable var4;
      if (var2 == null) {
         var4 = null;
      } else {
         Continuation var3 = this.getDelegate$kotlinx_coroutines_core();
         var4 = var2;
         if (DebugKt.getRECOVER_STACK_TRACES()) {
            if (!(var3 instanceof CoroutineStackFrame)) {
               var4 = var2;
            } else {
               var4 = StackTraceRecoveryKt.access$recoverFromStackFrame(var2, (CoroutineStackFrame)var3);
            }
         }
      }

      return var4;
   }

   public final Object getResult() {
      boolean var1 = this.isReusable();
      if (this.trySuspend()) {
         if (this.parentHandle == null) {
            this.installParentHandle();
         }

         if (var1) {
            this.releaseClaimedReusableContinuation();
         }

         return IntrinsicsKt.getCOROUTINE_SUSPENDED();
      } else {
         if (var1) {
            this.releaseClaimedReusableContinuation();
         }

         Object var2 = this.getState$kotlinx_coroutines_core();
         Throwable var4;
         Continuation var5;
         Throwable var6;
         if (var2 instanceof CompletedExceptionally) {
            var6 = ((CompletedExceptionally)var2).cause;
            var4 = var6;
            if (DebugKt.getRECOVER_STACK_TRACES()) {
               var5 = (Continuation)this;
               if (!(var5 instanceof CoroutineStackFrame)) {
                  var4 = var6;
               } else {
                  var4 = StackTraceRecoveryKt.access$recoverFromStackFrame(var6, (CoroutineStackFrame)var5);
               }
            }

            throw var4;
         } else {
            if (DispatchedTaskKt.isCancellableMode(this.resumeMode)) {
               Job var3 = (Job)this.getContext().get((CoroutineContext.Key)Job.Key);
               if (var3 != null && !var3.isActive()) {
                  var6 = (Throwable)var3.getCancellationException();
                  this.cancelCompletedResult$kotlinx_coroutines_core(var2, var6);
                  var4 = var6;
                  if (DebugKt.getRECOVER_STACK_TRACES()) {
                     var5 = (Continuation)this;
                     if (!(var5 instanceof CoroutineStackFrame)) {
                        var4 = var6;
                     } else {
                        var4 = StackTraceRecoveryKt.access$recoverFromStackFrame(var6, (CoroutineStackFrame)var5);
                     }
                  }

                  throw var4;
               }
            }

            return this.getSuccessfulResult$kotlinx_coroutines_core(var2);
         }
      }
   }

   public StackTraceElement getStackTraceElement() {
      return null;
   }

   public final Object getState$kotlinx_coroutines_core() {
      return this._state;
   }

   public <T> T getSuccessfulResult$kotlinx_coroutines_core(Object var1) {
      Object var2 = var1;
      if (var1 instanceof CompletedContinuation) {
         var2 = ((CompletedContinuation)var1).result;
      }

      return var2;
   }

   public void initCancellability() {
      DisposableHandle var1 = this.installParentHandle();
      if (var1 != null) {
         if (this.isCompleted()) {
            var1.dispose();
            this.parentHandle = (DisposableHandle)NonDisposableHandle.INSTANCE;
         }

      }
   }

   public void invokeOnCancellation(Function1<? super Throwable, Unit> var1) {
      CancelHandler var3 = this.makeCancelHandler(var1);

      Object var4;
      do {
         while(true) {
            var4 = this._state;
            if (var4 instanceof Active) {
               break;
            }

            if (var4 instanceof CancelHandler) {
               this.multipleHandlersError(var1, var4);
            } else {
               boolean var2 = var4 instanceof CompletedExceptionally;
               if (var2) {
                  CompletedExceptionally var6 = (CompletedExceptionally)var4;
                  if (!var6.makeHandled()) {
                     this.multipleHandlersError(var1, var4);
                  }

                  if (var4 instanceof CancelledContinuation) {
                     var4 = null;
                     if (!var2) {
                        var6 = null;
                     }

                     Throwable var7;
                     if (var6 == null) {
                        var7 = (Throwable)var4;
                     } else {
                        var7 = var6.cause;
                     }

                     this.callCancelHandler(var1, var7);
                  }

                  return;
               }

               CompletedContinuation var5;
               if (var4 instanceof CompletedContinuation) {
                  var5 = (CompletedContinuation)var4;
                  if (var5.cancelHandler != null) {
                     this.multipleHandlersError(var1, var4);
                  }

                  if (var3 instanceof BeforeResumeCancelHandler) {
                     return;
                  }

                  if (var5.getCancelled()) {
                     this.callCancelHandler(var1, var5.cancelCause);
                     return;
                  }

                  var5 = CompletedContinuation.copy$default(var5, (Object)null, var3, (Function1)null, (Object)null, (Throwable)null, 29, (Object)null);
                  if (ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var4, var5)) {
                     return;
                  }
               } else {
                  if (var3 instanceof BeforeResumeCancelHandler) {
                     return;
                  }

                  var5 = new CompletedContinuation(var4, var3, (Function1)null, (Object)null, (Throwable)null, 28, (DefaultConstructorMarker)null);
                  if (ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var4, var5)) {
                     return;
                  }
               }
            }
         }
      } while(!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var4, var3));

   }

   public boolean isActive() {
      return this.getState$kotlinx_coroutines_core() instanceof NotCompleted;
   }

   public boolean isCancelled() {
      return this.getState$kotlinx_coroutines_core() instanceof CancelledContinuation;
   }

   public boolean isCompleted() {
      return this.getState$kotlinx_coroutines_core() instanceof NotCompleted ^ true;
   }

   protected String nameString() {
      return "CancellableContinuation";
   }

   public final void parentCancelled$kotlinx_coroutines_core(Throwable var1) {
      if (!this.cancelLater(var1)) {
         this.cancel(var1);
         this.detachChildIfNonResuable();
      }
   }

   public final boolean resetStateReusable() {
      boolean var1;
      if (DebugKt.getASSERTIONS_ENABLED()) {
         if (this.resumeMode == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            throw new AssertionError();
         }
      }

      if (DebugKt.getASSERTIONS_ENABLED()) {
         if (this.parentHandle != NonDisposableHandle.INSTANCE) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            throw new AssertionError();
         }
      }

      Object var2 = this._state;
      if (DebugKt.getASSERTIONS_ENABLED() && !(var2 instanceof NotCompleted ^ true)) {
         throw new AssertionError();
      } else if (var2 instanceof CompletedContinuation && ((CompletedContinuation)var2).idempotentResume != null) {
         this.detachChild$kotlinx_coroutines_core();
         return false;
      } else {
         this._decision = 0;
         this._state = Active.INSTANCE;
         return true;
      }
   }

   public void resume(T var1, Function1<? super Throwable, Unit> var2) {
      this.resumeImpl(var1, this.resumeMode, var2);
   }

   public void resumeUndispatched(CoroutineDispatcher var1, T var2) {
      Continuation var5 = this.delegate;
      boolean var4 = var5 instanceof DispatchedContinuation;
      Object var6 = null;
      DispatchedContinuation var7;
      if (var4) {
         var7 = (DispatchedContinuation)var5;
      } else {
         var7 = null;
      }

      CoroutineDispatcher var8;
      if (var7 == null) {
         var8 = (CoroutineDispatcher)var6;
      } else {
         var8 = var7.dispatcher;
      }

      int var3;
      if (var8 == var1) {
         var3 = 4;
      } else {
         var3 = this.resumeMode;
      }

      resumeImpl$default(this, var2, var3, (Function1)null, 4, (Object)null);
   }

   public void resumeUndispatchedWithException(CoroutineDispatcher var1, Throwable var2) {
      Continuation var5 = this.delegate;
      boolean var4 = var5 instanceof DispatchedContinuation;
      Object var6 = null;
      DispatchedContinuation var9;
      if (var4) {
         var9 = (DispatchedContinuation)var5;
      } else {
         var9 = null;
      }

      CompletedExceptionally var7 = new CompletedExceptionally(var2, false, 2, (DefaultConstructorMarker)null);
      CoroutineDispatcher var8;
      if (var9 == null) {
         var8 = (CoroutineDispatcher)var6;
      } else {
         var8 = var9.dispatcher;
      }

      int var3;
      if (var8 == var1) {
         var3 = 4;
      } else {
         var3 = this.resumeMode;
      }

      resumeImpl$default(this, var7, var3, (Function1)null, 4, (Object)null);
   }

   public void resumeWith(Object var1) {
      resumeImpl$default(this, CompletionStateKt.toState(var1, (CancellableContinuation)this), this.resumeMode, (Function1)null, 4, (Object)null);
   }

   public Object takeState$kotlinx_coroutines_core() {
      return this.getState$kotlinx_coroutines_core();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.nameString());
      var1.append('(');
      var1.append(DebugStringsKt.toDebugString(this.delegate));
      var1.append("){");
      var1.append(this.getStateDebugRepresentation());
      var1.append("}@");
      var1.append(DebugStringsKt.getHexAddress(this));
      return var1.toString();
   }

   public Object tryResume(T var1, Object var2) {
      return this.tryResumeImpl(var1, var2, (Function1)null);
   }

   public Object tryResume(T var1, Object var2, Function1<? super Throwable, Unit> var3) {
      return this.tryResumeImpl(var1, var2, var3);
   }

   public Object tryResumeWithException(Throwable var1) {
      return this.tryResumeImpl(new CompletedExceptionally(var1, false, 2, (DefaultConstructorMarker)null), (Object)null, (Function1)null);
   }
}
