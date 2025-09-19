package com.google.zxing.pdf417.decoder;

import com.google.zxing.pdf417.PDF417Common;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

final class BarcodeValue {
   private final Map<Integer, Integer> values = new HashMap();

   Integer getConfidence(int var1) {
      return (Integer)this.values.get(var1);
   }

   int[] getValue() {
      ArrayList var2 = new ArrayList();
      Iterator var4 = this.values.entrySet().iterator();
      int var1 = -1;

      while(var4.hasNext()) {
         Map.Entry var3 = (Map.Entry)var4.next();
         if ((Integer)var3.getValue() > var1) {
            var1 = (Integer)var3.getValue();
            var2.clear();
            var2.add(var3.getKey());
         } else if ((Integer)var3.getValue() == var1) {
            var2.add(var3.getKey());
         }
      }

      return PDF417Common.toIntArray(var2);
   }

   void setValue(int var1) {
      Integer var4 = (Integer)this.values.get(var1);
      Integer var3 = var4;
      if (var4 == null) {
         var3 = 0;
      }

      int var2 = var3;
      this.values.put(var1, var2 + 1);
   }
}
