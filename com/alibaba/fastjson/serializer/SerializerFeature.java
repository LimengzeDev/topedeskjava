package com.alibaba.fastjson.serializer;

public enum SerializerFeature {
   private static final SerializerFeature[] $VALUES;
   BeanToArray,
   DisableCheckSpecialChar,
   DisableCircularReferenceDetect;

   public static final SerializerFeature[] EMPTY;
   NotWriteDefaultValue,
   NotWriteRootClassName,
   PrettyFormat,
   QuoteFieldNames,
   SkipTransientField,
   SortField,
   UseISO8601DateFormat,
   UseSingleQuotes,
   WriteClassName,
   WriteDateUseDateFormat,
   WriteEnumUsingToString,
   WriteMapNullValue,
   WriteNonStringKeyAsString,
   WriteNullBooleanAsFalse,
   WriteNullListAsEmpty,
   WriteNullNumberAsZero,
   WriteNullStringAsEmpty,
   WriteSlashAsSpecial,
   @Deprecated
   WriteTabAsSpecial;

   public final int mask = 1 << this.ordinal();

   static {
      SerializerFeature var18 = new SerializerFeature("QuoteFieldNames", 0);
      QuoteFieldNames = var18;
      SerializerFeature var20 = new SerializerFeature("UseSingleQuotes", 1);
      UseSingleQuotes = var20;
      SerializerFeature var21 = new SerializerFeature("WriteMapNullValue", 2);
      WriteMapNullValue = var21;
      SerializerFeature var8 = new SerializerFeature("WriteEnumUsingToString", 3);
      WriteEnumUsingToString = var8;
      SerializerFeature var12 = new SerializerFeature("UseISO8601DateFormat", 4);
      UseISO8601DateFormat = var12;
      SerializerFeature var1 = new SerializerFeature("WriteNullListAsEmpty", 5);
      WriteNullListAsEmpty = var1;
      SerializerFeature var6 = new SerializerFeature("WriteNullStringAsEmpty", 6);
      WriteNullStringAsEmpty = var6;
      SerializerFeature var9 = new SerializerFeature("WriteNullNumberAsZero", 7);
      WriteNullNumberAsZero = var9;
      SerializerFeature var19 = new SerializerFeature("WriteNullBooleanAsFalse", 8);
      WriteNullBooleanAsFalse = var19;
      SerializerFeature var16 = new SerializerFeature("SkipTransientField", 9);
      SkipTransientField = var16;
      SerializerFeature var5 = new SerializerFeature("SortField", 10);
      SortField = var5;
      SerializerFeature var10 = new SerializerFeature("WriteTabAsSpecial", 11);
      WriteTabAsSpecial = var10;
      SerializerFeature var13 = new SerializerFeature("PrettyFormat", 12);
      PrettyFormat = var13;
      SerializerFeature var17 = new SerializerFeature("WriteClassName", 13);
      WriteClassName = var17;
      SerializerFeature var2 = new SerializerFeature("DisableCircularReferenceDetect", 14);
      DisableCircularReferenceDetect = var2;
      SerializerFeature var3 = new SerializerFeature("WriteSlashAsSpecial", 15);
      WriteSlashAsSpecial = var3;
      SerializerFeature var15 = new SerializerFeature("WriteDateUseDateFormat", 16);
      WriteDateUseDateFormat = var15;
      SerializerFeature var11 = new SerializerFeature("NotWriteRootClassName", 17);
      NotWriteRootClassName = var11;
      SerializerFeature var14 = new SerializerFeature("DisableCheckSpecialChar", 18);
      DisableCheckSpecialChar = var14;
      SerializerFeature var0 = new SerializerFeature("BeanToArray", 19);
      BeanToArray = var0;
      SerializerFeature var4 = new SerializerFeature("WriteNonStringKeyAsString", 20);
      WriteNonStringKeyAsString = var4;
      SerializerFeature var7 = new SerializerFeature("NotWriteDefaultValue", 21);
      NotWriteDefaultValue = var7;
      $VALUES = new SerializerFeature[]{var18, var20, var21, var8, var12, var1, var6, var9, var19, var16, var5, var10, var13, var17, var2, var3, var15, var11, var14, var0, var4, var7};
      EMPTY = new SerializerFeature[0];
   }

   public static int of(SerializerFeature[] var0) {
      int var1 = 0;
      if (var0 == null) {
         return 0;
      } else {
         int var3 = var0.length;

         int var2;
         for(var2 = 0; var1 < var3; ++var1) {
            var2 |= var0[var1].mask;
         }

         return var2;
      }
   }
}
