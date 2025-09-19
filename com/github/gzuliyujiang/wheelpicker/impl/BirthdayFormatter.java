package com.github.gzuliyujiang.wheelpicker.impl;

public class BirthdayFormatter extends SimpleDateFormatter {
   public String formatDay(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(super.formatDay(var1));
      var2.append("日");
      return var2.toString();
   }

   public String formatMonth(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(super.formatMonth(var1));
      var2.append("月");
      return var2.toString();
   }

   public String formatYear(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(super.formatYear(var1));
      var2.append("年");
      return var2.toString();
   }
}
