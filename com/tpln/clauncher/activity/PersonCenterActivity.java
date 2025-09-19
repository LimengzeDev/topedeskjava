package com.tpln.clauncher.activity;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.clauncher.bean.PayInfoBean;
import com.tpln.clauncher.bean.ProductInfo;
import com.tpln.clauncher.bean.ProductVO;
import com.tpln.clauncher.databinding.ActivityPersonCenterBinding;
import com.tpln.clauncher.notification.LauncherNotificationService;
import com.tpln.clauncher.utils.CleanDataUtils;
import com.tpln.clauncher.viewmodel.HomePageViewModel;
import com.tpln.clauncher.viewmodel.PersonCenterViewModel;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.MyUtilsKt;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.bean.LoginBean;
import com.tpln.desktop_login.infoset.DeskLanguageSetActivity;
import com.tpln.desktop_login.utils.BlackFuncUtil;
import com.tpln.desktop_login.utils.LoginUtils;
import com.tpln.desktop_login.view.DeskTopCommonDialog;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.user.utils.FileUploadUtil;
import com.tpln.user.utils.JacocoHelper;
import com.tpln.view.dialog.LoadingDialog;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.theme.ThemeResourceManager;
import com.tpln.view.widget.okgo.GsonUtil;
import com.tpln.webview.builder.WebBuilder;
import com.tpln.webview.builder.WebType;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001-B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\u0018\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0015H\u0016J\b\u0010!\u001a\u00020\u0015H\u0016J\b\u0010\"\u001a\u00020\u0015H\u0016J\b\u0010#\u001a\u00020\u0015H\u0014J \u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0010\u0010)\u001a\u00020\u00152\u0006\u0010*\u001a\u00020&H\u0002J\b\u0010+\u001a\u00020\u0015H\u0002J\b\u0010,\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u000e\u0010\r\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0011\u0010\u0012¨\u0006."},
   d2 = {"Lcom/tpln/clauncher/activity/PersonCenterActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/clauncher/databinding/ActivityPersonCenterBinding;", "()V", "APP_CLASS_PATH", "", "APP_PACKAGE", "homeViewModel", "Lcom/tpln/clauncher/viewmodel/HomePageViewModel;", "getHomeViewModel", "()Lcom/tpln/clauncher/viewmodel/HomePageViewModel;", "homeViewModel$delegate", "Lkotlin/Lazy;", "mPayBusinessTypeKey", "mPayBusinessTypeValue", "viewModel", "Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "getViewModel", "()Lcom/tpln/clauncher/viewmodel/PersonCenterViewModel;", "viewModel$delegate", "I3PadCloseWhiteList", "", "applyTheme", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "exitDesktop", "getAssetFileContents", "context", "Landroid/content/Context;", "fileName", "getLayoutId", "", "initData", "initObserve", "initView", "onResume", "setTextDrawableStartAndEnd", "tv", "Landroid/widget/TextView;", "sId", "eId", "showTotalCache", "tvClearCache", "updateOTA", "updateSystemUpdateView", "JacocoInfo", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PersonCenterActivity extends DeskTopUiStateActivity<ActivityPersonCenterBinding> {
   private final String APP_CLASS_PATH;
   private final String APP_PACKAGE;
   private final Lazy homeViewModel$delegate;
   private final String mPayBusinessTypeKey;
   private final String mPayBusinessTypeValue;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$BvNrP3FWa5nYYv1bFgQhCYvf4Cs(Function1 var0, Object var1) {
      initObserve$lambda$3(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$Y59RLJQfJxBwTuG9fIBb8Y7qfWs(Function1 var0, Object var1) {
      initObserve$lambda$4(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$nzV2Q_uq0u77Gs5_gxxz_vb84jU(Function1 var0, Object var1) {
      initObserve$lambda$5(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$sWZ0RqxFP47ITv5wDBTiDUF30cE(PersonCenterActivity var0, Object var1) {
      initObserve$lambda$2(var0, var1);
   }

   public PersonCenterActivity() {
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
      this.viewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(PersonCenterViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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
      var2 = (Function0)(new Function0<ViewModelProvider.Factory>(var1) {
         final ComponentActivity $this_viewModels;

         public {
            this.$this_viewModels = var1;
         }

         public final ViewModelProvider.Factory invoke() {
            return this.$this_viewModels.getDefaultViewModelProviderFactory();
         }
      });
      this.homeViewModel$delegate = (Lazy)(new ViewModelLazy(Reflection.getOrCreateKotlinClass(HomePageViewModel.class), (Function0)(new Function0<ViewModelStore>(var1) {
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
      this.APP_PACKAGE = "com.tpln.protection";
      this.APP_CLASS_PATH = "com.tpln.protection.lib.ui.SettingActivity";
      this.mPayBusinessTypeKey = "businessType";
      this.mPayBusinessTypeValue = "desk";
   }

   private final void I3PadCloseWhiteList() {
      try {
         String var1 = Build.FINGERPRINT;
         if (!TextUtils.isEmpty((CharSequence)var1)) {
            Intrinsics.checkNotNullExpressionValue(var1, "name");
            String var2 = var1.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            if (StringsKt.contains$default((CharSequence)var2, (CharSequence)"IENG", false, 2, (Object)null) || StringsKt.contains$default((CharSequence)var1, (CharSequence)"alps", false, 2, (Object)null) && StringsKt.contains$default((CharSequence)var1, (CharSequence)"7.0", false, 2, (Object)null)) {
               Process var4 = Runtime.getRuntime().exec("su");
               DataOutputStream var5 = new DataOutputStream(var4.getOutputStream());
               var5.writeBytes("iptables -F\n");
               var5.writeBytes("exit\n");
               var5.flush();
            }
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }

   }

   private final void applyTheme() {
      ConstraintLayout var1 = ((ActivityPersonCenterBinding)this.getBinding()).rootCl;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.rootCl");
      ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_personal_daily_plan_bg", false, false, 6, (Object)null);
      FrameLayout var3 = ((ActivityPersonCenterBinding)this.getBinding()).topLayout;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.topLayout");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_personal_bg_person_card_top", false, false, 6, (Object)null);
      var3 = ((ActivityPersonCenterBinding)this.getBinding()).btmLayout;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.btmLayout");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_personal_bg_person_card_down", false, false, 6, (Object)null);
      ThemeResourceManager var2 = ThemeResourceManager.INSTANCE;
      Context var4 = (Context)this;
      Drawable var5 = var2.getThemeIconResourceDrawable(var4, "theme_personal_ic_sex");
      if (var5 != null) {
         ((ActivityPersonCenterBinding)this.getBinding()).tvSex.setCompoundDrawablesWithIntrinsicBounds(var5, (Drawable)null, (Drawable)null, (Drawable)null);
      }

      TextView var7 = ((ActivityPersonCenterBinding)this.getBinding()).tvSex;
      Intrinsics.checkNotNullExpressionValue(var7, "binding.tvSex");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var7, "theme_common_color_person_item_bg", (String)null, 0.0F, 6, (Object)null);
      var5 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(var4, "theme_personal_c_age");
      if (var5 != null) {
         ((ActivityPersonCenterBinding)this.getBinding()).tvAge.setCompoundDrawablesWithIntrinsicBounds(var5, (Drawable)null, (Drawable)null, (Drawable)null);
      }

      var7 = ((ActivityPersonCenterBinding)this.getBinding()).tvAge;
      Intrinsics.checkNotNullExpressionValue(var7, "binding.tvAge");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var7, "theme_common_color_person_item_bg", (String)null, 0.0F, 6, (Object)null);
      var5 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(var4, "theme_personal_ic_grade");
      if (var5 != null) {
         ((ActivityPersonCenterBinding)this.getBinding()).tvGrade.setCompoundDrawablesWithIntrinsicBounds(var5, (Drawable)null, (Drawable)null, (Drawable)null);
      }

      var7 = ((ActivityPersonCenterBinding)this.getBinding()).tvGrade;
      Intrinsics.checkNotNullExpressionValue(var7, "binding.tvGrade");
      ThemeExpandKt.setViewThemeDrawableColor$default((View)var7, "theme_common_color_person_item_bg", (String)null, 0.0F, 6, (Object)null);
      var5 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(var4, "theme_personal_info_set_address");
      if (var5 != null) {
         ((ActivityPersonCenterBinding)this.getBinding()).tvArea.setCompoundDrawablesWithIntrinsicBounds(var5, (Drawable)null, (Drawable)null, (Drawable)null);
      }

      var7 = ((ActivityPersonCenterBinding)this.getBinding()).tvAccountInfo;
      Intrinsics.checkNotNullExpressionValue(var7, "binding.tvAccountInfo");
      this.setTextDrawableStartAndEnd(var7, "theme_personal_info_set_account", "theme_personal_launcher_timer_select_icon");
      var7 = ((ActivityPersonCenterBinding)this.getBinding()).tvAccountRecharge;
      Intrinsics.checkNotNullExpressionValue(var7, "binding.tvAccountRecharge");
      this.setTextDrawableStartAndEnd(var7, "theme_personal_launcher_info_account_rechange", "theme_personal_launcher_timer_select_icon");
      var7 = ((ActivityPersonCenterBinding)this.getBinding()).tvLanguage;
      Intrinsics.checkNotNullExpressionValue(var7, "binding.tvLanguage");
      this.setTextDrawableStartAndEnd(var7, "theme_personal_info_set_psw", "theme_personal_launcher_timer_select_icon");
      var7 = ((ActivityPersonCenterBinding)this.getBinding()).tvPswSet;
      Intrinsics.checkNotNullExpressionValue(var7, "binding.tvPswSet");
      this.setTextDrawableStartAndEnd(var7, "theme_personal_info_set_psw", "theme_personal_launcher_timer_select_icon");
      var7 = ((ActivityPersonCenterBinding)this.getBinding()).tvEyeProtect;
      Intrinsics.checkNotNullExpressionValue(var7, "binding.tvEyeProtect");
      this.setTextDrawableStartAndEnd(var7, "theme_personal_info_set_eyeprotect", "theme_personal_launcher_timer_select_icon");
      Drawable var6 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(var4, "theme_personal_info_set_clear_cache");
      if (var6 != null) {
         ((ActivityPersonCenterBinding)this.getBinding()).tvClearCacheLabel.setCompoundDrawablesWithIntrinsicBounds(var6, (Drawable)null, (Drawable)null, (Drawable)null);
      }

      TextView var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvContactUs;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvContactUs");
      this.setTextDrawableStartAndEnd(var8, "theme_personal_info_set_contect", "theme_personal_launcher_timer_select_icon");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvAboutUs;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvAboutUs");
      this.setTextDrawableStartAndEnd(var8, "theme_personal_info_set_about", "theme_personal_launcher_timer_select_icon");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvSystemUpdate;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvSystemUpdate");
      this.setTextDrawableStartAndEnd(var8, "theme_personal_info_set_update", "theme_personal_launcher_timer_select_icon");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvSex;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvSex");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_label");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvAge;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvAge");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_label");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvGrade;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvGrade");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_label");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvArea;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvArea");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_personal_color_address");
      View var9 = ((ActivityPersonCenterBinding)this.getBinding()).viewLineAccount;
      Intrinsics.checkNotNullExpressionValue(var9, "binding.viewLineAccount");
      ThemeExpandKt.setViewThemeColor(var9, "theme_personal_color_line");
      var9 = ((ActivityPersonCenterBinding)this.getBinding()).vAccountRechargeLine;
      Intrinsics.checkNotNullExpressionValue(var9, "binding.vAccountRechargeLine");
      ThemeExpandKt.setViewThemeColor(var9, "theme_personal_color_line");
      var9 = ((ActivityPersonCenterBinding)this.getBinding()).vLanguageLine;
      Intrinsics.checkNotNullExpressionValue(var9, "binding.vLanguageLine");
      ThemeExpandKt.setViewThemeColor(var9, "theme_personal_color_line");
      var9 = ((ActivityPersonCenterBinding)this.getBinding()).viewLinePswSet;
      Intrinsics.checkNotNullExpressionValue(var9, "binding.viewLinePswSet");
      ThemeExpandKt.setViewThemeColor(var9, "theme_personal_color_line");
      var9 = ((ActivityPersonCenterBinding)this.getBinding()).viewLineEyeProtect;
      Intrinsics.checkNotNullExpressionValue(var9, "binding.viewLineEyeProtect");
      ThemeExpandKt.setViewThemeColor(var9, "theme_personal_color_line");
      var9 = ((ActivityPersonCenterBinding)this.getBinding()).viewLineClearCache;
      Intrinsics.checkNotNullExpressionValue(var9, "binding.viewLineClearCache");
      ThemeExpandKt.setViewThemeColor(var9, "theme_personal_color_line");
      var9 = ((ActivityPersonCenterBinding)this.getBinding()).viewLineContactUs;
      Intrinsics.checkNotNullExpressionValue(var9, "binding.viewLineContactUs");
      ThemeExpandKt.setViewThemeColor(var9, "theme_personal_color_line");
      var9 = ((ActivityPersonCenterBinding)this.getBinding()).tvSystemUpdateLine;
      Intrinsics.checkNotNullExpressionValue(var9, "binding.tvSystemUpdateLine");
      ThemeExpandKt.setViewThemeColor(var9, "theme_personal_color_line");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvAccountInfo;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvAccountInfo");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_label");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvAccountRecharge;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvAccountRecharge");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_label");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvPswSet;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvPswSet");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_label");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvEyeProtect;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvEyeProtect");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_label");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvClearCacheLabel;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvClearCacheLabel");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_label");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvContactUs;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvContactUs");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_label");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvAboutUs;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvAboutUs");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_label");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvSystemUpdate;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvSystemUpdate");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_common_color_label");
      var8 = ((ActivityPersonCenterBinding)this.getBinding()).tvClearCache;
      Intrinsics.checkNotNullExpressionValue(var8, "binding.tvClearCache");
      ThemeExpandKt.setViewThemeColor((View)var8, "theme_personal_cache_size");
      var3 = ((ActivityPersonCenterBinding)this.getBinding()).slLogout;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.slLogout");
      ThemeExpandKt.setViewThemeIcon$default((View)var3, "theme_person_btn_bg_logout", false, false, 6, (Object)null);
   }

   private final void exitDesktop() {
      String var3 = ResourceUtils.getString(2131820674);
      String var2 = ResourceUtils.getString(2131820635);
      String var1 = ResourceUtils.getString(2131820658);
      DeskTopCommonDialog var4 = new DeskTopCommonDialog((Context)this, var3, 2131821415, (SpannableStringBuilder)null, 0, false, true, false, var2, var1, (String)null, false, true, 0, 0, (String)null, (String)null, 126136, (DefaultConstructorMarker)null);
      var4.setClickTwoEvent((Function1)(new Function1<Integer, Unit>(var4, this) {
         final DeskTopCommonDialog $dialog;
         final PersonCenterActivity this$0;

         {
            this.$dialog = var1;
            this.this$0 = var2;
         }

         public final void invoke(int var1) {
            if (var1 == 0) {
               this.$dialog.dismiss();
            } else {
               this.$dialog.dismiss();
               this.this$0.getViewModel().exitApp();
            }

         }
      }));
      var4.show();
   }

   private final String getAssetFileContents(Context var1, String var2) {
      Exception var10000;
      String var30;
      label153: {
         boolean var10001;
         BufferedReader var27;
         label149: {
            Reader var26;
            try {
               InputStream var25 = var1.getAssets().open(var2);
               Intrinsics.checkNotNullExpressionValue(var25, "assetManager.open(fileName)");
               Charset var28 = Charsets.UTF_8;
               InputStreamReader var3 = new InputStreamReader(var25, var28);
               var26 = (Reader)var3;
               if (var26 instanceof BufferedReader) {
                  var27 = (BufferedReader)var26;
                  break label149;
               }
            } catch (Exception var24) {
               var10000 = var24;
               var10001 = false;
               break label153;
            }

            try {
               var27 = new BufferedReader(var26, 8192);
            } catch (Exception var23) {
               var10000 = var23;
               var10001 = false;
               break label153;
            }
         }

         Closeable var29;
         try {
            var29 = (Closeable)var27;
         } catch (Exception var22) {
            var10000 = var22;
            var10001 = false;
            break label153;
         }

         try {
            var30 = TextStreamsKt.readText((Reader)((BufferedReader)var29));
         } catch (Throwable var21) {
            Throwable var32 = var21;

            try {
               throw var32;
            } finally {
               try {
                  CloseableKt.closeFinally(var29, var32);
               } catch (Exception var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label153;
               }
            }
         }

         try {
            CloseableKt.closeFinally(var29, (Throwable)null);
            return var30;
         } catch (Exception var20) {
            var10000 = var20;
            var10001 = false;
         }
      }

      Exception var31 = var10000;
      var31.printStackTrace();
      var30 = "";
      return var30;
   }

   private final HomePageViewModel getHomeViewModel() {
      return (HomePageViewModel)this.homeViewModel$delegate.getValue();
   }

   private final PersonCenterViewModel getViewModel() {
      return (PersonCenterViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$2(PersonCenterActivity var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      LauncherNotificationService.Companion.stopService((Context)var0);
      LoginUtils.Companion.sendBroadcast();
   }

   private static final void initObserve$lambda$3(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$4(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$5(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private final void setTextDrawableStartAndEnd(TextView var1, String var2, String var3) {
      ThemeResourceManager var5 = ThemeResourceManager.INSTANCE;
      Context var4 = (Context)this;
      Drawable var6 = var5.getThemeIconResourceDrawable(var4, var2);
      if (var6 != null) {
         Drawable var7 = ThemeResourceManager.INSTANCE.getThemeIconResourceDrawable(var4, var3);
         if (var7 != null) {
            var1.setCompoundDrawablesWithIntrinsicBounds(var6, (Drawable)null, var7, (Drawable)null);
         }
      }

   }

   private final void showTotalCache(TextView var1) {
      try {
         var1.setText((CharSequence)CleanDataUtils.getTotalCacheSize((Context)this));
      } catch (Exception var2) {
         var2.printStackTrace();
      }

   }

   private final void updateOTA() {
      Exception var10000;
      label38: {
         int var1;
         boolean var10001;
         try {
            PadType var2 = AppManagerKt.getDeviceType();
            var1 = PersonCenterActivity.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label38;
         }

         if (var1 != 1 && var1 != 2 && var1 != 3 && var1 != 4) {
            try {
               this.I3PadCloseWhiteList();
               return;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         } else {
            try {
               MdmUtils.Companion.getINSTANCE().operOta();
               return;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }
      }

      Exception var6 = var10000;
      var6.printStackTrace();
      UIExtsKt.toast$default((Activity)this, var6.getMessage(), 0, 2, (Object)null);
   }

   private final void updateSystemUpdateView() {
      TextView var1;
      View var2;
      if (AppManagerKt.getDeviceType() == PadType.I5) {
         var1 = ((ActivityPersonCenterBinding)this.getBinding()).tvSystemUpdate;
         Intrinsics.checkNotNullExpressionValue(var1, "binding.tvSystemUpdate");
         ViewKt.gone((View)var1);
         var2 = ((ActivityPersonCenterBinding)this.getBinding()).tvSystemUpdateLine;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvSystemUpdateLine");
         ViewKt.gone(var2);
      } else {
         var1 = ((ActivityPersonCenterBinding)this.getBinding()).tvSystemUpdate;
         Intrinsics.checkNotNullExpressionValue(var1, "binding.tvSystemUpdate");
         ViewKt.visible((View)var1);
         var2 = ((ActivityPersonCenterBinding)this.getBinding()).tvSystemUpdateLine;
         Intrinsics.checkNotNullExpressionValue(var2, "binding.tvSystemUpdateLine");
         ViewKt.visible(var2);
      }

   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public int getLayoutId() {
      return 2131492917;
   }

   public void initData() {
      PersonCenterViewModel var2 = this.getViewModel();
      boolean var1 = false;
      var2.getInformation(false);
      ((ActivityPersonCenterBinding)this.getBinding()).setViewModel(this.getViewModel());
      ActivityPersonCenterBinding var3 = (ActivityPersonCenterBinding)this.getBinding();
      ((ActivityPersonCenterBinding)this.getBinding()).tvUserName.setText((CharSequence)TPSKV.INSTANCE.getStudentName());
      String var6 = TPSKV.INSTANCE.getLoginInfo();
      TextView var4;
      CharSequence var8;
      if (var6 != null) {
         label37: {
            var4 = ((ActivityPersonCenterBinding)this.getBinding()).tvGrade;
            LoginBean var7 = (LoginBean)GsonUtil.GsonToBean(var6, LoginBean.class);
            if (var7 != null) {
               var6 = var7.getRealGradeName();
               if (var6 != null) {
                  var8 = (CharSequence)var6;
                  break label37;
               }
            }

            var8 = (CharSequence)"";
         }

         var4.setText(var8);
      }

      var4 = ((ActivityPersonCenterBinding)this.getBinding()).tvSex;
      if (Intrinsics.areEqual(TPSKV.INSTANCE.getGender(), "1")) {
         var8 = (CharSequence)this.getString(2131820850);
      } else {
         var8 = (CharSequence)this.getString(2131820849);
      }

      var4.setText(var8);
      if (((CharSequence)TPSKV.INSTANCE.getBirthday()).length() > 0) {
         var1 = true;
      }

      TextView var10;
      if (var1) {
         int var5 = MyUtilsKt.getAge((new SimpleDateFormat("yyyy-MM-dd")).parse(TPSKV.INSTANCE.getBirthday()));
         var10 = ((ActivityPersonCenterBinding)this.getBinding()).tvAge;
         StringBuilder var9 = new StringBuilder();
         var9.append(var5);
         var9.append(this.getString(2131820800));
         var10.setText((CharSequence)var9.toString());
      }

      ((ActivityPersonCenterBinding)this.getBinding()).tvArea.setText((CharSequence)TPSKV.INSTANCE.getArea());
      ViewKt.clickDelay$default((View)var3.imgHeader, (Function1)(new Function1<ImageView, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.startActivity(new Intent((Context)this.this$0, ChangePortraitActivity.class));
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.tvAccountInfo, (Function1)(new Function1<TextView, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.startActivity(new Intent((Context)this.this$0, AccountInfoActivity.class));
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.tvLanguage, (Function1)(new Function1<TextView, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.startActivity(new Intent((Context)this.this$0, DeskLanguageSetActivity.class));
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.tvPswSet, (Function1)(new Function1<TextView, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.startActivity(new Intent((Context)this.this$0, PassWordSetActivity.class));
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.tvEyeProtect, (Function1)(new Function1<TextView, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");

            try {
               ComponentName var4 = new ComponentName(this.this$0.APP_PACKAGE, this.this$0.APP_CLASS_PATH);
               Intent var2 = new Intent();
               var2.setComponent(var4);
               this.this$0.startActivity(var2);
            } catch (Exception var3) {
               L.e(var3.getMessage());
            }

         }
      }), 0, 0, false, 14, (Object)null);
      var10 = var3.tvClearCache;
      Intrinsics.checkNotNullExpressionValue(var10, "tvClearCache");
      this.showTotalCache(var10);
      ViewKt.clickDelay$default((View)var3.llClearCache, (Function1)(new Function1<LinearLayoutCompat, Unit>(this, var3) {
         final ActivityPersonCenterBinding $this_run;
         final PersonCenterActivity this$0;

         // $FF: synthetic method
         public static void $r8$lambda$e4KkPb6DWH_9wg3Da8ke_nHJD14(PersonCenterActivity var0) {
            invoke$lambda$0(var0);
         }

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         private static final void invoke$lambda$0(PersonCenterActivity var0) {
            Intrinsics.checkNotNullParameter(var0, "this$0");
            CleanDataUtils.clearAllCache((Context)var0);
         }

         public final void invoke(LinearLayoutCompat var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            ThreadManager.Companion.getINSTANCE().setExecutors(new PersonCenterActivity$initData$1$7$$ExternalSyntheticLambda0(this.this$0));
            PersonCenterActivity var3 = this.this$0;
            TextView var2 = this.$this_run.tvClearCache;
            Intrinsics.checkNotNullExpressionValue(var2, "tvClearCache");
            var3.showTotalCache(var2);
            var3 = this.this$0;
            UIExtsKt.toast$default((Activity)var3, var3.getString(2131820644), 0, 2, (Object)null);
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.tvContactUs, (Function1)(new Function1<TextView, Unit>(var3, this) {
         final ActivityPersonCenterBinding $this_run;
         final PersonCenterActivity this$0;

         {
            this.$this_run = var1;
            this.this$0 = var2;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (AppManagerKt.isInternationChannel()) {
               PersonCenterViewModel var2 = this.$this_run.getViewModel();
               if (var2 != null) {
                  var2.getContactAI();
               }
            } else {
               this.this$0.startActivity(new Intent((Context)this.this$0, ContactInfoActivity.class));
            }

         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.tvAboutUs, (Function1)(new Function1<TextView, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.startActivity(new Intent((Context)this.this$0, AboutInfoActivity.class));
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.tvSystemUpdate, (Function1)(new Function1<TextView, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.updateOTA();
            MdmUtils.Companion.getINSTANCE().operOta();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.slLogout, (Function1)(new Function1<FrameLayout, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(FrameLayout var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.exitDesktop();
         }
      }), 0, 0, false, 14, (Object)null);
      View var11;
      if (BlackFuncUtil.INSTANCE.getLanguageController()) {
         var10 = var3.tvLanguage;
         Intrinsics.checkNotNullExpressionValue(var10, "tvLanguage");
         ViewKt.visible((View)var10);
         var11 = var3.vLanguageLine;
         Intrinsics.checkNotNullExpressionValue(var11, "vLanguageLine");
         ViewKt.visible(var11);
      } else {
         var10 = var3.tvLanguage;
         Intrinsics.checkNotNullExpressionValue(var10, "tvLanguage");
         ViewKt.gone((View)var10);
         var11 = var3.vLanguageLine;
         Intrinsics.checkNotNullExpressionValue(var11, "vLanguageLine");
         ViewKt.gone(var11);
      }

      if (BlackFuncUtil.INSTANCE.getAccountUp()) {
         var10 = var3.tvAccountRecharge;
         Intrinsics.checkNotNullExpressionValue(var10, "tvAccountRecharge");
         ViewKt.visible((View)var10);
         var11 = var3.vAccountRechargeLine;
         Intrinsics.checkNotNullExpressionValue(var11, "vAccountRechargeLine");
         ViewKt.visible(var11);
      } else {
         var10 = var3.tvAccountRecharge;
         Intrinsics.checkNotNullExpressionValue(var10, "tvAccountRecharge");
         ViewKt.gone((View)var10);
         var11 = var3.vAccountRechargeLine;
         Intrinsics.checkNotNullExpressionValue(var11, "vAccountRechargeLine");
         ViewKt.gone(var11);
      }

      ViewKt.clickDelay$default((View)var3.tvAccountRecharge, (Function1)(new Function1<TextView, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getHomeViewModel().getPayInfo();
         }
      }), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var3.tvJacoco, (Function1)(new Function1<TextView, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            LoadingDialog var2 = new LoadingDialog((Context)this.this$0, (Context)null, (Integer)null, (Function0)null.INSTANCE);
            var2.show();
            BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, var2, (Continuation)null) {
               final LoadingDialog $loadingDialog;
               int label;
               final PersonCenterActivity this$0;

               {
                  this.this$0 = var1;
                  this.$loadingDialog = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.this$0, this.$loadingDialog, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     JacocoHelper.INSTANCE.generateEcFile(true);
                     PersonCenterActivity var6 = this.this$0;
                     String var4 = var6.getAssetFileContents((Context)var6, "jacoco.json");
                     LoadingDialog var7 = this.$loadingDialog;
                     PersonCenterActivity var3 = this.this$0;
                     boolean var2;
                     if (((CharSequence)var4).length() > 0) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     if (var2) {
                        JacocoInfo var5 = (JacocoInfo)JsonUtil.INSTANCE.fromJson(var4, JacocoInfo.class);
                        if (var5 != null) {
                           StringBuilder var8 = new StringBuilder();
                           var8.append("getAssetFileContents-exists:");
                           var8.append((new File(JacocoHelper.INSTANCE.getDEFAULT_COVERAGE_FILE_PATH())).exists());
                           L.e(var8.toString());
                           FileUploadUtil.INSTANCE.uploadFileWithParams(FileUploadUtil.INSTANCE.getUploadUrl(), new File(JacocoHelper.INSTANCE.getDEFAULT_COVERAGE_FILE_PATH()), MapsKt.mapOf(new Pair[]{TuplesKt.to("ocProjectId", "1027"), TuplesKt.to("ocProjectName", "desktop"), TuplesKt.to("serviceName", "8"), TuplesKt.to("serviceType", "pad"), TuplesKt.to("classFileUrl", var5.getCoverageClassUrl())}), (Callback)(new Callback(var7, var3) {
                              final LoadingDialog $loadingDialog;
                              final PersonCenterActivity this$0;

                              {
                                 this.$loadingDialog = var1;
                                 this.this$0 = var2;
                              }

                              public void onFailure(Call var1, IOException var2) {
                                 Intrinsics.checkNotNullParameter(var1, "call");
                                 Intrinsics.checkNotNullParameter(var2, "e");
                                 this.$loadingDialog.dismiss();
                                 UIExtsKt.toast$default((Activity)this.this$0, "upload failed", 0, 2, (Object)null);
                              }

                              public void onResponse(Call var1, Response var2) {
                                 Intrinsics.checkNotNullParameter(var1, "call");
                                 Intrinsics.checkNotNullParameter(var2, "response");
                                 this.$loadingDialog.dismiss();
                                 if (var2.isSuccessful()) {
                                    Unit var6;
                                    label22: {
                                       ResponseBody var4 = var2.body();
                                       if (var4 != null) {
                                          String var5 = var4.string();
                                          if (var5 != null) {
                                             PersonCenterActivity var7 = this.this$0;
                                             JSONObject var3 = new JSONObject(var5);
                                             var5 = var3.getString("msg");
                                             if (Intrinsics.areEqual(var3.getString("code"), "200")) {
                                                UIExtsKt.toast$default((Activity)var7, "upload success", 0, 2, (Object)null);
                                             } else {
                                                Activity var11 = (Activity)var7;
                                                StringBuilder var8 = new StringBuilder();
                                                var8.append("upload failed, msg: ");
                                                var8.append(var5);
                                                UIExtsKt.toast$default(var11, var8.toString(), 0, 2, (Object)null);
                                             }

                                             var6 = Unit.INSTANCE;
                                             break label22;
                                          }
                                       }

                                       var6 = null;
                                    }

                                    if (var6 == null) {
                                       PersonCenterActivity var10 = this.this$0;
                                       <undefinedtype> var9 = (<undefinedtype>)this;
                                       UIExtsKt.toast$default((Activity)var10, "upload failed", 0, 2, (Object)null);
                                    }
                                 } else {
                                    UIExtsKt.toast$default((Activity)this.this$0, "upload failed", 0, 2, (Object)null);
                                 }

                              }
                           }));
                        }
                     } else {
                        var7.dismiss();
                        UIExtsKt.toast$default((Activity)var3, "jacoco.json is empty", 0, 2, (Object)null);
                     }

                     return Unit.INSTANCE;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }), 2, (Object)null);
            if (var2.isShowing()) {
               var2.dismiss();
            }

         }
      }), 0, 0, false, 14, (Object)null);
   }

   public void initObserve() {
      BaseViewModel var1 = (BaseViewModel)this.getViewModel();
      if (var1.getMData().get("app_log_out") != null) {
         var1.getMData().remove("app_log_out");
      }

      MutableLiveData var2 = new MutableLiveData();
      ((Map)var1.getMData()).put("app_log_out", var2);
      LifecycleOwner var4 = (LifecycleOwner)this;
      var2.observe(var4, new PersonCenterActivity$$ExternalSyntheticLambda0(this));
      BaseViewModel var5 = (BaseViewModel)this.getViewModel();
      if (var5.getMData().get("product_info_list") != null) {
         var5.getMData().remove("product_info_list");
      }

      MutableLiveData var3 = new MutableLiveData();
      ((Map)var5.getMData()).put("product_info_list", var3);
      var3.observe(var4, new PersonCenterActivity$$ExternalSyntheticLambda1((Function1)(new Function1<ProductInfo, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ProductInfo var1) {
            List var6 = var1.getUserProductVOList();
            Boolean var9;
            if (var6 != null) {
               Iterable var7 = (Iterable)var6;
               boolean var3 = var7 instanceof Collection;
               boolean var4 = false;
               if (var3 && ((Collection)var7).isEmpty()) {
                  var3 = var4;
               } else {
                  Iterator var5 = var7.iterator();

                  while(true) {
                     var3 = var4;
                     if (!var5.hasNext()) {
                        break;
                     }

                     String var8 = ((ProductVO)var5.next()).getInvalidTime();
                     boolean var2;
                     if (var8 != null && ((new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).parse(var8).getTime() - (new Date()).getTime()) / (long)86400000 <= 7L) {
                        var2 = true;
                     } else {
                        var2 = false;
                     }

                     if (var2) {
                        var3 = true;
                        break;
                     }
                  }
               }

               var9 = var3;
            } else {
               var9 = null;
            }

            View var10;
            if (Intrinsics.areEqual(var9, true)) {
               var10 = ((ActivityPersonCenterBinding)this.this$0.getBinding()).vAccountInvalidRedDot;
               Intrinsics.checkNotNullExpressionValue(var10, "binding.vAccountInvalidRedDot");
               ViewKt.visible(var10);
            } else {
               var10 = ((ActivityPersonCenterBinding)this.this$0.getBinding()).vAccountInvalidRedDot;
               Intrinsics.checkNotNullExpressionValue(var10, "binding.vAccountInvalidRedDot");
               ViewKt.gone(var10);
            }

         }
      })));
      var5 = (BaseViewModel)this.getHomeViewModel();
      if (var5.getMData().get("pay_info") != null) {
         var5.getMData().remove("pay_info");
      }

      var3 = new MutableLiveData();
      ((Map)var5.getMData()).put("pay_info", var3);
      var3.observe(var4, new PersonCenterActivity$$ExternalSyntheticLambda2((Function1)(new Function1<PayInfoBean, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(PayInfoBean var1) {
            String var3 = var1.getRechargeFormH5Url().getUrl();
            if (var3 != null) {
               PersonCenterActivity var2 = this.this$0;
               Postcard var5 = ARouter.getInstance().build("/web/portrait");
               WebBuilder var7 = new WebBuilder(var3);
               var7.hideSystemUI = false;
               var7.webType = WebType.PAYMENT_WEB;
               var7.titleBar = true;
               var7.screenOrientation = 0;
               var7.keepScreenOn = true;
               JSONObject var4 = new JSONObject();
               var4.put(var2.mPayBusinessTypeKey, var2.mPayBusinessTypeValue);
               var7.gson = var4.toString();
               Unit var6 = Unit.INSTANCE;
               var5 = var5.withSerializable("webSettingKey", (Serializable)var7.build());
               if (var5 != null) {
                  var5.navigation();
               }
            }

         }
      })));
      BaseViewModel var6 = (BaseViewModel)this.getViewModel();
      if (var6.getMData().get("account_contact_us") != null) {
         var6.getMData().remove("account_contact_us");
      }

      var2 = new MutableLiveData();
      ((Map)var6.getMData()).put("account_contact_us", var2);
      var2.observe(var4, new PersonCenterActivity$$ExternalSyntheticLambda3((Function1)(new Function1<Result<? extends String>, Unit>(this) {
         final PersonCenterActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<String> var1) {
            if (var1 instanceof Result.Success) {
               String var2 = (String)((Result.Success)var1).getData();
               if (var2 != null) {
                  PersonCenterActivity var3 = this.this$0;
                  ContactAIActivity.Companion.start((Activity)var3, var2);
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)this.this$0, ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
   }

   public void initView() {
      super.initView();
      this.updateSystemUpdateView();
      TextView var1;
      if (AppManagerKt.getDebugConfig()) {
         var1 = ((ActivityPersonCenterBinding)this.getBinding()).tvJacoco;
         Intrinsics.checkNotNullExpressionValue(var1, "binding.tvJacoco");
         ViewKt.visible((View)var1);
      } else {
         var1 = ((ActivityPersonCenterBinding)this.getBinding()).tvJacoco;
         Intrinsics.checkNotNullExpressionValue(var1, "binding.tvJacoco");
         ViewKt.gone((View)var1);
      }

      this.applyTheme();
   }

   protected void onResume() {
      super.onResume();
      ImageView var1 = ((ActivityPersonCenterBinding)this.getBinding()).imgHeader;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.imgHeader");
      ImageViewKt.showCircleImage(var1, TPSKV.INSTANCE.getPortraitUrl());
   }

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"},
      d2 = {"Lcom/tpln/clauncher/activity/PersonCenterActivity$JacocoInfo;", "", "coverageClassUrl", "", "(Ljava/lang/String;)V", "getCoverageClassUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class JacocoInfo {
      private final String coverageClassUrl;

      public JacocoInfo(String var1) {
         Intrinsics.checkNotNullParameter(var1, "coverageClassUrl");
         super();
         this.coverageClassUrl = var1;
      }

      // $FF: synthetic method
      public static JacocoInfo copy$default(JacocoInfo var0, String var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.coverageClassUrl;
         }

         return var0.copy(var1);
      }

      public final String component1() {
         return this.coverageClassUrl;
      }

      public final JacocoInfo copy(String var1) {
         Intrinsics.checkNotNullParameter(var1, "coverageClassUrl");
         return new JacocoInfo(var1);
      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof JacocoInfo)) {
            return false;
         } else {
            JacocoInfo var2 = (JacocoInfo)var1;
            return Intrinsics.areEqual(this.coverageClassUrl, var2.coverageClassUrl);
         }
      }

      public final String getCoverageClassUrl() {
         return this.coverageClassUrl;
      }

      public int hashCode() {
         return this.coverageClassUrl.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("JacocoInfo(coverageClassUrl=");
         var1.append(this.coverageClassUrl);
         var1.append(')');
         return var1.toString();
      }
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[PadType.values().length];

         try {
            var0[PadType.I3.ordinal()] = 1;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[PadType.I4.ordinal()] = 2;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[PadType.I5.ordinal()] = 3;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[PadType.I5NORMAL.ordinal()] = 4;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}
