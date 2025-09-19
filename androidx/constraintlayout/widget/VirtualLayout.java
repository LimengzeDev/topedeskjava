package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;

public abstract class VirtualLayout extends ConstraintHelper {
   private boolean mApplyElevationOnAttach;
   private boolean mApplyVisibilityOnAttach;

   public VirtualLayout(Context var1) {
      super(var1);
   }

   public VirtualLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public VirtualLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   protected void init(AttributeSet var1) {
      super.init(var1);
      if (var1 != null) {
         TypedArray var5 = this.getContext().obtainStyledAttributes(var1, R.styleable.ConstraintLayout_Layout);
         int var3 = var5.getIndexCount();

         for(int var2 = 0; var2 < var3; ++var2) {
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

   public void onAttachedToWindow() {
      super.onAttachedToWindow();
      if (this.mApplyVisibilityOnAttach || this.mApplyElevationOnAttach) {
         ViewParent var4 = this.getParent();
         if (var4 != null && var4 instanceof ConstraintLayout) {
            ConstraintLayout var6 = (ConstraintLayout)var4;
            int var3 = this.getVisibility();
            float var1;
            if (VERSION.SDK_INT >= 21) {
               var1 = this.getElevation();
            } else {
               var1 = 0.0F;
            }

            for(int var2 = 0; var2 < this.mCount; ++var2) {
               View var5 = var6.getViewById(this.mIds[var2]);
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

   }

   public void onMeasure(androidx.constraintlayout.solver.widgets.VirtualLayout var1, int var2, int var3) {
   }

   public void setElevation(float var1) {
      super.setElevation(var1);
      this.applyLayoutFeatures();
   }

   public void setVisibility(int var1) {
      super.setVisibility(var1);
      this.applyLayoutFeatures();
   }
}
