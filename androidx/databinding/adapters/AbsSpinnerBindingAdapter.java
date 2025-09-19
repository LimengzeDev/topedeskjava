package androidx.databinding.adapters;

import android.widget.AbsSpinner;
import android.widget.ArrayAdapter;
import android.widget.SpinnerAdapter;
import java.util.List;

public class AbsSpinnerBindingAdapter {
   public static <T> void setEntries(AbsSpinner var0, List<T> var1) {
      if (var1 != null) {
         SpinnerAdapter var2 = var0.getAdapter();
         if (var2 instanceof ObservableListAdapter) {
            ((ObservableListAdapter)var2).setList(var1);
         } else {
            var0.setAdapter(new ObservableListAdapter(var0.getContext(), var1, 17367048, 17367049, 0));
         }
      } else {
         var0.setAdapter((SpinnerAdapter)null);
      }

   }

   public static <T extends CharSequence> void setEntries(AbsSpinner var0, T[] var1) {
      if (var1 != null) {
         boolean var3;
         label28: {
            SpinnerAdapter var5 = var0.getAdapter();
            boolean var4 = false;
            if (var5 != null && var5.getCount() == var1.length) {
               int var2 = 0;

               while(true) {
                  var3 = var4;
                  if (var2 >= var1.length) {
                     break label28;
                  }

                  if (!var1[var2].equals(var5.getItem(var2))) {
                     break;
                  }

                  ++var2;
               }
            }

            var3 = true;
         }

         if (var3) {
            ArrayAdapter var6 = new ArrayAdapter(var0.getContext(), 17367048, var1);
            var6.setDropDownViewResource(17367049);
            var0.setAdapter(var6);
         }
      } else {
         var0.setAdapter((SpinnerAdapter)null);
      }

   }
}
