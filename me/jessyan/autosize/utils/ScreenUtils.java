package me.jessyan.autosize.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build.VERSION;
import android.provider.Settings.Global;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

public class ScreenUtils {
   private ScreenUtils() {
      throw new IllegalStateException("you can't instantiate me!");
   }

   public static int getHeightOfNavigationBar(Context var0) {
      return VERSION.SDK_INT >= 17 && Global.getInt(var0.getContentResolver(), "force_fsg_nav_bar", 0) != 0 ? 0 : getRawScreenSize(var0)[1] - getScreenSize(var0)[1];
   }

   public static int[] getRawScreenSize(Context var0) {
      Display var13 = ((WindowManager)var0.getSystemService("window")).getDefaultDisplay();
      DisplayMetrics var5 = new DisplayMetrics();
      var13.getMetrics(var5);
      int var3 = var5.widthPixels;
      int var4 = var5.heightPixels;
      int var2 = var4;
      int var1 = var3;
      boolean var10001;
      if (VERSION.SDK_INT >= 14) {
         var2 = var4;
         var1 = var3;
         if (VERSION.SDK_INT < 17) {
            label81: {
               var1 = var3;

               label74: {
                  label82: {
                     try {
                        var3 = (Integer)Display.class.getMethod("getRawWidth").invoke(var13);
                     } catch (Exception var12) {
                        var10001 = false;
                        break label82;
                     }

                     var1 = var3;

                     try {
                        var2 = (Integer)Display.class.getMethod("getRawHeight").invoke(var13);
                        break label74;
                     } catch (Exception var11) {
                        var10001 = false;
                     }
                  }

                  var2 = var4;
                  break label81;
               }

               var1 = var3;
            }
         }
      }

      var4 = var2;
      var3 = var1;
      if (VERSION.SDK_INT >= 17) {
         var3 = var1;

         label88: {
            label84: {
               Point var14;
               try {
                  var14 = new Point;
               } catch (Exception var10) {
                  var10001 = false;
                  break label84;
               }

               var3 = var1;

               try {
                  var14.<init>();
               } catch (Exception var9) {
                  var10001 = false;
                  break label84;
               }

               var3 = var1;

               try {
                  Display.class.getMethod("getRealSize", Point.class).invoke(var13, var14);
               } catch (Exception var8) {
                  var10001 = false;
                  break label84;
               }

               var3 = var1;

               try {
                  var1 = var14.x;
               } catch (Exception var7) {
                  var10001 = false;
                  break label84;
               }

               var3 = var1;

               try {
                  var4 = var14.y;
                  break label88;
               } catch (Exception var6) {
                  var10001 = false;
               }
            }

            var4 = var2;
            return new int[]{var3, var4};
         }

         var3 = var1;
      }

      return new int[]{var3, var4};
   }

   public static int[] getScreenSize(Context var0) {
      Display var2 = ((WindowManager)var0.getSystemService("window")).getDefaultDisplay();
      DisplayMetrics var1 = new DisplayMetrics();
      var2.getMetrics(var1);
      return new int[]{var1.widthPixels, var1.heightPixels};
   }

   public static int getStatusBarHeight() {
      byte var1 = 0;

      Resources.NotFoundException var10000;
      int var0;
      label28: {
         boolean var10001;
         int var2;
         try {
            var2 = Resources.getSystem().getIdentifier("status_bar_height", "dimen", "android");
         } catch (Resources.NotFoundException var5) {
            var10000 = var5;
            var10001 = false;
            break label28;
         }

         var0 = var1;
         if (var2 <= 0) {
            return var0;
         }

         try {
            var0 = Resources.getSystem().getDimensionPixelSize(var2);
            return var0;
         } catch (Resources.NotFoundException var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Resources.NotFoundException var3 = var10000;
      var3.printStackTrace();
      var0 = var1;
      return var0;
   }
}
