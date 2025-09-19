package com.tpln.clauncher.view.weekcalendar.utils;

import android.content.Context;
import com.tpln.clauncher.view.weekcalendar.entity.CalendarData;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class WeekCalendarUtil {
   private static int dayOfWeek;
   private static int daysOfMonth;
   private static int eachDayOfWeek;

   public static CalendarData getDayOfLastDay(CalendarData var0) {
      CalendarData var1 = new CalendarData();
      var1.week = getWeekOfLastDay(var0.week);
      CalendarData var2 = getTheDayOfLastMonth(var0);
      if (var0.day == 1) {
         var1.day = getDaysOfMonth(var2);
         var1.month = var2.month;
         var1.year = var2.year;
      } else {
         var1.day = var0.day - 1;
         var1.month = var0.month;
         var1.year = var0.year;
      }

      return var1;
   }

   public static CalendarData getDayOfNextDay(CalendarData var0) {
      CalendarData var1 = new CalendarData();
      CalendarData var2 = getTheDayOfNextMonth(var0);
      var1.week = getWeekOfNextDay(var0.week);
      if (var0.day == getDaysOfMonth(var0)) {
         var1.day = 1;
         var1.month = var2.month;
         var1.year = var2.year;
      } else {
         var1.day = var0.day + 1;
         var1.month = var0.month;
         var1.year = var0.year;
      }

      return var1;
   }

   public static int getDaysOfMonth(CalendarData var0) {
      switch (var0.month) {
         case 1:
         case 3:
         case 5:
         case 7:
         case 8:
         case 10:
         case 12:
            daysOfMonth = 31;
            break;
         case 2:
            if (isLeapYear(var0.year)) {
               daysOfMonth = 29;
            } else {
               daysOfMonth = 28;
            }
            break;
         case 4:
         case 6:
         case 9:
         case 11:
            daysOfMonth = 30;
      }

      return daysOfMonth;
   }

   public static CalendarData getTheDayOfLastMonth(CalendarData var0) {
      CalendarData var2 = new CalendarData();
      int var1 = var0.month;
      if (var1 == 1) {
         var2.month = 12;
         var2.year = var0.year - 1;
         var2.day = var0.day;
      } else {
         var2.month = var1 - 1;
         var2.year = var0.year;
         var2.day = var0.day;
      }

      return var2;
   }

   public static CalendarData getTheDayOfNextMonth(CalendarData var0) {
      CalendarData var2 = new CalendarData();
      int var1 = var0.month;
      if (var1 == 12) {
         var2.month = 1;
         var2.year = var0.year + 1;
         var2.day = var0.day;
      } else {
         var2.month = var1 + 1;
         var2.year = var0.year;
         var2.day = var0.day;
      }

      return var2;
   }

   public static int getTheWeekPosition(Map<Integer, List<CalendarData>> var0, CalendarData var1) {
      Iterator var7 = var0.entrySet().iterator();
      int var2 = -1;

      while(true) {
         boolean var5 = var7.hasNext();
         int var3 = 0;
         if (!var5) {
            return 0;
         }

         Map.Entry var6 = (Map.Entry)var7.next();
         int var4 = var2 + 1;
         List var8 = (List)var6.getValue();

         while(true) {
            var2 = var4;
            if (var3 >= var8.size()) {
               break;
            }

            if (((CalendarData)var8.get(var3)).day == var1.day && ((CalendarData)var8.get(var3)).month == var1.month) {
               return var4;
            }

            ++var3;
         }
      }
   }

   public static int getWeekDay(CalendarData var0) {
      Calendar var2 = Calendar.getInstance();
      var2.set(var0.year, var0.month - 1, var0.day);
      int var1 = var2.get(7) - 1;
      eachDayOfWeek = var1;
      return var1;
   }

   public static int getWeekOfLastDay(int var0) {
      if (var0 == 0) {
         var0 = 6;
      } else {
         --var0;
      }

      return var0;
   }

   public static int getWeekOfNextDay(int var0) {
      if (var0 == 6) {
         var0 = 0;
      } else {
         ++var0;
      }

      return var0;
   }

   public static Map<Integer, String> getWeekString(Context var0) {
      LinkedHashMap var1 = new LinkedHashMap();
      var1.put(1, var0.getString(2131820552));
      var1.put(2, var0.getString(2131820556));
      var1.put(3, var0.getString(2131820557));
      var1.put(4, var0.getString(2131820555));
      var1.put(5, var0.getString(2131820547));
      var1.put(6, var0.getString(2131820553));
      var1.put(0, var0.getString(2131820554));
      return var1;
   }

   public static int getWeekdayOfEndDayInMonth(CalendarData var0) {
      return getWeekOfLastDay(getWeekdayOfFirstDayInMonth(getTheDayOfNextMonth(var0)));
   }

   public static int getWeekdayOfFirstDayInMonth(CalendarData var0) {
      Calendar var2 = Calendar.getInstance();
      var2.set(var0.year, var0.month - 1, 1);
      int var1 = var2.get(7) - 1;
      dayOfWeek = var1;
      return var1;
   }

   public static List<CalendarData> getWholeMonth(CalendarData var0) {
      ArrayList var5 = new ArrayList();
      int var2 = getDaysOfMonth(var0);
      int var1 = 0;

      while(var1 < var2) {
         int var3 = var0.year;
         int var4 = var0.month;
         ++var1;
         var5.add(new CalendarData(var3, var4, var1));
      }

      return var5;
   }

   public static List<CalendarData> getWholeMonthDay(CalendarData var0) {
      ArrayList var6 = new ArrayList();
      int var5 = getWeekdayOfFirstDayInMonth(var0);
      int var4 = getWeekdayOfEndDayInMonth(var0);
      var6.addAll(getWholeMonth(var0));
      byte var3 = 0;
      int var1 = 0;

      while(true) {
         int var2 = var3;
         if (var1 >= var5) {
            while(var2 < 6 - var4) {
               var0 = getDayOfNextDay((CalendarData)var6.get(var6.size() - 1));
               var0.isNextMonthDay = true;
               var6.add(var0);
               ++var2;
            }

            return var6;
         }

         var0 = getDayOfLastDay((CalendarData)var6.get(0));
         var0.isLastMonthDay = true;
         var6.add(0, var0);
         ++var1;
      }
   }

   public static Map<Integer, List<CalendarData>> getWholeWeeks(List<CalendarData> var0) {
      LinkedHashMap var5 = new LinkedHashMap();
      int var4 = var0.size() / 7;

      for(int var1 = 0; var1 < var4; ++var1) {
         ArrayList var6 = new ArrayList();
         int var3 = var1 * 7;

         for(int var2 = var3; var2 < var3 + 7; ++var2) {
            var6.add((CalendarData)var0.get(var2));
            var5.put(var1, var6);
         }
      }

      return var5;
   }

   public static boolean isLeapYear(int var0) {
      int var1 = var0 % 100;
      if (var1 == 0 && var0 % 400 == 0) {
         return true;
      } else {
         return var1 != 0 && var0 % 4 == 0;
      }
   }
}
