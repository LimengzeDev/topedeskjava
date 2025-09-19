package com.tpln.core.base.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.viewbinding.ViewBinding;
import com.alibaba.android.arouter.launcher.ARouter;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.databinding.ActivityFullStateLayoutBinding;
import com.tpln.core.databinding.ActivityRootLayoutBinding;
import com.tpln.core.databinding.ActivityRootStateLayoutBinding;
import com.tpln.core.exts.FragmentKt;
import com.tpln.core.router.provider.EyeProtectionProvider;
import com.tpln.core.utils.FooterController;
import com.tpln.core.utils.HeaderController;
import com.tpln.core.utils.L;
import com.tpln.core.utils.StateViewController;
import kotlin.Lazy;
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
import kotlinx.coroutines.CoroutineStart;

@Metadata(
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0015\u001a\u00020\u0016H&J\b\u0010\u0017\u001a\u00020\u0018H&J\u0011\u0010\u0011\u001a\u0002H\u0001\"\u0004\b\u0001\u0010\u0001¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u0016H\u0016J\b\u0010\u001b\u001a\u00020\u0016H&J\b\u0010\u001c\u001a\u00020\u0016H&J\b\u0010\u001d\u001a\u00020\u0016H&J\b\u0010\u001e\u001a\u00020\u000bH\u0016J\u0012\u0010\u001f\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J&\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010(\u001a\u00020\u0016H\u0016J\b\u0010)\u001a\u00020\u0016H\u0016J\b\u0010*\u001a\u00020\u0016H\u0016J\b\u0010+\u001a\u00020\u0016H\u0002R\u001b\u0010\u0005\u001a\u00028\u00008FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006,"},
   d2 = {"Lcom/tpln/core/base/ui/fragment/BaseFragment;", "T", "Landroidx/databinding/ViewDataBinding;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "getBinding", "()Landroidx/databinding/ViewDataBinding;", "binding$delegate", "Lkotlin/Lazy;", "lazyResume", "", "mProvider", "Lcom/tpln/core/router/provider/EyeProtectionProvider;", "kotlin.jvm.PlatformType", "rootBinding", "Landroidx/viewbinding/ViewBinding;", "getRootBinding", "()Landroidx/viewbinding/ViewBinding;", "setRootBinding", "(Landroidx/viewbinding/ViewBinding;)V", "bindAction", "", "getLayoutId", "", "()Ljava/lang/Object;", "initArgus", "initData", "initObserve", "initView", "isShowProtection", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onResume", "resumeRemoteData", "showProtection", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseFragment<T extends ViewDataBinding> extends Fragment {
   private final Lazy binding$delegate = FragmentKt.bind(this);
   private boolean lazyResume;
   private final EyeProtectionProvider mProvider = (EyeProtectionProvider)ARouter.getInstance().navigation(EyeProtectionProvider.class);
   private ViewBinding rootBinding;

   private final void showProtection() {
      EyeProtectionProvider var1 = this.mProvider;
      if (var1 != null) {
         var1.show(this.isShowProtection(), this.getClass().getSimpleName());
      }

   }

   public abstract void bindAction();

   public final T getBinding() {
      return (ViewDataBinding)this.binding$delegate.getValue();
   }

   public abstract int getLayoutId();

   public final ViewBinding getRootBinding() {
      return this.rootBinding;
   }

   public final <T> T getRootBinding() {
      return (Object)this.rootBinding;
   }

   public void initArgus() {
   }

   public abstract void initData();

   public abstract void initObserve();

   public abstract void initView();

   public boolean isShowProtection() {
      return false;
   }

   public void onActivityCreated(Bundle var1) {
      super.onActivityCreated(var1);
      L.dl("tp-mvvm", "BaseFragment onActivityCreated");
      this.initArgus();
      this.bindAction();
      this.initObserve();
      LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this).launchWhenCreated((Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final BaseFragment<T> this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               this.this$0.initView();
               L.dl("tp-mvvm", "BaseFragment initData 发起请求");
               this.this$0.initData();
               this.this$0.lazyResume = false;
               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }));
   }

   public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      Intrinsics.checkNotNullParameter(var1, "inflater");
      L.dl("tp-mvvm", "=======onCreateView========");
      this.getBinding().setLifecycleOwner((LifecycleOwner)this);
      View var4;
      if (!(this instanceof HeaderController) && !(this instanceof FooterController)) {
         if (this instanceof StateViewController) {
            var4 = ((ActivityFullStateLayoutBinding)this.getRootBinding()).getRoot();
         } else {
            var4 = ((ViewDataBinding)this.getRootBinding()).getRoot();
         }
      } else if (this instanceof StateViewController) {
         var4 = ((ActivityRootStateLayoutBinding)this.getRootBinding()).getRoot();
      } else {
         var4 = ((ActivityRootLayoutBinding)this.getRootBinding()).getRoot();
      }

      return var4;
   }

   public void onDestroyView() {
      super.onDestroyView();
      L.dl("tp-mvvm", "BaseFragment onDestroyView");
   }

   public void onHiddenChanged(boolean var1) {
      super.onHiddenChanged(var1);
      SensorsDataAutoTrackHelper.trackOnHiddenChanged(this, var1);
   }

   public void onResume() {
      super.onResume();
      BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final BaseFragment<T> this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               if (this.this$0.lazyResume) {
                  this.this$0.resumeRemoteData();
               }

               this.this$0.lazyResume = true;
               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 3, (Object)null);
      this.showProtection();
      SensorsDataAutoTrackHelper.trackFragmentResume(this);
   }

   public void onViewCreated(View var1, Bundle var2) {
      super.onViewCreated(var1, var2);
      SensorsDataAutoTrackHelper.onFragmentViewCreated(this, var1, var2);
   }

   public void resumeRemoteData() {
      L.d("resumeRemoteData");
   }

   public final void setRootBinding(ViewBinding var1) {
      this.rootBinding = var1;
   }

   public void setUserVisibleHint(boolean var1) {
      super.setUserVisibleHint(var1);
      SensorsDataAutoTrackHelper.trackFragmentSetUserVisibleHint(this, var1);
   }
}
