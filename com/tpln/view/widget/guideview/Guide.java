package com.tpln.view.widget.guideview;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

public class Guide implements View.OnKeyListener, View.OnTouchListener {
   static final boolean $assertionsDisabled = false;
   private static final int SLIDE_THRESHOLD = 30;
   private Component[] mComponents;
   private Configuration mConfiguration;
   private MaskView mMaskView;
   private GuideBuilder.OnSlideListener mOnSlideListener;
   private GuideBuilder.OnVisibilityChangedListener mOnVisibilityChangedListener;
   private boolean mShouldCheckLocInWindow = true;
   float startY = -1.0F;

   Guide() {
   }

   private MaskView onCreateView(Activity var1, ViewGroup var2) {
      ViewGroup var6 = var2;
      if (var2 == null) {
         var6 = (ViewGroup)var1.getWindow().getDecorView();
      }

      MaskView var8 = new MaskView(var1);
      var8.setFullingColor(var1.getResources().getColor(this.mConfiguration.mFullingColorId));
      var8.setFullingAlpha(this.mConfiguration.mAlpha);
      var8.setHighTargetCorner(this.mConfiguration.mCorner);
      var8.setPadding(this.mConfiguration.mPadding);
      var8.setPaddingLeft(this.mConfiguration.mPaddingLeft);
      var8.setPaddingTop(this.mConfiguration.mPaddingTop);
      var8.setPaddingRight(this.mConfiguration.mPaddingRight);
      var8.setPaddingBottom(this.mConfiguration.mPaddingBottom);
      var8.setHighTargetGraphStyle(this.mConfiguration.mGraphStyle);
      var8.setOverlayTarget(this.mConfiguration.mOverlayTarget);
      var8.setOnKeyListener(this);
      byte var5 = 0;
      int var3;
      int var4;
      if (var6 != null) {
         int[] var7 = new int[2];
         var6.getLocationInWindow(var7);
         var3 = var7[0];
         var4 = var7[1];
      } else {
         var3 = 0;
         var4 = 0;
      }

      if (this.mConfiguration.mTargetView != null) {
         var8.setTargetRect(Common.getViewAbsRect(this.mConfiguration.mTargetView, var3, var4));
      } else {
         View var9 = var1.findViewById(this.mConfiguration.mTargetViewId);
         if (var9 != null) {
            var8.setTargetRect(Common.getViewAbsRect(var9, var3, var4));
         }
      }

      if (this.mConfiguration.mOutsideTouchable) {
         var8.setClickable(false);
      } else {
         var8.setOnTouchListener(this);
      }

      Component[] var10 = this.mComponents;
      var4 = var10.length;

      for(var3 = var5; var3 < var4; ++var3) {
         Component var11 = var10[var3];
         var8.addView(Common.componentToView(var1.getLayoutInflater(), var11));
      }

      return var8;
   }

   private void onDestroy() {
      this.mConfiguration = null;
      this.mComponents = null;
      this.mOnVisibilityChangedListener = null;
      this.mOnSlideListener = null;
      this.mMaskView.removeAllViews();
      this.mMaskView = null;
   }

   public void clear() {
      MaskView var1 = this.mMaskView;
      if (var1 != null) {
         ViewGroup var2 = (ViewGroup)var1.getParent();
         if (var2 != null) {
            var2.removeView(this.mMaskView);
            this.onDestroy();
         }
      }
   }

   public void dismiss() {
      MaskView var1 = this.mMaskView;
      if (var1 != null) {
         ViewGroup var2 = (ViewGroup)var1.getParent();
         if (var2 != null) {
            if (this.mConfiguration.mExitAnimationId != -1) {
               Animation var3 = AnimationUtils.loadAnimation(this.mMaskView.getContext(), this.mConfiguration.mExitAnimationId);
               var3.setAnimationListener(new Animation.AnimationListener(this, var2) {
                  final Guide this$0;
                  final ViewGroup val$vp;

                  {
                     this.this$0 = var1;
                     this.val$vp = var2;
                  }

                  public void onAnimationEnd(Animation var1) {
                     this.val$vp.removeView(this.this$0.mMaskView);
                     if (this.this$0.mOnVisibilityChangedListener != null) {
                        this.this$0.mOnVisibilityChangedListener.onDismiss();
                     }

                     this.this$0.onDestroy();
                  }

                  public void onAnimationRepeat(Animation var1) {
                  }

                  public void onAnimationStart(Animation var1) {
                  }
               });
               this.mMaskView.startAnimation(var3);
            } else {
               var2.removeView(this.mMaskView);
               GuideBuilder.OnVisibilityChangedListener var4 = this.mOnVisibilityChangedListener;
               if (var4 != null) {
                  var4.onDismiss();
               }

               this.onDestroy();
            }

         }
      }
   }

   public boolean onKey(View var1, int var2, KeyEvent var3) {
      if (var2 == 4 && var3.getAction() == 1) {
         Configuration var4 = this.mConfiguration;
         if (var4 != null && var4.mAutoDismiss) {
            this.dismiss();
            return true;
         }
      }

      return false;
   }

   public boolean onTouch(View var1, MotionEvent var2) {
      if (var2.getAction() == 0) {
         this.startY = var2.getY();
      } else if (var2.getAction() == 1) {
         GuideBuilder.OnSlideListener var3;
         if (this.startY - var2.getY() > (float)DimenUtil.dp2px(var1.getContext(), 30.0F)) {
            var3 = this.mOnSlideListener;
            if (var3 != null) {
               var3.onSlideListener(GuideBuilder.SlideState.UP);
            }
         } else if (var2.getY() - this.startY > (float)DimenUtil.dp2px(var1.getContext(), 30.0F)) {
            var3 = this.mOnSlideListener;
            if (var3 != null) {
               var3.onSlideListener(GuideBuilder.SlideState.DOWN);
            }
         }

         Configuration var4 = this.mConfiguration;
         if (var4 != null && var4.mAutoDismiss) {
            this.dismiss();
         }
      }

      return true;
   }

   void setCallback(GuideBuilder.OnVisibilityChangedListener var1) {
      this.mOnVisibilityChangedListener = var1;
   }

   void setComponents(Component[] var1) {
      this.mComponents = var1;
   }

   void setConfiguration(Configuration var1) {
      this.mConfiguration = var1;
   }

   public void setOnSlideListener(GuideBuilder.OnSlideListener var1) {
      this.mOnSlideListener = var1;
   }

   public void setShouldCheckLocInWindow(boolean var1) {
      this.mShouldCheckLocInWindow = var1;
   }

   public void show(Activity var1) {
      this.show(var1, (ViewGroup)null);
   }

   public void show(Activity var1, ViewGroup var2) {
      this.mMaskView = this.onCreateView(var1, var2);
      ViewGroup var3 = var2;
      if (var2 == null) {
         var3 = (ViewGroup)var1.getWindow().getDecorView();
      }

      if (this.mMaskView.getParent() == null && this.mConfiguration.mTargetView != null) {
         var3.addView(this.mMaskView);
         if (this.mConfiguration.mEnterAnimationId != -1) {
            Animation var4 = AnimationUtils.loadAnimation(var1, this.mConfiguration.mEnterAnimationId);
            var4.setAnimationListener(new Animation.AnimationListener(this) {
               final Guide this$0;

               {
                  this.this$0 = var1;
               }

               public void onAnimationEnd(Animation var1) {
                  if (this.this$0.mOnVisibilityChangedListener != null) {
                     this.this$0.mOnVisibilityChangedListener.onShown();
                  }

               }

               public void onAnimationRepeat(Animation var1) {
               }

               public void onAnimationStart(Animation var1) {
               }
            });
            this.mMaskView.startAnimation(var4);
         } else {
            GuideBuilder.OnVisibilityChangedListener var5 = this.mOnVisibilityChangedListener;
            if (var5 != null) {
               var5.onShown();
            }
         }
      }

   }
}
