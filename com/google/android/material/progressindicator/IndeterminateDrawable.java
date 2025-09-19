package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build.VERSION;

public final class IndeterminateDrawable<S extends BaseProgressIndicatorSpec> extends DrawableWithAnimatedVisibilityChange {
   private IndeterminateAnimatorDelegate<ObjectAnimator> animatorDelegate;
   private DrawingDelegate<S> drawingDelegate;

   IndeterminateDrawable(Context var1, BaseProgressIndicatorSpec var2, DrawingDelegate<S> var3, IndeterminateAnimatorDelegate<ObjectAnimator> var4) {
      super(var1, var2);
      this.setDrawingDelegate(var3);
      this.setAnimatorDelegate(var4);
   }

   public static IndeterminateDrawable<CircularProgressIndicatorSpec> createCircularDrawable(Context var0, CircularProgressIndicatorSpec var1) {
      return new IndeterminateDrawable(var0, var1, new CircularDrawingDelegate(var1), new CircularIndeterminateAnimatorDelegate(var1));
   }

   public static IndeterminateDrawable<LinearProgressIndicatorSpec> createLinearDrawable(Context var0, LinearProgressIndicatorSpec var1) {
      LinearDrawingDelegate var3 = new LinearDrawingDelegate(var1);
      Object var2;
      if (var1.indeterminateAnimationType == 0) {
         var2 = new LinearIndeterminateContiguousAnimatorDelegate(var1);
      } else {
         var2 = new LinearIndeterminateDisjointAnimatorDelegate(var0, var1);
      }

      return new IndeterminateDrawable(var0, var1, var3, (IndeterminateAnimatorDelegate)var2);
   }

   public void draw(Canvas var1) {
      Rect var4 = new Rect();
      if (!this.getBounds().isEmpty() && this.isVisible() && var1.getClipBounds(var4)) {
         var1.save();
         this.drawingDelegate.validateSpecAndAdjustCanvas(var1, this.getGrowFraction());
         this.drawingDelegate.fillTrack(var1, this.paint);

         for(int var2 = 0; var2 < this.animatorDelegate.segmentColors.length; ++var2) {
            DrawingDelegate var6 = this.drawingDelegate;
            Paint var5 = this.paint;
            float[] var7 = this.animatorDelegate.segmentPositions;
            int var3 = var2 * 2;
            var6.fillIndicator(var1, var5, var7[var3], this.animatorDelegate.segmentPositions[var3 + 1], this.animatorDelegate.segmentColors[var2]);
         }

         var1.restore();
      }

   }

   IndeterminateAnimatorDelegate<ObjectAnimator> getAnimatorDelegate() {
      return this.animatorDelegate;
   }

   DrawingDelegate<S> getDrawingDelegate() {
      return this.drawingDelegate;
   }

   public int getIntrinsicHeight() {
      return this.drawingDelegate.getPreferredHeight();
   }

   public int getIntrinsicWidth() {
      return this.drawingDelegate.getPreferredWidth();
   }

   void setAnimatorDelegate(IndeterminateAnimatorDelegate<ObjectAnimator> var1) {
      this.animatorDelegate = var1;
      var1.registerDrawable(this);
   }

   void setDrawingDelegate(DrawingDelegate<S> var1) {
      this.drawingDelegate = var1;
      var1.registerDrawable(this);
   }

   boolean setVisibleInternal(boolean var1, boolean var2, boolean var3) {
      var2 = super.setVisibleInternal(var1, var2, var3);
      if (!this.isRunning()) {
         this.animatorDelegate.cancelAnimatorImmediately();
      }

      float var4 = this.animatorDurationScaleProvider.getSystemAnimatorDurationScale(this.context.getContentResolver());
      if (var1 && (var3 || VERSION.SDK_INT <= 21 && var4 > 0.0F)) {
         this.animatorDelegate.startAnimator();
      }

      return var2;
   }
}
