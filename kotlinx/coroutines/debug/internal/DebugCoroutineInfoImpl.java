package kotlinx.coroutines.debug.internal;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

@Metadata(
   d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002J\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\b\u0010$\u001a\u00020\u000eH\u0016J!\u0010%\u001a\u00020&2\u0006\u0010 \u001a\u00020\u000e2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030(H\u0000¢\u0006\u0002\b)J%\u0010*\u001a\u00020&*\b\u0012\u0004\u0012\u00020\u00150+2\b\u0010'\u001a\u0004\u0018\u00010\fH\u0082Pø\u0001\u0000¢\u0006\u0002\u0010,R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R(\u0010\u0019\u001a\u0004\u0018\u00010\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\f8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u001f8\u0000@\u0000X\u0081\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006-"},
   d2 = {"Lkotlinx/coroutines/debug/internal/DebugCoroutineInfoImpl;", "", "context", "Lkotlin/coroutines/CoroutineContext;", "creationStackBottom", "Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "sequenceNumber", "", "(Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/debug/internal/StackTraceFrame;J)V", "_context", "Ljava/lang/ref/WeakReference;", "_lastObservedFrame", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "_state", "", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "getCreationStackBottom", "()Lkotlinx/coroutines/debug/internal/StackTraceFrame;", "creationStackTrace", "", "Ljava/lang/StackTraceElement;", "getCreationStackTrace", "()Ljava/util/List;", "value", "lastObservedFrame", "getLastObservedFrame$kotlinx_coroutines_core", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "setLastObservedFrame$kotlinx_coroutines_core", "(Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;)V", "lastObservedThread", "Ljava/lang/Thread;", "state", "getState", "()Ljava/lang/String;", "lastObservedStackTrace", "toString", "updateState", "", "frame", "Lkotlin/coroutines/Continuation;", "updateState$kotlinx_coroutines_core", "yieldFrames", "Lkotlin/sequences/SequenceScope;", "(Lkotlin/sequences/SequenceScope;Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DebugCoroutineInfoImpl {
   private final WeakReference<CoroutineContext> _context;
   private WeakReference<CoroutineStackFrame> _lastObservedFrame;
   private String _state;
   private final StackTraceFrame creationStackBottom;
   public Thread lastObservedThread;
   public final long sequenceNumber;

   public DebugCoroutineInfoImpl(CoroutineContext var1, StackTraceFrame var2, long var3) {
      this.creationStackBottom = var2;
      this.sequenceNumber = var3;
      this._context = new WeakReference(var1);
      this._state = "CREATED";
   }

   private final List<StackTraceElement> creationStackTrace() {
      StackTraceFrame var1 = this.creationStackBottom;
      return var1 == null ? CollectionsKt.emptyList() : SequencesKt.toList(SequencesKt.sequence((Function2)(new Function2<SequenceScope<? super StackTraceElement>, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final StackTraceFrame $bottom;
         private Object L$0;
         int label;
         final DebugCoroutineInfoImpl this$0;

         {
            this.this$0 = var1;
            this.$bottom = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.this$0, this.$bottom, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(SequenceScope<? super StackTraceElement> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               SequenceScope var6 = (SequenceScope)this.L$0;
               DebugCoroutineInfoImpl var7 = this.this$0;
               CoroutineStackFrame var5 = this.$bottom.getCallerFrame();
               Continuation var4 = (Continuation)this;
               this.label = 1;
               if (var7.yieldFrames(var6, var5, var4) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      })));
   }

   private final Object yieldFrames(SequenceScope<? super StackTraceElement> var1, CoroutineStackFrame var2, Continuation<? super Unit> var3) {
      Object var10;
      label33: {
         if (var3 instanceof <undefinedtype>) {
            <undefinedtype> var5 = (<undefinedtype>)var3;
            if ((var5.label & Integer.MIN_VALUE) != 0) {
               var5.label += Integer.MIN_VALUE;
               var10 = var5;
               break label33;
            }
         }

         var10 = new ContinuationImpl(this, var3) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;
            final DebugCoroutineInfoImpl this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.yieldFrames((SequenceScope)null, (CoroutineStackFrame)null, (Continuation)this);
            }
         };
      }

      Object var6 = ((<undefinedtype>)var10).result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var4 = ((<undefinedtype>)var10).label;
      DebugCoroutineInfoImpl var8;
      SequenceScope var9;
      CoroutineStackFrame var11;
      SequenceScope var12;
      SequenceScope var13;
      if (var4 != 0) {
         if (var4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var11 = (CoroutineStackFrame)((<undefinedtype>)var10).L$2;
         var9 = (SequenceScope)((<undefinedtype>)var10).L$1;
         var8 = (DebugCoroutineInfoImpl)((<undefinedtype>)var10).L$0;
         ResultKt.throwOnFailure(var6);
         var13 = var9;
         var2 = var11;
         var12 = var13;
         var2 = var2.getCallerFrame();
         if (var2 == null) {
            return Unit.INSTANCE;
         }

         if (var2 == null) {
            return Unit.INSTANCE;
         }
      } else {
         ResultKt.throwOnFailure(var6);
         var12 = var1;
         var8 = this;
         if (var2 == null) {
            return Unit.INSTANCE;
         }
      }

      do {
         StackTraceElement var14 = var2.getStackTraceElement();
         if (var14 != null) {
            ((<undefinedtype>)var10).L$0 = var8;
            ((<undefinedtype>)var10).L$1 = var12;
            ((<undefinedtype>)var10).L$2 = var2;
            ((<undefinedtype>)var10).label = 1;
            if (var12.yield(var14, (Continuation)var10) == var7) {
               return var7;
            }

            CoroutineStackFrame var15 = var2;
            var9 = var12;
            var11 = var15;
            var13 = var9;
            var2 = var11;
            var12 = var13;
         }

         var2 = var2.getCallerFrame();
         if (var2 == null) {
            return Unit.INSTANCE;
         }
      } while(var2 != null);

      return Unit.INSTANCE;
   }

   public final CoroutineContext getContext() {
      return (CoroutineContext)this._context.get();
   }

   public final StackTraceFrame getCreationStackBottom() {
      return this.creationStackBottom;
   }

   public final List<StackTraceElement> getCreationStackTrace() {
      return this.creationStackTrace();
   }

   public final CoroutineStackFrame getLastObservedFrame$kotlinx_coroutines_core() {
      WeakReference var1 = this._lastObservedFrame;
      CoroutineStackFrame var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = (CoroutineStackFrame)var1.get();
      }

      return var2;
   }

   public final String getState() {
      return this._state;
   }

   public final List<StackTraceElement> lastObservedStackTrace() {
      CoroutineStackFrame var1 = this.getLastObservedFrame$kotlinx_coroutines_core();
      if (var1 == null) {
         return CollectionsKt.emptyList();
      } else {
         ArrayList var2;
         for(var2 = new ArrayList(); var1 != null; var1 = var1.getCallerFrame()) {
            StackTraceElement var3 = var1.getStackTraceElement();
            if (var3 != null) {
               var2.add(var3);
            }
         }

         return (List)var2;
      }
   }

   public final void setLastObservedFrame$kotlinx_coroutines_core(CoroutineStackFrame var1) {
      WeakReference var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = new WeakReference(var1);
      }

      this._lastObservedFrame = var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DebugCoroutineInfo(state=");
      var1.append(this.getState());
      var1.append(",context=");
      var1.append(this.getContext());
      var1.append(')');
      return var1.toString();
   }

   public final void updateState$kotlinx_coroutines_core(String var1, Continuation<?> var2) {
      if (!Intrinsics.areEqual(this._state, var1) || !Intrinsics.areEqual(var1, "SUSPENDED") || this.getLastObservedFrame$kotlinx_coroutines_core() == null) {
         this._state = var1;
         boolean var3 = var2 instanceof CoroutineStackFrame;
         Object var4 = null;
         CoroutineStackFrame var6;
         if (var3) {
            var6 = (CoroutineStackFrame)var2;
         } else {
            var6 = null;
         }

         this.setLastObservedFrame$kotlinx_coroutines_core(var6);
         Thread var5;
         if (Intrinsics.areEqual(var1, "RUNNING")) {
            var5 = Thread.currentThread();
         } else {
            var5 = (Thread)null;
            var5 = (Thread)var4;
         }

         this.lastObservedThread = var5;
      }
   }
}
