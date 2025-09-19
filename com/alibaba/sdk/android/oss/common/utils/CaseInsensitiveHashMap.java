package com.alibaba.sdk.android.oss.common.utils;

import java.util.HashMap;

public class CaseInsensitiveHashMap<k, v> extends HashMap<k, v> {
   public v get(Object var1) {
      if (var1 != null && !this.containsKey(var1) && var1 instanceof String) {
         String var2 = ((String)var1).toLowerCase();
         return this.containsKey(var2) ? this.get(var2) : null;
      } else {
         return super.get(var1);
      }
   }
}
