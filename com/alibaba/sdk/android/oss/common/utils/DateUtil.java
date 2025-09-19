package com.alibaba.sdk.android.oss.common.utils;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.SimpleTimeZone;

public class DateUtil {
   private static final String ALTERNATIVE_ISO8601_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss'Z'";
   private static final String ISO8601_DATE_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'";
   private static final String RFC822_DATE_FORMAT = "EEE, dd MMM yyyy HH:mm:ss 'GMT'";
   private static volatile long amendTimeSkewed;

   public static String currentFixedSkewedTimeInRFC822Format() {
      Class var0 = DateUtil.class;
      synchronized(var0){}

      String var4;
      try {
         Date var1 = new Date(getFixedSkewedTimeMillis());
         var4 = formatRfc822Date(var1);
      } finally {
         ;
      }

      return var4;
   }

   public static String formatAlternativeIso8601Date(Date var0) {
      return getAlternativeIso8601DateFormat().format(var0);
   }

   public static String formatIso8601Date(Date var0) {
      return getIso8601DateFormat().format(var0);
   }

   public static String formatRfc822Date(Date var0) {
      return getRfc822DateFormat().format(var0);
   }

   private static DateFormat getAlternativeIso8601DateFormat() {
      SimpleDateFormat var0 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
      var0.setTimeZone(new SimpleTimeZone(0, "GMT"));
      return var0;
   }

   public static long getFixedSkewedTimeMillis() {
      return System.currentTimeMillis() + amendTimeSkewed;
   }

   private static DateFormat getIso8601DateFormat() {
      SimpleDateFormat var0 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
      var0.setTimeZone(new SimpleTimeZone(0, "GMT"));
      return var0;
   }

   private static DateFormat getRfc822DateFormat() {
      SimpleDateFormat var0 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
      var0.setTimeZone(new SimpleTimeZone(0, "GMT"));
      return var0;
   }

   public static Date parseIso8601Date(String var0) throws ParseException {
      try {
         Date var1 = getIso8601DateFormat().parse(var0);
         return var1;
      } catch (ParseException var2) {
         return getAlternativeIso8601DateFormat().parse(var0);
      }
   }

   public static Date parseRfc822Date(String var0) throws ParseException {
      return getRfc822DateFormat().parse(var0);
   }

   public static void setCurrentServerTime(long var0) {
      Class var3 = DateUtil.class;
      synchronized(var3){}

      try {
         amendTimeSkewed = var0 - System.currentTimeMillis();
      } finally {
         ;
      }

   }
}
