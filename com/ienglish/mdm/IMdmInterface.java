package com.ienglish.mdm;

import android.content.Context;
import android.net.Uri;
import java.util.List;

public interface IMdmInterface {
   boolean addAppInstallWhiteList(Context var1, List<String> var2);

   boolean addAppUninstallBlackList(Context var1, List<String> var2);

   boolean clearAppInstallWhiteList(Context var1);

   boolean clearAppUninstallBlackList(Context var1);

   boolean clearHomeLauncher(Context var1);

   boolean clearLockScreen(Context var1);

   boolean clearNetworkWhiteList(Context var1);

   boolean clearSandbox(Context var1);

   boolean clearUidAppList(Context var1);

   boolean delAppInstallWhiteList(Context var1, List<String> var2);

   boolean delAppUninstallBlackList(Context var1, List<String> var2);

   boolean forceStopApp(Context var1, String var2);

   List<String> getAppInstallWhiteList(Context var1);

   List<String> getAppRulePackageList(Context var1);

   List<String> getAppUnInstallBlackList(Context var1);

   boolean getColorBlindnessState(Context var1);

   List<String> getDenyAppPackageNameList(Context var1);

   List<String> getForbidenAppList(Context var1);

   String getMACaddress(Context var1);

   boolean getNightModeState(Context var1);

   String getSilentInstallReturnCode(String var1);

   Uri getSilentInstallUri(String var1);

   List<String> getThirdAppPkgList();

   List<String> getWebWhiteList(Context var1, int var2);

   boolean setADBDisable(Context var1);

   boolean setADBEnable(Context var1);

   boolean setApnDisable(Context var1);

   boolean setApnEnable(Context var1);

   boolean setAppAccessNetwork(Context var1, String var2, boolean var3);

   boolean setAppCanDisplayAbove(Context var1, boolean var2, int var3, String var4);

   boolean setAppDisable(Context var1, List<String> var2);

   boolean setAppEnable(Context var1, List<String> var2);

   boolean setBackDisable(Context var1);

   boolean setBackEnable(Context var1);

   boolean setBackGone(Context var1);

   boolean setBackVisible(Context var1);

   boolean setBluetoothDisable(Context var1);

   boolean setBluetoothEnable(Context var1);

   boolean setCameraDisable(Context var1);

   boolean setCameraEnable(Context var1);

   boolean setColorBlindnessDisable(Context var1);

   boolean setColorBlindnessEnable(Context var1);

   boolean setDefaultBrowser(Context var1, String var2);

   boolean setDeviceAdministrators(Context var1, String var2, String var3);

   boolean setDeviceDate(Context var1, long var2);

   boolean setDeviceReboot(Context var1);

   boolean setDeviceShutDown(Context var1);

   boolean setDeviceSleeporWakeup(Context var1, boolean var2);

   boolean setDeviceTimezone(Context var1, String var2);

   boolean setDistanceInduction(Context var1, boolean var2);

   boolean setDistanceInductionDistance(Context var1, int var2);

   boolean setEnableGlobalNetwork(Context var1, boolean var2);

   boolean setGpsDisable(Context var1);

   boolean setGpsEnable(Context var1);

   boolean setHomeDisable(Context var1);

   boolean setHomeEnable(Context var1);

   boolean setHomeGone(Context var1);

   boolean setHomeLauncher(Context var1, String var2, String var3);

   boolean setHomeVisible(Context var1);

   boolean setInstallNonMarketApp(Context var1, boolean var2);

   boolean setMTPDisable(Context var1);

   boolean setMTPEnable(Context var1);

   boolean setNetworkWhiteList(Context var1, List<String> var2, int var3);

   boolean setNfcDisable(Context var1);

   boolean setNfcEnable(Context var1);

   boolean setNightMode(Context var1, boolean var2);

   boolean setNotificationDisable(Context var1);

   boolean setNotificationEnable(Context var1);

   boolean setPowerKeyDisable(Context var1);

   boolean setPowerKeyEnable(Context var1);

   boolean setRecentDisable(Context var1);

   boolean setRecentEnable(Context var1);

   boolean setRecentGone(Context var1);

   boolean setRecentVisible(Context var1);

   boolean setRecordDisable(Context var1);

   boolean setRecordEnable(Context var1);

   boolean setRotatingScreen(Context var1, boolean var2);

   boolean setSDOTGDisable(Context var1);

   boolean setSDOTGEnable(Context var1);

   boolean setScreenShotGone(Context var1);

   boolean setScreenShotVisible(Context var1);

   boolean setSettingOptionGone(Context var1, int var2);

   boolean setSettingOptionVisible(Context var1, int var2);

   boolean setStatusBarDropDisable(Context var1);

   boolean setStatusBarDropEnable(Context var1);

   boolean setStatusBarGone(Context var1);

   boolean setStatusBarVisible(Context var1);

   boolean setStatusItem(Context var1, String var2);

   boolean setUidToAppList(Context var1, List<String> var2);

   boolean setUsageAccessDetails(Context var1, String var2, boolean var3);

   boolean setUsbDisable(Context var1);

   boolean setUsbEnable(Context var1);

   boolean setVideo(Context var1, String var2);

   boolean setVolAddDisable(Context var1);

   boolean setVolAddEnable(Context var1);

   boolean setVolAddGone(Context var1);

   boolean setVolAddVisible(Context var1);

   boolean setVolSubDisable(Context var1);

   boolean setVolSubEnable(Context var1);

   boolean setVolSubGone(Context var1);

   boolean setVolSubVisible(Context var1);

   boolean setWifiAdvanceDisable(Context var1);

   boolean setWifiAdvanceEnable(Context var1);

   boolean setWifiPingAddress(Context var1, String var2);

   boolean silentInstall(Context var1, String var2, String var3, boolean var4);

   boolean silentInstall(Context var1, String var2, boolean var3);

   boolean silentScreenShot(Context var1, String var2);

   boolean silentUninstall(Context var1, String var2);
}
