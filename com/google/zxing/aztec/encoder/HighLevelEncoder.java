package com.google.zxing.aztec.encoder;

import com.google.zxing.common.BitArray;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

public final class HighLevelEncoder {
   private static final int[][] CHAR_MAP;
   static final int[][] LATCH_TABLE;
   static final int MODE_DIGIT = 2;
   static final int MODE_LOWER = 1;
   static final int MODE_MIXED = 3;
   static final String[] MODE_NAMES;
   static final int MODE_PUNCT = 4;
   static final int MODE_UPPER = 0;
   static final int[][] SHIFT_TABLE;
   private final byte[] text;

   static {
      Class var2 = Integer.TYPE;
      MODE_NAMES = new String[]{"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};
      LATCH_TABLE = new int[][]{{0, 327708, 327710, 327709, 656318}, {590318, 0, 327710, 327709, 656318}, {262158, 590300, 0, 590301, 932798}, {327709, 327708, 656318, 0, 327710}, {327711, 656380, 656382, 656381, 0}};
      int[][] var3 = (int[][])Array.newInstance(var2, new int[]{5, 256});
      CHAR_MAP = var3;
      var3[0][32] = 1;

      int var0;
      for(var0 = 65; var0 <= 90; ++var0) {
         CHAR_MAP[0][var0] = var0 - 65 + 2;
      }

      CHAR_MAP[1][32] = 1;

      for(var0 = 97; var0 <= 122; ++var0) {
         CHAR_MAP[1][var0] = var0 - 97 + 2;
      }

      CHAR_MAP[2][32] = 1;

      for(var0 = 48; var0 <= 57; ++var0) {
         CHAR_MAP[2][var0] = var0 - 48 + 2;
      }

      var3 = CHAR_MAP;
      var3[2][44] = 12;
      var3[2][46] = 13;

      for(var0 = 0; var0 < 28; CHAR_MAP[3][(new int[]{0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127})[var0]] = var0++) {
      }

      int[] var5 = new int[]{0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};

      for(var0 = 0; var0 < 31; ++var0) {
         if (var5[var0] > 0) {
            CHAR_MAP[4][var5[var0]] = var0;
         }
      }

      int[][] var4 = (int[][])Array.newInstance(var2, new int[]{6, 6});
      SHIFT_TABLE = var4;
      int var1 = var4.length;

      for(var0 = 0; var0 < var1; ++var0) {
         Arrays.fill(var4[var0], -1);
      }

      var4 = SHIFT_TABLE;
      var4[0][4] = 0;
      var4[1][4] = 0;
      var4[1][0] = 28;
      var4[3][4] = 0;
      var4[2][4] = 0;
      var4[2][0] = 15;
   }

   public HighLevelEncoder(byte[] var1) {
      this.text = var1;
   }

   private static Collection<State> simplifyStates(Iterable<State> var0) {
      LinkedList var3 = new LinkedList();
      Iterator var7 = var0.iterator();

      while(var7.hasNext()) {
         State var6 = (State)var7.next();
         boolean var2 = true;
         Iterator var4 = var3.iterator();

         boolean var1;
         while(true) {
            var1 = var2;
            if (!var4.hasNext()) {
               break;
            }

            State var5 = (State)var4.next();
            if (var5.isBetterThanOrEqualTo(var6)) {
               var1 = false;
               break;
            }

            if (var6.isBetterThanOrEqualTo(var5)) {
               var4.remove();
            }
         }

         if (var1) {
            var3.add(var6);
         }
      }

      return var3;
   }

   private void updateStateForChar(State var1, int var2, Collection<State> var3) {
      char var6 = (char)(this.text[var2] & 255);
      int var4 = CHAR_MAP[var1.getMode()][var6];
      int var5 = 0;
      boolean var11;
      if (var4 > 0) {
         var11 = true;
      } else {
         var11 = false;
      }

      State var10;
      for(State var9 = null; var5 <= 4; var9 = var10) {
         int var7 = CHAR_MAP[var5][var6];
         var10 = var9;
         if (var7 > 0) {
            State var8 = var9;
            if (var9 == null) {
               var8 = var1.endBinaryShift(var2);
            }

            if (!var11 || var5 == var1.getMode() || var5 == 2) {
               var3.add(var8.latchAndAppend(var5, var7));
            }

            var10 = var8;
            if (!var11) {
               var10 = var8;
               if (SHIFT_TABLE[var1.getMode()][var5] >= 0) {
                  var3.add(var8.shiftAndAppend(var5, var7));
                  var10 = var8;
               }
            }
         }

         ++var5;
      }

      if (var1.getBinaryShiftByteCount() > 0 || CHAR_MAP[var1.getMode()][var6] == 0) {
         var3.add(var1.addBinaryShiftChar(var2));
      }

   }

   private static void updateStateForPair(State var0, int var1, int var2, Collection<State> var3) {
      State var4 = var0.endBinaryShift(var1);
      var3.add(var4.latchAndAppend(4, var2));
      if (var0.getMode() != 4) {
         var3.add(var4.shiftAndAppend(4, var2));
      }

      if (var2 == 3 || var2 == 4) {
         var3.add(var4.latchAndAppend(2, 16 - var2).latchAndAppend(2, 1));
      }

      if (var0.getBinaryShiftByteCount() > 0) {
         var3.add(var0.addBinaryShiftChar(var1).addBinaryShiftChar(var1 + 1));
      }

   }

   private Collection<State> updateStateListForChar(Iterable<State> var1, int var2) {
      LinkedList var3 = new LinkedList();
      Iterator var4 = var1.iterator();

      while(var4.hasNext()) {
         this.updateStateForChar((State)var4.next(), var2, var3);
      }

      return simplifyStates(var3);
   }

   private static Collection<State> updateStateListForPair(Iterable<State> var0, int var1, int var2) {
      LinkedList var3 = new LinkedList();
      Iterator var4 = var0.iterator();

      while(var4.hasNext()) {
         updateStateForPair((State)var4.next(), var1, var2, var3);
      }

      return simplifyStates(var3);
   }

   public BitArray encode() {
      Object var5 = Collections.singletonList(State.INITIAL_STATE);
      int var2 = 0;

      while(true) {
         byte[] var6 = this.text;
         if (var2 >= var6.length) {
            return ((State)Collections.min((Collection)var5, new Comparator<State>(this) {
               final HighLevelEncoder this$0;

               {
                  this.this$0 = var1;
               }

               public int compare(State var1, State var2) {
                  return var1.getBitCount() - var2.getBitCount();
               }
            })).toBitArray(this.text);
         }

         int var3 = var2 + 1;
         byte var1;
         if (var3 < var6.length) {
            var1 = var6[var3];
         } else {
            var1 = 0;
         }

         label41: {
            byte var4 = var6[var2];
            if (var4 != 13) {
               if (var4 != 44) {
                  if (var4 != 46) {
                     if (var4 == 58 && var1 == 32) {
                        var1 = 5;
                        break label41;
                     }
                  } else if (var1 == 32) {
                     var1 = 3;
                     break label41;
                  }
               } else if (var1 == 32) {
                  var1 = 4;
                  break label41;
               }
            } else if (var1 == 10) {
               var1 = 2;
               break label41;
            }

            var1 = 0;
         }

         if (var1 > 0) {
            var5 = updateStateListForPair((Iterable)var5, var2, var1);
            var2 = var3;
         } else {
            var5 = this.updateStateListForChar((Iterable)var5, var2);
         }

         ++var2;
      }
   }
}
