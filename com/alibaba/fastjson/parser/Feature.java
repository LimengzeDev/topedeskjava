package com.alibaba.fastjson.parser;

public enum Feature {
   private static final Feature[] $VALUES;
   AllowArbitraryCommas,
   AllowComment,
   AllowISO8601DateFormat,
   AllowSingleQuotes,
   AllowUnQuotedFieldNames,
   AutoCloseSource,
   DisableASM,
   DisableCircularReferenceDetect,
   DisableSpecialKeyDetect,
   IgnoreNotMatch,
   InitStringFieldAsEmpty,
   InternFieldNames,
   OrderedField,
   SortFeidFastMatch,
   SupportArrayToBean,
   SupportAutoType,
   SupportNonPublicField,
   UseBigDecimal;

   public final int mask = 1 << this.ordinal();

   static {
      Feature var12 = new Feature("AutoCloseSource", 0);
      AutoCloseSource = var12;
      Feature var6 = new Feature("AllowComment", 1);
      AllowComment = var6;
      Feature var0 = new Feature("AllowUnQuotedFieldNames", 2);
      AllowUnQuotedFieldNames = var0;
      Feature var10 = new Feature("AllowSingleQuotes", 3);
      AllowSingleQuotes = var10;
      Feature var1 = new Feature("InternFieldNames", 4);
      InternFieldNames = var1;
      Feature var15 = new Feature("AllowISO8601DateFormat", 5);
      AllowISO8601DateFormat = var15;
      Feature var13 = new Feature("AllowArbitraryCommas", 6);
      AllowArbitraryCommas = var13;
      Feature var11 = new Feature("UseBigDecimal", 7);
      UseBigDecimal = var11;
      Feature var16 = new Feature("IgnoreNotMatch", 8);
      IgnoreNotMatch = var16;
      Feature var3 = new Feature("SortFeidFastMatch", 9);
      SortFeidFastMatch = var3;
      Feature var8 = new Feature("DisableASM", 10);
      DisableASM = var8;
      Feature var17 = new Feature("DisableCircularReferenceDetect", 11);
      DisableCircularReferenceDetect = var17;
      Feature var9 = new Feature("InitStringFieldAsEmpty", 12);
      InitStringFieldAsEmpty = var9;
      Feature var2 = new Feature("SupportArrayToBean", 13);
      SupportArrayToBean = var2;
      Feature var4 = new Feature("OrderedField", 14);
      OrderedField = var4;
      Feature var7 = new Feature("DisableSpecialKeyDetect", 15);
      DisableSpecialKeyDetect = var7;
      Feature var14 = new Feature("SupportNonPublicField", 16);
      SupportNonPublicField = var14;
      Feature var5 = new Feature("SupportAutoType", 17);
      SupportAutoType = var5;
      $VALUES = new Feature[]{var12, var6, var0, var10, var1, var15, var13, var11, var16, var3, var8, var17, var9, var2, var4, var7, var14, var5};
   }
}
