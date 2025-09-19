package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.github.gzuliyujiang.wheelpicker.R;
import com.github.gzuliyujiang.wheelpicker.contract.LinkageProvider;
import com.github.gzuliyujiang.wheelpicker.contract.OnLinkageSelectedListener;
import com.github.gzuliyujiang.wheelview.contract.WheelFormatter;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import java.util.Arrays;
import java.util.List;

public class LinkageWheelLayout extends BaseWheelLayout {
   private LinkageProvider dataProvider;
   private int firstIndex;
   private TextView firstLabelView;
   private Object firstValue;
   private WheelView firstWheelView;
   private OnLinkageSelectedListener onLinkageSelectedListener;
   private int secondIndex;
   private TextView secondLabelView;
   private Object secondValue;
   private WheelView secondWheelView;
   private int thirdIndex;
   private TextView thirdLabelView;
   private Object thirdValue;
   private WheelView thirdWheelView;

   public LinkageWheelLayout(Context var1) {
      super(var1);
   }

   public LinkageWheelLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public LinkageWheelLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public LinkageWheelLayout(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   private void changeFirstData() {
      this.firstWheelView.setData(this.dataProvider.provideFirstData());
      this.firstWheelView.setDefaultPosition(this.firstIndex);
   }

   private void changeSecondData() {
      this.secondWheelView.setData(this.dataProvider.linkageSecondData(this.firstIndex));
      this.secondWheelView.setDefaultPosition(this.secondIndex);
   }

   private void changeThirdData() {
      if (this.dataProvider.thirdLevelVisible()) {
         this.thirdWheelView.setData(this.dataProvider.linkageThirdData(this.firstIndex, this.secondIndex));
         this.thirdWheelView.setDefaultPosition(this.thirdIndex);
      }
   }

   private void selectedCallback() {
      if (this.onLinkageSelectedListener != null) {
         this.thirdWheelView.post(new Runnable(this) {
            final LinkageWheelLayout this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               Object var1 = this.this$0.firstWheelView.getCurrentItem();
               Object var3 = this.this$0.secondWheelView.getCurrentItem();
               Object var2 = this.this$0.thirdWheelView.getCurrentItem();
               this.this$0.onLinkageSelectedListener.onLinkageSelected(var1, var3, var2);
            }
         });
      }
   }

   public final TextView getFirstLabelView() {
      return this.firstLabelView;
   }

   public final WheelView getFirstWheelView() {
      return this.firstWheelView;
   }

   public final TextView getSecondLabelView() {
      return this.secondLabelView;
   }

   public final WheelView getSecondWheelView() {
      return this.secondWheelView;
   }

   public final TextView getThirdLabelView() {
      return this.thirdLabelView;
   }

   public final WheelView getThirdWheelView() {
      return this.thirdWheelView;
   }

   protected void onAttributeSet(Context var1, TypedArray var2) {
      float var3 = var1.getResources().getDisplayMetrics().density;
      this.setTextSize(var2.getDimensionPixelSize(R.styleable.LinkageWheelLayout_wheel_itemTextSize, (int)(var1.getResources().getDisplayMetrics().scaledDensity * 15.0F)));
      this.setVisibleItemCount(var2.getInt(R.styleable.LinkageWheelLayout_wheel_visibleItemCount, 5));
      this.setSameWidthEnabled(var2.getBoolean(R.styleable.LinkageWheelLayout_wheel_sameWidthEnabled, false));
      this.setMaxWidthText(var2.getString(R.styleable.LinkageWheelLayout_wheel_maxWidthText));
      this.setSelectedTextColor(var2.getColor(R.styleable.LinkageWheelLayout_wheel_itemTextColorSelected, -16777216));
      this.setTextColor(var2.getColor(R.styleable.LinkageWheelLayout_wheel_itemTextColor, -7829368));
      this.setItemSpace(var2.getDimensionPixelSize(R.styleable.LinkageWheelLayout_wheel_itemSpace, (int)(20.0F * var3)));
      this.setCyclicEnabled(var2.getBoolean(R.styleable.LinkageWheelLayout_wheel_cyclicEnabled, false));
      this.setIndicatorEnabled(var2.getBoolean(R.styleable.LinkageWheelLayout_wheel_indicatorEnabled, false));
      this.setIndicatorColor(var2.getColor(R.styleable.LinkageWheelLayout_wheel_indicatorColor, -3552823));
      this.setIndicatorSize(var2.getDimension(R.styleable.LinkageWheelLayout_wheel_indicatorSize, var3 * 1.0F));
      this.setCurtainEnabled(var2.getBoolean(R.styleable.LinkageWheelLayout_wheel_curtainEnabled, false));
      this.setCurtainColor(var2.getColor(R.styleable.LinkageWheelLayout_wheel_curtainColor, -1996488705));
      this.setAtmosphericEnabled(var2.getBoolean(R.styleable.LinkageWheelLayout_wheel_atmosphericEnabled, false));
      this.setCurvedEnabled(var2.getBoolean(R.styleable.LinkageWheelLayout_wheel_curvedEnabled, false));
      this.setCurvedMaxAngle(var2.getInteger(R.styleable.LinkageWheelLayout_wheel_curvedMaxAngle, 90));
      this.setTextAlign(var2.getInt(R.styleable.LinkageWheelLayout_wheel_itemTextAlign, 0));
      this.setFirstVisible(var2.getBoolean(R.styleable.LinkageWheelLayout_wheel_firstVisible, true));
      this.setThirdVisible(var2.getBoolean(R.styleable.LinkageWheelLayout_wheel_thirdVisible, true));
      this.setLabel(var2.getString(R.styleable.LinkageWheelLayout_wheel_firstLabel), var2.getString(R.styleable.LinkageWheelLayout_wheel_secondLabel), var2.getString(R.styleable.LinkageWheelLayout_wheel_thirdLabel));
   }

   protected void onInit(Context var1) {
      this.firstWheelView = (WheelView)this.findViewById(R.id.wheel_picker_linkage_first_wheel);
      this.secondWheelView = (WheelView)this.findViewById(R.id.wheel_picker_linkage_second_wheel);
      this.thirdWheelView = (WheelView)this.findViewById(R.id.wheel_picker_linkage_third_wheel);
      this.firstLabelView = (TextView)this.findViewById(R.id.wheel_picker_linkage_first_label);
      this.secondLabelView = (TextView)this.findViewById(R.id.wheel_picker_linkage_second_label);
      this.thirdLabelView = (TextView)this.findViewById(R.id.wheel_picker_linkage_third_label);
   }

   public void onWheelSelected(WheelView var1, int var2) {
      int var3 = var1.getId();
      if (var3 == R.id.wheel_picker_linkage_first_wheel) {
         this.firstIndex = var2;
         this.secondIndex = 0;
         this.thirdIndex = 0;
         this.changeSecondData();
         this.changeThirdData();
         this.selectedCallback();
      } else if (var3 == R.id.wheel_picker_linkage_second_wheel) {
         this.secondIndex = var2;
         this.thirdIndex = 0;
         this.changeThirdData();
         this.selectedCallback();
      } else {
         if (var3 == R.id.wheel_picker_linkage_third_wheel) {
            this.thirdIndex = var2;
            this.selectedCallback();
         }

      }
   }

   protected int provideLayoutRes() {
      return R.layout.wheel_picker_linkage;
   }

   protected int[] provideStyleableRes() {
      return R.styleable.LinkageWheelLayout;
   }

   protected List<WheelView> provideWheelViews() {
      return Arrays.asList(this.firstWheelView, this.secondWheelView, this.thirdWheelView);
   }

   public void setData(LinkageProvider var1) {
      this.dataProvider = var1;
      this.setFirstVisible(var1.firstLevelVisible());
      this.setThirdVisible(var1.thirdLevelVisible());
      int var2 = var1.findFirstIndex(this.firstValue);
      this.firstIndex = var2;
      var2 = var1.findSecondIndex(var2, this.secondValue);
      this.secondIndex = var2;
      this.thirdIndex = var1.findThirdIndex(this.firstIndex, var2, this.thirdValue);
      this.changeFirstData();
      this.changeSecondData();
      this.changeThirdData();
   }

   public void setDefaultValue(Object var1, Object var2, Object var3) {
      this.firstValue = var1;
      this.secondValue = var2;
      this.thirdValue = var3;
   }

   public void setFirstVisible(boolean var1) {
      if (var1) {
         this.firstWheelView.setVisibility(0);
         this.firstLabelView.setVisibility(0);
      } else {
         this.firstWheelView.setVisibility(8);
         this.firstLabelView.setVisibility(8);
      }

   }

   public void setFormatter(WheelFormatter var1, WheelFormatter var2, WheelFormatter var3) {
      this.firstWheelView.setFormatter(var1);
      this.secondWheelView.setFormatter(var2);
      this.thirdWheelView.setFormatter(var3);
   }

   public void setLabel(CharSequence var1, CharSequence var2, CharSequence var3) {
      this.firstLabelView.setText(var1);
      this.secondLabelView.setText(var2);
      this.thirdLabelView.setText(var3);
   }

   public void setOnLinkageSelectedListener(OnLinkageSelectedListener var1) {
      this.onLinkageSelectedListener = var1;
   }

   public void setThirdVisible(boolean var1) {
      if (var1) {
         this.thirdWheelView.setVisibility(0);
         this.thirdLabelView.setVisibility(0);
      } else {
         this.thirdWheelView.setVisibility(8);
         this.thirdLabelView.setVisibility(8);
      }

   }
}
