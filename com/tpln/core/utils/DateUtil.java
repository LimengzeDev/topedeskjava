package com.tpln.core.utils;

import android.text.TextUtils;
import android.text.format.DateFormat;
import com.tpln.core.R.string;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.multilanguage.LanguageType;
import com.tpln.core.utils.multilanguage.LanguageUtilKt;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b+\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010\u0004J\u001e\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010\u00042\b\u0010+\u001a\u0004\u0018\u00010\u0004H\u0007J\u000e\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020.J\u0018\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u00142\u0006\u00101\u001a\u00020\u0014H\u0002J\u0016\u00102\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u0004J\u000e\u00103\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\"J\u000e\u00104\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\"J\u0012\u00105\u001a\u0004\u0018\u00010.2\b\u00106\u001a\u0004\u0018\u00010\u0004J\u0010\u00107\u001a\u00020\u00142\b\u00108\u001a\u0004\u0018\u00010.J\u001a\u00109\u001a\u00020\"2\b\u0010:\u001a\u0004\u0018\u00010.2\b\u0010;\u001a\u0004\u0018\u00010.J\u001a\u00109\u001a\u00020\"2\b\u0010<\u001a\u0004\u0018\u00010\u00042\b\u0010=\u001a\u0004\u0018\u00010\u0004J\u0010\u0010>\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u00020\u0004J\b\u0010?\u001a\u00020\"H\u0007J\u0018\u0010@\u001a\u00020.2\b\u0010A\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020\u0014J\u0016\u0010B\u001a\u00020.2\u0006\u0010C\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u0004J\u0010\u0010D\u001a\u00020\u00142\b\u0010A\u001a\u0004\u0018\u00010.J\u0018\u0010E\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\b\b\u0002\u0010F\u001a\u00020GJ\u001a\u0010H\u001a\u00020\u00042\u0006\u00102\u001a\u00020\u00042\b\b\u0002\u0010I\u001a\u00020\u0014H\u0002J\u000e\u0010J\u001a\u00020\u00142\u0006\u00106\u001a\u00020\u0004J\u0006\u0010K\u001a\u00020\"J\u0016\u0010L\u001a\u00020\u00142\u0006\u0010M\u001a\u00020\"2\u0006\u0010N\u001a\u00020\"J\u0006\u0010O\u001a\u00020\"J\u000e\u0010P\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020\"J\u000e\u0010R\u001a\u00020\u00042\u0006\u0010Q\u001a\u00020\"J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u00102\u001a\u00020\u0004H\u0007J\u0018\u0010S\u001a\u00020\u00042\u0006\u0010A\u001a\u00020.2\u0006\u00102\u001a\u00020\u0004H\u0007J\u0018\u0010S\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\"2\b\b\u0002\u00102\u001a\u00020\u0004J\b\u0010U\u001a\u0004\u0018\u00010\u0004J\u0006\u0010V\u001a\u00020\u0004J\u0006\u0010W\u001a\u00020\u0004J\u0016\u0010W\u001a\u00020\u00042\u0006\u0010C\u001a\u00020\u00042\u0006\u0010X\u001a\u00020\u0004J\u000e\u0010Y\u001a\u00020\u00042\u0006\u0010Z\u001a\u00020\u0014J\u000e\u0010[\u001a\u00020\u00142\u0006\u0010A\u001a\u00020\u0004J\u000e\u0010\\\u001a\u00020G2\u0006\u00100\u001a\u00020\u0014J\u0012\u0010]\u001a\u00020G2\b\u0010*\u001a\u0004\u0018\u00010\u0004H\u0007J\u000e\u0010^\u001a\u00020G2\u0006\u0010_\u001a\u00020\u0004J\u0015\u0010`\u001a\u00020G2\b\u0010*\u001a\u0004\u0018\u00010\"¢\u0006\u0002\u0010aJ\u0010\u0010`\u001a\u00020G2\b\u0010*\u001a\u0004\u0018\u00010\u0004J\u0010\u0010b\u001a\u00020\u00042\u0006\u0010c\u001a\u00020\u0004H\u0007J\u000e\u0010d\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0014J\u000e\u0010e\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\"J\u0012\u0010f\u001a\u0004\u0018\u00010\u00042\u0006\u0010g\u001a\u00020\"H\u0007J\u0006\u0010h\u001a\u00020\"J\u000e\u0010i\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\"J\u0018\u0010j\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u0004H\u0007J\u001a\u0010k\u001a\u00020\u00042\b\u0010*\u001a\u0004\u0018\u00010\u00042\u0006\u0010l\u001a\u00020\u0014H\u0007J\u000e\u0010m\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\"J\u000e\u0010n\u001a\u00020\u00042\u0006\u0010o\u001a\u00020\u0014J\u0015\u0010p\u001a\u00020\u0004*\u00020\u00142\u0006\u0010q\u001a\u00020\u0004H\u0086\u0002J\u0015\u0010p\u001a\u00020\u0004*\u00020\"2\u0006\u0010q\u001a\u00020\u0004H\u0086\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u000e\u0010'\u001a\u00020\u0014X\u0082T¢\u0006\u0002\n\u0000¨\u0006r"},
   d2 = {"Lcom/tpln/core/utils/DateUtil;", "", "()V", "AM", "", "DATE_FORMAT_HM", "DATE_FORMAT_HMS", "DATE_FORMAT_MD", "DATE_FORMAT_YM", "DATE_FORMAT_YMD", "DATE_FORMAT_YMDHM", "DATE_FORMAT_YMDHMS", "PM", "TIME_TYPE1", "TIME_TYPE2", "TIME_TYPE3", "TIME_TYPE_TRANSFORMATION1", "TIME_TYPE_TRANSFORMATION2", "TIME_TYPE_TRANSFORMATION3", "TYPE_YM", "", "TYPE_YMD", "TYPE_YMD_HMS", "date_unit", "hour_unit", "minute_unit", "month_unit", "simpleDateFormat", "Ljava/text/SimpleDateFormat;", "getSimpleDateFormat", "()Ljava/text/SimpleDateFormat;", "setSimpleDateFormat", "(Ljava/text/SimpleDateFormat;)V", "timeStamp", "", "getTimeStamp", "()J", "setTimeStamp", "(J)V", "year_unit", "covertTimeDetail", "", "time", "pattern", "dateToChineseString", "datetime", "Ljava/util/Date;", "days", "year", "month", "format", "format12Time", "format24Time", "formatDate", "source", "getAge", "selectDate", "getCompare", "date1", "date2", "source1", "source2", "getCurrentDate", "getCurrentTime", "getDateAddDays", "date", "getDateByFormat", "strDate", "getDateIntValue", "getDayOfMonth", "off", "", "getDayOfWeek", "calendarField", "getDaysByMonth", "getFirstTimeOfDay", "getIntervalDay", "milliseconds1", "milliseconds2", "getLastTimeOfDay", "getSecondsToHours", "second", "getSecondsToMinutes", "getStringByFormat", "milliseconds", "getThatDayDate", "getTimeByCalendar", "getWeekNumber", "inFormat", "getWeekNumberFromInt", "week", "getWeekNumberFromString", "isLeapYear", "isPastDate", "isSameDay", "key", "isToday", "(Ljava/lang/Long;)Z", "parseTime", "dateString", "secToTime", "secToTimeLong", "stampToDateAll", "l", "systemCurrentTime", "timeLongToSimple", "timeLongToStr", "timeTransformation", "type", "transitionTime", "unitFormat", "i", "plus", "other", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DateUtil {
   public static final String AM = "AM";
   public static final String DATE_FORMAT_HM = "HH:mm";
   public static final String DATE_FORMAT_HMS = "HH:mm:ss";
   public static final String DATE_FORMAT_MD = "MM/dd";
   public static final String DATE_FORMAT_YM = "yyyy-MM";
   public static final String DATE_FORMAT_YMD = "yyyy-MM-dd";
   public static final String DATE_FORMAT_YMDHM = "yyyy-MM-dd HH:mm";
   public static final String DATE_FORMAT_YMDHMS = "yyyy-MM-dd HH:mm:ss";
   public static final DateUtil INSTANCE = new DateUtil();
   public static final String PM = "PM";
   private static final String TIME_TYPE1 = "yyyy-MM-dd";
   private static final String TIME_TYPE2 = "yyyy-MM-dd HH:mm:ss";
   private static final String TIME_TYPE3 = "yyyy-MM";
   private static final String TIME_TYPE_TRANSFORMATION1 = "dd-MM-yyyy";
   private static final String TIME_TYPE_TRANSFORMATION2 = "dd-MM-yyyy HH:mm:ss";
   private static final String TIME_TYPE_TRANSFORMATION3 = "MM-yyyy";
   public static final int TYPE_YM = 3;
   public static final int TYPE_YMD = 1;
   public static final int TYPE_YMD_HMS = 2;
   private static final int date_unit = 86400;
   private static final int hour_unit = 3600;
   private static final int minute_unit = 60;
   private static final int month_unit = 2592000;
   private static SimpleDateFormat simpleDateFormat;
   private static long timeStamp;
   private static final int year_unit = 31104000;

   private DateUtil() {
   }

   private final int days(int var1, int var2) {
      byte var3;
      if (var2 != 2) {
         switch (var2) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
               var3 = 31;
               break;
            case 2:
            default:
               var3 = 0;
               break;
            case 4:
            case 6:
            case 9:
            case 11:
               var3 = 30;
         }
      } else if ((var1 % 4 != 0 || var1 % 100 == 0) && var1 % 400 != 0) {
         var3 = 28;
      } else {
         var3 = 29;
      }

      return var3;
   }

   // $FF: synthetic method
   public static String getCurrentDate$default(DateUtil var0, String var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = "yyyy-MM-dd HH:mm:ss";
      }

      return var0.getCurrentDate(var1);
   }

   @JvmStatic
   public static final long getCurrentTime() {
      return Calendar.getInstance().getTimeInMillis();
   }

   // $FF: synthetic method
   public static String getDayOfMonth$default(DateUtil var0, String var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = true;
      }

      return var0.getDayOfMonth(var1, var2);
   }

   private final String getDayOfWeek(String var1, int var2) {
      GregorianCalendar var5 = new GregorianCalendar();
      SimpleDateFormat var6 = this.getSimpleDateFormat(var1);
      int var3 = var5.get(7);
      if (var3 == var2) {
         var1 = var6.format(var5.getTime());
         Intrinsics.checkNotNullExpressionValue(var1, "{\n            mSimpleDat….format(c.time)\n        }");
      } else {
         int var4 = var2 - var3;
         var3 = var4;
         if (var2 == 1) {
            var3 = 7 - Math.abs(var4);
         }

         var5.add(5, var3);
         var1 = var6.format(var5.getTime());
         Intrinsics.checkNotNullExpressionValue(var1, "{\n            var interv….format(c.time)\n        }");
      }

      return var1;
   }

   // $FF: synthetic method
   static String getDayOfWeek$default(DateUtil var0, String var1, int var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = 2;
      }

      return var0.getDayOfWeek(var1, var2);
   }

   @JvmStatic
   public static final String getStringByFormat(Date var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "date");
      Intrinsics.checkNotNullParameter(var1, "format");

      try {
         String var3 = INSTANCE.getSimpleDateFormat(var1).format(var0);
         Intrinsics.checkNotNullExpressionValue(var3, "getSimpleDateFormat(format).format(date)");
         return var3;
      } catch (Exception var2) {
         var2.printStackTrace();
         return "";
      }
   }

   // $FF: synthetic method
   public static String getStringByFormat$default(DateUtil var0, long var1, String var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var3 = "yyyy-MM-dd HH:mm:ss";
      }

      return var0.getStringByFormat(var1, var3);
   }

   @JvmStatic
   public static final String parseTime(String var0) {
      Intrinsics.checkNotNullParameter(var0, "dateString");
      SimpleDateFormat var1 = new SimpleDateFormat("EEE MMM dd yyyy HH:mm:ss z", Locale.ENGLISH);
      CharSequence var2 = (CharSequence)StringsKt.replace$default(var0, "GMT", "", false, 4, (Object)null);
      Date var4 = var1.parse((new Regex("\\(.*\\)")).replace(var2, ""));
      Date var3 = var4;
      if (var4 == null) {
         var3 = new Date();
      }

      var0 = INSTANCE.getSimpleDateFormat("yyyy-MM-dd").format(var3);
      Intrinsics.checkNotNullExpressionValue(var0, "getSimpleDateFormat(DATE_FORMAT_YMD).format(date)");
      return StringsKt.replace$default(var0, "-", "/", false, 4, (Object)null);
   }

   public final int[] covertTimeDetail(String var1) {
      return this.covertTimeDetail(var1, "yyyy-MM-dd");
   }

   public final int[] covertTimeDetail(String var1, String var2) {
      SimpleDateFormat var10 = new SimpleDateFormat(var2);
      if (var1 == null) {
         return null;
      } else {
         ParseException var10000;
         label30: {
            Date var8;
            boolean var10001;
            try {
               var8 = var10.parse(var1);
            } catch (ParseException var7) {
               var10000 = var7;
               var10001 = false;
               break label30;
            }

            if (var8 == null) {
               return null;
            }

            int var3;
            int var4;
            int var5;
            try {
               Calendar var11 = Calendar.getInstance();
               var11.setTime(var8);
               var5 = var11.get(1);
               var3 = var11.get(2);
               var4 = var11.get(5);
            } catch (ParseException var6) {
               var10000 = var6;
               var10001 = false;
               break label30;
            }

            return new int[]{var5, var3 + 1, var4};
         }

         ParseException var9 = var10000;
         var9.printStackTrace();
         return null;
      }
   }

   public final String dateToChineseString(Date var1) {
      Intrinsics.checkNotNullParameter(var1, "datetime");
      long var8 = ((new Date()).getTime() - var1.getTime()) / (long)1000;
      long var2 = var8 / (long)31104000;
      long var4 = var8 / (long)2592000;
      long var10 = (long)86400;
      long var6 = var8 / var10;
      long var12 = var8 - var10 * var6;
      var10 = (long)3600;
      var8 = var12 / var10;
      var12 -= var10 * var8;
      long var14 = (long)60;
      var10 = var12 / var14;
      var12 -= var14 * var10;
      if (var2 > 0L) {
         return this.plus(var2, "年前");
      } else if (var4 > 0L) {
         return this.plus(var4, "月前");
      } else if (var6 > 0L) {
         return this.plus(var6, "天前");
      } else if (var8 > 0L) {
         return this.plus(var8, "小时前");
      } else if (var10 > 0L) {
         return this.plus(var10, "分钟前");
      } else {
         String var16;
         if (var12 > 0L) {
            var16 = this.plus(var12, "秒前");
         } else {
            var16 = "未知时间";
         }

         return var16;
      }
   }

   public final String format(long var1, String var3) {
      Intrinsics.checkNotNullParameter(var3, "pattern");
      var3 = this.getSimpleDateFormat(var3).format(new Date(var1));
      Intrinsics.checkNotNullExpressionValue(var3, "getSimpleDateFormat(pattern).format(Date(time))");
      return var3;
   }

   public final String format12Time(long var1) {
      return this.format(var1, "yyyy-MM-dd HH:mm:ss");
   }

   public final String format24Time(long var1) {
      return this.format(var1, "yyyy-MM-dd HH:mm:ss");
   }

   public final Date formatDate(String var1) {
      SimpleDateFormat var3 = this.getSimpleDateFormat("yyyy-MM-dd");
      Object var2 = null;
      boolean var10001;
      Date var6;
      if (var1 == null) {
         label32: {
            try {
               var6 = (Date)null;
            } catch (Exception var4) {
               var10001 = false;
               break label32;
            }

            var6 = (Date)var2;
            return var6;
         }
      } else {
         try {
            var6 = var3.parse(var1);
            return var6;
         } catch (Exception var5) {
            var10001 = false;
         }
      }

      var6 = (Date)null;
      var6 = (Date)var2;
      return var6;
   }

   public final int getAge(Date var1) {
      byte var3 = 0;
      int var2 = var3;
      if (var1 != null) {
         Calendar var10 = Calendar.getInstance();
         var2 = var10.get(1);
         int var6 = var10.get(2) + 1;
         int var8 = var10.get(5);
         var10 = Calendar.getInstance();
         var10.setTime(var1);
         int var9 = var10.get(1);
         int var7 = var10.get(2) + 1;
         int var5 = var10.get(5);
         int var4 = var2 - var9;
         if (var2 == var9 && var6 == var7 && var8 == var5) {
            return 0;
         }

         var2 = var4;
         if (var6 <= var7) {
            label32: {
               if (var6 == var7) {
                  var2 = var4;
                  if (var8 >= var5) {
                     break label32;
                  }
               }

               var2 = var4 - 1;
            }
         }

         if (var2 < 0) {
            var2 = var3;
         }
      }

      return var2;
   }

   public final long getCompare(String var1, String var2) {
      return var1 != null && var2 != null ? this.getCompare(this.getSimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(var1), this.getSimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(var2)) : -1L;
   }

   public final long getCompare(Date var1, Date var2) {
      return var1 != null && var2 != null ? var1.getTime() - var2.getTime() : -1L;
   }

   public final String getCurrentDate(String var1) {
      Intrinsics.checkNotNullParameter(var1, "format");
      var1 = this.getSimpleDateFormat(var1).format((new GregorianCalendar()).getTime());
      Intrinsics.checkNotNullExpressionValue(var1, "getSimpleDateFormat(form…GregorianCalendar().time)");
      return var1;
   }

   public final Date getDateAddDays(Date var1, int var2) {
      Calendar var3 = Calendar.getInstance();
      if (var1 != null) {
         var3.setTime(var1);
      }

      var3.add(5, var2);
      var1 = var3.getTime();
      Intrinsics.checkNotNullExpressionValue(var1, "calendar.time");
      return var1;
   }

   public final Date getDateByFormat(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "strDate");
      Intrinsics.checkNotNullParameter(var2, "format");

      ParseException var10000;
      label27: {
         boolean var10001;
         Date var7;
         try {
            var7 = this.getSimpleDateFormat(var2).parse(var1);
         } catch (ParseException var4) {
            var10000 = var4;
            var10001 = false;
            break label27;
         }

         Date var5 = var7;
         if (var7 != null) {
            return var5;
         }

         try {
            var5 = new Date();
            return var5;
         } catch (ParseException var3) {
            var10000 = var3;
            var10001 = false;
         }
      }

      ParseException var6 = var10000;
      var6.printStackTrace();
      return new Date();
   }

   public final int getDateIntValue(Date var1) {
      byte var3 = 0;
      int var2 = var3;
      if (var1 != null) {
         try {
            Integer var5 = Integer.valueOf(this.getSimpleDateFormat("yyyyMMdd").format(var1));
            Intrinsics.checkNotNullExpressionValue(var5, "valueOf(getSimpleDateFor…\"yyyyMMdd\").format(date))");
            var2 = ((Number)var5).intValue();
         } catch (Exception var4) {
            var2 = var3;
         }
      }

      return var2;
   }

   public final String getDayOfMonth(String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "format");

      Exception var10000;
      label31: {
         boolean var10001;
         GregorianCalendar var3;
         try {
            var3 = new GregorianCalendar();
            var3.set(5, 1);
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label31;
         }

         if (!var2) {
            try {
               var3.roll(5, -1);
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label31;
            }
         }

         try {
            var1 = this.getSimpleDateFormat(var1).format(var3.getTime());
            Intrinsics.checkNotNullExpressionValue(var1, "getSimpleDateFormat(format).format(c.time)");
            return var1;
         } catch (Exception var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
      return "";
   }

   public final int getDaysByMonth(String var1) {
      Intrinsics.checkNotNullParameter(var1, "source");
      CharSequence var3 = (CharSequence)var1;
      CharSequence var4 = (CharSequence)"-";
      int var2 = 0;
      if (StringsKt.contains$default(var3, var4, false, 2, (Object)null)) {
         Object[] var5 = ((Collection)StringsKt.split$default(var3, new String[]{"-"}, false, 0, 6, (Object)null)).toArray(new String[0]);
         Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
         String[] var6 = (String[])var5;
         var2 = this.days(Integer.parseInt(var6[0]), Integer.parseInt(var6[1]));
      }

      return var2;
   }

   public final long getFirstTimeOfDay() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getCurrentDate("yyyy-MM-dd"));
      var1.append(" 00:00:00");
      return this.getDateByFormat(var1.toString(), "yyyy-MM-dd HH:mm:ss").getTime();
   }

   public final int getIntervalDay(long var1, long var3) {
      Calendar var7 = Calendar.getInstance();
      var7.setTimeInMillis(RangesKt.coerceAtMost(var1, var3));
      Calendar var6 = Calendar.getInstance();
      var6.setTimeInMillis(RangesKt.coerceAtLeast(var1, var3));
      int var5;
      if (var6.get(1) == var7.get(1)) {
         var5 = var6.get(6) - var7.get(6);
      } else {
         var5 = var7.getActualMaximum(6) - var7.get(6);
         var7.add(1, 1);

         while(var7.get(1) < var6.get(1)) {
            var5 += var7.getActualMaximum(6);
            var7.add(1, 1);
         }

         var5 += var6.get(6);
      }

      return var5;
   }

   public final long getLastTimeOfDay() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getCurrentDate("yyyy-MM-dd"));
      var1.append(" 24:00:00");
      return this.getDateByFormat(var1.toString(), "yyyy-MM-dd HH:mm:ss").getTime();
   }

   public final String getSecondsToHours(long var1) {
      if (var1 > 3600L) {
         var1 /= (long)3600;
      } else {
         var1 = 0L;
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append("");
      return var3.toString();
   }

   public final String getSecondsToMinutes(long var1) {
      if (var1 > 60L) {
         var1 /= (long)60;
      } else {
         var1 = 0L;
      }

      return String.valueOf(var1);
   }

   public final SimpleDateFormat getSimpleDateFormat() {
      return simpleDateFormat;
   }

   public final SimpleDateFormat getSimpleDateFormat(String var1) {
      Intrinsics.checkNotNullParameter(var1, "format");
      SimpleDateFormat var2 = new SimpleDateFormat(var1);
      var2.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));
      return var2;
   }

   public final String getStringByFormat(long var1, String var3) {
      Intrinsics.checkNotNullParameter(var3, "format");
      var3 = this.getSimpleDateFormat(var3).format(var1);
      Intrinsics.checkNotNullExpressionValue(var3, "getSimpleDateFormat(format).format(milliseconds)");
      return var3;
   }

   public final String getThatDayDate() {
      return this.getSimpleDateFormat("yyyy-MM-dd").format(new Date());
   }

   public final String getTimeByCalendar() {
      Calendar var3 = Calendar.getInstance();
      int var2 = var3.get(2);
      int var1 = var3.get(5);
      StringBuilder var4 = new StringBuilder();
      var4.append(this.plus(var2 + 1, "月"));
      var4.append(var1);
      var4.append('日');
      return var4.toString();
   }

   public final long getTimeStamp() {
      return timeStamp;
   }

   public final String getWeekNumber() {
      GregorianCalendar var1 = new GregorianCalendar();
      Date var2 = this.getSimpleDateFormat("yyyy-MM-dd").parse(this.getCurrentDate("yyyy-MM-dd"));
      if (var2 != null) {
         var1.setTime(var2);
      }

      return this.getWeekNumberFromInt(var1.get(7) - 1);
   }

   public final String getWeekNumber(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "strDate");
      Intrinsics.checkNotNullParameter(var2, "inFormat");
      GregorianCalendar var3 = new GregorianCalendar();
      Date var5 = this.getSimpleDateFormat(var2).parse(var1);
      Date var4 = var5;
      if (var5 == null) {
         var4 = new Date();
      }

      var3.setTime(var4);
      switch (var3.get(7) - 1) {
         case 1:
            var1 = "星期一";
            break;
         case 2:
            var1 = "星期二";
            break;
         case 3:
            var1 = "星期三";
            break;
         case 4:
            var1 = "星期四";
            break;
         case 5:
            var1 = "星期五";
            break;
         case 6:
            var1 = "星期六";
            break;
         default:
            var1 = "星期日";
      }

      return var1;
   }

   public final String getWeekNumberFromInt(int var1) {
      String var3 = "周日";
      String var2 = var3;
      switch (var1) {
         case 0:
            break;
         case 1:
            var2 = "周一";
            break;
         case 2:
            var2 = "周二";
            break;
         case 3:
            var2 = "周三";
            break;
         case 4:
            var2 = "周四";
            break;
         case 5:
            var2 = "周五";
            break;
         case 6:
            var2 = "周六";
            break;
         default:
            var2 = var3;
      }

      return var2;
   }

   public final int getWeekNumberFromString(String var1) {
      Intrinsics.checkNotNullParameter(var1, "date");
      byte var2;
      switch (var1) {
         case "周一":
            var2 = 1;
            return var2;
         case "周三":
            var2 = 3;
            return var2;
         case "周二":
            var2 = 2;
            return var2;
         case "周五":
            var2 = 5;
            return var2;
         case "周六":
            var2 = 6;
            return var2;
         case "周四":
            var2 = 4;
            return var2;
      }

      var2 = 7;
      return var2;
   }

   public final boolean isLeapYear(int var1) {
      boolean var2;
      if ((var1 % 4 != 0 || var1 % 400 == 0) && var1 % 400 != 0) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public final boolean isPastDate(String var1) {
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 != null) {
         label27: {
            boolean var10001;
            Date var8;
            try {
               SimpleDateFormat var4 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
               var8 = var4.parse(var1);
            } catch (ParseException var6) {
               var10001 = false;
               break label27;
            }

            var2 = var3;
            if (var8 == null) {
               return var2;
            }

            try {
               Date var7 = new Date();
               var2 = var8.before(var7);
               return var2;
            } catch (ParseException var5) {
               var10001 = false;
            }
         }

         var2 = true;
      }

      return var2;
   }

   public final boolean isSameDay(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      Calendar var4 = Calendar.getInstance();
      StringBuilder var3 = new StringBuilder();
      boolean var2 = true;
      var3.append(var4.get(1));
      var3.append(var4.get(2));
      var3.append(var4.get(5));
      String var5 = var3.toString();
      if (!TextUtils.equals((CharSequence)TPSKV.INSTANCE.getLastDayTime(var1), (CharSequence)var5)) {
         TPSKV.INSTANCE.setLastDayTime(var1, var5);
         var2 = false;
      }

      return var2;
   }

   public final boolean isToday(Long var1) {
      boolean var2 = false;
      if (var1 == null) {
         return false;
      } else {
         Date var4 = new Date(this.systemCurrentTime());
         Calendar var3 = Calendar.getInstance();
         var3.setTime(var4);
         var3.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));
         var4 = new Date(var1);
         Calendar var5 = Calendar.getInstance();
         var5.setTime(var4);
         var5.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));
         if (var3.get(6) == var5.get(6)) {
            var2 = true;
         }

         return var2;
      }
   }

   public final boolean isToday(String var1) {
      return TextUtils.equals((CharSequence)this.getSimpleDateFormat("yyyy-MM-dd").format(new Date()), (CharSequence)var1);
   }

   public final String plus(int var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "other");
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var2);
      return var3.toString();
   }

   public final String plus(long var1, String var3) {
      Intrinsics.checkNotNullParameter(var3, "other");
      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append(var3);
      return var4.toString();
   }

   public final String secToTime(int var1) {
      String var6;
      if (var1 <= 0) {
         String var5 = ResourceUtils.getString(string.minutes_seconds_0);
         var6 = var5;
         if (var5 == null) {
            var6 = "";
         }

         return var6;
      } else {
         int var3 = var1 / 60;
         StringBuilder var4;
         if (var3 < 60) {
            var4 = new StringBuilder();
            var4.append(var3);
            var4.append(ResourceUtils.getString(string.minutes));
            var4.append(var1 % 60);
            var4.append(ResourceUtils.getString(string.second));
            var6 = var4.toString();
         } else {
            int var2 = var3 / 60;
            var3 %= 60;
            var4 = new StringBuilder();
            var4.append(var2);
            var4.append(ResourceUtils.getString(string.hour));
            var4.append(var3);
            var4.append(ResourceUtils.getString(string.minutes));
            var4.append(var1 - var2 * 3600 - var3 * 60);
            var4.append(ResourceUtils.getString(string.second));
            var6 = var4.toString();
         }

         return var6;
      }
   }

   public final String secToTimeLong(long var1) {
      if (var1 <= 0L) {
         return "0分0秒";
      } else {
         long var3 = (long)60;
         long var11 = var1 / var3;
         String var16;
         StringBuilder var15;
         if (var11 < 60L) {
            var15 = new StringBuilder();
            var15.append(var11);
            var15.append('分');
            var15.append(var1 % var3);
            var15.append('秒');
            var16 = var15.toString();
         } else {
            long var9 = var11 / var3;
            long var5;
            long var7;
            if (var9 > 23L) {
               var5 = (long)24;
               var7 = var9 / var5;
               var9 %= var5;
               var11 %= var3;
               long var13 = (long)3600;
               var15 = new StringBuilder();
               var15.append(var7);
               var15.append('天');
               var15.append(var9);
               var15.append('时');
               var15.append(var11);
               var15.append('分');
               var15.append(var1 - var5 * var7 * var13 - var13 * var9 - var3 * var11);
               var15.append('秒');
               var16 = var15.toString();
            } else {
               var7 = var11 % var3;
               var5 = (long)3600;
               var15 = new StringBuilder();
               var15.append(var9);
               var15.append('时');
               var15.append(var7);
               var15.append('分');
               var15.append(var1 - var5 * var9 - var3 * var7);
               var15.append('秒');
               var16 = var15.toString();
            }
         }

         return var16;
      }
   }

   public final void setSimpleDateFormat(SimpleDateFormat var1) {
      simpleDateFormat = var1;
   }

   public final void setTimeStamp(long var1) {
      timeStamp = var1;
   }

   public final String stampToDateAll(long var1) {
      String var3 = (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).format(new Date(var1));
      Intrinsics.checkNotNullExpressionValue(var3, "simpleDateFormat.format(date)");
      return var3;
   }

   public final long systemCurrentTime() {
      SimpleDateFormat var3 = this.getSimpleDateFormat("yyyy-MM-dd HH:mm:ss");

      ParseException var10000;
      long var1;
      label29: {
         boolean var10001;
         Date var8;
         try {
            CharSequence var4 = (CharSequence)"yyyy-MM-dd HH:mm:ss";
            Date var5 = new Date(System.currentTimeMillis());
            var8 = var3.parse(DateFormat.format(var4, var5).toString());
         } catch (ParseException var7) {
            var10000 = var7;
            var10001 = false;
            break label29;
         }

         if (var8 == null) {
            var1 = 0L;
            return var1;
         }

         try {
            var1 = var8.getTime();
            return var1;
         } catch (ParseException var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      ParseException var9 = var10000;
      var9.printStackTrace();
      var1 = System.currentTimeMillis();
      return var1;
   }

   public final String timeLongToSimple(long var1) {
      return this.timeLongToStr(var1, "yyyy-MM-dd");
   }

   public final String timeLongToStr(long var1, String var3) {
      Intrinsics.checkNotNullParameter(var3, "pattern");
      var3 = (new SimpleDateFormat(var3)).format(new Date(var1));
      Intrinsics.checkNotNullExpressionValue(var3, "simpleDateFormat.format(date)");
      return var3;
   }

   public final String timeTransformation(String var1, int var2) {
      String var7 = "yyyy-MM-dd";
      String var6 = var7;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               var6 = var7;
            } else {
               var6 = "yyyy-MM";
            }
         } else {
            var6 = "yyyy-MM-dd HH:mm:ss";
         }
      }

      label78: {
         ParseException var10000;
         label85: {
            SimpleDateFormat var15;
            boolean var10001;
            try {
               var15 = new SimpleDateFormat(var6);
               simpleDateFormat = var15;
            } catch (ParseException var11) {
               var10000 = var11;
               var10001 = false;
               break label85;
            }

            var6 = var1;
            if (var1 == null) {
               var6 = "0";
            }

            Date var12;
            try {
               var12 = var15.parse(var6);
            } catch (ParseException var10) {
               var10000 = var10;
               var10001 = false;
               break label85;
            }

            long var4;
            if (var12 != null) {
               try {
                  var4 = var12.getTime();
               } catch (ParseException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label85;
               }
            } else {
               var4 = 0L;
            }

            try {
               timeStamp = var4;
               break label78;
            } catch (ParseException var8) {
               var10000 = var8;
               var10001 = false;
            }
         }

         ParseException var13 = var10000;
         var13.printStackTrace();
      }

      int var3 = LanguageUtilKt.getCurrentLanguageType();
      if (var3 == LanguageType.US.getValue() || var3 == LanguageType.TH.getValue()) {
         var6 = "dd-MM-yyyy";
         var1 = var6;
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  var1 = var6;
               } else {
                  var1 = "MM-yyyy";
               }
            } else {
               var1 = "dd-MM-yyyy HH:mm:ss";
            }
         }

         simpleDateFormat = new SimpleDateFormat(var1);
      }

      SimpleDateFormat var14 = simpleDateFormat;
      if (var14 != null) {
         var1 = var14.format(timeStamp);
      } else {
         var1 = null;
      }

      var6 = var1;
      if (var1 == null) {
         var6 = "";
      }

      return var6;
   }

   public final String transitionTime(long var1) {
      long var3 = var1 / (long)1000;
      long var5 = (long)60;
      long var7 = var3 / var5;
      var1 = var7 / var5;
      String var10 = String.valueOf(var7 % var5);
      String var11 = String.valueOf(var3 % var5);
      String var9 = var10;
      if (var10.length() < 2) {
         StringBuilder var14 = new StringBuilder();
         var14.append('0');
         var14.append(var10);
         var9 = var14.toString();
      }

      var10 = var11;
      if (var11.length() < 2) {
         StringBuilder var12 = new StringBuilder();
         var12.append('0');
         var12.append(var11);
         var10 = var12.toString();
      }

      StringBuilder var13 = new StringBuilder();
      var13.append(String.valueOf(var1 % var5));
      var13.append(':');
      var13.append(var9);
      var13.append(':');
      var13.append(var10);
      return var13.toString();
   }

   public final String unitFormat(int var1) {
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 >= 0) {
         var2 = var3;
         if (var1 < 10) {
            var2 = true;
         }
      }

      StringBuilder var4;
      if (var2) {
         var4 = new StringBuilder();
         var4.append('0');
      } else {
         var4 = new StringBuilder();
         var4.append("");
      }

      var4.append(var1);
      return var4.toString();
   }
}
