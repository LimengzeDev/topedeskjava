package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.github.gzuliyujiang.wheelpicker.R;
import com.github.gzuliyujiang.wheelpicker.contract.OnNumberSelectedListener;
import com.github.gzuliyujiang.wheelpicker.contract.OnOptionSelectedListener;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import java.util.ArrayList;
import java.util.List;

public class NumberWheelLayout extends OptionWheelLayout {
   private OnNumberSelectedListener onNumberSelectedListener;

   public NumberWheelLayout(Context var1) {
      super(var1);
   }

   public NumberWheelLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public NumberWheelLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public NumberWheelLayout(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   protected void onAttributeSet(Context var1, TypedArray var2) {
      float var3 = var1.getResources().getDisplayMetrics().density;
      this.setTextSize(var2.getDimensionPixelSize(R.styleable.NumberWheelLayout_wheel_itemTextSize, (int)(var1.getResources().getDisplayMetrics().scaledDensity * 15.0F)));
      this.setVisibleItemCount(var2.getInt(R.styleable.NumberWheelLayout_wheel_visibleItemCount, 5));
      this.setSameWidthEnabled(var2.getBoolean(R.styleable.NumberWheelLayout_wheel_sameWidthEnabled, false));
      this.setMaxWidthText(var2.getString(R.styleable.NumberWheelLayout_wheel_maxWidthText));
      this.setSelectedTextColor(var2.getColor(R.styleable.NumberWheelLayout_wheel_itemTextColorSelected, -16777216));
      this.setTextColor(var2.getColor(R.styleable.NumberWheelLayout_wheel_itemTextColor, -7829368));
      this.setItemSpace(var2.getDimensionPixelSize(R.styleable.NumberWheelLayout_wheel_itemSpace, (int)(20.0F * var3)));
      this.setCyclicEnabled(var2.getBoolean(R.styleable.NumberWheelLayout_wheel_cyclicEnabled, false));
      this.setIndicatorEnabled(var2.getBoolean(R.styleable.NumberWheelLayout_wheel_indicatorEnabled, false));
      this.setIndicatorColor(var2.getColor(R.styleable.NumberWheelLayout_wheel_indicatorColor, -1166541));
      this.setIndicatorSize(var2.getDimension(R.styleable.NumberWheelLayout_wheel_indicatorSize, var3 * 1.0F));
      this.setCurtainEnabled(var2.getBoolean(R.styleable.NumberWheelLayout_wheel_curtainEnabled, false));
      this.setCurtainColor(var2.getColor(R.styleable.NumberWheelLayout_wheel_curtainColor, -1996488705));
      this.setAtmosphericEnabled(var2.getBoolean(R.styleable.NumberWheelLayout_wheel_atmosphericEnabled, false));
      this.setCurvedEnabled(var2.getBoolean(R.styleable.NumberWheelLayout_wheel_curvedEnabled, false));
      this.setCurvedMaxAngle(var2.getInteger(R.styleable.NumberWheelLayout_wheel_curvedMaxAngle, 90));
      this.setTextAlign(var2.getInt(R.styleable.NumberWheelLayout_wheel_itemTextAlign, 0));
      this.getLabelView().setText(var2.getString(R.styleable.NumberWheelLayout_wheel_label));
      var3 = var2.getFloat(R.styleable.NumberWheelLayout_wheel_minNumber, 0.0F);
      float var4 = var2.getFloat(R.styleable.NumberWheelLayout_wheel_maxNumber, 10.0F);
      float var5 = var2.getFloat(R.styleable.NumberWheelLayout_wheel_stepNumber, 1.0F);
      if (var2.getBoolean(R.styleable.NumberWheelLayout_wheel_isDecimal, false)) {
         this.setRange(var3, var4, var5);
      } else {
         this.setRange((int)var3, (int)var4, (int)var5);
      }

   }

   public void onWheelSelected(WheelView var1, int var2) {
      if (this.onNumberSelectedListener != null) {
         Object var3 = this.getWheelView().getItem(var2);
         this.onNumberSelectedListener.onNumberSelected(var2, (Number)var3);
      }

   }

   protected int[] provideStyleableRes() {
      return R.styleable.NumberWheelLayout;
   }

   @Deprecated
   public void setData(List<?> var1) {
      throw new UnsupportedOperationException("Use setRange instead");
   }

   public void setOnNumberSelectedListener(OnNumberSelectedListener var1) {
      this.onNumberSelectedListener = var1;
   }

   @Deprecated
   public void setOnOptionSelectedListener(OnOptionSelectedListener var1) {
      throw new UnsupportedOperationException("Use setOnNumberSelectedListener instead");
   }

   public void setRange(float var1, float var2, float var3) {
      float var4 = Math.min(var1, var2);
      var2 = Math.max(var1, var2);
      ArrayList var5 = new ArrayList((int)((var2 - var4) / var3));

      for(var1 = var4; var1 <= var2; var1 += var3) {
         var5.add(var1);
      }

      super.setData(var5);
   }

   public void setRange(int var1, int var2, int var3) {
      int var4 = Math.min(var1, var2);
      var2 = Math.max(var1, var2);
      ArrayList var5 = new ArrayList((var2 - var4) / var3);

      for(var1 = var4; var1 <= var2; var1 += var3) {
         var5.add(var1);
      }

      super.setData(var5);
   }
}
