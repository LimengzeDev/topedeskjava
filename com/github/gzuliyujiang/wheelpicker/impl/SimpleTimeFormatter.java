package com.github.gzuliyujiang.wheelpicker.impl;

import com.github.gzuliyujiang.wheelpicker.contract.TimeFormatter;

public class SimpleTimeFormatter implements TimeFormatter {
   public String formatHour(int var1) {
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

   public String formatMinute(int var1) {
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

   public String formatSecond(int var1) {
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
}
