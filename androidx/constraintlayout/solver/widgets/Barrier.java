package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import java.util.HashMap;

public class Barrier extends HelperWidget {
   public static final int BOTTOM = 3;
   public static final int LEFT = 0;
   public static final int RIGHT = 1;
   public static final int TOP = 2;
   private static final boolean USE_RELAX_GONE = false;
   private static final boolean USE_RESOLUTION = true;
   private boolean mAllowsGoneWidget = true;
   private int mBarrierType = 0;
   private int mMargin = 0;
   boolean resolved = false;

   public Barrier() {
   }

   public Barrier(String var1) {
      this.setDebugName(var1);
   }

   public void addToSolver(LinearSystem var1, boolean var2) {
      this.mListAnchors[0] = this.mLeft;
      this.mListAnchors[2] = this.mTop;
      this.mListAnchors[1] = this.mRight;
      this.mListAnchors[3] = this.mBottom;

      int var3;
      for(var3 = 0; var3 < this.mListAnchors.length; ++var3) {
         this.mListAnchors[var3].mSolverVariable = var1.createObjectVariable(this.mListAnchors[var3]);
      }

      var3 = this.mBarrierType;
      if (var3 >= 0 && var3 < 4) {
         ConstraintAnchor var7 = this.mListAnchors[this.mBarrierType];
         if (!this.resolved) {
            this.allSolved();
         }

         if (this.resolved) {
            this.resolved = false;
            var3 = this.mBarrierType;
            if (var3 != 0 && var3 != 1) {
               if (var3 == 2 || var3 == 3) {
                  var1.addEquality(this.mTop.mSolverVariable, this.mY);
                  var1.addEquality(this.mBottom.mSolverVariable, this.mY);
               }
            } else {
               var1.addEquality(this.mLeft.mSolverVariable, this.mX);
               var1.addEquality(this.mRight.mSolverVariable, this.mX);
            }

            return;
         }

         var3 = 0;

         int var4;
         label179: {
            while(true) {
               if (var3 >= this.mWidgetsCount) {
                  var2 = false;
                  break label179;
               }

               ConstraintWidget var8 = this.mWidgets[var3];
               if (this.mAllowsGoneWidget || var8.allowedInBarrier()) {
                  var4 = this.mBarrierType;
                  if ((var4 == 0 || var4 == 1) && var8.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var8.mLeft.mTarget != null && var8.mRight.mTarget != null) {
                     break;
                  }

                  var4 = this.mBarrierType;
                  if ((var4 == 2 || var4 == 3) && var8.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var8.mTop.mTarget != null && var8.mBottom.mTarget != null) {
                     break;
                  }
               }

               ++var3;
            }

            var2 = true;
         }

         boolean var10;
         if (!this.mLeft.hasCenteredDependents() && !this.mRight.hasCenteredDependents()) {
            var10 = false;
         } else {
            var10 = true;
         }

         boolean var11;
         if (!this.mTop.hasCenteredDependents() && !this.mBottom.hasCenteredDependents()) {
            var11 = false;
         } else {
            var11 = true;
         }

         int var5;
         label141: {
            if (!var2) {
               var5 = this.mBarrierType;
               if (var5 == 0 && var10 || var5 == 2 && var11 || var5 == 1 && var10 || var5 == 3 && var11) {
                  var11 = true;
                  break label141;
               }
            }

            var11 = false;
         }

         byte var12 = 5;
         if (!var11) {
            var12 = 4;
         }

         for(var4 = 0; var4 < this.mWidgetsCount; ++var4) {
            ConstraintWidget var9 = this.mWidgets[var4];
            if (this.mAllowsGoneWidget || var9.allowedInBarrier()) {
               SolverVariable var13 = var1.createObjectVariable(var9.mListAnchors[this.mBarrierType]);
               var9.mListAnchors[this.mBarrierType].mSolverVariable = var13;
               if (var9.mListAnchors[this.mBarrierType].mTarget != null && var9.mListAnchors[this.mBarrierType].mTarget.mOwner == this) {
                  var5 = var9.mListAnchors[this.mBarrierType].mMargin + 0;
               } else {
                  var5 = 0;
               }

               int var6 = this.mBarrierType;
               if (var6 != 0 && var6 != 2) {
                  var1.addGreaterBarrier(var7.mSolverVariable, var13, this.mMargin + var5, var2);
               } else {
                  var1.addLowerBarrier(var7.mSolverVariable, var13, this.mMargin - var5, var2);
               }

               var1.addEquality(var7.mSolverVariable, var13, this.mMargin + var5, var12);
            }
         }

         var3 = this.mBarrierType;
         if (var3 == 0) {
            var1.addEquality(this.mRight.mSolverVariable, this.mLeft.mSolverVariable, 0, 8);
            var1.addEquality(this.mLeft.mSolverVariable, this.mParent.mRight.mSolverVariable, 0, 4);
            var1.addEquality(this.mLeft.mSolverVariable, this.mParent.mLeft.mSolverVariable, 0, 0);
         } else if (var3 == 1) {
            var1.addEquality(this.mLeft.mSolverVariable, this.mRight.mSolverVariable, 0, 8);
            var1.addEquality(this.mLeft.mSolverVariable, this.mParent.mLeft.mSolverVariable, 0, 4);
            var1.addEquality(this.mLeft.mSolverVariable, this.mParent.mRight.mSolverVariable, 0, 0);
         } else if (var3 == 2) {
            var1.addEquality(this.mBottom.mSolverVariable, this.mTop.mSolverVariable, 0, 8);
            var1.addEquality(this.mTop.mSolverVariable, this.mParent.mBottom.mSolverVariable, 0, 4);
            var1.addEquality(this.mTop.mSolverVariable, this.mParent.mTop.mSolverVariable, 0, 0);
         } else if (var3 == 3) {
            var1.addEquality(this.mTop.mSolverVariable, this.mBottom.mSolverVariable, 0, 8);
            var1.addEquality(this.mTop.mSolverVariable, this.mParent.mTop.mSolverVariable, 0, 4);
            var1.addEquality(this.mTop.mSolverVariable, this.mParent.mBottom.mSolverVariable, 0, 0);
         }
      }

   }

   public boolean allSolved() {
      int var5 = 0;
      int var1 = 0;

      boolean var2;
      int var4;
      ConstraintWidget var7;
      boolean var9;
      for(var2 = true; var1 < this.mWidgetsCount; var2 = var9) {
         var7 = this.mWidgets[var1];
         if (!this.mAllowsGoneWidget && !var7.allowedInBarrier()) {
            var9 = var2;
         } else {
            label111: {
               int var3 = this.mBarrierType;
               if (var3 != 0 && var3 != 1 || var7.isResolvedHorizontally()) {
                  var4 = this.mBarrierType;
                  if (var4 != 2) {
                     var9 = var2;
                     if (var4 != 3) {
                        break label111;
                     }
                  }

                  var9 = var2;
                  if (var7.isResolvedVertically()) {
                     break label111;
                  }
               }

               var9 = false;
            }
         }

         ++var1;
      }

      if (var2 && this.mWidgetsCount > 0) {
         var1 = 0;

         int var8;
         for(var9 = false; var5 < this.mWidgetsCount; ++var5) {
            var7 = this.mWidgets[var5];
            if (this.mAllowsGoneWidget || var7.allowedInBarrier()) {
               var4 = var1;
               var2 = var9;
               if (!var9) {
                  var8 = this.mBarrierType;
                  if (var8 == 0) {
                     var1 = var7.getAnchor(ConstraintAnchor.Type.LEFT).getFinalValue();
                  } else if (var8 == 1) {
                     var1 = var7.getAnchor(ConstraintAnchor.Type.RIGHT).getFinalValue();
                  } else if (var8 == 2) {
                     var1 = var7.getAnchor(ConstraintAnchor.Type.TOP).getFinalValue();
                  } else if (var8 == 3) {
                     var1 = var7.getAnchor(ConstraintAnchor.Type.BOTTOM).getFinalValue();
                  }

                  var2 = true;
                  var4 = var1;
               }

               int var6 = this.mBarrierType;
               if (var6 == 0) {
                  var1 = Math.min(var4, var7.getAnchor(ConstraintAnchor.Type.LEFT).getFinalValue());
                  var9 = var2;
               } else if (var6 == 1) {
                  var1 = Math.max(var4, var7.getAnchor(ConstraintAnchor.Type.RIGHT).getFinalValue());
                  var9 = var2;
               } else if (var6 == 2) {
                  var1 = Math.min(var4, var7.getAnchor(ConstraintAnchor.Type.TOP).getFinalValue());
                  var9 = var2;
               } else {
                  var1 = var4;
                  var9 = var2;
                  if (var6 == 3) {
                     var1 = Math.max(var4, var7.getAnchor(ConstraintAnchor.Type.BOTTOM).getFinalValue());
                     var9 = var2;
                  }
               }
            }
         }

         var1 += this.mMargin;
         var8 = this.mBarrierType;
         if (var8 != 0 && var8 != 1) {
            this.setFinalVertical(var1, var1);
         } else {
            this.setFinalHorizontal(var1, var1);
         }

         this.resolved = true;
         return true;
      } else {
         return false;
      }
   }

   public boolean allowedInBarrier() {
      return true;
   }

   public boolean allowsGoneWidget() {
      return this.mAllowsGoneWidget;
   }

   public void copy(ConstraintWidget var1, HashMap<ConstraintWidget, ConstraintWidget> var2) {
      super.copy(var1, var2);
      Barrier var3 = (Barrier)var1;
      this.mBarrierType = var3.mBarrierType;
      this.mAllowsGoneWidget = var3.mAllowsGoneWidget;
      this.mMargin = var3.mMargin;
   }

   public int getBarrierType() {
      return this.mBarrierType;
   }

   public int getMargin() {
      return this.mMargin;
   }

   public int getOrientation() {
      int var1 = this.mBarrierType;
      if (var1 != 0 && var1 != 1) {
         return var1 != 2 && var1 != 3 ? -1 : 1;
      } else {
         return 0;
      }
   }

   public boolean isResolvedHorizontally() {
      return this.resolved;
   }

   public boolean isResolvedVertically() {
      return this.resolved;
   }

   protected void markWidgets() {
      for(int var1 = 0; var1 < this.mWidgetsCount; ++var1) {
         ConstraintWidget var3 = this.mWidgets[var1];
         int var2 = this.mBarrierType;
         if (var2 != 0 && var2 != 1) {
            if (var2 == 2 || var2 == 3) {
               var3.setInBarrier(1, true);
            }
         } else {
            var3.setInBarrier(0, true);
         }
      }

   }

   public void setAllowsGoneWidget(boolean var1) {
      this.mAllowsGoneWidget = var1;
   }

   public void setBarrierType(int var1) {
      this.mBarrierType = var1;
   }

   public void setMargin(int var1) {
      this.mMargin = var1;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("[Barrier] ");
      var2.append(this.getDebugName());
      var2.append(" {");
      String var5 = var2.toString();

      StringBuilder var6;
      for(int var1 = 0; var1 < this.mWidgetsCount; ++var1) {
         ConstraintWidget var4 = this.mWidgets[var1];
         String var3 = var5;
         if (var1 > 0) {
            var6 = new StringBuilder();
            var6.append(var5);
            var6.append(", ");
            var3 = var6.toString();
         }

         var2 = new StringBuilder();
         var2.append(var3);
         var2.append(var4.getDebugName());
         var5 = var2.toString();
      }

      var6 = new StringBuilder();
      var6.append(var5);
      var6.append("}");
      return var6.toString();
   }
}
