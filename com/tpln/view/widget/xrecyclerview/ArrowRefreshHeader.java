package com.tpln.view.widget.xrecyclerview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.view.R;

public class ArrowRefreshHeader extends LinearLayout implements BaseRefreshHeader {
   private static final String XR_REFRESH_KEY = "XR_REFRESH_KEY";
   private static final String XR_REFRESH_TIME_KEY = "XR_REFRESH_TIME_KEY";
   private String customRefreshPsKey = null;
   private ImageView loadIv;
   private View mContainer;
   public int mMeasuredHeight;
   private int mState = 0;

   public ArrowRefreshHeader(Context var1) {
      super(var1);
      this.initView();
   }

   public ArrowRefreshHeader(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.initView();
   }

   private void initView() {
      View var1 = LayoutInflater.from(this.getContext()).inflate(R.layout.listview_header, (ViewGroup)null);
      this.mContainer = var1;
      ImageView var2 = (ImageView)var1.findViewById(R.id.load_iv);
      this.loadIv = var2;
      ImageViewKt.showGifImage(var2, R.drawable.refresh1);
      LinearLayout.LayoutParams var3 = new LinearLayout.LayoutParams(-1, -2);
      var3.setMargins(0, 0, 0, 0);
      this.setLayoutParams(var3);
      this.setPadding(0, 0, 0, 0);
      this.addView(this.mContainer, new LinearLayout.LayoutParams(-1, 0));
      this.setGravity(1);
      this.mMeasuredHeight = ResourceUtils.getDimens(R.dimen.dp_70);
   }

   private void smoothScrollTo(int var1) {
      ValueAnimator var2 = ValueAnimator.ofInt(new int[]{this.getVisibleHeight(), var1});
      var2.setDuration(300L).start();
      var2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
         final ArrowRefreshHeader this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            this.this$0.setVisibleHeight((Integer)var1.getAnimatedValue());
         }
      });
      var2.start();
   }

   public void destroy() {
   }

   public int getState() {
      return this.mState;
   }

   public int getVisibleHeight() {
      return ((LinearLayout.LayoutParams)this.mContainer.getLayoutParams()).height;
   }

   public void onMove(float var1) {
      if (this.getVisibleHeight() > 0 || var1 > 0.0F) {
         this.setVisibleHeight((int)var1 + this.getVisibleHeight());
         if (this.mState <= 1) {
            if (this.getVisibleHeight() > this.mMeasuredHeight) {
               this.setState(1);
            } else {
               this.setState(0);
            }
         }
      }

   }

   public void refreshComplete() {
      this.setState(3);
      (new Handler()).postDelayed(new Runnable(this) {
         final ArrowRefreshHeader this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.reset();
         }
      }, 200L);
   }

   public boolean releaseAction() {
      this.getVisibleHeight();
      boolean var1;
      if (this.getVisibleHeight() > this.mMeasuredHeight && this.mState < 2) {
         this.setState(2);
         var1 = true;
      } else {
         var1 = false;
      }

      if (this.mState != 2) {
         this.smoothScrollTo(0);
      }

      if (this.mState == 2) {
         this.smoothScrollTo(this.mMeasuredHeight);
      }

      return var1;
   }

   public void reset() {
      this.smoothScrollTo(0);
      (new Handler()).postDelayed(new Runnable(this) {
         final ArrowRefreshHeader this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.setState(0);
         }
      }, 500L);
   }

   public void setArrowImageView(int var1) {
   }

   public void setRefreshHeaderGif(int var1) {
      ImageView var2 = this.loadIv;
      if (var2 != null && var1 != 0) {
         ImageViewKt.showGifImage(var2, var1);
      }

   }

   public void setState(int var1) {
      if (var1 != this.mState) {
         this.mState = var1;
      }
   }

   public void setVisibleHeight(int var1) {
      int var2 = var1;
      if (var1 < 0) {
         var2 = 0;
      }

      LinearLayout.LayoutParams var3 = (LinearLayout.LayoutParams)this.mContainer.getLayoutParams();
      var3.height = var2;
      this.mContainer.setLayoutParams(var3);
   }

   public void setXrRefreshTimeKey(String var1) {
      if (var1 != null) {
         this.customRefreshPsKey = var1;
      }

   }
}
