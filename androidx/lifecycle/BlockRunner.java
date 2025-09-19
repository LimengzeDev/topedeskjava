package androidx.lifecycle;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.Job.DefaultImpls;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002Bc\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012-\u0010\u0005\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006¢\u0006\u0002\b\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\b\u0010\u0016\u001a\u00020\tH\u0007J\b\u0010\u0017\u001a\u00020\tH\u0007R:\u0010\u0005\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006¢\u0006\u0002\b\nX\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"},
   d2 = {"Landroidx/lifecycle/BlockRunner;", "T", "", "liveData", "Landroidx/lifecycle/CoroutineLiveData;", "block", "Lkotlin/Function2;", "Landroidx/lifecycle/LiveDataScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "timeoutInMs", "", "scope", "Lkotlinx/coroutines/CoroutineScope;", "onDone", "Lkotlin/Function0;", "(Landroidx/lifecycle/CoroutineLiveData;Lkotlin/jvm/functions/Function2;JLkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/jvm/functions/Function2;", "cancellationJob", "Lkotlinx/coroutines/Job;", "runningJob", "cancel", "maybeRun", "lifecycle-livedata-ktx_release"},
   k = 1,
   mv = {1, 1, 15}
)
public final class BlockRunner<T> {
   private final Function2<LiveDataScope<T>, Continuation<? super Unit>, Object> block;
   private Job cancellationJob;
   private final CoroutineLiveData<T> liveData;
   private final Function0<Unit> onDone;
   private Job runningJob;
   private final CoroutineScope scope;
   private final long timeoutInMs;

   public BlockRunner(CoroutineLiveData<T> var1, Function2<? super LiveDataScope<T>, ? super Continuation<? super Unit>, ? extends Object> var2, long var3, CoroutineScope var5, Function0<Unit> var6) {
      Intrinsics.checkParameterIsNotNull(var1, "liveData");
      Intrinsics.checkParameterIsNotNull(var2, "block");
      Intrinsics.checkParameterIsNotNull(var5, "scope");
      Intrinsics.checkParameterIsNotNull(var6, "onDone");
      super();
      this.liveData = var1;
      this.block = var2;
      this.timeoutInMs = var3;
      this.scope = var5;
      this.onDone = var6;
   }

   public final void cancel() {
      if (this.cancellationJob == null) {
         this.cancellationJob = BuildersKt.launch$default(this.scope, (CoroutineContext)Dispatchers.getMain().getImmediate(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
            Object L$0;
            int label;
            private CoroutineScope p$;
            final BlockRunner this$0;

            {
               this.this$0 = var1;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               Intrinsics.checkParameterIsNotNull(var2, "completion");
               Function2 var3 = new <anonymous constructor>(this.this$0, var2);
               var3.p$ = (CoroutineScope)var1;
               return var3;
            }

            public final Object invoke(Object var1, Object var2) {
               return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  CoroutineScope var9 = (CoroutineScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  CoroutineScope var6 = this.p$;
                  long var3 = this.this$0.timeoutInMs;
                  this.L$0 = var6;
                  this.label = 1;
                  if (DelayKt.delay(var3, this) == var5) {
                     return var5;
                  }
               }

               if (!this.this$0.liveData.hasActiveObservers()) {
                  Job var7 = this.this$0.runningJob;
                  if (var7 != null) {
                     DefaultImpls.cancel$default(var7, (CancellationException)null, 1, (Object)null);
                  }

                  BlockRunner var8 = this.this$0;
                  Job var10 = (Job)null;
                  var8.runningJob = null;
               }

               return Unit.INSTANCE;
            }
         }), 2, (Object)null);
      } else {
         throw (Throwable)(new IllegalStateException("Cancel call cannot happen without a maybeRun".toString()));
      }
   }

   public final void maybeRun() {
      Job var1 = this.cancellationJob;
      if (var1 != null) {
         DefaultImpls.cancel$default(var1, (CancellationException)null, 1, (Object)null);
      }

      var1 = (Job)null;
      this.cancellationJob = null;
      if (this.runningJob == null) {
         this.runningJob = BuildersKt.launch$default(this.scope, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
            Object L$0;
            Object L$1;
            int label;
            private CoroutineScope p$;
            final BlockRunner this$0;

            {
               this.this$0 = var1;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               Intrinsics.checkParameterIsNotNull(var2, "completion");
               Function2 var3 = new <anonymous constructor>(this.this$0, var2);
               var3.p$ = (CoroutineScope)var1;
               return var3;
            }

            public final Object invoke(Object var1, Object var2) {
               return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  LiveDataScopeImpl var7 = (LiveDataScopeImpl)this.L$1;
                  CoroutineScope var8 = (CoroutineScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  CoroutineScope var5 = this.p$;
                  LiveDataScopeImpl var4 = new LiveDataScopeImpl(this.this$0.liveData, var5.getCoroutineContext());
                  Function2 var6 = this.this$0.block;
                  this.L$0 = var5;
                  this.L$1 = var4;
                  this.label = 1;
                  if (var6.invoke(var4, this) == var3) {
                     return var3;
                  }
               }

               this.this$0.onDone.invoke();
               return Unit.INSTANCE;
            }
         }), 3, (Object)null);
      }
   }
}
