package com.tpln.desktop_login.activity;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Environment;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.core.app.ActivityCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.android.deskclock.Callback;
import com.opensource.svgaplayer.SVGAImageView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.bean.DesktopPowerEntity;
import com.tpln.core.exts.ActivityKt;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.router.provider.ConnectionCallback;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSExt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MD5Utils;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.PermissionUtils;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.multilanguage.LanguageType;
import com.tpln.core.utils.multilanguage.LanguageUtilKt;
import com.tpln.crossprocess.ClockProvider;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.base.DeskTopUiStateActivity;
import com.tpln.desktop_login.bean.ApplicationItem;
import com.tpln.desktop_login.bean.ContactUs;
import com.tpln.desktop_login.bean.EditionVO;
import com.tpln.desktop_login.bean.LoginBean;
import com.tpln.desktop_login.bean.RenewalPopUpInfoBean;
import com.tpln.desktop_login.bean.SecurityPhoneInfo;
import com.tpln.desktop_login.bean.SecurityQuestionBean;
import com.tpln.desktop_login.bean.TokenInfoBean;
import com.tpln.desktop_login.databinding.ActivityDesktopLoginBinding;
import com.tpln.desktop_login.databinding.SecurityPopLetterPwdQuestionBinding;
import com.tpln.desktop_login.infoset.SystemLangSetActivity;
import com.tpln.desktop_login.infoset.VersionSetActivity;
import com.tpln.desktop_login.update.VersionUpdateApplicationManager;
import com.tpln.desktop_login.updateversion.VersionUpdateManager;
import com.tpln.desktop_login.utils.DeskTopUtils;
import com.tpln.desktop_login.utils.LoginUtils;
import com.tpln.desktop_login.utils.MMKVUtil;
import com.tpln.desktop_login.view.DeskTopCommonDialog;
import com.tpln.desktop_login.view.PayRenewalDialog;
import com.tpln.desktop_login.view.RemoteLoginDialog;
import com.tpln.desktop_login.view.SecurityCheckDialog;
import com.tpln.desktop_login.view.SecurityEmailCheckDialog;
import com.tpln.desktop_login.view.SecurityPhoneCheckDialog;
import com.tpln.desktop_login.view.SecurityQuestionCheckDialog;
import com.tpln.desktop_login.viewmodel.LoginViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.constants.NetworkExtsKt;
import com.tpln.network.detection.task.TaskCallBack;
import com.tpln.network.detection.utils.NetDetectionUtilKt;
import com.tpln.network.entity.Result;
import com.tpln.verification.widget.BlockPuzzleDialog;
import com.tpln.view.dialog.LoadingDialog;
import com.tpln.view.theme.ThemeExpandKt;
import com.tpln.view.theme.ThemeResourceManager;
import com.tpln.view.widget.EditTextWithSouGouInput;
import com.tpln.view.widget.okgo.GsonUtil;
import com.tpln.webview.builder.WebBuilder;
import com.tpln.webview.builder.WebType;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010*\u0001\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020<H\u0016J\u0018\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@H\u0002J\b\u0010B\u001a\u00020\u000fH\u0002J\u0016\u0010C\u001a\u00020:2\u0006\u0010D\u001a\u00020%2\u0006\u0010E\u001a\u00020%J\u0016\u0010F\u001a\u00020:2\u0006\u0010D\u001a\u00020%2\u0006\u0010E\u001a\u00020%J\u0016\u0010G\u001a\u00020:2\u0006\u0010D\u001a\u00020%2\u0006\u0010H\u001a\u00020%J\u0016\u0010I\u001a\u00020:2\u0006\u0010D\u001a\u00020%2\u0006\u0010H\u001a\u00020%J\u0006\u0010J\u001a\u00020:J\b\u0010K\u001a\u00020\u000bH\u0016J\b\u0010L\u001a\u00020:H\u0016J\b\u0010M\u001a\u00020:H\u0016J\b\u0010N\u001a\u00020:H\u0002J\b\u0010O\u001a\u00020:H\u0016J\u0012\u0010P\u001a\u00020:2\b\b\u0002\u0010Q\u001a\u00020\u000fH\u0002J\b\u0010R\u001a\u00020:H\u0002J\b\u0010S\u001a\u00020:H\u0003J\b\u0010T\u001a\u00020:H\u0016J\u0012\u0010U\u001a\u00020:2\b\u0010V\u001a\u0004\u0018\u00010WH\u0014J\b\u0010X\u001a\u00020:H\u0014J\u0012\u0010Y\u001a\u00020:2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0014J\b\u0010\\\u001a\u00020:H\u0014J-\u0010]\u001a\u00020:2\u0006\u0010^\u001a\u00020\u000b2\u000e\u0010_\u001a\n\u0012\u0006\b\u0001\u0012\u00020%0$2\u0006\u0010`\u001a\u00020aH\u0016¢\u0006\u0002\u0010bJ\b\u0010c\u001a\u00020:H\u0014J\u0018\u0010d\u001a\u00020\u000f2\u0006\u0010e\u001a\u00020f2\u0006\u0010g\u001a\u00020%H\u0002J\b\u0010h\u001a\u00020:H\u0016J\b\u0010i\u001a\u00020:H\u0002J\u0018\u0010j\u001a\u00020:2\u0006\u0010k\u001a\u00020%2\u0006\u0010l\u001a\u00020%H\u0002J\u0018\u0010m\u001a\u00020:2\u0006\u0010k\u001a\u00020%2\u0006\u0010l\u001a\u00020%H\u0002J\u0012\u0010n\u001a\u00020:2\b\u0010o\u001a\u0004\u0018\u00010%H\u0002J\b\u0010p\u001a\u00020:H\u0002J\b\u0010q\u001a\u00020:H\u0002J\u0010\u0010r\u001a\u00020:2\u0006\u0010s\u001a\u00020\u000bH\u0002J\u0006\u0010t\u001a\u00020:J\b\u0010u\u001a\u00020:H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n  *\u0004\u0018\u00010\u001f0\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0010\u0010)\u001a\u0004\u0018\u00010%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010-X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u00104\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\t\u001a\u0004\b6\u00107¨\u0006v"},
   d2 = {"Lcom/tpln/desktop_login/activity/LoginActivity;", "Lcom/tpln/desktop_login/base/DeskTopUiStateActivity;", "Lcom/tpln/desktop_login/databinding/ActivityDesktopLoginBinding;", "()V", "adapter", "com/tpln/desktop_login/activity/LoginActivity$adapter$2$1", "getAdapter", "()Lcom/tpln/desktop_login/activity/LoginActivity$adapter$2$1;", "adapter$delegate", "Lkotlin/Lazy;", "clickCount", "", "contactUsBean", "Lcom/tpln/desktop_login/bean/ContactUs;", "fromLoginOut", "", "getFromLoginOut", "()Z", "setFromLoginOut", "(Z)V", "loadThemeResourceState", "loginBean", "Lcom/tpln/desktop_login/bean/LoginBean;", "mBlockPuzzleDialog", "Lcom/tpln/verification/widget/BlockPuzzleDialog;", "getMBlockPuzzleDialog", "()Lcom/tpln/verification/widget/BlockPuzzleDialog;", "mBlockPuzzleDialog$delegate", "mPopupWindow", "Landroid/widget/PopupWindow;", "mProvider", "Lcom/tpln/crossprocess/ClockProvider;", "kotlin.jvm.PlatformType", "manager", "Lcom/tpln/desktop_login/update/VersionUpdateApplicationManager;", "permissionArray", "", "", "getPermissionArray", "()[Ljava/lang/String;", "[Ljava/lang/String;", "questionId", "securityCheckDialog", "Lcom/tpln/desktop_login/view/SecurityCheckDialog;", "securityEmailCheckDialog", "Lcom/tpln/desktop_login/view/SecurityEmailCheckDialog;", "securityPhoneCheckDialog", "Lcom/tpln/desktop_login/view/SecurityPhoneCheckDialog;", "securityQuestionCheckDialog", "Lcom/tpln/desktop_login/view/SecurityQuestionCheckDialog;", "versionManager", "Lcom/tpln/desktop_login/updateversion/VersionUpdateManager;", "viewModel", "Lcom/tpln/desktop_login/viewmodel/LoginViewModel;", "getViewModel", "()Lcom/tpln/desktop_login/viewmodel/LoginViewModel;", "viewModel$delegate", "applyTheme", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "calculateDaysDifference", "", "startDate", "Ljava/util/Date;", "endDate", "checkInput", "checkMsgCodeAndLogin", "phoneNum", "phoneMsgCode", "checkMsgCodeAndLoginEmail", "getCode", "captchaVerification", "getEmailCode", "getIEng", "getLayoutId", "initData", "initObserve", "initUserName", "initView", "loadThemeResource", "showLoading", "loginFunctionByLoginUser", "loginUser", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "onRequestPermissionsResult", "requestCode", "permissions", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onResume", "openApp", "context", "Landroid/content/Context;", "packageName", "resumeRemoteData", "showCheckSecurityDialog", "showCheckSecurityEmailDialog", "phone", "phoneMd5", "showCheckSecurityPhoneDialog", "showCheckSecurityQuestionDialog", "question", "showCheckSecurityTypeDialog", "showNetTestFinishDialog", "showQuestionSelector", "width", "showSecuritySetDialog", "wifiSet", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LoginActivity extends DeskTopUiStateActivity<ActivityDesktopLoginBinding> {
   private final Lazy adapter$delegate;
   private int clickCount;
   private ContactUs contactUsBean;
   private boolean fromLoginOut;
   private boolean loadThemeResourceState;
   private LoginBean loginBean;
   private final Lazy mBlockPuzzleDialog$delegate;
   private PopupWindow mPopupWindow;
   private ClockProvider mProvider = (ClockProvider)ARouter.getInstance().navigation(ClockProvider.class);
   private final VersionUpdateApplicationManager manager;
   private final String[] permissionArray;
   private String questionId;
   private SecurityCheckDialog securityCheckDialog;
   private SecurityEmailCheckDialog securityEmailCheckDialog;
   private SecurityPhoneCheckDialog securityPhoneCheckDialog;
   private SecurityQuestionCheckDialog securityQuestionCheckDialog;
   private final VersionUpdateManager versionManager;
   private final Lazy viewModel$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$_mo5ZNzHBUYSDZhhTVcG9XbzzGs/* $FF was: $r8$lambda$-mo5ZNzHBUYSDZhhTVcG9XbzzGs*/(Function1 var0, Object var1) {
      initObserve$lambda$11(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$0VAD83QIQ_DX4xFLaQ_BiXaeH48/* $FF was: $r8$lambda$0VAD83QIQ_DX4xFLaQ-BiXaeH48*/(Function1 var0, Object var1) {
      initObserve$lambda$12(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$3fTzLI5JxgbtjrVSD4_Qg97HCBY/* $FF was: $r8$lambda$3fTzLI5JxgbtjrVSD4-Qg97HCBY*/(Function1 var0, Object var1) {
      initObserve$lambda$7(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$4DAOvMQdPxrn_Yozj0s97rsVSsw(Function1 var0, Object var1) {
      initObserve$lambda$9(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$7WU1V3agGo8sxyaPTZa_IgvAcTE/* $FF was: $r8$lambda$7WU1V3agGo8sxyaPTZa-IgvAcTE*/() {
      onResume$lambda$2();
   }

   // $FF: synthetic method
   public static void $r8$lambda$CjEX64VIgH9m47zOeh0sDlyLnWU(LoginActivity var0, View var1) {
      initView$lambda$23$lambda$22(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$KGnJOWJRuSB_OzR6Fljvc5xoXLE/* $FF was: $r8$lambda$KGnJOWJRuSB-OzR6Fljvc5xoXLE*/(LoginActivity var0) {
      showQuestionSelector$lambda$24(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$KP62xZi8PS0esPFC5jsDPgc36no(ActivityDesktopLoginBinding var0, View var1) {
      initView$lambda$23$lambda$17(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$LzCiWcXPHleHgSpgeZsRrM5HuG8(Function1 var0, Object var1) {
      initObserve$lambda$14(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$NK6Kl_MdogP1PdouiE2rvKIL_IA/* $FF was: $r8$lambda$NK6Kl-MdogP1PdouiE2rvKIL-IA*/(Function1 var0, Object var1) {
      initObserve$lambda$10(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$SCsIqj7KF2RR7pEpuIhTVtXEpqA(Function1 var0, Object var1) {
      initObserve$lambda$13(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$SHbCIzjiYs5OQT8SQ2_2pYkbyHs(Function1 var0, Object var1) {
      initObserve$lambda$15(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$cbhMaAORUznab4eSf0aSeRLiQlQ(ActivityDesktopLoginBinding var0, View var1) {
      initView$lambda$23$lambda$18(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$l83X_RkEwZEWU8IjIdcEeb761WA/* $FF was: $r8$lambda$l83X-RkEwZEWU8IjIdcEeb761WA*/(Function1 var0, Object var1) {
      initObserve$lambda$8(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$uob7KpfZVJRZCD_t_lMaYauJtTU/* $FF was: $r8$lambda$uob7KpfZVJRZCD-t-lMaYauJtTU*/(Function1 var0, Object var1) {
      initObserve$lambda$6(var0, var1);
   }

   public LoginActivity() {
      // $FF: Couldn't be decompiled
   }

   private final void applyTheme() {
      SVGAImageView var1 = ((ActivityDesktopLoginBinding)this.getBinding()).svgMainBg;
      Intrinsics.checkNotNullExpressionValue(var1, "binding.svgMainBg");
      ThemeExpandKt.loadAnimationByFilePath(var1, "login_book.svga");
      TextView var2 = ((ActivityDesktopLoginBinding)this.getBinding()).tvVersion;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvVersion");
      ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_title");
      var2 = ((ActivityDesktopLoginBinding)this.getBinding()).tvLogoText;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLogoText");
      ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_title");
      var2 = ((ActivityDesktopLoginBinding)this.getBinding()).btnLogin;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.btnLogin");
      ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_btn");
      EditTextWithSouGouInput var3 = ((ActivityDesktopLoginBinding)this.getBinding()).etLoginUsername;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etLoginUsername");
      ThemeExpandKt.setViewThemeHitColor$default((View)var3, "theme_common_color_hint", false, false, 6, (Object)null);
      var3 = ((ActivityDesktopLoginBinding)this.getBinding()).etLoginPsw;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etLoginPsw");
      ThemeExpandKt.setViewThemeHitColor$default((View)var3, "theme_common_color_hint", false, false, 6, (Object)null);
      var2 = ((ActivityDesktopLoginBinding)this.getBinding()).tvLoginNetSetting;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginNetSetting");
      ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_des");
      var2 = ((ActivityDesktopLoginBinding)this.getBinding()).tvLoginNetCheck;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginNetCheck");
      ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_des");
      var2 = ((ActivityDesktopLoginBinding)this.getBinding()).tvLoginForgetPsw;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvLoginForgetPsw");
      ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_des");
      var2 = ((ActivityDesktopLoginBinding)this.getBinding()).tvCustomer;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.tvCustomer");
      ThemeExpandKt.setViewThemeColor((View)var2, "theme_common_color_des");
      RelativeLayout var4 = ((ActivityDesktopLoginBinding)this.getBinding()).rlSkipLogin;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.rlSkipLogin");
      ThemeExpandKt.setViewThemeIcon$default((View)var4, "theme_login_icon_bg", false, false, 6, (Object)null);
      var2 = ((ActivityDesktopLoginBinding)this.getBinding()).btnLogin;
      Intrinsics.checkNotNullExpressionValue(var2, "binding.btnLogin");
      ThemeExpandKt.setViewThemeIcon$default((View)var2, "theme_login_icon_btn_bg", false, false, 6, (Object)null);
      ImageView var5 = ((ActivityDesktopLoginBinding)this.getBinding()).ivLoginName;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.ivLoginName");
      ThemeExpandKt.setViewThemeIcon$default((View)var5, "theme_login_icon_username", false, false, 6, (Object)null);
      var5 = ((ActivityDesktopLoginBinding)this.getBinding()).ivLoginNameClear;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.ivLoginNameClear");
      ThemeExpandKt.setViewThemeIcon$default((View)var5, "theme_login_icon_clear", false, false, 6, (Object)null);
      var5 = ((ActivityDesktopLoginBinding)this.getBinding()).ivDown;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.ivDown");
      ThemeExpandKt.setViewThemeIcon$default((View)var5, "theme_login_icon_name_down", false, false, 6, (Object)null);
      var5 = ((ActivityDesktopLoginBinding)this.getBinding()).ivLoginPsw;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.ivLoginPsw");
      ThemeExpandKt.setViewThemeIcon$default((View)var5, "theme_login_icon_psw", false, false, 6, (Object)null);
      var5 = ((ActivityDesktopLoginBinding)this.getBinding()).ivLoginPswClear;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.ivLoginPswClear");
      ThemeExpandKt.setViewThemeIcon$default((View)var5, "theme_login_icon_clear", false, false, 6, (Object)null);
      var5 = ((ActivityDesktopLoginBinding)this.getBinding()).ivPswVisible;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.ivPswVisible");
      ThemeExpandKt.setViewThemeIcon$default((View)var5, "theme_login_icon_psw_invisible", false, false, 6, (Object)null);
      var5 = ((ActivityDesktopLoginBinding)this.getBinding()).ivLoginNetSetting;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.ivLoginNetSetting");
      ThemeExpandKt.setViewThemeIcon$default((View)var5, "theme_login_icon_wifi_setting", false, false, 6, (Object)null);
      var4 = ((ActivityDesktopLoginBinding)this.getBinding()).rlLogin;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.rlLogin");
      ThemeExpandKt.setViewThemeIcon$default((View)var4, "theme_login_icon_card_bg", false, false, 6, (Object)null);
      var5 = ((ActivityDesktopLoginBinding)this.getBinding()).ivCustomer;
      Intrinsics.checkNotNullExpressionValue(var5, "binding.ivCustomer");
      ThemeExpandKt.setViewThemeIcon$default((View)var5, "theme_login_icon_customer", false, false, 6, (Object)null);
      var3 = ((ActivityDesktopLoginBinding)this.getBinding()).etLoginUsername;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etLoginUsername");
      ThemeExpandKt.setViewThemeCursorDrawableColor((TextView)var3, R.drawable.shape_edittext_index, "theme_login_color_cursor");
      var3 = ((ActivityDesktopLoginBinding)this.getBinding()).etLoginPsw;
      Intrinsics.checkNotNullExpressionValue(var3, "binding.etLoginPsw");
      ThemeExpandKt.setViewThemeCursorDrawableColor((TextView)var3, R.drawable.shape_edittext_index, "theme_login_color_cursor");
      var4 = ((ActivityDesktopLoginBinding)this.getBinding()).rlLoginUsername;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.rlLoginUsername");
      ThemeExpandKt.setViewThemeDrawableColor((View)var4, "theme_common_color_solid", "theme_common_color_stroke", 1.0F);
      var4 = ((ActivityDesktopLoginBinding)this.getBinding()).rlLoginPsw;
      Intrinsics.checkNotNullExpressionValue(var4, "binding.rlLoginPsw");
      ThemeExpandKt.setViewThemeDrawableColor((View)var4, "theme_common_color_solid", "theme_common_color_stroke", 1.0F);
   }

   private final long calculateDaysDifference(Date var1, Date var2) {
      long var7 = var2.getTime() - var1.getTime();
      long var5 = TimeUnit.MILLISECONDS.toDays(var7);
      long var3 = 0L;
      if (var7 >= 0L && var5 >= 0L) {
         var3 = var5 + 1L;
      }

      return var3;
   }

   private final boolean checkInput() {
      Editable var1 = ((ActivityDesktopLoginBinding)this.getBinding()).etLoginUsername.getText();
      Object var2 = null;
      CharSequence var4;
      if (var1 != null) {
         var4 = StringsKt.trim((CharSequence)var1);
      } else {
         var4 = null;
      }

      if (TextUtils.isEmpty(var4)) {
         UIExtsKt.toast((Activity)this, R.string.tpLogin_username_hint);
         return false;
      } else {
         Editable var3 = ((ActivityDesktopLoginBinding)this.getBinding()).etLoginPsw.getText();
         var4 = (CharSequence)var2;
         if (var3 != null) {
            var4 = StringsKt.trim((CharSequence)var3);
         }

         if (TextUtils.isEmpty(var4)) {
            UIExtsKt.toast((Activity)this, R.string.tpLogin_password_hint);
            return false;
         } else {
            return true;
         }
      }
   }

   private final <undefinedtype> getAdapter() {
      return (<undefinedtype>)this.adapter$delegate.getValue();
   }

   private final BlockPuzzleDialog getMBlockPuzzleDialog() {
      return (BlockPuzzleDialog)this.mBlockPuzzleDialog$delegate.getValue();
   }

   private final LoginViewModel getViewModel() {
      return (LoginViewModel)this.viewModel$delegate.getValue();
   }

   private static final void initObserve$lambda$10(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$11(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$12(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$13(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$14(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$15(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$6(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   private static final void initObserve$lambda$7(Function1 var0, Object var1) {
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

   private final void initUserName() {
      String var3 = TPSKV.INSTANCE.getLoginName();
      ActivityDesktopLoginBinding var4 = (ActivityDesktopLoginBinding)this.getBinding();
      CharSequence var5 = (CharSequence)var3;
      int var1 = var5.length();
      boolean var2 = true;
      boolean var6;
      if (var1 > 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      label31: {
         if (var6) {
            Editable var7 = var4.etLoginUsername.getText();
            CharSequence var8;
            if (var7 != null) {
               Intrinsics.checkNotNullExpressionValue(var7, "text");
               var8 = StringsKt.trim((CharSequence)var7);
            } else {
               var8 = null;
            }

            if (((CharSequence)String.valueOf(var8)).length() == 0) {
               var6 = var2;
            } else {
               var6 = false;
            }

            if (var6) {
               var4.ivLoginNameClear.setVisibility(0);
               var4.etLoginUsername.setText(var5);
               var4.etLoginPsw.requestFocus();
               break label31;
            }
         }

         var4.etLoginUsername.requestFocus();
         var4.ivLoginNameClear.setVisibility(8);
      }

      if (Intrinsics.areEqual(TPS.INSTANCE.get("historyLoginName", "[]"), "[]")) {
         var4.ivDown.setVisibility(8);
      } else {
         var4.ivDown.setVisibility(0);
      }

   }

   private static final void initView$lambda$23$lambda$17(ActivityDesktopLoginBinding var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "$this_run");
      var0.etLoginUsername.setText((CharSequence)"");
      var0.etLoginUsername.requestFocus();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void initView$lambda$23$lambda$18(ActivityDesktopLoginBinding var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "$this_run");
      var0.etLoginPsw.setText((CharSequence)"");
      var0.etLoginPsw.requestFocus();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private static final void initView$lambda$23$lambda$22(LoginActivity var0, View var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      ContactUs var4 = var0.contactUsBean;
      if (var4 != null) {
         String var2 = var4.getRequestUrl();
         if (var2 != null) {
            Postcard var5 = ARouter.getInstance().build("/web/portrait");
            WebBuilder var3 = new WebBuilder(var2);
            var3.hideSystemUI = false;
            var3.title = ResourceUtils.getString(R.string.tpLogin_online_service);
            var3.titleBar = false;
            var3.webType = WebType.WEB;
            var3.screenOrientation = 0;
            var3.windowFocusChanged = true;
            Unit var6 = Unit.INSTANCE;
            var5 = var5.withSerializable("webSettingKey", (Serializable)var3.build());
            if (var5 != null) {
               var5.navigation();
            }
         }
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   private final void loadThemeResource(boolean var1) {
      LoadingDialog var2 = new LoadingDialog((Context)this, this.getDialogLoadingIcon(), (Function0)null.INSTANCE);
      ThemeResourceManager var3 = ThemeResourceManager.INSTANCE;
      StringBuilder var4 = new StringBuilder();
      var4.append(ThemeResourceManager.INSTANCE.getThemeResourceZipPath());
      var4.append("theme_resource.zip");
      ThemeResourceManager.initThemeResource$default(var3, var4.toString(), false, (Function0)(new Function0<Unit>(var1, this, var2) {
         final LoadingDialog $loadingDialog;
         final boolean $showLoading;
         final LoginActivity this$0;

         {
            this.$showLoading = var1;
            this.this$0 = var2;
            this.$loadingDialog = var3;
         }

         public final void invoke() {
            if (this.$showLoading) {
               BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$loadingDialog, (Continuation)null) {
                  final LoadingDialog $loadingDialog;
                  int label;

                  {
                     this.$loadingDialog = var1;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.$loadingDialog, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        this.$loadingDialog.setShowLoading(Boxing.boxInt(R.string.loading));
                        return Unit.INSTANCE;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               }), 2, (Object)null);
            }

         }
      }), (Function2)(new Function2<Boolean, String, Unit>(var1, this, var2) {
         final LoadingDialog $loadingDialog;
         final boolean $showLoading;
         final LoginActivity this$0;

         {
            this.$showLoading = var1;
            this.this$0 = var2;
            this.$loadingDialog = var3;
         }

         public final void invoke(boolean var1, String var2) {
            Intrinsics.checkNotNullParameter(var2, "message");
            if (this.$showLoading) {
               this.this$0.loadThemeResourceState = var1;
               BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$loadingDialog, (Continuation)null) {
                  final LoadingDialog $loadingDialog;
                  int label;

                  {
                     this.$loadingDialog = var1;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     return (Continuation)(new <anonymous constructor>(this.$loadingDialog, var2));
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     if (this.label == 0) {
                        ResultKt.throwOnFailure(var1);
                        this.$loadingDialog.dismiss();
                        return Unit.INSTANCE;
                     } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                  }
               }), 2, (Object)null);
            }

            StringBuilder var3 = new StringBuilder();
            var3.append("initThemeResource finishListener result:");
            var3.append(var1);
            var3.append(", message:");
            var3.append(var2);
            L.e(var3.toString());
         }
      }), (Function1)null, 18, (Object)null);
   }

   // $FF: synthetic method
   static void loadThemeResource$default(LoginActivity var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.loadThemeResource(var1);
   }

   private final void loginFunctionByLoginUser() {
      LoginBean var5 = this.loginBean;
      if (var5 != null) {
         if (var5.getStudentType() == 2) {
            if (var5.getPrimary() == 1) {
               if (Intrinsics.areEqual(AppManagerKt.getMetaDataByString("NETWORK_ENV"), "qa")) {
                  if (!this.openApp((Context)this, "com.ReadApp.client")) {
                     this.getViewModel().getEnglishPower(1);
                  }
               } else if (!this.openApp((Context)this, "com.ReadApp.client")) {
                  this.getViewModel().getEnglishPower(1);
               }
            } else if (var5.getPrimary() == 2 && !this.openApp((Context)this, "com.tpln.ichinese")) {
               this.getViewModel().getEnglishPower(2);
            }

            UIExtsKt.toast((Activity)this, R.string.desktop_check_is_match);
         } else {
            TPSExt.INSTANCE.setToken(TPSKV.INSTANCE.getToken());
            TPSKV var6 = TPSKV.INSTANCE;
            String var4 = var5.getCountryCode();
            String var3 = var4;
            if (var4 == null) {
               var3 = "";
            }

            var6.setCountryCode(var3);
            var3 = var5.getTimeZoneId();
            if (var3 != null) {
               TPSKV.INSTANCE.setTimeZone(var3);
               MdmUtils.Companion.getINSTANCE().setDeviceTimezone(var3);
            }

            Ref.BooleanRef var7 = new Ref.BooleanRef();
            LoginBean var8 = this.loginBean;
            boolean var2 = false;
            boolean var1 = var2;
            if (var8 != null) {
               Integer var9 = var8.getRegisterSource();
               if (var9 == null) {
                  var1 = var2;
               } else {
                  var1 = var2;
                  if (var9 == 2) {
                     var1 = true;
                  }
               }
            }

            if (var1) {
               var4 = var5.getUserChoiceLanguage();
               if (var4 != null && !Intrinsics.areEqual(var4, TPSKV.INSTANCE.getLanguage())) {
                  var7.element = true;
                  BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var4, (Continuation)null) {
                     final String $it;
                     int label;

                     {
                        this.$it = var1;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.$it, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                           ResultKt.throwOnFailure(var1);
                           TPSKV.INSTANCE.setLanguage(this.$it);
                           return Unit.INSTANCE;
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  }), 2, (Object)null);
               }
            }

            BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var7, (Continuation)null) {
               final Ref.BooleanRef $needUpdateApp;
               int label;
               final LoginActivity this$0;

               {
                  this.this$0 = var1;
                  this.$needUpdateApp = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.this$0, this.$needUpdateApp, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     TPSExt.INSTANCE.isLogin(true);
                     LoginUtils.Companion var4 = LoginUtils.Companion;
                     LoginBean var7 = this.this$0.loginBean;
                     LoginActivity var3 = this.this$0;
                     LoginUtils.Companion.toHomeOrOther$default(var4, var7, (Activity)var3, var3, false, 8, (Object)null);
                     if (!this.$needUpdateApp.element) {
                        return Unit.INSTANCE;
                     }

                     List var11 = StringsKt.split$default((CharSequence)TPSKV.INSTANCE.getLanguage(), new String[]{"_"}, false, 0, 6, (Object)null);
                     MdmUtils var6 = MdmUtils.Companion.getINSTANCE();
                     String var10 = (String)CollectionsKt.getOrNull(var11, 0);
                     String var8 = var10;
                     if (var10 == null) {
                        var8 = "zh";
                     }

                     String var12 = (String)CollectionsKt.getOrNull(var11, 1);
                     var10 = var12;
                     if (var12 == null) {
                        var10 = "CN";
                     }

                     Locale var13 = new Locale(var8, var10);
                     Continuation var9 = (Continuation)this;
                     this.label = 1;
                     if (var6.updateSystemLocale(var13, var9) == var5) {
                        return var5;
                     }
                  }

                  LanguageUtilKt.updateApplication();
                  return Unit.INSTANCE;
               }
            }), 2, (Object)null);
         }
      }

   }

   private final void loginUser() {
      if (ActivityCompat.checkSelfPermission(this.getApplicationContext(), "android.permission.READ_EXTERNAL_STORAGE") == 0 && ActivityCompat.checkSelfPermission(this.getApplicationContext(), "android.permission.READ_PHONE_STATE") == 0) {
         if (this.checkInput()) {
            String var5 = String.valueOf(((ActivityDesktopLoginBinding)this.getBinding()).etLoginUsername.getText());
            String var4 = String.valueOf(((ActivityDesktopLoginBinding)this.getBinding()).etLoginPsw.getText()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            TPSKV.INSTANCE.setLoginName(var5);
            TPSKV.INSTANCE.setPassword(var4);
            LoginViewModel var3 = this.getViewModel();
            var4 = MD5Utils.MD5(var4);
            Intrinsics.checkNotNullExpressionValue(var4, "MD5(pwd)");
            LoginViewModel.toLogin$default(var3, var5, var4, (String)null, 4, (Object)null);
         }
      } else {
         String[] var2 = this.permissionArray;
         boolean var1;
         if (var2.length == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1 ^ true) {
            PermissionUtils.checkAndRequestMorePermissions((Context)this, var2, 0);
         }

         UIExtsKt.toast((Activity)this, R.string.permission_is_empty);
      }

   }

   private static final void onResume$lambda$2() {
      AppManagerKt.clearSDCard();
      StringBuilder var0 = new StringBuilder();
      var0.append(ConstantsKt.getEnvPath());
      var0.append("/tpln/download/apps/");
      FileUtilKt.deleteFileByPath(var0.toString());
   }

   private final boolean openApp(Context var1, String var2) {
      boolean var4 = false;
      boolean var3 = var4;

      try {
         if (!LoginUtils.Companion.isApplicationAvilible((Context)this.getApplication(), var2)) {
            return var3;
         }

         LoginUtils.Companion.openAppByPackageName(var2);
      } catch (Exception var5) {
         var3 = var4;
         return var3;
      }

      var3 = true;
      return var3;
   }

   private final void showCheckSecurityDialog() {
      RemoteLoginDialog var3 = (new RemoteLoginDialog((Context)this, false, 2, (DefaultConstructorMarker)null)).setTitles(R.string.tpLogin_tips).setDes(R.string.tpLogin_tips2);
      int var1 = R.string.tpLogin_cancle;
      Function0 var2 = (Function0)null.INSTANCE;
      var3.setLeftDes(var1);
      var3.setLeftClick(var2);
      var3.setRightBtn(R.string.tpLogin_login, (Function0)(new Function0<Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            this.this$0.showCheckSecurityTypeDialog();
         }
      })).show();
   }

   private final void showCheckSecurityEmailDialog(String var1, String var2) {
      SecurityEmailCheckDialog var4 = new SecurityEmailCheckDialog((Context)this, true);
      this.securityEmailCheckDialog = var4;
      var4.setTitles(var1);
      SecurityEmailCheckDialog var5 = this.securityEmailCheckDialog;
      if (var5 != null) {
         var5.setDes(R.string.tpLogin_login_by_security_email);
      }

      var5 = this.securityEmailCheckDialog;
      if (var5 != null) {
         var5.setPhoneMd5(var2);
      }

      var5 = this.securityEmailCheckDialog;
      if (var5 != null) {
         int var3 = R.string.sure;
         Function0 var6 = (Function0)null.INSTANCE;
         var5.setLeftDes(var3);
         var5.setLeftClick(var6);
      }

      var5 = this.securityEmailCheckDialog;
      if (var5 != null) {
         var5.show();
      }

   }

   private final void showCheckSecurityPhoneDialog(String var1, String var2) {
      SecurityPhoneCheckDialog var4 = new SecurityPhoneCheckDialog((Context)this, true);
      this.securityPhoneCheckDialog = var4;
      var4.setTitles(var1);
      SecurityPhoneCheckDialog var5 = this.securityPhoneCheckDialog;
      if (var5 != null) {
         var5.setDes(R.string.tpLogin_login_by_security_phone);
      }

      var5 = this.securityPhoneCheckDialog;
      if (var5 != null) {
         var5.setPhoneMd5(var2);
      }

      var5 = this.securityPhoneCheckDialog;
      if (var5 != null) {
         int var3 = R.string.sure;
         Function0 var6 = (Function0)null.INSTANCE;
         var5.setLeftDes(var3);
         var5.setLeftClick(var6);
      }

      var5 = this.securityPhoneCheckDialog;
      if (var5 != null) {
         var5.show();
      }

   }

   private final void showCheckSecurityQuestionDialog(String var1) {
      SecurityQuestionCheckDialog var4 = new SecurityQuestionCheckDialog((Context)this, true);
      this.securityQuestionCheckDialog = var4;
      String var3 = var1;
      if (var1 == null) {
         var3 = "";
      }

      var4.setTitles(var3);
      SecurityQuestionCheckDialog var5 = this.securityQuestionCheckDialog;
      if (var5 != null) {
         var5.setDes(R.string.tpLogin_login_by_security_question);
      }

      var5 = this.securityQuestionCheckDialog;
      if (var5 != null) {
         int var2 = R.string.sure;
         Function0 var6 = (Function0)(new Function0<Unit>(this) {
            final LoginActivity this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke() {
               SecurityQuestionCheckDialog var1 = this.this$0.securityQuestionCheckDialog;
               String var2 = null;
               String var5;
               if (var1 != null) {
                  var5 = var1.getAnswer();
               } else {
                  var5 = null;
               }

               if (TextUtils.isEmpty((CharSequence)var5)) {
                  UIExtsKt.toast((Activity)this.this$0, R.string.tpLogin_question_hint);
               } else {
                  LoginViewModel var3 = this.this$0.getViewModel();
                  SecurityQuestionCheckDialog var4 = this.this$0.securityQuestionCheckDialog;
                  var5 = var2;
                  if (var4 != null) {
                     var5 = var4.getAnswer();
                  }

                  String var6 = MD5Utils.MD5(var5);
                  Intrinsics.checkNotNullExpressionValue(var6, "MD5(securityQuestionCheckDialog?.getAnswer())");
                  var2 = this.this$0.questionId;
                  var5 = var2;
                  if (var2 == null) {
                     var5 = "";
                  }

                  var3.checkQuestionAndLogin(var6, var5);
               }
            }
         });
         var5.setLeftDes(var2);
         var5.setLeftClick(var6);
      }

      var5 = this.securityQuestionCheckDialog;
      if (var5 != null) {
         var5.show();
      }

   }

   private final void showCheckSecurityTypeDialog() {
      Context var4 = (Context)this;
      LoginBean var5 = this.loginBean;
      boolean var3 = false;
      boolean var2 = var3;
      if (var5 != null) {
         var2 = var3;
         if (var5.isAllowSecurityQuestionLogin() == 0) {
            var2 = true;
         }
      }

      SecurityCheckDialog var6 = (new SecurityCheckDialog(var4, var2)).setTitles(R.string.pLogin_login_security_title);
      this.securityCheckDialog = var6;
      if (var6 != null) {
         var6.setDes(R.string.tpLogin_login_security_tips);
      }

      SecurityCheckDialog var8 = this.securityCheckDialog;
      if (var8 != null) {
         int var1 = R.string.tpLogin_login_by_code;
         Function0 var7 = (Function0)(new Function0<Unit>(this) {
            final LoginActivity this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke() {
               LoginViewModel var2 = this.this$0.getViewModel();
               Editable var1 = ((ActivityDesktopLoginBinding)this.this$0.getBinding()).etLoginUsername.getText();
               CharSequence var3;
               if (var1 != null) {
                  var3 = StringsKt.trim((CharSequence)var1);
               } else {
                  var3 = null;
               }

               var2.getCheckLoginNameGetPhone(String.valueOf(var3));
            }
         });
         var8.setLeftDes(var1);
         var8.setLeftClick(var7);
      }

      var6 = this.securityCheckDialog;
      if (var6 != null) {
         var6.setRightBtn(R.string.tpLogin_login_by_security, (Function0)(new Function0<Unit>(this) {
            final LoginActivity this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke() {
               UtilExtsKt.todo(this.this$0.questionId, (Function0)(new Function0<Unit>(this.this$0) {
                  final LoginActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke() {
                     LoginActivity var1 = this.this$0;
                     UIExtsKt.toast$default((Activity)((Activity)var1), var1.getString(R.string.tpLogin_login_no_question), 0, 2, (Object)null);
                  }
               }), (Function0)(new Function0<Unit>(this.this$0) {
                  final LoginActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke() {
                     LoginViewModel var3 = this.this$0.getViewModel();
                     String var2 = this.this$0.questionId;
                     String var1 = var2;
                     if (var2 == null) {
                        var1 = "";
                     }

                     var3.getQuestion(var1);
                  }
               }));
            }
         }));
      }

      if (!this.isFinishing()) {
         var6 = this.securityCheckDialog;
         if (var6 != null) {
            var6.show();
         }
      }

   }

   private final void showNetTestFinishDialog() {
      DeskTopCommonDialog var1 = new DeskTopCommonDialog((Context)this, this.getString(R.string.tpLogin_check_net_dialog_tip), 0, (SpannableStringBuilder)null, 0, true, false, false, (String)null, (String)null, this.getString(R.string.login_i_know), false, false, 0, 0, (String)null, this.getString(R.string.tpLogin_check_net), 64476, (DefaultConstructorMarker)null);
      var1.setClickEvent((Function0)(new Function0<Unit>(var1) {
         final DeskTopCommonDialog $dialog;

         {
            this.$dialog = var1;
         }

         public final void invoke() {
            this.$dialog.dismiss();
         }
      }));
      var1.show();
   }

   private final void showQuestionSelector(int var1) {
      if (!this.isFinishing()) {
         int var2 = this.getResources().getDimensionPixelOffset(R.dimen.dp_210);
         ViewDataBinding var3 = DataBindingUtil.inflate(this.getLayoutInflater(), R.layout.security_pop_letter_pwd_question, (ViewGroup)null, false);
         Intrinsics.checkNotNullExpressionValue(var3, "inflate(\n               …null, false\n            )");
         SecurityPopLetterPwdQuestionBinding var5 = (SecurityPopLetterPwdQuestionBinding)var3;
         PopupWindow var4 = new PopupWindow(var5.getRoot(), var1, var2, true);
         this.mPopupWindow = var4;
         var4.setBackgroundDrawable((Drawable)(new ColorDrawable()));
         var4 = this.mPopupWindow;
         if (var4 != null) {
            var4.showAsDropDown((View)((ActivityDesktopLoginBinding)this.getBinding()).rlLoginUsername, -20, 0);
         }

         ImageView var7 = ((ActivityDesktopLoginBinding)this.getBinding()).ivDown;
         var7.setRotation(var7.getRotation() + (float)180);
         var5.recyclerView.setLayoutManager((RecyclerView.LayoutManager)(new LinearLayoutManager((Context)this)));
         var5.recyclerView.setAdapter((RecyclerView.Adapter)this.getAdapter());
         this.getAdapter().setData(GsonUtil.GsonToList((String)TPS.INSTANCE.get("historyLoginName", "[]"), String.class));
         PopupWindow var6 = this.mPopupWindow;
         if (var6 != null) {
            var6.setOnDismissListener(new LoginActivity$$ExternalSyntheticLambda8(this));
         }

      }
   }

   private static final void showQuestionSelector$lambda$24(LoginActivity var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      ImageView var1 = ((ActivityDesktopLoginBinding)var0.getBinding()).ivDown;
      var1.setRotation(var1.getRotation() - (float)180);
   }

   private final void wifiSet() {
      try {
         Intent var1 = new Intent("android.settings.WIFI_SETTINGS");
         var1.addFlags(268435456);
         this.startActivity(var1);
      } catch (Exception var2) {
         UIExtsKt.toast$default((Activity)((Activity)this), this.getString(R.string.login_openwifi), 0, 2, (Object)null);
      }

   }

   public BaseViewModel bindVm() {
      return (BaseViewModel)this.getViewModel();
   }

   public final void checkMsgCodeAndLogin(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "phoneNum");
      Intrinsics.checkNotNullParameter(var2, "phoneMsgCode");
      this.getViewModel().checkMsgCodeAndLogin(var1, var2);
   }

   public final void checkMsgCodeAndLoginEmail(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "phoneNum");
      Intrinsics.checkNotNullParameter(var2, "phoneMsgCode");
      this.getViewModel().checkMsgEmailCode(var1, var2);
   }

   public final void getCode(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "phoneNum");
      Intrinsics.checkNotNullParameter(var2, "captchaVerification");
      this.getViewModel().getPhoneCode(var1, var2);
   }

   public final void getEmailCode(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "phoneNum");
      Intrinsics.checkNotNullParameter(var2, "captchaVerification");
      this.getViewModel().getEmailCode(var1, var2);
   }

   public final boolean getFromLoginOut() {
      return this.fromLoginOut;
   }

   public final void getIEng() {
      this.getViewModel().getiEng(1, AppManagerKt.getChannel());
   }

   public int getLayoutId() {
      return R.layout.activity_desktop_login;
   }

   public final String[] getPermissionArray() {
      return this.permissionArray;
   }

   public void initData() {
      TPSKV.INSTANCE.setToken("");
      MdmUtils.Companion.getINSTANCE().setHomeDisable();
      MdmUtils.Companion.getINSTANCE().setInstallNonMarketApp(true);
      this.getViewModel().contactUs();
      if (MMKVUtil.INSTANCE.canCheckTime()) {
         MMKVUtil.INSTANCE.saveTimeCheckTime();
         this.getViewModel().checkTime(String.valueOf(System.currentTimeMillis()));
         VersionUpdateManager.checkVersion$default(this.versionManager, (Context)this, (String)null, (Function1)null, 6, (Object)null);
      }

      if (AppManagerKt.getDeviceType() == PadType.I5NORMAL) {
         loadThemeResource$default(this, false, 1, (Object)null);
      } else {
         ThemeResourceManager.INSTANCE.open(false);
      }

   }

   public void initObserve() {
      LiveData var2 = this.getViewModel().getUserData();
      LifecycleOwner var1 = (LifecycleOwner)this;
      var2.observe(var1, new LoginActivity$$ExternalSyntheticLambda4((Function1)(new Function1<Result<? extends LoginBean>, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<LoginBean> var1) {
            if (var1 instanceof Result.Success) {
               this.this$0.loginBean = (LoginBean)((Result.Success)var1).getData();
               UtilExtsKt.todo(this.this$0.loginBean, (Function0)(new Function0<Unit>(this.this$0) {
                  final LoginActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke() {
                     LoginActivity var1 = this.this$0;
                     UIExtsKt.toast$default((Activity)((Activity)var1), var1.getString(R.string.tpLogin_error), 0, 2, (Object)null);
                  }
               }), (Function0)(new Function0<Unit>(this.this$0, var1) {
                  final Result<LoginBean> $it;
                  final LoginActivity this$0;

                  {
                     this.this$0 = var1;
                     this.$it = var2;
                  }

                  public final void invoke() {
                     LoginBean var8;
                     StringBuilder var9;
                     String var15;
                     label219: {
                        var8 = this.this$0.loginBean;
                        var9 = null;
                        if (var8 != null) {
                           TokenInfoBean var14 = var8.getTokenVo();
                           if (var14 != null) {
                              var15 = var14.getAccessToken();
                              break label219;
                           }
                        }

                        var15 = null;
                     }

                     boolean var7 = TextUtils.isEmpty((CharSequence)var15);
                     boolean var4 = false;
                     byte var3 = 0;
                     LoginActivity var16;
                     if (var7) {
                        var16 = this.this$0;
                        UIExtsKt.toast$default((Activity)((Activity)var16), var16.getString(R.string.tpLogin_error), 0, 2, (Object)null);
                     } else {
                        LoginUtils.Companion var10;
                        LoginBean var11;
                        label212: {
                           var10 = LoginUtils.Companion;
                           var11 = this.this$0.loginBean;
                           Editable var18 = ((ActivityDesktopLoginBinding)this.this$0.getBinding()).etLoginUsername.getText();
                           if (var18 != null) {
                              CharSequence var20 = StringsKt.trim((CharSequence)var18);
                              if (var20 != null) {
                                 var15 = var20.toString();
                                 break label212;
                              }
                           }

                           var15 = null;
                        }

                        int var1;
                        TPSKV var26;
                        label207: {
                           var10.saveUserInfo(var11, true, var15, StringsKt.trim((CharSequence)String.valueOf(((ActivityDesktopLoginBinding)this.this$0.getBinding()).etLoginPsw.getText())).toString());
                           var26 = TPSKV.INSTANCE;
                           LoginBean var21 = this.this$0.loginBean;
                           if (var21 != null) {
                              Integer var22 = var21.getRegisterSource();
                              if (var22 != null) {
                                 var1 = var22;
                                 break label207;
                              }
                           }

                           var1 = -1;
                        }

                        boolean var13;
                        Integer var29;
                        label202: {
                           var26.setRegisterSource(var1);
                           LoginUtils.Companion.sendEyeProtestBroadcast();
                           var8 = this.this$0.loginBean;
                           if (var8 != null) {
                              var29 = var8.isSelectedVersion();
                              if (var29 != null && var29 == 0) {
                                 var13 = true;
                                 break label202;
                              }
                           }

                           var13 = false;
                        }

                        if (var13) {
                           label194: {
                              var8 = this.this$0.loginBean;
                              if (var8 != null) {
                                 var29 = var8.getRegisterSource();
                                 if (var29 != null && var29 == 2) {
                                    var13 = true;
                                    break label194;
                                 }
                              }

                              var13 = false;
                           }

                           if (var13) {
                              VersionSetActivity.Companion var30 = VersionSetActivity.Companion;
                              var16 = this.this$0;
                              Activity var27 = (Activity)var16;
                              LoginBean var12 = var16.loginBean;
                              ArrayList var36 = var9;
                              if (var12 != null) {
                                 var36 = var12.getRegionalVersionList();
                              }

                              var30.start(var27, var36);
                              return;
                           }
                        }

                        label186: {
                           UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Success)this.$it).getMessage(), 0, 2, (Object)null);
                           var8 = this.this$0.loginBean;
                           if (var8 != null) {
                              var29 = var8.getRegisterSource();
                              if (var29 != null && var29 == 1) {
                                 var13 = true;
                                 break label186;
                              }
                           }

                           var13 = false;
                        }

                        boolean var2 = var4;
                        if (var13) {
                           TPSKV var23 = TPSKV.INSTANCE;
                           var9 = new StringBuilder();
                           var8 = this.this$0.loginBean;
                           Long var34;
                           if (var8 != null) {
                              var34 = var8.getStudentId();
                           } else {
                              var34 = null;
                           }

                           var9.append(var34);
                           var9.append("languageType");
                           int var6 = var23.getUserSetLanguage(var9.toString());
                           LanguageType var35;
                           if (var6 != 0) {
                              label224: {
                                 LanguageType[] var17 = LanguageType.values();
                                 int var5 = var17.length;

                                 for(var1 = 0; var1 < var5; ++var1) {
                                    var35 = var17[var1];
                                    if (var35.getValue() == var6) {
                                       var2 = true;
                                    } else {
                                       var2 = false;
                                    }

                                    if (var2) {
                                       break label224;
                                    }
                                 }

                                 var35 = null;
                              }
                           } else {
                              label226: {
                                 var8 = this.this$0.loginBean;
                                 if (var8 != null) {
                                    var15 = var8.getCountryCode();
                                 } else {
                                    var15 = null;
                                 }

                                 label233: {
                                    if (var15 != null) {
                                       var1 = var15.hashCode();
                                       if (var1 != 2155) {
                                          if (var1 != 2307) {
                                             if (var1 != 2374) {
                                                if (var1 != 2466) {
                                                   label154: {
                                                      if (var1 != 2476) {
                                                         if (var1 != 2644) {
                                                            if (var1 == 2676) {
                                                               if (var15.equals("TH")) {
                                                                  var35 = LanguageType.TH;
                                                                  break label226;
                                                               }
                                                               break label154;
                                                            }

                                                            if (var1 == 2691) {
                                                               if (var15.equals("TW")) {
                                                                  var35 = LanguageType.TRADITIONAL_CHINESE;
                                                                  break label226;
                                                               }
                                                               break label154;
                                                            }

                                                            if (var1 != 2718 || !var15.equals("US")) {
                                                               break label154;
                                                            }
                                                         } else if (!var15.equals("SG")) {
                                                            break label154;
                                                         }
                                                      } else if (!var15.equals("MY")) {
                                                         break label154;
                                                      }

                                                      var35 = LanguageType.US;
                                                      break label226;
                                                   }
                                                } else if (var15.equals("MO")) {
                                                   break label233;
                                                }
                                             } else if (var15.equals("JP")) {
                                                var35 = LanguageType.JAPAN;
                                                break label226;
                                             }
                                          } else if (var15.equals("HK")) {
                                             break label233;
                                          }
                                       } else if (var15.equals("CN")) {
                                          var35 = LanguageType.SIMPLIFIED_CHINESE;
                                          break label226;
                                       }
                                    }

                                    var35 = LanguageType.US;
                                    break label226;
                                 }

                                 var35 = LanguageType.HK;
                              }
                           }

                           String var19;
                           if (var35 != null) {
                              var19 = var35.getSimpleName();
                           } else {
                              var19 = null;
                           }

                           TPS var24 = TPS.INSTANCE;
                           String var25 = "";
                           var2 = var4;
                           if (!Intrinsics.areEqual(var19, var24.get("language_country", ""))) {
                              var24 = TPS.INSTANCE;
                              var19 = var25;
                              if (var35 != null) {
                                 var19 = var35.getSimpleName();
                                 if (var19 == null) {
                                    var19 = var25;
                                 }
                              }

                              var24.set("language_country", var19);
                              TPSKV var31 = TPSKV.INSTANCE;
                              if (var35 != null) {
                                 var1 = var35.getValue();
                              } else {
                                 var1 = 0;
                              }

                              var31.setToLanguageSetType(var1);
                              var23 = TPSKV.INSTANCE;
                              StringBuilder var28 = new StringBuilder();
                              LoginBean var32 = this.this$0.loginBean;
                              Long var33;
                              if (var32 != null) {
                                 var33 = var32.getStudentId();
                              } else {
                                 var33 = null;
                              }

                              var28.append(var33);
                              var28.append("languageType");
                              var19 = var28.toString();
                              var1 = var3;
                              if (var35 != null) {
                                 var1 = var35.getValue();
                              }

                              var23.setUserSetLanguage(var19, var1);
                              var2 = true;
                           }
                        }

                        this.this$0.loginFunctionByLoginUser();
                        if (var2) {
                           BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                              int label;

                              public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                 return (Continuation)(new <anonymous constructor>(var2));
                              }

                              public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                 return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                              }

                              public final Object invokeSuspend(Object var1) {
                                 Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 int var2 = this.label;
                                 if (var2 != 0) {
                                    if (var2 != 1) {
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    ResultKt.throwOnFailure(var1);
                                 } else {
                                    ResultKt.throwOnFailure(var1);
                                    List var4 = StringsKt.split$default((CharSequence)TPS.INSTANCE.get("language_country", ""), new String[]{"_"}, false, 0, 6, (Object)null);
                                    MdmUtils var6 = MdmUtils.Companion.getINSTANCE();
                                    String var3 = (String)CollectionsKt.getOrNull(var4, 0);
                                    String var7 = var3;
                                    if (var3 == null) {
                                       var7 = "zh";
                                    }

                                    String var9 = (String)CollectionsKt.getOrNull(var4, 1);
                                    var3 = var9;
                                    if (var9 == null) {
                                       var3 = "CN";
                                    }

                                    Locale var10 = new Locale(var7, var3);
                                    Continuation var8 = (Continuation)this;
                                    this.label = 1;
                                    if (var6.updateSystemLocale(var10, var8) == var5) {
                                       return var5;
                                    }
                                 }

                                 LanguageUtilKt.updateApplication();
                                 return Unit.INSTANCE;
                              }
                           }), 2, (Object)null);
                        }
                     }

                  }
               }));
            } else if (var1 instanceof Result.Error) {
               LoginActivity var10 = this.this$0;
               Result.Error var13 = (Result.Error)var1;
               var10.loginBean = (LoginBean)var13.getData();
               long var4 = var13.getCode();
               boolean var3 = true;
               boolean var2;
               if (var4 != 2040L && var4 != 3004L) {
                  var2 = false;
               } else {
                  var2 = true;
               }

               LoginActivity var12 = null;
               LoginBean var11 = null;
               if (var2) {
                  UIExtsKt.toast$default((Activity)((Activity)this.this$0), var13.getMessage(), 0, 2, (Object)null);
               } else {
                  String var17 = "";
                  String var21;
                  if (var4 == 2010L) {
                     UIExtsKt.toast$default((Activity)((Activity)this.this$0), var13.getMessage(), 0, 2, (Object)null);
                     this.this$0.getViewModel().setLiveData("state_livedata_key", new Result.Success((Object)null, (String)null, 3, (DefaultConstructorMarker)null));
                     if (this.this$0.loginBean != null) {
                        var12 = this.this$0;
                        LoginUtils.Companion var26 = LoginUtils.Companion;
                        LoginBean var14 = var12.loginBean;
                        Editable var15 = ((ActivityDesktopLoginBinding)var12.getBinding()).etLoginUsername.getText();
                        var21 = var11;
                        if (var15 != null) {
                           Intrinsics.checkNotNullExpressionValue(var15, "text");
                           CharSequence var32 = StringsKt.trim((CharSequence)var15);
                           var21 = var11;
                           if (var32 != null) {
                              var21 = var32.toString();
                           }
                        }

                        var26.saveUserInfo(var14, false, var21, StringsKt.trim((CharSequence)String.valueOf(((ActivityDesktopLoginBinding)var12.getBinding()).etLoginPsw.getText())).toString());
                        var11 = var12.loginBean;
                        var21 = var17;
                        if (var11 != null) {
                           var21 = var11.getQuestionId();
                           if (var21 == null) {
                              var21 = var17;
                           }
                        }

                        var12.questionId = var21;
                        LoginBean var18 = var12.loginBean;
                        if (var18 != null && var18.getLoginAnswerStatus() == 0) {
                           var2 = true;
                        } else {
                           var2 = false;
                        }

                        if (var2) {
                           var18 = var12.loginBean;
                           if (var18 != null && var18.isAllowSecurityQuestionLogin() == 1) {
                              var2 = var3;
                           } else {
                              var2 = false;
                           }

                           if (var2) {
                              var12.showSecuritySetDialog();
                              return;
                           }
                        }

                        var12.showCheckSecurityDialog();
                     }
                  } else if (var4 == 2030L) {
                     if (var13.getData() != null) {
                        LoginBean var25 = (LoginBean)var13.getData();
                        if (var25 != null) {
                           List var27 = var25.getRenewalPopUpInfo();
                           if (var27 != null) {
                              LoginActivity var30 = this.this$0;
                              Iterable var33 = (Iterable)var27;
                              Iterator var22 = var33.iterator();

                              RenewalPopUpInfoBean var16;
                              Object var28;
                              do {
                                 if (!var22.hasNext()) {
                                    var28 = null;
                                    break;
                                 }

                                 var28 = var22.next();
                                 var16 = (RenewalPopUpInfoBean)var28;
                                 if (!Intrinsics.areEqual(var16.getProductPower(), "1") && !Intrinsics.areEqual(var16.getProductPower(), "109")) {
                                    var2 = false;
                                 } else {
                                    var2 = true;
                                 }
                              } while(!var2);

                              var16 = (RenewalPopUpInfoBean)var28;
                              long var8 = -1L;
                              String var23;
                              if (var16 != null) {
                                 var23 = var16.getSubjectName();
                                 var21 = var23;
                                 if (var23 == null) {
                                    var21 = "";
                                 }

                                 var23 = var16.getExpireTime();
                                 if (var23 != null) {
                                    var4 = var30.calculateDaysDifference(new Date(), DateUtil.INSTANCE.getDateByFormat(var23, "yyyy-MM-dd HH:mm:ss"));
                                 } else {
                                    var4 = -1L;
                                 }
                              } else {
                                 var21 = "";
                                 var4 = -1L;
                              }

                              Iterator var34 = var33.iterator();

                              Object var24;
                              do {
                                 if (!var34.hasNext()) {
                                    var24 = null;
                                    break;
                                 }

                                 var24 = var34.next();
                              } while(!Intrinsics.areEqual(((RenewalPopUpInfoBean)var24).getProductPower(), "2"));

                              RenewalPopUpInfoBean var35 = (RenewalPopUpInfoBean)var24;
                              var23 = var17;
                              long var6 = var8;
                              if (var35 != null) {
                                 var23 = var35.getSubjectName();
                                 if (var23 != null) {
                                    var17 = var23;
                                 }

                                 String var36 = var35.getExpireTime();
                                 var23 = var17;
                                 var6 = var8;
                                 if (var36 != null) {
                                    var6 = var30.calculateDaysDifference(new Date(), DateUtil.INSTANCE.getDateByFormat(var36, "yyyy-MM-dd HH:mm:ss"));
                                    var23 = var17;
                                 }
                              }

                              if (0L <= var4 && var4 < 8L) {
                                 var2 = true;
                              } else {
                                 var2 = false;
                              }

                              if (!var2) {
                                 if (0L <= var6 && var6 < 8L) {
                                    var2 = true;
                                 } else {
                                    var2 = false;
                                 }

                                 if (!var2) {
                                    UIExtsKt.toast$default((Activity)((Activity)var30), var13.getMessage(), 0, 2, (Object)null);
                                    return;
                                 }
                              }

                              PayRenewalDialog var31 = new PayRenewalDialog((Context)var30);
                              int var19 = (int)var4;
                              int var20 = (int)var6;
                              LoginBean var29 = (LoginBean)var13.getData();
                              var17 = var12;
                              if (var29 != null) {
                                 var17 = var29.getEnglishParentQrCodeUrl();
                              }

                              var31.buildExpiredQrCode(var21, var19, var23, var20, var17).show();
                           }
                        }
                     } else {
                        UIExtsKt.toast$default((Activity)((Activity)this.this$0), var13.getMessage(), 0, 2, (Object)null);
                     }
                  } else if (var4 == 2001L) {
                     this.this$0.getMBlockPuzzleDialog().show();
                     this.this$0.getMBlockPuzzleDialog().setOnResultsListener((BlockPuzzleDialog.OnResultsListener)(new BlockPuzzleDialog.OnResultsListener(this.this$0) {
                        final LoginActivity this$0;

                        {
                           this.this$0 = var1;
                        }

                        public void onResultsClick(String var1) {
                           Intrinsics.checkNotNullParameter(var1, "result");
                           this.this$0.getMBlockPuzzleDialog().refresh();
                           this.this$0.getMBlockPuzzleDialog().dismiss();
                           String var3 = String.valueOf(((ActivityDesktopLoginBinding)this.this$0.getBinding()).etLoginUsername.getText());
                           String var4 = String.valueOf(((ActivityDesktopLoginBinding)this.this$0.getBinding()).etLoginPsw.getText()).toLowerCase(Locale.ROOT);
                           Intrinsics.checkNotNullExpressionValue(var4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                           LoginViewModel var2 = this.this$0.getViewModel();
                           var4 = MD5Utils.MD5(var4);
                           Intrinsics.checkNotNullExpressionValue(var4, "MD5(pwd)");
                           var2.toLogin(var3, var4, var1);
                        }
                     }));
                  } else {
                     UIExtsKt.toast$default((Activity)((Activity)this.this$0), var13.getMessage(), 0, 2, (Object)null);
                  }
               }
            }

         }
      })));
      this.getViewModel().getQuestion().observe(var1, new LoginActivity$$ExternalSyntheticLambda11((Function1)(new Function1<Result<? extends SecurityQuestionBean>, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<SecurityQuestionBean> var1) {
            boolean var2 = var1 instanceof Result.Success;
            Object var3 = null;
            if (var2) {
               SecurityCheckDialog var4 = this.this$0.securityCheckDialog;
               if (var4 != null) {
                  var4.dismiss();
               }

               LoginActivity var8 = this.this$0;
               SecurityQuestionBean var5 = (SecurityQuestionBean)((Result.Success)var1).getData();
               String var6 = (String)var3;
               if (var5 != null) {
                  var6 = var5.getQuestion();
               }

               var8.showCheckSecurityQuestionDialog(var6);
            } else if (var1 instanceof Result.Error) {
               LoginActivity var7 = this.this$0;
               UIExtsKt.toast$default((Activity)((Activity)var7), var7.getString(R.string.tpLogin_login_no_question), 0, 2, (Object)null);
            }

         }
      })));
      this.getViewModel().checkQuestionAndLogin().observe(var1, new LoginActivity$$ExternalSyntheticLambda3((Function1)(new Function1<Result<? extends SecurityQuestionBean>, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<SecurityQuestionBean> var1) {
            if (var1 instanceof Result.Success) {
               UIExtsKt.toast((Activity)((Activity)this.this$0), ((Result.Success)var1).getMessage(), 17);
               SecurityQuestionCheckDialog var2 = this.this$0.securityQuestionCheckDialog;
               if (var2 != null) {
                  var2.dismiss();
               }

               this.this$0.loginUser();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 17);
            }

         }
      })));
      this.getViewModel().checkMsgCodeAndLogin().observe(var1, new LoginActivity$$ExternalSyntheticLambda12((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            if (var1 instanceof Result.Success) {
               UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Success)var1).getMessage(), 0, 2, (Object)null);
               SecurityEmailCheckDialog var2 = this.this$0.securityEmailCheckDialog;
               if (var2 != null) {
                  var2.dismiss();
               }

               SecurityPhoneCheckDialog var3 = this.this$0.securityPhoneCheckDialog;
               if (var3 != null) {
                  var3.dismiss();
               }

               this.this$0.loginUser();
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
      this.getViewModel().getEnglishPowerLiveData().observe(var1, new LoginActivity$$ExternalSyntheticLambda14((Function1)(new Function1<Result<? extends DesktopPowerEntity>, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<DesktopPowerEntity> var1) {
            if (var1 instanceof Result.Success) {
               DesktopPowerEntity var5 = (DesktopPowerEntity)((Result.Success)var1).getData();
               if (var5 != null) {
                  LoginActivity var3 = this.this$0;
                  if (Intrinsics.areEqual("3", var5.getPrimary()) || Intrinsics.areEqual("1", var5.getPrimary()) || Intrinsics.areEqual("2", var5.getPrimary())) {
                     ApplicationItem var4 = new ApplicationItem();
                     var4.setCheckCode(var5.getCheckCode());
                     var4.setDownloadLink(var5.getDownloadLink());
                     String var2 = var5.getAppName();
                     String var9 = var2;
                     if (var2 == null) {
                        var9 = "";
                     }

                     var4.setAppName(var9);
                     var4.setVersionInfo(var5.getVersionInfo());
                     var4.setVersionName(var5.getVersionName());
                     var4.setAppIconLink(var5.getAppIconLink());
                     if (var5.getVersionCode() != null) {
                        label58: {
                           label57: {
                              boolean var10001;
                              try {
                                 var2 = var5.getVersionCode();
                              } catch (Exception var8) {
                                 var10001 = false;
                                 break label57;
                              }

                              Object var10 = var2;
                              if (var2 == null) {
                                 try {
                                    var10 = 0;
                                 } catch (Exception var7) {
                                    var10001 = false;
                                    break label57;
                                 }
                              }

                              try {
                                 Intrinsics.checkNotNull(var10, "null cannot be cast to non-null type kotlin.Int");
                                 var4.setVersionCode((Integer)var10);
                                 break label58;
                              } catch (Exception var6) {
                                 var10001 = false;
                              }
                           }

                           var4.setVersionCode(0);
                        }
                     }

                     var3.manager.downApplication((Context)var3, var4);
                  }
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast((Activity)this.this$0, R.string.get_power_error);
            }

         }
      })));
      this.getViewModel().getUserPhone().observe(var1, new LoginActivity$$ExternalSyntheticLambda9((Function1)(new Function1<Result<? extends SecurityPhoneInfo>, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<SecurityPhoneInfo> var1) {
            if (var1 instanceof Result.Success) {
               SecurityCheckDialog var3 = this.this$0.securityCheckDialog;
               if (var3 != null) {
                  var3.dismiss();
               }

               boolean var2 = AppManagerKt.isInternationChannel();
               String var9 = "";
               String var4;
               Result.Success var5;
               LoginActivity var6;
               SecurityPhoneInfo var7;
               String var8;
               SecurityPhoneInfo var10;
               if (var2) {
                  var5 = (Result.Success)var1;
                  var7 = (SecurityPhoneInfo)var5.getData();
                  if (var7 != null) {
                     var8 = var7.getEmail();
                  } else {
                     var8 = null;
                  }

                  if (!TextUtils.isEmpty((CharSequence)var8)) {
                     var7 = (SecurityPhoneInfo)var5.getData();
                     if (var7 != null) {
                        var8 = var7.getEmailMd5();
                     } else {
                        var8 = null;
                     }

                     if (!TextUtils.isEmpty((CharSequence)var8)) {
                        label78: {
                           var6 = this.this$0;
                           var7 = (SecurityPhoneInfo)var5.getData();
                           if (var7 != null) {
                              var4 = var7.getEmail();
                              var8 = var4;
                              if (var4 != null) {
                                 break label78;
                              }
                           }

                           var8 = "";
                        }

                        var10 = (SecurityPhoneInfo)var5.getData();
                        var4 = var9;
                        if (var10 != null) {
                           var4 = var10.getEmailMd5();
                           if (var4 == null) {
                              var4 = var9;
                           }
                        }

                        var6.showCheckSecurityEmailDialog(var8, var4);
                        return;
                     }
                  }

                  var7 = (SecurityPhoneInfo)var5.getData();
                  if (var7 != null) {
                     var8 = var7.getPhoneNumber();
                  } else {
                     var8 = null;
                  }

                  if (!TextUtils.isEmpty((CharSequence)var8)) {
                     var7 = (SecurityPhoneInfo)var5.getData();
                     if (var7 != null) {
                        var8 = var7.getPhoneMd5();
                     } else {
                        var8 = null;
                     }

                     if (!TextUtils.isEmpty((CharSequence)var8)) {
                        label83: {
                           var6 = this.this$0;
                           var7 = (SecurityPhoneInfo)var5.getData();
                           if (var7 != null) {
                              var4 = var7.getPhoneNumber();
                              var8 = var4;
                              if (var4 != null) {
                                 break label83;
                              }
                           }

                           var8 = "";
                        }

                        var10 = (SecurityPhoneInfo)var5.getData();
                        var4 = var9;
                        if (var10 != null) {
                           var4 = var10.getPhoneMd5();
                           if (var4 == null) {
                              var4 = var9;
                           }
                        }

                        var6.showCheckSecurityPhoneDialog(var8, var4);
                        return;
                     }
                  }

                  UIExtsKt.toast$default((Activity)((Activity)this.this$0), var5.getMessage(), 0, 2, (Object)null);
               } else {
                  var5 = (Result.Success)var1;
                  var7 = (SecurityPhoneInfo)var5.getData();
                  if (var7 != null) {
                     var8 = var7.getPhoneNumber();
                  } else {
                     var8 = null;
                  }

                  if (!TextUtils.isEmpty((CharSequence)var8)) {
                     var7 = (SecurityPhoneInfo)var5.getData();
                     if (var7 != null) {
                        var8 = var7.getPhoneMd5();
                     } else {
                        var8 = null;
                     }

                     if (!TextUtils.isEmpty((CharSequence)var8)) {
                        label88: {
                           var6 = this.this$0;
                           var7 = (SecurityPhoneInfo)var5.getData();
                           if (var7 != null) {
                              var4 = var7.getPhoneNumber();
                              var8 = var4;
                              if (var4 != null) {
                                 break label88;
                              }
                           }

                           var8 = "";
                        }

                        var10 = (SecurityPhoneInfo)var5.getData();
                        var4 = var9;
                        if (var10 != null) {
                           var4 = var10.getPhoneMd5();
                           if (var4 == null) {
                              var4 = var9;
                           }
                        }

                        var6.showCheckSecurityPhoneDialog(var8, var4);
                        return;
                     }
                  }

                  UIExtsKt.toast$default((Activity)((Activity)this.this$0), var5.getMessage(), 0, 2, (Object)null);
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
      this.getViewModel().getPhoneCode().observe(var1, new LoginActivity$$ExternalSyntheticLambda10((Function1)(new Function1<Result<? extends Void>, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<Void> var1) {
            if (var1 instanceof Result.Success) {
               if (this.this$0.securityEmailCheckDialog != null) {
                  SecurityEmailCheckDialog var2 = this.this$0.securityEmailCheckDialog;
                  if (var2 != null) {
                     var2.getPhoneCodeSuccess();
                  }
               } else {
                  SecurityPhoneCheckDialog var3 = this.this$0.securityPhoneCheckDialog;
                  if (var3 != null) {
                     var3.getPhoneCodeSuccess();
                  }
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast$default((Activity)((Activity)this.this$0), ((Result.Error)var1).getMessage(), 0, 2, (Object)null);
            }

         }
      })));
      BaseViewModel var3 = (BaseViewModel)this.getViewModel();
      if (var3.getMData().get("key_contact_us") != null) {
         var3.getMData().remove("key_contact_us");
      }

      MutableLiveData var4 = new MutableLiveData();
      ((Map)var3.getMData()).put("key_contact_us", var4);
      var4.observe(var1, new LoginActivity$$ExternalSyntheticLambda1((Function1)(new Function1<ContactUs, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ContactUs var1) {
            this.this$0.contactUsBean = var1;
         }
      })));
      this.getViewModel().getCheckTimeResponse().observe(var1, new LoginActivity$$ExternalSyntheticLambda13((Function1)null.INSTANCE));
      this.getViewModel().getiEngResponse().observe(var1, new LoginActivity$$ExternalSyntheticLambda2((Function1)(new Function1<Result<? extends EditionVO>, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Result<EditionVO> var1) {
            if (var1 instanceof Result.Success) {
               EditionVO var5 = (EditionVO)((Result.Success)var1).getData();
               if (var5 != null) {
                  LoginActivity var4 = this.this$0;
                  ApplicationItem var3 = new ApplicationItem();
                  var3.setCheckCode(var5.getCheckCode());
                  var3.setDownloadLink(var5.getDownloadLink());
                  var3.setVersionInfo(var5.getVersionInfo());
                  String var2 = var5.getAppName();
                  String var7 = var2;
                  if (var2 == null) {
                     var7 = "";
                  }

                  var3.setAppName(var7);
                  var3.setVersionName(var5.getVersionName());
                  var3.setAppIconLink(var5.getAppIconLink());
                  if (var5.getVersionCode() != null) {
                     try {
                        var3.setVersionCode(Integer.parseInt(var5.getVersionCode()));
                     } catch (Exception var6) {
                        var3.setVersionCode(0);
                     }
                  }

                  var4.manager.downApplication((Context)var4, var3);
               }
            } else if (var1 instanceof Result.Error) {
               UIExtsKt.toast((Activity)this.this$0, R.string.get_power_error);
            }

         }
      })));
   }

   public void initView() {
      super.initView();
      this.initUserName();
      ActivityDesktopLoginBinding var1 = (ActivityDesktopLoginBinding)this.getBinding();
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getString(R.string.version));
      var2.append(AppManagerKt.getMetaDataByString("COMPANYVERSIONNAME"));
      String var3 = var2.toString();
      var1.tvVersion.setText((CharSequence)var3);
      var1.setLoginViewModel(this.getViewModel());
      ViewKt.clickDelay$default((View)var1.btnLogin, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (!this.this$0.loadThemeResourceState) {
               this.this$0.loadThemeResource(false);
            }

            this.this$0.loginUser();
         }
      })), 0, 0, false, 14, (Object)null);
      var1.ivPswVisible.setTag(false);
      var1.etLoginPsw.setInputType(129);
      ViewKt.clickDelay$default((View)var1.ivDown, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            LoginActivity var2 = this.this$0;
            var2.showQuestionSelector(((ActivityDesktopLoginBinding)var2.getBinding()).rlLoginUsername.getWidth() + 40);
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivPswVisible, (Function1)((Function1)(new Function1<ImageView, Unit>(this, var1) {
         final ActivityDesktopLoginBinding $this_run;
         final LoginActivity this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            boolean var4 = this.this$0.getFromLoginOut();
            byte var3 = 0;
            if (var4) {
               this.$this_run.etLoginPsw.setText((CharSequence)"");
               this.this$0.setFromLoginOut(false);
            } else {
               Object var6 = this.$this_run.ivPswVisible.getTag();
               Intrinsics.checkNotNull(var6, "null cannot be cast to non-null type kotlin.Boolean");
               if ((Boolean)var6) {
                  this.$this_run.ivPswVisible.setTag(false);
                  this.$this_run.ivPswVisible.setImageResource(R.mipmap.login_psw_invisible);
                  var1 = this.$this_run.ivPswVisible;
                  Intrinsics.checkNotNullExpressionValue(var1, "ivPswVisible");
                  ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_psw_invisible", false, false, 6, (Object)null);
                  this.$this_run.etLoginPsw.setInputType(129);
               } else {
                  this.$this_run.ivPswVisible.setTag(true);
                  this.$this_run.ivPswVisible.setImageResource(R.mipmap.login_psw_visible);
                  var1 = this.$this_run.ivPswVisible;
                  Intrinsics.checkNotNullExpressionValue(var1, "ivPswVisible");
                  ThemeExpandKt.setViewThemeIcon$default((View)var1, "theme_login_icon_psw_visible", false, false, 6, (Object)null);
                  this.$this_run.etLoginPsw.setInputType(1);
               }

               EditTextWithSouGouInput var7 = this.$this_run.etLoginPsw;
               Editable var5 = this.$this_run.etLoginPsw.getText();
               int var2 = var3;
               if (var5 != null) {
                  String var8 = var5.toString();
                  var2 = var3;
                  if (var8 != null) {
                     var2 = var8.length();
                  }
               }

               var7.setSelection(var2);
            }
         }
      })), 0, 0, false, 14, (Object)null);
      var1.ivLoginNameClear.setOnClickListener(new LoginActivity$$ExternalSyntheticLambda6(var1));
      var1.ivLoginPswClear.setOnClickListener(new LoginActivity$$ExternalSyntheticLambda7(var1));
      var1.etLoginUsername.setOnTextChangedListener((EditTextWithSouGouInput.OnTextChangeListener)(new EditTextWithSouGouInput.OnTextChangeListener(this, var1) {
         final ActivityDesktopLoginBinding $this_run;
         final LoginActivity this$0;

         {
            this.this$0 = var1;
            this.$this_run = var2;
         }

         public void afterTextChanged(Editable var1) {
            int var2;
            label17: {
               Intrinsics.checkNotNullParameter(var1, "s");
               var1 = ((ActivityDesktopLoginBinding)this.this$0.getBinding()).etLoginUsername.getText();
               if (var1 != null) {
                  String var3 = var1.toString();
                  if (var3 != null) {
                     var2 = var3.length();
                     break label17;
                  }
               }

               var2 = 0;
            }

            if (var2 != 0) {
               this.$this_run.ivLoginNameClear.setVisibility(0);
            } else {
               this.$this_run.ivLoginNameClear.setVisibility(8);
            }

         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }
      }));
      var1.etLoginPsw.addTextChangedListener((TextWatcher)(new TextWatcher(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public void afterTextChanged(Editable var1) {
            Intrinsics.checkNotNullParameter(var1, "s");
            if (var1.length() != 0) {
               ((ActivityDesktopLoginBinding)this.this$0.getBinding()).ivLoginPswClear.setVisibility(0);
            } else {
               ((ActivityDesktopLoginBinding)this.this$0.getBinding()).ivLoginPswClear.setVisibility(8);
            }

         }

         public void beforeTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }

         public void onTextChanged(CharSequence var1, int var2, int var3, int var4) {
            Intrinsics.checkNotNullParameter(var1, "s");
         }
      }));
      ViewKt.clickDelay$default((View)var1.tvLoginForgetPsw, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            TPSKV var2;
            String var5;
            label12: {
               Intrinsics.checkNotNullParameter(var1, "it");
               var2 = TPSKV.INSTANCE;
               Editable var3 = ((ActivityDesktopLoginBinding)this.this$0.getBinding()).etLoginUsername.getText();
               if (var3 != null) {
                  CharSequence var4 = StringsKt.trim((CharSequence)var3);
                  if (var4 != null) {
                     var5 = var4.toString();
                     break label12;
                  }
               }

               var5 = null;
            }

            var2.setLoginName(var5);
            ActivityKt.open$default((Activity)this.this$0, ForgetPassWordActivity.class, (Intent)null, 2, (Object)null);
         }
      })), 0, 0, false, 14, (Object)null);
      ViewKt.clickDelay$default((View)var1.ivLoginNetSetting, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.wifiSet();
         }
      })), 0, 0, false, 14, (Object)null);
      if (LoginUtils.Companion.isShowOnLineHelp() || AppManagerKt.isInternationChannel()) {
         LinearLayout var4 = var1.contactUs;
         Intrinsics.checkNotNullExpressionValue(var4, "contactUs");
         ViewKt.gone((View)var4);
      }

      var1.contactUs.setOnClickListener(new LoginActivity$$ExternalSyntheticLambda0(this));
      ViewKt.clickDelay$default((View)var1.tvVersion, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            LoginActivity var2 = this.this$0;
            var2.clickCount = var2.clickCount + 1;
            if (this.this$0.clickCount > 4) {
               this.this$0.clickCount = 0;
               Intent var3 = new Intent();
               var3.setClass((Context)this.this$0, InteriorEntranceActivity.class);
               this.this$0.startActivity(var3);
            }

         }
      })), 0, 0, false, 12, (Object)null);
      ViewKt.clickDelay$default((View)var1.tvLoginNetCheck, (Function1)((Function1)(new Function1<TextView, Unit>(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(TextView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (!NetDetectionUtilKt.isFinishUpload()) {
               UIExtsKt.toast((Activity)this.this$0, R.string.tpLogin_checking_net_tip);
            } else {
               this.this$0.showNetTestFinishDialog();
               NetDetectionUtilKt.netDetectionTask(NetworkExtsKt.getDomain("user"), true, (Map)(new HashMap()), (TaskCallBack)(new TaskCallBack() {
                  public void onFailed(Exception var1) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("登录页测试网络结束， ");
                     String var3;
                     if (var1 != null) {
                        var3 = var1.getMessage();
                     } else {
                        var3 = null;
                     }

                     var2.append(var3);
                     L.e(var2.toString());
                  }

                  public void onFinish(String var1) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("登录页测试网络结束， ");
                     var2.append(var1);
                     L.e(var2.toString());
                  }

                  public void onGetOSSTokenStatus(Boolean var1) {
                  }

                  public void onUpdated(String var1) {
                     StringBuilder var2 = new StringBuilder();
                     var2.append("登录页测试网络， ");
                     var2.append(var1);
                     L.e(var2.toString());
                  }

                  public void onUploadStatus(Boolean var1) {
                  }
               }));
            }
         }
      })), 0, 0, false, 14, (Object)null);
      this.applyTheme();
   }

   public void onBackPressed() {
   }

   protected void onCreate(Bundle var1) {
      super.onCreate(var1);
      if (ActivityCompat.checkSelfPermission(this.getApplicationContext(), "android.permission.READ_EXTERNAL_STORAGE") != 0 || ActivityCompat.checkSelfPermission(this.getApplicationContext(), "android.permission.READ_PHONE_STATE") != 0) {
         BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
            int label;
            final LoginActivity this$0;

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
                  Continuation var4 = (Continuation)this;
                  this.label = 1;
                  if (DelayKt.delay(1000L, var4) == var3) {
                     return var3;
                  }
               }

               boolean var6;
               if (this.this$0.getPermissionArray().length == 0) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               if (var6 ^ true) {
                  LoginActivity var5 = this.this$0;
                  PermissionUtils.checkAndRequestMorePermissions((Context)var5, var5.getPermissionArray(), 0);
               }

               return Unit.INSTANCE;
            }
         }), 2, (Object)null);
      }

      this.versionManager.dismissDialog();
      DeskTopUtils.Companion var3 = DeskTopUtils.Companion;
      Context var2 = (Context)this;
      var3.sendBroadToAllApplication(var2);
      if (!TPSKV.INSTANCE.getSystemLangSet() && PadType.I5NORMAL == AppManagerKt.getDeviceType() && AppManagerKt.isInternationChannel()) {
         this.startActivity(new Intent(var2, SystemLangSetActivity.class));
      }

   }

   protected void onDestroy() {
      super.onDestroy();
      this.versionManager.dismissDialog();
   }

   protected void onNewIntent(Intent var1) {
      int var2;
      EditTextWithSouGouInput var4;
      label12: {
         super.onNewIntent(var1);
         MdmUtils.Companion.getINSTANCE().setHomeDisable();
         DeskTopUtils.Companion.sendBroadToAllApplication((Context)this);
         this.fromLoginOut = true;
         ActivityDesktopLoginBinding var3 = (ActivityDesktopLoginBinding)this.getBinding();
         var3.etLoginPsw.setInputType(129);
         var4 = var3.etLoginPsw;
         Editable var5 = var3.etLoginPsw.getText();
         if (var5 != null) {
            String var6 = var5.toString();
            if (var6 != null) {
               var2 = var6.length();
               break label12;
            }
         }

         var2 = 0;
      }

      var4.setSelection(var2);
   }

   protected void onPause() {
      super.onPause();
   }

   public void onRequestPermissionsResult(int var1, String[] var2, int[] var3) {
      Intrinsics.checkNotNullParameter(var2, "permissions");
      Intrinsics.checkNotNullParameter(var3, "grantResults");
      int var5 = var3.length;
      int var4 = 0;

      boolean var7;
      while(true) {
         if (var4 >= var5) {
            var7 = false;
            break;
         }

         if (var3[var4] == -1) {
            var7 = true;
            break;
         }

         ++var4;
      }

      if (var7) {
         UIExtsKt.toast((Activity)this, R.string.permission_is_need);
         String[] var6 = this.permissionArray;
         if (var6.length == 0) {
            var7 = true;
         } else {
            var7 = false;
         }

         if (var7 ^ true) {
            PermissionUtils.checkAndRequestMorePermissions((Context)this, var6, 0);
         }
      } else {
         BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
            int label;
            final LoginActivity this$0;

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
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label == 0) {
                  ResultKt.throwOnFailure(var1);
                  this.this$0.initUserName();
                  return Unit.INSTANCE;
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         }), 2, (Object)null);
      }

      super.onRequestPermissionsResult(var1, var2, var3);
   }

   protected void onResume() {
      super.onResume();
      MdmUtils.Companion.getINSTANCE().isOnline();
      if (!Intrinsics.areEqual(AppManagerKt.getMetaDataByString("CHANNEL"), "tphw000")) {
         MdmUtils var3 = MdmUtils.Companion.getINSTANCE();
         String var2 = this.getPackageName();
         Application var1 = AppManagerKt.getApplication();
         String var4;
         if (var1 != null) {
            var4 = var1.getString(R.string.package_name_desktop_client_path2);
         } else {
            var4 = null;
         }

         var3.setHomeLauncher(var2, var4);
      }

      if (!DateUtil.INSTANCE.isSameDay("clear_sdcard") && Environment.getExternalStorageDirectory().getFreeSpace() / (long)1024 < 3145728L) {
         ThreadManager.Companion.getINSTANCE().setRatExecutors(LoginActivity$$ExternalSyntheticLambda5.INSTANCE, 5000);
      }

      TPSExt.INSTANCE.isLogin(false);
      L.dl("yun", "onResume");
      this.mProvider.bind((Context)this, (ConnectionCallback)(new ConnectionCallback(this) {
         final LoginActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onConnection() {
            Log.d("闹钟提示:", "绑定闹钟成功");
            this.this$0.mProvider.deleteAlarms((Callback)(new Callback.Stub() {
               public void onFail() {
                  Log.d("闹钟提示:", "删除闹钟失败");
               }

               public void onSuccess() {
                  Log.d("闹钟提示:", "删除闹钟成功");
               }
            }));
         }

         public void onDisConnection() {
            Log.d("闹钟提示:", "绑定闹钟失败");
         }
      }));
   }

   public void resumeRemoteData() {
      super.resumeRemoteData();
      if (MMKVUtil.INSTANCE.canCheckTime()) {
         MMKVUtil.INSTANCE.saveTimeCheckTime();
         this.getViewModel().checkTime(String.valueOf(System.currentTimeMillis()));
         VersionUpdateManager.checkVersion$default(this.versionManager, (Context)this, (String)null, (Function1)null, 6, (Object)null);
         this.getViewModel().contactUs();
      }

   }

   public final void setFromLoginOut(boolean var1) {
      this.fromLoginOut = var1;
   }

   public final void showSecuritySetDialog() {
      DeskTopCommonDialog var1 = new DeskTopCommonDialog((Context)this, this.getString(R.string.tpLogin_login_by_security_dialog), 0, (SpannableStringBuilder)null, 0, true, false, false, (String)null, (String)null, this.getString(R.string.tpLogin_toSet), false, false, 0, 0, (String)null, (String)null, 130012, (DefaultConstructorMarker)null);
      var1.setClickEvent((Function0)(new Function0<Unit>(var1, this) {
         final DeskTopCommonDialog $dialog;
         final LoginActivity this$0;

         {
            this.$dialog = var1;
            this.this$0 = var2;
         }

         public final void invoke() {
            this.$dialog.dismiss();
            ActivityKt.openForResult((Activity)this.this$0, SecuritySetActivity.class, (Intent)null, 2200);
         }
      }));
      var1.show();
   }
}
