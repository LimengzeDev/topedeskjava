package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.LinearSystem;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Flow extends VirtualLayout {
   public static final int HORIZONTAL_ALIGN_CENTER = 2;
   public static final int HORIZONTAL_ALIGN_END = 1;
   public static final int HORIZONTAL_ALIGN_START = 0;
   public static final int VERTICAL_ALIGN_BASELINE = 3;
   public static final int VERTICAL_ALIGN_BOTTOM = 1;
   public static final int VERTICAL_ALIGN_CENTER = 2;
   public static final int VERTICAL_ALIGN_TOP = 0;
   public static final int WRAP_ALIGNED = 2;
   public static final int WRAP_CHAIN = 1;
   public static final int WRAP_NONE = 0;
   private ConstraintWidget[] mAlignedBiggestElementsInCols = null;
   private ConstraintWidget[] mAlignedBiggestElementsInRows = null;
   private int[] mAlignedDimensions = null;
   private ArrayList<WidgetsList> mChainList = new ArrayList();
   private ConstraintWidget[] mDisplayedWidgets;
   private int mDisplayedWidgetsCount = 0;
   private float mFirstHorizontalBias = 0.5F;
   private int mFirstHorizontalStyle = -1;
   private float mFirstVerticalBias = 0.5F;
   private int mFirstVerticalStyle = -1;
   private int mHorizontalAlign = 2;
   private float mHorizontalBias = 0.5F;
   private int mHorizontalGap = 0;
   private int mHorizontalStyle = -1;
   private float mLastHorizontalBias = 0.5F;
   private int mLastHorizontalStyle = -1;
   private float mLastVerticalBias = 0.5F;
   private int mLastVerticalStyle = -1;
   private int mMaxElementsWrap = -1;
   private int mOrientation = 0;
   private int mVerticalAlign = 2;
   private float mVerticalBias = 0.5F;
   private int mVerticalGap = 0;
   private int mVerticalStyle = -1;
   private int mWrapMode = 0;

   private void createAlignedConstraints(boolean var1) {
      if (this.mAlignedDimensions != null && this.mAlignedBiggestElementsInCols != null && this.mAlignedBiggestElementsInRows != null) {
         int var2;
         for(var2 = 0; var2 < this.mDisplayedWidgetsCount; ++var2) {
            this.mDisplayedWidgets[var2].resetAnchors();
         }

         int[] var7 = this.mAlignedDimensions;
         int var6 = var7[0];
         int var5 = var7[1];
         ConstraintWidget var10 = null;

         int var3;
         ConstraintWidget var8;
         ConstraintWidget var9;
         for(var2 = 0; var2 < var6; var10 = var8) {
            if (var1) {
               var3 = var6 - var2 - 1;
            } else {
               var3 = var2;
            }

            var9 = this.mAlignedBiggestElementsInCols[var3];
            var8 = var10;
            if (var9 != null) {
               if (var9.getVisibility() == 8) {
                  var8 = var10;
               } else {
                  if (var2 == 0) {
                     var9.connect(var9.mLeft, this.mLeft, this.getPaddingLeft());
                     var9.setHorizontalChainStyle(this.mHorizontalStyle);
                     var9.setHorizontalBiasPercent(this.mHorizontalBias);
                  }

                  if (var2 == var6 - 1) {
                     var9.connect(var9.mRight, this.mRight, this.getPaddingRight());
                  }

                  if (var2 > 0) {
                     var9.connect(var9.mLeft, var10.mRight, this.mHorizontalGap);
                     var10.connect(var10.mRight, var9.mLeft, 0);
                  }

                  var8 = var9;
               }
            }

            ++var2;
         }

         var2 = 0;

         for(var8 = var10; var2 < var5; var8 = var10) {
            var9 = this.mAlignedBiggestElementsInRows[var2];
            var10 = var8;
            if (var9 != null) {
               if (var9.getVisibility() == 8) {
                  var10 = var8;
               } else {
                  if (var2 == 0) {
                     var9.connect(var9.mTop, this.mTop, this.getPaddingTop());
                     var9.setVerticalChainStyle(this.mVerticalStyle);
                     var9.setVerticalBiasPercent(this.mVerticalBias);
                  }

                  if (var2 == var5 - 1) {
                     var9.connect(var9.mBottom, this.mBottom, this.getPaddingBottom());
                  }

                  if (var2 > 0) {
                     var9.connect(var9.mTop, var8.mBottom, this.mVerticalGap);
                     var8.connect(var8.mBottom, var9.mTop, 0);
                  }

                  var10 = var9;
               }
            }

            ++var2;
         }

         for(var2 = 0; var2 < var6; ++var2) {
            for(var3 = 0; var3 < var5; ++var3) {
               int var4 = var3 * var6 + var2;
               if (this.mOrientation == 1) {
                  var4 = var2 * var5 + var3;
               }

               ConstraintWidget[] var11 = this.mDisplayedWidgets;
               if (var4 < var11.length) {
                  var8 = var11[var4];
                  if (var8 != null && var8.getVisibility() != 8) {
                     var9 = this.mAlignedBiggestElementsInCols[var2];
                     var10 = this.mAlignedBiggestElementsInRows[var3];
                     if (var8 != var9) {
                        var8.connect(var8.mLeft, var9.mLeft, 0);
                        var8.connect(var8.mRight, var9.mRight, 0);
                     }

                     if (var8 != var10) {
                        var8.connect(var8.mTop, var10.mTop, 0);
                        var8.connect(var8.mBottom, var10.mBottom, 0);
                     }
                  }
               }
            }
         }
      }

   }

   private final int getWidgetHeight(ConstraintWidget var1, int var2) {
      if (var1 == null) {
         return 0;
      } else {
         if (var1.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (var1.mMatchConstraintDefaultHeight == 0) {
               return 0;
            }

            if (var1.mMatchConstraintDefaultHeight == 2) {
               var2 = (int)(var1.mMatchConstraintPercentHeight * (float)var2);
               if (var2 != var1.getHeight()) {
                  var1.setMeasureRequested(true);
                  this.measure(var1, var1.getHorizontalDimensionBehaviour(), var1.getWidth(), ConstraintWidget.DimensionBehaviour.FIXED, var2);
               }

               return var2;
            }

            if (var1.mMatchConstraintDefaultHeight == 1) {
               return var1.getHeight();
            }

            if (var1.mMatchConstraintDefaultHeight == 3) {
               return (int)((float)var1.getWidth() * var1.mDimensionRatio + 0.5F);
            }
         }

         return var1.getHeight();
      }
   }

   private final int getWidgetWidth(ConstraintWidget var1, int var2) {
      if (var1 == null) {
         return 0;
      } else {
         if (var1.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            if (var1.mMatchConstraintDefaultWidth == 0) {
               return 0;
            }

            if (var1.mMatchConstraintDefaultWidth == 2) {
               var2 = (int)(var1.mMatchConstraintPercentWidth * (float)var2);
               if (var2 != var1.getWidth()) {
                  var1.setMeasureRequested(true);
                  this.measure(var1, ConstraintWidget.DimensionBehaviour.FIXED, var2, var1.getVerticalDimensionBehaviour(), var1.getHeight());
               }

               return var2;
            }

            if (var1.mMatchConstraintDefaultWidth == 1) {
               return var1.getWidth();
            }

            if (var1.mMatchConstraintDefaultWidth == 3) {
               return (int)((float)var1.getHeight() * var1.mDimensionRatio + 0.5F);
            }
         }

         return var1.getWidth();
      }
   }

   private void measureAligned(ConstraintWidget[] var1, int var2, int var3, int var4, int[] var5) {
      int var6;
      int var7;
      int var8;
      int var9;
      ConstraintWidget var13;
      if (var3 == 0) {
         var6 = this.mMaxElementsWrap;
         var8 = var6;
         if (var6 <= 0) {
            var6 = 0;
            var9 = 0;
            var7 = 0;

            while(true) {
               var8 = var6;
               if (var9 >= var2) {
                  break;
               }

               var8 = var7;
               if (var9 > 0) {
                  var8 = var7 + this.mHorizontalGap;
               }

               var13 = var1[var9];
               if (var13 == null) {
                  var7 = var8;
               } else {
                  var7 = var8 + this.getWidgetWidth(var13, var4);
                  if (var7 > var4) {
                     var8 = var6;
                     break;
                  }

                  ++var6;
               }

               ++var9;
            }
         }

         var7 = var8;
         var6 = 0;
      } else {
         var6 = this.mMaxElementsWrap;
         var8 = var6;
         if (var6 <= 0) {
            var6 = 0;
            var9 = 0;
            var7 = 0;

            while(true) {
               var8 = var6;
               if (var9 >= var2) {
                  break;
               }

               var8 = var7;
               if (var9 > 0) {
                  var8 = var7 + this.mVerticalGap;
               }

               var13 = var1[var9];
               if (var13 == null) {
                  var7 = var8;
               } else {
                  var7 = var8 + this.getWidgetHeight(var13, var4);
                  if (var7 > var4) {
                     var8 = var6;
                     break;
                  }

                  ++var6;
               }

               ++var9;
            }
         }

         var7 = 0;
         var6 = var8;
      }

      if (this.mAlignedDimensions == null) {
         this.mAlignedDimensions = new int[2];
      }

      boolean var12;
      if (var6 == 0 && var3 == 1) {
         var12 = true;
         var6 = var6;
         var7 = var7;
      } else if (var7 == 0) {
         if (var3 == 0) {
            var12 = true;
            var6 = var6;
            var7 = var7;
         } else {
            var12 = false;
         }
      } else {
         var12 = false;
      }

      while(true) {
         while(!var12) {
            if (var3 == 0) {
               var6 = (int)Math.ceil((double)((float)var2 / (float)var7));
            } else {
               var7 = (int)Math.ceil((double)((float)var2 / (float)var6));
            }

            ConstraintWidget[] var16 = this.mAlignedBiggestElementsInCols;
            if (var16 != null) {
               if (var16.length < var7) {
                  this.mAlignedBiggestElementsInCols = new ConstraintWidget[var7];
               } else {
                  Arrays.fill(var16, (Object)null);
               }
            } else {
               this.mAlignedBiggestElementsInCols = new ConstraintWidget[var7];
            }

            var16 = this.mAlignedBiggestElementsInRows;
            if (var16 != null) {
               if (var16.length < var6) {
                  this.mAlignedBiggestElementsInRows = new ConstraintWidget[var6];
                  var8 = 0;
               } else {
                  Arrays.fill(var16, (Object)null);
                  var8 = 0;
               }
            } else {
               this.mAlignedBiggestElementsInRows = new ConstraintWidget[var6];
               var8 = 0;
            }

            int var10;
            while(var8 < var7) {
               var9 = 0;

               while(var9 < var6) {
                  var10 = var9 * var7 + var8;
                  if (var3 == 1) {
                     var10 = var8 * var6 + var9;
                  }

                  if (var10 >= var1.length) {
                     ++var9;
                  } else {
                     var13 = var1[var10];
                     if (var13 == null) {
                        ++var9;
                     } else {
                        var10 = this.getWidgetWidth(var13, var4);
                        ConstraintWidget[] var14 = this.mAlignedBiggestElementsInCols;
                        if (var14[var8] != null) {
                           if (var14[var8].getWidth() < var10) {
                              this.mAlignedBiggestElementsInCols[var8] = var13;
                           }
                        } else {
                           this.mAlignedBiggestElementsInCols[var8] = var13;
                        }

                        var10 = this.getWidgetHeight(var13, var4);
                        var14 = this.mAlignedBiggestElementsInRows;
                        if (var14[var9] != null) {
                           if (var14[var9].getHeight() < var10) {
                              this.mAlignedBiggestElementsInRows[var9] = var13;
                              ++var9;
                           } else {
                              ++var9;
                           }
                        } else {
                           this.mAlignedBiggestElementsInRows[var9] = var13;
                           ++var9;
                        }
                     }
                  }
               }

               ++var8;
            }

            var9 = 0;

            for(var8 = 0; var9 < var7; var8 = var10) {
               var13 = this.mAlignedBiggestElementsInCols[var9];
               var10 = var8;
               if (var13 != null) {
                  var10 = var8;
                  if (var9 > 0) {
                     var10 = var8 + this.mHorizontalGap;
                  }

                  var10 += this.getWidgetWidth(var13, var4);
               }

               ++var9;
            }

            var9 = 0;

            int var11;
            for(var10 = 0; var9 < var6; var10 = var11) {
               var13 = this.mAlignedBiggestElementsInRows[var9];
               var11 = var10;
               if (var13 != null) {
                  var11 = var10;
                  if (var9 > 0) {
                     var11 = var10 + this.mVerticalGap;
                  }

                  var11 += this.getWidgetHeight(var13, var4);
               }

               ++var9;
            }

            var5[0] = var8;
            var5[1] = var10;
            if (var3 == 0) {
               var11 = var6;
               var9 = var7;
               if (var8 > var4) {
                  var11 = var6;
                  var9 = var7;
                  if (var7 > 1) {
                     --var7;
                     continue;
                  }
               }
            } else {
               var11 = var6;
               var9 = var7;
               if (var10 > var4) {
                  var11 = var6;
                  var9 = var7;
                  if (var6 > 1) {
                     --var6;
                     continue;
                  }
               }
            }

            var12 = true;
            var6 = var11;
            var7 = var9;
         }

         int[] var15 = this.mAlignedDimensions;
         var15[0] = var7;
         var15[1] = var6;
         return;
      }
   }

   private void measureChainWrap(ConstraintWidget[] var1, int var2, int var3, int var4, int[] var5) {
      if (var2 != 0) {
         this.mChainList.clear();
         WidgetsList var15 = new WidgetsList(this, var3, this.mLeft, this.mTop, this.mRight, this.mBottom, var4);
         this.mChainList.add(var15);
         int var6;
         int var7;
         int var8;
         int var9;
         boolean var10;
         int var11;
         int var12;
         WidgetsList var14;
         ConstraintWidget var16;
         boolean var21;
         if (var3 == 0) {
            var6 = 0;
            var8 = 0;
            var9 = 0;

            while(true) {
               var7 = var6;
               if (var9 >= var2) {
                  break;
               }

               var16 = var1[var9];
               var11 = this.getWidgetWidth(var16, var4);
               var7 = var6;
               if (var16.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var7 = var6 + 1;
               }

               if ((var8 == var4 || this.mHorizontalGap + var8 + var11 > var4) && var15.biggest != null) {
                  var21 = true;
               } else {
                  var21 = false;
               }

               var10 = var21;
               if (!var21) {
                  var10 = var21;
                  if (var9 > 0) {
                     var12 = this.mMaxElementsWrap;
                     var10 = var21;
                     if (var12 > 0) {
                        var10 = var21;
                        if (var9 % var12 == 0) {
                           var10 = true;
                        }
                     }
                  }
               }

               label152: {
                  if (var10) {
                     var14 = new WidgetsList(this, var3, this.mLeft, this.mTop, this.mRight, this.mBottom, var4);
                     var14.setStartIndex(var9);
                     this.mChainList.add(var14);
                  } else {
                     var14 = var15;
                     if (var9 > 0) {
                        var8 += this.mHorizontalGap + var11;
                        var14 = var15;
                        break label152;
                     }
                  }

                  var8 = var11;
               }

               var14.add(var16);
               ++var9;
               var6 = var7;
               var15 = var14;
            }
         } else {
            var6 = 0;
            var8 = 0;
            var9 = 0;

            while(true) {
               var7 = var6;
               if (var9 >= var2) {
                  break;
               }

               var16 = var1[var9];
               var11 = this.getWidgetHeight(var16, var4);
               var7 = var6;
               if (var16.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                  var7 = var6 + 1;
               }

               if ((var8 == var4 || this.mVerticalGap + var8 + var11 > var4) && var15.biggest != null) {
                  var21 = true;
               } else {
                  var21 = false;
               }

               var10 = var21;
               if (!var21) {
                  var10 = var21;
                  if (var9 > 0) {
                     var12 = this.mMaxElementsWrap;
                     var10 = var21;
                     if (var12 > 0) {
                        var10 = var21;
                        if (var9 % var12 == 0) {
                           var10 = true;
                        }
                     }
                  }
               }

               label132: {
                  if (var10) {
                     var14 = new WidgetsList(this, var3, this.mLeft, this.mTop, this.mRight, this.mBottom, var4);
                     var14.setStartIndex(var9);
                     this.mChainList.add(var14);
                  } else {
                     var14 = var15;
                     if (var9 > 0) {
                        var8 += this.mVerticalGap + var11;
                        var14 = var15;
                        break label132;
                     }
                  }

                  var8 = var11;
               }

               var14.add(var16);
               ++var9;
               var6 = var7;
               var15 = var14;
            }
         }

         int var13 = this.mChainList.size();
         ConstraintAnchor var19 = this.mLeft;
         ConstraintAnchor var25 = this.mTop;
         ConstraintAnchor var26 = this.mRight;
         ConstraintAnchor var24 = this.mBottom;
         var8 = this.getPaddingLeft();
         var9 = this.getPaddingTop();
         var11 = this.getPaddingRight();
         int var23 = this.getPaddingBottom();
         boolean var20;
         if (this.getHorizontalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT && this.getVerticalDimensionBehaviour() != ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) {
            var20 = false;
         } else {
            var20 = true;
         }

         if (var7 > 0 && var20) {
            for(var2 = 0; var2 < var13; ++var2) {
               WidgetsList var17 = (WidgetsList)this.mChainList.get(var2);
               if (var3 == 0) {
                  var17.measureMatchConstraints(var4 - var17.getWidth());
               } else {
                  var17.measureMatchConstraints(var4 - var17.getHeight());
               }
            }
         }

         var6 = 0;
         var12 = 0;

         for(var7 = 0; var7 < var13; var12 = var2) {
            WidgetsList var18 = (WidgetsList)this.mChainList.get(var7);
            byte var22;
            ConstraintAnchor var27;
            if (var3 == 0) {
               if (var7 < var13 - 1) {
                  var24 = ((WidgetsList)this.mChainList.get(var7 + 1)).biggest.mTop;
                  var2 = 0;
               } else {
                  var24 = this.mBottom;
                  var2 = this.getPaddingBottom();
               }

               var27 = var18.biggest.mBottom;
               var18.setup(var3, var19, var25, var26, var24, var8, var9, var11, var2, var4);
               var9 = Math.max(var12, var18.getWidth());
               var23 = var6 + var18.getHeight();
               var6 = var23;
               if (var7 > 0) {
                  var6 = var23 + this.mVerticalGap;
               }

               var25 = var27;
               var22 = 0;
               var23 = var2;
               var2 = var9;
               var9 = var22;
            } else {
               if (var7 < var13 - 1) {
                  var26 = ((WidgetsList)this.mChainList.get(var7 + 1)).biggest.mLeft;
                  var2 = 0;
               } else {
                  var26 = this.mRight;
                  var2 = this.getPaddingRight();
               }

               var27 = var18.biggest.mRight;
               var18.setup(var3, var19, var25, var26, var24, var8, var9, var2, var23, var4);
               var8 = var12 + var18.getWidth();
               var11 = Math.max(var6, var18.getHeight());
               var6 = var8;
               if (var7 > 0) {
                  var6 = var8 + this.mHorizontalGap;
               }

               var8 = var11;
               var11 = var2;
               var19 = var27;
               var22 = 0;
               var2 = var6;
               var6 = var8;
               var8 = var22;
            }

            ++var7;
         }

         var5[0] = var12;
         var5[1] = var6;
      }
   }

   private void measureNoWrap(ConstraintWidget[] var1, int var2, int var3, int var4, int[] var5) {
      if (var2 != 0) {
         WidgetsList var10;
         if (this.mChainList.size() == 0) {
            var10 = new WidgetsList(this, var3, this.mLeft, this.mTop, this.mRight, this.mBottom, var4);
            this.mChainList.add(var10);
         } else {
            var10 = (WidgetsList)this.mChainList.get(0);
            var10.clear();
            ConstraintAnchor var12 = this.mLeft;
            ConstraintAnchor var14 = this.mTop;
            ConstraintAnchor var13 = this.mRight;
            ConstraintAnchor var11 = this.mBottom;
            int var6 = this.getPaddingLeft();
            int var8 = this.getPaddingTop();
            int var9 = this.getPaddingRight();
            int var7 = this.getPaddingBottom();
            var10.setup(var3, var12, var14, var13, var11, var6, var8, var9, var7, var4);
         }

         for(var3 = 0; var3 < var2; ++var3) {
            var10.add(var1[var3]);
         }

         var5[0] = var10.getWidth();
         var5[1] = var10.getHeight();
      }
   }

   public void addToSolver(LinearSystem var1, boolean var2) {
      super.addToSolver(var1, var2);
      if (this.getParent() != null) {
         var2 = ((ConstraintWidgetContainer)this.getParent()).isRtl();
      } else {
         var2 = false;
      }

      int var3 = this.mWrapMode;
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 == 2) {
               this.createAlignedConstraints(var2);
            }
         } else {
            int var4 = this.mChainList.size();

            for(var3 = 0; var3 < var4; ++var3) {
               WidgetsList var6 = (WidgetsList)this.mChainList.get(var3);
               boolean var5;
               if (var3 == var4 - 1) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               var6.createConstraints(var2, var3, var5);
            }
         }
      } else if (this.mChainList.size() > 0) {
         ((WidgetsList)this.mChainList.get(0)).createConstraints(var2, 0, true);
      }

      this.needsCallbackFromSolver(false);
   }

   public void copy(ConstraintWidget var1, HashMap<ConstraintWidget, ConstraintWidget> var2) {
      super.copy(var1, var2);
      Flow var3 = (Flow)var1;
      this.mHorizontalStyle = var3.mHorizontalStyle;
      this.mVerticalStyle = var3.mVerticalStyle;
      this.mFirstHorizontalStyle = var3.mFirstHorizontalStyle;
      this.mFirstVerticalStyle = var3.mFirstVerticalStyle;
      this.mLastHorizontalStyle = var3.mLastHorizontalStyle;
      this.mLastVerticalStyle = var3.mLastVerticalStyle;
      this.mHorizontalBias = var3.mHorizontalBias;
      this.mVerticalBias = var3.mVerticalBias;
      this.mFirstHorizontalBias = var3.mFirstHorizontalBias;
      this.mFirstVerticalBias = var3.mFirstVerticalBias;
      this.mLastHorizontalBias = var3.mLastHorizontalBias;
      this.mLastVerticalBias = var3.mLastVerticalBias;
      this.mHorizontalGap = var3.mHorizontalGap;
      this.mVerticalGap = var3.mVerticalGap;
      this.mHorizontalAlign = var3.mHorizontalAlign;
      this.mVerticalAlign = var3.mVerticalAlign;
      this.mWrapMode = var3.mWrapMode;
      this.mMaxElementsWrap = var3.mMaxElementsWrap;
      this.mOrientation = var3.mOrientation;
   }

   public void measure(int var1, int var2, int var3, int var4) {
      if (this.mWidgetsCount > 0 && !this.measureChildren()) {
         this.setMeasure(0, 0);
         this.needsCallbackFromSolver(false);
      } else {
         int var11 = this.getPaddingLeft();
         int var12 = this.getPaddingRight();
         int var10 = this.getPaddingTop();
         int var9 = this.getPaddingBottom();
         int[] var15 = new int[2];
         int var6 = var2 - var11 - var12;
         int var5 = this.mOrientation;
         if (var5 == 1) {
            var6 = var4 - var10 - var9;
         }

         if (var5 == 0) {
            if (this.mHorizontalStyle == -1) {
               this.mHorizontalStyle = 0;
            }

            if (this.mVerticalStyle == -1) {
               this.mVerticalStyle = 0;
            }
         } else {
            if (this.mHorizontalStyle == -1) {
               this.mHorizontalStyle = 0;
            }

            if (this.mVerticalStyle == -1) {
               this.mVerticalStyle = 0;
            }
         }

         ConstraintWidget[] var14 = this.mWidgets;
         int var7 = 0;

         int var8;
         for(var5 = 0; var7 < this.mWidgetsCount; var5 = var8) {
            var8 = var5;
            if (this.mWidgets[var7].getVisibility() == 8) {
               var8 = var5 + 1;
            }

            ++var7;
         }

         var7 = this.mWidgetsCount;
         if (var5 > 0) {
            var14 = new ConstraintWidget[this.mWidgetsCount - var5];
            var8 = 0;

            for(var5 = 0; var8 < this.mWidgetsCount; var5 = var7) {
               ConstraintWidget var16 = this.mWidgets[var8];
               var7 = var5;
               if (var16.getVisibility() != 8) {
                  var14[var5] = var16;
                  var7 = var5 + 1;
               }

               ++var8;
            }

            var7 = var5;
         }

         this.mDisplayedWidgets = var14;
         this.mDisplayedWidgetsCount = var7;
         var5 = this.mWrapMode;
         if (var5 != 0) {
            if (var5 != 1) {
               if (var5 == 2) {
                  this.measureAligned(var14, var7, this.mOrientation, var6, var15);
               }
            } else {
               this.measureChainWrap(var14, var7, this.mOrientation, var6, var15);
            }
         } else {
            this.measureNoWrap(var14, var7, this.mOrientation, var6, var15);
         }

         boolean var13 = true;
         var6 = var15[0] + var11 + var12;
         var5 = var15[1] + var10 + var9;
         if (var1 == 1073741824) {
            var1 = var2;
         } else if (var1 == Integer.MIN_VALUE) {
            var1 = Math.min(var6, var2);
         } else if (var1 == 0) {
            var1 = var6;
         } else {
            var1 = 0;
         }

         if (var3 == 1073741824) {
            var2 = var4;
         } else if (var3 == Integer.MIN_VALUE) {
            var2 = Math.min(var5, var4);
         } else if (var3 == 0) {
            var2 = var5;
         } else {
            var2 = 0;
         }

         this.setMeasure(var1, var2);
         this.setWidth(var1);
         this.setHeight(var2);
         if (this.mWidgetsCount <= 0) {
            var13 = false;
         }

         this.needsCallbackFromSolver(var13);
      }
   }

   public void setFirstHorizontalBias(float var1) {
      this.mFirstHorizontalBias = var1;
   }

   public void setFirstHorizontalStyle(int var1) {
      this.mFirstHorizontalStyle = var1;
   }

   public void setFirstVerticalBias(float var1) {
      this.mFirstVerticalBias = var1;
   }

   public void setFirstVerticalStyle(int var1) {
      this.mFirstVerticalStyle = var1;
   }

   public void setHorizontalAlign(int var1) {
      this.mHorizontalAlign = var1;
   }

   public void setHorizontalBias(float var1) {
      this.mHorizontalBias = var1;
   }

   public void setHorizontalGap(int var1) {
      this.mHorizontalGap = var1;
   }

   public void setHorizontalStyle(int var1) {
      this.mHorizontalStyle = var1;
   }

   public void setLastHorizontalBias(float var1) {
      this.mLastHorizontalBias = var1;
   }

   public void setLastHorizontalStyle(int var1) {
      this.mLastHorizontalStyle = var1;
   }

   public void setLastVerticalBias(float var1) {
      this.mLastVerticalBias = var1;
   }

   public void setLastVerticalStyle(int var1) {
      this.mLastVerticalStyle = var1;
   }

   public void setMaxElementsWrap(int var1) {
      this.mMaxElementsWrap = var1;
   }

   public void setOrientation(int var1) {
      this.mOrientation = var1;
   }

   public void setVerticalAlign(int var1) {
      this.mVerticalAlign = var1;
   }

   public void setVerticalBias(float var1) {
      this.mVerticalBias = var1;
   }

   public void setVerticalGap(int var1) {
      this.mVerticalGap = var1;
   }

   public void setVerticalStyle(int var1) {
      this.mVerticalStyle = var1;
   }

   public void setWrapMode(int var1) {
      this.mWrapMode = var1;
   }

   private class WidgetsList {
      private ConstraintWidget biggest;
      int biggestDimension;
      private ConstraintAnchor mBottom;
      private int mCount;
      private int mHeight;
      private ConstraintAnchor mLeft;
      private int mMax;
      private int mNbMatchConstraintsWidgets;
      private int mOrientation;
      private int mPaddingBottom;
      private int mPaddingLeft;
      private int mPaddingRight;
      private int mPaddingTop;
      private ConstraintAnchor mRight;
      private int mStartIndex;
      private ConstraintAnchor mTop;
      private int mWidth;
      final Flow this$0;

      public WidgetsList(Flow var1, int var2, ConstraintAnchor var3, ConstraintAnchor var4, ConstraintAnchor var5, ConstraintAnchor var6, int var7) {
         this.this$0 = var1;
         this.mOrientation = 0;
         this.biggest = null;
         this.biggestDimension = 0;
         this.mPaddingLeft = 0;
         this.mPaddingTop = 0;
         this.mPaddingRight = 0;
         this.mPaddingBottom = 0;
         this.mWidth = 0;
         this.mHeight = 0;
         this.mStartIndex = 0;
         this.mCount = 0;
         this.mNbMatchConstraintsWidgets = 0;
         this.mMax = 0;
         this.mOrientation = var2;
         this.mLeft = var3;
         this.mTop = var4;
         this.mRight = var5;
         this.mBottom = var6;
         this.mPaddingLeft = var1.getPaddingLeft();
         this.mPaddingTop = var1.getPaddingTop();
         this.mPaddingRight = var1.getPaddingRight();
         this.mPaddingBottom = var1.getPaddingBottom();
         this.mMax = var7;
      }

      private void recomputeDimensions() {
         this.mWidth = 0;
         this.mHeight = 0;
         this.biggest = null;
         this.biggestDimension = 0;
         int var3 = this.mCount;

         for(int var1 = 0; var1 < var3 && this.mStartIndex + var1 < this.this$0.mDisplayedWidgetsCount; ++var1) {
            ConstraintWidget var6 = this.this$0.mDisplayedWidgets[this.mStartIndex + var1];
            int var2;
            int var4;
            if (this.mOrientation == 0) {
               var4 = var6.getWidth();
               var2 = this.this$0.mHorizontalGap;
               if (var6.getVisibility() == 8) {
                  var2 = 0;
               }

               this.mWidth += var4 + var2;
               var2 = this.this$0.getWidgetHeight(var6, this.mMax);
               if (this.biggest == null || this.biggestDimension < var2) {
                  this.biggest = var6;
                  this.biggestDimension = var2;
                  this.mHeight = var2;
               }
            } else {
               var4 = this.this$0.getWidgetWidth(var6, this.mMax);
               int var5 = this.this$0.getWidgetHeight(var6, this.mMax);
               var2 = this.this$0.mVerticalGap;
               if (var6.getVisibility() == 8) {
                  var2 = 0;
               }

               this.mHeight += var5 + var2;
               if (this.biggest == null || this.biggestDimension < var4) {
                  this.biggest = var6;
                  this.biggestDimension = var4;
                  this.mWidth = var4;
               }
            }
         }

      }

      public void add(ConstraintWidget var1) {
         int var2 = this.mOrientation;
         int var3 = 0;
         int var4 = 0;
         if (var2 == 0) {
            var2 = this.this$0.getWidgetWidth(var1, this.mMax);
            if (var1.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               ++this.mNbMatchConstraintsWidgets;
               var2 = 0;
            }

            var3 = this.this$0.mHorizontalGap;
            if (var1.getVisibility() == 8) {
               var3 = var4;
            }

            this.mWidth += var2 + var3;
            var2 = this.this$0.getWidgetHeight(var1, this.mMax);
            if (this.biggest == null || this.biggestDimension < var2) {
               this.biggest = var1;
               this.biggestDimension = var2;
               this.mHeight = var2;
            }
         } else {
            int var5 = this.this$0.getWidgetWidth(var1, this.mMax);
            var2 = this.this$0.getWidgetHeight(var1, this.mMax);
            if (var1.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
               ++this.mNbMatchConstraintsWidgets;
               var2 = 0;
            }

            var4 = this.this$0.mVerticalGap;
            if (var1.getVisibility() != 8) {
               var3 = var4;
            }

            this.mHeight += var2 + var3;
            if (this.biggest == null || this.biggestDimension < var5) {
               this.biggest = var1;
               this.biggestDimension = var5;
               this.mWidth = var5;
            }
         }

         ++this.mCount;
      }

      public void clear() {
         this.biggestDimension = 0;
         this.biggest = null;
         this.mWidth = 0;
         this.mHeight = 0;
         this.mStartIndex = 0;
         this.mCount = 0;
         this.mNbMatchConstraintsWidgets = 0;
      }

      public void createConstraints(boolean var1, int var2, boolean var3) {
         int var13 = this.mCount;

         int var6;
         ConstraintWidget var14;
         for(var6 = 0; var6 < var13 && this.mStartIndex + var6 < this.this$0.mDisplayedWidgetsCount; ++var6) {
            var14 = this.this$0.mDisplayedWidgets[this.mStartIndex + var6];
            if (var14 != null) {
               var14.resetAnchors();
            }
         }

         if (var13 != 0 && this.biggest != null) {
            boolean var9;
            if (var3 && var2 == 0) {
               var9 = true;
            } else {
               var9 = false;
            }

            var6 = 0;
            int var7 = -1;

            int var8;
            int var10;
            for(var8 = -1; var6 < var13; var8 = var10) {
               int var12;
               if (var1) {
                  var12 = var13 - 1 - var6;
               } else {
                  var12 = var6;
               }

               if (this.mStartIndex + var12 >= this.this$0.mDisplayedWidgetsCount) {
                  break;
               }

               int var11 = var7;
               var10 = var8;
               if (this.this$0.mDisplayedWidgets[this.mStartIndex + var12].getVisibility() == 0) {
                  var8 = var7;
                  if (var7 == -1) {
                     var8 = var6;
                  }

                  var10 = var6;
                  var11 = var8;
               }

               ++var6;
               var7 = var11;
            }

            var14 = null;
            ConstraintWidget var15 = null;
            float var4;
            float var5;
            ConstraintWidget var16;
            if (this.mOrientation == 0) {
               var16 = this.biggest;
               var16.setVerticalChainStyle(this.this$0.mVerticalStyle);
               var10 = this.mPaddingTop;
               var6 = var10;
               if (var2 > 0) {
                  var6 = var10 + this.this$0.mVerticalGap;
               }

               var16.mTop.connect(this.mTop, var6);
               if (var3) {
                  var16.mBottom.connect(this.mBottom, this.mPaddingBottom);
               }

               if (var2 > 0) {
                  this.mTop.mOwner.mBottom.connect(var16.mTop, 0);
               }

               label249: {
                  if (this.this$0.mVerticalAlign == 3 && !var16.hasBaseline()) {
                     for(var2 = 0; var2 < var13; ++var2) {
                        if (var1) {
                           var6 = var13 - 1 - var2;
                        } else {
                           var6 = var2;
                        }

                        if (this.mStartIndex + var6 >= this.this$0.mDisplayedWidgetsCount) {
                           break;
                        }

                        var14 = this.this$0.mDisplayedWidgets[this.mStartIndex + var6];
                        if (var14.hasBaseline()) {
                           break label249;
                        }
                     }
                  }

                  var14 = var16;
               }

               ConstraintWidget var17;
               for(var2 = 0; var2 < var13; var15 = var17) {
                  if (var1) {
                     var6 = var13 - 1 - var2;
                  } else {
                     var6 = var2;
                  }

                  if (this.mStartIndex + var6 >= this.this$0.mDisplayedWidgetsCount) {
                     break;
                  }

                  var17 = this.this$0.mDisplayedWidgets[this.mStartIndex + var6];
                  if (var2 == 0) {
                     var17.connect(var17.mLeft, this.mLeft, this.mPaddingLeft);
                  }

                  if (var6 == 0) {
                     var10 = this.this$0.mHorizontalStyle;
                     var5 = this.this$0.mHorizontalBias;
                     if (this.mStartIndex == 0 && this.this$0.mFirstHorizontalStyle != -1) {
                        var6 = this.this$0.mFirstHorizontalStyle;
                        var4 = this.this$0.mFirstHorizontalBias;
                     } else {
                        var6 = var10;
                        var4 = var5;
                        if (var3) {
                           var6 = var10;
                           var4 = var5;
                           if (this.this$0.mLastHorizontalStyle != -1) {
                              var6 = this.this$0.mLastHorizontalStyle;
                              var4 = this.this$0.mLastHorizontalBias;
                           }
                        }
                     }

                     var17.setHorizontalChainStyle(var6);
                     var17.setHorizontalBiasPercent(var4);
                  }

                  if (var2 == var13 - 1) {
                     var17.connect(var17.mRight, this.mRight, this.mPaddingRight);
                  }

                  if (var15 != null) {
                     var17.mLeft.connect(var15.mRight, this.this$0.mHorizontalGap);
                     if (var2 == var7) {
                        var17.mLeft.setGoneMargin(this.mPaddingLeft);
                     }

                     var15.mRight.connect(var17.mLeft, 0);
                     if (var2 == var8 + 1) {
                        var15.mRight.setGoneMargin(this.mPaddingRight);
                     }
                  }

                  if (var17 != var16) {
                     if (this.this$0.mVerticalAlign == 3 && var14.hasBaseline() && var17 != var14 && var17.hasBaseline()) {
                        var17.mBaseline.connect(var14.mBaseline, 0);
                     } else {
                        var6 = this.this$0.mVerticalAlign;
                        if (var6 != 0) {
                           if (var6 != 1) {
                              if (var9) {
                                 var17.mTop.connect(this.mTop, this.mPaddingTop);
                                 var17.mBottom.connect(this.mBottom, this.mPaddingBottom);
                              } else {
                                 var17.mTop.connect(var16.mTop, 0);
                                 var17.mBottom.connect(var16.mBottom, 0);
                              }
                           } else {
                              var17.mBottom.connect(var16.mBottom, 0);
                           }
                        } else {
                           var17.mTop.connect(var16.mTop, 0);
                        }
                     }
                  }

                  ++var2;
               }
            } else {
               var16 = this.biggest;
               var16.setHorizontalChainStyle(this.this$0.mHorizontalStyle);
               var10 = this.mPaddingLeft;
               var6 = var10;
               if (var2 > 0) {
                  var6 = var10 + this.this$0.mHorizontalGap;
               }

               if (var1) {
                  var16.mRight.connect(this.mRight, var6);
                  if (var3) {
                     var16.mLeft.connect(this.mLeft, this.mPaddingRight);
                  }

                  if (var2 > 0) {
                     this.mRight.mOwner.mLeft.connect(var16.mRight, 0);
                  }
               } else {
                  var16.mLeft.connect(this.mLeft, var6);
                  if (var3) {
                     var16.mRight.connect(this.mRight, this.mPaddingRight);
                  }

                  if (var2 > 0) {
                     this.mLeft.mOwner.mRight.connect(var16.mLeft, 0);
                  }
               }

               for(var6 = 0; var6 < var13 && this.mStartIndex + var6 < this.this$0.mDisplayedWidgetsCount; var14 = var15) {
                  var15 = this.this$0.mDisplayedWidgets[this.mStartIndex + var6];
                  if (var6 == 0) {
                     var15.connect(var15.mTop, this.mTop, this.mPaddingTop);
                     var10 = this.this$0.mVerticalStyle;
                     var5 = this.this$0.mVerticalBias;
                     if (this.mStartIndex == 0 && this.this$0.mFirstVerticalStyle != -1) {
                        var2 = this.this$0.mFirstVerticalStyle;
                        var4 = this.this$0.mFirstVerticalBias;
                     } else {
                        var2 = var10;
                        var4 = var5;
                        if (var3) {
                           var2 = var10;
                           var4 = var5;
                           if (this.this$0.mLastVerticalStyle != -1) {
                              var2 = this.this$0.mLastVerticalStyle;
                              var4 = this.this$0.mLastVerticalBias;
                           }
                        }
                     }

                     var15.setVerticalChainStyle(var2);
                     var15.setVerticalBiasPercent(var4);
                  }

                  if (var6 == var13 - 1) {
                     var15.connect(var15.mBottom, this.mBottom, this.mPaddingBottom);
                  }

                  if (var14 != null) {
                     var15.mTop.connect(var14.mBottom, this.this$0.mVerticalGap);
                     if (var6 == var7) {
                        var15.mTop.setGoneMargin(this.mPaddingTop);
                     }

                     var14.mBottom.connect(var15.mTop, 0);
                     if (var6 == var8 + 1) {
                        var14.mBottom.setGoneMargin(this.mPaddingBottom);
                     }
                  }

                  if (var15 != var16) {
                     if (var1) {
                        var2 = this.this$0.mHorizontalAlign;
                        if (var2 != 0) {
                           if (var2 != 1) {
                              if (var2 == 2) {
                                 var15.mLeft.connect(var16.mLeft, 0);
                                 var15.mRight.connect(var16.mRight, 0);
                              }
                           } else {
                              var15.mLeft.connect(var16.mLeft, 0);
                           }
                        } else {
                           var15.mRight.connect(var16.mRight, 0);
                        }
                     } else {
                        var2 = this.this$0.mHorizontalAlign;
                        if (var2 != 0) {
                           if (var2 != 1) {
                              if (var2 == 2) {
                                 if (var9) {
                                    var15.mLeft.connect(this.mLeft, this.mPaddingLeft);
                                    var15.mRight.connect(this.mRight, this.mPaddingRight);
                                 } else {
                                    var15.mLeft.connect(var16.mLeft, 0);
                                    var15.mRight.connect(var16.mRight, 0);
                                 }
                              }
                           } else {
                              var15.mRight.connect(var16.mRight, 0);
                           }
                        } else {
                           var15.mLeft.connect(var16.mLeft, 0);
                        }
                     }
                  }

                  ++var6;
               }
            }
         }

      }

      public int getHeight() {
         return this.mOrientation == 1 ? this.mHeight - this.this$0.mVerticalGap : this.mHeight;
      }

      public int getWidth() {
         return this.mOrientation == 0 ? this.mWidth - this.this$0.mHorizontalGap : this.mWidth;
      }

      public void measureMatchConstraints(int var1) {
         int var3 = this.mNbMatchConstraintsWidgets;
         if (var3 != 0) {
            int var2 = this.mCount;
            var3 = var1 / var3;

            for(var1 = 0; var1 < var2 && this.mStartIndex + var1 < this.this$0.mDisplayedWidgetsCount; ++var1) {
               ConstraintWidget var4 = this.this$0.mDisplayedWidgets[this.mStartIndex + var1];
               if (this.mOrientation == 0) {
                  if (var4 != null && var4.getHorizontalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var4.mMatchConstraintDefaultWidth == 0) {
                     this.this$0.measure(var4, ConstraintWidget.DimensionBehaviour.FIXED, var3, var4.getVerticalDimensionBehaviour(), var4.getHeight());
                  }
               } else if (var4 != null && var4.getVerticalDimensionBehaviour() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && var4.mMatchConstraintDefaultHeight == 0) {
                  this.this$0.measure(var4, var4.getHorizontalDimensionBehaviour(), var4.getWidth(), ConstraintWidget.DimensionBehaviour.FIXED, var3);
               }
            }

            this.recomputeDimensions();
         }
      }

      public void setStartIndex(int var1) {
         this.mStartIndex = var1;
      }

      public void setup(int var1, ConstraintAnchor var2, ConstraintAnchor var3, ConstraintAnchor var4, ConstraintAnchor var5, int var6, int var7, int var8, int var9, int var10) {
         this.mOrientation = var1;
         this.mLeft = var2;
         this.mTop = var3;
         this.mRight = var4;
         this.mBottom = var5;
         this.mPaddingLeft = var6;
         this.mPaddingTop = var7;
         this.mPaddingRight = var8;
         this.mPaddingBottom = var9;
         this.mMax = var10;
      }
   }
}
