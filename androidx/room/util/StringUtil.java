package androidx.room.util;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class StringUtil {
   public static final String[] EMPTY_STRING_ARRAY = new String[0];

   private StringUtil() {
   }

   public static void appendPlaceholders(StringBuilder var0, int var1) {
      for(int var2 = 0; var2 < var1; ++var2) {
         var0.append("?");
         if (var2 < var1 - 1) {
            var0.append(",");
         }
      }

   }

   public static String joinIntoString(List<Integer> var0) {
      if (var0 == null) {
         return null;
      } else {
         int var2 = var0.size();
         if (var2 == 0) {
            return "";
         } else {
            StringBuilder var3 = new StringBuilder();

            for(int var1 = 0; var1 < var2; ++var1) {
               var3.append(Integer.toString((Integer)var0.get(var1)));
               if (var1 < var2 - 1) {
                  var3.append(",");
               }
            }

            return var3.toString();
         }
      }
   }

   public static StringBuilder newStringBuilder() {
      return new StringBuilder();
   }

   public static List<Integer> splitToIntList(String var0) {
      if (var0 == null) {
         return null;
      } else {
         ArrayList var1 = new ArrayList();
         StringTokenizer var4 = new StringTokenizer(var0, ",");

         while(var4.hasMoreElements()) {
            String var2 = var4.nextToken();

            try {
               var1.add(Integer.parseInt(var2));
            } catch (NumberFormatException var3) {
               Log.e("ROOM", "Malformed integer list", var3);
            }
         }

         return var1;
      }
   }
}
