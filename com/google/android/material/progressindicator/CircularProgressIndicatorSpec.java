package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;

public final class CircularProgressIndicatorSpec extends BaseProgressIndicatorSpec {
   public int indicatorDirection;
   public int indicatorInset;
   public int indicatorSize;

   public CircularProgressIndicatorSpec(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.circularProgressIndicatorStyle);
   }

   public CircularProgressIndicatorSpec(Context var1, AttributeSet var2, int var3) {
      this(var1, var2, var3, CircularProgressIndicator.DEF_STYLE_RES);
   }

   public CircularProgressIndicatorSpec(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      int var5 = var1.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_size_medium);
      int var6 = var1.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_inset_medium);
      TypedArray var7 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.CircularProgressIndicator, var3, var4);
      this.indicatorSize = MaterialResources.getDimensionPixelSize(var1, var7, R.styleable.CircularProgressIndicator_indicatorSize, var5);
      this.indicatorInset = MaterialResources.getDimensionPixelSize(var1, var7, R.styleable.CircularProgressIndicator_indicatorInset, var6);
      this.indicatorDirection = var7.getInt(R.styleable.CircularProgressIndicator_indicatorDirectionCircular, 0);
      var7.recycle();
      this.validateSpec();
   }

   void validateSpec() {
      if (this.indicatorSize < this.trackThickness * 2) {
         StringBuilder var1 = new StringBuilder();
         var1.append("The indicatorSize (");
         var1.append(this.indicatorSize);
         var1.append(" px) cannot be less than twice of the trackThickness (");
         var1.append(this.trackThickness);
         var1.append(" px).");
         throw new IllegalArgumentException(var1.toString());
      }
   }
}
