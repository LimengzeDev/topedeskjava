package androidx.databinding;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.Job.DefaultImpls;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"Landroidx/databinding/ViewDataBindingKtx;", "", "()V", "CREATE_STATE_FLOW_LISTENER", "Landroidx/databinding/CreateWeakListener;", "updateStateFlowRegistration", "", "viewDataBinding", "Landroidx/databinding/ViewDataBinding;", "localFieldId", "", "observable", "Lkotlinx/coroutines/flow/Flow;", "StateFlowListener", "databindingKtx_release"},
   k = 1,
   mv = {1, 4, 2}
)
public final class ViewDataBindingKtx {
   private static final CreateWeakListener CREATE_STATE_FLOW_LISTENER;
   public static final ViewDataBindingKtx INSTANCE = new ViewDataBindingKtx();

   static {
      CREATE_STATE_FLOW_LISTENER = (CreateWeakListener)null.INSTANCE;
   }

   private ViewDataBindingKtx() {
   }

   @JvmStatic
   public static final boolean updateStateFlowRegistration(ViewDataBinding var0, int var1, Flow<?> var2) {
      Intrinsics.checkNotNullParameter(var0, "viewDataBinding");
      var0.mInStateFlowRegisterObserver = true;

      boolean var3;
      try {
         var3 = var0.updateRegistration(var1, var2, CREATE_STATE_FLOW_LISTENER);
      } finally {
         var0.mInStateFlowRegisterObserver = false;
      }

      return var3;
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001B%\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0002\u0010\nJ\u001a\u0010\u0012\u001a\u00020\u00132\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u000fH\u0016J\u001a\u0010\u0016\u001a\u00020\u00132\u0010\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002H\u0016J\u0012\u0010\u0017\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\rH\u0016J \u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\r2\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0002R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"},
      d2 = {"Landroidx/databinding/ViewDataBindingKtx$StateFlowListener;", "Landroidx/databinding/ObservableReference;", "Lkotlinx/coroutines/flow/Flow;", "", "binder", "Landroidx/databinding/ViewDataBinding;", "localFieldId", "", "referenceQueue", "Ljava/lang/ref/ReferenceQueue;", "(Landroidx/databinding/ViewDataBinding;ILjava/lang/ref/ReferenceQueue;)V", "_lifecycleOwnerRef", "Ljava/lang/ref/WeakReference;", "Landroidx/lifecycle/LifecycleOwner;", "listener", "Landroidx/databinding/WeakListener;", "observerJob", "Lkotlinx/coroutines/Job;", "addListener", "", "target", "getListener", "removeListener", "setLifecycleOwner", "lifecycleOwner", "startCollection", "owner", "flow", "databindingKtx_release"},
      k = 1,
      mv = {1, 4, 2}
   )
   public static final class StateFlowListener implements ObservableReference<Flow<? extends Object>> {
      private WeakReference<LifecycleOwner> _lifecycleOwnerRef;
      private final WeakListener<Flow<Object>> listener;
      private Job observerJob;

      public StateFlowListener(ViewDataBinding var1, int var2, ReferenceQueue<ViewDataBinding> var3) {
         Intrinsics.checkNotNullParameter(var3, "referenceQueue");
         super();
         this.listener = new WeakListener(var1, var2, (ObservableReference)this, var3);
      }

      private final void startCollection(LifecycleOwner var1, Flow<? extends Object> var2) {
         Job var3 = this.observerJob;
         if (var3 != null) {
            DefaultImpls.cancel$default(var3, (CancellationException)null, 1, (Object)null);
         }

         this.observerJob = LifecycleOwnerKt.getLifecycleScope(var1).launchWhenCreated((Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var2, (Continuation)null) {
            final Flow $flow;
            int label;
            final StateFlowListener this$0;

            {
               this.this$0 = var1;
               this.$flow = var2;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               Intrinsics.checkNotNullParameter(var2, "completion");
               return new <anonymous constructor>(this.this$0, this.$flow, var2);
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

                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  Flow var5 = this.$flow;
                  FlowCollector var4 = (FlowCollector)(new FlowCollector<Object>(this) {
                     final <undefinedtype> this$0;

                     public {
                        this.this$0 = var1;
                     }

                     public Object emit(Object var1, Continuation var2) {
                        ViewDataBinding var3 = this.this$0.this$0.listener.getBinder();
                        Unit var4;
                        if (var3 != null) {
                           var3.handleFieldChange(this.this$0.this$0.listener.mLocalFieldId, this.this$0.this$0.listener.getTarget(), 0);
                           var4 = Unit.INSTANCE;
                        } else {
                           var4 = null;
                        }

                        return var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var4 : Unit.INSTANCE;
                     }
                  });
                  this.label = 1;
                  if (var5.collect(var4, this) == var3) {
                     return var3;
                  }
               }

               return Unit.INSTANCE;
            }
         }));
      }

      public void addListener(Flow<? extends Object> var1) {
         WeakReference var2 = this._lifecycleOwnerRef;
         if (var2 != null) {
            LifecycleOwner var3 = (LifecycleOwner)var2.get();
            if (var3 != null) {
               Intrinsics.checkNotNullExpressionValue(var3, "_lifecycleOwnerRef?.get() ?: return");
               if (var1 != null) {
                  this.startCollection(var3, var1);
               }
            }
         }

      }

      public WeakListener<Flow<Object>> getListener() {
         return this.listener;
      }

      public void removeListener(Flow<? extends Object> var1) {
         Job var2 = this.observerJob;
         if (var2 != null) {
            DefaultImpls.cancel$default(var2, (CancellationException)null, 1, (Object)null);
         }

         var2 = (Job)null;
         this.observerJob = null;
      }

      public void setLifecycleOwner(LifecycleOwner var1) {
         WeakReference var2 = this._lifecycleOwnerRef;
         LifecycleOwner var4;
         if (var2 != null) {
            var4 = (LifecycleOwner)var2.get();
         } else {
            var4 = null;
         }

         if (var4 != var1) {
            Job var5 = this.observerJob;
            if (var5 != null) {
               DefaultImpls.cancel$default(var5, (CancellationException)null, 1, (Object)null);
            }

            if (var1 == null) {
               WeakReference var3 = (WeakReference)null;
               this._lifecycleOwnerRef = null;
            } else {
               this._lifecycleOwnerRef = new WeakReference(var1);
               Flow var6 = (Flow)this.listener.getTarget();
               if (var6 != null) {
                  this.startCollection(var1, var6);
               }

            }
         }
      }
   }
}
