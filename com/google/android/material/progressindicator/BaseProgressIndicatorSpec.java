package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;

public abstract class BaseProgressIndicatorSpec {
   public int hideAnimationBehavior;
   public int[] indicatorColors = new int[0];
   public int showAnimationBehavior;
   public int trackColor;
   public int trackCornerRadius;
   public int trackThickness;

   protected BaseProgressIndicatorSpec(Context var1, AttributeSet var2, int var3, int var4) {
      int var5 = var1.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
      TypedArray var6 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.BaseProgressIndicator, var3, var4);
      this.trackThickness = MaterialResources.getDimensionPixelSize(var1, var6, R.styleable.BaseProgressIndicator_trackThickness, var5);
      this.trackCornerRadius = Math.min(MaterialResources.getDimensionPixelSize(var1, var6, R.styleable.BaseProgressIndicator_trackCornerRadius, 0), this.trackThickness / 2);
      this.showAnimationBehavior = var6.getInt(R.styleable.BaseProgressIndicator_showAnimationBehavior, 0);
      this.hideAnimationBehavior = var6.getInt(R.styleable.BaseProgressIndicator_hideAnimationBehavior, 0);
      this.loadIndicatorColors(var1, var6);
      this.loadTrackColor(var1, var6);
      var6.recycle();
   }

   private void loadIndicatorColors(Context var1, TypedArray var2) {
      if (!var2.hasValue(R.styleable.BaseProgressIndicator_indicatorColor)) {
         this.indicatorColors = new int[]{MaterialColors.getColor((Context)var1, R.attr.colorPrimary, -1)};
      } else if (var2.peekValue(R.styleable.BaseProgressIndicator_indicatorColor).type != 1) {
         this.indicatorColors = new int[]{var2.getColor(R.styleable.BaseProgressIndicator_indicatorColor, -1)};
      } else {
         int[] var3 = var1.getResources().getIntArray(var2.getResourceId(R.styleable.BaseProgressIndicator_indicatorColor, -1));
         this.indicatorColors = var3;
         if (var3.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
         }
      }
   }

   private void loadTrackColor(Context var1, TypedArray var2) {
      if (var2.hasValue(R.styleable.BaseProgressIndicator_trackColor)) {
         this.trackColor = var2.getColor(R.styleable.BaseProgressIndicator_trackColor, -1);
      } else {
         this.trackColor = this.indicatorColors[0];
         TypedArray var5 = var1.getTheme().obtainStyledAttributes(new int[]{16842803});
         float var3 = var5.getFloat(0, 0.2F);
         var5.recycle();
         int var4 = (int)(var3 * 255.0F);
         this.trackColor = MaterialColors.compositeARGBWithAlpha(this.trackColor, var4);
      }
   }

   public boolean isHideAnimationEnabled() {
      boolean var1;
      if (this.hideAnimationBehavior != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isShowAnimationEnabled() {
      boolean var1;
      if (this.showAnimationBehavior != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   abstract void validateSpec();
}
