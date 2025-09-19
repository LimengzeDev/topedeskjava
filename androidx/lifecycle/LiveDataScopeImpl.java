package androidx.lifecycle;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0019\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0018R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00018\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR \u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"},
   d2 = {"Landroidx/lifecycle/LiveDataScopeImpl;", "T", "Landroidx/lifecycle/LiveDataScope;", "target", "Landroidx/lifecycle/CoroutineLiveData;", "context", "Lkotlin/coroutines/CoroutineContext;", "(Landroidx/lifecycle/CoroutineLiveData;Lkotlin/coroutines/CoroutineContext;)V", "coroutineContext", "latestValue", "getLatestValue", "()Ljava/lang/Object;", "getTarget$lifecycle_livedata_ktx_release", "()Landroidx/lifecycle/CoroutineLiveData;", "setTarget$lifecycle_livedata_ktx_release", "(Landroidx/lifecycle/CoroutineLiveData;)V", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitSource", "Lkotlinx/coroutines/DisposableHandle;", "source", "Landroidx/lifecycle/LiveData;", "(Landroidx/lifecycle/LiveData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lifecycle-livedata-ktx_release"},
   k = 1,
   mv = {1, 1, 15}
)
public final class LiveDataScopeImpl<T> implements LiveDataScope<T> {
   private final CoroutineContext coroutineContext;
   private CoroutineLiveData<T> target;

   public LiveDataScopeImpl(CoroutineLiveData<T> var1, CoroutineContext var2) {
      Intrinsics.checkParameterIsNotNull(var1, "target");
      Intrinsics.checkParameterIsNotNull(var2, "context");
      super();
      this.target = var1;
      this.coroutineContext = var2.plus((CoroutineContext)Dispatchers.getMain().getImmediate());
   }

   public Object emit(T var1, Continuation<? super Unit> var2) {
      return BuildersKt.withContext(this.coroutineContext, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, (Continuation)null) {
         final Object $value;
         Object L$0;
         int label;
         private CoroutineScope p$;
         final LiveDataScopeImpl this$0;

         {
            this.this$0 = var1;
            this.$value = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Intrinsics.checkParameterIsNotNull(var2, "completion");
            Function2 var3 = new <anonymous constructor>(this.this$0, this.$value, var2);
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

               CoroutineScope var6 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               CoroutineScope var4 = this.p$;
               CoroutineLiveData var5 = this.this$0.getTarget$lifecycle_livedata_ktx_release();
               this.L$0 = var4;
               this.label = 1;
               if (var5.clearSource$lifecycle_livedata_ktx_release(this) == var3) {
                  return var3;
               }
            }

            this.this$0.getTarget$lifecycle_livedata_ktx_release().setValue(this.$value);
            return Unit.INSTANCE;
         }
      }), var2);
   }

   public Object emitSource(LiveData<T> var1, Continuation<? super DisposableHandle> var2) {
      return BuildersKt.withContext(this.coroutineContext, (Function2)(new Function2<CoroutineScope, Continuation<? super DisposableHandle>, Object>(this, var1, (Continuation)null) {
         final LiveData $source;
         Object L$0;
         int label;
         private CoroutineScope p$;
         final LiveDataScopeImpl this$0;

         {
            this.this$0 = var1;
            this.$source = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Intrinsics.checkParameterIsNotNull(var2, "completion");
            Function2 var3 = new <anonymous constructor>(this.this$0, this.$source, var2);
            var3.p$ = (CoroutineScope)var1;
            return var3;
         }

         public final Object invoke(Object var1, Object var2) {
            return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            CoroutineScope var3;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var3 = (CoroutineScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               var3 = this.p$;
               CoroutineLiveData var6 = this.this$0.getTarget$lifecycle_livedata_ktx_release();
               LiveData var5 = this.$source;
               this.L$0 = var3;
               this.label = 1;
               Object var7 = var6.emitSource$lifecycle_livedata_ktx_release(var5, this);
               var1 = var7;
               if (var7 == var4) {
                  return var4;
               }
            }

            return var1;
         }
      }), var2);
   }

   public T getLatestValue() {
      return this.target.getValue();
   }

   public final CoroutineLiveData<T> getTarget$lifecycle_livedata_ktx_release() {
      return this.target;
   }

   public final void setTarget$lifecycle_livedata_ktx_release(CoroutineLiveData<T> var1) {
      Intrinsics.checkParameterIsNotNull(var1, "<set-?>");
      this.target = var1;
   }
}
