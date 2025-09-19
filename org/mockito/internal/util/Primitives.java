package org.mockito.internal.util;

import java.util.HashMap;
import java.util.Map;

public final class Primitives {
   private static final Map<Class<?>, Object> PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES;
   private static final Map<Class<?>, Class<?>> PRIMITIVE_TYPES;

   static {
      HashMap var1 = new HashMap();
      PRIMITIVE_TYPES = var1;
      HashMap var0 = new HashMap();
      PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES = var0;
      var1.put(Boolean.class, Boolean.TYPE);
      var1.put(Character.class, Character.TYPE);
      var1.put(Byte.class, Byte.TYPE);
      var1.put(Short.class, Short.TYPE);
      var1.put(Integer.class, Integer.TYPE);
      var1.put(Long.class, Long.TYPE);
      var1.put(Float.class, Float.TYPE);
      var1.put(Double.class, Double.TYPE);
      Integer var9 = 0;
      Short var2 = Short.valueOf((short)0);
      Byte var5 = 0;
      Character var6 = '\u0000';
      Boolean var4 = false;
      var0.put(Boolean.class, var4);
      var0.put(Character.class, var6);
      var0.put(Byte.class, var5);
      var0.put(Short.class, var2);
      var0.put(Integer.class, var9);
      Long var3 = 0L;
      var0.put(Long.class, var3);
      Float var8 = 0.0F;
      var0.put(Float.class, var8);
      Double var7 = 0.0;
      var0.put(Double.class, var7);
      var0.put(Boolean.TYPE, var4);
      var0.put(Character.TYPE, var6);
      var0.put(Byte.TYPE, var5);
      var0.put(Short.TYPE, var2);
      var0.put(Integer.TYPE, var9);
      var0.put(Long.TYPE, var3);
      var0.put(Float.TYPE, var8);
      var0.put(Double.TYPE, var7);
   }

   private Primitives() {
   }

   public static <T> T defaultValue(Class<T> var0) {
      return PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.get(var0);
   }

   public static boolean isAssignableFromWrapper(Class<?> var0, Class<?> var1) {
      return isPrimitiveOrWrapper(var0) && isPrimitiveOrWrapper(var1) ? primitiveTypeOf(var0).isAssignableFrom(primitiveTypeOf(var1)) : false;
   }

   public static boolean isPrimitiveOrWrapper(Class<?> var0) {
      return PRIMITIVE_OR_WRAPPER_DEFAULT_VALUES.containsKey(var0);
   }

   public static <T> Class<T> primitiveTypeOf(Class<T> var0) {
      return var0.isPrimitive() ? var0 : (Class)PRIMITIVE_TYPES.get(var0);
   }
}
