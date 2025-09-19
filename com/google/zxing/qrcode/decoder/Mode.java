package com.google.zxing.qrcode.decoder;

public enum Mode {
   private static final Mode[] $VALUES;
   ALPHANUMERIC,
   BYTE,
   ECI,
   FNC1_FIRST_POSITION,
   FNC1_SECOND_POSITION,
   HANZI,
   KANJI,
   NUMERIC,
   STRUCTURED_APPEND,
   TERMINATOR;

   private final int bits;
   private final int[] characterCountBitsForVersions;

   static {
      Mode var3 = new Mode("TERMINATOR", 0, new int[]{0, 0, 0}, 0);
      TERMINATOR = var3;
      Mode var7 = new Mode("NUMERIC", 1, new int[]{10, 12, 14}, 1);
      NUMERIC = var7;
      Mode var6 = new Mode("ALPHANUMERIC", 2, new int[]{9, 11, 13}, 2);
      ALPHANUMERIC = var6;
      Mode var1 = new Mode("STRUCTURED_APPEND", 3, new int[]{0, 0, 0}, 3);
      STRUCTURED_APPEND = var1;
      Mode var0 = new Mode("BYTE", 4, new int[]{8, 16, 16}, 4);
      BYTE = var0;
      Mode var2 = new Mode("ECI", 5, new int[]{0, 0, 0}, 7);
      ECI = var2;
      Mode var8 = new Mode("KANJI", 6, new int[]{8, 10, 12}, 8);
      KANJI = var8;
      Mode var9 = new Mode("FNC1_FIRST_POSITION", 7, new int[]{0, 0, 0}, 5);
      FNC1_FIRST_POSITION = var9;
      Mode var5 = new Mode("FNC1_SECOND_POSITION", 8, new int[]{0, 0, 0}, 9);
      FNC1_SECOND_POSITION = var5;
      Mode var4 = new Mode("HANZI", 9, new int[]{8, 10, 12}, 13);
      HANZI = var4;
      $VALUES = new Mode[]{var3, var7, var6, var1, var0, var2, var8, var9, var5, var4};
   }

   private Mode(int[] var3, int var4) {
      this.characterCountBitsForVersions = var3;
      this.bits = var4;
   }

   public static Mode forBits(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  if (var0 != 4) {
                     if (var0 != 5) {
                        if (var0 != 7) {
                           if (var0 != 8) {
                              if (var0 != 9) {
                                 if (var0 == 13) {
                                    return HANZI;
                                 } else {
                                    throw new IllegalArgumentException();
                                 }
                              } else {
                                 return FNC1_SECOND_POSITION;
                              }
                           } else {
                              return KANJI;
                           }
                        } else {
                           return ECI;
                        }
                     } else {
                        return FNC1_FIRST_POSITION;
                     }
                  } else {
                     return BYTE;
                  }
               } else {
                  return STRUCTURED_APPEND;
               }
            } else {
               return ALPHANUMERIC;
            }
         } else {
            return NUMERIC;
         }
      } else {
         return TERMINATOR;
      }
   }

   public int getBits() {
      return this.bits;
   }

   public int getCharacterCountBits(Version var1) {
      int var2 = var1.getVersionNumber();
      byte var3;
      if (var2 <= 9) {
         var3 = 0;
      } else if (var2 <= 26) {
         var3 = 1;
      } else {
         var3 = 2;
      }

      return this.characterCountBitsForVersions[var3];
   }
}
