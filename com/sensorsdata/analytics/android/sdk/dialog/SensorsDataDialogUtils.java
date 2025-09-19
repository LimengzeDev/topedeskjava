package com.sensorsdata.analytics.android.sdk.dialog;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.widget.Toast;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.network.HttpCallback;
import com.sensorsdata.analytics.android.sdk.util.ChannelUtils;
import com.sensorsdata.analytics.android.sdk.util.NetworkUtils;
import com.sensorsdata.analytics.android.sdk.util.OaidHelper;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import com.sensorsdata.analytics.android.sdk.visual.HeatMapService;
import com.sensorsdata.analytics.android.sdk.visual.VisualizedAutoTrackService;
import com.sensorsdata.analytics.android.sdk.visual.view.PairingCodeEditDialog;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import org.json.JSONObject;

public class SensorsDataDialogUtils {
   private static final String TAG = "SA.SensorsDataDialogUtils";

   static StateListDrawable getDrawable() {
      GradientDrawable var2 = new GradientDrawable();
      var2.setShape(0);
      var2.setColor(Color.parseColor("#dddddd"));
      GradientDrawable var0 = new GradientDrawable();
      var0.setShape(0);
      var0.setColor(-1);
      StateListDrawable var1 = new StateListDrawable();
      var1.addState(new int[]{16842908}, var2);
      var1.addState(new int[0], var0);
      return var1;
   }

   private static void requestActiveChannel(String param0, String param1, String param2, String param3, String param4, boolean param5, HttpCallback param6) {
      // $FF: Couldn't be decompiled
   }

   public static void showChannelDebugDialog(Activity var0, String var1, String var2, String var3, String var4) {
      showDialog(var0, "即将开启联调模式", "", "确定", new DialogInterface.OnClickListener(var0, var1, var2, var3, var4) {
         final String val$accountId;
         final Activity val$activity;
         final String val$baseUrl;
         final String val$monitorId;
         final String val$projectId;

         {
            this.val$activity = var1;
            this.val$baseUrl = var2;
            this.val$monitorId = var3;
            this.val$projectId = var4;
            this.val$accountId = var5;
         }

         public void onClick(DialogInterface var1, int var2) {
            if (var1 != null) {
               var1.dismiss();
            }

            Context var4 = this.val$activity.getApplicationContext();
            boolean var3 = ChannelUtils.isTrackInstallation(var4);
            if (var3 && !ChannelUtils.isCorrectTrackInstallation(var4)) {
               SensorsDataDialogUtils.showChannelDebugErrorDialog(this.val$activity);
            } else {
               String var6 = SensorsDataUtils.getAndroidID(var4);
               String var5 = OaidHelper.getOAID(var4);
               if (var3 && !ChannelUtils.isGetDeviceInfo(var4, var6, var5)) {
                  SensorsDataDialogUtils.showChannelDebugErrorDialog(this.val$activity);
                  return;
               }

               if (!NetworkUtils.isNetworkAvailable(var4)) {
                  SensorsDataDialogUtils.showDialog(this.val$activity, "当前网络不可用，请检查网络！");
                  return;
               }

               var6 = ChannelUtils.getDeviceInfo(this.val$activity, var6, var5);
               SensorsDataLoadingDialog var7 = new SensorsDataLoadingDialog(this.val$activity);
               var7.show();
               SensorsDataDialogUtils.requestActiveChannel(this.val$baseUrl, this.val$monitorId, this.val$projectId, this.val$accountId, var6, var3, new HttpCallback.JsonCallback(this, var7) {
                  final <undefinedtype> this$0;
                  final SensorsDataLoadingDialog val$loadingDialog;

                  {
                     this.this$0 = var1;
                     this.val$loadingDialog = var2;
                  }

                  public void onFailure(int var1, String var2) {
                     this.val$loadingDialog.dismiss();
                     StringBuilder var3 = new StringBuilder();
                     var3.append("ChannelDebug request error:");
                     var3.append(var2);
                     SALog.i("SA.SensorsDataDialogUtils", var3.toString());
                     SensorsDataDialogUtils.showDialog(this.this$0.val$activity, "网络异常,请求失败!");
                  }

                  public void onResponse(JSONObject var1) {
                     this.val$loadingDialog.dismiss();
                     if (var1 == null) {
                        SALog.i("SA.SensorsDataDialogUtils", "ChannelDebug response error msg: response is null");
                        SensorsDataDialogUtils.showDialog(this.this$0.val$activity, "添加白名单请求失败，请联系神策技术支持人员排查问题!");
                     } else {
                        if (var1.optInt("code", 0) == 1) {
                           SensorsDataAutoTrackHelper.showChannelDebugActiveDialog(this.this$0.val$activity);
                        } else {
                           StringBuilder var2 = new StringBuilder();
                           var2.append("ChannelDebug response error msg:");
                           var2.append(var1.optString("message"));
                           SALog.i("SA.SensorsDataDialogUtils", var2.toString());
                           SensorsDataDialogUtils.showDialog(this.this$0.val$activity, "添加白名单请求失败，请联系神策技术支持人员排查问题!");
                        }

                     }
                  }
               });
            }

         }
      }, "取消", (DialogInterface.OnClickListener)null).show();
   }

   private static void showChannelDebugErrorDialog(Activity var0) {
      showDialog(var0, "检测到 “设备码为空”，可能原因如下，请排查：", "1. 开启 App 时拒绝“电话”授权；\n2. 手机系统权限设置中是否关闭“电话”授权；\n3. 请联系研发人员确认是否“调用 trackInstallation 接口在获取“电话”授权之后。\n\n 排查修复后，请先卸载应用并重新安装，再扫码进行联调。", "确定", (DialogInterface.OnClickListener)null, (String)null, (DialogInterface.OnClickListener)null).show();
   }

   public static void showDebugModeSelectDialog(Activity var0, String var1, String var2, String var3) {
      try {
         DebugModeSelectDialog var4 = new DebugModeSelectDialog(var0, SensorsDataAPI.sharedInstance().getDebugMode());
         var4.setCanceledOnTouchOutside(false);
         DebugModeSelectDialog.OnDebugModeViewClickListener var5 = new DebugModeSelectDialog.OnDebugModeViewClickListener() {
            public void onCancel(Dialog var1) {
               var1.cancel();
            }

            public void setDebugMode(Dialog var1, SensorsDataAPI.DebugMode var2) {
               SensorsDataAPI.sharedInstance().setDebugMode(var2);
               var1.cancel();
            }
         };
         var4.setOnDebugModeDialogClickListener(var5);
         DialogInterface.OnCancelListener var7 = new DialogInterface.OnCancelListener(var1, var2, var3, var0) {
            final Activity val$activity;
            final String val$infoId;
            final String val$locationHref;
            final String val$project;

            {
               this.val$infoId = var1;
               this.val$locationHref = var2;
               this.val$project = var3;
               this.val$activity = var4;
            }

            public void onCancel(DialogInterface var1) {
               String var5 = SensorsDataAPI.sharedInstance().getServerUrl();
               SensorsDataAPI.DebugMode var2 = SensorsDataAPI.sharedInstance().getDebugMode();
               StringBuilder var6;
               if (SensorsDataAPI.sharedInstance().isNetworkRequestEnable() && !TextUtils.isEmpty(var5) && !TextUtils.isEmpty(this.val$infoId) && var2 != SensorsDataAPI.DebugMode.DEBUG_OFF) {
                  if (TextUtils.isEmpty(this.val$locationHref)) {
                     (new SendDebugIdThread(var5, SensorsDataAPI.sharedInstance().getDistinctId(), this.val$infoId, "SA.SendDistinctIDThread")).start();
                  } else {
                     try {
                        if (!TextUtils.isEmpty(this.val$project)) {
                           var6 = new StringBuilder();
                           var6.append(this.val$locationHref);
                           var6.append("?project=");
                           var6.append(this.val$project);
                           var5 = var6.toString();
                           StringBuilder var3 = new StringBuilder();
                           var3.append("sf url:");
                           var3.append(var5);
                           SALog.i("SA.SensorsDataDialogUtils", var3.toString());
                           SendDebugIdThread var7 = new SendDebugIdThread(var5, SensorsDataAPI.sharedInstance().getDistinctId(), this.val$infoId, "SA.SendDistinctIDThread");
                           var7.start();
                        }
                     } catch (Exception var4) {
                        SALog.printStackTrace(var4);
                     }
                  }
               }

               if (var2 == SensorsDataAPI.DebugMode.DEBUG_OFF) {
                  var5 = "已关闭调试模式，请重新扫描二维码进行开启";
               } else if (var2 == SensorsDataAPI.DebugMode.DEBUG_ONLY) {
                  var5 = "开启调试模式，校验数据，但不进行数据导入；关闭 App 进程后，将自动关闭调试模式";
               } else if (var2 == SensorsDataAPI.DebugMode.DEBUG_AND_TRACK) {
                  var5 = "开启调试模式，校验数据，并将数据导入到神策分析中；关闭 App 进程后，将自动关闭调试模式";
               } else {
                  var5 = "";
               }

               Toast.makeText(this.val$activity, var5, 1).show();
               var6 = new StringBuilder();
               var6.append("您当前的调试模式是：");
               var6.append(var2);
               SALog.info("SA.SensorsDataDialogUtils", var6.toString(), (Throwable)null);
            }
         };
         var4.setOnCancelListener(var7);
         var4.show();
      } catch (Exception var6) {
         SALog.printStackTrace(var6);
      }

   }

   public static AlertDialog showDialog(Activity var0, String var1, String var2, String var3, DialogInterface.OnClickListener var4, String var5, DialogInterface.OnClickListener var6) {
      AlertDialog.Builder var7 = new AlertDialog.Builder(var0);
      if (!TextUtils.isEmpty(var1)) {
         var7.setTitle(var1);
      }

      if (!TextUtils.isEmpty(var2)) {
         var7.setMessage(var2);
      }

      var7.setCancelable(false);
      var7.setNegativeButton(var5, var6);
      var7.setPositiveButton(var3, var4);
      return var7.create();
   }

   public static void showDialog(Context var0, String var1) {
      AlertDialog.Builder var3 = new AlertDialog.Builder(var0);
      var3.setTitle("提示").setMessage(var1).setCancelable(false).setPositiveButton("确定", (DialogInterface.OnClickListener)null);
      AlertDialog var4 = var3.create();
      var4.show();

      try {
         var4.getButton(-1).setTextColor(-65536);
         var4.getButton(-1).setBackgroundColor(-1);
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
      }

   }

   public static void showOpenHeatMapDialog(Activity var0, String var1, String var2) {
      Exception var10000;
      Exception var18;
      label93: {
         boolean var10001;
         try {
            if (!SensorsDataAPI.sharedInstance().isNetworkRequestEnable()) {
               showDialog(var0, "已关闭网络请求（NetworkRequest），无法使用 App 点击分析，请开启后再试！");
               return;
            }
         } catch (Exception var14) {
            var10000 = var14;
            var10001 = false;
            break label93;
         }

         try {
            if (!SensorsDataAPI.sharedInstance().isAppHeatMapConfirmDialogEnabled()) {
               HeatMapService.getInstance().start(var0, var1, var2);
               return;
            }
         } catch (Exception var16) {
            var10000 = var16;
            var10001 = false;
            break label93;
         }

         boolean var3;
         try {
            var3 = "WIFI".equals(NetworkUtils.networkType(var0));
         } catch (Exception var13) {
            Exception var4 = var13;

            try {
               SALog.printStackTrace(var4);
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label93;
            }

            var3 = false;
         }

         AlertDialog.Builder var19;
         try {
            var19 = new AlertDialog.Builder(var0);
            var19.setTitle("提示");
         } catch (Exception var11) {
            var10000 = var11;
            var10001 = false;
            break label93;
         }

         if (var3) {
            try {
               var19.setMessage("正在连接 App 点击分析...");
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label93;
            }
         } else {
            try {
               var19.setMessage("正在连接 App 点击分析，建议在 WiFi 环境下使用。");
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label93;
            }
         }

         AlertDialog var17;
         try {
            var19.setCancelable(false);
            DialogInterface.OnClickListener var5 = new DialogInterface.OnClickListener() {
               public void onClick(DialogInterface var1, int var2) {
               }
            };
            var19.setNegativeButton("取消", var5);
            var5 = new DialogInterface.OnClickListener(var0, var1, var2) {
               final Activity val$context;
               final String val$featureCode;
               final String val$postUrl;

               {
                  this.val$context = var1;
                  this.val$featureCode = var2;
                  this.val$postUrl = var3;
               }

               public void onClick(DialogInterface var1, int var2) {
                  HeatMapService.getInstance().start(this.val$context, this.val$featureCode, this.val$postUrl);
               }
            };
            var19.setPositiveButton("继续", var5);
            var17 = var19.create();
            var17.show();
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label93;
         }

         label81: {
            try {
               var17.getButton(-2).setTextColor(-16777216);
               var17.getButton(-2).setBackgroundColor(-1);
               var17.getButton(-1).setTextColor(-65536);
               var17.getButton(-1).setBackgroundColor(-1);
               if (VERSION.SDK_INT >= 16) {
                  var17.getButton(-2).setBackground(getDrawable());
                  var17.getButton(-1).setBackground(getDrawable());
                  return;
               }
            } catch (Exception var15) {
               var10000 = var15;
               var10001 = false;
               break label81;
            }

            try {
               var17.getButton(-2).setBackgroundDrawable(getDrawable());
               var17.getButton(-1).setBackgroundDrawable(getDrawable());
               return;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         var18 = var10000;

         try {
            SALog.printStackTrace(var18);
            return;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      var18 = var10000;
      SALog.printStackTrace(var18);
   }

   public static void showOpenVisualizedAutoTrackDialog(Activity var0, String var1, String var2) {
      Exception var10000;
      Exception var18;
      label96: {
         boolean var10001;
         try {
            if (!SensorsDataAPI.sharedInstance().isNetworkRequestEnable()) {
               showDialog(var0, "已关闭网络请求（NetworkRequest），无法使用 App 可视化全埋点，请开启后再试！");
               return;
            }
         } catch (Exception var14) {
            var10000 = var14;
            var10001 = false;
            break label96;
         }

         try {
            if (!SensorsDataAPI.sharedInstance().isVisualizedAutoTrackEnabled()) {
               showDialog(var0, "SDK 没有被正确集成，请联系贵方技术人员开启可视化全埋点。");
               return;
            }
         } catch (Exception var13) {
            var10000 = var13;
            var10001 = false;
            break label96;
         }

         try {
            if (!SensorsDataAPI.sharedInstance().isVisualizedAutoTrackConfirmDialogEnabled()) {
               VisualizedAutoTrackService.getInstance().start(var0, var1, var2);
               return;
            }
         } catch (Exception var16) {
            var10000 = var16;
            var10001 = false;
            break label96;
         }

         boolean var3;
         try {
            var3 = "WIFI".equals(NetworkUtils.networkType(var0));
         } catch (Exception var6) {
            var3 = false;
         }

         AlertDialog.Builder var4;
         try {
            var4 = new AlertDialog.Builder(var0);
            var4.setTitle("提示");
         } catch (Exception var12) {
            var10000 = var12;
            var10001 = false;
            break label96;
         }

         if (var3) {
            try {
               var4.setMessage("正在连接 App 可视化全埋点...");
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label96;
            }
         } else {
            try {
               var4.setMessage("正在连接 App 可视化全埋点，建议在 WiFi 环境下使用。");
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label96;
            }
         }

         AlertDialog var17;
         try {
            var4.setCancelable(false);
            DialogInterface.OnClickListener var5 = new DialogInterface.OnClickListener() {
               public void onClick(DialogInterface var1, int var2) {
               }
            };
            var4.setNegativeButton("取消", var5);
            var5 = new DialogInterface.OnClickListener(var0, var1, var2) {
               final Activity val$context;
               final String val$featureCode;
               final String val$postUrl;

               {
                  this.val$context = var1;
                  this.val$featureCode = var2;
                  this.val$postUrl = var3;
               }

               public void onClick(DialogInterface var1, int var2) {
                  VisualizedAutoTrackService.getInstance().start(this.val$context, this.val$featureCode, this.val$postUrl);
               }
            };
            var4.setPositiveButton("继续", var5);
            var17 = var4.create();
            var17.show();
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label96;
         }

         label84: {
            try {
               var17.getButton(-2).setTextColor(-16777216);
               var17.getButton(-2).setBackgroundColor(-1);
               var17.getButton(-1).setTextColor(-65536);
               var17.getButton(-1).setBackgroundColor(-1);
               if (VERSION.SDK_INT >= 16) {
                  var17.getButton(-2).setBackground(getDrawable());
                  var17.getButton(-1).setBackground(getDrawable());
                  return;
               }
            } catch (Exception var15) {
               var10000 = var15;
               var10001 = false;
               break label84;
            }

            try {
               var17.getButton(-2).setBackgroundDrawable(getDrawable());
               var17.getButton(-1).setBackgroundDrawable(getDrawable());
               return;
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
            }
         }

         var18 = var10000;

         try {
            SALog.printStackTrace(var18);
            return;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      var18 = var10000;
      SALog.printStackTrace(var18);
   }

   public static void showPairingCodeInputDialog(Context var0) {
      if (var0 == null) {
         SALog.i("SA.SensorsDataDialogUtils", "The argument context can't be null");
      } else if (!(var0 instanceof Activity)) {
         SALog.i("SA.SensorsDataDialogUtils", "The static method showPairingCodeEditDialog(Context context) only accepts Activity as a parameter");
      } else {
         ((Activity)var0).runOnUiThread(new Runnable(var0) {
            final Context val$context;

            {
               this.val$context = var1;
            }

            public void run() {
               (new PairingCodeEditDialog(this.val$context)).show();
            }
         });
      }
   }

   public static void showPopupWindowDialog(Activity param0, Uri param1) {
      // $FF: Couldn't be decompiled
   }

   private static class SendDebugIdThread extends Thread {
      private String distinctId;
      private String infoId;
      private String serverUrl;

      SendDebugIdThread(String var1, String var2, String var3, String var4) {
         super(var4);
         this.distinctId = var2;
         this.infoId = var3;
         this.serverUrl = var1;
      }

      private void closeStream(ByteArrayOutputStream var1, OutputStream var2, BufferedOutputStream var3, HttpURLConnection var4) {
         if (var1 != null) {
            try {
               var1.close();
            } catch (Exception var8) {
               SALog.printStackTrace(var8);
            }
         }

         if (var2 != null) {
            try {
               var2.close();
            } catch (Exception var7) {
               SALog.printStackTrace(var7);
            }
         }

         if (var3 != null) {
            try {
               var3.close();
            } catch (Exception var6) {
               SALog.printStackTrace(var6);
            }
         }

         if (var4 != null) {
            try {
               var4.disconnect();
            } catch (Exception var5) {
               SALog.printStackTrace(var5);
            }
         }

      }

      private void sendHttpRequest(String param1, boolean param2) {
         // $FF: Couldn't be decompiled
      }

      public void run() {
         super.run();
         this.sendHttpRequest(this.serverUrl, false);
      }
   }
}
