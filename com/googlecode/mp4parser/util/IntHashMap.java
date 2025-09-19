package com.googlecode.mp4parser.util;

import java.util.Objects;

public class IntHashMap {
   private transient int count;
   private float loadFactor;
   private transient Entry[] table;
   private int threshold;

   public IntHashMap() {
      this(20, 0.75F);
   }

   public IntHashMap(int var1) {
      this(var1, 0.75F);
   }

   public IntHashMap(int var1, float var2) {
      StringBuilder var4;
      if (var1 >= 0) {
         if (!(var2 <= 0.0F)) {
            int var3 = var1;
            if (var1 == 0) {
               var3 = 1;
            }

            this.loadFactor = var2;
            this.table = new Entry[var3];
            this.threshold = (int)((float)var3 * var2);
         } else {
            var4 = new StringBuilder("Illegal Load: ");
            var4.append(var2);
            throw new IllegalArgumentException(var4.toString());
         }
      } else {
         var4 = new StringBuilder("Illegal Capacity: ");
         var4.append(var1);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public void clear() {
      synchronized(this){}

      Throwable var10000;
      label87: {
         int var1;
         boolean var10001;
         Entry[] var2;
         try {
            var2 = this.table;
            var1 = var2.length;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label87;
         }

         while(true) {
            --var1;
            if (var1 < 0) {
               try {
                  this.count = 0;
                  return;
               } catch (Throwable var7) {
                  var10000 = var7;
                  var10001 = false;
                  break;
               }
            }

            var2[var1] = null;
         }
      }

      Throwable var9 = var10000;
      throw var9;
   }

   public boolean contains(Object var1) {
      Objects.requireNonNull(var1);
      Entry[] var5 = this.table;
      int var2 = var5.length;

      while(true) {
         int var3 = var2 - 1;
         if (var2 <= 0) {
            return false;
         }

         for(Entry var4 = var5[var3]; var4 != null; var4 = var4.next) {
            if (var4.value.equals(var1)) {
               return true;
            }
         }

         var2 = var3;
      }
   }

   public boolean containsKey(int var1) {
      Entry[] var2 = this.table;

      for(Entry var3 = var2[(Integer.MAX_VALUE & var1) % var2.length]; var3 != null; var3 = var3.next) {
         if (var3.hash == var1) {
            return true;
         }
      }

      return false;
   }

   public boolean containsValue(Object var1) {
      return this.contains(var1);
   }

   public Object get(int var1) {
      Entry[] var2 = this.table;

      for(Entry var3 = var2[(Integer.MAX_VALUE & var1) % var2.length]; var3 != null; var3 = var3.next) {
         if (var3.hash == var1) {
            return var3.value;
         }
      }

      return null;
   }

   public boolean isEmpty() {
      return this.count == 0;
   }

   public Object put(int var1, Object var2) {
      Entry[] var6 = this.table;
      int var4 = Integer.MAX_VALUE & var1;
      int var3 = var4 % var6.length;

      for(Entry var5 = var6[var3]; var5 != null; var5 = var5.next) {
         if (var5.hash == var1) {
            Object var8 = var5.value;
            var5.value = var2;
            return var8;
         }
      }

      Entry[] var7 = var6;
      if (this.count >= this.threshold) {
         this.rehash();
         var7 = this.table;
         var3 = var4 % var7.length;
      }

      var7[var3] = new Entry(var1, var1, var2, var7[var3]);
      ++this.count;
      return null;
   }

   protected void rehash() {
      Entry[] var6 = this.table;
      int var1 = var6.length;
      int var3 = var1 * 2 + 1;
      Entry[] var7 = new Entry[var3];
      this.threshold = (int)((float)var3 * this.loadFactor);
      this.table = var7;

      while(true) {
         int var2 = var1 - 1;
         if (var1 <= 0) {
            return;
         }

         Entry var5;
         for(Entry var4 = var6[var2]; var4 != null; var4 = var5) {
            var5 = var4.next;
            var1 = (var4.hash & Integer.MAX_VALUE) % var3;
            var4.next = var7[var1];
            var7[var1] = var4;
         }

         var1 = var2;
      }
   }

   public Object remove(int var1) {
      Entry[] var6 = this.table;
      int var2 = (Integer.MAX_VALUE & var1) % var6.length;
      Entry var3 = var6[var2];

      Entry var5;
      for(Entry var4 = null; var3 != null; var3 = var5) {
         if (var3.hash == var1) {
            if (var4 != null) {
               var4.next = var3.next;
            } else {
               var6[var2] = var3.next;
            }

            --this.count;
            Object var7 = var3.value;
            var3.value = null;
            return var7;
         }

         var5 = var3.next;
         var4 = var3;
      }

      return null;
   }

   public int size() {
      return this.count;
   }

   private static class Entry {
      int hash;
      int key;
      Entry next;
      Object value;

      protected Entry(int var1, int var2, Object var3, Entry var4) {
         this.hash = var1;
         this.key = var2;
         this.value = var3;
         this.next = var4;
      }
   }
}
