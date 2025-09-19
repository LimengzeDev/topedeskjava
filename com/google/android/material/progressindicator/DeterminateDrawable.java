package com.google.android.material.progressindicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.google.android.material.color.MaterialColors;

public final class DeterminateDrawable<S extends BaseProgressIndicatorSpec> extends DrawableWithAnimatedVisibilityChange {
   private static final FloatPropertyCompat<DeterminateDrawable> INDICATOR_LENGTH_IN_LEVEL = new FloatPropertyCompat<DeterminateDrawable>("indicatorLevel") {
      public float getValue(DeterminateDrawable var1) {
         return var1.getIndicatorFraction() * 10000.0F;
      }

      public void setValue(DeterminateDrawable var1, float var2) {
         var1.setIndicatorFraction(var2 / 10000.0F);
      }
   };
   private static final int MAX_DRAWABLE_LEVEL = 10000;
   private static final float SPRING_FORCE_STIFFNESS = 50.0F;
   private DrawingDelegate<S> drawingDelegate;
   private float indicatorFraction;
   private boolean skipAnimationOnLevelChange = false;
   private final SpringAnimation springAnimator;
   private final SpringForce springForce;

   DeterminateDrawable(Context var1, BaseProgressIndicatorSpec var2, DrawingDelegate<S> var3) {
      super(var1, var2);
      this.setDrawingDelegate(var3);
      SpringForce var4 = new SpringForce();
      this.springForce = var4;
      var4.setDampingRatio(1.0F);
      var4.setStiffness(50.0F);
      SpringAnimation var5 = new SpringAnimation(this, INDICATOR_LENGTH_IN_LEVEL);
      this.springAnimator = var5;
      var5.setSpring(var4);
      this.setGrowFraction(1.0F);
   }

   public static DeterminateDrawable<CircularProgressIndicatorSpec> createCircularDrawable(Context var0, CircularProgressIndicatorSpec var1) {
      return new DeterminateDrawable(var0, var1, new CircularDrawingDelegate(var1));
   }

   public static DeterminateDrawable<LinearProgressIndicatorSpec> createLinearDrawable(Context var0, LinearProgressIndicatorSpec var1) {
      return new DeterminateDrawable(var0, var1, new LinearDrawingDelegate(var1));
   }

   private float getIndicatorFraction() {
      return this.indicatorFraction;
   }

   private void setIndicatorFraction(float var1) {
      this.indicatorFraction = var1;
      this.invalidateSelf();
   }

   public void draw(Canvas var1) {
      Rect var3 = new Rect();
      if (!this.getBounds().isEmpty() && this.isVisible() && var1.getClipBounds(var3)) {
         var1.save();
         this.drawingDelegate.validateSpecAndAdjustCanvas(var1, this.getGrowFraction());
         this.drawingDelegate.fillTrack(var1, this.paint);
         int var2 = MaterialColors.compositeARGBWithAlpha(this.baseSpec.indicatorColors[0], this.getAlpha());
         this.drawingDelegate.fillIndicator(var1, this.paint, 0.0F, this.getIndicatorFraction(), var2);
         var1.restore();
      }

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

   public void jumpToCurrentState() {
      this.springAnimator.cancel();
      this.setIndicatorFraction((float)this.getLevel() / 10000.0F);
   }

   protected boolean onLevelChange(int var1) {
      if (this.skipAnimationOnLevelChange) {
         this.springAnimator.cancel();
         this.setIndicatorFraction((float)var1 / 10000.0F);
      } else {
         this.springAnimator.setStartValue(this.getIndicatorFraction() * 10000.0F);
         this.springAnimator.animateToFinalPosition((float)var1);
      }

      return true;
   }

   void setDrawingDelegate(DrawingDelegate<S> var1) {
      this.drawingDelegate = var1;
      var1.registerDrawable(this);
   }

   void setLevelByFraction(float var1) {
      this.setLevel((int)(var1 * 10000.0F));
   }

   boolean setVisibleInternal(boolean var1, boolean var2, boolean var3) {
      var1 = super.setVisibleInternal(var1, var2, var3);
      float var4 = this.animatorDurationScaleProvider.getSystemAnimatorDurationScale(this.context.getContentResolver());
      if (var4 == 0.0F) {
         this.skipAnimationOnLevelChange = true;
      } else {
         this.skipAnimationOnLevelChange = false;
         this.springForce.setStiffness(50.0F / var4);
      }

      return var1;
   }
}
