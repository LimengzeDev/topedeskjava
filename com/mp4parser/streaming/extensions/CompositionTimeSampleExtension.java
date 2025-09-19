package com.mp4parser.streaming.extensions;

import com.mp4parser.streaming.SampleExtension;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class CompositionTimeSampleExtension implements SampleExtension {
   public static Map<Integer, CompositionTimeSampleExtension> pool = Collections.synchronizedMap(new HashMap());
   private int ctts;

   public static CompositionTimeSampleExtension create(int var0) {
      CompositionTimeSampleExtension var2 = (CompositionTimeSampleExtension)pool.get(var0);
      CompositionTimeSampleExtension var1 = var2;
      if (var2 == null) {
         var1 = new CompositionTimeSampleExtension();
         var1.ctts = var0;
         pool.put(var0, var1);
      }

      return var1;
   }

   public int getCompositionTimeOffset() {
      return this.ctts;
   }
}
