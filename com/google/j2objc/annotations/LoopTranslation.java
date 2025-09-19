package com.google.j2objc.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.SOURCE)
@Target({ElementType.LOCAL_VARIABLE})
public @interface LoopTranslation {
   LoopStyle value();

   public static enum LoopStyle {
      private static final LoopStyle[] $VALUES;
      FAST_ENUMERATION,
      JAVA_ITERATOR;

      static {
         LoopStyle var1 = new LoopStyle("JAVA_ITERATOR", 0);
         JAVA_ITERATOR = var1;
         LoopStyle var0 = new LoopStyle("FAST_ENUMERATION", 1);
         FAST_ENUMERATION = var0;
         $VALUES = new LoopStyle[]{var1, var0};
      }
   }
}
