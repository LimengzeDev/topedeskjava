package me.jessyan.autosize;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import me.jessyan.autosize.external.ExternalAdaptInfo;
import me.jessyan.autosize.internal.CustomAdapt;
import me.jessyan.autosize.utils.Preconditions;

public final class AutoSizeCompat {
   private static final int MODE_DEVICE_SIZE = Integer.MIN_VALUE;
   private static final int MODE_MASK = -1073741824;
   private static final int MODE_ON_WIDTH = 1073741824;
   private static final int MODE_SHIFT = 30;
   private static SparseArray<DisplayMetricsInfo> mCache = new SparseArray();

   private AutoSizeCompat() {
      throw new IllegalStateException("you can't instantiate me!");
   }

   public static void autoConvertDensity(Resources var0, float var1, boolean var2) {
      Preconditions.checkNotNull(var0, "resources == null");
      Preconditions.checkMainThread();
      float var3;
      if (var2) {
         var3 = AutoSizeConfig.getInstance().getUnitsManager().getDesignWidth();
      } else {
         var3 = AutoSizeConfig.getInstance().getUnitsManager().getDesignHeight();
      }

      if (!(var3 > 0.0F)) {
         var3 = var1;
      }

      int var6;
      if (var2) {
         var6 = AutoSizeConfig.getInstance().getScreenWidth();
      } else {
         var6 = AutoSizeConfig.getInstance().getScreenHeight();
      }

      var6 = Math.round((var1 + var3 + (float)var6) * AutoSizeConfig.getInstance().getInitScaledDensity()) & 1073741823;
      if (var2) {
         var6 |= 1073741824;
      } else {
         var6 &= -1073741825;
      }

      if (AutoSizeConfig.getInstance().isUseDeviceSize()) {
         var6 |= Integer.MIN_VALUE;
      } else {
         var6 &= Integer.MAX_VALUE;
      }

      DisplayMetricsInfo var11 = (DisplayMetricsInfo)mCache.get(var6);
      float var4;
      int var7;
      int var8;
      if (var11 == null) {
         if (var2) {
            var7 = AutoSizeConfig.getInstance().getScreenWidth();
         } else {
            var7 = AutoSizeConfig.getInstance().getScreenHeight();
         }

         float var5 = (float)var7 * 1.0F / var1;
         if (AutoSizeConfig.getInstance().getPrivateFontScale() > 0.0F) {
            var1 = AutoSizeConfig.getInstance().getPrivateFontScale();
         } else if (AutoSizeConfig.getInstance().isExcludeFontScale()) {
            var1 = 1.0F;
         } else {
            var1 = AutoSizeConfig.getInstance().getInitScaledDensity() * 1.0F / AutoSizeConfig.getInstance().getInitDensity();
         }

         var1 *= var5;
         int var10 = (int)(160.0F * var5);
         int var9 = (int)((float)AutoSizeConfig.getInstance().getScreenWidth() / var5);
         var8 = (int)((float)AutoSizeConfig.getInstance().getScreenHeight() / var5);
         if (var2) {
            var7 = AutoSizeConfig.getInstance().getScreenWidth();
         } else {
            var7 = AutoSizeConfig.getInstance().getScreenHeight();
         }

         var4 = (float)var7 * 1.0F / var3;
         mCache.put(var6, new DisplayMetricsInfo(var5, var10, var1, var4, var9, var8));
         var3 = var5;
         var7 = var10;
         var6 = var9;
      } else {
         var3 = var11.getDensity();
         var7 = var11.getDensityDpi();
         var1 = var11.getScaledDensity();
         var4 = var11.getXdpi();
         var6 = var11.getScreenWidthDp();
         var8 = var11.getScreenHeightDp();
      }

      setDensity(var0, var3, var7, var1, var4);
      setScreenSizeDp(var0, var6, var8);
   }

   public static void autoConvertDensityBaseOnHeight(Resources var0, float var1) {
      autoConvertDensity(var0, var1, false);
   }

   public static void autoConvertDensityBaseOnWidth(Resources var0, float var1) {
      autoConvertDensity(var0, var1, true);
   }

   public static void autoConvertDensityOfCustomAdapt(Resources var0, CustomAdapt var1) {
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

   public static void autoConvertDensityOfExternalAdaptInfo(Resources var0, ExternalAdaptInfo var1) {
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

   public static void autoConvertDensityOfGlobal(Resources var0) {
      if (AutoSizeConfig.getInstance().isBaseOnWidth()) {
         autoConvertDensityBaseOnWidth(var0, (float)AutoSizeConfig.getInstance().getDesignWidthInDp());
      } else {
         autoConvertDensityBaseOnHeight(var0, (float)AutoSizeConfig.getInstance().getDesignHeightInDp());
      }

   }

   public static void cancelAdapt(Resources var0) {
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

   private static void setDensity(Resources var0, float var1, int var2, float var3, float var4) {
      setDensity(var0.getDisplayMetrics(), var1, var2, var3, var4);
      setDensity(AutoSizeConfig.getInstance().getApplication().getResources().getDisplayMetrics(), var1, var2, var3, var4);
      DisplayMetrics var6 = getMetricsOnMiui(var0);
      DisplayMetrics var5 = getMetricsOnMiui(AutoSizeConfig.getInstance().getApplication().getResources());
      if (var6 != null) {
         setDensity(var6, var1, var2, var3, var4);
      }

      if (var5 != null) {
         setDensity(var5, var1, var2, var3, var4);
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

   private static void setScreenSizeDp(Configuration var0, int var1, int var2) {
      var0.screenWidthDp = var1;
      var0.screenHeightDp = var2;
   }

   private static void setScreenSizeDp(Resources var0, int var1, int var2) {
      if (AutoSizeConfig.getInstance().getUnitsManager().isSupportDP() && AutoSizeConfig.getInstance().getUnitsManager().isSupportScreenSizeDP()) {
         setScreenSizeDp(var0.getConfiguration(), var1, var2);
         setScreenSizeDp(AutoSizeConfig.getInstance().getApplication().getResources().getConfiguration(), var1, var2);
      }

   }
}
