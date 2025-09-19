package org.objenesis;

import java.io.Serializable;
import org.objenesis.instantiator.ObjectInstantiator;

public final class ObjenesisHelper {
   private static final Objenesis OBJENESIS_SERIALIZER = new ObjenesisSerializer();
   private static final Objenesis OBJENESIS_STD = new ObjenesisStd();

   private ObjenesisHelper() {
   }

   public static <T> ObjectInstantiator<T> getInstantiatorOf(Class<T> var0) {
      return OBJENESIS_STD.getInstantiatorOf(var0);
   }

   public static <T extends Serializable> ObjectInstantiator<T> getSerializableObjectInstantiatorOf(Class<T> var0) {
      return OBJENESIS_SERIALIZER.getInstantiatorOf(var0);
   }

   public static <T> T newInstance(Class<T> var0) {
      return OBJENESIS_STD.newInstance(var0);
   }

   public static <T extends Serializable> T newSerializableInstance(Class<T> var0) {
      return (Serializable)OBJENESIS_SERIALIZER.newInstance(var0);
   }
}
