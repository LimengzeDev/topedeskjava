package com.alibaba.android.arouter.base;

import java.util.TreeMap;

public class UniqueKeyTreeMap<K, V> extends TreeMap<K, V> {
   private String tipText;

   public UniqueKeyTreeMap(String var1) {
      this.tipText = var1;
   }

   public V put(K var1, V var2) {
      if (!this.containsKey(var1)) {
         return super.put(var1, var2);
      } else {
         throw new RuntimeException(String.format(this.tipText, var1));
      }
   }
}
