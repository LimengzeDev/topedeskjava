package com.google.android.material.progressindicator;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import com.google.android.material.color.MaterialColors;

final class CircularDrawingDelegate extends DrawingDelegate<CircularProgressIndicatorSpec> {
   private float adjustedRadius;
   private int arcDirectionFactor = 1;
   private float displayedCornerRadius;
   private float displayedTrackThickness;

   public CircularDrawingDelegate(CircularProgressIndicatorSpec var1) {
      super(var1);
   }

   private void drawRoundedEnd(Canvas var1, Paint var2, float var3, float var4, float var5, boolean var6, RectF var7) {
      float var8;
      if (var6) {
         var8 = -1.0F;
      } else {
         var8 = 1.0F;
      }

      var1.save();
      var1.rotate(var5);
      float var9 = this.adjustedRadius;
      float var10 = var3 / 2.0F;
      var5 = var8 * var4;
      var1.drawRect(var9 - var10 + var4, Math.min(0.0F, (float)this.arcDirectionFactor * var5), this.adjustedRadius + var10 - var4, Math.max(0.0F, var5 * (float)this.arcDirectionFactor), var2);
      var1.translate(this.adjustedRadius - var10 + var4, 0.0F);
      var1.drawArc(var7, 180.0F, -var8 * 90.0F * (float)this.arcDirectionFactor, true, var2);
      var1.translate(var3 - var4 * 2.0F, 0.0F);
      var1.drawArc(var7, 0.0F, var8 * 90.0F * (float)this.arcDirectionFactor, true, var2);
      var1.restore();
   }

   private int getSize() {
      return ((CircularProgressIndicatorSpec)this.spec).indicatorSize + ((CircularProgressIndicatorSpec)this.spec).indicatorInset * 2;
   }

   public void adjustCanvas(Canvas var1, float var2) {
      float var4 = (float)((CircularProgressIndicatorSpec)this.spec).indicatorSize / 2.0F + (float)((CircularProgressIndicatorSpec)this.spec).indicatorInset;
      var1.translate(var4, var4);
      var1.rotate(-90.0F);
      float var3 = -var4;
      var1.clipRect(var3, var3, var4, var4);
      byte var5;
      if (((CircularProgressIndicatorSpec)this.spec).indicatorDirection == 0) {
         var5 = 1;
      } else {
         var5 = -1;
      }

      this.arcDirectionFactor = var5;
      this.displayedTrackThickness = (float)((CircularProgressIndicatorSpec)this.spec).trackThickness * var2;
      this.displayedCornerRadius = (float)((CircularProgressIndicatorSpec)this.spec).trackCornerRadius * var2;
      this.adjustedRadius = (float)(((CircularProgressIndicatorSpec)this.spec).indicatorSize - ((CircularProgressIndicatorSpec)this.spec).trackThickness) / 2.0F;
      if ((!this.drawable.isShowing() || ((CircularProgressIndicatorSpec)this.spec).showAnimationBehavior != 2) && (!this.drawable.isHiding() || ((CircularProgressIndicatorSpec)this.spec).hideAnimationBehavior != 1)) {
         if (this.drawable.isShowing() && ((CircularProgressIndicatorSpec)this.spec).showAnimationBehavior == 1 || this.drawable.isHiding() && ((CircularProgressIndicatorSpec)this.spec).hideAnimationBehavior == 2) {
            this.adjustedRadius -= (1.0F - var2) * (float)((CircularProgressIndicatorSpec)this.spec).trackThickness / 2.0F;
         }
      } else {
         this.adjustedRadius += (1.0F - var2) * (float)((CircularProgressIndicatorSpec)this.spec).trackThickness / 2.0F;
      }

   }

   void fillIndicator(Canvas var1, Paint var2, float var3, float var4, int var5) {
      if (var3 != var4) {
         var2.setStyle(Style.STROKE);
         var2.setStrokeCap(Cap.BUTT);
         var2.setAntiAlias(true);
         var2.setColor(var5);
         var2.setStrokeWidth(this.displayedTrackThickness);
         var5 = this.arcDirectionFactor;
         float var6 = var3 * 360.0F * (float)var5;
         if (var4 >= var3) {
            var3 = var4 - var3;
         } else {
            var3 = var4 + 1.0F - var3;
         }

         var3 = var3 * 360.0F * (float)var5;
         var4 = this.adjustedRadius;
         var1.drawArc(new RectF(-var4, -var4, var4, var4), var6, var3, false, var2);
         if (this.displayedCornerRadius > 0.0F && Math.abs(var3) < 360.0F) {
            var2.setStyle(Style.FILL);
            var4 = this.displayedCornerRadius;
            RectF var7 = new RectF(-var4, -var4, var4, var4);
            this.drawRoundedEnd(var1, var2, this.displayedTrackThickness, this.displayedCornerRadius, var6, true, var7);
            this.drawRoundedEnd(var1, var2, this.displayedTrackThickness, this.displayedCornerRadius, var6 + var3, false, var7);
         }

      }
   }

   void fillTrack(Canvas var1, Paint var2) {
      int var4 = MaterialColors.compositeARGBWithAlpha(((CircularProgressIndicatorSpec)this.spec).trackColor, this.drawable.getAlpha());
      var2.setStyle(Style.STROKE);
      var2.setStrokeCap(Cap.BUTT);
      var2.setAntiAlias(true);
      var2.setColor(var4);
      var2.setStrokeWidth(this.displayedTrackThickness);
      float var3 = this.adjustedRadius;
      var1.drawArc(new RectF(-var3, -var3, var3, var3), 0.0F, 360.0F, false, var2);
   }

   public int getPreferredHeight() {
      return this.getSize();
   }

   public int getPreferredWidth() {
      return this.getSize();
   }
}
