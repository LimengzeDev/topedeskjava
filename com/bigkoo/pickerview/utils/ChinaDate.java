package com.bigkoo.pickerview.utils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

public class ChinaDate {
   private static final String[] Animals = new String[]{"鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊", "猴", "鸡", "狗", "猪"};
   private static final String[] Gan = new String[]{"甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸"};
   private static final String[] Zhi = new String[]{"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};
   private static final long[] lunarInfo = new long[]{19416L, 19168L, 42352L, 21717L, 53856L, 55632L, 91476L, 22176L, 39632L, 21970L, 19168L, 42422L, 42192L, 53840L, 119381L, 46400L, 54944L, 44450L, 38320L, 84343L, 18800L, 42160L, 46261L, 27216L, 27968L, 109396L, 11104L, 38256L, 21234L, 18800L, 25958L, 54432L, 59984L, 28309L, 23248L, 11104L, 100067L, 37600L, 116951L, 51536L, 54432L, 120998L, 46416L, 22176L, 107956L, 9680L, 37584L, 53938L, 43344L, 46423L, 27808L, 46416L, 86869L, 19872L, 42416L, 83315L, 21168L, 43432L, 59728L, 27296L, 44710L, 43856L, 19296L, 43748L, 42352L, 21088L, 62051L, 55632L, 23383L, 22176L, 38608L, 19925L, 19152L, 42192L, 54484L, 53840L, 54616L, 46400L, 46752L, 103846L, 38320L, 18864L, 43380L, 42160L, 45690L, 27216L, 27968L, 44870L, 43872L, 38256L, 19189L, 18800L, 25776L, 29859L, 59984L, 27480L, 21952L, 43872L, 38613L, 37600L, 51552L, 55636L, 54432L, 55888L, 30034L, 22176L, 43959L, 9680L, 37584L, 51893L, 43344L, 46240L, 47780L, 44368L, 21977L, 19360L, 42416L, 86390L, 21168L, 43312L, 31060L, 27296L, 44368L, 23378L, 19296L, 42726L, 42208L, 53856L, 60005L, 54576L, 23200L, 30371L, 38608L, 19195L, 19152L, 42192L, 118966L, 53840L, 54560L, 56645L, 46496L, 22224L, 21938L, 18864L, 42359L, 42160L, 43600L, 111189L, 27936L, 44448L, 84835L, 37744L, 18936L, 18800L, 25776L, 92326L, 59984L, 27424L, 108228L, 43744L, 41696L, 53987L, 51552L, 54615L, 54432L, 55888L, 23893L, 22176L, 42704L, 21972L, 21200L, 43448L, 43344L, 46240L, 46758L, 44368L, 21920L, 43940L, 42416L, 21168L, 45683L, 26928L, 29495L, 27296L, 44368L, 84821L, 19296L, 42352L, 21732L, 53600L, 59752L, 54560L, 55968L, 92838L, 22224L, 19168L, 43476L, 41680L, 53584L, 62034L, 54560L};
   private static final String[] nStr1 = new String[]{"", "正", "二", "三", "四", "五", "六", "七", "八", "九", "十", "冬", "腊"};
   private static SimpleDateFormat sdf = new SimpleDateFormat("yyyy年M月d日 EEEEE");

   public static final String AnimalsYear(int var0) {
      return Animals[(var0 - 4) % 12];
   }

   public static final long[] calElement(int var0, int var1, int var2) {
      long[] var9 = new long[7];
      int var3 = 1900;
      Date var10 = (new GregorianCalendar(1900, 0, 31)).getTime();
      long var5 = ((new GregorianCalendar(var0, var1 - 1, var2)).getTime().getTime() - var10.getTime()) / 86400000L;
      var9[5] = 40L + var5;
      var9[4] = 14L;
      var1 = 0;

      for(var0 = var3; var0 < 2100 && var5 > 0L; ++var0) {
         var1 = lYearDays(var0);
         var5 -= (long)var1;
         var9[4] += 12L;
      }

      var2 = var0;
      long var7 = var5;
      if (var5 < 0L) {
         var7 = var5 + (long)var1;
         var2 = var0 - 1;
         var9[4] -= 12L;
      }

      var9[0] = (long)var2;
      var9[3] = (long)(var2 - 1864);
      var3 = leapMonth(var2);
      var9[6] = 0L;
      var0 = 1;

      int var10002;
      for(var2 = var1; var0 < 13 && var7 > 0L; var0 = var1) {
         if (var3 > 0 && var0 == var3 + 1 && var9[6] == 0L) {
            var1 = var0 - 1;
            var9[6] = 1L;
            var0 = leapDays((int)var9[0]);
         } else {
            var2 = monthDays((int)var9[0], var0);
            var1 = var0;
            var0 = var2;
         }

         if (var9[6] == 1L && var1 == var3 + 1) {
            var9[6] = 0L;
         }

         var7 -= (long)var0;
         if (var9[6] == 0L) {
            var10002 = var9[4]++;
         }

         ++var1;
         var2 = var0;
      }

      long var11;
      int var4 = (var11 = var7 - 0L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
      var1 = var0;
      if (var4 == 0) {
         var1 = var0;
         if (var3 > 0) {
            var1 = var0;
            if (var0 == var3 + 1) {
               if (var9[6] == 1L) {
                  var9[6] = 0L;
                  var1 = var0;
               } else {
                  var9[6] = 1L;
                  var1 = var0 - 1;
                  var10002 = var9[4]--;
               }
            }
         }
      }

      if (var4 < 0) {
         var5 = var7 + (long)var2;
         --var1;
         var10002 = var9[4]--;
      } else {
         var5 = var7;
      }

      var9[1] = (long)var1;
      var9[2] = var5 + 1L;
      return var9;
   }

   public static final String cyclical(int var0) {
      return cyclicalm(var0 - 1900 + 36);
   }

   private static final String cyclicalm(int var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(Gan[var0 % 10]);
      var1.append(Zhi[var0 % 12]);
      return var1.toString();
   }

   public static final String getChinaDate(int var0) {
      if (var0 == 10) {
         return "初十";
      } else if (var0 == 20) {
         return "二十";
      } else if (var0 == 30) {
         return "三十";
      } else {
         int var1 = var0 / 10;
         String var2;
         if (var1 == 0) {
            var2 = "初";
         } else {
            var2 = "";
         }

         if (var1 == 1) {
            var2 = "十";
         }

         if (var1 == 2) {
            var2 = "廿";
         }

         if (var1 == 3) {
            var2 = "三";
         }

         StringBuilder var3;
         switch (var0 % 10) {
            case 1:
               var3 = new StringBuilder();
               var3.append(var2);
               var3.append("一");
               var2 = var3.toString();
               break;
            case 2:
               var3 = new StringBuilder();
               var3.append(var2);
               var3.append("二");
               var2 = var3.toString();
               break;
            case 3:
               var3 = new StringBuilder();
               var3.append(var2);
               var3.append("三");
               var2 = var3.toString();
               break;
            case 4:
               var3 = new StringBuilder();
               var3.append(var2);
               var3.append("四");
               var2 = var3.toString();
               break;
            case 5:
               var3 = new StringBuilder();
               var3.append(var2);
               var3.append("五");
               var2 = var3.toString();
               break;
            case 6:
               var3 = new StringBuilder();
               var3.append(var2);
               var3.append("六");
               var2 = var3.toString();
               break;
            case 7:
               var3 = new StringBuilder();
               var3.append(var2);
               var3.append("七");
               var2 = var3.toString();
               break;
            case 8:
               var3 = new StringBuilder();
               var3.append(var2);
               var3.append("八");
               var2 = var3.toString();
               break;
            case 9:
               var3 = new StringBuilder();
               var3.append(var2);
               var3.append("九");
               var2 = var3.toString();
         }

         return var2;
      }
   }

   public static String getCurrentLunarDate() {
      Calendar var1 = Calendar.getInstance(Locale.SIMPLIFIED_CHINESE);
      int var0 = var1.get(1);
      long[] var3 = calElement(var0, var1.get(2) + 1, var1.get(5));
      StringBuffer var2 = new StringBuffer();

      try {
         var2.append(sdf.format(var1.getTime()));
         var2.append(" 农历");
         var2.append(cyclical(var0));
         var2.append('(');
         var2.append(AnimalsYear(var0));
         var2.append(")年");
         var2.append(nStr1[(int)var3[1]]);
         var2.append("月");
         var2.append(getChinaDate((int)var3[2]));
         String var6 = var2.toString();
         return var6;
      } finally {
         ;
      }
   }

   public static ArrayList<String> getLunarDays(int var0) {
      ArrayList var2 = new ArrayList();

      for(int var1 = 1; var1 <= var0; ++var1) {
         var2.add(getChinaDate(var1));
      }

      return var2;
   }

   public static String getLunarYearText(int var0) {
      StringBuilder var2 = new StringBuilder();
      String[] var1 = Gan;
      var0 -= 4;
      var2.append(var1[var0 % 10]);
      var2.append(Zhi[var0 % 12]);
      var2.append("年");
      return var2.toString();
   }

   public static ArrayList<String> getMonths(int var0) {
      ArrayList var3 = new ArrayList();
      int var1 = 1;

      while(true) {
         String[] var2 = nStr1;
         StringBuilder var4;
         if (var1 >= var2.length) {
            if (leapMonth(var0) != 0) {
               var1 = leapMonth(var0);
               var4 = new StringBuilder();
               var4.append("闰");
               var4.append(var2[leapMonth(var0)]);
               var4.append("月");
               var3.add(var1, var4.toString());
            }

            return var3;
         }

         var4 = new StringBuilder();
         var4.append(var2[var1]);
         var4.append("月");
         var3.add(var4.toString());
         ++var1;
      }
   }

   public static ArrayList<String> getYears(int var0, int var1) {
      ArrayList var2;
      for(var2 = new ArrayList(); var0 < var1; ++var0) {
         var2.add(String.format("%s(%d)", getLunarYearText(var0), var0));
      }

      return var2;
   }

   private static final int lYearDays(int var0) {
      int var2 = 348;

      int var3;
      for(int var1 = 32768; var1 > 8; var2 = var3) {
         var3 = var2;
         if ((lunarInfo[var0 - 1900] & (long)var1) != 0L) {
            var3 = var2 + 1;
         }

         var1 >>= 1;
      }

      return var2 + leapDays(var0);
   }

   public static final int leapDays(int var0) {
      if (leapMonth(var0) != 0) {
         return (lunarInfo[var0 - 1900] & 65536L) != 0L ? 30 : 29;
      } else {
         return 0;
      }
   }

   public static final int leapMonth(int var0) {
      return (int)(lunarInfo[var0 - 1900] & 15L);
   }

   public static final int monthDays(int var0, int var1) {
      long var2 = lunarInfo[var0 - 1900];
      return ((long)(65536 >> var1) & var2) == 0L ? 29 : 30;
   }

   public static String oneDay(int var0, int var1, int var2) {
      long[] var3 = calElement(var0, var1, var2);
      StringBuffer var4 = new StringBuffer();

      try {
         var4.append(" 农历");
         var4.append(cyclical(var0));
         var4.append('(');
         var4.append(AnimalsYear(var0));
         var4.append(")年");
         var4.append(nStr1[(int)var3[1]]);
         var4.append("月");
         var4.append(getChinaDate((int)var3[2]));
         String var7 = var4.toString();
         return var7;
      } finally {
         ;
      }
   }
}
