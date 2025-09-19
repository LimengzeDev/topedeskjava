package com.bumptech.glide.load.engine.bitmap_recycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class GroupedLinkedMap<K extends Poolable, V> {
   private final LinkedEntry<K, V> head = new LinkedEntry();
   private final Map<K, LinkedEntry<K, V>> keyToEntry = new HashMap();

   private void makeHead(LinkedEntry<K, V> var1) {
      removeEntry(var1);
      var1.prev = this.head;
      var1.next = this.head.next;
      updateEntry(var1);
   }

   private void makeTail(LinkedEntry<K, V> var1) {
      removeEntry(var1);
      var1.prev = this.head.prev;
      var1.next = this.head;
      updateEntry(var1);
   }

   private static <K, V> void removeEntry(LinkedEntry<K, V> var0) {
      var0.prev.next = var0.next;
      var0.next.prev = var0.prev;
   }

   private static <K, V> void updateEntry(LinkedEntry<K, V> var0) {
      var0.next.prev = var0;
      var0.prev.next = var0;
   }

   public V get(K var1) {
      LinkedEntry var2 = (LinkedEntry)this.keyToEntry.get(var1);
      LinkedEntry var3;
      if (var2 == null) {
         var2 = new LinkedEntry(var1);
         this.keyToEntry.put(var1, var2);
         var3 = var2;
      } else {
         var1.offer();
         var3 = var2;
      }

      this.makeHead(var3);
      return var3.removeLast();
   }

   public void put(K var1, V var2) {
      LinkedEntry var3 = (LinkedEntry)this.keyToEntry.get(var1);
      LinkedEntry var4;
      if (var3 == null) {
         var3 = new LinkedEntry(var1);
         this.makeTail(var3);
         this.keyToEntry.put(var1, var3);
         var4 = var3;
      } else {
         var1.offer();
         var4 = var3;
      }

      var4.add(var2);
   }

   public V removeLast() {
      for(LinkedEntry var1 = this.head.prev; !var1.equals(this.head); var1 = var1.prev) {
         Object var2 = var1.removeLast();
         if (var2 != null) {
            return var2;
         }

         removeEntry(var1);
         this.keyToEntry.remove(var1.key);
         ((Poolable)var1.key).offer();
      }

      return null;
   }

   public String toString() {
      StringBuilder var3 = new StringBuilder("GroupedLinkedMap( ");
      LinkedEntry var2 = this.head.next;

      boolean var1;
      for(var1 = false; !var2.equals(this.head); var2 = var2.next) {
         var1 = true;
         var3.append('{');
         var3.append(var2.key);
         var3.append(':');
         var3.append(var2.size());
         var3.append("}, ");
      }

      if (var1) {
         var3.delete(var3.length() - 2, var3.length());
      }

      var3.append(" )");
      return var3.toString();
   }

   private static class LinkedEntry<K, V> {
      final K key;
      LinkedEntry<K, V> next;
      LinkedEntry<K, V> prev;
      private List<V> values;

      LinkedEntry() {
         this((Object)null);
      }

      LinkedEntry(K var1) {
         this.prev = this;
         this.next = this;
         this.key = var1;
      }

      public void add(V var1) {
         if (this.values == null) {
            this.values = new ArrayList();
         }

         this.values.add(var1);
      }

      public V removeLast() {
         int var1 = this.size();
         Object var2;
         if (var1 > 0) {
            var2 = this.values.remove(var1 - 1);
         } else {
            var2 = null;
         }

         return var2;
      }

      public int size() {
         List var2 = this.values;
         int var1;
         if (var2 != null) {
            var1 = var2.size();
         } else {
            var1 = 0;
         }

         return var1;
      }
   }
}
