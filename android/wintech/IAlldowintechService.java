package android.wintech;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

public interface IAlldowintechService extends IInterface {
   String DESCRIPTOR = "android.wintech.IAlldowintechService";

   boolean addAppInstallWhiteList(List<String> var1) throws RemoteException;

   boolean addAppUninstallBlackList(List<String> var1) throws RemoteException;

   void addBlackUrlList(List<String> var1) throws RemoteException;

   void addWhiteUrl(String var1) throws RemoteException;

   boolean clearAppInstallWhiteList() throws RemoteException;

   boolean clearAppUninstallBlackList() throws RemoteException;

   boolean clearHomeLauncher() throws RemoteException;

   boolean clearLockScreen() throws RemoteException;

   boolean clearNetworkWhiteList() throws RemoteException;

   boolean clearSandbox() throws RemoteException;

   boolean clearUidAppList() throws RemoteException;

   boolean delAppInstallWhiteList(List<String> var1) throws RemoteException;

   boolean delAppUninstallBlackList(List<String> var1) throws RemoteException;

   boolean delDefaultEnabledPermissions(List<String> var1) throws RemoteException;

   boolean delNotificationWhiteList(List<String> var1) throws RemoteException;

   boolean forceStopApp(String var1) throws RemoteException;

   List<String> getAppInstallWhiteList() throws RemoteException;

   List<String> getAppRulePackageList() throws RemoteException;

   List<String> getAppUnInstallBlackList() throws RemoteException;

   boolean getColorBlindnessState() throws RemoteException;

   String getCountryCode() throws RemoteException;

   String getCurrentTime() throws RemoteException;

   String getCurrentTimezone() throws RemoteException;

   List<String> getDefaultEnabledPermissions() throws RemoteException;

   List<String> getDenyAppPackageNameList() throws RemoteException;

   List<String> getForbidenAppList() throws RemoteException;

   String getMAC() throws RemoteException;

   String getMACaddress() throws RemoteException;

   boolean getNightModeState() throws RemoteException;

   List<String> getNotificationWhiteList() throws RemoteException;

   List<String> getThirdAppPkgList() throws RemoteException;

   List<String> getWebWhiteList() throws RemoteException;

   void killApplicationProcess(String var1) throws RemoteException;

   boolean openContactsDialPage() throws RemoteException;

   void reboot(String var1) throws RemoteException;

   void resetFactory() throws RemoteException;

   boolean setADBDisable() throws RemoteException;

   boolean setADBEnable() throws RemoteException;

   boolean setApnDisable() throws RemoteException;

   boolean setApnEnable() throws RemoteException;

   boolean setAppAccessNetwork(String var1, boolean var2) throws RemoteException;

   boolean setAppDisable(List<String> var1) throws RemoteException;

   boolean setAppEnable(List<String> var1) throws RemoteException;

   boolean setBackDisable() throws RemoteException;

   boolean setBackEnable() throws RemoteException;

   boolean setBackGone() throws RemoteException;

   boolean setBackVisible() throws RemoteException;

   void setBlackUrlList(List<String> var1) throws RemoteException;

   boolean setBluetoothDisable() throws RemoteException;

   boolean setBluetoothEnable() throws RemoteException;

   boolean setCameraDisable() throws RemoteException;

   boolean setCameraEnable() throws RemoteException;

   boolean setColorBlindnessDisable() throws RemoteException;

   boolean setColorBlindnessEnable() throws RemoteException;

   boolean setDefaultBrowser(String var1) throws RemoteException;

   boolean setDefaultEnabledPermissions(List<String> var1) throws RemoteException;

   boolean setDeviceAdministrators(String var1, String var2) throws RemoteException;

   boolean setDeviceDate(long var1) throws RemoteException;

   boolean setDeviceReboot() throws RemoteException;

   boolean setDeviceShutDown() throws RemoteException;

   boolean setDeviceSleeporWakeup(boolean var1) throws RemoteException;

   boolean setDeviceTimezone(String var1) throws RemoteException;

   boolean setDistanceInduction(boolean var1) throws RemoteException;

   boolean setEnableGlobalNetwork(boolean var1) throws RemoteException;

   boolean setGpsDisable() throws RemoteException;

   boolean setGpsEnable() throws RemoteException;

   boolean setHomeDisable() throws RemoteException;

   boolean setHomeEnable() throws RemoteException;

   boolean setHomeGone() throws RemoteException;

   boolean setHomeLauncher(String var1) throws RemoteException;

   boolean setHomeVisible() throws RemoteException;

   boolean setInstallNonMarketApp(boolean var1) throws RemoteException;

   boolean setMTPDisable() throws RemoteException;

   boolean setMTPEnable() throws RemoteException;

   void setNetFirwall(boolean var1) throws RemoteException;

   boolean setNetworkWhiteList(List<String> var1, int var2) throws RemoteException;

   boolean setNightMode(boolean var1) throws RemoteException;

   boolean setNotificationDisable() throws RemoteException;

   boolean setNotificationEnable() throws RemoteException;

   boolean setNotificationWhiteList(List<String> var1) throws RemoteException;

   boolean setPowerKeyDisable() throws RemoteException;

   boolean setPowerKeyEnable() throws RemoteException;

   boolean setRecentDisable() throws RemoteException;

   boolean setRecentEnable() throws RemoteException;

   boolean setRecentGone() throws RemoteException;

   boolean setRecentVisible() throws RemoteException;

   boolean setRecordDisable() throws RemoteException;

   boolean setRecordEnable() throws RemoteException;

   boolean setRotatingScreen(boolean var1) throws RemoteException;

   boolean setSDOTGDisable() throws RemoteException;

   boolean setSDOTGEnable() throws RemoteException;

   boolean setScreenShotDisable() throws RemoteException;

   boolean setScreenShotEnable() throws RemoteException;

   boolean setSettingOptionGone(int var1) throws RemoteException;

   boolean setSettingOptionVisible(int var1) throws RemoteException;

   boolean setStatusBarDropDisable() throws RemoteException;

   boolean setStatusBarDropEnable() throws RemoteException;

   boolean setStatusBarGone() throws RemoteException;

   boolean setStatusBarVisible() throws RemoteException;

   boolean setStatusItem(String var1) throws RemoteException;

   void setSysTime(long var1) throws RemoteException;

   boolean setUidToAppList(List<String> var1) throws RemoteException;

   boolean setUsageAccessDetails(String var1, boolean var2) throws RemoteException;

   boolean setUsbDisable() throws RemoteException;

   boolean setUsbEnable() throws RemoteException;

   void setUserCanMakeCalls(boolean var1) throws RemoteException;

   void setUserCanReceiveCalls(boolean var1) throws RemoteException;

   boolean setVolAddDisable() throws RemoteException;

   boolean setVolAddEnable() throws RemoteException;

   boolean setVolAddGone() throws RemoteException;

   boolean setVolAddVisible() throws RemoteException;

   boolean setVolSubDisable() throws RemoteException;

   boolean setVolSubEnable() throws RemoteException;

   boolean setVolSubGone() throws RemoteException;

   boolean setVolSubVisible() throws RemoteException;

   void setWhiteNetApp(List<String> var1) throws RemoteException;

   void setWhiteUrlList(List<String> var1) throws RemoteException;

   boolean setWifiAdvanceDisable() throws RemoteException;

   boolean setWifiAdvanceEnable() throws RemoteException;

   void shutdown(boolean var1, String var2, boolean var3) throws RemoteException;

   boolean silentInstall(String var1, boolean var2) throws RemoteException;

   boolean silentInstallForResult(String var1, String var2, boolean var3) throws RemoteException;

   boolean silentScreenShot(String var1) throws RemoteException;

   boolean silentUninstall(String var1) throws RemoteException;

   void turnOnAdb(boolean var1) throws RemoteException;

   public static class Default implements IAlldowintechService {
      public boolean addAppInstallWhiteList(List<String> var1) throws RemoteException {
         return false;
      }

      public boolean addAppUninstallBlackList(List<String> var1) throws RemoteException {
         return false;
      }

      public void addBlackUrlList(List<String> var1) throws RemoteException {
      }

      public void addWhiteUrl(String var1) throws RemoteException {
      }

      public IBinder asBinder() {
         return null;
      }

      public boolean clearAppInstallWhiteList() throws RemoteException {
         return false;
      }

      public boolean clearAppUninstallBlackList() throws RemoteException {
         return false;
      }

      public boolean clearHomeLauncher() throws RemoteException {
         return false;
      }

      public boolean clearLockScreen() throws RemoteException {
         return false;
      }

      public boolean clearNetworkWhiteList() throws RemoteException {
         return false;
      }

      public boolean clearSandbox() throws RemoteException {
         return false;
      }

      public boolean clearUidAppList() throws RemoteException {
         return false;
      }

      public boolean delAppInstallWhiteList(List<String> var1) throws RemoteException {
         return false;
      }

      public boolean delAppUninstallBlackList(List<String> var1) throws RemoteException {
         return false;
      }

      public boolean delDefaultEnabledPermissions(List<String> var1) throws RemoteException {
         return false;
      }

      public boolean delNotificationWhiteList(List<String> var1) throws RemoteException {
         return false;
      }

      public boolean forceStopApp(String var1) throws RemoteException {
         return false;
      }

      public List<String> getAppInstallWhiteList() throws RemoteException {
         return null;
      }

      public List<String> getAppRulePackageList() throws RemoteException {
         return null;
      }

      public List<String> getAppUnInstallBlackList() throws RemoteException {
         return null;
      }

      public boolean getColorBlindnessState() throws RemoteException {
         return false;
      }

      public String getCountryCode() throws RemoteException {
         return null;
      }

      public String getCurrentTime() throws RemoteException {
         return null;
      }

      public String getCurrentTimezone() throws RemoteException {
         return null;
      }

      public List<String> getDefaultEnabledPermissions() throws RemoteException {
         return null;
      }

      public List<String> getDenyAppPackageNameList() throws RemoteException {
         return null;
      }

      public List<String> getForbidenAppList() throws RemoteException {
         return null;
      }

      public String getMAC() throws RemoteException {
         return null;
      }

      public String getMACaddress() throws RemoteException {
         return null;
      }

      public boolean getNightModeState() throws RemoteException {
         return false;
      }

      public List<String> getNotificationWhiteList() throws RemoteException {
         return null;
      }

      public List<String> getThirdAppPkgList() throws RemoteException {
         return null;
      }

      public List<String> getWebWhiteList() throws RemoteException {
         return null;
      }

      public void killApplicationProcess(String var1) throws RemoteException {
      }

      public boolean openContactsDialPage() throws RemoteException {
         return false;
      }

      public void reboot(String var1) throws RemoteException {
      }

      public void resetFactory() throws RemoteException {
      }

      public boolean setADBDisable() throws RemoteException {
         return false;
      }

      public boolean setADBEnable() throws RemoteException {
         return false;
      }

      public boolean setApnDisable() throws RemoteException {
         return false;
      }

      public boolean setApnEnable() throws RemoteException {
         return false;
      }

      public boolean setAppAccessNetwork(String var1, boolean var2) throws RemoteException {
         return false;
      }

      public boolean setAppDisable(List<String> var1) throws RemoteException {
         return false;
      }

      public boolean setAppEnable(List<String> var1) throws RemoteException {
         return false;
      }

      public boolean setBackDisable() throws RemoteException {
         return false;
      }

      public boolean setBackEnable() throws RemoteException {
         return false;
      }

      public boolean setBackGone() throws RemoteException {
         return false;
      }

      public boolean setBackVisible() throws RemoteException {
         return false;
      }

      public void setBlackUrlList(List<String> var1) throws RemoteException {
      }

      public boolean setBluetoothDisable() throws RemoteException {
         return false;
      }

      public boolean setBluetoothEnable() throws RemoteException {
         return false;
      }

      public boolean setCameraDisable() throws RemoteException {
         return false;
      }

      public boolean setCameraEnable() throws RemoteException {
         return false;
      }

      public boolean setColorBlindnessDisable() throws RemoteException {
         return false;
      }

      public boolean setColorBlindnessEnable() throws RemoteException {
         return false;
      }

      public boolean setDefaultBrowser(String var1) throws RemoteException {
         return false;
      }

      public boolean setDefaultEnabledPermissions(List<String> var1) throws RemoteException {
         return false;
      }

      public boolean setDeviceAdministrators(String var1, String var2) throws RemoteException {
         return false;
      }

      public boolean setDeviceDate(long var1) throws RemoteException {
         return false;
      }

      public boolean setDeviceReboot() throws RemoteException {
         return false;
      }

      public boolean setDeviceShutDown() throws RemoteException {
         return false;
      }

      public boolean setDeviceSleeporWakeup(boolean var1) throws RemoteException {
         return false;
      }

      public boolean setDeviceTimezone(String var1) throws RemoteException {
         return false;
      }

      public boolean setDistanceInduction(boolean var1) throws RemoteException {
         return false;
      }

      public boolean setEnableGlobalNetwork(boolean var1) throws RemoteException {
         return false;
      }

      public boolean setGpsDisable() throws RemoteException {
         return false;
      }

      public boolean setGpsEnable() throws RemoteException {
         return false;
      }

      public boolean setHomeDisable() throws RemoteException {
         return false;
      }

      public boolean setHomeEnable() throws RemoteException {
         return false;
      }

      public boolean setHomeGone() throws RemoteException {
         return false;
      }

      public boolean setHomeLauncher(String var1) throws RemoteException {
         return false;
      }

      public boolean setHomeVisible() throws RemoteException {
         return false;
      }

      public boolean setInstallNonMarketApp(boolean var1) throws RemoteException {
         return false;
      }

      public boolean setMTPDisable() throws RemoteException {
         return false;
      }

      public boolean setMTPEnable() throws RemoteException {
         return false;
      }

      public void setNetFirwall(boolean var1) throws RemoteException {
      }

      public boolean setNetworkWhiteList(List<String> var1, int var2) throws RemoteException {
         return false;
      }

      public boolean setNightMode(boolean var1) throws RemoteException {
         return false;
      }

      public boolean setNotificationDisable() throws RemoteException {
         return false;
      }

      public boolean setNotificationEnable() throws RemoteException {
         return false;
      }

      public boolean setNotificationWhiteList(List<String> var1) throws RemoteException {
         return false;
      }

      public boolean setPowerKeyDisable() throws RemoteException {
         return false;
      }

      public boolean setPowerKeyEnable() throws RemoteException {
         return false;
      }

      public boolean setRecentDisable() throws RemoteException {
         return false;
      }

      public boolean setRecentEnable() throws RemoteException {
         return false;
      }

      public boolean setRecentGone() throws RemoteException {
         return false;
      }

      public boolean setRecentVisible() throws RemoteException {
         return false;
      }

      public boolean setRecordDisable() throws RemoteException {
         return false;
      }

      public boolean setRecordEnable() throws RemoteException {
         return false;
      }

      public boolean setRotatingScreen(boolean var1) throws RemoteException {
         return false;
      }

      public boolean setSDOTGDisable() throws RemoteException {
         return false;
      }

      public boolean setSDOTGEnable() throws RemoteException {
         return false;
      }

      public boolean setScreenShotDisable() throws RemoteException {
         return false;
      }

      public boolean setScreenShotEnable() throws RemoteException {
         return false;
      }

      public boolean setSettingOptionGone(int var1) throws RemoteException {
         return false;
      }

      public boolean setSettingOptionVisible(int var1) throws RemoteException {
         return false;
      }

      public boolean setStatusBarDropDisable() throws RemoteException {
         return false;
      }

      public boolean setStatusBarDropEnable() throws RemoteException {
         return false;
      }

      public boolean setStatusBarGone() throws RemoteException {
         return false;
      }

      public boolean setStatusBarVisible() throws RemoteException {
         return false;
      }

      public boolean setStatusItem(String var1) throws RemoteException {
         return false;
      }

      public void setSysTime(long var1) throws RemoteException {
      }

      public boolean setUidToAppList(List<String> var1) throws RemoteException {
         return false;
      }

      public boolean setUsageAccessDetails(String var1, boolean var2) throws RemoteException {
         return false;
      }

      public boolean setUsbDisable() throws RemoteException {
         return false;
      }

      public boolean setUsbEnable() throws RemoteException {
         return false;
      }

      public void setUserCanMakeCalls(boolean var1) throws RemoteException {
      }

      public void setUserCanReceiveCalls(boolean var1) throws RemoteException {
      }

      public boolean setVolAddDisable() throws RemoteException {
         return false;
      }

      public boolean setVolAddEnable() throws RemoteException {
         return false;
      }

      public boolean setVolAddGone() throws RemoteException {
         return false;
      }

      public boolean setVolAddVisible() throws RemoteException {
         return false;
      }

      public boolean setVolSubDisable() throws RemoteException {
         return false;
      }

      public boolean setVolSubEnable() throws RemoteException {
         return false;
      }

      public boolean setVolSubGone() throws RemoteException {
         return false;
      }

      public boolean setVolSubVisible() throws RemoteException {
         return false;
      }

      public void setWhiteNetApp(List<String> var1) throws RemoteException {
      }

      public void setWhiteUrlList(List<String> var1) throws RemoteException {
      }

      public boolean setWifiAdvanceDisable() throws RemoteException {
         return false;
      }

      public boolean setWifiAdvanceEnable() throws RemoteException {
         return false;
      }

      public void shutdown(boolean var1, String var2, boolean var3) throws RemoteException {
      }

      public boolean silentInstall(String var1, boolean var2) throws RemoteException {
         return false;
      }

      public boolean silentInstallForResult(String var1, String var2, boolean var3) throws RemoteException {
         return false;
      }

      public boolean silentScreenShot(String var1) throws RemoteException {
         return false;
      }

      public boolean silentUninstall(String var1) throws RemoteException {
         return false;
      }

      public void turnOnAdb(boolean var1) throws RemoteException {
      }
   }

   public abstract static class Stub extends Binder implements IAlldowintechService {
      static final int TRANSACTION_addAppInstallWhiteList = 69;
      static final int TRANSACTION_addAppUninstallBlackList = 76;
      static final int TRANSACTION_addBlackUrlList = 15;
      static final int TRANSACTION_addWhiteUrl = 13;
      static final int TRANSACTION_clearAppInstallWhiteList = 73;
      static final int TRANSACTION_clearAppUninstallBlackList = 78;
      static final int TRANSACTION_clearHomeLauncher = 91;
      static final int TRANSACTION_clearLockScreen = 101;
      static final int TRANSACTION_clearNetworkWhiteList = 95;
      static final int TRANSACTION_clearSandbox = 123;
      static final int TRANSACTION_clearUidAppList = 98;
      static final int TRANSACTION_delAppInstallWhiteList = 71;
      static final int TRANSACTION_delAppUninstallBlackList = 77;
      static final int TRANSACTION_delDefaultEnabledPermissions = 111;
      static final int TRANSACTION_delNotificationWhiteList = 72;
      static final int TRANSACTION_forceStopApp = 84;
      static final int TRANSACTION_getAppInstallWhiteList = 74;
      static final int TRANSACTION_getAppRulePackageList = 97;
      static final int TRANSACTION_getAppUnInstallBlackList = 79;
      static final int TRANSACTION_getColorBlindnessState = 105;
      static final int TRANSACTION_getCountryCode = 115;
      static final int TRANSACTION_getCurrentTime = 117;
      static final int TRANSACTION_getCurrentTimezone = 116;
      static final int TRANSACTION_getDefaultEnabledPermissions = 110;
      static final int TRANSACTION_getDenyAppPackageNameList = 119;
      static final int TRANSACTION_getForbidenAppList = 82;
      static final int TRANSACTION_getMAC = 3;
      static final int TRANSACTION_getMACaddress = 99;
      static final int TRANSACTION_getNightModeState = 114;
      static final int TRANSACTION_getNotificationWhiteList = 75;
      static final int TRANSACTION_getThirdAppPkgList = 83;
      static final int TRANSACTION_getWebWhiteList = 94;
      static final int TRANSACTION_killApplicationProcess = 4;
      static final int TRANSACTION_openContactsDialPage = 122;
      static final int TRANSACTION_reboot = 1;
      static final int TRANSACTION_resetFactory = 7;
      static final int TRANSACTION_setADBDisable = 17;
      static final int TRANSACTION_setADBEnable = 16;
      static final int TRANSACTION_setApnDisable = 50;
      static final int TRANSACTION_setApnEnable = 49;
      static final int TRANSACTION_setAppAccessNetwork = 118;
      static final int TRANSACTION_setAppDisable = 80;
      static final int TRANSACTION_setAppEnable = 81;
      static final int TRANSACTION_setBackDisable = 52;
      static final int TRANSACTION_setBackEnable = 51;
      static final int TRANSACTION_setBackGone = 65;
      static final int TRANSACTION_setBackVisible = 66;
      static final int TRANSACTION_setBlackUrlList = 14;
      static final int TRANSACTION_setBluetoothDisable = 23;
      static final int TRANSACTION_setBluetoothEnable = 22;
      static final int TRANSACTION_setCameraDisable = 42;
      static final int TRANSACTION_setCameraEnable = 41;
      static final int TRANSACTION_setColorBlindnessDisable = 25;
      static final int TRANSACTION_setColorBlindnessEnable = 24;
      static final int TRANSACTION_setDefaultBrowser = 90;
      static final int TRANSACTION_setDefaultEnabledPermissions = 109;
      static final int TRANSACTION_setDeviceAdministrators = 125;
      static final int TRANSACTION_setDeviceDate = 100;
      static final int TRANSACTION_setDeviceReboot = 103;
      static final int TRANSACTION_setDeviceShutDown = 102;
      static final int TRANSACTION_setDeviceSleeporWakeup = 104;
      static final int TRANSACTION_setDeviceTimezone = 106;
      static final int TRANSACTION_setDistanceInduction = 113;
      static final int TRANSACTION_setEnableGlobalNetwork = 92;
      static final int TRANSACTION_setGpsDisable = 48;
      static final int TRANSACTION_setGpsEnable = 47;
      static final int TRANSACTION_setHomeDisable = 27;
      static final int TRANSACTION_setHomeEnable = 26;
      static final int TRANSACTION_setHomeGone = 107;
      static final int TRANSACTION_setHomeLauncher = 36;
      static final int TRANSACTION_setHomeVisible = 108;
      static final int TRANSACTION_setInstallNonMarketApp = 37;
      static final int TRANSACTION_setMTPDisable = 19;
      static final int TRANSACTION_setMTPEnable = 18;
      static final int TRANSACTION_setNetFirwall = 8;
      static final int TRANSACTION_setNetworkWhiteList = 93;
      static final int TRANSACTION_setNightMode = 112;
      static final int TRANSACTION_setNotificationDisable = 30;
      static final int TRANSACTION_setNotificationEnable = 31;
      static final int TRANSACTION_setNotificationWhiteList = 70;
      static final int TRANSACTION_setPowerKeyDisable = 55;
      static final int TRANSACTION_setPowerKeyEnable = 56;
      static final int TRANSACTION_setRecentDisable = 54;
      static final int TRANSACTION_setRecentEnable = 53;
      static final int TRANSACTION_setRecentGone = 67;
      static final int TRANSACTION_setRecentVisible = 68;
      static final int TRANSACTION_setRecordDisable = 46;
      static final int TRANSACTION_setRecordEnable = 45;
      static final int TRANSACTION_setRotatingScreen = 88;
      static final int TRANSACTION_setSDOTGDisable = 44;
      static final int TRANSACTION_setSDOTGEnable = 43;
      static final int TRANSACTION_setScreenShotDisable = 40;
      static final int TRANSACTION_setScreenShotEnable = 39;
      static final int TRANSACTION_setSettingOptionGone = 85;
      static final int TRANSACTION_setSettingOptionVisible = 86;
      static final int TRANSACTION_setStatusBarDropDisable = 28;
      static final int TRANSACTION_setStatusBarDropEnable = 29;
      static final int TRANSACTION_setStatusBarGone = 32;
      static final int TRANSACTION_setStatusBarVisible = 33;
      static final int TRANSACTION_setStatusItem = 121;
      static final int TRANSACTION_setSysTime = 5;
      static final int TRANSACTION_setUidToAppList = 96;
      static final int TRANSACTION_setUsageAccessDetails = 124;
      static final int TRANSACTION_setUsbDisable = 21;
      static final int TRANSACTION_setUsbEnable = 20;
      static final int TRANSACTION_setUserCanMakeCalls = 10;
      static final int TRANSACTION_setUserCanReceiveCalls = 9;
      static final int TRANSACTION_setVolAddDisable = 57;
      static final int TRANSACTION_setVolAddEnable = 59;
      static final int TRANSACTION_setVolAddGone = 61;
      static final int TRANSACTION_setVolAddVisible = 62;
      static final int TRANSACTION_setVolSubDisable = 58;
      static final int TRANSACTION_setVolSubEnable = 60;
      static final int TRANSACTION_setVolSubGone = 63;
      static final int TRANSACTION_setVolSubVisible = 64;
      static final int TRANSACTION_setWhiteNetApp = 12;
      static final int TRANSACTION_setWhiteUrlList = 11;
      static final int TRANSACTION_setWifiAdvanceDisable = 89;
      static final int TRANSACTION_setWifiAdvanceEnable = 87;
      static final int TRANSACTION_shutdown = 2;
      static final int TRANSACTION_silentInstall = 34;
      static final int TRANSACTION_silentInstallForResult = 120;
      static final int TRANSACTION_silentScreenShot = 38;
      static final int TRANSACTION_silentUninstall = 35;
      static final int TRANSACTION_turnOnAdb = 6;

      public Stub() {
         this.attachInterface(this, "android.wintech.IAlldowintechService");
      }

      public static IAlldowintechService asInterface(IBinder var0) {
         if (var0 == null) {
            return null;
         } else {
            IInterface var1 = var0.queryLocalInterface("android.wintech.IAlldowintechService");
            return (IAlldowintechService)(var1 != null && var1 instanceof IAlldowintechService ? (IAlldowintechService)var1 : new Proxy(var0));
         }
      }

      public static IAlldowintechService getDefaultImpl() {
         return IAlldowintechService.Stub.Proxy.sDefaultImpl;
      }

      public static boolean setDefaultImpl(IAlldowintechService var0) {
         if (IAlldowintechService.Stub.Proxy.sDefaultImpl == null) {
            if (var0 != null) {
               IAlldowintechService.Stub.Proxy.sDefaultImpl = var0;
               return true;
            } else {
               return false;
            }
         } else {
            throw new IllegalStateException("setDefaultImpl() called twice");
         }
      }

      public IBinder asBinder() {
         return this;
      }

      public boolean onTransact(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
         if (var1 != 1598968902) {
            boolean var19 = false;
            boolean var10 = false;
            boolean var11 = false;
            boolean var13 = false;
            boolean var8 = false;
            boolean var5 = false;
            boolean var9 = false;
            boolean var14 = false;
            boolean var12 = false;
            boolean var16 = false;
            boolean var18 = false;
            boolean var17 = false;
            boolean var7 = false;
            boolean var6 = false;
            boolean var15 = false;
            String var20;
            byte var22;
            List var23;
            String var24;
            switch (var1) {
               case 1:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  this.reboot(var2.readString());
                  var3.writeNoException();
                  return true;
               case 2:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  if (var2.readInt() != 0) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  var20 = var2.readString();
                  if (var2.readInt() != 0) {
                     var6 = true;
                  }

                  this.shutdown(var5, var20, var6);
                  var3.writeNoException();
                  return true;
               case 3:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var24 = this.getMAC();
                  var3.writeNoException();
                  var3.writeString(var24);
                  return true;
               case 4:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  this.killApplicationProcess(var2.readString());
                  var3.writeNoException();
                  return true;
               case 5:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  this.setSysTime(var2.readLong());
                  var3.writeNoException();
                  return true;
               case 6:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var5 = var7;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.turnOnAdb(var5);
                  var3.writeNoException();
                  return true;
               case 7:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  this.resetFactory();
                  var3.writeNoException();
                  return true;
               case 8:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var5 = var17;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setNetFirwall(var5);
                  var3.writeNoException();
                  return true;
               case 9:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var5 = var18;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setUserCanReceiveCalls(var5);
                  var3.writeNoException();
                  return true;
               case 10:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var5 = var16;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  this.setUserCanMakeCalls(var5);
                  var3.writeNoException();
                  return true;
               case 11:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  this.setWhiteUrlList(var2.createStringArrayList());
                  var3.writeNoException();
                  return true;
               case 12:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  this.setWhiteNetApp(var2.createStringArrayList());
                  var3.writeNoException();
                  return true;
               case 13:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  this.addWhiteUrl(var2.readString());
                  var3.writeNoException();
                  return true;
               case 14:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  this.setBlackUrlList(var2.createStringArrayList());
                  var3.writeNoException();
                  return true;
               case 15:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  this.addBlackUrlList(var2.createStringArrayList());
                  var3.writeNoException();
                  return true;
               case 16:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setADBEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 17:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setADBDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 18:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setMTPEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 19:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setMTPDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 20:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setUsbEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 21:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setUsbDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 22:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setBluetoothEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 23:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setBluetoothDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 24:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setColorBlindnessEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 25:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setColorBlindnessDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 26:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setHomeEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 27:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setHomeDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 28:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setStatusBarDropDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 29:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setStatusBarDropEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 30:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setNotificationDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 31:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setNotificationEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 32:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setStatusBarGone();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 33:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setStatusBarVisible();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 34:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var20 = var2.readString();
                  var5 = var12;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  var22 = this.silentInstall(var20, var5);
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 35:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.silentUninstall(var2.readString());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 36:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setHomeLauncher(var2.readString());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 37:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var5 = var14;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  var22 = this.setInstallNonMarketApp(var5);
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 38:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.silentScreenShot(var2.readString());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 39:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setScreenShotEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 40:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setScreenShotDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 41:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setCameraEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 42:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setCameraDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 43:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setSDOTGEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 44:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setSDOTGDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 45:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setRecordEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 46:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setRecordDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 47:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setGpsEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 48:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setGpsDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 49:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setApnEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 50:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setApnDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 51:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setBackEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 52:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setBackDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 53:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setRecentEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 54:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setRecentDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 55:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setPowerKeyDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 56:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setPowerKeyEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 57:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setVolAddDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 58:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setVolSubDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 59:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setVolAddEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 60:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setVolSubEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 61:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setVolAddGone();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 62:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setVolAddVisible();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 63:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setVolSubGone();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 64:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setVolSubVisible();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 65:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setBackGone();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 66:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setBackVisible();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 67:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setRecentGone();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 68:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setRecentVisible();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 69:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.addAppInstallWhiteList(var2.createStringArrayList());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 70:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setNotificationWhiteList(var2.createStringArrayList());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 71:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.delAppInstallWhiteList(var2.createStringArrayList());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 72:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.delNotificationWhiteList(var2.createStringArrayList());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 73:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.clearAppInstallWhiteList();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 74:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var23 = this.getAppInstallWhiteList();
                  var3.writeNoException();
                  var3.writeStringList(var23);
                  return true;
               case 75:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var23 = this.getNotificationWhiteList();
                  var3.writeNoException();
                  var3.writeStringList(var23);
                  return true;
               case 76:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.addAppUninstallBlackList(var2.createStringArrayList());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 77:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.delAppUninstallBlackList(var2.createStringArrayList());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 78:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.clearAppUninstallBlackList();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 79:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var23 = this.getAppUnInstallBlackList();
                  var3.writeNoException();
                  var3.writeStringList(var23);
                  return true;
               case 80:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setAppDisable(var2.createStringArrayList());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 81:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setAppEnable(var2.createStringArrayList());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 82:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var23 = this.getForbidenAppList();
                  var3.writeNoException();
                  var3.writeStringList(var23);
                  return true;
               case 83:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var23 = this.getThirdAppPkgList();
                  var3.writeNoException();
                  var3.writeStringList(var23);
                  return true;
               case 84:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.forceStopApp(var2.readString());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 85:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setSettingOptionGone(var2.readInt());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 86:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setSettingOptionVisible(var2.readInt());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 87:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setWifiAdvanceEnable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 88:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var5 = var9;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  var22 = this.setRotatingScreen(var5);
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 89:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setWifiAdvanceDisable();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 90:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setDefaultBrowser(var2.readString());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 91:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.clearHomeLauncher();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 92:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  var22 = this.setEnableGlobalNetwork(var5);
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 93:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setNetworkWhiteList(var2.createStringArrayList(), var2.readInt());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 94:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var23 = this.getWebWhiteList();
                  var3.writeNoException();
                  var3.writeStringList(var23);
                  return true;
               case 95:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.clearNetworkWhiteList();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 96:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setUidToAppList(var2.createStringArrayList());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 97:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var23 = this.getAppRulePackageList();
                  var3.writeNoException();
                  var3.writeStringList(var23);
                  return true;
               case 98:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.clearUidAppList();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 99:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var24 = this.getMACaddress();
                  var3.writeNoException();
                  var3.writeString(var24);
                  return true;
               case 100:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setDeviceDate(var2.readLong());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 101:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.clearLockScreen();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 102:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setDeviceShutDown();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 103:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setDeviceReboot();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 104:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var5 = var8;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  var22 = this.setDeviceSleeporWakeup(var5);
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 105:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.getColorBlindnessState();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 106:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setDeviceTimezone(var2.readString());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 107:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setHomeGone();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 108:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setHomeVisible();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 109:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setDefaultEnabledPermissions(var2.createStringArrayList());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 110:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var23 = this.getDefaultEnabledPermissions();
                  var3.writeNoException();
                  var3.writeStringList(var23);
                  return true;
               case 111:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.delDefaultEnabledPermissions(var2.createStringArrayList());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 112:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var5 = var13;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  var22 = this.setNightMode(var5);
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 113:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var5 = var11;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  var22 = this.setDistanceInduction(var5);
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 114:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.getNightModeState();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 115:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var24 = this.getCountryCode();
                  var3.writeNoException();
                  var3.writeString(var24);
                  return true;
               case 116:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var24 = this.getCurrentTimezone();
                  var3.writeNoException();
                  var3.writeString(var24);
                  return true;
               case 117:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var24 = this.getCurrentTime();
                  var3.writeNoException();
                  var3.writeString(var24);
                  return true;
               case 118:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var20 = var2.readString();
                  var5 = var10;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  var22 = this.setAppAccessNetwork(var20, var5);
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 119:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var23 = this.getDenyAppPackageNameList();
                  var3.writeNoException();
                  var3.writeStringList(var23);
                  return true;
               case 120:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var20 = var2.readString();
                  String var21 = var2.readString();
                  var5 = var19;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  var22 = this.silentInstallForResult(var20, var21, var5);
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 121:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setStatusItem(var2.readString());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 122:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.openContactsDialPage();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 123:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.clearSandbox();
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 124:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var20 = var2.readString();
                  var5 = var15;
                  if (var2.readInt() != 0) {
                     var5 = true;
                  }

                  var22 = this.setUsageAccessDetails(var20, var5);
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               case 125:
                  var2.enforceInterface("android.wintech.IAlldowintechService");
                  var22 = this.setDeviceAdministrators(var2.readString(), var2.readString());
                  var3.writeNoException();
                  var3.writeInt(var22);
                  return true;
               default:
                  return super.onTransact(var1, var2, var3, var4);
            }
         } else {
            var3.writeString("android.wintech.IAlldowintechService");
            return true;
         }
      }

      private static class Proxy implements IAlldowintechService {
         public static IAlldowintechService sDefaultImpl;
         private IBinder mRemote;

         Proxy(IBinder var1) {
            this.mRemote = var1;
         }

         public boolean addAppInstallWhiteList(List<String> var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5.writeStringList(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(69, var5, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().addAppInstallWhiteList(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var4.readException();
                     var2 = var4.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var4.recycle();
                  var5.recycle();
                  return var3;
               }

               var4.recycle();
               var5.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var4.recycle();
            var5.recycle();
            throw var19;
         }

         public boolean addAppUninstallBlackList(List<String> var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var4.writeStringList(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(76, var4, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().addAppUninstallBlackList(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var5.readException();
                     var2 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var5.recycle();
                  var4.recycle();
                  return var3;
               }

               var5.recycle();
               var4.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var5.recycle();
            var4.recycle();
            throw var19;
         }

         public void addBlackUrlList(List<String> var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("android.wintech.IAlldowintechService");
               var2.writeStringList(var1);
               if (!this.mRemote.transact(15, var2, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  IAlldowintechService.Stub.getDefaultImpl().addBlackUrlList(var1);
                  return;
               }

               var3.readException();
            } finally {
               var3.recycle();
               var2.recycle();
            }

         }

         public void addWhiteUrl(String var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("android.wintech.IAlldowintechService");
               var2.writeString(var1);
               if (this.mRemote.transact(13, var2, var3, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                  var3.readException();
                  return;
               }

               IAlldowintechService.Stub.getDefaultImpl().addWhiteUrl(var1);
            } finally {
               var3.recycle();
               var2.recycle();
            }

         }

         public IBinder asBinder() {
            return this.mRemote;
         }

         public boolean clearAppInstallWhiteList() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(73, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().clearAppInstallWhiteList();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean clearAppUninstallBlackList() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(78, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().clearAppUninstallBlackList();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean clearHomeLauncher() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(91, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().clearHomeLauncher();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean clearLockScreen() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(101, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().clearLockScreen();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean clearNetworkWhiteList() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(95, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().clearNetworkWhiteList();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean clearSandbox() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(123, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().clearSandbox();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean clearUidAppList() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(98, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().clearUidAppList();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean delAppInstallWhiteList(List<String> var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var4.writeStringList(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(71, var4, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().delAppInstallWhiteList(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var5.readException();
                     var2 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var5.recycle();
                  var4.recycle();
                  return var3;
               }

               var5.recycle();
               var4.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var5.recycle();
            var4.recycle();
            throw var19;
         }

         public boolean delAppUninstallBlackList(List<String> var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5.writeStringList(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(77, var5, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().delAppUninstallBlackList(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var4.readException();
                     var2 = var4.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var4.recycle();
                  var5.recycle();
                  return var3;
               }

               var4.recycle();
               var5.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var4.recycle();
            var5.recycle();
            throw var19;
         }

         public boolean delDefaultEnabledPermissions(List<String> var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5.writeStringList(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(111, var5, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().delDefaultEnabledPermissions(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var4.readException();
                     var2 = var4.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var4.recycle();
                  var5.recycle();
                  return var3;
               }

               var4.recycle();
               var5.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var4.recycle();
            var5.recycle();
            throw var19;
         }

         public boolean delNotificationWhiteList(List<String> var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var4.writeStringList(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(72, var4, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().delNotificationWhiteList(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var5.readException();
                     var2 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var5.recycle();
                  var4.recycle();
                  return var3;
               }

               var5.recycle();
               var4.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var5.recycle();
            var4.recycle();
            throw var19;
         }

         public boolean forceStopApp(String var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var4.writeString(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(84, var4, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().forceStopApp(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var5.readException();
                     var2 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var5.recycle();
                  var4.recycle();
                  return var3;
               }

               var5.recycle();
               var4.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var5.recycle();
            var4.recycle();
            throw var19;
         }

         public List<String> getAppInstallWhiteList() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            List var3;
            try {
               var1.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (this.mRemote.transact(74, var1, var2, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  ArrayList var6 = var2.createStringArrayList();
                  return var6;
               }

               var3 = IAlldowintechService.Stub.getDefaultImpl().getAppInstallWhiteList();
            } finally {
               var2.recycle();
               var1.recycle();
            }

            return var3;
         }

         public List<String> getAppRulePackageList() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            ArrayList var3;
            try {
               var1.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (!this.mRemote.transact(97, var1, var2, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  List var6 = IAlldowintechService.Stub.getDefaultImpl().getAppRulePackageList();
                  return var6;
               }

               var2.readException();
               var3 = var2.createStringArrayList();
            } finally {
               var2.recycle();
               var1.recycle();
            }

            return var3;
         }

         public List<String> getAppUnInstallBlackList() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            ArrayList var3;
            try {
               var2.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (!this.mRemote.transact(79, var2, var1, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  List var6 = IAlldowintechService.Stub.getDefaultImpl().getAppUnInstallBlackList();
                  return var6;
               }

               var1.readException();
               var3 = var1.createStringArrayList();
            } finally {
               var1.recycle();
               var2.recycle();
            }

            return var3;
         }

         public boolean getColorBlindnessState() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(105, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().getColorBlindnessState();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public String getCountryCode() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            String var3;
            try {
               var1.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (this.mRemote.transact(115, var1, var2, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  var3 = var2.readString();
                  return var3;
               }

               var3 = IAlldowintechService.Stub.getDefaultImpl().getCountryCode();
            } finally {
               var2.recycle();
               var1.recycle();
            }

            return var3;
         }

         public String getCurrentTime() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            String var3;
            try {
               var2.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (this.mRemote.transact(117, var2, var1, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                  var1.readException();
                  var3 = var1.readString();
                  return var3;
               }

               var3 = IAlldowintechService.Stub.getDefaultImpl().getCurrentTime();
            } finally {
               var1.recycle();
               var2.recycle();
            }

            return var3;
         }

         public String getCurrentTimezone() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            String var3;
            try {
               var1.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (!this.mRemote.transact(116, var1, var2, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  var3 = IAlldowintechService.Stub.getDefaultImpl().getCurrentTimezone();
                  return var3;
               }

               var2.readException();
               var3 = var2.readString();
            } finally {
               var2.recycle();
               var1.recycle();
            }

            return var3;
         }

         public List<String> getDefaultEnabledPermissions() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            ArrayList var3;
            try {
               var1.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (!this.mRemote.transact(110, var1, var2, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  List var6 = IAlldowintechService.Stub.getDefaultImpl().getDefaultEnabledPermissions();
                  return var6;
               }

               var2.readException();
               var3 = var2.createStringArrayList();
            } finally {
               var2.recycle();
               var1.recycle();
            }

            return var3;
         }

         public List<String> getDenyAppPackageNameList() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            List var3;
            try {
               var1.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (this.mRemote.transact(119, var1, var2, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  ArrayList var6 = var2.createStringArrayList();
                  return var6;
               }

               var3 = IAlldowintechService.Stub.getDefaultImpl().getDenyAppPackageNameList();
            } finally {
               var2.recycle();
               var1.recycle();
            }

            return var3;
         }

         public List<String> getForbidenAppList() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            ArrayList var3;
            try {
               var1.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (!this.mRemote.transact(82, var1, var2, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  List var6 = IAlldowintechService.Stub.getDefaultImpl().getForbidenAppList();
                  return var6;
               }

               var2.readException();
               var3 = var2.createStringArrayList();
            } finally {
               var2.recycle();
               var1.recycle();
            }

            return var3;
         }

         public String getInterfaceDescriptor() {
            return "android.wintech.IAlldowintechService";
         }

         public String getMAC() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            String var3;
            try {
               var2.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (!this.mRemote.transact(3, var2, var1, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  var3 = IAlldowintechService.Stub.getDefaultImpl().getMAC();
                  return var3;
               }

               var1.readException();
               var3 = var1.readString();
            } finally {
               var1.recycle();
               var2.recycle();
            }

            return var3;
         }

         public String getMACaddress() throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var1 = Parcel.obtain();

            String var3;
            try {
               var2.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (this.mRemote.transact(99, var2, var1, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                  var1.readException();
                  var3 = var1.readString();
                  return var3;
               }

               var3 = IAlldowintechService.Stub.getDefaultImpl().getMACaddress();
            } finally {
               var1.recycle();
               var2.recycle();
            }

            return var3;
         }

         public boolean getNightModeState() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(114, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().getNightModeState();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public List<String> getNotificationWhiteList() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            ArrayList var3;
            try {
               var1.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (!this.mRemote.transact(75, var1, var2, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  List var6 = IAlldowintechService.Stub.getDefaultImpl().getNotificationWhiteList();
                  return var6;
               }

               var2.readException();
               var3 = var2.createStringArrayList();
            } finally {
               var2.recycle();
               var1.recycle();
            }

            return var3;
         }

         public List<String> getThirdAppPkgList() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            ArrayList var3;
            try {
               var1.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (!this.mRemote.transact(83, var1, var2, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  List var6 = IAlldowintechService.Stub.getDefaultImpl().getThirdAppPkgList();
                  return var6;
               }

               var2.readException();
               var3 = var2.createStringArrayList();
            } finally {
               var2.recycle();
               var1.recycle();
            }

            return var3;
         }

         public List<String> getWebWhiteList() throws RemoteException {
            Parcel var1 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            ArrayList var3;
            try {
               var1.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (!this.mRemote.transact(94, var1, var2, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  List var6 = IAlldowintechService.Stub.getDefaultImpl().getWebWhiteList();
                  return var6;
               }

               var2.readException();
               var3 = var2.createStringArrayList();
            } finally {
               var2.recycle();
               var1.recycle();
            }

            return var3;
         }

         public void killApplicationProcess(String var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("android.wintech.IAlldowintechService");
               var3.writeString(var1);
               if (this.mRemote.transact(4, var3, var2, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                  var2.readException();
                  return;
               }

               IAlldowintechService.Stub.getDefaultImpl().killApplicationProcess(var1);
            } finally {
               var2.recycle();
               var3.recycle();
            }

         }

         public boolean openContactsDialPage() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(122, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().openContactsDialPage();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public void reboot(String var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("android.wintech.IAlldowintechService");
               var2.writeString(var1);
               if (!this.mRemote.transact(1, var2, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  IAlldowintechService.Stub.getDefaultImpl().reboot(var1);
                  return;
               }

               var3.readException();
            } finally {
               var3.recycle();
               var2.recycle();
            }

         }

         public void resetFactory() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var2 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("android.wintech.IAlldowintechService");
               if (!this.mRemote.transact(7, var3, var2, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  IAlldowintechService.Stub.getDefaultImpl().resetFactory();
                  return;
               }

               var2.readException();
            } finally {
               var2.recycle();
               var3.recycle();
            }

         }

         public boolean setADBDisable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(17, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setADBDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setADBEnable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(16, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setADBEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setApnDisable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(50, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setApnDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setApnEnable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(49, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setApnEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setAppAccessNetwork(String var1, boolean var2) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var6 = Parcel.obtain();

            Throwable var10000;
            label187: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5.writeString(var1);
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label187;
               }

               boolean var4 = true;
               int var3;
               if (var2) {
                  var3 = 1;
               } else {
                  var3 = 0;
               }

               label188: {
                  try {
                     var5.writeInt(var3);
                     if (!this.mRemote.transact(118, var5, var6, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setAppAccessNetwork(var1, var2);
                        break label188;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label187;
                  }

                  try {
                     var6.readException();
                     var3 = var6.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label187;
                  }

                  if (var3 != 0) {
                     var2 = var4;
                  } else {
                     var2 = false;
                  }

                  var6.recycle();
                  var5.recycle();
                  return var2;
               }

               var6.recycle();
               var5.recycle();
               return var2;
            }

            Throwable var19 = var10000;
            var6.recycle();
            var5.recycle();
            throw var19;
         }

         public boolean setAppDisable(List<String> var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5.writeStringList(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(80, var5, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().setAppDisable(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var4.readException();
                     var2 = var4.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var4.recycle();
                  var5.recycle();
                  return var3;
               }

               var4.recycle();
               var5.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var4.recycle();
            var5.recycle();
            throw var19;
         }

         public boolean setAppEnable(List<String> var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5.writeStringList(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(81, var5, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().setAppEnable(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var4.readException();
                     var2 = var4.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var4.recycle();
                  var5.recycle();
                  return var3;
               }

               var4.recycle();
               var5.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var4.recycle();
            var5.recycle();
            throw var19;
         }

         public boolean setBackDisable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(52, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setBackDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setBackEnable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(51, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setBackEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setBackGone() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(65, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setBackGone();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setBackVisible() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(66, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setBackVisible();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public void setBlackUrlList(List<String> var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("android.wintech.IAlldowintechService");
               var2.writeStringList(var1);
               if (!this.mRemote.transact(14, var2, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  IAlldowintechService.Stub.getDefaultImpl().setBlackUrlList(var1);
                  return;
               }

               var3.readException();
            } finally {
               var3.recycle();
               var2.recycle();
            }

         }

         public boolean setBluetoothDisable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(23, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setBluetoothDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setBluetoothEnable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(22, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setBluetoothEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setCameraDisable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(42, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setCameraDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setCameraEnable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(41, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setCameraEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setColorBlindnessDisable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(25, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setColorBlindnessDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setColorBlindnessEnable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(24, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setColorBlindnessEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setDefaultBrowser(String var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var4.writeString(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(90, var4, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().setDefaultBrowser(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var5.readException();
                     var2 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var5.recycle();
                  var4.recycle();
                  return var3;
               }

               var5.recycle();
               var4.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var5.recycle();
            var4.recycle();
            throw var19;
         }

         public boolean setDefaultEnabledPermissions(List<String> var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var4.writeStringList(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(109, var4, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().setDefaultEnabledPermissions(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var5.readException();
                     var2 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var5.recycle();
                  var4.recycle();
                  return var3;
               }

               var5.recycle();
               var4.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var5.recycle();
            var4.recycle();
            throw var19;
         }

         public boolean setDeviceAdministrators(String var1, String var2) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var6 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var7;
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5.writeString(var1);
                  var5.writeString(var2);
                  var7 = this.mRemote;
               } catch (Throwable var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label171;
               }

               boolean var4 = false;

               label172: {
                  try {
                     if (!var7.transact(125, var5, var6, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var4 = IAlldowintechService.Stub.getDefaultImpl().setDeviceAdministrators(var1, var2);
                        break label172;
                     }
                  } catch (Throwable var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label171;
                  }

                  int var3;
                  try {
                     var6.readException();
                     var3 = var6.readInt();
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  if (var3 != 0) {
                     var4 = true;
                  }

                  var6.recycle();
                  var5.recycle();
                  return var4;
               }

               var6.recycle();
               var5.recycle();
               return var4;
            }

            Throwable var20 = var10000;
            var6.recycle();
            var5.recycle();
            throw var20;
         }

         public boolean setDeviceDate(long var1) throws RemoteException {
            Parcel var6 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var7;
               boolean var10001;
               try {
                  var6.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var6.writeLong(var1);
                  var7 = this.mRemote;
               } catch (Throwable var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label171;
               }

               boolean var4 = false;

               label172: {
                  try {
                     if (!var7.transact(100, var6, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var4 = IAlldowintechService.Stub.getDefaultImpl().setDeviceDate(var1);
                        break label172;
                     }
                  } catch (Throwable var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label171;
                  }

                  int var3;
                  try {
                     var5.readException();
                     var3 = var5.readInt();
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  if (var3 != 0) {
                     var4 = true;
                  }

                  var5.recycle();
                  var6.recycle();
                  return var4;
               }

               var5.recycle();
               var6.recycle();
               return var4;
            }

            Throwable var20 = var10000;
            var5.recycle();
            var6.recycle();
            throw var20;
         }

         public boolean setDeviceReboot() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(103, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setDeviceReboot();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setDeviceShutDown() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(102, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setDeviceShutDown();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setDeviceSleeporWakeup(boolean var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label187: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label187;
               }

               boolean var3 = true;
               int var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label188: {
                  try {
                     var5.writeInt(var2);
                     if (!this.mRemote.transact(104, var5, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var1 = IAlldowintechService.Stub.getDefaultImpl().setDeviceSleeporWakeup(var1);
                        break label188;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label187;
                  }

                  try {
                     var4.readException();
                     var2 = var4.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label187;
                  }

                  if (var2 != 0) {
                     var1 = var3;
                  } else {
                     var1 = false;
                  }

                  var4.recycle();
                  var5.recycle();
                  return var1;
               }

               var4.recycle();
               var5.recycle();
               return var1;
            }

            Throwable var6 = var10000;
            var4.recycle();
            var5.recycle();
            throw var6;
         }

         public boolean setDeviceTimezone(String var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5.writeString(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(106, var5, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().setDeviceTimezone(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var4.readException();
                     var2 = var4.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var4.recycle();
                  var5.recycle();
                  return var3;
               }

               var4.recycle();
               var5.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var4.recycle();
            var5.recycle();
            throw var19;
         }

         public boolean setDistanceInduction(boolean var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var6 = Parcel.obtain();

            Throwable var10000;
            label187: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label187;
               }

               boolean var3 = true;
               int var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label188: {
                  try {
                     var4.writeInt(var2);
                     if (!this.mRemote.transact(113, var4, var6, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var1 = IAlldowintechService.Stub.getDefaultImpl().setDistanceInduction(var1);
                        break label188;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label187;
                  }

                  try {
                     var6.readException();
                     var2 = var6.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label187;
                  }

                  if (var2 != 0) {
                     var1 = var3;
                  } else {
                     var1 = false;
                  }

                  var6.recycle();
                  var4.recycle();
                  return var1;
               }

               var6.recycle();
               var4.recycle();
               return var1;
            }

            Throwable var5 = var10000;
            var6.recycle();
            var4.recycle();
            throw var5;
         }

         public boolean setEnableGlobalNetwork(boolean var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label187: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label187;
               }

               boolean var3 = true;
               int var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label188: {
                  try {
                     var4.writeInt(var2);
                     if (!this.mRemote.transact(92, var4, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var1 = IAlldowintechService.Stub.getDefaultImpl().setEnableGlobalNetwork(var1);
                        break label188;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label187;
                  }

                  try {
                     var5.readException();
                     var2 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label187;
                  }

                  if (var2 != 0) {
                     var1 = var3;
                  } else {
                     var1 = false;
                  }

                  var5.recycle();
                  var4.recycle();
                  return var1;
               }

               var5.recycle();
               var4.recycle();
               return var1;
            }

            Throwable var6 = var10000;
            var5.recycle();
            var4.recycle();
            throw var6;
         }

         public boolean setGpsDisable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(48, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setGpsDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setGpsEnable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(47, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setGpsEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setHomeDisable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(27, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setHomeDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setHomeEnable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(26, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setHomeEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setHomeGone() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(107, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setHomeGone();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setHomeLauncher(String var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5.writeString(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(36, var5, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().setHomeLauncher(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var4.readException();
                     var2 = var4.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var4.recycle();
                  var5.recycle();
                  return var3;
               }

               var4.recycle();
               var5.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var4.recycle();
            var5.recycle();
            throw var19;
         }

         public boolean setHomeVisible() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(108, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setHomeVisible();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setInstallNonMarketApp(boolean var1) throws RemoteException {
            Parcel var6 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label187: {
               boolean var10001;
               try {
                  var6.writeInterfaceToken("android.wintech.IAlldowintechService");
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label187;
               }

               boolean var3 = true;
               int var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label188: {
                  try {
                     var6.writeInt(var2);
                     if (!this.mRemote.transact(37, var6, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var1 = IAlldowintechService.Stub.getDefaultImpl().setInstallNonMarketApp(var1);
                        break label188;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label187;
                  }

                  try {
                     var5.readException();
                     var2 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label187;
                  }

                  if (var2 != 0) {
                     var1 = var3;
                  } else {
                     var1 = false;
                  }

                  var5.recycle();
                  var6.recycle();
                  return var1;
               }

               var5.recycle();
               var6.recycle();
               return var1;
            }

            Throwable var4 = var10000;
            var5.recycle();
            var6.recycle();
            throw var4;
         }

         public boolean setMTPDisable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(19, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setMTPDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setMTPEnable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(18, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setMTPEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public void setNetFirwall(boolean var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label167;
               }

               byte var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label161: {
                  try {
                     var5.writeInt(var2);
                     if (this.mRemote.transact(8, var5, var3, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     IAlldowintechService.Stub.getDefaultImpl().setNetFirwall(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var3.recycle();
                  var5.recycle();
                  return;
               }

               try {
                  var3.readException();
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label167;
               }

               var3.recycle();
               var5.recycle();
               return;
            }

            Throwable var4 = var10000;
            var3.recycle();
            var5.recycle();
            throw var4;
         }

         public boolean setNetworkWhiteList(List<String> var1, int var2) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var4.writeStringList(var1);
                  var4.writeInt(var2);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(93, var4, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().setNetworkWhiteList(var1, var2);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  try {
                     var5.readException();
                     var2 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var5.recycle();
                  var4.recycle();
                  return var3;
               }

               var5.recycle();
               var4.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var5.recycle();
            var4.recycle();
            throw var19;
         }

         public boolean setNightMode(boolean var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var6 = Parcel.obtain();

            Throwable var10000;
            label187: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label187;
               }

               boolean var3 = true;
               int var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label188: {
                  try {
                     var4.writeInt(var2);
                     if (!this.mRemote.transact(112, var4, var6, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var1 = IAlldowintechService.Stub.getDefaultImpl().setNightMode(var1);
                        break label188;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label187;
                  }

                  try {
                     var6.readException();
                     var2 = var6.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label187;
                  }

                  if (var2 != 0) {
                     var1 = var3;
                  } else {
                     var1 = false;
                  }

                  var6.recycle();
                  var4.recycle();
                  return var1;
               }

               var6.recycle();
               var4.recycle();
               return var1;
            }

            Throwable var5 = var10000;
            var6.recycle();
            var4.recycle();
            throw var5;
         }

         public boolean setNotificationDisable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(30, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setNotificationDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setNotificationEnable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(31, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setNotificationEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setNotificationWhiteList(List<String> var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5.writeStringList(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(70, var5, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().setNotificationWhiteList(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var4.readException();
                     var2 = var4.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var4.recycle();
                  var5.recycle();
                  return var3;
               }

               var4.recycle();
               var5.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var4.recycle();
            var5.recycle();
            throw var19;
         }

         public boolean setPowerKeyDisable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(55, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setPowerKeyDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setPowerKeyEnable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(56, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setPowerKeyEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setRecentDisable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(54, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setRecentDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setRecentEnable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(53, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setRecentEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setRecentGone() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(67, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setRecentGone();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setRecentVisible() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(68, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setRecentVisible();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setRecordDisable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(46, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setRecordDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setRecordEnable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(45, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setRecordEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setRotatingScreen(boolean var1) throws RemoteException {
            Parcel var6 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label187: {
               boolean var10001;
               try {
                  var6.writeInterfaceToken("android.wintech.IAlldowintechService");
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label187;
               }

               boolean var3 = true;
               int var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label188: {
                  try {
                     var6.writeInt(var2);
                     if (!this.mRemote.transact(88, var6, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var1 = IAlldowintechService.Stub.getDefaultImpl().setRotatingScreen(var1);
                        break label188;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label187;
                  }

                  try {
                     var4.readException();
                     var2 = var4.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label187;
                  }

                  if (var2 != 0) {
                     var1 = var3;
                  } else {
                     var1 = false;
                  }

                  var4.recycle();
                  var6.recycle();
                  return var1;
               }

               var4.recycle();
               var6.recycle();
               return var1;
            }

            Throwable var5 = var10000;
            var4.recycle();
            var6.recycle();
            throw var5;
         }

         public boolean setSDOTGDisable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(44, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setSDOTGDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setSDOTGEnable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(43, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setSDOTGEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setScreenShotDisable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(40, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setScreenShotDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setScreenShotEnable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(39, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setScreenShotEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setSettingOptionGone(int var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var3.writeInt(var1);
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(85, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setSettingOptionGone(var1);
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setSettingOptionVisible(int var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var4.writeInt(var1);
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(86, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setSettingOptionVisible(var1);
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setStatusBarDropDisable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(28, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setStatusBarDropDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setStatusBarDropEnable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(29, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setStatusBarDropEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setStatusBarGone() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(32, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setStatusBarGone();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setStatusBarVisible() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(33, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setStatusBarVisible();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setStatusItem(String var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var4.writeString(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(121, var4, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().setStatusItem(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var5.readException();
                     var2 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var5.recycle();
                  var4.recycle();
                  return var3;
               }

               var5.recycle();
               var4.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var5.recycle();
            var4.recycle();
            throw var19;
         }

         public void setSysTime(long var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            try {
               var3.writeInterfaceToken("android.wintech.IAlldowintechService");
               var3.writeLong(var1);
               if (this.mRemote.transact(5, var3, var4, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                  var4.readException();
                  return;
               }

               IAlldowintechService.Stub.getDefaultImpl().setSysTime(var1);
            } finally {
               var4.recycle();
               var3.recycle();
            }

         }

         public boolean setUidToAppList(List<String> var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var4.writeStringList(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(96, var4, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().setUidToAppList(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var5.readException();
                     var2 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var5.recycle();
                  var4.recycle();
                  return var3;
               }

               var5.recycle();
               var4.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var5.recycle();
            var4.recycle();
            throw var19;
         }

         public boolean setUsageAccessDetails(String var1, boolean var2) throws RemoteException {
            Parcel var6 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label187: {
               boolean var10001;
               try {
                  var6.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var6.writeString(var1);
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label187;
               }

               boolean var4 = true;
               int var3;
               if (var2) {
                  var3 = 1;
               } else {
                  var3 = 0;
               }

               label188: {
                  try {
                     var6.writeInt(var3);
                     if (!this.mRemote.transact(124, var6, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setUsageAccessDetails(var1, var2);
                        break label188;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label187;
                  }

                  try {
                     var5.readException();
                     var3 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label187;
                  }

                  if (var3 != 0) {
                     var2 = var4;
                  } else {
                     var2 = false;
                  }

                  var5.recycle();
                  var6.recycle();
                  return var2;
               }

               var5.recycle();
               var6.recycle();
               return var2;
            }

            Throwable var19 = var10000;
            var5.recycle();
            var6.recycle();
            throw var19;
         }

         public boolean setUsbDisable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(21, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setUsbDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setUsbEnable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(20, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setUsbEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public void setUserCanMakeCalls(boolean var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label167;
               }

               byte var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label161: {
                  try {
                     var5.writeInt(var2);
                     if (this.mRemote.transact(10, var5, var3, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     IAlldowintechService.Stub.getDefaultImpl().setUserCanMakeCalls(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var3.recycle();
                  var5.recycle();
                  return;
               }

               try {
                  var3.readException();
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label167;
               }

               var3.recycle();
               var5.recycle();
               return;
            }

            Throwable var4 = var10000;
            var3.recycle();
            var5.recycle();
            throw var4;
         }

         public void setUserCanReceiveCalls(boolean var1) throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label167;
               }

               byte var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label161: {
                  try {
                     var4.writeInt(var2);
                     if (this.mRemote.transact(9, var4, var5, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     IAlldowintechService.Stub.getDefaultImpl().setUserCanReceiveCalls(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var5.recycle();
                  var4.recycle();
                  return;
               }

               try {
                  var5.readException();
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label167;
               }

               var5.recycle();
               var4.recycle();
               return;
            }

            Throwable var3 = var10000;
            var5.recycle();
            var4.recycle();
            throw var3;
         }

         public boolean setVolAddDisable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(57, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setVolAddDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setVolAddEnable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(59, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setVolAddEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setVolAddGone() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(61, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setVolAddGone();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setVolAddVisible() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(62, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setVolAddVisible();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setVolSubDisable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(58, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setVolSubDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setVolSubEnable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(60, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setVolSubEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setVolSubGone() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(63, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setVolSubGone();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public boolean setVolSubVisible() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(64, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setVolSubVisible();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public void setWhiteNetApp(List<String> var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("android.wintech.IAlldowintechService");
               var2.writeStringList(var1);
               if (!this.mRemote.transact(12, var2, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  IAlldowintechService.Stub.getDefaultImpl().setWhiteNetApp(var1);
                  return;
               }

               var3.readException();
            } finally {
               var3.recycle();
               var2.recycle();
            }

         }

         public void setWhiteUrlList(List<String> var1) throws RemoteException {
            Parcel var2 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            try {
               var2.writeInterfaceToken("android.wintech.IAlldowintechService");
               var2.writeStringList(var1);
               if (!this.mRemote.transact(11, var2, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                  IAlldowintechService.Stub.getDefaultImpl().setWhiteUrlList(var1);
                  return;
               }

               var3.readException();
            } finally {
               var3.recycle();
               var2.recycle();
            }

         }

         public boolean setWifiAdvanceDisable() throws RemoteException {
            Parcel var4 = Parcel.obtain();
            Parcel var3 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var4.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(89, var4, var3, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setWifiAdvanceDisable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var3.readException();
                     var1 = var3.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var3.recycle();
                  var4.recycle();
                  return var2;
               }

               var3.recycle();
               var4.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var3.recycle();
            var4.recycle();
            throw var18;
         }

         public boolean setWifiAdvanceEnable() throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               boolean var10001;
               IBinder var5;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5 = this.mRemote;
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label171;
               }

               boolean var2 = false;

               label172: {
                  try {
                     if (!var5.transact(87, var3, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().setWifiAdvanceEnable();
                        break label172;
                     }
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label171;
                  }

                  int var1;
                  try {
                     var4.readException();
                     var1 = var4.readInt();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label171;
                  }

                  if (var1 != 0) {
                     var2 = true;
                  }

                  var4.recycle();
                  var3.recycle();
                  return var2;
               }

               var4.recycle();
               var3.recycle();
               return var2;
            }

            Throwable var18 = var10000;
            var4.recycle();
            var3.recycle();
            throw var18;
         }

         public void shutdown(boolean var1, String var2, boolean var3) throws RemoteException {
            Parcel var6 = Parcel.obtain();
            Parcel var7 = Parcel.obtain();

            Throwable var10000;
            label254: {
               boolean var10001;
               try {
                  var6.writeInterfaceToken("android.wintech.IAlldowintechService");
               } catch (Throwable var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label254;
               }

               byte var5 = 1;
               byte var4;
               if (var1) {
                  var4 = 1;
               } else {
                  var4 = 0;
               }

               try {
                  var6.writeInt(var4);
                  var6.writeString(var2);
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label254;
               }

               if (var3) {
                  var4 = var5;
               } else {
                  var4 = 0;
               }

               label248: {
                  try {
                     var6.writeInt(var4);
                     if (this.mRemote.transact(2, var6, var7, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                        break label248;
                     }

                     IAlldowintechService.Stub.getDefaultImpl().shutdown(var1, var2, var3);
                  } catch (Throwable var27) {
                     var10000 = var27;
                     var10001 = false;
                     break label254;
                  }

                  var7.recycle();
                  var6.recycle();
                  return;
               }

               try {
                  var7.readException();
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label254;
               }

               var7.recycle();
               var6.recycle();
               return;
            }

            Throwable var28 = var10000;
            var7.recycle();
            var6.recycle();
            throw var28;
         }

         public boolean silentInstall(String var1, boolean var2) throws RemoteException {
            Parcel var6 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label187: {
               boolean var10001;
               try {
                  var6.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var6.writeString(var1);
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label187;
               }

               boolean var4 = true;
               int var3;
               if (var2) {
                  var3 = 1;
               } else {
                  var3 = 0;
               }

               label188: {
                  try {
                     var6.writeInt(var3);
                     if (!this.mRemote.transact(34, var6, var5, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var2 = IAlldowintechService.Stub.getDefaultImpl().silentInstall(var1, var2);
                        break label188;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label187;
                  }

                  try {
                     var5.readException();
                     var3 = var5.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label187;
                  }

                  if (var3 != 0) {
                     var2 = var4;
                  } else {
                     var2 = false;
                  }

                  var5.recycle();
                  var6.recycle();
                  return var2;
               }

               var5.recycle();
               var6.recycle();
               return var2;
            }

            Throwable var19 = var10000;
            var5.recycle();
            var6.recycle();
            throw var19;
         }

         public boolean silentInstallForResult(String var1, String var2, boolean var3) throws RemoteException {
            Parcel var7 = Parcel.obtain();
            Parcel var6 = Parcel.obtain();

            Throwable var10000;
            label187: {
               boolean var10001;
               try {
                  var7.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var7.writeString(var1);
                  var7.writeString(var2);
               } catch (Throwable var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label187;
               }

               boolean var5 = true;
               int var4;
               if (var3) {
                  var4 = 1;
               } else {
                  var4 = 0;
               }

               label188: {
                  try {
                     var7.writeInt(var4);
                     if (!this.mRemote.transact(120, var7, var6, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().silentInstallForResult(var1, var2, var3);
                        break label188;
                     }
                  } catch (Throwable var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label187;
                  }

                  try {
                     var6.readException();
                     var4 = var6.readInt();
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label187;
                  }

                  if (var4 != 0) {
                     var3 = var5;
                  } else {
                     var3 = false;
                  }

                  var6.recycle();
                  var7.recycle();
                  return var3;
               }

               var6.recycle();
               var7.recycle();
               return var3;
            }

            Throwable var20 = var10000;
            var6.recycle();
            var7.recycle();
            throw var20;
         }

         public boolean silentScreenShot(String var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5.writeString(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(38, var5, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().silentScreenShot(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var4.readException();
                     var2 = var4.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var4.recycle();
                  var5.recycle();
                  return var3;
               }

               var4.recycle();
               var5.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var4.recycle();
            var5.recycle();
            throw var19;
         }

         public boolean silentUninstall(String var1) throws RemoteException {
            Parcel var5 = Parcel.obtain();
            Parcel var4 = Parcel.obtain();

            Throwable var10000;
            label171: {
               IBinder var6;
               boolean var10001;
               try {
                  var5.writeInterfaceToken("android.wintech.IAlldowintechService");
                  var5.writeString(var1);
                  var6 = this.mRemote;
               } catch (Throwable var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label171;
               }

               boolean var3 = false;

               label172: {
                  try {
                     if (!var6.transact(35, var5, var4, 0) && IAlldowintechService.Stub.getDefaultImpl() != null) {
                        var3 = IAlldowintechService.Stub.getDefaultImpl().silentUninstall(var1);
                        break label172;
                     }
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label171;
                  }

                  int var2;
                  try {
                     var4.readException();
                     var2 = var4.readInt();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label171;
                  }

                  if (var2 != 0) {
                     var3 = true;
                  }

                  var4.recycle();
                  var5.recycle();
                  return var3;
               }

               var4.recycle();
               var5.recycle();
               return var3;
            }

            Throwable var19 = var10000;
            var4.recycle();
            var5.recycle();
            throw var19;
         }

         public void turnOnAdb(boolean var1) throws RemoteException {
            Parcel var3 = Parcel.obtain();
            Parcel var5 = Parcel.obtain();

            Throwable var10000;
            label167: {
               boolean var10001;
               try {
                  var3.writeInterfaceToken("android.wintech.IAlldowintechService");
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label167;
               }

               byte var2;
               if (var1) {
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               label161: {
                  try {
                     var3.writeInt(var2);
                     if (this.mRemote.transact(6, var3, var5, 0) || IAlldowintechService.Stub.getDefaultImpl() == null) {
                        break label161;
                     }

                     IAlldowintechService.Stub.getDefaultImpl().turnOnAdb(var1);
                  } catch (Throwable var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label167;
                  }

                  var5.recycle();
                  var3.recycle();
                  return;
               }

               try {
                  var5.readException();
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label167;
               }

               var5.recycle();
               var3.recycle();
               return;
            }

            Throwable var4 = var10000;
            var5.recycle();
            var3.recycle();
            throw var4;
         }
      }
   }
}
