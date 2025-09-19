package io.netty.handler.codec.compression;

import java.lang.reflect.Array;

final class Bzip2HuffmanStageDecoder {
   final int alphabetSize;
   private final int[][] codeBases;
   private final int[][] codeLimits;
   private final int[][] codeSymbols;
   int currentAlpha;
   int currentGroup;
   int currentLength;
   int currentSelector;
   private int currentTable;
   private int groupIndex;
   private int groupPosition;
   private final int[] minimumLengths;
   boolean modifyLength;
   private final Bzip2BitReader reader;
   byte[] selectors;
   final byte[][] tableCodeLengths;
   final Bzip2MoveToFrontTable tableMTF;
   final int totalTables;

   Bzip2HuffmanStageDecoder(Bzip2BitReader var1, int var2, int var3) {
      Class var4 = Integer.TYPE;
      super();
      this.groupIndex = -1;
      this.groupPosition = -1;
      this.tableMTF = new Bzip2MoveToFrontTable();
      this.currentLength = -1;
      this.reader = var1;
      this.totalTables = var2;
      this.alphabetSize = var3;
      this.minimumLengths = new int[var2];
      this.codeBases = (int[][])Array.newInstance(var4, new int[]{var2, 25});
      this.codeLimits = (int[][])Array.newInstance(var4, new int[]{var2, 24});
      this.codeSymbols = (int[][])Array.newInstance(var4, new int[]{var2, 258});
      this.tableCodeLengths = new byte[var2][258];
   }

   void createHuffmanDecodingTables() {
      int var7 = this.alphabetSize;
      int var2 = 0;

      while(true) {
         byte[][] var12 = this.tableCodeLengths;
         if (var2 >= var12.length) {
            this.currentTable = this.selectors[0];
            return;
         }

         int[] var10 = this.codeBases[var2];
         int[] var9 = this.codeLimits[var2];
         int[] var11 = this.codeSymbols[var2];
         byte[] var13 = var12[var2];
         int var1 = 23;
         int var4 = 0;

         int var3;
         int var5;
         for(var3 = 0; var4 < var7; ++var4) {
            var5 = var13[var4];
            var3 = Math.max(var5, var3);
            var1 = Math.min(var5, var1);
         }

         this.minimumLengths[var2] = var1;

         for(var4 = 0; var4 < var7; ++var4) {
            var5 = var13[var4] + 1;
            int var10002 = var10[var5]++;
         }

         var5 = var10[0];

         for(var4 = 1; var4 < 25; ++var4) {
            var5 += var10[var4];
            var10[var4] = var5;
         }

         var5 = var1;

         int var6;
         for(var4 = 0; var5 <= var3; var5 = var6) {
            var6 = var5 + 1;
            int var8 = var10[var6] - var10[var5] + var4;
            var10[var5] = var4 - var10[var5];
            var9[var5] = var8 - 1;
            var4 = var8 << 1;
         }

         for(var5 = 0; var1 <= var3; ++var1) {
            for(var4 = 0; var4 < var7; var5 = var6) {
               var6 = var5;
               if (var13[var4] == var1) {
                  var11[var5] = var4;
                  var6 = var5 + 1;
               }

               ++var4;
            }
         }

         ++var2;
      }
   }

   int nextSymbol() {
      int var1 = this.groupPosition + 1;
      this.groupPosition = var1;
      if (var1 % 50 == 0) {
         var1 = this.groupIndex + 1;
         this.groupIndex = var1;
         byte[] var3 = this.selectors;
         if (var1 == var3.length) {
            throw new DecompressionException("error decoding block");
         }

         this.currentTable = var3[var1] & 255;
      }

      Bzip2BitReader var7 = this.reader;
      var1 = this.currentTable;
      int[] var4 = this.codeLimits[var1];
      int[] var5 = this.codeBases[var1];
      int[] var6 = this.codeSymbols[var1];
      int var2 = this.minimumLengths[var1];

      for(var1 = var7.readBits(var2); var2 <= 23; ++var2) {
         if (var1 <= var4[var2]) {
            return var6[var1 - var5[var2]];
         }

         var1 = var1 << 1 | var7.readBits(1);
      }

      throw new DecompressionException("a valid code was not recognised");
   }
}
