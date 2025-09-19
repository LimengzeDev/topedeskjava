package com.tpln.desktop_login.activity;

import android.app.Activity;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.share.AppInfo;
import com.tpln.core.share.TplnShareUtils;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.MD5Utils;
import com.tpln.core.utils.StringUtilsKt;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.databinding.ActivityChangePwdBinding;
import com.tpln.desktop_login.viewmodel.PrimaryPwdSetViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.widget.EditTextWithSouGouInput;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\rH\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\b\u0010\u0016\u001a\u00020\rH\u0016J\u0006\u0010\u0017\u001a\u00020\rJ\u0006\u0010\u0018\u001a\u00020\rR\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"},
   d2 = {"Lcom/tpln/desktop_login/activity/ChangePwdActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/desktop_login/databinding/ActivityChangePwdBinding;", "()V", "viewModel", "Lcom/tpln/desktop_login/viewmodel/PrimaryPwdSetViewModel;", "getViewModel", "()Lcom/tpln/desktop_login/viewmodel/PrimaryPwdSetViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "changeEditTextState", "", "iv", "Landroid/widget/ImageView;", "et", "Lcom/tpln/view/widget/EditTextWithSouGouInput;", "getLayoutId", "", "initData", "initObserve", "initView", "nextStepEnable", "setNewPwdSuccess", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ChangePwdActivity extends DeskTopUiStateActivity<ActivityChangePwdBinding> {
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$0EnXXX0lK4p63_DrMVwtBNGCRCY(ActivityChangePwdBinding var0, View var1) {
      initView$lambda$3$lambda$2(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$EJXbpGT37It7DXCmIr1KupbznLA(ActivityChangePwdBinding var0, View var1) {
      initView$lambda$3$lambda$0(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$KTVory5cZEVSX_wv3yIwRq5Rn84/* $FF was: $r8$lambda$KTVory5cZEVSX-wv3yIwRq5Rn84*/(Function1 var0, Object var1) {
      initObserve$lambda$5(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$_Ipsktxg7PK4JkKd_5KrLohMXRA(ActivityChangePwdBinding var0, View var1) {
      initView$lambda$3$lambda$1(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$kWFBB_7J5yE2x01W_JwYmBlK4B0/* $FF was: $r8$lambda$kWFBB-7J5yE2x01W_JwYmBlK4B0*/(Function1 var0, Object var1) {
      initObserve$lambda$4(var0, var1);
   }

   public ChangePwdActivity() {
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

   private final void changeEditTextState(ImageView var1, EditTextWithSouGouInput var2) {
      Object var3 = var1.getTag();
      Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Boolean");
      if ((Boolean)var3) {
         var1.setTag(false);
         var1.setBackgroundResource(R.mipmap.login_psw_no_see);
         var2.setInputType(129);
      } else {
         var1.setTag(true);
         var1.setBackgroundResource(R.mipmap.login_psw_see);
         var2.setInputType(1);
      }

      var2.setSelection(String.valueOf(var2.getText()).length());
   }

   private final PrimaryPwdSetViewModel getViewModel() {
      return (PrimaryPwdSetViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$4(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$5(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initView$lambda$3$lambda$0(ActivityChangePwdBinding var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "$this_run");
      var0.etLoginForgetPswOld.setText((CharSequence)"");
      var0.etLoginForgetPswOld.requestFocus();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void initView$lambda$3$lambda$1(ActivityChangePwdBinding var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "$this_run");
      var0.etLoginForgetPswOne.setText((CharSequence)"");
      var0.etLoginForgetPswOne.requestFocus();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void initView$lambda$3$lambda$2(ActivityChangePwdBinding var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "$this_run");
      var0.etLoginForgetPswTwo.setText((CharSequence)"");
      var0.etLoginForgetPswTwo.requestFocus();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return R.layout.activity_change_pwd;
   }

   public void initData() {
   }

   public void initObserve() {
      BaseViewModel var2 = (BaseViewModel)this.getViewModel();
      if (var2.getMData().get("check_psw") != null) {
         var2.getMData().remove("check_psw");
      }

      MutableLiveData var1 = new MutableLiveData();
      ((Map)var2.getMData()).put("check_psw", var1);
      LifecycleOwner var3 = (LifecycleOwner)this;
      var1.observe(var3, new ChangePwdActivity$$ExternalSyntheticLambda4((Function1)(new Function1<Boolean, Unit>(this) {
         final ChangePwdActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Boolean var1) {
            Intrinsics.checkNotNullExpressionValue(var1, "it");
            boolean var2 = var1;
            Object var3 = null;
            ChangePwdActivity var12;
            if (var2) {
               Editable var8 = ((ActivityChangePwdBinding)this.this$0.getBinding()).etLoginForgetPswOne.getText();
               CharSequence var9;
               if (var8 != null) {
                  var9 = StringsKt.trim((CharSequence)var8);
               } else {
                  var9 = null;
               }

               CharSequence var4 = (CharSequence)String.valueOf(var9);
               var8 = ((ActivityChangePwdBinding)this.this$0.getBinding()).etLoginForgetPswTwo.getText();
               if (var8 != null) {
                  var9 = StringsKt.trim((CharSequence)var8);
               } else {
                  var9 = null;
               }

               var2 = TextUtils.equals(var4, (CharSequence)String.valueOf(var9));
               var8 = ((ActivityChangePwdBinding)this.this$0.getBinding()).etLoginForgetPswOne.getText();
               if (var8 != null) {
                  var9 = StringsKt.trim((CharSequence)var8);
               } else {
                  var9 = null;
               }

               if (!StringUtilsKt.isPWD8To16(String.valueOf(var9))) {
                  var12 = this.this$0;
                  UIExtsKt.toast((Activity)((Activity)var12), var12.getString(R.string.tpLogin_forget_password_type), 17);
               } else if (var2 ^ true) {
                  var12 = this.this$0;
                  UIExtsKt.toast((Activity)((Activity)var12), var12.getString(R.string.tpLogin_forget_password_type2), 17);
               } else {
                  var8 = ((ActivityChangePwdBinding)this.this$0.getBinding()).etLoginForgetPswOne.getText();
                  if (var8 != null) {
                     var9 = StringsKt.trim((CharSequence)var8);
                  } else {
                     var9 = null;
                  }

                  String var10 = String.valueOf(var9);
                  var8 = ((ActivityChangePwdBinding)this.this$0.getBinding()).etLoginForgetPswOld.getText();
                  if (var8 != null) {
                     var9 = StringsKt.trim((CharSequence)var8);
                  } else {
                     var9 = null;
                  }

                  if (Intrinsics.areEqual(var10, String.valueOf(var9))) {
                     var12 = this.this$0;
                     UIExtsKt.toast((Activity)((Activity)var12), var12.getString(R.string.tpLogin_oldpsw_equals_newpsw), 17);
                  } else {
                     PrimaryPwdSetViewModel var11 = this.this$0.getViewModel();
                     String var5 = TPSKV.INSTANCE.getSystemLoginName();
                     var8 = ((ActivityChangePwdBinding)this.this$0.getBinding()).etLoginForgetPswOne.getText();
                     if (var8 != null) {
                        var9 = StringsKt.trim((CharSequence)var8);
                     } else {
                        var9 = null;
                     }

                     String var13 = String.valueOf(var9).toLowerCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var13, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                     String var6 = MD5Utils.MD5(var13);
                     Intrinsics.checkNotNullExpressionValue(var6, "MD5(\n                   …                        )");
                     Editable var7 = ((ActivityChangePwdBinding)this.this$0.getBinding()).etLoginForgetPswTwo.getText();
                     var9 = (CharSequence)var3;
                     if (var7 != null) {
                        var9 = StringsKt.trim((CharSequence)var7);
                     }

                     var13 = String.valueOf(var9).toLowerCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var13, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                     var13 = MD5Utils.MD5(var13);
                     Intrinsics.checkNotNullExpressionValue(var13, "MD5(\n                   …                        )");
                     var11.updatePsw(var5, var6, var13);
                  }
               }
            } else {
               var12 = this.this$0;
               UIExtsKt.toast$default((Activity)((Activity)var12), var12.getString(R.string.psw_error), 0, 2, (Object)null);
            }

         }
      })));
      this.getViewModel().updatePsw().observe(var3, new ChangePwdActivity$$ExternalSyntheticLambda3((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final ChangePwdActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            if (var1 instanceof Result.Success) {
               this.this$0.setNewPwdSuccess();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 17);
            }

         }
      })));
   }

   public void initView() {
      super.initView();
      ActivityChangePwdBinding var1 = (ActivityChangePwdBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var1.ivBack, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final ChangePwdActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      })), 0, 0, false, 14, (Object)null);
      var1.etLoginForgetPswOld.requestFocus();
      ViewKt.clickDelay$default((View)var1.tvLoginSetPswNext, (Function1)((Function1)(new Function1<TextView, Unit>(var1, this) {
         final ActivityChangePwdBinding $this_run;
         final ChangePwdActivity this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Editable var5 = this.$this_run.etLoginForgetPswOld.getText();
            Object var2 = null;
            CharSequence var6;
            if (var5 != null) {
               var6 = StringsKt.trim((CharSequence)var5);
            } else {
               var6 = null;
            }

            ChangePwdActivity var7;
            if (TextUtils.isEmpty((CharSequence)String.valueOf(var6))) {
               var7 = this.this$0;
               UIExtsKt.toast((Activity)((Activity)var7), var7.getString(R.string.tpLogin_empty_password_old), 17);
            } else {
               var5 = this.$this_run.etLoginForgetPswOne.getText();
               if (var5 != null) {
                  var6 = StringsKt.trim((CharSequence)var5);
               } else {
                  var6 = null;
               }

               if (TextUtils.isEmpty((CharSequence)String.valueOf(var6))) {
                  var7 = this.this$0;
                  UIExtsKt.toast((Activity)((Activity)var7), var7.getString(R.string.tpLogin_empty_password), 17);
               } else {
                  var5 = this.$this_run.etLoginForgetPswTwo.getText();
                  if (var5 != null) {
                     var6 = StringsKt.trim((CharSequence)var5);
                  } else {
                     var6 = null;
                  }

                  if (TextUtils.isEmpty((CharSequence)String.valueOf(var6))) {
                     var7 = this.this$0;
                     UIExtsKt.toast((Activity)((Activity)var7), var7.getString(R.string.tpLogin_empty_confirm_password), 17);
                  } else {
                     PrimaryPwdSetViewModel var3 = this.this$0.getViewModel();
                     Editable var4 = this.$this_run.etLoginForgetPswOld.getText();
                     var6 = (CharSequence)var2;
                     if (var4 != null) {
                        var6 = StringsKt.trim((CharSequence)var4);
                     }

                     String var8 = String.valueOf(var6).toLowerCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                     var8 = MD5Utils.MD5(var8);
                     Intrinsics.checkNotNullExpressionValue(var8, "MD5(\n                   …                        )");
                     var3.checkPassword(var8);
                  }
               }
            }

         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivBack, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final ChangePwdActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivLoginSeePswOld, (Function1)((Function1)(new Function1<ImageView, Unit>(this, var1) {
         final ActivityChangePwdBinding $this_run;
         final ChangePwdActivity this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            ChangePwdActivity var3 = this.this$0;
            ImageView var2 = this.$this_run.ivLoginSeePswOld;
            Intrinsics.checkNotNullExpressionValue(var2, "ivLoginSeePswOld");
            EditTextWithSouGouInput var4 = this.$this_run.etLoginForgetPswOld;
            Intrinsics.checkNotNullExpressionValue(var4, "etLoginForgetPswOld");
            var3.changeEditTextState(var2, var4);
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivLoginSeePswOne, (Function1)((Function1)(new Function1<ImageView, Unit>(this, var1) {
         final ActivityChangePwdBinding $this_run;
         final ChangePwdActivity this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            ChangePwdActivity var3 = this.this$0;
            var1 = this.$this_run.ivLoginSeePswOne;
            Intrinsics.checkNotNullExpressionValue(var1, "ivLoginSeePswOne");
            EditTextWithSouGouInput var2 = this.$this_run.etLoginForgetPswOne;
            Intrinsics.checkNotNullExpressionValue(var2, "etLoginForgetPswOne");
            var3.changeEditTextState(var1, var2);
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivLoginSeePswTwo, (Function1)((Function1)(new Function1<ImageView, Unit>(this, var1) {
         final ActivityChangePwdBinding $this_run;
         final ChangePwdActivity this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            ChangePwdActivity var4 = this.this$0;
            ImageView var2 = this.$this_run.ivLoginSeePswTwo;
            Intrinsics.checkNotNullExpressionValue(var2, "ivLoginSeePswTwo");
            EditTextWithSouGouInput var3 = this.$this_run.etLoginForgetPswTwo;
            Intrinsics.checkNotNullExpressionValue(var3, "etLoginForgetPswTwo");
            var4.changeEditTextState(var2, var3);
         }
      })), 0, 0, false, 14, (Object)null);
      var1.ivSetPswClearOld.setOnClickListener(new ChangePwdActivity$$ExternalSyntheticLambda1(var1));
      var1.ivSetPswClearOne.setOnClickListener(new ChangePwdActivity$$ExternalSyntheticLambda2(var1));
      var1.ivSetPswClearTwo.setOnClickListener(new ChangePwdActivity$$ExternalSyntheticLambda0(var1));
      var1.etLoginForgetPswOld.setOnTextChangedListener((EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListenerImpl(this) {
         final ChangePwdActivity this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "editable");
            super.afterTextChanged(var1);
            this.this$0.nextStepEnable();
         }
      }));
      var1.etLoginForgetPswOne.setOnTextChangedListener((EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListenerImpl(this) {
         final ChangePwdActivity this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "editable");
            super.afterTextChanged(var1);
            this.this$0.nextStepEnable();
         }
      }));
      var1.etLoginForgetPswTwo.setOnTextChangedListener((EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListenerImpl(this) {
         final ChangePwdActivity this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "editable");
            super.afterTextChanged(var1);
            this.this$0.nextStepEnable();
         }
      }));
   }

   public final void nextStepEnable() {
      TextView var2 = ((ActivityChangePwdBinding)this.getBinding()).tvLoginSetPswNext;
      StringBuilder var1 = new StringBuilder();
      var1.append(StringsKt.trim((CharSequence)String.valueOf(((ActivityChangePwdBinding)this.getBinding()).etLoginForgetPswOld.getText())).toString());
      var1.append(StringsKt.trim((CharSequence)String.valueOf(((ActivityChangePwdBinding)this.getBinding()).etLoginForgetPswOne.getText())).toString());
      var1.append(StringsKt.trim((CharSequence)String.valueOf(((ActivityChangePwdBinding)this.getBinding()).etLoginForgetPswTwo.getText())).toString());
      var2.setEnabled(TextUtils.isEmpty((CharSequence)var1.toString()) ^ true);
   }

   public final void setNewPwdSuccess() {
      BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final ChangePwdActivity this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               Editable var6 = ((ActivityChangePwdBinding)this.this$0.getBinding()).etLoginForgetPswOne.getText();
               CharSequence var7;
               if (var6 != null) {
                  var7 = StringsKt.trim((CharSequence)var6);
               } else {
                  var7 = null;
               }

               String var4 = String.valueOf(var7).toLowerCase(Locale.ROOT);
               Intrinsics.checkNotNullExpressionValue(var4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
               TPSKV.INSTANCE.setPassword(var4);
               CoroutineContext var8 = (CoroutineContext)Dispatchers.getIO();
               Function2 var10 = (Function2)(new Function2<CoroutineScope, Continuation<? super Integer>, Object>(var4, (Continuation)null) {
                  final String $pwd;
                  int label;

                  {
                     this.$pwd = var1;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.$pwd, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Integer> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        return Boxing.boxInt(TplnShareUtils.updateData$default(TplnShareUtils.INSTANCE, (String)null, (AppInfo)null, (String)null, this.$pwd, (String)null, (String)null, (String)null, (String)null, false, 503, (Object)null));
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               });
               Continuation var5 = (Continuation)this;
               this.label = 1;
               if (BuildersKt.withContext(var8, var10, var5) == var3) {
                  return var3;
               }
            }

            ChangePwdActivity var9 = this.this$0;
            UIExtsKt.toast$default((Activity)((Activity)var9), var9.getString(R.string.psw_change_success), 0, 2, (Object)null);
            this.this$0.finish();
            return Unit.INSTANCE;
         }
      }), 2, (Object)null);
   }
}
