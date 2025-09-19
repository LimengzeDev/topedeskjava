package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012-\u0010\u0007\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\b¢\u0006\u0002\b\rø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u0013\u001a\u00020\u000bH\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u000bH\u0014J\b\u0010\u001d\u001a\u00020\u000bH\u0014R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"},
   d2 = {"Landroidx/lifecycle/CoroutineLiveData;", "T", "Landroidx/lifecycle/MediatorLiveData;", "context", "Lkotlin/coroutines/CoroutineContext;", "timeoutInMs", "", "block", "Lkotlin/Function2;", "Landroidx/lifecycle/LiveDataScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/coroutines/CoroutineContext;JLkotlin/jvm/functions/Function2;)V", "blockRunner", "Landroidx/lifecycle/BlockRunner;", "emittedSource", "Landroidx/lifecycle/EmittedSource;", "clearSource", "clearSource$lifecycle_livedata_ktx_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitSource", "Lkotlinx/coroutines/DisposableHandle;", "source", "Landroidx/lifecycle/LiveData;", "emitSource$lifecycle_livedata_ktx_release", "(Landroidx/lifecycle/LiveData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onActive", "onInactive", "lifecycle-livedata-ktx_release"},
   k = 1,
   mv = {1, 1, 15}
)
public final class CoroutineLiveData<T> extends MediatorLiveData<T> {
   private BlockRunner<T> blockRunner;
   private EmittedSource emittedSource;

   public CoroutineLiveData(CoroutineContext var1, long var2, Function2<? super LiveDataScope<T>, ? super Continuation<? super Unit>, ? extends Object> var4) {
      Intrinsics.checkParameterIsNotNull(var1, "context");
      Intrinsics.checkParameterIsNotNull(var4, "block");
      super();
      CompletableJob var5 = SupervisorKt.SupervisorJob((Job)var1.get((CoroutineContext.Key)Job.Key));
      this.blockRunner = new BlockRunner(this, var4, var2, CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(var1).plus((CoroutineContext)var5)), (Function0)(new Function0<Unit>(this) {
         final CoroutineLiveData this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            CoroutineLiveData var1 = this.this$0;
            BlockRunner var2 = (BlockRunner)null;
            var1.blockRunner = null;
         }
      }));
   }

   // $FF: synthetic method
   public CoroutineLiveData(CoroutineContext var1, long var2, Function2 var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var1 = (CoroutineContext)EmptyCoroutineContext.INSTANCE;
      }

      if ((var5 & 2) != 0) {
         var2 = 5000L;
      }

      this(var1, var2, var4);
   }

   // $FF: synthetic method
   public static final BlockRunner access$getBlockRunner$p(CoroutineLiveData var0) {
      return var0.blockRunner;
   }

   public final Object clearSource$lifecycle_livedata_ktx_release(Continuation<? super Unit> var1) {
      Object var5;
      label32: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var5 = var3;
               break label32;
            }
         }

         var5 = new ContinuationImpl(this, var1) {
            Object L$0;
            int label;
            Object result;
            final CoroutineLiveData this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.clearSource$lifecycle_livedata_ktx_release(this);
            }
         };
      }

      CoroutineLiveData var6;
      EmittedSource var8;
      label27: {
         Object var7 = ((<undefinedtype>)var5).result;
         Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var2 = ((<undefinedtype>)var5).label;
         if (var2 != 0) {
            if (var2 != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var6 = (CoroutineLiveData)((<undefinedtype>)var5).L$0;
            ResultKt.throwOnFailure(var7);
         } else {
            ResultKt.throwOnFailure(var7);
            var8 = this.emittedSource;
            if (var8 == null) {
               var6 = this;
               break label27;
            }

            ((<undefinedtype>)var5).L$0 = this;
            ((<undefinedtype>)var5).label = 1;
            var7 = var8.disposeNow((Continuation)var5);
            if (var7 == var4) {
               return var4;
            }

            var6 = this;
         }

         Unit var9 = (Unit)var7;
      }

      var8 = (EmittedSource)null;
      var6.emittedSource = null;
      return Unit.INSTANCE;
   }

   public final Object emitSource$lifecycle_livedata_ktx_release(LiveData<T> var1, Continuation<? super DisposableHandle> var2) {
      Object var8;
      label34: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var8 = var4;
               break label34;
            }
         }

         var8 = new ContinuationImpl(this, var2) {
            Object L$0;
            Object L$1;
            int label;
            Object result;
            final CoroutineLiveData this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.emitSource$lifecycle_livedata_ktx_release((LiveData)null, this);
            }
         };
      }

      CoroutineLiveData var7;
      label29: {
         Object var9 = ((<undefinedtype>)var8).result;
         Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var3 = ((<undefinedtype>)var8).label;
         LiveData var11;
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var1 = (LiveData)((<undefinedtype>)var8).L$1;
               var7 = (CoroutineLiveData)((<undefinedtype>)var8).L$0;
               ResultKt.throwOnFailure(var9);
               var8 = var9;
               break label29;
            }

            LiveData var5 = (LiveData)((<undefinedtype>)var8).L$1;
            var7 = (CoroutineLiveData)((<undefinedtype>)var8).L$0;
            ResultKt.throwOnFailure(var9);
            var11 = var5;
         } else {
            ResultKt.throwOnFailure(var9);
            ((<undefinedtype>)var8).L$0 = this;
            ((<undefinedtype>)var8).L$1 = var1;
            ((<undefinedtype>)var8).label = 1;
            if (this.clearSource$lifecycle_livedata_ktx_release((Continuation)var8) == var6) {
               return var6;
            }

            var11 = var1;
            var7 = this;
         }

         ((<undefinedtype>)var8).L$0 = var7;
         ((<undefinedtype>)var8).L$1 = var11;
         ((<undefinedtype>)var8).label = 2;
         var9 = CoroutineLiveDataKt.addDisposableSource(var7, var11, (Continuation)var8);
         var8 = var9;
         if (var9 == var6) {
            return var6;
         }
      }

      EmittedSource var10 = (EmittedSource)var8;
      var7.emittedSource = var10;
      return var10;
   }

   protected void onActive() {
      super.onActive();
      BlockRunner var1 = this.blockRunner;
      if (var1 != null) {
         var1.maybeRun();
      }

   }

   protected void onInactive() {
      super.onInactive();
      BlockRunner var1 = this.blockRunner;
      if (var1 != null) {
         var1.cancel();
      }

   }
}
