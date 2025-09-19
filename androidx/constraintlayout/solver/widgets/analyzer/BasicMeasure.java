package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.Metrics;
import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import androidx.constraintlayout.solver.widgets.Helper;
import androidx.constraintlayout.solver.widgets.Optimizer;
import androidx.constraintlayout.solver.widgets.VirtualLayout;
import java.util.ArrayList;

public class BasicMeasure {
   public static final int AT_MOST = Integer.MIN_VALUE;
   private static final boolean DEBUG = false;
   public static final int EXACTLY = 1073741824;
   public static final int FIXED = -3;
   public static final int MATCH_PARENT = -1;
   private static final int MODE_SHIFT = 30;
   public static final int UNSPECIFIED = 0;
   public static final int WRAP_CONTENT = -2;
   private ConstraintWidgetContainer constraintWidgetContainer;
   private Measure mMeasure = new Measure();
   private final ArrayList<ConstraintWidget> mVariableDimensionsWidgets = new ArrayList();

   public BasicMeasure(ConstraintWidgetContainer var1) {
      this.constraintWidgetContainer = var1;
   }

   private boolean measure(Measurer var1, ConstraintWidget var2, int var3) {
      this.mMeasure.horizontalBehavior = var2.getHorizontalDimensionBehaviour();
      this.mMeasure.verticalBehavior = var2.getVerticalDimensionBehaviour();
      this.mMeasure.horizontalDimension = var2.getWidth();
      this.mMeasure.verticalDimension = var2.getHeight();
      this.mMeasure.measuredNeedsSolverPass = false;
      this.mMeasure.measureStrategy = var3;
      boolean var5;
      if (this.mMeasure.horizontalBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var5 = true;
      } else {
         var5 = false;
      }

      boolean var4;
      if (this.mMeasure.verticalBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var5 && var2.mDimensionRatio > 0.0F) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var4 && var2.mDimensionRatio > 0.0F) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var5 && var2.mResolvedMatchConstraintDefault[0] == 4) {
         this.mMeasure.horizontalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
      }

      if (var4 && var2.mResolvedMatchConstraintDefault[1] == 4) {
         this.mMeasure.verticalBehavior = ConstraintWidget.DimensionBehaviour.FIXED;
      }

      var1.measure(var2, this.mMeasure);
      var2.setWidth(this.mMeasure.measuredWidth);
      var2.setHeight(this.mMeasure.measuredHeight);
      var2.setHasBaseline(this.mMeasure.measuredHasBaseline);
      var2.setBaselineDistance(this.mMeasure.measuredBaseline);
      this.mMeasure.measureStrategy = BasicMeasure.Measure.SELF_DIMENSIONS;
      return this.mMeasure.measuredNeedsSolverPass;
   }

   private void measureChildren(ConstraintWidgetContainer var1) {
      int var6 = var1.mChildren.size();
      boolean var7 = var1.optimizeFor(64);
      Measurer var8 = var1.getMeasurer();

      for(int var4 = 0; var4 < var6; ++var4) {
         ConstraintWidget var9 = (ConstraintWidget)var1.mChildren.get(var4);
         if (!(var9 instanceof Guideline) && !(var9 instanceof Barrier) && !var9.isInVirtualLayout() && (!var7 || var9.horizontalRun == null || var9.verticalRun == null || !var9.horizontalRun.dimension.resolved || !var9.verticalRun.dimension.resolved)) {
            ConstraintWidget.DimensionBehaviour var10 = var9.getDimensionBehaviour(0);
            boolean var5 = true;
            ConstraintWidget.DimensionBehaviour var11 = var9.getDimensionBehaviour(1);
            boolean var2;
            if (var10 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var9.mMatchConstraintDefaultWidth != 1 && var11 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var9.mMatchConstraintDefaultHeight != 1) {
               var2 = true;
            } else {
               var2 = false;
            }

            label83: {
               boolean var3 = var2;
               if (!var2) {
                  var3 = var2;
                  if (var1.optimizeFor(1)) {
                     var3 = var2;
                     if (!(var9 instanceof VirtualLayout)) {
                        label97: {
                           var3 = var2;
                           if (var10 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                              var3 = var2;
                              if (var9.mMatchConstraintDefaultWidth == 0) {
                                 var3 = var2;
                                 if (var11 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                                    var3 = var2;
                                    if (!var9.isInHorizontalChain()) {
                                       var3 = true;
                                    }
                                 }
                              }
                           }

                           var2 = var3;
                           if (var11 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                              var2 = var3;
                              if (var9.mMatchConstraintDefaultHeight == 0) {
                                 var2 = var3;
                                 if (var10 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                                    var2 = var3;
                                    if (!var9.isInHorizontalChain()) {
                                       var2 = true;
                                    }
                                 }
                              }
                           }

                           if (var10 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                              var3 = var2;
                              if (var11 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                                 break label97;
                              }
                           }

                           var3 = var2;
                           if (var9.mDimensionRatio > 0.0F) {
                              var2 = var5;
                              break label83;
                           }
                        }
                     }
                  }
               }

               var2 = var3;
            }

            if (!var2) {
               this.measure(var8, var9, BasicMeasure.Measure.SELF_DIMENSIONS);
               if (var1.mMetrics != null) {
                  Metrics var12 = var1.mMetrics;
                  ++var12.measuredWidgets;
               }
            }
         }
      }

      var8.didMeasures();
   }

   private void solveLinearSystem(ConstraintWidgetContainer var1, String var2, int var3, int var4) {
      int var6 = var1.getMinWidth();
      int var5 = var1.getMinHeight();
      var1.setMinWidth(0);
      var1.setMinHeight(0);
      var1.setWidth(var3);
      var1.setHeight(var4);
      var1.setMinWidth(var6);
      var1.setMinHeight(var5);
      this.constraintWidgetContainer.layout();
   }

   public long solverMeasure(ConstraintWidgetContainer var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10) {
      Measurer var23 = var1.getMeasurer();
      int var11 = var1.mChildren.size();
      int var12 = var1.getWidth();
      var10 = var1.getHeight();
      boolean var21 = Optimizer.enabled(var2, 128);
      boolean var26;
      if (!var21 && !Optimizer.enabled(var2, 64)) {
         var26 = false;
      } else {
         var26 = true;
      }

      boolean var27 = var26;
      ConstraintWidget var24;
      boolean var31;
      if (var26) {
         var3 = 0;

         while(true) {
            var27 = var26;
            if (var3 >= var11) {
               break;
            }

            var24 = (ConstraintWidget)var1.mChildren.get(var3);
            if (var24.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var27 = true;
            } else {
               var27 = false;
            }

            if (var24.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var31 = true;
            } else {
               var31 = false;
            }

            if (var27 && var31 && var24.getDimensionRatio() > 0.0F) {
               var27 = true;
            } else {
               var27 = false;
            }

            if (var24.isInHorizontalChain() && var27 || var24.isInVerticalChain() && var27 || var24 instanceof VirtualLayout || var24.isInHorizontalChain() || var24.isInVerticalChain()) {
               var27 = false;
               break;
            }

            ++var3;
         }
      }

      Metrics var35;
      if (var27 && LinearSystem.sMetrics != null) {
         var35 = LinearSystem.sMetrics;
         ++var35.measures;
      }

      if ((var5 != 1073741824 || var7 != 1073741824) && !var21) {
         var26 = false;
      } else {
         var26 = true;
      }

      boolean var14 = var27 & var26;
      if (var14) {
         var2 = Math.min(var1.getMaxWidth(), var6);
         var3 = Math.min(var1.getMaxHeight(), var8);
         if (var5 == 1073741824 && var1.getWidth() != var2) {
            var1.setWidth(var2);
            var1.invalidateGraph();
         }

         if (var7 == 1073741824 && var1.getHeight() != var3) {
            var1.setHeight(var3);
            var1.invalidateGraph();
         }

         boolean var20;
         if (var5 == 1073741824 && var7 == 1073741824) {
            var20 = var1.directMeasure(var21);
            var2 = 2;
         } else {
            var20 = var1.directMeasureSetup(var21);
            if (var5 == 1073741824) {
               var20 &= var1.directMeasureWithOrientation(var21, 0);
               var2 = 1;
            } else {
               var2 = 0;
            }

            if (var7 == 1073741824) {
               var20 &= var1.directMeasureWithOrientation(var21, 1);
               ++var2;
            }
         }

         var21 = var20;
         var3 = var2;
         if (var20) {
            if (var5 == 1073741824) {
               var21 = true;
            } else {
               var21 = false;
            }

            boolean var22;
            if (var7 == 1073741824) {
               var22 = true;
            } else {
               var22 = false;
            }

            var1.updateFromRuns(var21, var22);
            var21 = var20;
            var3 = var2;
         }
      } else {
         var21 = false;
         var3 = 0;
      }

      if (!var21 || var3 != 2) {
         var5 = var1.getOptimizationLevel();
         if (var11 > 0) {
            this.measureChildren(var1);
         }

         this.updateHierarchy(var1);
         var8 = this.mVariableDimensionsWidgets.size();
         if (var11 > 0) {
            this.solveLinearSystem(var1, "First pass", var12, var10);
         }

         if (var8 > 0) {
            if (var1.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               var31 = true;
            } else {
               var31 = false;
            }

            boolean var32;
            if (var1.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
               var32 = true;
            } else {
               var32 = false;
            }

            var3 = Math.max(var1.getWidth(), this.constraintWidgetContainer.getMinWidth());
            var2 = Math.max(var1.getHeight(), this.constraintWidgetContainer.getMinHeight());
            var7 = 0;

            int var13;
            int var15;
            int var16;
            boolean var28;
            for(var27 = false; var7 < var8; var27 = var28) {
               ConstraintWidget var25 = (ConstraintWidget)this.mVariableDimensionsWidgets.get(var7);
               if (!(var25 instanceof VirtualLayout)) {
                  var28 = var27;
               } else {
                  var16 = var25.getWidth();
                  var13 = var25.getHeight();
                  var28 = this.measure(var23, var25, BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS) | var27;
                  if (var1.mMetrics != null) {
                     var35 = var1.mMetrics;
                     ++var35.measuredMatchWidgets;
                  }

                  var4 = var25.getWidth();
                  var15 = var25.getHeight();
                  if (var4 != var16) {
                     var25.setWidth(var4);
                     var4 = var3;
                     if (var31) {
                        var4 = var3;
                        if (var25.getRight() > var3) {
                           var4 = Math.max(var3, var25.getRight() + var25.getAnchor(ConstraintAnchor.Type.RIGHT).getMargin());
                        }
                     }

                     var28 = true;
                     var3 = var4;
                  }

                  var4 = var2;
                  if (var15 != var13) {
                     var25.setHeight(var15);
                     var4 = var2;
                     if (var32) {
                        var4 = var2;
                        if (var25.getBottom() > var2) {
                           var4 = Math.max(var2, var25.getBottom() + var25.getAnchor(ConstraintAnchor.Type.BOTTOM).getMargin());
                        }
                     }

                     var28 = true;
                  }

                  var28 |= ((VirtualLayout)var25).needSolverPass();
                  var2 = var4;
               }

               ++var7;
            }

            var13 = 0;
            var28 = var14;

            int var33;
            boolean var34;
            while(true) {
               var16 = var3;
               var33 = var2;
               var34 = var27;
               if (var13 >= 2) {
                  break;
               }

               var33 = 0;
               boolean var29 = var27;

               boolean var30;
               for(var4 = var8; var33 < var4; var29 = var30) {
                  var24 = (ConstraintWidget)this.mVariableDimensionsWidgets.get(var33);
                  if ((!(var24 instanceof Helper) || var24 instanceof VirtualLayout) && !(var24 instanceof Guideline) && var24.getVisibility() != 8 && (!var28 || !var24.horizontalRun.dimension.resolved || !var24.verticalRun.dimension.resolved) && !(var24 instanceof VirtualLayout)) {
                     int var18 = var24.getWidth();
                     var16 = var24.getHeight();
                     var15 = var24.getBaselineDistance();
                     var8 = BasicMeasure.Measure.TRY_GIVEN_DIMENSIONS;
                     if (var13 == 1) {
                        var8 = BasicMeasure.Measure.USE_GIVEN_DIMENSIONS;
                     }

                     var30 = this.measure(var23, var24, var8) | var29;
                     if (var1.mMetrics != null) {
                        Metrics var36 = var1.mMetrics;
                        ++var36.measuredMatchWidgets;
                     }

                     int var19 = var24.getWidth();
                     int var17 = var24.getHeight();
                     var7 = var3;
                     if (var19 != var18) {
                        var24.setWidth(var19);
                        var7 = var3;
                        if (var31) {
                           var7 = var3;
                           if (var24.getRight() > var3) {
                              var7 = Math.max(var3, var24.getRight() + var24.getAnchor(ConstraintAnchor.Type.RIGHT).getMargin());
                           }
                        }

                        var30 = true;
                     }

                     var3 = var2;
                     if (var17 != var16) {
                        var24.setHeight(var17);
                        var3 = var2;
                        if (var32) {
                           var3 = var2;
                           if (var24.getBottom() > var2) {
                              var3 = Math.max(var2, var24.getBottom() + var24.getAnchor(ConstraintAnchor.Type.BOTTOM).getMargin());
                           }
                        }

                        var30 = true;
                     }

                     if (var24.hasBaseline() && var15 != var24.getBaselineDistance()) {
                        var30 = true;
                        var15 = var7;
                        var2 = var3;
                     } else {
                        var2 = var3;
                        var15 = var7;
                     }
                  } else {
                     var15 = var3;
                     var30 = var29;
                  }

                  ++var33;
                  var3 = var15;
               }

               var16 = var3;
               var33 = var2;
               var34 = var29;
               if (!var29) {
                  break;
               }

               this.solveLinearSystem(var1, "intermediate pass", var12, var10);
               ++var13;
               var29 = false;
               var8 = var4;
               var27 = var29;
            }

            if (var34) {
               this.solveLinearSystem(var1, "2nd pass", var12, var10);
               if (var1.getWidth() < var16) {
                  var1.setWidth(var16);
                  var26 = true;
               } else {
                  var26 = false;
               }

               if (var1.getHeight() < var33) {
                  var1.setHeight(var33);
                  var26 = true;
               }

               if (var26) {
                  this.solveLinearSystem(var1, "3rd pass", var12, var10);
               }
            }
         }

         var1.setOptimizationLevel(var5);
      }

      return 0L;
   }

   public void updateHierarchy(ConstraintWidgetContainer var1) {
      this.mVariableDimensionsWidgets.clear();
      int var3 = var1.mChildren.size();

      for(int var2 = 0; var2 < var3; ++var2) {
         ConstraintWidget var4 = (ConstraintWidget)var1.mChildren.get(var2);
         if (var4.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || var4.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            this.mVariableDimensionsWidgets.add(var4);
         }
      }

      var1.invalidateGraph();
   }

   public static class Measure {
      public static int SELF_DIMENSIONS;
      public static int TRY_GIVEN_DIMENSIONS;
      public static int USE_GIVEN_DIMENSIONS;
      public ConstraintWidget.DimensionBehaviour horizontalBehavior;
      public int horizontalDimension;
      public int measureStrategy;
      public int measuredBaseline;
      public boolean measuredHasBaseline;
      public int measuredHeight;
      public boolean measuredNeedsSolverPass;
      public int measuredWidth;
      public ConstraintWidget.DimensionBehaviour verticalBehavior;
      public int verticalDimension;
   }

   public interface Measurer {
      void didMeasures();

      void measure(ConstraintWidget var1, Measure var2);
   }
}
