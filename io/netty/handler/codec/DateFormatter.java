package io.netty.handler.codec;

import io.netty.util.AsciiString;
import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.ObjectUtil;
import java.util.BitSet;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public final class DateFormatter {
   private static final String[] CALENDAR_MONTH_TO_SHORT_NAME;
   private static final String[] DAY_OF_WEEK_TO_SHORT_NAME;
   private static final BitSet DELIMITERS;
   private static final FastThreadLocal<DateFormatter> INSTANCES;
   private final GregorianCalendar cal;
   private int dayOfMonth;
   private boolean dayOfMonthFound;
   private int hours;
   private int minutes;
   private int month;
   private boolean monthFound;
   private final StringBuilder sb;
   private int seconds;
   private boolean timeFound;
   private int year;
   private boolean yearFound;

   static {
      BitSet var1 = new BitSet();
      DELIMITERS = var1;
      var1.set(9);

      char var0;
      for(var0 = ' '; var0 <= '/'; ++var0) {
         DELIMITERS.set(var0);
      }

      for(var0 = ';'; var0 <= '@'; ++var0) {
         DELIMITERS.set(var0);
      }

      for(var0 = '['; var0 <= '`'; ++var0) {
         DELIMITERS.set(var0);
      }

      for(var0 = '{'; var0 <= '~'; ++var0) {
         DELIMITERS.set(var0);
      }

      DAY_OF_WEEK_TO_SHORT_NAME = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
      CALENDAR_MONTH_TO_SHORT_NAME = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
      INSTANCES = new FastThreadLocal<DateFormatter>() {
         protected DateFormatter initialValue() {
            return new DateFormatter();
         }
      };
   }

   private DateFormatter() {
      this.cal = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
      this.sb = new StringBuilder(29);
      this.reset();
   }

   // $FF: synthetic method
   DateFormatter(Object var1) {
      this();
   }

   public static StringBuilder append(Date var0, StringBuilder var1) {
      return formatter().append0((Date)ObjectUtil.checkNotNull(var0, "date"), (StringBuilder)ObjectUtil.checkNotNull(var1, "sb"));
   }

   private StringBuilder append0(Date var1, StringBuilder var2) {
      this.cal.setTime(var1);
      var2.append(DAY_OF_WEEK_TO_SHORT_NAME[this.cal.get(7) - 1]);
      var2.append(", ");
      var2.append(this.cal.get(5));
      var2.append(' ');
      var2.append(CALENDAR_MONTH_TO_SHORT_NAME[this.cal.get(2)]);
      var2.append(' ');
      var2.append(this.cal.get(1));
      var2.append(' ');
      appendZeroLeftPadded(this.cal.get(11), var2).append(':');
      appendZeroLeftPadded(this.cal.get(12), var2).append(':');
      StringBuilder var3 = appendZeroLeftPadded(this.cal.get(13), var2);
      var3.append(" GMT");
      return var3;
   }

   private static StringBuilder appendZeroLeftPadded(int var0, StringBuilder var1) {
      if (var0 < 10) {
         var1.append('0');
      }

      var1.append(var0);
      return var1;
   }

   private Date computeDate() {
      this.cal.set(5, this.dayOfMonth);
      this.cal.set(2, this.month);
      this.cal.set(1, this.year);
      this.cal.set(11, this.hours);
      this.cal.set(12, this.minutes);
      this.cal.set(13, this.seconds);
      return this.cal.getTime();
   }

   public static String format(Date var0) {
      return formatter().format0((Date)ObjectUtil.checkNotNull(var0, "date"));
   }

   private String format0(Date var1) {
      this.append0(var1, this.sb);
      return this.sb.toString();
   }

   private static DateFormatter formatter() {
      DateFormatter var0 = (DateFormatter)INSTANCES.get();
      var0.reset();
      return var0;
   }

   private static int getNumericalValue(char var0) {
      return var0 - 48;
   }

   private static boolean isDelim(char var0) {
      return DELIMITERS.get(var0);
   }

   private static boolean isDigit(char var0) {
      boolean var1;
      if (var0 >= '0' && var0 <= '9') {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean matchMonth(String var0, CharSequence var1, int var2) {
      return AsciiString.regionMatchesAscii(var0, true, 0, var1, var2, 3);
   }

   private boolean normalizeAndValidate() {
      int var1 = this.dayOfMonth;
      if (var1 >= 1 && var1 <= 31 && this.hours <= 23 && this.minutes <= 59 && this.seconds <= 59) {
         var1 = this.year;
         if (var1 >= 70 && var1 <= 99) {
            this.year = var1 + 1900;
         } else if (var1 >= 0 && var1 < 70) {
            this.year = var1 + 2000;
         } else if (var1 < 1601) {
            return false;
         }

         return true;
      } else {
         return false;
      }
   }

   private Date parse0(CharSequence var1, int var2, int var3) {
      Date var4;
      if (this.parse1(var1, var2, var3) && this.normalizeAndValidate()) {
         var4 = this.computeDate();
      } else {
         var4 = null;
      }

      return var4;
   }

   private boolean parse1(CharSequence var1, int var2, int var3) {
      int var5 = -1;

      while(true) {
         boolean var6 = true;
         if (var2 >= var3) {
            if (var5 == -1 || !this.parseToken(var1, var5, var1.length())) {
               var6 = false;
            }

            return var6;
         }

         int var4;
         if (isDelim(var1.charAt(var2))) {
            var4 = var5;
            if (var5 != -1) {
               if (this.parseToken(var1, var5, var2)) {
                  return true;
               }

               var4 = -1;
            }
         } else {
            var4 = var5;
            if (var5 == -1) {
               var4 = var2;
            }
         }

         ++var2;
         var5 = var4;
      }
   }

   public static Date parseHttpDate(CharSequence var0) {
      return parseHttpDate(var0, 0, var0.length());
   }

   public static Date parseHttpDate(CharSequence var0, int var1, int var2) {
      int var3 = var2 - var1;
      if (var3 == 0) {
         return null;
      } else if (var3 >= 0) {
         if (var3 <= 64) {
            return formatter().parse0((CharSequence)ObjectUtil.checkNotNull(var0, "txt"), var1, var2);
         } else {
            throw new IllegalArgumentException("Can't parse more than 64 chars,looks like a user error or a malformed header");
         }
      } else {
         throw new IllegalArgumentException("Can't have end < start");
      }
   }

   private boolean parseToken(CharSequence var1, int var2, int var3) {
      boolean var8 = this.timeFound;
      boolean var6 = true;
      boolean var4 = true;
      boolean var5 = true;
      boolean var7 = true;
      if (!var8) {
         var8 = this.tryParseTime(var1, var2, var3);
         this.timeFound = var8;
         if (var8) {
            if (this.dayOfMonthFound && this.monthFound && this.yearFound) {
               var4 = var7;
            } else {
               var4 = false;
            }

            return var4;
         }
      }

      if (!this.dayOfMonthFound) {
         var7 = this.tryParseDayOfMonth(var1, var2, var3);
         this.dayOfMonthFound = var7;
         if (var7) {
            if (this.timeFound && this.monthFound && this.yearFound) {
               var4 = var6;
            } else {
               var4 = false;
            }

            return var4;
         }
      }

      if (!this.monthFound) {
         var6 = this.tryParseMonth(var1, var2, var3);
         this.monthFound = var6;
         if (var6) {
            if (!this.timeFound || !this.dayOfMonthFound || !this.yearFound) {
               var4 = false;
            }

            return var4;
         }
      }

      if (!this.yearFound) {
         this.yearFound = this.tryParseYear(var1, var2, var3);
      }

      if (this.timeFound && this.dayOfMonthFound && this.monthFound && this.yearFound) {
         var4 = var5;
      } else {
         var4 = false;
      }

      return var4;
   }

   private boolean tryParseDayOfMonth(CharSequence var1, int var2, int var3) {
      var3 -= var2;
      char var4;
      if (var3 == 1) {
         var4 = var1.charAt(var2);
         if (isDigit(var4)) {
            this.dayOfMonth = getNumericalValue(var4);
            return true;
         }
      } else if (var3 == 2) {
         char var5 = var1.charAt(var2);
         var4 = var1.charAt(var2 + 1);
         if (isDigit(var5) && isDigit(var4)) {
            this.dayOfMonth = getNumericalValue(var5) * 10 + getNumericalValue(var4);
            return true;
         }
      }

      return false;
   }

   private boolean tryParseMonth(CharSequence var1, int var2, int var3) {
      if (var3 - var2 != 3) {
         return false;
      } else {
         if (matchMonth("Jan", var1, var2)) {
            this.month = 0;
         } else if (matchMonth("Feb", var1, var2)) {
            this.month = 1;
         } else if (matchMonth("Mar", var1, var2)) {
            this.month = 2;
         } else if (matchMonth("Apr", var1, var2)) {
            this.month = 3;
         } else if (matchMonth("May", var1, var2)) {
            this.month = 4;
         } else if (matchMonth("Jun", var1, var2)) {
            this.month = 5;
         } else if (matchMonth("Jul", var1, var2)) {
            this.month = 6;
         } else if (matchMonth("Aug", var1, var2)) {
            this.month = 7;
         } else if (matchMonth("Sep", var1, var2)) {
            this.month = 8;
         } else if (matchMonth("Oct", var1, var2)) {
            this.month = 9;
         } else if (matchMonth("Nov", var1, var2)) {
            this.month = 10;
         } else {
            if (!matchMonth("Dec", var1, var2)) {
               return false;
            }

            this.month = 11;
         }

         return true;
      }
   }

   private boolean tryParseTime(CharSequence var1, int var2, int var3) {
      int var5 = var3 - var2;
      if (var5 >= 5 && var5 <= 8) {
         byte var10 = -1;
         int var7 = 0;
         int var11 = 0;
         var5 = -1;
         int var6 = -1;
         int var9 = 0;
         int var8 = var2;

         for(var2 = var11; var8 < var3; ++var8) {
            char var4 = var1.charAt(var8);
            if (isDigit(var4)) {
               var2 = var2 * 10 + getNumericalValue(var4);
               var11 = var7 + 1;
               var7 = var11;
               if (var11 > 2) {
                  return false;
               }
            } else {
               if (var4 != ':') {
                  return false;
               }

               if (var7 == 0) {
                  return false;
               }

               var7 = var2;
               if (var9 != 0) {
                  if (var9 != 1) {
                     return false;
                  }

                  var6 = var2;
                  var7 = var5;
               }

               ++var9;
               var5 = var7;
               var7 = 0;
               var2 = 0;
            }
         }

         var3 = var10;
         if (var7 > 0) {
            var3 = var2;
         }

         if (var5 >= 0 && var6 >= 0 && var3 >= 0) {
            this.hours = var5;
            this.minutes = var6;
            this.seconds = var3;
            return true;
         }
      }

      return false;
   }

   private boolean tryParseYear(CharSequence var1, int var2, int var3) {
      var3 -= var2;
      char var4;
      char var5;
      if (var3 == 2) {
         var5 = var1.charAt(var2);
         var4 = var1.charAt(var2 + 1);
         if (isDigit(var5) && isDigit(var4)) {
            this.year = getNumericalValue(var5) * 10 + getNumericalValue(var4);
            return true;
         }
      } else if (var3 == 4) {
         var4 = var1.charAt(var2);
         var5 = var1.charAt(var2 + 1);
         char var7 = var1.charAt(var2 + 2);
         char var6 = var1.charAt(var2 + 3);
         if (isDigit(var4) && isDigit(var5) && isDigit(var7) && isDigit(var6)) {
            this.year = getNumericalValue(var4) * 1000 + getNumericalValue(var5) * 100 + getNumericalValue(var7) * 10 + getNumericalValue(var6);
            return true;
         }
      }

      return false;
   }

   public void reset() {
      this.timeFound = false;
      this.hours = -1;
      this.minutes = -1;
      this.seconds = -1;
      this.dayOfMonthFound = false;
      this.dayOfMonth = -1;
      this.monthFound = false;
      this.month = -1;
      this.yearFound = false;
      this.year = -1;
      this.cal.clear();
      this.sb.setLength(0);
   }
}
