package com.tpln.desktop_login.activity;

import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.MD5Utils;
import com.tpln.core.utils.StringUtilsKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.bean.LoginBean;
import com.tpln.desktop_login.databinding.ActivitySetPrimaryPwdBinding;
import com.tpln.desktop_login.utils.DeskTopUtils;
import com.tpln.desktop_login.utils.LoginUtils;
import com.tpln.desktop_login.view.SoftKeyBoardListener;
import com.tpln.desktop_login.viewmodel.PrimaryPwdSetViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.widget.EditTextWithSouGouInput;
import com.tpln.view.widget.okgo.GsonUtil;
import java.util.Locale;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016J\b\u0010\u0016\u001a\u00020\u000bH\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0016J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u000bJ\b\u0010\u001c\u001a\u00020\u000bH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001d"},
   d2 = {"Lcom/tpln/desktop_login/activity/PrimaryPwdSetActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/desktop_login/databinding/ActivitySetPrimaryPwdBinding;", "()V", "viewModel", "Lcom/tpln/desktop_login/viewmodel/PrimaryPwdSetViewModel;", "getViewModel", "()Lcom/tpln/desktop_login/viewmodel/PrimaryPwdSetViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "applyTheme", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "changeEditTextState", "iv", "Landroid/widget/ImageView;", "et", "Lcom/tpln/view/widget/EditTextWithSouGouInput;", "getLayoutId", "", "initData", "initObserve", "initView", "nextStepEnable", "boolean", "", "setNewPwdSuccess", "skipResult", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PrimaryPwdSetActivity extends DeskTopUiStateActivity<ActivitySetPrimaryPwdBinding> {
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$V6hyOjhn1D6VfdBTvUjWM3XvFUY(ActivitySetPrimaryPwdBinding var0, View var1) {
      initView$lambda$2$lambda$0(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$m1dIrJRtAExD1aMfSW7ZNKxemns(ActivitySetPrimaryPwdBinding var0, View var1) {
      initView$lambda$2$lambda$1(var0, var1);
   }

   public PrimaryPwdSetActivity() {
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
      this.viewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(PrimaryPwdSetViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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

   private final void applyTheme() {
      LinearLayout var1 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).llContent;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.llContent");
      ThemeExpandKt.setViewThemeColor((View)var1, "theme_common_color_transparent");
      View var2 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).vLine;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.vLine");
      ThemeExpandKt.setViewThemeColor(var2, "theme_common_color_transparent");
      RelativeLayout var3 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).rlContent;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.rlContent");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_personal_daily_plan_bg", false, false, 6, (Object)null);
      ImageView var4 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).ivBack;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.ivBack");
      ThemeExpandKt.setViewThemeIcon$default((View)var4, "theme_login_icon_back_yellow", false, false, 4, (Object)null);
      TextView var5 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).tvTitle;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvTitle");
      ThemeExpandKt.setViewThemeColor((View)var5, "theme_common_color_btn_update");
      var1 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).llContentBg;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.llContentBg");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_personal_bg_person_card_down", false, false, 6, (Object)null);
      var3 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).rlPwd;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.rlPwd");
      ThemeExpandKt.setViewThemeDrawableColor((View)var3, "theme_common_color_solid", "theme_common_color_stroke", 1.0F);
      var4 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).ivPsw;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.ivPsw");
      ThemeExpandKt.setViewThemeIcon$default((View)var4, "theme_login_icon_psw", false, false, 6, (Object)null);
      var4 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).ivSetPswClearOne;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.ivSetPswClearOne");
      ThemeExpandKt.setViewThemeIcon$default((View)var4, "theme_login_icon_round_clear", false, false, 6, (Object)null);
      var4 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).ivLoginSeePswOne;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.ivLoginSeePswOne");
      ThemeExpandKt.setViewThemeIcon$default((View)var4, "theme_login_icon_psw_invisible", false, false, 6, (Object)null);
      EditTextWithSouGouInput var6 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).etLoginForgetPswOne;
      Intrinsics.checkNotNullExpressionValue(var6, "binding.etLoginForgetPswOne");
      ThemeExpandKt.setViewThemeHitColor$default((View)var6, "theme_common_color_hint", false, false, 6, (Object)null);
      var6 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).etLoginForgetPswOne;
      Intrinsics.checkNotNullExpressionValue(var6, "binding.etLoginForgetPswOne");
      ThemeExpandKt.setViewThemeCursorDrawableColor((TextView)var6, R.drawable.shape_edittext_index, "theme_login_color_cursor");
      var5 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).tvDes;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvDes");
      ThemeExpandKt.setViewThemeColor((View)var5, "theme_common_color_label");
      var3 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).rlNewPwd;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.rlNewPwd");
      ThemeExpandKt.setViewThemeDrawableColor((View)var3, "theme_common_color_solid", "theme_common_color_stroke", 1.0F);
      var4 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).ivPswTwo;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.ivPswTwo");
      ThemeExpandKt.setViewThemeIcon$default((View)var4, "theme_login_icon_psw", false, false, 6, (Object)null);
      var4 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).ivSetPswClearTwo;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.ivSetPswClearTwo");
      ThemeExpandKt.setViewThemeIcon$default((View)var4, "theme_login_icon_round_clear", false, false, 6, (Object)null);
      var4 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).ivLoginSeePswTwo;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.ivLoginSeePswTwo");
      ThemeExpandKt.setViewThemeIcon$default((View)var4, "theme_login_icon_psw_invisible", false, false, 6, (Object)null);
      var6 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).etLoginForgetPswTwo;
      Intrinsics.checkNotNullExpressionValue(var6, "binding.etLoginForgetPswTwo");
      ThemeExpandKt.setViewThemeHitColor$default((View)var6, "theme_common_color_hint", false, false, 6, (Object)null);
      var6 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).etLoginForgetPswTwo;
      Intrinsics.checkNotNullExpressionValue(var6, "binding.etLoginForgetPswTwo");
      ThemeExpandKt.setViewThemeCursorDrawableColor((TextView)var6, R.drawable.shape_edittext_index, "theme_login_color_cursor");
      var5 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).tvPwsTips;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvPwsTips");
      ThemeExpandKt.setViewThemeColor((View)var5, "theme_login_color_tip");
      var5 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).tvLoginSetPswCancel;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvLoginSetPswCancel");
      ThemeExpandKt.setViewThemeDrawableColor((View)var5, "theme_common_color_solid_light", "theme_common_color_btn_update_bg", 2.0F);
      var5 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).tvLoginSetPswCancel;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvLoginSetPswCancel");
      ThemeExpandKt.setViewThemeColor((View)var5, "theme_common_color_btn_update");
      var5 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).tvLoginSetPswNext;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvLoginSetPswNext");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var5, "theme_common_color_btn_update_bg", (String)null, 0.0F, 6, (Object)null);
      var5 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).tvLoginSetPswNext;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvLoginSetPswNext");
      ThemeExpandKt.setViewThemeColor((View)var5, "theme_common_color_btn_update");
   }

   private final void changeEditTextState(ImageView var1, EditTextWithSouGouInput var2) {
      Object var3 = var1.getTag();
      Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Boolean");
      if ((Boolean)var3) {
         var1.setTag(false);
         var1.setBackgroundResource(R.mipmap.login_psw_no_see);
         ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_psw_invisible", false, false, 6, (Object)null);
         var2.setInputType(129);
      } else {
         var1.setTag(true);
         var1.setBackgroundResource(R.mipmap.login_psw_see);
         ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_psw_visible", false, false, 6, (Object)null);
         var2.setInputType(1);
      }

      var2.setSelection(String.valueOf(var2.getText()).length());
   }

   private final PrimaryPwdSetViewModel getViewModel() {
      return (PrimaryPwdSetViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initView$lambda$2$lambda$0(ActivitySetPrimaryPwdBinding var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "$this_run");
      var0.etLoginForgetPswOne.setText((CharSequence)"");
      var0.etLoginForgetPswOne.requestFocus();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void initView$lambda$2$lambda$1(ActivitySetPrimaryPwdBinding var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "$this_run");
      var0.etLoginForgetPswTwo.setText((CharSequence)"");
      var0.etLoginForgetPswTwo.requestFocus();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private final void skipResult() {
      LoginBean var1 = (LoginBean)GsonUtil.GsonToBean(TPSKV.INSTANCE.getLoginInfo(), LoginBean.class);
      var1.setLogined(1);
      LoginUtils.Companion.saveUserInfo(var1, false, (String)null, (String)null);
      LoginUtils.Companion.toHomeOrOther$default(LoginUtils.Companion, var1, (Activity)this, (LoginActivity)null, false, 8, (Object)null);
      this.finish();
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return R.layout.activity_set_primary_pwd;
   }

   public void initData() {
   }

   public void initObserve() {
      LiveData var1 = this.getViewModel().updatePsw();
      Observer var2 = (Observer)(new Observer<T>(this) {
         final PrimaryPwdSetActivity this$0;

         public {
            this.this$0 = var1;
         }

         public final void onChanged(T var1) {
            Result var2 = (Result)var1;
            if (var2 instanceof Result.Success) {
               this.this$0.setNewPwdSuccess();
            } else if (var2 instanceof Result.Error) {
               UIExtsKt.toast((Activity)((Activity)this.this$0), ((Result.Error)var2).getMessage(), 17);
            }

         }
      });
      LifecycleOwner var3 = (LifecycleOwner)this;
      var1.observe(var3, var2);
      this.getViewModel().getSkipSetPsw().observe(var3, (Observer)(new Observer<T>(this) {
         final PrimaryPwdSetActivity this$0;

         public {
            this.this$0 = var1;
         }

         public final void onChanged(T var1) {
            Result var2 = (Result)var1;
            if (var2 instanceof Result.Success) {
               this.this$0.skipResult();
            } else if (var2 instanceof Result.Error) {
               UIExtsKt.toast((Activity)((Activity)this.this$0), ((Result.Error)var2).getMessage(), 17);
            }

         }
      }));
   }

   public void initView() {
      super.initView();
      ActivitySetPrimaryPwdBinding var2 = (ActivitySetPrimaryPwdBinding)this.getBinding();
      var2.etLoginForgetPswOne.requestFocus();
      ImageView var3 = var2.ivLoginSeePswOne;
      Boolean var1 = false;
      var3.setTag(var1);
      var2.ivLoginSeePswTwo.setTag(var1);
      var2.etLoginForgetPswOne.setInputType(129);
      var2.etLoginForgetPswTwo.setInputType(129);
      ViewKt.clickDelay$default((View)var2.tvLoginSetPswNext, (Function1)((Function1)(new Function1<TextView, Unit>(var2, this) {
         final ActivitySetPrimaryPwdBinding $this_run;
         final PrimaryPwdSetActivity this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Editable var8 = this.$this_run.etLoginForgetPswOne.getText();
            Object var3 = null;
            CharSequence var9;
            if (var8 != null) {
               var9 = StringsKt.trim((CharSequence)var8);
            } else {
               var9 = null;
            }

            CharSequence var4 = (CharSequence)String.valueOf(var9);
            var8 = this.$this_run.etLoginForgetPswTwo.getText();
            if (var8 != null) {
               var9 = StringsKt.trim((CharSequence)var8);
            } else {
               var9 = null;
            }

            boolean var2 = TextUtils.equals(var4, (CharSequence)String.valueOf(var9));
            var8 = this.$this_run.etLoginForgetPswOne.getText();
            if (var8 != null) {
               var9 = StringsKt.trim((CharSequence)var8);
            } else {
               var9 = null;
            }

            PrimaryPwdSetActivity var11;
            if (TextUtils.isEmpty((CharSequence)String.valueOf(var9))) {
               var11 = this.this$0;
               UIExtsKt.toast((Activity)((Activity)var11), var11.getString(R.string.tpLogin_empty_password), 17);
            } else {
               var8 = this.$this_run.etLoginForgetPswOne.getText();
               if (var8 != null) {
                  var9 = StringsKt.trim((CharSequence)var8);
               } else {
                  var9 = null;
               }

               if (!StringUtilsKt.isPWD8To16(String.valueOf(var9))) {
                  var11 = this.this$0;
                  UIExtsKt.toast((Activity)((Activity)var11), var11.getString(R.string.tpLogin_forget_password_type), 17);
               } else {
                  var8 = this.$this_run.etLoginForgetPswTwo.getText();
                  if (var8 != null) {
                     var9 = StringsKt.trim((CharSequence)var8);
                  } else {
                     var9 = null;
                  }

                  if (TextUtils.isEmpty((CharSequence)String.valueOf(var9))) {
                     var11 = this.this$0;
                     UIExtsKt.toast((Activity)((Activity)var11), var11.getString(R.string.tpLogin_empty_confirm_password), 17);
                  } else if (var2 ^ true) {
                     var11 = this.this$0;
                     UIExtsKt.toast((Activity)((Activity)var11), var11.getString(R.string.tpLogin_forget_password_type2), 17);
                  } else {
                     PrimaryPwdSetViewModel var10 = this.this$0.getViewModel();
                     String var5 = TPSKV.INSTANCE.getSystemLoginName();
                     var8 = this.$this_run.etLoginForgetPswOne.getText();
                     if (var8 != null) {
                        var9 = StringsKt.trim((CharSequence)var8);
                     } else {
                        var9 = null;
                     }

                     String var12 = String.valueOf(var9).toLowerCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var12, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                     String var6 = MD5Utils.MD5(var12);
                     Intrinsics.checkNotNullExpressionValue(var6, "MD5(\n                   …                        )");
                     Editable var7 = this.$this_run.etLoginForgetPswTwo.getText();
                     var9 = (CharSequence)var3;
                     if (var7 != null) {
                        var9 = StringsKt.trim((CharSequence)var7);
                     }

                     var12 = String.valueOf(var9).toLowerCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var12, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                     var12 = MD5Utils.MD5(var12);
                     Intrinsics.checkNotNullExpressionValue(var12, "MD5(etLoginForgetPswTwo.…).toString().lowercase())");
                     var10.updatePsw(var5, var6, var12);
                  }
               }
            }

         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.ivBack, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final PrimaryPwdSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.ivLoginSeePswOne, (Function1)((Function1)(new Function1<ImageView, Unit>(this, var2) {
         final ActivitySetPrimaryPwdBinding $this_run;
         final PrimaryPwdSetActivity this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            PrimaryPwdSetActivity var2 = this.this$0;
            var1 = this.$this_run.ivLoginSeePswOne;
            Intrinsics.checkNotNullExpressionValue(var1, "ivLoginSeePswOne");
            EditTextWithSouGouInput var3 = this.$this_run.etLoginForgetPswOne;
            Intrinsics.checkNotNullExpressionValue(var3, "etLoginForgetPswOne");
            var2.changeEditTextState(var1, var3);
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.ivLoginSeePswTwo, (Function1)((Function1)(new Function1<ImageView, Unit>(this, var2) {
         final ActivitySetPrimaryPwdBinding $this_run;
         final PrimaryPwdSetActivity this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            PrimaryPwdSetActivity var3 = this.this$0;
            var1 = this.$this_run.ivLoginSeePswTwo;
            Intrinsics.checkNotNullExpressionValue(var1, "ivLoginSeePswTwo");
            EditTextWithSouGouInput var2 = this.$this_run.etLoginForgetPswTwo;
            Intrinsics.checkNotNullExpressionValue(var2, "etLoginForgetPswTwo");
            var3.changeEditTextState(var1, var2);
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.tvLoginSetPswCancel, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final PrimaryPwdSetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getViewModel().skipSetPsw(TPSKV.INSTANCE.getSystemLoginName());
         }
      })), 0, 0, false, 14, (Object)null);
      var2.ivSetPswClearOne.setOnClickListener(new PrimaryPwdSetActivity$$ExternalSyntheticLambda0(var2));
      var2.ivSetPswClearTwo.setOnClickListener(new PrimaryPwdSetActivity$$ExternalSyntheticLambda1(var2));
      var2.etLoginForgetPswOne.setOnTextChangedListener((EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListenerImpl(var2, this) {
         final ActivitySetPrimaryPwdBinding $this_run;
         final PrimaryPwdSetActivity this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public void afterTextChanged(Editable var1) {
            Object var3;
            CharSequence var6;
            Integer var7;
            label30: {
               Intrinsics.checkNotNullParameter(var1, "editable");
               super.afterTextChanged(var1);
               var1 = this.$this_run.etLoginForgetPswOne.getText();
               var3 = null;
               if (var1 != null) {
                  var6 = StringsKt.trim((CharSequence)var1);
                  if (var6 != null) {
                     var7 = var6.length();
                     break label30;
                  }
               }

               var7 = null;
            }

            boolean var2 = false;
            if (var7 != null && var7 == 0) {
               this.this$0.nextStepEnable(false);
            } else {
               PrimaryPwdSetActivity var4 = this.this$0;
               Editable var5 = this.$this_run.etLoginForgetPswTwo.getText();
               var6 = (CharSequence)var3;
               if (var5 != null) {
                  var6 = StringsKt.trim((CharSequence)var5);
               }

               if (((CharSequence)String.valueOf(var6)).length() > 0) {
                  var2 = true;
               }

               var4.nextStepEnable(var2);
            }

         }
      }));
      var2.etLoginForgetPswTwo.setOnTextChangedListener((EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListenerImpl(var2, this) {
         final ActivitySetPrimaryPwdBinding $this_run;
         final PrimaryPwdSetActivity this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "editable");
            super.afterTextChanged(var1);
            var1 = this.$this_run.etLoginForgetPswTwo.getText();
            Object var4 = null;
            CharSequence var7;
            if (var1 != null) {
               var7 = StringsKt.trim((CharSequence)var1);
            } else {
               var7 = null;
            }

            int var2 = String.valueOf(var7).length();
            boolean var3 = false;
            if (var2 != 0) {
               PrimaryPwdSetActivity var5 = this.this$0;
               Editable var6 = this.$this_run.etLoginForgetPswOne.getText();
               var7 = (CharSequence)var4;
               if (var6 != null) {
                  var7 = StringsKt.trim((CharSequence)var6);
               }

               if (((CharSequence)String.valueOf(var7)).length() > 0) {
                  var3 = true;
               }

               var5.nextStepEnable(var3);
            } else {
               this.this$0.nextStepEnable(false);
            }

         }
      }));
      (new SoftKeyBoardListener((AppCompatActivity)this)).setOnSoftKeyBoardChangeListener((SoftKeyBoardListener.OnSoftKeyBoardChangeListener)(new SoftKeyBoardListener.OnSoftKeyBoardChangeListener(var2, this) {
         final ActivitySetPrimaryPwdBinding $this_run;
         final PrimaryPwdSetActivity this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public void keyBoardHide(int var1) {
            RelativeLayout var2 = this.$this_run.layoutControl;
            Intrinsics.checkNotNullExpressionValue(var2, "layoutControl");
            View var3 = (View)var2;
            PrimaryPwdSetActivity var5 = this.this$0;
            ViewGroup.LayoutParams var4 = var3.getLayoutParams();
            Objects.requireNonNull(var4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            var4 = (ViewGroup.LayoutParams)((LinearLayout.LayoutParams)var4);
            ((LinearLayout.LayoutParams)var4).topMargin = DeskTopUtils.Companion.dip2px(279.0F, (Context)var5);
            var3.setLayoutParams(var4);
         }

         public void keyBoardShow(int var1) {
            RelativeLayout var2 = this.$this_run.layoutControl;
            Intrinsics.checkNotNullExpressionValue(var2, "layoutControl");
            View var3 = (View)var2;
            PrimaryPwdSetActivity var5 = this.this$0;
            ViewGroup.LayoutParams var4 = var3.getLayoutParams();
            Objects.requireNonNull(var4, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            var4 = (ViewGroup.LayoutParams)((LinearLayout.LayoutParams)var4);
            ((LinearLayout.LayoutParams)var4).topMargin = DeskTopUtils.Companion.dip2px(53.0F, (Context)var5);
            var3.setLayoutParams(var4);
         }
      }));
      this.applyTheme();
   }

   public final void nextStepEnable(boolean var1) {
   }

   public final void setNewPwdSuccess() {
      Editable var1 = ((ActivitySetPrimaryPwdBinding)this.getBinding()).etLoginForgetPswOne.getText();
      CharSequence var2;
      if (var1 != null) {
         var2 = StringsKt.trim((CharSequence)var1);
      } else {
         var2 = null;
      }

      String var3 = String.valueOf(var2).toLowerCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
      TPSKV.INSTANCE.setPassword(var3);
      LoginBean var4 = (LoginBean)GsonUtil.GsonToBean(TPSKV.INSTANCE.getLoginInfo(), LoginBean.class);
      var4.setLogined(1);
      LoginUtils.Companion.saveUserInfo(var4, false, (String)null, (String)null);
      LoginUtils.Companion.toHomeOrOther$default(LoginUtils.Companion, var4, (Activity)this, (LoginActivity)null, false, 8, (Object)null);
      this.finish();
   }
}
