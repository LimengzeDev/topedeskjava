package com.tpln.desktop_login.fragment;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.activity.ForgetPassWordActivity;
import com.tpln.desktop_login.databinding.FragmentCheckNameBinding;
import com.tpln.desktop_login.utils.IdentifyingCode;
import com.tpln.mvvm.fragment.StateLessFragment;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.widget.EditTextWithSouGouInput;
import com.tpln.view.widget.iv.round.RoundImageView;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010\t\u001a\u00020\u0005J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u0005H\u0016¨\u0006\u0013"},
   d2 = {"Lcom/tpln/desktop_login/fragment/CheckUsernameFragment;", "Lcom/tpln/mvvm/fragment/StateLessFragment;", "Lcom/tpln/desktop_login/databinding/FragmentCheckNameBinding;", "()V", "applyTheme", "", "checkNameShowError", "boolean", "", "checkNameShowSuccess", "getLayoutId", "", "getUserName", "", "initData", "initObserve", "initView", "nextStepEnable", "onResume", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class CheckUsernameFragment extends StateLessFragment<FragmentCheckNameBinding> {
   // $FF: synthetic method
   public static void $r8$lambda$Pw0KzSBVGtcuAnq9yIKRCLHrcPs(CheckUsernameFragment var0, ForgetPassWordActivity var1, View var2, boolean var3) {
      initView$lambda$1$lambda$0(var0, var1, var2, var3);
   }

   private final void applyTheme() {
      RelativeLayout var1 = ((FragmentCheckNameBinding)this.getBinding()).rlContent;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.rlContent");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_common_icon_bg_dialog", false, false, 6, (Object)null);
      ImageView var2 = ((FragmentCheckNameBinding)this.getBinding()).ivLoginPhone;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivLoginPhone");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_username", false, false, 6, (Object)null);
      var2 = ((FragmentCheckNameBinding)this.getBinding()).ivDesktopClose;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivDesktopClose");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_common_icon_bg_dialog_close", false, false, 6, (Object)null);
      var1 = ((FragmentCheckNameBinding)this.getBinding()).rlLoginUsername;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.rlLoginUsername");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var1, "theme_common_color_dialog_solid", (String)null, 0.0F, 6, (Object)null);
      EditTextWithSouGouInput var3 = ((FragmentCheckNameBinding)this.getBinding()).etLoginForgetPswCheckName;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etLoginForgetPswCheckName");
      ThemeExpandKt.setViewThemeHitColor$default((View)var3, "theme_common_color_hint", false, false, 6, (Object)null);
      var3 = ((FragmentCheckNameBinding)this.getBinding()).etLoginForgetPswCheckName;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etLoginForgetPswCheckName");
      ThemeExpandKt.setViewThemeCursorDrawableColor((TextView)var3, R.drawable.shape_edittext_index, "theme_login_color_cursor");
      var2 = ((FragmentCheckNameBinding)this.getBinding()).ivLoginNameClear;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivLoginNameClear");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_common_icon_bg_dialog_clear", false, false, 6, (Object)null);
   }

   private static final void initView$lambda$1$lambda$0(CheckUsernameFragment var0, ForgetPassWordActivity var1, View var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$forgetPassWordActivity");
      if (var3) {
         Editable var6 = ((FragmentCheckNameBinding)var0.getBinding()).etLoginForgetPswCheckName.getText();
         Object var4 = null;
         CharSequence var7;
         if (var6 != null) {
            var7 = StringsKt.trim((CharSequence)var6);
         } else {
            var7 = null;
         }

         if (TextUtils.isEmpty((CharSequence)String.valueOf(var7))) {
            UIExtsKt.toast((Fragment)((Fragment)var0), var0.getString(R.string.tpLogin_username_hint), 17);
         } else {
            TPSKV.INSTANCE.setToken("");
            var6 = ((FragmentCheckNameBinding)var0.getBinding()).etLoginForgetPswCheckName.getText();
            CharSequence var5 = (CharSequence)var4;
            if (var6 != null) {
               var5 = StringsKt.trim((CharSequence)var6);
            }

            var1.checkUserName(String.valueOf(var5));
         }
      }

   }

   public final void checkNameShowError(boolean var1) {
      if (var1) {
         this.nextStepEnable(false);
         UIExtsKt.toast((Context)this.getContext(), this.getString(R.string.tpLogin_forget_psw_no_user), 17);
      } else {
         this.nextStepEnable(true);
      }

   }

   public final void checkNameShowSuccess() {
      ((FragmentCheckNameBinding)this.getBinding()).tvCheckNameTips1.setVisibility(8);
   }

   public int getLayoutId() {
      return R.layout.fragment_check_name;
   }

   public final String getUserName() {
      Editable var1 = ((FragmentCheckNameBinding)this.getBinding()).etLoginForgetPswCheckName.getText();
      CharSequence var2;
      if (var1 != null) {
         var2 = StringsKt.trim((CharSequence)var1);
      } else {
         var2 = null;
      }

      return String.valueOf(var2);
   }

   public void initData() {
   }

   public void initObserve() {
   }

   public void initView() {
      FragmentCheckNameBinding var3 = (FragmentCheckNameBinding)this.getBinding();
      FragmentActivity var4 = this.getActivity();
      Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type com.tpln.desktop_login.activity.ForgetPassWordActivity");
      ForgetPassWordActivity var6 = (ForgetPassWordActivity)var4;
      String var5 = TPSKV.INSTANCE.getLoginName();
      UtilExtsKt.todo(var5, (Function0)null.INSTANCE, (Function0)(new Function0<Unit>(var3, var5) {
         final String $name;
         final FragmentCheckNameBinding $this_run;

         {
            this.$this_run = var1;
            this.$name = var2;
         }

         public final void invoke() {
            this.$this_run.etLoginForgetPswCheckName.setText((CharSequence)this.$name);
            this.$this_run.etLoginForgetPswCheckName.setSelection(String.valueOf(this.$this_run.etLoginForgetPswCheckName.getText()).length());
         }
      }));
      ViewKt.clickDelay$default((View)var3.ivDesktopClose, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final CheckUsernameFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.requireActivity().finish();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.ivLoginNameClear, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final CheckUsernameFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            ((FragmentCheckNameBinding)this.this$0.getBinding()).etLoginForgetPswCheckName.setText((CharSequence)"");
            ((FragmentCheckNameBinding)this.this$0.getBinding()).etLoginForgetPswCheckName.requestFocus();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.ivCode, (Function1)((Function1)(new Function1<RoundImageView, Unit>(this) {
         final CheckUsernameFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(RoundImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Bitmap var2 = IdentifyingCode.getInstance().createBitmap();
            ((FragmentCheckNameBinding)this.this$0.getBinding()).ivCode.setImageBitmap(var2);
         }
      })), 0, 0, false, 14, (Object)null);
      var3.etLoginForgetPswCode.setOnFocusChangeListener(new CheckUsernameFragment$$ExternalSyntheticLambda0(this, var6));
      ViewKt.clickDelay$default((View)var3.tvLoginCheckNameNext, (Function1)((Function1)(new Function1<TextView, Unit>(var6, this) {
         final ForgetPassWordActivity $forgetPassWordActivity;
         final CheckUsernameFragment this$0;

         {
            this.$forgetPassWordActivity = var1;
            this.this$0 = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            TPSKV.INSTANCE.setToken("");
            ForgetPassWordActivity var2 = this.$forgetPassWordActivity;
            Editable var3 = ((FragmentCheckNameBinding)this.this$0.getBinding()).etLoginForgetPswCheckName.getText();
            CharSequence var4;
            if (var3 != null) {
               var4 = StringsKt.trim((CharSequence)var3);
            } else {
               var4 = null;
            }

            var2.checkUserNameAndCode(String.valueOf(var4));
         }
      })), 0, 0, false, 14, (Object)null);
      Editable var7 = ((FragmentCheckNameBinding)this.getBinding()).etLoginForgetPswCheckName.getText();
      boolean var2 = false;
      boolean var1 = var2;
      if (var7 != null) {
         Intrinsics.checkNotNullExpressionValue(var7, "text");
         var1 = var2;
         if (((CharSequence)var7).length() > 0) {
            var1 = true;
         }
      }

      this.nextStepEnable(var1);
      var3.etLoginForgetPswCheckName.addTextChangedListener((TextWatcher)(new TextWatcher(var3, this) {
         final FragmentCheckNameBinding $this_run;
         final CheckUsernameFragment this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "s");
            if (String.valueOf(this.$this_run.etLoginForgetPswCheckName.getText()).length() != 0) {
               this.this$0.nextStepEnable(true);
            } else {
               this.this$0.nextStepEnable(false);
            }

         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }
      }));
      var3.etLoginForgetPswCode.addTextChangedListener((TextWatcher)(new TextWatcher(var3, this) {
         final FragmentCheckNameBinding $this_run;
         final CheckUsernameFragment this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "s");
            if (String.valueOf(this.$this_run.etLoginForgetPswCode.getText()).length() != 0) {
               var1 = this.$this_run.etLoginForgetPswCheckName.getText();
               Object var3 = null;
               CharSequence var5;
               if (var1 != null) {
                  var5 = StringsKt.trim((CharSequence)var1);
               } else {
                  var5 = null;
               }

               boolean var2;
               if (((CharSequence)String.valueOf(var5)).length() > 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var2) {
                  Editable var4 = this.$this_run.etLoginForgetPswCode.getText();
                  var5 = (CharSequence)var3;
                  if (var4 != null) {
                     var5 = StringsKt.trim((CharSequence)var4);
                  }

                  if (String.valueOf(var5).length() == 4) {
                     this.this$0.nextStepEnable(true);
                     return;
                  }
               }
            }

            this.this$0.nextStepEnable(false);
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }
      }));
      this.applyTheme();
   }

   public final void nextStepEnable(boolean var1) {
      TextView var2;
      if (var1) {
         ((FragmentCheckNameBinding)this.getBinding()).tvLoginCheckNameNext.setClickable(true);
         ((FragmentCheckNameBinding)this.getBinding()).tvLoginCheckNameNext.setBackgroundResource(R.drawable.selector_common_btn_bg_desktop);
         var2 = ((FragmentCheckNameBinding)this.getBinding()).tvLoginCheckNameNext;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginCheckNameNext");
         ThemeExpandKt.setViewThemeSelectorDrawable$default((View)var2, CollectionsKt.listOf(new Triple[]{new Triple(16842919, "theme_common_color_hint", 40.0F), new Triple(-16842910, "theme_common_color_btn", 40.0F), new Triple(-16842919, "theme_common_color_hint", 40.0F), new Triple(16842910, "theme_common_color_hint", 40.0F)}), false, 2, (Object)null);
         var2 = ((FragmentCheckNameBinding)this.getBinding()).tvLoginCheckNameNext;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginCheckNameNext");
         ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_btn");
      } else {
         ((FragmentCheckNameBinding)this.getBinding()).tvLoginCheckNameNext.setClickable(false);
         ((FragmentCheckNameBinding)this.getBinding()).tvLoginCheckNameNext.setBackgroundResource(R.drawable.shape_bg_btn_disable);
         var2 = ((FragmentCheckNameBinding)this.getBinding()).tvLoginCheckNameNext;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginCheckNameNext");
         ThemeExpandKt.setViewThemeDrawableColor$default((View)var2, "theme_common_color_hint", (String)null, 0.0F, 6, (Object)null);
         var2 = ((FragmentCheckNameBinding)this.getBinding()).tvLoginCheckNameNext;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginCheckNameNext");
         ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_dialog_disable");
      }

   }

   public void onResume() {
      super.onResume();
      Bitmap var1 = IdentifyingCode.getInstance().createBitmap();
      ((FragmentCheckNameBinding)this.getBinding()).ivCode.setImageBitmap(var1);
   }
}
