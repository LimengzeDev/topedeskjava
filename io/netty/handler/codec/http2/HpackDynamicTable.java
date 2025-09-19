package io.netty.handler.codec.http2;

final class HpackDynamicTable {
   private long capacity = -1L;
   int head;
   HpackHeaderField[] hpackHeaderFields;
   private long size;
   int tail;

   HpackDynamicTable(long var1) {
      this.setCapacity(var1);
   }

   public void add(HpackHeaderField var1) {
      long var3 = (long)var1.size();
      if (var3 > this.capacity) {
         this.clear();
      } else {
         while(true) {
            long var7 = this.capacity;
            long var5 = this.size;
            if (var7 - var5 >= var3) {
               HpackHeaderField[] var9 = this.hpackHeaderFields;
               int var2 = this.head++;
               var9[var2] = var1;
               this.size = var5 + (long)var1.size();
               if (this.head == this.hpackHeaderFields.length) {
                  this.head = 0;
               }

               return;
            }

            this.remove();
         }
      }
   }

   public long capacity() {
      return this.capacity;
   }

   public void clear() {
      while(true) {
         int var2 = this.tail;
         if (var2 == this.head) {
            this.head = 0;
            this.tail = 0;
            this.size = 0L;
            return;
         }

         HpackHeaderField[] var3 = this.hpackHeaderFields;
         int var1 = var2 + 1;
         this.tail = var1;
         var3[var2] = null;
         if (var1 == var3.length) {
            this.tail = 0;
         }
      }
   }

   public HpackHeaderField getEntry(int var1) {
      if (var1 > 0 && var1 <= this.length()) {
         var1 = this.head - var1;
         if (var1 < 0) {
            HpackHeaderField[] var2 = this.hpackHeaderFields;
            return var2[var1 + var2.length];
         } else {
            return this.hpackHeaderFields[var1];
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int length() {
      int var1 = this.head;
      int var2 = this.tail;
      if (var1 < var2) {
         var1 += this.hpackHeaderFields.length - var2;
      } else {
         var1 -= var2;
      }

      return var1;
   }

   public HpackHeaderField remove() {
      HpackHeaderField var4 = this.hpackHeaderFields[this.tail];
      if (var4 == null) {
         return null;
      } else {
         this.size -= (long)var4.size();
         HpackHeaderField[] var3 = this.hpackHeaderFields;
         int var1 = this.tail;
         int var2 = var1 + 1;
         this.tail = var2;
         var3[var1] = null;
         if (var2 == var3.length) {
            this.tail = 0;
         }

         return var4;
      }
   }

   public void setCapacity(long var1) {
      long var10;
      int var3 = (var10 = var1 - 0L) == 0L ? 0 : (var10 < 0L ? -1 : 1);
      if (var3 >= 0 && var1 <= 4294967295L) {
         if (this.capacity != var1) {
            this.capacity = var1;
            if (var3 == 0) {
               this.clear();
            } else {
               while(this.size > var1) {
                  this.remove();
               }
            }

            int var4 = (int)(var1 / 32L);
            var3 = var4;
            if (var1 % 32L != 0L) {
               var3 = var4 + 1;
            }

            HpackHeaderField[] var9 = this.hpackHeaderFields;
            if (var9 == null || var9.length != var3) {
               HpackHeaderField[] var8 = new HpackHeaderField[var3];
               int var6 = this.length();
               var3 = this.tail;

               for(var4 = 0; var4 < var6; ++var4) {
                  var9 = this.hpackHeaderFields;
                  int var5 = var3 + 1;
                  var8[var4] = var9[var3];
                  if (var5 == var9.length) {
                     var3 = 0;
                  } else {
                     var3 = var5;
                  }
               }

               this.tail = 0;
               this.head = 0 + var6;
               this.hpackHeaderFields = var8;
            }
         }
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append("capacity is invalid: ");
         var7.append(var1);
         throw new IllegalArgumentException(var7.toString());
      }
   }

   public long size() {
      return this.size;
   }
}
