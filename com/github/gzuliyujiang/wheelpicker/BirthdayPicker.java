package com.github.gzuliyujiang.wheelpicker;

import android.app.Activity;
import com.github.gzuliyujiang.wheelpicker.entity.DateEntity;
import com.github.gzuliyujiang.wheelpicker.impl.BirthdayFormatter;
import java.util.Calendar;

public class BirthdayPicker extends DatePicker {
   private static final int MAX_AGE = 100;

   public BirthdayPicker(Activity var1) {
      super(var1);
   }

   public BirthdayPicker(Activity var1, int var2) {
      super(var1, var2);
   }

   protected void initData() {
      super.initData();
      Calendar var4 = Calendar.getInstance();
      int var3 = var4.get(1);
      int var1 = var4.get(2);
      int var2 = var4.get(5);
      DateEntity var6 = DateEntity.target(var3 - 100, 1, 1);
      DateEntity var5 = DateEntity.target(var3, var1 + 1, var2);
      this.wheelLayout.setRange(var6, var5);
      this.wheelLayout.setDateMode(0);
      this.wheelLayout.setDateFormatter(new BirthdayFormatter());
   }

   public void setDefaultValue(int var1, int var2, int var3) {
      this.wheelLayout.setDefaultValue(DateEntity.target(var1, var2, var3));
   }
}
