package com.tpln.core.utils;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0004H\u0007J\u0010\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0006\u0010\u001d\u001a\u00020\u000eJ\u0006\u0010\u001e\u001a\u00020\u000eJ\u0014\u0010\u001f\u001a\u00020\u000e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0007J\b\u0010\"\u001a\u00020\u000eH\u0007J\b\u0010#\u001a\u00020\u000eH\u0007J\u0014\u0010$\u001a\u00020\u000e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0007J\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u000eJ\u000e\u0010(\u001a\u00020&2\u0006\u0010'\u001a\u00020\u000eJ\u0010\u0010)\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u0004H\u0007J\u0012\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.H\u0007J\u0012\u0010/\u001a\u0004\u0018\u00010,2\u0006\u0010-\u001a\u00020.H\u0007R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\n\u0010\u000bR!\u0010\r\u001a\u00020\u000e8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\b\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0013\u001a\u00020\u000e8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\b\u0012\u0004\b\u0014\u0010\u0002\u001a\u0004\b\u0015\u0010\u0011¨\u00060"},
   d2 = {"Lcom/tpln/core/utils/ScreenUtils;", "", "()V", "density", "", "getDensity", "()F", "density$delegate", "Lkotlin/Lazy;", "densityDpi", "getDensityDpi", "()Ljava/lang/Object;", "densityDpi$delegate", "height", "", "getHeight$annotations", "getHeight", "()I", "height$delegate", "width", "getWidth$annotations", "getWidth", "width$delegate", "dp2px", "dpValue", "fullscreenWithoutNav", "", "window", "Landroid/view/Window;", "getFullScreenHeight", "getFullScreenWidth", "getNavigationBarHeight", "context", "Landroid/content/Context;", "getScreenHeight", "getScreenWidth", "getStatusHeight", "isInLeft", "", "xPos", "isInRight", "px2dp", "pxValue", "snapShotWithStatusBar", "Landroid/graphics/Bitmap;", "activity", "Landroid/app/Activity;", "snapShotWithoutStatusBar", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ScreenUtils {
   public static final ScreenUtils INSTANCE = new ScreenUtils();
   private static final Lazy density$delegate;
   private static final Lazy densityDpi$delegate;
   private static final Lazy height$delegate;
   private static final Lazy width$delegate;

   static {
      width$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      height$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      density$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      densityDpi$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   private ScreenUtils() {
   }

   @JvmStatic
   public static final int dp2px(float var0) {
      return (int)(var0 * INSTANCE.getDensity() + 0.5F);
   }

   private final float getDensity() {
      return ((Number)density$delegate.getValue()).floatValue();
   }

   public static final int getHeight() {
      return ((Number)height$delegate.getValue()).intValue();
   }

   // $FF: synthetic method
   @JvmStatic
   public static void getHeight$annotations() {
   }

   // $FF: synthetic method
   public static int getNavigationBarHeight$default(ScreenUtils var0, Context var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      return var0.getNavigationBarHeight(var1);
   }

   @JvmStatic
   public static final int getScreenHeight() {
      return getHeight();
   }

   @JvmStatic
   public static final int getScreenWidth() {
      return getWidth();
   }

   @JvmStatic
   public static final int getStatusHeight() {
      return getStatusHeight$default((Context)null, 1, (Object)null);
   }

   @JvmStatic
   public static final int getStatusHeight(Context var0) {
      int var1;
      byte var2;
      Exception var10000;
      label54: {
         Resources var10;
         boolean var10001;
         label55: {
            var2 = -1;
            if (var0 != null) {
               Resources var4;
               try {
                  var4 = var0.getResources();
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label54;
               }

               var10 = var4;
               if (var4 != null) {
                  break label55;
               }
            }

            Application var11;
            try {
               var11 = AppManagerKt.getApplication();
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label54;
            }

            if (var11 != null) {
               try {
                  var10 = var11.getResources();
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label54;
               }
            } else {
               var10 = null;
            }
         }

         var1 = var2;
         if (var10 == null) {
            return var1;
         }

         int var3;
         try {
            var3 = var10.getIdentifier("status_bar_height", "dimen", "android");
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label54;
         }

         var1 = var2;
         if (var3 <= 0) {
            return var1;
         }

         try {
            var1 = var10.getDimensionPixelSize(var3);
            return var1;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var12 = var10000;
      var12.printStackTrace();
      var1 = var2;
      return var1;
   }

   // $FF: synthetic method
   public static int getStatusHeight$default(Context var0, int var1, Object var2) {
      if ((var1 & 1) != 0) {
         var0 = null;
      }

      return getStatusHeight(var0);
   }

   public static final int getWidth() {
      return ((Number)width$delegate.getValue()).intValue();
   }

   // $FF: synthetic method
   @JvmStatic
   public static void getWidth$annotations() {
   }

   @JvmStatic
   public static final int px2dp(float var0) {
      return (int)(var0 / INSTANCE.getDensity() + 0.5F);
   }

   @JvmStatic
   public static final Bitmap snapShotWithStatusBar(Activity var0) {
      Intrinsics.checkNotNullParameter(var0, "activity");
      View var2 = var0.getWindow().getDecorView();
      Intrinsics.checkNotNullExpressionValue(var2, "activity.window.decorView");
      var2.setDrawingCacheEnabled(true);
      var2.buildDrawingCache();
      Bitmap var1 = Bitmap.createBitmap(var2.getDrawingCache(), 0, 0, getWidth(), getHeight());
      var2.destroyDrawingCache();
      return var1;
   }

   @JvmStatic
   public static final Bitmap snapShotWithoutStatusBar(Activity var0) {
      Intrinsics.checkNotNullParameter(var0, "activity");
      View var2 = var0.getWindow().getDecorView();
      Intrinsics.checkNotNullExpressionValue(var2, "activity.window.decorView");
      var2.setDrawingCacheEnabled(true);
      var2.buildDrawingCache();
      Bitmap var3 = var2.getDrawingCache();
      Rect var4 = new Rect();
      var0.getWindow().getDecorView().getWindowVisibleDisplayFrame(var4);
      int var1 = var4.top;
      Bitmap var5 = Bitmap.createBitmap(var3, 0, var1, getWidth(), getHeight() - var1);
      var2.destroyDrawingCache();
      return var5;
   }

   public final void fullscreenWithoutNav(Window var1) {
      if (var1 != null) {
         var1.addFlags(67108864);
         var1.addFlags(134217728);
         WindowManager.LayoutParams var2 = var1.getAttributes();
         Intrinsics.checkNotNullExpressionValue(var2, "window.attributes");
         var2.systemUiVisibility = 4871;
         var1.setAttributes(var2);
      }

   }

   public final Object getDensityDpi() {
      return densityDpi$delegate.getValue();
   }

   public final int getFullScreenHeight() {
      Application var1 = AppManagerKt.getApplication();
      Object var3;
      if (var1 != null) {
         var3 = var1.getSystemService("window");
      } else {
         var3 = null;
      }

      WindowManager var2 = (WindowManager)var3;
      Point var4 = new Point();
      if (var2 != null) {
         Display var5 = var2.getDefaultDisplay();
         if (var5 != null) {
            var5.getRealSize(var4);
         }
      }

      return var4.y;
   }

   public final int getFullScreenWidth() {
      Application var1 = AppManagerKt.getApplication();
      Object var3;
      if (var1 != null) {
         var3 = var1.getSystemService("window");
      } else {
         var3 = null;
      }

      WindowManager var2 = (WindowManager)var3;
      Point var4 = new Point();
      if (var2 != null) {
         Display var5 = var2.getDefaultDisplay();
         if (var5 != null) {
            var5.getRealSize(var4);
         }
      }

      return var4.x;
   }

   public final int getNavigationBarHeight(Context var1) {
      int var2;
      byte var3;
      Exception var10000;
      label54: {
         Resources var11;
         boolean var10001;
         label55: {
            var3 = -1;
            if (var1 != null) {
               Resources var5;
               try {
                  var5 = var1.getResources();
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label54;
               }

               var11 = var5;
               if (var5 != null) {
                  break label55;
               }
            }

            Application var12;
            try {
               var12 = AppManagerKt.getApplication();
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label54;
            }

            if (var12 != null) {
               try {
                  var11 = var12.getResources();
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label54;
               }
            } else {
               var11 = null;
            }
         }

         var2 = var3;
         if (var11 == null) {
            return var2;
         }

         int var4;
         try {
            var4 = var11.getIdentifier("navigation_bar_height", "dimen", "android");
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label54;
         }

         var2 = var3;
         if (var4 <= 0) {
            return var2;
         }

         try {
            var2 = var11.getDimensionPixelSize(var4);
            return var2;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      Exception var13 = var10000;
      var13.printStackTrace();
      var2 = var3;
      return var2;
   }

   public final boolean isInLeft(int var1) {
      boolean var2;
      if (var1 < getWidth() / 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final boolean isInRight(int var1) {
      boolean var2;
      if (var1 > getWidth() / 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
