package io.sentry;

import io.sentry.vendor.gson.internal.bind.util.ISO8601Utils;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;

public final class DateUtils {
   private DateUtils() {
   }

   public static double dateToSeconds(Date var0) {
      return millisToSeconds((double)var0.getTime());
   }

   public static Date getCurrentDateTime() {
      return Calendar.getInstance(ISO8601Utils.TIMEZONE_UTC).getTime();
   }

   public static Date getDateTime(long var0) {
      Calendar var2 = Calendar.getInstance(ISO8601Utils.TIMEZONE_UTC);
      var2.setTimeInMillis(var0);
      return var2.getTime();
   }

   public static Date getDateTime(String var0) throws IllegalArgumentException {
      try {
         ParsePosition var3 = new ParsePosition(0);
         Date var4 = ISO8601Utils.parse(var0, var3);
         return var4;
      } catch (ParseException var2) {
         StringBuilder var1 = new StringBuilder();
         var1.append("timestamp is not ISO format ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public static Date getDateTimeWithMillisPrecision(String var0) throws IllegalArgumentException {
      try {
         BigDecimal var3 = new BigDecimal(var0);
         Date var4 = getDateTime(var3.setScale(3, RoundingMode.DOWN).movePointRight(3).longValue());
         return var4;
      } catch (NumberFormatException var2) {
         StringBuilder var1 = new StringBuilder();
         var1.append("timestamp is not millis format ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public static String getTimestamp(Date var0) {
      return ISO8601Utils.format(var0, true);
   }

   public static double millisToSeconds(double var0) {
      return var0 / 1000.0;
   }

   public static double nanosToMillis(double var0) {
      return var0 / 1000000.0;
   }
}
