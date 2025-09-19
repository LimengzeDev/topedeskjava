package com.google.zxing.common;

import java.util.Arrays;

public final class BitArray implements Cloneable {
   private int[] bits;
   private int size;

   public BitArray() {
      this.size = 0;
      this.bits = new int[1];
   }

   public BitArray(int var1) {
      this.size = var1;
      this.bits = makeArray(var1);
   }

   BitArray(int[] var1, int var2) {
      this.bits = var1;
      this.size = var2;
   }

   private void ensureCapacity(int var1) {
      if (var1 > this.bits.length << 5) {
         int[] var2 = makeArray(var1);
         int[] var3 = this.bits;
         System.arraycopy(var3, 0, var2, 0, var3.length);
         this.bits = var2;
      }

   }

   private static int[] makeArray(int var0) {
      return new int[(var0 + 31) / 32];
   }

   public void appendBit(boolean var1) {
      this.ensureCapacity(this.size + 1);
      if (var1) {
         int[] var4 = this.bits;
         int var3 = this.size;
         int var2 = var3 / 32;
         var4[var2] |= 1 << (var3 & 31);
      }

      ++this.size;
   }

   public void appendBitArray(BitArray var1) {
      int var3 = var1.size;
      this.ensureCapacity(this.size + var3);

      for(int var2 = 0; var2 < var3; ++var2) {
         this.appendBit(var1.get(var2));
      }

   }

   public void appendBits(int var1, int var2) {
      if (var2 >= 0 && var2 <= 32) {
         this.ensureCapacity(this.size + var2);

         while(var2 > 0) {
            boolean var3 = true;
            if ((var1 >> var2 - 1 & 1) != 1) {
               var3 = false;
            }

            this.appendBit(var3);
            --var2;
         }

      } else {
         throw new IllegalArgumentException("Num bits must be between 0 and 32");
      }
   }

   public void clear() {
      int var2 = this.bits.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         this.bits[var1] = 0;
      }

   }

   public BitArray clone() {
      return new BitArray((int[])this.bits.clone(), this.size);
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof BitArray)) {
         return false;
      } else {
         BitArray var2 = (BitArray)var1;
         return this.size == var2.size && Arrays.equals(this.bits, var2.bits);
      }
   }

   public void flip(int var1) {
      int[] var3 = this.bits;
      int var2 = var1 / 32;
      var3[var2] ^= 1 << (var1 & 31);
   }

   public boolean get(int var1) {
      return (1 << (var1 & 31) & this.bits[var1 / 32]) != 0;
   }

   public int[] getBitArray() {
      return this.bits;
   }

   public int getNextSet(int var1) {
      int var2 = this.size;
      if (var1 >= var2) {
         return var2;
      } else {
         int var3 = var1 / 32;
         var2 = this.bits[var3];
         var2 &= -(1 << (var1 & 31));

         int[] var4;
         for(var1 = var3; var2 == 0; var2 = var4[var1]) {
            ++var1;
            var4 = this.bits;
            if (var1 == var4.length) {
               return this.size;
            }
         }

         var2 = (var1 << 5) + Integer.numberOfTrailingZeros(var2);
         var1 = this.size;
         if (var2 > var1) {
            return var1;
         } else {
            return var2;
         }
      }
   }

   public int getNextUnset(int var1) {
      int var2 = this.size;
      if (var1 >= var2) {
         return var2;
      } else {
         var2 = var1 / 32;
         int var3 = this.bits[var2];

         int[] var4;
         for(var1 = -(1 << (var1 & 31)) & ~var3; var1 == 0; var1 = ~var4[var2]) {
            ++var2;
            var4 = this.bits;
            if (var2 == var4.length) {
               return this.size;
            }
         }

         var2 = (var2 << 5) + Integer.numberOfTrailingZeros(var1);
         var1 = this.size;
         if (var2 > var1) {
            return var1;
         } else {
            return var2;
         }
      }
   }

   public int getSize() {
      return this.size;
   }

   public int getSizeInBytes() {
      return (this.size + 7) / 8;
   }

   public int hashCode() {
      return this.size * 31 + Arrays.hashCode(this.bits);
   }

   public boolean isRange(int var1, int var2, boolean var3) {
      if (var2 >= var1 && var1 >= 0 && var2 <= this.size) {
         if (var2 == var1) {
            return true;
         } else {
            int var7 = var2 - 1;
            int var6 = var1 / 32;
            int var8 = var7 / 32;

            for(int var4 = var6; var4 <= var8; ++var4) {
               int var5 = 31;
               if (var4 > var6) {
                  var2 = 0;
               } else {
                  var2 = var1 & 31;
               }

               if (var4 >= var8) {
                  var5 = 31 & var7;
               }

               var5 = (2 << var5) - (1 << var2);
               int var9 = this.bits[var4];
               if (var3) {
                  var2 = var5;
               } else {
                  var2 = 0;
               }

               if ((var9 & var5) != var2) {
                  return false;
               }
            }

            return true;
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void reverse() {
      int[] var8 = new int[this.bits.length];
      int var2 = (this.size - 1) / 32;
      int var3 = var2 + 1;

      int var1;
      for(var1 = 0; var1 < var3; ++var1) {
         long var6 = (long)this.bits[var1];
         var6 = (var6 & 1431655765L) << 1 | var6 >> 1 & 1431655765L;
         var6 = (var6 & 858993459L) << 2 | var6 >> 2 & 858993459L;
         var6 = (var6 & 252645135L) << 4 | var6 >> 4 & 252645135L;
         var6 = (var6 & 16711935L) << 8 | var6 >> 8 & 16711935L;
         var8[var2 - var1] = (int)((var6 & 65535L) << 16 | var6 >> 16 & 65535L);
      }

      var2 = this.size;
      var1 = var3 << 5;
      if (var2 != var1) {
         int var4 = var1 - var2;
         var2 = var8[0] >>> var4;

         for(var1 = 1; var1 < var3; ++var1) {
            int var5 = var8[var1];
            var8[var1 - 1] = var2 | var5 << 32 - var4;
            var2 = var5 >>> var4;
         }

         var8[var3 - 1] = var2;
      }

      this.bits = var8;
   }

   public void set(int var1) {
      int[] var3 = this.bits;
      int var2 = var1 / 32;
      var3[var2] |= 1 << (var1 & 31);
   }

   public void setBulk(int var1, int var2) {
      this.bits[var1 / 32] = var2;
   }

   public void setRange(int var1, int var2) {
      if (var2 >= var1 && var1 >= 0 && var2 <= this.size) {
         if (var2 != var1) {
            int var6 = var2 - 1;
            int var5 = var1 / 32;
            int var7 = var6 / 32;

            for(var2 = var5; var2 <= var7; ++var2) {
               int var4 = 31;
               int var3;
               if (var2 > var5) {
                  var3 = 0;
               } else {
                  var3 = var1 & 31;
               }

               if (var2 >= var7) {
                  var4 = 31 & var6;
               }

               int[] var8 = this.bits;
               var8[var2] |= (2 << var4) - (1 << var3);
            }

         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public void toBytes(int var1, byte[] var2, int var3, int var4) {
      int var6 = 0;
      int var5 = var1;

      for(var1 = var6; var1 < var4; ++var1) {
         var6 = 0;

         int var7;
         int var8;
         for(var7 = 0; var6 < 8; var7 = var8) {
            var8 = var7;
            if (this.get(var5)) {
               var8 = var7 | 1 << 7 - var6;
            }

            ++var5;
            ++var6;
         }

         var2[var3 + var1] = (byte)var7;
      }

   }

   public String toString() {
      int var2 = this.size;
      StringBuilder var3 = new StringBuilder(var2 + var2 / 8 + 1);

      for(var2 = 0; var2 < this.size; ++var2) {
         if ((var2 & 7) == 0) {
            var3.append(' ');
         }

         char var1;
         if (this.get(var2)) {
            var1 = 'X';
         } else {
            var1 = '.';
         }

         var3.append(var1);
      }

      return var3.toString();
   }

   public void xor(BitArray var1) {
      if (this.size != var1.size) {
         throw new IllegalArgumentException("Sizes don't match");
      } else {
         int var2 = 0;

         while(true) {
            int[] var3 = this.bits;
            if (var2 >= var3.length) {
               return;
            }

            var3[var2] ^= var1.bits[var2];
            ++var2;
         }
      }
   }
}
