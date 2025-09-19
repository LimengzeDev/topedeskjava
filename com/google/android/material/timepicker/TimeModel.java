package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

class TimeModel implements Parcelable {
   public static final Parcelable.Creator<TimeModel> CREATOR = new Parcelable.Creator<TimeModel>() {
      public TimeModel createFromParcel(Parcel var1) {
         return new TimeModel(var1);
      }

      public TimeModel[] newArray(int var1) {
         return new TimeModel[var1];
      }
   };
   public static final String NUMBER_FORMAT = "%d";
   public static final String ZERO_LEADING_NUMBER_FORMAT = "%02d";
   final int format;
   int hour;
   private final MaxInputValidator hourInputValidator;
   int minute;
   private final MaxInputValidator minuteInputValidator;
   int period;
   int selection;

   public TimeModel() {
      this(0);
   }

   public TimeModel(int var1) {
      this(0, 0, 10, var1);
   }

   public TimeModel(int var1, int var2, int var3, int var4) {
      this.hour = var1;
      this.minute = var2;
      this.selection = var3;
      this.format = var4;
      this.period = getPeriod(var1);
      this.minuteInputValidator = new MaxInputValidator(59);
      byte var5;
      if (var4 == 1) {
         var5 = 24;
      } else {
         var5 = 12;
      }

      this.hourInputValidator = new MaxInputValidator(var5);
   }

   protected TimeModel(Parcel var1) {
      this(var1.readInt(), var1.readInt(), var1.readInt(), var1.readInt());
   }

   public static String formatText(Resources var0, CharSequence var1) {
      return formatText(var0, var1, "%02d");
   }

   public static String formatText(Resources var0, CharSequence var1, String var2) {
      return String.format(var0.getConfiguration().locale, var2, Integer.parseInt(String.valueOf(var1)));
   }

   private static int getPeriod(int var0) {
      byte var1;
      if (var0 >= 12) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      return var1;
   }

   public int describeContents() {
      return 0;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof TimeModel)) {
         return false;
      } else {
         TimeModel var3 = (TimeModel)var1;
         if (this.hour != var3.hour || this.minute != var3.minute || this.format != var3.format || this.selection != var3.selection) {
            var2 = false;
         }

         return var2;
      }
   }

   public int getHourForDisplay() {
      if (this.format == 1) {
         return this.hour % 24;
      } else {
         int var2 = this.hour;
         if (var2 % 12 == 0) {
            return 12;
         } else {
            int var1 = var2;
            if (this.period == 1) {
               var1 = var2 - 12;
            }

            return var1;
         }
      }
   }

   public MaxInputValidator getHourInputValidator() {
      return this.hourInputValidator;
   }

   public MaxInputValidator getMinuteInputValidator() {
      return this.minuteInputValidator;
   }

   public int hashCode() {
      return Arrays.hashCode(new Object[]{this.format, this.hour, this.minute, this.selection});
   }

   public void setHour(int var1) {
      if (this.format == 1) {
         this.hour = var1;
      } else {
         byte var2 = 12;
         if (this.period != 1) {
            var2 = 0;
         }

         this.hour = var1 % 12 + var2;
      }
   }

   public void setHourOfDay(int var1) {
      this.period = getPeriod(var1);
      this.hour = var1;
   }

   public void setMinute(int var1) {
      this.minute = var1 % 60;
   }

   public void setPeriod(int var1) {
      if (var1 != this.period) {
         this.period = var1;
         int var2 = this.hour;
         if (var2 < 12 && var1 == 1) {
            this.hour = var2 + 12;
         } else if (var2 >= 12 && var1 == 0) {
            this.hour = var2 - 12;
         }
      }

   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeInt(this.hour);
      var1.writeInt(this.minute);
      var1.writeInt(this.selection);
      var1.writeInt(this.format);
   }
}
