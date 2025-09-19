package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RelativeCornerSize;

class RadialViewGroup extends ConstraintLayout {
   private static final String SKIP_TAG = "skip";
   private MaterialShapeDrawable background;
   private int radius;
   private final Runnable updateLayoutParametersRunnable;

   public RadialViewGroup(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public RadialViewGroup(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public RadialViewGroup(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      LayoutInflater.from(var1).inflate(R.layout.material_radial_view_group, this);
      ViewCompat.setBackground(this, this.createBackground());
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.RadialViewGroup, var3, 0);
      this.radius = var4.getDimensionPixelSize(R.styleable.RadialViewGroup_materialCircleRadius, 0);
      this.updateLayoutParametersRunnable = new Runnable(this) {
         final RadialViewGroup this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.updateLayoutParams();
         }
      };
      var4.recycle();
   }

   private Drawable createBackground() {
      MaterialShapeDrawable var1 = new MaterialShapeDrawable();
      this.background = var1;
      var1.setCornerSize(new RelativeCornerSize(0.5F));
      this.background.setFillColor(ColorStateList.valueOf(-1));
      return this.background;
   }

   private static boolean shouldSkipView(View var0) {
      return "skip".equals(var0.getTag());
   }

   private void updateLayoutParamsAsync() {
      Handler var1 = this.getHandler();
      if (var1 != null) {
         var1.removeCallbacks(this.updateLayoutParametersRunnable);
         var1.post(this.updateLayoutParametersRunnable);
      }

   }

   public void addView(View var1, int var2, ViewGroup.LayoutParams var3) {
      super.addView(var1, var2, var3);
      if (var1.getId() == -1) {
         var1.setId(ViewCompat.generateViewId());
      }

      this.updateLayoutParamsAsync();
   }

   public int getRadius() {
      return this.radius;
   }

   protected void onFinishInflate() {
      super.onFinishInflate();
      this.updateLayoutParams();
   }

   public void onViewRemoved(View var1) {
      super.onViewRemoved(var1);
      this.updateLayoutParamsAsync();
   }

   public void setBackgroundColor(int var1) {
      this.background.setFillColor(ColorStateList.valueOf(var1));
   }

   public void setRadius(int var1) {
      this.radius = var1;
      this.updateLayoutParams();
   }

   protected void updateLayoutParams() {
      int var7 = this.getChildCount();
      byte var6 = 0;
      int var3 = 1;

      int var4;
      int var5;
      for(var4 = 0; var4 < var7; var3 = var5) {
         var5 = var3;
         if (shouldSkipView(this.getChildAt(var4))) {
            var5 = var3 + 1;
         }

         ++var4;
      }

      ConstraintSet var9 = new ConstraintSet();
      var9.clone((ConstraintLayout)this);
      float var2 = 0.0F;

      float var1;
      for(var4 = var6; var4 < var7; var2 = var1) {
         View var8 = this.getChildAt(var4);
         var1 = var2;
         if (var8.getId() != R.id.circle_center) {
            if (shouldSkipView(var8)) {
               var1 = var2;
            } else {
               var9.constrainCircle(var8.getId(), R.id.circle_center, this.radius, var2);
               var1 = var2 + 360.0F / (float)(var7 - var3);
            }
         }

         ++var4;
      }

      var9.applyTo(this);
   }
}
