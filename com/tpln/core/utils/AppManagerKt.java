package com.tpln.core.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.os.Build.VERSION;
import android.provider.Settings.System;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.CookieManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.FileProvider;
import com.ienglish.mdm.IMdmProxy;
import com.qihoo360.replugin.RePlugin;
import com.tencent.mmkv.MMKV;
import com.tpln.core.R.string;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.exts.FileExtsKt;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.storage.TPS;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.storage.cache.CacheUtil;
import java.io.File;
import java.io.FileReader;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;

@Metadata(
   d1 = {"\u0000|\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010i\u001a\u00020/2\u0012\u0010j\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010k\"\u00020\u0001¢\u0006\u0002\u0010l\u001a\u0006\u0010m\u001a\u00020n\u001a\u0006\u0010o\u001a\u00020n\u001a\u0006\u0010p\u001a\u00020n\u001a\u0018\u0010q\u001a\u00020/2\b\u0010r\u001a\u0004\u0018\u00010\u00012\u0006\u0010s\u001a\u00020\u0001\u001a\b\u0010t\u001a\u00020\u0001H\u0002\u001a\n\u0010u\u001a\u0004\u0018\u00010\nH\u0003\u001a\b\u0010v\u001a\u00020\u0001H\u0002\u001a\u0006\u0010w\u001a\u00020\u0001\u001a\b\u0010x\u001a\u00020\u0001H\u0007\u001a\b\u0010y\u001a\u00020\u0001H\u0007\u001a\u000e\u0010z\u001a\u00020\u00122\u0006\u0010{\u001a\u00020\u0001\u001a\n\u0010|\u001a\u0004\u0018\u00010gH\u0002\u001a\u000e\u0010}\u001a\u00020/2\u0006\u0010~\u001a\u00020\u0001\u001a\u000e\u0010\u007f\u001a\u00020/2\u0006\u0010~\u001a\u00020\u0001\u001a\u000f\u0010\u0080\u0001\u001a\u00020\u00122\u0006\u0010~\u001a\u00020\u0001\u001a\u000f\u0010\u0081\u0001\u001a\u00020\u00122\u0006\u0010~\u001a\u00020\u0001\u001a\u000f\u0010\u0082\u0001\u001a\u00020\u00012\u0006\u0010~\u001a\u00020\u0001\u001a\u000f\u0010\u0083\u0001\u001a\u00020\u00012\u0006\u0010~\u001a\u00020\u0001\u001a\u000b\u0010\u0084\u0001\u001a\u0004\u0018\u00010gH\u0002\u001a\t\u0010\u0085\u0001\u001a\u000207H\u0002\u001a\t\u0010\u0086\u0001\u001a\u000207H\u0002\u001a\t\u0010\u0087\u0001\u001a\u00020\u0001H\u0007\u001a\t\u0010\u0088\u0001\u001a\u00020\u0001H\u0007\u001a\u0007\u0010\u0089\u0001\u001a\u00020\u0012\u001a\u0007\u0010\u008a\u0001\u001a\u00020\u0001\u001a\u001b\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008c\u00012\u0006\u0010{\u001a\u00020\u00012\u0007\u0010\u008d\u0001\u001a\u00020/\u001a\u000f\u0010\u008e\u0001\u001a\u00020n2\u0006\u0010s\u001a\u00020\u0001\u001a\u001a\u0010\u008e\u0001\u001a\u00020/2\u0006\u0010s\u001a\u00020\u00012\t\b\u0002\u0010\u008f\u0001\u001a\u00020/\u001a\u0007\u0010\u0090\u0001\u001a\u00020/\u001a\u0011\u0010\u0091\u0001\u001a\u00020/2\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001\u001a\t\u0010\u0094\u0001\u001a\u00020/H\u0002\u001a\u0007\u0010\u0095\u0001\u001a\u00020/\u001a\t\u0010\u0096\u0001\u001a\u00020/H\u0002\u001a\t\u0010\u0097\u0001\u001a\u00020/H\u0002\u001a\t\u0010\u0098\u0001\u001a\u00020/H\u0002\u001a\t\u0010\u0099\u0001\u001a\u00020/H\u0007\u001a\t\u0010\u009a\u0001\u001a\u00020/H\u0002\u001a\u0007\u0010\u009b\u0001\u001a\u00020/\u001a\u0013\u0010\u009c\u0001\u001a\u00020/2\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009e\u0001\u001a\u0007\u0010\u009f\u0001\u001a\u00020/\u001a\u0007\u0010 \u0001\u001a\u00020/\u001a\u0015\u0010¡\u0001\u001a\u00020/2\n\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009e\u0001H\u0002\u001a\u0012\u0010¢\u0001\u001a\u00020/2\t\u0010£\u0001\u001a\u0004\u0018\u00010\u0001\u001a\u0007\u0010¤\u0001\u001a\u00020/\u001a\t\u0010¥\u0001\u001a\u00020/H\u0002\u001a\u0011\u0010¦\u0001\u001a\u00020n2\b\u0010{\u001a\u0004\u0018\u00010\u0001\u001a!\u0010§\u0001\u001a\u00020n2\u0006\u0010{\u001a\u00020\u00012\u0010\b\u0002\u0010¨\u0001\u001a\t\u0012\u0004\u0012\u00020n0©\u0001\u001a\u0010\u0010ª\u0001\u001a\u00020/2\u0007\u0010«\u0001\u001a\u00020\u0001\u001a\u0007\u0010¬\u0001\u001a\u00020n\u001a\u0013\u0010\u00ad\u0001\u001a\u00020n2\b\u0010\u009d\u0001\u001a\u00030\u009e\u0001H\u0007\u001a\u000f\u0010®\u0001\u001a\u00020n2\u0006\u0010{\u001a\u00020\u0001\u001a\u001f\u0010¯\u0001\u001a\u00020n2\u0016\b\u0002\u0010°\u0001\u001a\u000f\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020n0±\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e\"\u0011\u0010\u000f\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\b\"\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u001b\u0010\u0015\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0016\u0010\b\"\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\"\u001b\u0010\u001f\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b \u0010\u0014\"\u001e\u0010\"\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&\"\u001b\u0010(\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0018\u001a\u0004\b)\u0010\u0014\"\u001b\u0010+\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0018\u001a\u0004\b,\u0010\u0014\"\u0011\u0010.\u001a\u00020/8F¢\u0006\u0006\u001a\u0004\b0\u00101\"\u0011\u00102\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\b3\u00101\"\u0011\u00104\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\b\"\u0011\u00106\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b8\u00109\"\u0011\u0010:\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\b\"\u0011\u0010<\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b=\u00109\"\u0011\u0010>\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\b\"\u0011\u0010@\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\b@\u00101\"\u0011\u0010A\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bA\u00101\"\u0011\u0010B\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bB\u00101\"\u0011\u0010C\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bC\u00101\"\u0011\u0010D\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bD\u00101\"\u0011\u0010E\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bE\u00101\"\u0011\u0010F\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\bF\u0010\u0014\"\u0011\u0010G\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bG\u00101\"\u001d\u0010H\u001a\u0004\u0018\u00010/8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010\u0018\u001a\u0004\bH\u0010I\"\u0011\u0010K\u001a\u00020/¢\u0006\b\n\u0000\u001a\u0004\bK\u00101\"\u0011\u0010L\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\bL\u0010\u0014\"\u0011\u0010M\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\bN\u0010\u0014\"\u001b\u0010O\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010\u0018\u001a\u0004\bP\u0010\b\"\u001b\u0010R\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bT\u0010\u0018\u001a\u0004\bS\u0010\b\"\u0011\u0010U\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\bV\u0010\b\"\u0011\u0010W\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\bX\u0010\b\"\"\u0010Y\u001a\n\u0012\u0004\u0012\u00020[\u0018\u00010ZX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_\"\u0011\u0010`\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\ba\u0010\b\"\u0011\u0010b\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\bc\u0010\u0014\"\u0011\u0010d\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\be\u0010\b\"\u0016\u0010f\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010ZX\u0082\u000e¢\u0006\u0002\n\u0000\"\u0016\u0010h\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010ZX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006²\u0001"},
   d2 = {"DESKTOP_ID", "", "DESKTP_ID", "IS_DEKTOP", "IS_DESKTOP", "MMKV_PATH", "appPackageName", "getAppPackageName", "()Ljava/lang/String;", "application", "Landroid/app/Application;", "getApplication", "()Landroid/app/Application;", "setApplication", "(Landroid/app/Application;)V", "channel", "getChannel", "channelNumber", "", "getChannelNumber", "()I", "customBg", "getCustomBg", "customBg$delegate", "Lkotlin/Lazy;", "customLoadingBackgroundDrawable", "Landroid/graphics/drawable/Drawable;", "getCustomLoadingBackgroundDrawable", "()Landroid/graphics/drawable/Drawable;", "setCustomLoadingBackgroundDrawable", "(Landroid/graphics/drawable/Drawable;)V", "customLoadingHeight", "getCustomLoadingHeight", "customLoadingHeight$delegate", "customLoadingTextColor", "getCustomLoadingTextColor", "()Ljava/lang/Integer;", "setCustomLoadingTextColor", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "customLoadingWidth", "getCustomLoadingWidth", "customLoadingWidth$delegate", "customTextColor", "getCustomTextColor", "customTextColor$delegate", "debug", "", "getDebug", "()Z", "debugConfig", "getDebugConfig", "defaultProductPower", "getDefaultProductPower", "deviceAllType", "Lcom/tpln/core/utils/PadType;", "getDeviceAllType", "()Lcom/tpln/core/utils/PadType;", "deviceName", "getDeviceName", "deviceType", "getDeviceType", "getCpuId", "getGetCpuId", "isFrenchChannel", "isFrenchInternationChannel", "isIChinese", "isIEnglish", "isITextWins", "isInternationChannel", "isJump", "isLowVersionPAD", "isPlugin", "()Ljava/lang/Boolean;", "isPlugin$delegate", "isScreenPortrait", "isUpdate", "loggerEnable", "getLoggerEnable", "lottieAnimation", "getLottieAnimation", "lottieAnimation$delegate", "lottieLoading", "getLottieLoading", "lottieLoading$delegate", "networkEnv", "getNetworkEnv", "simNumber", "getSimNumber", "topActivity", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", "getTopActivity", "()Ljava/lang/ref/WeakReference;", "setTopActivity", "(Ljava/lang/ref/WeakReference;)V", "tpMac", "getTpMac", "tpVersionCode", "getTpVersionCode", "tpVersionName", "getTpVersionName", "weakReference", "Landroid/os/Bundle;", "weakReferencePlugin", "checkPackageName", "packageNames", "", "([Ljava/lang/String;)Z", "clearAllCookies", "", "clearSDCard", "clearSDCardEnvPath", "downloadCompletion", "md5", "apkFilePath", "getAppChannel", "getApplicationBySelf", "getCurrentPackageName", "getDefaultProductPowerValue", "getDeviceId", "getIMEI", "getLocalAppVersion", "packageName", "getMeta", "getMetaDataByBoolean", "key", "getMetaDataByBooleanInPlugin", "getMetaDataByInt", "getMetaDataByIntInPlugin", "getMetaDataByString", "getMetaDataByStringInPlugin", "getMetaInPlugin", "getPadType", "getPadTypeIgnore", "getSim", "getTPMac", "getTPVersionCode", "getTPVersionName", "getUninstallAppIntent", "Landroid/content/Intent;", "isNewTask", "installApk", "isAutoRun", "isApkDebuggable", "isChannel", "channelType", "Lcom/tpln/core/utils/ChannelType;", "isChineseAppChannel", "isDesktopInstalled", "isEnglish", "isFrench", "isFrenchInternational", "isInstallDeskTop", "isInternational", "isMLXYUser", "isPad", "context", "Landroid/content/Context;", "isSDCardSpaceBelowThreshold", "isSchoolStudent", "isSizeMoreThan6", "isSpace", "s", "isSupportDeskTop", "isTextWinsAppChannel", "killApp", "openApp", "unInstall", "Lkotlin/Function0;", "openPackageNameAPK", "PackageName", "registerLifeCallBack", "toAppSetting", "unInstallApp", "uninstallOtherApp", "callback", "Lkotlin/Function1;", "core_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class AppManagerKt {
   public static final String DESKTOP_ID = "desktop";
   public static final String DESKTP_ID = "desktop";
   public static final String IS_DEKTOP = "is_desktop";
   public static final String IS_DESKTOP = "is_desktop";
   private static final String MMKV_PATH;
   private static final String appPackageName;
   private static Application application;
   private static final String channel;
   private static final int channelNumber;
   private static final Lazy customBg$delegate;
   private static Drawable customLoadingBackgroundDrawable;
   private static final Lazy customLoadingHeight$delegate;
   private static Integer customLoadingTextColor;
   private static final Lazy customLoadingWidth$delegate;
   private static final Lazy customTextColor$delegate;
   private static final boolean debugConfig;
   private static final String defaultProductPower;
   private static final PadType deviceAllType;
   private static final String deviceName;
   private static final PadType deviceType;
   private static final String getCpuId;
   private static final boolean isFrenchChannel;
   private static final boolean isFrenchInternationChannel;
   private static final boolean isIChinese;
   private static final boolean isIEnglish;
   private static final boolean isITextWins;
   private static final boolean isInternationChannel;
   private static final int isJump;
   private static final boolean isLowVersionPAD;
   private static final Lazy isPlugin$delegate;
   private static final boolean isScreenPortrait;
   private static final int isUpdate;
   private static final int loggerEnable;
   private static final Lazy lottieAnimation$delegate;
   private static final Lazy lottieLoading$delegate;
   private static final String networkEnv;
   private static final String simNumber;
   private static WeakReference<Activity> topActivity;
   private static final String tpMac;
   private static final int tpVersionCode;
   private static final String tpVersionName;
   private static WeakReference<Bundle> weakReference;
   private static WeakReference<Bundle> weakReferencePlugin;

   // $FF: synthetic method
   public static void $r8$lambda$hWJfns_RiO0oDMiF11PgBAl3H8g/* $FF was: $r8$lambda$hWJfns-RiO0oDMiF11PgBAl3H8g*/(Function1 var0) {
      uninstallOtherApp$lambda-28(var0);
   }

   static {
      String var6 = "";
      application = getApplicationBySelf();
      debugConfig = getMetaDataByBoolean("is_Debug");
      int var0;
      if (getMetaDataByBoolean("is_Debug")) {
         var0 = HttpType.Test.ordinal();
      } else {
         var0 = HttpType.Release.ordinal();
      }

      channelNumber = var0;
      loggerEnable = getMetaDataByInt("LOG_ENABLE");
      channel = getAppChannel();
      lottieLoading$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      lottieAnimation$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      customBg$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      customTextColor$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      customLoadingWidth$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      customLoadingHeight$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      isUpdate = getMetaDataByInt("IS_UPDATE");
      isJump = getMetaDataByInt("IS_JUMP");
      String var5 = Build.FINGERPRINT;
      Intrinsics.checkNotNullExpressionValue(var5, "it");
      String var7;
      if (StringsKt.contains$default((CharSequence)var5, (CharSequence)"userdebug/dev-keys", false, 2, (Object)null)) {
         var5 = "ienglish";
      } else {
         var7 = getMetaDataByString("deviceName");
         if (!TextUtils.isEmpty((CharSequence)var7)) {
            var5 = var7;
         }
      }

      Intrinsics.checkNotNullExpressionValue(var5, "FINGERPRINT.let {\n    if…     it\n        }\n    }\n}");
      deviceName = var5;
      tpVersionCode = getTPVersionCode();
      tpVersionName = getTPVersionName();
      tpMac = getTPMac();
      simNumber = getSim();
      appPackageName = getCurrentPackageName();
      defaultProductPower = getDefaultProductPowerValue();
      networkEnv = getMetaDataByString("NETWORK_ENV");
      isScreenPortrait = getMetaDataByBoolean("SCREENPORTRAIT");
      deviceAllType = getPadType();
      deviceType = getPadTypeIgnore();
      StringBuilder var20 = new StringBuilder();
      var20.append(Environment.getExternalStorageDirectory().getPath());
      var20.append("/tpln/appBridge/mmkv");
      MMKV_PATH = var20.toString();
      isPlugin$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      isInternationChannel = isChannel(ChannelType.IInternational);
      isFrenchInternationChannel = isChannel(ChannelType.IFrenchInternational);
      isFrenchChannel = isChannel(ChannelType.IFrench);
      isIEnglish = isChannel(ChannelType.IEnglish);
      isIChinese = isChannel(ChannelType.IChinese);
      isITextWins = isChannel(ChannelType.ITextWins);

      boolean var4;
      boolean var10001;
      label141: {
         label140: {
            label152: {
               try {
                  var7 = Build.FINGERPRINT;
                  if (!TextUtils.isEmpty((CharSequence)var7)) {
                     Intrinsics.checkNotNullExpressionValue(var7, "fingerprint");
                     Locale var21 = Locale.ROOT;
                     Intrinsics.checkNotNullExpressionValue(var21, "ROOT");
                     var5 = var7.toLowerCase(var21);
                     Intrinsics.checkNotNullExpressionValue(var5, "this as java.lang.String).toLowerCase(locale)");
                     if (StringsKt.contains$default((CharSequence)var5, (CharSequence)"color", false, 2, (Object)null)) {
                        break label140;
                     }
                  }
               } catch (Exception var18) {
                  var10001 = false;
                  break label152;
               }

               try {
                  var0 = VERSION.SDK_INT;
               } catch (Exception var17) {
                  var10001 = false;
                  break label152;
               }

               if (var0 <= 19) {
                  break label140;
               }
            }

            var4 = false;
            break label141;
         }

         var4 = true;
      }

      isLowVersionPAD = var4;

      label121: {
         Exception var10000;
         label145: {
            char[] var8;
            FileReader var23;
            try {
               File var22 = new File("/proc/cpuinfo");
               var23 = new FileReader(var22);
               var8 = new char[1024];
            } catch (Exception var16) {
               var10000 = var16;
               var10001 = false;
               break label145;
            }

            var5 = "";

            label116:
            while(true) {
               try {
                  var0 = var23.read(var8);
               } catch (Exception var14) {
                  var10000 = var14;
                  var10001 = false;
                  break;
               }

               if (var0 == -1) {
                  try {
                     var23.close();
                     if (TextUtils.isEmpty((CharSequence)var5) && var5.length() <= 2) {
                        break label121;
                     }
                  } catch (Exception var13) {
                     var10000 = var13;
                     var10001 = false;
                     break;
                  }

                  int var1;
                  CharSequence var24;
                  try {
                     var5 = var5.substring(StringsKt.lastIndexOf$default((CharSequence)var5, ":", 0, false, 6, (Object)null) + 1, var5.length());
                     Intrinsics.checkNotNullExpressionValue(var5, "this as java.lang.String…ing(startIndex, endIndex)");
                     var24 = (CharSequence)var5;
                     var1 = var24.length() - 1;
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break;
                  }

                  var0 = 0;
                  boolean var2 = false;

                  while(var0 <= var1) {
                     int var3;
                     if (!var2) {
                        var3 = var0;
                     } else {
                        var3 = var1;
                     }

                     boolean var19;
                     label93: {
                        label92: {
                           try {
                              if (Intrinsics.compare(var24.charAt(var3), 32) <= 0) {
                                 break label92;
                              }
                           } catch (Exception var11) {
                              var10000 = var11;
                              var10001 = false;
                              break label116;
                           }

                           var19 = false;
                           break label93;
                        }

                        var19 = true;
                     }

                     if (!var2) {
                        if (!var19) {
                           var2 = true;
                        } else {
                           ++var0;
                        }
                     } else {
                        if (!var19) {
                           break;
                        }

                        --var1;
                     }
                  }

                  try {
                     var5 = var24.subSequence(var0, var1 + 1).toString();
                     break label121;
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  StringBuilder var9 = new StringBuilder();
                  var9.append(var5);
                  var5 = new String(var8, 0, var0);
                  var9.append(var5);
                  var5 = var9.toString();
               } catch (Exception var15) {
                  var10000 = var15;
                  var10001 = false;
                  break;
               }
            }
         }

         Exception var25 = var10000;
         var25.printStackTrace();
         var5 = var6;
      }

      getCpuId = var5;
   }

   public static final boolean checkPackageName(String... var0) {
      Intrinsics.checkNotNullParameter(var0, "packageNames");
      int var1 = var0.length;
      boolean var4 = false;
      if (var1 == 1) {
         return TextUtils.equals((CharSequence)var0[0], (CharSequence)appPackageName);
      } else {
         int var2 = var0.length;
         var1 = 0;

         boolean var3;
         while(true) {
            var3 = var4;
            if (var1 >= var2) {
               break;
            }

            if (checkPackageName(var0[var1])) {
               var3 = true;
               break;
            }

            ++var1;
         }

         return var3;
      }
   }

   public static final void clearAllCookies() {
      CookieManager var0 = CookieManager.getInstance();
      var0.removeSessionCookie();
      var0.removeAllCookie();
   }

   public static final void clearSDCard() {
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else {
               ResultKt.throwOnFailure(var1);
               StringBuilder var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/book/");
               FileUtilKt.delete0KBFiles(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/book/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/downLoadPathTrans/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/repeatJson/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/h5/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/bookzip/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/mp3/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/story_mp3/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/studymp3/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/IEng-");
               var7.append(AppManagerKt.getTPVersionCode());
               var7.append(".apk");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/download/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/goodmp3");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/spokenbookzip/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/record/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/xsResult/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/spokenpeiyin/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/dub/segzip/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/dub/seg/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/i_mix/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/its/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readapp/its");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/record_read");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/realexam/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/tpExam/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/download/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/apk/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/otherVideos/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/QIM/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/apk/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/ensprint/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/AlivcData/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/OSSLog/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/cache/video/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readapp/cache/video/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readapp/deepread");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/listen/record/mp3/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/initiation/");
               File var4 = new File(var7.toString());
               File[] var11 = var4.listFiles();
               String var8;
               if (var4.exists() && var11 != null) {
                  int var3 = var11.length;

                  for(int var2 = 0; var2 < var3; ++var2) {
                     var4 = var11[var2];
                     Intrinsics.checkNotNullExpressionValue(var4, "files");
                     if (var4.isDirectory()) {
                        var8 = var4.getPath();
                        Intrinsics.checkNotNullExpressionValue(var8, "f.path");
                        FileUtilKt.deleteFileByPath(var8);
                     }
                  }
               }

               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/uskill/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/iReaderSchool/");
               FileUtilKt.deleteFileByPath(var7.toString());
               FileUtilKt.deleteFileByRegEx(ConstantsKt.getEnvPath(), false, ".apk");
               String var12 = ConstantsKt.getRootPath();
               if (var12 != null) {
                  FileUtilKt.deleteFileByRegEx(var12, false, ".temp");
               }

               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readapp/vprint/");
               FileUtilKt.deleteFileByPath(var7.toString());
               WebViewCacheInterceptorInst.getInstance().clearCache();
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/TextWins/picBook/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readapp/initiation/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/textwins/cache/video/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/PictureBook/Audio/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readwin/cache/video/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readwin/article/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getRootPath());
               var7.append("/readwin/img/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readapp/game/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readwin/game/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/textwins/game/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/french/game/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/record_read");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readapp/i_mix/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readapp/dub/seg/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readapp/spokenpeiyin/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readapp/xsResult/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readapp/studymp3/");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readapp/etp_listen_zip");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/readapp/etp_listen");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/listen");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/words");
               FileUtilKt.deleteFileByPath(var7.toString());
               var7 = new StringBuilder();
               var7.append(ConstantsKt.getEnvPath());
               var7.append("/french/cache/video/");
               FileUtilKt.deleteFileByPath(var7.toString());
               Application var13 = AppManagerKt.getApplication();
               File var14;
               if (var13 != null) {
                  var14 = var13.getCacheDir();
                  if (var14 != null) {
                     var12 = var14.getAbsolutePath();
                     if (var12 != null) {
                        FileUtilKt.deleteFileByPath(var12);
                     }
                  }
               }

               var13 = AppManagerKt.getApplication();
               StringBuilder var9;
               if (var13 != null) {
                  var14 = var13.getFilesDir();
                  if (var14 != null) {
                     var12 = var14.getAbsolutePath();
                     if (var12 != null) {
                        var9 = new StringBuilder();
                        var9.append(var12);
                        var9.append("/record_read/");
                        FileUtilKt.deleteFileByPath(var9.toString());
                     }
                  }
               }

               Object var5;
               label53: {
                  var13 = AppManagerKt.getApplication();
                  var5 = null;
                  if (var13 != null) {
                     var14 = var13.getExternalFilesDir((String)null);
                     if (var14 != null) {
                        var12 = var14.getAbsolutePath();
                        break label53;
                     }
                  }

                  var12 = null;
               }

               Application var6 = AppManagerKt.getApplication();
               var8 = (String)var5;
               if (var6 != null) {
                  File var10 = var6.getFilesDir();
                  var8 = (String)var5;
                  if (var10 != null) {
                     var8 = var10.getAbsolutePath();
                  }
               }

               if (var12 != null) {
                  var9 = new StringBuilder();
                  var9.append(var12);
                  var9.append("/studio_local_log.txt");
                  FileUtilKt.deleteFileByPath(var9.toString());
               } else if (var8 != null) {
                  var7 = new StringBuilder();
                  var7.append(var8);
                  var7.append("/studio_local_log.txt");
                  FileUtilKt.deleteFileByPath(var7.toString());
               }

               AppManagerKt.clearSDCardEnvPath();
               MdmUtils.Companion.getINSTANCE().clearAppData("com.tpln.baidu.ota");
               return Unit.INSTANCE;
            }
         }
      }), 2, (Object)null);
   }

   public static final void clearSDCardEnvPath() {
      StringBuilder var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/book/");
      FileUtilKt.delete0KBFiles(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/book/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/downLoadPathTrans/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/repeatJson/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/h5/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/bookzip/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/mp3/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/story_mp3/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/studymp3/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/IEng-");
      var2.append(getTPVersionCode());
      var2.append(".apk");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/download/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/goodmp3");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/spokenbookzip/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/record/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/xsResult/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/spokenpeiyin/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/dub/segzip/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/dub/seg/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/i_mix/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/its/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/record_read");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/tpExam/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/apk/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/otherVideos/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/QIM/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/AlivcData/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/OSSLog/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/cache/video/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/initiation/");
      File var3 = new File(var2.toString());
      File[] var5 = var3.listFiles();
      if (var3.exists() && var5 != null) {
         int var0 = 0;

         for(int var1 = var5.length; var0 < var1; ++var0) {
            var3 = var5[var0];
            Intrinsics.checkNotNullExpressionValue(var3, "files");
            if (var3.isDirectory()) {
               String var4 = var3.getPath();
               Intrinsics.checkNotNullExpressionValue(var4, "f.path");
               FileUtilKt.deleteFileByPath(var4);
            }
         }
      }

      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readapp/vprint/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/iReaderSchool/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readwin/article/");
      FileUtilKt.deleteFileByPath(var2.toString());
      var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("/readwin/img/");
      FileUtilKt.deleteFileByPath(var2.toString());
   }

   public static final boolean downloadCompletion(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var1, "apkFilePath");
      boolean var2;
      if (var0 != null) {
         String var3 = FileExtsKt.fileGetMD5(new File(var1));
         L.e(var3);
         var2 = TextUtils.equals((CharSequence)var0, (CharSequence)var3);
      } else {
         var2 = false;
      }

      if (var2) {
         installApk(var1);
      } else {
         BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
            final String $apkFilePath;
            int label;

            {
               this.$apkFilePath = var1;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(this.$apkFilePath, var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label == 0) {
                  ResultKt.throwOnFailure(var1);
                  FileExtsKt.deleteFiles(this.$apkFilePath);
                  return Unit.INSTANCE;
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         }), 2, (Object)null);
         UIExtsKt.toast$default((Context)application, string.app_install_error, 0, 2, (Object)null);
      }

      return var2;
   }

   private static final String getAppChannel() {
      String var1 = getMetaDataByString("CHANNEL");
      String var0 = var1;
      if (TextUtils.isEmpty((CharSequence)var1)) {
         var0 = getMetaDataByString("CHANNALID");
      }

      return var0;
   }

   public static final String getAppPackageName() {
      return appPackageName;
   }

   public static final Application getApplication() {
      return application;
   }

   private static final Application getApplicationBySelf() {
      return (Application)UtilExtsKt.nullTo(application, (Function0)null.INSTANCE);
   }

   public static final String getChannel() {
      return channel;
   }

   public static final int getChannelNumber() {
      return channelNumber;
   }

   private static final String getCurrentPackageName() {
      String var3;
      label16: {
         Application var0 = application;
         if (var0 != null) {
            Context var2 = var0.getApplicationContext();
            if (var2 != null) {
               var3 = var2.getPackageName();
               break label16;
            }
         }

         var3 = null;
      }

      String var1 = var3;
      if (var3 == null) {
         var1 = "getAppPackageName exception";
      }

      return var1;
   }

   public static final String getCustomBg() {
      return (String)customBg$delegate.getValue();
   }

   public static final Drawable getCustomLoadingBackgroundDrawable() {
      return customLoadingBackgroundDrawable;
   }

   public static final int getCustomLoadingHeight() {
      return ((Number)customLoadingHeight$delegate.getValue()).intValue();
   }

   public static final Integer getCustomLoadingTextColor() {
      return customLoadingTextColor;
   }

   public static final int getCustomLoadingWidth() {
      return ((Number)customLoadingWidth$delegate.getValue()).intValue();
   }

   public static final int getCustomTextColor() {
      return ((Number)customTextColor$delegate.getValue()).intValue();
   }

   public static final boolean getDebug() {
      Application var2 = application;
      boolean var1 = false;
      boolean var0 = var1;
      if (var2 != null) {
         ApplicationInfo var3 = var2.getApplicationInfo();
         var0 = var1;
         if (var3 != null) {
            var0 = var1;
            if ((var3.flags & 2) == 0) {
               var0 = true;
            }
         }
      }

      return var0 ^ true;
   }

   public static final boolean getDebugConfig() {
      return debugConfig;
   }

   public static final String getDefaultProductPower() {
      return defaultProductPower;
   }

   public static final String getDefaultProductPowerValue() {
      CharSequence var1 = (CharSequence)"com.ReadApp.client";
      String var0 = appPackageName;
      if (TextUtils.equals(var1, (CharSequence)var0)) {
         var0 = "1";
      } else if (TextUtils.equals((CharSequence)"com.tpln.ichinese", (CharSequence)var0)) {
         var0 = "2";
      } else {
         var0 = "";
      }

      return var0;
   }

   public static final PadType getDeviceAllType() {
      return deviceAllType;
   }

   public static final String getDeviceId() {
      TPS.INSTANCE.initMMKV();
      String var1 = TPSKV.INSTANCE.getDeviceId();
      String var2 = var1;
      if (TextUtils.isEmpty((CharSequence)var1)) {
         label64: {
            Application var8 = application;
            if (var8 != null) {
               Context var9 = var8.getApplicationContext();
               if (var9 != null) {
                  Intrinsics.checkNotNullExpressionValue(var9, "applicationContext");

                  label59: {
                     label69: {
                        int var0;
                        boolean var10001;
                        try {
                           var0 = VERSION.SDK_INT;
                        } catch (Exception var6) {
                           var10001 = false;
                           break label69;
                        }

                        if (var0 > 28) {
                           try {
                              var1 = System.getString(var9.getContentResolver(), "android_id");
                              break label59;
                           } catch (Exception var3) {
                              var10001 = false;
                           }
                        } else {
                           label70: {
                              try {
                                 if (ActivityCompat.checkSelfPermission(var9, "android.permission.READ_PHONE_STATE") != 0) {
                                    var1 = System.getString(var9.getContentResolver(), "android_id");
                                    break label59;
                                 }
                              } catch (Exception var7) {
                                 var10001 = false;
                                 break label70;
                              }

                              TelephonyManager var10;
                              try {
                                 var10 = (TelephonyManager)var9.getSystemService("phone");
                              } catch (Exception var5) {
                                 var10001 = false;
                                 break label70;
                              }

                              if (var10 == null) {
                                 var1 = null;
                                 break label59;
                              }

                              try {
                                 var1 = var10.getDeviceId();
                                 break label59;
                              } catch (Exception var4) {
                                 var10001 = false;
                              }
                           }
                        }
                     }

                     var1 = "*#*";
                  }

                  var2 = var1;
                  if (var1 != null) {
                     break label64;
                  }
               }
            }

            var2 = "*#*";
         }

         TPSKV.INSTANCE.setDeviceId(var2);
      }

      return var2;
   }

   public static final String getDeviceName() {
      return deviceName;
   }

   public static final PadType getDeviceType() {
      return deviceType;
   }

   public static final String getGetCpuId() {
      return getCpuId;
   }

   public static final String getIMEI() {
      MMKV.initialize(MMKV_PATH);
      String var1 = MMKV.mmkvWithID("desktop", 2).decodeString("imei", "");
      TPS.INSTANCE.initMMKV();
      Intrinsics.checkNotNullExpressionValue(var1, "imei");
      boolean var0;
      if (((CharSequence)var1).length() > 0) {
         var0 = true;
      } else {
         var0 = false;
      }

      String var2;
      boolean var10001;
      if (var0) {
         TPSKV.INSTANCE.setImei(var1);
      } else {
         var2 = TPSKV.INSTANCE.getImei();
         var1 = var2;
         if (TextUtils.isEmpty((CharSequence)var2)) {
            label137: {
               Application var17 = application;
               if (var17 != null) {
                  Context var18 = var17.getApplicationContext();
                  if (var18 != null) {
                     Intrinsics.checkNotNullExpressionValue(var18, "applicationContext");

                     label132: {
                        label145: {
                           int var16;
                           try {
                              var16 = VERSION.SDK_INT;
                           } catch (Exception var14) {
                              var10001 = false;
                              break label145;
                           }

                           if (var16 > 28) {
                              try {
                                 var1 = System.getString(var18.getContentResolver(), "android_id");
                                 break label132;
                              } catch (Exception var11) {
                                 var10001 = false;
                              }
                           } else {
                              label149: {
                                 try {
                                    if (ActivityCompat.checkSelfPermission(var18, "android.permission.READ_PHONE_STATE") != 0) {
                                       var1 = System.getString(var18.getContentResolver(), "android_id");
                                       break label132;
                                    }
                                 } catch (Exception var15) {
                                    var10001 = false;
                                    break label149;
                                 }

                                 TelephonyManager var19;
                                 try {
                                    var19 = (TelephonyManager)var18.getSystemService("phone");
                                 } catch (Exception var13) {
                                    var10001 = false;
                                    break label149;
                                 }

                                 if (var19 == null) {
                                    var1 = null;
                                    break label132;
                                 }

                                 try {
                                    var1 = var19.getDeviceId();
                                    break label132;
                                 } catch (Exception var12) {
                                    var10001 = false;
                                 }
                              }
                           }
                        }

                        var1 = UUID.randomUUID().toString();
                     }

                     var2 = var1;
                     if (var1 != null) {
                        break label137;
                     }
                  }
               }

               var2 = UUID.randomUUID().toString();
               Intrinsics.checkNotNullExpressionValue(var2, "randomUUID().toString()");
            }

            TPSKV.INSTANCE.setImei(var2);
            var1 = var2;
         }
      }

      var2 = var1;
      if (!StringUtilsKt.isAllNumber(var1)) {
         Application var3 = application;
         var2 = var1;
         if (var3 != null) {
            Context var4 = var3.getApplicationContext();
            var2 = var1;
            if (var4 != null) {
               label146: {
                  String var20 = var1;

                  Unit var23;
                  label147: {
                     TelephonyManager var21;
                     try {
                        var21 = (TelephonyManager)var4.getSystemService("phone");
                     } catch (Exception var10) {
                        var10001 = false;
                        break label147;
                     }

                     var2 = var1;
                     if (var21 == null) {
                        break label146;
                     }

                     var20 = var1;

                     String var22;
                     try {
                        var22 = var21.getDeviceId();
                     } catch (Exception var9) {
                        var10001 = false;
                        break label147;
                     }

                     var2 = var1;
                     if (var22 == null) {
                        break label146;
                     }

                     var20 = var1;

                     try {
                        Intrinsics.checkNotNullExpressionValue(var22, "getDeviceId()");
                     } catch (Exception var8) {
                        var10001 = false;
                        break label147;
                     }

                     var2 = var1;
                     var20 = var1;

                     label148: {
                        try {
                           if (!StringUtilsKt.isAllNumber(var22)) {
                              break label148;
                           }
                        } catch (Exception var7) {
                           var10001 = false;
                           break label147;
                        }

                        var20 = var1;

                        try {
                           TPSKV.INSTANCE.setImei(var22);
                        } catch (Exception var6) {
                           var10001 = false;
                           break label147;
                        }

                        var2 = var22;
                     }

                     var20 = var2;

                     try {
                        var23 = Unit.INSTANCE;
                        break label146;
                     } catch (Exception var5) {
                        var10001 = false;
                     }
                  }

                  var23 = Unit.INSTANCE;
                  var2 = var20;
               }
            }
         }
      }

      Intrinsics.checkNotNullExpressionValue(var2, "deviceId");
      return var2;
   }

   public static final int getLocalAppVersion(String var0) {
      Intrinsics.checkNotNullParameter(var0, "packageName");
      byte var2 = 0;

      int var1;
      label46: {
         boolean var10001;
         Application var3;
         try {
            var3 = application;
         } catch (Exception var7) {
            var10001 = false;
            break label46;
         }

         PackageInfo var8;
         label37: {
            if (var3 != null) {
               PackageManager var9;
               try {
                  var9 = var3.getPackageManager();
               } catch (Exception var6) {
                  var10001 = false;
                  break label46;
               }

               if (var9 != null) {
                  try {
                     var8 = var9.getPackageInfo(var0, 0);
                     break label37;
                  } catch (Exception var5) {
                     var10001 = false;
                     break label46;
                  }
               }
            }

            var8 = null;
         }

         var1 = var2;
         if (var8 == null) {
            return var1;
         }

         try {
            var1 = var8.versionCode;
            return var1;
         } catch (Exception var4) {
            var10001 = false;
         }
      }

      var1 = var2;
      return var1;
   }

   public static final int getLoggerEnable() {
      return loggerEnable;
   }

   public static final String getLottieAnimation() {
      return (String)lottieAnimation$delegate.getValue();
   }

   public static final String getLottieLoading() {
      return (String)lottieLoading$delegate.getValue();
   }

   private static final Bundle getMeta() {
      WeakReference var0 = weakReference;
      Application var2 = null;
      Bundle var1 = null;
      Bundle var3;
      if (var0 != null) {
         var3 = (Bundle)var0.get();
      } else {
         var3 = null;
      }

      if (var3 == null) {
         ApplicationInfo var5;
         label25: {
            var2 = application;
            if (var2 != null) {
               PackageManager var4 = var2.getPackageManager();
               if (var4 != null) {
                  var5 = var4.getApplicationInfo(var2.getPackageName(), 128);
                  break label25;
               }
            }

            var5 = null;
         }

         if (var5 != null) {
            var1 = var5.metaData;
         }

         var0 = new WeakReference(var1);
         weakReference = var0;
         var3 = (Bundle)var0.get();
      } else {
         WeakReference var6 = weakReference;
         var3 = var2;
         if (var6 != null) {
            var3 = (Bundle)var6.get();
         }
      }

      return var3;
   }

   public static final boolean getMetaDataByBoolean(String var0) {
      Intrinsics.checkNotNullParameter(var0, "key");
      Bundle var2 = getMeta();
      boolean var1 = false;
      if (var2 != null) {
         var1 = var2.getBoolean(var0, false);
      }

      return var1;
   }

   public static final boolean getMetaDataByBooleanInPlugin(String var0) {
      Intrinsics.checkNotNullParameter(var0, "key");
      Bundle var2 = getMetaInPlugin();
      boolean var1 = false;
      if (var2 != null) {
         var1 = var2.getBoolean(var0, false);
      }

      return var1;
   }

   public static final int getMetaDataByInt(String var0) {
      Intrinsics.checkNotNullParameter(var0, "key");
      Bundle var2 = getMeta();
      int var1;
      if (var2 != null) {
         var1 = var2.getInt(var0);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public static final int getMetaDataByIntInPlugin(String var0) {
      Intrinsics.checkNotNullParameter(var0, "key");
      Bundle var2 = getMetaInPlugin();
      int var1;
      if (var2 != null) {
         var1 = var2.getInt(var0);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public static final String getMetaDataByString(String var0) {
      Intrinsics.checkNotNullParameter(var0, "key");
      Bundle var1 = getMeta();
      if (var1 != null) {
         var0 = var1.getString(var0);
      } else {
         var0 = null;
      }

      String var2 = var0;
      if (var0 == null) {
         var2 = "";
      }

      return var2;
   }

   public static final String getMetaDataByStringInPlugin(String var0) {
      Intrinsics.checkNotNullParameter(var0, "key");
      Bundle var1 = getMetaInPlugin();
      if (var1 != null) {
         var0 = var1.getString(var0);
      } else {
         var0 = null;
      }

      String var2 = var0;
      if (var0 == null) {
         var2 = "";
      }

      return var2;
   }

   private static final Bundle getMetaInPlugin() {
      WeakReference var0 = weakReferencePlugin;
      Object var2 = null;
      Bundle var1 = null;
      Bundle var3;
      if (var0 != null) {
         var3 = (Bundle)var0.get();
      } else {
         var3 = null;
      }

      if (var3 == null) {
         ApplicationInfo var8;
         label30: {
            Application var4 = application;
            if (var4 != null) {
               ClassLoader var5;
               if (var4 != null) {
                  var5 = var4.getClassLoader();
               } else {
                  var5 = null;
               }

               PackageInfo var7 = RePlugin.fetchPackageInfo(RePlugin.fetchPluginNameByClassLoader(var5));
               if (var7 != null) {
                  var8 = var7.applicationInfo;
                  break label30;
               }
            }

            var8 = null;
         }

         if (var8 != null) {
            var1 = var8.metaData;
         }

         var0 = new WeakReference(var1);
         weakReferencePlugin = var0;
         var3 = (Bundle)var0.get();
      } else {
         WeakReference var6 = weakReferencePlugin;
         var3 = (Bundle)var2;
         if (var6 != null) {
            var3 = (Bundle)var6.get();
         }
      }

      return var3;
   }

   public static final String getNetworkEnv() {
      return networkEnv;
   }

   private static final PadType getPadType() {
      String var0 = VERSION.INCREMENTAL;
      Intrinsics.checkNotNullExpressionValue(var0, "it");
      PadType var1;
      if (!StringsKt.startsWith$default(var0, "FL8E", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "FN8Y", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "FL8R", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "eng", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "FN9U", false, 2, (Object)null)) {
         if (!StringsKt.startsWith$default(var0, "vAE", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "vAN", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "vAC", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "vAO", false, 2, (Object)null)) {
            if (StringsKt.startsWith$default(var0, "vC1", false, 2, (Object)null)) {
               var1 = PadType.I4IChinese;
            } else if (!StringsKt.startsWith$default(var0, "vC5", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "vAX", false, 2, (Object)null)) {
               if (StringsKt.startsWith$default(var0, "v", false, 2, (Object)null)) {
                  var1 = PadType.I4IEnglish;
               } else {
                  var0 = Build.PRODUCT;
                  Intrinsics.checkNotNullExpressionValue(var0, "name");
                  if (!StringsKt.startsWith$default(var0, "iEnglish_5", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "GQ3286SH1_EEA", false, 2, (Object)null)) {
                     if (!StringsKt.startsWith$default(var0, "9494G", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "KYD-G6", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "KYD-X2", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "KORIDY/KYD-X2", false, 2, (Object)null)) {
                        if (!StringsKt.startsWith$default(var0, "P80", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "P70", false, 2, (Object)null)) {
                           if (StringsKt.startsWith$default(var0, "G7", false, 2, (Object)null)) {
                              var1 = PadType.QCH;
                           } else if (StringsKt.startsWith$default(var0, "K8", false, 2, (Object)null)) {
                              var1 = PadType.I3;
                           } else {
                              var1 = PadType.Other;
                           }
                        } else {
                           var1 = PadType.P80;
                        }
                     } else {
                        var1 = PadType.I5;
                     }
                  } else {
                     var1 = PadType.I5NORMAL;
                  }
               }
            } else {
               var1 = PadType.I4International;
            }
         } else {
            var1 = PadType.I4IEnglish;
         }
      } else {
         var1 = PadType.I5;
      }

      return var1;
   }

   private static final PadType getPadTypeIgnore() {
      String var0 = VERSION.INCREMENTAL;
      Intrinsics.checkNotNullExpressionValue(var0, "it");
      PadType var1;
      if (!StringsKt.startsWith$default(var0, "FL8E", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "FN8Y", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "FL8R", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "eng", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "FN9U", false, 2, (Object)null)) {
         if (!StringsKt.startsWith$default(var0, "vAE", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "vAN", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "vAC", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "vC1", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "vC5", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "vAX", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "vAO", false, 2, (Object)null)) {
            if (StringsKt.startsWith$default(var0, "v", false, 2, (Object)null)) {
               var1 = PadType.I4;
            } else {
               var0 = Build.PRODUCT;
               Intrinsics.checkNotNullExpressionValue(var0, "name");
               if (!StringsKt.startsWith$default(var0, "iEnglish_5", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "GQ3286SH1_EEA", false, 2, (Object)null)) {
                  if (!StringsKt.startsWith$default(var0, "9494G", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "KYD-G6", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "KYD-X2", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "KORIDY/KYD-X2", false, 2, (Object)null)) {
                     if (!StringsKt.startsWith$default(var0, "P80", false, 2, (Object)null) && !StringsKt.startsWith$default(var0, "P70", false, 2, (Object)null)) {
                        if (StringsKt.startsWith$default(var0, "G7", false, 2, (Object)null)) {
                           var1 = PadType.QCH;
                        } else if (StringsKt.startsWith$default(var0, "K8", false, 2, (Object)null)) {
                           var1 = PadType.I3;
                        } else {
                           var1 = PadType.Other;
                        }
                     } else {
                        var1 = PadType.P80;
                     }
                  } else {
                     var1 = PadType.I5;
                  }
               } else {
                  var1 = PadType.I5NORMAL;
               }
            }
         } else {
            var1 = PadType.I4;
         }
      } else {
         var1 = PadType.I5;
      }

      return var1;
   }

   public static final String getSim() {
      String var1;
      String var5;
      label37: {
         Application var0 = application;
         var1 = "";
         if (var0 != null) {
            Context var3 = var0.getApplicationContext();
            if (var3 != null) {
               String var2 = CacheUtil.Companion.getInstance().getSoft("getsim");
               var5 = var2;
               if (var2 == null) {
                  if (ActivityCompat.checkSelfPermission(var3, "android.permission.READ_PHONE_STATE") != 0) {
                     var5 = "";
                  } else {
                     Object var6 = var3.getSystemService("phone");
                     if (var6 instanceof TelephonyManager) {
                        try {
                           if (VERSION.SDK_INT < 29) {
                              var5 = ((TelephonyManager)var6).getSimSerialNumber();
                           } else {
                              var5 = ((TelephonyManager)var6).getLine1Number();
                           }
                        } catch (Exception var4) {
                           var5 = "";
                        }
                     } else {
                        var5 = "";
                     }

                     CacheUtil.Companion.getInstance().setSoft("getsim", var5);
                  }
               }
               break label37;
            }
         }

         var5 = null;
      }

      if (var5 == null) {
         var5 = var1;
      }

      return var5;
   }

   public static final String getSimNumber() {
      return simNumber;
   }

   public static final String getTPMac() {
      Object var3;
      label16: {
         Application var0 = application;
         if (var0 != null) {
            Context var2 = var0.getApplicationContext();
            if (var2 != null) {
               var3 = var2.getSystemService("wifi");
               break label16;
            }
         }

         var3 = null;
      }

      Objects.requireNonNull(var3, "null cannot be cast to non-null type android.net.wifi.WifiManager");
      String var1 = ((WifiManager)var3).getConnectionInfo().getMacAddress();
      String var4 = var1;
      if (var1 == null) {
         var4 = "";
      }

      return var4;
   }

   public static final int getTPVersionCode() {
      Application var1 = application;
      int var0;
      if (var1 != null) {
         Context var2 = var1.getApplicationContext();
         if (var2 != null) {
            var0 = var2.getPackageManager().getPackageInfo(var2.getPackageName(), 0).versionCode;
            return var0;
         }
      }

      var0 = -1;
      return var0;
   }

   public static final String getTPVersionName() {
      String var3;
      label16: {
         Application var0 = application;
         if (var0 != null) {
            Context var2 = var0.getApplicationContext();
            if (var2 != null) {
               var3 = var2.getPackageManager().getPackageInfo(var2.getPackageName(), 0).versionName;
               break label16;
            }
         }

         var3 = null;
      }

      String var1 = var3;
      if (var3 == null) {
         var1 = "-1";
      }

      return var1;
   }

   public static final WeakReference<Activity> getTopActivity() {
      return topActivity;
   }

   public static final String getTpMac() {
      return tpMac;
   }

   public static final int getTpVersionCode() {
      return tpVersionCode;
   }

   public static final String getTpVersionName() {
      return tpVersionName;
   }

   public static final Intent getUninstallAppIntent(String var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "packageName");
      Intent var2 = new Intent("android.intent.action.DELETE");
      StringBuilder var3 = new StringBuilder();
      var3.append("package:");
      var3.append(var0);
      var2.setData(Uri.parse(var3.toString()));
      Intent var4 = var2;
      if (var1) {
         var4 = var2.addFlags(268435456);
      }

      return var4;
   }

   public static final void installApk(String var0) {
      Intrinsics.checkNotNullParameter(var0, "apkFilePath");
      File var3 = new File(var0);
      Intent var2 = new Intent("android.intent.action.VIEW");
      var2.setFlags(268435456);
      Application var1 = application;
      if (var1 != null) {
         Uri var6;
         if (VERSION.SDK_INT < 24) {
            var6 = Uri.fromFile(var3);
            Intrinsics.checkNotNullExpressionValue(var6, "fromFile(file)");
         } else {
            StringBuilder var4;
            label19: {
               var4 = new StringBuilder();
               Application var5 = application;
               if (var5 != null) {
                  var0 = var5.getPackageName();
                  if (var0 != null) {
                     var0 = var0.toString();
                     break label19;
                  }
               }

               var0 = null;
            }

            var4.append(var0);
            var4.append(".fileprovider");
            var0 = var4.toString();
            var6 = FileProvider.getUriForFile((Context)var1, var0, var3);
            Intrinsics.checkNotNullExpressionValue(var6, "getUriForFile(this, authority, file)");
            var2.addFlags(1);
         }

         var2.setDataAndType(var6, "application/vnd.android.package-archive");
         var1.startActivity(var2);
      }

   }

   public static final boolean installApk(String var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "apkFilePath");
      PadType var2 = deviceType;
      if (var2 == PadType.I4) {
         if (MdmUtils.Companion.isTCLOpenSilentAndPhone()) {
            var1 = IMdmProxy.obtain().silentInstall((Context)application, var0, var1);
         } else {
            var1 = true;
         }
      } else if (var2 == PadType.I3) {
         var1 = com.i3.mdm.IMdmProxy.obtain().silentInstall((Context)application, var0, var1);
      } else {
         var1 = false;
      }

      return var1;
   }

   // $FF: synthetic method
   public static boolean installApk$default(String var0, boolean var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = false;
      }

      return installApk(var0, var1);
   }

   public static final boolean isApkDebuggable() {
      boolean var1 = false;

      int var0;
      label42: {
         boolean var10001;
         Application var2;
         try {
            var2 = application;
         } catch (Exception var5) {
            var10001 = false;
            return var1;
         }

         if (var2 != null) {
            ApplicationInfo var6;
            try {
               var6 = var2.getApplicationInfo();
            } catch (Exception var4) {
               var10001 = false;
               return var1;
            }

            if (var6 != null) {
               try {
                  var0 = var6.flags;
                  break label42;
               } catch (Exception var3) {
                  var10001 = false;
                  return var1;
               }
            }
         }

         var0 = 0;
      }

      if ((var0 & 2) != 0) {
         var1 = true;
      }

      return var1;
   }

   public static final boolean isChannel(ChannelType var0) {
      Intrinsics.checkNotNullParameter(var0, "channelType");
      boolean var1;
      switch (AppManagerKt.WhenMappings.$EnumSwitchMapping$0[var0.ordinal()]) {
         case 1:
            var1 = isEnglish();
            break;
         case 2:
            var1 = isFrench();
            break;
         case 3:
            var1 = isInternational();
            break;
         case 4:
            var1 = isChineseAppChannel();
            break;
         case 5:
            var1 = isTextWinsAppChannel();
            break;
         case 6:
            var1 = isFrenchInternational();
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var1;
   }

   private static final boolean isChineseAppChannel() {
      boolean var0;
      label60: {
         label61: {
            switch (var1) {
               case "releaseDebug":
               case "tppddz000000":
               case "tpyc000":
               case "tcl002":
               case "update":
               case "tpchex00":
               case "localtest100":
               case "tptcl000":
               case "i5001":
               case "nonupdate":
               case "tpschool00":
            }

            var0 = false;
            return var0;
         }

         var0 = checkPackageName("com.tpln.ichinese");
         return var0;
      }

      var0 = checkPackageName("com.tpln.ichinese");
      return var0;
   }

   public static final boolean isDesktopInstalled() {
      return AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", (Context)application);
   }

   private static final boolean isEnglish() {
      boolean var0;
      label54: {
         label55: {
            String var1 = channel;
            switch (var1.hashCode()) {
               case -1984212090:
                  if (var1.equals("tppddz000000")) {
                     break label54;
                  }
                  break label55;
               case -1102547478:
                  if (var1.equals("tpyc000")) {
                     break label54;
                  }
                  break label55;
               case -879292107:
                  if (var1.equals("tcl002")) {
                     break label54;
                  }
                  break label55;
               case -720302177:
                  if (!var1.equals("ceshi100")) {
                     break label55;
                  }
                  break;
               case -442809004:
                  if (var1.equals("tpchex00")) {
                     break label54;
                  }
                  break label55;
               case -224044460:
                  if (!var1.equals("localtest100")) {
                     break label55;
                  }
                  break;
               case 39408303:
                  if (var1.equals("tptcl000")) {
                     break label54;
                  }
                  break label55;
               case 98596293:
                  if (var1.equals("i5001")) {
                     break label54;
                  }
                  break label55;
               case 1714431728:
                  if (var1.equals("tpschool00")) {
                     break label54;
                  }
               default:
                  break label55;
            }

            var0 = checkPackageName("com.ReadApp.client", "com.ReadAppTest.client");
            return var0;
         }

         var0 = false;
         return var0;
      }

      var0 = checkPackageName("com.ReadApp.client", "com.ReadAppTest.client");
      return var0;
   }

   private static final boolean isFrench() {
      String var1 = channel;
      boolean var0;
      if (Intrinsics.areEqual(var1, "tpgxgz00")) {
         var0 = true;
      } else {
         var0 = Intrinsics.areEqual(var1, "tpgxgzhw00");
      }

      if (var0) {
         var0 = checkPackageName("com.tpln.french");
      } else {
         var0 = false;
      }

      return var0;
   }

   public static final boolean isFrenchChannel() {
      return isFrenchChannel;
   }

   public static final boolean isFrenchInternationChannel() {
      return isFrenchInternationChannel;
   }

   private static final boolean isFrenchInternational() {
      boolean var0;
      if (Intrinsics.areEqual(channel, "tpgxgzhw00")) {
         var0 = checkPackageName("com.tpln.french");
      } else {
         var0 = false;
      }

      return var0;
   }

   public static final boolean isIChinese() {
      return isIChinese;
   }

   public static final boolean isIEnglish() {
      return isIEnglish;
   }

   public static final boolean isITextWins() {
      return isITextWins;
   }

   @Deprecated(
      message = "为了兼容之前的方法暂时保留",
      replaceWith = @ReplaceWith(
   expression = "isSupportDeskTop()或者isDesktopInstalled()",
   imports = {}
)
   )
   public static final boolean isInstallDeskTop() {
      Application var2 = application;
      Context var3;
      if (var2 != null) {
         var3 = var2.getApplicationContext();
      } else {
         var3 = null;
      }

      boolean var1 = AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", var3);
      boolean var0 = false;
      if (!var1) {
         MMKV.initialize(MMKV_PATH);
         var0 = MMKV.mmkvWithID("desktop", 2).decodeBool("is_desktop", false);
      }

      return var0;
   }

   public static final boolean isInternationChannel() {
      return isInternationChannel;
   }

   private static final boolean isInternational() {
      boolean var1;
      label32: {
         String var2 = channel;
         int var0 = var2.hashCode();
         if (var0 != -1117651515) {
            if (var0 != -839677278) {
               if (var0 != 315589974 || !var2.equals("i5hw001")) {
                  break label32;
               }
            } else if (!var2.equals("tptclsea000")) {
               break label32;
            }
         } else if (!var2.equals("tphw000")) {
            break label32;
         }

         var1 = checkPackageName("com.ReadApp.client", "com.ReadAppTest.client", "com.tpln.protection", "com.tpln.clauncher");
         return var1;
      }

      var1 = false;
      return var1;
   }

   public static final int isJump() {
      return isJump;
   }

   public static final boolean isLowVersionPAD() {
      return isLowVersionPAD;
   }

   public static final boolean isMLXYUser() {
      return Intrinsics.areEqual(TPSKV.INSTANCE.getCountryCode(), "MY");
   }

   public static final boolean isPad(Context var0) {
      boolean var2 = false;
      boolean var1 = var2;
      if (var0 != null) {
         var1 = var2;
         if ((var0.getResources().getConfiguration().screenLayout & 15) >= 3) {
            var1 = var2;
            if (isSizeMoreThan6(var0)) {
               var1 = true;
            }
         }
      }

      return var1;
   }

   public static final Boolean isPlugin() {
      return (Boolean)isPlugin$delegate.getValue();
   }

   public static final boolean isSDCardSpaceBelowThreshold() {
      StatFs var14 = new StatFs(Environment.getExternalStorageDirectory().getAbsolutePath());
      long var8 = var14.getBlockSizeLong();
      long var12 = var14.getBlockCountLong();
      long var10 = var14.getAvailableBlocksLong();
      var12 *= var8;
      PadType var15 = deviceType;
      float var0;
      if (var15 != PadType.P80 && var15 != PadType.I3 && var15 != PadType.I4) {
         var0 = (float)var12 * 0.2F;
      } else {
         var0 = 3.22122547E9F;
      }

      float var3 = (float)var12 / 1024.0F / 1024.0F / 1024.0F;
      float var4 = (float)(var10 * var8);
      float var2 = var4 / 1024.0F / 1024.0F / 1024.0F;
      float var1 = var0 / 1024.0F / 1024.0F / 1024.0F;
      StringBuilder var16 = new StringBuilder();
      var16.append("totalSpace: ");
      var16.append(var3);
      var16.append(" GB, freeSpace: ");
      var16.append(var2);
      var16.append(" GB, threshold: ");
      var16.append(var1);
      var16.append(" GB, freeSpace < threshold=");
      boolean var7 = true;
      float var17;
      int var5 = (var17 = var4 - var0) == 0.0F ? 0 : (var17 < 0.0F ? -1 : 1);
      boolean var6;
      if (var5 < 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      var16.append(var6);
      Log.e("AppManager", var16.toString());
      if (var5 < 0) {
         var6 = var7;
      } else {
         var6 = false;
      }

      return var6;
   }

   public static final boolean isSchoolStudent() {
      return TextUtils.equals((CharSequence)TPSKV.INSTANCE.getStudentType(), (CharSequence)"2");
   }

   public static final boolean isScreenPortrait() {
      return isScreenPortrait;
   }

   private static final boolean isSizeMoreThan6(Context var0) {
      Object var4;
      if (var0 != null) {
         var4 = var0.getSystemService("window");
      } else {
         var4 = null;
      }

      WindowManager var5 = (WindowManager)var4;
      boolean var2 = false;
      boolean var1 = var2;
      if (var5 != null) {
         Display var6 = var5.getDefaultDisplay();
         DisplayMetrics var3 = new DisplayMetrics();
         var6.getMetrics(var3);
         var1 = var2;
         if (Math.sqrt(Math.pow((double)((float)var3.widthPixels / var3.xdpi), 2.0) + Math.pow((double)((float)var3.heightPixels / var3.ydpi), 2.0)) >= 6.0) {
            var1 = true;
         }
      }

      return var1;
   }

   public static final boolean isSpace(String var0) {
      if (var0 == null) {
         return true;
      } else {
         int var2 = var0.length();

         for(int var1 = 0; var1 < var2; ++var1) {
            if (!Character.isWhitespace(var0.charAt(var1))) {
               return false;
            }
         }

         return true;
      }
   }

   public static final boolean isSupportDeskTop() {
      Application var1 = application;
      Context var2;
      if (var1 != null) {
         var2 = var1.getApplicationContext();
      } else {
         var2 = null;
      }

      boolean var0;
      if (!AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", var2) || isInternationChannel && deviceType == PadType.I4) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }

   private static final boolean isTextWinsAppChannel() {
      boolean var0;
      label39: {
         label40: {
            switch (var1) {
               case "tpyc000":
               case "localtest100":
               case "tptcl000":
               case "nonupdate000":
            }

            var0 = false;
            return var0;
         }

         var0 = checkPackageName("com.tpln.textwins");
         return var0;
      }

      var0 = checkPackageName("com.tpln.textwins");
      return var0;
   }

   public static final int isUpdate() {
      return isUpdate;
   }

   public static final void killApp(String var0) {
      if (var0 != null) {
         Exception var10000;
         Unit var7;
         label44: {
            Application var1;
            boolean var10001;
            try {
               var1 = application;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label44;
            }

            Object var8;
            if (var1 != null) {
               try {
                  var8 = var1.getSystemService("activity");
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
                  break label44;
               }
            } else {
               var8 = null;
            }

            ActivityManager var9;
            try {
               var9 = (ActivityManager)var8;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
               break label44;
            }

            if (var9 == null) {
               return;
            }

            try {
               var9.killBackgroundProcesses(var0);
               var7 = Unit.INSTANCE;
               return;
            } catch (Exception var2) {
               var10000 = var2;
               var10001 = false;
            }
         }

         Exception var6 = var10000;
         var6.printStackTrace();
         var7 = Unit.INSTANCE;
      }

   }

   public static final void openApp(String var0, Function0<Unit> var1) {
      Intent var2;
      List var5;
      label12: {
         Intrinsics.checkNotNullParameter(var0, "packageName");
         Intrinsics.checkNotNullParameter(var1, "unInstall");
         var2 = new Intent("android.intent.action.MAIN");
         var2.addCategory("android.intent.category.LAUNCHER");
         var2.setPackage(var0);
         Application var3 = application;
         if (var3 != null) {
            PackageManager var4 = var3.getPackageManager();
            if (var4 != null) {
               var5 = var4.queryIntentActivities(var2, 0);
               break label12;
            }
         }

         var5 = null;
      }

      UtilExtsKt.todo(var5, (Function0)(new Function0<Unit>(var1) {
         final Function0<Unit> $unInstall;

         {
            this.$unInstall = var1;
         }

         public final void invoke() {
            this.$unInstall.invoke();
         }
      }), (Function0)(new Function0<Unit>(var5, var2) {
         final List<ResolveInfo> $appList;
         final Intent $intent;

         {
            this.$appList = var1;
            this.$intent = var2;
         }

         public final Unit invoke() {
            List var1 = this.$appList;
            Unit var6;
            if (var1 != null) {
               Iterable var2 = (Iterable)var1;
               Intent var5 = this.$intent;
               Iterator var7 = var2.iterator();

               while(var7.hasNext()) {
                  ResolveInfo var3 = (ResolveInfo)var7.next();
                  StringBuilder var4 = new StringBuilder();
                  var4.append("open app = ");
                  var4.append(var3.activityInfo.packageName);
                  var4.append(", ");
                  var4.append(var3.activityInfo.name);
                  L.e(var4.toString());
                  var5.setComponent(new ComponentName(var3.activityInfo.packageName, var3.activityInfo.name));
                  Application var8 = AppManagerKt.getApplication();
                  if (var8 != null) {
                     var8.startActivity(var5);
                  }
               }

               var6 = Unit.INSTANCE;
            } else {
               var6 = null;
            }

            return var6;
         }
      }));
   }

   // $FF: synthetic method
   public static void openApp$default(String var0, Function0 var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         var1 = (Function0)null.INSTANCE;
      }

      openApp(var0, var1);
   }

   public static final boolean openPackageNameAPK(String var0) {
      Intrinsics.checkNotNullParameter(var0, "PackageName");
      boolean var2 = false;

      boolean var1;
      label102: {
         Application var3;
         boolean var10001;
         try {
            var3 = application;
         } catch (Exception var14) {
            var10001 = false;
            break label102;
         }

         ComponentName var4;
         PackageInfo var15;
         label83: {
            var4 = null;
            if (var3 != null) {
               PackageManager var19;
               try {
                  var19 = var3.getPackageManager();
               } catch (Exception var13) {
                  var10001 = false;
                  break label102;
               }

               if (var19 != null) {
                  try {
                     var15 = var19.getPackageInfo(var0, 0);
                     break label83;
                  } catch (Exception var12) {
                     var10001 = false;
                     break label102;
                  }
               }
            }

            var15 = null;
         }

         if (var15 == null) {
            var1 = var2;
            return var1;
         }

         Application var16;
         Intent var21;
         try {
            var21 = new Intent("android.intent.action.MAIN", (Uri)null);
            var21.addCategory("android.intent.category.LAUNCHER");
            var21.setPackage(var15.packageName);
            var16 = application;
         } catch (Exception var11) {
            var10001 = false;
            break label102;
         }

         List var22;
         label69: {
            if (var16 != null) {
               PackageManager var17;
               try {
                  var17 = var16.getPackageManager();
               } catch (Exception var10) {
                  var10001 = false;
                  break label102;
               }

               if (var17 != null) {
                  try {
                     var22 = var17.queryIntentActivities(var21, 0);
                     break label69;
                  } catch (Exception var9) {
                     var10001 = false;
                     break label102;
                  }
               }
            }

            var22 = null;
         }

         ResolveInfo var18 = var4;
         if (var22 != null) {
            Iterator var23;
            try {
               var23 = var22.iterator();
            } catch (Exception var8) {
               var10001 = false;
               break label102;
            }

            var18 = var4;
            if (var23 != null) {
               try {
                  var18 = (ResolveInfo)var23.next();
               } catch (Exception var7) {
                  var10001 = false;
                  break label102;
               }
            }
         }

         var1 = var2;
         if (var18 == null) {
            return var1;
         }

         try {
            String var24 = var18.activityInfo.packageName;
            String var5 = var18.activityInfo.name;
            Intent var20 = new Intent("android.intent.action.MAIN");
            var20.addCategory("android.intent.category.LAUNCHER");
            var4 = new ComponentName(var24, var5);
            var20.setComponent(var4);
            var20.addFlags(268435456);
            var3 = application;
            Intrinsics.checkNotNull(var3);
            var3.startActivity(var20);
         } catch (Exception var6) {
            var10001 = false;
            break label102;
         }

         var1 = true;
         return var1;
      }

      var1 = var2;
      return var1;
   }

   public static final void registerLifeCallBack() {
      Application var0 = application;
      if (var0 != null) {
         var0.registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)(new Application.ActivityLifecycleCallbacks() {
            public void onActivityCreated(Activity var1, Bundle var2) {
               Intrinsics.checkNotNullParameter(var1, "activity");
            }

            public void onActivityDestroyed(Activity var1) {
               Intrinsics.checkNotNullParameter(var1, "activity");
            }

            public void onActivityPaused(Activity var1) {
               Intrinsics.checkNotNullParameter(var1, "activity");
            }

            public void onActivityResumed(Activity var1) {
               Intrinsics.checkNotNullParameter(var1, "activity");
            }

            public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
               Intrinsics.checkNotNullParameter(var1, "activity");
               Intrinsics.checkNotNullParameter(var2, "outState");
            }

            public void onActivityStarted(Activity var1) {
               Intrinsics.checkNotNullParameter(var1, "activity");
               AppManagerKt.setTopActivity(new WeakReference(var1));
            }

            public void onActivityStopped(Activity var1) {
               Intrinsics.checkNotNullParameter(var1, "activity");
               WeakReference var2 = AppManagerKt.getTopActivity();
               if (var2 != null) {
                  var2.clear();
               }

            }
         }));
      }

   }

   public static final void setApplication(Application var0) {
      application = var0;
   }

   public static final void setCustomLoadingBackgroundDrawable(Drawable var0) {
      customLoadingBackgroundDrawable = var0;
   }

   public static final void setCustomLoadingTextColor(Integer var0) {
      customLoadingTextColor = var0;
   }

   public static final void setTopActivity(WeakReference<Activity> var0) {
      topActivity = var0;
   }

   public static final void toAppSetting(Context var0) {
      Intrinsics.checkNotNullParameter(var0, "context");
      Intent var1 = new Intent();
      var1.addFlags(268435456);
      if (VERSION.SDK_INT >= 9) {
         var1.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
         var1.setData(Uri.fromParts("package", var0.getPackageName(), (String)null));
      } else if (VERSION.SDK_INT <= 8) {
         var1.setAction("android.intent.action.VIEW");
         var1.setClassName("com.android.settings", "com.android.settings.InstalledAppDetails");
         var1.putExtra("com.android.settings.ApplicationPkgName", var0.getPackageName());
      }

      var0.startActivity(var1);
   }

   public static final void unInstallApp(String var0) {
      Intrinsics.checkNotNullParameter(var0, "packageName");
      if (!isSpace(var0)) {
         Application var1 = application;
         if (var1 != null) {
            var1.startActivity(getUninstallAppIntent(var0, true));
         }

      }
   }

   public static final void uninstallOtherApp(Function1<? super Boolean, Unit> var0) {
      Intrinsics.checkNotNullParameter(var0, "callback");

      try {
         ThreadManager var2 = ThreadManager.Companion.getINSTANCE();
         AppManagerKt$$ExternalSyntheticLambda0 var1 = new AppManagerKt$$ExternalSyntheticLambda0(var0);
         var2.setExecutors(var1);
      } catch (Exception var3) {
         var3.printStackTrace();
         var0.invoke(false);
      }

   }

   // $FF: synthetic method
   public static void uninstallOtherApp$default(Function1 var0, int var1, Object var2) {
      if ((var1 & 1) != 0) {
         var0 = (Function1)null.INSTANCE;
      }

      uninstallOtherApp(var0);
   }

   private static final void uninstallOtherApp$lambda_28/* $FF was: uninstallOtherApp$lambda-28*/(Function1 var0) {
      Intrinsics.checkNotNullParameter(var0, "$callback");
      Application var5 = application;
      long var1 = 0L;
      long var3 = var1;
      if (var5 != null) {
         PackageManager var8 = var5.getPackageManager();
         var3 = var1;
         if (var8 != null) {
            List var9 = var8.getInstalledPackages(0);
            var3 = var1;
            if (var9 != null) {
               Iterator var10 = ((Iterable)var9).iterator();

               while(true) {
                  var3 = var1;
                  if (!var10.hasNext()) {
                     break;
                  }

                  PackageInfo var6 = (PackageInfo)var10.next();
                  String var7 = var6.packageName;
                  Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                  if (!StringsKt.startsWith$default(var7, "com.mediatek.", false, 2, (Object)null)) {
                     var7 = var6.packageName;
                     Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                     if (!StringsKt.startsWith$default(var7, "com.android.", false, 2, (Object)null)) {
                        var7 = var6.packageName;
                        Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                        if (!StringsKt.startsWith$default(var7, "com.tct.", false, 2, (Object)null)) {
                           var7 = var6.packageName;
                           Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                           if (!StringsKt.startsWith$default(var7, "com.jrdcom.", false, 2, (Object)null)) {
                              var7 = var6.packageName;
                              Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                              if (!StringsKt.startsWith$default(var7, "android.", false, 2, (Object)null)) {
                                 var7 = var6.packageName;
                                 Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                 if (!StringsKt.startsWith$default(var7, "com.synaptics.", false, 2, (Object)null)) {
                                    var7 = var6.packageName;
                                    Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                    if (!StringsKt.startsWith$default(var7, "com.mtk.", false, 2, (Object)null)) {
                                       var7 = var6.packageName;
                                       Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                       if (!StringsKt.startsWith$default(var7, "com.wapi.", false, 2, (Object)null)) {
                                          var7 = var6.packageName;
                                          Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                          if (!StringsKt.startsWith$default(var7, "com.tcl.", false, 2, (Object)null)) {
                                             var7 = var6.packageName;
                                             Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                             if (!StringsKt.startsWith$default(var7, "com.google.", false, 2, (Object)null)) {
                                                var7 = var6.packageName;
                                                Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                                if (!StringsKt.startsWith$default(var7, "com.baidu.map.location", false, 2, (Object)null)) {
                                                   var7 = var6.packageName;
                                                   Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                                   if (!StringsKt.startsWith$default(var7, "com.alcatel.", false, 2, (Object)null)) {
                                                      var7 = var6.packageName;
                                                      Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                                      if (!StringsKt.startsWith$default(var7, "com.goodix.", false, 2, (Object)null)) {
                                                         var7 = var6.packageName;
                                                         Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                                         if (!StringsKt.startsWith$default(var7, "com.tpln.", false, 2, (Object)null)) {
                                                            var7 = var6.packageName;
                                                            Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                                            if (!StringsKt.startsWith$default(var7, "com.ReadApp.", false, 2, (Object)null)) {
                                                               var7 = var6.packageName;
                                                               Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                                               if (!StringsKt.startsWith$default(var7, "com.ReadAppTest.", false, 2, (Object)null)) {
                                                                  var7 = var6.packageName;
                                                                  Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                                                  if (!StringsKt.startsWith$default(var7, "com.ienglish.", false, 2, (Object)null)) {
                                                                     var7 = var6.packageName;
                                                                     Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                                                     if (!StringsKt.startsWith$default(var7, "com.tp.", false, 2, (Object)null)) {
                                                                        var7 = var6.packageName;
                                                                        Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                                                        if (!StringsKt.startsWith$default(var7, "com.gd.", false, 2, (Object)null)) {
                                                                           var7 = var6.packageName;
                                                                           Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                                                           if (!StringsKt.startsWith$default(var7, "com.reading.", false, 2, (Object)null)) {
                                                                              var7 = var6.packageName;
                                                                              Intrinsics.checkNotNullExpressionValue(var7, "it.packageName");
                                                                              if (!StringsKt.startsWith$default(var7, "com.sohu.", false, 2, (Object)null) && !var6.packageName.equals("android") && !var6.packageName.equals("com.jrdcom") && !var6.packageName.equals("com.mediatek") && !var6.packageName.equals("com.example") && !var6.packageName.equals("io.geph.android") && !var6.packageName.equals("com.alibaba.android.rimet") && !var6.packageName.equals("com.mdiwebma.screenshot") && !var6.packageName.equals("in.zhaoj.shadowsocksrr")) {
                                                                                 ++var1;
                                                                                 MdmUtils.Companion.getINSTANCE().silentUninstall(var6.packageName);
                                                                              }
                                                                           }
                                                                        }
                                                                     }
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      Thread.sleep((long)1000 * var3);
      var0.invoke(true);
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[ChannelType.values().length];
         var0[ChannelType.IEnglish.ordinal()] = 1;
         var0[ChannelType.IFrench.ordinal()] = 2;
         var0[ChannelType.IInternational.ordinal()] = 3;
         var0[ChannelType.IChinese.ordinal()] = 4;
         var0[ChannelType.ITextWins.ordinal()] = 5;
         var0[ChannelType.IFrenchInternational.ordinal()] = 6;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
