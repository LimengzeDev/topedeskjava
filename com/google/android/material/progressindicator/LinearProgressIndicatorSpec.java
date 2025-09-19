package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;

public final class LinearProgressIndicatorSpec extends BaseProgressIndicatorSpec {
   boolean drawHorizontallyInverse;
   public int indeterminateAnimationType;
   public int indicatorDirection;

   public LinearProgressIndicatorSpec(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.linearProgressIndicatorStyle);
   }

   public LinearProgressIndicatorSpec(Context var1, AttributeSet var2, int var3) {
      this(var1, var2, var3, LinearProgressIndicator.DEF_STYLE_RES);
   }

   public LinearProgressIndicatorSpec(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      int[] var6 = R.styleable.LinearProgressIndicator;
      var4 = R.attr.linearProgressIndicatorStyle;
      var3 = LinearProgressIndicator.DEF_STYLE_RES;
      boolean var5 = false;
      TypedArray var7 = ThemeEnforcement.obtainStyledAttributes(var1, var2, var6, var4, var3);
      this.indeterminateAnimationType = var7.getInt(R.styleable.LinearProgressIndicator_indeterminateAnimationType, 1);
      this.indicatorDirection = var7.getInt(R.styleable.LinearProgressIndicator_indicatorDirectionLinear, 0);
      var7.recycle();
      this.validateSpec();
      if (this.indicatorDirection == 1) {
         var5 = true;
      }

      this.drawHorizontallyInverse = var5;
   }

   void validateSpec() {
      if (this.indeterminateAnimationType == 0) {
         if (this.trackCornerRadius > 0) {
            throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
         }

         if (this.indicatorColors.length < 3) {
            throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
         }
      }

   }
}
