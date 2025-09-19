package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.matcher.ElementMatchers;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface This {
   boolean optional() default false;

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<This> {
      private static final Binder[] $VALUES;
      INSTANCE;

      private static final MethodDescription.InDefinedShape OPTIONAL;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         OPTIONAL = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(This.class).getDeclaredMethods().filter(ElementMatchers.named("optional"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<This> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         StringBuilder var7;
         if (!var3.getType().isPrimitive()) {
            if (!var3.getType().isArray()) {
               if (var2.isStatic() && !(Boolean)var1.getValue(OPTIONAL).resolve(Boolean.class)) {
                  return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
               } else {
                  Object var8;
                  if (var2.isStatic()) {
                     var8 = NullConstant.INSTANCE;
                  } else {
                     var8 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), var5.assign(var4.getInstrumentedType().asGenericType(), var3.getType(), var6)});
                  }

                  return new MethodDelegationBinder.ParameterBinding.Anonymous((StackManipulation)var8);
               }
            } else {
               var7 = new StringBuilder();
               var7.append(var3);
               var7.append(" uses an array type with a @This annotation");
               throw new IllegalStateException(var7.toString());
            }
         } else {
            var7 = new StringBuilder();
            var7.append(var3);
            var7.append(" uses a primitive type with a @This annotation");
            throw new IllegalStateException(var7.toString());
         }
      }

      public Class<This> getHandledType() {
         return This.class;
      }
   }
}
