package com.bigkoo.pickerview.adapter;

import com.contrarywind.adapter.WheelAdapter;

public class NumericWheelAdapter implements WheelAdapter {
   private int maxValue;
   private int minValue;

   public NumericWheelAdapter(int var1, int var2) {
      this.minValue = var1;
      this.maxValue = var2;
   }

   public Object getItem(int var1) {
      return var1 >= 0 && var1 < this.getItemsCount() ? this.minValue + var1 : 0;
   }

   public int getItemsCount() {
      return this.maxValue - this.minValue + 1;
   }

   public int indexOf(Object var1) {
      int var2;
      int var3;
      try {
         var2 = (Integer)var1;
         var3 = this.minValue;
      } catch (Exception var4) {
         return -1;
      }

      return var2 - var3;
   }
}
