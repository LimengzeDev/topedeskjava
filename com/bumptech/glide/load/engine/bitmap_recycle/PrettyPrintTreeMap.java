package com.bumptech.glide.load.engine.bitmap_recycle;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

class PrettyPrintTreeMap<K, V> extends TreeMap<K, V> {
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("( ");
      Iterator var1 = this.entrySet().iterator();

      while(var1.hasNext()) {
         Map.Entry var3 = (Map.Entry)var1.next();
         var2.append('{');
         var2.append(var3.getKey());
         var2.append(':');
         var2.append(var3.getValue());
         var2.append("}, ");
      }

      if (!this.isEmpty()) {
         var2.replace(var2.length() - 2, var2.length(), "");
      }

      var2.append(" )");
      return var2.toString();
   }
}
