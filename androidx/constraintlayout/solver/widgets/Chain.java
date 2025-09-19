package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.ArrayRow;
import androidx.constraintlayout.solver.LinearSystem;
import androidx.constraintlayout.solver.SolverVariable;
import java.util.ArrayList;

public class Chain {
   private static final boolean DEBUG = false;
   public static final boolean USE_CHAIN_OPTIMIZATION = false;

   static void applyChainConstraints(ConstraintWidgetContainer var0, LinearSystem var1, int var2, int var3, ChainHead var4) {
      ConstraintWidget var26 = var4.mFirst;
      ConstraintWidget var23 = var4.mLast;
      ConstraintWidget var20 = var4.mFirstVisibleWidget;
      ConstraintWidget var24 = var4.mLastVisibleWidget;
      ConstraintWidget var18 = var4.mHead;
      float var5 = var4.mTotalWeight;
      ConstraintWidget var17 = var4.mFirstMatchConstraintWidget;
      var17 = var4.mLastMatchConstraintWidget;
      boolean var12;
      if (var0.mListDimensionBehaviors[var2] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
         var12 = true;
      } else {
         var12 = false;
      }

      boolean var8;
      int var9;
      boolean var10;
      boolean var13;
      label477: {
         label476: {
            int var11;
            if (var2 == 0) {
               if (var18.mHorizontalChainStyle == 0) {
                  var8 = true;
               } else {
                  var8 = false;
               }

               if (var18.mHorizontalChainStyle == 1) {
                  var9 = 1;
               } else {
                  var9 = 0;
               }

               var10 = var8;
               var11 = var9;
               if (var18.mHorizontalChainStyle == 2) {
                  break label476;
               }
            } else {
               if (var18.mVerticalChainStyle == 0) {
                  var8 = true;
               } else {
                  var8 = false;
               }

               if (var18.mVerticalChainStyle == 1) {
                  var9 = 1;
               } else {
                  var9 = 0;
               }

               var10 = var8;
               var11 = var9;
               if (var18.mVerticalChainStyle == 2) {
                  break label476;
               }
            }

            var13 = false;
            var9 = var11;
            break label477;
         }

         var13 = true;
         var10 = var8;
      }

      ConstraintWidget var19 = var26;
      var8 = false;

      while(true) {
         Object var25 = null;
         SolverVariable var21 = null;
         int var14;
         ConstraintAnchor var22;
         ConstraintAnchor var42;
         if (var8) {
            ConstraintAnchor[] var45;
            if (var24 != null) {
               var45 = var23.mListAnchors;
               var9 = var3 + 1;
               if (var45[var9].mTarget != null) {
                  var42 = var24.mListAnchors[var9];
                  if (var24.mListDimensionBehaviors[var2] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var24.mResolvedMatchConstraintDefault[var2] == 0) {
                     var8 = true;
                  } else {
                     var8 = false;
                  }

                  if (var8 && !var13 && var42.mTarget.mOwner == var0) {
                     var1.addEquality(var42.mSolverVariable, var42.mTarget.mSolverVariable, -var42.getMargin(), 5);
                  } else if (var13 && var42.mTarget.mOwner == var0) {
                     var1.addEquality(var42.mSolverVariable, var42.mTarget.mSolverVariable, -var42.getMargin(), 4);
                  }

                  var1.addLowerThan(var42.mSolverVariable, var23.mListAnchors[var9].mTarget.mSolverVariable, -var42.getMargin(), 6);
               }
            }

            ConstraintAnchor[] var29;
            int var38;
            if (var12) {
               var29 = var0.mListAnchors;
               var38 = var3 + 1;
               var1.addGreaterThan(var29[var38].mSolverVariable, var23.mListAnchors[var38].mSolverVariable, var23.mListAnchors[var38].getMargin(), 8);
            }

            ArrayList var30 = var4.mWeightedMatchConstraintsWidgets;
            SolverVariable var27;
            SolverVariable var28;
            int var39;
            if (var30 != null) {
               var9 = var30.size();
               if (var9 > 1) {
                  float var6;
                  if (var4.mHasUndefinedWeights && !var4.mHasComplexMatchWeights) {
                     var6 = (float)var4.mWidgetsMatchCount;
                  } else {
                     var6 = var5;
                  }

                  var17 = null;
                  var38 = 0;

                  for(float var7 = 0.0F; var38 < var9; var7 = var5) {
                     label429: {
                        label488: {
                           var19 = (ConstraintWidget)var30.get(var38);
                           var5 = var19.mWeight[var2];
                           if (var5 < 0.0F) {
                              if (var4.mHasComplexMatchWeights) {
                                 var1.addEquality(var19.mListAnchors[var3 + 1].mSolverVariable, var19.mListAnchors[var3].mSolverVariable, 0, 4);
                                 break label488;
                              }

                              var5 = 1.0F;
                           }

                           if (var5 != 0.0F) {
                              if (var17 != null) {
                                 var21 = var17.mListAnchors[var3].mSolverVariable;
                                 var45 = var17.mListAnchors;
                                 var39 = var3 + 1;
                                 SolverVariable var49 = var45[var39].mSolverVariable;
                                 var27 = var19.mListAnchors[var3].mSolverVariable;
                                 var28 = var19.mListAnchors[var39].mSolverVariable;
                                 ArrayRow var52 = var1.createRow();
                                 var52.createRowEqualMatchDimensions(var7, var6, var5, var21, var49, var27, var28);
                                 var1.addConstraint(var52);
                              }

                              var17 = var19;
                              break label429;
                           }

                           var1.addEquality(var19.mListAnchors[var3 + 1].mSolverVariable, var19.mListAnchors[var3].mSolverVariable, 0, 8);
                        }

                        var5 = var7;
                     }

                     ++var38;
                  }
               }
            }

            ConstraintAnchor var32;
            SolverVariable var33;
            ConstraintAnchor var35;
            SolverVariable var37;
            ConstraintAnchor var43;
            ConstraintAnchor var48;
            if (var20 != null && (var20 == var24 || var13)) {
               var32 = var26.mListAnchors[var3];
               ConstraintAnchor[] var36 = var23.mListAnchors;
               var38 = var3 + 1;
               var35 = var36[var38];
               if (var32.mTarget != null) {
                  var33 = var32.mTarget.mSolverVariable;
               } else {
                  var33 = null;
               }

               if (var35.mTarget != null) {
                  var37 = var35.mTarget.mSolverVariable;
               } else {
                  var37 = null;
               }

               var48 = var20.mListAnchors[var3];
               var42 = var24.mListAnchors[var38];
               if (var33 != null && var37 != null) {
                  if (var2 == 0) {
                     var5 = var18.mHorizontalBiasPercent;
                  } else {
                     var5 = var18.mVerticalBiasPercent;
                  }

                  var38 = var48.getMargin();
                  var2 = var42.getMargin();
                  var1.addCentering(var48.mSolverVariable, var33, var38, var5, var37, var42.mSolverVariable, var2, 7);
               }
            } else {
               ConstraintWidget var34;
               int var40;
               byte var41;
               SolverVariable var44;
               if (var10 && var20 != null) {
                  if (var4.mWidgetsMatchCount > 0 && var4.mWidgetsCount == var4.mWidgetsMatchCount) {
                     var12 = true;
                  } else {
                     var12 = false;
                  }

                  var34 = var20;

                  for(var19 = var20; var34 != null; var34 = var17) {
                     for(var17 = var34.mNextChainWidget[var2]; var17 != null && var17.getVisibility() == 8; var17 = var17.mNextChainWidget[var2]) {
                     }

                     if (var17 != null || var34 == var24) {
                        ConstraintAnchor var53 = var34.mListAnchors[var3];
                        var27 = var53.mSolverVariable;
                        if (var53.mTarget != null) {
                           var44 = var53.mTarget.mSolverVariable;
                        } else {
                           var44 = null;
                        }

                        if (var19 != var34) {
                           var33 = var19.mListAnchors[var3 + 1].mSolverVariable;
                        } else {
                           var33 = var44;
                           if (var34 == var20) {
                              var33 = var44;
                              if (var19 == var34) {
                                 if (var26.mListAnchors[var3].mTarget != null) {
                                    var33 = var26.mListAnchors[var3].mTarget.mSolverVariable;
                                 } else {
                                    var33 = null;
                                 }
                              }
                           }
                        }

                        var40 = var53.getMargin();
                        ConstraintAnchor[] var50 = var34.mListAnchors;
                        var14 = var3 + 1;
                        var9 = var50[var14].getMargin();
                        SolverVariable var54;
                        if (var17 != null) {
                           var53 = var17.mListAnchors[var3];
                           var44 = var53.mSolverVariable;
                           var54 = var34.mListAnchors[var14].mSolverVariable;
                        } else {
                           var53 = var23.mListAnchors[var14].mTarget;
                           if (var53 != null) {
                              var44 = var53.mSolverVariable;
                           } else {
                              var44 = null;
                           }

                           var54 = var34.mListAnchors[var14].mSolverVariable;
                        }

                        var38 = var9;
                        if (var53 != null) {
                           var38 = var9 + var53.getMargin();
                        }

                        var9 = var40;
                        if (var19 != null) {
                           var9 = var40 + var19.mListAnchors[var14].getMargin();
                        }

                        if (var27 != null && var33 != null && var44 != null && var54 != null) {
                           if (var34 == var20) {
                              var9 = var20.mListAnchors[var3].getMargin();
                           }

                           if (var34 == var24) {
                              var38 = var24.mListAnchors[var14].getMargin();
                           }

                           if (var12) {
                              var41 = 8;
                           } else {
                              var41 = 5;
                           }

                           var1.addCentering(var27, var33, var9, 0.5F, var44, var54, var38, var41);
                        }
                     }

                     if (var34.getVisibility() != 8) {
                        var19 = var34;
                     }
                  }
               } else if (var9 != 0 && var20 != null) {
                  if (var4.mWidgetsMatchCount > 0 && var4.mWidgetsCount == var4.mWidgetsMatchCount) {
                     var8 = true;
                  } else {
                     var8 = false;
                  }

                  var34 = var20;

                  ConstraintWidget var31;
                  for(var17 = var20; var34 != null; var34 = var31) {
                     for(var31 = var34.mNextChainWidget[var2]; var31 != null && var31.getVisibility() == 8; var31 = var31.mNextChainWidget[var2]) {
                     }

                     if (var34 != var20 && var34 != var24 && var31 != null) {
                        if (var31 == var24) {
                           var31 = null;
                        }

                        var43 = var34.mListAnchors[var3];
                        var27 = var43.mSolverVariable;
                        SolverVariable var46;
                        if (var43.mTarget != null) {
                           var46 = var43.mTarget.mSolverVariable;
                        }

                        ConstraintAnchor[] var47 = var17.mListAnchors;
                        var14 = var3 + 1;
                        var28 = var47[var14].mSolverVariable;
                        var40 = var43.getMargin();
                        var39 = var34.mListAnchors[var14].getMargin();
                        if (var31 != null) {
                           var48 = var31.mListAnchors[var3];
                           var21 = var48.mSolverVariable;
                           if (var48.mTarget != null) {
                              var44 = var48.mTarget.mSolverVariable;
                           } else {
                              var44 = null;
                           }
                        } else {
                           var22 = var24.mListAnchors[var3];
                           if (var22 != null) {
                              var46 = var22.mSolverVariable;
                           } else {
                              var46 = null;
                           }

                           var44 = var34.mListAnchors[var14].mSolverVariable;
                           var21 = var46;
                           var48 = var22;
                        }

                        var9 = var39;
                        if (var48 != null) {
                           var9 = var39 + var48.getMargin();
                        }

                        var39 = var40;
                        if (var17 != null) {
                           var39 = var40 + var17.mListAnchors[var14].getMargin();
                        }

                        if (var8) {
                           var41 = 8;
                        } else {
                           var41 = 4;
                        }

                        if (var27 != null && var28 != null && var21 != null && var44 != null) {
                           var1.addCentering(var27, var28, var39, 0.5F, var21, var44, var9, var41);
                        }
                     }

                     if (var34.getVisibility() == 8) {
                        var34 = var17;
                     }

                     var17 = var34;
                  }

                  var32 = var20.mListAnchors[var3];
                  var35 = var26.mListAnchors[var3].mTarget;
                  var45 = var24.mListAnchors;
                  var2 = var3 + 1;
                  var42 = var45[var2];
                  var43 = var23.mListAnchors[var2].mTarget;
                  if (var35 != null) {
                     if (var20 != var24) {
                        var1.addEquality(var32.mSolverVariable, var35.mSolverVariable, var32.getMargin(), 5);
                     } else if (var43 != null) {
                        var1.addCentering(var32.mSolverVariable, var35.mSolverVariable, var32.getMargin(), 0.5F, var42.mSolverVariable, var43.mSolverVariable, var42.getMargin(), 5);
                     }
                  }

                  if (var43 != null && var20 != var24) {
                     var1.addEquality(var42.mSolverVariable, var43.mSolverVariable, -var42.getMargin(), 5);
                  }
               }
            }

            if ((var10 || var9 != 0) && var20 != null && var20 != var24) {
               var43 = var20.mListAnchors[var3];
               var29 = var24.mListAnchors;
               var2 = var3 + 1;
               var42 = var29[var2];
               if (var43.mTarget != null) {
                  var37 = var43.mTarget.mSolverVariable;
               } else {
                  var37 = null;
               }

               if (var42.mTarget != null) {
                  var33 = var42.mTarget.mSolverVariable;
               } else {
                  var33 = null;
               }

               if (var23 != var24) {
                  var48 = var23.mListAnchors[var2];
                  var33 = (SolverVariable)var25;
                  if (var48.mTarget != null) {
                     var33 = var48.mTarget.mSolverVariable;
                  }
               }

               if (var20 == var24) {
                  var43 = var20.mListAnchors[var3];
                  var42 = var20.mListAnchors[var2];
               }

               if (var37 != null && var33 != null) {
                  var3 = var43.getMargin();
                  if (var24 == null) {
                     var19 = var23;
                  } else {
                     var19 = var24;
                  }

                  var2 = var19.mListAnchors[var2].getMargin();
                  var1.addCentering(var43.mSolverVariable, var37, var3, 0.5F, var33, var42.mSolverVariable, var2, 5);
               }
            }

            return;
         }

         var42 = var19.mListAnchors[var3];
         if (var13) {
            var9 = 1;
         } else {
            var9 = 4;
         }

         int var16 = var42.getMargin();
         boolean var15;
         if (var19.mListDimensionBehaviors[var2] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var19.mResolvedMatchConstraintDefault[var2] == 0) {
            var15 = true;
         } else {
            var15 = false;
         }

         var14 = var16;
         if (var42.mTarget != null) {
            var14 = var16;
            if (var19 != var26) {
               var14 = var16 + var42.mTarget.getMargin();
            }
         }

         if (var13 && var19 != var26 && var19 != var20) {
            var9 = 8;
         }

         if (var42.mTarget != null) {
            if (var19 == var20) {
               var1.addGreaterThan(var42.mSolverVariable, var42.mTarget.mSolverVariable, var14, 6);
            } else {
               var1.addGreaterThan(var42.mSolverVariable, var42.mTarget.mSolverVariable, var14, 8);
            }

            if (var15 && !var13) {
               var9 = 5;
            }

            var1.addEquality(var42.mSolverVariable, var42.mTarget.mSolverVariable, var14, var9);
         }

         if (var12) {
            if (var19.getVisibility() != 8 && var19.mListDimensionBehaviors[var2] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               var1.addGreaterThan(var19.mListAnchors[var3 + 1].mSolverVariable, var19.mListAnchors[var3].mSolverVariable, 0, 5);
            }

            var1.addGreaterThan(var19.mListAnchors[var3].mSolverVariable, var0.mListAnchors[var3].mSolverVariable, 0, 8);
         }

         var22 = var19.mListAnchors[var3 + 1].mTarget;
         var17 = var21;
         if (var22 != null) {
            ConstraintWidget var51 = var22.mOwner;
            var17 = var21;
            if (var51.mListAnchors[var3].mTarget != null) {
               if (var51.mListAnchors[var3].mTarget.mOwner != var19) {
                  var17 = var21;
               } else {
                  var17 = var51;
               }
            }
         }

         if (var17 != null) {
            var19 = var17;
         } else {
            var8 = true;
         }
      }
   }

   public static void applyChainConstraints(ConstraintWidgetContainer var0, LinearSystem var1, ArrayList<ConstraintWidget> var2, int var3) {
      int var6 = 0;
      byte var4;
      int var5;
      ChainHead[] var7;
      if (var3 == 0) {
         var5 = var0.mHorizontalChainsSize;
         var7 = var0.mHorizontalChainsArray;
         var4 = 0;
      } else {
         var5 = var0.mVerticalChainsSize;
         var7 = var0.mVerticalChainsArray;
         var4 = 2;
      }

      for(; var6 < var5; ++var6) {
         ChainHead var8 = var7[var6];
         var8.define();
         if (var2 == null || var2 != null && var2.contains(var8.mFirst)) {
            applyChainConstraints(var0, var1, var3, var4, var8);
         }
      }

   }
}
