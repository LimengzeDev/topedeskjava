package com.tpln.desktop_login.activity;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.HeaderController;
import com.tpln.core.utils.MD5Utils;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.bean.SecurityPatternQuestion;
import com.tpln.desktop_login.bean.SecurityQuestionListBean;
import com.tpln.desktop_login.databinding.ActivitySecuritySetBinding;
import com.tpln.desktop_login.databinding.SecurityPopLetterPwdQuestionBinding;
import com.tpln.desktop_login.viewmodel.SecuritySetViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.widget.EditTextWithSouGouInput;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
   d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0016J\b\u0010\u001c\u001a\u00020\u0016H\u0016J\u0010\u0010\u001d\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\fH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0007`\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"},
   d2 = {"Lcom/tpln/desktop_login/activity/SecuritySetActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/desktop_login/databinding/ActivitySecuritySetBinding;", "Lcom/tpln/core/utils/HeaderController;", "()V", "listPq", "", "Lcom/tpln/desktop_login/bean/SecurityPatternQuestion;", "mPopupWindow", "Landroid/widget/PopupWindow;", "mapSelect", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "selectPatternQuestion", "viewModel", "Lcom/tpln/desktop_login/viewmodel/SecuritySetViewModel;", "getViewModel", "()Lcom/tpln/desktop_login/viewmodel/SecuritySetViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "applyTheme", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initData", "initObserve", "initView", "showQuestionSelector", "width", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SecuritySetActivity extends DeskTopUiStateActivity<ActivitySecuritySetBinding> implements HeaderController {
   private List<SecurityPatternQuestion> listPq = (List)(new ArrayList());
   private PopupWindow mPopupWindow;
   private final HashMap<Integer, SecurityPatternQuestion> mapSelect = new HashMap();
   private SecurityPatternQuestion selectPatternQuestion;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$en_qVFcFnXILpAywm4nTsr_Cb4A/* $FF was: $r8$lambda$en-qVFcFnXILpAywm4nTsr-Cb4A*/(SecuritySetActivity var0) {
      showQuestionSelector$lambda$3(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$u_0CSQzLuHn6M1Qz5yGPw_nu0t4/* $FF was: $r8$lambda$u-0CSQzLuHn6M1Qz5yGPw_nu0t4*/(Function1 var0, Object var1) {
      initObserve$lambda$2(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$zcB9ngCHOFiUMfSlG1zoUizeAC4(Function1 var0, Object var1) {
      initObserve$lambda$1(var0, var1);
   }

   public SecuritySetActivity() {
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
      this.viewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(SecuritySetViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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
      ConstraintLayout var1 = ((ActivitySecuritySetBinding)this.getBinding()).clRoot;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.clRoot");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_personal_daily_plan_bg", false, false, 6, (Object)null);
      ImageView var3 = ((ActivitySecuritySetBinding)this.getBinding()).ivBack;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ivBack");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_back_yellow", false, false, 6, (Object)null);
      TextView var4 = ((ActivitySecuritySetBinding)this.getBinding()).tvTitle;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.tvTitle");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_btn_update");
      var4 = ((ActivitySecuritySetBinding)this.getBinding()).updateEncryptedDescOp;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.updateEncryptedDescOp");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_black");
      var4 = ((ActivitySecuritySetBinding)this.getBinding()).updateEncryptedDescAn;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.updateEncryptedDescAn");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_black");
      var4 = ((ActivitySecuritySetBinding)this.getBinding()).tpLoginUpdateEncryptedEditOp;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.tpLoginUpdateEncryptedEditOp");
      ThemeExpandKt.setViewThemeHitColor$default((View)var4, "theme_common_color_btn_update_bg", false, false, 6, (Object)null);
      EditTextWithSouGouInput var5 = ((ActivitySecuritySetBinding)this.getBinding()).tpLoginUpdateEncryptedEditAn;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tpLoginUpdateEncryptedEditAn");
      ThemeExpandKt.setViewThemeHitColor$default((View)var5, "theme_common_color_btn_update_bg", false, false, 6, (Object)null);
      var4 = ((ActivitySecuritySetBinding)this.getBinding()).tpLoginUpdateEncryptedEditOp;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.tpLoginUpdateEncryptedEditOp");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_des");
      var5 = ((ActivitySecuritySetBinding)this.getBinding()).tpLoginUpdateEncryptedEditAn;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tpLoginUpdateEncryptedEditAn");
      ThemeExpandKt.setViewThemeColor((View)var5, "theme_common_color_des");
      var4 = ((ActivitySecuritySetBinding)this.getBinding()).updateEncryptedDesc;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.updateEncryptedDesc");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_des");
      FrameLayout var6 = ((ActivitySecuritySetBinding)this.getBinding()).flBg;
      Intrinsics.checkNotNullExpressionValue(var6, "binding.flBg");
      ThemeExpandKt.setViewThemeIcon$default((View)var6, "theme_personal_bg_person_card_down", false, false, 6, (Object)null);
      var4 = ((ActivitySecuritySetBinding)this.getBinding()).tpLoginUpdateEncryptedEditOp;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.tpLoginUpdateEncryptedEditOp");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var4, "theme_common_color_solid", "theme_common_color_stroke", 0.0F, 4, (Object)null);
      var5 = ((ActivitySecuritySetBinding)this.getBinding()).tpLoginUpdateEncryptedEditAn;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tpLoginUpdateEncryptedEditAn");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var5, "theme_common_color_solid", "theme_common_color_stroke", 0.0F, 4, (Object)null);
      var5 = ((ActivitySecuritySetBinding)this.getBinding()).tpLoginUpdateEncryptedEditAn;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.tpLoginUpdateEncryptedEditAn");
      ThemeExpandKt.setViewThemeHitColor$default((View)var5, "theme_common_color_btn_update_bg", false, false, 6, (Object)null);
      var4 = ((ActivitySecuritySetBinding)this.getBinding()).updateBtn;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.updateBtn");
      View var7 = (View)var4;
      Float var2 = 40.0F;
      ThemeExpandKt.setViewThemeSelectorDrawable$default(var7, CollectionsKt.listOf(new Triple[]{new Triple(16842910, "theme_common_color_btn", var2), new Triple(16842919, "theme_common_color_hint", var2), new Triple(-16842910, "theme_common_color_hint", var2), new Triple(-16842919, "theme_common_color_hint", var2)}), false, 2, (Object)null);
      var3 = ((ActivitySecuritySetBinding)this.getBinding()).ivSelector;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.ivSelector");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_login_icon_bottom", false, false, 6, (Object)null);
   }

   private final SecuritySetViewModel getViewModel() {
      return (SecuritySetViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$1(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$2(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private final void showQuestionSelector(int var1) {
      if (!this.isFinishing()) {
         int var2 = this.getResources().getDimensionPixelOffset(R.dimen.dp_210);
         ViewDataBinding var3 = DataBindingUtil.inflate(this.getLayoutInflater(), R.layout.security_pop_letter_pwd_question, (ViewGroup)null, false);
         Intrinsics.checkNotNullExpressionValue(var3, "inflate(\n               …null, false\n            )");
         SecurityPopLetterPwdQuestionBinding var6 = (SecurityPopLetterPwdQuestionBinding)var3;
         PopupWindow var4 = new PopupWindow(var6.getRoot(), var1, var2, true);
         this.mPopupWindow = var4;
         var4.setBackgroundDrawable((Drawable)(new ColorDrawable()));
         var4 = this.mPopupWindow;
         if (var4 != null) {
            var4.showAsDropDown((View)((ActivitySecuritySetBinding)this.getBinding()).tpLoginUpdateEncryptedEditOp, -20, 0);
         }

         ImageView var8 = ((ActivitySecuritySetBinding)this.getBinding()).ivSelector;
         var8.setRotation(var8.getRotation() + (float)180);
         ((ActivitySecuritySetBinding)this.getBinding()).ivSelector.setImageResource(R.mipmap.user_icon_edit_bottom);
         var8 = ((ActivitySecuritySetBinding)this.getBinding()).ivSelector;
         Intrinsics.checkNotNullExpressionValue(var8, "binding.ivSelector");
         ThemeExpandKt.setViewThemeIcon$default((View)var8, "theme_login_icon_bottom", false, false, 6, (Object)null);
         RecyclerView var9 = var6.recyclerView;
         Intrinsics.checkNotNullExpressionValue(var9, "popLetterPwdQuestionBinding.recyclerView");
         ThemeExpandKt.setViewThemeHitColor$default((View)var9, "theme_common_color_solid", false, false, 6, (Object)null);
         Context var10 = (Context)this;
         SecurityPopLetterboxQAdapter var5 = new SecurityPopLetterboxQAdapter(var10, this.listPq, (Map)this.mapSelect, (SecurityPopLetterboxQAdapter.OnItemClickListener)(new SecurityPopLetterboxQAdapter.OnItemClickListener(this) {
            final SecuritySetActivity this$0;

            {
               this.this$0 = var1;
            }

            public void onItemClickListener(int var1, SecurityPatternQuestion var2) {
               if (var2 != null) {
                  SecuritySetActivity var3 = this.this$0;
                  var3.mapSelect.clear();
                  ((Map)var3.mapSelect).put(var1, var2);
                  var3.selectPatternQuestion = var2;
                  ((ActivitySecuritySetBinding)var3.getBinding()).tpLoginUpdateEncryptedEditOp.setText((CharSequence)var2.getQuestion());
                  if (!TextUtils.isEmpty((CharSequence)String.valueOf(((ActivitySecuritySetBinding)var3.getBinding()).tpLoginUpdateEncryptedEditAn.getText()))) {
                     ((ActivitySecuritySetBinding)var3.getBinding()).updateBtn.setEnabled(true);
                  }
               }

               PopupWindow var4 = this.this$0.mPopupWindow;
               if (var4 != null) {
                  var4.dismiss();
               }

            }
         }));
         var6.recyclerView.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager(var10)));
         var6.recyclerView.setAdapter((RecyclerView.Adapter)var5);
         PopupWindow var7 = this.mPopupWindow;
         if (var7 != null) {
            var7.setOnDismissListener(new SecuritySetActivity$$ExternalSyntheticLambda0(this));
         }

      }
   }

   private static final void showQuestionSelector$lambda$3(SecuritySetActivity var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      ImageView var1 = ((ActivitySecuritySetBinding)var0.getBinding()).ivSelector;
      var1.setRotation(var1.getRotation() + (float)180);
   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public ViewDataBinding getHeaderLayoutBinding(FrameLayout var1) {
      return HeaderController.DefaultImpls.getHeaderLayoutBinding(this, var1);
   }

   public View getHeaderView(ViewGroup var1) {
      return HeaderController.DefaultImpls.getHeaderView(this, var1);
   }

   public int getLayoutId() {
      return R.layout.activity_security_set;
   }

   public void initData() {
      this.getViewModel().getQuestionList();
   }

   public void initObserve() {
      LiveData var2 = this.getViewModel().getQuestionListResponse();
      LifecycleOwner var1 = (LifecycleOwner)this;
      var2.observe(var1, new SecuritySetActivity$$ExternalSyntheticLambda2((Function1)(new Function1<SecurityQuestionListBean, Unit>(this) {
         final SecuritySetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(SecurityQuestionListBean var1) {
            List var3 = var1.getRecords();
            Integer var4 = 0;
            boolean var2;
            if (var3 != null && var3.size() == 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var2) {
               SecuritySetActivity var5 = this.this$0;
               var3 = var1.getRecords();
               List var6 = var3;
               if (var3 == null) {
                  var6 = CollectionsKt.emptyList();
               }

               var5.listPq = var6;
               ((ActivitySecuritySetBinding)this.this$0.getBinding()).tpLoginUpdateEncryptedEditAn.requestFocus();
               this.this$0.mapSelect.clear();
               ((Map)this.this$0.mapSelect).put(var4, this.this$0.listPq.get(0));
               SecuritySetActivity var7 = this.this$0;
               var7.selectPatternQuestion = (SecurityPatternQuestion)var7.mapSelect.get(var4);
               ((ActivitySecuritySetBinding)this.this$0.getBinding()).tpLoginUpdateEncryptedEditOp.setText((CharSequence)((SecurityPatternQuestion)this.this$0.listPq.get(0)).getQuestion());
            }

         }
      })));
      this.getViewModel().getLoginUpdateAnswerResponse().observe(var1, new SecuritySetActivity$$ExternalSyntheticLambda1((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final SecuritySetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            if (var1 instanceof Result.Success) {
               this.this$0.finish();
               SecuritySetActivity var2 = this.this$0;
               UIExtsKt.toast$default((Activity)((Activity)var2), var2.getString(R.string.security_set_success), 0, 2, (Object)null);
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
   }

   public void initView() {
      super.initView();
      ActivitySecuritySetBinding var1 = (ActivitySecuritySetBinding)this.getBinding();
      ViewKt.clickDelay$default((View)var1.ivBack, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final SecuritySetActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.updateBtn, (Function1)((Function1)(new Function1<TextView, Unit>(var1, this) {
         final ActivitySecuritySetBinding $this_run;
         final SecuritySetActivity this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Editable var8 = this.$this_run.tpLoginUpdateEncryptedEditAn.getText();
            Object var5 = null;
            CharSequence var9;
            if (var8 != null) {
               var9 = StringsKt.trim((CharSequence)var8);
            } else {
               var9 = null;
            }

            boolean var2;
            if (((CharSequence)String.valueOf(var9)).length() > 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2) {
               SecurityPatternQuestion var10 = this.this$0.selectPatternQuestion;
               if (var10 != null) {
                  long var3 = var10.getQuestionId();
                  SecuritySetActivity var6 = this.this$0;
                  ActivitySecuritySetBinding var11 = this.$this_run;
                  SecuritySetViewModel var14 = var6.getViewModel();
                  Editable var7 = var11.tpLoginUpdateEncryptedEditAn.getText();
                  var9 = (CharSequence)var5;
                  if (var7 != null) {
                     Intrinsics.checkNotNullExpressionValue(var7, "text");
                     var9 = StringsKt.trim((CharSequence)var7);
                  }

                  String var12 = MD5Utils.MD5(String.valueOf(var9));
                  Intrinsics.checkNotNullExpressionValue(var12, "MD5(\n                   …                        )");
                  var14.postLoginUpdateAnswer(var3, var12);
               }
            } else {
               SecuritySetActivity var13 = this.this$0;
               UIExtsKt.toast$default((Activity)((Activity)var13), var13.getString(R.string.tpLogin_input_security), 0, 2, (Object)null);
            }

         }
      })), 0, 0, false, 14, (Object)null);
      var1.tpLoginUpdateEncryptedEditAn.setOnTextChangedListener((EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListener(this, var1) {
         final ActivitySecuritySetBinding $this_run;
         final SecuritySetActivity this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "editable");
            StringBuilder var2 = new StringBuilder();
            var2.append(StringsKt.trim((CharSequence)String.valueOf(((ActivitySecuritySetBinding)this.this$0.getBinding()).tpLoginUpdateEncryptedEditAn.getText())).toString());
            var2.append(StringsKt.trim((CharSequence)String.valueOf(this.$this_run.tpLoginUpdateEncryptedEditAn.getText())).toString());
            if (!TextUtils.isEmpty((CharSequence)var2.toString())) {
               ((ActivitySecuritySetBinding)this.this$0.getBinding()).updateBtn.setEnabled(true);
            }

         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }
      }));
      ViewKt.clickDelay$default((View)var1.ivSelector, (Function1)((Function1)(new Function1<ImageView, Unit>(this, var1) {
         final ActivitySecuritySetBinding $this_run;
         final SecuritySetActivity this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.showQuestionSelector(this.$this_run.tpLoginUpdateEncryptedEditOp.getWidth() + 40);
         }
      })), 0, 0, false, 14, (Object)null);
      this.applyTheme();
   }
}
