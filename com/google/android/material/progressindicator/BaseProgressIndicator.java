package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.widget.ProgressBar;
import androidx.core.view.ViewCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

public abstract class BaseProgressIndicator<S extends BaseProgressIndicatorSpec> extends ProgressBar {
   static final float DEFAULT_OPACITY = 0.2F;
   static final int DEF_STYLE_RES;
   public static final int HIDE_INWARD = 2;
   public static final int HIDE_NONE = 0;
   public static final int HIDE_OUTWARD = 1;
   static final int MAX_ALPHA = 255;
   static final int MAX_HIDE_DELAY = 1000;
   public static final int SHOW_INWARD = 2;
   public static final int SHOW_NONE = 0;
   public static final int SHOW_OUTWARD = 1;
   AnimatorDurationScaleProvider animatorDurationScaleProvider;
   private final Runnable delayedHide = new Runnable(this) {
      final BaseProgressIndicator this$0;

      {
         this.this$0 = var1;
      }

      public void run() {
         this.this$0.internalHide();
         this.this$0.lastShowStartTime = -1L;
      }
   };
   private final Runnable delayedShow = new Runnable(this) {
      final BaseProgressIndicator this$0;

      {
         this.this$0 = var1;
      }

      public void run() {
         this.this$0.internalShow();
      }
   };
   private final Animatable2Compat.AnimationCallback hideAnimationCallback = new Animatable2Compat.AnimationCallback(this) {
      final BaseProgressIndicator this$0;

      {
         this.this$0 = var1;
      }

      public void onAnimationEnd(Drawable var1) {
         super.onAnimationEnd(var1);
         if (!this.this$0.isIndeterminateModeChangeRequested) {
            BaseProgressIndicator var2 = this.this$0;
            var2.setVisibility(var2.visibilityAfterHide);
         }

      }
   };
   private boolean isIndeterminateModeChangeRequested = false;
   private boolean isParentDoneInitializing;
   private long lastShowStartTime = -1L;
   private final int minHideDelay;
   private final int showDelay;
   S spec;
   private int storedProgress;
   private boolean storedProgressAnimated;
   private final Animatable2Compat.AnimationCallback switchIndeterminateModeCallback = new Animatable2Compat.AnimationCallback(this) {
      final BaseProgressIndicator this$0;

      {
         this.this$0 = var1;
      }

      public void onAnimationEnd(Drawable var1) {
         this.this$0.setIndeterminate(false);
         this.this$0.setProgressCompat(0, false);
         BaseProgressIndicator var2 = this.this$0;
         var2.setProgressCompat(var2.storedProgress, this.this$0.storedProgressAnimated);
      }
   };
   private int visibilityAfterHide = 4;

   static {
      DEF_STYLE_RES = R.style.Widget_MaterialComponents_ProgressIndicator;
   }

   protected BaseProgressIndicator(Context var1, AttributeSet var2, int var3, int var4) {
      super(MaterialThemeOverlay.wrap(var1, var2, var3, DEF_STYLE_RES), var2, var3);
      var1 = this.getContext();
      this.spec = this.createSpec(var1, var2);
      TypedArray var5 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.BaseProgressIndicator, var3, var4);
      this.showDelay = var5.getInt(R.styleable.BaseProgressIndicator_showDelay, -1);
      this.minHideDelay = Math.min(var5.getInt(R.styleable.BaseProgressIndicator_minHideDelay, -1), 1000);
      var5.recycle();
      this.animatorDurationScaleProvider = new AnimatorDurationScaleProvider();
      this.isParentDoneInitializing = true;
   }

   private DrawingDelegate<S> getCurrentDrawingDelegate() {
      boolean var1 = this.isIndeterminate();
      DrawingDelegate var2 = null;
      Object var3 = null;
      if (var1) {
         if (this.getIndeterminateDrawable() == null) {
            var2 = (DrawingDelegate)var3;
         } else {
            var2 = this.getIndeterminateDrawable().getDrawingDelegate();
         }

         return var2;
      } else {
         if (this.getProgressDrawable() != null) {
            var2 = this.getProgressDrawable().getDrawingDelegate();
         }

         return var2;
      }
   }

   private void internalHide() {
      ((DrawableWithAnimatedVisibilityChange)this.getCurrentDrawable()).setVisible(false, false, true);
      if (this.isNoLongerNeedToBeVisible()) {
         this.setVisibility(4);
      }

   }

   private void internalShow() {
      if (this.minHideDelay > 0) {
         this.lastShowStartTime = SystemClock.uptimeMillis();
      }

      this.setVisibility(0);
   }

   private boolean isNoLongerNeedToBeVisible() {
      boolean var1;
      if ((this.getProgressDrawable() == null || !this.getProgressDrawable().isVisible()) && (this.getIndeterminateDrawable() == null || !this.getIndeterminateDrawable().isVisible())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void registerAnimationCallbacks() {
      if (this.getProgressDrawable() != null && this.getIndeterminateDrawable() != null) {
         this.getIndeterminateDrawable().getAnimatorDelegate().registerAnimatorsCompleteCallback(this.switchIndeterminateModeCallback);
      }

      if (this.getProgressDrawable() != null) {
         this.getProgressDrawable().registerAnimationCallback(this.hideAnimationCallback);
      }

      if (this.getIndeterminateDrawable() != null) {
         this.getIndeterminateDrawable().registerAnimationCallback(this.hideAnimationCallback);
      }

   }

   private void unregisterAnimationCallbacks() {
      if (this.getIndeterminateDrawable() != null) {
         this.getIndeterminateDrawable().unregisterAnimationCallback(this.hideAnimationCallback);
         this.getIndeterminateDrawable().getAnimatorDelegate().unregisterAnimatorsCompleteCallback();
      }

      if (this.getProgressDrawable() != null) {
         this.getProgressDrawable().unregisterAnimationCallback(this.hideAnimationCallback);
      }

   }

   protected void applyNewVisibility(boolean var1) {
      if (this.isParentDoneInitializing) {
         ((DrawableWithAnimatedVisibilityChange)this.getCurrentDrawable()).setVisible(this.visibleToUser(), false, var1);
      }
   }

   abstract S createSpec(Context var1, AttributeSet var2);

   public Drawable getCurrentDrawable() {
      Object var1;
      if (this.isIndeterminate()) {
         var1 = this.getIndeterminateDrawable();
      } else {
         var1 = this.getProgressDrawable();
      }

      return (Drawable)var1;
   }

   public int getHideAnimationBehavior() {
      return this.spec.hideAnimationBehavior;
   }

   public IndeterminateDrawable<S> getIndeterminateDrawable() {
      return (IndeterminateDrawable)super.getIndeterminateDrawable();
   }

   public int[] getIndicatorColor() {
      return this.spec.indicatorColors;
   }

   public DeterminateDrawable<S> getProgressDrawable() {
      return (DeterminateDrawable)super.getProgressDrawable();
   }

   public int getShowAnimationBehavior() {
      return this.spec.showAnimationBehavior;
   }

   public int getTrackColor() {
      return this.spec.trackColor;
   }

   public int getTrackCornerRadius() {
      return this.spec.trackCornerRadius;
   }

   public int getTrackThickness() {
      return this.spec.trackThickness;
   }

   public void hide() {
      if (this.getVisibility() != 0) {
         this.removeCallbacks(this.delayedShow);
      } else {
         this.removeCallbacks(this.delayedHide);
         long var3 = SystemClock.uptimeMillis() - this.lastShowStartTime;
         int var2 = this.minHideDelay;
         boolean var1;
         if (var3 >= (long)var2) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            this.delayedHide.run();
         } else {
            this.postDelayed(this.delayedHide, (long)var2 - var3);
         }
      }
   }

   public void invalidate() {
      super.invalidate();
      if (this.getCurrentDrawable() != null) {
         this.getCurrentDrawable().invalidateSelf();
      }

   }

   boolean isEffectivelyVisible() {
      Object var3 = this;

      while(true) {
         int var1 = ((View)var3).getVisibility();
         boolean var2 = false;
         if (var1 != 0) {
            return false;
         }

         ViewParent var4 = ((View)var3).getParent();
         if (var4 == null) {
            if (this.getWindowVisibility() == 0) {
               var2 = true;
            }

            return var2;
         }

         if (!(var4 instanceof View)) {
            return true;
         }

         var3 = (View)var4;
      }
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.registerAnimationCallbacks();
      if (this.visibleToUser()) {
         this.internalShow();
      }

   }

   protected void onDetachedFromWindow() {
      this.removeCallbacks(this.delayedHide);
      this.removeCallbacks(this.delayedShow);
      ((DrawableWithAnimatedVisibilityChange)this.getCurrentDrawable()).hideNow();
      this.unregisterAnimationCallbacks();
      super.onDetachedFromWindow();
   }

   protected void onDraw(Canvas var1) {
      synchronized(this){}

      try {
         int var2 = var1.save();
         if (this.getPaddingLeft() != 0 || this.getPaddingTop() != 0) {
            var1.translate((float)this.getPaddingLeft(), (float)this.getPaddingTop());
         }

         if (this.getPaddingRight() != 0 || this.getPaddingBottom() != 0) {
            var1.clipRect(0, 0, this.getWidth() - (this.getPaddingLeft() + this.getPaddingRight()), this.getHeight() - (this.getPaddingTop() + this.getPaddingBottom()));
         }

         this.getCurrentDrawable().draw(var1);
         var1.restoreToCount(var2);
      } finally {
         ;
      }

   }

   protected void onMeasure(int var1, int var2) {
      synchronized(this){}

      Throwable var10000;
      label425: {
         DrawingDelegate var3;
         boolean var10001;
         try {
            super.onMeasure(var1, var2);
            var3 = this.getCurrentDrawingDelegate();
         } catch (Throwable var59) {
            var10000 = var59;
            var10001 = false;
            break label425;
         }

         if (var3 == null) {
            return;
         }

         try {
            var1 = var3.getPreferredWidth();
            var2 = var3.getPreferredHeight();
         } catch (Throwable var58) {
            var10000 = var58;
            var10001 = false;
            break label425;
         }

         if (var1 < 0) {
            try {
               var1 = this.getMeasuredWidth();
            } catch (Throwable var57) {
               var10000 = var57;
               var10001 = false;
               break label425;
            }
         } else {
            try {
               var1 = var1 + this.getPaddingLeft() + this.getPaddingRight();
            } catch (Throwable var56) {
               var10000 = var56;
               var10001 = false;
               break label425;
            }
         }

         if (var2 < 0) {
            try {
               var2 = this.getMeasuredHeight();
            } catch (Throwable var55) {
               var10000 = var55;
               var10001 = false;
               break label425;
            }
         } else {
            try {
               var2 = var2 + this.getPaddingTop() + this.getPaddingBottom();
            } catch (Throwable var54) {
               var10000 = var54;
               var10001 = false;
               break label425;
            }
         }

         try {
            this.setMeasuredDimension(var1, var2);
         } catch (Throwable var53) {
            var10000 = var53;
            var10001 = false;
            break label425;
         }

         return;
      }

      Throwable var60 = var10000;
      throw var60;
   }

   protected void onVisibilityChanged(View var1, int var2) {
      super.onVisibilityChanged(var1, var2);
      boolean var3;
      if (var2 == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.applyNewVisibility(var3);
   }

   protected void onWindowVisibilityChanged(int var1) {
      super.onWindowVisibilityChanged(var1);
      this.applyNewVisibility(false);
   }

   public void setAnimatorDurationScaleProvider(AnimatorDurationScaleProvider var1) {
      this.animatorDurationScaleProvider = var1;
      if (this.getProgressDrawable() != null) {
         this.getProgressDrawable().animatorDurationScaleProvider = var1;
      }

      if (this.getIndeterminateDrawable() != null) {
         this.getIndeterminateDrawable().animatorDurationScaleProvider = var1;
      }

   }

   public void setHideAnimationBehavior(int var1) {
      this.spec.hideAnimationBehavior = var1;
      this.invalidate();
   }

   public void setIndeterminate(boolean var1) {
      synchronized(this){}

      Throwable var10000;
      label577: {
         boolean var2;
         boolean var10001;
         try {
            var2 = this.isIndeterminate();
         } catch (Throwable var75) {
            var10000 = var75;
            var10001 = false;
            break label577;
         }

         if (var1 == var2) {
            return;
         }

         label568: {
            try {
               if (!this.visibleToUser()) {
                  break label568;
               }
            } catch (Throwable var74) {
               var10000 = var74;
               var10001 = false;
               break label577;
            }

            if (var1) {
               try {
                  IllegalStateException var3 = new IllegalStateException("Cannot switch to indeterminate mode while the progress indicator is visible.");
                  throw var3;
               } catch (Throwable var68) {
                  var10000 = var68;
                  var10001 = false;
                  break label577;
               }
            }
         }

         DrawableWithAnimatedVisibilityChange var76;
         try {
            var76 = (DrawableWithAnimatedVisibilityChange)this.getCurrentDrawable();
         } catch (Throwable var73) {
            var10000 = var73;
            var10001 = false;
            break label577;
         }

         if (var76 != null) {
            try {
               var76.hideNow();
            } catch (Throwable var72) {
               var10000 = var72;
               var10001 = false;
               break label577;
            }
         }

         try {
            super.setIndeterminate(var1);
            var76 = (DrawableWithAnimatedVisibilityChange)this.getCurrentDrawable();
         } catch (Throwable var71) {
            var10000 = var71;
            var10001 = false;
            break label577;
         }

         if (var76 != null) {
            try {
               var76.setVisible(this.visibleToUser(), false, false);
            } catch (Throwable var70) {
               var10000 = var70;
               var10001 = false;
               break label577;
            }
         }

         try {
            this.isIndeterminateModeChangeRequested = false;
         } catch (Throwable var69) {
            var10000 = var69;
            var10001 = false;
            break label577;
         }

         return;
      }

      Throwable var77 = var10000;
      throw var77;
   }

   public void setIndeterminateDrawable(Drawable var1) {
      if (var1 == null) {
         super.setIndeterminateDrawable((Drawable)null);
      } else if (var1 instanceof IndeterminateDrawable) {
         ((DrawableWithAnimatedVisibilityChange)var1).hideNow();
         super.setIndeterminateDrawable(var1);
      } else {
         throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
      }
   }

   public void setIndicatorColor(int... var1) {
      int[] var2 = var1;
      if (var1.length == 0) {
         var2 = new int[]{MaterialColors.getColor((Context)this.getContext(), R.attr.colorPrimary, -1)};
      }

      if (!Arrays.equals(this.getIndicatorColor(), var2)) {
         this.spec.indicatorColors = var2;
         this.getIndeterminateDrawable().getAnimatorDelegate().invalidateSpecValues();
         this.invalidate();
      }

   }

   public void setProgress(int var1) {
      synchronized(this){}

      Throwable var10000;
      label78: {
         boolean var10001;
         boolean var2;
         try {
            var2 = this.isIndeterminate();
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label78;
         }

         if (var2) {
            return;
         }

         try {
            this.setProgressCompat(var1, false);
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         return;
      }

      Throwable var3 = var10000;
      throw var3;
   }

   public void setProgressCompat(int var1, boolean var2) {
      if (this.isIndeterminate()) {
         if (this.getProgressDrawable() != null) {
            this.storedProgress = var1;
            this.storedProgressAnimated = var2;
            this.isIndeterminateModeChangeRequested = true;
            if (this.getIndeterminateDrawable().isVisible() && this.animatorDurationScaleProvider.getSystemAnimatorDurationScale(this.getContext().getContentResolver()) != 0.0F) {
               this.getIndeterminateDrawable().getAnimatorDelegate().requestCancelAnimatorAfterCurrentCycle();
            } else {
               this.switchIndeterminateModeCallback.onAnimationEnd(this.getIndeterminateDrawable());
            }
         }
      } else {
         super.setProgress(var1);
         if (this.getProgressDrawable() != null && !var2) {
            this.getProgressDrawable().jumpToCurrentState();
         }
      }

   }

   public void setProgressDrawable(Drawable var1) {
      if (var1 == null) {
         super.setProgressDrawable((Drawable)null);
      } else if (var1 instanceof DeterminateDrawable) {
         DeterminateDrawable var2 = (DeterminateDrawable)var1;
         var2.hideNow();
         super.setProgressDrawable(var2);
         var2.setLevelByFraction((float)this.getProgress() / (float)this.getMax());
      } else {
         throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
      }
   }

   public void setShowAnimationBehavior(int var1) {
      this.spec.showAnimationBehavior = var1;
      this.invalidate();
   }

   public void setTrackColor(int var1) {
      if (this.spec.trackColor != var1) {
         this.spec.trackColor = var1;
         this.invalidate();
      }

   }

   public void setTrackCornerRadius(int var1) {
      if (this.spec.trackCornerRadius != var1) {
         BaseProgressIndicatorSpec var2 = this.spec;
         var2.trackCornerRadius = Math.min(var1, var2.trackThickness / 2);
      }

   }

   public void setTrackThickness(int var1) {
      if (this.spec.trackThickness != var1) {
         this.spec.trackThickness = var1;
         this.requestLayout();
      }

   }

   public void setVisibilityAfterHide(int var1) {
      if (var1 != 0 && var1 != 4 && var1 != 8) {
         throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
      } else {
         this.visibilityAfterHide = var1;
      }
   }

   public void show() {
      if (this.showDelay > 0) {
         this.removeCallbacks(this.delayedShow);
         this.postDelayed(this.delayedShow, (long)this.showDelay);
      } else {
         this.delayedShow.run();
      }

   }

   boolean visibleToUser() {
      boolean var1;
      if (ViewCompat.isAttachedToWindow(this) && this.getWindowVisibility() == 0 && this.isEffectivelyVisible()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface HideAnimationBehavior {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface ShowAnimationBehavior {
   }
}
