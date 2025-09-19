package com.ienglish.mdm;

import android.content.Context;
import android.net.Uri;
import java.util.List;

public class IMdmProxy implements IMdmInterface {
   private static IMdmInterface basemdm;
   private static IMdmProxy mInstance;

   private IMdmProxy() {
   }

   public static void init(IMdmInterface var0) {
      basemdm = var0;
   }

   public static IMdmProxy obtain() {
      if (mInstance == null) {
         Class var0 = IMdmProxy.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (mInstance == null) {
                  IMdmProxy var1 = new IMdmProxy();
                  mInstance = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return mInstance;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return mInstance;
      }
   }

   public boolean addAppInstallWhiteList(Context var1, List<String> var2) {
      return basemdm.addAppInstallWhiteList(var1, var2);
   }

   public boolean addAppUninstallBlackList(Context var1, List<String> var2) {
      return basemdm.addAppUninstallBlackList(var1, var2);
   }

   public boolean clearAppInstallWhiteList(Context var1) {
      return basemdm.clearAppInstallWhiteList(var1);
   }

   public boolean clearAppUninstallBlackList(Context var1) {
      return basemdm.clearAppUninstallBlackList(var1);
   }

   public boolean clearHomeLauncher(Context var1) {
      return basemdm.clearHomeLauncher(var1);
   }

   public boolean clearLockScreen(Context var1) {
      return basemdm.clearLockScreen(var1);
   }

   public boolean clearNetworkWhiteList(Context var1) {
      return basemdm.clearNetworkWhiteList(var1);
   }

   public boolean clearSandbox(Context var1) {
      return basemdm.clearSandbox(var1);
   }

   public boolean clearUidAppList(Context var1) {
      return basemdm.clearUidAppList(var1);
   }

   public boolean delAppInstallWhiteList(Context var1, List<String> var2) {
      return basemdm.delAppInstallWhiteList(var1, var2);
   }

   public boolean delAppUninstallBlackList(Context var1, List<String> var2) {
      return basemdm.delAppUninstallBlackList(var1, var2);
   }

   public boolean forceStopApp(Context var1, String var2) {
      return basemdm.forceStopApp(var1, var2);
   }

   public List<String> getAppInstallWhiteList(Context var1) {
      return basemdm.getAppInstallWhiteList(var1);
   }

   public List<String> getAppRulePackageList(Context var1) {
      return basemdm.getAppRulePackageList(var1);
   }

   public List<String> getAppUnInstallBlackList(Context var1) {
      return basemdm.getAppUnInstallBlackList(var1);
   }

   public boolean getColorBlindnessState(Context var1) {
      return basemdm.getColorBlindnessState(var1);
   }

   public List<String> getDenyAppPackageNameList(Context var1) {
      return basemdm.getDenyAppPackageNameList(var1);
   }

   public List<String> getForbidenAppList(Context var1) {
      return basemdm.getForbidenAppList(var1);
   }

   public String getMACaddress(Context var1) {
      return basemdm.getMACaddress(var1);
   }

   public boolean getNightModeState(Context var1) {
      return basemdm.getNightModeState(var1);
   }

   public String getSilentInstallReturnCode(String var1) {
      return basemdm.getSilentInstallReturnCode(var1);
   }

   public Uri getSilentInstallUri(String var1) {
      return basemdm.getSilentInstallUri(var1);
   }

   public List<String> getThirdAppPkgList() {
      return basemdm.getThirdAppPkgList();
   }

   public List<String> getWebWhiteList(Context var1, int var2) {
      return basemdm.getWebWhiteList(var1, var2);
   }

   public boolean setADBDisable(Context var1) {
      return basemdm.setADBDisable(var1);
   }

   public boolean setADBEnable(Context var1) {
      return basemdm.setADBEnable(var1);
   }

   public boolean setApnDisable(Context var1) {
      return basemdm.setApnDisable(var1);
   }

   public boolean setApnEnable(Context var1) {
      return basemdm.setApnEnable(var1);
   }

   public boolean setAppAccessNetwork(Context var1, String var2, boolean var3) {
      return basemdm.setAppAccessNetwork(var1, var2, var3);
   }

   public boolean setAppCanDisplayAbove(Context var1, boolean var2, int var3, String var4) {
      return basemdm.setAppCanDisplayAbove(var1, var2, var3, var4);
   }

   public boolean setAppDisable(Context var1, List<String> var2) {
      return basemdm.setAppDisable(var1, var2);
   }

   public boolean setAppEnable(Context var1, List<String> var2) {
      return basemdm.setAppEnable(var1, var2);
   }

   public boolean setBackDisable(Context var1) {
      return basemdm.setBackDisable(var1);
   }

   public boolean setBackEnable(Context var1) {
      return basemdm.setBackEnable(var1);
   }

   public boolean setBackGone(Context var1) {
      return basemdm.setBackGone(var1);
   }

   public boolean setBackVisible(Context var1) {
      return basemdm.setBackVisible(var1);
   }

   public boolean setBluetoothDisable(Context var1) {
      return basemdm.setBluetoothDisable(var1);
   }

   public boolean setBluetoothEnable(Context var1) {
      return basemdm.setBluetoothEnable(var1);
   }

   public boolean setCameraDisable(Context var1) {
      return basemdm.setCameraDisable(var1);
   }

   public boolean setCameraEnable(Context var1) {
      return basemdm.setCameraEnable(var1);
   }

   public boolean setColorBlindnessDisable(Context var1) {
      return basemdm.setColorBlindnessDisable(var1);
   }

   public boolean setColorBlindnessEnable(Context var1) {
      return basemdm.setColorBlindnessEnable(var1);
   }

   public boolean setDefaultBrowser(Context var1, String var2) {
      return basemdm.setDefaultBrowser(var1, var2);
   }

   public boolean setDeviceAdministrators(Context var1, String var2, String var3) {
      return basemdm.setDeviceAdministrators(var1, var2, var3);
   }

   public boolean setDeviceDate(Context var1, long var2) {
      return basemdm.setDeviceDate(var1, var2);
   }

   public boolean setDeviceReboot(Context var1) {
      return basemdm.setDeviceReboot(var1);
   }

   public boolean setDeviceShutDown(Context var1) {
      return basemdm.setDeviceShutDown(var1);
   }

   public boolean setDeviceSleeporWakeup(Context var1, boolean var2) {
      return basemdm.setDeviceSleeporWakeup(var1, var2);
   }

   public boolean setDeviceTimezone(Context var1, String var2) {
      return basemdm.setDeviceTimezone(var1, var2);
   }

   public boolean setDistanceInduction(Context var1, boolean var2) {
      return basemdm.setDistanceInduction(var1, var2);
   }

   public boolean setDistanceInductionDistance(Context var1, int var2) {
      return basemdm.setDistanceInductionDistance(var1, var2);
   }

   public boolean setEnableGlobalNetwork(Context var1, boolean var2) {
      return basemdm.setEnableGlobalNetwork(var1, var2);
   }

   public boolean setGpsDisable(Context var1) {
      return basemdm.setGpsDisable(var1);
   }

   public boolean setGpsEnable(Context var1) {
      return basemdm.setGpsEnable(var1);
   }

   public boolean setHomeDisable(Context var1) {
      return basemdm.setHomeDisable(var1);
   }

   public boolean setHomeEnable(Context var1) {
      return basemdm.setHomeEnable(var1);
   }

   public boolean setHomeGone(Context var1) {
      return basemdm.setHomeGone(var1);
   }

   public boolean setHomeLauncher(Context var1, String var2, String var3) {
      return basemdm.setHomeLauncher(var1, var2, var3);
   }

   public boolean setHomeVisible(Context var1) {
      return basemdm.setHomeVisible(var1);
   }

   public boolean setInstallNonMarketApp(Context var1, boolean var2) {
      return basemdm.setInstallNonMarketApp(var1, var2);
   }

   public boolean setMTPDisable(Context var1) {
      return basemdm.setMTPDisable(var1);
   }

   public boolean setMTPEnable(Context var1) {
      return basemdm.setMTPEnable(var1);
   }

   public boolean setNetworkWhiteList(Context var1, List<String> var2, int var3) {
      return basemdm.setNetworkWhiteList(var1, var2, var3);
   }

   public boolean setNfcDisable(Context var1) {
      return basemdm.setNfcDisable(var1);
   }

   public boolean setNfcEnable(Context var1) {
      return basemdm.setNfcEnable(var1);
   }

   public boolean setNightMode(Context var1, boolean var2) {
      return basemdm.setNightMode(var1, var2);
   }

   public boolean setNotificationDisable(Context var1) {
      return basemdm.setNotificationDisable(var1);
   }

   public boolean setNotificationEnable(Context var1) {
      return basemdm.setNotificationEnable(var1);
   }

   public boolean setPowerKeyDisable(Context var1) {
      return basemdm.setPowerKeyDisable(var1);
   }

   public boolean setPowerKeyEnable(Context var1) {
      return basemdm.setPowerKeyEnable(var1);
   }

   public boolean setRecentDisable(Context var1) {
      return basemdm.setRecentDisable(var1);
   }

   public boolean setRecentEnable(Context var1) {
      return basemdm.setRecentEnable(var1);
   }

   public boolean setRecentGone(Context var1) {
      return basemdm.setRecentGone(var1);
   }

   public boolean setRecentVisible(Context var1) {
      return basemdm.setRecentVisible(var1);
   }

   public boolean setRecordDisable(Context var1) {
      return basemdm.setRecordDisable(var1);
   }

   public boolean setRecordEnable(Context var1) {
      return basemdm.setRecordEnable(var1);
   }

   public boolean setRotatingScreen(Context var1, boolean var2) {
      return basemdm.setRotatingScreen(var1, var2);
   }

   public boolean setSDOTGDisable(Context var1) {
      return basemdm.setSDOTGDisable(var1);
   }

   public boolean setSDOTGEnable(Context var1) {
      return basemdm.setSDOTGEnable(var1);
   }

   public boolean setScreenShotGone(Context var1) {
      return basemdm.setScreenShotGone(var1);
   }

   public boolean setScreenShotVisible(Context var1) {
      return basemdm.setScreenShotVisible(var1);
   }

   public boolean setSettingOptionGone(Context var1, int var2) {
      return basemdm.setSettingOptionGone(var1, var2);
   }

   public boolean setSettingOptionVisible(Context var1, int var2) {
      return basemdm.setSettingOptionVisible(var1, var2);
   }

   public boolean setStatusBarDropDisable(Context var1) {
      return basemdm.setStatusBarDropDisable(var1);
   }

   public boolean setStatusBarDropEnable(Context var1) {
      return basemdm.setStatusBarDropEnable(var1);
   }

   public boolean setStatusBarGone(Context var1) {
      return basemdm.setStatusBarGone(var1);
   }

   public boolean setStatusBarVisible(Context var1) {
      return basemdm.setStatusBarVisible(var1);
   }

   public boolean setStatusItem(Context var1, String var2) {
      return basemdm.setStatusItem(var1, var2);
   }

   public boolean setUidToAppList(Context var1, List<String> var2) {
      return basemdm.setUidToAppList(var1, var2);
   }

   public boolean setUsageAccessDetails(Context var1, String var2, boolean var3) {
      return basemdm.setUsageAccessDetails(var1, var2, var3);
   }

   public boolean setUsbDisable(Context var1) {
      return basemdm.setUsbDisable(var1);
   }

   public boolean setUsbEnable(Context var1) {
      return basemdm.setUsbEnable(var1);
   }

   public boolean setVideo(Context var1, String var2) {
      return basemdm.setVideo(var1, var2);
   }

   public boolean setVolAddDisable(Context var1) {
      return basemdm.setVolAddDisable(var1);
   }

   public boolean setVolAddEnable(Context var1) {
      return basemdm.setVolAddEnable(var1);
   }

   public boolean setVolAddGone(Context var1) {
      return basemdm.setVolAddGone(var1);
   }

   public boolean setVolAddVisible(Context var1) {
      return basemdm.setVolAddVisible(var1);
   }

   public boolean setVolSubDisable(Context var1) {
      return basemdm.setVolSubDisable(var1);
   }

   public boolean setVolSubEnable(Context var1) {
      return basemdm.setVolSubEnable(var1);
   }

   public boolean setVolSubGone(Context var1) {
      return basemdm.setVolSubGone(var1);
   }

   public boolean setVolSubVisible(Context var1) {
      return basemdm.setVolSubVisible(var1);
   }

   public boolean setWifiAdvanceDisable(Context var1) {
      return basemdm.setWifiAdvanceDisable(var1);
   }

   public boolean setWifiAdvanceEnable(Context var1) {
      return basemdm.setWifiAdvanceEnable(var1);
   }

   public boolean setWifiPingAddress(Context var1, String var2) {
      return basemdm.setWifiPingAddress(var1, var2);
   }

   public boolean silentInstall(Context var1, String var2, String var3, boolean var4) {
      return basemdm.silentInstall(var1, var2, var3, var4);
   }

   public boolean silentInstall(Context var1, String var2, boolean var3) {
      return basemdm.silentInstall(var1, var2, var3);
   }

   public boolean silentScreenShot(Context var1, String var2) {
      return basemdm.silentScreenShot(var1, var2);
   }

   public boolean silentUninstall(Context var1, String var2) {
      return basemdm.silentUninstall(var1, var2);
   }
}
