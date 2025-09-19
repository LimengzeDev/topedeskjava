package androidx.databinding.adapters;

import android.widget.CalendarView;
import androidx.databinding.InverseBindingListener;

public class CalendarViewBindingAdapter {
   public static void setDate(CalendarView var0, long var1) {
      if (var0.getDate() != var1) {
         var0.setDate(var1);
      }

   }

   public static void setListeners(CalendarView var0, CalendarView.OnDateChangeListener var1, InverseBindingListener var2) {
      if (var2 == null) {
         var0.setOnDateChangeListener(var1);
      } else {
         var0.setOnDateChangeListener(new CalendarView.OnDateChangeListener(var1, var2) {
            final InverseBindingListener val$attrChange;
            final CalendarView.OnDateChangeListener val$onDayChange;

            {
               this.val$onDayChange = var1;
               this.val$attrChange = var2;
            }

            public void onSelectedDayChange(CalendarView var1, int var2, int var3, int var4) {
               CalendarView.OnDateChangeListener var5 = this.val$onDayChange;
               if (var5 != null) {
                  var5.onSelectedDayChange(var1, var2, var3, var4);
               }

               this.val$attrChange.onChange();
            }
         });
      }

   }
}
