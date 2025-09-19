package com.tpln.clauncher.activity;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.clauncher.bean.SystemPortrait;
import com.tpln.clauncher.databinding.ActivityChangePortraitBinding;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.LDBus;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.view.theme.ThemeExpandKt;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u0000;\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0019H\u0016J\b\u0010\u001f\u001a\u00020\u0019H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0015\u0010\u0016¨\u0006 "},
   d2 = {"Lcom/tpln/clauncher/activity/ChangePortraitActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityChangePortraitBinding;", "()V", "adapter", "com/tpln/clauncher/activity/ChangePortraitActivity$adapter$2$1", "getAdapter", "()Lcom/tpln/clauncher/activity/ChangePortraitActivity$adapter$2$1;", "adapter$delegate", "Lkotlin/Lazy;", "portraitUrl", "", "getPortraitUrl", "()Ljava/lang/String;", "setPortraitUrl", "(Ljava/lang/String;)V", "revealPortraitUrl", "getRevealPortraitUrl", "setRevealPortraitUrl", "viewModel", "Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "viewModel$delegate", "applyTheme", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "initObserve", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ChangePortraitActivity extends DeskTopUiStateActivity<ActivityChangePortraitBinding> {
   private final Lazy adapter$delegate;
   private String portraitUrl;
   private String revealPortraitUrl;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$X5ZlE0vXdebUVRyoGCp8rf1EXqU(ChangePortraitActivity var0, Object var1) {
      initObserve$lambda$2(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$nKITci1COiCHZAHSaxGT3kB2Zp8(Function1 var0, Object var1) {
      initObserve$lambda$0(var0, var1);
   }

   public ChangePortraitActivity() {
      // $FF: Couldn't be decompiled
   }

   private final void applyTheme() {
      ConstraintLayout var1 = ((ActivityChangePortraitBinding)this.getBinding()).clRoot;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.clRoot");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_personal_daily_plan_bg", false, false, 6, (Object)null);
      ImageView var2 = ((ActivityChangePortraitBinding)this.getBinding()).ivBack;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.ivBack");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_back_yellow", false, false, 6, (Object)null);
      TextView var3 = ((ActivityChangePortraitBinding)this.getBinding()).tvTitle;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvTitle");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_btn_update");
      var3 = ((ActivityChangePortraitBinding)this.getBinding()).tvHeader;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.tvHeader");
      ThemeExpandKt.setViewThemeColor((View)var3, "theme_common_color_des");
      Button var4 = ((ActivityChangePortraitBinding)this.getBinding()).btnSure;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.btnSure");
      ThemeExpandKt.setViewThemeColor((View)var4, "theme_common_color_btn_update");
      var4 = ((ActivityChangePortraitBinding)this.getBinding()).btnSure;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.btnSure");
      ThemeExpandKt.setViewThemeIcon$default((View)var4, "theme_header_dialog_ic_sure", false, false, 6, (Object)null);
      FrameLayout var5 = ((ActivityChangePortraitBinding)this.getBinding()).btmLayout;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.btmLayout");
      ThemeExpandKt.setViewThemeIcon$default((View)var5, "theme_person_image_bg", false, false, 6, (Object)null);
   }

   private final <undefinedtype> getAdapter() {
      return (<undefinedtype>)this.adapter$delegate.getValue();
   }

   private final PersonCenterViewModel getViewModel() {
      return (PersonCenterViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$0(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$2(ChangePortraitActivity var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      String var2 = var0.revealPortraitUrl;
      if (var2 != null) {
         LDBus.INSTANCE.sendSpecial("update_portrait", var2);
         TPSKV.INSTANCE.setPortraitUrl(var2);
         UIExtsKt.toast$default((Activity)var0, var0.getString(2131821401), 0, 2, (Object)null);
         var0.finish();
      }

   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return 2131492901;
   }

   public final String getPortraitUrl() {
      return this.portraitUrl;
   }

   public final String getRevealPortraitUrl() {
      return this.revealPortraitUrl;
   }

   public void initData() {
      ViewKt.clickDelay$default((View)((ActivityChangePortraitBinding)this.getBinding()).ivBack, (Function1)(new Function1<ImageView, Unit>(this) {
         final ChangePortraitActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)((ActivityChangePortraitBinding)this.getBinding()).btnSure, (Function1)(new Function1<Button, Unit>(this) {
         final ChangePortraitActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Button var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            String var2 = this.this$0.getPortraitUrl();
            if (var2 != null) {
               this.this$0.getViewModel().updatePortraitUrl(var2);
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ((ActivityChangePortraitBinding)this.getBinding()).setViewModel(this.getViewModel());
      ((ActivityChangePortraitBinding)this.getBinding()).recylerview.setLayoutManager((RecyclerView.LayoutManager)(new GridLayoutManager((Context)this, 4)));
      ((ActivityChangePortraitBinding)this.getBinding()).recylerview.setAdapter((RecyclerView.Adapter)this.getAdapter());
      ImageView var1 = ((ActivityChangePortraitBinding)this.getBinding()).imgHeader;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.imgHeader");
      ImageViewKt.showCircleImage(var1, TPSKV.INSTANCE.getPortraitUrl());
      this.getViewModel().getSystemPortraitList();
      this.applyTheme();
   }

   public void initObserve() {
      BaseViewModel var1 = (BaseViewModel)this.getViewModel();
      if (var1.getMData().get("system_portrait_list") != null) {
         var1.getMData().remove("system_portrait_list");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("system_portrait_list", var2);
      LifecycleOwner var4 = (LifecycleOwner)this;
      var2.observe(var4, new ChangePortraitActivity$$ExternalSyntheticLambda1((Function1)(new Function1<List<? extends SystemPortrait>, Unit>(this) {
         final ChangePortraitActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(List<SystemPortrait> var1) {
            this.this$0.getAdapter().setData(var1);
         }
      })));
      BaseViewModel var3 = (BaseViewModel)this.getViewModel();
      if (var3.getMData().get("update_portrait") != null) {
         var3.getMData().remove("update_portrait");
      }

      var2 = new MutableLiveData();
      ((Map)var3.getMData()).put("update_portrait", var2);
      var2.observe(var4, new ChangePortraitActivity$$ExternalSyntheticLambda0(this));
   }

   public final void setPortraitUrl(String var1) {
      this.portraitUrl = var1;
   }

   public final void setRevealPortraitUrl(String var1) {
      this.revealPortraitUrl = var1;
   }
}
