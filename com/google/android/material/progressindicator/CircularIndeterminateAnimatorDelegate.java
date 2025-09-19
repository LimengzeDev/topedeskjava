package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.util.Property;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.google.android.material.color.MaterialColors;

final class CircularIndeterminateAnimatorDelegate extends IndeterminateAnimatorDelegate<ObjectAnimator> {
   private static final Property<CircularIndeterminateAnimatorDelegate, Float> ANIMATION_FRACTION = new Property<CircularIndeterminateAnimatorDelegate, Float>(Float.class, "animationFraction") {
      public Float get(CircularIndeterminateAnimatorDelegate var1) {
         return var1.getAnimationFraction();
      }

      public void set(CircularIndeterminateAnimatorDelegate var1, Float var2) {
         var1.setAnimationFraction(var2);
      }
   };
   private static final Property<CircularIndeterminateAnimatorDelegate, Float> COMPLETE_END_FRACTION = new Property<CircularIndeterminateAnimatorDelegate, Float>(Float.class, "completeEndFraction") {
      public Float get(CircularIndeterminateAnimatorDelegate var1) {
         return var1.getCompleteEndFraction();
      }

      public void set(CircularIndeterminateAnimatorDelegate var1, Float var2) {
         var1.setCompleteEndFraction(var2);
      }
   };
   private static final int CONSTANT_ROTATION_DEGREES = 1520;
   private static final int[] DELAY_TO_COLLAPSE_IN_MS = new int[]{667, 2017, 3367, 4717};
   private static final int[] DELAY_TO_EXPAND_IN_MS = new int[]{0, 1350, 2700, 4050};
   private static final int[] DELAY_TO_FADE_IN_MS = new int[]{1000, 2350, 3700, 5050};
   private static final int DURATION_TO_COLLAPSE_IN_MS = 667;
   private static final int DURATION_TO_COMPLETE_END_IN_MS = 333;
   private static final int DURATION_TO_EXPAND_IN_MS = 667;
   private static final int DURATION_TO_FADE_IN_MS = 333;
   private static final int EXTRA_DEGREES_PER_CYCLE = 250;
   private static final int TAIL_DEGREES_OFFSET = -20;
   private static final int TOTAL_CYCLES = 4;
   private static final int TOTAL_DURATION_IN_MS = 5400;
   private float animationFraction;
   private ObjectAnimator animator;
   Animatable2Compat.AnimationCallback animatorCompleteCallback = null;
   private final BaseProgressIndicatorSpec baseSpec;
   private ObjectAnimator completeEndAnimator;
   private float completeEndFraction;
   private int indicatorColorIndexOffset = 0;
   private final FastOutSlowInInterpolator interpolator;

   public CircularIndeterminateAnimatorDelegate(CircularProgressIndicatorSpec var1) {
      super(1);
      this.baseSpec = var1;
      this.interpolator = new FastOutSlowInInterpolator();
   }

   private float getAnimationFraction() {
      return this.animationFraction;
   }

   private float getCompleteEndFraction() {
      return this.completeEndFraction;
   }

   private void maybeInitializeAnimators() {
      ObjectAnimator var1;
      if (this.animator == null) {
         var1 = ObjectAnimator.ofFloat(this, ANIMATION_FRACTION, new float[]{0.0F, 1.0F});
         this.animator = var1;
         var1.setDuration(5400L);
         this.animator.setInterpolator((TimeInterpolator)null);
         this.animator.setRepeatCount(-1);
         this.animator.addListener(new AnimatorListenerAdapter(this) {
            final CircularIndeterminateAnimatorDelegate this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationRepeat(Animator var1) {
               super.onAnimationRepeat(var1);
               CircularIndeterminateAnimatorDelegate var2 = this.this$0;
               var2.indicatorColorIndexOffset = (var2.indicatorColorIndexOffset + 4) % this.this$0.baseSpec.indicatorColors.length;
            }
         });
      }

      if (this.completeEndAnimator == null) {
         var1 = ObjectAnimator.ofFloat(this, COMPLETE_END_FRACTION, new float[]{0.0F, 1.0F});
         this.completeEndAnimator = var1;
         var1.setDuration(333L);
         this.completeEndAnimator.setInterpolator(this.interpolator);
         this.completeEndAnimator.addListener(new AnimatorListenerAdapter(this) {
            final CircularIndeterminateAnimatorDelegate this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationEnd(Animator var1) {
               super.onAnimationEnd(var1);
               this.this$0.cancelAnimatorImmediately();
               this.this$0.animatorCompleteCallback.onAnimationEnd(this.this$0.drawable);
            }
         });
      }

   }

   private void maybeUpdateSegmentColors(int var1) {
      for(int var3 = 0; var3 < 4; ++var3) {
         float var2 = this.getFractionInRange(var1, DELAY_TO_FADE_IN_MS[var3], 333);
         if (var2 >= 0.0F && var2 <= 1.0F) {
            var3 = (var3 + this.indicatorColorIndexOffset) % this.baseSpec.indicatorColors.length;
            int var4 = this.baseSpec.indicatorColors.length;
            var1 = MaterialColors.compositeARGBWithAlpha(this.baseSpec.indicatorColors[var3], this.drawable.getAlpha());
            var3 = MaterialColors.compositeARGBWithAlpha(this.baseSpec.indicatorColors[(var3 + 1) % var4], this.drawable.getAlpha());
            var2 = this.interpolator.getInterpolation(var2);
            this.segmentColors[0] = ArgbEvaluatorCompat.getInstance().evaluate(var2, var1, var3);
            break;
         }
      }

   }

   private void setCompleteEndFraction(float var1) {
      this.completeEndFraction = var1;
   }

   private void updateSegmentPositions(int var1) {
      this.segmentPositions[0] = this.animationFraction * 1520.0F - 20.0F;
      this.segmentPositions[1] = this.animationFraction * 1520.0F;

      float[] var4;
      for(int var3 = 0; var3 < 4; ++var3) {
         float var2 = this.getFractionInRange(var1, DELAY_TO_EXPAND_IN_MS[var3], 667);
         var4 = this.segmentPositions;
         var4[1] += this.interpolator.getInterpolation(var2) * 250.0F;
         var2 = this.getFractionInRange(var1, DELAY_TO_COLLAPSE_IN_MS[var3], 667);
         var4 = this.segmentPositions;
         var4[0] += this.interpolator.getInterpolation(var2) * 250.0F;
      }

      var4 = this.segmentPositions;
      var4[0] += (this.segmentPositions[1] - this.segmentPositions[0]) * this.completeEndFraction;
      var4 = this.segmentPositions;
      var4[0] /= 360.0F;
      var4 = this.segmentPositions;
      var4[1] /= 360.0F;
   }

   void cancelAnimatorImmediately() {
      ObjectAnimator var1 = this.animator;
      if (var1 != null) {
         var1.cancel();
      }

   }

   public void invalidateSpecValues() {
      this.resetPropertiesForNewStart();
   }

   public void registerAnimatorsCompleteCallback(Animatable2Compat.AnimationCallback var1) {
      this.animatorCompleteCallback = var1;
   }

   void requestCancelAnimatorAfterCurrentCycle() {
      if (!this.completeEndAnimator.isRunning()) {
         if (this.drawable.isVisible()) {
            this.completeEndAnimator.start();
         } else {
            this.cancelAnimatorImmediately();
         }

      }
   }

   void resetPropertiesForNewStart() {
      this.indicatorColorIndexOffset = 0;
      this.segmentColors[0] = MaterialColors.compositeARGBWithAlpha(this.baseSpec.indicatorColors[0], this.drawable.getAlpha());
      this.completeEndFraction = 0.0F;
   }

   void setAnimationFraction(float var1) {
      this.animationFraction = var1;
      int var2 = (int)(var1 * 5400.0F);
      this.updateSegmentPositions(var2);
      this.maybeUpdateSegmentColors(var2);
      this.drawable.invalidateSelf();
   }

   void startAnimator() {
      this.maybeInitializeAnimators();
      this.resetPropertiesForNewStart();
      this.animator.start();
   }

   public void unregisterAnimatorsCompleteCallback() {
      this.animatorCompleteCallback = null;
   }
}
