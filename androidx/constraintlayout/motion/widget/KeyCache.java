package androidx.constraintlayout.motion.widget;

import java.util.Arrays;
import java.util.HashMap;

public class KeyCache {
   HashMap<Object, HashMap<String, float[]>> map = new HashMap();

   float getFloatValue(Object var1, String var2, int var3) {
      if (!this.map.containsKey(var1)) {
         return Float.NaN;
      } else {
         HashMap var4 = (HashMap)this.map.get(var1);
         if (!var4.containsKey(var2)) {
            return Float.NaN;
         } else {
            float[] var5 = (float[])var4.get(var2);
            return var5.length > var3 ? var5[var3] : Float.NaN;
         }
      }
   }

   void setFloatValue(Object var1, String var2, int var3, float var4) {
      float[] var5;
      HashMap var6;
      if (!this.map.containsKey(var1)) {
         var6 = new HashMap();
         var5 = new float[var3 + 1];
         var5[var3] = var4;
         var6.put(var2, var5);
         this.map.put(var1, var6);
      } else {
         var6 = (HashMap)this.map.get(var1);
         if (!var6.containsKey(var2)) {
            var5 = new float[var3 + 1];
            var5[var3] = var4;
            var6.put(var2, var5);
            this.map.put(var1, var6);
         } else {
            var5 = (float[])var6.get(var2);
            float[] var7 = var5;
            if (var5.length <= var3) {
               var7 = Arrays.copyOf(var5, var3 + 1);
            }

            var7[var3] = var4;
            var6.put(var2, var7);
         }
      }

   }
}
