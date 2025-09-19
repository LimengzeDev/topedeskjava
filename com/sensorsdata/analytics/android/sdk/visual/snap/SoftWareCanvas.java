package com.sensorsdata.analytics.android.sdk.visual.snap;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.os.Build.VERSION;
import com.sensorsdata.analytics.android.sdk.SALog;
import com.sensorsdata.analytics.android.sdk.util.WeakSet;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Iterator;

public class SoftWareCanvas extends Canvas {
   private static final String TAG = "SA.SoftWareCanvas";
   private WeakSet<Bitmap> bitmapWeakSet = new WeakSet();
   private Bitmap mBitmap;

   public SoftWareCanvas(Bitmap var1) {
      super(var1);
      this.mBitmap = var1;
   }

   private Bitmap drawOnSFCanvas(Bitmap var1) {
      Bitmap var2 = var1;
      if (VERSION.SDK_INT >= 26) {
         if (var1.getConfig() != Config.HARDWARE) {
            var2 = var1;
         } else {
            var2 = var1.copy(Config.ARGB_8888, false);
            this.bitmapWeakSet.add(var2);
         }
      }

      return var2;
   }

   private Paint replaceBitmapShader(Paint var1) {
      if (var1 == null) {
         return null;
      } else {
         if (VERSION.SDK_INT >= 26 && var1.getShader() instanceof BitmapShader) {
            Paint var2 = new Paint(var1);
            BitmapShader var4 = (BitmapShader)var2.getShader();

            try {
               Field var6 = BitmapShader.class.getField("mBitmap");
               var6.setAccessible(true);
               if (((Bitmap)var6.get(var4)).getConfig() == Config.HARDWARE) {
                  Field var3 = BitmapShader.class.getDeclaredField("mTileX");
                  Field var5 = BitmapShader.class.getDeclaredField("mTileY");
                  var3.setAccessible(true);
                  var5.setAccessible(true);
                  Bitmap var7 = ((Bitmap)var6.get(var4)).copy(Config.ARGB_8888, false);
                  this.bitmapWeakSet.add(var7);
                  Constructor var11 = BitmapShader.class.getDeclaredConstructor(Bitmap.class, Integer.TYPE, Integer.TYPE);
                  var11.setAccessible(true);
                  BitmapShader var9 = (BitmapShader)var11.newInstance(var7, var3.get(var4), var5.get(var4));
                  Matrix var10 = new Matrix();
                  var1.getShader().getLocalMatrix(var10);
                  var9.setLocalMatrix(var10);
                  var2.setShader(var9);
                  return var2;
               }
            } catch (Exception var8) {
               SALog.i("SA.SoftWareCanvas", var8.toString());
            }
         }

         return var1;
      }
   }

   public void destroy() {
      Iterator var1 = this.bitmapWeakSet.iterator();

      while(var1.hasNext()) {
         ((Bitmap)var1.next()).recycle();
      }

      this.bitmapWeakSet.clear();
   }

   public void drawArc(RectF var1, float var2, float var3, boolean var4, Paint var5) {
      super.drawArc(var1, var2, var3, var4, this.replaceBitmapShader(var5));
   }

   public void drawBitmap(Bitmap var1, float var2, float var3, Paint var4) {
      var1 = this.drawOnSFCanvas(var1);
      if (var1.getDensity() != this.mBitmap.getDensity()) {
         int var5 = (int)var2;
         int var6 = (int)var3;
         Rect var7 = new Rect(var5, var6, var1.getWidth() + var5, var1.getHeight() + var6);
         super.drawBitmap(var1, var7, var7, this.replaceBitmapShader(var4));
      } else {
         super.drawBitmap(var1, var2, var3, this.replaceBitmapShader(var4));
      }
   }

   public void drawBitmap(Bitmap var1, Matrix var2, Paint var3) {
      super.drawBitmap(this.drawOnSFCanvas(var1), var2, this.replaceBitmapShader(var3));
   }

   public void drawBitmap(Bitmap var1, Rect var2, Rect var3, Paint var4) {
      super.drawBitmap(this.drawOnSFCanvas(var1), var2, var3, this.replaceBitmapShader(var4));
   }

   public void drawBitmap(Bitmap var1, Rect var2, RectF var3, Paint var4) {
      super.drawBitmap(this.drawOnSFCanvas(var1), var2, var3, this.replaceBitmapShader(var4));
   }

   public void drawBitmap(int[] var1, int var2, int var3, float var4, float var5, int var6, int var7, boolean var8, Paint var9) {
      super.drawBitmap(var1, var2, var3, var4, var5, var6, var7, var8, this.replaceBitmapShader(var9));
   }

   public void drawBitmap(int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, Paint var9) {
      super.drawBitmap(var1, var2, var3, var4, var5, var6, var7, var8, this.replaceBitmapShader(var9));
   }

   public void drawBitmapMesh(Bitmap var1, int var2, int var3, float[] var4, int var5, int[] var6, int var7, Paint var8) {
      super.drawBitmapMesh(this.drawOnSFCanvas(var1), var2, var3, var4, var5, var6, var7, this.replaceBitmapShader(var8));
   }

   public void drawCircle(float var1, float var2, float var3, Paint var4) {
      super.drawCircle(var1, var2, var3, this.replaceBitmapShader(var4));
   }

   public void drawLine(float var1, float var2, float var3, float var4, Paint var5) {
      super.drawLine(var1, var2, var3, var4, this.replaceBitmapShader(var5));
   }

   public void drawLines(float[] var1, int var2, int var3, Paint var4) {
      super.drawLines(var1, var2, var3, this.replaceBitmapShader(var4));
   }

   public void drawLines(float[] var1, Paint var2) {
      super.drawLines(var1, this.replaceBitmapShader(var2));
   }

   public void drawOval(float var1, float var2, float var3, float var4, Paint var5) {
      super.drawOval(var1, var2, var3, var4, this.replaceBitmapShader(var5));
   }

   public void drawOval(RectF var1, Paint var2) {
      super.drawOval(var1, this.replaceBitmapShader(var2));
   }

   public void drawPaint(Paint var1) {
      super.drawPaint(this.replaceBitmapShader(var1));
   }

   public void drawPath(Path var1, Paint var2) {
      super.drawPath(var1, this.replaceBitmapShader(var2));
   }

   public void drawPoint(float var1, float var2, Paint var3) {
      super.drawPoint(var1, var2, this.replaceBitmapShader(var3));
   }

   public void drawPoints(float[] var1, int var2, int var3, Paint var4) {
      super.drawPoints(var1, var2, var3, this.replaceBitmapShader(var4));
   }

   public void drawPoints(float[] var1, Paint var2) {
      super.drawPoints(var1, this.replaceBitmapShader(var2));
   }

   public void drawPosText(String var1, float[] var2, Paint var3) {
      super.drawPosText(var1, var2, this.replaceBitmapShader(var3));
   }

   public void drawPosText(char[] var1, int var2, int var3, float[] var4, Paint var5) {
      super.drawPosText(var1, var2, var3, var4, this.replaceBitmapShader(var5));
   }

   public void drawRect(float var1, float var2, float var3, float var4, Paint var5) {
      super.drawRect(var1, var2, var3, var4, this.replaceBitmapShader(var5));
   }

   public void drawRect(Rect var1, Paint var2) {
      super.drawRect(var1, this.replaceBitmapShader(var2));
   }

   public void drawRect(RectF var1, Paint var2) {
      super.drawRect(var1, this.replaceBitmapShader(var2));
   }

   public void drawRoundRect(float var1, float var2, float var3, float var4, float var5, float var6, Paint var7) {
      super.drawRoundRect(var1, var2, var3, var4, var5, var6, this.replaceBitmapShader(var7));
   }

   public void drawRoundRect(RectF var1, float var2, float var3, Paint var4) {
      super.drawRoundRect(var1, var2, var3, this.replaceBitmapShader(var4));
   }

   public void drawText(CharSequence var1, int var2, int var3, float var4, float var5, Paint var6) {
      super.drawText(var1, var2, var3, var4, var5, this.replaceBitmapShader(var6));
   }

   public void drawText(String var1, float var2, float var3, Paint var4) {
      super.drawText(var1, var2, var3, this.replaceBitmapShader(var4));
   }

   public void drawText(String var1, int var2, int var3, float var4, float var5, Paint var6) {
      super.drawText(var1, var2, var3, var4, var5, this.replaceBitmapShader(var6));
   }

   public void drawText(char[] var1, int var2, int var3, float var4, float var5, Paint var6) {
      super.drawText(var1, var2, var3, var4, var5, this.replaceBitmapShader(var6));
   }

   public void drawTextOnPath(String var1, Path var2, float var3, float var4, Paint var5) {
      super.drawTextOnPath(var1, var2, var3, var4, this.replaceBitmapShader(var5));
   }

   public void drawTextOnPath(char[] var1, int var2, int var3, Path var4, float var5, float var6, Paint var7) {
      super.drawTextOnPath(var1, var2, var3, var4, var5, var6, this.replaceBitmapShader(var7));
   }

   public int saveLayer(float var1, float var2, float var3, float var4, Paint var5) {
      return super.saveLayer(var1, var2, var3, var4, this.replaceBitmapShader(var5));
   }

   public int saveLayer(float var1, float var2, float var3, float var4, Paint var5, int var6) {
      return super.saveLayer(var1, var2, var3, var4, this.replaceBitmapShader(var5), var6);
   }

   public int saveLayer(RectF var1, Paint var2) {
      return super.saveLayer(var1, this.replaceBitmapShader(var2));
   }

   public int saveLayer(RectF var1, Paint var2, int var3) {
      return super.saveLayer(var1, this.replaceBitmapShader(var2), var3);
   }

   public void setBitmap(Bitmap var1) {
      super.setBitmap(this.drawOnSFCanvas(var1));
   }
}
