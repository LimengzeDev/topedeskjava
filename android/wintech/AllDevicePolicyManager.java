package android.wintech;

import android.content.Context;
import android.os.RemoteException;
import java.util.List;

public class AllDevicePolicyManager {
   private String TAG = "AllDevicePolicyManager";
   private AllDevicePolicy allDevicePolicy;
   private Context mContext;

   public AllDevicePolicyManager(Context var1, IAlldowintechService var2) {
      this.mContext = var1;
      this.allDevicePolicy = new AllDevicePolicy(var1, var2);
   }

   public boolean addAppInstallWhiteList(Context var1, List<String> var2) throws RemoteException {
      return this.allDevicePolicy.addAppInstallWhiteList(var2);
   }

   public boolean addAppUninstallBlackList(Context var1, List<String> var2) throws RemoteException {
      this.allDevicePolicy.addAppUninstallBlackList(var2);
      return true;
   }

   public void addBlackUrlList(List<String> var1) throws RemoteException {
      this.allDevicePolicy.addBlackUrlList(var1);
   }

   public void addWhiteUrl(String var1) throws RemoteException {
      this.allDevicePolicy.addWhiteUrl(var1);
   }

   public boolean clearAppInstallWhiteList(Context var1) throws RemoteException {
      this.allDevicePolicy.clearAppInstallWhiteList();
      return true;
   }

   public boolean clearAppUninstallBlackList(Context var1) throws RemoteException {
      this.allDevicePolicy.clearAppUninstallBlackList();
      return true;
   }

   public boolean clearHomeLauncher(Context var1) throws RemoteException {
      this.allDevicePolicy.clearHomeLauncher();
      return true;
   }

   public boolean clearLockScreen(Context var1) throws RemoteException {
      this.allDevicePolicy.clearLockScreen();
      return true;
   }

   public boolean clearNetworkWhiteList(Context var1) throws RemoteException {
      this.allDevicePolicy.clearNetworkWhiteList();
      return true;
   }

   public boolean clearSandbox(Context var1) throws RemoteException {
      return this.allDevicePolicy.clearSandbox();
   }

   public boolean clearUidAppList(Context var1) throws RemoteException {
      this.allDevicePolicy.clearUidAppList();
      return true;
   }

   public boolean delAppInstallWhiteList(Context var1, List<String> var2) throws RemoteException {
      this.allDevicePolicy.delAppInstallWhiteList(var2);
      return true;
   }

   public boolean delAppUninstallBlackList(Context var1, List<String> var2) throws RemoteException {
      this.allDevicePolicy.delAppUninstallBlackList(var2);
      return true;
   }

   public boolean delDefaultEnabledPermissions(Context var1, List<String> var2) throws RemoteException {
      this.allDevicePolicy.delDefaultEnabledPermissions(var2);
      return true;
   }

   public boolean delNotificationWhiteList(Context var1, List<String> var2) throws RemoteException {
      this.allDevicePolicy.delNotificationWhiteList(var2);
      return true;
   }

   public boolean forceStopApp(Context var1, String var2) throws RemoteException {
      this.allDevicePolicy.forceStopApp(var2);
      return true;
   }

   public List<String> getAppInstallWhiteList(Context var1) {
      return this.allDevicePolicy.getAppInstallWhiteList();
   }

   public List<String> getAppRulePackageList(Context var1) {
      return this.allDevicePolicy.getAppRulePackageList();
   }

   public List<String> getAppUnInstallBlackList(Context var1) {
      return this.allDevicePolicy.getAppUnInstallBlackList();
   }

   public List<String> getBlackUrlList() {
      return this.allDevicePolicy.getBlackUrlList();
   }

   public boolean getColorBlindnessState(Context var1) throws RemoteException {
      return this.allDevicePolicy.getColorBlindnessState();
   }

   public String getCountryCode(Context var1) throws RemoteException {
      return this.allDevicePolicy.getCountryCode();
   }

   public String getCurrentTime(Context var1) throws RemoteException {
      return this.allDevicePolicy.getCurrentTime();
   }

   public String getCurrentTimezone(Context var1) throws RemoteException {
      return this.allDevicePolicy.getCurrentTimezone();
   }

   public List<String> getDefaultEnabledPermissions(Context var1) throws RemoteException {
      return this.allDevicePolicy.getDefaultEnabledPermissions();
   }

   public List<String> getDenyAppPackageNameList(Context var1) throws RemoteException {
      return this.allDevicePolicy.getDenyAppPackageNameList();
   }

   public List<String> getDisallowedRunningApp() {
      return this.allDevicePolicy.getDisallowedRunningApp();
   }

   public List<String> getForbidenAppList(Context var1) throws RemoteException {
      return this.allDevicePolicy.getForbidenAppList();
   }

   public List<String> getInstallPackageWhiteList() {
      return this.allDevicePolicy.getInstallPackageWhiteList();
   }

   public List<String> getKeepAliveList() {
      return this.allDevicePolicy.getKeepAliveList();
   }

   public String getMAC() throws RemoteException {
      return this.allDevicePolicy.getMAC();
   }

   public String getMACaddress(Context var1) throws RemoteException {
      return this.allDevicePolicy.getMACaddress();
   }

   public boolean getNetFirwall() {
      return this.allDevicePolicy.getNetFirwall();
   }

   public boolean getNightModeState(Context var1) throws RemoteException {
      return this.allDevicePolicy.getNightModeState();
   }

   public List<String> getNotificationWhiteList(Context var1) {
      return this.allDevicePolicy.getNotificationWhiteList();
   }

   public List<String> getThirdAppPkgList(Context var1) throws RemoteException {
      return this.allDevicePolicy.getThirdAppPkgList();
   }

   public List<String> getWebWhiteList(Context var1) {
      return this.allDevicePolicy.getWebWhiteList();
   }

   public List<String> getWhiteNetApp() {
      return this.allDevicePolicy.getWhiteNetApp();
   }

   public List<String> getWhiteUrlList() {
      return this.allDevicePolicy.getWhiteUrlList();
   }

   public List<String> getWhiteipList() {
      return this.allDevicePolicy.getWhiteipList();
   }

   public void killApplicationProcess(String var1) throws RemoteException {
      this.allDevicePolicy.killApplicationProcess(var1);
   }

   public boolean openContactsDialPage(Context var1) throws RemoteException {
      return this.allDevicePolicy.openContactsDialPage();
   }

   public void reboot() throws RemoteException {
      this.allDevicePolicy.reboot();
   }

   public void resetFactory() throws RemoteException {
      this.allDevicePolicy.resetFactory();
   }

   public boolean setADBDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setADBDisable();
      return true;
   }

   public boolean setADBEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setADBEnable();
      return true;
   }

   public boolean setApnDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setApnDisable();
      return true;
   }

   public boolean setApnEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setApnEnable();
      return true;
   }

   public boolean setAppAccessNetwork(Context var1, String var2, boolean var3) throws RemoteException {
      this.allDevicePolicy.setAppAccessNetwork(var2, var3);
      return true;
   }

   public boolean setAppDisable(Context var1, List<String> var2) throws RemoteException {
      this.allDevicePolicy.setAppDisable(var2);
      return true;
   }

   public boolean setAppEnable(Context var1, List<String> var2) throws RemoteException {
      this.allDevicePolicy.setAppEnable(var2);
      return true;
   }

   public boolean setBackDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setBackDisable();
      return true;
   }

   public boolean setBackEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setBackEnable();
      return true;
   }

   public boolean setBackGone(Context var1) throws RemoteException {
      this.allDevicePolicy.setBackGone();
      return true;
   }

   public boolean setBackVisible(Context var1) throws RemoteException {
      this.allDevicePolicy.setBackVisible();
      return true;
   }

   public void setBlackUrlList(List<String> var1) throws RemoteException {
      this.allDevicePolicy.setBlackUrlList(var1);
   }

   public boolean setBluetoothDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setBluetoothDisable();
      return true;
   }

   public boolean setBluetoothEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setBluetoothEnable();
      return true;
   }

   public boolean setCameraDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setCameraDisable();
      return true;
   }

   public boolean setCameraEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setCameraEnable();
      return true;
   }

   public boolean setColorBlindnessDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setColorBlindnessDisable();
      return true;
   }

   public boolean setColorBlindnessEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setColorBlindnessEnable();
      return true;
   }

   public boolean setDefaultBrowser(Context var1, String var2) throws RemoteException {
      this.allDevicePolicy.setDefaultBrowser(var2);
      return true;
   }

   public boolean setDefaultEnabledPermissions(Context var1, List<String> var2) throws RemoteException {
      this.allDevicePolicy.setDefaultEnabledPermissions(var2);
      return true;
   }

   public boolean setDeviceAdministrators(Context var1, String var2, String var3) throws RemoteException {
      return this.allDevicePolicy.setDeviceAdministrators(var2, var3);
   }

   public boolean setDeviceDate(Context var1, long var2) throws RemoteException {
      this.allDevicePolicy.setDeviceDate(var2);
      return true;
   }

   public boolean setDeviceReboot(Context var1) throws RemoteException {
      this.allDevicePolicy.setDeviceReboot();
      return true;
   }

   public boolean setDeviceShutDown(Context var1) throws RemoteException {
      this.allDevicePolicy.setDeviceShutDown();
      return true;
   }

   public boolean setDeviceSleeporWakeup(Context var1, boolean var2) throws RemoteException {
      this.allDevicePolicy.setDeviceSleeporWakeup(var2);
      return true;
   }

   public boolean setDeviceTimezone(Context var1, String var2) throws RemoteException {
      this.allDevicePolicy.setDeviceTimezone(var2);
      return true;
   }

   public void setDisallowedRunningApp(List<String> var1) {
      this.allDevicePolicy.setDisallowedRunningApp(var1);
   }

   public boolean setDistanceInduction(Context var1, boolean var2) throws RemoteException {
      this.allDevicePolicy.setDistanceInduction(var2);
      return true;
   }

   public boolean setEnableGlobalNetwork(Context var1, boolean var2) throws RemoteException {
      this.allDevicePolicy.setEnableGlobalNetwork(var2);
      return true;
   }

   public boolean setGpsDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setGpsDisable();
      return true;
   }

   public boolean setGpsEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setGpsEnable();
      return true;
   }

   public boolean setHomeDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setHomeDisable();
      return true;
   }

   public boolean setHomeEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setHomeEnable();
      return true;
   }

   public boolean setHomeGone(Context var1) throws RemoteException {
      this.allDevicePolicy.setHomeGone();
      return true;
   }

   public boolean setHomeLauncher(Context var1, String var2) throws RemoteException {
      this.allDevicePolicy.setHomeLauncher(var2);
      return true;
   }

   public boolean setHomeVisible(Context var1) throws RemoteException {
      this.allDevicePolicy.setHomeVisible();
      return true;
   }

   public boolean setInstallNonMarketApp(Context var1, boolean var2) throws RemoteException {
      this.allDevicePolicy.setInstallNonMarketApp(var2);
      return true;
   }

   public void setInstallPackageWhiteList(List<String> var1) {
      this.allDevicePolicy.setInstallPackageWhiteList(var1);
   }

   public void setKeepAliveList(List<String> var1) {
      this.allDevicePolicy.setKeepAliveList(var1);
   }

   public boolean setMTPDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setMTPDisable();
      return true;
   }

   public boolean setMTPEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setMTPEnable();
      return true;
   }

   public void setNetFirwall(boolean var1) throws RemoteException {
      this.allDevicePolicy.setNetFirwall(var1);
   }

   public boolean setNetworkWhiteList(Context var1, List<String> var2, int var3) throws RemoteException {
      this.allDevicePolicy.setNetworkWhiteList(var2, var3);
      return true;
   }

   public boolean setNightMode(Context var1, boolean var2) throws RemoteException {
      this.allDevicePolicy.setNightMode(var2);
      return true;
   }

   public boolean setNotificationDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setNotificationDisable();
      return true;
   }

   public boolean setNotificationEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setNotificationEnable();
      return true;
   }

   public boolean setNotificationWhiteList(Context var1, List<String> var2) throws RemoteException {
      return this.allDevicePolicy.setNotificationWhiteList(var2);
   }

   public boolean setPowerKeyDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setPowerKeyDisable();
      return true;
   }

   public boolean setPowerKeyEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setPowerKeyEnable();
      return true;
   }

   public boolean setRecentDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setRecentDisable();
      return true;
   }

   public boolean setRecentEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setRecentEnable();
      return true;
   }

   public boolean setRecentGone(Context var1) throws RemoteException {
      this.allDevicePolicy.setRecentGone();
      return true;
   }

   public boolean setRecentVisible(Context var1) throws RemoteException {
      this.allDevicePolicy.setRecentVisible();
      return true;
   }

   public boolean setRecordDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setRecordDisable();
      return true;
   }

   public boolean setRecordEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setRecordEnable();
      return true;
   }

   public boolean setRotatingScreen(Context var1, boolean var2) throws RemoteException {
      this.allDevicePolicy.setRotatingScreen(var2);
      return true;
   }

   public boolean setSDOTGDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setSDOTGDisable();
      return true;
   }

   public boolean setSDOTGEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setSDOTGEnable();
      return true;
   }

   public boolean setScreenShotDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setScreenShotDisable();
      return true;
   }

   public boolean setScreenShotEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setScreenShotEnable();
      return true;
   }

   public boolean setSettingOptionGone(Context var1, int var2) throws RemoteException {
      this.allDevicePolicy.setSettingOptionGone(var2);
      return true;
   }

   public boolean setSettingOptionVisible(Context var1, int var2) throws RemoteException {
      this.allDevicePolicy.setSettingOptionVisible(var2);
      return true;
   }

   public boolean setStatusBarDropDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setStatusBarDropDisable();
      return true;
   }

   public boolean setStatusBarDropEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setStatusBarDropEnable();
      return true;
   }

   public boolean setStatusBarGone(Context var1) throws RemoteException {
      this.allDevicePolicy.setStatusBarGone();
      return true;
   }

   public boolean setStatusBarVisible(Context var1) throws RemoteException {
      this.allDevicePolicy.setStatusBarVisible();
      return true;
   }

   public boolean setStatusItem(Context var1, String var2) throws RemoteException {
      this.allDevicePolicy.setStatusItem(var2);
      return true;
   }

   public void setSysTime(long var1) throws RemoteException {
      this.allDevicePolicy.setSysTime(var1);
   }

   public boolean setUidToAppList(Context var1, List<String> var2) throws RemoteException {
      this.allDevicePolicy.setUidToAppList(var2);
      return true;
   }

   public boolean setUsageAccessDetails(Context var1, String var2, boolean var3) throws RemoteException {
      return this.allDevicePolicy.setUsageAccessDetails(var2, var3);
   }

   public boolean setUsbDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setUsbDisable();
      return true;
   }

   public boolean setUsbEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setUsbEnable();
      return true;
   }

   public void setUserCanMakeCalls(boolean var1) throws RemoteException {
      this.allDevicePolicy.setUserCanMakeCalls(var1);
   }

   public void setUserCanReceiveCalls(boolean var1) throws RemoteException {
      this.allDevicePolicy.setUserCanReceiveCalls(var1);
   }

   public boolean setVolAddDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setVolAddDisable();
      return true;
   }

   public boolean setVolAddEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setVolAddEnable();
      return true;
   }

   public boolean setVolAddGone(Context var1) throws RemoteException {
      this.allDevicePolicy.setVolAddGone();
      return true;
   }

   public boolean setVolAddVisible(Context var1) throws RemoteException {
      this.allDevicePolicy.setVolAddVisible();
      return true;
   }

   public boolean setVolSubDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setVolSubDisable();
      return true;
   }

   public boolean setVolSubEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setVolSubEnable();
      return true;
   }

   public boolean setVolSubGone(Context var1) throws RemoteException {
      this.allDevicePolicy.setVolSubGone();
      return true;
   }

   public boolean setVolSubVisible(Context var1) throws RemoteException {
      this.allDevicePolicy.setVolSubVisible();
      return true;
   }

   public void setWhiteNetApp(List<String> var1) throws RemoteException {
      this.allDevicePolicy.setWhiteNetApp(var1);
   }

   public void setWhiteUrlList(List<String> var1) throws RemoteException {
      this.allDevicePolicy.setWhiteUrlList(var1);
   }

   public void setWhiteipList(List<String> var1) {
      this.allDevicePolicy.setWhiteipList(var1);
   }

   public boolean setWifiAdvanceDisable(Context var1) throws RemoteException {
      this.allDevicePolicy.setWifiAdvanceDisable();
      return true;
   }

   public boolean setWifiAdvanceEnable(Context var1) throws RemoteException {
      this.allDevicePolicy.setWifiAdvanceEnable();
      return true;
   }

   public void shutdown() throws RemoteException {
      this.allDevicePolicy.shutdown();
   }

   public boolean silentInstall(Context var1, String var2, boolean var3) throws RemoteException {
      this.allDevicePolicy.silentInstall(var2, var3);
      return true;
   }

   public boolean silentInstallForResult(Context var1, String var2, String var3, boolean var4) throws RemoteException {
      return this.allDevicePolicy.silentInstallForResult(var2, var3, var4);
   }

   public boolean silentScreenShot(Context var1, String var2) throws RemoteException {
      this.allDevicePolicy.silentScreenShot(var2);
      return true;
   }

   public boolean silentUninstall(Context var1, String var2) throws RemoteException {
      this.allDevicePolicy.silentUninstall(var2);
      return true;
   }

   public void turnOnAdb(boolean var1) throws RemoteException {
      this.allDevicePolicy.turnOnAdb(var1);
   }
}
