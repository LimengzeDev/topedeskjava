package com.github.gzuliyujiang.wheelpicker.entity;

import java.io.Serializable;
import java.util.Calendar;

public class TimeEntity implements Serializable {
   private int hour;
   private int minute;
   private int second;

   public static TimeEntity hourOnFuture(int var0) {
      TimeEntity var1 = now();
      var1.setHour(var1.getHour() + var0);
      return var1;
   }

   public static TimeEntity minuteOnFuture(int var0) {
      TimeEntity var1 = now();
      var1.setMinute(var1.getMinute() + var0);
      return var1;
   }

   public static TimeEntity now() {
      Calendar var0 = Calendar.getInstance();
      return target(var0.get(11), var0.get(12), var0.get(13));
   }

   public static TimeEntity target(int var0, int var1, int var2) {
      TimeEntity var3 = new TimeEntity();
      var3.setHour(var0);
      var3.setMinute(var1);
      var3.setSecond(var2);
      return var3;
   }

   public int getHour() {
      return this.hour;
   }

   public int getMinute() {
      return this.minute;
   }

   public int getSecond() {
      return this.second;
   }

   public void setHour(int var1) {
      this.hour = var1;
   }

   public void setMinute(int var1) {
      this.minute = var1;
   }

   public void setSecond(int var1) {
      this.second = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.hour);
      var1.append(":");
      var1.append(this.minute);
      var1.append(":");
      var1.append(this.second);
      return var1.toString();
   }
}
