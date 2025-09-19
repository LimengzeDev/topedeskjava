package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.github.gzuliyujiang.wheelpicker.R;
import com.github.gzuliyujiang.wheelview.contract.OnWheelChangedListener;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class BaseWheelLayout extends LinearLayout implements OnWheelChangedListener {
   private AttributeSet attrs;
   private final List<WheelView> wheelViews = new ArrayList();

   public BaseWheelLayout(Context var1) {
      super(var1);
      this.init(var1, (AttributeSet)null);
   }

   public BaseWheelLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init(var1, var2);
      TypedArray var3 = var1.obtainStyledAttributes(var2, this.provideStyleableRes(), R.attr.WheelStyle, R.style.WheelDefault);
      this.onAttributeSet(var1, var3);
      var3.recycle();
   }

   public BaseWheelLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init(var1, var2);
      TypedArray var4 = var1.obtainStyledAttributes(var2, this.provideStyleableRes(), var3, R.style.WheelDefault);
      this.onAttributeSet(var1, var4);
      var4.recycle();
   }

   public BaseWheelLayout(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3);
      this.init(var1, var2);
      TypedArray var5 = var1.obtainStyledAttributes(var2, this.provideStyleableRes(), var3, var4);
      this.onAttributeSet(var1, var5);
      var5.recycle();
   }

   private void init(Context var1, AttributeSet var2) {
      this.attrs = var2;
      this.setOrientation(1);
      inflate(var1, this.provideLayoutRes(), this);
      this.onInit(var1);
      this.wheelViews.addAll(this.provideWheelViews());
      Iterator var3 = this.wheelViews.iterator();

      while(var3.hasNext()) {
         ((WheelView)var3.next()).setOnWheelChangedListener(this);
      }

   }

   protected void onAttributeSet(Context var1, TypedArray var2) {
   }

   protected void onInit(Context var1) {
   }

   public void onWheelLoopFinished(WheelView var1) {
   }

   public void onWheelScrollStateChanged(WheelView var1, int var2) {
   }

   public void onWheelScrolled(WheelView var1, int var2) {
   }

   protected abstract int provideLayoutRes();

   protected abstract int[] provideStyleableRes();

   protected abstract List<WheelView> provideWheelViews();

   public void setAtmosphericEnabled(boolean var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setAtmosphericEnabled(var1);
      }

   }

   public void setCurtainColor(int var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setCurtainColor(var1);
      }

   }

   public void setCurtainEnabled(boolean var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setCurtainEnabled(var1);
      }

   }

   public void setCurvedEnabled(boolean var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setCurvedEnabled(var1);
      }

   }

   public void setCurvedMaxAngle(int var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setCurvedMaxAngle(var1);
      }

   }

   public void setCyclicEnabled(boolean var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setCyclicEnabled(var1);
      }

   }

   public void setDefaultItemPosition(int var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setDefaultPosition(var1);
      }

   }

   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setEnabled(var1);
      }

   }

   public void setIndicatorColor(int var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setIndicatorColor(var1);
      }

   }

   public void setIndicatorEnabled(boolean var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setIndicatorEnabled(var1);
      }

   }

   public void setIndicatorSize(float var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setIndicatorSize(var1);
      }

   }

   public void setItemSpace(int var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setItemSpace(var1);
      }

   }

   public void setMaxWidthText(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         Iterator var2 = this.wheelViews.iterator();

         while(var2.hasNext()) {
            ((WheelView)var2.next()).setMaxWidthText(var1);
         }

      }
   }

   public void setSameWidthEnabled(boolean var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setSameWidthEnabled(var1);
      }

   }

   public void setSelectedTextColor(int var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setSelectedTextColor(var1);
      }

   }

   public void setStyle(int var1) {
      if (this.attrs != null) {
         TypedArray var3 = this.getContext().obtainStyledAttributes(this.attrs, this.provideStyleableRes(), R.attr.WheelStyle, var1);
         this.onAttributeSet(this.getContext(), var3);
         var3.recycle();
         this.requestLayout();
         this.postInvalidate();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Please use ");
         var2.append(this.getClass().getSimpleName());
         var2.append(" in xml");
         throw new RuntimeException(var2.toString());
      }
   }

   public void setTextAlign(int var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setTextAlign(var1);
      }

   }

   public void setTextColor(int var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setTextColor(var1);
      }

   }

   public void setTextSize(int var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setTextSize(var1);
      }

   }

   public void setVisibleItemCount(int var1) {
      Iterator var2 = this.wheelViews.iterator();

      while(var2.hasNext()) {
         ((WheelView)var2.next()).setVisibleItemCount(var1);
      }

   }
}
