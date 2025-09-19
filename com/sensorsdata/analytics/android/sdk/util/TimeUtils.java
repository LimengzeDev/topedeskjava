package com.sensorsdata.analytics.android.sdk.util;

import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

public class TimeUtils {
   public static final String YYYY_MM_DD = "yyyy-MM-dd";
   private static final String YYYY_MM_DD_HH_MM_SS_SSS = "yyyy-MM-dd HH:mm:ss.SSS";
   private static Map<String, ThreadLocal<SimpleDateFormat>> formatMaps = new HashMap();

   public static String formatDate(Date var0) {
      return formatDate(var0, "yyyy-MM-dd HH:mm:ss.SSS");
   }

   public static String formatDate(Date var0, String var1) {
      return formatDate(var0, var1, Locale.getDefault());
   }

   public static String formatDate(Date var0, String var1, Locale var2) {
      String var3 = var1;
      if (TextUtils.isEmpty(var1)) {
         var3 = "yyyy-MM-dd HH:mm:ss.SSS";
      }

      var1 = "";
      SimpleDateFormat var6 = getDateFormat(var3, var2);
      if (var6 == null) {
         return "";
      } else {
         String var5;
         try {
            var5 = var6.format(var0);
         } catch (IllegalArgumentException var4) {
            SALog.printStackTrace(var4);
            var5 = var1;
         }

         return var5;
      }
   }

   public static String formatDate(Date var0, Locale var1) {
      return formatDate(var0, "yyyy-MM-dd HH:mm:ss.SSS", var1);
   }

   public static JSONObject formatDate(JSONObject var0) {
      if (var0 == null) {
         return new JSONObject();
      } else {
         JSONException var10000;
         label31: {
            boolean var10001;
            Iterator var2;
            try {
               var2 = var0.keys();
            } catch (JSONException var5) {
               var10000 = var5;
               var10001 = false;
               break label31;
            }

            while(true) {
               try {
                  Object var3;
                  String var6;
                  do {
                     if (!var2.hasNext()) {
                        return var0;
                     }

                     var6 = (String)var2.next();
                     var3 = var0.get(var6);
                  } while(!(var3 instanceof Date));

                  var0.put(var6, formatDate((Date)var3, Locale.CHINA));
               } catch (JSONException var4) {
                  var10000 = var4;
                  var10001 = false;
                  break;
               }
            }
         }

         JSONException var1 = var10000;
         SALog.printStackTrace(var1);
         return var0;
      }
   }

   public static String formatTime(long var0, String var2) {
      String var3 = var2;
      if (TextUtils.isEmpty(var2)) {
         var3 = "yyyy-MM-dd HH:mm:ss.SSS";
      }

      SimpleDateFormat var5 = getDateFormat(var3, Locale.getDefault());
      var2 = "";
      if (var5 == null) {
         return "";
      } else {
         try {
            var3 = var5.format(var0);
         } catch (IllegalArgumentException var4) {
            SALog.printStackTrace(var4);
            return var2;
         }

         var2 = var3;
         return var2;
      }
   }

   private static SimpleDateFormat getDateFormat(String var0, Locale var1) {
      Class var4 = TimeUtils.class;
      synchronized(var4){}

      Throwable var10000;
      label209: {
         ThreadLocal var3;
         boolean var10001;
         try {
            var3 = (ThreadLocal)formatMaps.get(var0);
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label209;
         }

         ThreadLocal var2 = var3;
         if (var3 == null) {
            label210: {
               try {
                  var3 = new ThreadLocal<SimpleDateFormat>(var1, var0) {
                     final Locale val$locale;
                     final String val$patten;

                     {
                        this.val$locale = var1;
                        this.val$patten = var2;
                     }

                     protected SimpleDateFormat initialValue() {
                        SimpleDateFormat var1;
                        try {
                           if (this.val$locale == null) {
                              var1 = new SimpleDateFormat(this.val$patten, Locale.getDefault());
                           } else {
                              var1 = new SimpleDateFormat(this.val$patten, this.val$locale);
                           }
                        } catch (Exception var2) {
                           SALog.printStackTrace(var2);
                           var1 = null;
                        }

                        return var1;
                     }
                  };
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label209;
               }

               var2 = var3;

               try {
                  if (var3.get() == null) {
                     break label210;
                  }

                  formatMaps.put(var0, var3);
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label209;
               }

               var2 = var3;
            }
         }

         label190:
         try {
            SimpleDateFormat var26 = (SimpleDateFormat)var2.get();
            return var26;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label190;
         }
      }

      Throwable var25 = var10000;
      throw var25;
   }

   public static Integer getZoneOffset() {
      int var0;
      try {
         Calendar var1 = Calendar.getInstance(Locale.getDefault());
         var0 = -(var1.get(15) + var1.get(16)) / '\uea60';
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
         return null;
      }

      return var0;
   }

   public static boolean isDateValid(long var0) {
      boolean var2 = false;

      ParseException var10000;
      label32: {
         boolean var10001;
         Date var5;
         try {
            var5 = getDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).parse("2015-05-15 10:24:00.000");
         } catch (ParseException var7) {
            var10000 = var7;
            var10001 = false;
            break label32;
         }

         if (var5 == null) {
            return false;
         }

         long var3;
         try {
            var3 = var5.getTime();
         } catch (ParseException var6) {
            var10000 = var6;
            var10001 = false;
            break label32;
         }

         if (var3 < var0) {
            var2 = true;
         }

         return var2;
      }

      ParseException var8 = var10000;
      SALog.printStackTrace(var8);
      return false;
   }

   public static boolean isDateValid(Date var0) {
      try {
         boolean var1 = var0.after(getDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).parse("2015-05-15 10:24:00.000"));
         return var1;
      } catch (ParseException var2) {
         SALog.printStackTrace(var2);
         return false;
      }
   }
}
