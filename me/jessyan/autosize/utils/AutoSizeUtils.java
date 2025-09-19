package me.jessyan.autosize.utils;

import android.app.Application;
import android.content.Context;
import android.util.TypedValue;
import java.lang.reflect.InvocationTargetException;

public class AutoSizeUtils {
   private AutoSizeUtils() {
      throw new IllegalStateException("you can't instantiate me!");
   }

   public static int dp2px(Context var0, float var1) {
      return (int)(TypedValue.applyDimension(1, var1, var0.getResources().getDisplayMetrics()) + 0.5F);
   }

   public static Application getApplicationByReflect() {
      NoSuchMethodException var22;
      label65: {
         IllegalAccessException var21;
         label66: {
            InvocationTargetException var20;
            label67: {
               ClassNotFoundException var10000;
               label49: {
                  Object var14;
                  boolean var10001;
                  try {
                     Class var0 = Class.forName("android.app.ActivityThread");
                     Object var1 = var0.getMethod("currentActivityThread").invoke((Object)null);
                     var14 = var0.getMethod("getApplication").invoke(var1);
                  } catch (NoSuchMethodException var10) {
                     var22 = var10;
                     var10001 = false;
                     break label65;
                  } catch (IllegalAccessException var11) {
                     var21 = var11;
                     var10001 = false;
                     break label66;
                  } catch (InvocationTargetException var12) {
                     var20 = var12;
                     var10001 = false;
                     break label67;
                  } catch (ClassNotFoundException var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label49;
                  }

                  if (var14 != null) {
                     try {
                        return (Application)var14;
                     } catch (NoSuchMethodException var2) {
                        var22 = var2;
                        var10001 = false;
                        break label65;
                     } catch (IllegalAccessException var3) {
                        var21 = var3;
                        var10001 = false;
                        break label66;
                     } catch (InvocationTargetException var4) {
                        var20 = var4;
                        var10001 = false;
                        break label67;
                     } catch (ClassNotFoundException var5) {
                        var10000 = var5;
                        var10001 = false;
                     }
                  } else {
                     try {
                        NullPointerException var19 = new NullPointerException("you should init first");
                        throw var19;
                     } catch (NoSuchMethodException var6) {
                        var22 = var6;
                        var10001 = false;
                        break label65;
                     } catch (IllegalAccessException var7) {
                        var21 = var7;
                        var10001 = false;
                        break label66;
                     } catch (InvocationTargetException var8) {
                        var20 = var8;
                        var10001 = false;
                        break label67;
                     } catch (ClassNotFoundException var9) {
                        var10000 = var9;
                        var10001 = false;
                     }
                  }
               }

               ClassNotFoundException var15 = var10000;
               var15.printStackTrace();
               throw new NullPointerException("you should init first");
            }

            InvocationTargetException var16 = var20;
            var16.printStackTrace();
            throw new NullPointerException("you should init first");
         }

         IllegalAccessException var17 = var21;
         var17.printStackTrace();
         throw new NullPointerException("you should init first");
      }

      NoSuchMethodException var18 = var22;
      var18.printStackTrace();
      throw new NullPointerException("you should init first");
   }

   public static int in2px(Context var0, float var1) {
      return (int)(TypedValue.applyDimension(4, var1, var0.getResources().getDisplayMetrics()) + 0.5F);
   }

   public static int mm2px(Context var0, float var1) {
      return (int)(TypedValue.applyDimension(5, var1, var0.getResources().getDisplayMetrics()) + 0.5F);
   }

   public static int pt2px(Context var0, float var1) {
      return (int)(TypedValue.applyDimension(3, var1, var0.getResources().getDisplayMetrics()) + 0.5F);
   }

   public static int sp2px(Context var0, float var1) {
      return (int)(TypedValue.applyDimension(2, var1, var0.getResources().getDisplayMetrics()) + 0.5F);
   }
}
