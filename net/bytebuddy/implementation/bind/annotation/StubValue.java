package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface StubValue {
   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<StubValue> {
      private static final Binder[] $VALUES;
      INSTANCE;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<StubValue> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         if (var3.getType().represents(Object.class)) {
            Object var8;
            if (var2.getReturnType().represents(Void.TYPE)) {
               var8 = NullConstant.INSTANCE;
            } else {
               var8 = new StackManipulation.Compound(new StackManipulation[]{DefaultValue.of(var2.getReturnType().asErasure()), var5.assign(var2.getReturnType(), TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), var6)});
            }

            return new MethodDelegationBinder.ParameterBinding.Anonymous((StackManipulation)var8);
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append(var3);
            var7.append(" uses StubValue annotation on non-Object type");
            throw new IllegalStateException(var7.toString());
         }
      }

      public Class<StubValue> getHandledType() {
         return StubValue.class;
      }
   }
}
