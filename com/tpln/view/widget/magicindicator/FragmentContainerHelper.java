package com.tpln.view.widget.magicindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import com.tpln.view.widget.magicindicator.buildins.commonnavigator.model.PositionData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FragmentContainerHelper {
   private Animator.AnimatorListener mAnimatorListener = new AnimatorListenerAdapter(this) {
      final FragmentContainerHelper this$0;

      {
         this.this$0 = var1;
      }

      public void onAnimationEnd(Animator var1) {
         this.this$0.dispatchPageScrollStateChanged(0);
         this.this$0.mScrollAnimator = null;
      }
   };
   private ValueAnimator.AnimatorUpdateListener mAnimatorUpdateListener = new ValueAnimator.AnimatorUpdateListener(this) {
      final FragmentContainerHelper this$0;

      {
         this.this$0 = var1;
      }

      public void onAnimationUpdate(ValueAnimator var1) {
         float var4 = (Float)var1.getAnimatedValue();
         int var6 = (int)var4;
         float var3 = var4 - (float)var6;
         int var5 = var6;
         float var2 = var3;
         if (var4 < 0.0F) {
            var5 = var6 - 1;
            var2 = var3 + 1.0F;
         }

         this.this$0.dispatchPageScrolled(var5, var2, 0);
      }
   };
   private int mDuration = 150;
   private Interpolator mInterpolator = new AccelerateDecelerateInterpolator();
   private int mLastSelectedIndex;
   private List<MagicIndicator> mMagicIndicators = new ArrayList();
   private ValueAnimator mScrollAnimator;

   public FragmentContainerHelper() {
   }

   public FragmentContainerHelper(MagicIndicator var1) {
      this.mMagicIndicators.add(var1);
   }

   private void dispatchPageScrollStateChanged(int var1) {
      Iterator var2 = this.mMagicIndicators.iterator();

      while(var2.hasNext()) {
         ((MagicIndicator)var2.next()).onPageScrollStateChanged(var1);
      }

   }

   private void dispatchPageScrolled(int var1, float var2, int var3) {
      Iterator var4 = this.mMagicIndicators.iterator();

      while(var4.hasNext()) {
         ((MagicIndicator)var4.next()).onPageScrolled(var1, var2, var3);
      }

   }

   private void dispatchPageSelected(int var1) {
      Iterator var2 = this.mMagicIndicators.iterator();

      while(var2.hasNext()) {
         ((MagicIndicator)var2.next()).onPageSelected(var1);
      }

   }

   public static PositionData getImitativePositionData(List<PositionData> var0, int var1) {
      if (var1 >= 0 && var1 <= var0.size() - 1) {
         return (PositionData)var0.get(var1);
      } else {
         PositionData var2 = new PositionData();
         PositionData var3;
         if (var1 < 0) {
            var3 = (PositionData)var0.get(0);
         } else {
            var1 = var1 - var0.size() + 1;
            var3 = (PositionData)var0.get(var0.size() - 1);
         }

         var2.mLeft = var3.mLeft + var3.width() * var1;
         var2.mTop = var3.mTop;
         var2.mRight = var3.mRight + var3.width() * var1;
         var2.mBottom = var3.mBottom;
         var2.mContentLeft = var3.mContentLeft + var3.width() * var1;
         var2.mContentTop = var3.mContentTop;
         var2.mContentRight = var3.mContentRight + var1 * var3.width();
         var2.mContentBottom = var3.mContentBottom;
         return var2;
      }
   }

   public void attachMagicIndicator(MagicIndicator var1) {
      this.mMagicIndicators.add(var1);
   }

   public void handlePageSelected(int var1) {
      this.handlePageSelected(var1, true);
   }

   public void handlePageSelected(int var1, boolean var2) {
      if (this.mLastSelectedIndex != var1) {
         ValueAnimator var4;
         if (var2) {
            var4 = this.mScrollAnimator;
            if (var4 == null || !var4.isRunning()) {
               this.dispatchPageScrollStateChanged(2);
            }

            this.dispatchPageSelected(var1);
            float var3 = (float)this.mLastSelectedIndex;
            var4 = this.mScrollAnimator;
            if (var4 != null) {
               var3 = (Float)var4.getAnimatedValue();
               this.mScrollAnimator.cancel();
               this.mScrollAnimator = null;
            }

            var4 = new ValueAnimator();
            this.mScrollAnimator = var4;
            var4.setFloatValues(new float[]{var3, (float)var1});
            this.mScrollAnimator.addUpdateListener(this.mAnimatorUpdateListener);
            this.mScrollAnimator.addListener(this.mAnimatorListener);
            this.mScrollAnimator.setInterpolator(this.mInterpolator);
            this.mScrollAnimator.setDuration((long)this.mDuration);
            this.mScrollAnimator.start();
         } else {
            this.dispatchPageSelected(var1);
            var4 = this.mScrollAnimator;
            if (var4 != null && var4.isRunning()) {
               this.dispatchPageScrolled(this.mLastSelectedIndex, 0.0F, 0);
            }

            this.dispatchPageScrollStateChanged(0);
            this.dispatchPageScrolled(var1, 0.0F, 0);
         }

         this.mLastSelectedIndex = var1;
      }
   }

   public void setDuration(int var1) {
      this.mDuration = var1;
   }

   public void setInterpolator(Interpolator var1) {
      if (var1 == null) {
         this.mInterpolator = new AccelerateDecelerateInterpolator();
      } else {
         this.mInterpolator = var1;
      }

   }
}
