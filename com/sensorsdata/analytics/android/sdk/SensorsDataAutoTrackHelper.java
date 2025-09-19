package com.sensorsdata.analytics.android.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.GridView;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TabHost;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.dialog.SensorsDataDialogUtils;
import com.sensorsdata.analytics.android.sdk.util.AopUtil;
import com.sensorsdata.analytics.android.sdk.util.SADataHelper;
import com.sensorsdata.analytics.android.sdk.util.SensorsDataUtils;
import com.sensorsdata.analytics.android.sdk.util.ThreadUtils;
import com.sensorsdata.analytics.android.sdk.util.ViewUtil;
import com.sensorsdata.analytics.android.sdk.util.WindowHelper;
import com.sensorsdata.analytics.android.sdk.visual.WebViewVisualInterface;
import com.sensorsdata.analytics.android.sdk.visual.util.VisualUtil;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

public class SensorsDataAutoTrackHelper {
   private static final String TAG = "SensorsDataAutoTrackHelper";
   private static HashMap<Integer, Long> eventTimestamp = new HashMap();

   private static void addJavascriptInterface(View var0, Object var1, String var2) {
      Exception var10000;
      label42: {
         boolean var10001;
         Class var3;
         try {
            var3 = var0.getClass();
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label42;
         }

         label41: {
            Object var4;
            try {
               var4 = var3.getMethod("getSettings").invoke(var0);
            } catch (Exception var6) {
               var10001 = false;
               break label41;
            }

            if (var4 != null) {
               try {
                  var4.getClass().getMethod("setJavaScriptEnabled", Boolean.TYPE).invoke(var4, true);
               } catch (Exception var5) {
                  var10001 = false;
               }
            }
         }

         try {
            var3.getMethod("addJavascriptInterface", Object.class, String.class).invoke(var0, var1, var2);
            return;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      Exception var9 = var10000;
      SALog.printStackTrace(var9);
   }

   static void addWebViewVisualInterface(View var0) {
      if (var0 != null && var0.getTag(R.id.sensors_analytics_tag_view_webview_visual) == null) {
         var0.setTag(R.id.sensors_analytics_tag_view_webview_visual, new Object());
         addJavascriptInterface(var0, new WebViewVisualInterface(var0), "SensorsData_App_Visual_Bridge");
      }

   }

   private static boolean fragmentGetUserVisibleHint(Object param0) {
      // $FF: Couldn't be decompiled
   }

   private static boolean fragmentIsHidden(Object param0) {
      // $FF: Couldn't be decompiled
   }

   private static boolean fragmentIsResumed(Object param0) {
      // $FF: Couldn't be decompiled
   }

   private static void invokeWebViewLoad(View var0, String var1, Object[] var2, Class[] var3) {
      if (var0 == null) {
         SALog.i("SensorsDataAutoTrackHelper", "WebView has not initialized.");
      } else {
         try {
            var0.getClass().getMethod(var1, var3).invoke(var0, var2);
         } catch (Exception var4) {
            SALog.printStackTrace(var4);
         }

      }
   }

   private static boolean isDeBounceTrack(Object var0) {
      long var2 = System.currentTimeMillis();
      Object var4 = eventTimestamp.get(var0.hashCode());
      boolean var1;
      if (var4 != null && var2 - (Long)var4 < 500L) {
         var1 = true;
      } else {
         var1 = false;
      }

      eventTimestamp.put(var0.hashCode(), var2);
      return var1;
   }

   private static boolean isFragment(Object var0) {
      if (var0 == null) {
         return false;
      } else {
         Class var4 = null;

         Class var2;
         try {
            var2 = Class.forName("android.app.Fragment");
         } catch (Exception var7) {
            var2 = null;
         }

         Class var3;
         try {
            var3 = Class.forName("androidx.fragment.app.Fragment");
         } catch (Exception var6) {
            var3 = null;
         }

         label73: {
            Class var5;
            try {
               var5 = Class.forName("androidx.fragment.app.Fragment");
            } catch (Exception var11) {
               break label73;
            }

            var4 = var5;
         }

         if (var3 == null && var4 == null && var2 == null) {
            return false;
         } else {
            boolean var10001;
            if (var3 != null) {
               try {
                  if (var3.isInstance(var0)) {
                     return true;
                  }
               } catch (Exception var10) {
                  var10001 = false;
                  return false;
               }
            }

            if (var4 != null) {
               try {
                  if (var4.isInstance(var0)) {
                     return true;
                  }
               } catch (Exception var9) {
                  var10001 = false;
                  return false;
               }
            }

            if (var2 == null) {
               return false;
            }

            boolean var1;
            try {
               var1 = var2.isInstance(var0);
            } catch (Exception var8) {
               var10001 = false;
               return false;
            }

            if (var1) {
               return true;
            } else {
               return false;
            }
         }
      }
   }

   private static boolean isSupportJellyBean() {
      if (VERSION.SDK_INT < 17) {
         SensorsDataAPI.sharedInstance();
         if (!SensorsDataAPI.getConfigOptions().isWebViewSupportJellyBean) {
            SALog.d("SensorsDataAutoTrackHelper", "For applications targeted to API level JELLY_BEAN or below, this feature NOT SUPPORTED");
            return false;
         }
      }

      return true;
   }

   public static void loadData(View var0, String var1, String var2, String var3) {
      loadData2(var0, var1, var2, var3);
      invokeWebViewLoad(var0, "loadData", new Object[]{var1, var2, var3}, new Class[]{String.class, String.class, String.class});
   }

   public static void loadData2(View var0, String var1, String var2, String var3) {
      if (var0 == null) {
         SALog.i("SensorsDataAutoTrackHelper", "WebView has not initialized.");
      } else {
         setupH5Bridge(var0);
      }
   }

   public static void loadDataWithBaseURL(View var0, String var1, String var2, String var3, String var4, String var5) {
      loadDataWithBaseURL2(var0, var1, var2, var3, var4, var5);
      invokeWebViewLoad(var0, "loadDataWithBaseURL", new Object[]{var1, var2, var3, var4, var5}, new Class[]{String.class, String.class, String.class, String.class, String.class});
   }

   public static void loadDataWithBaseURL2(View var0, String var1, String var2, String var3, String var4, String var5) {
      if (var0 == null) {
         SALog.i("SensorsDataAutoTrackHelper", "WebView has not initialized.");
      } else {
         setupH5Bridge(var0);
      }
   }

   public static void loadUrl(View var0, String var1) {
      loadUrl2(var0, var1);
      invokeWebViewLoad(var0, "loadUrl", new Object[]{var1}, new Class[]{String.class});
   }

   public static void loadUrl(View var0, String var1, Map<String, String> var2) {
      loadUrl2(var0, var1, var2);
      invokeWebViewLoad(var0, "loadUrl", new Object[]{var1, var2}, new Class[]{String.class, Map.class});
   }

   public static void loadUrl2(View var0, String var1) {
      if (var0 == null) {
         SALog.i("SensorsDataAutoTrackHelper", "WebView has not initialized.");
      } else {
         setupH5Bridge(var0);
      }
   }

   public static void loadUrl2(View var0, String var1, Map<String, String> var2) {
      if (var0 == null) {
         SALog.i("SensorsDataAutoTrackHelper", "WebView has not initialized.");
      } else {
         setupH5Bridge(var0);
      }
   }

   public static void onFragmentViewCreated(Object var0, View var1, Bundle var2) {
      Exception var10000;
      label52: {
         boolean var10001;
         try {
            if (!isFragment(var0)) {
               return;
            }
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label52;
         }

         try {
            String var8 = var0.getClass().getName();
            var1.setTag(R.id.sensors_analytics_tag_view_fragment_name, var8);
            if (var1 instanceof ViewGroup) {
               traverseView(var8, (ViewGroup)var1);
            }
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label52;
         }

         Activity var9;
         try {
            var9 = AopUtil.getActivityFromContext(var1.getContext(), var1);
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label52;
         }

         if (var9 == null) {
            return;
         }

         Window var10;
         try {
            var10 = var9.getWindow();
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
            break label52;
         }

         if (var10 == null) {
            return;
         }

         try {
            var10.getDecorView().getRootView().setTag(R.id.sensors_analytics_tag_view_fragment_name, "");
            return;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      Exception var11 = var10000;
      SALog.printStackTrace(var11);
   }

   public static void postUrl(View var0, String var1, byte[] var2) {
      postUrl2(var0, var1, var2);
      invokeWebViewLoad(var0, "postUrl", new Object[]{var1, var2}, new Class[]{String.class, byte[].class});
   }

   public static void postUrl2(View var0, String var1, byte[] var2) {
      if (var0 == null) {
         SALog.i("SensorsDataAutoTrackHelper", "WebView has not initialized.");
      } else {
         setupH5Bridge(var0);
      }
   }

   private static void setupH5Bridge(View var0) {
      if (!(SensorsDataAPI.sharedInstance() instanceof SensorsDataAPIEmptyImplementation)) {
         if (isSupportJellyBean()) {
            SensorsDataAPI.sharedInstance();
            if (SensorsDataAPI.getConfigOptions() != null) {
               SensorsDataAPI.sharedInstance();
               if (SensorsDataAPI.getConfigOptions().isAutoTrackWebView) {
                  setupWebView(var0);
               }
            }
         }

         if (isSupportJellyBean()) {
            addWebViewVisualInterface(var0);
         }

      }
   }

   private static void setupWebView(View var0) {
      if (var0 != null && var0.getTag(R.id.sensors_analytics_tag_view_webview) == null) {
         var0.setTag(R.id.sensors_analytics_tag_view_webview, new Object());
         addJavascriptInterface(var0, new AppWebViewInterface(SensorsDataAPI.sharedInstance().getContext(), (JSONObject)null, false, var0), "SensorsData_APP_New_H5_Bridge");
      }

   }

   public static void showChannelDebugActiveDialog(Activity var0) {
      SensorsDataDialogUtils.showDialog(var0, "成功开启调试模式", "此模式下不需要卸载 App，点击“激活”按钮可反复触发激活", "激活", new DialogInterface.OnClickListener(var0) {
         final Activity val$activity;

         {
            this.val$activity = var1;
         }

         public void onClick(DialogInterface var1, int var2) {
            SensorsDataAPI.sharedInstance().trackChannelDebugInstallation();
            SensorsDataAutoTrackHelper.showChannelDebugActiveDialog(this.val$activity);
         }
      }, "取消", (DialogInterface.OnClickListener)null).show();
   }

   public static void track(String var0, String var1) {
      Exception var10000;
      label50: {
         boolean var10001;
         try {
            if (TextUtils.isEmpty(var0)) {
               return;
            }
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label50;
         }

         Object var4 = null;

         boolean var2;
         try {
            var2 = TextUtils.isEmpty(var1);
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label50;
         }

         JSONObject var3 = (JSONObject)var4;
         if (!var2) {
            try {
               var3 = new JSONObject(var1);
            } catch (Exception var7) {
               Exception var11 = var7;

               try {
                  SALog.printStackTrace(var11);
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label50;
               }

               var3 = (JSONObject)var4;
            }
         }

         try {
            SensorsDataAPI.sharedInstance().trackInternal(var0, var3);
            return;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var10 = var10000;
      SALog.printStackTrace(var10);
   }

   public static void trackDialog(DialogInterface var0, int var1) {
      Exception var10000;
      Exception var46;
      label320: {
         boolean var10001;
         try {
            if (!SensorsDataAPI.sharedInstance().isAutoTrackEnabled()) {
               return;
            }
         } catch (Exception var41) {
            var10000 = var41;
            var10001 = false;
            break label320;
         }

         try {
            if (SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK)) {
               return;
            }
         } catch (Exception var44) {
            var10000 = var44;
            var10001 = false;
            break label320;
         }

         boolean var2;
         try {
            var2 = var0 instanceof Dialog;
         } catch (Exception var40) {
            var10000 = var40;
            var10001 = false;
            break label320;
         }

         Object var6 = null;
         Dialog var5;
         if (var2) {
            try {
               var5 = (Dialog)var0;
            } catch (Exception var39) {
               var10000 = var39;
               var10001 = false;
               break label320;
            }
         } else {
            var5 = null;
         }

         if (var5 == null) {
            return;
         }

         try {
            if (isDeBounceTrack(var5)) {
               return;
            }
         } catch (Exception var43) {
            var10000 = var43;
            var10001 = false;
            break label320;
         }

         Activity var45;
         try {
            var45 = AopUtil.getActivityFromContext(var5.getContext(), (View)null);
         } catch (Exception var38) {
            var10000 = var38;
            var10001 = false;
            break label320;
         }

         Activity var4 = var45;
         if (var45 == null) {
            try {
               var4 = var5.getOwnerActivity();
            } catch (Exception var37) {
               var10000 = var37;
               var10001 = false;
               break label320;
            }
         }

         if (var4 != null) {
            try {
               if (SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(var4.getClass())) {
                  return;
               }
            } catch (Exception var36) {
               var10000 = var36;
               var10001 = false;
               break label320;
            }
         }

         try {
            if (AopUtil.isViewIgnored(Dialog.class)) {
               return;
            }
         } catch (Exception var42) {
            var10000 = var42;
            var10001 = false;
            break label320;
         }

         JSONObject var7;
         try {
            var7 = new JSONObject();
         } catch (Exception var35) {
            var10000 = var35;
            var10001 = false;
            break label320;
         }

         try {
            if (var5.getWindow() != null) {
               String var47 = (String)var5.getWindow().getDecorView().getTag(R.id.sensors_analytics_tag_view_id);
               if (!TextUtils.isEmpty(var47)) {
                  var7.put("$element_id", var47);
               }
            }
         } catch (Exception var34) {
            var46 = var34;

            try {
               SALog.printStackTrace(var46);
            } catch (Exception var33) {
               var10000 = var33;
               var10001 = false;
               break label320;
            }
         }

         if (var4 != null) {
            try {
               SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(var4), var7);
            } catch (Exception var32) {
               var10000 = var32;
               var10001 = false;
               break label320;
            }
         }

         try {
            VisualUtil.mergeRnScreenNameAndTitle(var7);
            var7.put("$element_type", "Dialog");
         } catch (Exception var31) {
            var10000 = var31;
            var10001 = false;
            break label320;
         }

         Class var48;
         try {
            var48 = Class.forName("androidx.appcompat.app.AlertDialog");
         } catch (Exception var9) {
            var48 = null;
         }

         Class var3;
         try {
            var3 = Class.forName("androidx.appcompat.app.AlertDialog");
         } catch (Exception var8) {
            var3 = null;
         }

         if (var48 == null && var3 == null) {
            return;
         }

         if (var48 == null) {
            var48 = var3;
         }

         try {
            var2 = var5 instanceof AlertDialog;
         } catch (Exception var30) {
            var10000 = var30;
            var10001 = false;
            break label320;
         }

         Object var50;
         View var51;
         ListView var54;
         if (var2) {
            AlertDialog var49;
            Button var53;
            try {
               var49 = (AlertDialog)var5;
               var53 = var49.getButton(var1);
            } catch (Exception var19) {
               var10000 = var19;
               var10001 = false;
               break label320;
            }

            if (var53 != null) {
               try {
                  if (!TextUtils.isEmpty(var53.getText())) {
                     var7.put("$element_content", var53.getText());
                  }
               } catch (Exception var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label320;
               }

               try {
                  AopUtil.addViewPathProperties(var4, var53, var7);
               } catch (Exception var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label320;
               }
            } else {
               try {
                  var54 = var49.getListView();
               } catch (Exception var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label320;
               }

               if (var54 != null) {
                  try {
                     var50 = var54.getAdapter().getItem(var1);
                  } catch (Exception var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label320;
                  }

                  if (var50 != null) {
                     try {
                        if (var50 instanceof String) {
                           var7.put("$element_content", var50);
                        }
                     } catch (Exception var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label320;
                     }
                  }

                  try {
                     var51 = var54.getChildAt(var1);
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label320;
                  }

                  if (var51 != null) {
                     try {
                        AopUtil.addViewPathProperties(var4, var51, var7);
                     } catch (Exception var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label320;
                     }
                  }
               }
            }
         } else {
            try {
               var2 = var48.isInstance(var5);
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label320;
            }

            if (var2) {
               Button var52;
               label252: {
                  label317: {
                     Method var55;
                     try {
                        var55 = var5.getClass().getMethod("getButton", Integer.TYPE);
                     } catch (Exception var29) {
                        var10001 = false;
                        break label317;
                     }

                     var52 = (Button)var6;
                     if (var55 == null) {
                        break label252;
                     }

                     try {
                        var52 = (Button)var55.invoke(var5, var1);
                        break label252;
                     } catch (Exception var28) {
                        var10001 = false;
                     }
                  }

                  var52 = (Button)var6;
               }

               if (var52 != null) {
                  try {
                     if (!TextUtils.isEmpty(var52.getText())) {
                        var7.put("$element_content", var52.getText());
                     }
                  } catch (Exception var21) {
                     var10000 = var21;
                     var10001 = false;
                     break label320;
                  }

                  try {
                     AopUtil.addViewPathProperties(var4, var52, var7);
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label320;
                  }
               } else {
                  label319: {
                     Method var56;
                     try {
                        var56 = var5.getClass().getMethod("getListView");
                     } catch (Exception var27) {
                        var10001 = false;
                        break label319;
                     }

                     if (var56 != null) {
                        label321: {
                           try {
                              var54 = (ListView)var56.invoke(var5);
                           } catch (Exception var26) {
                              var10001 = false;
                              break label321;
                           }

                           if (var54 != null) {
                              label322: {
                                 try {
                                    var50 = var54.getAdapter().getItem(var1);
                                 } catch (Exception var25) {
                                    var10001 = false;
                                    break label322;
                                 }

                                 if (var50 != null) {
                                    try {
                                       if (var50 instanceof String) {
                                          var7.put("$element_content", var50);
                                       }
                                    } catch (Exception var24) {
                                       var10001 = false;
                                       break label322;
                                    }
                                 }

                                 try {
                                    var51 = var54.getChildAt(var1);
                                 } catch (Exception var23) {
                                    var10001 = false;
                                    break label322;
                                 }

                                 if (var51 != null) {
                                    try {
                                       AopUtil.addViewPathProperties(var4, var51, var7);
                                    } catch (Exception var22) {
                                       var10001 = false;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         try {
            SensorsDataAPI.sharedInstance().trackAutoEvent("$AppClick", var7);
            return;
         } catch (Exception var10) {
            var10000 = var10;
            var10001 = false;
         }
      }

      var46 = var10000;
      SALog.printStackTrace(var46);
   }

   public static void trackDrawerClosed(View var0) {
      if (var0 != null) {
         try {
            JSONObject var1 = new JSONObject();
            var1.put("$element_content", "Close");
            SensorsDataAPI.sharedInstance().setViewProperties(var0, var1);
            trackViewOnClick(var0);
         } catch (Exception var2) {
            SALog.printStackTrace(var2);
         }

      }
   }

   public static void trackDrawerOpened(View var0) {
      if (var0 != null) {
         try {
            JSONObject var1 = new JSONObject();
            var1.put("$element_content", "Open");
            SensorsDataAPI.sharedInstance().setViewProperties(var0, var1);
            trackViewOnClick(var0);
         } catch (Exception var2) {
            SALog.printStackTrace(var2);
         }

      }
   }

   public static void trackExpandableListViewOnChildClick(ExpandableListView var0, View var1, int var2, int var3) {
      if (var0 != null && var1 != null) {
         Exception var10000;
         Exception var43;
         label273: {
            boolean var10001;
            try {
               if (!SensorsDataAPI.sharedInstance().isAutoTrackEnabled()) {
                  return;
               }
            } catch (Exception var38) {
               var10000 = var38;
               var10001 = false;
               break label273;
            }

            try {
               if (SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK)) {
                  return;
               }
            } catch (Exception var41) {
               var10000 = var41;
               var10001 = false;
               break label273;
            }

            Context var5;
            try {
               var5 = var0.getContext();
            } catch (Exception var37) {
               var10000 = var37;
               var10001 = false;
               break label273;
            }

            if (var5 == null) {
               return;
            }

            Activity var9;
            try {
               var9 = AopUtil.getActivityFromContext(var5, var0);
            } catch (Exception var36) {
               var10000 = var36;
               var10001 = false;
               break label273;
            }

            if (var9 != null) {
               try {
                  if (SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(var9.getClass())) {
                     return;
                  }
               } catch (Exception var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label273;
               }
            }

            Object var8;
            try {
               var8 = AopUtil.getFragmentFromView(var0, var9);
            } catch (Exception var34) {
               var10000 = var34;
               var10001 = false;
               break label273;
            }

            if (var8 != null) {
               try {
                  if (SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(var8.getClass())) {
                     return;
                  }
               } catch (Exception var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label273;
               }
            }

            try {
               if (AopUtil.isViewIgnored(ExpandableListView.class)) {
                  return;
               }
            } catch (Exception var40) {
               var10000 = var40;
               var10001 = false;
               break label273;
            }

            try {
               if (AopUtil.isViewIgnored((View)var0)) {
                  return;
               }
            } catch (Exception var32) {
               var10000 = var32;
               var10001 = false;
               break label273;
            }

            try {
               if (AopUtil.isViewIgnored(var1)) {
                  return;
               }
            } catch (Exception var39) {
               var10000 = var39;
               var10001 = false;
               break label273;
            }

            JSONObject var45;
            try {
               var45 = (JSONObject)var1.getTag(R.id.sensors_analytics_tag_view_properties);
            } catch (Exception var31) {
               var10000 = var31;
               var10001 = false;
               break label273;
            }

            JSONObject var6 = var45;
            if (var45 == null) {
               try {
                  var6 = new JSONObject();
               } catch (Exception var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label273;
               }
            }

            ExpandableListAdapter var46;
            try {
               var46 = var0.getExpandableListAdapter();
            } catch (Exception var29) {
               var10000 = var29;
               var10001 = false;
               break label273;
            }

            if (var46 != null) {
               label219: {
                  try {
                     if (!(var46 instanceof SensorsExpandableListViewItemTrackProperties)) {
                        break label219;
                     }

                     var45 = ((SensorsExpandableListViewItemTrackProperties)var46).getSensorsChildItemTrackProperties(var2, var3);
                  } catch (Exception var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label273;
                  }

                  if (var45 != null) {
                     try {
                        AopUtil.mergeJSONObject(var45, var6);
                     } catch (Exception var27) {
                        var10000 = var27;
                        var10001 = false;
                        break label273;
                     }
                  }
               }
            }

            try {
               AopUtil.addViewPathProperties(var9, var1, var6);
            } catch (Exception var26) {
               var10000 = var26;
               var10001 = false;
               break label273;
            }

            if (var9 != null) {
               try {
                  SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(var9), var6);
               } catch (Exception var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label273;
               }
            }

            String var42;
            try {
               var42 = AopUtil.getViewId(var0);
               if (!TextUtils.isEmpty(var42)) {
                  var6.put("$element_id", var42);
               }
            } catch (Exception var24) {
               var10000 = var24;
               var10001 = false;
               break label273;
            }

            try {
               var6.put("$element_type", "ExpandableListView");
            } catch (Exception var23) {
               var10000 = var23;
               var10001 = false;
               break label273;
            }

            var0 = null;

            boolean var4;
            try {
               var4 = var1 instanceof ViewGroup;
            } catch (Exception var22) {
               var10000 = var22;
               var10001 = false;
               break label273;
            }

            if (var4) {
               label274: {
                  String var47 = var0;

                  label275: {
                     StringBuilder var7;
                     try {
                        var7 = new StringBuilder;
                     } catch (Exception var21) {
                        var10000 = var21;
                        var10001 = false;
                        break label275;
                     }

                     var47 = var0;

                     try {
                        var7.<init>();
                     } catch (Exception var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label275;
                     }

                     var47 = var0;

                     String var48;
                     try {
                        var48 = AopUtil.traverseView(var7, (ViewGroup)var1);
                     } catch (Exception var19) {
                        var10000 = var19;
                        var10001 = false;
                        break label275;
                     }

                     var47 = var48;
                     var42 = var48;

                     try {
                        if (TextUtils.isEmpty(var48)) {
                           break label274;
                        }
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label275;
                     }

                     var47 = var48;

                     try {
                        var42 = var48.substring(0, var48.length() - 1);
                        break label274;
                     } catch (Exception var17) {
                        var10000 = var17;
                        var10001 = false;
                     }
                  }

                  var43 = var10000;

                  try {
                     SALog.printStackTrace(var43);
                  } catch (Exception var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label273;
                  }

                  var42 = var47;
               }
            } else {
               try {
                  var42 = AopUtil.getViewText(var1);
               } catch (Exception var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label273;
               }
            }

            try {
               if (!TextUtils.isEmpty(var42)) {
                  var6.put("$element_content", var42);
               }
            } catch (Exception var14) {
               var10000 = var14;
               var10001 = false;
               break label273;
            }

            if (var8 != null) {
               try {
                  AopUtil.getScreenNameAndTitleFromFragment(var6, var8, var9);
               } catch (Exception var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label273;
               }
            }

            JSONObject var44;
            try {
               var44 = (JSONObject)var1.getTag(R.id.sensors_analytics_tag_view_properties);
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label273;
            }

            if (var44 != null) {
               try {
                  AopUtil.mergeJSONObject(var44, var6);
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label273;
               }
            }

            try {
               SensorsDataAPI.sharedInstance().trackAutoEvent("$AppClick", var6);
               return;
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
            }
         }

         var43 = var10000;
         SALog.printStackTrace(var43);
      }

   }

   public static void trackExpandableListViewOnGroupClick(ExpandableListView param0, View param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   private static void trackFragmentAppViewScreen(Object var0) {
      Exception var10000;
      label68: {
         boolean var10001;
         try {
            if (SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN)) {
               return;
            }
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label68;
         }

         try {
            if (!SensorsDataAPI.sharedInstance().isTrackFragmentAppViewScreenEnabled()) {
               return;
            }
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label68;
         }

         try {
            if ("com.bumptech.glide.manager.SupportRequestManagerFragment".equals(var0.getClass().getCanonicalName())) {
               return;
            }
         } catch (Exception var9) {
            var10000 = var9;
            var10001 = false;
            break label68;
         }

         try {
            if (!SensorsDataAPI.sharedInstance().isFragmentAutoTrackAppViewScreen(var0.getClass())) {
               return;
            }
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label68;
         }

         JSONObject var1;
         label50: {
            JSONObject var2;
            try {
               var1 = new JSONObject();
               AopUtil.getScreenNameAndTitleFromFragment(var1, var0, (Activity)null);
               AppStateManager.getInstance().setFragmentScreenName(var0, var1.optString("$screen_name"));
               if (!(var0 instanceof ScreenAutoTracker)) {
                  break label50;
               }

               var2 = ((ScreenAutoTracker)var0).getTrackProperties();
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label68;
            }

            if (var2 != null) {
               try {
                  SensorsDataUtils.mergeJSONObject(var2, var1);
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
                  break label68;
               }
            }
         }

         try {
            var1 = SADataHelper.appendLibMethodAutoTrack(var1);
            SensorsDataAPI.sharedInstance().trackViewScreen(SensorsDataUtils.getScreenUrl(var0), var1);
            return;
         } catch (Exception var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      Exception var10 = var10000;
      SALog.printStackTrace(var10);
   }

   public static void trackFragmentResume(Object var0) {
      if (!SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN)) {
         if (SensorsDataAPI.sharedInstance().isTrackFragmentAppViewScreenEnabled()) {
            if (isFragment(var0)) {
               Method var1;
               boolean var10001;
               try {
                  var1 = var0.getClass().getMethod("getParentFragment");
               } catch (Exception var5) {
                  var10001 = false;
                  return;
               }

               if (var1 != null) {
                  Object var6;
                  try {
                     var6 = var1.invoke(var0);
                  } catch (Exception var4) {
                     var10001 = false;
                     return;
                  }

                  if (var6 == null) {
                     try {
                        if (!fragmentIsHidden(var0) && fragmentGetUserVisibleHint(var0)) {
                           trackFragmentAppViewScreen(var0);
                        }
                     } catch (Exception var2) {
                        var10001 = false;
                     }
                  } else {
                     try {
                        if (!fragmentIsHidden(var0) && fragmentGetUserVisibleHint(var0) && !fragmentIsHidden(var6) && fragmentGetUserVisibleHint(var6)) {
                           trackFragmentAppViewScreen(var0);
                        }
                     } catch (Exception var3) {
                        var10001 = false;
                     }
                  }
               }

            }
         }
      }
   }

   public static void trackFragmentSetUserVisibleHint(Object var0, boolean var1) {
      if (!SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN)) {
         if (SensorsDataAPI.sharedInstance().isTrackFragmentAppViewScreenEnabled()) {
            if (isFragment(var0)) {
               Object var3 = null;

               Object var2;
               label54: {
                  label63: {
                     boolean var10001;
                     Method var4;
                     try {
                        var4 = var0.getClass().getMethod("getParentFragment");
                     } catch (Exception var6) {
                        var10001 = false;
                        break label63;
                     }

                     var2 = var3;
                     if (var4 == null) {
                        break label54;
                     }

                     try {
                        var2 = var4.invoke(var0);
                        break label54;
                     } catch (Exception var5) {
                        var10001 = false;
                     }
                  }

                  var2 = var3;
               }

               if (var2 == null) {
                  if (var1 && fragmentIsResumed(var0) && !fragmentIsHidden(var0)) {
                     trackFragmentAppViewScreen(var0);
                  }
               } else if (var1 && fragmentGetUserVisibleHint(var2) && fragmentIsResumed(var0) && fragmentIsResumed(var2) && !fragmentIsHidden(var0) && !fragmentIsHidden(var2)) {
                  trackFragmentAppViewScreen(var0);
               }

            }
         }
      }
   }

   public static void trackListView(AdapterView<?> param0, View param1, int param2) {
      // $FF: Couldn't be decompiled
   }

   public static void trackMenuItem(MenuItem var0) {
      trackMenuItem((Object)null, var0);
   }

   public static void trackMenuItem(Object var0, MenuItem var1) {
      try {
         ExecutorService var2 = ThreadUtils.getSinglePool();
         Runnable var3 = new Runnable(var1, var0) {
            final MenuItem val$menuItem;
            final Object val$object;

            {
               this.val$menuItem = var1;
               this.val$object = var2;
            }

            public void run() {
               Exception var10000;
               Exception var29;
               label193: {
                  boolean var10001;
                  try {
                     if (this.val$menuItem == null) {
                        return;
                     }
                  } catch (Exception var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label193;
                  }

                  try {
                     if (!SensorsDataAPI.sharedInstance().isAutoTrackEnabled()) {
                        return;
                     }
                  } catch (Exception var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label193;
                  }

                  try {
                     if (SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK)) {
                        return;
                     }
                  } catch (Exception var27) {
                     var10000 = var27;
                     var10001 = false;
                     break label193;
                  }

                  try {
                     if (AopUtil.isViewIgnored(MenuItem.class)) {
                        return;
                     }
                  } catch (Exception var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label193;
                  }

                  try {
                     if (SensorsDataAutoTrackHelper.isDeBounceTrack(this.val$menuItem)) {
                        return;
                     }
                  } catch (Exception var26) {
                     var10000 = var26;
                     var10001 = false;
                     break label193;
                  }

                  Object var2;
                  try {
                     var2 = this.val$object;
                  } catch (Exception var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label193;
                  }

                  Object var5;
                  Context var28;
                  label196: {
                     var5 = null;
                     if (var2 != null) {
                        try {
                           if (var2 instanceof Context) {
                              var28 = (Context)var2;
                              break label196;
                           }
                        } catch (Exception var21) {
                           var10000 = var21;
                           var10001 = false;
                           break label193;
                        }
                     }

                     var28 = null;
                  }

                  View var6;
                  try {
                     var6 = WindowHelper.getClickView(this.val$menuItem);
                  } catch (Exception var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label193;
                  }

                  Context var3 = var28;
                  if (var28 == null) {
                     var3 = var28;
                     if (var6 != null) {
                        try {
                           var3 = var6.getContext();
                        } catch (Exception var19) {
                           var10000 = var19;
                           var10001 = false;
                           break label193;
                        }
                     }
                  }

                  Activity var4;
                  if (var3 != null) {
                     try {
                        var4 = AopUtil.getActivityFromContext(var3, (View)null);
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label193;
                     }
                  } else {
                     var4 = null;
                  }

                  if (var4 != null) {
                     boolean var1;
                     try {
                        var1 = SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(var4.getClass());
                     } catch (Exception var17) {
                        var10000 = var17;
                        var10001 = false;
                        break label193;
                     }

                     if (var1) {
                        return;
                     }
                  }

                  String var30;
                  label139: {
                     if (var3 != null) {
                        try {
                           var30 = var3.getResources().getResourceEntryName(this.val$menuItem.getItemId());
                           break label139;
                        } catch (Exception var16) {
                           var29 = var16;

                           try {
                              SALog.printStackTrace(var29);
                           } catch (Exception var15) {
                              var10000 = var15;
                              var10001 = false;
                              break label193;
                           }
                        }
                     }

                     var30 = null;
                  }

                  JSONObject var7;
                  try {
                     var7 = new JSONObject();
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label193;
                  }

                  if (var4 != null) {
                     try {
                        SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(var4), var7);
                     } catch (Exception var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label193;
                     }
                  }

                  try {
                     if (!TextUtils.isEmpty(var30)) {
                        var7.put("$element_id", var30);
                     }
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label193;
                  }

                  var30 = (String)var5;

                  try {
                     if (!TextUtils.isEmpty(this.val$menuItem.getTitle())) {
                        var30 = this.val$menuItem.getTitle().toString();
                     }
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label193;
                  }

                  String var31 = var30;
                  if (var6 != null) {
                     var31 = var30;

                     try {
                        if (TextUtils.isEmpty(var30)) {
                           var31 = ViewUtil.getViewContentAndType(var6).getViewContent();
                        }
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label193;
                     }

                     try {
                        AopUtil.addViewPathProperties(var4, var6, var7);
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label193;
                     }
                  }

                  try {
                     var7.put("$element_content", var31);
                     var7.put("$element_type", "MenuItem");
                     SensorsDataAPI.sharedInstance().trackAutoEvent("$AppClick", var7);
                     return;
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                  }
               }

               var29 = var10000;
               SALog.printStackTrace(var29);
            }
         };
         var2.execute(var3);
      } catch (Exception var4) {
         SALog.printStackTrace(var4);
      }

   }

   public static void trackOnHiddenChanged(Object var0, boolean var1) {
      if (!SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_VIEW_SCREEN)) {
         if (SensorsDataAPI.sharedInstance().isTrackFragmentAppViewScreenEnabled()) {
            if (isFragment(var0)) {
               Object var3 = null;

               Object var2;
               label54: {
                  label63: {
                     boolean var10001;
                     Method var4;
                     try {
                        var4 = var0.getClass().getMethod("getParentFragment");
                     } catch (Exception var6) {
                        var10001 = false;
                        break label63;
                     }

                     var2 = var3;
                     if (var4 == null) {
                        break label54;
                     }

                     try {
                        var2 = var4.invoke(var0);
                        break label54;
                     } catch (Exception var5) {
                        var10001 = false;
                     }
                  }

                  var2 = var3;
               }

               if (var2 == null) {
                  if (!var1 && fragmentIsResumed(var0) && fragmentGetUserVisibleHint(var0)) {
                     trackFragmentAppViewScreen(var0);
                  }
               } else if (!var1 && !fragmentIsHidden(var2) && fragmentIsResumed(var0) && fragmentIsResumed(var2) && fragmentGetUserVisibleHint(var0) && fragmentGetUserVisibleHint(var2)) {
                  trackFragmentAppViewScreen(var0);
               }

            }
         }
      }
   }

   public static void trackRN(Object var0, int var1, int var2, boolean var3) {
      Exception var10000;
      label144: {
         boolean var10001;
         try {
            if (!SensorsDataAPI.sharedInstance().isReactNativeAutoTrackEnabled()) {
               return;
            }
         } catch (Exception var15) {
            var10000 = var15;
            var10001 = false;
            break label144;
         }

         try {
            if (!SensorsDataAPI.sharedInstance().isAutoTrackEnabled()) {
               return;
            }
         } catch (Exception var14) {
            var10000 = var14;
            var10001 = false;
            break label144;
         }

         try {
            if (SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK)) {
               return;
            }
         } catch (Exception var20) {
            var10000 = var20;
            var10001 = false;
            break label144;
         }

         JSONObject var5;
         try {
            var5 = new JSONObject();
            var5.put("$element_type", "RNView");
         } catch (Exception var13) {
            var10000 = var13;
            var10001 = false;
            break label144;
         }

         if (var0 != null) {
            Method var4;
            try {
               var4 = Class.forName("com.facebook.react.uimanager.NativeViewHierarchyManager").getMethod("resolveView", Integer.TYPE);
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label144;
            }

            if (var4 != null) {
               try {
                  var0 = var4.invoke(var0, var1);
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label144;
               }

               if (var0 != null) {
                  View var21;
                  Activity var24;
                  try {
                     var21 = (View)var0;
                     var24 = AopUtil.getActivityFromContext(var21.getContext(), var21);
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label144;
                  }

                  if (var24 != null) {
                     try {
                        SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(var24), var5);
                        AopUtil.addViewPathProperties(var24, var21, var5);
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label144;
                     }
                  }

                  try {
                     if (var21 instanceof CompoundButton) {
                        return;
                     }
                  } catch (Exception var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label144;
                  }

                  try {
                     var3 = var21 instanceof TextView;
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label144;
                  }

                  if (var3) {
                     try {
                        TextView var25 = (TextView)var21;
                        if (!(var21 instanceof EditText) && !TextUtils.isEmpty(var25.getText())) {
                           var5.put("$element_content", var25.getText().toString());
                        }
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label144;
                     }
                  } else {
                     label139: {
                        String var27;
                        try {
                           if (!(var21 instanceof ViewGroup)) {
                              break label139;
                           }

                           StringBuilder var26 = new StringBuilder();
                           var27 = AopUtil.traverseView(var26, (ViewGroup)var21);
                        } catch (Exception var17) {
                           var10000 = var17;
                           var10001 = false;
                           break label144;
                        }

                        String var22 = var27;

                        try {
                           if (!TextUtils.isEmpty(var27)) {
                              var22 = var27.substring(0, var27.length() - 1);
                           }
                        } catch (Exception var16) {
                           var10000 = var16;
                           var10001 = false;
                           break label144;
                        }

                        try {
                           var5.put("$element_content", var22);
                        } catch (Exception var7) {
                           var10000 = var7;
                           var10001 = false;
                           break label144;
                        }
                     }
                  }
               }
            }
         }

         try {
            SensorsDataAPI.sharedInstance().trackAutoEvent("$AppClick", var5);
            return;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      Exception var23 = var10000;
      SALog.printStackTrace(var23);
   }

   public static void trackRadioGroup(RadioGroup var0, int var1) {
      if (var0 != null) {
         Exception var10000;
         label198: {
            View var6;
            boolean var10001;
            try {
               var6 = var0.findViewById(var1);
            } catch (Exception var26) {
               var10000 = var26;
               var10001 = false;
               break label198;
            }

            if (var6 == null) {
               return;
            }

            try {
               if (!var6.isPressed()) {
                  return;
               }
            } catch (Exception var25) {
               var10000 = var25;
               var10001 = false;
               break label198;
            }

            try {
               if (!SensorsDataAPI.sharedInstance().isAutoTrackEnabled()) {
                  return;
               }
            } catch (Exception var24) {
               var10000 = var24;
               var10001 = false;
               break label198;
            }

            try {
               if (SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK)) {
                  return;
               }
            } catch (Exception var28) {
               var10000 = var28;
               var10001 = false;
               break label198;
            }

            Context var2;
            try {
               var2 = var0.getContext();
            } catch (Exception var23) {
               var10000 = var23;
               var10001 = false;
               break label198;
            }

            if (var2 == null) {
               return;
            }

            Activity var4;
            try {
               var4 = AopUtil.getActivityFromContext(var2, var0);
            } catch (Exception var22) {
               var10000 = var22;
               var10001 = false;
               break label198;
            }

            if (var4 != null) {
               try {
                  if (SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(var4.getClass())) {
                     return;
                  }
               } catch (Exception var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label198;
               }
            }

            Object var5;
            try {
               var5 = AopUtil.getFragmentFromView(var0, var4);
            } catch (Exception var20) {
               var10000 = var20;
               var10001 = false;
               break label198;
            }

            if (var5 != null) {
               try {
                  if (SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(var5.getClass())) {
                     return;
                  }
               } catch (Exception var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label198;
               }
            }

            try {
               if (AopUtil.isViewIgnored((View)var0)) {
                  return;
               }
            } catch (Exception var27) {
               var10000 = var27;
               var10001 = false;
               break label198;
            }

            JSONObject var3;
            String var31;
            try {
               var3 = new JSONObject();
               var31 = AopUtil.getViewId(var0);
               if (!TextUtils.isEmpty(var31)) {
                  var3.put("$element_id", var31);
               }
            } catch (Exception var18) {
               var10000 = var18;
               var10001 = false;
               break label198;
            }

            if (var4 != null) {
               try {
                  SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(var4), var3);
               } catch (Exception var17) {
                  var10000 = var17;
                  var10001 = false;
                  break label198;
               }
            }

            var31 = "RadioButton";
            if (var6 != null) {
               try {
                  var31 = AopUtil.getViewType(var6.getClass().getCanonicalName(), "RadioButton");
               } catch (Exception var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label198;
               }
            }

            try {
               var3.put("$element_type", var31);
               var1 = var0.getCheckedRadioButtonId();
            } catch (Exception var15) {
               var10000 = var15;
               var10001 = false;
               break label198;
            }

            if (var4 != null) {
               label199: {
                  label200: {
                     RadioButton var33;
                     try {
                        var33 = (RadioButton)var4.findViewById(var1);
                     } catch (Exception var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label200;
                     }

                     if (var33 == null) {
                        break label199;
                     }

                     try {
                        if (!TextUtils.isEmpty(var33.getText())) {
                           var31 = var33.getText().toString();
                           if (!TextUtils.isEmpty(var31)) {
                              var3.put("$element_content", var31);
                           }
                        }
                     } catch (Exception var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label200;
                     }

                     try {
                        AopUtil.addViewPathProperties(var4, var33, var3);
                        break label199;
                     } catch (Exception var12) {
                        var10000 = var12;
                        var10001 = false;
                     }
                  }

                  Exception var32 = var10000;

                  try {
                     SALog.printStackTrace(var32);
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label198;
                  }
               }
            }

            if (var5 != null) {
               try {
                  AopUtil.getScreenNameAndTitleFromFragment(var3, var5, var4);
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label198;
               }
            }

            JSONObject var29;
            try {
               var29 = (JSONObject)var0.getTag(R.id.sensors_analytics_tag_view_properties);
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label198;
            }

            if (var29 != null) {
               try {
                  AopUtil.mergeJSONObject(var29, var3);
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label198;
               }
            }

            try {
               SensorsDataAPI.sharedInstance().trackAutoEvent("$AppClick", var3);
               return;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         Exception var30 = var10000;
         SALog.printStackTrace(var30);
      }
   }

   public static void trackTabHost(String var0) {
      Exception var10000;
      label144: {
         boolean var10001;
         try {
            if (!SensorsDataAPI.sharedInstance().isAutoTrackEnabled()) {
               return;
            }
         } catch (Exception var16) {
            var10000 = var16;
            var10001 = false;
            break label144;
         }

         try {
            if (SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK)) {
               return;
            }
         } catch (Exception var15) {
            var10000 = var15;
            var10001 = false;
            break label144;
         }

         try {
            if (AopUtil.isViewIgnored(TabHost.class)) {
               return;
            }
         } catch (Exception var19) {
            var10000 = var19;
            var10001 = false;
            break label144;
         }

         JSONObject var3;
         View var4;
         try {
            var3 = new JSONObject();
            var4 = WindowHelper.getClickView(var0);
         } catch (Exception var14) {
            var10000 = var14;
            var10001 = false;
            break label144;
         }

         String var1 = null;
         Object var2 = null;
         if (var4 != null) {
            Context var5;
            try {
               var5 = var4.getContext();
            } catch (Exception var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            if (var5 == null) {
               return;
            }

            Activity var21 = (Activity)var2;

            try {
               if (var5 instanceof Activity) {
                  var21 = (Activity)var5;
               }
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label144;
            }

            if (var21 != null) {
               try {
                  if (SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(var21.getClass())) {
                     return;
                  }
               } catch (Exception var18) {
                  var10000 = var18;
                  var10001 = false;
                  break label144;
               }

               try {
                  SensorsDataUtils.mergeJSONObject(AopUtil.buildTitleAndScreenName(var21), var3);
                  var2 = AopUtil.getFragmentFromView(var4, var21);
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label144;
               }

               if (var2 != null) {
                  try {
                     if (SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(var2.getClass())) {
                        return;
                     }
                  } catch (Exception var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label144;
                  }

                  try {
                     AopUtil.getScreenNameAndTitleFromFragment(var3, var2, var21);
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label144;
                  }
               }

               try {
                  AopUtil.addViewPathProperties(var21, var4, var3);
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label144;
               }
            }

            try {
               var1 = ViewUtil.getViewContentAndType(var4).getViewContent();
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label144;
            }
         }

         label80: {
            try {
               if (TextUtils.isEmpty(var1)) {
                  break label80;
               }
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
               break label144;
            }

            var0 = var1;
         }

         try {
            var3.put("$element_content", var0);
            var3.put("$element_type", "TabHost");
            SensorsDataAPI.sharedInstance().trackAutoEvent("$AppClick", var3);
            return;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      Exception var20 = var10000;
      SALog.printStackTrace(var20);
   }

   public static void trackTabLayoutSelected(Object param0, Object param1) {
      // $FF: Couldn't be decompiled
   }

   public static void trackViewOnClick(View var0) {
      if (var0 != null) {
         trackViewOnClick(var0, var0.isPressed());
      }
   }

   public static void trackViewOnClick(View var0, boolean var1) {
      if (var0 != null) {
         Exception var10000;
         label87: {
            boolean var10001;
            try {
               if (!SensorsDataAPI.sharedInstance().isAutoTrackEnabled()) {
                  return;
               }
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label87;
            }

            try {
               if (SensorsDataAPI.sharedInstance().isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType.APP_CLICK)) {
                  return;
               }
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label87;
            }

            Activity var2;
            try {
               var2 = AopUtil.getActivityFromContext(var0.getContext(), var0);
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label87;
            }

            if (var2 != null) {
               try {
                  if (SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(var2.getClass())) {
                     return;
                  }
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label87;
               }
            }

            Object var13;
            try {
               var13 = AopUtil.getFragmentFromView(var0, var2);
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label87;
            }

            if (var13 != null) {
               try {
                  if (SensorsDataAPI.sharedInstance().isActivityAutoTrackAppClickIgnored(var13.getClass())) {
                     return;
                  }
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label87;
               }
            }

            try {
               if (AopUtil.isViewIgnored(var0)) {
                  return;
               }
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label87;
            }

            try {
               if (SensorsDataUtils.isDoubleClick(var0)) {
                  return;
               }
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label87;
            }

            try {
               JSONObject var14 = new JSONObject();
               if (AopUtil.injectClickInfo(var0, var14, var1)) {
                  SensorsDataAPI.sharedInstance().trackAutoEvent("$AppClick", var14);
               }

               return;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         Exception var12 = var10000;
         SALog.printStackTrace(var12);
      }
   }

   private static void traverseView(String var0, ViewGroup var1) {
      Exception var10000;
      label55: {
         boolean var10001;
         try {
            if (TextUtils.isEmpty(var0)) {
               return;
            }
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label55;
         }

         if (var1 == null) {
            return;
         }

         int var3;
         try {
            var3 = var1.getChildCount();
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label55;
         }

         int var2 = 0;

         while(true) {
            if (var2 >= var3) {
               return;
            }

            try {
               View var4 = var1.getChildAt(var2);
               var4.setTag(R.id.sensors_analytics_tag_view_fragment_name, var0);
               if (var4 instanceof ViewGroup && !(var4 instanceof ListView) && !(var4 instanceof GridView) && !(var4 instanceof Spinner) && !(var4 instanceof RadioGroup)) {
                  traverseView(var0, (ViewGroup)var4);
               }
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break;
            }

            ++var2;
         }
      }

      Exception var8 = var10000;
      SALog.printStackTrace(var8);
   }
}
