package com.haibin.calendarview;

import android.content.Context;
import android.text.TextUtils;
import com.tpln.view.R.array;
import java.util.HashMap;
import java.util.Map;

public final class LunarCalendar {
   static final boolean $assertionsDisabled = false;
   private static String[] DAY_STR;
   private static final int[] LUNAR_INFO = new int[]{19416, 19168, 42352, 21717, 53856, 55632, 91476, 22176, 39632, 21970, 19168, 42422, 42192, 53840, 119381, 46400, 54944, 44450, 38320, 84343, 18800, 42160, 46261, 27216, 27968, 109396, 11104, 38256, 21234, 18800, 25958, 54432, 59984, 28309, 23248, 11104, 100067, 37600, 116951, 51536, 54432, 120998, 46416, 22176, 107956, 9680, 37584, 53938, 43344, 46423, 27808, 46416, 86869, 19872, 42416, 83315, 21168, 43432, 59728, 27296, 44710, 43856, 19296, 43748, 42352, 21088, 62051, 55632, 23383, 22176, 38608, 19925, 19152, 42192, 54484, 53840, 54616, 46400, 46752, 103846, 38320, 18864, 43380, 42160, 45690, 27216, 27968, 44870, 43872, 38256, 19189, 18800, 25776, 29859, 59984, 27480, 21952, 43872, 38613, 37600, 51552, 55636, 54432, 55888, 30034, 22176, 43959, 9680, 37584, 51893, 43344, 46240, 47780, 44368, 21977, 19360, 42416, 86390, 21168, 43312, 31060, 27296, 44368, 23378, 19296, 42726, 42208, 53856, 60005, 54576, 23200, 30371, 38608, 19195, 19152, 42192, 118966, 53840, 54560, 56645, 46496, 22224, 21938, 18864, 42359, 42160, 43600, 111189, 27936, 44448, 84835, 37744, 18936, 18800, 25776, 92326, 59984, 27424, 108228, 43744, 41696, 53987, 51552, 54615, 54432, 55888, 23893, 22176, 42704, 21972, 21200, 43448, 43344, 46240, 46758, 44368, 21920, 43940, 42416, 21168, 45683, 26928, 29495, 27296, 44368, 84821, 19296, 42352, 21732, 53600, 59752, 54560, 55968, 92838, 22224, 19168, 43476, 41680, 53584, 62034, 54560};
   private static String[] MONTH_STR;
   private static String[] SOLAR_CALENDAR = null;
   private static final Map<Integer, String[]> SOLAR_TERMS = new HashMap();
   private static final Map<Integer, String[]> SPECIAL_FESTIVAL = new HashMap();
   private static String[] SPECIAL_FESTIVAL_STR;
   private static String[] TRADITION_FESTIVAL_STR;

   private static String dateToString(int var0, int var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var0);
      var3.append(getString(var1, var2));
      return var3.toString();
   }

   public static int daysInLunarMonth(int var0, int var1) {
      return (LUNAR_INFO[var0 - 1900] & 65536 >> var1) == 0 ? 29 : 30;
   }

   public static String getLunarText(int var0, int var1, int var2) {
      String var3 = getSolarTerm(var0, var1, var2);
      String var4 = gregorianFestival(var1, var2);
      if (!TextUtils.isEmpty(var4)) {
         return var4;
      } else if (!TextUtils.isEmpty(var3)) {
         return var3;
      } else {
         int[] var5 = LunarUtil.solarToLunar(var0, var1, var2);
         var4 = getTraditionFestival(var5[0], var5[1], var5[2]);
         return !TextUtils.isEmpty(var4) ? var4 : numToChinese(var5[1], var5[2], var5[3]);
      }
   }

   public static String getLunarText(Calendar var0) {
      return getLunarText(var0.getYear(), var0.getMonth(), var0.getDay());
   }

   private static String getSolarTerm(int var0, int var1, int var2) {
      Map var3 = SOLAR_TERMS;
      if (!var3.containsKey(var0)) {
         var3.put(var0, SolarTermUtil.getSolarTerms(var0));
      }

      String[] var4 = (String[])var3.get(var0);
      StringBuilder var6 = new StringBuilder();
      var6.append(var0);
      var6.append(getString(var1, var2));
      String var5 = var6.toString();
      var1 = var4.length;
      var0 = 0;

      String var7;
      while(true) {
         var7 = "";
         if (var0 >= var1) {
            break;
         }

         var7 = var4[var0];
         if (var7.contains(var5)) {
            var7 = var7.replace(var5, "");
            break;
         }

         ++var0;
      }

      return var7;
   }

   private static String getSpecialFestival(int var0, int var1, int var2) {
      Map var3 = SPECIAL_FESTIVAL;
      if (!var3.containsKey(var0)) {
         var3.put(var0, getSpecialFestivals(var0));
      }

      String[] var4 = (String[])var3.get(var0);
      StringBuilder var6 = new StringBuilder();
      var6.append(var0);
      var6.append(getString(var1, var2));
      String var5 = var6.toString();
      var1 = var4.length;
      var0 = 0;

      String var7;
      while(true) {
         var7 = "";
         if (var0 >= var1) {
            break;
         }

         var7 = var4[var0];
         if (var7.contains(var5)) {
            var7 = var7.replace(var5, "");
            break;
         }

         ++var0;
      }

      return var7;
   }

   private static String[] getSpecialFestivals(int var0) {
      String[] var2 = new String[3];
      java.util.Calendar var3 = java.util.Calendar.getInstance();
      var3.set(var0, 4, 1);
      int var1 = 7 - var3.get(7) + 1;
      StringBuilder var4;
      if (var1 == 7) {
         var4 = new StringBuilder();
         var4.append(dateToString(var0, 5, var1 + 1));
         var4.append(SPECIAL_FESTIVAL_STR[0]);
         var2[0] = var4.toString();
      } else {
         var4 = new StringBuilder();
         var4.append(dateToString(var0, 5, var1 + 7 + 1));
         var4.append(SPECIAL_FESTIVAL_STR[0]);
         var2[0] = var4.toString();
      }

      var3.set(var0, 5, 1);
      var1 = 7 - var3.get(7) + 1;
      if (var1 == 7) {
         var4 = new StringBuilder();
         var4.append(dateToString(var0, 6, var1 + 7 + 1));
         var4.append(SPECIAL_FESTIVAL_STR[1]);
         var2[1] = var4.toString();
      } else {
         var4 = new StringBuilder();
         var4.append(dateToString(var0, 6, var1 + 7 + 7 + 1));
         var4.append(SPECIAL_FESTIVAL_STR[1]);
         var2[1] = var4.toString();
      }

      var3.set(var0, 10, 1);
      var1 = 7 - var3.get(7) + 1;
      StringBuilder var5;
      if (var1 <= 2) {
         var5 = new StringBuilder();
         var5.append(dateToString(var0, 11, var1 + 21 + 5));
         var5.append(SPECIAL_FESTIVAL_STR[2]);
         var2[2] = var5.toString();
      } else {
         var5 = new StringBuilder();
         var5.append(dateToString(var0, 11, var1 + 14 + 5));
         var5.append(SPECIAL_FESTIVAL_STR[2]);
         var2[2] = var5.toString();
      }

      return var2;
   }

   private static String getString(int var0, int var1) {
      StringBuilder var3 = new StringBuilder();
      String var2;
      StringBuilder var4;
      if (var0 >= 10) {
         var2 = String.valueOf(var0);
      } else {
         var4 = new StringBuilder();
         var4.append("0");
         var4.append(var0);
         var2 = var4.toString();
      }

      var3.append(var2);
      Object var5;
      if (var1 >= 10) {
         var5 = var1;
      } else {
         var4 = new StringBuilder();
         var4.append("0");
         var4.append(var1);
         var5 = var4.toString();
      }

      var3.append(var5);
      return var3.toString();
   }

   private static String getTraditionFestival(int var0, int var1, int var2) {
      byte var3 = 0;
      if (var1 == 12 && var2 == daysInLunarMonth(var0, var1)) {
         return TRADITION_FESTIVAL_STR[0];
      } else {
         String var5 = getString(var1, var2);
         String[] var6 = TRADITION_FESTIVAL_STR;
         var1 = var6.length;
         var0 = var3;

         String var4;
         while(true) {
            var4 = "";
            if (var0 >= var1) {
               break;
            }

            var4 = var6[var0];
            if (var4.contains(var5)) {
               var4 = var4.replace(var5, "");
               break;
            }

            ++var0;
         }

         return var4;
      }
   }

   private static String gregorianFestival(int var0, int var1) {
      String var3 = getString(var0, var1);
      String[] var4 = SOLAR_CALENDAR;
      var1 = var4.length;
      var0 = 0;

      String var2;
      while(true) {
         var2 = "";
         if (var0 >= var1) {
            break;
         }

         var2 = var4[var0];
         if (var2.contains(var3)) {
            var2 = var2.replace(var3, "");
            break;
         }

         ++var0;
      }

      return var2;
   }

   static void init(Context var0) {
      if (MONTH_STR == null) {
         TrunkBranchAnnals.init(var0);
         SolarTermUtil.init(var0);
         MONTH_STR = var0.getResources().getStringArray(array.lunar_first_of_month);
         TRADITION_FESTIVAL_STR = var0.getResources().getStringArray(array.tradition_festival);
         DAY_STR = var0.getResources().getStringArray(array.lunar_str);
         SPECIAL_FESTIVAL_STR = var0.getResources().getStringArray(array.special_festivals);
         SOLAR_CALENDAR = var0.getResources().getStringArray(array.solar_festival);
      }
   }

   private static String numToChinese(int var0, int var1, int var2) {
      return var1 == 1 ? numToChineseMonth(var0, var2) : DAY_STR[var1 - 1];
   }

   private static String numToChineseMonth(int var0, int var1) {
      if (var1 == 1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("闰");
         var2.append(MONTH_STR[var0 - 1]);
         return var2.toString();
      } else {
         return MONTH_STR[var0 - 1];
      }
   }

   public static void setupLunarCalendar(Calendar var0) {
      int var3 = var0.getYear();
      int var2 = var0.getMonth();
      int var1 = var0.getDay();
      var0.setWeekend(CalendarUtil.isWeekend(var0));
      var0.setWeek(CalendarUtil.getWeekFormCalendar(var0));
      Calendar var7 = new Calendar();
      var0.setLunarCalendar(var7);
      int[] var4 = LunarUtil.solarToLunar(var3, var2, var1);
      var7.setYear(var4[0]);
      var7.setMonth(var4[1]);
      var7.setDay(var4[2]);
      var0.setLeapYear(CalendarUtil.isLeapYear(var3));
      if (var4[3] == 1) {
         var0.setLeapMonth(var4[1]);
         var7.setLeapMonth(var4[1]);
      }

      String var8 = getSolarTerm(var3, var2, var1);
      String var5 = gregorianFestival(var2, var1);
      String var6 = getTraditionFestival(var4[0], var4[1], var4[2]);
      String var9 = numToChinese(var4[1], var4[2], var4[3]);
      String var10 = var5;
      if (TextUtils.isEmpty(var5)) {
         var10 = getSpecialFestival(var3, var2, var1);
      }

      var0.setSolarTerm(var8);
      var0.setGregorianFestival(var10);
      var0.setTraditionFestival(var6);
      var7.setTraditionFestival(var6);
      var7.setSolarTerm(var8);
      if (!TextUtils.isEmpty(var8)) {
         var0.setLunar(var8);
      } else if (!TextUtils.isEmpty(var10)) {
         var0.setLunar(var10);
      } else if (!TextUtils.isEmpty(var6)) {
         var0.setLunar(var6);
      } else {
         var0.setLunar(var9);
      }

      var7.setLunar(var9);
   }
}
