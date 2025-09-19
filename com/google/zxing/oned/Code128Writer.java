package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

public final class Code128Writer extends OneDimensionalCodeWriter {
   private static final int CODE_CODE_A = 101;
   private static final int CODE_CODE_B = 100;
   private static final int CODE_CODE_C = 99;
   private static final int CODE_FNC_1 = 102;
   private static final int CODE_FNC_2 = 97;
   private static final int CODE_FNC_3 = 96;
   private static final int CODE_FNC_4_A = 101;
   private static final int CODE_FNC_4_B = 100;
   private static final int CODE_START_A = 103;
   private static final int CODE_START_B = 104;
   private static final int CODE_START_C = 105;
   private static final int CODE_STOP = 106;
   private static final char ESCAPE_FNC_1 = 'ñ';
   private static final char ESCAPE_FNC_2 = 'ò';
   private static final char ESCAPE_FNC_3 = 'ó';
   private static final char ESCAPE_FNC_4 = 'ô';

   private static int chooseCode(CharSequence var0, int var1, int var2) {
      CType var4 = findCType(var0, var1);
      if (var4 == Code128Writer.CType.ONE_DIGIT) {
         return var2 == 101 ? 101 : 100;
      } else if (var4 == Code128Writer.CType.UNCODABLE) {
         if (var1 < var0.length()) {
            char var5 = var0.charAt(var1);
            if (var5 < ' ' || var2 == 101 && (var5 < '`' || var5 >= 241 && var5 <= 244)) {
               return 101;
            }
         }

         return 100;
      } else if (var2 == 101 && var4 == Code128Writer.CType.FNC_1) {
         return 101;
      } else if (var2 == 99) {
         return 99;
      } else {
         CType var3;
         if (var2 == 100) {
            if (var4 == Code128Writer.CType.FNC_1) {
               return 100;
            } else {
               var3 = findCType(var0, var1 + 2);
               if (var3 != Code128Writer.CType.UNCODABLE && var3 != Code128Writer.CType.ONE_DIGIT) {
                  if (var3 == Code128Writer.CType.FNC_1) {
                     return findCType(var0, var1 + 3) == Code128Writer.CType.TWO_DIGITS ? 99 : 100;
                  } else {
                     var1 += 4;

                     while(true) {
                        var3 = findCType(var0, var1);
                        if (var3 != Code128Writer.CType.TWO_DIGITS) {
                           return var3 == Code128Writer.CType.ONE_DIGIT ? 100 : 99;
                        }

                        var1 += 2;
                     }
                  }
               } else {
                  return 100;
               }
            }
         } else {
            var3 = var4;
            if (var4 == Code128Writer.CType.FNC_1) {
               var3 = findCType(var0, var1 + 1);
            }

            return var3 == Code128Writer.CType.TWO_DIGITS ? 99 : 100;
         }
      }
   }

   private static CType findCType(CharSequence var0, int var1) {
      int var2 = var0.length();
      if (var1 >= var2) {
         return Code128Writer.CType.UNCODABLE;
      } else {
         char var3 = var0.charAt(var1);
         if (var3 == 241) {
            return Code128Writer.CType.FNC_1;
         } else if (var3 >= '0' && var3 <= '9') {
            ++var1;
            if (var1 >= var2) {
               return Code128Writer.CType.ONE_DIGIT;
            } else {
               char var4 = var0.charAt(var1);
               return var4 >= '0' && var4 <= '9' ? Code128Writer.CType.TWO_DIGITS : Code128Writer.CType.ONE_DIGIT;
            }
         } else {
            return Code128Writer.CType.UNCODABLE;
         }
      }
   }

   public BitMatrix encode(String var1, BarcodeFormat var2, int var3, int var4, Map<EncodeHintType, ?> var5) throws WriterException {
      if (var2 == BarcodeFormat.CODE_128) {
         return super.encode(var1, var2, var3, var4, var5);
      } else {
         throw new IllegalArgumentException("Can only encode CODE_128, but got ".concat(String.valueOf(var2)));
      }
   }

   public boolean[] encode(String var1) {
      int var11 = var1.length();
      if (var11 > 0 && var11 <= 80) {
         byte var10 = 0;
         int var3 = 0;

         while(var3 < var11) {
            char var2 = var1.charAt(var3);
            switch (var2) {
               default:
                  if (var2 > 127) {
                     throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(var2)));
                  }
               case 'ñ':
               case 'ò':
               case 'ó':
               case 'ô':
                  ++var3;
            }
         }

         ArrayList var12 = new ArrayList();
         int var4 = 0;
         int var6 = 0;
         int var7 = 0;
         int var5 = 1;

         while(true) {
            int var9 = 103;
            if (var4 >= var11) {
               var12.add(Code128Reader.CODE_PATTERNS[var6 % 103]);
               var12.add(Code128Reader.CODE_PATTERNS[106]);
               Iterator var14 = var12.iterator();
               var5 = 0;

               while(var14.hasNext()) {
                  int[] var13 = (int[])var14.next();
                  var6 = var13.length;
                  var4 = 0;
                  var3 = var5;

                  while(true) {
                     var5 = var3;
                     if (var4 >= var6) {
                        break;
                     }

                     var3 += var13[var4];
                     ++var4;
                  }
               }

               boolean[] var15 = new boolean[var5];
               Iterator var16 = var12.iterator();

               for(var3 = var10; var16.hasNext(); var3 += appendPattern(var15, var3, (int[])var16.next(), true)) {
               }

               return var15;
            }

            int var8 = chooseCode(var1, var4, var7);
            var3 = 100;
            if (var8 == var7) {
               switch (var1.charAt(var4)) {
                  case 'ñ':
                     var3 = 102;
                     var8 = var4;
                     break;
                  case 'ò':
                     var3 = 97;
                     var8 = var4;
                     break;
                  case 'ó':
                     var3 = 96;
                     var8 = var4;
                     break;
                  case 'ô':
                     var8 = var4;
                     if (var7 == 101) {
                        var3 = 101;
                        var8 = var4;
                     }
                     break;
                  default:
                     if (var7 != 100) {
                        if (var7 != 101) {
                           var3 = Integer.parseInt(var1.substring(var4, var4 + 2));
                           var8 = var4 + 1;
                        } else {
                           var9 = var1.charAt(var4) - 32;
                           var8 = var4;
                           var3 = var9;
                           if (var9 < 0) {
                              var3 = var9 + 96;
                              var8 = var4;
                           }
                        }
                     } else {
                        var3 = var1.charAt(var4) - 32;
                        var8 = var4;
                     }
               }

               ++var8;
               var9 = var7;
            } else {
               if (var7 == 0) {
                  if (var8 != 100) {
                     var3 = var9;
                     if (var8 != 101) {
                        var3 = 105;
                     }
                  } else {
                     var3 = 104;
                  }
               } else {
                  var3 = var8;
               }

               var9 = var8;
               var8 = var4;
            }

            var12.add(Code128Reader.CODE_PATTERNS[var3]);
            var3 = var6 + var3 * var5;
            var4 = var8;
            var6 = var3;
            var7 = var9;
            if (var8 != 0) {
               ++var5;
               var4 = var8;
               var6 = var3;
               var7 = var9;
            }
         }
      } else {
         throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(var11)));
      }
   }

   private static enum CType {
      private static final CType[] $VALUES;
      FNC_1,
      ONE_DIGIT,
      TWO_DIGITS,
      UNCODABLE;

      static {
         CType var0 = new CType("UNCODABLE", 0);
         UNCODABLE = var0;
         CType var2 = new CType("ONE_DIGIT", 1);
         ONE_DIGIT = var2;
         CType var3 = new CType("TWO_DIGITS", 2);
         TWO_DIGITS = var3;
         CType var1 = new CType("FNC_1", 3);
         FNC_1 = var1;
         $VALUES = new CType[]{var0, var2, var3, var1};
      }
   }
}
