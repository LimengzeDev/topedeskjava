package com.tpln.clauncher.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.clauncher.databinding.ActivityContactInfoBinding;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.bean.ContactUs;
import com.tpln.desktop_login.utils.BlackFuncUtil;
import com.tpln.desktop_login.utils.LoginUtils;
import com.tpln.desktop_login.viewmodel.LoginViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.view.widget.ShadowLayout;
import com.tpln.webview.builder.WebBuilder;
import com.tpln.webview.builder.WebType;
import java.io.Serializable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0013"},
   d2 = {"Lcom/tpln/clauncher/activity/ContactInfoActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityContactInfoBinding;", "()V", "contactUsBean", "Lcom/tpln/desktop_login/bean/ContactUs;", "viewModel", "Lcom/tpln/desktop_login/viewmodel/LoginViewModel;", "getViewModel", "()Lcom/tpln/desktop_login/viewmodel/LoginViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ContactInfoActivity extends DeskTopUiStateActivity<ActivityContactInfoBinding> {
   private ContactUs contactUsBean;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$AEknCbynzvRZ7U1VFyxuBly74EE(Function1 var0, Object var1) {
      initObserve$lambda$1(var0, var1);
   }

   public ContactInfoActivity() {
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
      this.viewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(LoginViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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

   private final LoginViewModel getViewModel() {
      return (LoginViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$1(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return 2131492905;
   }

   public void initData() {
      this.getViewModel().contactUs();
      ActivityContactInfoBinding var1 = (ActivityContactInfoBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var1.ivBack, (Function1)(new Function1<ImageView, Unit>(this) {
         final ContactInfoActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
      ShadowLayout var2;
      TextView var3;
      if (BlackFuncUtil.INSTANCE.getCustomerService()) {
         if (LoginUtils.Companion.isShowOnLineHelp()) {
            var2 = var1.slCustomer;
            Intrinsics.checkNotNullExpressionValue(var2, "slCustomer");
            ViewKt.gone((View)var2);
            var3 = var1.tvOnlineHelpTip;
            Intrinsics.checkNotNullExpressionValue(var3, "tvOnlineHelpTip");
            ViewKt.gone((View)var3);
         }
      } else {
         var2 = var1.slCustomer;
         Intrinsics.checkNotNullExpressionValue(var2, "slCustomer");
         ViewKt.gone((View)var2);
         var3 = var1.tvOnlineHelpTip;
         Intrinsics.checkNotNullExpressionValue(var3, "tvOnlineHelpTip");
         ViewKt.gone((View)var3);
      }

      ViewKt.clickDelay$default((View)var1.slCustomer, (Function1)(new Function1<ShadowLayout, Unit>(this) {
         final ContactInfoActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ShadowLayout var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            ContactUs var4 = this.this$0.contactUsBean;
            if (var4 != null) {
               String var2 = var4.getRequestUrl();
               if (var2 != null) {
                  Postcard var5 = ARouter.getInstance().build("/web/portrait");
                  WebBuilder var6 = new WebBuilder(var2);
                  var6.hideSystemUI = false;
                  var6.title = ResourceUtils.getString(2131821342);
                  var6.titleBar = false;
                  var6.webType = WebType.WEB;
                  var6.screenOrientation = 0;
                  var6.windowFocusChanged = true;
                  Unit var3 = Unit.INSTANCE;
                  var5 = var5.withSerializable("webSettingKey", (Serializable)var6.build());
                  if (var5 != null) {
                     var5.navigation();
                  }
               }
            }

         }
      }), 0, 0, false, 14, (Object)null);
   }

   public void initObserve() {
      BaseViewModel var1 = (BaseViewModel)this.getViewModel();
      if (var1.getMData().get("key_contact_us") != null) {
         var1.getMData().remove("key_contact_us");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("key_contact_us", var2);
      var2.observe((LifecycleOwner)this, new ContactInfoActivity$$ExternalSyntheticLambda0((Function1)(new Function1<ContactUs, Unit>(this) {
         final ContactInfoActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ContactUs var1) {
            this.this$0.contactUsBean = var1;
         }
      })));
   }
}
