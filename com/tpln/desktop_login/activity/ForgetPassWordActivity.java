package com.tpln.desktop_login.activity;

import android.app.Activity;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.base.DeskTopStateLessActivity;
import com.tpln.desktop_login.base.DeskTopUiStateFragment;
import com.tpln.desktop_login.bean.SecurityPhoneInfo;
import com.tpln.desktop_login.databinding.ActivityForgetPassWordBinding;
import com.tpln.desktop_login.fragment.CheckEmailFragment;
import com.tpln.desktop_login.fragment.CheckPhoneFragment;
import com.tpln.desktop_login.fragment.CheckUsernameFragment;
import com.tpln.desktop_login.fragment.SetPassWordFragment;
import com.tpln.desktop_login.viewmodel.ForgetPasswordViewModel;
import com.tpln.network.entity.Result;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020\u001fH\u0002J\b\u0010!\u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\u000e\u0010\"\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u000eJ\u000e\u0010$\u001a\u00020\u001f2\u0006\u0010#\u001a\u00020\u000eJ\b\u0010%\u001a\u00020\u000bH\u0016J\u0006\u0010&\u001a\u00020\u000eJ\b\u0010'\u001a\u00020\u001fH\u0016J\b\u0010(\u001a\u00020\u001fH\u0016J\b\u0010)\u001a\u00020\u001fH\u0016J\b\u0010*\u001a\u00020\u001fH\u0016J\b\u0010+\u001a\u00020\u001fH\u0016J\u0012\u0010,\u001a\u00020\u001f2\b\u0010-\u001a\u0004\u0018\u00010.H\u0014J\u0006\u0010/\u001a\u00020\u001fJ\u0006\u00100\u001a\u00020\u001fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001b¨\u00061"},
   d2 = {"Lcom/tpln/desktop_login/activity/ForgetPassWordActivity;", "Lcom/tpln/desktop_login/base/DeskTopStateLessActivity;", "Lcom/tpln/desktop_login/databinding/ActivityForgetPassWordBinding;", "()V", "checkEmailFragment", "Lcom/tpln/desktop_login/fragment/CheckEmailFragment;", "checkPhoneFragment", "Lcom/tpln/desktop_login/fragment/CheckPhoneFragment;", "checkUsernameFragment", "Lcom/tpln/desktop_login/fragment/CheckUsernameFragment;", "currentStep", "", "Ljava/lang/Integer;", "phoneMd5", "", "getPhoneMd5", "()Ljava/lang/String;", "setPhoneMd5", "(Ljava/lang/String;)V", "phoneNumber", "getPhoneNumber", "setPhoneNumber", "setPassWordFragment", "Lcom/tpln/desktop_login/fragment/SetPassWordFragment;", "viewModel", "Lcom/tpln/desktop_login/viewmodel/ForgetPasswordViewModel;", "getViewModel", "()Lcom/tpln/desktop_login/viewmodel/ForgetPasswordViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "back", "", "checkEmailNumber", "checkPhoneNumber", "checkUserName", "userName", "checkUserNameAndCode", "getLayoutId", "getUserName", "initArgus", "initData", "initObserve", "initView", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setNewPassWord", "setNewPassWordSuccess", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ForgetPassWordActivity extends DeskTopStateLessActivity<ActivityForgetPassWordBinding> {
   private CheckEmailFragment checkEmailFragment;
   private CheckPhoneFragment checkPhoneFragment;
   private CheckUsernameFragment checkUsernameFragment;
   private Integer currentStep;
   private String phoneMd5;
   private String phoneNumber;
   private SetPassWordFragment setPassWordFragment;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$SJcfEO0Shfm6W19TYxk2FDgqwWU(Function1 var0, Object var1) {
      initObserve$lambda$10(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$ektL7vx123szCfpNnYwB9k3bV_0/* $FF was: $r8$lambda$ektL7vx123szCfpNnYwB9k3bV-0*/(Function1 var0, Object var1) {
      initObserve$lambda$9(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$hZe8JETrkpFFU8sy8esKSqe2ZAo(Function1 var0, Object var1) {
      initObserve$lambda$8(var0, var1);
   }

   public ForgetPassWordActivity() {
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
      this.viewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(ForgetPasswordViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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
      this.currentStep = 1;
      this.phoneMd5 = "";
      this.phoneNumber = "";
   }

   private final void back() {
      Integer var1 = this.currentStep;
      if (var1 != null && var1 == 1) {
         this.finish();
      } else if (var1 != null && var1 == 2) {
         this.checkUserName();
      } else if (var1 != null && var1 == 3) {
         this.checkPhoneNumber();
      } else if (var1 != null && var1 == 4) {
         this.setNewPassWord();
      } else {
         this.finish();
      }

   }

   private final void checkEmailNumber() {
      if (this.checkEmailFragment == null) {
         this.checkEmailFragment = new CheckEmailFragment();
      }

      this.currentStep = 2;
      CheckEmailFragment var2 = this.checkEmailFragment;
      if (var2 != null) {
         if (var2.isAdded()) {
            this.getSupportFragmentManager().beginTransaction().show((Fragment)var2).commitAllowingStateLoss();
         } else {
            FragmentTransaction var1 = this.getSupportFragmentManager().beginTransaction();
            Fragment var4 = (Fragment)var2;
            var1.remove(var4).commitAllowingStateLoss();
            this.getSupportFragmentManager().beginTransaction().add(R.id.fl_login_container, var4).commitAllowingStateLoss();
         }
      }

      CheckUsernameFragment var3 = this.checkUsernameFragment;
      if (var3 != null) {
         this.getSupportFragmentManager().beginTransaction().hide((Fragment)var3).commitAllowingStateLoss();
      }

   }

   private final void checkPhoneNumber() {
      if (this.checkPhoneFragment == null) {
         this.checkPhoneFragment = new CheckPhoneFragment();
      }

      this.currentStep = 2;
      CheckPhoneFragment var2 = this.checkPhoneFragment;
      if (var2 != null) {
         if (var2.isAdded()) {
            this.getSupportFragmentManager().beginTransaction().show((Fragment)var2).commitAllowingStateLoss();
         } else {
            FragmentTransaction var1 = this.getSupportFragmentManager().beginTransaction();
            Fragment var4 = (Fragment)var2;
            var1.remove(var4).commitAllowingStateLoss();
            this.getSupportFragmentManager().beginTransaction().add(R.id.fl_login_container, var4).commitAllowingStateLoss();
         }
      }

      CheckUsernameFragment var3 = this.checkUsernameFragment;
      if (var3 != null) {
         this.getSupportFragmentManager().beginTransaction().hide((Fragment)var3).commitAllowingStateLoss();
      }

   }

   private final void checkUserName() {
      this.currentStep = 1;
      CheckUsernameFragment var1 = this.checkUsernameFragment;
      if (var1 != null) {
         this.getSupportFragmentManager().beginTransaction().show((Fragment)var1).commitAllowingStateLoss();
      }

   }

   private final ForgetPasswordViewModel getViewModel() {
      return (ForgetPasswordViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$10(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$8(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$9(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   public final void checkUserName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "userName");
      this.getViewModel().checkUserName(var1);
   }

   public final void checkUserNameAndCode(String var1) {
      Intrinsics.checkNotNullParameter(var1, "userName");
      this.getViewModel().checkUserNameCode(var1);
   }

   public int getLayoutId() {
      return R.layout.activity_forget_pass_word;
   }

   public final String getPhoneMd5() {
      return this.phoneMd5;
   }

   public final String getPhoneNumber() {
      return this.phoneNumber;
   }

   public final String getUserName() {
      CheckUsernameFragment var1 = this.checkUsernameFragment;
      String var3;
      if (var1 != null) {
         String var2 = var1.getUserName();
         var3 = var2;
         if (var2 != null) {
            return var3;
         }
      }

      var3 = "";
      return var3;
   }

   public void initArgus() {
      super.initArgus();
   }

   public void initData() {
   }

   public void initObserve() {
      LiveData var2 = this.getViewModel().getCheckUserNameResponse();
      LifecycleOwner var1 = (LifecycleOwner)this;
      var2.observe(var1, new ForgetPassWordActivity$$ExternalSyntheticLambda2((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final ForgetPassWordActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            CheckUsernameFragment var2;
            if (var1 instanceof Result.Success) {
               var2 = this.this$0.checkUsernameFragment;
               if (var2 != null) {
                  var2.checkNameShowSuccess();
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
               var2 = this.this$0.checkUsernameFragment;
               if (var2 != null) {
                  var2.checkNameShowError(true);
               }
            }

         }
      })));
      this.getViewModel().getCheckUserNameAndCodeResponse().observe(var1, new ForgetPassWordActivity$$ExternalSyntheticLambda1((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final ForgetPassWordActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            CheckUsernameFragment var6;
            if (var1 instanceof Result.Success) {
               CheckUsernameFragment var3 = this.this$0.checkUsernameFragment;
               if (var3 != null) {
                  ForgetPasswordViewModel var4;
                  String var7;
                  label19: {
                     ForgetPassWordActivity var5 = this.this$0;
                     var4 = var5.getViewModel();
                     var6 = var5.checkUsernameFragment;
                     if (var6 != null) {
                        String var2 = var6.getUserName();
                        var7 = var2;
                        if (var2 != null) {
                           break label19;
                        }
                     }

                     var7 = "";
                  }

                  var4.getCheckLoginNameGetPhone(var7);
                  var3.checkNameShowError(false);
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
               var6 = this.this$0.checkUsernameFragment;
               if (var6 != null) {
                  var6.checkNameShowError(true);
               }
            }

         }
      })));
      this.getViewModel().getUserPhone().observe(var1, new ForgetPassWordActivity$$ExternalSyntheticLambda0((Function1)(new Function1<Result<? extends SecurityPhoneInfo>, Unit>(this) {
         final ForgetPassWordActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<SecurityPhoneInfo> var1) {
            boolean var3 = var1 instanceof Result.Success;
            boolean var2 = false;
            if (var3) {
               SecurityPhoneInfo var4 = (SecurityPhoneInfo)((Result.Success)var1).getData();
               if (var4 != null) {
                  ForgetPassWordActivity var6 = this.this$0;
                  if (AppManagerKt.isInternationChannel()) {
                     CharSequence var5 = (CharSequence)var4.getEmail();
                     if (var5 == null || var5.length() == 0) {
                        var2 = true;
                     }

                     if (var2) {
                        var6.setPhoneNumber(var4.getPhoneNumber());
                        var6.setPhoneMd5(var4.getPhoneMd5());
                        var6.checkPhoneNumber();
                     } else {
                        var6.setPhoneNumber(var4.getEmail());
                        var6.setPhoneMd5(var4.getEmailMd5());
                        var6.checkEmailNumber();
                     }
                  } else {
                     var6.setPhoneNumber(var4.getPhoneNumber());
                     var6.setPhoneMd5(var4.getPhoneMd5());
                     var6.checkPhoneNumber();
                  }
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
   }

   public void initView() {
      this.checkUsernameFragment = new CheckUsernameFragment();
      this.setPassWordFragment = new SetPassWordFragment();
      CheckUsernameFragment var1 = this.checkUsernameFragment;
      if (var1 != null) {
         this.getSupportFragmentManager().beginTransaction().add(R.id.fl_login_container, (Fragment)var1).commitAllowingStateLoss();
      }

      this.checkUserName();
   }

   public void onBackPressed() {
      this.back();
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.getWindow().setLayout(-1, -1);
   }

   public final void setNewPassWord() {
      this.currentStep = 3;
      SetPassWordFragment var1 = this.setPassWordFragment;
      if (var1 != null) {
         if (var1.isAdded()) {
            this.getSupportFragmentManager().beginTransaction().show((Fragment)var1).commitAllowingStateLoss();
         } else {
            FragmentTransaction var2 = this.getSupportFragmentManager().beginTransaction();
            Fragment var3 = (Fragment)var1;
            var2.remove(var3).commitAllowingStateLoss();
            this.getSupportFragmentManager().beginTransaction().add(R.id.fl_login_container, var3).commitAllowingStateLoss();
         }

         this.getSupportFragmentManager().beginTransaction().show((Fragment)var1).commitAllowingStateLoss();
      }

      CheckPhoneFragment var4 = this.checkPhoneFragment;
      DeskTopUiStateFragment var5;
      if (var4 == null) {
         var5 = (DeskTopUiStateFragment)this.checkEmailFragment;
      } else {
         var5 = (DeskTopUiStateFragment)var4;
      }

      if (var5 != null) {
         this.getSupportFragmentManager().beginTransaction().hide((Fragment)var5).commitAllowingStateLoss();
      }

   }

   public final void setNewPassWordSuccess() {
      UIExtsKt.toast((Activity)this, R.string.tpLogin_password_modify_suc);
      this.finish();
   }

   public final void setPhoneMd5(String var1) {
      this.phoneMd5 = var1;
   }

   public final void setPhoneNumber(String var1) {
      this.phoneNumber = var1;
   }
}
