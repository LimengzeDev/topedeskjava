package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import java.lang.reflect.Array;
import java.util.Arrays;

final class Bzip2HuffmanStageEncoder {
   private static final int HUFFMAN_HIGH_SYMBOL_COST = 15;
   private final int[][] huffmanCodeLengths;
   private final int[][] huffmanMergedCodeSymbols;
   private final int mtfAlphabetSize;
   private final char[] mtfBlock;
   private final int mtfLength;
   private final int[] mtfSymbolFrequencies;
   private final byte[] selectors;
   private final Bzip2BitWriter writer;

   Bzip2HuffmanStageEncoder(Bzip2BitWriter var1, char[] var2, int var3, int var4, int[] var5) {
      Class var7 = Integer.TYPE;
      super();
      this.writer = var1;
      this.mtfBlock = var2;
      this.mtfLength = var3;
      this.mtfAlphabetSize = var4;
      this.mtfSymbolFrequencies = var5;
      int var6 = selectTableCount(var3);
      this.huffmanCodeLengths = (int[][])Array.newInstance(var7, new int[]{var6, var4});
      this.huffmanMergedCodeSymbols = (int[][])Array.newInstance(var7, new int[]{var6, var4});
      this.selectors = new byte[(var3 + 50 - 1) / 50];
   }

   private void assignHuffmanCodeSymbols() {
      int[][] var11 = this.huffmanMergedCodeSymbols;
      int[][] var10 = this.huffmanCodeLengths;
      int var8 = this.mtfAlphabetSize;
      int var7 = var10.length;

      for(int var2 = 0; var2 < var7; ++var2) {
         int[] var9 = var10[var2];
         int var1 = 32;
         int var4 = 0;

         int var3;
         int var5;
         int var6;
         for(var3 = 0; var4 < var8; var3 = var5) {
            var6 = var9[var4];
            var5 = var3;
            if (var6 > var3) {
               var5 = var6;
            }

            var3 = var1;
            if (var6 < var1) {
               var3 = var6;
            }

            ++var4;
            var1 = var3;
         }

         byte var12 = 0;
         var4 = var1;

         for(var1 = var12; var4 <= var3; ++var4) {
            for(var5 = 0; var5 < var8; var1 = var6) {
               var6 = var1;
               if ((var10[var2][var5] & 255) == var4) {
                  var11[var2][var5] = var4 << 24 | var1;
                  var6 = var1 + 1;
               }

               ++var5;
            }

            var1 <<= 1;
         }
      }

   }

   private static void generateHuffmanCodeLengths(int var0, int[] var1, int[] var2) {
      int[] var6 = new int[var0];
      int[] var5 = new int[var0];
      byte var4 = 0;

      int var3;
      for(var3 = 0; var3 < var0; ++var3) {
         var6[var3] = var1[var3] << 9 | var3;
      }

      Arrays.sort(var6);

      for(var3 = 0; var3 < var0; ++var3) {
         var5[var3] = var6[var3] >>> 9;
      }

      Bzip2HuffmanAllocator.allocateHuffmanCodeLengths(var5, 20);

      for(var3 = var4; var3 < var0; ++var3) {
         var2[var6[var3] & 511] = var5[var3];
      }

   }

   private void generateHuffmanOptimisationSeeds() {
      int[][] var12 = this.huffmanCodeLengths;
      int[] var13 = this.mtfSymbolFrequencies;
      int var8 = this.mtfAlphabetSize;
      int var7 = var12.length;
      int var5 = this.mtfLength;
      int var1 = -1;

      for(int var4 = 0; var4 < var7; ++var4) {
         int var10 = var7 - var4;
         int var6 = var5 / var10;
         int var9 = var1 + 1;
         int var3 = 0;

         int var2;
         for(var2 = var1; var3 < var6 && var2 < var8 - 1; var3 += var13[var2]) {
            ++var2;
         }

         var1 = var2;
         var6 = var3;
         if (var2 > var9) {
            var1 = var2;
            var6 = var3;
            if (var4 != 0) {
               var1 = var2;
               var6 = var3;
               if (var4 != var7 - 1) {
                  var1 = var2;
                  var6 = var3;
                  if ((var10 & 1) == 0) {
                     var6 = var3 - var13[var2];
                     var1 = var2 - 1;
                  }
               }
            }
         }

         int[] var11 = var12[var4];

         for(var2 = 0; var2 < var8; ++var2) {
            if (var2 < var9 || var2 > var1) {
               var11[var2] = 15;
            }
         }

         var5 -= var6;
      }

   }

   private void optimiseSelectorsAndHuffmanTables(boolean var1) {
      char[] var15 = this.mtfBlock;
      byte[] var14 = this.selectors;
      int[][] var16 = this.huffmanCodeLengths;
      int var11 = this.mtfLength;
      int var9 = this.mtfAlphabetSize;
      int var10 = var16.length;
      int[][] var13 = new int[var10][var9];
      int var4 = 0;

      int var6;
      for(int var5 = 0; var4 < var11; var5 = var6) {
         int var12 = Math.min(var4 + 50, var11) - 1;
         short[] var17 = new short[var10];

         short var8;
         for(var6 = var4; var6 <= var12; ++var6) {
            var8 = (short)var15[var6];

            for(int var7 = 0; var7 < var10; ++var7) {
               var17[var7] = (short)(var17[var7] + var16[var7][var8]);
            }
         }

         short var18 = var17[0];
         byte var2 = 1;

         byte var3;
         short var20;
         for(var3 = 0; var2 < var10; var18 = var20) {
            var8 = var17[var2];
            var20 = var18;
            if (var8 < var18) {
               var20 = var8;
               var3 = var2;
            }

            ++var2;
         }

         for(int[] var21 = var13[var3]; var4 <= var12; ++var4) {
            char var19 = var15[var4];
            int var10002 = var21[var19]++;
         }

         var6 = var5;
         if (var1) {
            var14[var5] = var3;
            var6 = var5 + 1;
         }

         var4 = var12 + 1;
      }

      for(var4 = 0; var4 < var10; ++var4) {
         generateHuffmanCodeLengths(var9, var13[var4], var16[var4]);
      }

   }

   private static int selectTableCount(int var0) {
      if (var0 >= 2400) {
         return 6;
      } else if (var0 >= 1200) {
         return 5;
      } else if (var0 >= 600) {
         return 4;
      } else {
         return var0 >= 200 ? 3 : 2;
      }
   }

   private void writeBlockData(ByteBuf var1) {
      Bzip2BitWriter var11 = this.writer;
      int[][] var7 = this.huffmanMergedCodeSymbols;
      byte[] var9 = this.selectors;
      char[] var10 = this.mtfBlock;
      int var4 = this.mtfLength;
      int var3 = 0;

      for(int var2 = 0; var3 < var4; ++var2) {
         int var5 = Math.min(var3 + 50, var4);

         for(int[] var8 = var7[var9[var2]]; var3 <= var5 - 1; ++var3) {
            int var6 = var8[var10[var3]];
            var11.writeBits(var1, var6 >>> 24, (long)var6);
         }
      }

   }

   private void writeSelectorsAndHuffmanTables(ByteBuf var1) {
      Bzip2BitWriter var9 = this.writer;
      byte[] var11 = this.selectors;
      int var3 = var11.length;
      int[][] var10 = this.huffmanCodeLengths;
      int var2 = var10.length;
      int var4 = this.mtfAlphabetSize;
      var9.writeBits(var1, 3, (long)var2);
      var9.writeBits(var1, 15, (long)var3);
      Bzip2MoveToFrontTable var12 = new Bzip2MoveToFrontTable();
      var3 = var11.length;

      for(var2 = 0; var2 < var3; ++var2) {
         var9.writeUnary(var1, var12.valueToFront(var11[var2]));
      }

      int var8 = var10.length;

      for(var2 = 0; var2 < var8; ++var2) {
         int[] var13 = var10[var2];
         int var6 = var13[0];
         var9.writeBits(var1, 5, (long)var6);

         int var7;
         for(var3 = 0; var3 < var4; var6 = var7) {
            var7 = var13[var3];
            byte var5;
            if (var6 < var7) {
               var5 = 2;
            } else {
               var5 = 3;
            }

            for(var6 = Math.abs(var7 - var6); var6 > 0; --var6) {
               var9.writeBits(var1, 2, (long)var5);
            }

            var9.writeBoolean(var1, false);
            ++var3;
         }
      }

   }

   void encode(ByteBuf var1) {
      this.generateHuffmanOptimisationSeeds();

      for(int var2 = 3; var2 >= 0; --var2) {
         boolean var3;
         if (var2 == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         this.optimiseSelectorsAndHuffmanTables(var3);
      }

      this.assignHuffmanCodeSymbols();
      this.writeSelectorsAndHuffmanTables(var1);
      this.writeBlockData(var1);
   }
}
