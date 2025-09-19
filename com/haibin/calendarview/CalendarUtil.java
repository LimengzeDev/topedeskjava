package com.haibin.calendarview;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public final class CalendarUtil {
   private static final long ONE_DAY = 86400000L;

   public static int compareTo(int var0, int var1, int var2, int var3, int var4, int var5) {
      Calendar var7 = new Calendar();
      var7.setYear(var0);
      var7.setMonth(var1);
      var7.setDay(var2);
      Calendar var6 = new Calendar();
      var6.setYear(var3);
      var6.setMonth(var4);
      var6.setDay(var5);
      return var7.compareTo(var6);
   }

   public static int differ(Calendar var0, Calendar var1) {
      if (var0 == null) {
         return Integer.MIN_VALUE;
      } else if (var1 == null) {
         return Integer.MAX_VALUE;
      } else {
         java.util.Calendar var4 = java.util.Calendar.getInstance();
         var4.set(var0.getYear(), var0.getMonth() - 1, var0.getDay(), 12, 0, 0);
         long var2 = var4.getTimeInMillis();
         var4.set(var1.getYear(), var1.getMonth() - 1, var1.getDay(), 12, 0, 0);
         return (int)((var2 - var4.getTimeInMillis()) / 86400000L);
      }
   }

   static int dipToPx(Context var0, float var1) {
      return (int)(var1 * var0.getResources().getDisplayMetrics().density + 0.5F);
   }

   static int getDate(String var0, Date var1) {
      return Integer.parseInt((new SimpleDateFormat(var0)).format(var1));
   }

   static Calendar getFirstCalendarFromMonthViewPager(int var0, CalendarViewDelegate var1) {
      Calendar var5 = new Calendar();
      int var2 = var1.getMinYearMonth();
      boolean var3 = true;
      var5.setYear((var2 + var0 - 1) / 12 + var1.getMinYear());
      var5.setMonth((var0 + var1.getMinYearMonth() - 1) % 12 + 1);
      Calendar var4;
      if (var1.getDefaultCalendarSelectDay() != 0) {
         var0 = getMonthDaysCount(var5.getYear(), var5.getMonth());
         var4 = var1.mIndexCalendar;
         if (var4 != null && var4.getDay() != 0) {
            if (var0 >= var4.getDay()) {
               var0 = var4.getDay();
            }
         } else {
            var0 = 1;
         }

         var5.setDay(var0);
      } else {
         var5.setDay(1);
      }

      var4 = var5;
      if (!isCalendarInRange(var5, var1)) {
         if (isMinRangeEdge(var5, var1)) {
            var4 = var1.getMinRangeCalendar();
         } else {
            var4 = var1.getMaxRangeCalendar();
         }
      }

      if (var4.getYear() != var1.getCurrentDay().getYear() || var4.getMonth() != var1.getCurrentDay().getMonth()) {
         var3 = false;
      }

      var4.setCurrentMonth(var3);
      var4.setCurrentDay(var4.equals(var1.getCurrentDay()));
      LunarCalendar.setupLunarCalendar(var4);
      return var4;
   }

   public static Calendar getFirstCalendarStartWithMinCalendar(int var0, int var1, int var2, int var3, int var4) {
      java.util.Calendar var8 = java.util.Calendar.getInstance();
      var8.set(var0, var1 - 1, var2, 12, 0);
      long var5 = var8.getTimeInMillis();
      var5 += (long)((var3 - 1) * 7) * 86400000L;
      var8.setTimeInMillis(var5);
      var8.setTimeInMillis(var5 - (long)getWeekViewStartDiff(var8.get(1), var8.get(2) + 1, var8.get(5), var4) * 86400000L);
      Calendar var7 = new Calendar();
      var7.setYear(var8.get(1));
      var7.setMonth(var8.get(2) + 1);
      var7.setDay(var8.get(5));
      return var7;
   }

   public static int getMonthDaysCount(int var0, int var1) {
      byte var2;
      if (var1 != 1 && var1 != 3 && var1 != 5 && var1 != 7 && var1 != 8 && var1 != 10 && var1 != 12) {
         var2 = 0;
      } else {
         var2 = 31;
      }

      if (var1 == 4 || var1 == 6 || var1 == 9 || var1 == 11) {
         var2 = 30;
      }

      if (var1 == 2) {
         if (isLeapYear(var0)) {
            var2 = 29;
         } else {
            var2 = 28;
         }
      }

      return var2;
   }

   static int getMonthEndDiff(int var0, int var1, int var2) {
      return getMonthEndDiff(var0, var1, getMonthDaysCount(var0, var1), var2);
   }

   private static int getMonthEndDiff(int var0, int var1, int var2, int var3) {
      java.util.Calendar var4 = java.util.Calendar.getInstance();
      var4.set(var0, var1 - 1, var2);
      var0 = var4.get(7);
      if (var3 == 1) {
         return 7 - var0;
      } else if (var3 == 2) {
         if (var0 == 1) {
            var0 = 0;
         } else {
            var0 = 7 - var0 + 1;
         }

         return var0;
      } else {
         if (var0 == 7) {
            var0 = 6;
         } else {
            var0 = 7 - var0 - 1;
         }

         return var0;
      }
   }

   public static int getMonthViewHeight(int var0, int var1, int var2, int var3) {
      java.util.Calendar.getInstance().set(var0, var1 - 1, 1, 12, 0, 0);
      int var4 = getMonthViewStartDiff(var0, var1, var3);
      int var5 = getMonthDaysCount(var0, var1);
      return (var4 + var5 + getMonthEndDiff(var0, var1, var5, var3)) / 7 * var2;
   }

   public static int getMonthViewHeight(int var0, int var1, int var2, int var3, int var4) {
      return var4 == 0 ? var2 * 6 : getMonthViewHeight(var0, var1, var2, var3);
   }

   public static int getMonthViewLineCount(int var0, int var1, int var2, int var3) {
      if (var3 == 0) {
         return 6;
      } else {
         var3 = getMonthEndDiff(var0, var1, var2);
         return (getMonthViewStartDiff(var0, var1, var2) + getMonthDaysCount(var0, var1) + var3) / 7;
      }
   }

   static int getMonthViewStartDiff(int var0, int var1, int var2) {
      java.util.Calendar var3 = java.util.Calendar.getInstance();
      var3.set(var0, var1 - 1, 1, 12, 0, 0);
      var1 = var3.get(7);
      if (var2 == 1) {
         return var1 - 1;
      } else if (var2 == 2) {
         if (var1 == 1) {
            var0 = 6;
         } else {
            var0 = var1 - var2;
         }

         return var0;
      } else {
         var0 = var1;
         if (var1 == 7) {
            var0 = 0;
         }

         return var0;
      }
   }

   static int getMonthViewStartDiff(Calendar var0, int var1) {
      java.util.Calendar var3 = java.util.Calendar.getInstance();
      var3.set(var0.getYear(), var0.getMonth() - 1, 1, 12, 0, 0);
      int var2 = var3.get(7);
      if (var1 == 1) {
         return var2 - 1;
      } else if (var1 == 2) {
         if (var2 == 1) {
            var1 = 6;
         } else {
            var1 = var2 - var1;
         }

         return var1;
      } else {
         var1 = var2;
         if (var2 == 7) {
            var1 = 0;
         }

         return var1;
      }
   }

   public static Calendar getNextCalendar(Calendar var0) {
      java.util.Calendar var1 = java.util.Calendar.getInstance();
      var1.set(var0.getYear(), var0.getMonth() - 1, var0.getDay(), 12, 0, 0);
      var1.setTimeInMillis(var1.getTimeInMillis() + 86400000L);
      var0 = new Calendar();
      var0.setYear(var1.get(1));
      var0.setMonth(var1.get(2) + 1);
      var0.setDay(var1.get(5));
      return var0;
   }

   public static Calendar getPreCalendar(Calendar var0) {
      java.util.Calendar var1 = java.util.Calendar.getInstance();
      var1.set(var0.getYear(), var0.getMonth() - 1, var0.getDay(), 12, 0, 0);
      var1.setTimeInMillis(var1.getTimeInMillis() - 86400000L);
      var0 = new Calendar();
      var0.setYear(var1.get(1));
      var0.setMonth(var1.get(2) + 1);
      var0.setDay(var1.get(5));
      return var0;
   }

   static Calendar getRangeEdgeCalendar(Calendar var0, CalendarViewDelegate var1) {
      if (isCalendarInRange(var1.getCurrentDay(), var1) && var1.getDefaultCalendarSelectDay() != 2) {
         return var1.createCurrentDate();
      } else if (isCalendarInRange(var0, var1)) {
         return var0;
      } else {
         return var1.getMinRangeCalendar().isSameMonth(var0) ? var1.getMinRangeCalendar() : var1.getMaxRangeCalendar();
      }
   }

   static List<Calendar> getWeekCalendars(Calendar var0, CalendarViewDelegate var1) {
      long var6 = var0.getTimeInMillis();
      java.util.Calendar var8 = java.util.Calendar.getInstance();
      var8.set(var0.getYear(), var0.getMonth() - 1, var0.getDay(), 12, 0);
      int var3 = var8.get(7);
      int var2;
      if (var1.getWeekStart() == 1) {
         var2 = var3 - 1;
      } else if (var1.getWeekStart() == 2) {
         if (var3 == 1) {
            var2 = 6;
         } else {
            var2 = var3 - var1.getWeekStart();
         }
      } else {
         var2 = var3;
         if (var3 == 7) {
            var2 = 0;
         }
      }

      long var4 = (long)var2;
      var8 = java.util.Calendar.getInstance();
      var8.setTimeInMillis(var6 - var4 * 86400000L);
      var0 = new Calendar();
      var0.setYear(var8.get(1));
      var0.setMonth(var8.get(2) + 1);
      var0.setDay(var8.get(5));
      return initCalendarForWeekView(var0, var1, var1.getWeekStart());
   }

   public static int getWeekCountBetweenBothCalendar(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      java.util.Calendar var11 = java.util.Calendar.getInstance();
      var11.set(var0, var1 - 1, var2);
      long var7 = var11.getTimeInMillis();
      var0 = getWeekViewStartDiff(var0, var1, var2, var6);
      var11.set(var3, var4 - 1, var5);
      long var9 = var11.getTimeInMillis();
      return (var0 + getWeekViewEndDiff(var3, var4, var5, var6) + (int)((var9 - var7) / 86400000L) + 1) / 7;
   }

   static int getWeekFormCalendar(Calendar var0) {
      java.util.Calendar var1 = java.util.Calendar.getInstance();
      var1.set(var0.getYear(), var0.getMonth() - 1, var0.getDay());
      return var1.get(7) - 1;
   }

   public static int getWeekFromCalendarStartWithMinCalendar(Calendar var0, int var1, int var2, int var3, int var4) {
      java.util.Calendar var9 = java.util.Calendar.getInstance();
      var9.set(var1, var2 - 1, var3);
      long var7 = var9.getTimeInMillis();
      var3 = getWeekViewStartDiff(var1, var2, var3, var4);
      int var6 = getWeekViewStartDiff(var0.getYear(), var0.getMonth(), var0.getDay(), var4);
      var4 = var0.getYear();
      int var5 = var0.getMonth();
      var2 = var0.getDay();
      var1 = var2;
      if (var6 == 0) {
         var1 = var2 + 1;
      }

      var9.set(var4, var5 - 1, var1);
      return (var3 + (int)((var9.getTimeInMillis() - var7) / 86400000L)) / 7 + 1;
   }

   public static int getWeekFromDayInMonth(Calendar var0, int var1) {
      java.util.Calendar.getInstance().set(var0.getYear(), var0.getMonth() - 1, 1, 12, 0, 0);
      var1 = getMonthViewStartDiff(var0, var1);
      return (var0.getDay() + var1 - 1) / 7 + 1;
   }

   public static int getWeekViewEndDiff(int var0, int var1, int var2, int var3) {
      java.util.Calendar var4 = java.util.Calendar.getInstance();
      var4.set(var0, var1 - 1, var2, 12, 0);
      var0 = var4.get(7);
      if (var3 == 1) {
         return 7 - var0;
      } else if (var3 == 2) {
         if (var0 == 1) {
            var0 = 0;
         } else {
            var0 = 7 - var0 + 1;
         }

         return var0;
      } else {
         if (var0 == 7) {
            var0 = 6;
         } else {
            var0 = 7 - var0 - 1;
         }

         return var0;
      }
   }

   static int getWeekViewIndexFromCalendar(Calendar var0, int var1) {
      return getWeekViewStartDiff(var0.getYear(), var0.getMonth(), var0.getDay(), var1);
   }

   private static int getWeekViewStartDiff(int var0, int var1, int var2, int var3) {
      java.util.Calendar var4 = java.util.Calendar.getInstance();
      var4.set(var0, var1 - 1, var2, 12, 0);
      var1 = var4.get(7);
      if (var3 == 1) {
         return var1 - 1;
      } else if (var3 == 2) {
         if (var1 == 1) {
            var0 = 6;
         } else {
            var0 = var1 - var3;
         }

         return var0;
      } else {
         var0 = var1;
         if (var1 == 7) {
            var0 = 0;
         }

         return var0;
      }
   }

   static List<Calendar> initCalendarForMonthView(int var0, int var1, Calendar var2, int var3) {
      java.util.Calendar var12 = java.util.Calendar.getInstance();
      int var4 = var1 - 1;
      var12.set(var0, var4, 1);
      int var10 = getMonthViewStartDiff(var0, var1, var3);
      int var11 = getMonthDaysCount(var0, var1);
      ArrayList var13 = new ArrayList();
      int var6 = 12;
      int var8 = 0;
      int var5;
      int var7;
      int var9;
      if (var1 == 1) {
         var4 = var0 - 1;
         if (var10 == 0) {
            var3 = 0;
         } else {
            var3 = getMonthDaysCount(var4, 12);
         }

         var7 = var3;
         var9 = var1 + 1;
         var5 = var0;
         var3 = var4;
         var4 = var6;
         var6 = var9;
      } else if (var1 == 12) {
         if (var10 == 0) {
            var3 = 0;
         } else {
            var3 = getMonthDaysCount(var0, var4);
         }

         var5 = var0 + 1;
         var7 = var3;
         var6 = 1;
         var3 = var0;
      } else {
         if (var10 == 0) {
            var3 = 0;
         } else {
            var3 = getMonthDaysCount(var0, var4);
         }

         var7 = var3;
         var3 = var0;
         var6 = var1 + 1;
         var5 = var0;
      }

      for(var9 = 1; var8 < 42; ++var8) {
         Calendar var14 = new Calendar();
         if (var8 < var10) {
            var14.setYear(var3);
            var14.setMonth(var4);
            var14.setDay(var7 - var10 + var8 + 1);
         } else if (var8 >= var11 + var10) {
            var14.setYear(var5);
            var14.setMonth(var6);
            var14.setDay(var9);
            ++var9;
         } else {
            var14.setYear(var0);
            var14.setMonth(var1);
            var14.setCurrentMonth(true);
            var14.setDay(var8 - var10 + 1);
         }

         if (var14.equals(var2)) {
            var14.setCurrentDay(true);
         }

         LunarCalendar.setupLunarCalendar(var14);
         var13.add(var14);
      }

      return var13;
   }

   static List<Calendar> initCalendarForWeekView(Calendar var0, CalendarViewDelegate var1, int var2) {
      java.util.Calendar var6 = java.util.Calendar.getInstance();
      var6.set(var0.getYear(), var0.getMonth() - 1, var0.getDay(), 12, 0);
      long var3 = var6.getTimeInMillis();
      ArrayList var5 = new ArrayList();
      var6.setTimeInMillis(var3);
      Calendar var7 = new Calendar();
      var7.setYear(var0.getYear());
      var7.setMonth(var0.getMonth());
      var7.setDay(var0.getDay());
      if (var7.equals(var1.getCurrentDay())) {
         var7.setCurrentDay(true);
      }

      LunarCalendar.setupLunarCalendar(var7);
      var7.setCurrentMonth(true);
      var5.add(var7);

      for(var2 = 1; var2 <= 6; ++var2) {
         var6.setTimeInMillis((long)var2 * 86400000L + var3);
         var0 = new Calendar();
         var0.setYear(var6.get(1));
         var0.setMonth(var6.get(2) + 1);
         var0.setDay(var6.get(5));
         if (var0.equals(var1.getCurrentDay())) {
            var0.setCurrentDay(true);
         }

         LunarCalendar.setupLunarCalendar(var0);
         var0.setCurrentMonth(true);
         var5.add(var0);
      }

      return var5;
   }

   static boolean isCalendarInRange(Calendar var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      java.util.Calendar var14 = java.util.Calendar.getInstance();
      boolean var13 = true;
      var14.set(var1, var2 - 1, var3);
      long var9 = var14.getTimeInMillis();
      var14.set(var4, var5 - 1, var6);
      long var7 = var14.getTimeInMillis();
      var14.set(var0.getYear(), var0.getMonth() - 1, var0.getDay());
      long var11 = var14.getTimeInMillis();
      if (var11 < var9 || var11 > var7) {
         var13 = false;
      }

      return var13;
   }

   static boolean isCalendarInRange(Calendar var0, CalendarViewDelegate var1) {
      return isCalendarInRange(var0, var1.getMinYear(), var1.getMinYearMonth(), var1.getMinYearDay(), var1.getMaxYear(), var1.getMaxYearMonth(), var1.getMaxYearDay());
   }

   public static boolean isLeapYear(int var0) {
      boolean var1;
      if ((var0 % 4 != 0 || var0 % 100 == 0) && var0 % 400 != 0) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isMinRangeEdge(Calendar var0, CalendarViewDelegate var1) {
      java.util.Calendar var7 = java.util.Calendar.getInstance();
      int var2 = var1.getMinYear();
      int var3 = var1.getMinYearMonth();
      boolean var6 = true;
      var7.set(var2, var3 - 1, var1.getMinYearDay(), 12, 0);
      long var4 = var7.getTimeInMillis();
      var7.set(var0.getYear(), var0.getMonth() - 1, var0.getDay(), 12, 0);
      if (var7.getTimeInMillis() >= var4) {
         var6 = false;
      }

      return var6;
   }

   static boolean isMonthInRange(int var0, int var1, int var2, int var3, int var4, int var5) {
      boolean var6;
      if (var0 < var2 || var0 > var4 || var0 == var2 && var1 < var3 || var0 == var4 && var1 > var5) {
         var6 = false;
      } else {
         var6 = true;
      }

      return var6;
   }

   public static boolean isWeekend(Calendar var0) {
      int var1 = getWeekFormCalendar(var0);
      boolean var2;
      if (var1 != 0 && var1 != 6) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }
}
