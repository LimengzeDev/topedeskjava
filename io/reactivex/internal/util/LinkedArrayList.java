package io.reactivex.internal.util;

import java.util.ArrayList;

public class LinkedArrayList {
   final int capacityHint;
   Object[] head;
   int indexInTail;
   volatile int size;
   Object[] tail;

   public LinkedArrayList(int var1) {
      this.capacityHint = var1;
   }

   public void add(Object var1) {
      Object[] var4;
      if (this.size == 0) {
         var4 = new Object[this.capacityHint + 1];
         this.head = var4;
         this.tail = var4;
         var4[0] = var1;
         this.indexInTail = 1;
         this.size = 1;
      } else {
         int var2 = this.indexInTail;
         int var3 = this.capacityHint;
         if (var2 == var3) {
            var4 = new Object[var3 + 1];
            var4[0] = var1;
            this.tail[var3] = var4;
            this.tail = var4;
            this.indexInTail = 1;
            ++this.size;
         } else {
            this.tail[var2] = var1;
            this.indexInTail = var2 + 1;
            ++this.size;
         }
      }

   }

   public Object[] head() {
      return this.head;
   }

   public int size() {
      return this.size;
   }

   public String toString() {
      int var5 = this.capacityHint;
      int var6 = this.size;
      ArrayList var8 = new ArrayList(var6 + 1);
      Object[] var7 = this.head();
      int var1 = 0;

      while(true) {
         int var2 = 0;
         int var3 = var1;

         int var4;
         do {
            if (var3 >= var6) {
               return var8.toString();
            }

            var8.add(var7[var2]);
            var1 = var3 + 1;
            var4 = var2 + 1;
            var3 = var1;
            var2 = var4;
         } while(var4 != var5);

         var7 = (Object[])var7[var5];
      }
   }
}
