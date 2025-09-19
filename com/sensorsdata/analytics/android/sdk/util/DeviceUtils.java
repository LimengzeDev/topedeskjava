package com.sensorsdata.analytics.android.sdk.util;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DeviceUtils {
   private static final List<String> sManufacturer = new ArrayList<String>() {
      {
         this.add("HUAWEI");
         this.add("OPPO");
         this.add("vivo");
      }
   };

   public static int[] getDeviceSize(Context var0) {
      int[] var4 = new int[2];

      label54: {
         int var1;
         boolean var10001;
         int var2;
         int var3;
         label55: {
            Display var5;
            Point var6;
            try {
               var5 = ((WindowManager)var0.getSystemService("window")).getDefaultDisplay();
               var3 = var5.getRotation();
               var6 = new Point();
               if (VERSION.SDK_INT >= 17) {
                  var5.getRealSize(var6);
                  var1 = var6.x;
                  var2 = var6.y;
                  break label55;
               }
            } catch (Exception var10) {
               var10001 = false;
               break label54;
            }

            try {
               if (VERSION.SDK_INT >= 13) {
                  var5.getSize(var6);
                  var1 = var6.x;
                  var2 = var6.y;
                  break label55;
               }
            } catch (Exception var9) {
               var10001 = false;
               break label54;
            }

            try {
               var1 = var5.getWidth();
               var2 = var5.getHeight();
            } catch (Exception var8) {
               var10001 = false;
               break label54;
            }
         }

         try {
            var4[0] = getNaturalWidth(var3, var1, var2);
            var4[1] = getNaturalHeight(var3, var1, var2);
            return var4;
         } catch (Exception var7) {
            var10001 = false;
         }
      }

      if (var0.getResources() != null) {
         DisplayMetrics var11 = var0.getResources().getDisplayMetrics();
         var4[0] = var11.widthPixels;
         var4[1] = var11.heightPixels;
      }

      return var4;
   }

   public static String getManufacturer() {
      String var1;
      if (Build.MANUFACTURER == null) {
         var1 = "UNKNOWN";
      } else {
         var1 = Build.MANUFACTURER.trim();
      }

      Exception var10000;
      label33: {
         boolean var10001;
         Iterator var2;
         try {
            if (TextUtils.isEmpty(var1)) {
               return var1;
            }

            var2 = sManufacturer.iterator();
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
            break label33;
         }

         while(true) {
            boolean var0;
            String var3;
            try {
               if (!var2.hasNext()) {
                  return var1;
               }

               var3 = (String)var2.next();
               var0 = var3.equalsIgnoreCase(var1);
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break;
            }

            if (var0) {
               return var3;
            }
         }
      }

      Exception var6 = var10000;
      SALog.printStackTrace(var6);
      return var1;
   }

   public static String getModel() {
      String var0;
      if (TextUtils.isEmpty(Build.MODEL)) {
         var0 = "UNKNOWN";
      } else {
         var0 = Build.MODEL.trim();
      }

      return var0;
   }

   private static int getNaturalHeight(int var0, int var1, int var2) {
      if (var0 == 0 || var0 == 2) {
         var1 = var2;
      }

      return var1;
   }

   private static int getNaturalWidth(int var0, int var1, int var2) {
      int var3 = var1;
      if (var0 != 0) {
         if (var0 == 2) {
            var3 = var1;
         } else {
            var3 = var2;
         }
      }

      return var3;
   }

   public static String getOS() {
      String var0;
      if (VERSION.RELEASE == null) {
         var0 = "UNKNOWN";
      } else {
         var0 = VERSION.RELEASE;
      }

      return var0;
   }
}
