package com.sensorsdata.analytics.android.sdk.visual.util;

import android.app.Activity;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AdapterView;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.TextView;
import com.sensorsdata.analytics.android.sdk.AppStateManager;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.util.AopUtil;
import com.sensorsdata.analytics.android.sdk.util.ReflectUtil;
import com.sensorsdata.analytics.android.sdk.util.ViewUtil;
import com.sensorsdata.analytics.android.sdk.visual.model.SnapInfo;
import com.sensorsdata.analytics.android.sdk.visual.snap.Pathfinder;
import org.json.JSONObject;

public class VisualUtil {
   public static int getChildIndex(ViewParent var0, View var1) {
      Exception var10000;
      label63: {
         boolean var10001;
         try {
            if (!(var0 instanceof ViewGroup)) {
               return -1;
            }
         } catch (Exception var13) {
            var10000 = var13;
            var10001 = false;
            break label63;
         }

         String var6;
         ViewGroup var7;
         String var14;
         try {
            var7 = (ViewGroup)var0;
            var14 = AopUtil.getViewId(var1);
            var6 = var1.getClass().getCanonicalName();
         } catch (Exception var12) {
            var10000 = var12;
            var10001 = false;
            break label63;
         }

         int var2 = 0;
         int var3 = 0;

         while(true) {
            label64: {
               View var5;
               try {
                  if (var2 >= var7.getChildCount()) {
                     return -1;
                  }

                  var5 = var7.getChildAt(var2);
                  if (!Pathfinder.hasClassName(var5, var6)) {
                     break label64;
                  }
               } catch (Exception var11) {
                  var10000 = var11;
                  var10001 = false;
                  break;
               }

               String var8;
               try {
                  var8 = AopUtil.getViewId(var5);
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break;
               }

               label42: {
                  if (var14 != null) {
                     boolean var4;
                     try {
                        var4 = var14.equals(var8);
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break;
                     }

                     if (!var4) {
                        break label42;
                     }
                  }

                  if (var5 == var1) {
                     return var3;
                  }
               }

               ++var3;
            }

            ++var2;
         }
      }

      Exception var15 = var10000;
      SALog.printStackTrace(var15);
      return -1;
   }

   public static JSONObject getScreenNameAndTitle(View var0, SnapInfo var1) {
      JSONObject var2 = null;
      if (var0 == null) {
         return null;
      } else {
         Activity var4 = AppStateManager.getInstance().getForegroundActivity();
         if (var4 != null) {
            JSONObject var3 = new JSONObject();
            Object var5 = AopUtil.getFragmentFromView(var0, var4);
            if (var5 != null) {
               AopUtil.getScreenNameAndTitleFromFragment(var3, var5, var4);
               var2 = var3;
               if (!var1.hasFragment) {
                  var1.hasFragment = true;
                  var2 = var3;
               }
            } else {
               var2 = AopUtil.buildTitleAndScreenName(var4);
               mergeRnScreenNameAndTitle(var2);
            }
         }

         return var2;
      }
   }

   public static int getVisibility(View var0) {
      boolean var2 = var0 instanceof Spinner;
      byte var1 = 8;
      if (var2) {
         return 8;
      } else {
         if (ViewUtil.isViewSelfVisible(var0)) {
            var1 = 0;
         }

         return var1;
      }
   }

   public static boolean isForbiddenClick(View var0) {
      if (!ViewUtil.instanceOfWebView(var0) && !(var0 instanceof AdapterView)) {
         if (var0 instanceof TextView) {
            TextView var1 = (TextView)var0;
            if (VERSION.SDK_INT >= 15 && var1.isTextSelectable() && !var1.hasOnClickListeners()) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public static boolean isSupportClick(View var0) {
      ViewParent var1 = var0.getParent();
      return var1 instanceof AdapterView || ViewUtil.instanceOfRecyclerView(var1) || var0 instanceof RatingBar || var0 instanceof SeekBar;
   }

   public static boolean isSupportElementContent(View var0) {
      boolean var1;
      if (!(var0 instanceof SeekBar) && !(var0 instanceof RatingBar) && !(var0 instanceof Switch)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static void mergeRnScreenNameAndTitle(JSONObject var0) {
      try {
         String var1 = (String)ReflectUtil.callStaticMethod(ReflectUtil.getCurrentClass(new String[]{"com.sensorsdata.analytics.utils.RNViewUtils"}), "getVisualizeProperties");
         if (!TextUtils.isEmpty(var1)) {
            JSONObject var2 = new JSONObject(var1);
            var1 = var2.optString("$screen_name");
            String var4 = var2.optString("$title");
            if (var0.has("$screen_name")) {
               var0.put("$screen_name", var1);
            }

            if (var0.has("$title")) {
               var0.put("$title", var4);
            }
         }
      } catch (Exception var3) {
         SALog.printStackTrace(var3);
      }

   }
}
