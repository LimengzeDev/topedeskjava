package org.objenesis.instantiator;

import java.io.Serializable;

public class SerializationInstantiatorHelper {
   public static <T> Class<? super T> getNonSerializableSuperClass(Class<T> var0) {
      while(true) {
         if (Serializable.class.isAssignableFrom(var0)) {
            var0 = var0.getSuperclass();
            if (var0 != null) {
               continue;
            }

            throw new Error("Bad class hierarchy: No non-serializable parents");
         }

         return var0;
      }
   }
}
