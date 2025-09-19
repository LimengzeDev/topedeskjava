package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.util.Property;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.color.MaterialColors;
import java.util.Arrays;

final class LinearIndeterminateContiguousAnimatorDelegate extends IndeterminateAnimatorDelegate<ObjectAnimator> {
   private static final Property<LinearIndeterminateContiguousAnimatorDelegate, Float> ANIMATION_FRACTION = new Property<LinearIndeterminateContiguousAnimatorDelegate, Float>(Float.class, "animationFraction") {
      public Float get(LinearIndeterminateContiguousAnimatorDelegate var1) {
         return var1.getAnimationFraction();
      }

      public void set(LinearIndeterminateContiguousAnimatorDelegate var1, Float var2) {
         var1.setAnimationFraction(var2);
      }
   };
   private static final int DURATION_PER_CYCLE_IN_MS = 333;
   private static final int TOTAL_DURATION_IN_MS = 667;
   private float animationFraction;
   private ObjectAnimator animator;
   private final BaseProgressIndicatorSpec baseSpec;
   private boolean dirtyColors;
   private FastOutSlowInInterpolator interpolator;
   private int newIndicatorColorIndex = 1;

   public LinearIndeterminateContiguousAnimatorDelegate(LinearProgressIndicatorSpec var1) {
      super(3);
      this.baseSpec = var1;
      this.interpolator = new FastOutSlowInInterpolator();
   }

   private float getAnimationFraction() {
      return this.animationFraction;
   }

   private void maybeInitializeAnimators() {
      if (this.animator == null) {
         ObjectAnimator var1 = ObjectAnimator.ofFloat(this, ANIMATION_FRACTION, new float[]{0.0F, 1.0F});
         this.animator = var1;
         var1.setDuration(333L);
         this.animator.setInterpolator((TimeInterpolator)null);
         this.animator.setRepeatCount(-1);
         this.animator.addListener(new AnimatorListenerAdapter(this) {
            final LinearIndeterminateContiguousAnimatorDelegate this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationRepeat(Animator var1) {
               super.onAnimationRepeat(var1);
               LinearIndeterminateContiguousAnimatorDelegate var2 = this.this$0;
               var2.newIndicatorColorIndex = (var2.newIndicatorColorIndex + 1) % this.this$0.baseSpec.indicatorColors.length;
               this.this$0.dirtyColors = true;
            }
         });
      }

   }

   private void maybeUpdateSegmentColors() {
      if (this.dirtyColors && this.segmentPositions[3] < 1.0F) {
         this.segmentColors[2] = this.segmentColors[1];
         this.segmentColors[1] = this.segmentColors[0];
         this.segmentColors[0] = MaterialColors.compositeARGBWithAlpha(this.baseSpec.indicatorColors[this.newIndicatorColorIndex], this.drawable.getAlpha());
         this.dirtyColors = false;
      }

   }

   private void updateSegmentPositions(int var1) {
      this.segmentPositions[0] = 0.0F;
      float var2 = this.getFractionInRange(var1, 0, 667);
      float[] var5 = this.segmentPositions;
      float[] var4 = this.segmentPositions;
      float var3 = this.interpolator.getInterpolation(var2);
      var4[2] = var3;
      var5[1] = var3;
      var5 = this.segmentPositions;
      var4 = this.segmentPositions;
      var2 = this.interpolator.getInterpolation(var2 + 0.49925038F);
      var4[4] = var2;
      var5[3] = var2;
      this.segmentPositions[5] = 1.0F;
   }

   public void cancelAnimatorImmediately() {
      ObjectAnimator var1 = this.animator;
      if (var1 != null) {
         var1.cancel();
      }

   }

   public void invalidateSpecValues() {
      this.resetPropertiesForNewStart();
   }

   public void registerAnimatorsCompleteCallback(Animatable2Compat.AnimationCallback var1) {
   }

   public void requestCancelAnimatorAfterCurrentCycle() {
   }

   void resetPropertiesForNewStart() {
      this.dirtyColors = true;
      this.newIndicatorColorIndex = 1;
      Arrays.fill(this.segmentColors, MaterialColors.compositeARGBWithAlpha(this.baseSpec.indicatorColors[0], this.drawable.getAlpha()));
   }

   void setAnimationFraction(float var1) {
      this.animationFraction = var1;
      this.updateSegmentPositions((int)(var1 * 333.0F));
      this.maybeUpdateSegmentColors();
      this.drawable.invalidateSelf();
   }

   public void startAnimator() {
      this.maybeInitializeAnimators();
      this.resetPropertiesForNewStart();
      this.animator.start();
   }

   public void unregisterAnimatorsCompleteCallback() {
   }
}
