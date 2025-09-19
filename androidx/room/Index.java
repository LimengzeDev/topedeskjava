package androidx.room;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.CLASS)
@Target({})
public @interface Index {
   String name() default "";

   Order[] orders() default {};

   boolean unique() default false;

   String[] value();

   public static enum Order {
      private static final Order[] $VALUES;
      ASC,
      DESC;

      static {
         Order var0 = new Order("ASC", 0);
         ASC = var0;
         Order var1 = new Order("DESC", 1);
         DESC = var1;
         $VALUES = new Order[]{var0, var1};
      }
   }
}
