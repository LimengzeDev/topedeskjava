package com.bigkoo.pickerview.adapter;

import com.contrarywind.adapter.WheelAdapter;
import java.util.List;

public class ArrayWheelAdapter<T> implements WheelAdapter {
   private List<T> items;

   public ArrayWheelAdapter(List<T> var1) {
      this.items = var1;
   }

   public Object getItem(int var1) {
      return var1 >= 0 && var1 < this.items.size() ? this.items.get(var1) : "";
   }

   public int getItemsCount() {
      return this.items.size();
   }

   public int indexOf(Object var1) {
      return this.items.indexOf(var1);
   }
}
