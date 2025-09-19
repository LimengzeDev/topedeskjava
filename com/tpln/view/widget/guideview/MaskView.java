package com.tpln.view.widget.guideview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.PorterDuff.Mode;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.View.MeasureSpec;

class MaskView extends ViewGroup {
   private boolean ignoreRepadding;
   private int mChangedHeight;
   private final RectF mChildTmpRect;
   private int mCorner;
   private Paint mEraser;
   private Bitmap mEraserBitmap;
   private Canvas mEraserCanvas;
   private boolean mFirstFlag;
   private final Paint mFullingPaint;
   private int mInitHeight;
   private final RectF mOverlayRect;
   private boolean mOverlayTarget;
   private int mPadding;
   private int mPaddingBottom;
   private int mPaddingLeft;
   private int mPaddingRight;
   private int mPaddingTop;
   private int mStyle;
   private final RectF mTargetRect;

   public MaskView(Context var1) {
      this(var1, (AttributeSet)null, 0);
   }

   public MaskView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public MaskView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mTargetRect = new RectF();
      RectF var5 = new RectF();
      this.mOverlayRect = var5;
      this.mChildTmpRect = new RectF();
      this.mPadding = 0;
      this.mPaddingLeft = 0;
      this.mPaddingTop = 0;
      this.mPaddingRight = 0;
      this.mPaddingBottom = 0;
      this.mOverlayTarget = false;
      this.mCorner = 0;
      this.mStyle = 0;
      this.mChangedHeight = 0;
      this.mFirstFlag = true;
      this.setWillNotDraw(false);
      WindowManager var6 = (WindowManager)this.getContext().getSystemService("window");
      DisplayMetrics var8 = new DisplayMetrics();
      var6.getDefaultDisplay().getRealMetrics(var8);
      var3 = var8.widthPixels;
      int var4 = var8.heightPixels;
      var5.set(0.0F, 0.0F, (float)var3, (float)var4);
      this.mEraserBitmap = Bitmap.createBitmap(var3, var4, Config.ARGB_8888);
      this.mEraserCanvas = new Canvas(this.mEraserBitmap);
      this.mFullingPaint = new Paint();
      Paint var7 = new Paint();
      this.mEraser = var7;
      var7.setColor(-1);
      this.mEraser.setXfermode(new PorterDuffXfermode(Mode.CLEAR));
      this.mEraser.setFlags(1);
   }

   private void horizontalChildPositionLayout(View var1, RectF var2, int var3) {
      if (var3 != 16) {
         if (var3 != 32) {
            if (var3 == 48) {
               var2.right = this.mTargetRect.right;
               var2.left = var2.right - (float)var1.getMeasuredWidth();
            }
         } else {
            var2.left = (this.mTargetRect.width() - (float)var1.getMeasuredWidth()) / 2.0F;
            var2.right = (this.mTargetRect.width() + (float)var1.getMeasuredWidth()) / 2.0F;
            var2.offset(this.mTargetRect.left, 0.0F);
         }
      } else {
         var2.left = this.mTargetRect.left;
         var2.right = var2.left + (float)var1.getMeasuredWidth();
      }

   }

   private void resetOutPath() {
      this.resetPadding();
   }

   private void resetPadding() {
      if (!this.ignoreRepadding) {
         RectF var1;
         if (this.mPadding != 0 && this.mPaddingLeft == 0) {
            var1 = this.mTargetRect;
            var1.left -= (float)this.mPadding;
         }

         if (this.mPadding != 0 && this.mPaddingTop == 0) {
            var1 = this.mTargetRect;
            var1.top -= (float)this.mPadding;
         }

         if (this.mPadding != 0 && this.mPaddingRight == 0) {
            var1 = this.mTargetRect;
            var1.right += (float)this.mPadding;
         }

         if (this.mPadding != 0 && this.mPaddingBottom == 0) {
            var1 = this.mTargetRect;
            var1.bottom += (float)this.mPadding;
         }

         if (this.mPaddingLeft != 0) {
            var1 = this.mTargetRect;
            var1.left -= (float)this.mPaddingLeft;
         }

         if (this.mPaddingTop != 0) {
            var1 = this.mTargetRect;
            var1.top -= (float)this.mPaddingTop;
         }

         if (this.mPaddingRight != 0) {
            var1 = this.mTargetRect;
            var1.right += (float)this.mPaddingRight;
         }

         if (this.mPaddingBottom != 0) {
            var1 = this.mTargetRect;
            var1.bottom += (float)this.mPaddingBottom;
         }

         this.ignoreRepadding = true;
      }

   }

   private void verticalChildPositionLayout(View var1, RectF var2, int var3) {
      if (var3 != 16) {
         if (var3 != 32) {
            if (var3 == 48) {
               var2.bottom = this.mTargetRect.bottom;
               var2.top = this.mTargetRect.bottom - (float)var1.getMeasuredHeight();
            }
         } else {
            var2.top = (this.mTargetRect.width() - (float)var1.getMeasuredHeight()) / 2.0F;
            var2.bottom = (this.mTargetRect.width() + (float)var1.getMeasuredHeight()) / 2.0F;
            var2.offset(0.0F, this.mTargetRect.top);
         }
      } else {
         var2.top = this.mTargetRect.top;
         var2.bottom = var2.top + (float)var1.getMeasuredHeight();
      }

   }

   protected void dispatchDraw(Canvas var1) {
      long var3 = this.getDrawingTime();
      int var2 = 0;

      while(true) {
         try {
            if (var2 >= this.getChildCount()) {
               break;
            }

            this.drawChild(var1, this.getChildAt(var2), var3);
         } catch (NullPointerException var5) {
            break;
         }

         ++var2;
      }

   }

   protected LayoutParams generateDefaultLayoutParams() {
      return new LayoutParams(-2, -2);
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();

      try {
         this.clearFocus();
         this.mEraserCanvas.setBitmap((Bitmap)null);
         this.mEraserBitmap = null;
      } catch (Exception var2) {
         var2.printStackTrace();
      }

   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      int var2 = this.mChangedHeight;
      if (var2 != 0) {
         this.mTargetRect.offset(0.0F, (float)var2);
         this.mInitHeight += this.mChangedHeight;
         this.mChangedHeight = 0;
      }

      this.mEraserBitmap.eraseColor(0);
      this.mEraserCanvas.drawColor(this.mFullingPaint.getColor());
      if (!this.mOverlayTarget) {
         var2 = this.mStyle;
         if (var2 != 0) {
            if (var2 != 1) {
               Canvas var4 = this.mEraserCanvas;
               RectF var3 = this.mTargetRect;
               var2 = this.mCorner;
               var4.drawRoundRect(var3, (float)var2, (float)var2, this.mEraser);
            } else {
               this.mEraserCanvas.drawCircle(this.mTargetRect.centerX(), this.mTargetRect.centerY(), this.mTargetRect.width() / 2.0F, this.mEraser);
            }
         } else {
            Canvas var5 = this.mEraserCanvas;
            RectF var6 = this.mTargetRect;
            var2 = this.mCorner;
            var5.drawRoundRect(var6, (float)var2, (float)var2, this.mEraser);
         }
      }

      var1.drawBitmap(this.mEraserBitmap, this.mOverlayRect.left, this.mOverlayRect.top, (Paint)null);
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      var3 = this.getChildCount();
      float var6 = this.getResources().getDisplayMetrics().density;

      for(var2 = 0; var2 < var3; ++var2) {
         View var8 = this.getChildAt(var2);
         if (var8 != null) {
            LayoutParams var7 = (LayoutParams)var8.getLayoutParams();
            if (var7 != null) {
               var4 = var7.targetAnchor;
               RectF var9;
               if (var4 != 1) {
                  if (var4 != 2) {
                     if (var4 != 3) {
                        if (var4 != 4) {
                           if (var4 == 5) {
                              this.mChildTmpRect.left = (float)((int)this.mTargetRect.width() - var8.getMeasuredWidth() >> 1);
                              this.mChildTmpRect.top = (float)((int)this.mTargetRect.height() - var8.getMeasuredHeight() >> 1);
                              this.mChildTmpRect.right = (float)((int)this.mTargetRect.width() + var8.getMeasuredWidth() >> 1);
                              this.mChildTmpRect.bottom = (float)((int)this.mTargetRect.height() + var8.getMeasuredHeight() >> 1);
                              this.mChildTmpRect.offset(this.mTargetRect.left, this.mTargetRect.top);
                           }
                        } else {
                           this.mChildTmpRect.top = this.mTargetRect.bottom;
                           var9 = this.mChildTmpRect;
                           var9.bottom = var9.top + (float)var8.getMeasuredHeight();
                           this.horizontalChildPositionLayout(var8, this.mChildTmpRect, var7.targetParentPosition);
                        }
                     } else {
                        this.mChildTmpRect.left = this.mTargetRect.right;
                        var9 = this.mChildTmpRect;
                        var9.right = var9.left + (float)var8.getMeasuredWidth();
                        this.verticalChildPositionLayout(var8, this.mChildTmpRect, var7.targetParentPosition);
                     }
                  } else {
                     this.mChildTmpRect.bottom = this.mTargetRect.top;
                     var9 = this.mChildTmpRect;
                     var9.top = var9.bottom - (float)var8.getMeasuredHeight();
                     this.horizontalChildPositionLayout(var8, this.mChildTmpRect, var7.targetParentPosition);
                  }
               } else {
                  this.mChildTmpRect.right = this.mTargetRect.left;
                  var9 = this.mChildTmpRect;
                  var9.left = var9.right - (float)var8.getMeasuredWidth();
                  this.verticalChildPositionLayout(var8, this.mChildTmpRect, var7.targetParentPosition);
               }

               this.mChildTmpRect.offset((float)((int)((float)var7.offsetX * var6 + 0.5F)), (float)((int)((float)var7.offsetY * var6 + 0.5F)));
               var8.layout((int)this.mChildTmpRect.left, (int)this.mChildTmpRect.top, (int)this.mChildTmpRect.right, (int)this.mChildTmpRect.bottom);
            }
         }
      }

   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      int var5 = MeasureSpec.getSize(var1);
      int var4 = MeasureSpec.getSize(var2);
      boolean var7 = this.mFirstFlag;
      int var3 = 0;
      if (var7) {
         this.mInitHeight = var4;
         this.mFirstFlag = false;
      }

      int var6 = this.mInitHeight;
      if (var6 > var4) {
         this.mChangedHeight = var4 - var6;
      } else if (var6 < var4) {
         this.mChangedHeight = var4 - var6;
      } else {
         this.mChangedHeight = 0;
      }

      this.setMeasuredDimension(var5, var4);
      this.mOverlayRect.set(0.0F, 0.0F, (float)var5, (float)var4);
      this.resetOutPath();

      for(var4 = this.getChildCount(); var3 < var4; ++var3) {
         View var8 = this.getChildAt(var3);
         if (var8 != null) {
            this.measureChild(var8, var1, var2);
         }
      }

   }

   public void setFullingAlpha(int var1) {
      this.mFullingPaint.setAlpha(var1);
   }

   public void setFullingColor(int var1) {
      this.mFullingPaint.setColor(var1);
   }

   public void setHighTargetCorner(int var1) {
      this.mCorner = var1;
   }

   public void setHighTargetGraphStyle(int var1) {
      this.mStyle = var1;
   }

   public void setOverlayTarget(boolean var1) {
      this.mOverlayTarget = var1;
   }

   public void setPadding(int var1) {
      this.mPadding = var1;
   }

   public void setPaddingBottom(int var1) {
      this.mPaddingBottom = var1;
   }

   public void setPaddingLeft(int var1) {
      this.mPaddingLeft = var1;
   }

   public void setPaddingRight(int var1) {
      this.mPaddingRight = var1;
   }

   public void setPaddingTop(int var1) {
      this.mPaddingTop = var1;
   }

   public void setTargetRect(Rect var1) {
      this.mTargetRect.set(var1);
   }

   static class LayoutParams extends ViewGroup.LayoutParams {
      public static final int ANCHOR_BOTTOM = 4;
      public static final int ANCHOR_LEFT = 1;
      public static final int ANCHOR_OVER = 5;
      public static final int ANCHOR_RIGHT = 3;
      public static final int ANCHOR_TOP = 2;
      public static final int PARENT_CENTER = 32;
      public static final int PARENT_END = 48;
      public static final int PARENT_START = 16;
      public int offsetX = 0;
      public int offsetY = 0;
      public int targetAnchor = 4;
      public int targetParentPosition = 32;

      public LayoutParams(int var1, int var2) {
         super(var1, var2);
      }

      public LayoutParams(Context var1, AttributeSet var2) {
         super(var1, var2);
      }

      public LayoutParams(ViewGroup.LayoutParams var1) {
         super(var1);
      }
   }
}
