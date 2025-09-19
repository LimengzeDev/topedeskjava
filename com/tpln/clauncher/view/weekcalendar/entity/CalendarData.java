package com.tpln.clauncher.view.weekcalendar.entity;

public class CalendarData {
   public int day;
   public boolean isLastMonthDay = false;
   public boolean isNextMonthDay = false;
   public int month;
   public int week = -1;
   public int year;

   public CalendarData() {
   }

   public CalendarData(int var1, int var2, int var3) {
      this.year = var1;
      this.month = var2;
      this.day = var3;
   }

   public boolean isBefore(CalendarData var1) {
      int var2 = this.year;
      int var3 = var1.year;
      if (var2 < var3) {
         return true;
      } else {
         if (var2 == var3) {
            var2 = this.month;
            var3 = var1.month;
            if (var2 < var3) {
               return true;
            }

            if (var2 == var3 && this.day < var1.day) {
               return true;
            }
         }

         return false;
      }
   }

   public boolean isSameDay(CalendarData var1) {
      boolean var2;
      if (var1.day == this.day && var1.month == this.month && var1.year == this.year) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("CalendarData{year=");
      var1.append(this.year);
      var1.append(", month=");
      var1.append(this.month);
      var1.append(", day=");
      var1.append(this.day);
      var1.append(", week=");
      var1.append(this.week);
      var1.append(", isNextMonthDay=");
      var1.append(this.isNextMonthDay);
      var1.append(", isLastMonthDay=");
      var1.append(this.isLastMonthDay);
      var1.append('}');
      return var1.toString();
   }
}
