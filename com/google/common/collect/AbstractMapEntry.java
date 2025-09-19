package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

abstract class AbstractMapEntry<K, V> implements Map.Entry<K, V> {
   public boolean equals(@NullableDecl Object var1) {
      boolean var4 = var1 instanceof Map.Entry;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         Map.Entry var5 = (Map.Entry)var1;
         var2 = var3;
         if (Objects.equal(this.getKey(), var5.getKey())) {
            var2 = var3;
            if (Objects.equal(this.getValue(), var5.getValue())) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   public abstract K getKey();

   public abstract V getValue();

   public int hashCode() {
      Object var4 = this.getKey();
      Object var3 = this.getValue();
      int var2 = 0;
      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.hashCode();
      }

      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 ^ var2;
   }

   public V setValue(V var1) {
      throw new UnsupportedOperationException();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getKey());
      var1.append("=");
      var1.append(this.getValue());
      return var1.toString();
   }
}
