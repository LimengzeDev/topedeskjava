package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import com.google.android.material.color.MaterialColors;

final class LinearDrawingDelegate extends DrawingDelegate<LinearProgressIndicatorSpec> {
   private float displayedCornerRadius;
   private float displayedTrackThickness;
   private float trackLength = 300.0F;

   public LinearDrawingDelegate(LinearProgressIndicatorSpec var1) {
      super(var1);
   }

   private static void drawRoundedEnd(Canvas var0, Paint var1, float var2, float var3, float var4, boolean var5, RectF var6) {
      var0.save();
      var0.translate(var4, 0.0F);
      if (!var5) {
         var0.rotate(180.0F);
      }

      var4 = -var3;
      float var7 = -var2 / 2.0F + var3;
      var2 = var2 / 2.0F - var3;
      var0.drawRect(var4, var7, 0.0F, var2, var1);
      var0.save();
      var0.translate(0.0F, var7);
      var0.drawArc(var6, 180.0F, 90.0F, true, var1);
      var0.restore();
      var0.translate(0.0F, var2);
      var0.drawArc(var6, 180.0F, -90.0F, true, var1);
      var0.restore();
   }

   public void adjustCanvas(Canvas var1, float var2) {
      Rect var5 = var1.getClipBounds();
      this.trackLength = (float)var5.width();
      float var4 = (float)((LinearProgressIndicatorSpec)this.spec).trackThickness;
      var1.translate((float)var5.width() / 2.0F, (float)var5.height() / 2.0F + Math.max(0.0F, (float)(var5.height() - ((LinearProgressIndicatorSpec)this.spec).trackThickness) / 2.0F));
      if (((LinearProgressIndicatorSpec)this.spec).drawHorizontallyInverse) {
         var1.scale(-1.0F, 1.0F);
      }

      if (this.drawable.isShowing() && ((LinearProgressIndicatorSpec)this.spec).showAnimationBehavior == 1 || this.drawable.isHiding() && ((LinearProgressIndicatorSpec)this.spec).hideAnimationBehavior == 2) {
         var1.scale(1.0F, -1.0F);
      }

      if (this.drawable.isShowing() || this.drawable.isHiding()) {
         var1.translate(0.0F, (float)((LinearProgressIndicatorSpec)this.spec).trackThickness * (var2 - 1.0F) / 2.0F);
      }

      float var3 = this.trackLength;
      var1.clipRect(-var3 / 2.0F, -var4 / 2.0F, var3 / 2.0F, var4 / 2.0F);
      this.displayedTrackThickness = (float)((LinearProgressIndicatorSpec)this.spec).trackThickness * var2;
      this.displayedCornerRadius = (float)((LinearProgressIndicatorSpec)this.spec).trackCornerRadius * var2;
   }

   public void fillIndicator(Canvas var1, Paint var2, float var3, float var4, int var5) {
      if (var3 != var4) {
         float var6 = this.trackLength;
         float var8 = -var6 / 2.0F;
         float var7 = this.displayedCornerRadius;
         var3 = var8 + var7 + (var6 - var7 * 2.0F) * var3;
         var4 = -var6 / 2.0F + var7 + (var6 - var7 * 2.0F) * var4;
         var2.setStyle(Style.FILL);
         var2.setAntiAlias(true);
         var2.setColor(var5);
         var6 = this.displayedTrackThickness;
         var1.drawRect(var3, -var6 / 2.0F, var4, var6 / 2.0F, var2);
         var6 = this.displayedCornerRadius;
         RectF var9 = new RectF(-var6, -var6, var6, var6);
         drawRoundedEnd(var1, var2, this.displayedTrackThickness, this.displayedCornerRadius, var3, true, var9);
         drawRoundedEnd(var1, var2, this.displayedTrackThickness, this.displayedCornerRadius, var4, false, var9);
      }
   }

   void fillTrack(Canvas var1, Paint var2) {
      int var6 = MaterialColors.compositeARGBWithAlpha(((LinearProgressIndicatorSpec)this.spec).trackColor, this.drawable.getAlpha());
      float var3 = -this.trackLength / 2.0F + this.displayedCornerRadius;
      float var4 = -var3;
      var2.setStyle(Style.FILL);
      var2.setAntiAlias(true);
      var2.setColor(var6);
      float var5 = this.displayedTrackThickness;
      var1.drawRect(var3, -var5 / 2.0F, var4, var5 / 2.0F, var2);
      var5 = this.displayedCornerRadius;
      RectF var7 = new RectF(-var5, -var5, var5, var5);
      drawRoundedEnd(var1, var2, this.displayedTrackThickness, this.displayedCornerRadius, var3, true, var7);
      drawRoundedEnd(var1, var2, this.displayedTrackThickness, this.displayedCornerRadius, var4, false, var7);
   }

   public int getPreferredHeight() {
      return ((LinearProgressIndicatorSpec)this.spec).trackThickness;
   }

   public int getPreferredWidth() {
      return -1;
   }
}
