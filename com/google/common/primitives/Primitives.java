package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public final class Primitives {
   private static final Map<Class<?>, Class<?>> PRIMITIVE_TO_WRAPPER_TYPE;
   private static final Map<Class<?>, Class<?>> WRAPPER_TO_PRIMITIVE_TYPE;

   static {
      LinkedHashMap var1 = new LinkedHashMap(16);
      LinkedHashMap var0 = new LinkedHashMap(16);
      add(var1, var0, Boolean.TYPE, Boolean.class);
      add(var1, var0, Byte.TYPE, Byte.class);
      add(var1, var0, Character.TYPE, Character.class);
      add(var1, var0, Double.TYPE, Double.class);
      add(var1, var0, Float.TYPE, Float.class);
      add(var1, var0, Integer.TYPE, Integer.class);
      add(var1, var0, Long.TYPE, Long.class);
      add(var1, var0, Short.TYPE, Short.class);
      add(var1, var0, Void.TYPE, Void.class);
      PRIMITIVE_TO_WRAPPER_TYPE = Collections.unmodifiableMap(var1);
      WRAPPER_TO_PRIMITIVE_TYPE = Collections.unmodifiableMap(var0);
   }

   private Primitives() {
   }

   private static void add(Map<Class<?>, Class<?>> var0, Map<Class<?>, Class<?>> var1, Class<?> var2, Class<?> var3) {
      var0.put(var2, var3);
      var1.put(var3, var2);
   }

   public static Set<Class<?>> allPrimitiveTypes() {
      return PRIMITIVE_TO_WRAPPER_TYPE.keySet();
   }

   public static Set<Class<?>> allWrapperTypes() {
      return WRAPPER_TO_PRIMITIVE_TYPE.keySet();
   }

   public static boolean isWrapperType(Class<?> var0) {
      return WRAPPER_TO_PRIMITIVE_TYPE.containsKey(Preconditions.checkNotNull(var0));
   }

   public static <T> Class<T> unwrap(Class<T> var0) {
      Preconditions.checkNotNull(var0);
      Class var1 = (Class)WRAPPER_TO_PRIMITIVE_TYPE.get(var0);
      if (var1 != null) {
         var0 = var1;
      }

      return var0;
   }

   public static <T> Class<T> wrap(Class<T> var0) {
      Preconditions.checkNotNull(var0);
      Class var1 = (Class)PRIMITIVE_TO_WRAPPER_TYPE.get(var0);
      if (var1 != null) {
         var0 = var1;
      }

      return var0;
   }
}
