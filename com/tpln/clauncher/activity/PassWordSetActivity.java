package com.tpln.clauncher.activity;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.clauncher.databinding.ActivityPswSetBinding;
import com.tpln.clauncher.dialog.PswEditDialog;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.MD5Utils;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"},
   d2 = {"Lcom/tpln/clauncher/activity/PassWordSetActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityPswSetBinding;", "()V", "personCenterViewModel", "Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "getPersonCenterViewModel", "()Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "personCenterViewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PassWordSetActivity extends DeskTopUiStateActivity<ActivityPswSetBinding> {
   private final Lazy personCenterViewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$zvlY3j6LywhjofwQb5chE0g6iM4(Function1 var0, Object var1) {
      initObserve$lambda$1(var0, var1);
   }

   public PassWordSetActivity() {
      ComponentActivity var1 = (ComponentActivity)this;
      Function0 var2 = (Function0)null;
      var2 = (Function0)(new Function0<ViewModelProvider.Factory>(var1) {
         final ComponentActivity $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final ViewModelProvider.Factory invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
         }
      });
      this.personCenterViewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(PersonCenterViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
         final ComponentActivity $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final ViewModelStore invoke() {
            ViewModelStore var1 = this.$this_viewModels.getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var1, "viewModelStore");
            return var1;
         }
      }), var2));
   }

   private final PersonCenterViewModel getPersonCenterViewModel() {
      return (PersonCenterViewModel)this.personCenterViewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$1(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getPersonCenterViewModel();
   }

   public int getLayoutId() {
      return 2131492919;
   }

   public void initData() {
      ((ActivityPswSetBinding)this.getBinding()).setViewModel(this.getPersonCenterViewModel());
      ActivityPswSetBinding var1 = (ActivityPswSetBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var1.ivBack, (Function1)(new Function1<ImageView, Unit>(this) {
         final PassWordSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvSet1, (Function1)null.INSTANCE, 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvSet2, (Function1)(new Function1<TextView, Unit>(this) {
         final PassWordSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            (new PswEditDialog((Context)this.this$0, (Function1)(new Function1<String, Unit>(this.this$0) {
               final PassWordSetActivity this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(String var1) {
                  Intrinsics.checkNotNullParameter(var1, "it");
                  PersonCenterViewModel var2 = this.this$0.getPersonCenterViewModel();
                  var1 = var1.toLowerCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                  var1 = MD5Utils.MD5(var1);
                  Intrinsics.checkNotNullExpressionValue(var1, "MD5(it.lowercase())");
                  var2.checkPassword(var1);
               }
            }))).show();
         }
      }), 0, 0, false, 14, (Object)null);
   }

   public void initObserve() {
      BaseViewModel var2 = (BaseViewModel)this.getPersonCenterViewModel();
      if (var2.getMData().get("check_psw") != null) {
         var2.getMData().remove("check_psw");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("check_psw", var1);
      var1.observe((LifecycleOwner)this, new PassWordSetActivity$$ExternalSyntheticLambda0((Function1)(new Function1<Boolean, Unit>(this) {
         final PassWordSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Boolean var1) {
            Intrinsics.checkNotNullExpressionValue(var1, "it");
            if (var1) {
               ARouter.getInstance().build("/tplogin/login_security_set").navigation();
            } else {
               PassWordSetActivity var2 = this.this$0;
               UIExtsKt.toast$default((Activity)var2, var2.getString(2131821247), 0, 2, (Object)null);
            }

         }
      })));
   }
}
