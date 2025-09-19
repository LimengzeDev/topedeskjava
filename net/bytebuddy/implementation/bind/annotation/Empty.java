package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.DefaultValue;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface Empty {
   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<Empty> {
      private static final Binder[] $VALUES;
      INSTANCE;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<Empty> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         return new MethodDelegationBinder.ParameterBinding.Anonymous(DefaultValue.of(var3.getType().asErasure()));
      }

      public Class<Empty> getHandledType() {
         return Empty.class;
      }
   }
}
