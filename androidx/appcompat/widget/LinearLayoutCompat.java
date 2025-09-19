package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.appcompat.R;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class LinearLayoutCompat extends ViewGroup {
   private static final String ACCESSIBILITY_CLASS_NAME = "androidx.appcompat.widget.LinearLayoutCompat";
   public static final int HORIZONTAL = 0;
   private static final int INDEX_BOTTOM = 2;
   private static final int INDEX_CENTER_VERTICAL = 0;
   private static final int INDEX_FILL = 3;
   private static final int INDEX_TOP = 1;
   public static final int SHOW_DIVIDER_BEGINNING = 1;
   public static final int SHOW_DIVIDER_END = 4;
   public static final int SHOW_DIVIDER_MIDDLE = 2;
   public static final int SHOW_DIVIDER_NONE = 0;
   public static final int VERTICAL = 1;
   private static final int VERTICAL_GRAVITY_COUNT = 4;
   private boolean mBaselineAligned;
   private int mBaselineAlignedChildIndex;
   private int mBaselineChildTop;
   private Drawable mDivider;
   private int mDividerHeight;
   private int mDividerPadding;
   private int mDividerWidth;
   private int mGravity;
   private int[] mMaxAscent;
   private int[] mMaxDescent;
   private int mOrientation;
   private int mShowDividers;
   private int mTotalLength;
   private boolean mUseLargestChild;
   private float mWeightSum;

   public LinearLayoutCompat(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public LinearLayoutCompat(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public LinearLayoutCompat(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mBaselineAligned = true;
      this.mBaselineAlignedChildIndex = -1;
      this.mBaselineChildTop = 0;
      this.mGravity = 8388659;
      TintTypedArray var5 = TintTypedArray.obtainStyledAttributes(var1, var2, R.styleable.LinearLayoutCompat, var3, 0);
      ViewCompat.saveAttributeDataForStyleable(this, var1, R.styleable.LinearLayoutCompat, var2, var5.getWrappedTypeArray(), var3, 0);
      var3 = var5.getInt(R.styleable.LinearLayoutCompat_android_orientation, -1);
      if (var3 >= 0) {
         this.setOrientation(var3);
      }

      var3 = var5.getInt(R.styleable.LinearLayoutCompat_android_gravity, -1);
      if (var3 >= 0) {
         this.setGravity(var3);
      }

      boolean var4 = var5.getBoolean(R.styleable.LinearLayoutCompat_android_baselineAligned, true);
      if (!var4) {
         this.setBaselineAligned(var4);
      }

      this.mWeightSum = var5.getFloat(R.styleable.LinearLayoutCompat_android_weightSum, -1.0F);
      this.mBaselineAlignedChildIndex = var5.getInt(R.styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
      this.mUseLargestChild = var5.getBoolean(R.styleable.LinearLayoutCompat_measureWithLargestChild, false);
      this.setDividerDrawable(var5.getDrawable(R.styleable.LinearLayoutCompat_divider));
      this.mShowDividers = var5.getInt(R.styleable.LinearLayoutCompat_showDividers, 0);
      this.mDividerPadding = var5.getDimensionPixelSize(R.styleable.LinearLayoutCompat_dividerPadding, 0);
      var5.recycle();
   }

   private void forceUniformHeight(int var1, int var2) {
      int var4 = MeasureSpec.makeMeasureSpec(this.getMeasuredHeight(), 1073741824);

      for(int var3 = 0; var3 < var1; ++var3) {
         View var6 = this.getVirtualChildAt(var3);
         if (var6.getVisibility() != 8) {
            LayoutParams var7 = (LayoutParams)var6.getLayoutParams();
            if (var7.height == -1) {
               int var5 = var7.width;
               var7.width = var6.getMeasuredWidth();
               this.measureChildWithMargins(var6, var2, 0, var4, 0);
               var7.width = var5;
            }
         }
      }

   }

   private void forceUniformWidth(int var1, int var2) {
      int var4 = MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 1073741824);

      for(int var3 = 0; var3 < var1; ++var3) {
         View var7 = this.getVirtualChildAt(var3);
         if (var7.getVisibility() != 8) {
            LayoutParams var6 = (LayoutParams)var7.getLayoutParams();
            if (var6.width == -1) {
               int var5 = var6.height;
               var6.height = var7.getMeasuredHeight();
               this.measureChildWithMargins(var7, var4, 0, var2, 0);
               var6.height = var5;
            }
         }
      }

   }

   private void setChildFrame(View var1, int var2, int var3, int var4, int var5) {
      var1.layout(var2, var3, var4 + var2, var5 + var3);
   }

   protected boolean checkLayoutParams(ViewGroup.LayoutParams var1) {
      return var1 instanceof LayoutParams;
   }

   void drawDividersHorizontal(Canvas var1) {
      int var4 = this.getVirtualChildCount();
      boolean var5 = ViewUtils.isLayoutRtl(this);

      int var2;
      int var3;
      View var6;
      LayoutParams var7;
      for(var2 = 0; var2 < var4; ++var2) {
         var6 = this.getVirtualChildAt(var2);
         if (var6 != null && var6.getVisibility() != 8 && this.hasDividerBeforeChildAt(var2)) {
            var7 = (LayoutParams)var6.getLayoutParams();
            if (var5) {
               var3 = var6.getRight() + var7.rightMargin;
            } else {
               var3 = var6.getLeft() - var7.leftMargin - this.mDividerWidth;
            }

            this.drawVerticalDivider(var1, var3);
         }
      }

      if (this.hasDividerBeforeChildAt(var4)) {
         label37: {
            var6 = this.getVirtualChildAt(var4 - 1);
            if (var6 == null) {
               if (var5) {
                  var2 = this.getPaddingLeft();
                  break label37;
               }

               var2 = this.getWidth() - this.getPaddingRight();
               var3 = this.mDividerWidth;
            } else {
               var7 = (LayoutParams)var6.getLayoutParams();
               if (!var5) {
                  var2 = var6.getRight() + var7.rightMargin;
                  break label37;
               }

               var2 = var6.getLeft() - var7.leftMargin;
               var3 = this.mDividerWidth;
            }

            var2 -= var3;
         }

         this.drawVerticalDivider(var1, var2);
      }

   }

   void drawDividersVertical(Canvas var1) {
      int var3 = this.getVirtualChildCount();

      int var2;
      View var4;
      LayoutParams var5;
      for(var2 = 0; var2 < var3; ++var2) {
         var4 = this.getVirtualChildAt(var2);
         if (var4 != null && var4.getVisibility() != 8 && this.hasDividerBeforeChildAt(var2)) {
            var5 = (LayoutParams)var4.getLayoutParams();
            this.drawHorizontalDivider(var1, var4.getTop() - var5.topMargin - this.mDividerHeight);
         }
      }

      if (this.hasDividerBeforeChildAt(var3)) {
         var4 = this.getVirtualChildAt(var3 - 1);
         if (var4 == null) {
            var2 = this.getHeight() - this.getPaddingBottom() - this.mDividerHeight;
         } else {
            var5 = (LayoutParams)var4.getLayoutParams();
            var2 = var4.getBottom() + var5.bottomMargin;
         }

         this.drawHorizontalDivider(var1, var2);
      }

   }

   void drawHorizontalDivider(Canvas var1, int var2) {
      this.mDivider.setBounds(this.getPaddingLeft() + this.mDividerPadding, var2, this.getWidth() - this.getPaddingRight() - this.mDividerPadding, this.mDividerHeight + var2);
      this.mDivider.draw(var1);
   }

   void drawVerticalDivider(Canvas var1, int var2) {
      this.mDivider.setBounds(var2, this.getPaddingTop() + this.mDividerPadding, this.mDividerWidth + var2, this.getHeight() - this.getPaddingBottom() - this.mDividerPadding);
      this.mDivider.draw(var1);
   }

   protected LayoutParams generateDefaultLayoutParams() {
      int var1 = this.mOrientation;
      if (var1 == 0) {
         return new LayoutParams(-2, -2);
      } else {
         return var1 == 1 ? new LayoutParams(-1, -2) : null;
      }
   }

   public LayoutParams generateLayoutParams(AttributeSet var1) {
      return new LayoutParams(this.getContext(), var1);
   }

   protected LayoutParams generateLayoutParams(ViewGroup.LayoutParams var1) {
      return new LayoutParams(var1);
   }

   public int getBaseline() {
      if (this.mBaselineAlignedChildIndex < 0) {
         return super.getBaseline();
      } else {
         int var2 = this.getChildCount();
         int var1 = this.mBaselineAlignedChildIndex;
         if (var2 > var1) {
            View var5 = this.getChildAt(var1);
            int var3 = var5.getBaseline();
            if (var3 == -1) {
               if (this.mBaselineAlignedChildIndex == 0) {
                  return -1;
               } else {
                  throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
               }
            } else {
               var2 = this.mBaselineChildTop;
               var1 = var2;
               if (this.mOrientation == 1) {
                  int var4 = this.mGravity & 112;
                  var1 = var2;
                  if (var4 != 48) {
                     if (var4 != 16) {
                        if (var4 != 80) {
                           var1 = var2;
                        } else {
                           var1 = this.getBottom() - this.getTop() - this.getPaddingBottom() - this.mTotalLength;
                        }
                     } else {
                        var1 = var2 + (this.getBottom() - this.getTop() - this.getPaddingTop() - this.getPaddingBottom() - this.mTotalLength) / 2;
                     }
                  }
               }

               return var1 + ((LayoutParams)var5.getLayoutParams()).topMargin + var3;
            }
         } else {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
         }
      }
   }

   public int getBaselineAlignedChildIndex() {
      return this.mBaselineAlignedChildIndex;
   }

   int getChildrenSkipCount(View var1, int var2) {
      return 0;
   }

   public Drawable getDividerDrawable() {
      return this.mDivider;
   }

   public int getDividerPadding() {
      return this.mDividerPadding;
   }

   public int getDividerWidth() {
      return this.mDividerWidth;
   }

   public int getGravity() {
      return this.mGravity;
   }

   int getLocationOffset(View var1) {
      return 0;
   }

   int getNextLocationOffset(View var1) {
      return 0;
   }

   public int getOrientation() {
      return this.mOrientation;
   }

   public int getShowDividers() {
      return this.mShowDividers;
   }

   View getVirtualChildAt(int var1) {
      return this.getChildAt(var1);
   }

   int getVirtualChildCount() {
      return this.getChildCount();
   }

   public float getWeightSum() {
      return this.mWeightSum;
   }

   protected boolean hasDividerBeforeChildAt(int var1) {
      boolean var2 = false;
      boolean var3 = false;
      boolean var4 = false;
      if (var1 == 0) {
         var2 = var4;
         if ((this.mShowDividers & 1) != 0) {
            var2 = true;
         }

         return var2;
      } else if (var1 == this.getChildCount()) {
         if ((this.mShowDividers & 4) != 0) {
            var2 = true;
         }

         return var2;
      } else {
         var2 = var3;
         if ((this.mShowDividers & 2) != 0) {
            --var1;

            while(true) {
               var2 = var3;
               if (var1 < 0) {
                  break;
               }

               if (this.getChildAt(var1).getVisibility() != 8) {
                  var2 = true;
                  break;
               }

               --var1;
            }
         }

         return var2;
      }
   }

   public boolean isBaselineAligned() {
      return this.mBaselineAligned;
   }

   public boolean isMeasureWithLargestChildEnabled() {
      return this.mUseLargestChild;
   }

   void layoutHorizontal(int var1, int var2, int var3, int var4) {
      boolean var18 = ViewUtils.isLayoutRtl(this);
      int var10 = this.getPaddingTop();
      int var13 = var4 - var2;
      int var12 = this.getPaddingBottom();
      int var14 = this.getPaddingBottom();
      int var8 = this.getVirtualChildCount();
      var2 = this.mGravity;
      var4 = var2 & 112;
      boolean var19 = this.mBaselineAligned;
      int[] var23 = this.mMaxAscent;
      int[] var20 = this.mMaxDescent;
      var2 = GravityCompat.getAbsoluteGravity(8388615 & var2, ViewCompat.getLayoutDirection(this));
      if (var2 != 1) {
         if (var2 != 5) {
            var2 = this.getPaddingLeft();
         } else {
            var2 = this.getPaddingLeft() + var3 - var1 - this.mTotalLength;
         }
      } else {
         var2 = this.getPaddingLeft() + (var3 - var1 - this.mTotalLength) / 2;
      }

      int var6;
      byte var7;
      if (var18) {
         var6 = var8 - 1;
         var7 = -1;
      } else {
         var6 = 0;
         var7 = 1;
      }

      int var5 = 0;
      var3 = var4;

      for(var4 = var10; var5 < var8; ++var5) {
         int var16 = var6 + var7 * var5;
         View var21 = this.getVirtualChildAt(var16);
         if (var21 == null) {
            var2 += this.measureNullChild(var16);
         } else if (var21.getVisibility() != 8) {
            int var15 = var21.getMeasuredWidth();
            int var17 = var21.getMeasuredHeight();
            LayoutParams var22 = (LayoutParams)var21.getLayoutParams();
            int var9;
            if (var19 && var22.height != -1) {
               var9 = var21.getBaseline();
            } else {
               var9 = -1;
            }

            int var11 = var22.gravity;
            var1 = var11;
            if (var11 < 0) {
               var1 = var3;
            }

            var1 &= 112;
            if (var1 != 16) {
               if (var1 != 48) {
                  if (var1 != 80) {
                     var1 = var4;
                  } else {
                     var11 = var13 - var12 - var17 - var22.bottomMargin;
                     var1 = var11;
                     if (var9 != -1) {
                        var1 = var21.getMeasuredHeight();
                        var1 = var11 - (var20[2] - (var1 - var9));
                     }
                  }
               } else {
                  var11 = var22.topMargin + var4;
                  var1 = var11;
                  if (var9 != -1) {
                     var1 = var11 + (var23[1] - var9);
                  }
               }
            } else {
               var1 = (var13 - var10 - var14 - var17) / 2 + var4 + var22.topMargin - var22.bottomMargin;
            }

            var9 = var2;
            if (this.hasDividerBeforeChildAt(var16)) {
               var9 = var2 + this.mDividerWidth;
            }

            var2 = var22.leftMargin + var9;
            this.setChildFrame(var21, var2 + this.getLocationOffset(var21), var1, var15, var17);
            var1 = var22.rightMargin;
            var9 = this.getNextLocationOffset(var21);
            var5 += this.getChildrenSkipCount(var21, var16);
            var2 += var15 + var1 + var9;
         }
      }

   }

   void layoutVertical(int var1, int var2, int var3, int var4) {
      int var5 = this.getPaddingLeft();
      int var8 = var3 - var1;
      int var7 = this.getPaddingRight();
      int var9 = this.getPaddingRight();
      int var10 = this.getVirtualChildCount();
      int var6 = this.mGravity;
      var1 = var6 & 112;
      if (var1 != 16) {
         if (var1 != 80) {
            var1 = this.getPaddingTop();
         } else {
            var1 = this.getPaddingTop() + var4 - var2 - this.mTotalLength;
         }
      } else {
         var1 = this.getPaddingTop() + (var4 - var2 - this.mTotalLength) / 2;
      }

      for(var2 = 0; var2 < var10; var1 = var3) {
         View var14 = this.getVirtualChildAt(var2);
         if (var14 == null) {
            var3 = var1 + this.measureNullChild(var2);
            var4 = var2;
         } else {
            var3 = var1;
            var4 = var2;
            if (var14.getVisibility() != 8) {
               int var12 = var14.getMeasuredWidth();
               int var11 = var14.getMeasuredHeight();
               LayoutParams var13 = (LayoutParams)var14.getLayoutParams();
               var4 = var13.gravity;
               var3 = var4;
               if (var4 < 0) {
                  var3 = var6 & 8388615;
               }

               label41: {
                  var3 = GravityCompat.getAbsoluteGravity(var3, ViewCompat.getLayoutDirection(this)) & 7;
                  if (var3 != 1) {
                     if (var3 != 5) {
                        var3 = var13.leftMargin + var5;
                        break label41;
                     }

                     var3 = var8 - var7 - var12;
                     var4 = var13.rightMargin;
                  } else {
                     var3 = (var8 - var5 - var9 - var12) / 2 + var5 + var13.leftMargin;
                     var4 = var13.rightMargin;
                  }

                  var3 -= var4;
               }

               var4 = var1;
               if (this.hasDividerBeforeChildAt(var2)) {
                  var4 = var1 + this.mDividerHeight;
               }

               var1 = var4 + var13.topMargin;
               this.setChildFrame(var14, var3, var1 + this.getLocationOffset(var14), var12, var11);
               var3 = var13.bottomMargin;
               var12 = this.getNextLocationOffset(var14);
               var4 = var2 + this.getChildrenSkipCount(var14, var2);
               var3 = var1 + var11 + var3 + var12;
            }
         }

         var2 = var4 + 1;
      }

   }

   void measureChildBeforeLayout(View var1, int var2, int var3, int var4, int var5, int var6) {
      this.measureChildWithMargins(var1, var3, var4, var5, var6);
   }

   void measureHorizontal(int var1, int var2) {
      this.mTotalLength = 0;
      int var16 = this.getVirtualChildCount();
      int var22 = MeasureSpec.getMode(var1);
      int var21 = MeasureSpec.getMode(var2);
      if (this.mMaxAscent == null || this.mMaxDescent == null) {
         this.mMaxAscent = new int[4];
         this.mMaxDescent = new int[4];
      }

      int[] var26 = this.mMaxAscent;
      int[] var25 = this.mMaxDescent;
      var26[3] = -1;
      var26[2] = -1;
      var26[1] = -1;
      var26[0] = -1;
      var25[3] = -1;
      var25[2] = -1;
      var25[1] = -1;
      var25[0] = -1;
      boolean var23 = this.mBaselineAligned;
      boolean var24 = this.mUseLargestChild;
      boolean var15;
      if (var22 == 1073741824) {
         var15 = true;
      } else {
         var15 = false;
      }

      float var3 = 0.0F;
      int var8 = 0;
      int var7 = 0;
      int var9 = 0;
      int var6 = 0;
      int var11 = 0;
      boolean var12 = false;
      int var13 = 0;
      boolean var5 = true;

      boolean var10;
      int var14;
      int var17;
      int var18;
      View var27;
      LayoutParams var28;
      for(var10 = false; var8 < var16; ++var8) {
         var27 = this.getVirtualChildAt(var8);
         if (var27 == null) {
            this.mTotalLength += this.measureNullChild(var8);
         } else if (var27.getVisibility() == 8) {
            var8 += this.getChildrenSkipCount(var27, var8);
         } else {
            if (this.hasDividerBeforeChildAt(var8)) {
               this.mTotalLength += this.mDividerWidth;
            }

            label358: {
               var28 = (LayoutParams)var27.getLayoutParams();
               var3 += var28.weight;
               if (var22 == 1073741824 && var28.width == 0 && var28.weight > 0.0F) {
                  if (var15) {
                     this.mTotalLength += var28.leftMargin + var28.rightMargin;
                  } else {
                     var14 = this.mTotalLength;
                     this.mTotalLength = Math.max(var14, var28.leftMargin + var14 + var28.rightMargin);
                  }

                  if (!var23) {
                     var12 = true;
                     break label358;
                  }

                  var14 = MeasureSpec.makeMeasureSpec(0, 0);
                  var27.measure(var14, var14);
                  var14 = var7;
               } else {
                  if (var28.width == 0 && var28.weight > 0.0F) {
                     var28.width = -2;
                     var14 = 0;
                  } else {
                     var14 = Integer.MIN_VALUE;
                  }

                  if (var3 == 0.0F) {
                     var17 = this.mTotalLength;
                  } else {
                     var17 = 0;
                  }

                  this.measureChildBeforeLayout(var27, var8, var1, var17, var2, 0);
                  if (var14 != Integer.MIN_VALUE) {
                     var28.width = var14;
                  }

                  var17 = var27.getMeasuredWidth();
                  if (var15) {
                     this.mTotalLength += var28.leftMargin + var17 + var28.rightMargin + this.getNextLocationOffset(var27);
                  } else {
                     var14 = this.mTotalLength;
                     this.mTotalLength = Math.max(var14, var14 + var17 + var28.leftMargin + var28.rightMargin + this.getNextLocationOffset(var27));
                  }

                  var14 = var7;
                  if (var24) {
                     var14 = Math.max(var17, var7);
                  }
               }

               var7 = var14;
            }

            boolean var32;
            if (var21 != 1073741824 && var28.height == -1) {
               var32 = true;
               var10 = true;
            } else {
               var32 = false;
            }

            var17 = var28.topMargin + var28.bottomMargin;
            var18 = var27.getMeasuredHeight() + var17;
            int var19 = View.combineMeasuredStates(var13, var27.getMeasuredState());
            int var20;
            if (var23) {
               var20 = var27.getBaseline();
               if (var20 != -1) {
                  if (var28.gravity < 0) {
                     var13 = this.mGravity;
                  } else {
                     var13 = var28.gravity;
                  }

                  var13 = ((var13 & 112) >> 4 & -2) >> 1;
                  var26[var13] = Math.max(var26[var13], var20);
                  var25[var13] = Math.max(var25[var13], var18 - var20);
               }
            }

            var20 = Math.max(var9, var18);
            if (var5 && var28.height == -1) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (var28.weight > 0.0F) {
               if (!var32) {
                  var17 = var18;
               }

               var9 = Math.max(var11, var17);
            } else {
               if (!var32) {
                  var17 = var18;
               }

               var6 = Math.max(var6, var17);
               var9 = var11;
            }

            var8 += this.getChildrenSkipCount(var27, var8);
            var13 = var19;
            var11 = var9;
            var9 = var20;
         }
      }

      if (this.mTotalLength > 0 && this.hasDividerBeforeChildAt(var16)) {
         this.mTotalLength += this.mDividerWidth;
      }

      if (var26[1] != -1 || var26[0] != -1 || var26[2] != -1 || var26[3] != -1) {
         var9 = Math.max(var9, Math.max(var26[3], Math.max(var26[0], Math.max(var26[1], var26[2]))) + Math.max(var25[3], Math.max(var25[0], Math.max(var25[1], var25[2]))));
      }

      var14 = var9;
      if (var24) {
         label333: {
            if (var22 != Integer.MIN_VALUE) {
               var14 = var9;
               if (var22 != 0) {
                  break label333;
               }
            }

            this.mTotalLength = 0;
            var8 = 0;

            while(true) {
               var14 = var9;
               if (var8 >= var16) {
                  break;
               }

               var27 = this.getVirtualChildAt(var8);
               if (var27 == null) {
                  this.mTotalLength += this.measureNullChild(var8);
               } else if (var27.getVisibility() == 8) {
                  var8 += this.getChildrenSkipCount(var27, var8);
               } else {
                  var28 = (LayoutParams)var27.getLayoutParams();
                  if (var15) {
                     this.mTotalLength += var28.leftMargin + var7 + var28.rightMargin + this.getNextLocationOffset(var27);
                  } else {
                     var14 = this.mTotalLength;
                     this.mTotalLength = Math.max(var14, var14 + var7 + var28.leftMargin + var28.rightMargin + this.getNextLocationOffset(var27));
                  }
               }

               ++var8;
            }
         }
      }

      var8 = this.mTotalLength + this.getPaddingLeft() + this.getPaddingRight();
      this.mTotalLength = var8;
      var18 = View.resolveSizeAndState(Math.max(var8, this.getSuggestedMinimumWidth()), var1, 0);
      var17 = (16777215 & var18) - this.mTotalLength;
      if (var12 || var17 != 0 && var3 > 0.0F) {
         float var4 = this.mWeightSum;
         if (var4 > 0.0F) {
            var3 = var4;
         }

         var26[3] = -1;
         var26[2] = -1;
         var26[1] = -1;
         var26[0] = -1;
         var25[3] = -1;
         var25[2] = -1;
         var25[1] = -1;
         var25[0] = -1;
         this.mTotalLength = 0;
         var9 = var13;
         var11 = -1;
         var13 = 0;
         boolean var30 = var5;
         var7 = var16;
         int var29 = var9;
         var9 = var6;

         for(var6 = var17; var13 < var7; ++var13) {
            View var35 = this.getVirtualChildAt(var13);
            if (var35 != null && var35.getVisibility() != 8) {
               LayoutParams var34 = (LayoutParams)var35.getLayoutParams();
               var4 = var34.weight;
               int var31;
               if (var4 > 0.0F) {
                  var14 = (int)((float)var6 * var4 / var3);
                  var17 = getChildMeasureSpec(var2, this.getPaddingTop() + this.getPaddingBottom() + var34.topMargin + var34.bottomMargin, var34.height);
                  if (var34.width == 0 && var22 == 1073741824) {
                     if (var14 > 0) {
                        var31 = var14;
                     } else {
                        var31 = 0;
                     }

                     var35.measure(MeasureSpec.makeMeasureSpec(var31, 1073741824), var17);
                  } else {
                     var16 = var35.getMeasuredWidth() + var14;
                     var31 = var16;
                     if (var16 < 0) {
                        var31 = 0;
                     }

                     var35.measure(MeasureSpec.makeMeasureSpec(var31, 1073741824), var17);
                  }

                  var29 = View.combineMeasuredStates(var29, var35.getMeasuredState() & -16777216);
                  var3 -= var4;
                  var6 -= var14;
               }

               if (var15) {
                  this.mTotalLength += var35.getMeasuredWidth() + var34.leftMargin + var34.rightMargin + this.getNextLocationOffset(var35);
               } else {
                  var31 = this.mTotalLength;
                  this.mTotalLength = Math.max(var31, var35.getMeasuredWidth() + var31 + var34.leftMargin + var34.rightMargin + this.getNextLocationOffset(var35));
               }

               if (var21 != 1073741824 && var34.height == -1) {
                  var12 = true;
               } else {
                  var12 = false;
               }

               var17 = var34.topMargin + var34.bottomMargin;
               var16 = var35.getMeasuredHeight() + var17;
               var14 = Math.max(var11, var16);
               if (var12) {
                  var11 = var17;
               } else {
                  var11 = var16;
               }

               var11 = Math.max(var9, var11);
               if (var30 && var34.height == -1) {
                  var30 = true;
               } else {
                  var30 = false;
               }

               if (var23) {
                  var31 = var35.getBaseline();
                  if (var31 != -1) {
                     if (var34.gravity < 0) {
                        var9 = this.mGravity;
                     } else {
                        var9 = var34.gravity;
                     }

                     var9 = ((var9 & 112) >> 4 & -2) >> 1;
                     var26[var9] = Math.max(var26[var9], var31);
                     var25[var9] = Math.max(var25[var9], var16 - var31);
                  }
               }

               var9 = var11;
               var11 = var14;
            }
         }

         this.mTotalLength += this.getPaddingLeft() + this.getPaddingRight();
         if (var26[1] == -1 && var26[0] == -1 && var26[2] == -1 && var26[3] == -1) {
            var6 = var11;
         } else {
            var6 = Math.max(var11, Math.max(var26[3], Math.max(var26[0], Math.max(var26[1], var26[2]))) + Math.max(var25[3], Math.max(var25[0], Math.max(var25[1], var25[2]))));
         }

         var13 = var29;
         var5 = var30;
         var8 = var7;
         var7 = var9;
      } else {
         var9 = Math.max(var6, var11);
         if (var24 && var22 != 1073741824) {
            for(var6 = 0; var6 < var16; ++var6) {
               View var33 = this.getVirtualChildAt(var6);
               if (var33 != null && var33.getVisibility() != 8 && ((LayoutParams)var33.getLayoutParams()).weight > 0.0F) {
                  var33.measure(MeasureSpec.makeMeasureSpec(var7, 1073741824), MeasureSpec.makeMeasureSpec(var33.getMeasuredHeight(), 1073741824));
               }
            }
         }

         var8 = var16;
         var6 = var14;
         var7 = var9;
      }

      if (!var5 && var21 != 1073741824) {
         var6 = var7;
      }

      this.setMeasuredDimension(var18 | var13 & -16777216, View.resolveSizeAndState(Math.max(var6 + this.getPaddingTop() + this.getPaddingBottom(), this.getSuggestedMinimumHeight()), var2, var13 << 16));
      if (var10) {
         this.forceUniformHeight(var8, var1);
      }

   }

   int measureNullChild(int var1) {
      return 0;
   }

   void measureVertical(int var1, int var2) {
      this.mTotalLength = 0;
      int var14 = this.getVirtualChildCount();
      int var20 = MeasureSpec.getMode(var1);
      int var15 = MeasureSpec.getMode(var2);
      int var21 = this.mBaselineAlignedChildIndex;
      boolean var23 = this.mUseLargestChild;
      float var3 = 0.0F;
      int var6 = 0;
      int var13 = 0;
      int var9 = 0;
      int var5 = 0;
      int var8 = 0;
      int var11 = 0;
      boolean var12 = false;
      boolean var7 = true;

      boolean var10;
      int var16;
      int var17;
      int var18;
      int var19;
      int var29;
      for(var10 = false; var11 < var14; ++var11) {
         View var25 = this.getVirtualChildAt(var11);
         if (var25 == null) {
            this.mTotalLength += this.measureNullChild(var11);
         } else if (var25.getVisibility() == 8) {
            var11 += this.getChildrenSkipCount(var25, var11);
         } else {
            if (this.hasDividerBeforeChildAt(var11)) {
               this.mTotalLength += this.mDividerHeight;
            }

            LayoutParams var24 = (LayoutParams)var25.getLayoutParams();
            var3 += var24.weight;
            if (var15 == 1073741824 && var24.height == 0 && var24.weight > 0.0F) {
               var29 = this.mTotalLength;
               this.mTotalLength = Math.max(var29, var24.topMargin + var29 + var24.bottomMargin);
               var12 = true;
            } else {
               if (var24.height == 0 && var24.weight > 0.0F) {
                  var24.height = -2;
                  var16 = 0;
               } else {
                  var16 = Integer.MIN_VALUE;
               }

               if (var3 == 0.0F) {
                  var17 = this.mTotalLength;
               } else {
                  var17 = 0;
               }

               this.measureChildBeforeLayout(var25, var11, var1, 0, var2, var17);
               if (var16 != Integer.MIN_VALUE) {
                  var24.height = var16;
               }

               var17 = var25.getMeasuredHeight();
               var16 = this.mTotalLength;
               this.mTotalLength = Math.max(var16, var16 + var17 + var24.topMargin + var24.bottomMargin + this.getNextLocationOffset(var25));
               if (var23) {
                  var9 = Math.max(var17, var9);
               }
            }

            if (var21 >= 0 && var21 == var11 + 1) {
               this.mBaselineChildTop = this.mTotalLength;
            }

            if (var11 < var21 && var24.weight > 0.0F) {
               throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
            }

            boolean var30;
            if (var20 != 1073741824 && var24.width == -1) {
               var30 = true;
               var10 = true;
            } else {
               var30 = false;
            }

            var18 = var24.leftMargin + var24.rightMargin;
            var17 = var25.getMeasuredWidth() + var18;
            var13 = Math.max(var13, var17);
            var19 = View.combineMeasuredStates(var6, var25.getMeasuredState());
            boolean var26;
            if (var7 && var24.width == -1) {
               var26 = true;
            } else {
               var26 = false;
            }

            int var27;
            if (var24.weight > 0.0F) {
               if (var30) {
                  var17 = var18;
               }

               var5 = Math.max(var5, var17);
               var27 = var8;
            } else {
               if (var30) {
                  var17 = var18;
               }

               var27 = Math.max(var8, var17);
            }

            var17 = this.getChildrenSkipCount(var25, var11);
            var8 = var27;
            var11 += var17;
            var7 = var26;
            var6 = var19;
         }
      }

      if (this.mTotalLength > 0 && this.hasDividerBeforeChildAt(var14)) {
         this.mTotalLength += this.mDividerHeight;
      }

      View var31;
      LayoutParams var32;
      if (var23 && (var15 == Integer.MIN_VALUE || var15 == 0)) {
         this.mTotalLength = 0;

         for(var11 = 0; var11 < var14; ++var11) {
            var31 = this.getVirtualChildAt(var11);
            if (var31 == null) {
               this.mTotalLength += this.measureNullChild(var11);
            } else if (var31.getVisibility() == 8) {
               var11 += this.getChildrenSkipCount(var31, var11);
            } else {
               var32 = (LayoutParams)var31.getLayoutParams();
               var16 = this.mTotalLength;
               this.mTotalLength = Math.max(var16, var16 + var9 + var32.topMargin + var32.bottomMargin + this.getNextLocationOffset(var31));
            }
         }
      }

      var11 = this.mTotalLength + this.getPaddingTop() + this.getPaddingBottom();
      this.mTotalLength = var11;
      var17 = View.resolveSizeAndState(Math.max(var11, this.getSuggestedMinimumHeight()), var2, 0);
      var11 = (16777215 & var17) - this.mTotalLength;
      if (var12 || var11 != 0 && var3 > 0.0F) {
         float var4 = this.mWeightSum;
         if (var4 > 0.0F) {
            var3 = var4;
         }

         this.mTotalLength = 0;
         var9 = var11;
         var5 = var6;
         var11 = 0;
         var6 = var9;

         for(var9 = var13; var11 < var14; ++var11) {
            var31 = this.getVirtualChildAt(var11);
            if (var31.getVisibility() != 8) {
               var32 = (LayoutParams)var31.getLayoutParams();
               var4 = var32.weight;
               if (var4 > 0.0F) {
                  var13 = (int)((float)var6 * var4 / var3);
                  var16 = this.getPaddingLeft();
                  var21 = this.getPaddingRight();
                  var18 = var32.leftMargin;
                  var19 = var32.rightMargin;
                  int var22 = var32.width;
                  var29 = var6 - var13;
                  var16 = getChildMeasureSpec(var1, var16 + var21 + var18 + var19, var22);
                  if (var32.height == 0 && var15 == 1073741824) {
                     if (var13 > 0) {
                        var6 = var13;
                     } else {
                        var6 = 0;
                     }

                     var31.measure(var16, MeasureSpec.makeMeasureSpec(var6, 1073741824));
                  } else {
                     var13 += var31.getMeasuredHeight();
                     var6 = var13;
                     if (var13 < 0) {
                        var6 = 0;
                     }

                     var31.measure(var16, MeasureSpec.makeMeasureSpec(var6, 1073741824));
                  }

                  var5 = View.combineMeasuredStates(var5, var31.getMeasuredState() & -256);
                  var3 -= var4;
                  var6 = var29;
               }

               var16 = var32.leftMargin + var32.rightMargin;
               var13 = var31.getMeasuredWidth() + var16;
               var29 = Math.max(var9, var13);
               boolean var28;
               if (var20 != 1073741824 && var32.width == -1) {
                  var28 = true;
               } else {
                  var28 = false;
               }

               if (var28) {
                  var9 = var16;
               } else {
                  var9 = var13;
               }

               var8 = Math.max(var8, var9);
               if (var7 && var32.width == -1) {
                  var7 = true;
               } else {
                  var7 = false;
               }

               var9 = this.mTotalLength;
               this.mTotalLength = Math.max(var9, var31.getMeasuredHeight() + var9 + var32.topMargin + var32.bottomMargin + this.getNextLocationOffset(var31));
               var9 = var29;
            }
         }

         this.mTotalLength += this.getPaddingTop() + this.getPaddingBottom();
         var6 = var5;
         var5 = var8;
      } else {
         var8 = Math.max(var8, var5);
         if (var23 && var15 != 1073741824) {
            for(var5 = 0; var5 < var14; ++var5) {
               var31 = this.getVirtualChildAt(var5);
               if (var31 != null && var31.getVisibility() != 8 && ((LayoutParams)var31.getLayoutParams()).weight > 0.0F) {
                  var31.measure(MeasureSpec.makeMeasureSpec(var31.getMeasuredWidth(), 1073741824), MeasureSpec.makeMeasureSpec(var9, 1073741824));
               }
            }
         }

         var5 = var8;
         var9 = var13;
      }

      if (var7 || var20 == 1073741824) {
         var5 = var9;
      }

      this.setMeasuredDimension(View.resolveSizeAndState(Math.max(var5 + this.getPaddingLeft() + this.getPaddingRight(), this.getSuggestedMinimumWidth()), var1, var6), var17);
      if (var10) {
         this.forceUniformWidth(var14, var2);
      }

   }

   protected void onDraw(Canvas var1) {
      if (this.mDivider != null) {
         if (this.mOrientation == 1) {
            this.drawDividersVertical(var1);
         } else {
            this.drawDividersHorizontal(var1);
         }

      }
   }

   public void onInitializeAccessibilityEvent(AccessibilityEvent var1) {
      super.onInitializeAccessibilityEvent(var1);
      var1.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
   }

   public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo var1) {
      super.onInitializeAccessibilityNodeInfo(var1);
      var1.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      if (this.mOrientation == 1) {
         this.layoutVertical(var2, var3, var4, var5);
      } else {
         this.layoutHorizontal(var2, var3, var4, var5);
      }

   }

   protected void onMeasure(int var1, int var2) {
      if (this.mOrientation == 1) {
         this.measureVertical(var1, var2);
      } else {
         this.measureHorizontal(var1, var2);
      }

   }

   public void setBaselineAligned(boolean var1) {
      this.mBaselineAligned = var1;
   }

   public void setBaselineAlignedChildIndex(int var1) {
      if (var1 >= 0 && var1 < this.getChildCount()) {
         this.mBaselineAlignedChildIndex = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("base aligned child index out of range (0, ");
         var2.append(this.getChildCount());
         var2.append(")");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public void setDividerDrawable(Drawable var1) {
      if (var1 != this.mDivider) {
         this.mDivider = var1;
         boolean var2 = false;
         if (var1 != null) {
            this.mDividerWidth = var1.getIntrinsicWidth();
            this.mDividerHeight = var1.getIntrinsicHeight();
         } else {
            this.mDividerWidth = 0;
            this.mDividerHeight = 0;
         }

         if (var1 == null) {
            var2 = true;
         }

         this.setWillNotDraw(var2);
         this.requestLayout();
      }
   }

   public void setDividerPadding(int var1) {
      this.mDividerPadding = var1;
   }

   public void setGravity(int var1) {
      if (this.mGravity != var1) {
         int var2 = var1;
         if ((8388615 & var1) == 0) {
            var2 = var1 | 8388611;
         }

         var1 = var2;
         if ((var2 & 112) == 0) {
            var1 = var2 | 48;
         }

         this.mGravity = var1;
         this.requestLayout();
      }

   }

   public void setHorizontalGravity(int var1) {
      int var2 = var1 & 8388615;
      var1 = this.mGravity;
      if ((8388615 & var1) != var2) {
         this.mGravity = var2 | -8388616 & var1;
         this.requestLayout();
      }

   }

   public void setMeasureWithLargestChildEnabled(boolean var1) {
      this.mUseLargestChild = var1;
   }

   public void setOrientation(int var1) {
      if (this.mOrientation != var1) {
         this.mOrientation = var1;
         this.requestLayout();
      }

   }

   public void setShowDividers(int var1) {
      if (var1 != this.mShowDividers) {
         this.requestLayout();
      }

      this.mShowDividers = var1;
   }

   public void setVerticalGravity(int var1) {
      int var2 = var1 & 112;
      var1 = this.mGravity;
      if ((var1 & 112) != var2) {
         this.mGravity = var2 | var1 & -113;
         this.requestLayout();
      }

   }

   public void setWeightSum(float var1) {
      this.mWeightSum = Math.max(0.0F, var1);
   }

   public boolean shouldDelayChildPressedState() {
      return false;
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface DividerMode {
   }

   public static class LayoutParams extends LinearLayout.LayoutParams {
      public LayoutParams(int var1, int var2) {
         super(var1, var2);
      }

      public LayoutParams(int var1, int var2, float var3) {
         super(var1, var2, var3);
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
      }

      public LayoutParams(ViewGroup.LayoutParams var1) {
         super(var1);
      }

      public LayoutParams(ViewGroup.MarginLayoutParams var1) {
         super(var1);
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface OrientationMode {
   }
}
