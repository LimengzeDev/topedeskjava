package com.google.zxing.client.result;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class CalendarParsedResult extends ParsedResult {
   private static final Pattern DATE_TIME = Pattern.compile("[0-9]{8}(T[0-9]{6}Z?)?");
   private static final Pattern RFC2445_DURATION = Pattern.compile("P(?:(\\d+)W)?(?:(\\d+)D)?(?:T(?:(\\d+)H)?(?:(\\d+)M)?(?:(\\d+)S)?)?");
   private static final long[] RFC2445_DURATION_FIELD_UNITS = new long[]{604800000L, 86400000L, 3600000L, 60000L, 1000L};
   private final String[] attendees;
   private final String description;
   private final long end;
   private final boolean endAllDay;
   private final double latitude;
   private final String location;
   private final double longitude;
   private final String organizer;
   private final long start;
   private final boolean startAllDay;
   private final String summary;

   public CalendarParsedResult(String var1, String var2, String var3, String var4, String var5, String var6, String[] var7, String var8, double var9, double var11) {
      super(ParsedResultType.CALENDAR);
      this.summary = var1;

      long var16;
      try {
         var16 = parseDate(var2);
         this.start = var16;
      } catch (ParseException var21) {
         throw new IllegalArgumentException(var21.toString());
      }

      if (var3 == null) {
         long var14 = parseDurationMS(var4);
         if (var14 < 0L) {
            var14 = -1L;
         } else {
            var14 += var16;
         }

         this.end = var14;
      } else {
         try {
            this.end = parseDate(var3);
         } catch (ParseException var20) {
            throw new IllegalArgumentException(var20.toString());
         }
      }

      int var13 = var2.length();
      boolean var19 = true;
      boolean var18;
      if (var13 == 8) {
         var18 = true;
      } else {
         var18 = false;
      }

      this.startAllDay = var18;
      if (var3 != null && var3.length() == 8) {
         var18 = var19;
      } else {
         var18 = false;
      }

      this.endAllDay = var18;
      this.location = var5;
      this.organizer = var6;
      this.attendees = var7;
      this.description = var8;
      this.latitude = var9;
      this.longitude = var11;
   }

   private static String format(boolean var0, long var1) {
      if (var1 < 0L) {
         return null;
      } else {
         DateFormat var3;
         if (var0) {
            var3 = DateFormat.getDateInstance(2);
         } else {
            var3 = DateFormat.getDateTimeInstance(2, 2);
         }

         return var3.format(var1);
      }
   }

   private static long parseDate(String var0) throws ParseException {
      if (DATE_TIME.matcher(var0).matches()) {
         if (var0.length() == 8) {
            SimpleDateFormat var3 = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);
            var3.setTimeZone(TimeZone.getTimeZone("GMT"));
            return var3.parse(var0).getTime();
         } else if (var0.length() == 16 && var0.charAt(15) == 'Z') {
            long var1 = parseDateTimeString(var0.substring(0, 15));
            GregorianCalendar var4 = new GregorianCalendar();
            var1 += (long)var4.get(15);
            var4.setTime(new Date(var1));
            return var1 + (long)var4.get(16);
         } else {
            return parseDateTimeString(var0);
         }
      } else {
         throw new ParseException(var0, 0);
      }
   }

   private static long parseDateTimeString(String var0) throws ParseException {
      return (new SimpleDateFormat("yyyyMMdd'T'HHmmss", Locale.ENGLISH)).parse(var0).getTime();
   }

   private static long parseDurationMS(CharSequence var0) {
      if (var0 == null) {
         return -1L;
      } else {
         Matcher var8 = RFC2445_DURATION.matcher(var0);
         if (!var8.matches()) {
            return -1L;
         } else {
            long var3 = 0L;
            int var1 = 0;

            while(true) {
               long[] var7 = RFC2445_DURATION_FIELD_UNITS;
               if (var1 >= var7.length) {
                  return var3;
               }

               int var2 = var1 + 1;
               String var9 = var8.group(var2);
               long var5 = var3;
               if (var9 != null) {
                  var5 = var3 + var7[var1] * (long)Integer.parseInt(var9);
               }

               var1 = var2;
               var3 = var5;
            }
         }
      }
   }

   public String[] getAttendees() {
      return this.attendees;
   }

   public String getDescription() {
      return this.description;
   }

   public String getDisplayResult() {
      StringBuilder var1 = new StringBuilder(100);
      maybeAppend(this.summary, var1);
      maybeAppend(format(this.startAllDay, this.start), var1);
      maybeAppend(format(this.endAllDay, this.end), var1);
      maybeAppend(this.location, var1);
      maybeAppend(this.organizer, var1);
      maybeAppend(this.attendees, var1);
      maybeAppend(this.description, var1);
      return var1.toString();
   }

   @Deprecated
   public Date getEnd() {
      return this.end < 0L ? null : new Date(this.end);
   }

   public long getEndTimestamp() {
      return this.end;
   }

   public double getLatitude() {
      return this.latitude;
   }

   public String getLocation() {
      return this.location;
   }

   public double getLongitude() {
      return this.longitude;
   }

   public String getOrganizer() {
      return this.organizer;
   }

   @Deprecated
   public Date getStart() {
      return new Date(this.start);
   }

   public long getStartTimestamp() {
      return this.start;
   }

   public String getSummary() {
      return this.summary;
   }

   public boolean isEndAllDay() {
      return this.endAllDay;
   }

   public boolean isStartAllDay() {
      return this.startAllDay;
   }
}
