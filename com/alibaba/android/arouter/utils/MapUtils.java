package com.alibaba.android.arouter.utils;

import java.util.Map;

public class MapUtils {
   public static boolean isEmpty(Map<?, ?> var0) {
      boolean var1;
      if (var0 != null && !var0.isEmpty()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isNotEmpty(Map<?, ?> var0) {
      return isEmpty(var0) ^ true;
   }
}
