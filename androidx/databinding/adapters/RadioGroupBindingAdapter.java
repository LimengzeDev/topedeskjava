package androidx.databinding.adapters;

import android.widget.RadioGroup;
import androidx.databinding.InverseBindingListener;

public class RadioGroupBindingAdapter {
   public static void setCheckedButton(RadioGroup var0, int var1) {
      if (var1 != var0.getCheckedRadioButtonId()) {
         var0.check(var1);
      }

   }

   public static void setListeners(RadioGroup var0, RadioGroup.OnCheckedChangeListener var1, InverseBindingListener var2) {
      if (var2 == null) {
         var0.setOnCheckedChangeListener(var1);
      } else {
         var0.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener(var1, var2) {
            final InverseBindingListener val$attrChange;
            final RadioGroup.OnCheckedChangeListener val$listener;

            {
               this.val$listener = var1;
               this.val$attrChange = var2;
            }

            public void onCheckedChanged(RadioGroup var1, int var2) {
               RadioGroup.OnCheckedChangeListener var3 = this.val$listener;
               if (var3 != null) {
                  var3.onCheckedChanged(var1, var2);
               }

               this.val$attrChange.onChange();
            }
         });
      }

   }
}
