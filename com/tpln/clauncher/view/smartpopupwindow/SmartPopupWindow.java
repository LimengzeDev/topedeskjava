package com.tpln.clauncher.view.smartpopupwindow;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.View.MeasureSpec;
import android.widget.PopupWindow;
import androidx.core.widget.PopupWindowCompat;

public class SmartPopupWindow extends PopupWindow {
   private boolean isOnlyGetWH;
   private boolean isTouchOutsideDismiss;
   private float mAlpha;
   private View mAnchorView;
   private int mAnimationStyle;
   private View mContentView;
   private Context mContext;
   private int mHeight;
   private int mHorizontalGravity;
   private int mOffsetX;
   private int mOffsetY;
   private final ViewTreeObserver.OnGlobalLayoutListener mOnGlobalLayoutListener;
   private int mVerticalGravity;
   private int mWidth;

   public SmartPopupWindow(Context var1) {
      this(var1, (AttributeSet)null);
   }

   public SmartPopupWindow(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public SmartPopupWindow(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mWidth = -2;
      this.mHeight = -2;
      this.mAlpha = 1.0F;
      this.isTouchOutsideDismiss = true;
      this.mAnimationStyle = -1;
      this.isOnlyGetWH = true;
      this.mVerticalGravity = 2;
      this.mHorizontalGravity = 1;
      this.mOnGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener(this) {
         final SmartPopupWindow this$0;

         {
            this.this$0 = var1;
         }

         public void onGlobalLayout() {
            SmartPopupWindow var1 = this.this$0;
            var1.mWidth = var1.getContentView().getWidth();
            var1 = this.this$0;
            var1.mHeight = var1.getContentView().getHeight();
            if (this.this$0.isOnlyGetWH) {
               this.this$0.removeGlobalLayoutListener();
            } else {
               var1 = this.this$0;
               var1.updateLocation(var1.mWidth, this.this$0.mHeight, this.this$0.mAnchorView, this.this$0.mVerticalGravity, this.this$0.mHorizontalGravity, this.this$0.mOffsetX, this.this$0.mOffsetY);
               this.this$0.removeGlobalLayoutListener();
            }
         }
      };
      this.mContext = var1;
   }

   private void addGlobalLayoutListener(View var1) {
      var1.getViewTreeObserver().addOnGlobalLayoutListener(this.mOnGlobalLayoutListener);
   }

   private int calculateX(View var1, int var2, int var3, int var4) {
      int var5;
      label34: {
         if (var2 != 0) {
            var5 = var3;
            if (var2 == 1) {
               break label34;
            }

            if (var2 != 2) {
               if (var2 != 4) {
                  return var4;
               }

               var5 = var3 - var1.getWidth();
               break label34;
            }

            var2 = var1.getWidth();
         } else {
            var2 = var1.getWidth() / 2 - var3 / 2;
         }

         var4 += var2;
         return var4;
      }

      var4 -= var5;
      return var4;
   }

   private int calculateY(View var1, int var2, int var3, int var4) {
      label33: {
         if (var2 != 0) {
            if (var2 == 1) {
               var3 += var1.getHeight();
               break label33;
            }

            if (var2 != 3) {
               if (var2 != 4) {
                  return var4;
               }
               break label33;
            }

            var2 = var1.getHeight();
         } else {
            var2 = var1.getHeight() / 2 + var3 / 2;
         }

         var4 -= var2;
         return var4;
      }

      var4 -= var3;
      return var4;
   }

   private void dismissBackgroundAnimator() {
      float var1 = this.mAlpha;
      if (!(var1 >= 1.0F)) {
         ValueAnimator var2 = ValueAnimator.ofFloat(new float[]{var1, 1.0F});
         var2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            final SmartPopupWindow this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               float var2 = (Float)var1.getAnimatedValue();
               this.this$0.setWindowBackgroundAlpha(var2);
            }
         });
         var2.setDuration(360L);
         var2.start();
      }
   }

   private static int getDropDownMeasureSpecMode(int var0) {
      return var0 != -2 ? 1073741824 : 0;
   }

   private static int makeDropDownMeasureSpec(int var0) {
      return MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(var0), getDropDownMeasureSpecMode(var0));
   }

   private void removeGlobalLayoutListener() {
      if (this.getContentView() != null) {
         if (VERSION.SDK_INT >= 16) {
            this.getContentView().getViewTreeObserver().removeOnGlobalLayoutListener(this.mOnGlobalLayoutListener);
         } else {
            this.getContentView().getViewTreeObserver().removeGlobalOnLayoutListener(this.mOnGlobalLayoutListener);
         }
      }

   }

   private void setWindowBackgroundAlpha(float var1) {
      Context var2 = this.mContext;
      if (var2 != null) {
         if (var2 instanceof Activity) {
            Window var4 = ((Activity)var2).getWindow();
            WindowManager.LayoutParams var3 = var4.getAttributes();
            var3.alpha = var1;
            var4.setAttributes(var3);
         }

      }
   }

   private void showBackgroundAnimator() {
      float var1 = this.mAlpha;
      if (!(var1 >= 1.0F)) {
         ValueAnimator var2 = ValueAnimator.ofFloat(new float[]{1.0F, var1});
         var2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
            final SmartPopupWindow this$0;

            {
               this.this$0 = var1;
            }

            public void onAnimationUpdate(ValueAnimator var1) {
               float var2 = (Float)var1.getAnimatedValue();
               this.this$0.setWindowBackgroundAlpha(var2);
            }
         });
         var2.setDuration(360L);
         var2.start();
      }
   }

   private void touchOutsideDismiss(boolean var1) {
      if (!var1) {
         this.setFocusable(true);
         this.setOutsideTouchable(false);
         this.setBackgroundDrawable((Drawable)null);
         this.getContentView().setFocusable(true);
         this.getContentView().setFocusableInTouchMode(true);
         this.getContentView().setOnKeyListener(new View.OnKeyListener(this) {
            final SmartPopupWindow this$0;

            {
               this.this$0 = var1;
            }

            public boolean onKey(View var1, int var2, KeyEvent var3) {
               if (var2 == 4) {
                  this.this$0.dismiss();
                  return true;
               } else {
                  return false;
               }
            }
         });
         this.setTouchInterceptor(new View.OnTouchListener(this) {
            final SmartPopupWindow this$0;

            {
               this.this$0 = var1;
            }

            public boolean onTouch(View var1, MotionEvent var2) {
               int var4 = (int)var2.getX();
               int var3 = (int)var2.getY();
               if (var2.getAction() != 0 || var4 >= 0 && var4 < this.this$0.mWidth && var3 >= 0 && var3 < this.this$0.mHeight) {
                  return var2.getAction() == 4;
               } else {
                  return true;
               }
            }
         });
      } else {
         this.setFocusable(true);
         this.setOutsideTouchable(true);
         this.setBackgroundDrawable(new ColorDrawable(0));
      }

   }

   private void updateLocation(int var1, int var2, View var3, int var4, int var5, int var6, int var7) {
      this.update(var3, this.calculateX(var3, var5, var1, var6), this.calculateY(var3, var4, var2, var7), var1, var2);
   }

   public void dismiss() {
      super.dismiss();
      this.dismissBackgroundAnimator();
      this.removeGlobalLayoutListener();
   }

   public void init() {
      this.setContentView(this.mContentView);
      this.setHeight(this.mHeight);
      this.setWidth(this.mWidth);
      this.touchOutsideDismiss(this.isTouchOutsideDismiss);
      int var1 = this.mAnimationStyle;
      if (var1 != -1) {
         this.setAnimationStyle(var1);
      }

   }

   public void showAtAnchorView(View var1, int var2, int var3) {
      this.showAtAnchorView(var1, var2, var3, true);
   }

   public void showAtAnchorView(View var1, int var2, int var3, int var4, int var5) {
      this.showAtAnchorView(var1, var2, var3, var4, var5, true);
   }

   public void showAtAnchorView(View var1, int var2, int var3, int var4, int var5, boolean var6) {
      this.isOnlyGetWH = false;
      this.mAnchorView = var1;
      this.mOffsetX = var4;
      this.mOffsetY = var5;
      this.mVerticalGravity = var2;
      this.mHorizontalGravity = var3;
      this.showBackgroundAnimator();
      View var11 = this.getContentView();
      this.addGlobalLayoutListener(var11);
      this.setClippingEnabled(var6);
      var11.measure(makeDropDownMeasureSpec(this.getWidth()), makeDropDownMeasureSpec(this.getHeight()));
      int var9 = var11.getMeasuredWidth();
      int var10 = var11.getMeasuredHeight();
      int var8 = var4;
      int var7 = var5;
      if (!var6) {
         int[] var12 = new int[2];
         var1.getLocationInWindow(var12);
         var8 = var4 + var12[0];
         var7 = var5 + var12[1] + var1.getHeight();
      }

      var2 = this.calculateY(var1, var2, var10, var7);
      var3 = this.calculateX(var1, var3, var9, var8);
      if (var6) {
         PopupWindowCompat.showAsDropDown(this, var1, var3, var2, 0);
      } else {
         this.showAtLocation(var1, 0, var3, var2);
      }

   }

   public void showAtAnchorView(View var1, int var2, int var3, boolean var4) {
      this.showAtAnchorView(var1, var2, var3, 0, 0, var4);
   }

   public void showAtLocation(View var1, int var2, int var3, int var4) {
      this.isOnlyGetWH = true;
      this.mAnchorView = var1;
      this.mOffsetX = var3;
      this.mOffsetY = var4;
      this.addGlobalLayoutListener(this.getContentView());
      super.showAtLocation(var1, var2, var3, var4);
   }

   public static class Builder {
      private SmartPopupWindow mWindow;

      private Builder(Activity var1, View var2) {
         SmartPopupWindow var3 = new SmartPopupWindow(var1);
         this.mWindow = var3;
         var3.mContext = var1;
         this.mWindow.mContentView = var2;
      }

      public static Builder build(Activity var0, View var1) {
         return new Builder(var0, var1);
      }

      public SmartPopupWindow createPopupWindow() {
         this.mWindow.init();
         return this.mWindow;
      }

      public Builder setAlpha(float var1) {
         this.mWindow.mAlpha = var1;
         return this;
      }

      public Builder setAnimationStyle(int var1) {
         this.mWindow.mAnimationStyle = var1;
         return this;
      }

      public Builder setOutsideTouchDismiss(boolean var1) {
         this.mWindow.isTouchOutsideDismiss = var1;
         return this;
      }

      public Builder setSize(int var1, int var2) {
         this.mWindow.mWidth = var1;
         this.mWindow.mHeight = var2;
         return this;
      }
   }
}
