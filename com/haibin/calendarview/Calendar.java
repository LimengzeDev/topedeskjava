package com.haibin.calendarview;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Calendar implements Serializable, Comparable<Calendar> {
   private static final long serialVersionUID = 141315161718191143L;
   private int day;
   private String gregorianFestival;
   private boolean isCurrentDay;
   private boolean isCurrentMonth;
   private boolean isLeapYear;
   private boolean isWeekend;
   private int leapMonth;
   private String lunar;
   private Calendar lunarCalendar;
   private int month;
   private String scheme;
   private int schemeColor;
   private List<Scheme> schemes;
   private String solarTerm;
   private String traditionFestival;
   private int week;
   private int year;

   public void addScheme(int var1, int var2, String var3) {
      if (this.schemes == null) {
         this.schemes = new ArrayList();
      }

      this.schemes.add(new Scheme(var1, var2, var3));
   }

   public void addScheme(int var1, int var2, String var3, String var4) {
      if (this.schemes == null) {
         this.schemes = new ArrayList();
      }

      this.schemes.add(new Scheme(var1, var2, var3, var4));
   }

   public void addScheme(int var1, String var2) {
      if (this.schemes == null) {
         this.schemes = new ArrayList();
      }

      this.schemes.add(new Scheme(var1, var2));
   }

   public void addScheme(int var1, String var2, String var3) {
      if (this.schemes == null) {
         this.schemes = new ArrayList();
      }

      this.schemes.add(new Scheme(var1, var2, var3));
   }

   public void addScheme(Scheme var1) {
      if (this.schemes == null) {
         this.schemes = new ArrayList();
      }

      this.schemes.add(var1);
   }

   final void clearScheme() {
      this.setScheme("");
      this.setSchemeColor(0);
      this.setSchemes((List)null);
   }

   public int compareTo(Calendar var1) {
      return var1 == null ? 1 : this.toString().compareTo(var1.toString());
   }

   public final int differ(Calendar var1) {
      return CalendarUtil.differ(this, var1);
   }

   public boolean equals(Object var1) {
      if (var1 != null && var1 instanceof Calendar) {
         Calendar var2 = (Calendar)var1;
         if (var2.getYear() == this.year && var2.getMonth() == this.month && var2.getDay() == this.day) {
            return true;
         }
      }

      return super.equals(var1);
   }

   public int getDay() {
      return this.day;
   }

   public String getGregorianFestival() {
      return this.gregorianFestival;
   }

   public int getLeapMonth() {
      return this.leapMonth;
   }

   public String getLunar() {
      return this.lunar;
   }

   public Calendar getLunarCalendar() {
      return this.lunarCalendar;
   }

   public int getMonth() {
      return this.month;
   }

   public String getScheme() {
      return this.scheme;
   }

   public int getSchemeColor() {
      return this.schemeColor;
   }

   public List<Scheme> getSchemes() {
      return this.schemes;
   }

   public String getSolarTerm() {
      return this.solarTerm;
   }

   public long getTimeInMillis() {
      java.util.Calendar var1 = java.util.Calendar.getInstance();
      var1.set(1, this.year);
      var1.set(2, this.month - 1);
      var1.set(5, this.day);
      return var1.getTimeInMillis();
   }

   public String getTraditionFestival() {
      return this.traditionFestival;
   }

   public int getWeek() {
      return this.week;
   }

   public int getYear() {
      return this.year;
   }

   public boolean hasScheme() {
      List var1 = this.schemes;
      if (var1 != null && var1.size() != 0) {
         return true;
      } else {
         return !TextUtils.isEmpty(this.scheme);
      }
   }

   public boolean isAvailable() {
      int var8 = this.year;
      boolean var7 = true;
      boolean var1;
      if (var8 > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      int var5 = this.month;
      boolean var2;
      if (var5 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      int var4 = this.day;
      boolean var3;
      if (var4 > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      boolean var9;
      if (var4 <= 31) {
         var9 = true;
      } else {
         var9 = false;
      }

      boolean var10;
      if (var5 <= 12) {
         var10 = true;
      } else {
         var10 = false;
      }

      boolean var6;
      if (var8 >= 1900) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var8 > 2099) {
         var7 = false;
      }

      return var1 & var2 & var3 & var9 & var10 & var6 & var7;
   }

   public boolean isCurrentDay() {
      return this.isCurrentDay;
   }

   public boolean isCurrentMonth() {
      return this.isCurrentMonth;
   }

   public boolean isLeapYear() {
      return this.isLeapYear;
   }

   public boolean isSameMonth(Calendar var1) {
      boolean var2;
      if (this.year == var1.getYear() && this.month == var1.getMonth()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isWeekend() {
      return this.isWeekend;
   }

   final void mergeScheme(Calendar var1, String var2) {
      if (var1 != null) {
         if (!TextUtils.isEmpty(var1.getScheme())) {
            var2 = var1.getScheme();
         }

         this.setScheme(var2);
         this.setSchemeColor(var1.getSchemeColor());
         this.setSchemes(var1.getSchemes());
      }
   }

   public void setCurrentDay(boolean var1) {
      this.isCurrentDay = var1;
   }

   public void setCurrentMonth(boolean var1) {
      this.isCurrentMonth = var1;
   }

   public void setDay(int var1) {
      this.day = var1;
   }

   public void setGregorianFestival(String var1) {
      this.gregorianFestival = var1;
   }

   public void setLeapMonth(int var1) {
      this.leapMonth = var1;
   }

   public void setLeapYear(boolean var1) {
      this.isLeapYear = var1;
   }

   public void setLunar(String var1) {
      this.lunar = var1;
   }

   public void setLunarCalendar(Calendar var1) {
      this.lunarCalendar = var1;
   }

   public void setMonth(int var1) {
      this.month = var1;
   }

   public void setScheme(String var1) {
      this.scheme = var1;
   }

   public void setSchemeColor(int var1) {
      this.schemeColor = var1;
   }

   public void setSchemes(List<Scheme> var1) {
      this.schemes = var1;
   }

   public void setSolarTerm(String var1) {
      this.solarTerm = var1;
   }

   public void setTraditionFestival(String var1) {
      this.traditionFestival = var1;
   }

   public void setWeek(int var1) {
      this.week = var1;
   }

   public void setWeekend(boolean var1) {
      this.isWeekend = var1;
   }

   public void setYear(int var1) {
      this.year = var1;
   }

   public String toString() {
      StringBuilder var3 = new StringBuilder();
      var3.append(this.year);
      var3.append("");
      int var1 = this.month;
      StringBuilder var2;
      Object var4;
      if (var1 < 10) {
         var2 = new StringBuilder();
         var2.append("0");
         var2.append(this.month);
         var4 = var2.toString();
      } else {
         var4 = var1;
      }

      var3.append(var4);
      var3.append("");
      var1 = this.day;
      if (var1 < 10) {
         var2 = new StringBuilder();
         var2.append("0");
         var2.append(this.day);
         var4 = var2.toString();
      } else {
         var4 = var1;
      }

      var3.append(var4);
      return var3.toString();
   }

   public static final class Scheme implements Serializable {
      private Object obj;
      private String other;
      private String scheme;
      private int shcemeColor;
      private int type;

      public Scheme() {
      }

      public Scheme(int var1, int var2, String var3) {
         this.type = var1;
         this.shcemeColor = var2;
         this.scheme = var3;
      }

      public Scheme(int var1, int var2, String var3, String var4) {
         this.type = var1;
         this.shcemeColor = var2;
         this.scheme = var3;
         this.other = var4;
      }

      public Scheme(int var1, String var2) {
         this.shcemeColor = var1;
         this.scheme = var2;
      }

      public Scheme(int var1, String var2, String var3) {
         this.shcemeColor = var1;
         this.scheme = var2;
         this.other = var3;
      }

      public Object getObj() {
         return this.obj;
      }

      public String getOther() {
         return this.other;
      }

      public String getScheme() {
         return this.scheme;
      }

      public int getShcemeColor() {
         return this.shcemeColor;
      }

      public int getType() {
         return this.type;
      }

      public void setObj(Object var1) {
         this.obj = var1;
      }

      public void setOther(String var1) {
         this.other = var1;
      }

      public void setScheme(String var1) {
         this.scheme = var1;
      }

      public void setShcemeColor(int var1) {
         this.shcemeColor = var1;
      }

      public void setType(int var1) {
         this.type = var1;
      }
   }
}
