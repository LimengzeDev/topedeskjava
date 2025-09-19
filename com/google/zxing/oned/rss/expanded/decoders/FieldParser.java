package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.NotFoundException;

final class FieldParser {
   private static final Object[][] FOUR_DIGIT_DATA_LENGTH;
   private static final Object[][] THREE_DIGIT_DATA_LENGTH;
   private static final Object[][] THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH;
   private static final Object[][] TWO_DIGIT_DATA_LENGTH;
   private static final Object VARIABLE_LENGTH;

   static {
      Object var5 = new Object();
      VARIABLE_LENGTH = var5;
      Integer var6 = 2;
      Integer var7 = 18;
      Integer var3 = 14;
      Object[] var12 = new Object[]{"01", var3};
      Object[] var15 = new Object[]{"02", var3};
      Integer var10 = 3;
      Integer var8 = 20;
      Integer var1 = 6;
      Object[] var21 = new Object[]{"15", var1};
      Integer var14 = 8;
      Object[] var18 = new Object[]{"17", var1};
      Integer var2 = 10;
      Object[] var16 = new Object[]{"21", var5, var8};
      Integer var0 = 13;
      Integer var4 = 30;
      Object[] var20 = new Object[]{"90", var5, var4};
      Integer var9 = 15;
      Object[] var13 = new Object[]{"91", var5, var4};
      Object[] var19 = new Object[]{"92", var5, var4};
      Integer var17 = 17;
      Object[] var11 = new Object[]{"97", var5, var4};
      TWO_DIGIT_DATA_LENGTH = new Object[][]{{"00", var7}, var12, var15, {"10", var5, var8}, {"11", var1}, {"12", var1}, {"13", var1}, var21, var18, {"20", var6}, var16, {"22", var5, 29}, {"30", var5, var14}, {"37", var5, var14}, var20, var13, var19, {"93", var5, var4}, {"94", var5, var4}, {"95", var5, var4}, {"96", var5, var4}, var11, {"98", var5, var4}, {"99", var5, var4}};
      var16 = new Object[]{"240", var5, var4};
      var11 = new Object[]{"241", var5, var4};
      var12 = new Object[]{"242", var5, var1};
      var20 = new Object[]{"250", var5, var4};
      Object[] var35 = new Object[]{"251", var5, var4};
      var13 = new Object[]{"253", var5, var17};
      var15 = new Object[]{"254", var5, var8};
      var19 = new Object[]{"400", var5, var4};
      var18 = new Object[]{"401", var5, var4};
      Object[] var23 = new Object[]{"402", var17};
      Object[] var36 = new Object[]{"410", var0};
      Object[] var28 = new Object[]{"411", var0};
      Object[] var27 = new Object[]{"413", var0};
      Object[] var25 = new Object[]{"420", var5, var8};
      Object[] var26 = new Object[]{"421", var5, var9};
      Object[] var29 = new Object[]{"423", var5, var9};
      Object[] var24 = new Object[]{"424", var10};
      var21 = new Object[]{"425", var10};
      Object[] var22 = new Object[]{"426", var10};
      THREE_DIGIT_DATA_LENGTH = new Object[][]{var16, var11, var12, var20, var35, var13, var15, var19, var18, var23, {"403", var5, var4}, var36, var28, {"412", var0}, var27, {"414", var0}, var25, var26, {"422", var10}, var29, var24, var21, var22};
      var11 = new Object[]{"321", var1};
      var35 = new Object[]{"324", var1};
      var19 = new Object[]{"328", var1};
      var16 = new Object[]{"330", var1};
      var12 = new Object[]{"334", var1};
      var18 = new Object[]{"341", var1};
      Object[] var34 = new Object[]{"342", var1};
      var36 = new Object[]{"343", var1};
      var21 = new Object[]{"363", var1};
      var13 = new Object[]{"364", var1};
      var24 = new Object[]{"367", var1};
      var15 = new Object[]{"368", var1};
      var23 = new Object[]{"369", var1};
      var22 = new Object[]{"391", var5, var7};
      var20 = new Object[]{"703", var5, var4};
      THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH = new Object[][]{{"310", var1}, {"311", var1}, {"312", var1}, {"313", var1}, {"314", var1}, {"315", var1}, {"316", var1}, {"320", var1}, var11, {"322", var1}, {"323", var1}, var35, {"325", var1}, {"326", var1}, {"327", var1}, var19, {"329", var1}, var16, {"331", var1}, {"332", var1}, {"333", var1}, var12, {"335", var1}, {"336", var1}, {"340", var1}, var18, var34, var36, {"344", var1}, {"345", var1}, {"346", var1}, {"347", var1}, {"348", var1}, {"349", var1}, {"350", var1}, {"351", var1}, {"352", var1}, {"353", var1}, {"354", var1}, {"355", var1}, {"356", var1}, {"357", var1}, {"360", var1}, {"361", var1}, {"362", var1}, var21, var13, {"365", var1}, {"366", var1}, var24, var15, var23, {"390", var5, var9}, var22, {"392", var5, var9}, {"393", var5, var7}, var20};
      Object[] var33 = new Object[]{"7002", var5, var4};
      Object[] var32 = new Object[]{"8002", var5, var8};
      var11 = new Object[]{"8003", var5, var4};
      var34 = new Object[]{"8006", var7};
      var13 = new Object[]{"8018", var7};
      var12 = new Object[]{"8020", var5, 25};
      Object[] var31 = new Object[]{"8101", var2};
      Object[] var30 = new Object[]{"8102", var6};
      var15 = new Object[]{"8110", var5, 70};
      var35 = new Object[]{"8200", var5, 70};
      FOUR_DIGIT_DATA_LENGTH = new Object[][]{{"7001", var0}, var33, {"7003", var2}, {"8001", var3}, var32, var11, {"8004", var5, var4}, {"8005", var1}, var34, {"8007", var5, var4}, {"8008", var5, 12}, var13, var12, {"8100", var1}, var31, var30, var15, var35};
   }

   private FieldParser() {
   }

   static String parseFieldsInGeneralPurpose(String var0) throws NotFoundException {
      if (var0.isEmpty()) {
         return null;
      } else if (var0.length() >= 2) {
         String var5 = var0.substring(0, 2);
         Object[][] var3 = TWO_DIGIT_DATA_LENGTH;
         int var2 = var3.length;

         int var1;
         for(var1 = 0; var1 < var2; ++var1) {
            Object[] var4 = var3[var1];
            if (var4[0].equals(var5)) {
               if (var4[1] == VARIABLE_LENGTH) {
                  return processVariableAI(2, (Integer)var4[2], var0);
               }

               return processFixedAI(2, (Integer)var4[1], var0);
            }
         }

         if (var0.length() >= 3) {
            String var6 = var0.substring(0, 3);
            Object[][] var8 = THREE_DIGIT_DATA_LENGTH;
            var2 = var8.length;

            Object[] var9;
            for(var1 = 0; var1 < var2; ++var1) {
               var9 = var8[var1];
               if (var9[0].equals(var6)) {
                  if (var9[1] == VARIABLE_LENGTH) {
                     return processVariableAI(3, (Integer)var9[2], var0);
                  }

                  return processFixedAI(3, (Integer)var9[1], var0);
               }
            }

            var8 = THREE_DIGIT_PLUS_DIGIT_DATA_LENGTH;
            var2 = var8.length;

            for(var1 = 0; var1 < var2; ++var1) {
               var9 = var8[var1];
               if (var9[0].equals(var6)) {
                  if (var9[1] == VARIABLE_LENGTH) {
                     return processVariableAI(4, (Integer)var9[2], var0);
                  }

                  return processFixedAI(4, (Integer)var9[1], var0);
               }
            }

            if (var0.length() >= 4) {
               var5 = var0.substring(0, 4);
               var8 = FOUR_DIGIT_DATA_LENGTH;
               var2 = var8.length;

               for(var1 = 0; var1 < var2; ++var1) {
                  Object[] var7 = var8[var1];
                  if (var7[0].equals(var5)) {
                     if (var7[1] == VARIABLE_LENGTH) {
                        return processVariableAI(4, (Integer)var7[2], var0);
                     }

                     return processFixedAI(4, (Integer)var7[1], var0);
                  }
               }

               throw NotFoundException.getNotFoundInstance();
            } else {
               throw NotFoundException.getNotFoundInstance();
            }
         } else {
            throw NotFoundException.getNotFoundInstance();
         }
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   private static String processFixedAI(int var0, int var1, String var2) throws NotFoundException {
      if (var2.length() >= var0) {
         String var5 = var2.substring(0, var0);
         int var3 = var2.length();
         var1 += var0;
         if (var3 >= var1) {
            String var4 = var2.substring(var0, var1);
            var2 = var2.substring(var1);
            StringBuilder var6 = new StringBuilder("(");
            var6.append(var5);
            var6.append(')');
            var6.append(var4);
            var4 = var6.toString();
            var2 = parseFieldsInGeneralPurpose(var2);
            if (var2 == null) {
               return var4;
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append(var4);
               var7.append(var2);
               return var7.toString();
            }
         } else {
            throw NotFoundException.getNotFoundInstance();
         }
      } else {
         throw NotFoundException.getNotFoundInstance();
      }
   }

   private static String processVariableAI(int var0, int var1, String var2) throws NotFoundException {
      String var4 = var2.substring(0, var0);
      var1 = Math.min(var2.length(), var1 + var0);
      String var3 = var2.substring(var0, var1);
      var2 = var2.substring(var1);
      StringBuilder var5 = new StringBuilder("(");
      var5.append(var4);
      var5.append(')');
      var5.append(var3);
      var3 = var5.toString();
      var4 = parseFieldsInGeneralPurpose(var2);
      if (var4 == null) {
         return var3;
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append(var3);
         var6.append(var4);
         return var6.toString();
      }
   }
}
