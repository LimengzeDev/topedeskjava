package kotlin.reflect.jvm.internal.pcollections;

import java.io.Serializable;

final class MapEntry<K, V> implements Serializable {
   public final K key;
   public final V value;

   public MapEntry(K var1, V var2) {
      this.key = var1;
      this.value = var2;
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof MapEntry;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         MapEntry var4 = (MapEntry)var1;
         var1 = this.key;
         if (var1 == null) {
            var2 = var3;
            if (var4.key != null) {
               return var2;
            }
         } else {
            var2 = var3;
            if (!var1.equals(var4.key)) {
               return var2;
            }
         }

         var1 = this.value;
         Object var5 = var4.value;
         if (var1 == null) {
            var2 = var3;
            if (var5 != null) {
               return var2;
            }
         } else {
            var2 = var3;
            if (!var1.equals(var5)) {
               return var2;
            }
         }

         var2 = true;
         return var2;
      }
   }

   public int hashCode() {
      Object var3 = this.key;
      int var2 = 0;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      var3 = this.value;
      if (var3 != null) {
         var2 = var3.hashCode();
      }

      return var1 ^ var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.key);
      var1.append("=");
      var1.append(this.value);
      return var1.toString();
   }
}
