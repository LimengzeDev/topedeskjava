package com.github.gzuliyujiang.wheelpicker.entity;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Objects;

public class DateEntity implements Serializable {
   private int day;
   private int month;
   private int year;

   public static DateEntity dayOnFuture(int var0) {
      DateEntity var1 = today();
      var1.setDay(var1.getDay() + var0);
      return var1;
   }

   public static DateEntity monthOnFuture(int var0) {
      DateEntity var1 = today();
      var1.setMonth(var1.getMonth() + var0);
      return var1;
   }

   public static DateEntity target(int var0, int var1, int var2) {
      DateEntity var3 = new DateEntity();
      var3.setYear(var0);
      var3.setMonth(var1);
      var3.setDay(var2);
      return var3;
   }

   public static DateEntity today() {
      Calendar var0 = Calendar.getInstance();
      return target(var0.get(1), var0.get(2) + 1, var0.get(5));
   }

   public static DateEntity yearOnFuture(int var0) {
      DateEntity var1 = today();
      var1.setYear(var1.getYear() + var0);
      return var1;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         DateEntity var3 = (DateEntity)var1;
         if (this.year != var3.year || this.month != var3.month || this.day != var3.day) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public int getDay() {
      return this.day;
   }

   public int getMonth() {
      return this.month;
   }

   public int getYear() {
      return this.year;
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.year, this.month, this.day});
   }

   public void setDay(int var1) {
      this.day = var1;
   }

   public void setMonth(int var1) {
      this.month = var1;
   }

   public void setYear(int var1) {
      this.year = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.year);
      var1.append("-");
      var1.append(this.month);
      var1.append("-");
      var1.append(this.day);
      return var1.toString();
   }
}
