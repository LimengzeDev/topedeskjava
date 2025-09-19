package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.Property;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.animation.AnimationUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

abstract class DrawableWithAnimatedVisibilityChange extends Drawable implements Animatable2Compat {
   private static final boolean DEFAULT_DRAWABLE_RESTART = false;
   private static final int GROW_DURATION = 500;
   private static final Property<DrawableWithAnimatedVisibilityChange, Float> GROW_FRACTION = new Property<DrawableWithAnimatedVisibilityChange, Float>(Float.class, "growFraction") {
      public Float get(DrawableWithAnimatedVisibilityChange var1) {
         return var1.getGrowFraction();
      }

      public void set(DrawableWithAnimatedVisibilityChange var1, Float var2) {
         var1.setGrowFraction(var2);
      }
   };
   private List<Animatable2Compat.AnimationCallback> animationCallbacks;
   AnimatorDurationScaleProvider animatorDurationScaleProvider;
   final BaseProgressIndicatorSpec baseSpec;
   final Context context;
   private float growFraction;
   private ValueAnimator hideAnimator;
   private boolean ignoreCallbacks;
   private Animatable2Compat.AnimationCallback internalAnimationCallback;
   private float mockGrowFraction;
   private boolean mockHideAnimationRunning;
   private boolean mockShowAnimationRunning;
   final Paint paint = new Paint();
   private ValueAnimator showAnimator;
   private int totalAlpha;

   DrawableWithAnimatedVisibilityChange(Context var1, BaseProgressIndicatorSpec var2) {
      this.context = var1;
      this.baseSpec = var2;
      this.animatorDurationScaleProvider = new AnimatorDurationScaleProvider();
      this.setAlpha(255);
   }

   private void dispatchAnimationEnd() {
      Animatable2Compat.AnimationCallback var1 = this.internalAnimationCallback;
      if (var1 != null) {
         var1.onAnimationEnd(this);
      }

      List var2 = this.animationCallbacks;
      if (var2 != null && !this.ignoreCallbacks) {
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            ((Animatable2Compat.AnimationCallback)var3.next()).onAnimationEnd(this);
         }
      }

   }

   private void dispatchAnimationStart() {
      Animatable2Compat.AnimationCallback var1 = this.internalAnimationCallback;
      if (var1 != null) {
         var1.onAnimationStart(this);
      }

      List var2 = this.animationCallbacks;
      if (var2 != null && !this.ignoreCallbacks) {
         Iterator var3 = var2.iterator();

         while(var3.hasNext()) {
            ((Animatable2Compat.AnimationCallback)var3.next()).onAnimationStart(this);
         }
      }

   }

   private void endAnimatorWithoutCallbacks(ValueAnimator... var1) {
      boolean var4 = this.ignoreCallbacks;
      this.ignoreCallbacks = true;
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var1[var2].end();
      }

      this.ignoreCallbacks = var4;
   }

   private void maybeInitializeAnimators() {
      ObjectAnimator var1;
      if (this.showAnimator == null) {
         var1 = ObjectAnimator.ofFloat(this, GROW_FRACTION, new float[]{0.0F, 1.0F});
         this.showAnimator = var1;
         var1.setDuration(500L);
         this.showAnimator.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
         this.setShowAnimator(this.showAnimator);
      }

      if (this.hideAnimator == null) {
         var1 = ObjectAnimator.ofFloat(this, GROW_FRACTION, new float[]{1.0F, 0.0F});
         this.hideAnimator = var1;
         var1.setDuration(500L);
         this.hideAnimator.setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
         this.setHideAnimator(this.hideAnimator);
      }

   }

   private void setHideAnimator(ValueAnimator var1) {
      ValueAnimator var2 = this.hideAnimator;
      if (var2 != null && var2.isRunning()) {
         throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
      } else {
         this.hideAnimator = var1;
         var1.addListener(new AnimatorListenerAdapter(this) {
            final DrawableWithAnimatedVisibilityChange this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationEnd(Animator var1) {
               super.onAnimationEnd(var1);
               this.this$0.setVisible(false, false);
               this.this$0.dispatchAnimationEnd();
            }
         });
      }
   }

   private void setShowAnimator(ValueAnimator var1) {
      ValueAnimator var2 = this.showAnimator;
      if (var2 != null && var2.isRunning()) {
         throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
      } else {
         this.showAnimator = var1;
         var1.addListener(new AnimatorListenerAdapter(this) {
            final DrawableWithAnimatedVisibilityChange this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationStart(Animator var1) {
               super.onAnimationStart(var1);
               this.this$0.dispatchAnimationStart();
            }
         });
      }
   }

   public void clearAnimationCallbacks() {
      this.animationCallbacks.clear();
      this.animationCallbacks = null;
   }

   public int getAlpha() {
      return this.totalAlpha;
   }

   float getGrowFraction() {
      if (!this.baseSpec.isShowAnimationEnabled() && !this.baseSpec.isHideAnimationEnabled()) {
         return 1.0F;
      } else {
         return !this.mockHideAnimationRunning && !this.mockShowAnimationRunning ? this.growFraction : this.mockGrowFraction;
      }
   }

   ValueAnimator getHideAnimator() {
      return this.hideAnimator;
   }

   public int getOpacity() {
      return -3;
   }

   public boolean hideNow() {
      return this.setVisible(false, false, false);
   }

   public boolean isHiding() {
      ValueAnimator var2 = this.hideAnimator;
      boolean var1;
      if ((var2 == null || !var2.isRunning()) && !this.mockHideAnimationRunning) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isRunning() {
      boolean var1;
      if (!this.isShowing() && !this.isHiding()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isShowing() {
      ValueAnimator var2 = this.showAnimator;
      boolean var1;
      if ((var2 == null || !var2.isRunning()) && !this.mockShowAnimationRunning) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public void registerAnimationCallback(Animatable2Compat.AnimationCallback var1) {
      if (this.animationCallbacks == null) {
         this.animationCallbacks = new ArrayList();
      }

      if (!this.animationCallbacks.contains(var1)) {
         this.animationCallbacks.add(var1);
      }

   }

   public void setAlpha(int var1) {
      this.totalAlpha = var1;
      this.invalidateSelf();
   }

   public void setColorFilter(ColorFilter var1) {
      this.paint.setColorFilter(var1);
      this.invalidateSelf();
   }

   void setGrowFraction(float var1) {
      if (this.growFraction != var1) {
         this.growFraction = var1;
         this.invalidateSelf();
      }

   }

   void setInternalAnimationCallback(Animatable2Compat.AnimationCallback var1) {
      this.internalAnimationCallback = var1;
   }

   void setMockHideAnimationRunning(boolean var1, float var2) {
      this.mockHideAnimationRunning = var1;
      this.mockGrowFraction = var2;
   }

   void setMockShowAnimationRunning(boolean var1, float var2) {
      this.mockShowAnimationRunning = var1;
      this.mockGrowFraction = var2;
   }

   public boolean setVisible(boolean var1, boolean var2) {
      return this.setVisible(var1, var2, true);
   }

   public boolean setVisible(boolean var1, boolean var2, boolean var3) {
      float var4 = this.animatorDurationScaleProvider.getSystemAnimatorDurationScale(this.context.getContentResolver());
      if (var3 && var4 > 0.0F) {
         var3 = true;
      } else {
         var3 = false;
      }

      return this.setVisibleInternal(var1, var2, var3);
   }

   boolean setVisibleInternal(boolean var1, boolean var2, boolean var3) {
      this.maybeInitializeAnimators();
      if (!this.isVisible() && !var1) {
         return false;
      } else {
         ValueAnimator var4;
         if (var1) {
            var4 = this.showAnimator;
         } else {
            var4 = this.hideAnimator;
         }

         if (!var3) {
            if (var4.isRunning()) {
               var4.end();
            } else {
               this.endAnimatorWithoutCallbacks(var4);
            }

            return super.setVisible(var1, false);
         } else if (var3 && var4.isRunning()) {
            return false;
         } else {
            if (var1 && !super.setVisible(var1, false)) {
               var3 = false;
            } else {
               var3 = true;
            }

            if (var1) {
               var1 = this.baseSpec.isShowAnimationEnabled();
            } else {
               var1 = this.baseSpec.isHideAnimationEnabled();
            }

            if (!var1) {
               this.endAnimatorWithoutCallbacks(var4);
               return var3;
            } else {
               if (!var2 && VERSION.SDK_INT >= 19 && var4.isPaused()) {
                  var4.resume();
               } else {
                  var4.start();
               }

               return var3;
            }
         }
      }
   }

   public void start() {
      this.setVisibleInternal(true, true, false);
   }

   public void stop() {
      this.setVisibleInternal(false, true, false);
   }

   public boolean unregisterAnimationCallback(Animatable2Compat.AnimationCallback var1) {
      List var2 = this.animationCallbacks;
      if (var2 != null && var2.contains(var1)) {
         this.animationCallbacks.remove(var1);
         if (this.animationCallbacks.isEmpty()) {
            this.animationCallbacks = null;
         }

         return true;
      } else {
         return false;
      }
   }
}
