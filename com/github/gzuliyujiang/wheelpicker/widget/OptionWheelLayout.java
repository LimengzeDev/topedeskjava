package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.github.gzuliyujiang.wheelpicker.R;
import com.github.gzuliyujiang.wheelpicker.contract.OnOptionSelectedListener;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import java.util.Collections;
import java.util.List;

public class OptionWheelLayout extends BaseWheelLayout {
   private TextView labelView;
   private OnOptionSelectedListener onOptionSelectedListener;
   private WheelView wheelView;

   public OptionWheelLayout(Context var1) {
      super(var1);
   }

   public OptionWheelLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public OptionWheelLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public OptionWheelLayout(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public final TextView getLabelView() {
      return this.labelView;
   }

   public final WheelView getWheelView() {
      return this.wheelView;
   }

   protected void onAttributeSet(Context var1, TypedArray var2) {
      float var3 = var1.getResources().getDisplayMetrics().density;
      this.setTextSize(var2.getDimensionPixelSize(R.styleable.OptionWheelLayout_wheel_itemTextSize, (int)(var1.getResources().getDisplayMetrics().scaledDensity * 15.0F)));
      this.setVisibleItemCount(var2.getInt(R.styleable.OptionWheelLayout_wheel_visibleItemCount, 5));
      this.setSameWidthEnabled(var2.getBoolean(R.styleable.OptionWheelLayout_wheel_sameWidthEnabled, false));
      this.setMaxWidthText(var2.getString(R.styleable.OptionWheelLayout_wheel_maxWidthText));
      this.setSelectedTextColor(var2.getColor(R.styleable.OptionWheelLayout_wheel_itemTextColorSelected, -16777216));
      this.setTextColor(var2.getColor(R.styleable.OptionWheelLayout_wheel_itemTextColor, -7829368));
      this.setItemSpace(var2.getDimensionPixelSize(R.styleable.OptionWheelLayout_wheel_itemSpace, (int)(20.0F * var3)));
      this.setCyclicEnabled(var2.getBoolean(R.styleable.OptionWheelLayout_wheel_cyclicEnabled, false));
      this.setIndicatorEnabled(var2.getBoolean(R.styleable.OptionWheelLayout_wheel_indicatorEnabled, false));
      this.setIndicatorColor(var2.getColor(R.styleable.OptionWheelLayout_wheel_indicatorColor, -1166541));
      this.setIndicatorSize(var2.getDimension(R.styleable.OptionWheelLayout_wheel_indicatorSize, var3 * 1.0F));
      this.setCurtainEnabled(var2.getBoolean(R.styleable.OptionWheelLayout_wheel_curtainEnabled, false));
      this.setCurtainColor(var2.getColor(R.styleable.OptionWheelLayout_wheel_curtainColor, -1996488705));
      this.setAtmosphericEnabled(var2.getBoolean(R.styleable.OptionWheelLayout_wheel_atmosphericEnabled, false));
      this.setCurvedEnabled(var2.getBoolean(R.styleable.OptionWheelLayout_wheel_curvedEnabled, false));
      this.setCurvedMaxAngle(var2.getInteger(R.styleable.OptionWheelLayout_wheel_curvedMaxAngle, 90));
      this.setTextAlign(var2.getInt(R.styleable.OptionWheelLayout_wheel_itemTextAlign, 0));
      this.labelView.setText(var2.getString(R.styleable.OptionWheelLayout_wheel_label));
   }

   protected void onInit(Context var1) {
      this.wheelView = (WheelView)this.findViewById(R.id.wheel_picker_option_wheel);
      this.labelView = (TextView)this.findViewById(R.id.wheel_picker_option_label);
   }

   public void onWheelSelected(WheelView var1, int var2) {
      OnOptionSelectedListener var3 = this.onOptionSelectedListener;
      if (var3 != null) {
         var3.onOptionSelected(var2, this.wheelView.getItem(var2));
      }

   }

   protected int provideLayoutRes() {
      return R.layout.wheel_picker_option;
   }

   protected int[] provideStyleableRes() {
      return R.styleable.OptionWheelLayout;
   }

   protected List<WheelView> provideWheelViews() {
      return Collections.singletonList(this.wheelView);
   }

   public void setData(List<?> var1) {
      this.wheelView.setData(var1);
   }

   public void setDefaultPosition(int var1) {
      this.wheelView.setDefaultPosition(var1);
   }

   public void setDefaultValue(Object var1) {
      this.wheelView.setDefaultValue(var1);
   }

   public void setOnOptionSelectedListener(OnOptionSelectedListener var1) {
      this.onOptionSelectedListener = var1;
   }
}
