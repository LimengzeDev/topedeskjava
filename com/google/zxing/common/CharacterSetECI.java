package com.google.zxing.common;

import com.google.zxing.FormatException;
import java.util.HashMap;
import java.util.Map;

public enum CharacterSetECI {
   private static final CharacterSetECI[] $VALUES;
   ASCII,
   Big5,
   Cp1250,
   Cp1251,
   Cp1252,
   Cp1256,
   Cp437,
   EUC_KR,
   GB18030,
   ISO8859_1,
   ISO8859_10,
   ISO8859_11,
   ISO8859_13,
   ISO8859_14,
   ISO8859_15,
   ISO8859_16,
   ISO8859_2,
   ISO8859_3,
   ISO8859_4,
   ISO8859_5,
   ISO8859_6,
   ISO8859_7,
   ISO8859_8,
   ISO8859_9;

   private static final Map<String, CharacterSetECI> NAME_TO_ECI;
   SJIS,
   UTF8,
   UnicodeBigUnmarked;

   private static final Map<Integer, CharacterSetECI> VALUE_TO_ECI;
   private final String[] otherEncodingNames;
   private final int[] values;

   static {
      CharacterSetECI var29 = new CharacterSetECI("Cp437", 0, new int[]{0, 2}, new String[0]);
      Cp437 = var29;
      CharacterSetECI var21 = new CharacterSetECI("ISO8859_1", 1, new int[]{1, 3}, new String[]{"ISO-8859-1"});
      ISO8859_1 = var21;
      CharacterSetECI var30 = new CharacterSetECI("ISO8859_2", 2, 4, new String[]{"ISO-8859-2"});
      ISO8859_2 = var30;
      CharacterSetECI var5 = new CharacterSetECI("ISO8859_3", 3, 5, new String[]{"ISO-8859-3"});
      ISO8859_3 = var5;
      CharacterSetECI var27 = new CharacterSetECI("ISO8859_4", 4, 6, new String[]{"ISO-8859-4"});
      ISO8859_4 = var27;
      CharacterSetECI var9 = new CharacterSetECI("ISO8859_5", 5, 7, new String[]{"ISO-8859-5"});
      ISO8859_5 = var9;
      CharacterSetECI var11 = new CharacterSetECI("ISO8859_6", 6, 8, new String[]{"ISO-8859-6"});
      ISO8859_6 = var11;
      CharacterSetECI var12 = new CharacterSetECI("ISO8859_7", 7, 9, new String[]{"ISO-8859-7"});
      ISO8859_7 = var12;
      CharacterSetECI var13 = new CharacterSetECI("ISO8859_8", 8, 10, new String[]{"ISO-8859-8"});
      ISO8859_8 = var13;
      CharacterSetECI var6 = new CharacterSetECI("ISO8859_9", 9, 11, new String[]{"ISO-8859-9"});
      ISO8859_9 = var6;
      CharacterSetECI var16 = new CharacterSetECI("ISO8859_10", 10, 12, new String[]{"ISO-8859-10"});
      ISO8859_10 = var16;
      CharacterSetECI var7 = new CharacterSetECI("ISO8859_11", 11, 13, new String[]{"ISO-8859-11"});
      ISO8859_11 = var7;
      CharacterSetECI var20 = new CharacterSetECI("ISO8859_13", 12, 15, new String[]{"ISO-8859-13"});
      ISO8859_13 = var20;
      CharacterSetECI var17 = new CharacterSetECI("ISO8859_14", 13, 16, new String[]{"ISO-8859-14"});
      ISO8859_14 = var17;
      CharacterSetECI var15 = new CharacterSetECI("ISO8859_15", 14, 17, new String[]{"ISO-8859-15"});
      ISO8859_15 = var15;
      CharacterSetECI var22 = new CharacterSetECI("ISO8859_16", 15, 18, new String[]{"ISO-8859-16"});
      ISO8859_16 = var22;
      CharacterSetECI var8 = new CharacterSetECI("SJIS", 16, 20, new String[]{"Shift_JIS"});
      SJIS = var8;
      CharacterSetECI var26 = new CharacterSetECI("Cp1250", 17, 21, new String[]{"windows-1250"});
      Cp1250 = var26;
      CharacterSetECI var23 = new CharacterSetECI("Cp1251", 18, 22, new String[]{"windows-1251"});
      Cp1251 = var23;
      CharacterSetECI var10 = new CharacterSetECI("Cp1252", 19, 23, new String[]{"windows-1252"});
      Cp1252 = var10;
      CharacterSetECI var19 = new CharacterSetECI("Cp1256", 20, 24, new String[]{"windows-1256"});
      Cp1256 = var19;
      CharacterSetECI var25 = new CharacterSetECI("UnicodeBigUnmarked", 21, 25, new String[]{"UTF-16BE", "UnicodeBig"});
      UnicodeBigUnmarked = var25;
      CharacterSetECI var18 = new CharacterSetECI("UTF8", 22, 26, new String[]{"UTF-8"});
      UTF8 = var18;
      CharacterSetECI var24 = new CharacterSetECI("ASCII", 23, new int[]{27, 170}, new String[]{"US-ASCII"});
      ASCII = var24;
      CharacterSetECI var14 = new CharacterSetECI("Big5", 24, 28);
      Big5 = var14;
      CharacterSetECI var31 = new CharacterSetECI("GB18030", 25, 29, new String[]{"GB2312", "EUC_CN", "GBK"});
      GB18030 = var31;
      CharacterSetECI var28 = new CharacterSetECI("EUC_KR", 26, 30, new String[]{"EUC-KR"});
      EUC_KR = var28;
      $VALUES = new CharacterSetECI[]{var29, var21, var30, var5, var27, var9, var11, var12, var13, var6, var16, var7, var20, var17, var15, var22, var8, var26, var23, var10, var19, var25, var18, var24, var14, var31, var28};
      VALUE_TO_ECI = new HashMap();
      NAME_TO_ECI = new HashMap();
      CharacterSetECI[] var32 = values();
      int var2 = var32.length;

      for(int var0 = 0; var0 < var2; ++var0) {
         var5 = var32[var0];
         int[] var33 = var5.values;
         int var3 = var33.length;

         int var1;
         for(var1 = 0; var1 < var3; ++var1) {
            int var4 = var33[var1];
            VALUE_TO_ECI.put(var4, var5);
         }

         NAME_TO_ECI.put(var5.name(), var5);
         String[] var35 = var5.otherEncodingNames;
         var3 = var35.length;

         for(var1 = 0; var1 < var3; ++var1) {
            String var34 = var35[var1];
            NAME_TO_ECI.put(var34, var5);
         }
      }

   }

   private CharacterSetECI(int var3) {
      this(new int[]{var3});
   }

   private CharacterSetECI(int var3, String... var4) {
      this.values = new int[]{var3};
      this.otherEncodingNames = var4;
   }

   private CharacterSetECI(int[] var3, String... var4) {
      this.values = var3;
      this.otherEncodingNames = var4;
   }

   public static CharacterSetECI getCharacterSetECIByName(String var0) {
      return (CharacterSetECI)NAME_TO_ECI.get(var0);
   }

   public static CharacterSetECI getCharacterSetECIByValue(int var0) throws FormatException {
      if (var0 >= 0 && var0 < 900) {
         return (CharacterSetECI)VALUE_TO_ECI.get(var0);
      } else {
         throw FormatException.getFormatInstance();
      }
   }

   public int getValue() {
      return this.values[0];
   }
}
