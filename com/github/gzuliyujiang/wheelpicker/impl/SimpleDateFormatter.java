package com.github.gzuliyujiang.wheelpicker.impl;

import com.github.gzuliyujiang.wheelpicker.contract.DateFormatter;

public class SimpleDateFormatter implements DateFormatter {
   public String formatDay(int var1) {
      String var2;
      StringBuilder var3;
      if (var1 < 10) {
         var3 = new StringBuilder();
         var2 = "0";
      } else {
         var3 = new StringBuilder();
         var2 = "";
      }

      var3.append(var2);
      var3.append(var1);
      return var3.toString();
   }

   public String formatMonth(int var1) {
      StringBuilder var2;
      String var3;
      if (var1 < 10) {
         var2 = new StringBuilder();
         var3 = "0";
      } else {
         var2 = new StringBuilder();
         var3 = "";
      }

      var2.append(var3);
      var2.append(var1);
      return var2.toString();
   }

   public String formatYear(int var1) {
      int var2 = var1;
      if (var1 < 1000) {
         var2 = var1 + 1000;
      }

      StringBuilder var3 = new StringBuilder();
      var3.append("");
      var3.append(var2);
      return var3.toString();
   }
}
