package android.wintech;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class AllDevicePolicy {
   private static final String BroadcastFilter = "com.android.alldowintech.EVENT";
   private String TAG = "AllDevicePolicy";
   List<String> allow_notification_list;
   List<String> def_permission_app_list;
   List<String> dis_activity_list;
   List<String> dis_run_app_list;
   boolean fir_wall_value;
   List<String> ip_black_list;
   List<String> ip_white_list;
   List<String> keep_alive_list;
   private AllListDataSave mAllListDataSave;
   private Context mContext;
   private IAlldowintechService mService;
   List<String> net_black_app_list;
   List<String> net_white_app_list;
   List<String> notification_white_list;
   List<String> pac_white_list;
   List<String> uninstall_black_list;
   List<String> url_black_list;
   List<String> url_white_list;

   public AllDevicePolicy(Context var1, IAlldowintechService var2) {
      this.mContext = var1;
      this.mService = var2;
      this.mAllListDataSave = new AllListDataSave(var1);
      this.initData();
   }

   public boolean addAppInstallWhiteList(List<String> var1) throws RemoteException {
      List var3 = this.mAllListDataSave.getPackageWhiteList();
      this.pac_white_list.clear();
      HashSet var4 = new HashSet(var3);
      var4.addAll(var1);
      var3.clear();
      var3.addAll(var4);

      for(int var2 = 0; var2 < var3.size(); ++var2) {
         this.pac_white_list.add((String)var3.get(var2));
      }

      this.mAllListDataSave.setPackageWhiteList(this.pac_white_list);
      return true;
   }

   public boolean addAppUninstallBlackList(List<String> var1) throws RemoteException {
      List var4 = this.mAllListDataSave.getPackageBalckList();
      this.uninstall_black_list.clear();
      HashSet var3 = new HashSet(var4);
      var3.addAll(var1);
      var4.clear();
      var4.addAll(var3);

      for(int var2 = 0; var2 < var4.size(); ++var2) {
         this.uninstall_black_list.add((String)var4.get(var2));
      }

      this.mAllListDataSave.setPackageBalckList(this.uninstall_black_list);
      return true;
   }

   public void addBlackUrlList(List<String> var1) throws RemoteException {
      this.mService.addBlackUrlList(var1);
   }

   public void addWhiteUrl(String var1) throws RemoteException {
      this.mService.addWhiteUrl(var1);
   }

   public boolean clearAppInstallWhiteList() throws RemoteException {
      this.pac_white_list.clear();
      this.mAllListDataSave.setPackageWhiteList(this.pac_white_list);
      return true;
   }

   public boolean clearAppUninstallBlackList() throws RemoteException {
      this.uninstall_black_list.clear();
      this.mAllListDataSave.setPackageBalckList(this.uninstall_black_list);
      return true;
   }

   public boolean clearHomeLauncher() throws RemoteException {
      this.mService.clearHomeLauncher();
      return true;
   }

   public boolean clearLockScreen() throws RemoteException {
      this.mService.clearLockScreen();
      return true;
   }

   public boolean clearNetworkWhiteList() throws RemoteException {
      this.url_white_list.clear();
      this.mAllListDataSave.setUrlWhiteList(this.url_white_list);
      return true;
   }

   public boolean clearSandbox() throws RemoteException {
      return this.mService.clearSandbox();
   }

   public boolean clearUidAppList() throws RemoteException {
      this.net_white_app_list.clear();
      this.mAllListDataSave.setNetWhiteAppList(this.net_white_app_list);
      this.mService.clearUidAppList();
      return true;
   }

   public boolean delAppInstallWhiteList(List<String> var1) throws RemoteException {
      List var2 = this.mAllListDataSave.getPackageWhiteList();
      this.pac_white_list.clear();
      var2.removeAll(var1);
      this.mAllListDataSave.setPackageWhiteList(var2);
      return true;
   }

   public boolean delAppUninstallBlackList(List<String> var1) throws RemoteException {
      List var2 = this.mAllListDataSave.getPackageBalckList();
      this.uninstall_black_list.clear();
      var2.removeAll(var1);
      this.mAllListDataSave.setPackageBalckList(var2);
      return true;
   }

   public boolean delDefaultEnabledPermissions(List<String> var1) throws RemoteException {
      List var2 = this.mAllListDataSave.getPermissionAppList();
      var2.removeAll(var1);
      this.mAllListDataSave.setPermissionAppList(var2);
      return true;
   }

   public boolean delNotificationWhiteList(List<String> var1) throws RemoteException {
      List var2 = this.mAllListDataSave.getNotificationWhiteList();
      this.notification_white_list.clear();
      var2.removeAll(var1);
      this.mAllListDataSave.setNotificationWhiteList(var2);
      return true;
   }

   public boolean forceStopApp(String var1) throws RemoteException {
      this.mService.forceStopApp(var1);
      return true;
   }

   public List<String> getAppInstallWhiteList() {
      return this.getInstallPackageWhiteList();
   }

   public List<String> getAppRulePackageList() {
      List var3 = this.mAllListDataSave.getNetWhiteAppList();
      this.net_white_app_list.clear();
      String var2 = this.TAG;
      StringBuilder var4 = new StringBuilder();
      var4.append("wintech add for getWhiteNetApp tmp_white_list = ");
      var4.append(var3);
      var4.append(" tmp_white_list.size() = ");
      var4.append(var3.size());
      Log.d(var2, var4.toString());

      for(int var1 = 0; var1 < var3.size(); ++var1) {
         this.net_white_app_list.add((String)var3.get(var1));
      }

      return this.net_white_app_list;
   }

   public List<String> getAppUnInstallBlackList() {
      List var1 = this.mAllListDataSave.getPackageBalckList();
      this.uninstall_black_list = var1;
      return var1;
   }

   public List<String> getBlackUrlList() {
      List var2 = this.mAllListDataSave.getBlackUrlList();
      this.url_black_list.clear();

      for(int var1 = 0; var1 < var2.size(); ++var1) {
         this.url_black_list.add((String)var2.get(var1));
      }

      return this.url_black_list;
   }

   public List<String> getBlackipList() {
      List var2 = this.mAllListDataSave.getBlackipList();
      this.ip_black_list.clear();

      for(int var1 = 0; var1 < var2.size(); ++var1) {
         this.ip_black_list.add((String)var2.get(var1));
      }

      return this.ip_black_list;
   }

   public boolean getColorBlindnessState() throws RemoteException {
      return this.mService.getColorBlindnessState();
   }

   public String getCountryCode() throws RemoteException {
      return this.mService.getCountryCode();
   }

   public String getCurrentTime() throws RemoteException {
      return this.mService.getCurrentTime();
   }

   public String getCurrentTimezone() throws RemoteException {
      return this.mService.getCurrentTimezone();
   }

   public List<String> getDefaultEnabledPermissions() throws RemoteException {
      List var2 = this.mAllListDataSave.getPermissionAppList();
      this.def_permission_app_list.clear();

      for(int var1 = 0; var1 < var2.size(); ++var1) {
         this.def_permission_app_list.add((String)var2.get(var1));
      }

      return this.def_permission_app_list;
   }

   public List<String> getDenyAppPackageNameList() throws RemoteException {
      return this.mAllListDataSave.getNetBlackAppList();
   }

   public List<String> getDisallowedRunningApp() {
      List var1 = this.mAllListDataSave.getDisRunAppList();
      this.dis_run_app_list = var1;
      return var1;
   }

   public List<String> getForbidenAppList() throws RemoteException {
      List var1 = this.mAllListDataSave.getDisRunAppList();
      this.dis_run_app_list = var1;
      return var1;
   }

   public List<String> getInstallNotificationWhiteList() {
      List var2 = this.mAllListDataSave.getNotificationWhiteList();
      this.notification_white_list.clear();
      String var3 = this.TAG;
      StringBuilder var4 = new StringBuilder();
      var4.append("wintech add for getInstallNotificationWhiteList tmp_notification_white_list = ");
      var4.append(var2);
      var4.append(" tmp_notification_white_list.size() = ");
      var4.append(var2.size());
      Log.d(var3, var4.toString());

      for(int var1 = 0; var1 < var2.size(); ++var1) {
         this.notification_white_list.add((String)var2.get(var1));
      }

      return this.notification_white_list;
   }

   public List<String> getInstallPackageWhiteList() {
      List var2 = this.mAllListDataSave.getPackageWhiteList();
      this.pac_white_list.clear();
      String var3 = this.TAG;
      StringBuilder var4 = new StringBuilder();
      var4.append("wintech add for getInstallPackageWhiteList tmp_white_list = ");
      var4.append(var2);
      var4.append(" tmp_white_list.size() = ");
      var4.append(var2.size());
      Log.d(var3, var4.toString());

      for(int var1 = 0; var1 < var2.size(); ++var1) {
         this.pac_white_list.add((String)var2.get(var1));
      }

      return this.pac_white_list;
   }

   public List<String> getKeepAliveList() {
      List var2 = this.mAllListDataSave.getKeepAliveList();
      this.keep_alive_list.clear();
      String var3 = this.TAG;
      StringBuilder var4 = new StringBuilder();
      var4.append("wintech add for getKeepAliveList tmp_white_list = ");
      var4.append(var2);
      var4.append(" tmp_white_list.size() = ");
      var4.append(var2.size());
      Log.d(var3, var4.toString());

      for(int var1 = 0; var1 < var2.size(); ++var1) {
         this.keep_alive_list.add((String)var2.get(var1));
      }

      return this.keep_alive_list;
   }

   public String getMAC() throws RemoteException {
      return this.mService.getMAC();
   }

   public String getMACaddress() throws RemoteException {
      return this.mService.getMACaddress();
   }

   public boolean getNetFirwall() {
      boolean var1 = this.mAllListDataSave.getNetFirWall();
      this.fir_wall_value = var1;
      return var1;
   }

   public boolean getNightModeState() throws RemoteException {
      this.mService.getNightModeState();
      return this.mService.getNightModeState();
   }

   public List<String> getNotificationWhiteList() {
      return this.getInstallNotificationWhiteList();
   }

   public List<String> getThirdAppPkgList() throws RemoteException {
      return this.mService.getThirdAppPkgList();
   }

   public List<String> getWebWhiteList() {
      List var2 = this.mAllListDataSave.getUrlWhiteList();
      this.url_white_list.clear();
      String var3 = this.TAG;
      StringBuilder var4 = new StringBuilder();
      var4.append("wintech add for getWhiteUrlList tmp_white_list = ");
      var4.append(var2);
      var4.append(" tmp_white_list.size() = ");
      var4.append(var2.size());
      Log.d(var3, var4.toString());

      for(int var1 = 0; var1 < var2.size(); ++var1) {
         this.url_white_list.add((String)var2.get(var1));
      }

      return this.url_white_list;
   }

   public List<String> getWhiteNetApp() {
      List var2 = this.mAllListDataSave.getNetWhiteAppList();
      this.net_white_app_list.clear();

      for(int var1 = 0; var1 < var2.size(); ++var1) {
         this.net_white_app_list.add((String)var2.get(var1));
      }

      return this.net_white_app_list;
   }

   public List<String> getWhiteUrlList() {
      List var2 = this.mAllListDataSave.getUrlWhiteList();
      this.url_white_list.clear();
      String var3 = this.TAG;
      StringBuilder var4 = new StringBuilder();
      var4.append("wintech add for getWhiteUrlList tmp_white_list = ");
      var4.append(var2);
      var4.append(" tmp_white_list.size() = ");
      var4.append(var2.size());
      Log.d(var3, var4.toString());

      for(int var1 = 0; var1 < var2.size(); ++var1) {
         this.url_white_list.add((String)var2.get(var1));
      }

      return this.url_white_list;
   }

   public List<String> getWhiteipList() {
      List var2 = this.mAllListDataSave.getipWhiteList();
      this.ip_white_list.clear();
      String var4 = this.TAG;
      StringBuilder var3 = new StringBuilder();
      var3.append("wintech add for getWhiteipList tmp_white_list = ");
      var3.append(var2);
      var3.append(" tmp_white_list.size() = ");
      var3.append(var2.size());
      Log.d(var4, var3.toString());

      for(int var1 = 0; var1 < var2.size(); ++var1) {
         this.ip_white_list.add((String)var2.get(var1));
      }

      return this.ip_white_list;
   }

   public void initData() {
      this.pac_white_list = new ArrayList();
      this.notification_white_list = new ArrayList();
      this.keep_alive_list = new ArrayList();
      this.net_white_app_list = new ArrayList();
      this.net_black_app_list = new ArrayList();
      this.url_white_list = new ArrayList();
      this.dis_run_app_list = new ArrayList();
      this.ip_white_list = new ArrayList();
      this.url_black_list = new ArrayList();
      this.ip_black_list = new ArrayList();
      this.allow_notification_list = new ArrayList();
      this.dis_activity_list = new ArrayList();
      this.uninstall_black_list = new ArrayList();
      this.def_permission_app_list = new ArrayList();
   }

   public void killApplicationProcess(String var1) throws RemoteException {
      this.mService.killApplicationProcess(var1);
   }

   public boolean openContactsDialPage() throws RemoteException {
      return this.mService.openContactsDialPage();
   }

   public void reboot() throws RemoteException {
      this.mService.reboot("reboot");
   }

   public void resetFactory() throws RemoteException {
      this.mService.resetFactory();
   }

   public boolean setADBDisable() throws RemoteException {
      this.mService.setADBDisable();
      return true;
   }

   public boolean setADBEnable() throws RemoteException {
      this.mService.setADBEnable();
      return true;
   }

   public boolean setApnDisable() throws RemoteException {
      this.mService.setApnDisable();
      return true;
   }

   public boolean setApnEnable() throws RemoteException {
      this.mService.setApnEnable();
      return true;
   }

   public boolean setAppAccessNetwork(String var1, boolean var2) throws RemoteException {
      this.net_black_app_list.clear();
      List var4 = this.mAllListDataSave.getNetBlackAppList();
      if (var2) {
         if (var4.contains(var1)) {
            var4.remove(var1);
            this.mAllListDataSave.setNetBlackAppList(var4);
         }
      } else if (!var4.contains(var1)) {
         var4.add(var1);
         this.mAllListDataSave.setNetBlackAppList(var4);
      }

      String var5 = this.TAG;
      StringBuilder var3 = new StringBuilder();
      var3.append("wintech add for getDisAppRulePackageList tmp_net_black_app_list = ");
      var3.append(var4);
      var3.append(" tmp_net_black_app_list.size() = ");
      var3.append(var4.size());
      Log.d(var5, var3.toString());
      this.mService.setAppAccessNetwork(var1, var2);
      return true;
   }

   public boolean setAppDisable(List<String> var1) throws RemoteException {
      this.dis_run_app_list.clear();
      List var4 = this.mAllListDataSave.getDisRunAppList();
      HashSet var3 = new HashSet(var4);
      var3.addAll(var1);
      var4.clear();
      var4.addAll(var3);

      for(int var2 = 0; var2 < var4.size(); ++var2) {
         this.dis_run_app_list.add((String)var4.get(var2));
      }

      this.mAllListDataSave.setDisRunAppList(this.dis_run_app_list);
      this.mService.setAppDisable(var1);
      return true;
   }

   public boolean setAppEnable(List<String> var1) throws RemoteException {
      List var2 = this.mAllListDataSave.getDisRunAppList();
      this.dis_run_app_list.clear();
      var2.removeAll(var1);
      this.mAllListDataSave.setDisRunAppList(var2);
      this.mService.setAppEnable(var1);
      return true;
   }

   public boolean setBackDisable() throws RemoteException {
      this.mService.setBackDisable();
      return true;
   }

   public boolean setBackEnable() throws RemoteException {
      this.mService.setBackEnable();
      return true;
   }

   public boolean setBackGone() throws RemoteException {
      this.mService.setBackGone();
      return true;
   }

   public boolean setBackVisible() throws RemoteException {
      this.mService.setBackVisible();
      return true;
   }

   public void setBlackUrlList(List<String> var1) throws RemoteException {
      this.mService.setBlackUrlList(var1);
   }

   public boolean setBluetoothDisable() throws RemoteException {
      this.mService.setBluetoothDisable();
      return true;
   }

   public boolean setBluetoothEnable() throws RemoteException {
      this.mService.setBluetoothEnable();
      return true;
   }

   public boolean setCameraDisable() throws RemoteException {
      this.mService.setCameraDisable();
      return true;
   }

   public boolean setCameraEnable() throws RemoteException {
      this.mService.setCameraEnable();
      return true;
   }

   public boolean setColorBlindnessDisable() throws RemoteException {
      this.mService.setColorBlindnessDisable();
      return true;
   }

   public boolean setColorBlindnessEnable() throws RemoteException {
      this.mService.setColorBlindnessEnable();
      return true;
   }

   public boolean setDefaultBrowser(String var1) throws RemoteException {
      this.mService.setDefaultBrowser(var1);
      return true;
   }

   public boolean setDefaultEnabledPermissions(List<String> var1) throws RemoteException {
      List var3 = this.mAllListDataSave.getPermissionAppList();
      this.def_permission_app_list.clear();
      HashSet var4 = new HashSet(var3);
      var4.addAll(var1);
      var3.clear();
      var3.addAll(var4);

      for(int var2 = 0; var2 < var3.size(); ++var2) {
         this.def_permission_app_list.add((String)var3.get(var2));
      }

      this.mAllListDataSave.setPermissionAppList(this.def_permission_app_list);
      return true;
   }

   public boolean setDeviceAdministrators(String var1, String var2) throws RemoteException {
      return this.mService.setDeviceAdministrators(var1, var2);
   }

   public boolean setDeviceDate(long var1) throws RemoteException {
      this.mService.setDeviceDate(var1);
      return true;
   }

   public boolean setDeviceReboot() throws RemoteException {
      this.mService.setDeviceReboot();
      return true;
   }

   public boolean setDeviceShutDown() throws RemoteException {
      this.mService.setDeviceShutDown();
      return true;
   }

   public boolean setDeviceSleeporWakeup(boolean var1) throws RemoteException {
      this.mService.setDeviceSleeporWakeup(var1);
      return true;
   }

   public boolean setDeviceTimezone(String var1) throws RemoteException {
      this.mService.setDeviceTimezone(var1);
      return true;
   }

   public void setDisallowedRunningApp(List<String> var1) {
      this.dis_run_app_list.clear();
      if (var1 != null && var1.size() > 0) {
         for(int var2 = 0; var2 < var1.size(); ++var2) {
            this.dis_run_app_list.add((String)var1.get(var2));
         }

         this.mAllListDataSave.setDisRunAppList(this.dis_run_app_list);
      } else {
         this.mAllListDataSave.setDisRunAppList(this.dis_run_app_list);
      }
   }

   public boolean setDistanceInduction(boolean var1) throws RemoteException {
      this.mService.setDistanceInduction(var1);
      return true;
   }

   public boolean setEnableGlobalNetwork(boolean var1) throws RemoteException {
      this.mService.setEnableGlobalNetwork(var1);
      return true;
   }

   public boolean setGpsDisable() throws RemoteException {
      this.mService.setGpsDisable();
      return true;
   }

   public boolean setGpsEnable() throws RemoteException {
      this.mService.setGpsEnable();
      return true;
   }

   public boolean setHomeDisable() throws RemoteException {
      this.mService.setHomeDisable();
      return true;
   }

   public boolean setHomeEnable() throws RemoteException {
      this.mService.setHomeEnable();
      return true;
   }

   public boolean setHomeGone() throws RemoteException {
      this.mService.setHomeGone();
      return true;
   }

   public boolean setHomeLauncher(String var1) throws RemoteException {
      this.mService.setHomeLauncher(var1);
      return true;
   }

   public boolean setHomeVisible() throws RemoteException {
      this.mService.setHomeVisible();
      return true;
   }

   public boolean setInstallNonMarketApp(boolean var1) throws RemoteException {
      this.mService.setInstallNonMarketApp(var1);
      return true;
   }

   public void setInstallPackageWhiteList(List<String> var1) {
      this.mAllListDataSave.getPackageWhiteList();
      this.pac_white_list.clear();
      String var4 = this.TAG;
      StringBuilder var3 = new StringBuilder();
      var3.append("wintech add for setInstallPackageWhiteList packageNames = ");
      var3.append(var1);
      var3.append(" packageNames.size() = ");
      var3.append(var1.size());
      Log.d(var4, var3.toString());
      if (var1 != null && var1.size() > 0) {
         for(int var2 = 0; var2 < var1.size(); ++var2) {
            this.pac_white_list.add((String)var1.get(var2));
         }

         this.mAllListDataSave.setPackageWhiteList(this.pac_white_list);
      } else {
         this.mAllListDataSave.setPackageWhiteList(this.pac_white_list);
      }
   }

   public void setKeepAliveList(List<String> var1) {
      this.keep_alive_list.clear();
      if (var1 != null && var1.size() > 0) {
         for(int var2 = 0; var2 < var1.size(); ++var2) {
            this.keep_alive_list.add((String)var1.get(var2));
         }

         this.mAllListDataSave.setKeepAliveList(this.keep_alive_list);
      } else {
         this.mAllListDataSave.setKeepAliveList(this.keep_alive_list);
      }
   }

   public boolean setMTPDisable() throws RemoteException {
      this.mService.setMTPDisable();
      return true;
   }

   public boolean setMTPEnable() throws RemoteException {
      this.mService.setMTPEnable();
      return true;
   }

   public void setNetFirwall(boolean var1) throws RemoteException {
      this.fir_wall_value = var1;
      this.mAllListDataSave.setNetFirWall(var1);
      this.mService.setNetFirwall(var1);
   }

   public boolean setNetworkWhiteList(List<String> var1, int var2) throws RemoteException {
      List var4 = this.mAllListDataSave.getUrlWhiteList();
      this.url_white_list.clear();
      HashSet var5 = new HashSet(var4);
      var5.addAll(var1);
      var4.clear();
      var4.addAll(var5);

      for(int var3 = 0; var3 < var4.size(); ++var3) {
         this.url_white_list.add((String)var4.get(var3));
      }

      this.mAllListDataSave.setUrlWhiteList(this.url_white_list);
      this.mService.setNetworkWhiteList(this.url_white_list, var2);
      return true;
   }

   public boolean setNightMode(boolean var1) throws RemoteException {
      this.mService.setNightMode(var1);
      return true;
   }

   public boolean setNotificationDisable() throws RemoteException {
      this.mService.setNotificationDisable();
      return true;
   }

   public boolean setNotificationEnable() throws RemoteException {
      this.mService.setNotificationEnable();
      return true;
   }

   public boolean setNotificationWhiteList(List<String> var1) throws RemoteException {
      List var4 = this.mAllListDataSave.getNotificationWhiteList();
      this.notification_white_list.clear();
      HashSet var3 = new HashSet(var4);
      var3.addAll(var1);
      var4.clear();
      var4.addAll(var3);

      for(int var2 = 0; var2 < var4.size(); ++var2) {
         this.notification_white_list.add((String)var4.get(var2));
      }

      this.mAllListDataSave.setNotificationWhiteList(this.notification_white_list);
      return true;
   }

   public boolean setPowerKeyDisable() throws RemoteException {
      this.mService.setPowerKeyDisable();
      return true;
   }

   public boolean setPowerKeyEnable() throws RemoteException {
      this.mService.setPowerKeyEnable();
      return true;
   }

   public boolean setRecentDisable() throws RemoteException {
      this.mService.setRecentDisable();
      return true;
   }

   public boolean setRecentEnable() throws RemoteException {
      this.mService.setRecentEnable();
      return true;
   }

   public boolean setRecentGone() throws RemoteException {
      this.mService.setRecentGone();
      return true;
   }

   public boolean setRecentVisible() throws RemoteException {
      this.mService.setRecentVisible();
      return true;
   }

   public boolean setRecordDisable() throws RemoteException {
      this.mService.setRecordDisable();
      return true;
   }

   public boolean setRecordEnable() throws RemoteException {
      this.mService.setRecordEnable();
      return true;
   }

   public boolean setRotatingScreen(boolean var1) throws RemoteException {
      this.mService.setRotatingScreen(var1);
      return true;
   }

   public boolean setSDOTGDisable() throws RemoteException {
      this.mService.setSDOTGDisable();
      return true;
   }

   public boolean setSDOTGEnable() throws RemoteException {
      this.mService.setSDOTGEnable();
      return true;
   }

   public boolean setScreenShotDisable() throws RemoteException {
      this.mService.setScreenShotDisable();
      return true;
   }

   public boolean setScreenShotEnable() throws RemoteException {
      this.mService.setScreenShotEnable();
      return true;
   }

   public boolean setSettingOptionGone(int var1) throws RemoteException {
      this.mService.setSettingOptionGone(var1);
      return true;
   }

   public boolean setSettingOptionVisible(int var1) throws RemoteException {
      this.mService.setSettingOptionVisible(var1);
      return true;
   }

   public boolean setStatusBarDropDisable() throws RemoteException {
      this.mService.setStatusBarDropDisable();
      return true;
   }

   public boolean setStatusBarDropEnable() throws RemoteException {
      this.mService.setStatusBarDropEnable();
      return true;
   }

   public boolean setStatusBarGone() throws RemoteException {
      this.mService.setStatusBarGone();
      return true;
   }

   public boolean setStatusBarVisible() throws RemoteException {
      this.mService.setStatusBarVisible();
      return true;
   }

   public boolean setStatusItem(String var1) throws RemoteException {
      this.mService.setStatusItem(var1);
      return true;
   }

   public void setSysTime(long var1) throws RemoteException {
      this.mService.setSysTime(var1);
   }

   public boolean setUidToAppList(List<String> var1) throws RemoteException {
      this.net_white_app_list.clear();
      if (var1 != null && var1.size() > 0) {
         for(int var2 = 0; var2 < var1.size(); ++var2) {
            this.net_white_app_list.add((String)var1.get(var2));
         }

         this.mAllListDataSave.setNetWhiteAppList(this.net_white_app_list);
      } else {
         this.mAllListDataSave.setNetWhiteAppList(this.net_white_app_list);
      }

      this.mService.setUidToAppList(var1);
      return true;
   }

   public boolean setUsageAccessDetails(String var1, boolean var2) throws RemoteException {
      return this.mService.setUsageAccessDetails(var1, var2);
   }

   public boolean setUsbDisable() throws RemoteException {
      this.mService.setUsbDisable();
      return true;
   }

   public boolean setUsbEnable() throws RemoteException {
      this.mService.setUsbEnable();
      return true;
   }

   public void setUserCanMakeCalls(boolean var1) throws RemoteException {
      this.mService.setUserCanMakeCalls(var1);
   }

   public void setUserCanReceiveCalls(boolean var1) throws RemoteException {
      this.mService.setUserCanReceiveCalls(var1);
   }

   public boolean setVolAddDisable() throws RemoteException {
      this.mService.setVolAddDisable();
      return true;
   }

   public boolean setVolAddEnable() throws RemoteException {
      this.mService.setVolAddEnable();
      return true;
   }

   public boolean setVolAddGone() throws RemoteException {
      this.mService.setVolAddGone();
      return true;
   }

   public boolean setVolAddVisible() throws RemoteException {
      this.mService.setVolAddVisible();
      return true;
   }

   public boolean setVolSubDisable() throws RemoteException {
      this.mService.setVolSubDisable();
      return true;
   }

   public boolean setVolSubEnable() throws RemoteException {
      this.mService.setVolSubEnable();
      return true;
   }

   public boolean setVolSubGone() throws RemoteException {
      this.mService.setVolSubGone();
      return true;
   }

   public boolean setVolSubVisible() throws RemoteException {
      this.mService.setVolSubVisible();
      return true;
   }

   public void setWhiteNetApp(List<String> var1) throws RemoteException {
      this.mService.setWhiteNetApp(var1);
   }

   public void setWhiteUrlList(List<String> var1) throws RemoteException {
      this.mService.setWhiteUrlList(var1);
   }

   public void setWhiteipList(List<String> var1) {
      this.ip_white_list.clear();
      if (var1 != null && var1.size() > 0) {
         for(int var2 = 0; var2 < var1.size(); ++var2) {
            this.ip_white_list.add((String)var1.get(var2));
         }

         this.mAllListDataSave.setipWhiteList(this.ip_white_list);
      } else {
         this.mAllListDataSave.setipWhiteList(this.ip_white_list);
      }

   }

   public boolean setWifiAdvanceDisable() throws RemoteException {
      this.mService.setWifiAdvanceDisable();
      return true;
   }

   public boolean setWifiAdvanceEnable() throws RemoteException {
      this.mService.setWifiAdvanceEnable();
      return true;
   }

   public void shutdown() throws RemoteException {
      this.mService.shutdown(false, "shutdown", false);
   }

   public boolean silentInstall(String var1, boolean var2) throws RemoteException {
      this.mService.silentInstall(var1, var2);
      return true;
   }

   public boolean silentInstallForResult(String var1, String var2, boolean var3) throws RemoteException {
      return this.mService.silentInstallForResult(var1, var2, var3);
   }

   public boolean silentScreenShot(String var1) throws RemoteException {
      this.mService.silentScreenShot(var1);
      return true;
   }

   public boolean silentUninstall(String var1) throws RemoteException {
      this.mService.silentUninstall(var1);
      return true;
   }

   public void turnOnAdb(boolean var1) throws RemoteException {
      this.mService.turnOnAdb(var1);
   }
}
