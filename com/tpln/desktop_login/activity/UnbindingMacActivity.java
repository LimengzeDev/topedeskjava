package com.tpln.desktop_login.activity;

import android.app.Activity;
import android.text.Editable;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.Group;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.bean.BindInfo;
import com.tpln.desktop_login.databinding.ActivityUnbindingMacBinding;
import com.tpln.desktop_login.viewmodel.LoginViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.widget.EditTextWithSouGouInput;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"},
   d2 = {"Lcom/tpln/desktop_login/activity/UnbindingMacActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/desktop_login/databinding/ActivityUnbindingMacBinding;", "()V", "mViewModel", "Lcom/tpln/desktop_login/viewmodel/LoginViewModel;", "getMViewModel", "()Lcom/tpln/desktop_login/viewmodel/LoginViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "initView", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class UnbindingMacActivity extends UiStateActivity<ActivityUnbindingMacBinding> {
   private final Lazy mViewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$8UvC8ID_rl2aEPo4myXFXbWC1SU/* $FF was: $r8$lambda$8UvC8ID-rl2aEPo4myXFXbWC1SU*/(Function1 var0, Object var1) {
      initObserve$lambda$0(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$YbnEt8PmH6PZ0ZzDVC0S0cOc9Ww(Function1 var0, Object var1) {
      initObserve$lambda$1(var0, var1);
   }

   public UnbindingMacActivity() {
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
      this.mViewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(LoginViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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

   private final LoginViewModel getMViewModel() {
      return (LoginViewModel)this.mViewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$0(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$1(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getMViewModel();
   }

   public int getLayoutId() {
      return R.layout.activity_unbinding_mac;
   }

   public void initData() {
      this.getMViewModel().getBindInfo();
   }

   public void initObserve() {
      LiveData var2 = this.getMViewModel().getBindInfoData();
      LifecycleOwner var1 = (LifecycleOwner)this;
      var2.observe(var1, new UnbindingMacActivity$$ExternalSyntheticLambda0((Function1)(new Function1<Result<? extends BindInfo>, Unit>(this) {
         final UnbindingMacActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<BindInfo> var1) {
            if (var1 instanceof Result.Success) {
               BindInfo var2 = (BindInfo)((Result.Success)var1).getData();
               if (var2 != null) {
                  UnbindingMacActivity var3 = this.this$0;
                  ((ActivityUnbindingMacBinding)var3.getBinding()).tvMacValue.setText((CharSequence)var2.getMac());
                  ((ActivityUnbindingMacBinding)var3.getBinding()).tvSchoolName.setText((CharSequence)var2.getBindSchoolName());
                  if (var2.isBind() == 0) {
                     Group var5 = ((ActivityUnbindingMacBinding)var3.getBinding()).groupNoBingMac;
                     Intrinsics.checkNotNullExpressionValue(var5, "binding.groupNoBingMac");
                     ViewKt.visible((View)var5);
                     ((ActivityUnbindingMacBinding)var3.getBinding()).tvUnBingMacBtn.setEnabled(true);
                     ((ActivityUnbindingMacBinding)var3.getBinding()).tvUnBingMacBtn.setText((CharSequence)var3.getString(R.string.back));
                     ((ActivityUnbindingMacBinding)var3.getBinding()).tvSchoolName.setText((CharSequence)var3.getString(R.string.no_bing_mac));
                     return;
                  }

                  Group var4 = ((ActivityUnbindingMacBinding)var3.getBinding()).groupUnBingMac;
                  Intrinsics.checkNotNullExpressionValue(var4, "binding.groupUnBingMac");
                  ViewKt.visible((View)var4);
               }
            }

         }
      })));
      this.getMViewModel().macUnbindData().observe(var1, new UnbindingMacActivity$$ExternalSyntheticLambda1((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final UnbindingMacActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            if (var1 instanceof Result.Success) {
               this.this$0.finish();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
   }

   public void initView() {
      ViewKt.clickDelay$default((View)((ActivityUnbindingMacBinding)this.getBinding()).ivBack, (Function1)((Function1)(new Function1<AppCompatImageView, Unit>(this) {
         final UnbindingMacActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(AppCompatImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((ActivityUnbindingMacBinding)this.getBinding()).tvUnBingMacBtn, (Function1)((Function1)(new Function1<AppCompatTextView, Unit>(this) {
         final UnbindingMacActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(AppCompatTextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Group var3 = ((ActivityUnbindingMacBinding)this.this$0.getBinding()).groupNoBingMac;
            Intrinsics.checkNotNullExpressionValue(var3, "binding.groupNoBingMac");
            if (ViewKt.isVisible((View)var3)) {
               this.this$0.finish();
            } else {
               String var2 = String.valueOf(((ActivityUnbindingMacBinding)this.this$0.getBinding()).etPhoneNumber.getText());
               String var4 = String.valueOf(((ActivityUnbindingMacBinding)this.this$0.getBinding()).etPassword.getText());
               this.this$0.getMViewModel().macUnbind(var2, var4);
            }
         }
      })), 0, 0, false, 14, (Object)null);
      ((ActivityUnbindingMacBinding)this.getBinding()).ivPasswordStates.setTag(false);
      ViewKt.clickDelay$default((View)((ActivityUnbindingMacBinding)this.getBinding()).ivPasswordStates, (Function1)((Function1)(new Function1<AppCompatImageView, Unit>(this) {
         final UnbindingMacActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(AppCompatImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Object var5 = ((ActivityUnbindingMacBinding)this.this$0.getBinding()).ivPasswordStates.getTag();
            Boolean var6 = true;
            boolean var4 = Intrinsics.areEqual(var5, var6);
            byte var3 = 0;
            if (var4) {
               ((ActivityUnbindingMacBinding)this.this$0.getBinding()).ivPasswordStates.setTag(false);
               ((ActivityUnbindingMacBinding)this.this$0.getBinding()).ivPasswordStates.setImageResource(R.mipmap.login_psw_invisible);
               ((ActivityUnbindingMacBinding)this.this$0.getBinding()).etPassword.setInputType(129);
            } else {
               ((ActivityUnbindingMacBinding)this.this$0.getBinding()).ivPasswordStates.setTag(var6);
               ((ActivityUnbindingMacBinding)this.this$0.getBinding()).ivPasswordStates.setImageResource(R.mipmap.login_psw_visible);
               ((ActivityUnbindingMacBinding)this.this$0.getBinding()).etPassword.setInputType(1);
            }

            EditTextWithSouGouInput var7 = ((ActivityUnbindingMacBinding)this.this$0.getBinding()).etPassword;
            Editable var8 = ((ActivityUnbindingMacBinding)this.this$0.getBinding()).etPassword.getText();
            int var2 = var3;
            if (var8 != null) {
               String var9 = var8.toString();
               var2 = var3;
               if (var9 != null) {
                  var2 = var9.length();
               }
            }

            var7.setSelection(var2);
         }
      })), 0, 0, false, 14, (Object)null);
      ((ActivityUnbindingMacBinding)this.getBinding()).etPhoneNumber.setOnTextChangedListener((EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListener(this) {
         final UnbindingMacActivity this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "s");
            boolean var2;
            if (((ActivityUnbindingMacBinding)this.this$0.getBinding()).etPhoneNumber.length() > 0 && ((ActivityUnbindingMacBinding)this.this$0.getBinding()).etPassword.length() > 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            ((ActivityUnbindingMacBinding)this.this$0.getBinding()).tvUnBingMacBtn.setEnabled(var2);
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }
      }));
      ((ActivityUnbindingMacBinding)this.getBinding()).etPassword.setOnTextChangedListener((EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListener(this) {
         final UnbindingMacActivity this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "s");
            boolean var2;
            if (((ActivityUnbindingMacBinding)this.this$0.getBinding()).etPhoneNumber.length() > 0 && ((ActivityUnbindingMacBinding)this.this$0.getBinding()).etPassword.length() > 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            ((ActivityUnbindingMacBinding)this.this$0.getBinding()).tvUnBingMacBtn.setEnabled(var2);
         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }
      }));
   }
}
