package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.bytebuddy.description.annotation.AnnotationSource;
import net.bytebuddy.implementation.bytecode.assign.Assigner;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER, ElementType.METHOD})
public @interface RuntimeType {
   public static final class Verifier {
      private Verifier() {
         throw new UnsupportedOperationException();
      }

      public static Assigner.Typing check(AnnotationSource var0) {
         return Assigner.Typing.of(var0.getDeclaredAnnotations().isAnnotationPresent(RuntimeType.class));
      }
   }
}
