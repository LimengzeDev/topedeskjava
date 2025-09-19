package com.tpln.desktop_login.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.MD5Utils;
import com.tpln.core.utils.MyUtilsKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.bean.LoginBean;
import com.tpln.desktop_login.databinding.ActivityAgreementWebBinding;
import com.tpln.desktop_login.utils.LoginUtils;
import com.tpln.desktop_login.viewmodel.LoginViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.widget.okgo.GsonUtil;
import com.tpln.webview.TPWebView;
import com.tpln.webview.builder.WebSetting;
import com.tpln.webview.listener.WebViewListener;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0002J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0016H\u0002J\b\u0010\u001e\u001a\u00020\u0016H\u0016J\b\u0010\u001f\u001a\u00020\u0016H\u0016J\b\u0010 \u001a\u00020\u0016H\u0017J\"\u0010!\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020\u001c2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020\u0016H\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006'"},
   d2 = {"Lcom/tpln/desktop_login/activity/AgreementWebActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/desktop_login/databinding/ActivityAgreementWebBinding;", "()V", "agreement", "", "agreementCode", "initloginBean", "Lcom/tpln/desktop_login/bean/LoginBean;", "getInitloginBean", "()Lcom/tpln/desktop_login/bean/LoginBean;", "setInitloginBean", "(Lcom/tpln/desktop_login/bean/LoginBean;)V", "isfromJump", "", "viewModel", "Lcom/tpln/desktop_login/viewmodel/LoginViewModel;", "getViewModel", "()Lcom/tpln/desktop_login/viewmodel/LoginViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "agreeServer", "", "applyTheme", "backOrToLogin", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "gotoSetPrimaryPwd", "initData", "initObserve", "initView", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onBackPressed", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AgreementWebActivity extends DeskTopUiStateActivity<ActivityAgreementWebBinding> {
   private String agreement;
   private String agreementCode;
   private LoginBean initloginBean;
   private boolean isfromJump;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$Dkzr2yML4x20WLuWKb5GwLiXIxY(Function1 var0, Object var1) {
      initObserve$lambda$3(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$MAM0DEoJtPfg1sZdTspkM3FctsI(AgreementWebActivity var0, Object var1) {
      initObserve$lambda$2(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$NKrp8RjYrRG_v33xNiR1sgw2Hb8/* $FF was: $r8$lambda$NKrp8RjYrRG-v33xNiR1sgw2Hb8*/(AgreementWebActivity var0, Object var1) {
      initObserve$lambda$1(var0, var1);
   }

   public AgreementWebActivity() {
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

   private final void agreeServer() {
      if (!TPSKV.INSTANCE.getIsInsure() && !AppManagerKt.isInternationChannel()) {
         LoginViewModel var3 = this.getViewModel();
         String var2 = this.agreementCode;
         String var1 = var2;
         if (var2 == null) {
            var1 = "";
         }

         var3.updateAgreement(var1);
      } else if (AppManagerKt.isInternationChannel()) {
         this.getViewModel().updateComAgreement();
      } else {
         LoginUtils.Companion.toHomeOrOtherAfterAgreement(this.initloginBean, (Activity)this, (LoginActivity)null);
         this.finish();
      }

   }

   private final void applyTheme() {
      ImageView var1 = ((ActivityAgreementWebBinding)this.getBinding()).ivBgRoot;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivBgRoot");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_bg_register", false, false, 4, (Object)null);
      var1 = ((ActivityAgreementWebBinding)this.getBinding()).ivLoginBack;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.ivLoginBack");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_back_yellow", false, false, 6, (Object)null);
      RelativeLayout var3 = ((ActivityAgreementWebBinding)this.getBinding()).llContainer;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.llContainer");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_bg_register_container", false, false, 6, (Object)null);
      TextView var4 = ((ActivityAgreementWebBinding)this.getBinding()).tvAgree;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.tvAgree");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_personal_cache_size");
      var4 = ((ActivityAgreementWebBinding)this.getBinding()).btnSure;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.btnSure");
      View var5 = (View)var4;
      Float var2 = 40.0F;
      ThemeExpandKt.setViewThemeSelectorDrawable$default(var5, CollectionsKt.listOf(new Triple[]{new Triple(16842919, "theme_common_color_hint", var2), new Triple(-16842910, "theme_common_color_btn", var2), new Triple(-16842919, "theme_common_color_hint", var2), new Triple(16842910, "theme_common_color_hint", var2)}), false, 2, (Object)null);
      var4 = ((ActivityAgreementWebBinding)this.getBinding()).btnSure;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.btnSure");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_btn");
   }

   private final void backOrToLogin() {
      if (this.isfromJump) {
         Postcard var1 = ARouter.getInstance().build("/tplogin/main");
         if (var1 != null) {
            var1 = var1.addFlags(335544320);
            if (var1 != null) {
               var1.navigation();
            }
         }
      }

      this.finish();
   }

   private final LoginViewModel getViewModel() {
      return (LoginViewModel)this.viewModel$delegate.getValue();
   }

   private final void gotoSetPrimaryPwd() {
      ARouter.getInstance().build("/loginFun/primary_pwd_set").navigation();
      this.finish();
   }

   private static final void initObserve$lambda$1(AgreementWebActivity var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      String var4 = TPSKV.INSTANCE.getLoginName();
      String var2 = TPSKV.INSTANCE.getPassword();
      LoginViewModel var3 = var0.getViewModel();
      var2 = var2.toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
      var2 = MD5Utils.MD5(var2);
      Intrinsics.checkNotNullExpressionValue(var2, "MD5(pwd.lowercase())");
      LoginViewModel.toLogin$default(var3, var4, var2, (String)null, 4, (Object)null);
   }

   private static final void initObserve$lambda$2(AgreementWebActivity var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      String var4 = TPSKV.INSTANCE.getLoginName();
      String var2 = TPSKV.INSTANCE.getPassword();
      LoginViewModel var3 = var0.getViewModel();
      var2 = var2.toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
      var2 = MD5Utils.MD5(var2);
      Intrinsics.checkNotNullExpressionValue(var2, "MD5(pwd.lowercase())");
      LoginViewModel.toLogin$default(var3, var4, var2, (String)null, 4, (Object)null);
   }

   private static final void initObserve$lambda$3(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public final LoginBean getInitloginBean() {
      return this.initloginBean;
   }

   public int getLayoutId() {
      return R.layout.activity_agreement_web;
   }

   public void initData() {
      this.getIntent().getStringExtra("CompanyProtocol");
      String var1 = this.getIntent().getStringExtra("login_agreement_type_key");
      this.agreement = var1;
      UtilExtsKt.nullTo(var1, (Function0)(new Function0<String>(this) {
         final AgreementWebActivity this$0;

         {
            this.this$0 = var1;
         }

         public final String invoke() {
            this.this$0.agreement = "";
            return this.this$0.agreement;
         }
      }));
      this.initloginBean = (LoginBean)this.getIntent().getParcelableExtra("LoginBean");
      this.isfromJump = this.getIntent().getBooleanExtra("isfromJump", false);
      var1 = this.getIntent().getStringExtra("login_agreement_url");
      String var2 = this.getIntent().getStringExtra("login_agreement_code");
      this.agreementCode = var2;
      UtilExtsKt.nullTo(var2, (Function0)(new Function0<String>(this) {
         final AgreementWebActivity this$0;

         {
            this.this$0 = var1;
         }

         public final String invoke() {
            this.this$0.agreementCode = "";
            return this.this$0.agreementCode;
         }
      }));
      if (this.isfromJump) {
         var2 = this.getIntent().getStringExtra("loginBeanString");
         if (!TextUtils.isEmpty((CharSequence)var2)) {
            this.initloginBean = (LoginBean)GsonUtil.GsonToBean(var2, LoginBean.class);
         }
      }

      ActivityAgreementWebBinding var4 = (ActivityAgreementWebBinding)this.getBinding();
      var4.wvLonginAgreement.getSettings().setSupportZoom(false);
      WebViewListener var3 = new WebViewListener(this) {
         final AgreementWebActivity this$0;

         {
            this.this$0 = var1;
         }

         public void callJSMethod(String var1) {
         }

         public void callJSMethod(String var1, String var2) {
         }

         public void closeWin() {
         }

         public void isCanClose(boolean var1) {
         }

         public void onPageLoadErrorPage(String var1) {
            this.this$0.getViewModel().setLiveData("state_livedata_key", new Result.Success((Object)null, (String)null, 3, (DefaultConstructorMarker)null));
            UIExtsKt.toast((Activity)this.this$0, R.string.agree_is_error);
         }

         public void onPageLoadFinished(String var1) {
            this.this$0.getViewModel().setLiveData("state_livedata_key", new Result.Success((Object)null, (String)null, 3, (DefaultConstructorMarker)null));
         }

         public void onPageStarted(String var1) {
            this.this$0.getViewModel().setLiveData("state_livedata_key", new Result.Loading((Integer)null, true, 1, (DefaultConstructorMarker)null));
         }

         public boolean shouldOverrideUrlLoading(WebView var1, String var2) {
            return false;
         }
      };
      var4.wvLonginAgreement.setWebAttribute((Context)this, (WebSetting)null, (WebViewListener)var3);
      TPWebView var5 = var4.wvLonginAgreement;
      StringBuilder var6 = new StringBuilder();
      var6.append(var1);
      var6.append("?time=");
      var6.append(System.currentTimeMillis());
      var1 = var6.toString();
      var5.loadUrl(var1);
      SensorsDataAutoTrackHelper.loadUrl2(var5, var1);
   }

   public void initObserve() {
      LiveData var1 = this.getViewModel().getUpateAgreementResponse();
      LifecycleOwner var2 = (LifecycleOwner)this;
      var1.observe(var2, new AgreementWebActivity$$ExternalSyntheticLambda1(this));
      this.getViewModel().getUpateComAgreementResponse().observe(var2, new AgreementWebActivity$$ExternalSyntheticLambda0(this));
      this.getViewModel().getUserData().observe(var2, new AgreementWebActivity$$ExternalSyntheticLambda2((Function1)(new Function1<Result<? extends LoginBean>, Unit>(this) {
         final AgreementWebActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<LoginBean> var1) {
            if (var1 instanceof Result.Success) {
               LoginUtils.Companion var2 = LoginUtils.Companion;
               Result.Success var4 = (Result.Success)var1;
               var2.saveUserInfo((LoginBean)var4.getData(), true, (String)null, (String)null);
               if (TextUtils.equals((CharSequence)this.this$0.agreement, (CharSequence)"no_pay_user_agreement") && !AppManagerKt.isInternationChannel()) {
                  this.this$0.gotoSetPrimaryPwd();
               } else {
                  LoginUtils.Companion.toHomeOrOther$default(LoginUtils.Companion, (LoginBean)var4.getData(), (Activity)this.this$0, (LoginActivity)null, false, 12, (Object)null);
                  Iterator var5 = MyUtilsKt.getMActivityList().iterator();

                  while(var5.hasNext()) {
                     Activity var6 = (Activity)var5.next();
                     String var3 = var6.getComponentName().getClassName();
                     Intrinsics.checkNotNullExpressionValue(var3, "activity.componentName.className");
                     if (StringsKt.contains$default((CharSequence)var3, (CharSequence)"LoginActivity", false, 2, (Object)null)) {
                        var6.finish();
                        break;
                     }
                  }

                  this.this$0.finish();
               }
            }

         }
      })));
   }

   public void initView() {
      super.initView();
      ActivityAgreementWebBinding var1 = (ActivityAgreementWebBinding)this.getBinding();
      var1.llAgree.setTag(false);
      ViewKt.clickDelay$default((View)var1.llAgree, (Function1)((Function1)(new Function1<LinearLayout, Unit>(var1) {
         final ActivityAgreementWebBinding $this_run;

         {
            this.$this_run = var1;
         }

         public final void invoke(LinearLayout var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Object var3 = this.$this_run.llAgree.getTag();
            Boolean var2 = true;
            if (Intrinsics.areEqual(var3, var2)) {
               this.$this_run.ivAgreeState.setImageResource(R.mipmap.ic_help_btn_renewal_unselect);
               this.$this_run.llAgree.setTag(false);
            } else {
               this.$this_run.ivAgreeState.setImageResource(R.mipmap.ic_help_btn_renewal_select);
               this.$this_run.llAgree.setTag(var2);
            }

         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.btnSure, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final AgreementWebActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (Intrinsics.areEqual(((ActivityAgreementWebBinding)this.this$0.getBinding()).llAgree.getTag(), false)) {
               AgreementWebActivity var2 = this.this$0;
               UIExtsKt.toast$default((Activity)((Activity)var2), var2.getString(R.string.login_agreement_ok_select), 0, 2, (Object)null);
            } else if (TextUtils.equals((CharSequence)this.this$0.agreement, (CharSequence)"no_pay_user_agreement")) {
               this.this$0.agreeServer();
            } else {
               this.this$0.agreeServer();
            }

         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivLoginBack, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final AgreementWebActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.backOrToLogin();
         }
      })), 0, 0, false, 14, (Object)null);
      this.applyTheme();
   }

   protected void onActivityResult(int var1, int var2, Intent var3) {
      super.onActivityResult(var1, var2, var3);
   }

   public void onBackPressed() {
      this.backOrToLogin();
   }

   public final void setInitloginBean(LoginBean var1) {
      this.initloginBean = var1;
   }
}
