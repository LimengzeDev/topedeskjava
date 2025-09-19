package com.google.zxing.oned;

public final class CodaBarWriter extends OneDimensionalCodeWriter {
   private static final char[] ALT_START_END_CHARS;
   private static final char[] CHARS_WHICH_ARE_TEN_LENGTH_EACH_AFTER_DECODED;
   private static final char DEFAULT_GUARD;
   private static final char[] START_END_CHARS;

   static {
      char[] var0 = new char[]{'A', 'B', 'C', 'D'};
      START_END_CHARS = var0;
      ALT_START_END_CHARS = new char[]{'T', 'N', '*', 'E'};
      CHARS_WHICH_ARE_TEN_LENGTH_EACH_AFTER_DECODED = new char[]{'/', ':', '+', '.'};
      DEFAULT_GUARD = var0[0];
   }

   public boolean[] encode(String var1) {
      char var2;
      boolean var9;
      StringBuilder var13;
      if (var1.length() < 2) {
         var13 = new StringBuilder();
         var2 = DEFAULT_GUARD;
         var13.append(var2);
         var13.append(var1);
         var13.append(var2);
         var1 = var13.toString();
      } else {
         char var3 = Character.toUpperCase(var1.charAt(0));
         var2 = Character.toUpperCase(var1.charAt(var1.length() - 1));
         char[] var15 = START_END_CHARS;
         var9 = CodaBarReader.arrayContains(var15, var3);
         boolean var12 = CodaBarReader.arrayContains(var15, var2);
         var15 = ALT_START_END_CHARS;
         boolean var10 = CodaBarReader.arrayContains(var15, var3);
         boolean var11 = CodaBarReader.arrayContains(var15, var2);
         if (var9) {
            if (!var12) {
               throw new IllegalArgumentException("Invalid start/end guards: ".concat(String.valueOf(var1)));
            }
         } else if (var10) {
            if (!var11) {
               throw new IllegalArgumentException("Invalid start/end guards: ".concat(String.valueOf(var1)));
            }
         } else {
            if (var12 || var11) {
               throw new IllegalArgumentException("Invalid start/end guards: ".concat(String.valueOf(var1)));
            }

            var13 = new StringBuilder();
            var2 = DEFAULT_GUARD;
            var13.append(var2);
            var13.append(var1);
            var13.append(var2);
            var1 = var13.toString();
         }
      }

      int var4 = 20;

      int var5;
      for(var5 = 1; var5 < var1.length() - 1; ++var5) {
         if (!Character.isDigit(var1.charAt(var5)) && var1.charAt(var5) != '-' && var1.charAt(var5) != '$') {
            if (!CodaBarReader.arrayContains(CHARS_WHICH_ARE_TEN_LENGTH_EACH_AFTER_DECODED, var1.charAt(var5))) {
               var13 = new StringBuilder("Cannot encode : '");
               var13.append(var1.charAt(var5));
               var13.append('\'');
               throw new IllegalArgumentException(var13.toString());
            }

            var4 += 10;
         } else {
            var4 += 9;
         }
      }

      boolean[] var16 = new boolean[var4 + (var1.length() - 1)];
      int var6 = 0;

      for(var5 = 0; var6 < var1.length(); ++var6) {
         int var7;
         char var14;
         label74: {
            var7 = Character.toUpperCase(var1.charAt(var6));
            if (var6 != 0) {
               var14 = (char)var7;
               if (var6 != var1.length() - 1) {
                  break label74;
               }
            }

            if (var7 != 42) {
               if (var7 != 69) {
                  if (var7 != 78) {
                     if (var7 != 84) {
                        var14 = (char)var7;
                     } else {
                        var14 = 'A';
                     }
                  } else {
                     var14 = 'B';
                  }
               } else {
                  var14 = 'D';
               }
            } else {
               var14 = 'C';
            }
         }

         var7 = 0;

         while(true) {
            if (var7 >= CodaBarReader.ALPHABET.length) {
               var7 = 0;
               break;
            }

            if (var14 == CodaBarReader.ALPHABET[var7]) {
               var7 = CodaBarReader.CHARACTER_ENCODINGS[var7];
               break;
            }

            ++var7;
         }

         int var8 = 0;
         var9 = true;
         var4 = var5;

         label96:
         while(true) {
            for(var5 = 0; var8 < 7; ++var5) {
               var16[var4] = var9;
               ++var4;
               if ((var7 >> 6 - var8 & 1) == 0 || var5 == 1) {
                  var9 ^= true;
                  ++var8;
                  continue label96;
               }
            }

            var5 = var4;
            if (var6 < var1.length() - 1) {
               var16[var4] = false;
               var5 = var4 + 1;
            }
            break;
         }
      }

      return var16;
   }
}
