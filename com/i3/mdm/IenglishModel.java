package com.i3.mdm;

import android.content.Context;
import android.os.IBinder;
import android.os.IYuanDaoService;
import android.os.ServiceManager;
import android.os.IYuanDaoService.Stub;
import java.util.List;

public class IenglishModel implements IMdmInterface {
   private final String TAG = "RocoIMdm";
   private Context mContext;
   private IYuanDaoService mIYuanDaoService;

   public IenglishModel() {
      IBinder var1 = ServiceManager.getService("yuandaoservice");
      if (var1 != null) {
         this.mIYuanDaoService = Stub.asInterface(var1);
      } else {
         throw new IllegalStateException("IYuanDaoService binder can not be null");
      }
   }

   public boolean addAppInstallWhiteList(Context var1, List<String> var2) {
      try {
         boolean var3 = this.mIYuanDaoService.addAppInstallWhiteList(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean addAppUninstallBlackList(Context var1, List<String> var2) {
      try {
         boolean var3 = this.mIYuanDaoService.addAppUninstallBlackList(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean clearAppInstallWhiteList(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.clearAppInstallWhiteList();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean clearAppUninstallBlackList(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.clearAppUninstallBlackList();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean clearHomeLauncher(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.clearHomeLauncher();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean clearLockScreen(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.clearLockScreen();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean clearNetworkWhiteList(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.clearNetworkWhiteList();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean clearSandbox(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.clearSandbox();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean clearUidAppList(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.clearUidAppList();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean delAppInstallWhiteList(Context var1, List<String> var2) {
      try {
         boolean var3 = this.mIYuanDaoService.delAppInstallWhiteList(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean delAppUninstallBlackList(Context var1, List<String> var2) {
      try {
         boolean var3 = this.mIYuanDaoService.delAppUninstallBlackList(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean forceStopApp(Context var1, String var2) {
      try {
         boolean var3 = this.mIYuanDaoService.forceStopApp(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public List<String> getAppInstallWhiteList(Context var1) {
      try {
         List var3 = this.mIYuanDaoService.getAppInstallWhiteList();
         return var3;
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public List<String> getAppRulePackageList(Context var1) {
      try {
         List var3 = this.mIYuanDaoService.getAppRulePackageList();
         return var3;
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public List<String> getAppUnInstallBlackList(Context var1) {
      try {
         List var3 = this.mIYuanDaoService.getAppUnInstallBlackList();
         return var3;
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public List<String> getDenyAppPackageNameList(Context var1) {
      try {
         List var3 = this.mIYuanDaoService.getDenyAppPackageNameList();
         return var3;
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public List<String> getForbidenAppList(Context var1) {
      try {
         List var3 = this.mIYuanDaoService.getForbidenAppList();
         return var3;
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public String getMACaddress(Context var1) {
      try {
         String var3 = this.mIYuanDaoService.getMACaddress();
         return var3;
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public List<String> getThirdAppPkgList() {
      try {
         List var1 = this.mIYuanDaoService.getThirdAppPkgList();
         return var1;
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public List<String> getWebWhiteList(Context var1) {
      try {
         List var3 = this.mIYuanDaoService.getWebWhiteList();
         return var3;
      } catch (Exception var2) {
         var2.printStackTrace();
         return null;
      }
   }

   public boolean lockScreen(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.lockScreen();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean runRootCommand(Context var1, String var2) {
      try {
         boolean var3 = this.mIYuanDaoService.runRootCommand(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean setADBDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setADBDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setADBEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setADBEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setApnDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setApnDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setApnEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setApnEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setAppAccessNetwork(Context var1, String var2, boolean var3) {
      try {
         var3 = this.mIYuanDaoService.setAppAccessNetwork(var2, var3);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean setAppDisable(Context var1, List<String> var2) {
      try {
         boolean var3 = this.mIYuanDaoService.setAppDisable(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean setAppEnable(Context var1, List<String> var2) {
      try {
         boolean var3 = this.mIYuanDaoService.setAppEnable(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean setBackDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setBackDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setBackEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setBackEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setBackGone(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setBackGone();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setBackVisible(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setBackVisible();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setBluetoothDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setBluetoothDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setBluetoothEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setBluetoothEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setCameraDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setCameraDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setCameraEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setCameraEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setColorBlindnessDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setColorBlindnessDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setColorBlindnessEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setColorBlindnessEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setDefaultBrowser(Context var1, String var2) {
      try {
         boolean var3 = this.mIYuanDaoService.setDefaultBrowser(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean setDeviceAdministrators(Context var1, String var2, String var3) {
      try {
         boolean var4 = this.mIYuanDaoService.setDeviceAdministrators(var2, var3);
         return var4;
      } catch (Exception var5) {
         var5.printStackTrace();
         return false;
      }
   }

   public boolean setDeviceDate(Context var1, long var2) {
      try {
         boolean var4 = this.mIYuanDaoService.setDeviceDate(var2);
         return var4;
      } catch (Exception var5) {
         var5.printStackTrace();
         return false;
      }
   }

   public boolean setDeviceReboot(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setDeviceReboot();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setDeviceShutDown(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setDeviceShutDown();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setDeviceSleeporWakeup(Context var1, boolean var2) {
      try {
         var2 = this.mIYuanDaoService.setDeviceSleeporWakeup(var2);
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setDistanceInduction(Context var1, boolean var2) {
      try {
         var2 = this.mIYuanDaoService.setDistanceInduction(var2);
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setDistanceInductionDistance(Context var1, int var2) {
      try {
         boolean var3 = this.mIYuanDaoService.setDistanceInductionDistance(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean setEnableGlobalNetwork(Context var1, boolean var2) {
      try {
         var2 = this.mIYuanDaoService.setEnableGlobalNetwork(var2);
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setGpsDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setGpsDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setGpsEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setGpsEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setHomeDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setHomeDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setHomeEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setHomeEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setHomeGone(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setHomeGone();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setHomeLauncher(Context var1, String var2, String var3) {
      try {
         boolean var4 = this.mIYuanDaoService.setHomeLauncher(var2, var3);
         return var4;
      } catch (Exception var5) {
         var5.printStackTrace();
         return false;
      }
   }

   public boolean setHomeVisible(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setHomeVisible();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setInstallNonMarketApp(Context var1, boolean var2) {
      try {
         var2 = this.mIYuanDaoService.setInstallNonMarketApp(var2);
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setMTPDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setMTPDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setMTPEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setMTPEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setNetworkWhiteList(Context var1, List<String> var2, int var3) {
      try {
         boolean var4 = this.mIYuanDaoService.setNetworkWhiteList(var2, var3);
         return var4;
      } catch (Exception var5) {
         var5.printStackTrace();
         return false;
      }
   }

   public boolean setNfcDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setNfcDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setNfcEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setNfcEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setNotificationDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setNotificationDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setNotificationEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setNotificationEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setPowerKeyDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setPowerKeyDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setPowerKeyEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setPowerKeyEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setRecentDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setRecentDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setRecentEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setRecentEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setRecentGone(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setRecentGone();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setRecentVisible(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setRecentVisible();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setRecordDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setRecordDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setRecordEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setRecordEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setRotatingScreen(Context var1, boolean var2) {
      try {
         var2 = this.mIYuanDaoService.setRotatingScreen(var2);
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setSDOTGDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setSDOTGDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setSDOTGEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setSDOTGEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setScreenShotGone(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setScreenShotGone();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setScreenShotVisible(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setScreenShotVisible();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setSettingOptionGone(Context var1, int var2) {
      try {
         boolean var3 = this.mIYuanDaoService.setSettingOptionGone(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean setSettingOptionVisible(Context var1, int var2) {
      try {
         boolean var3 = this.mIYuanDaoService.setSettingOptionVisible(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean setStatusBarDropDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setStatusBarDropDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setStatusBarDropEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setStatusBarDropEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setStatusBarGone(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setStatusBarGone();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setStatusBarVisible(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setStatusBarVisible();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setStatusItem(Context var1, boolean var2, int var3) {
      try {
         var2 = this.mIYuanDaoService.setStatusItem(var2, var3);
         return var2;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean setUidToAppList(Context var1, List<String> var2) {
      try {
         boolean var3 = this.mIYuanDaoService.setUidToAppList(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean setUpDateTimeWay(Context var1, int var2) {
      try {
         boolean var3 = this.mIYuanDaoService.setUpDateTimeWay(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean setUsageAccessDetails(Context var1, String var2, boolean var3) {
      try {
         var3 = this.mIYuanDaoService.setUsageAccessDetails(var2, var3);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean setUsbDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setUsbDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setUsbEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setUsbEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setVolAddDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setVolAddDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setVolAddEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setVolAddEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setVolAddGone(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setVolAddGone();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setVolAddVisible(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setVolAddVisible();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setVolSubDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setVolSubDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setVolSubEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setVolSubEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setVolSubGone(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setVolSubGone();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setVolSubVisible(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setVolSubVisible();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setWifiAdvanceDisable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setWifiAdvanceDisable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean setWifiAdvanceEnable(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.setWifiAdvanceEnable();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean silentInstall(Context var1, String var2, boolean var3) {
      try {
         var3 = this.mIYuanDaoService.silentInstall(var2, var3);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean silentScreenShot(Context var1, String var2) {
      try {
         boolean var3 = this.mIYuanDaoService.silentScreenShot(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean silentUninstall(Context var1, String var2) {
      try {
         boolean var3 = this.mIYuanDaoService.silentUninstall(var2);
         return var3;
      } catch (Exception var4) {
         var4.printStackTrace();
         return false;
      }
   }

   public boolean unlockScreen(Context var1) {
      try {
         boolean var2 = this.mIYuanDaoService.unlockScreen();
         return var2;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }
}
