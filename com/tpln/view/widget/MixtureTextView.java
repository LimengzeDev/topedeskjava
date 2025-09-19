package com.tpln.view.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.Layout.Alignment;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.RelativeLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class MixtureTextView extends RelativeLayout {
   private static int[] ATTRS = new int[]{16842901, 16842904, 16843087};
   private static final int INDEX_ATTR_TEXT = 2;
   private static final int INDEX_ATTR_TEXT_COLOR = 1;
   private static final int INDEX_ATTR_TEXT_SIZE = 0;
   private Layout layout = null;
   private HashSet<Integer> mCorYHashes = new HashSet();
   private List<Integer> mCorYs = null;
   private List<List<Rect>> mDestRects = new ArrayList();
   private boolean mFirstInLayout = true;
   private int mHeightMeasureSpec;
   private int mHeightReMeasureSpec;
   private int mLineHeight;
   private int mLineSpace;
   private int mMaxHeight;
   private int mMinHeight;
   private boolean mNeedReMeasure;
   private boolean mNeedRenderText;
   private int mOriginHeightMeasureMode;
   private String mText;
   private int mTextColor = -16777216;
   private TextPaint mTextPaint;
   private int mTextSize = this.sp2px(14);
   private Map<Integer, Point> mViewBounds = new HashMap();

   public MixtureTextView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.readAttrs(var1, var2);
      TextPaint var3 = new TextPaint();
      this.mTextPaint = var3;
      var3.setDither(true);
      this.mTextPaint.setAntiAlias(true);
      this.mTextPaint.setColor(this.mTextColor);
      if (!TextUtils.isEmpty(this.mText)) {
         this.mNeedRenderText = true;
      }

   }

   private void cacuLineHeight() {
      StaticLayout var1 = new StaticLayout("爱我中华", this.mTextPaint, 0, Alignment.ALIGN_NORMAL, 1.0F, 0.0F, false);
      this.layout = var1;
      this.mLineHeight = var1.getLineBottom(0) - this.layout.getLineTop(0);
   }

   private List<Rect> caculateViewYBetween(int var1, int var2) {
      ArrayList var9 = new ArrayList();
      int var4 = this.getChildCount();

      int var3;
      int var5;
      for(var3 = 0; var3 < var4; ++var3) {
         View var7 = this.getChildAt(var3);
         Point var8 = (Point)this.mViewBounds.get(var3);
         var5 = var8.x;
         int var6 = var8.y;
         if (var5 <= var1 && var6 >= var2) {
            var9.add(new Rect(var7.getLeft(), var1, var7.getRight(), var2));
         }
      }

      Collections.sort(var9, new Comparator<Rect>(this) {
         final MixtureTextView this$0;

         {
            this.this$0 = var1;
         }

         public int compare(Rect var1, Rect var2) {
            return var1.left > var2.left ? 1 : -1;
         }
      });
      ArrayList var12 = var9;
      if (var9.size() >= 2) {
         ArrayList var10 = new ArrayList(var9);
         Rect var14 = (Rect)var9.get(0);
         Rect var13 = (Rect)var9.get(1);

         for(var3 = 1; var3 < var9.size(); ++var3) {
            if (Rect.intersects(var14, var13)) {
               var4 = Math.min(var14.left, var13.left);
               var5 = Math.max(var14.right, var13.right);
               var10.remove(var14);
               var10.remove(var13);
               var10.add(new Rect(var4, var1, var5, var2));
               if (var10.size() < 2) {
                  break;
               }

               var14 = (Rect)var9.get(0);
               var13 = (Rect)var9.get(1);
            } else {
               if (var10.size() - var3 < 2) {
                  break;
               }

               Rect var11 = (Rect)var9.get(var3 + 1);
               var14 = var13;
               var13 = var11;
            }
         }

         var12 = var10;
      }

      return var12;
   }

   private StaticLayout generateLayout(String var1, int var2) {
      return new StaticLayout(var1, this.mTextPaint, var2, Alignment.ALIGN_NORMAL, 1.0F, 0.0F, false);
   }

   private void getAllYCors() {
      int var3 = this.mLineHeight;
      HashSet var6 = this.mCorYHashes;
      var6.clear();
      this.mViewBounds.clear();
      int var4 = this.getChildCount();

      for(int var1 = 0; var1 < var4; ++var1) {
         View var7 = this.getChildAt(var1);
         if (var7.getVisibility() != 8) {
            var7.getTop();
            int var5 = (var7.getTop() - this.getPaddingTop()) / var3 * var3 + this.getPaddingTop();
            var6.add(var5);
            int var2 = var7.getBottom() - this.getPaddingTop();
            if (var2 % var3 != 0) {
               var2 = (var2 / var3 + 1) * var3;
            }

            var2 += this.getPaddingTop();
            var6.add(var2);
            this.mViewBounds.put(var1, new Point(var5, var2));
         }
      }

      var6.add(this.getPaddingTop());
      if (this.mOriginHeightMeasureMode == 1073741824) {
         var6.add(this.getHeight());
      } else {
         var6.add(Integer.MAX_VALUE);
      }

      ArrayList var8 = new ArrayList(var6);
      Collections.sort(var8);
      this.mCorYs = var8;
   }

   private void initAllNeedRenderRect() {
      int var9 = this.mLineHeight;
      List var13 = this.mDestRects;
      List var15 = this.mCorYs;
      var13.clear();
      int var5 = this.getPaddingLeft();
      int var4 = this.getWidth() - this.getPaddingRight();

      int var1;
      int var2;
      int var3;
      int var6;
      List var12;
      ArrayList var14;
      for(var1 = 0; var1 < var15.size() - 1; var1 = var3) {
         var6 = (Integer)var15.get(var1);
         var3 = var1 + 1;
         var2 = (Integer)var15.get(var3);
         var14 = new ArrayList();
         var12 = this.caculateViewYBetween(var6, var2);
         var1 = var12.size();
         if (var1 == 0) {
            var14.add(new Rect(var5, var6, var4, var2));
         } else if (var1 == 1) {
            Rect var18 = (Rect)var12.get(0);
            this.tryAddFirst(var18, var14, var6, var2, var5);
            this.tryAddLast(var18, var14, var6, var2, var4);
         } else {
            Rect var16 = (Rect)var12.get(0);
            var1 = var2;
            this.tryAddFirst(var16, var14, var6, var2, var5);
            var2 = 0;

            while(var2 < var12.size() - 1) {
               Rect var17 = (Rect)var12.get(var2);
               ++var2;
               var16 = (Rect)var12.get(var2);
               if (var17.right < var16.left) {
                  var14.add(new Rect(var17.right, var6, var16.left, var1));
               }
            }

            this.tryAddLast((Rect)var12.get(var12.size() - 1), var14, var6, var1, var4);
         }

         var13.add(var14);
      }

      var14 = new ArrayList(var13);
      var1 = var13.size();
      var4 = 0;
      var2 = 0;

      for(var12 = var13; var4 < var1; ++var4) {
         var13 = (List)var12.get(var4);
         if (var13.size() > 1) {
            var14.remove(var13);
            Rect var19 = (Rect)var13.get(0);
            var6 = var19.height() / var9;
            this.mMaxHeight -= (var13.size() - 1) * var6 * var9;
            var3 = var2 + var4;
            --var2;

            int var7;
            for(var5 = 0; var5 < var6; var2 = var7) {
               var7 = var2;
               int var8 = 0;
               var2 = var3;
               var3 = var7;

               for(var7 = var8; var7 < var13.size(); ++var2) {
                  ++var3;
                  int var11 = ((Rect)var13.get(var7)).left;
                  var8 = var19.top;
                  int var10 = var9 * var5;
                  var14.add(var2, Arrays.asList(new Rect(var11, var8 + var10, ((Rect)var13.get(var7)).right, var19.top + var10 + var9)));
                  ++var7;
               }

               ++var5;
               var7 = var3;
               var3 = var2;
            }
         }
      }

      this.mDestRects = var14;
   }

   private void readAttrs(Context var1, AttributeSet var2) {
      TypedArray var3 = var1.obtainStyledAttributes(var2, ATTRS);
      this.mTextSize = var3.getDimensionPixelSize(0, this.mTextSize);
      this.mTextColor = var3.getColor(1, this.mTextColor);
      this.mText = var3.getString(2);
      var3.recycle();
   }

   private void tryAddFirst(Rect var1, List<Rect> var2, int var3, int var4, int var5) {
      if (var1.left > var5) {
         var2.add(new Rect(var5, var3, var1.left, var4));
      }

   }

   private void tryAddLast(Rect var1, List<Rect> var2, int var3, int var4, int var5) {
      if (var1.right < var5) {
         var2.add(new Rect(var1.right, var3, var5, var4));
      }

   }

   private boolean tryDraw(Canvas var1) {
      boolean var3;
      if (var1 == null) {
         var3 = true;
      } else {
         var3 = false;
      }

      int var8 = this.mLineHeight;
      List var12 = this.mDestRects;
      int var9 = this.mText.length();
      int var5 = 0;
      int var4 = 0;
      int var2 = 0;

      int var6;
      while(true) {
         var6 = var2;
         if (var5 >= var12.size()) {
            break;
         }

         Rect var11 = (Rect)((List)var12.get(var5)).get(0);
         var6 = var11.width();
         int var7 = var11.height();
         StaticLayout var10 = this.generateLayout(this.mText.substring(var4), var6);
         this.layout = var10;
         var7 /= var8;
         var6 = var7;
         if (var10.getLineCount() < var7) {
            var6 = this.layout.getLineCount();
         }

         if (!var3) {
            var1.save();
            var1.translate((float)var11.left, (float)var11.top);
            var1.clipRect(0, 0, var11.width(), this.layout.getLineBottom(var6 - 1) - this.layout.getLineTop(0));
            this.layout.draw(var1);
            var1.restore();
         }

         var4 += this.layout.getLineEnd(var6 - 1);
         var2 += var6;
         if (var4 >= var9) {
            var6 = var2;
            break;
         }

         ++var5;
      }

      if (var3) {
         var2 = this.mMaxHeight + var6 * var8;
         this.mMaxHeight = var2;
         if (var2 > this.mMinHeight) {
            var2 = this.getHeight();
            int var13 = this.mMaxHeight;
            if (var2 != var13 && this.mOriginHeightMeasureMode != 1073741824) {
               this.mHeightReMeasureSpec = MeasureSpec.makeMeasureSpec(var13, 1073741824);
               this.mNeedReMeasure = true;
               this.requestLayout();
               return true;
            }
         }
      }

      return false;
   }

   protected void dispatchDraw(Canvas var1) {
      this.mMaxHeight = this.getPaddingBottom() + this.getPaddingTop();
      this.initAllNeedRenderRect();
      if (!this.tryDraw((Canvas)null)) {
         this.tryDraw(var1);
         super.dispatchDraw(var1);
      }
   }

   public int dp2px(int var1) {
      return (int)TypedValue.applyDimension(1, (float)var1, this.getResources().getDisplayMetrics());
   }

   public String getText() {
      return this.mText;
   }

   public int getTextColor() {
      return this.mTextColor;
   }

   public int getTextSize() {
      return this.mTextSize;
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      if (this.mFirstInLayout) {
         this.mOriginHeightMeasureMode = MeasureSpec.getMode(this.mHeightMeasureSpec);
         this.mFirstInLayout = false;
         this.mMinHeight = this.getMeasuredHeight();
      }

      super.onLayout(var1, var2, var3, var4, var5);
      if (this.mNeedRenderText) {
         this.getAllYCors();
      }
   }

   protected void onMeasure(int var1, int var2) {
      if (!this.mNeedRenderText) {
         super.onMeasure(var1, var2);
      } else {
         this.mHeightMeasureSpec = var2;
         this.mTextPaint.setTextSize((float)this.mTextSize);
         this.cacuLineHeight();
         if (this.mNeedReMeasure) {
            super.onMeasure(var1, this.mHeightReMeasureSpec);
         } else {
            super.onMeasure(var1, var2);
         }

      }
   }

   public void setText(String var1) {
      if (TextUtils.isEmpty(var1)) {
         this.mNeedRenderText = false;
         this.requestLayout();
      } else {
         this.mNeedRenderText = true;
         this.mText = var1;
         this.requestLayout();
         this.invalidate();
      }
   }

   public void setTextColor(int var1) {
      this.mTextPaint.setColor(var1);
      this.mTextColor = var1;
      this.invalidate();
   }

   public void setTextSize(int var1) {
      this.setTextSize(0, var1);
   }

   public void setTextSize(int var1, int var2) {
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 == 2) {
               this.mTextSize = this.sp2px(var2);
            }
         } else {
            this.mTextSize = this.dp2px(var2);
         }
      } else {
         this.mTextSize = var2;
      }

      this.mTextPaint.setTextSize((float)this.mTextSize);
      this.requestLayout();
      this.invalidate();
   }

   public int sp2px(int var1) {
      return (int)TypedValue.applyDimension(2, (float)var1, this.getResources().getDisplayMetrics());
   }
}
