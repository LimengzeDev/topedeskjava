package com.google.android.material.timepicker;

import android.text.InputFilter;
import android.text.Spanned;

class MaxInputValidator implements InputFilter {
   private int max;

   public MaxInputValidator(int var1) {
      this.max = var1;
   }

   public CharSequence filter(CharSequence var1, int var2, int var3, Spanned var4, int var5, int var6) {
      try {
         StringBuilder var7 = new StringBuilder(var4);
         var7.replace(var5, var6, var1.subSequence(var2, var3).toString());
         var2 = Integer.parseInt(var7.toString());
         var3 = this.max;
      } catch (NumberFormatException var8) {
         return "";
      }

      if (var2 <= var3) {
         return null;
      } else {
         return "";
      }
   }

   public int getMax() {
      return this.max;
   }

   public void setMax(int var1) {
      this.max = var1;
   }
}
