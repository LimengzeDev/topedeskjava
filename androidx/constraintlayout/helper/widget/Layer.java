package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;

public class Layer extends ConstraintHelper {
   private static final String TAG = "Layer";
   private boolean mApplyElevationOnAttach;
   private boolean mApplyVisibilityOnAttach;
   protected float mComputedCenterX = Float.NaN;
   protected float mComputedCenterY = Float.NaN;
   protected float mComputedMaxX = Float.NaN;
   protected float mComputedMaxY = Float.NaN;
   protected float mComputedMinX = Float.NaN;
   protected float mComputedMinY = Float.NaN;
   ConstraintLayout mContainer;
   private float mGroupRotateAngle = Float.NaN;
   boolean mNeedBounds = true;
   private float mRotationCenterX = Float.NaN;
   private float mRotationCenterY = Float.NaN;
   private float mScaleX = 1.0F;
   private float mScaleY = 1.0F;
   private float mShiftX = 0.0F;
   private float mShiftY = 0.0F;
   View[] mViews = null;

   public Layer(Context var1) {
      super(var1);
   }

   public Layer(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public Layer(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   private void reCacheViews() {
      if (this.mContainer != null) {
         if (this.mCount != 0) {
            View[] var3 = this.mViews;
            if (var3 == null || var3.length != this.mCount) {
               this.mViews = new View[this.mCount];
            }

            for(int var1 = 0; var1 < this.mCount; ++var1) {
               int var2 = this.mIds[var1];
               this.mViews[var1] = this.mContainer.getViewById(var2);
            }

         }
      }
   }

   private void transform() {
      if (this.mContainer != null) {
         if (this.mViews == null) {
            this.reCacheViews();
         }

         this.calcCenters();
         double var1;
         if (Float.isNaN(this.mGroupRotateAngle)) {
            var1 = 0.0;
         } else {
            var1 = Math.toRadians((double)this.mGroupRotateAngle);
         }

         float var7 = (float)Math.sin(var1);
         float var4 = (float)Math.cos(var1);
         float var8 = this.mScaleX;
         float var10 = this.mScaleY;
         float var3 = -var10;

         for(int var12 = 0; var12 < this.mCount; ++var12) {
            View var15 = this.mViews[var12];
            int var14 = (var15.getLeft() + var15.getRight()) / 2;
            int var13 = (var15.getTop() + var15.getBottom()) / 2;
            float var6 = (float)var14 - this.mComputedCenterX;
            float var5 = (float)var13 - this.mComputedCenterY;
            float var9 = this.mShiftX;
            float var11 = this.mShiftY;
            var15.setTranslationX(var8 * var4 * var6 + var3 * var7 * var5 - var6 + var9);
            var15.setTranslationY(var6 * var8 * var7 + var10 * var4 * var5 - var5 + var11);
            var15.setScaleY(this.mScaleY);
            var15.setScaleX(this.mScaleX);
            if (!Float.isNaN(this.mGroupRotateAngle)) {
               var15.setRotation(this.mGroupRotateAngle);
            }
         }

      }
   }

   protected void calcCenters() {
      if (this.mContainer != null) {
         if (this.mNeedBounds || Float.isNaN(this.mComputedCenterX) || Float.isNaN(this.mComputedCenterY)) {
            if (!Float.isNaN(this.mRotationCenterX) && !Float.isNaN(this.mRotationCenterY)) {
               this.mComputedCenterY = this.mRotationCenterY;
               this.mComputedCenterX = this.mRotationCenterX;
            } else {
               View[] var6 = this.getViews(this.mContainer);
               int var4 = 0;
               int var5 = var6[0].getLeft();
               int var3 = var6[0].getTop();
               int var2 = var6[0].getRight();

               int var1;
               for(var1 = var6[0].getBottom(); var4 < this.mCount; ++var4) {
                  View var7 = var6[var4];
                  var5 = Math.min(var5, var7.getLeft());
                  var3 = Math.min(var3, var7.getTop());
                  var2 = Math.max(var2, var7.getRight());
                  var1 = Math.max(var1, var7.getBottom());
               }

               this.mComputedMaxX = (float)var2;
               this.mComputedMaxY = (float)var1;
               this.mComputedMinX = (float)var5;
               this.mComputedMinY = (float)var3;
               if (Float.isNaN(this.mRotationCenterX)) {
                  this.mComputedCenterX = (float)((var5 + var2) / 2);
               } else {
                  this.mComputedCenterX = this.mRotationCenterX;
               }

               if (Float.isNaN(this.mRotationCenterY)) {
                  this.mComputedCenterY = (float)((var3 + var1) / 2);
               } else {
                  this.mComputedCenterY = this.mRotationCenterY;
               }
            }

         }
      }
   }

   protected void init(AttributeSet var1) {
      super.init(var1);
      int var2 = 0;
      this.mUseViewMeasure = false;
      if (var1 != null) {
         TypedArray var5 = this.getContext().obtainStyledAttributes(var1, R.styleable.ConstraintLayout_Layout);

         for(int var3 = var5.getIndexCount(); var2 < var3; ++var2) {
            int var4 = var5.getIndex(var2);
            if (var4 == R.styleable.ConstraintLayout_Layout_android_visibility) {
               this.mApplyVisibilityOnAttach = true;
            } else if (var4 == R.styleable.ConstraintLayout_Layout_android_elevation) {
               this.mApplyElevationOnAttach = true;
            }
         }

         var5.recycle();
      }

   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.mContainer = (ConstraintLayout)this.getParent();
      if (this.mApplyVisibilityOnAttach || this.mApplyElevationOnAttach) {
         int var3 = this.getVisibility();
         float var1;
         if (VERSION.SDK_INT >= 21) {
            var1 = this.getElevation();
         } else {
            var1 = 0.0F;
         }

         for(int var2 = 0; var2 < this.mCount; ++var2) {
            int var4 = this.mIds[var2];
            View var5 = this.mContainer.getViewById(var4);
            if (var5 != null) {
               if (this.mApplyVisibilityOnAttach) {
                  var5.setVisibility(var3);
               }

               if (this.mApplyElevationOnAttach && var1 > 0.0F && VERSION.SDK_INT >= 21) {
                  var5.setTranslationZ(var5.getTranslationZ() + var1);
               }
            }
         }
      }

   }

   public void setElevation(float var1) {
      super.setElevation(var1);
      this.applyLayoutFeatures();
   }

   public void setPivotX(float var1) {
      this.mRotationCenterX = var1;
      this.transform();
   }

   public void setPivotY(float var1) {
      this.mRotationCenterY = var1;
      this.transform();
   }

   public void setRotation(float var1) {
      this.mGroupRotateAngle = var1;
      this.transform();
   }

   public void setScaleX(float var1) {
      this.mScaleX = var1;
      this.transform();
   }

   public void setScaleY(float var1) {
      this.mScaleY = var1;
      this.transform();
   }

   public void setTranslationX(float var1) {
      this.mShiftX = var1;
      this.transform();
   }

   public void setTranslationY(float var1) {
      this.mShiftY = var1;
      this.transform();
   }

   public void setVisibility(int var1) {
      super.setVisibility(var1);
      this.applyLayoutFeatures();
   }

   public void updatePostLayout(ConstraintLayout var1) {
      this.reCacheViews();
      this.mComputedCenterX = Float.NaN;
      this.mComputedCenterY = Float.NaN;
      ConstraintWidget var2 = ((ConstraintLayout.LayoutParams)this.getLayoutParams()).getConstraintWidget();
      var2.setWidth(0);
      var2.setHeight(0);
      this.calcCenters();
      this.layout((int)this.mComputedMinX - this.getPaddingLeft(), (int)this.mComputedMinY - this.getPaddingTop(), (int)this.mComputedMaxX + this.getPaddingRight(), (int)this.mComputedMaxY + this.getPaddingBottom());
      this.transform();
   }

   public void updatePreDraw(ConstraintLayout var1) {
      this.mContainer = var1;
      float var2 = this.getRotation();
      if (var2 == 0.0F) {
         if (!Float.isNaN(this.mGroupRotateAngle)) {
            this.mGroupRotateAngle = var2;
         }
      } else {
         this.mGroupRotateAngle = var2;
      }

   }
}
