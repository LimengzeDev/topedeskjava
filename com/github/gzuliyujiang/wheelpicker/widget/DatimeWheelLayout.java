package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.github.gzuliyujiang.wheelpicker.R;
import com.github.gzuliyujiang.wheelpicker.contract.DateFormatter;
import com.github.gzuliyujiang.wheelpicker.contract.OnDatimeSelectedListener;
import com.github.gzuliyujiang.wheelpicker.contract.TimeFormatter;
import com.github.gzuliyujiang.wheelpicker.entity.DatimeEntity;
import com.github.gzuliyujiang.wheelpicker.entity.TimeEntity;
import com.github.gzuliyujiang.wheelpicker.impl.SimpleDateFormatter;
import com.github.gzuliyujiang.wheelpicker.impl.SimpleTimeFormatter;
import com.github.gzuliyujiang.wheelview.widget.NumberWheelView;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import java.util.ArrayList;
import java.util.List;

public class DatimeWheelLayout extends BaseWheelLayout {
   private DateWheelLayout dateWheelLayout;
   private DatimeEntity endValue;
   private OnDatimeSelectedListener onDatimeSelectedListener;
   private DatimeEntity startValue;
   private int timeMode = 1;
   private TimeWheelLayout timeWheelLayout;

   public DatimeWheelLayout(Context var1) {
      super(var1);
   }

   public DatimeWheelLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public DatimeWheelLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public DatimeWheelLayout(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   public final TextView getDayLabelView() {
      return this.dateWheelLayout.getDayLabelView();
   }

   public final NumberWheelView getDayWheelView() {
      return this.dateWheelLayout.getDayWheelView();
   }

   public final DatimeEntity getEndValue() {
      return this.endValue;
   }

   public final TextView getHourLabelView() {
      return this.timeWheelLayout.getHourLabelView();
   }

   public final NumberWheelView getHourWheelView() {
      return this.timeWheelLayout.getHourWheelView();
   }

   public final TextView getMinuteLabelView() {
      return this.timeWheelLayout.getMinuteLabelView();
   }

   public final NumberWheelView getMinuteWheelView() {
      return this.timeWheelLayout.getMinuteWheelView();
   }

   public final TextView getMonthLabelView() {
      return this.dateWheelLayout.getMonthLabelView();
   }

   public final NumberWheelView getMonthWheelView() {
      return this.dateWheelLayout.getMonthWheelView();
   }

   public final TextView getSecondLabelView() {
      return this.timeWheelLayout.getSecondLabelView();
   }

   public final NumberWheelView getSecondWheelView() {
      return this.timeWheelLayout.getSecondWheelView();
   }

   public final int getSelectedDay() {
      return this.dateWheelLayout.getSelectedDay();
   }

   public final int getSelectedHour() {
      return this.timeWheelLayout.getSelectedHour();
   }

   public final int getSelectedMinute() {
      return this.timeWheelLayout.getSelectedMinute();
   }

   public final int getSelectedMonth() {
      return this.dateWheelLayout.getSelectedMonth();
   }

   public final int getSelectedSecond() {
      return this.timeWheelLayout.getSelectedSecond();
   }

   public final int getSelectedYear() {
      return this.dateWheelLayout.getSelectedYear();
   }

   public final DatimeEntity getStartValue() {
      return this.startValue;
   }

   public final TextView getYearLabelView() {
      return this.dateWheelLayout.getYearLabelView();
   }

   public final NumberWheelView getYearWheelView() {
      return this.dateWheelLayout.getYearWheelView();
   }

   protected void onAttributeSet(Context var1, TypedArray var2) {
      float var3 = var1.getResources().getDisplayMetrics().density;
      this.setTextSize(var2.getDimensionPixelSize(R.styleable.DatimeWheelLayout_wheel_itemTextSize, (int)(var1.getResources().getDisplayMetrics().scaledDensity * 15.0F)));
      this.setVisibleItemCount(var2.getInt(R.styleable.DatimeWheelLayout_wheel_visibleItemCount, 5));
      this.setSameWidthEnabled(var2.getBoolean(R.styleable.DatimeWheelLayout_wheel_sameWidthEnabled, false));
      this.setMaxWidthText(var2.getString(R.styleable.DatimeWheelLayout_wheel_maxWidthText));
      this.setSelectedTextColor(var2.getColor(R.styleable.DatimeWheelLayout_wheel_itemTextColorSelected, -16777216));
      this.setTextColor(var2.getColor(R.styleable.DatimeWheelLayout_wheel_itemTextColor, -7829368));
      this.setItemSpace(var2.getDimensionPixelSize(R.styleable.DatimeWheelLayout_wheel_itemSpace, (int)(20.0F * var3)));
      this.setCyclicEnabled(var2.getBoolean(R.styleable.DatimeWheelLayout_wheel_cyclicEnabled, false));
      this.setIndicatorEnabled(var2.getBoolean(R.styleable.DatimeWheelLayout_wheel_indicatorEnabled, false));
      this.setIndicatorColor(var2.getColor(R.styleable.DatimeWheelLayout_wheel_indicatorColor, -1166541));
      this.setIndicatorSize(var2.getDimension(R.styleable.DatimeWheelLayout_wheel_indicatorSize, var3 * 1.0F));
      this.setCurtainEnabled(var2.getBoolean(R.styleable.DatimeWheelLayout_wheel_curtainEnabled, false));
      this.setCurtainColor(var2.getColor(R.styleable.DatimeWheelLayout_wheel_curtainColor, -1996488705));
      this.setAtmosphericEnabled(var2.getBoolean(R.styleable.DatimeWheelLayout_wheel_atmosphericEnabled, false));
      this.setCurvedEnabled(var2.getBoolean(R.styleable.DatimeWheelLayout_wheel_curvedEnabled, false));
      this.setCurvedMaxAngle(var2.getInteger(R.styleable.DatimeWheelLayout_wheel_curvedMaxAngle, 90));
      this.setTextAlign(var2.getInt(R.styleable.DatimeWheelLayout_wheel_itemTextAlign, 0));
      this.setDateMode(var2.getInt(R.styleable.DatimeWheelLayout_wheel_dateMode, 0));
      this.setTimeMode(var2.getInt(R.styleable.DatimeWheelLayout_wheel_timeMode, 0));
      this.setDateLabel(var2.getString(R.styleable.DatimeWheelLayout_wheel_yearLabel), var2.getString(R.styleable.DatimeWheelLayout_wheel_monthLabel), var2.getString(R.styleable.DatimeWheelLayout_wheel_dayLabel));
      this.setTimeLabel(var2.getString(R.styleable.DatimeWheelLayout_wheel_hourLabel), var2.getString(R.styleable.DatimeWheelLayout_wheel_minuteLabel), var2.getString(R.styleable.DatimeWheelLayout_wheel_secondLabel));
   }

   protected void onInit(Context var1) {
      this.dateWheelLayout = (DateWheelLayout)this.findViewById(R.id.wheel_picker_date_wheel);
      this.timeWheelLayout = (TimeWheelLayout)this.findViewById(R.id.wheel_picker_time_wheel);
      this.setDateFormatter(new SimpleDateFormatter());
      this.setTimeFormatter(new SimpleTimeFormatter());
      this.setRange(DatimeEntity.now(), DatimeEntity.yearOnFuture(30));
   }

   public void onWheelSelected(WheelView var1, int var2) {
      this.dateWheelLayout.onWheelSelected(var1, var2);
      this.timeWheelLayout.onWheelSelected(var1, var2);
      if (this.onDatimeSelectedListener != null) {
         this.timeWheelLayout.post(new Runnable(this) {
            final DatimeWheelLayout this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               this.this$0.onDatimeSelectedListener.onDatimeSelected(this.this$0.dateWheelLayout.getSelectedYear(), this.this$0.dateWheelLayout.getSelectedMonth(), this.this$0.dateWheelLayout.getSelectedDay(), this.this$0.timeWheelLayout.getSelectedHour(), this.this$0.timeWheelLayout.getSelectedMinute(), this.this$0.timeWheelLayout.getSelectedSecond());
            }
         });
      }
   }

   protected int provideLayoutRes() {
      return R.layout.wheel_picker_datime;
   }

   protected int[] provideStyleableRes() {
      return R.styleable.DatimeWheelLayout;
   }

   protected List<WheelView> provideWheelViews() {
      ArrayList var1 = new ArrayList();
      var1.addAll(this.dateWheelLayout.provideWheelViews());
      var1.addAll(this.timeWheelLayout.provideWheelViews());
      return var1;
   }

   public void setDateFormatter(DateFormatter var1) {
      this.dateWheelLayout.setDateFormatter(var1);
   }

   public void setDateLabel(CharSequence var1, CharSequence var2, CharSequence var3) {
      this.dateWheelLayout.setDateLabel(var1, var2, var3);
   }

   public void setDateMode(int var1) {
      this.dateWheelLayout.setDateMode(var1);
   }

   public void setDefaultValue(DatimeEntity var1) {
      if (this.startValue == null) {
         this.startValue = DatimeEntity.now();
      }

      if (this.endValue == null) {
         this.endValue = DatimeEntity.yearOnFuture(30);
      }

      this.postDelayed(new Runnable(this, var1) {
         final DatimeWheelLayout this$0;
         final DatimeEntity val$defaultValue;

         {
            this.this$0 = var1;
            this.val$defaultValue = var2;
         }

         public void run() {
            DatimeWheelLayout var1 = this.this$0;
            var1.setRange(var1.startValue, this.this$0.endValue, this.val$defaultValue);
         }
      }, 200L);
   }

   public void setOnDatimeSelectedListener(OnDatimeSelectedListener var1) {
      this.onDatimeSelectedListener = var1;
   }

   public void setRange(DatimeEntity var1, DatimeEntity var2) {
      this.setRange(var1, var2, (DatimeEntity)null);
   }

   public void setRange(DatimeEntity var1, DatimeEntity var2, DatimeEntity var3) {
      DatimeEntity var5 = var3;
      if (var3 == null) {
         var5 = var1;
      }

      this.dateWheelLayout.setRange(var1.getDate(), var2.getDate(), var5.getDate());
      TimeEntity var6 = TimeEntity.target(0, 0, 0);
      int var4 = this.timeMode;
      byte var8;
      if (var4 != 2 && var4 != 3) {
         var8 = 23;
      } else {
         var8 = 12;
      }

      TimeEntity var7 = TimeEntity.target(var8, 59, 59);
      this.timeWheelLayout.setRange(var6, var7, var5.getTime());
      this.startValue = var1;
      this.endValue = var2;
   }

   public void setTimeFormatter(TimeFormatter var1) {
      this.timeWheelLayout.setTimeFormatter(var1);
   }

   public void setTimeLabel(CharSequence var1, CharSequence var2, CharSequence var3) {
      this.timeWheelLayout.setTimeLabel(var1, var2, var3);
   }

   public void setTimeMode(int var1) {
      this.timeWheelLayout.setTimeMode(var1);
      this.timeMode = var1;
   }
}
