package androidx.databinding.adapters;

import android.os.Build.VERSION;
import android.widget.TimePicker;
import androidx.databinding.InverseBindingListener;

public class TimePickerBindingAdapter {
   public static int getHour(TimePicker var0) {
      if (VERSION.SDK_INT >= 23) {
         return var0.getHour();
      } else {
         Integer var1 = var0.getCurrentHour();
         return var1 == null ? 0 : var1;
      }
   }

   public static int getMinute(TimePicker var0) {
      if (VERSION.SDK_INT >= 23) {
         return var0.getMinute();
      } else {
         Integer var1 = var0.getCurrentMinute();
         return var1 == null ? 0 : var1;
      }
   }

   public static void setHour(TimePicker var0, int var1) {
      if (VERSION.SDK_INT >= 23) {
         if (var0.getHour() != var1) {
            var0.setHour(var1);
         }
      } else if (var0.getCurrentHour() != var1) {
         var0.setCurrentHour(var1);
      }

   }

   public static void setListeners(TimePicker var0, TimePicker.OnTimeChangedListener var1, InverseBindingListener var2, InverseBindingListener var3) {
      if (var2 == null && var3 == null) {
         var0.setOnTimeChangedListener(var1);
      } else {
         var0.setOnTimeChangedListener(new TimePicker.OnTimeChangedListener(var1, var2, var3) {
            final InverseBindingListener val$hourChange;
            final TimePicker.OnTimeChangedListener val$listener;
            final InverseBindingListener val$minuteChange;

            {
               this.val$listener = var1;
               this.val$hourChange = var2;
               this.val$minuteChange = var3;
            }

            public void onTimeChanged(TimePicker var1, int var2, int var3) {
               TimePicker.OnTimeChangedListener var4 = this.val$listener;
               if (var4 != null) {
                  var4.onTimeChanged(var1, var2, var3);
               }

               InverseBindingListener var5 = this.val$hourChange;
               if (var5 != null) {
                  var5.onChange();
               }

               var5 = this.val$minuteChange;
               if (var5 != null) {
                  var5.onChange();
               }

            }
         });
      }

   }

   public static void setMinute(TimePicker var0, int var1) {
      if (VERSION.SDK_INT >= 23) {
         if (var0.getMinute() != var1) {
            var0.setMinute(var1);
         }
      } else if (var0.getCurrentMinute() != var1) {
         var0.setCurrentHour(var1);
      }

   }
}
