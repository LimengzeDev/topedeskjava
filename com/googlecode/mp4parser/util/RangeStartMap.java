package com.googlecode.mp4parser.util;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class RangeStartMap<K extends Comparable, V> implements Map<K, V> {
   TreeMap<K, V> base = new TreeMap(new Comparator<K>(this) {
      final RangeStartMap this$0;

      {
         this.this$0 = var1;
      }

      public int compare(K var1, K var2) {
         return -var1.compareTo(var2);
      }
   });

   public RangeStartMap() {
   }

   public RangeStartMap(K var1, V var2) {
      this.put(var1, var2);
   }

   public void clear() {
      this.base.clear();
   }

   public boolean containsKey(Object var1) {
      return this.base.get(var1) != null;
   }

   public boolean containsValue(Object var1) {
      return false;
   }

   public Set<Map.Entry<K, V>> entrySet() {
      return this.base.entrySet();
   }

   public V get(Object var1) {
      if (!(var1 instanceof Comparable)) {
         return null;
      } else {
         Comparable var3 = (Comparable)var1;
         if (this.isEmpty()) {
            return null;
         } else {
            Iterator var2 = this.base.keySet().iterator();

            Comparable var4;
            for(var4 = (Comparable)var2.next(); var2.hasNext(); var4 = (Comparable)var2.next()) {
               if (var3.compareTo(var4) >= 0) {
                  return this.base.get(var4);
               }
            }

            return this.base.get(var4);
         }
      }
   }

   public boolean isEmpty() {
      return this.base.isEmpty();
   }

   public Set<K> keySet() {
      return this.base.keySet();
   }

   public V put(K var1, V var2) {
      return this.base.put(var1, var2);
   }

   public void putAll(Map<? extends K, ? extends V> var1) {
      this.base.putAll(var1);
   }

   public V remove(Object var1) {
      if (!(var1 instanceof Comparable)) {
         return null;
      } else {
         Comparable var3 = (Comparable)var1;
         if (this.isEmpty()) {
            return null;
         } else {
            Iterator var2 = this.base.keySet().iterator();

            Comparable var4;
            for(var4 = (Comparable)var2.next(); var2.hasNext(); var4 = (Comparable)var2.next()) {
               if (var3.compareTo(var4) >= 0) {
                  return this.base.remove(var4);
               }
            }

            return this.base.remove(var4);
         }
      }
   }

   public int size() {
      return this.base.size();
   }

   public Collection<V> values() {
      return this.base.values();
   }
}
