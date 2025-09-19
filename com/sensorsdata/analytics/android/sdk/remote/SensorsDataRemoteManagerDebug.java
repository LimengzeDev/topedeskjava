package com.sensorsdata.analytics.android.sdk.remote;

import android.app.Activity;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.ServerUrl;
import com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils;
import com.sensorsdata.analytics.android.sdk.dialog.SensorsDataLoadingDialog;
import com.sensorsdata.analytics.android.sdk.network.HttpCallback;
import com.sensorsdata.analytics.android.sdk.util.AppInfoUtils;
import com.sensorsdata.analytics.android.sdk.util.NetworkUtils;
import org.json.JSONObject;

public class SensorsDataRemoteManagerDebug extends BaseSensorsDataSDKRemoteManager {
   private static final String TAG = "SA.SensorsDataRemoteManagerDebug";
   private String errorMsg = "";

   public SensorsDataRemoteManagerDebug(SensorsDataAPI var1) {
      super(var1);
      SALog.i("SA.SensorsDataRemoteManagerDebug", "remote config: Construct a SensorsDataRemoteManagerDebug");
   }

   private boolean verifyRemoteRequestParameter(Uri var1, Activity var2) {
      String var8 = var1.getQueryParameter("app_id");
      String var7 = var1.getQueryParameter("os");
      String var9 = var1.getQueryParameter("project");
      String var5 = var1.getQueryParameter("nv");
      String var6 = this.mSensorsDataAPI.getServerUrl();
      String var4;
      if (!TextUtils.isEmpty(var6)) {
         var4 = (new ServerUrl(var6)).getProject();
      } else {
         var4 = "";
      }

      boolean var3;
      label38: {
         StringBuilder var10 = new StringBuilder();
         var10.append("remote config: ServerUrl is ");
         var10.append(var6);
         SALog.i("SA.SensorsDataRemoteManagerDebug", var10.toString());
         if (!NetworkUtils.isNetworkAvailable(this.mContext)) {
            this.errorMsg = "网络连接失败，请检查设备网络，确认网络畅通后，请重新扫描二维码进行调试";
         } else if (this.mSensorsDataAPI != null && !this.mSensorsDataAPI.isNetworkRequestEnable()) {
            this.errorMsg = "SDK 网络权限已关闭，请允许 SDK 访问网络";
            SALog.i("SA.SensorsDataRemoteManagerDebug", "enableNetworkRequest is false");
         } else if (this.mDisableDefaultRemoteConfig) {
            this.errorMsg = "采集控制网络权限已关闭，请允许采集控制访问网络";
            SALog.i("SA.SensorsDataRemoteManagerDebug", "disableDefaultRemoteConfig is true");
         } else if (!var4.equals(var9)) {
            this.errorMsg = "App 集成的项目与二维码对应的项目不同，无法进行调试";
         } else if (!"Android".equals(var7)) {
            this.errorMsg = "App 与二维码对应的操作系统不同，无法进行调试";
         } else if (!AppInfoUtils.getProcessName(var2).equals(var8)) {
            this.errorMsg = "当前 App 与二维码对应的 App 不同，无法进行调试";
         } else {
            if (!TextUtils.isEmpty(var5)) {
               var3 = true;
               break label38;
            }

            this.errorMsg = "二维码信息校验失败，请检查采集控制是否配置正确";
         }

         var3 = false;
      }

      StringBuilder var12 = new StringBuilder();
      var12.append("remote config: Uri is ");
      var12.append(var1.toString());
      SALog.i("SA.SensorsDataRemoteManagerDebug", var12.toString());
      StringBuilder var11 = new StringBuilder();
      var11.append("remote config: The verification result is ");
      var11.append(var3);
      SALog.i("SA.SensorsDataRemoteManagerDebug", var11.toString());
      return var3;
   }

   public void applySDKConfigFromCache() {
      SALog.i("SA.SensorsDataRemoteManagerDebug", "remote config: Running applySDKConfigFromCache");
   }

   public void checkRemoteConfig(Uri var1, Activity var2) {
      if (this.verifyRemoteRequestParameter(var1, var2)) {
         SensorsDataDialogUtils.showDialog(var2, "提示", "开始获取采集控制信息", "继续", new DialogInterface.OnClickListener(this, var2, var1) {
            final SensorsDataRemoteManagerDebug this$0;
            final Activity val$activity;
            final Uri val$uri;

            {
               this.this$0 = var1;
               this.val$activity = var2;
               this.val$uri = var3;
            }

            public void onClick(DialogInterface var1, int var2) {
               SensorsDataLoadingDialog var3 = new SensorsDataLoadingDialog(this.val$activity);
               var3.show();
               this.this$0.requestRemoteConfig(false, new HttpCallback.StringCallback(this, var3) {
                  final <undefinedtype> this$1;
                  final SensorsDataLoadingDialog val$loadingDialog;

                  {
                     this.this$1 = var1;
                     this.val$loadingDialog = var2;
                  }

                  public void onAfter() {
                  }

                  public void onFailure(int var1, String var2) {
                     this.val$loadingDialog.dismiss();
                     SensorsDataDialogUtils.showDialog(this.this$1.val$activity, "远程配置获取失败，请稍后重新扫描二维码");
                     StringBuilder var3 = new StringBuilder();
                     var3.append("remote config: Remote request was failed,code is ");
                     var3.append(var1);
                     var3.append(",errorMessage is");
                     var3.append(var2);
                     SALog.i("SA.SensorsDataRemoteManagerDebug", var3.toString());
                  }

                  public void onResponse(String var1) {
                     this.val$loadingDialog.dismiss();
                     if (!TextUtils.isEmpty(var1)) {
                        SensorsDataSDKRemoteConfig var4 = this.this$1.this$0.toSDKRemoteConfig(var1);
                        String var2 = this.this$1.val$uri.getQueryParameter("nv");
                        if (!var4.getNewVersion().equals(var2)) {
                           Activity var5 = this.this$1.val$activity;
                           StringBuilder var3 = new StringBuilder();
                           var3.append("获取到采集控制信息的版本：");
                           var3.append(var4.getNewVersion());
                           var3.append("，二维码信息的版本：");
                           var3.append(var2);
                           var3.append("，请稍后重新扫描二维码");
                           SensorsDataDialogUtils.showDialog(var5, "信息版本不一致", var3.toString(), "确认", (DialogInterface.OnClickListener)null, (String)null, (DialogInterface.OnClickListener)null).show();
                        } else {
                           SensorsDataDialogUtils.showDialog(this.this$1.val$activity, "采集控制加载完成，可以通过 Android Studio 控制台日志来调试");
                           this.this$1.this$0.setSDKRemoteConfig(var4);
                        }
                     } else {
                        SensorsDataDialogUtils.showDialog(this.this$1.val$activity, "远程配置获取失败，请稍后再试");
                     }

                     StringBuilder var6 = new StringBuilder();
                     var6.append("remote config: Remote request was successful,response data is ");
                     var6.append(var1);
                     SALog.i("SA.SensorsDataRemoteManagerDebug", var6.toString());
                  }
               });
            }
         }, "取消", (DialogInterface.OnClickListener)null).show();
      } else {
         SensorsDataDialogUtils.showDialog(var2, this.errorMsg);
      }

   }

   public void pullSDKConfigFromServer() {
      SALog.i("SA.SensorsDataRemoteManagerDebug", "remote config: Running pullSDKConfigFromServer");
   }

   public void requestRemoteConfig(BaseSensorsDataSDKRemoteManager.RandomTimeType var1, boolean var2) {
      SALog.i("SA.SensorsDataRemoteManagerDebug", "remote config: Running requestRemoteConfig");
   }

   public void resetPullSDKConfigTimer() {
      SALog.i("SA.SensorsDataRemoteManagerDebug", "remote config: Running resetPullSDKConfigTimer");
   }

   public void setSDKRemoteConfig(SensorsDataSDKRemoteConfig var1) {
      try {
         JSONObject var2 = new JSONObject();
         var2.put("$app_remote_config", var1.toJson().put("debug", true).toString());
         SensorsDataAPI.sharedInstance().trackInternal("$AppRemoteConfigChanged", var2);
         SensorsDataAPI.sharedInstance().flushSync();
         mSDKRemoteConfig = var1;
         SALog.i("SA.SensorsDataRemoteManagerDebug", "remote config: The remote configuration takes effect immediately");
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

   }
}
