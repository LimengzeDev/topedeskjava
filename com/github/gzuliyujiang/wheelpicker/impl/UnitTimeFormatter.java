package com.github.gzuliyujiang.wheelpicker.impl;

import com.github.gzuliyujiang.wheelpicker.contract.TimeFormatter;

public class UnitTimeFormatter implements TimeFormatter {
   public String formatHour(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append("点");
      return var2.toString();
   }

   public String formatMinute(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append("分");
      return var2.toString();
   }

   public String formatSecond(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append("秒");
      return var2.toString();
   }
}
