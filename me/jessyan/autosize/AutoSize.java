package me.jessyan.autosize;

import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import java.util.Locale;
import me.jessyan.autosize.external.ExternalAdaptInfo;
import me.jessyan.autosize.internal.CustomAdapt;
import me.jessyan.autosize.utils.AutoSizeLog;
import me.jessyan.autosize.utils.Preconditions;

public final class AutoSize {
   private static final int MODE_DEVICE_SIZE = Integer.MIN_VALUE;
   private static final int MODE_MASK = -1073741824;
   private static final int MODE_ON_WIDTH = 1073741824;
   private static final int MODE_SHIFT = 30;
   private static SparseArray<DisplayMetricsInfo> mCache = new SparseArray();

   private AutoSize() {
      throw new IllegalStateException("you can't instantiate me!");
   }

   public static void autoConvertDensity(Activity var0, float var1, boolean var2) {
      Preconditions.checkNotNull(var0, "activity == null");
      Preconditions.checkMainThread();
      float var3;
      if (var2) {
         var3 = AutoSizeConfig.getInstance().getUnitsManager().getDesignWidth();
      } else {
         var3 = AutoSizeConfig.getInstance().getUnitsManager().getDesignHeight();
      }

      float var4;
      if (var3 > 0.0F) {
         var4 = var3;
      } else {
         var4 = var1;
      }

      int var8;
      if (var2) {
         var8 = AutoSizeConfig.getInstance().getScreenWidth();
      } else {
         var8 = AutoSizeConfig.getInstance().getScreenHeight();
      }

      var8 = Math.round((var1 + var4 + (float)var8) * AutoSizeConfig.getInstance().getInitScaledDensity()) & 1073741823;
      if (var2) {
         var8 |= 1073741824;
      } else {
         var8 &= -1073741825;
      }

      if (AutoSizeConfig.getInstance().isUseDeviceSize()) {
         var8 |= Integer.MIN_VALUE;
      } else {
         var8 &= Integer.MAX_VALUE;
      }

      DisplayMetricsInfo var13 = (DisplayMetricsInfo)mCache.get(var8);
      float var5;
      float var6;
      int var9;
      int var10;
      if (var13 == null) {
         if (var2) {
            var9 = AutoSizeConfig.getInstance().getScreenWidth();
         } else {
            var9 = AutoSizeConfig.getInstance().getScreenHeight();
         }

         float var7 = (float)var9 * 1.0F / var1;
         if (AutoSizeConfig.getInstance().getPrivateFontScale() > 0.0F) {
            var3 = AutoSizeConfig.getInstance().getPrivateFontScale();
         } else if (AutoSizeConfig.getInstance().isExcludeFontScale()) {
            var3 = 1.0F;
         } else {
            var3 = AutoSizeConfig.getInstance().getInitScaledDensity() * 1.0F / AutoSizeConfig.getInstance().getInitDensity();
         }

         var5 = var3 * var7;
         var10 = (int)(160.0F * var7);
         int var12 = (int)((float)AutoSizeConfig.getInstance().getScreenWidth() / var7);
         int var11 = (int)((float)AutoSizeConfig.getInstance().getScreenHeight() / var7);
         if (var2) {
            var9 = AutoSizeConfig.getInstance().getScreenWidth();
         } else {
            var9 = AutoSizeConfig.getInstance().getScreenHeight();
         }

         var6 = (float)var9 * 1.0F / var4;
         mCache.put(var8, new DisplayMetricsInfo(var7, var10, var5, var6, var12, var11));
         var3 = var7;
         var8 = var12;
         var9 = var11;
      } else {
         var3 = var13.getDensity();
         var10 = var13.getDensityDpi();
         var5 = var13.getScaledDensity();
         var6 = var13.getXdpi();
         var8 = var13.getScreenWidthDp();
         var9 = var13.getScreenHeightDp();
      }

      setDensity(var0, var3, var10, var5, var6);
      setScreenSizeDp(var0, var8, var9);
      Locale var14 = Locale.ENGLISH;
      String var15 = var0.getClass().getName();
      String var16 = var0.getClass().getSimpleName();
      String var17;
      if (var2) {
         var17 = "designWidthInDp";
      } else {
         var17 = "designHeightInDp";
      }

      String var18;
      if (var2) {
         var18 = "designWidthInSubunits";
      } else {
         var18 = "designHeightInSubunits";
      }

      AutoSizeLog.d(String.format(var14, "The %s has been adapted! \n%s Info: isBaseOnWidth = %s, %s = %f, %s = %f, targetDensity = %f, targetScaledDensity = %f, targetDensityDpi = %d, targetXdpi = %f, targetScreenWidthDp = %d, targetScreenHeightDp = %d", var15, var16, var2, var17, var1, var18, var4, var3, var5, var10, var6, var8, var9));
   }

   public static void autoConvertDensityBaseOnHeight(Activity var0, float var1) {
      autoConvertDensity(var0, var1, false);
   }

   public static void autoConvertDensityBaseOnWidth(Activity var0, float var1) {
      autoConvertDensity(var0, var1, true);
   }

   public static void autoConvertDensityOfCustomAdapt(Activity var0, CustomAdapt var1) {
      Preconditions.checkNotNull(var1, "customAdapt == null");
      float var3 = var1.getSizeInDp();
      float var2 = var3;
      if (var3 <= 0.0F) {
         int var4;
         if (var1.isBaseOnWidth()) {
            var4 = AutoSizeConfig.getInstance().getDesignWidthInDp();
         } else {
            var4 = AutoSizeConfig.getInstance().getDesignHeightInDp();
         }

         var2 = (float)var4;
      }

      autoConvertDensity(var0, var2, var1.isBaseOnWidth());
   }

   public static void autoConvertDensityOfExternalAdaptInfo(Activity var0, ExternalAdaptInfo var1) {
      Preconditions.checkNotNull(var1, "externalAdaptInfo == null");
      float var3 = var1.getSizeInDp();
      float var2 = var3;
      if (var3 <= 0.0F) {
         int var4;
         if (var1.isBaseOnWidth()) {
            var4 = AutoSizeConfig.getInstance().getDesignWidthInDp();
         } else {
            var4 = AutoSizeConfig.getInstance().getDesignHeightInDp();
         }

         var2 = (float)var4;
      }

      autoConvertDensity(var0, var2, var1.isBaseOnWidth());
   }

   public static void autoConvertDensityOfGlobal(Activity var0) {
      if (AutoSizeConfig.getInstance().isBaseOnWidth()) {
         autoConvertDensityBaseOnWidth(var0, (float)AutoSizeConfig.getInstance().getDesignWidthInDp());
      } else {
         autoConvertDensityBaseOnHeight(var0, (float)AutoSizeConfig.getInstance().getDesignHeightInDp());
      }

   }

   public static void cancelAdapt(Activity var0) {
      float var1;
      label15: {
         Preconditions.checkMainThread();
         float var2 = AutoSizeConfig.getInstance().getInitXdpi();
         int var3 = null.$SwitchMap$me$jessyan$autosize$unit$Subunits[AutoSizeConfig.getInstance().getUnitsManager().getSupportSubunits().ordinal()];
         if (var3 != 1) {
            if (var3 != 2) {
               var1 = var2;
               break label15;
            }

            var1 = 25.4F;
         } else {
            var1 = 72.0F;
         }

         var1 = var2 / var1;
      }

      setDensity(var0, AutoSizeConfig.getInstance().getInitDensity(), AutoSizeConfig.getInstance().getInitDensityDpi(), AutoSizeConfig.getInstance().getInitScaledDensity(), var1);
      setScreenSizeDp(var0, AutoSizeConfig.getInstance().getInitScreenWidthDp(), AutoSizeConfig.getInstance().getInitScreenHeightDp());
   }

   public static void checkAndInit(Application var0) {
      if (!checkInit()) {
         AutoSizeConfig.getInstance().setLog(true).init(var0).setUseDeviceSize(false);
      }

   }

   public static boolean checkInit() {
      boolean var0;
      if (AutoSizeConfig.getInstance().getInitDensity() != -1.0F) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static DisplayMetrics getMetricsOnMiui(Resources var0) {
      if (AutoSizeConfig.getInstance().isMiui() && AutoSizeConfig.getInstance().getTmpMetricsField() != null) {
         try {
            DisplayMetrics var2 = (DisplayMetrics)AutoSizeConfig.getInstance().getTmpMetricsField().get(var0);
            return var2;
         } catch (Exception var1) {
         }
      }

      return null;
   }

   public static void initCompatMultiProcess(Context var0) {
      ContentResolver var1 = var0.getContentResolver();
      StringBuilder var2 = new StringBuilder();
      var2.append("content://");
      var2.append(var0.getPackageName());
      var2.append(".autosize-init-provider");
      var1.query(Uri.parse(var2.toString()), (String[])null, (String)null, (String[])null, (String)null);
   }

   private static void setDensity(Activity var0, float var1, int var2, float var3, float var4) {
      setDensity(var0.getResources().getDisplayMetrics(), var1, var2, var3, var4);
      setDensity(AutoSizeConfig.getInstance().getApplication().getResources().getDisplayMetrics(), var1, var2, var3, var4);
      DisplayMetrics var5 = getMetricsOnMiui(var0.getResources());
      DisplayMetrics var6 = getMetricsOnMiui(AutoSizeConfig.getInstance().getApplication().getResources());
      if (var5 != null) {
         setDensity(var5, var1, var2, var3, var4);
      }

      if (var6 != null) {
         setDensity(var6, var1, var2, var3, var4);
      }

   }

   private static void setDensity(DisplayMetrics var0, float var1, int var2, float var3, float var4) {
      if (AutoSizeConfig.getInstance().getUnitsManager().isSupportDP()) {
         var0.density = var1;
         var0.densityDpi = var2;
      }

      if (AutoSizeConfig.getInstance().getUnitsManager().isSupportSP()) {
         var0.scaledDensity = var3;
      }

      var2 = null.$SwitchMap$me$jessyan$autosize$unit$Subunits[AutoSizeConfig.getInstance().getUnitsManager().getSupportSubunits().ordinal()];
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 4) {
               var0.xdpi = var4;
            }
         } else {
            var0.xdpi = var4 * 25.4F;
         }
      } else {
         var0.xdpi = var4 * 72.0F;
      }

   }

   private static void setScreenSizeDp(Activity var0, int var1, int var2) {
      if (AutoSizeConfig.getInstance().getUnitsManager().isSupportDP() && AutoSizeConfig.getInstance().getUnitsManager().isSupportScreenSizeDP()) {
         setScreenSizeDp(var0.getResources().getConfiguration(), var1, var2);
         setScreenSizeDp(AutoSizeConfig.getInstance().getApplication().getResources().getConfiguration(), var1, var2);
      }

   }

   private static void setScreenSizeDp(Configuration var0, int var1, int var2) {
      var0.screenWidthDp = var1;
      var0.screenHeightDp = var2;
   }
}
