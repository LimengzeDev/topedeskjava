package org.mp4parser.aspectj.lang.reflect;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import org.mp4parser.aspectj.internal.lang.reflect.AjTypeImpl;

public class AjTypeSystem {
   private static Map<Class, WeakReference<AjType>> ajTypes = Collections.synchronizedMap(new WeakHashMap());

   public static <T> AjType<T> getAjType(Class<T> var0) {
      WeakReference var1 = (WeakReference)ajTypes.get(var0);
      AjTypeImpl var2;
      if (var1 != null) {
         AjType var3 = (AjType)var1.get();
         if (var3 != null) {
            return var3;
         } else {
            var2 = new AjTypeImpl(var0);
            ajTypes.put(var0, new WeakReference(var2));
            return var2;
         }
      } else {
         var2 = new AjTypeImpl(var0);
         ajTypes.put(var0, new WeakReference(var2));
         return var2;
      }
   }
}
