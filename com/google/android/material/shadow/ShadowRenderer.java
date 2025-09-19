package com.google.android.material.shadow;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.Region.Op;
import android.graphics.Shader.TileMode;
import androidx.core.graphics.ColorUtils;

public class ShadowRenderer {
   private static final int COLOR_ALPHA_END = 0;
   private static final int COLOR_ALPHA_MIDDLE = 20;
   private static final int COLOR_ALPHA_START = 68;
   private static final int[] cornerColors = new int[4];
   private static final float[] cornerPositions = new float[]{0.0F, 0.0F, 0.5F, 1.0F};
   private static final int[] edgeColors = new int[3];
   private static final float[] edgePositions = new float[]{0.0F, 0.5F, 1.0F};
   private final Paint cornerShadowPaint;
   private final Paint edgeShadowPaint;
   private final Path scratch;
   private int shadowEndColor;
   private int shadowMiddleColor;
   private final Paint shadowPaint;
   private int shadowStartColor;
   private Paint transparentPaint;

   public ShadowRenderer() {
      this(-16777216);
   }

   public ShadowRenderer(int var1) {
      this.scratch = new Path();
      this.transparentPaint = new Paint();
      this.shadowPaint = new Paint();
      this.setShadowColor(var1);
      this.transparentPaint.setColor(0);
      Paint var2 = new Paint(4);
      this.cornerShadowPaint = var2;
      var2.setStyle(Style.FILL);
      this.edgeShadowPaint = new Paint(var2);
   }

   public void drawCornerShadow(Canvas var1, Matrix var2, RectF var3, int var4, float var5, float var6) {
      boolean var10;
      if (var6 < 0.0F) {
         var10 = true;
      } else {
         var10 = false;
      }

      Path var11 = this.scratch;
      float var7;
      int[] var12;
      if (var10) {
         var12 = cornerColors;
         var12[0] = 0;
         var12[1] = this.shadowEndColor;
         var12[2] = this.shadowMiddleColor;
         var12[3] = this.shadowStartColor;
      } else {
         var11.rewind();
         var11.moveTo(var3.centerX(), var3.centerY());
         var11.arcTo(var3, var5, var6);
         var11.close();
         var7 = (float)(-var4);
         var3.inset(var7, var7);
         var12 = cornerColors;
         var12[0] = 0;
         var12[1] = this.shadowStartColor;
         var12[2] = this.shadowMiddleColor;
         var12[3] = this.shadowEndColor;
      }

      float var8 = var3.width() / 2.0F;
      if (!(var8 <= 0.0F)) {
         float var9 = 1.0F - (float)var4 / var8;
         var7 = (1.0F - var9) / 2.0F;
         float[] var13 = cornerPositions;
         var13[1] = var9;
         var13[2] = var7 + var9;
         this.cornerShadowPaint.setShader(new RadialGradient(var3.centerX(), var3.centerY(), var8, cornerColors, var13, TileMode.CLAMP));
         var1.save();
         var1.concat(var2);
         if (!var10) {
            var1.clipPath(var11, Op.DIFFERENCE);
            var1.drawPath(var11, this.transparentPaint);
         }

         var1.drawArc(var3, var5, var6, true, this.cornerShadowPaint);
         var1.restore();
      }
   }

   public void drawEdgeShadow(Canvas var1, Matrix var2, RectF var3, int var4) {
      var3.bottom += (float)var4;
      var3.offset(0.0F, (float)(-var4));
      int[] var5 = edgeColors;
      var5[0] = this.shadowEndColor;
      var5[1] = this.shadowMiddleColor;
      var5[2] = this.shadowStartColor;
      this.edgeShadowPaint.setShader(new LinearGradient(var3.left, var3.top, var3.left, var3.bottom, var5, edgePositions, TileMode.CLAMP));
      var1.save();
      var1.concat(var2);
      var1.drawRect(var3, this.edgeShadowPaint);
      var1.restore();
   }

   public Paint getShadowPaint() {
      return this.shadowPaint;
   }

   public void setShadowColor(int var1) {
      this.shadowStartColor = ColorUtils.setAlphaComponent(var1, 68);
      this.shadowMiddleColor = ColorUtils.setAlphaComponent(var1, 20);
      this.shadowEndColor = ColorUtils.setAlphaComponent(var1, 0);
      this.shadowPaint.setColor(this.shadowStartColor);
   }
}
