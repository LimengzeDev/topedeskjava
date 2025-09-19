package com.google.common.collect;

import com.google.common.base.Objects;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public abstract class ForwardingMapEntry<K, V> extends ForwardingObject implements Map.Entry<K, V> {
   protected ForwardingMapEntry() {
   }

   protected abstract Map.Entry<K, V> delegate();

   public boolean equals(@NullableDecl Object var1) {
      return this.delegate().equals(var1);
   }

   public K getKey() {
      return this.delegate().getKey();
   }

   public V getValue() {
      return this.delegate().getValue();
   }

   public int hashCode() {
      return this.delegate().hashCode();
   }

   public V setValue(V var1) {
      return this.delegate().setValue(var1);
   }

   protected boolean standardEquals(@NullableDecl Object var1) {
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

   protected int standardHashCode() {
      Object var3 = this.getKey();
      Object var4 = this.getValue();
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return var1 ^ var2;
   }

   protected String standardToString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getKey());
      var1.append("=");
      var1.append(this.getValue());
      return var1.toString();
   }
}
