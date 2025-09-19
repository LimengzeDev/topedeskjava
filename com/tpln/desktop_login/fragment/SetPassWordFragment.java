package com.tpln.desktop_login.fragment;

import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.MD5Utils;
import com.tpln.core.utils.MyUtilsKt;
import com.tpln.core.utils.StringUtilsKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.activity.ForgetPassWordActivity;
import com.tpln.desktop_login.base.DeskTopUiStateFragment;
import com.tpln.desktop_login.databinding.FragmentSetPasswordBinding;
import com.tpln.desktop_login.utils.DeskTopUtils;
import com.tpln.desktop_login.viewmodel.ForgetPasswordViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.widget.EditTextWithSouGouInput;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016J\b\u0010\u0016\u001a\u00020\u000bH\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0016J\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001b"},
   d2 = {"Lcom/tpln/desktop_login/fragment/SetPassWordFragment;", "Lcom/tpln/desktop_login/base/DeskTopUiStateFragment;", "Lcom/tpln/desktop_login/databinding/FragmentSetPasswordBinding;", "()V", "viewModel", "Lcom/tpln/desktop_login/viewmodel/ForgetPasswordViewModel;", "getViewModel", "()Lcom/tpln/desktop_login/viewmodel/ForgetPasswordViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "applyTheme", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "changeEditTextState", "iv", "Landroid/widget/ImageView;", "et", "Lcom/tpln/view/widget/EditTextWithSouGouInput;", "getLayoutId", "", "initData", "initObserve", "initView", "nextStepEnable", "boolean", "", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SetPassWordFragment extends DeskTopUiStateFragment<FragmentSetPasswordBinding> {
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$eD5UK36D9hmGJJHSYv8torx4uYM(Function1 var0, Object var1) {
      initObserve$lambda$1(var0, var1);
   }

   public SetPassWordFragment() {
      Fragment var1 = (Fragment)this;
      Function0 var2 = (Function0)(new Function0<Fragment>(var1) {
         final Fragment $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final Fragment invoke() {
            return this.$this_viewModels;
         }
      });
      Function0 var3 = (Function0)null;
      this.viewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(var1, Reflection.getOrCreateKotlinClass(ForgetPasswordViewModel.class), (Function0)(new Function0<ViewModelStore>(var2) {
         final Function0 $ownerProducer;

         public {
            this.$ownerProducer = var1;
         }

         public final ViewModelStore invoke() {
            ViewModelStore var1 = ((ViewModelStoreOwner)this.$ownerProducer.invoke()).getViewModelStore();
            Intrinsics.checkNotNullExpressionValue(var1, "ownerProducer().viewModelStore");
            return var1;
         }
      }), (Function0)null);
   }

   private final void applyTheme() {
      LinearLayout var1 = ((FragmentSetPasswordBinding)this.getBinding()).llContent;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.llContent");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_common_icon_bg_dialog", false, false, 6, (Object)null);
      ImageView var2 = ((FragmentSetPasswordBinding)this.getBinding()).ivMobile;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivMobile");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_psw", false, false, 6, (Object)null);
      var2 = ((FragmentSetPasswordBinding)this.getBinding()).ivMobileTag;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivMobileTag");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_psw", false, false, 6, (Object)null);
      var2 = ((FragmentSetPasswordBinding)this.getBinding()).ivDesktopClose;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivDesktopClose");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_common_icon_bg_dialog_close", false, false, 6, (Object)null);
      RelativeLayout var3 = ((FragmentSetPasswordBinding)this.getBinding()).rlLoginUsername;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.rlLoginUsername");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_dialog_solid", (String)null, 0.0F, 6, (Object)null);
      var3 = ((FragmentSetPasswordBinding)this.getBinding()).rlLoginUsernameRe;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.rlLoginUsernameRe");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_dialog_solid", (String)null, 0.0F, 6, (Object)null);
      EditTextWithSouGouInput var4 = ((FragmentSetPasswordBinding)this.getBinding()).etLoginForgetPswOne;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.etLoginForgetPswOne");
      ThemeExpandKt.setViewThemeHitColor$default((View)var4, "theme_common_color_hint", false, false, 6, (Object)null);
      var4 = ((FragmentSetPasswordBinding)this.getBinding()).etLoginForgetPswOne;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.etLoginForgetPswOne");
      ThemeExpandKt.setViewThemeCursorDrawableColor((TextView)var4, R.drawable.shape_edittext_index, "theme_login_color_cursor");
      TextView var5 = ((FragmentSetPasswordBinding)this.getBinding()).tvPwsTip;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvPwsTip");
      ThemeExpandKt.setViewThemeColor((View)var5, "theme_common_color_des");
      var4 = ((FragmentSetPasswordBinding)this.getBinding()).etLoginForgetPswTwo;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.etLoginForgetPswTwo");
      ThemeExpandKt.setViewThemeHitColor$default((View)var4, "theme_common_color_hint", false, false, 6, (Object)null);
      var4 = ((FragmentSetPasswordBinding)this.getBinding()).etLoginForgetPswTwo;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.etLoginForgetPswTwo");
      ThemeExpandKt.setViewThemeCursorDrawableColor((TextView)var4, R.drawable.shape_edittext_index, "theme_login_color_cursor");
      var2 = ((FragmentSetPasswordBinding)this.getBinding()).ivLoginForgetPswOne;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivLoginForgetPswOne");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_psw_invisible", false, false, 6, (Object)null);
      var2 = ((FragmentSetPasswordBinding)this.getBinding()).ivLoginForgetPswTwo;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivLoginForgetPswTwo");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_psw_invisible", false, false, 6, (Object)null);
   }

   private final void changeEditTextState(ImageView var1, EditTextWithSouGouInput var2) {
      Object var3 = var1.getTag();
      Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Boolean");
      if ((Boolean)var3) {
         var1.setTag(false);
         var1.setImageResource(R.mipmap.login_psw_no_see);
         ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_psw_invisible", false, false, 6, (Object)null);
         var2.setInputType(129);
      } else {
         var1.setTag(true);
         var1.setImageResource(R.mipmap.login_psw_see);
         ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_psw_visible", false, false, 6, (Object)null);
         var2.setInputType(1);
      }

      var2.setSelection(String.valueOf(var2.getText()).length());
   }

   private final ForgetPasswordViewModel getViewModel() {
      return (ForgetPasswordViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$1(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return R.layout.fragment_set_password;
   }

   public void initData() {
   }

   public void initObserve() {
      this.getViewModel().updatePsw().observe((LifecycleOwner)this, new SetPassWordFragment$$ExternalSyntheticLambda0((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final SetPassWordFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            if (var1 instanceof Result.Success) {
               FragmentActivity var2 = this.this$0.getActivity();
               Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type com.tpln.desktop_login.activity.ForgetPassWordActivity");
               ((ForgetPassWordActivity)var2).setNewPassWordSuccess();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast((Fragment)((Fragment)this.this$0), ((Result.Error)var1).getMessage(), 17);
            }

         }
      })));
   }

   public void initView() {
      FragmentSetPasswordBinding var2 = (FragmentSetPasswordBinding)this.getBinding();
      var2.etLoginForgetPswOne.requestFocus();
      TextView var3 = var2.tvLoginSetPswNext;
      Boolean var1 = false;
      var3.setClickable(false);
      var2.ivLoginForgetPswOne.setTag(var1);
      var2.ivLoginForgetPswTwo.setTag(var1);
      var2.etLoginForgetPswOne.setInputType(129);
      var2.etLoginForgetPswTwo.setInputType(129);
      ViewKt.clickDelay$default((View)var2.tvLoginSetPswNext, (Function1)((Function1)(new Function1<TextView, Unit>(var2, this) {
         final FragmentSetPasswordBinding $this_run;
         final SetPassWordFragment this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Editable var7 = this.$this_run.etLoginForgetPswOne.getText();
            Object var2 = null;
            CharSequence var8;
            if (var7 != null) {
               var8 = StringsKt.trim((CharSequence)var7);
            } else {
               var8 = null;
            }

            CharSequence var3 = (CharSequence)String.valueOf(var8);
            var7 = this.$this_run.etLoginForgetPswTwo.getText();
            if (var7 != null) {
               var8 = StringsKt.trim((CharSequence)var7);
            } else {
               var8 = null;
            }

            SetPassWordFragment var11;
            if (TextUtils.equals(var3, (CharSequence)String.valueOf(var8)) ^ true) {
               var11 = this.this$0;
               UIExtsKt.toast((Fragment)((Fragment)var11), var11.getString(R.string.tpLogin_forget_password_type2), 17);
            } else {
               var7 = this.$this_run.etLoginForgetPswOne.getText();
               if (var7 != null) {
                  var8 = StringsKt.trim((CharSequence)var7);
               } else {
                  var8 = null;
               }

               if (MyUtilsKt.isNum(String.valueOf(var8))) {
                  var11 = this.this$0;
                  UIExtsKt.toast((Fragment)((Fragment)var11), var11.getString(R.string.tpLogin_all_num_password), 17);
               } else {
                  DeskTopUtils.Companion var9 = DeskTopUtils.Companion;
                  var7 = this.$this_run.etLoginForgetPswOne.getText();
                  if (var7 != null) {
                     var8 = StringsKt.trim((CharSequence)var7);
                  } else {
                     var8 = null;
                  }

                  if (var9.isLetter(String.valueOf(var8))) {
                     var11 = this.this$0;
                     UIExtsKt.toast((Fragment)((Fragment)var11), var11.getString(R.string.tpLogin_all_letter_password), 17);
                  } else {
                     var7 = this.$this_run.etLoginForgetPswOne.getText();
                     if (var7 != null) {
                        var8 = StringsKt.trim((CharSequence)var7);
                     } else {
                        var8 = null;
                     }

                     if (!StringUtilsKt.isPWD8To16(String.valueOf(var8))) {
                        var11 = this.this$0;
                        UIExtsKt.toast((Fragment)((Fragment)var11), var11.getString(R.string.tpLogin_forget_password_type), 17);
                     } else {
                        FragmentActivity var12 = this.this$0.getActivity();
                        Intrinsics.checkNotNull(var12, "null cannot be cast to non-null type com.tpln.desktop_login.activity.ForgetPassWordActivity");
                        ForgetPassWordActivity var13 = (ForgetPassWordActivity)var12;
                        ForgetPasswordViewModel var10 = this.this$0.getViewModel();
                        String var4 = var13.getUserName();
                        var7 = this.$this_run.etLoginForgetPswOne.getText();
                        if (var7 != null) {
                           var8 = StringsKt.trim((CharSequence)var7);
                        } else {
                           var8 = null;
                        }

                        String var14 = String.valueOf(var8).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(var14, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        String var5 = MD5Utils.MD5(var14);
                        Intrinsics.checkNotNullExpressionValue(var5, "MD5(\n                   …                        )");
                        Editable var6 = this.$this_run.etLoginForgetPswTwo.getText();
                        var8 = (CharSequence)var2;
                        if (var6 != null) {
                           var8 = StringsKt.trim((CharSequence)var6);
                        }

                        var14 = String.valueOf(var8).toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(var14, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                        var14 = MD5Utils.MD5(var14);
                        Intrinsics.checkNotNullExpressionValue(var14, "MD5(etLoginForgetPswTwo.…).toString().lowercase())");
                        var10.updatePsw(var4, var5, var14);
                     }
                  }
               }
            }

         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.ivDesktopClose, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final SetPassWordFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.requireActivity().finish();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.ivLoginForgetPswOne, (Function1)((Function1)(new Function1<ImageView, Unit>(this, var2) {
         final FragmentSetPasswordBinding $this_run;
         final SetPassWordFragment this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            SetPassWordFragment var4 = this.this$0;
            ImageView var3 = this.$this_run.ivLoginForgetPswOne;
            Intrinsics.checkNotNullExpressionValue(var3, "ivLoginForgetPswOne");
            EditTextWithSouGouInput var2 = this.$this_run.etLoginForgetPswOne;
            Intrinsics.checkNotNullExpressionValue(var2, "etLoginForgetPswOne");
            var4.changeEditTextState(var3, var2);
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var2.ivLoginForgetPswTwo, (Function1)((Function1)(new Function1<ImageView, Unit>(this, var2) {
         final FragmentSetPasswordBinding $this_run;
         final SetPassWordFragment this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            SetPassWordFragment var3 = this.this$0;
            var1 = this.$this_run.ivLoginForgetPswTwo;
            Intrinsics.checkNotNullExpressionValue(var1, "ivLoginForgetPswTwo");
            EditTextWithSouGouInput var2 = this.$this_run.etLoginForgetPswTwo;
            Intrinsics.checkNotNullExpressionValue(var2, "etLoginForgetPswTwo");
            var3.changeEditTextState(var1, var2);
         }
      })), 0, 0, false, 14, (Object)null);
      var2.etLoginForgetPswOne.setOnTextChangedListener((EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListenerImpl(var2, this) {
         final FragmentSetPasswordBinding $this_run;
         final SetPassWordFragment this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public void afterTextChanged(Editable var1) {
            Object var3;
            CharSequence var6;
            Integer var7;
            label31: {
               Intrinsics.checkNotNullParameter(var1, "editable");
               super.afterTextChanged(var1);
               var1 = this.$this_run.etLoginForgetPswOne.getText();
               var3 = null;
               if (var1 != null) {
                  var6 = StringsKt.trim((CharSequence)var1);
                  if (var6 != null) {
                     var7 = var6.length();
                     break label31;
                  }
               }

               var7 = null;
            }

            if (var7 != null && var7 == 0) {
               this.$this_run.ivLoginForgetPswOne.setVisibility(8);
               this.this$0.nextStepEnable(false);
            } else {
               SetPassWordFragment var4 = this.this$0;
               Editable var5 = this.$this_run.etLoginForgetPswTwo.getText();
               var6 = (CharSequence)var3;
               if (var5 != null) {
                  var6 = StringsKt.trim((CharSequence)var5);
               }

               boolean var2;
               if (((CharSequence)String.valueOf(var6)).length() > 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               var4.nextStepEnable(var2);
               this.$this_run.ivLoginForgetPswOne.setVisibility(0);
            }

         }
      }));
      var2.etLoginForgetPswTwo.setOnTextChangedListener((EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListenerImpl(var2, this) {
         final FragmentSetPasswordBinding $this_run;
         final SetPassWordFragment this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "editable");
            super.afterTextChanged(var1);
            var1 = this.$this_run.etLoginForgetPswTwo.getText();
            Object var3 = null;
            CharSequence var6;
            if (var1 != null) {
               var6 = StringsKt.trim((CharSequence)var1);
            } else {
               var6 = null;
            }

            if (String.valueOf(var6).length() != 0) {
               SetPassWordFragment var4 = this.this$0;
               Editable var5 = this.$this_run.etLoginForgetPswOne.getText();
               var6 = (CharSequence)var3;
               if (var5 != null) {
                  var6 = StringsKt.trim((CharSequence)var5);
               }

               boolean var2;
               if (((CharSequence)String.valueOf(var6)).length() > 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               var4.nextStepEnable(var2);
               this.$this_run.ivLoginForgetPswTwo.setVisibility(0);
            } else {
               this.$this_run.ivLoginForgetPswTwo.setVisibility(8);
               this.this$0.nextStepEnable(false);
            }

         }
      }));
      this.applyTheme();
   }

   public final void nextStepEnable(boolean var1) {
      ((FragmentSetPasswordBinding)this.getBinding()).tvLoginSetPswNext.setClickable(var1);
      TextView var2;
      if (var1) {
         ((FragmentSetPasswordBinding)this.getBinding()).tvLoginSetPswNext.setBackgroundResource(R.drawable.selector_common_btn_bg_desktop);
         var2 = ((FragmentSetPasswordBinding)this.getBinding()).tvLoginSetPswNext;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginSetPswNext");
         ThemeExpandKt.setViewThemeSelectorDrawable$default((View)var2, CollectionsKt.listOf(new Triple[]{new Triple(16842919, "theme_common_color_hint", 40.0F), new Triple(-16842910, "theme_common_color_btn", 40.0F), new Triple(-16842919, "theme_common_color_hint", 40.0F), new Triple(16842910, "theme_common_color_hint", 40.0F)}), false, 2, (Object)null);
         var2 = ((FragmentSetPasswordBinding)this.getBinding()).tvLoginSetPswNext;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginSetPswNext");
         ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_btn");
      } else {
         ((FragmentSetPasswordBinding)this.getBinding()).tvLoginSetPswNext.setBackgroundResource(R.drawable.shape_bg_btn_disable);
         var2 = ((FragmentSetPasswordBinding)this.getBinding()).tvLoginSetPswNext;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginSetPswNext");
         ThemeExpandKt.setViewThemeDrawableColor$default((View)var2, "theme_common_color_hint", (String)null, 0.0F, 6, (Object)null);
         var2 = ((FragmentSetPasswordBinding)this.getBinding()).tvLoginSetPswNext;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginSetPswNext");
         ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_dialog_disable");
      }

   }
}
