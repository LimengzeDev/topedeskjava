package com.google.zxing.common;

import java.util.Arrays;

public final class BitMatrix implements Cloneable {
   private final int[] bits;
   private final int height;
   private final int rowSize;
   private final int width;

   public BitMatrix(int var1) {
      this(var1, var1);
   }

   public BitMatrix(int var1, int var2) {
      if (var1 > 0 && var2 > 0) {
         this.width = var1;
         this.height = var2;
         var1 = (var1 + 31) / 32;
         this.rowSize = var1;
         this.bits = new int[var1 * var2];
      } else {
         throw new IllegalArgumentException("Both dimensions must be greater than 0");
      }
   }

   private BitMatrix(int var1, int var2, int var3, int[] var4) {
      this.width = var1;
      this.height = var2;
      this.rowSize = var3;
      this.bits = var4;
   }

   private String buildToString(String var1, String var2, String var3) {
      StringBuilder var7 = new StringBuilder(this.height * (this.width + 1));

      for(int var4 = 0; var4 < this.height; ++var4) {
         for(int var5 = 0; var5 < this.width; ++var5) {
            String var6;
            if (this.get(var5, var4)) {
               var6 = var1;
            } else {
               var6 = var2;
            }

            var7.append(var6);
         }

         var7.append(var3);
      }

      return var7.toString();
   }

   public static BitMatrix parse(String var0, String var1, String var2) {
      if (var0 == null) {
         throw new IllegalArgumentException();
      } else {
         boolean[] var12 = new boolean[var0.length()];
         byte var11 = 0;
         int var6 = 0;
         int var4 = 0;
         int var7 = 0;
         int var3 = -1;
         int var5 = 0;

         while(true) {
            int var8;
            while(var6 < var0.length()) {
               if (var0.charAt(var6) != '\n' && var0.charAt(var6) != '\r') {
                  if (var0.substring(var6, var1.length() + var6).equals(var1)) {
                     var6 += var1.length();
                     var12[var4] = true;
                  } else {
                     if (!var0.substring(var6, var2.length() + var6).equals(var2)) {
                        StringBuilder var14 = new StringBuilder("illegal character encountered: ");
                        var14.append(var0.substring(var6));
                        throw new IllegalArgumentException(var14.toString());
                     }

                     var6 += var2.length();
                     var12[var4] = false;
                  }

                  ++var4;
               } else {
                  var8 = var7;
                  int var9 = var3;
                  int var10 = var5;
                  if (var4 > var7) {
                     if (var3 == -1) {
                        var3 = var4 - var7;
                     } else if (var4 - var7 != var3) {
                        throw new IllegalArgumentException("row lengths do not match");
                     }

                     var10 = var5 + 1;
                     var8 = var4;
                     var9 = var3;
                  }

                  ++var6;
                  var7 = var8;
                  var3 = var9;
                  var5 = var10;
               }
            }

            var6 = var3;
            var8 = var5;
            if (var4 > var7) {
               if (var3 == -1) {
                  var3 = var4 - var7;
               } else if (var4 - var7 != var3) {
                  throw new IllegalArgumentException("row lengths do not match");
               }

               var8 = var5 + 1;
               var6 = var3;
            }

            BitMatrix var13 = new BitMatrix(var6, var8);

            for(var3 = var11; var3 < var4; ++var3) {
               if (var12[var3]) {
                  var13.set(var3 % var6, var3 / var6);
               }
            }

            return var13;
         }
      }
   }

   public static BitMatrix parse(boolean[][] var0) {
      int var3 = var0.length;
      int var4 = var0[0].length;
      BitMatrix var5 = new BitMatrix(var4, var3);

      for(int var1 = 0; var1 < var3; ++var1) {
         boolean[] var6 = var0[var1];

         for(int var2 = 0; var2 < var4; ++var2) {
            if (var6[var2]) {
               var5.set(var2, var1);
            }
         }
      }

      return var5;
   }

   public void clear() {
      int var2 = this.bits.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         this.bits[var1] = 0;
      }

   }

   public BitMatrix clone() {
      return new BitMatrix(this.width, this.height, this.rowSize, (int[])this.bits.clone());
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof BitMatrix)) {
         return false;
      } else {
         BitMatrix var2 = (BitMatrix)var1;
         return this.width == var2.width && this.height == var2.height && this.rowSize == var2.rowSize && Arrays.equals(this.bits, var2.bits);
      }
   }

   public void flip(int var1, int var2) {
      var2 = var2 * this.rowSize + var1 / 32;
      int[] var3 = this.bits;
      var3[var2] ^= 1 << (var1 & 31);
   }

   public boolean get(int var1, int var2) {
      int var3 = this.rowSize;
      int var4 = var1 / 32;
      return (this.bits[var2 * var3 + var4] >>> (var1 & 31) & 1) != 0;
   }

   public int[] getBottomRightOnBit() {
      int var1;
      for(var1 = this.bits.length - 1; var1 >= 0 && this.bits[var1] == 0; --var1) {
      }

      if (var1 < 0) {
         return null;
      } else {
         int var4 = this.rowSize;
         int var5 = var1 / var4;
         int var3 = this.bits[var1];

         int var2;
         for(var2 = 31; var3 >>> var2 == 0; --var2) {
         }

         return new int[]{(var1 % var4 << 5) + var2, var5};
      }
   }

   public int[] getEnclosingRectangle() {
      int var3 = this.width;
      int var4 = this.height;
      int var7 = -1;
      int var5 = -1;

      for(int var1 = 0; var1 < this.height; ++var1) {
         int var6 = 0;

         while(true) {
            int var2 = this.rowSize;
            if (var6 >= var2) {
               break;
            }

            int var12 = this.bits[var2 * var1 + var6];
            int var9 = var3;
            int var11 = var4;
            int var10 = var7;
            int var8 = var5;
            if (var12 != 0) {
               var2 = var4;
               if (var1 < var4) {
                  var2 = var1;
               }

               var4 = var5;
               if (var1 > var5) {
                  var4 = var1;
               }

               int var13 = var6 << 5;
               var5 = var3;
               if (var13 < var3) {
                  for(var5 = 0; var12 << 31 - var5 == 0; ++var5) {
                  }

                  var8 = var5 + var13;
                  var5 = var3;
                  if (var8 < var3) {
                     var5 = var8;
                  }
               }

               var9 = var5;
               var11 = var2;
               var10 = var7;
               var8 = var4;
               if (var13 + 31 > var7) {
                  for(var3 = 31; var12 >>> var3 == 0; --var3) {
                  }

                  var3 += var13;
                  var9 = var5;
                  var11 = var2;
                  var10 = var7;
                  var8 = var4;
                  if (var3 > var7) {
                     var10 = var3;
                     var8 = var4;
                     var11 = var2;
                     var9 = var5;
                  }
               }
            }

            ++var6;
            var3 = var9;
            var4 = var11;
            var7 = var10;
            var5 = var8;
         }
      }

      if (var7 >= var3 && var5 >= var4) {
         return new int[]{var3, var4, var7 - var3 + 1, var5 - var4 + 1};
      } else {
         return null;
      }
   }

   public int getHeight() {
      return this.height;
   }

   public BitArray getRow(int var1, BitArray var2) {
      if (var2 != null && var2.getSize() >= this.width) {
         var2.clear();
      } else {
         var2 = new BitArray(this.width);
      }

      int var4 = this.rowSize;

      for(int var3 = 0; var3 < this.rowSize; ++var3) {
         var2.setBulk(var3 << 5, this.bits[var1 * var4 + var3]);
      }

      return var2;
   }

   public int getRowSize() {
      return this.rowSize;
   }

   public int[] getTopLeftOnBit() {
      int var1 = 0;

      while(true) {
         int[] var6 = this.bits;
         if (var1 >= var6.length || var6[var1] != 0) {
            if (var1 == var6.length) {
               return null;
            } else {
               int var5 = this.rowSize;
               int var4 = var1 / var5;
               int var3 = var6[var1];

               int var2;
               for(var2 = 0; var3 << 31 - var2 == 0; ++var2) {
               }

               return new int[]{(var1 % var5 << 5) + var2, var4};
            }
         }

         ++var1;
      }
   }

   public int getWidth() {
      return this.width;
   }

   public int hashCode() {
      int var1 = this.width;
      return (((var1 * 31 + var1) * 31 + this.height) * 31 + this.rowSize) * 31 + Arrays.hashCode(this.bits);
   }

   public void rotate180() {
      int var1 = this.getWidth();
      int var2 = this.getHeight();
      BitArray var5 = new BitArray(var1);
      BitArray var4 = new BitArray(var1);

      for(var1 = 0; var1 < (var2 + 1) / 2; ++var1) {
         var5 = this.getRow(var1, var5);
         int var3 = var2 - 1 - var1;
         var4 = this.getRow(var3, var4);
         var5.reverse();
         var4.reverse();
         this.setRow(var1, var4);
         this.setRow(var3, var5);
      }

   }

   public void set(int var1, int var2) {
      var2 = var2 * this.rowSize + var1 / 32;
      int[] var3 = this.bits;
      var3[var2] |= 1 << (var1 & 31);
   }

   public void setRegion(int var1, int var2, int var3, int var4) {
      if (var2 >= 0 && var1 >= 0) {
         if (var4 > 0 && var3 > 0) {
            int var5 = var3 + var1;
            var4 += var2;
            if (var4 <= this.height && var5 <= this.width) {
               while(var2 < var4) {
                  int var6 = this.rowSize;

                  for(var3 = var1; var3 < var5; ++var3) {
                     int[] var8 = this.bits;
                     int var7 = var3 / 32 + var6 * var2;
                     var8[var7] |= 1 << (var3 & 31);
                  }

                  ++var2;
               }

            } else {
               throw new IllegalArgumentException("The region must fit inside the matrix");
            }
         } else {
            throw new IllegalArgumentException("Height and width must be at least 1");
         }
      } else {
         throw new IllegalArgumentException("Left and top must be nonnegative");
      }
   }

   public void setRow(int var1, BitArray var2) {
      int[] var5 = var2.getBitArray();
      int[] var4 = this.bits;
      int var3 = this.rowSize;
      System.arraycopy(var5, 0, var4, var1 * var3, var3);
   }

   public String toString() {
      return this.toString("X ", "  ");
   }

   public String toString(String var1, String var2) {
      return this.buildToString(var1, var2, "\n");
   }

   @Deprecated
   public String toString(String var1, String var2, String var3) {
      return this.buildToString(var1, var2, var3);
   }

   public void unset(int var1, int var2) {
      var2 = var2 * this.rowSize + var1 / 32;
      int[] var3 = this.bits;
      var3[var2] &= ~(1 << (var1 & 31));
   }

   public void xor(BitMatrix var1) {
      if (this.width == var1.getWidth() && this.height == var1.getHeight() && this.rowSize == var1.getRowSize()) {
         BitArray var6 = new BitArray(this.width);

         for(int var2 = 0; var2 < this.height; ++var2) {
            int var4 = this.rowSize;
            int[] var7 = var1.getRow(var2, var6).getBitArray();

            for(int var3 = 0; var3 < this.rowSize; ++var3) {
               int[] var8 = this.bits;
               int var5 = var4 * var2 + var3;
               var8[var5] ^= var7[var3];
            }
         }

      } else {
         throw new IllegalArgumentException("input matrix dimensions do not match");
      }
   }
}
