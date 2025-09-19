package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FlexboxLayout extends ViewGroup implements FlexContainer {
   public static final int SHOW_DIVIDER_BEGINNING = 1;
   public static final int SHOW_DIVIDER_END = 4;
   public static final int SHOW_DIVIDER_MIDDLE = 2;
   public static final int SHOW_DIVIDER_NONE = 0;
   private int mAlignContent;
   private int mAlignItems;
   private Drawable mDividerDrawableHorizontal;
   private Drawable mDividerDrawableVertical;
   private int mDividerHorizontalHeight;
   private int mDividerVerticalWidth;
   private int mFlexDirection;
   private List<FlexLine> mFlexLines;
   private FlexboxHelper.FlexLinesResult mFlexLinesResult;
   private int mFlexWrap;
   private FlexboxHelper mFlexboxHelper;
   private int mJustifyContent;
   private int mMaxLine;
   private SparseIntArray mOrderCache;
   private int[] mReorderedIndices;
   private int mShowDividerHorizontal;
   private int mShowDividerVertical;

   public FlexboxLayout(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public FlexboxLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public FlexboxLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mMaxLine = -1;
      this.mFlexboxHelper = new FlexboxHelper(this);
      this.mFlexLines = new ArrayList();
      this.mFlexLinesResult = new FlexboxHelper.FlexLinesResult();
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.FlexboxLayout, var3, 0);
      this.mFlexDirection = var4.getInt(R.styleable.FlexboxLayout_flexDirection, 0);
      this.mFlexWrap = var4.getInt(R.styleable.FlexboxLayout_flexWrap, 0);
      this.mJustifyContent = var4.getInt(R.styleable.FlexboxLayout_justifyContent, 0);
      this.mAlignItems = var4.getInt(R.styleable.FlexboxLayout_alignItems, 0);
      this.mAlignContent = var4.getInt(R.styleable.FlexboxLayout_alignContent, 0);
      this.mMaxLine = var4.getInt(R.styleable.FlexboxLayout_maxLine, -1);
      Drawable var5 = var4.getDrawable(R.styleable.FlexboxLayout_dividerDrawable);
      if (var5 != null) {
         this.setDividerDrawableHorizontal(var5);
         this.setDividerDrawableVertical(var5);
      }

      var5 = var4.getDrawable(R.styleable.FlexboxLayout_dividerDrawableHorizontal);
      if (var5 != null) {
         this.setDividerDrawableHorizontal(var5);
      }

      var5 = var4.getDrawable(R.styleable.FlexboxLayout_dividerDrawableVertical);
      if (var5 != null) {
         this.setDividerDrawableVertical(var5);
      }

      var3 = var4.getInt(R.styleable.FlexboxLayout_showDivider, 0);
      if (var3 != 0) {
         this.mShowDividerVertical = var3;
         this.mShowDividerHorizontal = var3;
      }

      var3 = var4.getInt(R.styleable.FlexboxLayout_showDividerVertical, 0);
      if (var3 != 0) {
         this.mShowDividerVertical = var3;
      }

      var3 = var4.getInt(R.styleable.FlexboxLayout_showDividerHorizontal, 0);
      if (var3 != 0) {
         this.mShowDividerHorizontal = var3;
      }

      var4.recycle();
   }

   private boolean allFlexLinesAreDummyBefore(int var1) {
      for(int var2 = 0; var2 < var1; ++var2) {
         if (((FlexLine)this.mFlexLines.get(var2)).getItemCountNotGone() > 0) {
            return false;
         }
      }

      return true;
   }

   private boolean allViewsAreGoneBefore(int var1, int var2) {
      for(int var3 = 1; var3 <= var2; ++var3) {
         View var4 = this.getReorderedChildAt(var1 - var3);
         if (var4 != null && var4.getVisibility() != 8) {
            return false;
         }
      }

      return true;
   }

   private void drawDividersHorizontal(Canvas var1, boolean var2, boolean var3) {
      int var7 = this.getPaddingLeft();
      int var4 = this.getPaddingRight();
      int var9 = Math.max(0, this.getWidth() - var4 - var7);
      int var8 = this.mFlexLines.size();

      for(var4 = 0; var4 < var8; ++var4) {
         FlexLine var10 = (FlexLine)this.mFlexLines.get(var4);

         int var5;
         for(var5 = 0; var5 < var10.mItemCount; ++var5) {
            int var6 = var10.mFirstIndex + var5;
            View var12 = this.getReorderedChildAt(var6);
            if (var12 != null && var12.getVisibility() != 8) {
               LayoutParams var11 = (LayoutParams)var12.getLayoutParams();
               if (this.hasDividerBeforeChildAtAlongMainAxis(var6, var5)) {
                  if (var2) {
                     var6 = var12.getRight() + var11.rightMargin;
                  } else {
                     var6 = var12.getLeft() - var11.leftMargin - this.mDividerVerticalWidth;
                  }

                  this.drawVerticalDivider(var1, var6, var10.mTop, var10.mCrossSize);
               }

               if (var5 == var10.mItemCount - 1 && (this.mShowDividerVertical & 4) > 0) {
                  if (var2) {
                     var6 = var12.getLeft() - var11.leftMargin - this.mDividerVerticalWidth;
                  } else {
                     var6 = var12.getRight() + var11.rightMargin;
                  }

                  this.drawVerticalDivider(var1, var6, var10.mTop, var10.mCrossSize);
               }
            }
         }

         if (this.hasDividerBeforeFlexLine(var4)) {
            if (var3) {
               var5 = var10.mBottom;
            } else {
               var5 = var10.mTop - this.mDividerHorizontalHeight;
            }

            this.drawHorizontalDivider(var1, var7, var5, var9);
         }

         if (this.hasEndDividerAfterFlexLine(var4) && (this.mShowDividerHorizontal & 4) > 0) {
            if (var3) {
               var5 = var10.mTop - this.mDividerHorizontalHeight;
            } else {
               var5 = var10.mBottom;
            }

            this.drawHorizontalDivider(var1, var7, var5, var9);
         }
      }

   }

   private void drawDividersVertical(Canvas var1, boolean var2, boolean var3) {
      int var7 = this.getPaddingTop();
      int var4 = this.getPaddingBottom();
      int var9 = Math.max(0, this.getHeight() - var4 - var7);
      int var8 = this.mFlexLines.size();

      for(var4 = 0; var4 < var8; ++var4) {
         FlexLine var10 = (FlexLine)this.mFlexLines.get(var4);

         int var5;
         for(var5 = 0; var5 < var10.mItemCount; ++var5) {
            int var6 = var10.mFirstIndex + var5;
            View var11 = this.getReorderedChildAt(var6);
            if (var11 != null && var11.getVisibility() != 8) {
               LayoutParams var12 = (LayoutParams)var11.getLayoutParams();
               if (this.hasDividerBeforeChildAtAlongMainAxis(var6, var5)) {
                  if (var3) {
                     var6 = var11.getBottom() + var12.bottomMargin;
                  } else {
                     var6 = var11.getTop() - var12.topMargin - this.mDividerHorizontalHeight;
                  }

                  this.drawHorizontalDivider(var1, var10.mLeft, var6, var10.mCrossSize);
               }

               if (var5 == var10.mItemCount - 1 && (this.mShowDividerHorizontal & 4) > 0) {
                  if (var3) {
                     var6 = var11.getTop() - var12.topMargin - this.mDividerHorizontalHeight;
                  } else {
                     var6 = var11.getBottom() + var12.bottomMargin;
                  }

                  this.drawHorizontalDivider(var1, var10.mLeft, var6, var10.mCrossSize);
               }
            }
         }

         if (this.hasDividerBeforeFlexLine(var4)) {
            if (var2) {
               var5 = var10.mRight;
            } else {
               var5 = var10.mLeft - this.mDividerVerticalWidth;
            }

            this.drawVerticalDivider(var1, var5, var7, var9);
         }

         if (this.hasEndDividerAfterFlexLine(var4) && (this.mShowDividerVertical & 4) > 0) {
            if (var2) {
               var5 = var10.mLeft - this.mDividerVerticalWidth;
            } else {
               var5 = var10.mRight;
            }

            this.drawVerticalDivider(var1, var5, var7, var9);
         }
      }

   }

   private void drawHorizontalDivider(Canvas var1, int var2, int var3, int var4) {
      Drawable var5 = this.mDividerDrawableHorizontal;
      if (var5 != null) {
         var5.setBounds(var2, var3, var4 + var2, this.mDividerHorizontalHeight + var3);
         this.mDividerDrawableHorizontal.draw(var1);
      }
   }

   private void drawVerticalDivider(Canvas var1, int var2, int var3, int var4) {
      Drawable var5 = this.mDividerDrawableVertical;
      if (var5 != null) {
         var5.setBounds(var2, var3, this.mDividerVerticalWidth + var2, var4 + var3);
         this.mDividerDrawableVertical.draw(var1);
      }
   }

   private boolean hasDividerBeforeChildAtAlongMainAxis(int var1, int var2) {
      boolean var7 = this.allViewsAreGoneBefore(var1, var2);
      boolean var4 = false;
      boolean var3 = false;
      boolean var6 = false;
      boolean var5 = false;
      if (var7) {
         if (this.isMainAxisDirectionHorizontal()) {
            var3 = var5;
            if ((this.mShowDividerVertical & 1) != 0) {
               var3 = true;
            }

            return var3;
         } else {
            var3 = var4;
            if ((this.mShowDividerHorizontal & 1) != 0) {
               var3 = true;
            }

            return var3;
         }
      } else if (this.isMainAxisDirectionHorizontal()) {
         if ((this.mShowDividerVertical & 2) != 0) {
            var3 = true;
         }

         return var3;
      } else {
         var3 = var6;
         if ((this.mShowDividerHorizontal & 2) != 0) {
            var3 = true;
         }

         return var3;
      }
   }

   private boolean hasDividerBeforeFlexLine(int var1) {
      boolean var4 = false;
      boolean var6 = false;
      boolean var3 = false;
      boolean var5 = false;
      boolean var2 = var3;
      if (var1 >= 0) {
         if (var1 >= this.mFlexLines.size()) {
            var2 = var3;
         } else {
            if (this.allFlexLinesAreDummyBefore(var1)) {
               if (this.isMainAxisDirectionHorizontal()) {
                  var2 = var5;
                  if ((this.mShowDividerHorizontal & 1) != 0) {
                     var2 = true;
                  }

                  return var2;
               }

               var2 = var4;
               if ((this.mShowDividerVertical & 1) != 0) {
                  var2 = true;
               }

               return var2;
            }

            if (this.isMainAxisDirectionHorizontal()) {
               var2 = var6;
               if ((this.mShowDividerHorizontal & 2) != 0) {
                  var2 = true;
               }

               return var2;
            }

            var2 = var3;
            if ((this.mShowDividerVertical & 2) != 0) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   private boolean hasEndDividerAfterFlexLine(int var1) {
      boolean var4 = false;
      boolean var3 = false;
      boolean var2 = var4;
      if (var1 >= 0) {
         if (var1 >= this.mFlexLines.size()) {
            var2 = var4;
         } else {
            ++var1;

            while(var1 < this.mFlexLines.size()) {
               if (((FlexLine)this.mFlexLines.get(var1)).getItemCountNotGone() > 0) {
                  return false;
               }

               ++var1;
            }

            if (this.isMainAxisDirectionHorizontal()) {
               var2 = var3;
               if ((this.mShowDividerHorizontal & 4) != 0) {
                  var2 = true;
               }

               return var2;
            }

            var2 = var4;
            if ((this.mShowDividerVertical & 4) != 0) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   private void layoutHorizontal(boolean var1, int var2, int var3, int var4, int var5) {
      int var11 = this.getPaddingLeft();
      int var14 = this.getPaddingRight();
      int var15 = var4 - var2;
      var4 = var5 - var3 - this.getPaddingBottom();
      var3 = this.getPaddingTop();
      int var16 = this.mFlexLines.size();
      var5 = 0;

      for(var2 = var11; var5 < var16; ++var5) {
         FlexLine var19 = (FlexLine)this.mFlexLines.get(var5);
         var11 = var4;
         int var12 = var3;
         if (this.hasDividerBeforeFlexLine(var5)) {
            var12 = this.mDividerHorizontalHeight;
            var11 = var4 - var12;
            var12 += var3;
         }

         float var6;
         float var7;
         float var8;
         float var9;
         label86: {
            label85: {
               var3 = this.mJustifyContent;
               if (var3 != 0) {
                  if (var3 != 1) {
                     if (var3 != 2) {
                        if (var3 != 3) {
                           if (var3 != 4) {
                              if (var3 != 5) {
                                 StringBuilder var17 = new StringBuilder();
                                 var17.append("Invalid justifyContent is set: ");
                                 var17.append(this.mJustifyContent);
                                 throw new IllegalStateException(var17.toString());
                              }

                              var3 = var19.getItemCountNotGone();
                              if (var3 != 0) {
                                 var8 = (float)(var15 - var19.mMainSize) / (float)(var3 + 1);
                              } else {
                                 var8 = 0.0F;
                              }

                              var6 = (float)var2 + var8;
                              var7 = (float)(var15 - var14) - var8;
                           } else {
                              var3 = var19.getItemCountNotGone();
                              if (var3 != 0) {
                                 var8 = (float)(var15 - var19.mMainSize) / (float)var3;
                              } else {
                                 var8 = 0.0F;
                              }

                              var6 = (float)var2;
                              var7 = var8 / 2.0F;
                              var6 += var7;
                              var7 = (float)(var15 - var14) - var7;
                           }
                        } else {
                           var7 = (float)var2;
                           var3 = var19.getItemCountNotGone();
                           if (var3 != 1) {
                              var6 = (float)(var3 - 1);
                           } else {
                              var6 = 1.0F;
                           }

                           var8 = (float)(var15 - var19.mMainSize) / var6;
                           var9 = (float)(var15 - var14);
                           var6 = var7;
                           var7 = var9;
                        }
                        break label86;
                     }

                     var6 = (float)var2 + (float)(var15 - var19.mMainSize) / 2.0F;
                     var7 = (float)(var15 - var14) - (float)(var15 - var19.mMainSize) / 2.0F;
                     break label85;
                  }

                  var6 = (float)(var15 - var19.mMainSize + var14);
                  var3 = var19.mMainSize - var2;
               } else {
                  var6 = (float)var2;
                  var3 = var15 - var14;
               }

               var7 = (float)var3;
            }

            var8 = 0.0F;
         }

         var9 = Math.max(var8, 0.0F);

         for(var3 = 0; var3 < var19.mItemCount; ++var3) {
            var4 = var19.mFirstIndex + var3;
            View var20 = this.getReorderedChildAt(var4);
            if (var20 != null && var20.getVisibility() != 8) {
               LayoutParams var18 = (LayoutParams)var20.getLayoutParams();
               var8 = var6 + (float)var18.leftMargin;
               var6 = var7 - (float)var18.rightMargin;
               float var10;
               if (this.hasDividerBeforeChildAtAlongMainAxis(var4, var3)) {
                  var4 = this.mDividerVerticalWidth;
                  var10 = (float)var4;
                  var7 = var8 + var10;
                  var6 -= var10;
               } else {
                  var4 = 0;
                  var7 = var8;
               }

               int var13;
               if (var3 == var19.mItemCount - 1 && (this.mShowDividerVertical & 4) > 0) {
                  var13 = this.mDividerVerticalWidth;
               } else {
                  var13 = 0;
               }

               if (this.mFlexWrap == 2) {
                  if (var1) {
                     this.mFlexboxHelper.layoutSingleChildHorizontal(var20, var19, Math.round(var6) - var20.getMeasuredWidth(), var11 - var20.getMeasuredHeight(), Math.round(var6), var11);
                  } else {
                     this.mFlexboxHelper.layoutSingleChildHorizontal(var20, var19, Math.round(var7), var11 - var20.getMeasuredHeight(), Math.round(var7) + var20.getMeasuredWidth(), var11);
                  }
               } else if (var1) {
                  this.mFlexboxHelper.layoutSingleChildHorizontal(var20, var19, Math.round(var6) - var20.getMeasuredWidth(), var12, Math.round(var6), var12 + var20.getMeasuredHeight());
               } else {
                  this.mFlexboxHelper.layoutSingleChildHorizontal(var20, var19, Math.round(var7), var12, Math.round(var7) + var20.getMeasuredWidth(), var12 + var20.getMeasuredHeight());
               }

               var7 += (float)var20.getMeasuredWidth() + var9 + (float)var18.rightMargin;
               var10 = (float)var20.getMeasuredWidth();
               var8 = (float)var18.leftMargin;
               if (var1) {
                  var19.updatePositionFromView(var20, var13, 0, var4, 0);
               } else {
                  var19.updatePositionFromView(var20, var4, 0, var13, 0);
               }

               var8 = var6 - (var10 + var9 + var8);
               var6 = var7;
               var7 = var8;
            }
         }

         var3 = var12 + var19.mCrossSize;
         var4 = var11 - var19.mCrossSize;
      }

   }

   private void layoutVertical(boolean var1, boolean var2, int var3, int var4, int var5, int var6) {
      int var17 = this.getPaddingTop();
      int var16 = this.getPaddingBottom();
      int var15 = this.getPaddingRight();
      int var14 = this.getPaddingLeft();
      int var18 = var6 - var4;
      var3 = var5 - var3 - var15;
      int var19 = this.mFlexLines.size();
      var5 = 0;

      for(var4 = var14; var5 < var19; ++var5) {
         FlexLine var20 = (FlexLine)this.mFlexLines.get(var5);
         var14 = var4;
         var6 = var3;
         if (this.hasDividerBeforeFlexLine(var5)) {
            var6 = this.mDividerVerticalWidth;
            var14 = var4 + var6;
            var6 = var3 - var6;
         }

         float var7;
         float var8;
         float var9;
         float var10;
         label86: {
            label85: {
               var3 = this.mJustifyContent;
               if (var3 != 0) {
                  if (var3 != 1) {
                     if (var3 != 2) {
                        if (var3 != 3) {
                           if (var3 != 4) {
                              if (var3 != 5) {
                                 StringBuilder var23 = new StringBuilder();
                                 var23.append("Invalid justifyContent is set: ");
                                 var23.append(this.mJustifyContent);
                                 throw new IllegalStateException(var23.toString());
                              }

                              var3 = var20.getItemCountNotGone();
                              if (var3 != 0) {
                                 var9 = (float)(var18 - var20.mMainSize) / (float)(var3 + 1);
                              } else {
                                 var9 = 0.0F;
                              }

                              var7 = (float)var17 + var9;
                              var8 = (float)(var18 - var16) - var9;
                           } else {
                              var3 = var20.getItemCountNotGone();
                              if (var3 != 0) {
                                 var9 = (float)(var18 - var20.mMainSize) / (float)var3;
                              } else {
                                 var9 = 0.0F;
                              }

                              var7 = (float)var17;
                              var8 = var9 / 2.0F;
                              var7 += var8;
                              var8 = (float)(var18 - var16) - var8;
                           }
                        } else {
                           var8 = (float)var17;
                           var3 = var20.getItemCountNotGone();
                           if (var3 != 1) {
                              var7 = (float)(var3 - 1);
                           } else {
                              var7 = 1.0F;
                           }

                           var9 = (float)(var18 - var20.mMainSize) / var7;
                           var10 = (float)(var18 - var16);
                           var7 = var8;
                           var8 = var10;
                        }
                        break label86;
                     }

                     var7 = (float)var17;
                     var7 += (float)(var18 - var20.mMainSize) / 2.0F;
                     var8 = (float)(var18 - var16) - (float)(var18 - var20.mMainSize) / 2.0F;
                     break label85;
                  }

                  var7 = (float)(var18 - var20.mMainSize + var16);
                  var3 = var20.mMainSize - var17;
               } else {
                  var7 = (float)var17;
                  var3 = var18 - var16;
               }

               var8 = (float)var3;
            }

            var9 = 0.0F;
         }

         var10 = Math.max(var9, 0.0F);

         for(var3 = 0; var3 < var20.mItemCount; ++var3) {
            var4 = var20.mFirstIndex + var3;
            View var21 = this.getReorderedChildAt(var4);
            if (var21 != null && var21.getVisibility() != 8) {
               LayoutParams var22 = (LayoutParams)var21.getLayoutParams();
               var9 = var7 + (float)var22.topMargin;
               var7 = var8 - (float)var22.bottomMargin;
               float var11;
               if (this.hasDividerBeforeChildAtAlongMainAxis(var4, var3)) {
                  var4 = this.mDividerHorizontalHeight;
                  var11 = (float)var4;
                  var8 = var9 + var11;
                  var7 -= var11;
               } else {
                  var8 = var9;
                  var4 = 0;
               }

               if (var3 == var20.mItemCount - 1 && (this.mShowDividerHorizontal & 4) > 0) {
                  var15 = this.mDividerHorizontalHeight;
               } else {
                  var15 = 0;
               }

               if (var1) {
                  if (var2) {
                     this.mFlexboxHelper.layoutSingleChildVertical(var21, var20, true, var6 - var21.getMeasuredWidth(), Math.round(var7) - var21.getMeasuredHeight(), var6, Math.round(var7));
                  } else {
                     this.mFlexboxHelper.layoutSingleChildVertical(var21, var20, true, var6 - var21.getMeasuredWidth(), Math.round(var8), var6, Math.round(var8) + var21.getMeasuredHeight());
                  }
               } else if (var2) {
                  this.mFlexboxHelper.layoutSingleChildVertical(var21, var20, false, var14, Math.round(var7) - var21.getMeasuredHeight(), var14 + var21.getMeasuredWidth(), Math.round(var7));
               } else {
                  this.mFlexboxHelper.layoutSingleChildVertical(var21, var20, false, var14, Math.round(var8), var14 + var21.getMeasuredWidth(), Math.round(var8) + var21.getMeasuredHeight());
               }

               float var12 = (float)var21.getMeasuredHeight();
               float var13 = (float)var22.bottomMargin;
               var11 = (float)var21.getMeasuredHeight();
               var9 = (float)var22.topMargin;
               if (var2) {
                  var20.updatePositionFromView(var21, 0, var15, 0, var4);
               } else {
                  var20.updatePositionFromView(var21, 0, var4, 0, var15);
               }

               var8 += var12 + var10 + var13;
               var9 = var7 - (var11 + var10 + var9);
               var7 = var8;
               var8 = var9;
            }
         }

         var4 = var14 + var20.mCrossSize;
         var3 = var6 - var20.mCrossSize;
      }

   }

   private void measureHorizontal(int var1, int var2) {
      this.mFlexLines.clear();
      this.mFlexLinesResult.reset();
      this.mFlexboxHelper.calculateHorizontalFlexLines(this.mFlexLinesResult, var1, var2);
      this.mFlexLines = this.mFlexLinesResult.mFlexLines;
      this.mFlexboxHelper.determineMainSize(var1, var2);
      int var5;
      FlexLine var9;
      if (this.mAlignItems == 3) {
         for(Iterator var6 = this.mFlexLines.iterator(); var6.hasNext(); var9.mCrossSize = var5) {
            var9 = (FlexLine)var6.next();
            var5 = Integer.MIN_VALUE;

            int var3;
            for(int var4 = 0; var4 < var9.mItemCount; var5 = var3) {
               View var8 = this.getReorderedChildAt(var9.mFirstIndex + var4);
               var3 = var5;
               if (var8 != null) {
                  if (var8.getVisibility() == 8) {
                     var3 = var5;
                  } else {
                     LayoutParams var7 = (LayoutParams)var8.getLayoutParams();
                     if (this.mFlexWrap != 2) {
                        var3 = Math.max(var9.mMaxBaseline - var8.getBaseline(), var7.topMargin);
                        var3 = Math.max(var5, var8.getMeasuredHeight() + var3 + var7.bottomMargin);
                     } else {
                        var3 = Math.max(var9.mMaxBaseline - var8.getMeasuredHeight() + var8.getBaseline(), var7.bottomMargin);
                        var3 = Math.max(var5, var8.getMeasuredHeight() + var7.topMargin + var3);
                     }
                  }
               }

               ++var4;
            }
         }
      }

      this.mFlexboxHelper.determineCrossSize(var1, var2, this.getPaddingTop() + this.getPaddingBottom());
      this.mFlexboxHelper.stretchViews();
      this.setMeasuredDimensionForFlex(this.mFlexDirection, var1, var2, this.mFlexLinesResult.mChildState);
   }

   private void measureVertical(int var1, int var2) {
      this.mFlexLines.clear();
      this.mFlexLinesResult.reset();
      this.mFlexboxHelper.calculateVerticalFlexLines(this.mFlexLinesResult, var1, var2);
      this.mFlexLines = this.mFlexLinesResult.mFlexLines;
      this.mFlexboxHelper.determineMainSize(var1, var2);
      this.mFlexboxHelper.determineCrossSize(var1, var2, this.getPaddingLeft() + this.getPaddingRight());
      this.mFlexboxHelper.stretchViews();
      this.setMeasuredDimensionForFlex(this.mFlexDirection, var1, var2, this.mFlexLinesResult.mChildState);
   }

   private void setMeasuredDimensionForFlex(int var1, int var2, int var3, int var4) {
      int var6 = MeasureSpec.getMode(var2);
      int var8 = MeasureSpec.getSize(var2);
      int var9 = MeasureSpec.getMode(var3);
      int var7 = MeasureSpec.getSize(var3);
      int var5;
      StringBuilder var10;
      if (var1 != 0 && var1 != 1) {
         if (var1 != 2 && var1 != 3) {
            var10 = new StringBuilder();
            var10.append("Invalid flex direction: ");
            var10.append(var1);
            throw new IllegalArgumentException(var10.toString());
         }

         var1 = this.getLargestMainSize();
         var5 = this.getSumOfCrossSize() + this.getPaddingLeft() + this.getPaddingRight();
      } else {
         var1 = this.getSumOfCrossSize() + this.getPaddingTop() + this.getPaddingBottom();
         var5 = this.getLargestMainSize();
      }

      if (var6 != Integer.MIN_VALUE) {
         if (var6 != 0) {
            if (var6 != 1073741824) {
               var10 = new StringBuilder();
               var10.append("Unknown width mode is set: ");
               var10.append(var6);
               throw new IllegalStateException(var10.toString());
            }

            var6 = var4;
            if (var8 < var5) {
               var6 = View.combineMeasuredStates(var4, 16777216);
            }

            var2 = View.resolveSizeAndState(var8, var2, var6);
            var4 = var6;
         } else {
            var2 = View.resolveSizeAndState(var5, var2, var4);
         }
      } else {
         if (var8 < var5) {
            var4 = View.combineMeasuredStates(var4, 16777216);
            var5 = var8;
         }

         var2 = View.resolveSizeAndState(var5, var2, var4);
      }

      if (var9 != Integer.MIN_VALUE) {
         if (var9 != 0) {
            if (var9 != 1073741824) {
               var10 = new StringBuilder();
               var10.append("Unknown height mode is set: ");
               var10.append(var9);
               throw new IllegalStateException(var10.toString());
            }

            var5 = var4;
            if (var7 < var1) {
               var5 = View.combineMeasuredStates(var4, 256);
            }

            var1 = View.resolveSizeAndState(var7, var3, var5);
         } else {
            var1 = View.resolveSizeAndState(var1, var3, var4);
         }
      } else {
         if (var7 < var1) {
            var4 = View.combineMeasuredStates(var4, 256);
            var1 = var7;
         }

         var1 = View.resolveSizeAndState(var1, var3, var4);
      }

      this.setMeasuredDimension(var2, var1);
   }

   private void setWillNotDrawFlag() {
      if (this.mDividerDrawableHorizontal == null && this.mDividerDrawableVertical == null) {
         this.setWillNotDraw(true);
      } else {
         this.setWillNotDraw(false);
      }

   }

   public void addView(View var1, int var2, ViewGroup.LayoutParams var3) {
      if (this.mOrderCache == null) {
         this.mOrderCache = new SparseIntArray(this.getChildCount());
      }

      this.mReorderedIndices = this.mFlexboxHelper.createReorderedIndices(var1, var2, var3, this.mOrderCache);
      super.addView(var1, var2, var3);
   }

   protected boolean checkLayoutParams(ViewGroup.LayoutParams var1) {
      return var1 instanceof LayoutParams;
   }

   protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams var1) {
      if (var1 instanceof LayoutParams) {
         return new LayoutParams((LayoutParams)var1);
      } else {
         return var1 instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams)var1) : new LayoutParams(var1);
      }
   }

   public LayoutParams generateLayoutParams(AttributeSet var1) {
      return new LayoutParams(this.getContext(), var1);
   }

   public int getAlignContent() {
      return this.mAlignContent;
   }

   public int getAlignItems() {
      return this.mAlignItems;
   }

   public int getChildHeightMeasureSpec(int var1, int var2, int var3) {
      return getChildMeasureSpec(var1, var2, var3);
   }

   public int getChildWidthMeasureSpec(int var1, int var2, int var3) {
      return getChildMeasureSpec(var1, var2, var3);
   }

   public int getDecorationLengthCrossAxis(View var1) {
      return 0;
   }

   public int getDecorationLengthMainAxis(View var1, int var2, int var3) {
      boolean var6 = this.isMainAxisDirectionHorizontal();
      int var4 = 0;
      byte var5 = 0;
      if (var6) {
         var4 = var5;
         if (this.hasDividerBeforeChildAtAlongMainAxis(var2, var3)) {
            var4 = 0 + this.mDividerVerticalWidth;
         }

         var2 = var4;
         if ((this.mShowDividerVertical & 4) <= 0) {
            return var2;
         }

         var2 = this.mDividerVerticalWidth;
      } else {
         if (this.hasDividerBeforeChildAtAlongMainAxis(var2, var3)) {
            var4 = 0 + this.mDividerHorizontalHeight;
         }

         var2 = var4;
         if ((this.mShowDividerHorizontal & 4) <= 0) {
            return var2;
         }

         var2 = this.mDividerHorizontalHeight;
      }

      var2 += var4;
      return var2;
   }

   public Drawable getDividerDrawableHorizontal() {
      return this.mDividerDrawableHorizontal;
   }

   public Drawable getDividerDrawableVertical() {
      return this.mDividerDrawableVertical;
   }

   public int getFlexDirection() {
      return this.mFlexDirection;
   }

   public View getFlexItemAt(int var1) {
      return this.getChildAt(var1);
   }

   public int getFlexItemCount() {
      return this.getChildCount();
   }

   public List<FlexLine> getFlexLines() {
      ArrayList var2 = new ArrayList(this.mFlexLines.size());
      Iterator var1 = this.mFlexLines.iterator();

      while(var1.hasNext()) {
         FlexLine var3 = (FlexLine)var1.next();
         if (var3.getItemCountNotGone() != 0) {
            var2.add(var3);
         }
      }

      return var2;
   }

   public List<FlexLine> getFlexLinesInternal() {
      return this.mFlexLines;
   }

   public int getFlexWrap() {
      return this.mFlexWrap;
   }

   public int getJustifyContent() {
      return this.mJustifyContent;
   }

   public int getLargestMainSize() {
      Iterator var2 = this.mFlexLines.iterator();

      int var1;
      for(var1 = Integer.MIN_VALUE; var2.hasNext(); var1 = Math.max(var1, ((FlexLine)var2.next()).mMainSize)) {
      }

      return var1;
   }

   public int getMaxLine() {
      return this.mMaxLine;
   }

   public View getReorderedChildAt(int var1) {
      if (var1 >= 0) {
         int[] var2 = this.mReorderedIndices;
         if (var1 < var2.length) {
            return this.getChildAt(var2[var1]);
         }
      }

      return null;
   }

   public View getReorderedFlexItemAt(int var1) {
      return this.getReorderedChildAt(var1);
   }

   public int getShowDividerHorizontal() {
      return this.mShowDividerHorizontal;
   }

   public int getShowDividerVertical() {
      return this.mShowDividerVertical;
   }

   public int getSumOfCrossSize() {
      int var4 = this.mFlexLines.size();
      int var3 = 0;

      int var2;
      for(var2 = 0; var3 < var4; ++var3) {
         FlexLine var5 = (FlexLine)this.mFlexLines.get(var3);
         int var1 = var2;
         if (this.hasDividerBeforeFlexLine(var3)) {
            if (this.isMainAxisDirectionHorizontal()) {
               var1 = this.mDividerHorizontalHeight;
            } else {
               var1 = this.mDividerVerticalWidth;
            }

            var1 += var2;
         }

         var2 = var1;
         if (this.hasEndDividerAfterFlexLine(var3)) {
            if (this.isMainAxisDirectionHorizontal()) {
               var2 = this.mDividerHorizontalHeight;
            } else {
               var2 = this.mDividerVerticalWidth;
            }

            var2 += var1;
         }

         var2 += var5.mCrossSize;
      }

      return var2;
   }

   public boolean isMainAxisDirectionHorizontal() {
      int var1 = this.mFlexDirection;
      boolean var3 = true;
      boolean var2 = var3;
      if (var1 != 0) {
         if (var1 == 1) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      return var2;
   }

   protected void onDraw(Canvas var1) {
      if (this.mDividerDrawableVertical != null || this.mDividerDrawableHorizontal != null) {
         if (this.mShowDividerHorizontal != 0 || this.mShowDividerVertical != 0) {
            int var3 = ViewCompat.getLayoutDirection(this);
            int var2 = this.mFlexDirection;
            boolean var5 = false;
            boolean var6 = false;
            boolean var4 = false;
            boolean var7 = true;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 == 3) {
                        if (var3 == 1) {
                           var4 = true;
                        }

                        var5 = var4;
                        if (this.mFlexWrap == 2) {
                           var5 = var4 ^ true;
                        }

                        this.drawDividersVertical(var1, var5, true);
                     }
                  } else {
                     if (var3 == 1) {
                        var4 = var7;
                     } else {
                        var4 = false;
                     }

                     var5 = var4;
                     if (this.mFlexWrap == 2) {
                        var5 = var4 ^ true;
                     }

                     this.drawDividersVertical(var1, var5, false);
                  }
               } else {
                  if (var3 != 1) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  if (this.mFlexWrap == 2) {
                     var5 = true;
                  }

                  this.drawDividersHorizontal(var1, var4, var5);
               }
            } else {
               if (var3 == 1) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               var5 = var6;
               if (this.mFlexWrap == 2) {
                  var5 = true;
               }

               this.drawDividersHorizontal(var1, var4, var5);
            }

         }
      }
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      int var7 = ViewCompat.getLayoutDirection(this);
      int var6 = this.mFlexDirection;
      boolean var8 = false;
      var1 = false;
      if (var6 != 0) {
         if (var6 != 1) {
            if (var6 != 2) {
               if (var6 != 3) {
                  StringBuilder var9 = new StringBuilder();
                  var9.append("Invalid flex direction is set: ");
                  var9.append(this.mFlexDirection);
                  throw new IllegalStateException(var9.toString());
               }

               if (var7 == 1) {
                  var1 = true;
               }

               if (this.mFlexWrap == 2) {
                  var1 ^= true;
               }

               this.layoutVertical(var1, true, var2, var3, var4, var5);
            } else {
               var1 = var8;
               if (var7 == 1) {
                  var1 = true;
               }

               if (this.mFlexWrap == 2) {
                  var1 ^= true;
               }

               this.layoutVertical(var1, false, var2, var3, var4, var5);
            }
         } else {
            if (var7 != 1) {
               var1 = true;
            } else {
               var1 = false;
            }

            this.layoutHorizontal(var1, var2, var3, var4, var5);
         }
      } else {
         if (var7 == 1) {
            var1 = true;
         } else {
            var1 = false;
         }

         this.layoutHorizontal(var1, var2, var3, var4, var5);
      }

   }

   protected void onMeasure(int var1, int var2) {
      if (this.mOrderCache == null) {
         this.mOrderCache = new SparseIntArray(this.getChildCount());
      }

      if (this.mFlexboxHelper.isOrderChangedFromLastMeasurement(this.mOrderCache)) {
         this.mReorderedIndices = this.mFlexboxHelper.createReorderedIndices(this.mOrderCache);
      }

      int var3 = this.mFlexDirection;
      if (var3 != 0 && var3 != 1) {
         if (var3 != 2 && var3 != 3) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Invalid value for the flex direction is set: ");
            var4.append(this.mFlexDirection);
            throw new IllegalStateException(var4.toString());
         }

         this.measureVertical(var1, var2);
      } else {
         this.measureHorizontal(var1, var2);
      }

   }

   public void onNewFlexItemAdded(View var1, int var2, int var3, FlexLine var4) {
      if (this.hasDividerBeforeChildAtAlongMainAxis(var2, var3)) {
         if (this.isMainAxisDirectionHorizontal()) {
            var4.mMainSize += this.mDividerVerticalWidth;
            var4.mDividerLengthInMainSize += this.mDividerVerticalWidth;
         } else {
            var4.mMainSize += this.mDividerHorizontalHeight;
            var4.mDividerLengthInMainSize += this.mDividerHorizontalHeight;
         }
      }

   }

   public void onNewFlexLineAdded(FlexLine var1) {
      if (this.isMainAxisDirectionHorizontal()) {
         if ((this.mShowDividerVertical & 4) > 0) {
            var1.mMainSize += this.mDividerVerticalWidth;
            var1.mDividerLengthInMainSize += this.mDividerVerticalWidth;
         }
      } else if ((this.mShowDividerHorizontal & 4) > 0) {
         var1.mMainSize += this.mDividerHorizontalHeight;
         var1.mDividerLengthInMainSize += this.mDividerHorizontalHeight;
      }

   }

   public void setAlignContent(int var1) {
      if (this.mAlignContent != var1) {
         this.mAlignContent = var1;
         this.requestLayout();
      }

   }

   public void setAlignItems(int var1) {
      if (this.mAlignItems != var1) {
         this.mAlignItems = var1;
         this.requestLayout();
      }

   }

   public void setDividerDrawable(Drawable var1) {
      this.setDividerDrawableHorizontal(var1);
      this.setDividerDrawableVertical(var1);
   }

   public void setDividerDrawableHorizontal(Drawable var1) {
      if (var1 != this.mDividerDrawableHorizontal) {
         this.mDividerDrawableHorizontal = var1;
         if (var1 != null) {
            this.mDividerHorizontalHeight = var1.getIntrinsicHeight();
         } else {
            this.mDividerHorizontalHeight = 0;
         }

         this.setWillNotDrawFlag();
         this.requestLayout();
      }
   }

   public void setDividerDrawableVertical(Drawable var1) {
      if (var1 != this.mDividerDrawableVertical) {
         this.mDividerDrawableVertical = var1;
         if (var1 != null) {
            this.mDividerVerticalWidth = var1.getIntrinsicWidth();
         } else {
            this.mDividerVerticalWidth = 0;
         }

         this.setWillNotDrawFlag();
         this.requestLayout();
      }
   }

   public void setFlexDirection(int var1) {
      if (this.mFlexDirection != var1) {
         this.mFlexDirection = var1;
         this.requestLayout();
      }

   }

   public void setFlexLines(List<FlexLine> var1) {
      this.mFlexLines = var1;
   }

   public void setFlexWrap(int var1) {
      if (this.mFlexWrap != var1) {
         this.mFlexWrap = var1;
         this.requestLayout();
      }

   }

   public void setJustifyContent(int var1) {
      if (this.mJustifyContent != var1) {
         this.mJustifyContent = var1;
         this.requestLayout();
      }

   }

   public void setMaxLine(int var1) {
      if (this.mMaxLine != var1) {
         this.mMaxLine = var1;
         this.requestLayout();
      }

   }

   public void setShowDivider(int var1) {
      this.setShowDividerVertical(var1);
      this.setShowDividerHorizontal(var1);
   }

   public void setShowDividerHorizontal(int var1) {
      if (var1 != this.mShowDividerHorizontal) {
         this.mShowDividerHorizontal = var1;
         this.requestLayout();
      }

   }

   public void setShowDividerVertical(int var1) {
      if (var1 != this.mShowDividerVertical) {
         this.mShowDividerVertical = var1;
         this.requestLayout();
      }

   }

   public void updateViewCache(int var1, View var2) {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface DividerMode {
   }

   public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
      public static final Parcelable.Creator<LayoutParams> CREATOR = new Parcelable.Creator<LayoutParams>() {
         public LayoutParams createFromParcel(Parcel var1) {
            return new LayoutParams(var1);
         }

         public LayoutParams[] newArray(int var1) {
            return new LayoutParams[var1];
         }
      };
      private int mAlignSelf;
      private float mFlexBasisPercent;
      private float mFlexGrow;
      private float mFlexShrink;
      private int mMaxHeight;
      private int mMaxWidth;
      private int mMinHeight;
      private int mMinWidth;
      private int mOrder;
      private boolean mWrapBefore;

      public LayoutParams(int var1, int var2) {
         super(new ViewGroup.LayoutParams(var1, var2));
         this.mOrder = 1;
         this.mFlexGrow = 0.0F;
         this.mFlexShrink = 1.0F;
         this.mAlignSelf = -1;
         this.mFlexBasisPercent = -1.0F;
         this.mMinWidth = -1;
         this.mMinHeight = -1;
         this.mMaxWidth = 16777215;
         this.mMaxHeight = 16777215;
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
         this.mOrder = 1;
         this.mFlexGrow = 0.0F;
         this.mFlexShrink = 1.0F;
         this.mAlignSelf = -1;
         this.mFlexBasisPercent = -1.0F;
         this.mMinWidth = -1;
         this.mMinHeight = -1;
         this.mMaxWidth = 16777215;
         this.mMaxHeight = 16777215;
         TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.FlexboxLayout_Layout);
         this.mOrder = var3.getInt(R.styleable.FlexboxLayout_Layout_layout_order, 1);
         this.mFlexGrow = var3.getFloat(R.styleable.FlexboxLayout_Layout_layout_flexGrow, 0.0F);
         this.mFlexShrink = var3.getFloat(R.styleable.FlexboxLayout_Layout_layout_flexShrink, 1.0F);
         this.mAlignSelf = var3.getInt(R.styleable.FlexboxLayout_Layout_layout_alignSelf, -1);
         this.mFlexBasisPercent = var3.getFraction(R.styleable.FlexboxLayout_Layout_layout_flexBasisPercent, 1, 1, -1.0F);
         this.mMinWidth = var3.getDimensionPixelSize(R.styleable.FlexboxLayout_Layout_layout_minWidth, -1);
         this.mMinHeight = var3.getDimensionPixelSize(R.styleable.FlexboxLayout_Layout_layout_minHeight, -1);
         this.mMaxWidth = var3.getDimensionPixelSize(R.styleable.FlexboxLayout_Layout_layout_maxWidth, 16777215);
         this.mMaxHeight = var3.getDimensionPixelSize(R.styleable.FlexboxLayout_Layout_layout_maxHeight, 16777215);
         this.mWrapBefore = var3.getBoolean(R.styleable.FlexboxLayout_Layout_layout_wrapBefore, false);
         var3.recycle();
      }

      protected LayoutParams(Parcel var1) {
         boolean var2 = false;
         super(0, 0);
         this.mOrder = 1;
         this.mFlexGrow = 0.0F;
         this.mFlexShrink = 1.0F;
         this.mAlignSelf = -1;
         this.mFlexBasisPercent = -1.0F;
         this.mMinWidth = -1;
         this.mMinHeight = -1;
         this.mMaxWidth = 16777215;
         this.mMaxHeight = 16777215;
         this.mOrder = var1.readInt();
         this.mFlexGrow = var1.readFloat();
         this.mFlexShrink = var1.readFloat();
         this.mAlignSelf = var1.readInt();
         this.mFlexBasisPercent = var1.readFloat();
         this.mMinWidth = var1.readInt();
         this.mMinHeight = var1.readInt();
         this.mMaxWidth = var1.readInt();
         this.mMaxHeight = var1.readInt();
         if (var1.readByte() != 0) {
            var2 = true;
         }

         this.mWrapBefore = var2;
         this.bottomMargin = var1.readInt();
         this.leftMargin = var1.readInt();
         this.rightMargin = var1.readInt();
         this.topMargin = var1.readInt();
         this.height = var1.readInt();
         this.width = var1.readInt();
      }

      public LayoutParams(ViewGroup.LayoutParams var1) {
         super(var1);
         this.mOrder = 1;
         this.mFlexGrow = 0.0F;
         this.mFlexShrink = 1.0F;
         this.mAlignSelf = -1;
         this.mFlexBasisPercent = -1.0F;
         this.mMinWidth = -1;
         this.mMinHeight = -1;
         this.mMaxWidth = 16777215;
         this.mMaxHeight = 16777215;
      }

      public LayoutParams(ViewGroup.MarginLayoutParams var1) {
         super(var1);
         this.mOrder = 1;
         this.mFlexGrow = 0.0F;
         this.mFlexShrink = 1.0F;
         this.mAlignSelf = -1;
         this.mFlexBasisPercent = -1.0F;
         this.mMinWidth = -1;
         this.mMinHeight = -1;
         this.mMaxWidth = 16777215;
         this.mMaxHeight = 16777215;
      }

      public LayoutParams(LayoutParams var1) {
         super(var1);
         this.mOrder = 1;
         this.mFlexGrow = 0.0F;
         this.mFlexShrink = 1.0F;
         this.mAlignSelf = -1;
         this.mFlexBasisPercent = -1.0F;
         this.mMinWidth = -1;
         this.mMinHeight = -1;
         this.mMaxWidth = 16777215;
         this.mMaxHeight = 16777215;
         this.mOrder = var1.mOrder;
         this.mFlexGrow = var1.mFlexGrow;
         this.mFlexShrink = var1.mFlexShrink;
         this.mAlignSelf = var1.mAlignSelf;
         this.mFlexBasisPercent = var1.mFlexBasisPercent;
         this.mMinWidth = var1.mMinWidth;
         this.mMinHeight = var1.mMinHeight;
         this.mMaxWidth = var1.mMaxWidth;
         this.mMaxHeight = var1.mMaxHeight;
         this.mWrapBefore = var1.mWrapBefore;
      }

      public int describeContents() {
         return 0;
      }

      public int getAlignSelf() {
         return this.mAlignSelf;
      }

      public float getFlexBasisPercent() {
         return this.mFlexBasisPercent;
      }

      public float getFlexGrow() {
         return this.mFlexGrow;
      }

      public float getFlexShrink() {
         return this.mFlexShrink;
      }

      public int getHeight() {
         return this.height;
      }

      public int getMarginBottom() {
         return this.bottomMargin;
      }

      public int getMarginLeft() {
         return this.leftMargin;
      }

      public int getMarginRight() {
         return this.rightMargin;
      }

      public int getMarginTop() {
         return this.topMargin;
      }

      public int getMaxHeight() {
         return this.mMaxHeight;
      }

      public int getMaxWidth() {
         return this.mMaxWidth;
      }

      public int getMinHeight() {
         return this.mMinHeight;
      }

      public int getMinWidth() {
         return this.mMinWidth;
      }

      public int getOrder() {
         return this.mOrder;
      }

      public int getWidth() {
         return this.width;
      }

      public boolean isWrapBefore() {
         return this.mWrapBefore;
      }

      public void setAlignSelf(int var1) {
         this.mAlignSelf = var1;
      }

      public void setFlexBasisPercent(float var1) {
         this.mFlexBasisPercent = var1;
      }

      public void setFlexGrow(float var1) {
         this.mFlexGrow = var1;
      }

      public void setFlexShrink(float var1) {
         this.mFlexShrink = var1;
      }

      public void setHeight(int var1) {
         this.height = var1;
      }

      public void setMaxHeight(int var1) {
         this.mMaxHeight = var1;
      }

      public void setMaxWidth(int var1) {
         this.mMaxWidth = var1;
      }

      public void setMinHeight(int var1) {
         this.mMinHeight = var1;
      }

      public void setMinWidth(int var1) {
         this.mMinWidth = var1;
      }

      public void setOrder(int var1) {
         this.mOrder = var1;
      }

      public void setWidth(int var1) {
         this.width = var1;
      }

      public void setWrapBefore(boolean var1) {
         this.mWrapBefore = var1;
      }

      public void writeToParcel(Parcel var1, int var2) {
         var1.writeInt(this.mOrder);
         var1.writeFloat(this.mFlexGrow);
         var1.writeFloat(this.mFlexShrink);
         var1.writeInt(this.mAlignSelf);
         var1.writeFloat(this.mFlexBasisPercent);
         var1.writeInt(this.mMinWidth);
         var1.writeInt(this.mMinHeight);
         var1.writeInt(this.mMaxWidth);
         var1.writeInt(this.mMaxHeight);
         var1.writeByte(this.mWrapBefore);
         var1.writeInt(this.bottomMargin);
         var1.writeInt(this.leftMargin);
         var1.writeInt(this.rightMargin);
         var1.writeInt(this.topMargin);
         var1.writeInt(this.height);
         var1.writeInt(this.width);
      }
   }
}
