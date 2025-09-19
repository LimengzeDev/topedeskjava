package org.mockito.internal.util;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import org.mockito.internal.exceptions.Reporter;
import org.mockito.internal.stubbing.answers.InvocationInfo;
import org.mockito.invocation.InvocationOnMock;

public class KotlinInlineClassUtil {
   private static Class<Annotation> jvmInlineAnnotation;

   static {
      try {
         jvmInlineAnnotation = Class.forName("kotlin.jvm.JvmInline");
      } catch (ClassNotFoundException var1) {
      }

   }

   public static boolean isInlineClassWithAssignableUnderlyingType(Class<?> param0, Class<?> param1) {
      // $FF: Couldn't be decompiled
   }

   private static Object unboxInlineClassIfPossible(Object var0) {
      Class var1 = var0.getClass();

      try {
         var0 = var1.getDeclaredMethod("unbox-impl").invoke(var0);
         return var0;
      } catch (NoSuchMethodException var2) {
         var0 = var2;
      } catch (IllegalAccessException var3) {
         var0 = var3;
      } catch (InvocationTargetException var4) {
         var0 = var4;
      }

      throw Reporter.inlineClassWithoutUnboxImpl(var1, (Exception)var0);
   }

   public static Object unboxUnderlyingValueIfNeeded(InvocationOnMock var0, Object var1) {
      if (var1 != null && jvmInlineAnnotation != null) {
         Class var2 = var1.getClass();
         Class var3 = (new InvocationInfo(var0)).getMethod().getReturnType();
         if (var2.isAssignableFrom(var3)) {
            return var1;
         }

         if (isInlineClassWithAssignableUnderlyingType(var2, var3)) {
            return unboxInlineClassIfPossible(var1);
         }
      }

      return var1;
   }
}
