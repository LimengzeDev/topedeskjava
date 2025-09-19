package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;
import java.util.Iterator;
import java.util.LinkedList;

final class State {
   static final State INITIAL_STATE;
   private final int binaryShiftByteCount;
   private final int bitCount;
   private final int mode;
   private final Token token;

   static {
      INITIAL_STATE = new State(Token.EMPTY, 0, 0, 0);
   }

   private State(Token var1, int var2, int var3, int var4) {
      this.token = var1;
      this.mode = var2;
      this.binaryShiftByteCount = var3;
      this.bitCount = var4;
   }

   private static int calculateBinaryShiftCost(State var0) {
      int var1 = var0.binaryShiftByteCount;
      if (var1 > 62) {
         return 21;
      } else if (var1 > 31) {
         return 20;
      } else {
         return var1 > 0 ? 10 : 0;
      }
   }

   State addBinaryShiftChar(int var1) {
      int var2;
      int var3;
      int var4;
      Token var6;
      label28: {
         Token var7 = this.token;
         int var5 = this.mode;
         var2 = this.bitCount;
         if (var5 != 4) {
            var6 = var7;
            var4 = var5;
            var3 = var2;
            if (var5 != 2) {
               break label28;
            }
         }

         var4 = HighLevelEncoder.LATCH_TABLE[var5][0];
         var3 = var4 >> 16;
         var6 = var7.add('\uffff' & var4, var3);
         var3 += var2;
         var4 = 0;
      }

      var2 = this.binaryShiftByteCount;
      byte var8;
      if (var2 != 0 && var2 != 31) {
         if (var2 == 62) {
            var8 = 9;
         } else {
            var8 = 8;
         }
      } else {
         var8 = 18;
      }

      State var10 = new State(var6, var4, this.binaryShiftByteCount + 1, var3 + var8);
      State var9 = var10;
      if (var10.binaryShiftByteCount == 2078) {
         var9 = var10.endBinaryShift(var1 + 1);
      }

      return var9;
   }

   State endBinaryShift(int var1) {
      int var2 = this.binaryShiftByteCount;
      return var2 == 0 ? this : new State(this.token.addBinaryShift(var1 - var2, var2), this.mode, 0, this.bitCount);
   }

   int getBinaryShiftByteCount() {
      return this.binaryShiftByteCount;
   }

   int getBitCount() {
      return this.bitCount;
   }

   int getMode() {
      return this.mode;
   }

   Token getToken() {
      return this.token;
   }

   boolean isBetterThanOrEqualTo(State var1) {
      int var3 = this.bitCount + (HighLevelEncoder.LATCH_TABLE[this.mode][var1.mode] >> 16);
      int var4 = this.binaryShiftByteCount;
      int var5 = var1.binaryShiftByteCount;
      int var2;
      if (var4 < var5) {
         var2 = var3 + (calculateBinaryShiftCost(var1) - calculateBinaryShiftCost(this));
      } else {
         var2 = var3;
         if (var4 > var5) {
            var2 = var3;
            if (var5 > 0) {
               var2 = var3 + 10;
            }
         }
      }

      return var2 <= var1.bitCount;
   }

   State latchAndAppend(int var1, int var2) {
      int var4 = this.bitCount;
      Token var7 = this.token;
      int var3 = var4;
      Token var6 = var7;
      if (var1 != this.mode) {
         var3 = HighLevelEncoder.LATCH_TABLE[this.mode][var1];
         int var5 = var3 >> 16;
         var6 = var7.add('\uffff' & var3, var5);
         var3 = var4 + var5;
      }

      byte var8;
      if (var1 == 2) {
         var8 = 4;
      } else {
         var8 = 5;
      }

      return new State(var6.add(var2, var8), var1, 0, var3 + var8);
   }

   State shiftAndAppend(int var1, int var2) {
      Token var4 = this.token;
      byte var3;
      if (this.mode == 2) {
         var3 = 4;
      } else {
         var3 = 5;
      }

      return new State(var4.add(HighLevelEncoder.SHIFT_TABLE[this.mode][var1], var3).add(var2, 5), this.mode, 0, this.bitCount + var3 + 5);
   }

   BitArray toBitArray(byte[] var1) {
      LinkedList var3 = new LinkedList();

      for(Token var2 = this.endBinaryShift(var1.length).token; var2 != null; var2 = var2.getPrevious()) {
         var3.addFirst(var2);
      }

      BitArray var4 = new BitArray();
      Iterator var5 = var3.iterator();

      while(var5.hasNext()) {
         ((Token)var5.next()).appendTo(var4, var1);
      }

      return var4;
   }

   public String toString() {
      return String.format("%s bits=%d bytes=%d", HighLevelEncoder.MODE_NAMES[this.mode], this.bitCount, this.binaryShiftByteCount);
   }
}
