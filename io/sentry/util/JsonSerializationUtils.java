package io.sentry.util;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicIntegerArray;

public final class JsonSerializationUtils {
   public static List<Object> atomicIntegerArrayToList(AtomicIntegerArray var0) {
      int var2 = var0.length();
      ArrayList var3 = new ArrayList(var2);

      for(int var1 = 0; var1 < var2; ++var1) {
         var3.add(var0.get(var1));
      }

      return var3;
   }

   public static Map<String, Object> calendarToMap(Calendar var0) {
      HashMap var1 = new HashMap();
      var1.put("year", var0.get(1));
      var1.put("month", var0.get(2));
      var1.put("dayOfMonth", var0.get(5));
      var1.put("hourOfDay", var0.get(11));
      var1.put("minute", var0.get(12));
      var1.put("second", var0.get(13));
      return var1;
   }
}
