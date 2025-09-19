package com.alibaba.fastjson.util;

import java.lang.reflect.Type;

public class IdentityHashMap<V> {
   private final Entry<V>[] buckets;
   private final int indexMask;

   public IdentityHashMap(int var1) {
      this.indexMask = var1 - 1;
      this.buckets = new Entry[var1];
   }

   public Class findClass(String var1) {
      int var2 = 0;

      while(true) {
         Entry[] var3 = this.buckets;
         if (var2 >= var3.length) {
            return null;
         }

         Entry var4 = var3[var2];
         if (var4 != null) {
            for(Entry var7 = var4; var7 != null; var7 = var7.next) {
               Type var5 = var4.key;
               if (var5 instanceof Class) {
                  Class var6 = (Class)var5;
                  if (var6.getName().equals(var1)) {
                     return var6;
                  }
               }
            }
         }

         ++var2;
      }
   }

   public final V get(Type var1) {
      int var2 = System.identityHashCode(var1);
      int var3 = this.indexMask;

      for(Entry var4 = this.buckets[var2 & var3]; var4 != null; var4 = var4.next) {
         if (var1 == var4.key) {
            return var4.value;
         }
      }

      return null;
   }

   public boolean put(Type var1, V var2) {
      int var4 = System.identityHashCode(var1);
      int var3 = this.indexMask & var4;

      for(Entry var5 = this.buckets[var3]; var5 != null; var5 = var5.next) {
         if (var1 == var5.key) {
            var5.value = var2;
            return true;
         }
      }

      Entry var6 = new Entry(var1, var2, var4, this.buckets[var3]);
      this.buckets[var3] = var6;
      return false;
   }

   protected static final class Entry<V> {
      public final int hashCode;
      public final Type key;
      public final Entry<V> next;
      public V value;

      public Entry(Type var1, V var2, int var3, Entry<V> var4) {
         this.key = var1;
         this.value = var2;
         this.next = var4;
         this.hashCode = var3;
      }
   }
}
