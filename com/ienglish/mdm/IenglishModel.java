package com.ienglish.mdm;

import android.content.Context;
import android.net.Uri;
import android.os.IBinder;
import android.os.ITctModule;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.ITctModule.Stub;
import java.util.List;

public class IenglishModel implements IMdmInterface {
   private ITctModule mTctmodule;

   public IenglishModel() {
      IBinder var1 = ServiceManager.getService("tctmodule");
      if (var1 != null) {
         this.mTctmodule = Stub.asInterface(var1);
      } else {
         throw new IllegalStateException("tctmodule binder can not be null");
      }
   }

   public boolean addAppInstallWhiteList(Context var1, List<String> var2) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            boolean var3 = var5.addAppInstallWhiteList(var2);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }

   public boolean addAppUninstallBlackList(Context var1, List<String> var2) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            boolean var3 = var5.addAppUninstallBlackList(var2);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }

   public boolean clearAppInstallWhiteList(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.clearAppInstallWhiteList();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean clearAppUninstallBlackList(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.clearAppUninstallBlackList();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean clearHomeLauncher(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            var3.clearHomeLauncher();
            return true;
         } catch (RemoteException var2) {
         }
      }

      return false;
   }

   public boolean clearLockScreen(Context var1) {
      try {
         boolean var2 = this.mTctmodule.clearLockScreen();
         return var2;
      } catch (RemoteException var3) {
         var3.printStackTrace();
         return false;
      }
   }

   public boolean clearNetworkWhiteList(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.clearNetworkWhiteList();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean clearSandbox(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            var3.clearSandbox();
            return true;
         } catch (RemoteException var2) {
         }
      }

      return false;
   }

   public boolean clearUidAppList(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.clearUidAppList();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean delAppInstallWhiteList(Context var1, List<String> var2) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            boolean var3 = var5.delAppInstallWhiteList(var2);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }

   public boolean delAppUninstallBlackList(Context var1, List<String> var2) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            boolean var3 = var5.delAppUninstallBlackList(var2);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }

   public boolean forceStopApp(Context var1, String var2) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            boolean var3 = var5.forceStopApp(var2);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }

   public List<String> getAppInstallWhiteList(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            List var4 = var3.getAppInstallWhiteList();
            return var4;
         } catch (RemoteException var2) {
         }
      }

      return null;
   }

   public List<String> getAppRulePackageList(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            List var4 = var3.getAppRulePackageList();
            return var4;
         } catch (RemoteException var2) {
         }
      }

      return null;
   }

   public List<String> getAppUnInstallBlackList(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            List var4 = var3.getAppUnInstallBlackList();
            return var4;
         } catch (RemoteException var2) {
         }
      }

      return null;
   }

   public boolean getColorBlindnessState(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.getColorBlindnessState();
            return var2;
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }

      return false;
   }

   public List<String> getDenyAppPackageNameList(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            List var4 = var3.getDenyAppPackageNameList();
            return var4;
         } catch (RemoteException var2) {
         }
      }

      return null;
   }

   public List<String> getForbidenAppList(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            List var4 = var3.getForbidenAppList();
            return var4;
         } catch (RemoteException var2) {
         }
      }

      return null;
   }

   public String getMACaddress(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            String var4 = var3.getMACaddress();
            return var4;
         } catch (RemoteException var2) {
         }
      }

      return null;
   }

   public boolean getNightModeState(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.getNightModeState();
            return var2;
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }

      return false;
   }

   public String getSilentInstallReturnCode(String var1) {
      ITctModule var2 = this.mTctmodule;
      if (var2 != null) {
         try {
            var1 = var2.getSilentInstallReturnCode(var1);
            return var1;
         } catch (RemoteException var3) {
         }
      }

      return null;
   }

   public Uri getSilentInstallUri(String var1) {
      ITctModule var2 = this.mTctmodule;
      if (var2 != null) {
         try {
            Uri var4 = var2.getSilentInstallUri(var1);
            return var4;
         } catch (RemoteException var3) {
         }
      }

      return null;
   }

   public List<String> getThirdAppPkgList() {
      ITctModule var1 = this.mTctmodule;
      if (var1 != null) {
         try {
            List var3 = var1.getThirdAppPkgList();
            return var3;
         } catch (RemoteException var2) {
         }
      }

      return null;
   }

   public List<String> getWebWhiteList(Context var1, int var2) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            List var5 = var4.getWebWhiteList(var2);
            return var5;
         } catch (RemoteException var3) {
         }
      }

      return null;
   }

   public boolean setADBDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setADBDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setADBEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setADBEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setApnDisable(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            var3.setApnDisable();
            return true;
         } catch (RemoteException var2) {
            var2.printStackTrace();
         }
      }

      return false;
   }

   public boolean setApnEnable(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            var3.setApnEnable();
            return true;
         } catch (RemoteException var2) {
            var2.printStackTrace();
         }
      }

      return false;
   }

   public boolean setAppAccessNetwork(Context var1, String var2, boolean var3) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            var3 = var5.setDenyAppNetwork(var2, var3);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }

   public boolean setAppCanDisplayAbove(Context var1, boolean var2, int var3, String var4) {
      ITctModule var6 = this.mTctmodule;
      if (var6 != null) {
         try {
            var2 = var6.setAppCanDisplayAbove(var2, var3, var4);
            return var2;
         } catch (RemoteException var5) {
            var5.printStackTrace();
         }
      }

      return false;
   }

   public boolean setAppDisable(Context var1, List<String> var2) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            boolean var3 = var5.setAppDisable(var2);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }

   public boolean setAppEnable(Context var1, List<String> var2) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            boolean var3 = var5.setAppEnable(var2);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }

   public boolean setBackDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setBackDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setBackEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setBackEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setBackGone(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setBackGone();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setBackVisible(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setBackVisible();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setBluetoothDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setBluetoothDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setBluetoothEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setBluetoothEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setCameraDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setCameraDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setCameraEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setCameraEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setColorBlindnessDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setColorBlindnessDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setColorBlindnessEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setColorBlindnessEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setDefaultBrowser(Context var1, String var2) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            var4.setDefaultBrowser(var2);
            return true;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setDeviceAdministrators(Context var1, String var2, String var3) {
      ITctModule var6 = this.mTctmodule;
      if (var6 != null) {
         try {
            boolean var4 = var6.setDeviceAdministrators(var2, var3);
            return var4;
         } catch (RemoteException var5) {
         }
      }

      return false;
   }

   public boolean setDeviceDate(Context var1, long var2) {
      ITctModule var6 = this.mTctmodule;
      boolean var4;
      if (var6 != null) {
         try {
            var4 = var6.setDeviceDate(var2);
            return var4;
         } catch (RemoteException var5) {
         }
      }

      var4 = false;
      return var4;
   }

   public boolean setDeviceReboot(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setDeviceReboot();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setDeviceShutDown(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setDeviceShutDown();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setDeviceSleeporWakeup(Context var1, boolean var2) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            var2 = var4.setDeviceSleeporWakeup(var2);
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setDeviceTimezone(Context var1, String var2) {
      ITctModule var5 = this.mTctmodule;
      boolean var3;
      if (var5 != null) {
         try {
            var3 = var5.setDeviceTimezone(var2);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      var3 = false;
      return var3;
   }

   public boolean setDistanceInduction(Context var1, boolean var2) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            var2 = var4.setDistanceInduction(var2);
            return var2;
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }

      return false;
   }

   public boolean setDistanceInductionDistance(Context var1, int var2) {
      return true;
   }

   public boolean setEnableGlobalNetwork(Context var1, boolean var2) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            var4.setEnableGlobalNetwork(var2);
            return true;
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }

      return false;
   }

   public boolean setGpsDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setGpsDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setGpsEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setGpsEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setHomeDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setHomeDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setHomeEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setHomeEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setHomeGone(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setHomeGone();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setHomeLauncher(Context var1, String var2, String var3) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            var5.setHomeLauncher(var2, var3);
            return true;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }

   public boolean setHomeVisible(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setHomeVisible();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setInstallNonMarketApp(Context var1, boolean var2) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            var2 = var4.setInstallNonMarketApp(var2);
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setMTPDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setMTPDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setMTPEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setMTPEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setNetworkWhiteList(Context var1, List<String> var2, int var3) {
      ITctModule var6 = this.mTctmodule;
      if (var6 != null) {
         try {
            boolean var4 = var6.setNetworkWhiteList(var2, var3);
            return var4;
         } catch (RemoteException var5) {
         }
      }

      return false;
   }

   public boolean setNfcDisable(Context var1) {
      return false;
   }

   public boolean setNfcEnable(Context var1) {
      return false;
   }

   public boolean setNightMode(Context var1, boolean var2) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            var2 = var4.setNightMode(var2);
            return var2;
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }

      return false;
   }

   public boolean setNotificationDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setNotificationDisable();
            return var2;
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setNotificationEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setNotificationEnable();
            return var2;
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setPowerKeyDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setPowerKeyDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setPowerKeyEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setPowerKeyEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setRecentDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setRecentDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setRecentEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setRecentEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setRecentGone(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setRecentGone();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setRecentVisible(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setRecentVisible();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setRecordDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setRecordDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setRecordEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setRecordEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setRotatingScreen(Context var1, boolean var2) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            var2 = var4.setRotatingScreen(var2);
            return var2;
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setSDOTGDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setSDOTGDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setSDOTGEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      if (var4 != null) {
         try {
            boolean var2 = var4.setSDOTGEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      return false;
   }

   public boolean setScreenShotGone(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setScreenShotGone();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setScreenShotVisible(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setScreenShotVisible();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setSettingOptionGone(Context var1, int var2) {
      ITctModule var5 = this.mTctmodule;
      boolean var3;
      if (var5 != null) {
         try {
            var3 = var5.setSettingOptionGone(var2);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      var3 = false;
      return var3;
   }

   public boolean setSettingOptionVisible(Context var1, int var2) {
      ITctModule var5 = this.mTctmodule;
      boolean var3;
      if (var5 != null) {
         try {
            var3 = var5.setSettingOptionVisible(var2);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      var3 = false;
      return var3;
   }

   public boolean setStatusBarDropDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setStatusBarDropDisable();
            return var2;
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setStatusBarDropEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setStatusBarDropEnable();
            return var2;
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setStatusBarGone(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setStatusBarGone();
            return var2;
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setStatusBarVisible(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setStatusBarVisible();
            return var2;
         } catch (RemoteException var3) {
            var3.printStackTrace();
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setStatusItem(Context var1, String var2) {
      ITctModule var5 = this.mTctmodule;
      boolean var3;
      if (var5 != null) {
         try {
            var3 = var5.setStatusItem(var2);
            return var3;
         } catch (RemoteException var4) {
            var4.printStackTrace();
         }
      }

      var3 = false;
      return var3;
   }

   public boolean setUidToAppList(Context var1, List<String> var2) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            boolean var3 = var5.setUidToAppList(var2);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }

   public boolean setUsageAccessDetails(Context var1, String var2, boolean var3) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            var3 = var5.setUsageAccessDetails(var2, var3);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }

   public boolean setUsbDisable(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            var3.setUsbDisable();
         } catch (RemoteException var2) {
         }
      }

      return true;
   }

   public boolean setUsbEnable(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            var3.setUsbEnable();
         } catch (RemoteException var2) {
         }
      }

      return true;
   }

   public boolean setVideo(Context var1, String var2) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            boolean var3 = var5.setVideo(var2);
            return var3;
         } catch (RemoteException var4) {
            var4.printStackTrace();
         }
      }

      return false;
   }

   public boolean setVolAddDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setVolAddDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setVolAddEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setVolAddEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setVolAddGone(Context var1) {
      return false;
   }

   public boolean setVolAddVisible(Context var1) {
      return false;
   }

   public boolean setVolSubDisable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setVolSubDisable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setVolSubEnable(Context var1) {
      ITctModule var4 = this.mTctmodule;
      boolean var2;
      if (var4 != null) {
         try {
            var2 = var4.setVolSubEnable();
            return var2;
         } catch (RemoteException var3) {
         }
      }

      var2 = false;
      return var2;
   }

   public boolean setVolSubGone(Context var1) {
      return false;
   }

   public boolean setVolSubVisible(Context var1) {
      return false;
   }

   public boolean setWifiAdvanceDisable(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            var3.setWifiAdvanceDisable();
            return true;
         } catch (RemoteException var2) {
         }
      }

      return false;
   }

   public boolean setWifiAdvanceEnable(Context var1) {
      ITctModule var3 = this.mTctmodule;
      if (var3 != null) {
         try {
            var3.setWifiAdvanceEnable();
            return true;
         } catch (RemoteException var2) {
         }
      }

      return false;
   }

   public boolean setWifiPingAddress(Context var1, String var2) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            boolean var3 = var5.setWifiPingAddress(var2);
            return var3;
         } catch (RemoteException var4) {
            var4.printStackTrace();
         }
      }

      return false;
   }

   public boolean silentInstall(Context var1, String var2, String var3, boolean var4) {
      ITctModule var6 = this.mTctmodule;
      if (var6 != null) {
         try {
            var4 = var6.silentInstall2(var2, var3, var4);
            return var4;
         } catch (RemoteException var5) {
         }
      }

      return false;
   }

   public boolean silentInstall(Context var1, String var2, boolean var3) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            var3 = var5.silentInstall(var2, var3);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }

   public boolean silentScreenShot(Context var1, String var2) {
      ITctModule var5 = this.mTctmodule;
      boolean var3;
      if (var5 != null) {
         try {
            var3 = var5.silentScreenShot(var2);
            return var3;
         } catch (RemoteException var4) {
            var4.printStackTrace();
         }
      }

      var3 = false;
      return var3;
   }

   public boolean silentUninstall(Context var1, String var2) {
      ITctModule var5 = this.mTctmodule;
      if (var5 != null) {
         try {
            boolean var3 = var5.silentUninstall(var2);
            return var3;
         } catch (RemoteException var4) {
         }
      }

      return false;
   }
}
