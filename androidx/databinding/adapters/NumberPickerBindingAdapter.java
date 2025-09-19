package androidx.databinding.adapters;

import android.widget.NumberPicker;
import androidx.databinding.InverseBindingListener;

public class NumberPickerBindingAdapter {
   public static void setListeners(NumberPicker var0, NumberPicker.OnValueChangeListener var1, InverseBindingListener var2) {
      if (var2 == null) {
         var0.setOnValueChangedListener(var1);
      } else {
         var0.setOnValueChangedListener(new NumberPicker.OnValueChangeListener(var1, var2) {
            final InverseBindingListener val$attrChange;
            final NumberPicker.OnValueChangeListener val$listener;

            {
               this.val$listener = var1;
               this.val$attrChange = var2;
            }

            public void onValueChange(NumberPicker var1, int var2, int var3) {
               NumberPicker.OnValueChangeListener var4 = this.val$listener;
               if (var4 != null) {
                  var4.onValueChange(var1, var2, var3);
               }

               this.val$attrChange.onChange();
            }
         });
      }

   }

   public static void setValue(NumberPicker var0, int var1) {
      if (var0.getValue() != var1) {
         var0.setValue(var1);
      }

   }
}
