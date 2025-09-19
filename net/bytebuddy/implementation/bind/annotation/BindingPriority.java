package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
public @interface BindingPriority {
   int DEFAULT = 1;

   int value();

   public static enum Resolver implements MethodDelegationBinder.AmbiguityResolver {
      private static final Resolver[] $VALUES;
      INSTANCE;

      private static final MethodDescription.InDefinedShape VALUE;

      static {
         Resolver var0 = new Resolver("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Resolver[]{var0};
         VALUE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(BindingPriority.class).getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly();
      }

      private static int resolve(@MaybeNull AnnotationDescription.Loadable<BindingPriority> var0) {
         int var1;
         if (var0 == null) {
            var1 = 1;
         } else {
            var1 = (Integer)var0.getValue(VALUE).resolve(Integer.class);
         }

         return var1;
      }

      public MethodDelegationBinder.AmbiguityResolver.Resolution resolve(MethodDescription var1, MethodDelegationBinder.MethodBinding var2, MethodDelegationBinder.MethodBinding var3) {
         int var5 = resolve(var2.getTarget().getDeclaredAnnotations().ofType(BindingPriority.class));
         int var4 = resolve(var3.getTarget().getDeclaredAnnotations().ofType(BindingPriority.class));
         if (var5 == var4) {
            return MethodDelegationBinder.AmbiguityResolver.Resolution.AMBIGUOUS;
         } else {
            return var5 < var4 ? MethodDelegationBinder.AmbiguityResolver.Resolution.RIGHT : MethodDelegationBinder.AmbiguityResolver.Resolution.LEFT;
         }
      }
   }
}
