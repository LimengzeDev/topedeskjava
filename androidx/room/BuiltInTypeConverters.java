package androidx.room;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.CLASS)
@Target({})
public @interface BuiltInTypeConverters {
   State enums() default BuiltInTypeConverters.State.INHERITED;

   State uuid() default BuiltInTypeConverters.State.INHERITED;

   public static enum State {
      private static final State[] $VALUES;
      DISABLED,
      ENABLED,
      INHERITED;

      static {
         State var0 = new State("ENABLED", 0);
         ENABLED = var0;
         State var1 = new State("DISABLED", 1);
         DISABLED = var1;
         State var2 = new State("INHERITED", 2);
         INHERITED = var2;
         $VALUES = new State[]{var0, var1, var2};
      }
   }
}
