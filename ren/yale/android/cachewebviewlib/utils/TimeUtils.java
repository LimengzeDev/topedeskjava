package ren.yale.android.cachewebviewlib.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TimeUtils {
   private static final String STARD_FROMAT = "yyyy-MM-dd HH:mm:ss";

   public static boolean compare(Date var0, Date var1) {
      boolean var3 = false;
      boolean var2 = var3;
      if (var0 != null) {
         if (var1 == null) {
            var2 = var3;
         } else {
            var2 = var3;
            if (var0.getTime() - var1.getTime() > 0L) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   public static Date formatGMT(String var0) {
      Date var4;
      if (var0.indexOf("GMT") < 0) {
         try {
            var4 = new Date(Long.valueOf(var0) * 1000L);
            return var4;
         } catch (Exception var2) {
            return null;
         }
      } else {
         SimpleDateFormat var1 = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);

         try {
            var4 = var1.parse(var0.trim());
            return var4;
         } catch (ParseException var3) {
            var3.printStackTrace();
            return null;
         }
      }
   }

   public static String getCurrentTime() {
      return (new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).format(new Date());
   }

   public static Date getStardTime(Long var0) {
      try {
         Date var2 = new Date(var0 * 1000L);
         return var2;
      } catch (Exception var1) {
         var1.printStackTrace();
         return null;
      }
   }

   public static Date getStardTime(String var0) {
      SimpleDateFormat var1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

      try {
         Date var3 = var1.parse(var0);
         return var3;
      } catch (ParseException var2) {
         var2.printStackTrace();
         return null;
      }
   }
}
