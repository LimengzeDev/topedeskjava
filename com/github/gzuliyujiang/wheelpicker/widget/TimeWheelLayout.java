package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.github.gzuliyujiang.wheelpicker.R;
import com.github.gzuliyujiang.wheelpicker.contract.OnTimeSelectedListener;
import com.github.gzuliyujiang.wheelpicker.contract.TimeFormatter;
import com.github.gzuliyujiang.wheelpicker.entity.TimeEntity;
import com.github.gzuliyujiang.wheelpicker.impl.SimpleTimeFormatter;
import com.github.gzuliyujiang.wheelview.contract.WheelFormatter;
import com.github.gzuliyujiang.wheelview.widget.NumberWheelView;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import java.util.Arrays;
import java.util.List;

public class TimeWheelLayout extends BaseWheelLayout {
   private TimeEntity endValue;
   private TextView hourLabelView;
   private NumberWheelView hourWheelView;
   private TextView minuteLabelView;
   private NumberWheelView minuteWheelView;
   private OnTimeSelectedListener onTimeSelectedListener;
   private TextView secondLabelView;
   private NumberWheelView secondWheelView;
   private Integer selectedHour;
   private Integer selectedMinute;
   private Integer selectedSecond;
   private TimeEntity startValue;
   private int timeMode = 1;

   public TimeWheelLayout(Context var1) {
      super(var1);
   }

   public TimeWheelLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public TimeWheelLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public TimeWheelLayout(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   private void changeHour() {
      int var1 = this.timeMode;
      byte var4;
      if (var1 != 2 && var1 != 3) {
         var4 = 23;
      } else {
         var4 = 12;
      }

      int var2 = Math.min(this.startValue.getHour(), this.endValue.getHour());
      int var3 = Math.max(this.startValue.getHour(), this.endValue.getHour());
      var2 = Math.min(var4, var2);
      var1 = Math.min(var4, var3);
      if (this.selectedHour == null) {
         this.selectedHour = var2;
      }

      this.hourWheelView.setRange(var2, var1, 1);
      this.hourWheelView.setDefaultValue(this.selectedHour);
      this.changeMinute(this.selectedHour);
   }

   private void changeMinute(int var1) {
      int var2 = this.startValue.getHour();
      byte var4 = 0;
      int var3 = 59;
      if (var1 == var2 && var1 == this.endValue.getHour()) {
         var2 = this.startValue.getMinute();
         var3 = this.endValue.getMinute();
      } else if (var1 == this.startValue.getHour()) {
         var2 = this.startValue.getMinute();
      } else {
         var2 = var4;
         if (var1 == this.endValue.getHour()) {
            var3 = this.endValue.getMinute();
            var2 = var4;
         }
      }

      if (this.selectedMinute == null) {
         this.selectedMinute = var2;
      }

      this.minuteWheelView.setRange(var2, var3, 1);
      this.minuteWheelView.setDefaultValue(this.selectedMinute);
      this.changeSecond();
   }

   private void changeSecond() {
      if (this.selectedSecond == null) {
         this.selectedSecond = 0;
      }

      this.secondWheelView.setRange(0, 59, 1);
      this.secondWheelView.setDefaultValue(this.selectedSecond);
   }

   private void timeSelectedCallback() {
      if (this.onTimeSelectedListener != null) {
         this.secondWheelView.post(new Runnable(this) {
            final TimeWheelLayout this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               this.this$0.onTimeSelectedListener.onTimeSelected(this.this$0.selectedHour, this.this$0.selectedMinute, this.this$0.selectedSecond);
            }
         });
      }
   }

   public final TimeEntity getEndValue() {
      return this.endValue;
   }

   public final TextView getHourLabelView() {
      return this.hourLabelView;
   }

   public final NumberWheelView getHourWheelView() {
      return this.hourWheelView;
   }

   public final TextView getMinuteLabelView() {
      return this.minuteLabelView;
   }

   public final NumberWheelView getMinuteWheelView() {
      return this.minuteWheelView;
   }

   public final TextView getSecondLabelView() {
      return this.secondLabelView;
   }

   public final NumberWheelView getSecondWheelView() {
      return this.secondWheelView;
   }

   public final int getSelectedHour() {
      return (Integer)this.hourWheelView.getCurrentItem();
   }

   public final int getSelectedMinute() {
      return (Integer)this.minuteWheelView.getCurrentItem();
   }

   public final int getSelectedSecond() {
      return (Integer)this.secondWheelView.getCurrentItem();
   }

   public final TimeEntity getStartValue() {
      return this.startValue;
   }

   protected void onAttributeSet(Context var1, TypedArray var2) {
      float var3 = var1.getResources().getDisplayMetrics().density;
      this.setTextSize(var2.getDimensionPixelSize(R.styleable.TimeWheelLayout_wheel_itemTextSize, (int)(var1.getResources().getDisplayMetrics().scaledDensity * 15.0F)));
      this.setVisibleItemCount(var2.getInt(R.styleable.TimeWheelLayout_wheel_visibleItemCount, 5));
      this.setSameWidthEnabled(var2.getBoolean(R.styleable.TimeWheelLayout_wheel_sameWidthEnabled, false));
      this.setMaxWidthText(var2.getString(R.styleable.TimeWheelLayout_wheel_maxWidthText));
      this.setSelectedTextColor(var2.getColor(R.styleable.TimeWheelLayout_wheel_itemTextColorSelected, -16777216));
      this.setTextColor(var2.getColor(R.styleable.TimeWheelLayout_wheel_itemTextColor, -7829368));
      this.setItemSpace(var2.getDimensionPixelSize(R.styleable.TimeWheelLayout_wheel_itemSpace, (int)(20.0F * var3)));
      this.setCyclicEnabled(var2.getBoolean(R.styleable.TimeWheelLayout_wheel_cyclicEnabled, false));
      this.setIndicatorEnabled(var2.getBoolean(R.styleable.TimeWheelLayout_wheel_indicatorEnabled, false));
      this.setIndicatorColor(var2.getColor(R.styleable.TimeWheelLayout_wheel_indicatorColor, -1166541));
      this.setIndicatorSize(var2.getDimension(R.styleable.TimeWheelLayout_wheel_indicatorSize, var3 * 1.0F));
      this.setCurtainEnabled(var2.getBoolean(R.styleable.TimeWheelLayout_wheel_curtainEnabled, false));
      this.setCurtainColor(var2.getColor(R.styleable.TimeWheelLayout_wheel_curtainColor, -1996488705));
      this.setAtmosphericEnabled(var2.getBoolean(R.styleable.TimeWheelLayout_wheel_atmosphericEnabled, false));
      this.setCurvedEnabled(var2.getBoolean(R.styleable.TimeWheelLayout_wheel_curvedEnabled, false));
      this.setCurvedMaxAngle(var2.getInteger(R.styleable.TimeWheelLayout_wheel_curvedMaxAngle, 90));
      this.setTextAlign(var2.getInt(R.styleable.TimeWheelLayout_wheel_itemTextAlign, 0));
      this.setTimeMode(var2.getInt(R.styleable.TimeWheelLayout_wheel_timeMode, 0));
      this.setTimeLabel(var2.getString(R.styleable.TimeWheelLayout_wheel_hourLabel), var2.getString(R.styleable.TimeWheelLayout_wheel_minuteLabel), var2.getString(R.styleable.TimeWheelLayout_wheel_secondLabel));
   }

   protected void onInit(Context var1) {
      this.hourWheelView = (NumberWheelView)this.findViewById(R.id.wheel_picker_time_hour_wheel);
      this.minuteWheelView = (NumberWheelView)this.findViewById(R.id.wheel_picker_time_minute_wheel);
      this.secondWheelView = (NumberWheelView)this.findViewById(R.id.wheel_picker_time_second_wheel);
      this.hourLabelView = (TextView)this.findViewById(R.id.wheel_picker_time_hour_label);
      this.minuteLabelView = (TextView)this.findViewById(R.id.wheel_picker_time_minute_label);
      this.secondLabelView = (TextView)this.findViewById(R.id.wheel_picker_time_second_label);
      this.setTimeFormatter(new SimpleTimeFormatter());
      this.setRange(TimeEntity.now(), TimeEntity.hourOnFuture(12));
   }

   public void onWheelSelected(WheelView var1, int var2) {
      int var3 = var1.getId();
      if (var3 == R.id.wheel_picker_time_hour_wheel) {
         Integer var4 = (Integer)this.hourWheelView.getItem(var2);
         this.selectedHour = var4;
         this.selectedMinute = null;
         this.selectedSecond = null;
         this.changeMinute(var4);
         this.timeSelectedCallback();
      } else if (var3 == R.id.wheel_picker_time_minute_wheel) {
         this.selectedMinute = (Integer)this.minuteWheelView.getItem(var2);
         this.selectedSecond = null;
         this.changeSecond();
         this.timeSelectedCallback();
      } else {
         if (var3 == R.id.wheel_picker_time_second_wheel) {
            this.selectedSecond = (Integer)this.secondWheelView.getItem(var2);
            this.timeSelectedCallback();
         }

      }
   }

   protected int provideLayoutRes() {
      return R.layout.wheel_picker_time;
   }

   protected int[] provideStyleableRes() {
      return R.styleable.TimeWheelLayout;
   }

   protected List<WheelView> provideWheelViews() {
      return Arrays.asList(this.hourWheelView, this.minuteWheelView, this.secondWheelView);
   }

   public void setDefaultValue(TimeEntity var1) {
      if (this.startValue == null) {
         this.startValue = TimeEntity.now();
      }

      if (this.endValue == null) {
         this.endValue = TimeEntity.hourOnFuture(12);
      }

      this.postDelayed(new Runnable(this, var1) {
         final TimeWheelLayout this$0;
         final TimeEntity val$defaultValue;

         {
            this.this$0 = var1;
            this.val$defaultValue = var2;
         }

         public void run() {
            TimeWheelLayout var1 = this.this$0;
            var1.setRange(var1.startValue, this.this$0.endValue, this.val$defaultValue);
         }
      }, 200L);
   }

   public void setOnTimeSelectedListener(OnTimeSelectedListener var1) {
      this.onTimeSelectedListener = var1;
   }

   public void setRange(TimeEntity var1, TimeEntity var2) {
      this.setRange(var1, var2, (TimeEntity)null);
   }

   public void setRange(TimeEntity var1, TimeEntity var2, TimeEntity var3) {
      this.startValue = var1;
      this.endValue = var2;
      if (var3 != null) {
         this.selectedHour = var3.getHour();
         this.selectedMinute = var3.getMinute();
         this.selectedSecond = var3.getSecond();
      }

      this.changeHour();
   }

   public void setTimeFormatter(TimeFormatter var1) {
      if (var1 != null) {
         this.hourWheelView.setFormatter(new WheelFormatter(this, var1) {
            final TimeWheelLayout this$0;
            final TimeFormatter val$timeFormatter;

            {
               this.this$0 = var1;
               this.val$timeFormatter = var2;
            }

            public String formatItem(Object var1) {
               return this.val$timeFormatter.formatHour((Integer)var1);
            }
         });
         this.minuteWheelView.setFormatter(new WheelFormatter(this, var1) {
            final TimeWheelLayout this$0;
            final TimeFormatter val$timeFormatter;

            {
               this.this$0 = var1;
               this.val$timeFormatter = var2;
            }

            public String formatItem(Object var1) {
               return this.val$timeFormatter.formatMinute((Integer)var1);
            }
         });
         this.secondWheelView.setFormatter(new WheelFormatter(this, var1) {
            final TimeWheelLayout this$0;
            final TimeFormatter val$timeFormatter;

            {
               this.this$0 = var1;
               this.val$timeFormatter = var2;
            }

            public String formatItem(Object var1) {
               return this.val$timeFormatter.formatSecond((Integer)var1);
            }
         });
      }
   }

   public void setTimeLabel(CharSequence var1, CharSequence var2, CharSequence var3) {
      this.hourLabelView.setText(var1);
      this.minuteLabelView.setText(var2);
      this.secondLabelView.setText(var3);
   }

   public void setTimeMode(int var1) {
      if (var1 == -1) {
         this.hourWheelView.setVisibility(8);
         this.hourLabelView.setVisibility(8);
         this.minuteWheelView.setVisibility(8);
         this.minuteLabelView.setVisibility(8);
         this.secondWheelView.setVisibility(8);
         this.secondLabelView.setVisibility(8);
         this.timeMode = var1;
      } else {
         if (var1 == 0 || var1 == 2) {
            this.secondWheelView.setVisibility(8);
            this.secondLabelView.setVisibility(8);
         }

         this.timeMode = var1;
      }
   }
}
