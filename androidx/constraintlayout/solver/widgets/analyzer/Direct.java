package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.widgets.Barrier;
import androidx.constraintlayout.solver.widgets.ChainHead;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import androidx.constraintlayout.solver.widgets.Guideline;
import java.util.ArrayList;
import java.util.Iterator;

public class Direct {
   private static final boolean APPLY_MATCH_PARENT = false;
   private static final boolean DEBUG = false;
   private static BasicMeasure.Measure measure = new BasicMeasure.Measure();

   private static boolean canMeasure(ConstraintWidget var0) {
      ConstraintWidget.DimensionBehaviour var6 = var0.getHorizontalDimensionBehaviour();
      ConstraintWidget.DimensionBehaviour var7 = var0.getVerticalDimensionBehaviour();
      ConstraintWidgetContainer var5;
      if (var0.getParent() != null) {
         var5 = (ConstraintWidgetContainer)var0.getParent();
      } else {
         var5 = null;
      }

      if (var5 != null) {
         var5.getHorizontalDimensionBehaviour();
         ConstraintWidget.DimensionBehaviour var8 = ConstraintWidget.DimensionBehaviour.FIXED;
      }

      ConstraintWidget.DimensionBehaviour var9;
      if (var5 != null) {
         var5.getVerticalDimensionBehaviour();
         var9 = ConstraintWidget.DimensionBehaviour.FIXED;
      }

      var9 = ConstraintWidget.DimensionBehaviour.FIXED;
      boolean var4 = false;
      boolean var1;
      if (var6 != var9 && var6 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && (var6 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || var0.mMatchConstraintDefaultWidth != 0 || var0.mDimensionRatio != 0.0F || !var0.hasDanglingDimension(0)) && !var0.isResolvedHorizontally()) {
         var1 = false;
      } else {
         var1 = true;
      }

      boolean var2;
      if (var7 != ConstraintWidget.DimensionBehaviour.FIXED && var7 != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && (var7 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || var0.mMatchConstraintDefaultHeight != 0 || var0.mDimensionRatio != 0.0F || !var0.hasDanglingDimension(1)) && !var0.isResolvedVertically()) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (var0.mDimensionRatio > 0.0F && (var1 || var2)) {
         return true;
      } else {
         boolean var3 = var4;
         if (var1) {
            var3 = var4;
            if (var2) {
               var3 = true;
            }
         }

         return var3;
      }
   }

   private static void horizontalSolvingPass(ConstraintWidget var0, BasicMeasure.Measurer var1, boolean var2) {
      if (!(var0 instanceof ConstraintWidgetContainer) && var0.isMeasureRequested() && canMeasure(var0)) {
         ConstraintWidgetContainer.measure(var0, var1, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
      }

      ConstraintAnchor var8 = var0.getAnchor(ConstraintAnchor.Type.LEFT);
      ConstraintAnchor var7 = var0.getAnchor(ConstraintAnchor.Type.RIGHT);
      int var5 = var8.getFinalValue();
      int var4 = var7.getFinalValue();
      int var3;
      boolean var6;
      ConstraintAnchor var9;
      boolean var11;
      if (var8.getDependents() != null && var8.hasFinalValue()) {
         Iterator var10 = var8.getDependents().iterator();

         label229:
         while(true) {
            ConstraintWidget var13;
            do {
               do {
                  do {
                     do {
                        do {
                           do {
                              while(true) {
                                 if (!var10.hasNext()) {
                                    break label229;
                                 }

                                 var9 = (ConstraintAnchor)var10.next();
                                 var13 = var9.mOwner;
                                 var6 = canMeasure(var13);
                                 if (var13.isMeasureRequested() && var6) {
                                    ConstraintWidgetContainer.measure(var13, var1, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
                                 }

                                 if (var13.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !var6) {
                                    break;
                                 }

                                 if (!var13.isMeasureRequested()) {
                                    if (var9 == var13.mLeft && var13.mRight.mTarget == null) {
                                       var3 = var13.mLeft.getMargin() + var5;
                                       var13.setFinalHorizontal(var3, var13.getWidth() + var3);
                                       horizontalSolvingPass(var13, var1, var2);
                                    } else if (var9 == var13.mRight && var13.mLeft.mTarget == null) {
                                       var3 = var5 - var13.mRight.getMargin();
                                       var13.setFinalHorizontal(var3 - var13.getWidth(), var3);
                                       horizontalSolvingPass(var13, var1, var2);
                                    } else if (var9 == var13.mLeft && var13.mRight.mTarget != null && var13.mRight.mTarget.hasFinalValue() && !var13.isInHorizontalChain()) {
                                       solveHorizontalCenterConstraints(var1, var13, var2);
                                    }
                                 }
                              }
                           } while(var13.getHorizontalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                        } while(var13.mMatchConstraintMaxWidth < 0);
                     } while(var13.mMatchConstraintMinWidth < 0);
                  } while(var13.getVisibility() != 8 && (var13.mMatchConstraintDefaultWidth != 0 || var13.getDimensionRatio() != 0.0F));
               } while(var13.isInHorizontalChain());
            } while(var13.isInVirtualLayout());

            if ((var9 != var13.mLeft || var13.mRight.mTarget == null || !var13.mRight.mTarget.hasFinalValue()) && (var9 != var13.mRight || var13.mLeft.mTarget == null || !var13.mLeft.mTarget.hasFinalValue())) {
               var11 = false;
            } else {
               var11 = true;
            }

            if (var11 && !var13.isInHorizontalChain()) {
               solveHorizontalMatchConstraint(var0, var1, var13, var2);
            }
         }
      }

      if (!(var0 instanceof Guideline)) {
         if (var7.getDependents() != null && var7.hasFinalValue()) {
            Iterator var14 = var7.getDependents().iterator();

            while(true) {
               ConstraintWidget var12;
               do {
                  do {
                     do {
                        label146:
                        do {
                           while(var14.hasNext()) {
                              var9 = (ConstraintAnchor)var14.next();
                              var12 = var9.mOwner;
                              var6 = canMeasure(var12);
                              if (var12.isMeasureRequested() && var6) {
                                 ConstraintWidgetContainer.measure(var12, var1, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
                              }

                              if ((var9 != var12.mLeft || var12.mRight.mTarget == null || !var12.mRight.mTarget.hasFinalValue()) && (var9 != var12.mRight || var12.mLeft.mTarget == null || !var12.mLeft.mTarget.hasFinalValue())) {
                                 var11 = false;
                              } else {
                                 var11 = true;
                              }

                              if (var12.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !var6) {
                                 continue label146;
                              }

                              if (!var12.isMeasureRequested()) {
                                 if (var9 == var12.mLeft && var12.mRight.mTarget == null) {
                                    var3 = var12.mLeft.getMargin() + var4;
                                    var12.setFinalHorizontal(var3, var12.getWidth() + var3);
                                    horizontalSolvingPass(var12, var1, var2);
                                 } else if (var9 == var12.mRight && var12.mLeft.mTarget == null) {
                                    var3 = var4 - var12.mRight.getMargin();
                                    var12.setFinalHorizontal(var3 - var12.getWidth(), var3);
                                    horizontalSolvingPass(var12, var1, var2);
                                 } else if (var11 && !var12.isInHorizontalChain()) {
                                    solveHorizontalCenterConstraints(var1, var12, var2);
                                 }
                              }
                           }

                           return;
                        } while(var12.getHorizontalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                     } while(var12.mMatchConstraintMaxWidth < 0);
                  } while(var12.mMatchConstraintMinWidth < 0);
               } while(var12.getVisibility() != 8 && (var12.mMatchConstraintDefaultWidth != 0 || var12.getDimensionRatio() != 0.0F));

               if (!var12.isInHorizontalChain() && !var12.isInVirtualLayout() && var11 && !var12.isInHorizontalChain()) {
                  solveHorizontalMatchConstraint(var0, var1, var12, var2);
               }
            }
         }
      }
   }

   private static void solveBarrier(Barrier var0, BasicMeasure.Measurer var1, int var2, boolean var3) {
      if (var0.allSolved()) {
         if (var2 == 0) {
            horizontalSolvingPass(var0, var1, var3);
         } else {
            verticalSolvingPass(var0, var1);
         }
      }

   }

   public static boolean solveChain(ConstraintWidgetContainer var0, LinearSystem var1, int var2, int var3, ChainHead var4, boolean var5, boolean var6, boolean var7) {
      boolean var19 = false;
      if (var7) {
         return false;
      } else {
         if (var2 == 0) {
            if (!var0.isResolvedHorizontally()) {
               return false;
            }
         } else if (!var0.isResolvedVertically()) {
            return false;
         }

         boolean var20 = var0.isRtl();
         ConstraintWidget var21 = var4.getFirst();
         ConstraintWidget var22 = var4.getLast();
         ConstraintWidget var26 = var4.getFirstVisibleWidget();
         ConstraintWidget var25 = var4.getLastVisibleWidget();
         ConstraintWidget var27 = var4.getHead();
         ConstraintAnchor var29 = var21.mListAnchors[var3];
         ConstraintAnchor[] var33 = var22.mListAnchors;
         int var14 = var3 + 1;
         ConstraintAnchor var34 = var33[var14];
         var7 = var19;
         if (var29.mTarget != null) {
            if (var34.mTarget == null) {
               var7 = var19;
            } else {
               var7 = var19;
               if (var29.mTarget.hasFinalValue()) {
                  if (!var34.mTarget.hasFinalValue()) {
                     var7 = var19;
                  } else {
                     var7 = var19;
                     if (var26 != null) {
                        if (var25 == null) {
                           var7 = var19;
                        } else {
                           int var16 = var29.mTarget.getFinalValue() + var26.mListAnchors[var3].getMargin();
                           int var15 = var34.mTarget.getFinalValue() - var25.mListAnchors[var14].getMargin();
                           int var17 = var15 - var16;
                           if (var17 <= 0) {
                              return false;
                           }

                           BasicMeasure.Measure var28 = new BasicMeasure.Measure();
                           var22 = var21;
                           boolean var9 = false;
                           int var10 = 0;
                           int var11 = 0;
                           int var12 = 0;

                           while(true) {
                              Object var23 = null;
                              ConstraintAnchor var10000;
                              if (var9) {
                                 if (var10 == 0) {
                                    return false;
                                 }

                                 if (var10 != var11) {
                                    return false;
                                 }

                                 if (var17 < var12) {
                                    return false;
                                 }

                                 var11 = var17 - var12;
                                 int var31;
                                 if (var5) {
                                    var31 = var11 / (var10 + 1);
                                 } else {
                                    var31 = var11;
                                    if (var6) {
                                       var31 = var11;
                                       if (var10 > 2) {
                                          var31 = var11 / var10 - 1;
                                       }
                                    }
                                 }

                                 if (var10 == 1) {
                                    float var8;
                                    if (var2 == 0) {
                                       var8 = var27.getHorizontalBiasPercent();
                                    } else {
                                       var8 = var27.getVerticalBiasPercent();
                                    }

                                    var3 = (int)((float)var16 + 0.5F + (float)var31 * var8);
                                    if (var2 == 0) {
                                       var26.setFinalHorizontal(var3, var26.getWidth() + var3);
                                    } else {
                                       var26.setFinalVertical(var3, var26.getHeight() + var3);
                                    }

                                    horizontalSolvingPass(var26, var0.getMeasurer(), var20);
                                    return true;
                                 }

                                 if (!var5) {
                                    if (var6) {
                                       if (var10 == 2) {
                                          if (var2 == 0) {
                                             var26.setFinalHorizontal(var16, var26.getWidth() + var16);
                                             var25.setFinalHorizontal(var15 - var25.getWidth(), var15);
                                             horizontalSolvingPass(var26, var0.getMeasurer(), var20);
                                             horizontalSolvingPass(var25, var0.getMeasurer(), var20);
                                          } else {
                                             var26.setFinalVertical(var16, var26.getHeight() + var16);
                                             var25.setFinalVertical(var15 - var25.getHeight(), var15);
                                             verticalSolvingPass(var26, var0.getMeasurer());
                                             verticalSolvingPass(var25, var0.getMeasurer());
                                          }

                                          return true;
                                       }

                                       return false;
                                    }
                                 } else {
                                    var11 = var16 + var31;
                                    boolean var32 = false;
                                    var21 = var21;

                                    while(!var32) {
                                       var10000 = var21.mListAnchors[var3];
                                       if (var21.getVisibility() == 8) {
                                          if (var2 == 0) {
                                             var21.setFinalHorizontal(var11, var11);
                                             horizontalSolvingPass(var21, var0.getMeasurer(), var20);
                                          } else {
                                             var21.setFinalVertical(var11, var11);
                                             verticalSolvingPass(var21, var0.getMeasurer());
                                          }
                                       } else {
                                          var12 = var11 + var21.mListAnchors[var3].getMargin();
                                          if (var2 == 0) {
                                             var21.setFinalHorizontal(var12, var21.getWidth() + var12);
                                             horizontalSolvingPass(var21, var0.getMeasurer(), var20);
                                             var11 = var21.getWidth();
                                          } else {
                                             var21.setFinalVertical(var12, var21.getHeight() + var12);
                                             verticalSolvingPass(var21, var0.getMeasurer());
                                             var11 = var21.getHeight();
                                          }

                                          var11 = var12 + var11 + var21.mListAnchors[var14].getMargin() + var31;
                                       }

                                       ConstraintWidget var30;
                                       label142: {
                                          var21.addToSolver(var1, false);
                                          var29 = var21.mListAnchors[var14].mTarget;
                                          if (var29 != null) {
                                             var22 = var29.mOwner;
                                             if (var22.mListAnchors[var3].mTarget != null) {
                                                var30 = var22;
                                                if (var22.mListAnchors[var3].mTarget.mOwner == var21) {
                                                   break label142;
                                                }
                                             }
                                          }

                                          var30 = null;
                                       }

                                       if (var30 != null) {
                                          var21 = var30;
                                       } else {
                                          var32 = true;
                                       }
                                    }
                                 }

                                 var7 = true;
                                 break;
                              }

                              var10000 = var22.mListAnchors[var3];
                              if (!canMeasure(var22)) {
                                 return false;
                              }

                              if (var22.mListDimensionBehaviors[var2] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                                 return false;
                              }

                              if (var22.isMeasureRequested()) {
                                 ConstraintWidgetContainer.measure(var22, var0.getMeasurer(), var28, BasicMeasure.Measure.SELF_DIMENSIONS);
                              }

                              int var18 = var22.mListAnchors[var3].getMargin();
                              int var13;
                              if (var2 == 0) {
                                 var13 = var22.getWidth();
                              } else {
                                 var13 = var22.getHeight();
                              }

                              var12 = var12 + var18 + var13 + var22.mListAnchors[var14].getMargin();
                              var13 = var11 + 1;
                              var11 = var10;
                              if (var22.getVisibility() != 8) {
                                 var11 = var10 + 1;
                              }

                              ConstraintAnchor var24 = var22.mListAnchors[var14].mTarget;
                              var21 = (ConstraintWidget)var23;
                              if (var24 != null) {
                                 ConstraintWidget var35 = var24.mOwner;
                                 var21 = (ConstraintWidget)var23;
                                 if (var35.mListAnchors[var3].mTarget != null) {
                                    if (var35.mListAnchors[var3].mTarget.mOwner != var22) {
                                       var21 = (ConstraintWidget)var23;
                                    } else {
                                       var21 = var35;
                                    }
                                 }
                              }

                              if (var21 != null) {
                                 var22 = var21;
                              } else {
                                 var9 = true;
                              }

                              var10 = var11;
                              var11 = var13;
                           }
                        }
                     }
                  }
               }
            }
         }

         return var7;
      }
   }

   private static void solveHorizontalCenterConstraints(BasicMeasure.Measurer var0, ConstraintWidget var1, boolean var2) {
      float var3 = var1.getHorizontalBiasPercent();
      int var4 = var1.mLeft.mTarget.getFinalValue();
      int var5 = var1.mRight.mTarget.getFinalValue();
      int var7 = var1.mLeft.getMargin();
      int var6 = var1.mRight.getMargin();
      if (var4 == var5) {
         var3 = 0.5F;
      } else {
         var4 += var7;
         var5 -= var6;
      }

      var7 = var1.getWidth();
      var6 = var5 - var4 - var7;
      if (var4 > var5) {
         var6 = var4 - var5 - var7;
      }

      int var8 = (int)(var3 * (float)var6 + 0.5F) + var4;
      var6 = var8 + var7;
      if (var4 > var5) {
         var6 = var8 - var7;
      }

      var1.setFinalHorizontal(var8, var6);
      horizontalSolvingPass(var1, var0, var2);
   }

   private static void solveHorizontalMatchConstraint(ConstraintWidget var0, BasicMeasure.Measurer var1, ConstraintWidget var2, boolean var3) {
      float var4 = var2.getHorizontalBiasPercent();
      int var8 = var2.mLeft.mTarget.getFinalValue() + var2.mLeft.getMargin();
      int var7 = var2.mRight.mTarget.getFinalValue() - var2.mRight.getMargin();
      if (var7 >= var8) {
         int var6 = var2.getWidth();
         int var5 = var6;
         if (var2.getVisibility() != 8) {
            if (var2.mMatchConstraintDefaultWidth == 2) {
               if (var0 instanceof ConstraintWidgetContainer) {
                  var5 = var0.getWidth();
               } else {
                  var5 = var0.getParent().getWidth();
               }

               var5 = (int)(var2.getHorizontalBiasPercent() * 0.5F * (float)var5);
            } else {
               var5 = var6;
               if (var2.mMatchConstraintDefaultWidth == 0) {
                  var5 = var7 - var8;
               }
            }

            var6 = Math.max(var2.mMatchConstraintMinWidth, var5);
            var5 = var6;
            if (var2.mMatchConstraintMaxWidth > 0) {
               var5 = Math.min(var2.mMatchConstraintMaxWidth, var6);
            }
         }

         var6 = var8 + (int)(var4 * (float)(var7 - var8 - var5) + 0.5F);
         var2.setFinalHorizontal(var6, var5 + var6);
         horizontalSolvingPass(var2, var1, var3);
      }

   }

   private static void solveVerticalCenterConstraints(BasicMeasure.Measurer var0, ConstraintWidget var1) {
      float var2 = var1.getVerticalBiasPercent();
      int var3 = var1.mTop.mTarget.getFinalValue();
      int var4 = var1.mBottom.mTarget.getFinalValue();
      int var6 = var1.mTop.getMargin();
      int var5 = var1.mBottom.getMargin();
      if (var3 == var4) {
         var2 = 0.5F;
      } else {
         var3 += var6;
         var4 -= var5;
      }

      int var7 = var1.getHeight();
      var5 = var4 - var3 - var7;
      if (var3 > var4) {
         var5 = var3 - var4 - var7;
      }

      int var8 = (int)(var2 * (float)var5 + 0.5F);
      var5 = var3 + var8;
      var6 = var5 + var7;
      if (var3 > var4) {
         var5 = var3 - var8;
         var6 = var5 - var7;
      }

      var1.setFinalVertical(var5, var6);
      verticalSolvingPass(var1, var0);
   }

   private static void solveVerticalMatchConstraint(ConstraintWidget var0, BasicMeasure.Measurer var1, ConstraintWidget var2) {
      float var3 = var2.getVerticalBiasPercent();
      int var6 = var2.mTop.mTarget.getFinalValue() + var2.mTop.getMargin();
      int var7 = var2.mBottom.mTarget.getFinalValue() - var2.mBottom.getMargin();
      if (var7 >= var6) {
         int var5 = var2.getHeight();
         int var4 = var5;
         if (var2.getVisibility() != 8) {
            if (var2.mMatchConstraintDefaultHeight == 2) {
               if (var0 instanceof ConstraintWidgetContainer) {
                  var4 = var0.getHeight();
               } else {
                  var4 = var0.getParent().getHeight();
               }

               var4 = (int)(var3 * 0.5F * (float)var4);
            } else {
               var4 = var5;
               if (var2.mMatchConstraintDefaultHeight == 0) {
                  var4 = var7 - var6;
               }
            }

            var5 = Math.max(var2.mMatchConstraintMinHeight, var4);
            var4 = var5;
            if (var2.mMatchConstraintMaxHeight > 0) {
               var4 = Math.min(var2.mMatchConstraintMaxHeight, var5);
            }
         }

         var5 = var6 + (int)(var3 * (float)(var7 - var6 - var4) + 0.5F);
         var2.setFinalVertical(var5, var4 + var5);
         verticalSolvingPass(var2, var1);
      }

   }

   public static void solvingPass(ConstraintWidgetContainer var0, BasicMeasure.Measurer var1) {
      ConstraintWidget.DimensionBehaviour var12 = var0.getHorizontalDimensionBehaviour();
      ConstraintWidget.DimensionBehaviour var11 = var0.getVerticalDimensionBehaviour();
      var0.resetFinalResolution();
      ArrayList var10 = var0.getChildren();
      int var8 = var10.size();
      byte var7 = 0;

      int var2;
      for(var2 = 0; var2 < var8; ++var2) {
         ((ConstraintWidget)var10.get(var2)).resetFinalResolution();
      }

      boolean var9 = var0.isRtl();
      if (var12 == ConstraintWidget.DimensionBehaviour.FIXED) {
         var0.setFinalHorizontal(0, var0.getWidth());
      } else {
         var0.setFinalLeft(0);
      }

      int var3 = 0;
      boolean var4 = false;

      boolean var5;
      boolean var6;
      boolean var15;
      ConstraintWidget var18;
      Guideline var19;
      for(var15 = false; var3 < var8; var15 = var5) {
         var18 = (ConstraintWidget)var10.get(var3);
         if (var18 instanceof Guideline) {
            var19 = (Guideline)var18;
            var6 = var4;
            var5 = var15;
            if (var19.getOrientation() == 1) {
               if (var19.getRelativeBegin() != -1) {
                  var19.setFinalValue(var19.getRelativeBegin());
               } else if (var19.getRelativeEnd() != -1 && var0.isResolvedHorizontally()) {
                  var19.setFinalValue(var0.getWidth() - var19.getRelativeEnd());
               } else if (var0.isResolvedHorizontally()) {
                  var19.setFinalValue((int)(var19.getRelativePercent() * (float)var0.getWidth() + 0.5F));
               }

               var6 = true;
               var5 = var15;
            }
         } else {
            var6 = var4;
            var5 = var15;
            if (var18 instanceof Barrier) {
               var6 = var4;
               var5 = var15;
               if (((Barrier)var18).getOrientation() == 0) {
                  var5 = true;
                  var6 = var4;
               }
            }
         }

         ++var3;
         var4 = var6;
      }

      if (var4) {
         for(var3 = 0; var3 < var8; ++var3) {
            var18 = (ConstraintWidget)var10.get(var3);
            if (var18 instanceof Guideline) {
               var19 = (Guideline)var18;
               if (var19.getOrientation() == 1) {
                  horizontalSolvingPass(var19, var1, var9);
               }
            }
         }
      }

      horizontalSolvingPass(var0, var1, var9);
      if (var15) {
         for(var2 = 0; var2 < var8; ++var2) {
            var18 = (ConstraintWidget)var10.get(var2);
            if (var18 instanceof Barrier) {
               Barrier var20 = (Barrier)var18;
               if (var20.getOrientation() == 0) {
                  solveBarrier(var20, var1, 0, var9);
               }
            }
         }
      }

      if (var11 == ConstraintWidget.DimensionBehaviour.FIXED) {
         var0.setFinalVertical(0, var0.getHeight());
      } else {
         var0.setFinalTop(0);
      }

      var3 = 0;
      var4 = false;

      ConstraintWidget var16;
      Guideline var17;
      for(var15 = false; var3 < var8; var15 = var6) {
         var16 = (ConstraintWidget)var10.get(var3);
         if (var16 instanceof Guideline) {
            var17 = (Guideline)var16;
            var5 = var4;
            var6 = var15;
            if (var17.getOrientation() == 0) {
               if (var17.getRelativeBegin() != -1) {
                  var17.setFinalValue(var17.getRelativeBegin());
               } else if (var17.getRelativeEnd() != -1 && var0.isResolvedVertically()) {
                  var17.setFinalValue(var0.getHeight() - var17.getRelativeEnd());
               } else if (var0.isResolvedVertically()) {
                  var17.setFinalValue((int)(var17.getRelativePercent() * (float)var0.getHeight() + 0.5F));
               }

               var5 = true;
               var6 = var15;
            }
         } else {
            var5 = var4;
            var6 = var15;
            if (var16 instanceof Barrier) {
               var5 = var4;
               var6 = var15;
               if (((Barrier)var16).getOrientation() == 1) {
                  var6 = true;
                  var5 = var4;
               }
            }
         }

         ++var3;
         var4 = var5;
      }

      if (var4) {
         for(var3 = 0; var3 < var8; ++var3) {
            var16 = (ConstraintWidget)var10.get(var3);
            if (var16 instanceof Guideline) {
               var17 = (Guideline)var16;
               if (var17.getOrientation() == 0) {
                  verticalSolvingPass(var17, var1);
               }
            }
         }
      }

      verticalSolvingPass(var0, var1);
      var3 = var7;
      ConstraintWidget var13;
      if (var15) {
         var2 = 0;

         while(true) {
            var3 = var7;
            if (var2 >= var8) {
               break;
            }

            var13 = (ConstraintWidget)var10.get(var2);
            if (var13 instanceof Barrier) {
               Barrier var14 = (Barrier)var13;
               if (var14.getOrientation() == 1) {
                  solveBarrier(var14, var1, 1, var9);
               }
            }

            ++var2;
         }
      }

      for(; var3 < var8; ++var3) {
         var13 = (ConstraintWidget)var10.get(var3);
         if (var13.isMeasureRequested() && canMeasure(var13)) {
            ConstraintWidgetContainer.measure(var13, var1, measure, BasicMeasure.Measure.SELF_DIMENSIONS);
            horizontalSolvingPass(var13, var1, var9);
            verticalSolvingPass(var13, var1);
         }
      }

   }

   private static void verticalSolvingPass(ConstraintWidget var0, BasicMeasure.Measurer var1) {
      if (!(var0 instanceof ConstraintWidgetContainer) && var0.isMeasureRequested() && canMeasure(var0)) {
         ConstraintWidgetContainer.measure(var0, var1, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
      }

      ConstraintAnchor var7 = var0.getAnchor(ConstraintAnchor.Type.TOP);
      ConstraintAnchor var6 = var0.getAnchor(ConstraintAnchor.Type.BOTTOM);
      int var4 = var7.getFinalValue();
      int var3 = var6.getFinalValue();
      int var2;
      boolean var5;
      ConstraintWidget var8;
      boolean var13;
      if (var7.getDependents() != null && var7.hasFinalValue()) {
         Iterator var15 = var7.getDependents().iterator();

         label538:
         while(true) {
            ConstraintAnchor var9;
            do {
               do {
                  do {
                     do {
                        do {
                           do {
                              while(true) {
                                 if (!var15.hasNext()) {
                                    break label538;
                                 }

                                 var9 = (ConstraintAnchor)var15.next();
                                 var8 = var9.mOwner;
                                 var5 = canMeasure(var8);
                                 if (var8.isMeasureRequested() && var5) {
                                    ConstraintWidgetContainer.measure(var8, var1, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
                                 }

                                 if (var8.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !var5) {
                                    break;
                                 }

                                 if (!var8.isMeasureRequested()) {
                                    if (var9 == var8.mTop && var8.mBottom.mTarget == null) {
                                       var2 = var8.mTop.getMargin() + var4;
                                       var8.setFinalVertical(var2, var8.getHeight() + var2);
                                       verticalSolvingPass(var8, var1);
                                    } else if (var9 == var8.mBottom && var8.mBottom.mTarget == null) {
                                       var2 = var4 - var8.mBottom.getMargin();
                                       var8.setFinalVertical(var2 - var8.getHeight(), var2);
                                       verticalSolvingPass(var8, var1);
                                    } else if (var9 == var8.mTop && var8.mBottom.mTarget != null && var8.mBottom.mTarget.hasFinalValue()) {
                                       solveVerticalCenterConstraints(var1, var8);
                                    }
                                 }
                              }
                           } while(var8.getVerticalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                        } while(var8.mMatchConstraintMaxHeight < 0);
                     } while(var8.mMatchConstraintMinHeight < 0);
                  } while(var8.getVisibility() != 8 && (var8.mMatchConstraintDefaultHeight != 0 || var8.getDimensionRatio() != 0.0F));
               } while(var8.isInVerticalChain());
            } while(var8.isInVirtualLayout());

            if ((var9 != var8.mTop || var8.mBottom.mTarget == null || !var8.mBottom.mTarget.hasFinalValue()) && (var9 != var8.mBottom || var8.mTop.mTarget == null || !var8.mTop.mTarget.hasFinalValue())) {
               var13 = false;
            } else {
               var13 = true;
            }

            if (var13 && !var8.isInVerticalChain()) {
               solveVerticalMatchConstraint(var0, var1, var8);
            }
         }
      }

      if (!(var0 instanceof Guideline)) {
         Iterator var14;
         if (var6.getDependents() != null && var6.hasFinalValue()) {
            var14 = var6.getDependents().iterator();

            label473:
            while(true) {
               do {
                  do {
                     do {
                        do {
                           while(true) {
                              if (!var14.hasNext()) {
                                 break label473;
                              }

                              var7 = (ConstraintAnchor)var14.next();
                              var8 = var7.mOwner;
                              var5 = canMeasure(var8);
                              if (var8.isMeasureRequested() && var5) {
                                 ConstraintWidgetContainer.measure(var8, var1, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
                              }

                              if ((var7 != var8.mTop || var8.mBottom.mTarget == null || !var8.mBottom.mTarget.hasFinalValue()) && (var7 != var8.mBottom || var8.mTop.mTarget == null || !var8.mTop.mTarget.hasFinalValue())) {
                                 var13 = false;
                              } else {
                                 var13 = true;
                              }

                              if (var8.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !var5) {
                                 break;
                              }

                              if (!var8.isMeasureRequested()) {
                                 if (var7 == var8.mTop && var8.mBottom.mTarget == null) {
                                    var2 = var8.mTop.getMargin() + var3;
                                    var8.setFinalVertical(var2, var8.getHeight() + var2);
                                    verticalSolvingPass(var8, var1);
                                 } else if (var7 == var8.mBottom && var8.mTop.mTarget == null) {
                                    var2 = var3 - var8.mBottom.getMargin();
                                    var8.setFinalVertical(var2 - var8.getHeight(), var2);
                                    verticalSolvingPass(var8, var1);
                                 } else if (var13 && !var8.isInVerticalChain()) {
                                    solveVerticalCenterConstraints(var1, var8);
                                 }
                              }
                           }
                        } while(var8.getVerticalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT);
                     } while(var8.mMatchConstraintMaxHeight < 0);
                  } while(var8.mMatchConstraintMinHeight < 0);
               } while(var8.getVisibility() != 8 && (var8.mMatchConstraintDefaultHeight != 0 || var8.getDimensionRatio() != 0.0F));

               if (!var8.isInVerticalChain() && !var8.isInVirtualLayout() && var13 && !var8.isInVerticalChain()) {
                  solveVerticalMatchConstraint(var0, var1, var8);
               }
            }
         }

         ConstraintAnchor var12 = var0.getAnchor(ConstraintAnchor.Type.BASELINE);
         if (var12.getDependents() != null && var12.hasFinalValue()) {
            var2 = var12.getFinalValue();
            var14 = var12.getDependents().iterator();

            while(true) {
               do {
                  if (!var14.hasNext()) {
                     return;
                  }

                  var7 = (ConstraintAnchor)var14.next();
                  var0 = var7.mOwner;
                  var5 = canMeasure(var0);
                  if (var0.isMeasureRequested() && var5) {
                     ConstraintWidgetContainer.measure(var0, var1, new BasicMeasure.Measure(), BasicMeasure.Measure.SELF_DIMENSIONS);
                  }
               } while(var0.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && !var5);

               if (!var0.isMeasureRequested() && var7 == var0.mBaseline) {
                  var0.setFinalBaseline(var2);

                  try {
                     verticalSolvingPass(var0, var1);
                  } finally {
                     ;
                  }
               }
            }
         }
      }
   }
}
