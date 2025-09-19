package com.bigkoo.pickerview.view;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bigkoo.pickerview.configure.PickerOptions;
import com.bigkoo.pickerview.listener.ISelectTimeCallback;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.view.R.id;
import com.tpln.view.R.layout;
import com.tpln.view.R.string;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;

public class TimePickerView extends BasePickerView implements View.OnClickListener {
   private static final String TAG_CANCEL = "cancel";
   private static final String TAG_SUBMIT = "submit";
   private WheelTime wheelTime;

   public TimePickerView(PickerOptions var1) {
      super(var1.context);
      this.mPickerOptions = var1;
      this.initView(var1.context);
   }

   private void initDefaultSelectedDate() {
      if (this.mPickerOptions.startDate != null && this.mPickerOptions.endDate != null) {
         if (this.mPickerOptions.date == null || this.mPickerOptions.date.getTimeInMillis() < this.mPickerOptions.startDate.getTimeInMillis() || this.mPickerOptions.date.getTimeInMillis() > this.mPickerOptions.endDate.getTimeInMillis()) {
            this.mPickerOptions.date = this.mPickerOptions.startDate;
         }
      } else if (this.mPickerOptions.startDate != null) {
         this.mPickerOptions.date = this.mPickerOptions.startDate;
      } else if (this.mPickerOptions.endDate != null) {
         this.mPickerOptions.date = this.mPickerOptions.endDate;
      }

   }

   private void initView(Context var1) {
      this.setDialogOutSideCancelable();
      this.initViews();
      this.initAnim();
      if (this.mPickerOptions.customListener == null) {
         LayoutInflater.from(var1).inflate(layout.pickerview_time, this.contentContainer);
         TextView var4 = (TextView)this.findViewById(id.tvTitle);
         RelativeLayout var3 = (RelativeLayout)this.findViewById(id.rv_topbar);
         Button var5 = (Button)this.findViewById(id.btnSubmit);
         Button var6 = (Button)this.findViewById(id.btnCancel);
         var5.setTag("submit");
         var6.setTag("cancel");
         var5.setOnClickListener(this);
         var6.setOnClickListener(this);
         String var2;
         if (TextUtils.isEmpty(this.mPickerOptions.textContentConfirm)) {
            var2 = var1.getResources().getString(string.pickerview_submit);
         } else {
            var2 = this.mPickerOptions.textContentConfirm;
         }

         var5.setText(var2);
         String var7;
         if (TextUtils.isEmpty(this.mPickerOptions.textContentCancel)) {
            var7 = var1.getResources().getString(string.pickerview_cancel);
         } else {
            var7 = this.mPickerOptions.textContentCancel;
         }

         var6.setText(var7);
         if (TextUtils.isEmpty(this.mPickerOptions.textContentTitle)) {
            var7 = "";
         } else {
            var7 = this.mPickerOptions.textContentTitle;
         }

         var4.setText(var7);
         var5.setTextColor(this.mPickerOptions.textColorConfirm);
         var6.setTextColor(this.mPickerOptions.textColorCancel);
         var4.setTextColor(this.mPickerOptions.textColorTitle);
         var3.setBackgroundColor(this.mPickerOptions.bgColorTitle);
         var5.setTextSize((float)this.mPickerOptions.textSizeSubmitCancel);
         var6.setTextSize((float)this.mPickerOptions.textSizeSubmitCancel);
         var4.setTextSize((float)this.mPickerOptions.textSizeTitle);
      } else {
         this.mPickerOptions.customListener.customLayout(LayoutInflater.from(var1).inflate(this.mPickerOptions.layoutRes, this.contentContainer));
      }

      LinearLayout var8 = (LinearLayout)this.findViewById(id.timepicker);
      var8.setBackgroundColor(this.mPickerOptions.bgColorWheel);
      this.initWheelTime(var8);
   }

   private void initWheelTime(LinearLayout var1) {
      this.wheelTime = new WheelTime(var1, this.mPickerOptions.isInternational, this.mPickerOptions.type, this.mPickerOptions.textGravity, this.mPickerOptions.textSizeContent);
      if (this.mPickerOptions.timeSelectChangeListener != null) {
         this.wheelTime.setSelectChangeCallback(new ISelectTimeCallback(this) {
            final TimePickerView this$0;

            {
               this.this$0 = var1;
            }

            public void onTimeSelectChanged() {
               try {
                  Date var1 = WheelTime.dateFormat.parse(this.this$0.wheelTime.getTime());
                  this.this$0.mPickerOptions.timeSelectChangeListener.onTimeSelectChanged(var1);
               } catch (ParseException var2) {
                  var2.printStackTrace();
               }

            }
         });
      }

      this.wheelTime.setLunarMode(this.mPickerOptions.isLunarCalendar);
      if (this.mPickerOptions.startYear != 0 && this.mPickerOptions.endYear != 0 && this.mPickerOptions.startYear <= this.mPickerOptions.endYear) {
         this.setRange();
      }

      if (this.mPickerOptions.startDate != null && this.mPickerOptions.endDate != null) {
         if (this.mPickerOptions.startDate.getTimeInMillis() > this.mPickerOptions.endDate.getTimeInMillis()) {
            throw new IllegalArgumentException("startDate can't be later than endDate");
         }

         this.setRangDate();
      } else if (this.mPickerOptions.startDate != null) {
         if (this.mPickerOptions.startDate.get(1) < 1900) {
            throw new IllegalArgumentException("The startDate can not as early as 1900");
         }

         this.setRangDate();
      } else if (this.mPickerOptions.endDate != null) {
         if (this.mPickerOptions.endDate.get(1) > 2100) {
            throw new IllegalArgumentException("The endDate should not be later than 2100");
         }

         this.setRangDate();
      } else {
         this.setRangDate();
      }

      this.setTime();
      this.wheelTime.setLabels(this.mPickerOptions.label_year, this.mPickerOptions.label_month, this.mPickerOptions.label_day, this.mPickerOptions.label_hours, this.mPickerOptions.label_minutes, this.mPickerOptions.label_seconds);
      this.wheelTime.setTextXOffset(this.mPickerOptions.x_offset_year, this.mPickerOptions.x_offset_month, this.mPickerOptions.x_offset_day, this.mPickerOptions.x_offset_hours, this.mPickerOptions.x_offset_minutes, this.mPickerOptions.x_offset_seconds);
      this.wheelTime.setItemsVisible(this.mPickerOptions.itemsVisibleCount);
      this.wheelTime.setAlphaGradient(this.mPickerOptions.isAlphaGradient);
      this.setOutSideCancelable(this.mPickerOptions.cancelable);
      this.wheelTime.setCyclic(this.mPickerOptions.cyclic);
      this.wheelTime.setDividerColor(this.mPickerOptions.dividerColor);
      this.wheelTime.setDividerType(this.mPickerOptions.dividerType);
      this.wheelTime.setLineSpacingMultiplier(this.mPickerOptions.lineSpacingMultiplier);
      this.wheelTime.setTextColorOut(this.mPickerOptions.textColorOut);
      this.wheelTime.setTextColorCenter(this.mPickerOptions.textColorCenter);
      this.wheelTime.isCenterLabel(this.mPickerOptions.isCenterLabel);
   }

   private void setRangDate() {
      this.wheelTime.setRangDate(this.mPickerOptions.startDate, this.mPickerOptions.endDate);
      this.initDefaultSelectedDate();
   }

   private void setRange() {
      this.wheelTime.setStartYear(this.mPickerOptions.startYear);
      this.wheelTime.setEndYear(this.mPickerOptions.endYear);
   }

   private void setTime() {
      Calendar var7 = Calendar.getInstance();
      int var1;
      int var2;
      int var3;
      int var4;
      int var5;
      int var6;
      if (this.mPickerOptions.date == null) {
         var7.setTimeInMillis(System.currentTimeMillis());
         var1 = var7.get(1);
         var3 = var7.get(2);
         var6 = var7.get(5);
         var4 = var7.get(11);
         var2 = var7.get(12);
         var5 = var7.get(13);
      } else {
         var1 = this.mPickerOptions.date.get(1);
         var3 = this.mPickerOptions.date.get(2);
         var6 = this.mPickerOptions.date.get(5);
         var4 = this.mPickerOptions.date.get(11);
         var2 = this.mPickerOptions.date.get(12);
         var5 = this.mPickerOptions.date.get(13);
      }

      this.wheelTime.setPicker(var1, var3, var6, var4, var2, var5);
   }

   public boolean isDialog() {
      return this.mPickerOptions.isDialog;
   }

   public boolean isLunarCalendar() {
      return this.wheelTime.isLunarMode();
   }

   public void onClick(View var1) {
      String var2 = (String)var1.getTag();
      if (var2.equals("submit")) {
         this.returnData();
      } else if (var2.equals("cancel") && this.mPickerOptions.cancelListener != null) {
         this.mPickerOptions.cancelListener.onClick(var1);
      }

      this.dismiss();
      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   public void returnData() {
      if (this.mPickerOptions.timeSelectListener != null) {
         try {
            Date var1 = WheelTime.dateFormat.parse(this.wheelTime.getTime());
            this.mPickerOptions.timeSelectListener.onTimeSelect(var1, this.clickView);
         } catch (ParseException var2) {
            var2.printStackTrace();
         }
      }

   }

   public void setDate(Calendar var1) {
      this.mPickerOptions.date = var1;
      this.setTime();
   }

   public void setLunarCalendar(boolean var1) {
      try {
         Calendar var8 = Calendar.getInstance();
         var8.setTime(WheelTime.dateFormat.parse(this.wheelTime.getTime()));
         int var4 = var8.get(1);
         int var2 = var8.get(2);
         int var5 = var8.get(5);
         int var6 = var8.get(11);
         int var7 = var8.get(12);
         int var3 = var8.get(13);
         this.wheelTime.setLunarMode(var1);
         this.wheelTime.setLabels(this.mPickerOptions.label_year, this.mPickerOptions.label_month, this.mPickerOptions.label_day, this.mPickerOptions.label_hours, this.mPickerOptions.label_minutes, this.mPickerOptions.label_seconds);
         this.wheelTime.setPicker(var4, var2, var5, var6, var7, var3);
      } catch (ParseException var9) {
         var9.printStackTrace();
      }

   }

   public void setTitleText(String var1) {
      TextView var2 = (TextView)this.findViewById(id.tvTitle);
      if (var2 != null) {
         var2.setText(var1);
      }

   }
}
