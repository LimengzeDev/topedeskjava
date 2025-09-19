package com.google.j2objc.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.CLASS)
@Target({ElementType.TYPE, ElementType.PACKAGE})
public @interface ReflectionSupport {
   Level value();

   public static enum Level {
      private static final Level[] $VALUES;
      FULL,
      NATIVE_ONLY;

      static {
         Level var0 = new Level("NATIVE_ONLY", 0);
         NATIVE_ONLY = var0;
         Level var1 = new Level("FULL", 1);
         FULL = var1;
         $VALUES = new Level[]{var0, var1};
      }
   }
}
