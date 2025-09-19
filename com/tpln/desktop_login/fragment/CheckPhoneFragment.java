package com.tpln.desktop_login.fragment;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.MD5Utils;
import com.tpln.core.utils.MyUtilsKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.activity.ForgetPassWordActivity;
import com.tpln.desktop_login.base.DeskTopUiStateFragment;
import com.tpln.desktop_login.databinding.FragmentCheckPhoneBinding;
import com.tpln.desktop_login.utils.CountDownTimerUtils;
import com.tpln.desktop_login.viewmodel.ForgetPasswordViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.verification.widget.BlockPuzzleDialog;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.widget.EditTextWithSouGouInput;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u000e\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bJ\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0016H\u0016J\b\u0010\u001f\u001a\u00020\u0016H\u0016J\b\u0010 \u001a\u00020\u0016H\u0016J\u000e\u0010!\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""},
   d2 = {"Lcom/tpln/desktop_login/fragment/CheckPhoneFragment;", "Lcom/tpln/desktop_login/base/DeskTopUiStateFragment;", "Lcom/tpln/desktop_login/databinding/FragmentCheckPhoneBinding;", "()V", "forgetPassWordActivity", "Lcom/tpln/desktop_login/activity/ForgetPassWordActivity;", "getForgetPassWordActivity", "()Lcom/tpln/desktop_login/activity/ForgetPassWordActivity;", "setForgetPassWordActivity", "(Lcom/tpln/desktop_login/activity/ForgetPassWordActivity;)V", "mBlockPuzzleDialog", "Lcom/tpln/verification/widget/BlockPuzzleDialog;", "getMBlockPuzzleDialog", "()Lcom/tpln/verification/widget/BlockPuzzleDialog;", "mBlockPuzzleDialog$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/tpln/desktop_login/viewmodel/ForgetPasswordViewModel;", "getViewModel", "()Lcom/tpln/desktop_login/viewmodel/ForgetPasswordViewModel;", "viewModel$delegate", "applyTheme", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getCodeEnable", "boolean", "", "getLayoutId", "", "initData", "initObserve", "initView", "nextStepEnable", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class CheckPhoneFragment extends DeskTopUiStateFragment<FragmentCheckPhoneBinding> {
   public ForgetPassWordActivity forgetPassWordActivity;
   private final Lazy mBlockPuzzleDialog$delegate;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$64rVg3migT_qHtWlzU8xeh4l0Qk/* $FF was: $r8$lambda$64rVg3migT-qHtWlzU8xeh4l0Qk*/(Function1 var0, Object var1) {
      initObserve$lambda$1(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$Wz_e1klf79HhYaKWiBrjxHuRaFM/* $FF was: $r8$lambda$Wz-e1klf79HhYaKWiBrjxHuRaFM*/(Function1 var0, Object var1) {
      initObserve$lambda$2(var0, var1);
   }

   public CheckPhoneFragment() {
      Fragment var1 = (Fragment)this;
      Function0 var3 = (Function0)(new Function0<Fragment>(var1) {
         final Fragment $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final Fragment invoke() {
            return this.$this_viewModels;
         }
      });
      Function0 var2 = (Function0)null;
      this.viewModel$delegate = FragmentViewModelLazyKt.createViewModelLazy(var1, Reflection.getOrCreateKotlinClass(ForgetPasswordViewModel.class), (Function0)(new Function0<ViewModelStore>(var3) {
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
      this.mBlockPuzzleDialog$delegate = LazyKt.lazy((Function0)(new Function0<BlockPuzzleDialog>(this) {
         final CheckPhoneFragment this$0;

         {
            this.this$0 = var1;
         }

         public final BlockPuzzleDialog invoke() {
            FragmentActivity var1 = this.this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(var1, "requireActivity()");
            return new BlockPuzzleDialog((Context)var1);
         }
      }));
   }

   private final void applyTheme() {
      LinearLayout var1 = ((FragmentCheckPhoneBinding)this.getBinding()).llContent;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.llContent");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_common_icon_bg_dialog", false, false, 6, (Object)null);
      ImageView var2 = ((FragmentCheckPhoneBinding)this.getBinding()).ivLoginPhone;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivLoginPhone");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_bg_mobile", false, false, 6, (Object)null);
      var2 = ((FragmentCheckPhoneBinding)this.getBinding()).ivDesktopClose;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivDesktopClose");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_common_icon_bg_dialog_close", false, false, 6, (Object)null);
      RelativeLayout var3 = ((FragmentCheckPhoneBinding)this.getBinding()).rlLoginUsername;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.rlLoginUsername");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_dialog_solid", (String)null, 0.0F, 6, (Object)null);
      var3 = ((FragmentCheckPhoneBinding)this.getBinding()).rlSmsBg;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.rlSmsBg");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_dialog_solid", (String)null, 0.0F, 6, (Object)null);
      EditTextWithSouGouInput var4 = ((FragmentCheckPhoneBinding)this.getBinding()).etLoginForgetPswCheckPhone;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.etLoginForgetPswCheckPhone");
      ThemeExpandKt.setViewThemeHitColor$default((View)var4, "theme_common_color_hint", false, false, 6, (Object)null);
      var4 = ((FragmentCheckPhoneBinding)this.getBinding()).etLoginForgetPswCheckPhone;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.etLoginForgetPswCheckPhone");
      ThemeExpandKt.setViewThemeCursorDrawableColor((TextView)var4, R.drawable.shape_edittext_index, "theme_login_color_cursor");
      var2 = ((FragmentCheckPhoneBinding)this.getBinding()).ivLoginPhoneClear;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivLoginPhoneClear");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_common_icon_bg_dialog_clear", false, false, 6, (Object)null);
      TextView var5 = ((FragmentCheckPhoneBinding)this.getBinding()).tvCheckPhoneNumTips;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvCheckPhoneNumTips");
      ThemeExpandKt.setViewThemeColor((View)var5, "theme_common_color_des");
      var4 = ((FragmentCheckPhoneBinding)this.getBinding()).etLoginForgetPswCode;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.etLoginForgetPswCode");
      ThemeExpandKt.setViewThemeHitColor$default((View)var4, "theme_common_color_hint", false, false, 6, (Object)null);
      var4 = ((FragmentCheckPhoneBinding)this.getBinding()).etLoginForgetPswCode;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.etLoginForgetPswCode");
      ThemeExpandKt.setViewThemeCursorDrawableColor((TextView)var4, R.drawable.shape_edittext_index, "theme_login_color_cursor");
      var5 = ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginForgetPswGetCode;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvLoginForgetPswGetCode");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var5, "theme_common_color_hint_50", (String)null, 0.0F, 6, (Object)null);
      var5 = ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginForgetPswGetCode;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tvLoginForgetPswGetCode");
      ThemeExpandKt.setViewThemeColor((View)var5, "theme_common_color_dialog_disable");
   }

   private final BlockPuzzleDialog getMBlockPuzzleDialog() {
      return (BlockPuzzleDialog)this.mBlockPuzzleDialog$delegate.getValue();
   }

   private final ForgetPasswordViewModel getViewModel() {
      return (ForgetPasswordViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$1(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$2(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public final void getCodeEnable(boolean var1) {
      TextView var3;
      if (var1) {
         ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginForgetPswGetCode.setClickable(true);
         ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginForgetPswGetCode.setBackgroundResource(R.drawable.shape_bg_btn_phonecode_clickable);
         ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginForgetPswGetCode.setTextColor(-1);
         var3 = ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginForgetPswGetCode;
         Intrinsics.checkNotNullExpressionValue(var3, "binding.tvLoginForgetPswGetCode");
         ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_hint_50", (String)null, 0.0F, 6, (Object)null);
         var3 = ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginForgetPswGetCode;
         Intrinsics.checkNotNullExpressionValue(var3, "binding.tvLoginForgetPswGetCode");
         ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_btn");
      } else {
         var3 = ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginForgetPswGetCode;
         int var2 = 0;
         var3.setClickable(false);
         ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginForgetPswGetCode.setBackgroundResource(R.drawable.shape_bg_btn_get_code);
         TextView var4 = ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginForgetPswGetCode;
         Integer var5 = ResourceUtils.getColor(R.color.white);
         if (var5 != null) {
            var2 = var5;
         }

         var4.setTextColor(var2);
         var3 = ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginForgetPswGetCode;
         Intrinsics.checkNotNullExpressionValue(var3, "binding.tvLoginForgetPswGetCode");
         ThemeExpandKt.setViewThemeDrawableColor$default((View)var3, "theme_common_color_hint_50", (String)null, 0.0F, 6, (Object)null);
         var3 = ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginForgetPswGetCode;
         Intrinsics.checkNotNullExpressionValue(var3, "binding.tvLoginForgetPswGetCode");
         ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_dialog_disable");
      }

   }

   public final ForgetPassWordActivity getForgetPassWordActivity() {
      ForgetPassWordActivity var1 = this.forgetPassWordActivity;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("forgetPassWordActivity");
         return null;
      }
   }

   public int getLayoutId() {
      return R.layout.fragment_check_phone;
   }

   public void initData() {
      FragmentActivity var1 = this.getActivity();
      Intrinsics.checkNotNull(var1, "null cannot be cast to non-null type com.tpln.desktop_login.activity.ForgetPassWordActivity");
      this.setForgetPassWordActivity((ForgetPassWordActivity)var1);
      TextView var3 = ((FragmentCheckPhoneBinding)this.getBinding()).tvCheckPhoneNumTips;
      StringCompanionObject var2 = StringCompanionObject.INSTANCE;
      String var4 = this.getString(R.string.tpLogin_login_by_security_phone_num);
      Intrinsics.checkNotNullExpressionValue(var4, "getString(R.string.tpLog…in_by_security_phone_num)");
      var4 = String.format(var4, Arrays.copyOf(new Object[]{this.getForgetPassWordActivity().getPhoneNumber()}, 1));
      Intrinsics.checkNotNullExpressionValue(var4, "format(format, *args)");
      var3.setText((CharSequence)var4);
   }

   public void initObserve() {
      LiveData var1 = this.getViewModel().getPhoneCode();
      LifecycleOwner var2 = (LifecycleOwner)this;
      var1.observe(var2, new CheckPhoneFragment$$ExternalSyntheticLambda0((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final CheckPhoneFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            if (var1 instanceof Result.Success) {
               UIExtsKt.toast((Fragment)((Fragment)this.this$0), ((Result.Success)var1).getMessage(), 17);
               TextView var3 = ((FragmentCheckPhoneBinding)this.this$0.getBinding()).tvLoginForgetPswGetCode;
               Intrinsics.checkNotNullExpressionValue(var3, "binding.tvLoginForgetPswGetCode");
               Context var2 = this.this$0.requireActivity().getApplicationContext();
               Intrinsics.checkNotNullExpressionValue(var2, "requireActivity().applicationContext");
               (new CountDownTimerUtils(var3, 180000L, 1000L, var2)).start();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast((Fragment)((Fragment)this.this$0), ((Result.Error)var1).getMessage(), 17);
            }

         }
      })));
      this.getViewModel().checkMsgCode().observe(var2, new CheckPhoneFragment$$ExternalSyntheticLambda1((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final CheckPhoneFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            if (var1 instanceof Result.Success) {
               UIExtsKt.toast$default((Fragment)((Fragment)this.this$0), ((Result.Success)var1).getMessage(), 0, 2, (Object)null);
               this.this$0.getForgetPassWordActivity().setNewPassWord();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast((Fragment)((Fragment)this.this$0), ((Result.Error)var1).getMessage(), 17);
            }

         }
      })));
   }

   public void initView() {
      FragmentCheckPhoneBinding var1 = (FragmentCheckPhoneBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var1.tvLoginCheckPhoneNext, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final CheckPhoneFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Editable var8 = ((FragmentCheckPhoneBinding)this.this$0.getBinding()).etLoginForgetPswCheckPhone.getText();
            Object var4 = null;
            CharSequence var9;
            if (var8 != null) {
               var9 = StringsKt.trim((CharSequence)var8);
            } else {
               var9 = null;
            }

            int var2 = ((CharSequence)String.valueOf(var9)).length();
            boolean var3 = true;
            boolean var10;
            if (var2 == 0) {
               var10 = true;
            } else {
               var10 = false;
            }

            CheckPhoneFragment var11;
            if (var10) {
               var11 = this.this$0;
               UIExtsKt.toast((Fragment)((Fragment)var11), var11.getString(R.string.tpLogin_reg_verification_phone), 17);
            } else {
               var8 = ((FragmentCheckPhoneBinding)this.this$0.getBinding()).etLoginForgetPswCode.getText();
               if (var8 != null) {
                  var9 = StringsKt.trim((CharSequence)var8);
               } else {
                  var9 = null;
               }

               if (((CharSequence)String.valueOf(var9)).length() == 0) {
                  var10 = var3;
               } else {
                  var10 = false;
               }

               if (var10) {
                  var11 = this.this$0;
                  UIExtsKt.toast((Fragment)((Fragment)var11), var11.getString(R.string.tpLogin_reg_btn_code), 17);
               } else {
                  ForgetPasswordViewModel var5 = this.this$0.getViewModel();
                  var8 = ((FragmentCheckPhoneBinding)this.this$0.getBinding()).etLoginForgetPswCheckPhone.getText();
                  if (var8 != null) {
                     var9 = StringsKt.trim((CharSequence)var8);
                  } else {
                     var9 = null;
                  }

                  String var6 = String.valueOf(var9);
                  Editable var7 = ((FragmentCheckPhoneBinding)this.this$0.getBinding()).etLoginForgetPswCode.getText();
                  var9 = (CharSequence)var4;
                  if (var7 != null) {
                     var9 = StringsKt.trim((CharSequence)var7);
                  }

                  var5.checkMsgCode(var6, String.valueOf(var9));
               }
            }
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivDesktopClose, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final CheckPhoneFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.requireActivity().finish();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvLoginForgetPswGetCode, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final CheckPhoneFragment this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Editable var4 = ((FragmentCheckPhoneBinding)this.this$0.getBinding()).etLoginForgetPswCheckPhone.getText();
            Object var2 = null;
            CharSequence var5;
            if (var4 != null) {
               var5 = StringsKt.trim((CharSequence)var4);
            } else {
               var5 = null;
            }

            CheckPhoneFragment var6;
            if (!MyUtilsKt.isPhoneNum(String.valueOf(var5))) {
               var6 = this.this$0;
               UIExtsKt.toast((Fragment)((Fragment)var6), var6.getString(R.string.tpLogin_reg_verification_btn_phone), 17);
            } else {
               Editable var3 = ((FragmentCheckPhoneBinding)this.this$0.getBinding()).etLoginForgetPswCheckPhone.getText();
               var5 = (CharSequence)var2;
               if (var3 != null) {
                  var5 = StringsKt.trim((CharSequence)var3);
               }

               if (TextUtils.equals((CharSequence)MD5Utils.MD5(String.valueOf(var5)), (CharSequence)this.this$0.getForgetPassWordActivity().getPhoneMd5())) {
                  this.this$0.getMBlockPuzzleDialog().show();
                  this.this$0.getMBlockPuzzleDialog().setOnResultsListener((BlockPuzzleDialog.OnResultsListener)(new BlockPuzzleDialog.OnResultsListener(this.this$0) {
                     final CheckPhoneFragment this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void onResultsClick(String var1) {
                        Intrinsics.checkNotNullParameter(var1, "result");
                        this.this$0.getMBlockPuzzleDialog().refresh();
                        this.this$0.getMBlockPuzzleDialog().dismiss();
                        ForgetPasswordViewModel var3 = this.this$0.getViewModel();
                        Editable var2 = ((FragmentCheckPhoneBinding)this.this$0.getBinding()).etLoginForgetPswCheckPhone.getText();
                        CharSequence var4;
                        if (var2 != null) {
                           var4 = StringsKt.trim((CharSequence)var2);
                        } else {
                           var4 = null;
                        }

                        var3.getPhoneCode(String.valueOf(var4), var1);
                     }
                  }));
               } else {
                  var6 = this.this$0;
                  UIExtsKt.toast((Fragment)((Fragment)var6), var6.getString(R.string.tpLogin_forget_psw_error_num), 17);
               }

            }
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivLoginCodeClear, (Function1)((Function1)(new Function1<ImageView, Unit>(var1) {
         final FragmentCheckPhoneBinding $this_run;

         {
            this.$this_run = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.$this_run.etLoginForgetPswCode.setText((CharSequence)"");
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivLoginPhoneClear, (Function1)((Function1)(new Function1<ImageView, Unit>(var1) {
         final FragmentCheckPhoneBinding $this_run;

         {
            this.$this_run = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.$this_run.etLoginForgetPswCheckPhone.setText((CharSequence)"");
         }
      })), 0, 0, false, 14, (Object)null);
      var1.tvLoginForgetPswGetCode.setClickable(false);
      var1.tvLoginCheckPhoneNext.setClickable(false);
      var1.etLoginForgetPswCheckPhone.addTextChangedListener((TextWatcher)(new TextWatcher(var1, this) {
         final FragmentCheckPhoneBinding $this_run;
         final CheckPhoneFragment this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "s");
            if (var1.length() == 11) {
               var1 = this.$this_run.etLoginForgetPswCheckPhone.getText();
               Object var2 = null;
               CharSequence var4;
               if (var1 != null) {
                  var4 = StringsKt.trim((CharSequence)var1);
               } else {
                  var4 = null;
               }

               if (MyUtilsKt.isPhoneNum(String.valueOf(var4))) {
                  this.this$0.getCodeEnable(true);
                  Editable var3 = this.$this_run.etLoginForgetPswCode.getText();
                  var4 = (CharSequence)var2;
                  if (var3 != null) {
                     var4 = StringsKt.trim((CharSequence)var3);
                  }

                  if (String.valueOf(var4).length() != 6) {
                     this.this$0.nextStepEnable(false);
                  } else {
                     this.this$0.nextStepEnable(true);
                  }

                  return;
               }
            }

            this.this$0.getCodeEnable(false);
            this.this$0.nextStepEnable(false);
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }
      }));
      var1.etLoginForgetPswCode.addTextChangedListener((TextWatcher)(new TextWatcher(var1, this) {
         final FragmentCheckPhoneBinding $this_run;
         final CheckPhoneFragment this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "s");
            if (var1.length() == 6) {
               var1 = this.$this_run.etLoginForgetPswCheckPhone.getText();
               CharSequence var2;
               if (var1 != null) {
                  var2 = StringsKt.trim((CharSequence)var1);
               } else {
                  var2 = null;
               }

               if (String.valueOf(var2).length() == 11) {
                  this.this$0.nextStepEnable(true);
                  return;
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
         ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginCheckPhoneNext.setClickable(true);
         ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginCheckPhoneNext.setBackgroundResource(R.drawable.selector_common_btn_bg_desktop);
         var2 = ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginCheckPhoneNext;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginCheckPhoneNext");
         ThemeExpandKt.setViewThemeSelectorDrawable$default((View)var2, CollectionsKt.listOf(new Triple[]{new Triple(16842919, "theme_common_color_hint", 40.0F), new Triple(-16842910, "theme_common_color_btn", 40.0F), new Triple(-16842919, "theme_common_color_hint", 40.0F), new Triple(16842910, "theme_common_color_hint", 40.0F)}), false, 2, (Object)null);
         var2 = ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginCheckPhoneNext;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginCheckPhoneNext");
         ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_btn");
      } else {
         ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginCheckPhoneNext.setClickable(false);
         ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginCheckPhoneNext.setBackgroundResource(R.drawable.shape_bg_btn_disable);
         var2 = ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginCheckPhoneNext;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginCheckPhoneNext");
         ThemeExpandKt.setViewThemeDrawableColor$default((View)var2, "theme_common_color_hint", (String)null, 0.0F, 6, (Object)null);
         var2 = ((FragmentCheckPhoneBinding)this.getBinding()).tvLoginCheckPhoneNext;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginCheckPhoneNext");
         ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_dialog_disable");
      }

   }

   public final void setForgetPassWordActivity(ForgetPassWordActivity var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.forgetPassWordActivity = var1;
   }
}
