package com.tpln.core.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.wintech.AllDevicePolicyManager;
import com.i3.mdm.IMdmInterface;
import com.i3.mdm.IMdmProxy;
import com.i3.mdm.IenglishModel;
import com.mid.yuandaolibrary.YuanDaoInterface;
import com.tpln.core.R.string;
import com.tpln.core.storage.TPSKV;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b#\n\u0002\u0010\t\n\u0002\bP\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ¨\u00012\u00020\u0001:\u0002¨\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\r\u001a\u00020\u00042\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tJ\u0018\u0010\u000f\u001a\u00020\u00042\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\nJ\u0006\u0010\u0012\u001a\u00020\u0004J\u0006\u0010\u0013\u001a\u00020\u0004J\u0006\u0010\u0014\u001a\u00020\u0004J\u0006\u0010\u0015\u001a\u00020\u0004J\u0006\u0010\u0016\u001a\u00020\u0004J\u0006\u0010\u0017\u001a\u00020\u0004J\u0006\u0010\u0018\u001a\u00020\u0004J\u0018\u0010\u0019\u001a\u00020\u00042\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tJ\u0018\u0010\u001a\u001a\u00020\u00042\u0010\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tJ\u0014\u0010\u001b\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u0010\u0010\u001d\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u0006\u0010!\u001a\u00020\u0004J\b\u0010\"\u001a\u0004\u0018\u00010\nJ\b\u0010#\u001a\u0004\u0018\u00010\nJ\b\u0010$\u001a\u0004\u0018\u00010\nJ\u000e\u0010%\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u000e\u0010&\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\b\u0010(\u001a\u0004\u0018\u00010\nJ\u0006\u0010)\u001a\u00020\u0004J\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u0012\u0010+\u001a\u0004\u0018\u00010\n2\b\u0010,\u001a\u0004\u0018\u00010\nJ\u0012\u0010-\u001a\u0004\u0018\u00010.2\b\u0010,\u001a\u0004\u0018\u00010\nJ\u0016\u0010/\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u00100\u001a\u000201J\u0006\u00102\u001a\u00020\u0011J\u0006\u00103\u001a\u00020\u0011J\u0006\u00104\u001a\u00020\u0011J\b\u00105\u001a\u00020\u0004H\u0002J\u0006\u00106\u001a\u00020\u0011J\u000e\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0004J\u0006\u00109\u001a\u00020\u0004J\u0006\u0010:\u001a\u00020\u0011J\u0006\u0010;\u001a\u00020\u0004J\u0006\u0010<\u001a\u00020\u0004J\u0006\u0010=\u001a\u00020\u0004J\u0006\u0010>\u001a\u00020\u0004J\u0018\u0010?\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010@\u001a\u00020\u0004J\u000e\u0010A\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u0004J\u0018\u0010C\u001a\u00020\u00042\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tJ\u0018\u0010D\u001a\u00020\u00042\u0010\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tJ\u0006\u0010E\u001a\u00020\u0004J\u0006\u0010F\u001a\u00020\u0004J\u0006\u0010G\u001a\u00020\u0004J\u0006\u0010H\u001a\u00020\u0004J\u0006\u0010I\u001a\u00020\u0004J\u0006\u0010J\u001a\u00020\u0004J\u0006\u0010K\u001a\u00020\u0004J\u0006\u0010L\u001a\u00020\u0004J\u0006\u0010M\u001a\u00020\u0004J\u0006\u0010N\u001a\u00020\u0004J\u0010\u0010O\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\nJ\u0014\u0010P\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u001a\u0010Q\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010R\u001a\u0004\u0018\u00010\nJ\u000e\u0010S\u001a\u00020\u00042\u0006\u0010T\u001a\u00020UJ\u0006\u0010V\u001a\u00020\u0004J\u0006\u0010W\u001a\u00020\u0004J\u000e\u0010X\u001a\u00020\u00042\u0006\u0010Y\u001a\u00020\u0004J\u0010\u0010Z\u001a\u00020\u00042\b\u0010[\u001a\u0004\u0018\u00010\nJ\u000e\u0010\\\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0004J\u000e\u0010]\u001a\u00020\u00042\u0006\u0010^\u001a\u000201J\u000e\u0010_\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004J\u0006\u0010`\u001a\u00020\u0004J\u0006\u0010a\u001a\u00020\u0004J\u0006\u0010b\u001a\u00020\u0004J\u0006\u0010c\u001a\u00020\u0004J\u0006\u0010d\u001a\u00020\u0004J\u001a\u0010e\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010f\u001a\u0004\u0018\u00010\nJ\u0006\u0010g\u001a\u00020\u0004J\u000e\u0010h\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004J\u0006\u0010i\u001a\u00020\u0004J\u0006\u0010j\u001a\u00020\u0004J \u0010k\u001a\u00020\u00042\u0010\u0010l\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t2\u0006\u0010m\u001a\u000201J\u0006\u0010n\u001a\u00020\u0004J\u0006\u0010o\u001a\u00020\u0004J\u0006\u0010p\u001a\u00020\u0004J\u0006\u0010q\u001a\u00020\u0004J\u0016\u0010r\u001a\u00020\u00042\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tJ\u0006\u0010s\u001a\u00020\u0004J\u0006\u0010t\u001a\u00020\u0004J\u0006\u0010u\u001a\u00020\u0004J\u0006\u0010v\u001a\u00020\u0004J\u0006\u0010w\u001a\u00020\u0004J\u0006\u0010x\u001a\u00020\u0004J\u0006\u0010y\u001a\u00020\u0004J\u0006\u0010z\u001a\u00020\u0004J\u000e\u0010{\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u0004J\u0006\u0010|\u001a\u00020\u0004J\u0006\u0010}\u001a\u00020\u0004J\u0006\u0010~\u001a\u00020\u0004J\u0006\u0010\u007f\u001a\u00020\u0004J\u000f\u0010\u0080\u0001\u001a\u00020\u00042\u0006\u0010m\u001a\u000201J\u000f\u0010\u0081\u0001\u001a\u00020\u00042\u0006\u0010m\u001a\u000201J\u0007\u0010\u0082\u0001\u001a\u00020\u0004J\u0007\u0010\u0083\u0001\u001a\u00020\u0004J\u0007\u0010\u0084\u0001\u001a\u00020\u0004J\u0007\u0010\u0085\u0001\u001a\u00020\u0004J\u0012\u0010\u0086\u0001\u001a\u00020\u00042\t\u0010\u0087\u0001\u001a\u0004\u0018\u00010\nJ\u001a\u0010\u0088\u0001\u001a\u00020\u00042\u0011\u0010\u0089\u0001\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tJ\u0019\u0010\u008a\u0001\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010@\u001a\u00020\u0004J\u0007\u0010\u008b\u0001\u001a\u00020\u0004J\u0007\u0010\u008c\u0001\u001a\u00020\u0004J\u0010\u0010\u008d\u0001\u001a\u00020\u00112\u0007\u0010\u008e\u0001\u001a\u00020\u0004J\u0010\u0010\u008f\u0001\u001a\u00020\u00112\u0007\u0010\u0090\u0001\u001a\u00020\u0004J\u0012\u0010\u0091\u0001\u001a\u00020\u00042\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\nJ\u0007\u0010\u0093\u0001\u001a\u00020\u0004J\u0007\u0010\u0094\u0001\u001a\u00020\u0004J\u0007\u0010\u0095\u0001\u001a\u00020\u0004J\u0007\u0010\u0096\u0001\u001a\u00020\u0004J\u0007\u0010\u0097\u0001\u001a\u00020\u0004J\u0007\u0010\u0098\u0001\u001a\u00020\u0004J\u0007\u0010\u0099\u0001\u001a\u00020\u0004J\u0007\u0010\u009a\u0001\u001a\u00020\u0004J\u0007\u0010\u009b\u0001\u001a\u00020\u0004J\u0007\u0010\u009c\u0001\u001a\u00020\u0004J\u0007\u0010\u009d\u0001\u001a\u00020\u0011J\u001b\u0010\u009e\u0001\u001a\u00020\u00042\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\n2\u0007\u0010\u009f\u0001\u001a\u00020\u0004J%\u0010 \u0001\u001a\u00020\u00042\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010\n2\b\u0010,\u001a\u0004\u0018\u00010\n2\u0007\u0010\u009f\u0001\u001a\u00020\u0004J\u0012\u0010¡\u0001\u001a\u00020\u00042\t\u0010¢\u0001\u001a\u0004\u0018\u00010\nJ\u0011\u0010£\u0001\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\nJ\u001d\u0010¤\u0001\u001a\u00020\u00042\b\u0010¥\u0001\u001a\u00030¦\u0001H\u0086@ø\u0001\u0000¢\u0006\u0003\u0010§\u0001R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006©\u0001"},
   d2 = {"Lcom/tpln/core/utils/MdmUtils;", "", "()V", "isInitSuccess", "", "()Z", "setInitSuccess", "(Z)V", "thirdAppPkgList", "", "", "getThirdAppPkgList", "()Ljava/util/List;", "addAppInstallWhiteList", "packageName", "addAppUninstallBlackList", "clearAppData", "", "clearAppInstallWhiteList", "clearAppUninstallBlackList", "clearHomeLauncher", "clearLockScreen", "clearNetworkWhiteList", "clearSandbox", "clearUidAppList", "delAppInstallWhiteList", "delAppUninstallBlackList", "delNotificationWhiteList", "packageNames", "forceStopApp", "getAppInstallWhiteList", "getAppRulePackageList", "getAppUnInstallBlackList", "getColorBlindnessState", "getCountryCode", "getCurrentTime", "getCurrentTimezone", "getDefaultEnabledPermissions", "getDenyAppPackageNameList", "getForbidenAppList", "getMACaddress", "getNightModeState", "getNotificationWhiteList", "getSilentInstallReturnCode", "pkg", "getSilentInstallUri", "Landroid/net/Uri;", "getWebWhiteList", "var2", "", "i3PadCloseWhiteList", "isDebugMode", "isOnline", "isSupportEyeProtection", "openDialPage", "openNightModel", "isOpen", "operOta", "reboot", "setADBDisable", "setADBEnable", "setApnDisable", "setApnEnable", "setAppAccessNetwork", "allow", "setAppCanDisplayAbove", "enable", "setAppDisable", "setAppEnable", "setBackDisable", "setBackEnable", "setBackGone", "setBackVisible", "setBluetoothDisable", "setBluetoothEnable", "setCameraDisable", "setCameraEnable", "setColorBlindnessDisable", "setColorBlindnessEnable", "setDefaultBrowser", "setDefaultEnabledPermissions", "setDeviceAdministrators", "className", "setDeviceDate", "time", "", "setDeviceReboot", "setDeviceShutDown", "setDeviceSleeporWakeup", "on", "setDeviceTimezone", "timeZoneId", "setDistanceInduction", "setDistanceInductionDistance", "distanceNumber", "setEnableGlobalNetwork", "setGpsDisable", "setGpsEnable", "setHomeDisable", "setHomeEnable", "setHomeGone", "setHomeLauncher", "classPath", "setHomeVisible", "setInstallNonMarketApp", "setMTPDisable", "setMTPEnable", "setNetworkWhiteList", "whiteList", "type", "setNfcDisable", "setNfcEnable", "setNotificationDisable", "setNotificationEnable", "setNotificationWhiteList", "setPowerKeyDisable", "setPowerKeyEnable", "setRecentDisable", "setRecentEnable", "setRecentGone", "setRecentVisible", "setRecordDisable", "setRecordEnable", "setRotatingScreen", "setSDOTGDisable", "setSDOTGEnable", "setScreenShotGone", "setScreenShotVisible", "setSettingOptionGone", "setSettingOptionVisible", "setStatusBarDropDisable", "setStatusBarDropEnable", "setStatusBarGone", "setStatusBarVisible", "setStatusItem", "tilesDefault", "setUidToAppList", "pkgList", "setUsageAccessDetails", "setUsbDisable", "setUsbEnable", "setUserCanMakeCalls", "canMakeCalls", "setUserCanReceiveCalls", "canReceiveCalls", "setVideo", "path", "setVolAddDisable", "setVolAddEnable", "setVolAddGone", "setVolAddVisible", "setVolSubDisable", "setVolSubEnable", "setVolSubGone", "setVolSubVisible", "setWifiAdvanceDisable", "setWifiAdvanceEnable", "shutdown", "silentInstall", "autoLaunch", "silentInstallForResult", "silentScreenShot", "ScreenshotPath", "silentUninstall", "updateSystemLocale", "mLocale", "Ljava/util/Locale;", "(Ljava/util/Locale;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MdmUtils {
   public static final Companion Companion;
   private static final Lazy<MdmUtils> INSTANCE$delegate;
   private static final AllDevicePolicyManager allDevicePolicyManager;
   private static final boolean isTCLOpenSilentAndPhone;
   private boolean isInitSuccess;

   static {
      Object var1 = null;
      Companion = new Companion((DefaultConstructorMarker)null);
      INSTANCE$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      boolean var0;
      if ((double)Build.TIME >= 1.59980889E12) {
         var0 = true;
      } else {
         var0 = false;
      }

      isTCLOpenSilentAndPhone = var0;
      Application var2 = AppManagerKt.getApplication();
      if (var2 != null) {
         var1 = var2.getSystemService("wintech");
      }

      allDevicePolicyManager = (AllDevicePolicyManager)var1;
   }

   public MdmUtils() {
      PadType var6 = AppManagerKt.getDeviceType();
      int var1 = MdmUtils.WhenMappings.$EnumSwitchMapping$0[var6.ordinal()];
      boolean var3 = false;
      boolean var5 = false;
      boolean var4 = false;
      boolean var2 = false;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 4) {
                  TPSKV.INSTANCE.setPadType(0);
               } else {
                  label45: {
                     try {
                        IenglishModel var11 = new IenglishModel();
                        IMdmProxy.init((IMdmInterface)var11);
                        TPSKV.INSTANCE.setPadType(2);
                     } catch (Exception var10) {
                        L.e(var10.getMessage());
                        break label45;
                     }

                     var2 = true;
                  }

                  this.isInitSuccess = var2;
               }
            } else {
               label41: {
                  try {
                     com.ienglish.mdm.IenglishModel var12 = new com.ienglish.mdm.IenglishModel();
                     com.ienglish.mdm.IMdmProxy.init((com.ienglish.mdm.IMdmInterface)var12);
                     TPSKV.INSTANCE.setPadType(1);
                  } catch (Exception var9) {
                     var2 = var3;
                     break label41;
                  }

                  var2 = true;
               }

               this.isInitSuccess = var2;
            }
         } else {
            label37: {
               try {
                  TPSKV.INSTANCE.setPadType(3);
               } catch (Exception var8) {
                  TPSKV.INSTANCE.setPadType(3);
                  var2 = var5;
                  break label37;
               }

               var2 = true;
            }

            this.isInitSuccess = var2;
         }
      } else {
         label33: {
            try {
               TPSKV.INSTANCE.setPadType(4);
            } catch (Exception var7) {
               TPSKV.INSTANCE.setPadType(4);
               var2 = var4;
               break label33;
            }

            var2 = true;
         }

         this.isInitSuccess = var2;
      }

   }

   private final boolean isSupportEyeProtection() {
      boolean var1;
      if (Build.TIME < 1611580464000L || AppManagerKt.getDeviceType() != PadType.I4 && AppManagerKt.getDeviceType() != PadType.I5NORMAL) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public final boolean addAppInstallWhiteList(List<String> var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().addAppInstallWhiteList((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().addAppInstallWhiteList((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.addAppInstallWhiteList((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean addAppUninstallBlackList(List<String> var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().addAppUninstallBlackList((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().addAppUninstallBlackList((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.addAppUninstallBlackList((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final void clearAppData(String var1) {
      Intrinsics.checkNotNullParameter(var1, "packageName");

      Exception var10000;
      label53: {
         boolean var10001;
         Application var2;
         try {
            var2 = AppManagerKt.getApplication();
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label53;
         }

         Object var8;
         if (var2 != null) {
            try {
               var8 = var2.getSystemService("activity");
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label53;
            }
         } else {
            var8 = null;
         }

         ActivityManager var9;
         label37: {
            try {
               if (var8 instanceof ActivityManager) {
                  var9 = (ActivityManager)var8;
                  break label37;
               }
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label53;
            }

            var9 = null;
         }

         try {
            ActivityManager.class.getMethod("clearApplicationUserData", String.class, Class.forName("android.content.pm.IPackageDataObserver")).invoke(var9, var1, null);
            return;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
   }

   public final boolean clearAppInstallWhiteList() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().clearAppInstallWhiteList((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().clearAppInstallWhiteList((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.clearAppInstallWhiteList((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean clearAppUninstallBlackList() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().clearAppUninstallBlackList((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().clearAppUninstallBlackList((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.clearAppUninstallBlackList((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean clearHomeLauncher() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().clearHomeLauncher((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().clearHomeLauncher((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.clearHomeLauncher((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean clearLockScreen() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().clearLockScreen((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().clearLockScreen((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.clearLockScreen((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean clearNetworkWhiteList() {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().clearNetworkWhiteList((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().clearNetworkWhiteList((Context)AppManagerKt.getApplication());
      } else {
         TPSKV.INSTANCE.getPadType();
         return false;
      }
   }

   public final boolean clearSandbox() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().clearSandbox((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().clearSandbox((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.clearSandbox((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean clearUidAppList() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().clearUidAppList((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().clearUidAppList((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.clearUidAppList((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean delAppInstallWhiteList(List<String> var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().delAppInstallWhiteList((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().delAppInstallWhiteList((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.delAppInstallWhiteList((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean delAppUninstallBlackList(List<String> var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().delAppUninstallBlackList((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().delAppUninstallBlackList((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.delAppUninstallBlackList((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean delNotificationWhiteList(List<String> var1) {
      Intrinsics.checkNotNullParameter(var1, "packageNames");
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return false;
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.delNotificationWhiteList((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean forceStopApp(String var1) {
      boolean var3 = false;

      boolean var2;
      label73: {
         boolean var10001;
         try {
            if (TPSKV.INSTANCE.getPadType() == 3) {
               return false;
            }
         } catch (Exception var9) {
            var10001 = false;
            break label73;
         }

         try {
            if (TPSKV.INSTANCE.getPadType() == 1) {
               return com.ienglish.mdm.IMdmProxy.obtain().forceStopApp((Context)AppManagerKt.getApplication(), var1);
            }
         } catch (Exception var8) {
            var10001 = false;
            break label73;
         }

         try {
            if (TPSKV.INSTANCE.getPadType() == 2) {
               return IMdmProxy.obtain().forceStopApp((Context)AppManagerKt.getApplication(), var1);
            }
         } catch (Exception var10) {
            var10001 = false;
            break label73;
         }

         var2 = var3;

         AllDevicePolicyManager var5;
         try {
            if (TPSKV.INSTANCE.getPadType() != 4) {
               return var2;
            }

            var5 = allDevicePolicyManager;
         } catch (Exception var7) {
            var10001 = false;
            break label73;
         }

         var2 = var3;
         if (var5 == null) {
            return var2;
         }

         boolean var4;
         try {
            var4 = var5.forceStopApp((Context)AppManagerKt.getApplication(), var1);
         } catch (Exception var6) {
            var10001 = false;
            break label73;
         }

         var2 = var3;
         if (var4) {
            var2 = true;
         }

         return var2;
      }

      var2 = var3;
      return var2;
   }

   public final List<String> getAppInstallWhiteList() {
      int var1 = TPSKV.INSTANCE.getPadType();
      Object var3 = null;
      if (var1 == 3) {
         return null;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().getAppInstallWhiteList((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().getAppInstallWhiteList((Context)AppManagerKt.getApplication());
      } else {
         List var2 = (List)var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = (List)var3;
            if (var4 != null) {
               var2 = var4.getAppInstallWhiteList((Context)AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public final List<String> getAppRulePackageList() {
      int var1 = TPSKV.INSTANCE.getPadType();
      Object var3 = null;
      if (var1 == 3) {
         return null;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().getAppRulePackageList((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().getAppRulePackageList((Context)AppManagerKt.getApplication());
      } else {
         List var2 = (List)var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = (List)var3;
            if (var4 != null) {
               var2 = var4.getAppRulePackageList((Context)AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public final List<String> getAppUnInstallBlackList() {
      int var1 = TPSKV.INSTANCE.getPadType();
      Object var3 = null;
      if (var1 == 3) {
         return null;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().getAppUnInstallBlackList((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().getAppUnInstallBlackList((Context)AppManagerKt.getApplication());
      } else {
         List var2 = (List)var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = (List)var3;
            if (var4 != null) {
               var2 = var4.getAppUnInstallBlackList((Context)AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public final boolean getColorBlindnessState() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else {
         boolean var2;
         if (TPSKV.INSTANCE.getPadType() == 1) {
            var2 = var3;
            if (this.isSupportEyeProtection()) {
               return com.ienglish.mdm.IMdmProxy.obtain().getColorBlindnessState((Context)AppManagerKt.getApplication());
            }
         } else {
            if (TPSKV.INSTANCE.getPadType() == 2) {
               return false;
            }

            var2 = var3;
            if (TPSKV.INSTANCE.getPadType() == 4) {
               AllDevicePolicyManager var4 = allDevicePolicyManager;
               var2 = var3;
               if (var4 != null) {
                  var2 = var3;
                  if (var4.getColorBlindnessState((Context)AppManagerKt.getApplication())) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   public final String getCountryCode() {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return "";
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return "";
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return "";
      } else if (TPSKV.INSTANCE.getPadType() == 4) {
         AllDevicePolicyManager var1 = allDevicePolicyManager;
         String var2;
         if (var1 != null) {
            var2 = var1.getCountryCode((Context)AppManagerKt.getApplication());
         } else {
            var2 = null;
         }

         return var2;
      } else {
         return "";
      }
   }

   public final String getCurrentTime() {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return "";
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return "";
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return "";
      } else if (TPSKV.INSTANCE.getPadType() == 4) {
         AllDevicePolicyManager var1 = allDevicePolicyManager;
         String var2;
         if (var1 != null) {
            var2 = var1.getCurrentTime((Context)AppManagerKt.getApplication());
         } else {
            var2 = null;
         }

         return var2;
      } else {
         return "";
      }
   }

   public final String getCurrentTimezone() {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return "";
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return "";
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return "";
      } else if (TPSKV.INSTANCE.getPadType() == 4) {
         AllDevicePolicyManager var1 = allDevicePolicyManager;
         String var2;
         if (var1 != null) {
            var2 = var1.getCurrentTimezone((Context)AppManagerKt.getApplication());
         } else {
            var2 = null;
         }

         return var2;
      } else {
         return "";
      }
   }

   public final List<String> getDefaultEnabledPermissions() {
      List var1 = null;

      Exception var10000;
      label32: {
         boolean var10001;
         AllDevicePolicyManager var2;
         try {
            if (TPSKV.INSTANCE.getPadType() != 4) {
               return null;
            }

            var2 = allDevicePolicyManager;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
            break label32;
         }

         if (var2 != null) {
            try {
               var1 = var2.getDefaultEnabledPermissions((Context)AppManagerKt.getApplication());
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
               break label32;
            }
         }

         return var1;
      }

      Exception var5 = var10000;
      var5.printStackTrace();
      return null;
   }

   public final List<String> getDenyAppPackageNameList() {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return null;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().getDenyAppPackageNameList((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().getDenyAppPackageNameList((Context)AppManagerKt.getApplication());
      } else {
         TPSKV.INSTANCE.getPadType();
         return null;
      }
   }

   public final List<String> getForbidenAppList() {
      int var1 = TPSKV.INSTANCE.getPadType();
      Object var3 = null;
      if (var1 == 3) {
         return null;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().getForbidenAppList((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().getForbidenAppList((Context)AppManagerKt.getApplication());
      } else {
         List var2 = (List)var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = (List)var3;
            if (var4 != null) {
               var2 = var4.getForbidenAppList((Context)AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public final String getMACaddress() {
      int var1 = TPSKV.INSTANCE.getPadType();
      Object var3 = null;
      if (var1 == 3) {
         return null;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().getMACaddress((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().getMACaddress((Context)AppManagerKt.getApplication());
      } else {
         String var2 = (String)var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = (String)var3;
            if (var4 != null) {
               var2 = var4.getMACaddress((Context)AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public final boolean getNightModeState() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else {
         boolean var2;
         if (TPSKV.INSTANCE.getPadType() == 1) {
            var2 = var3;
            if (this.isSupportEyeProtection()) {
               return com.ienglish.mdm.IMdmProxy.obtain().getNightModeState((Context)AppManagerKt.getApplication());
            }
         } else {
            if (TPSKV.INSTANCE.getPadType() == 2) {
               return false;
            }

            var2 = var3;
            if (TPSKV.INSTANCE.getPadType() == 4) {
               AllDevicePolicyManager var4 = allDevicePolicyManager;
               var2 = var3;
               if (var4 != null) {
                  var2 = var3;
                  if (var4.getNightModeState((Context)AppManagerKt.getApplication())) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   public final List<String> getNotificationWhiteList() {
      int var1 = TPSKV.INSTANCE.getPadType();
      Object var3 = null;
      if (var1 == 3) {
         return null;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return null;
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return null;
      } else {
         List var2 = (List)var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = (List)var3;
            if (var4 != null) {
               var2 = var4.getNotificationWhiteList((Context)AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public final String getSilentInstallReturnCode(String var1) {
      if (this.isInitSuccess) {
         if (TPSKV.INSTANCE.getPadType() == 3) {
            return "-1&-1";
         }

         if (TPSKV.INSTANCE.getPadType() == 1) {
            return com.ienglish.mdm.IMdmProxy.obtain().getSilentInstallReturnCode(var1);
         }

         TPSKV.INSTANCE.getPadType();
      }

      return "-1&-1";
   }

   public final Uri getSilentInstallUri(String var1) {
      if (this.isInitSuccess) {
         if (TPSKV.INSTANCE.getPadType() == 3) {
            return null;
         }

         if (TPSKV.INSTANCE.getPadType() == 1) {
            return com.ienglish.mdm.IMdmProxy.obtain().getSilentInstallUri(var1);
         }

         TPSKV.INSTANCE.getPadType();
      }

      return null;
   }

   public final List<String> getThirdAppPkgList() {
      int var1 = TPSKV.INSTANCE.getPadType();
      Object var3 = null;
      if (var1 == 3) {
         return null;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().getThirdAppPkgList();
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().getThirdAppPkgList();
      } else {
         List var2 = (List)var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = (List)var3;
            if (var4 != null) {
               var2 = var4.getThirdAppPkgList((Context)AppManagerKt.getApplication());
            }
         }

         return var2;
      }
   }

   public final List<String> getWebWhiteList(int var1) {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return null;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().getWebWhiteList((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().getWebWhiteList((Context)AppManagerKt.getApplication());
      } else {
         TPSKV.INSTANCE.getPadType();
         return null;
      }
   }

   public final void i3PadCloseWhiteList() {
      // $FF: Couldn't be decompiled
   }

   public final void isDebugMode() {
      this.setADBEnable();
      this.setSDOTGEnable();
      this.setRecentEnable();
      this.setRecentVisible();
      this.setHomeEnable();
   }

   public final boolean isInitSuccess() {
      return this.isInitSuccess;
   }

   public final void isOnline() {
      if (AppManagerKt.getDeviceType() != PadType.I5) {
         this.setInstallNonMarketApp(true);
         if (!AppManagerKt.getDebugConfig()) {
            boolean var1 = TextUtils.isEmpty((CharSequence)TPSKV.INSTANCE.getLoginName());
            String var3 = null;
            if (var1 || !StringsKt.equals$default(ResourceUtils.getString(string.user_name), TPSKV.INSTANCE.getLoginName(), false, 2, (Object)null) || !StringsKt.equals$default(ResourceUtils.getString(string.user_pwd), TPSKV.INSTANCE.getPassword(), false, 2, (Object)null)) {
               this.setUsbDisable();
               this.setADBDisable();
               if (AppManagerKt.isSupportDeskTop()) {
                  this.setHomeEnable();
               } else {
                  Application var2 = AppManagerKt.getApplication();
                  String var5;
                  if (var2 != null) {
                     var5 = var2.getPackageName();
                  } else {
                     var5 = null;
                  }

                  Application var4 = AppManagerKt.getApplication();
                  if (var4 != null) {
                     var3 = var4.getString(string.sethome_path_for_launcher);
                  }

                  this.setHomeLauncher(var5, var3);
                  this.setHomeDisable();
               }

               this.setNotificationDisable();
               this.setRecentDisable();
               this.setRecentGone();
               this.setSDOTGDisable();
               return;
            }
         }

         this.isDebugMode();
      }
   }

   public final void openDialPage() {
      if (TPSKV.INSTANCE.getPadType() != 3) {
         if (TPSKV.INSTANCE.getPadType() == 1) {
            Intent var2 = new Intent("android.intent.action.DIAL");
            var2.setFlags(268435456);
            Application var1 = AppManagerKt.getApplication();
            if (var1 != null) {
               var1.startActivity(var2);
            }
         } else {
            if (TPSKV.INSTANCE.getPadType() == 2) {
               return;
            }

            if (TPSKV.INSTANCE.getPadType() == 4) {
               AllDevicePolicyManager var3 = allDevicePolicyManager;
               if (var3 != null) {
                  var3.openContactsDialPage((Context)AppManagerKt.getApplication());
               }
            }
         }

      }
   }

   public final boolean openNightModel(boolean var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else {
         boolean var3;
         if (TPSKV.INSTANCE.getPadType() == 1) {
            var3 = var4;
            if (this.isSupportEyeProtection()) {
               return com.ienglish.mdm.IMdmProxy.obtain().setNightMode((Context)AppManagerKt.getApplication(), var1);
            }
         } else {
            if (TPSKV.INSTANCE.getPadType() == 2) {
               return false;
            }

            var3 = var4;
            if (TPSKV.INSTANCE.getPadType() == 4) {
               AllDevicePolicyManager var5 = allDevicePolicyManager;
               var3 = var4;
               if (var5 != null) {
                  var3 = var4;
                  if (var5.setNightMode((Context)AppManagerKt.getApplication(), var1)) {
                     var3 = true;
                  }
               }
            }
         }

         return var3;
      }
   }

   public final boolean operOta() {
      Exception var10000;
      label91: {
         int var1;
         boolean var10001;
         try {
            var1 = TPSKV.INSTANCE.getPadType();
         } catch (Exception var13) {
            var10000 = var13;
            var10001 = false;
            break label91;
         }

         if (var1 == 3) {
            label94: {
               Application var2;
               Intent var3;
               try {
                  var3 = new Intent("com.tcl.ota.action.VIEW_FIRMWARE");
                  var2 = AppManagerKt.getApplication();
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label94;
               }

               if (var2 == null) {
                  return true;
               }

               try {
                  var2.startActivity(var3);
                  return true;
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }
         } else {
            label95: {
               Intent var14;
               Application var17;
               label96: {
                  try {
                     if (TPSKV.INSTANCE.getPadType() == 1) {
                        var14 = new Intent("com.tcl.ota.action.VIEW_FIRMWARE");
                        var17 = AppManagerKt.getApplication();
                        break label96;
                     }
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label95;
                  }

                  try {
                     var1 = TPSKV.INSTANCE.getPadType();
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label95;
                  }

                  ComponentName var16;
                  if (var1 == 2) {
                     try {
                        var14 = new Intent("android.intent.action.MAIN");
                        var16 = new ComponentName("com.adups.fota", "com.adups.fota.GoogleOtaClient");
                        var14.setComponent(var16);
                        var17 = AppManagerKt.getApplication();
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label95;
                     }

                     if (var17 == null) {
                        return true;
                     }

                     try {
                        var17.startActivity(var14);
                        return true;
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                        break label95;
                     }
                  } else {
                     try {
                        if (TPSKV.INSTANCE.getPadType() != 4) {
                           return true;
                        }

                        var14 = new Intent("android.intent.action.MAIN");
                        var14.setFlags(268435456);
                        var16 = new ComponentName("com.tpln.baidu.ota", "com.baidu.ota.activity.LaunchActivity");
                        var14.setComponent(var16);
                        var17 = AppManagerKt.getApplication();
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label95;
                     }

                     if (var17 == null) {
                        return true;
                     }

                     try {
                        var17.startActivity(var14);
                        return true;
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label95;
                     }
                  }
               }

               if (var17 == null) {
                  return true;
               }

               try {
                  var17.startActivity(var14);
                  return true;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
               }
            }
         }
      }

      Exception var15 = var10000;
      var15.printStackTrace();
      return false;
   }

   public final void reboot() {
      // $FF: Couldn't be decompiled
   }

   public final boolean setADBDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setADBDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setADBDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setADBDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setADBEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setADBEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setADBEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setADBEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setApnDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setApnDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setApnDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setApnDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setApnEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setApnEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setApnEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setApnEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setAppAccessNetwork(String var1, boolean var2) {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setAppAccessNetwork((Context)AppManagerKt.getApplication(), var1, var2);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setAppAccessNetwork((Context)AppManagerKt.getApplication(), var1, var2);
      } else {
         TPSKV.INSTANCE.getPadType();
         return false;
      }
   }

   public final boolean setAppCanDisplayAbove(boolean var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      byte var3 = 0;
      if (var2 == 3) {
         var1 = var4;
      } else if (AppManagerKt.getDeviceType() == PadType.I4) {
         com.ienglish.mdm.IMdmProxy var7 = com.ienglish.mdm.IMdmProxy.obtain();
         Context var6 = (Context)AppManagerKt.getApplication();
         Application var5 = AppManagerKt.getApplication();
         var2 = var3;
         if (var5 != null) {
            ApplicationInfo var8 = var5.getApplicationInfo();
            var2 = var3;
            if (var8 != null) {
               var2 = var8.uid;
            }
         }

         var5 = AppManagerKt.getApplication();
         String var9;
         if (var5 != null) {
            var9 = var5.getPackageName();
         } else {
            var9 = null;
         }

         var1 = var7.setAppCanDisplayAbove(var6, var1, var2, var9);
      } else {
         TPSKV.INSTANCE.getPadType();
         var1 = var4;
      }

      return var1;
   }

   public final boolean setAppDisable(List<String> var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setAppDisable((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setAppDisable((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.setAppDisable((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean setAppEnable(List<String> var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setAppEnable((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setAppEnable((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.setAppEnable((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean setBackDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setBackDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setBackDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setBackDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setBackEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setBackEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setBackEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setBackEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setBackGone() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setBackGone((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setBackGone((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setBackGone((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setBackVisible() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setBackVisible((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setBackVisible((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setBackVisible((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setBluetoothDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setBluetoothDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setBluetoothDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setBluetoothDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setBluetoothEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setBluetoothEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setBluetoothEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setBluetoothEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setCameraDisable() {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setCameraDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setCameraDisable((Context)AppManagerKt.getApplication());
      } else {
         TPSKV.INSTANCE.getPadType();
         return false;
      }
   }

   public final boolean setCameraEnable() {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setCameraEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setCameraEnable((Context)AppManagerKt.getApplication());
      } else {
         TPSKV.INSTANCE.getPadType();
         return false;
      }
   }

   public final boolean setColorBlindnessDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else {
         var1 = TPSKV.INSTANCE.getPadType();
         boolean var2 = true;
         if (var1 == 1) {
            return com.ienglish.mdm.IMdmProxy.obtain().setColorBlindnessDisable((Context)AppManagerKt.getApplication());
         } else if (TPSKV.INSTANCE.getPadType() == 2) {
            try {
               YuanDaoInterface var6 = new YuanDaoInterface((Context)AppManagerKt.getApplication());
               var6.writeSimulateColorSpace("-1");
            } catch (Exception var5) {
               var2 = IMdmProxy.obtain().setColorBlindnessDisable((Context)AppManagerKt.getApplication());
            }

            return var2;
         } else {
            var2 = var3;
            if (TPSKV.INSTANCE.getPadType() == 4) {
               AllDevicePolicyManager var4 = allDevicePolicyManager;
               var2 = var3;
               if (var4 != null) {
                  var2 = var3;
                  if (var4.setColorBlindnessDisable((Context)AppManagerKt.getApplication())) {
                     var2 = true;
                  }
               }
            }

            return var2;
         }
      }
   }

   public final boolean setColorBlindnessEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else {
         var1 = TPSKV.INSTANCE.getPadType();
         boolean var2 = true;
         if (var1 == 1) {
            return com.ienglish.mdm.IMdmProxy.obtain().setColorBlindnessEnable((Context)AppManagerKt.getApplication());
         } else if (TPSKV.INSTANCE.getPadType() == 2) {
            try {
               YuanDaoInterface var6 = new YuanDaoInterface((Context)AppManagerKt.getApplication());
               var6.writeSimulateColorSpace("0");
            } catch (Exception var5) {
               var2 = IMdmProxy.obtain().setColorBlindnessEnable((Context)AppManagerKt.getApplication());
            }

            return var2;
         } else {
            var2 = var3;
            if (TPSKV.INSTANCE.getPadType() == 4) {
               AllDevicePolicyManager var4 = allDevicePolicyManager;
               var2 = var3;
               if (var4 != null) {
                  var2 = var3;
                  if (var4.setColorBlindnessEnable((Context)AppManagerKt.getApplication())) {
                     var2 = true;
                  }
               }
            }

            return var2;
         }
      }
   }

   public final boolean setDefaultBrowser(String var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setDefaultBrowser((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setDefaultBrowser((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.setDefaultBrowser((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final void setDefaultEnabledPermissions(List<String> var1) {
      Intrinsics.checkNotNullParameter(var1, "packageNames");

      Exception var10000;
      label31: {
         boolean var10001;
         AllDevicePolicyManager var2;
         try {
            if (TPSKV.INSTANCE.getPadType() != 4) {
               return;
            }

            var2 = allDevicePolicyManager;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
            break label31;
         }

         if (var2 == null) {
            return;
         }

         try {
            var2.setDefaultEnabledPermissions((Context)AppManagerKt.getApplication(), var1);
            return;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      Exception var5 = var10000;
      var5.printStackTrace();
   }

   public final boolean setDeviceAdministrators(String var1, String var2) {
      int var3 = TPSKV.INSTANCE.getPadType();
      boolean var5 = false;
      if (var3 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setDeviceAdministrators((Context)AppManagerKt.getApplication(), var1, var2);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setDeviceAdministrators((Context)AppManagerKt.getApplication(), var1, var2);
      } else {
         boolean var4 = var5;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var6 = allDevicePolicyManager;
            var4 = var5;
            if (var6 != null) {
               var4 = var5;
               if (var6.setDeviceAdministrators((Context)AppManagerKt.getApplication(), var1, var2)) {
                  var4 = true;
               }
            }
         }

         return var4;
      }
   }

   public final boolean setDeviceDate(long var1) {
      int var3 = TPSKV.INSTANCE.getPadType();
      boolean var5 = false;
      if (var3 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setDeviceDate((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setDeviceDate((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var4 = var5;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var6 = allDevicePolicyManager;
            var4 = var5;
            if (var6 != null) {
               var4 = var5;
               if (var6.setDeviceDate((Context)AppManagerKt.getApplication(), var1)) {
                  var4 = true;
               }
            }
         }

         return var4;
      }
   }

   public final boolean setDeviceReboot() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setDeviceReboot((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setDeviceReboot((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setDeviceReboot((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setDeviceShutDown() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setDeviceShutDown((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setDeviceShutDown((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setDeviceShutDown((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setDeviceSleeporWakeup(boolean var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setDeviceSleeporWakeup((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setDeviceSleeporWakeup((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.setDeviceSleeporWakeup((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean setDeviceTimezone(String var1) {
      boolean var3 = false;

      boolean var2;
      boolean var4;
      label90: {
         Exception var18;
         label91: {
            NoSuchMethodError var10000;
            label78: {
               boolean var10001;
               try {
                  if (TPSKV.INSTANCE.getPadType() == 3) {
                     return false;
                  }
               } catch (Exception var14) {
                  var18 = var14;
                  var10001 = false;
                  break label91;
               } catch (NoSuchMethodError var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label78;
               }

               try {
                  if (TPSKV.INSTANCE.getPadType() == 1) {
                     return com.ienglish.mdm.IMdmProxy.obtain().setDeviceTimezone((Context)AppManagerKt.getApplication(), var1);
                  }
               } catch (Exception var12) {
                  var18 = var12;
                  var10001 = false;
                  break label91;
               } catch (NoSuchMethodError var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label78;
               }

               try {
                  if (TPSKV.INSTANCE.getPadType() == 2) {
                     return com.ienglish.mdm.IMdmProxy.obtain().setDeviceTimezone((Context)AppManagerKt.getApplication(), var1);
                  }
               } catch (Exception var10) {
                  var18 = var10;
                  var10001 = false;
                  break label91;
               } catch (NoSuchMethodError var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label78;
               }

               AllDevicePolicyManager var5;
               try {
                  if (TPSKV.INSTANCE.getPadType() != 4) {
                     return false;
                  }

                  var5 = allDevicePolicyManager;
               } catch (Exception var8) {
                  var18 = var8;
                  var10001 = false;
                  break label91;
               } catch (NoSuchMethodError var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label78;
               }

               var2 = var3;
               if (var5 == null) {
                  return var2;
               }

               try {
                  var4 = var5.setDeviceTimezone((Context)AppManagerKt.getApplication(), var1);
                  break label90;
               } catch (Exception var6) {
                  var18 = var6;
                  var10001 = false;
                  break label91;
               } catch (NoSuchMethodError var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }

            NoSuchMethodError var16 = var10000;
            var16.printStackTrace();
            return false;
         }

         Exception var17 = var18;
         var17.printStackTrace();
         return false;
      }

      var2 = var3;
      if (var4) {
         var2 = true;
      }

      return var2;
   }

   public final boolean setDistanceInduction(boolean var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setDistanceInduction((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setDistanceInduction((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.setDistanceInduction((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean setDistanceInductionDistance(int var1) {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setDistanceInductionDistance((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setDistanceInductionDistance((Context)AppManagerKt.getApplication(), var1);
      } else {
         TPSKV.INSTANCE.getPadType();
         return false;
      }
   }

   public final boolean setEnableGlobalNetwork(boolean var1) {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setEnableGlobalNetwork((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setEnableGlobalNetwork((Context)AppManagerKt.getApplication(), var1);
      } else {
         TPSKV.INSTANCE.getPadType();
         return false;
      }
   }

   public final boolean setGpsDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setGpsDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setGpsDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setGpsDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setGpsEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setGpsEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setGpsEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setGpsEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setHomeDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setHomeDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() != 2) {
            var2 = var3;
            if (TPSKV.INSTANCE.getPadType() == 4) {
               AllDevicePolicyManager var4 = allDevicePolicyManager;
               var2 = var3;
               if (var4 != null) {
                  var2 = var3;
                  if (var4.setHomeDisable((Context)AppManagerKt.getApplication())) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   public final boolean setHomeEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setHomeEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setHomeEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setHomeEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setHomeGone() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setHomeGone((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setHomeGone((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setHomeGone((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setHomeLauncher(String var1, String var2) {
      int var3 = TPSKV.INSTANCE.getPadType();
      boolean var5 = false;
      if (var3 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setHomeLauncher((Context)AppManagerKt.getApplication(), var1, var2);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setHomeLauncher((Context)AppManagerKt.getApplication(), var1, var2);
      } else {
         boolean var4 = var5;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var6 = allDevicePolicyManager;
            var4 = var5;
            if (var6 != null) {
               var4 = var5;
               if (var6.setHomeLauncher((Context)AppManagerKt.getApplication(), var1)) {
                  var4 = true;
               }
            }
         }

         return var4;
      }
   }

   public final boolean setHomeVisible() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setHomeVisible((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setHomeVisible((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setHomeVisible((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final void setInitSuccess(boolean var1) {
      this.isInitSuccess = var1;
   }

   public final boolean setInstallNonMarketApp(boolean var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setInstallNonMarketApp((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setInstallNonMarketApp((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.setInstallNonMarketApp((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean setMTPDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setMTPDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setMTPDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setMTPDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setMTPEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setMTPEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setMTPEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setMTPEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setNetworkWhiteList(List<String> var1, int var2) {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setNetworkWhiteList((Context)AppManagerKt.getApplication(), var1, var2);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setNetworkWhiteList((Context)AppManagerKt.getApplication(), var1, var2);
      } else {
         TPSKV.INSTANCE.getPadType();
         return false;
      }
   }

   public final boolean setNfcDisable() {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setNfcDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setNfcDisable((Context)AppManagerKt.getApplication());
      } else {
         TPSKV.INSTANCE.getPadType();
         return false;
      }
   }

   public final boolean setNfcEnable() {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setNfcEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setNfcEnable((Context)AppManagerKt.getApplication());
      } else {
         TPSKV.INSTANCE.getPadType();
         return false;
      }
   }

   public final boolean setNotificationDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setNotificationDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setNotificationDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setNotificationDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setNotificationEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setNotificationEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setNotificationEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setNotificationEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setNotificationWhiteList(List<String> var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return false;
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.setNotificationWhiteList((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean setPowerKeyDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setPowerKeyDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setPowerKeyDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setPowerKeyDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setPowerKeyEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setPowerKeyEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setPowerKeyEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setPowerKeyEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setRecentDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setRecentDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setRecentDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setRecentDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setRecentEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setRecentEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setRecentEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setRecentEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setRecentGone() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setRecentGone((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setRecentGone((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setRecentGone((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setRecentVisible() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setRecentVisible((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setRecentVisible((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setRecentVisible((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setRecordDisable() {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setRecordDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setRecordDisable((Context)AppManagerKt.getApplication());
      } else {
         TPSKV.INSTANCE.getPadType();
         return false;
      }
   }

   public final boolean setRecordEnable() {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setRecordEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setRecordEnable((Context)AppManagerKt.getApplication());
      } else {
         TPSKV.INSTANCE.getPadType();
         return false;
      }
   }

   public final boolean setRotatingScreen(boolean var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setRotatingScreen((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setRotatingScreen((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.setRotatingScreen((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean setSDOTGDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setSDOTGDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setSDOTGDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setSDOTGDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setSDOTGEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setSDOTGEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setSDOTGEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setSDOTGEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setScreenShotGone() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setScreenShotGone((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setScreenShotGone((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setScreenShotDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setScreenShotVisible() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setScreenShotVisible((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setScreenShotVisible((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setScreenShotEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setSettingOptionGone(int var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setSettingOptionGone((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setSettingOptionGone((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.setSettingOptionGone((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean setSettingOptionVisible(int var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setSettingOptionVisible((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setSettingOptionVisible((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.setSettingOptionVisible((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean setStatusBarDropDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setStatusBarDropDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setStatusBarDropDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setStatusBarDropDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setStatusBarDropEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setStatusBarDropEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setStatusBarDropEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setStatusBarDropEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setStatusBarGone() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setStatusBarGone((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setStatusBarGone((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setStatusBarGone((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setStatusBarVisible() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setStatusBarVisible((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setStatusBarVisible((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setStatusBarVisible((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setStatusItem(String var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setStatusItem((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() != 2) {
            var3 = var4;
            if (TPSKV.INSTANCE.getPadType() == 4) {
               AllDevicePolicyManager var5 = allDevicePolicyManager;
               var3 = var4;
               if (var5 != null) {
                  var3 = var4;
                  if (var5.setStatusItem((Context)AppManagerKt.getApplication(), var1)) {
                     var3 = true;
                  }
               }
            }
         }

         return var3;
      }
   }

   public final boolean setUidToAppList(List<String> var1) {
      if (TPSKV.INSTANCE.getPadType() == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setUidToAppList((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setUidToAppList((Context)AppManagerKt.getApplication(), var1);
      } else {
         TPSKV.INSTANCE.getPadType();
         return false;
      }
   }

   public final boolean setUsageAccessDetails(String var1, boolean var2) {
      int var3 = TPSKV.INSTANCE.getPadType();
      boolean var5 = false;
      if (var3 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setUsageAccessDetails((Context)AppManagerKt.getApplication(), var1, var2);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setUsageAccessDetails((Context)AppManagerKt.getApplication(), var1, var2);
      } else {
         boolean var4 = var5;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var6 = allDevicePolicyManager;
            var4 = var5;
            if (var6 != null) {
               var4 = var5;
               if (var6.setUsageAccessDetails((Context)AppManagerKt.getApplication(), var1, var2)) {
                  var4 = true;
               }
            }
         }

         return var4;
      }
   }

   public final boolean setUsbDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setUsbDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setUsbDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setUsbDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setUsbEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setUsbEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setUsbEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setUsbEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final void setUserCanMakeCalls(boolean param1) {
      // $FF: Couldn't be decompiled
   }

   public final void setUserCanReceiveCalls(boolean param1) {
      // $FF: Couldn't be decompiled
   }

   public final boolean setVideo(String var1) {
      try {
         if (TPSKV.INSTANCE.getPadType() == 3) {
            return false;
         }

         if (TPSKV.INSTANCE.getPadType() == 1) {
            return com.ienglish.mdm.IMdmProxy.obtain().setVideo((Context)AppManagerKt.getApplication(), var1);
         }

         if (TPSKV.INSTANCE.getPadType() == 2) {
            return com.ienglish.mdm.IMdmProxy.obtain().setVideo((Context)AppManagerKt.getApplication(), var1);
         }

         TPSKV.INSTANCE.getPadType();
         return false;
      } catch (Exception var2) {
         var2.printStackTrace();
      } catch (NoSuchMethodError var3) {
         var3.printStackTrace();
      }

      return false;
   }

   public final boolean setVolAddDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setVolAddDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setVolAddDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setVolAddDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setVolAddEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setVolAddEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setVolAddEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setVolAddEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setVolAddGone() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setVolAddGone((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setVolAddGone((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setVolAddGone((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setVolAddVisible() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setVolAddVisible((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setVolAddVisible((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setVolAddVisible((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setVolSubDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setVolSubDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setVolSubDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setVolSubDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setVolSubEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setVolSubEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setVolSubEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setVolSubEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setVolSubGone() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setVolSubGone((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setVolSubGone((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setVolSubGone((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setVolSubVisible() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setVolSubVisible((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setVolSubVisible((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setVolSubVisible((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setWifiAdvanceDisable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setWifiAdvanceDisable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setWifiAdvanceDisable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setWifiAdvanceDisable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final boolean setWifiAdvanceEnable() {
      int var1 = TPSKV.INSTANCE.getPadType();
      boolean var3 = false;
      if (var1 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().setWifiAdvanceEnable((Context)AppManagerKt.getApplication());
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().setWifiAdvanceEnable((Context)AppManagerKt.getApplication());
      } else {
         boolean var2 = var3;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var4 = allDevicePolicyManager;
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.setWifiAdvanceEnable((Context)AppManagerKt.getApplication())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public final void shutdown() {
      // $FF: Couldn't be decompiled
   }

   public final boolean silentInstall(String var1, boolean var2) {
      boolean var5 = this.isInitSuccess;
      boolean var4 = false;
      boolean var3 = var4;
      if (var5) {
         if (TPSKV.INSTANCE.getPadType() == 3) {
            return false;
         }

         if (TPSKV.INSTANCE.getPadType() == 1) {
            return com.ienglish.mdm.IMdmProxy.obtain().silentInstall((Context)AppManagerKt.getApplication(), var1, var2);
         }

         if (TPSKV.INSTANCE.getPadType() == 2) {
            return IMdmProxy.obtain().silentInstall((Context)AppManagerKt.getApplication(), var1, var2);
         }

         var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var6 = allDevicePolicyManager;
            var3 = var4;
            if (var6 != null) {
               var3 = var4;
               if (var6.silentInstall((Context)AppManagerKt.getApplication(), var1, var2)) {
                  var3 = true;
               }
            }
         }
      }

      return var3;
   }

   public final boolean silentInstallForResult(String var1, String var2, boolean var3) {
      boolean var6 = this.isInitSuccess;
      boolean var5 = false;
      boolean var4 = var5;
      if (var6) {
         if (TPSKV.INSTANCE.getPadType() == 3) {
            return false;
         }

         if (TPSKV.INSTANCE.getPadType() == 1) {
            return com.ienglish.mdm.IMdmProxy.obtain().silentInstall((Context)AppManagerKt.getApplication(), var1, var2, var3);
         }

         if (TPSKV.INSTANCE.getPadType() == 2) {
            return IMdmProxy.obtain().silentInstall((Context)AppManagerKt.getApplication(), var1, var3);
         }

         var4 = var5;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var7 = allDevicePolicyManager;
            var4 = var5;
            if (var7 != null) {
               var4 = var5;
               if (var7.silentInstall((Context)AppManagerKt.getApplication(), var1, var3)) {
                  var4 = true;
               }
            }
         }
      }

      return var4;
   }

   public final boolean silentScreenShot(String var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().silentScreenShot((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().silentScreenShot((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.silentScreenShot((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final boolean silentUninstall(String var1) {
      int var2 = TPSKV.INSTANCE.getPadType();
      boolean var4 = false;
      if (var2 == 3) {
         return false;
      } else if (TPSKV.INSTANCE.getPadType() == 1) {
         return com.ienglish.mdm.IMdmProxy.obtain().silentUninstall((Context)AppManagerKt.getApplication(), var1);
      } else if (TPSKV.INSTANCE.getPadType() == 2) {
         return IMdmProxy.obtain().silentUninstall((Context)AppManagerKt.getApplication(), var1);
      } else {
         boolean var3 = var4;
         if (TPSKV.INSTANCE.getPadType() == 4) {
            AllDevicePolicyManager var5 = allDevicePolicyManager;
            var3 = var4;
            if (var5 != null) {
               var3 = var4;
               if (var5.silentUninstall((Context)AppManagerKt.getApplication(), var1)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }
   }

   public final Object updateSystemLocale(Locale var1, Continuation<? super Boolean> var2) {
      try {
         if (TPSKV.INSTANCE.getPadType() == 4) {
            Class.forName("com.android.internal.app.LocalePicker").getDeclaredMethod("updateLocale", Locale.class).invoke((Object)null, var1);
            Boolean var4 = Boxing.boxBoolean(true);
            return var4;
         }
      } catch (Exception var3) {
         var3.printStackTrace();
      }

      return Boxing.boxBoolean(false);
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"},
      d2 = {"Lcom/tpln/core/utils/MdmUtils$Companion;", "", "()V", "INSTANCE", "Lcom/tpln/core/utils/MdmUtils;", "getINSTANCE", "()Lcom/tpln/core/utils/MdmUtils;", "INSTANCE$delegate", "Lkotlin/Lazy;", "allDevicePolicyManager", "Landroid/wintech/AllDevicePolicyManager;", "getAllDevicePolicyManager", "()Landroid/wintech/AllDevicePolicyManager;", "isTCLOpenSilentAndPhone", "", "()Z", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final AllDevicePolicyManager getAllDevicePolicyManager() {
         return MdmUtils.allDevicePolicyManager;
      }

      public final MdmUtils getINSTANCE() {
         return (MdmUtils)MdmUtils.INSTANCE$delegate.getValue();
      }

      public final boolean isTCLOpenSilentAndPhone() {
         return MdmUtils.isTCLOpenSilentAndPhone;
      }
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
         int[] var0 = new int[PadType.values().length];
         var0[PadType.I5NORMAL.ordinal()] = 1;
         var0[PadType.I5.ordinal()] = 2;
         var0[PadType.I4.ordinal()] = 3;
         var0[PadType.I3.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
