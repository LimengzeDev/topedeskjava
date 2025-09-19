package com.airbnb.lottie.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.os.Build.VERSION;
import android.provider.Settings.Global;
import android.provider.Settings.System;
import com.airbnb.lottie.L;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.content.TrimPathContent;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

public final class Utils {
   private static final float INV_SQRT_2 = (float)(Math.sqrt(2.0) / 2.0);
   public static final int SECOND_IN_NANOS = 1000000000;
   private static float dpScale = -1.0F;
   private static final ThreadLocal<PathMeasure> threadLocalPathMeasure = new ThreadLocal<PathMeasure>() {
      protected PathMeasure initialValue() {
         return new PathMeasure();
      }
   };
   private static final ThreadLocal<float[]> threadLocalPoints = new ThreadLocal<float[]>() {
      protected float[] initialValue() {
         return new float[4];
      }
   };
   private static final ThreadLocal<Path> threadLocalTempPath = new ThreadLocal<Path>() {
      protected Path initialValue() {
         return new Path();
      }
   };
   private static final ThreadLocal<Path> threadLocalTempPath2 = new ThreadLocal<Path>() {
      protected Path initialValue() {
         return new Path();
      }
   };

   private Utils() {
   }

   public static void applyTrimPathIfNeeded(Path var0, float var1, float var2, float var3) {
      L.beginSection("applyTrimPathIfNeeded");
      PathMeasure var7 = (PathMeasure)threadLocalPathMeasure.get();
      Path var8 = (Path)threadLocalTempPath.get();
      Path var9 = (Path)threadLocalTempPath2.get();
      var7.setPath(var0, false);
      float var5 = var7.getLength();
      if (var1 == 1.0F && var2 == 0.0F) {
         L.endSection("applyTrimPathIfNeeded");
      } else if (!(var5 < 1.0F) && !((double)Math.abs(var2 - var1 - 1.0F) < 0.01)) {
         float var4 = var1 * var5;
         var2 *= var5;
         var1 = Math.min(var4, var2);
         var4 = Math.max(var4, var2);
         var3 *= var5;
         var2 = var1 + var3;
         var4 += var3;
         var3 = var2;
         var1 = var4;
         if (var2 >= var5) {
            var3 = var2;
            var1 = var4;
            if (var4 >= var5) {
               var3 = (float)MiscUtils.floorMod(var2, var5);
               var1 = (float)MiscUtils.floorMod(var4, var5);
            }
         }

         var2 = var3;
         if (var3 < 0.0F) {
            var2 = (float)MiscUtils.floorMod(var3, var5);
         }

         var3 = var1;
         if (var1 < 0.0F) {
            var3 = (float)MiscUtils.floorMod(var1, var5);
         }

         float var10;
         int var6 = (var10 = var2 - var3) == 0.0F ? 0 : (var10 < 0.0F ? -1 : 1);
         if (var6 == 0) {
            var0.reset();
            L.endSection("applyTrimPathIfNeeded");
         } else {
            var1 = var2;
            if (var6 >= 0) {
               var1 = var2 - var5;
            }

            var8.reset();
            var7.getSegment(var1, var3, var8, true);
            if (var3 > var5) {
               var9.reset();
               var7.getSegment(0.0F, var3 % var5, var9, true);
               var8.addPath(var9);
            } else if (var1 < 0.0F) {
               var9.reset();
               var7.getSegment(var1 + var5, var5, var9, true);
               var8.addPath(var9);
            }

            var0.set(var8);
            L.endSection("applyTrimPathIfNeeded");
         }
      } else {
         L.endSection("applyTrimPathIfNeeded");
      }
   }

   public static void applyTrimPathIfNeeded(Path var0, TrimPathContent var1) {
      if (var1 != null && !var1.isHidden()) {
         float var3 = ((FloatKeyframeAnimation)var1.getStart()).getFloatValue();
         float var2 = ((FloatKeyframeAnimation)var1.getEnd()).getFloatValue();
         float var4 = ((FloatKeyframeAnimation)var1.getOffset()).getFloatValue();
         applyTrimPathIfNeeded(var0, var3 / 100.0F, var2 / 100.0F, var4 / 360.0F);
      }

   }

   public static void closeQuietly(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (RuntimeException var1) {
            throw var1;
         } catch (Exception var2) {
         }
      }

   }

   public static Path createPath(PointF var0, PointF var1, PointF var2, PointF var3) {
      Path var5 = new Path();
      var5.moveTo(var0.x, var0.y);
      if (var2 == null || var3 == null || var2.length() == 0.0F && var3.length() == 0.0F) {
         var5.lineTo(var1.x, var1.y);
      } else {
         float var4 = var0.x;
         var5.cubicTo(var2.x + var4, var0.y + var2.y, var1.x + var3.x, var1.y + var3.y, var1.x, var1.y);
      }

      return var5;
   }

   public static float dpScale() {
      if (dpScale == -1.0F) {
         dpScale = Resources.getSystem().getDisplayMetrics().density;
      }

      return dpScale;
   }

   public static float getAnimationScale(Context var0) {
      return VERSION.SDK_INT >= 17 ? Global.getFloat(var0.getContentResolver(), "animator_duration_scale", 1.0F) : System.getFloat(var0.getContentResolver(), "animator_duration_scale", 1.0F);
   }

   public static float getScale(Matrix var0) {
      float[] var5 = (float[])threadLocalPoints.get();
      var5[0] = 0.0F;
      var5[1] = 0.0F;
      float var1 = INV_SQRT_2;
      var5[2] = var1;
      var5[3] = var1;
      var0.mapPoints(var5);
      float var2 = var5[2];
      float var4 = var5[0];
      var1 = var5[3];
      float var3 = var5[1];
      return (float)Math.hypot((double)(var2 - var4), (double)(var1 - var3));
   }

   public static boolean hasZeroScaleAxis(Matrix var0) {
      float[] var2 = (float[])threadLocalPoints.get();
      boolean var1 = false;
      var2[0] = 0.0F;
      var2[1] = 0.0F;
      var2[2] = 37394.73F;
      var2[3] = 39575.234F;
      var0.mapPoints(var2);
      if (var2[0] == var2[2] || var2[1] == var2[3]) {
         var1 = true;
      }

      return var1;
   }

   public static int hashFor(float var0, float var1, float var2, float var3) {
      int var5;
      if (var0 != 0.0F) {
         var5 = (int)((float)527 * var0);
      } else {
         var5 = 17;
      }

      int var4 = var5;
      if (var1 != 0.0F) {
         var4 = (int)((float)(var5 * 31) * var1);
      }

      var5 = var4;
      if (var2 != 0.0F) {
         var5 = (int)((float)(var4 * 31) * var2);
      }

      var4 = var5;
      if (var3 != 0.0F) {
         var4 = (int)((float)(var5 * 31) * var3);
      }

      return var4;
   }

   public static boolean isAtLeastVersion(int var0, int var1, int var2, int var3, int var4, int var5) {
      boolean var6 = false;
      if (var0 < var3) {
         return false;
      } else if (var0 > var3) {
         return true;
      } else if (var1 < var4) {
         return false;
      } else if (var1 > var4) {
         return true;
      } else {
         if (var2 >= var5) {
            var6 = true;
         }

         return var6;
      }
   }

   public static boolean isNetworkException(Throwable var0) {
      boolean var1;
      if (!(var0 instanceof SocketException) && !(var0 instanceof ClosedChannelException) && !(var0 instanceof InterruptedIOException) && !(var0 instanceof ProtocolException) && !(var0 instanceof SSLException) && !(var0 instanceof UnknownHostException) && !(var0 instanceof UnknownServiceException)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static Bitmap renderPath(Path var0) {
      RectF var1 = new RectF();
      var0.computeBounds(var1, false);
      Bitmap var2 = Bitmap.createBitmap((int)var1.right, (int)var1.bottom, Config.ARGB_8888);
      Canvas var3 = new Canvas(var2);
      LPaint var4 = new LPaint();
      var4.setAntiAlias(true);
      var4.setColor(-16776961);
      var3.drawPath(var0, var4);
      return var2;
   }

   public static Bitmap resizeBitmapIfNeeded(Bitmap var0, int var1, int var2) {
      if (var0.getWidth() == var1 && var0.getHeight() == var2) {
         return var0;
      } else {
         Bitmap var3 = Bitmap.createScaledBitmap(var0, var1, var2, true);
         var0.recycle();
         return var3;
      }
   }

   public static void saveLayerCompat(Canvas var0, RectF var1, Paint var2) {
      saveLayerCompat(var0, var1, var2, 31);
   }

   public static void saveLayerCompat(Canvas var0, RectF var1, Paint var2, int var3) {
      L.beginSection("Utils#saveLayer");
      if (VERSION.SDK_INT < 23) {
         var0.saveLayer(var1, var2, var3);
      } else {
         var0.saveLayer(var1, var2);
      }

      L.endSection("Utils#saveLayer");
   }
}
