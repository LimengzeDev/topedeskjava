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
import net.bytebuddy.implementation.bind.ArgumentTypeResolver;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.matcher.ElementMatchers;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface Argument {
   BindingMechanic bindingMechanic() default Argument.BindingMechanic.UNIQUE;

   int value();

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<Argument> {
      private static final Binder[] $VALUES;
      private static final MethodDescription.InDefinedShape BINDING_MECHANIC;
      INSTANCE;

      private static final MethodDescription.InDefinedShape VALUE;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(Argument.class).getDeclaredMethods();
         VALUE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("value"))).getOnly();
         BINDING_MECHANIC = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("bindingMechanic"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<Argument> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         MethodDescription.InDefinedShape var8 = VALUE;
         if ((Integer)var1.getValue(var8).resolve(Integer.class) >= 0) {
            return (MethodDelegationBinder.ParameterBinding)(var2.getParameters().size() <= (Integer)var1.getValue(var8).resolve(Integer.class) ? MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE : ((BindingMechanic)var1.getValue(BINDING_MECHANIC).load(Argument.class.getClassLoader()).resolve(BindingMechanic.class)).makeBinding(((ParameterDescription)var2.getParameters().get((Integer)var1.getValue(var8).resolve(Integer.class))).getType(), var3.getType(), (Integer)var1.getValue(var8).resolve(Integer.class), var5, var6, ((ParameterDescription)var2.getParameters().get((Integer)var1.getValue(var8).resolve(Integer.class))).getOffset()));
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("@Argument annotation on ");
            var7.append(var3);
            var7.append(" specifies negative index");
            throw new IllegalArgumentException(var7.toString());
         }
      }

      public Class<Argument> getHandledType() {
         return Argument.class;
      }
   }

   public static enum BindingMechanic {
      private static final BindingMechanic[] $VALUES;
      ANONYMOUS,
      UNIQUE;

      static {
         BindingMechanic var1 = new BindingMechanic("UNIQUE", 0) {
            protected MethodDelegationBinder.ParameterBinding<?> makeBinding(TypeDescription.Generic var1, TypeDescription.Generic var2, int var3, Assigner var4, Assigner.Typing var5, int var6) {
               return MethodDelegationBinder.ParameterBinding.Unique.of(new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.of(var1).loadFrom(var6), var4.assign(var1, var2, var5)}), new ArgumentTypeResolver.ParameterIndexToken(var3));
            }
         };
         UNIQUE = var1;
         BindingMechanic var0 = new BindingMechanic("ANONYMOUS", 1) {
            protected MethodDelegationBinder.ParameterBinding<?> makeBinding(TypeDescription.Generic var1, TypeDescription.Generic var2, int var3, Assigner var4, Assigner.Typing var5, int var6) {
               return new MethodDelegationBinder.ParameterBinding.Anonymous(new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.of(var1).loadFrom(var6), var4.assign(var1, var2, var5)}));
            }
         };
         ANONYMOUS = var0;
         $VALUES = new BindingMechanic[]{var1, var0};
      }

      private BindingMechanic() {
      }

      // $FF: synthetic method
      BindingMechanic(Object var3) {
         this();
      }

      protected abstract MethodDelegationBinder.ParameterBinding<?> makeBinding(TypeDescription.Generic var1, TypeDescription.Generic var2, int var3, Assigner var4, Assigner.Typing var5, int var6);
   }
}
