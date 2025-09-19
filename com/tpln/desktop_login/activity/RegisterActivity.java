package com.tpln.desktop_login.activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.MD5Utils;
import com.tpln.core.utils.MyUtilsKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.bean.LoginBean;
import com.tpln.desktop_login.databinding.ActivityRegisterBinding;
import com.tpln.desktop_login.utils.CountDownTimerUtils;
import com.tpln.desktop_login.utils.LoginUtils;
import com.tpln.desktop_login.viewmodel.RegisterViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.verification.widget.BlockPuzzleDialog;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.widget.EditTextWithSouGouInput;
import com.tpln.view.widget.okgo.GsonUtil;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002J\b\u0010\"\u001a\u00020\u0007H\u0016J\b\u0010#\u001a\u00020\u001aH\u0016J\b\u0010$\u001a\u00020\u001aH\u0016J\b\u0010%\u001a\u00020\u001aH\u0016J\b\u0010&\u001a\u00020\u001aH\u0016J\b\u0010'\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017¨\u0006("},
   d2 = {"Lcom/tpln/desktop_login/activity/RegisterActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/desktop_login/databinding/ActivityRegisterBinding;", "()V", "isFromJump", "", "isNeedPhone", "", "loginBean", "Lcom/tpln/desktop_login/bean/LoginBean;", "getLoginBean", "()Lcom/tpln/desktop_login/bean/LoginBean;", "setLoginBean", "(Lcom/tpln/desktop_login/bean/LoginBean;)V", "mBlockPuzzleDialog", "Lcom/tpln/verification/widget/BlockPuzzleDialog;", "getMBlockPuzzleDialog", "()Lcom/tpln/verification/widget/BlockPuzzleDialog;", "mBlockPuzzleDialog$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/tpln/desktop_login/viewmodel/RegisterViewModel;", "getViewModel", "()Lcom/tpln/desktop_login/viewmodel/RegisterViewModel;", "viewModel$delegate", "applyTheme", "", "backOrToLogin", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "controlKeyboardLayout", "root", "Landroid/view/View;", "scrollToView", "getLayoutId", "initData", "initObserve", "initView", "onBackPressed", "register", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class RegisterActivity extends DeskTopUiStateActivity<ActivityRegisterBinding> {
   private boolean isFromJump;
   private int isNeedPhone;
   private LoginBean loginBean;
   private final Lazy mBlockPuzzleDialog$delegate;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$0cVoNSsZybRkYb4yNJ4mUBNthx4(Function1 var0, Object var1) {
      initObserve$lambda$6(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$MCasN0jMKCc6rd2IwplIuUcrQvA(Function1 var0, Object var1) {
      initObserve$lambda$5(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$QV0jTGdEmKoQJHOpl16xwS5iKU0(View var0, View var1) {
      controlKeyboardLayout$lambda$3(var0, var1);
   }

   public RegisterActivity() {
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
      this.viewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(RegisterViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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
      this.mBlockPuzzleDialog$delegate = LazyKt.lazy((Function0)(new Function0<BlockPuzzleDialog>(this) {
         final RegisterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final BlockPuzzleDialog invoke() {
            return new BlockPuzzleDialog((Context)this.this$0);
         }
      }));
   }

   private final void applyTheme() {
      LinearLayout var1 = ((ActivityRegisterBinding)this.getBinding()).llRoot;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.llRoot");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_bg_register", false, false, 6, (Object)null);
      ImageView var3 = ((ActivityRegisterBinding)this.getBinding()).ivLoginBack;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ivLoginBack");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_back_yellow", false, false, 6, (Object)null);
      var1 = ((ActivityRegisterBinding)this.getBinding()).llContainer;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.llContainer");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_bg_register_container", false, false, 6, (Object)null);
      var3 = ((ActivityRegisterBinding)this.getBinding()).ivRegisterName;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ivRegisterName");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_bg_mobile", false, false, 6, (Object)null);
      var3 = ((ActivityRegisterBinding)this.getBinding()).ivRegisterUsername;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ivRegisterUsername");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_username", false, false, 6, (Object)null);
      var3 = ((ActivityRegisterBinding)this.getBinding()).ivRegisterPsw;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ivRegisterPsw");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_psw", false, false, 6, (Object)null);
      var3 = ((ActivityRegisterBinding)this.getBinding()).ivRegisterPswCheck;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ivRegisterPswCheck");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_psw", false, false, 6, (Object)null);
      TextView var5 = ((ActivityRegisterBinding)this.getBinding()).btnRegister;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.btnRegister");
      ThemeExpandKt.setViewThemeIcon$default((View)var5, "theme_login_icon_btn_bg", false, false, 6, (Object)null);
      var5 = ((ActivityRegisterBinding)this.getBinding()).tvRegisterPswTips;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvRegisterPswTips");
      ThemeExpandKt.setViewThemeColor((View)var5, "theme_common_color_des");
      Iterator var6 = ((Iterable)CollectionsKt.listOf(new EditTextWithSouGouInput[]{((ActivityRegisterBinding)this.getBinding()).etRegisterUsername, ((ActivityRegisterBinding)this.getBinding()).etRegisterPhone, ((ActivityRegisterBinding)this.getBinding()).etRegisterCode, ((ActivityRegisterBinding)this.getBinding()).etRegisterPsw, ((ActivityRegisterBinding)this.getBinding()).etRegisterPswCheck})).iterator();

      while(var6.hasNext()) {
         EditTextWithSouGouInput var2 = (EditTextWithSouGouInput)var6.next();
         Intrinsics.checkNotNullExpressionValue(var2, "et");
         ThemeExpandKt.setViewThemeHitColor$default((View)var2, "theme_common_color_hint", false, false, 6, (Object)null);
         ThemeExpandKt.setViewThemeCursorDrawableColor((TextView)var2, R.drawable.shape_edittext_index, "theme_login_color_cursor");
      }

      var6 = ((Iterable)CollectionsKt.listOf(new RelativeLayout[]{((ActivityRegisterBinding)this.getBinding()).rlRegisterName, ((ActivityRegisterBinding)this.getBinding()).rlRegisterCode, ((ActivityRegisterBinding)this.getBinding()).rlRegisterUsername, ((ActivityRegisterBinding)this.getBinding()).rlRegisterPsw, ((ActivityRegisterBinding)this.getBinding()).rlRegisterPswCheck})).iterator();

      while(var6.hasNext()) {
         RelativeLayout var4 = (RelativeLayout)var6.next();
         Intrinsics.checkNotNullExpressionValue(var4, "etParent");
         ThemeExpandKt.setViewThemeDrawableColor((View)var4, "theme_common_color_solid", "theme_common_color_stroke", 1.0F);
      }

      var5 = ((ActivityRegisterBinding)this.getBinding()).tvRegisterGetCode;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvRegisterGetCode");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var5, "theme_common_color_hint_50", (String)null, 0.0F, 6, (Object)null);
      var5 = ((ActivityRegisterBinding)this.getBinding()).tvRegisterGetCode;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvRegisterGetCode");
      ThemeExpandKt.setViewThemeColor((View)var5, "theme_common_color_btn");
   }

   private final void backOrToLogin() {
      this.finish();
   }

   private final void controlKeyboardLayout(View var1, View var2) {
      var1.getViewTreeObserver().addOnGlobalLayoutListener(new RegisterActivity$$ExternalSyntheticLambda0(var1, var2));
   }

   private static final void controlKeyboardLayout$lambda$3(View var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "$root");
      Intrinsics.checkNotNullParameter(var1, "$scrollToView");
      Rect var7 = new Rect();
      var0.getWindowVisibleDisplayFrame(var7);
      if (var0.getRootView().getHeight() - var7.bottom > 200) {
         int[] var6 = new int[2];
         var1.getLocationInWindow(var6);
         int var3 = var6[1];
         int var4 = var1.getHeight();
         int var5 = var7.bottom;
         Integer var8 = ResourceUtils.getDimens(R.dimen.dp_50);
         int var2;
         if (var8 != null) {
            var2 = var8;
         } else {
            var2 = 0;
         }

         var0.scrollTo(0, var3 + var4 - var5 - var2);
      } else {
         var0.scrollTo(0, 0);
      }

   }

   private final BlockPuzzleDialog getMBlockPuzzleDialog() {
      return (BlockPuzzleDialog)this.mBlockPuzzleDialog$delegate.getValue();
   }

   private final RegisterViewModel getViewModel() {
      return (RegisterViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$5(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$6(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private final void register() {
      if (this.isNeedPhone == 1) {
         if (TextUtils.isEmpty((CharSequence)StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterPhone.getText())).toString())) {
            UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.tpLogin_reg_btn_phone), 0, 2, (Object)null);
            return;
         }

         if (!MyUtilsKt.isPhoneNum(StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterPhone.getText())).toString())) {
            UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.tpLogin_reg_verification_btn_phone), 0, 2, (Object)null);
            return;
         }

         if (TextUtils.isEmpty((CharSequence)StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterCode.getText())).toString())) {
            UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.tpLogin_reg_btn_code), 0, 2, (Object)null);
            return;
         }

         if (!MyUtilsKt.isNum(StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterCode.getText())).toString())) {
            UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.tpLogin_reg_verification_btn_code), 0, 2, (Object)null);
            return;
         }
      }

      if (TextUtils.isEmpty((CharSequence)StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterUsername.getText())).toString())) {
         UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.tpLogin_reg_btn_username), 0, 2, (Object)null);
      } else if (!MyUtilsKt.checkName(StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterUsername.getText())).toString())) {
         UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.tpLogin_reg_verification_btn_username), 0, 2, (Object)null);
      } else if (MyUtilsKt.isNum(StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterUsername.getText())).toString())) {
         UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.tpLogin_reg_verification_btn_username_null), 0, 2, (Object)null);
      } else if (TextUtils.isEmpty((CharSequence)StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterPsw.getText())).toString())) {
         UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.tpLogin_reg_btn_password), 0, 2, (Object)null);
      } else if (!MyUtilsKt.checkPWD(StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterPsw.getText())).toString())) {
         UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.tpLogin_reg_verification_btn_password), 0, 2, (Object)null);
      } else if (!MyUtilsKt.checkPWD(StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterPswCheck.getText())).toString())) {
         UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.tpLogin_reg_verification_btn_password), 0, 2, (Object)null);
      } else if (TextUtils.isEmpty((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterPswCheck.getText()))) {
         UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.tpLogin_reg_verification_btn_password_ok), 0, 2, (Object)null);
      } else if (!TextUtils.equals((CharSequence)((ActivityRegisterBinding)this.getBinding()).etRegisterPsw.getText(), (CharSequence)StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterPswCheck.getText())).toString())) {
         UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.tpLogin_reg_verification_two_password), 0, 2, (Object)null);
      } else {
         String var1;
         String var3;
         if (this.isNeedPhone == 1) {
            RegisterViewModel var4 = this.getViewModel();
            var3 = StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterUsername.getText())).toString();
            var1 = String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterPsw.getText()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(var1, "this as java.lang.String).toLowerCase()");
            String var5 = MD5Utils.MD5(StringsKt.trim((CharSequence)var1).toString());
            Intrinsics.checkNotNullExpressionValue(var5, "MD5(\n                   ….trim()\n                )");
            Editable var2 = ((ActivityRegisterBinding)this.getBinding()).etRegisterPhone.getText();
            Object var6 = var2;
            if (var2 == null) {
               var6 = "";
            }

            var4.uploadRegisterInfo(var3, var5, StringsKt.trim((CharSequence)var6).toString(), StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterCode.getText())).toString());
         } else {
            RegisterViewModel var7 = this.getViewModel();
            var1 = StringsKt.trim((CharSequence)String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterUsername.getText())).toString();
            var3 = String.valueOf(((ActivityRegisterBinding)this.getBinding()).etRegisterPsw.getText()).toLowerCase();
            Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String).toLowerCase()");
            var3 = MD5Utils.MD5(StringsKt.trim((CharSequence)var3).toString());
            Intrinsics.checkNotNullExpressionValue(var3, "MD5(binding.etRegisterPs…g().toLowerCase().trim())");
            var7.uploadRegisterInfo(var1, var3);
         }

      }
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return R.layout.activity_register;
   }

   public final LoginBean getLoginBean() {
      return this.loginBean;
   }

   public void initData() {
      this.getIntent().getExtras();
      this.loginBean = (LoginBean)this.getIntent().getParcelableExtra("LoginBean");
      this.isFromJump = this.getIntent().getBooleanExtra("isfromJump", false);
      LoginBean var2 = this.loginBean;
      int var1;
      if (var2 != null) {
         var1 = var2.isSend();
      } else {
         var1 = 0;
      }

      this.isNeedPhone = var1;
      if (var1 != 1) {
         ((ActivityRegisterBinding)this.getBinding()).llPhone.setVisibility(8);
      } else {
         ((ActivityRegisterBinding)this.getBinding()).llPhone.setVisibility(0);
      }

   }

   public void initObserve() {
      LiveData var1 = this.getViewModel().getPhoneCodeResponse();
      LifecycleOwner var2 = (LifecycleOwner)this;
      var1.observe(var2, new RegisterActivity$$ExternalSyntheticLambda2((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final RegisterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            if (var1 instanceof Result.Success) {
               TextView var2 = ((ActivityRegisterBinding)this.this$0.getBinding()).tvRegisterGetCode;
               Intrinsics.checkNotNullExpressionValue(var2, "binding.tvRegisterGetCode");
               (new CountDownTimerUtils(var2, 180000L, 1000L, (Context)this.this$0)).start();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
      this.getViewModel().getResgisterInfoResponse().observe(var2, new RegisterActivity$$ExternalSyntheticLambda1((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final RegisterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            if (var1 instanceof Result.Success) {
               UIExtsKt.toast((Activity)this.this$0, R.string.Login_reg_success);
               LoginBean var2 = (LoginBean)GsonUtil.GsonToBean(TPSKV.INSTANCE.getLoginInfo(), LoginBean.class);
               var2.setLogined(1);
               LoginUtils.Companion.saveUserInfo(var2, false, (String)null, (String)null);
               LoginUtils.Companion.toHomeOrOther$default(LoginUtils.Companion, var2, (Activity)this.this$0, (LoginActivity)null, false, 8, (Object)null);
               this.this$0.finish();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
   }

   public void initView() {
      super.initView();
      View var2 = ((ActivityRegisterBinding)this.getBinding()).getRoot();
      Intrinsics.checkNotNullExpressionValue(var2, "binding.root");
      ScrollView var1 = ((ActivityRegisterBinding)this.getBinding()).scrollView;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.scrollView");
      this.controlKeyboardLayout(var2, (View)var1);
      ActivityRegisterBinding var3 = (ActivityRegisterBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var3.tvRegisterGetCode, (Function1)((Function1)(new Function1<TextView, Unit>(var3, this) {
         final ActivityRegisterBinding $this_run;
         final RegisterActivity this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Editable var3 = this.$this_run.etRegisterPhone.getText();
            CharSequence var4;
            if (var3 != null) {
               var4 = StringsKt.trim((CharSequence)var3);
            } else {
               var4 = null;
            }

            boolean var2;
            if (((CharSequence)String.valueOf(var4)).length() == 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            RegisterActivity var5;
            if (var2) {
               var5 = this.this$0;
               UIExtsKt.toast$default((Activity)((Activity)var5), var5.getString(R.string.tpLogin_phone_hint), 0, 2, (Object)null);
            } else {
               var3 = this.$this_run.etRegisterPhone.getText();
               if (var3 != null) {
                  var4 = StringsKt.trim((CharSequence)var3);
               } else {
                  var4 = null;
               }

               if (!MyUtilsKt.isPhoneNum(String.valueOf(var4))) {
                  var5 = this.this$0;
                  UIExtsKt.toast$default((Activity)((Activity)var5), var5.getString(R.string.tpLogin_reg_verification_btn_phone), 0, 2, (Object)null);
               } else {
                  this.this$0.getMBlockPuzzleDialog().show();
                  this.this$0.getMBlockPuzzleDialog().setOnResultsListener((BlockPuzzleDialog.OnResultsListener)(new BlockPuzzleDialog.OnResultsListener(this.this$0, this.$this_run) {
                     final ActivityRegisterBinding $this_run;
                     final RegisterActivity this$0;

                     {
                        this.this$0 = var1;
                        this.$this_run = var2;
                     }

                     public void onResultsClick(String var1) {
                        Intrinsics.checkNotNullParameter(var1, "result");
                        this.this$0.getMBlockPuzzleDialog().refresh();
                        this.this$0.getMBlockPuzzleDialog().dismiss();
                        RegisterViewModel var3 = this.this$0.getViewModel();
                        Editable var2 = this.$this_run.etRegisterPhone.getText();
                        CharSequence var4;
                        if (var2 != null) {
                           var4 = StringsKt.trim((CharSequence)var2);
                        } else {
                           var4 = null;
                        }

                        var3.getPhoneCode(String.valueOf(var4), var1);
                     }
                  }));
               }
            }

         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.btnRegister, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final RegisterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.register();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.ivLoginBack, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final RegisterActivity this$0;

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

   public void onBackPressed() {
      this.backOrToLogin();
   }

   public final void setLoginBean(LoginBean var1) {
      this.loginBean = var1;
   }
}
