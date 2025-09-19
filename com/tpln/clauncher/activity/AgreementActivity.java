package com.tpln.clauncher.activity;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.clauncher.databinding.ActivityAgreementBinding;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPS;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.webview.TPWebView;
import com.tpln.webview.builder.WebSetting;
import com.tpln.webview.listener.WebViewListener;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"},
   d2 = {"Lcom/tpln/clauncher/activity/AgreementActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityAgreementBinding;", "()V", "viewModel", "Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "onDestroy", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AgreementActivity extends DeskTopUiStateActivity<ActivityAgreementBinding> {
   private final Lazy viewModel$delegate;

   public AgreementActivity() {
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
      this.viewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(PersonCenterViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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

   private final PersonCenterViewModel getViewModel() {
      return (PersonCenterViewModel)this.viewModel$delegate.getValue();
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return 2131492899;
   }

   public void initData() {
      ActivityAgreementBinding var2 = (ActivityAgreementBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var2.ivBack, (Function1)(new Function1<ImageView, Unit>(this) {
         final AgreementActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
      var2.wvLonginAgreement.getSettings().setSupportZoom(false);
      WebViewListener var1 = new WebViewListener() {
         public void callJSMethod(String var1) {
         }

         public void callJSMethod(String var1, String var2) {
         }

         public void closeWin() {
         }

         public void isCanClose(boolean var1) {
         }

         public void onPageLoadErrorPage(String var1) {
         }

         public void onPageLoadFinished(String var1) {
         }

         public void onPageStarted(String var1) {
         }

         public boolean shouldOverrideUrlLoading(WebView var1, String var2) {
            return false;
         }
      };
      var2.wvLonginAgreement.setWebAttribute((Context)this, (WebSetting)null, (WebViewListener)var1);
      TPWebView var3 = var2.wvLonginAgreement;
      StringBuilder var4 = new StringBuilder();
      var4.append((String)TPS.INSTANCE.get("htmlUrl", ""));
      var4.append("?time=");
      var4.append(System.currentTimeMillis());
      String var5 = var4.toString();
      var3.loadUrl(var5);
      SensorsDataAutoTrackHelper.loadUrl2(var3, var5);
   }

   public void initObserve() {
   }

   protected void onDestroy() {
      super.onDestroy();
      ((ActivityAgreementBinding)this.getBinding()).wvLonginAgreement.destroy();
   }
}
