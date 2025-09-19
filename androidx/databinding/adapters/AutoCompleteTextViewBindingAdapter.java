package androidx.databinding.adapters;

import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import androidx.databinding.InverseBindingListener;

public class AutoCompleteTextViewBindingAdapter {
   public static void setOnItemSelectedListener(AutoCompleteTextView var0, AdapterViewBindingAdapter.OnItemSelected var1, AdapterViewBindingAdapter.OnNothingSelected var2) {
      if (var1 == null && var2 == null) {
         var0.setOnItemSelectedListener((AdapterView.OnItemSelectedListener)null);
      } else {
         var0.setOnItemSelectedListener(new AdapterViewBindingAdapter.OnItemSelectedComponentListener(var1, var2, (InverseBindingListener)null));
      }

   }

   public static void setValidator(AutoCompleteTextView var0, FixText var1, IsValid var2) {
      if (var1 == null && var2 == null) {
         var0.setValidator((AutoCompleteTextView.Validator)null);
      } else {
         var0.setValidator(new AutoCompleteTextView.Validator(var2, var1) {
            final FixText val$fixText;
            final IsValid val$isValid;

            {
               this.val$isValid = var1;
               this.val$fixText = var2;
            }

            public CharSequence fixText(CharSequence var1) {
               FixText var3 = this.val$fixText;
               CharSequence var2 = var1;
               if (var3 != null) {
                  var2 = var3.fixText(var1);
               }

               return var2;
            }

            public boolean isValid(CharSequence var1) {
               IsValid var2 = this.val$isValid;
               return var2 != null ? var2.isValid(var1) : true;
            }
         });
      }

   }

   public interface FixText {
      CharSequence fixText(CharSequence var1);
   }

   public interface IsValid {
      boolean isValid(CharSequence var1);
   }
}
