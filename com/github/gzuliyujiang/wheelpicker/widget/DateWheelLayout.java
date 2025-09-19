package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.github.gzuliyujiang.wheelpicker.R;
import com.github.gzuliyujiang.wheelpicker.contract.DateFormatter;
import com.github.gzuliyujiang.wheelpicker.contract.OnDateSelectedListener;
import com.github.gzuliyujiang.wheelpicker.entity.DateEntity;
import com.github.gzuliyujiang.wheelpicker.impl.SimpleDateFormatter;
import com.github.gzuliyujiang.wheelview.contract.WheelFormatter;
import com.github.gzuliyujiang.wheelview.widget.NumberWheelView;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import java.util.Arrays;
import java.util.List;

public class DateWheelLayout extends BaseWheelLayout {
   private TextView dayLabelView;
   private NumberWheelView dayWheelView;
   private DateEntity endValue;
   private TextView monthLabelView;
   private NumberWheelView monthWheelView;
   private OnDateSelectedListener onDateSelectedListener;
   private Integer selectedDay;
   private Integer selectedMonth;
   private Integer selectedYear;
   private DateEntity startValue;
   private TextView yearLabelView;
   private NumberWheelView yearWheelView;

   public DateWheelLayout(Context var1) {
      super(var1);
   }

   public DateWheelLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public DateWheelLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public DateWheelLayout(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
   }

   private void changeDay(int var1, int var2) {
      if (var1 == this.startValue.getYear() && var2 == this.startValue.getMonth() && var1 == this.endValue.getYear() && var2 == this.endValue.getMonth()) {
         var1 = this.startValue.getDay();
         var2 = this.endValue.getDay();
      } else if (var1 == this.startValue.getYear() && var2 == this.startValue.getMonth()) {
         int var3 = this.startValue.getDay();
         var2 = this.getTotalDaysInMonth(var1, var2);
         var1 = var3;
      } else {
         if (var1 == this.endValue.getYear() && var2 == this.endValue.getMonth()) {
            var2 = this.endValue.getDay();
         } else {
            var2 = this.getTotalDaysInMonth(var1, var2);
         }

         var1 = 1;
      }

      if (this.selectedDay == null) {
         this.selectedDay = var1;
      }

      this.dayWheelView.setRange(var1, var2, 1);
      this.dayWheelView.setDefaultValue(this.selectedDay);
   }

   private void changeMonth(int var1) {
      int var2 = this.startValue.getYear();
      int var4 = this.endValue.getYear();
      int var3 = 12;
      if (var2 == var4) {
         var2 = Math.min(this.startValue.getMonth(), this.endValue.getMonth());
         var3 = Math.max(this.startValue.getMonth(), this.endValue.getMonth());
      } else if (var1 == this.startValue.getYear()) {
         var2 = this.startValue.getMonth();
      } else {
         if (var1 == this.endValue.getYear()) {
            var3 = this.endValue.getMonth();
         }

         var2 = 1;
      }

      if (this.selectedMonth == null) {
         this.selectedMonth = var2;
      }

      this.monthWheelView.setRange(var2, var3, 1);
      this.monthWheelView.setDefaultValue(this.selectedMonth);
      this.changeDay(var1, this.selectedMonth);
   }

   private void changeYear() {
      int var2 = Math.min(this.startValue.getYear(), this.endValue.getYear());
      int var1 = Math.max(this.startValue.getYear(), this.endValue.getYear());
      if (this.selectedYear == null) {
         this.selectedYear = var2;
      }

      this.yearWheelView.setRange(var2, var1, 1);
      this.yearWheelView.setDefaultValue(this.selectedYear);
      this.changeMonth(this.selectedYear);
   }

   private void dateSelectedCallback() {
      if (this.onDateSelectedListener != null) {
         this.dayWheelView.post(new Runnable(this) {
            final DateWheelLayout this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               this.this$0.onDateSelectedListener.onDateSelected(this.this$0.selectedYear, this.this$0.selectedMonth, this.this$0.selectedDay);
            }
         });
      }
   }

   private int getTotalDaysInMonth(int var1, int var2) {
      boolean var3 = true;
      if (var2 != 1) {
         if (var2 == 2) {
            if (var1 <= 0) {
               return 29;
            }

            boolean var4;
            label37: {
               if (var1 % 4 == 0) {
                  var4 = var3;
                  if (var1 % 100 != 0) {
                     break label37;
                  }
               }

               if (var1 % 400 == 0) {
                  var4 = var3;
               } else {
                  var4 = false;
               }
            }

            if (var4) {
               return 29;
            }

            return 28;
         }

         if (var2 != 3 && var2 != 5 && var2 != 10 && var2 != 12 && var2 != 7 && var2 != 8) {
            return 30;
         }
      }

      return 31;
   }

   public final TextView getDayLabelView() {
      return this.dayLabelView;
   }

   public final NumberWheelView getDayWheelView() {
      return this.dayWheelView;
   }

   public final DateEntity getEndValue() {
      return this.endValue;
   }

   public final TextView getMonthLabelView() {
      return this.monthLabelView;
   }

   public final NumberWheelView getMonthWheelView() {
      return this.monthWheelView;
   }

   public final int getSelectedDay() {
      return (Integer)this.dayWheelView.getCurrentItem();
   }

   public final int getSelectedMonth() {
      return (Integer)this.monthWheelView.getCurrentItem();
   }

   public final int getSelectedYear() {
      return (Integer)this.yearWheelView.getCurrentItem();
   }

   public final DateEntity getStartValue() {
      return this.startValue;
   }

   public final TextView getYearLabelView() {
      return this.yearLabelView;
   }

   public final NumberWheelView getYearWheelView() {
      return this.yearWheelView;
   }

   protected void onAttributeSet(Context var1, TypedArray var2) {
      float var3 = var1.getResources().getDisplayMetrics().density;
      this.setTextSize(var2.getDimensionPixelSize(R.styleable.DateWheelLayout_wheel_itemTextSize, (int)(var1.getResources().getDisplayMetrics().scaledDensity * 15.0F)));
      this.setVisibleItemCount(var2.getInt(R.styleable.DateWheelLayout_wheel_visibleItemCount, 5));
      this.setSameWidthEnabled(var2.getBoolean(R.styleable.DateWheelLayout_wheel_sameWidthEnabled, false));
      this.setMaxWidthText(var2.getString(R.styleable.DateWheelLayout_wheel_maxWidthText));
      this.setSelectedTextColor(var2.getColor(R.styleable.DateWheelLayout_wheel_itemTextColorSelected, -16777216));
      this.setTextColor(var2.getColor(R.styleable.DateWheelLayout_wheel_itemTextColor, -7829368));
      this.setItemSpace(var2.getDimensionPixelSize(R.styleable.DateWheelLayout_wheel_itemSpace, (int)(20.0F * var3)));
      this.setCyclicEnabled(var2.getBoolean(R.styleable.DateWheelLayout_wheel_cyclicEnabled, false));
      this.setIndicatorEnabled(var2.getBoolean(R.styleable.DateWheelLayout_wheel_indicatorEnabled, false));
      this.setIndicatorColor(var2.getColor(R.styleable.DateWheelLayout_wheel_indicatorColor, -1166541));
      this.setIndicatorSize(var2.getDimension(R.styleable.DateWheelLayout_wheel_indicatorSize, var3 * 1.0F));
      this.setCurtainEnabled(var2.getBoolean(R.styleable.DateWheelLayout_wheel_curtainEnabled, false));
      this.setCurtainColor(var2.getColor(R.styleable.DateWheelLayout_wheel_curtainColor, -1996488705));
      this.setAtmosphericEnabled(var2.getBoolean(R.styleable.DateWheelLayout_wheel_atmosphericEnabled, false));
      this.setCurvedEnabled(var2.getBoolean(R.styleable.DateWheelLayout_wheel_curvedEnabled, false));
      this.setCurvedMaxAngle(var2.getInteger(R.styleable.DateWheelLayout_wheel_curvedMaxAngle, 90));
      this.setTextAlign(var2.getInt(R.styleable.DateWheelLayout_wheel_itemTextAlign, 0));
      this.setDateMode(var2.getInt(R.styleable.DateWheelLayout_wheel_dateMode, 0));
      this.setDateLabel(var2.getString(R.styleable.DateWheelLayout_wheel_yearLabel), var2.getString(R.styleable.DateWheelLayout_wheel_monthLabel), var2.getString(R.styleable.DateWheelLayout_wheel_dayLabel));
   }

   protected void onInit(Context var1) {
      this.yearWheelView = (NumberWheelView)this.findViewById(R.id.wheel_picker_date_year_wheel);
      this.monthWheelView = (NumberWheelView)this.findViewById(R.id.wheel_picker_date_month_wheel);
      this.dayWheelView = (NumberWheelView)this.findViewById(R.id.wheel_picker_date_day_wheel);
      this.yearLabelView = (TextView)this.findViewById(R.id.wheel_picker_date_year_label);
      this.monthLabelView = (TextView)this.findViewById(R.id.wheel_picker_date_month_label);
      this.dayLabelView = (TextView)this.findViewById(R.id.wheel_picker_date_day_label);
      this.setDateFormatter(new SimpleDateFormatter());
      this.setRange(DateEntity.today(), DateEntity.yearOnFuture(30));
   }

   public void onWheelSelected(WheelView var1, int var2) {
      int var3 = var1.getId();
      if (var3 == R.id.wheel_picker_date_year_wheel) {
         Integer var4 = (Integer)this.yearWheelView.getItem(var2);
         this.selectedYear = var4;
         this.selectedMonth = null;
         this.selectedDay = null;
         this.changeMonth(var4);
         this.dateSelectedCallback();
      } else if (var3 == R.id.wheel_picker_date_month_wheel) {
         this.selectedMonth = (Integer)this.monthWheelView.getItem(var2);
         this.selectedDay = null;
         this.changeDay(this.selectedYear, this.selectedMonth);
         this.dateSelectedCallback();
      } else {
         if (var3 == R.id.wheel_picker_date_day_wheel) {
            this.selectedDay = (Integer)this.dayWheelView.getItem(var2);
            this.dateSelectedCallback();
         }

      }
   }

   protected int provideLayoutRes() {
      return R.layout.wheel_picker_date;
   }

   protected int[] provideStyleableRes() {
      return R.styleable.DateWheelLayout;
   }

   protected List<WheelView> provideWheelViews() {
      return Arrays.asList(this.yearWheelView, this.monthWheelView, this.dayWheelView);
   }

   public void setDateFormatter(DateFormatter var1) {
      if (var1 != null) {
         this.yearWheelView.setFormatter(new WheelFormatter(this, var1) {
            final DateWheelLayout this$0;
            final DateFormatter val$dateFormatter;

            {
               this.this$0 = var1;
               this.val$dateFormatter = var2;
            }

            public String formatItem(Object var1) {
               return this.val$dateFormatter.formatYear((Integer)var1);
            }
         });
         this.monthWheelView.setFormatter(new WheelFormatter(this, var1) {
            final DateWheelLayout this$0;
            final DateFormatter val$dateFormatter;

            {
               this.this$0 = var1;
               this.val$dateFormatter = var2;
            }

            public String formatItem(Object var1) {
               return this.val$dateFormatter.formatMonth((Integer)var1);
            }
         });
         this.dayWheelView.setFormatter(new WheelFormatter(this, var1) {
            final DateWheelLayout this$0;
            final DateFormatter val$dateFormatter;

            {
               this.this$0 = var1;
               this.val$dateFormatter = var2;
            }

            public String formatItem(Object var1) {
               return this.val$dateFormatter.formatDay((Integer)var1);
            }
         });
      }
   }

   public void setDateLabel(CharSequence var1, CharSequence var2, CharSequence var3) {
      this.yearLabelView.setText(var1);
      this.monthLabelView.setText(var2);
      this.dayLabelView.setText(var3);
   }

   public void setDateMode(int var1) {
      if (var1 == -1) {
         this.yearWheelView.setVisibility(8);
         this.yearLabelView.setVisibility(8);
         this.monthWheelView.setVisibility(8);
         this.monthLabelView.setVisibility(8);
         this.dayWheelView.setVisibility(8);
         this.dayLabelView.setVisibility(8);
      } else if (var1 == 2) {
         this.yearWheelView.setVisibility(8);
         this.yearLabelView.setVisibility(8);
      } else {
         if (var1 == 1) {
            this.dayWheelView.setVisibility(8);
            this.dayLabelView.setVisibility(8);
         }

      }
   }

   public void setDefaultValue(DateEntity var1) {
      if (this.startValue == null) {
         this.startValue = DateEntity.today();
      }

      if (this.endValue == null) {
         this.endValue = DateEntity.yearOnFuture(30);
      }

      this.postDelayed(new Runnable(this, var1) {
         final DateWheelLayout this$0;
         final DateEntity val$defaultValue;

         {
            this.this$0 = var1;
            this.val$defaultValue = var2;
         }

         public void run() {
            DateWheelLayout var1 = this.this$0;
            var1.setRange(var1.startValue, this.this$0.endValue, this.val$defaultValue);
         }
      }, 200L);
   }

   public void setOnDateSelectedListener(OnDateSelectedListener var1) {
      this.onDateSelectedListener = var1;
   }

   public void setRange(DateEntity var1, DateEntity var2) {
      this.setRange(var1, var2, (DateEntity)null);
   }

   public void setRange(DateEntity var1, DateEntity var2, DateEntity var3) {
      this.startValue = var1;
      this.endValue = var2;
      if (var3 != null) {
         this.selectedYear = var3.getYear();
         this.selectedMonth = var3.getMonth();
         this.selectedDay = var3.getDay();
      }

      this.changeYear();
   }
}
