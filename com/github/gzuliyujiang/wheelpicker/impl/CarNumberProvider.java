package com.github.gzuliyujiang.wheelpicker.impl;

import com.github.gzuliyujiang.wheelpicker.contract.LinkageProvider;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CarNumberProvider implements LinkageProvider {
   private static final String[] ABBREVIATIONS = new String[]{"京", "津", "冀", "晋", "蒙", "辽", "吉", "黑", "沪", "苏", "浙", "皖", "闽", "赣", "鲁", "豫", "鄂", "湘", "粤", "桂", "琼", "渝", "川", "贵", "云", "藏", "陕", "甘", "青", "宁", "新"};

   public int findFirstIndex(Object var1) {
      if (var1 == null) {
         return -1;
      } else {
         int var2 = 0;

         for(int var3 = ABBREVIATIONS.length; var2 < var3; ++var2) {
            if (ABBREVIATIONS[var2].equals(var1.toString())) {
               return var2;
            }
         }

         return -1;
      }
   }

   public int findSecondIndex(int var1, Object var2) {
      if (var2 == null) {
         return -1;
      } else {
         List var4 = this.linkageSecondData(var1);
         var1 = 0;

         for(int var3 = var4.size(); var1 < var3; ++var1) {
            if (((String)var4.get(var1)).equals(var2.toString())) {
               return var1;
            }
         }

         return -1;
      }
   }

   public int findThirdIndex(int var1, int var2, Object var3) {
      return 0;
   }

   public boolean firstLevelVisible() {
      return true;
   }

   public List<String> linkageSecondData(int var1) {
      ArrayList var28 = new ArrayList();
      byte var26 = 0;
      int var25 = var1;
      if (var1 == -1) {
         var25 = 0;
      }

      byte var29;
      label327: {
         var27.hashCode();
         switch (var27) {
            case "云":
               var29 = var26;
            case "京":
               var29 = 1;
               break label327;
            case "冀":
               var29 = 2;
               break label327;
            case "吉":
               var29 = 3;
               break label327;
            case "宁":
               var29 = 4;
               break label327;
            case "川":
               var29 = 5;
               break label327;
            case "新":
               var29 = 6;
               break label327;
            case "晋":
               var29 = 7;
               break label327;
            case "桂":
               var29 = 8;
               break label327;
            case "沪":
               var29 = 9;
               break label327;
            case "津":
               var29 = 10;
               break label327;
            case "浙":
               var29 = 11;
               break label327;
            case "渝":
               var29 = 12;
               break label327;
            case "湘":
               var29 = 13;
               break label327;
            case "琼":
               var29 = 14;
               break label327;
            case "甘":
               var29 = 15;
               break label327;
            case "皖":
               var29 = 16;
               break label327;
            case "粤":
               var29 = 17;
               break label327;
            case "苏":
               var29 = 18;
               break label327;
            case "蒙":
               var29 = 19;
               break label327;
            case "藏":
               var29 = 20;
               break label327;
            case "豫":
               var29 = 21;
               break label327;
            case "贵":
               var29 = 22;
               break label327;
            case "赣":
               var29 = 23;
               break label327;
            case "辽":
               var29 = 24;
               break label327;
            case "鄂":
               var29 = 25;
               break label327;
            case "闽":
               var29 = 26;
               break label327;
            case "陕":
               var29 = 27;
               break label327;
            case "青":
               var29 = 28;
               break label327;
            case "鲁":
               var29 = 29;
               break label327;
            case "黑":
               var29 = 30;
               break label327;
         }

         var29 = -1;
      }

      char var2 = 'A';
      char var17 = var2;
      char var12 = var2;
      char var6 = var2;
      char var23 = var2;
      char var8 = var2;
      char var11 = var2;
      char var5 = var2;
      char var24 = var2;
      char var3 = var2;
      char var21 = var2;
      char var7 = var2;
      char var9 = var2;
      char var16 = var2;
      char var20 = var2;
      char var18 = var2;
      char var14 = var2;
      char var19 = var2;
      char var10 = var2;
      char var13 = var2;
      char var4 = var2;
      char var22 = var2;
      char var15 = var2;
      switch (var29) {
         case 0:
            var28.add("A-V");

            while(var2 <= 'S') {
               var28.add(String.valueOf(var2));
               ++var2;
            }

            var28.remove("B");
            var28.remove("I");
            var28.remove("O");
            break;
         case 1:
            while(var15 <= 'M') {
               var28.add(String.valueOf(var15));
               ++var15;
            }

            var28.remove("I");
            var28.add("Y");
            break;
         case 2:
            while(var22 <= 'H') {
               var28.add(String.valueOf(var22));
               ++var22;
            }

            var28.add("J");
            var28.add("R");
            var28.add("S");
            var28.add("T");
            break;
         case 3:
         case 26:
            while(var4 <= 'K') {
               var28.add(String.valueOf(var4));
               ++var4;
            }

            var28.remove("I");
            break;
         case 4:
         case 14:
            while(var13 <= 'E') {
               var28.add(String.valueOf(var13));
               ++var13;
            }

            return var28;
         case 5:
            while(var10 <= 'Z') {
               var28.add(String.valueOf(var10));
               ++var10;
            }

            var28.remove("G");
            var28.remove("I");
            var28.remove("O");
            break;
         case 6:
         case 30:
            while(var19 <= 'R') {
               var28.add(String.valueOf(var19));
               ++var19;
            }

            var28.remove("I");
            var28.remove("O");
            break;
         case 7:
            while(var14 <= 'M') {
               var28.add(String.valueOf(var14));
               ++var14;
            }

            var28.remove("G");
            var28.remove("I");
            break;
         case 8:
            while(var18 <= 'P') {
               var28.add(String.valueOf(var18));
               ++var18;
            }

            var28.remove("I");
            var28.remove("O");
            var28.add("R");
            break;
         case 9:
            while(var20 <= 'D') {
               var28.add(String.valueOf(var20));
               ++var20;
            }

            var28.add("R");
            break;
         case 10:
         case 28:
            while(var16 <= 'H') {
               var28.add(String.valueOf(var16));
               ++var16;
            }

            return var28;
         case 11:
            while(var9 <= 'L') {
               var28.add(String.valueOf(var9));
               ++var9;
            }

            var28.remove("I");
            break;
         case 12:
            while(var7 <= 'D') {
               var28.add(String.valueOf(var7));
               ++var7;
            }

            var28.remove("D");
            var28.remove("E");
            break;
         case 13:
            while(var21 <= 'N') {
               var28.add(String.valueOf(var21));
               ++var21;
            }

            var28.remove("I");
            var28.remove("O");
            var28.add("U");
            break;
         case 15:
         case 24:
            while(var3 <= 'P') {
               var28.add(String.valueOf(var3));
               ++var3;
            }

            var28.remove("I");
            var28.remove("O");
            break;
         case 16:
         case 25:
            while(var24 <= 'S') {
               var28.add(String.valueOf(var24));
               ++var24;
            }

            var28.remove("I");
            var28.remove("O");
            break;
         case 17:
            while(var5 <= 'Z') {
               var28.add(String.valueOf(var5));
               ++var5;
            }

            var28.remove("I");
            var28.remove("O");
            break;
         case 18:
            while(var11 <= 'N') {
               var28.add(String.valueOf(var11));
               ++var11;
            }

            var28.remove("I");
            break;
         case 19:
         case 23:
            while(var8 <= 'M') {
               var28.add(String.valueOf(var8));
               ++var8;
            }

            var28.remove("I");
            break;
         case 20:
         case 22:
            while(var23 <= 'J') {
               var28.add(String.valueOf(var23));
               ++var23;
            }

            var28.remove("I");
            break;
         case 21:
            while(var6 <= 'U') {
               var28.add(String.valueOf(var6));
               ++var6;
            }

            var28.remove("I");
            var28.remove("O");
            break;
         case 27:
            while(var12 <= 'K') {
               var28.add(String.valueOf(var12));
               ++var12;
            }

            var28.remove("I");
            var28.add("V");
            break;
         case 29:
            while(var17 <= 'V') {
               var28.add(String.valueOf(var17));
               ++var17;
            }

            var28.remove("I");
            var28.remove("O");
            var28.add("Y");
      }

      return var28;
   }

   public List<?> linkageThirdData(int var1, int var2) {
      return new ArrayList();
   }

   public List<String> provideFirstData() {
      ArrayList var1 = new ArrayList();
      Collections.addAll(var1, ABBREVIATIONS);
      return var1;
   }

   public boolean thirdLevelVisible() {
      return false;
   }
}
