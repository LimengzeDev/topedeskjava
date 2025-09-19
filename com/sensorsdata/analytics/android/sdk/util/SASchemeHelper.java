package com.sensorsdata.analytics.android.sdk.util;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.sensorsdata.analytics.android.sdk.SAConfigOptions;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.ServerUrl;
import com.sensorsdata.analytics.android.sdk.aop.push.PushAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils;
import com.sensorsdata.analytics.android.sdk.remote.BaseSensorsDataSDKRemoteManager;
import com.sensorsdata.analytics.android.sdk.remote.SensorsDataRemoteManagerDebug;

public class SASchemeHelper {
   private static final String TAG = "SA.SASchemeUtil";

   private static boolean checkProjectIsValid(String var0) {
      boolean var1;
      Object var3;
      String var4;
      label29: {
         var4 = SensorsDataAPI.sharedInstance().getServerUrl();
         var1 = TextUtils.isEmpty(var0);
         var3 = null;
         if (!var1) {
            Uri var5 = Uri.parse(var0);
            if (var5 != null) {
               var0 = var5.getQueryParameter("project");
               break label29;
            }
         }

         var0 = null;
      }

      String var2 = (String)var3;
      if (!TextUtils.isEmpty(var4)) {
         Uri var6 = Uri.parse(var4);
         var2 = (String)var3;
         if (var6 != null) {
            var2 = var6.getQueryParameter("project");
         }
      }

      if (!TextUtils.isEmpty(var0) && !TextUtils.isEmpty(var2) && TextUtils.equals(var0, var2)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static void handleSchemeUrl(Activity var0, Intent var1) {
      if (SensorsDataAPI.isSDKDisabled()) {
         SALog.i("SA.SASchemeUtil", "SDK is disabled,scan code function has been turned off");
      } else {
         Exception var10000;
         label313: {
            boolean var10001;
            try {
               PushAutoTrackHelper.trackJPushOpenActivity(var1);
            } catch (Exception var31) {
               var10000 = var31;
               var10001 = false;
               break label313;
            }

            Uri var3;
            if (var0 != null && var1 != null) {
               try {
                  var3 = var1.getData();
               } catch (Exception var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label313;
               }
            } else {
               var3 = null;
            }

            if (var3 == null) {
               return;
            }

            boolean var2;
            String var4;
            try {
               var4 = var3.getHost();
               var2 = "heatmap".equals(var4);
            } catch (Exception var29) {
               var10000 = var29;
               var10001 = false;
               break label313;
            }

            String var39;
            if (var2) {
               label309: {
                  label166: {
                     try {
                        var4 = var3.getQueryParameter("feature_code");
                        var39 = var3.getQueryParameter("url");
                        if (checkProjectIsValid(var39)) {
                           SensorsDataDialogUtils.showOpenHeatMapDialog(var0, var4, var39);
                           break label166;
                        }
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label309;
                     }

                     try {
                        SensorsDataDialogUtils.showDialog(var0, "App 集成的项目与电脑浏览器打开的项目不同，无法进行点击分析");
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label309;
                     }
                  }

                  try {
                     var1.setData((Uri)null);
                     return;
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                  }
               }
            } else {
               label312: {
                  try {
                     if ("debugmode".equals(var4)) {
                        SensorsDataDialogUtils.showDebugModeSelectDialog(var0, var3.getQueryParameter("info_id"), var3.getQueryParameter("sf_push_distinct_id"), var3.getQueryParameter("project"));
                        var1.setData((Uri)null);
                        return;
                     }
                  } catch (Exception var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label312;
                  }

                  label299: {
                     label314: {
                        try {
                           if (!"visualized".equals(var4)) {
                              break label314;
                           }

                           var4 = var3.getQueryParameter("feature_code");
                           var39 = var3.getQueryParameter("url");
                           if (checkProjectIsValid(var39)) {
                              SensorsDataDialogUtils.showOpenVisualizedAutoTrackDialog(var0, var4, var39);
                              break label299;
                           }
                        } catch (Exception var36) {
                           var10000 = var36;
                           var10001 = false;
                           break label312;
                        }

                        try {
                           SensorsDataDialogUtils.showDialog(var0, "App 集成的项目与电脑浏览器打开的项目不同，无法进行可视化全埋点。");
                           break label299;
                        } catch (Exception var26) {
                           var10000 = var26;
                           var10001 = false;
                           break label312;
                        }
                     }

                     try {
                        if ("popupwindow".equals(var4)) {
                           SensorsDataDialogUtils.showPopupWindowDialog(var0, var3);
                           var1.setData((Uri)null);
                           return;
                        }
                     } catch (Exception var27) {
                        var10000 = var27;
                        var10001 = false;
                        break label312;
                     }

                     label301: {
                        label310: {
                           String var5;
                           label265: {
                              try {
                                 if (!"encrypt".equals(var4)) {
                                    break label310;
                                 }

                                 var4 = var3.getQueryParameter("v");
                                 var5 = Uri.decode(var3.getQueryParameter("key"));
                                 StringBuilder var40 = new StringBuilder();
                                 var40.append("Encrypt, version = ");
                                 var40.append(var4);
                                 var40.append(", key = ");
                                 var40.append(var5);
                                 SALog.d("SA.SASchemeUtil", var40.toString());
                                 if (!TextUtils.isEmpty(var4) && !TextUtils.isEmpty(var5)) {
                                    break label265;
                                 }
                              } catch (Exception var35) {
                                 var10000 = var35;
                                 var10001 = false;
                                 break label312;
                              }

                              var39 = "密钥验证不通过，所选密钥无效";
                              break label301;
                           }

                           try {
                              if (SensorsDataAPI.sharedInstance().getSensorsDataEncrypt() != null) {
                                 var39 = SensorsDataAPI.sharedInstance().getSensorsDataEncrypt().checkPublicSecretKey(var4, var5);
                                 break label301;
                              }
                           } catch (Exception var33) {
                              var10000 = var33;
                              var10001 = false;
                              break label312;
                           }

                           var39 = "当前 App 未开启加密，请开启加密后再试";
                           break label301;
                        }

                        label304: {
                           try {
                              if (!"channeldebug".equals(var4)) {
                                 break label304;
                              }

                              if (ChannelUtils.hasUtmByMetaData(var0)) {
                                 SensorsDataDialogUtils.showDialog(var0, "当前为渠道包，无法使用联调诊断工具");
                                 return;
                              }
                           } catch (Exception var34) {
                              var10000 = var34;
                              var10001 = false;
                              break label312;
                           }

                           try {
                              var4 = var3.getQueryParameter("monitor_id");
                              if (TextUtils.isEmpty(var4)) {
                                 return;
                              }
                           } catch (Exception var32) {
                              var10000 = var32;
                              var10001 = false;
                              break label312;
                           }

                           String var6;
                           try {
                              var6 = SensorsDataAPI.sharedInstance().getServerUrl();
                              if (TextUtils.isEmpty(var6)) {
                                 SensorsDataDialogUtils.showDialog(var0, "数据接收地址错误，无法使用联调诊断工具");
                                 return;
                              }
                           } catch (Exception var18) {
                              var10000 = var18;
                              var10001 = false;
                              break label312;
                           }

                           label195: {
                              label305: {
                                 String var7;
                                 ServerUrl var42;
                                 label315: {
                                    try {
                                       var42 = new ServerUrl(var6);
                                       var6 = var3.getQueryParameter("project_name");
                                       if (!var42.getProject().equals(var6)) {
                                          break label305;
                                       }

                                       var7 = var3.getQueryParameter("project_id");
                                       var6 = var3.getQueryParameter("account_id");
                                       if (!"1".equals(var3.getQueryParameter("is_relink"))) {
                                          break label315;
                                       }

                                       if (ChannelUtils.checkDeviceInfo(var0, var3.getQueryParameter("device_code"))) {
                                          SensorsDataAutoTrackHelper.showChannelDebugActiveDialog(var0);
                                          break label195;
                                       }
                                    } catch (Exception var17) {
                                       var10000 = var17;
                                       var10001 = false;
                                       break label312;
                                    }

                                    try {
                                       SensorsDataDialogUtils.showDialog(var0, "无法重连，请检查是否更换了联调手机");
                                       break label195;
                                    } catch (Exception var16) {
                                       var10000 = var16;
                                       var10001 = false;
                                       break label312;
                                    }
                                 }

                                 try {
                                    SensorsDataDialogUtils.showChannelDebugDialog(var0, var42.getBaseUrl(), var4, var7, var6);
                                    break label195;
                                 } catch (Exception var15) {
                                    var10000 = var15;
                                    var10001 = false;
                                    break label312;
                                 }
                              }

                              try {
                                 SensorsDataDialogUtils.showDialog(var0, "App 集成的项目与电脑浏览器打开的项目不同，无法使用联调诊断工具");
                              } catch (Exception var14) {
                                 var10000 = var14;
                                 var10001 = false;
                                 break label312;
                              }
                           }

                           try {
                              var1.setData((Uri)null);
                              return;
                           } catch (Exception var13) {
                              var10000 = var13;
                              var10001 = false;
                              break label312;
                           }
                        }

                        try {
                           if ("abtest".equals(var4)) {
                              ReflectUtil.callStaticMethod(Class.forName("com.sensorsdata.abtest.core.SensorsABTestSchemeHandler"), "handleSchemeUrl", var3.toString());
                              var1.setData((Uri)null);
                              return;
                           }
                        } catch (Exception var25) {
                           var10000 = var25;
                           var10001 = false;
                           break label312;
                        }

                        label308: {
                           BaseSensorsDataSDKRemoteManager var41;
                           try {
                              if (!"sensorsdataremoteconfig".equals(var4)) {
                                 break label308;
                              }

                              SensorsDataAPI.sharedInstance().enableLog(true);
                              var41 = SensorsDataAPI.sharedInstance().getRemoteManager();
                           } catch (Exception var24) {
                              var10000 = var24;
                              var10001 = false;
                              break label312;
                           }

                           if (var41 != null) {
                              try {
                                 var41.resetPullSDKConfigTimer();
                              } catch (Exception var20) {
                                 var10000 = var20;
                                 var10001 = false;
                                 break label312;
                              }
                           }

                           try {
                              SensorsDataRemoteManagerDebug var43 = new SensorsDataRemoteManagerDebug(SensorsDataAPI.sharedInstance());
                              SensorsDataAPI.sharedInstance().setRemoteManager(var43);
                              SALog.i("SA.SASchemeUtil", "Start debugging remote config");
                              var43.checkRemoteConfig(var3, var0);
                              var1.setData((Uri)null);
                              return;
                           } catch (Exception var19) {
                              var10000 = var19;
                              var10001 = false;
                              break label312;
                           }
                        }

                        SAConfigOptions var38;
                        try {
                           if (!"assistant".equals(var4)) {
                              return;
                           }

                           var38 = SensorsDataAPI.getConfigOptions();
                        } catch (Exception var23) {
                           var10000 = var23;
                           var10001 = false;
                           break label312;
                        }

                        if (var38 != null) {
                           try {
                              if (var38.mDisableDebugAssistant) {
                                 return;
                              }
                           } catch (Exception var22) {
                              var10000 = var22;
                              var10001 = false;
                              break label312;
                           }
                        }

                        try {
                           if ("pairingCode".equals(var3.getQueryParameter("service"))) {
                              SensorsDataDialogUtils.showPairingCodeInputDialog(var0);
                           }

                           return;
                        } catch (Exception var21) {
                           var10000 = var21;
                           var10001 = false;
                           break label312;
                        }
                     }

                     try {
                        Toast.makeText(var0, var39, 1).show();
                        var1.setData((Uri)null);
                        return;
                     } catch (Exception var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label312;
                     }
                  }

                  try {
                     var1.setData((Uri)null);
                     return;
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                  }
               }
            }
         }

         Exception var37 = var10000;
         SALog.printStackTrace(var37);
      }
   }
}
