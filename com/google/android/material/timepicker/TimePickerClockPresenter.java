package com.google.android.material.timepicker;

import android.os.Build.VERSION;
import android.view.accessibility.AccessibilityManager;
import androidx.core.content.ContextCompat;
import com.google.android.material.R;

class TimePickerClockPresenter implements ClockHandView.OnRotateListener, TimePickerView.OnSelectionChange, TimePickerView.OnPeriodChangeListener, ClockHandView.OnActionUpListener, TimePickerPresenter {
   private static final int DEGREES_PER_HOUR = 30;
   private static final int DEGREES_PER_MINUTE = 6;
   private static final String[] HOUR_CLOCK_24_VALUES = new String[]{"00", "2", "4", "6", "8", "10", "12", "14", "16", "18", "20", "22"};
   private static final String[] HOUR_CLOCK_VALUES = new String[]{"12", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11"};
   private static final String[] MINUTE_CLOCK_VALUES = new String[]{"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};
   private boolean broadcasting = false;
   private float hourRotation;
   private float minuteRotation;
   private TimeModel time;
   private TimePickerView timePickerView;

   public TimePickerClockPresenter(TimePickerView var1, TimeModel var2) {
      this.timePickerView = var1;
      this.time = var2;
      this.initialize();
   }

   private int getDegreesPerHour() {
      byte var1;
      if (this.time.format == 1) {
         var1 = 15;
      } else {
         var1 = 30;
      }

      return var1;
   }

   private String[] getHourClockValues() {
      String[] var1;
      if (this.time.format == 1) {
         var1 = HOUR_CLOCK_24_VALUES;
      } else {
         var1 = HOUR_CLOCK_VALUES;
      }

      return var1;
   }

   private void performHapticFeedback(int var1, int var2) {
      if (this.time.minute != var2 || this.time.hour != var1) {
         byte var3;
         if (VERSION.SDK_INT >= 21) {
            var3 = 4;
         } else {
            var3 = 1;
         }

         this.timePickerView.performHapticFeedback(var3);
      }

   }

   private void updateTime() {
      this.timePickerView.updateTime(this.time.period, this.time.getHourForDisplay(), this.time.minute);
   }

   private void updateValues() {
      this.updateValues(HOUR_CLOCK_VALUES, "%d");
      this.updateValues(HOUR_CLOCK_24_VALUES, "%d");
      this.updateValues(MINUTE_CLOCK_VALUES, "%02d");
   }

   private void updateValues(String[] var1, String var2) {
      for(int var3 = 0; var3 < var1.length; ++var3) {
         var1[var3] = TimeModel.formatText(this.timePickerView.getResources(), var1[var3], var2);
      }

   }

   public void hide() {
      this.timePickerView.setVisibility(8);
   }

   public void initialize() {
      if (this.time.format == 0) {
         this.timePickerView.showToggle();
      }

      this.timePickerView.addOnRotateListener(this);
      this.timePickerView.setOnSelectionChangeListener(this);
      this.timePickerView.setOnPeriodChangeListener(this);
      this.timePickerView.setOnActionUpListener(this);
      this.updateValues();
      this.invalidate();
   }

   public void invalidate() {
      this.hourRotation = (float)(this.time.getHourForDisplay() * this.getDegreesPerHour());
      this.minuteRotation = (float)(this.time.minute * 6);
      this.setSelection(this.time.selection, false);
      this.updateTime();
   }

   public void onActionUp(float var1, boolean var2) {
      this.broadcasting = true;
      int var4 = this.time.minute;
      int var3 = this.time.hour;
      if (this.time.selection == 10) {
         this.timePickerView.setHandRotation(this.hourRotation, false);
         if (!((AccessibilityManager)ContextCompat.getSystemService(this.timePickerView.getContext(), AccessibilityManager.class)).isTouchExplorationEnabled()) {
            this.setSelection(12, true);
         }
      } else {
         int var5 = Math.round(var1);
         if (!var2) {
            var5 = (var5 + 15) / 30;
            this.time.setMinute(var5 * 5);
            this.minuteRotation = (float)(this.time.minute * 6);
         }

         this.timePickerView.setHandRotation(this.minuteRotation, var2);
      }

      this.broadcasting = false;
      this.updateTime();
      this.performHapticFeedback(var3, var4);
   }

   public void onPeriodChange(int var1) {
      this.time.setPeriod(var1);
   }

   public void onRotate(float var1, boolean var2) {
      if (!this.broadcasting) {
         int var3 = this.time.hour;
         int var6 = this.time.minute;
         int var5 = Math.round(var1);
         if (this.time.selection == 12) {
            this.time.setMinute((var5 + 3) / 6);
            this.minuteRotation = (float)Math.floor((double)(this.time.minute * 6));
         } else {
            int var4 = this.getDegreesPerHour() / 2;
            this.time.setHour((var5 + var4) / this.getDegreesPerHour());
            this.hourRotation = (float)(this.time.getHourForDisplay() * this.getDegreesPerHour());
         }

         if (!var2) {
            this.updateTime();
            this.performHapticFeedback(var3, var6);
         }

      }
   }

   public void onSelectionChanged(int var1) {
      this.setSelection(var1, true);
   }

   void setSelection(int var1, boolean var2) {
      boolean var5;
      if (var1 == 12) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.timePickerView.setAnimateOnTouchUp(var5);
      this.time.selection = var1;
      TimePickerView var7 = this.timePickerView;
      String[] var6;
      if (var5) {
         var6 = MINUTE_CLOCK_VALUES;
      } else {
         var6 = this.getHourClockValues();
      }

      int var4;
      if (var5) {
         var4 = R.string.material_minute_suffix;
      } else {
         var4 = R.string.material_hour_suffix;
      }

      var7.setValues(var6, var4);
      TimePickerView var8 = this.timePickerView;
      float var3;
      if (var5) {
         var3 = this.minuteRotation;
      } else {
         var3 = this.hourRotation;
      }

      var8.setHandRotation(var3, var2);
      this.timePickerView.setActiveSelection(var1);
      this.timePickerView.setMinuteHourDelegate(new ClickActionDelegate(this.timePickerView.getContext(), R.string.material_hour_selection));
      this.timePickerView.setHourClickDelegate(new ClickActionDelegate(this.timePickerView.getContext(), R.string.material_minute_selection));
   }

   public void show() {
      this.timePickerView.setVisibility(0);
   }
}
