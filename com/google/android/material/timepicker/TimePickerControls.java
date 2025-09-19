package com.google.android.material.timepicker;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

interface TimePickerControls {
   void setActiveSelection(int var1);

   void setHandRotation(float var1);

   void setValues(String[] var1, int var2);

   void updateTime(int var1, int var2, int var3);

   @Retention(RetentionPolicy.SOURCE)
   public @interface ActiveSelection {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface ClockPeriod {
   }
}
