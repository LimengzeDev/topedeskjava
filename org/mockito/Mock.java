package org.mockito;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD, ElementType.PARAMETER})
public @interface Mock {
   Answers answer() default Answers.RETURNS_DEFAULTS;

   Class<?>[] extraInterfaces() default {};

   @Deprecated
   boolean lenient() default false;

   String mockMaker() default "";

   String name() default "";

   boolean serializable() default false;

   Strictness strictness() default Mock.Strictness.TEST_LEVEL_DEFAULT;

   boolean stubOnly() default false;

   boolean withoutAnnotations() default false;

   public static enum Strictness {
      private static final Strictness[] $VALUES;
      LENIENT,
      STRICT_STUBS,
      TEST_LEVEL_DEFAULT,
      WARN;

      static {
         Strictness var3 = new Strictness("TEST_LEVEL_DEFAULT", 0);
         TEST_LEVEL_DEFAULT = var3;
         Strictness var1 = new Strictness("LENIENT", 1);
         LENIENT = var1;
         Strictness var2 = new Strictness("WARN", 2);
         WARN = var2;
         Strictness var0 = new Strictness("STRICT_STUBS", 3);
         STRICT_STUBS = var0;
         $VALUES = new Strictness[]{var3, var1, var2, var0};
      }
   }
}
