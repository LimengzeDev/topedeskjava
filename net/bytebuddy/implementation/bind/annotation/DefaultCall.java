package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.concurrent.Callable;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.auxiliary.MethodCallProxy;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface DefaultCall {
   boolean nullIfImpossible() default false;

   boolean serializableProxy() default false;

   Class<?> targetType() default void.class;

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<DefaultCall> {
      private static final Binder[] $VALUES;
      INSTANCE;

      private static final MethodDescription.InDefinedShape NULL_IF_IMPOSSIBLE;
      private static final MethodDescription.InDefinedShape SERIALIZABLE_PROXY;
      private static final MethodDescription.InDefinedShape TARGET_TYPE;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(DefaultCall.class).getDeclaredMethods();
         TARGET_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("targetType"))).getOnly();
         SERIALIZABLE_PROXY = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("serializableProxy"))).getOnly();
         NULL_IF_IMPOSSIBLE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("nullIfImpossible"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<DefaultCall> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         TypeDescription var12 = var3.getType().asErasure();
         if (!var12.represents(Runnable.class) && !var12.represents(Callable.class) && !var12.represents(Object.class)) {
            StringBuilder var9 = new StringBuilder();
            var9.append("A default method call proxy can only be assigned to Runnable or Callable types: ");
            var9.append(var3);
            throw new IllegalStateException(var9.toString());
         } else {
            Object var7;
            if (var2.isConstructor()) {
               if ((Boolean)var1.getValue(NULL_IF_IMPOSSIBLE).resolve(Boolean.class)) {
                  var7 = new MethodDelegationBinder.ParameterBinding.Anonymous(NullConstant.INSTANCE);
               } else {
                  var7 = MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
               }

               return (MethodDelegationBinder.ParameterBinding)var7;
            } else {
               TypeDescription var10 = (TypeDescription)var1.getValue(TARGET_TYPE).resolve(TypeDescription.class);
               Object var11;
               if (var10.represents(Void.TYPE)) {
                  var11 = DefaultCall.Binder.DefaultMethodLocator.Implicit.INSTANCE;
               } else {
                  var11 = new DefaultMethodLocator.Explicit(var10);
               }

               Implementation.SpecialMethodInvocation var8 = ((DefaultMethodLocator)var11).resolve(var4, var2).withCheckedCompatibilityTo(var2.asTypeToken());
               if (var8.isValid()) {
                  var7 = new MethodCallProxy.AssignableSignatureCall(var8, (Boolean)var1.getValue(SERIALIZABLE_PROXY).resolve(Boolean.class));
               } else {
                  if (!(Boolean)var1.getValue(NULL_IF_IMPOSSIBLE).resolve(Boolean.class)) {
                     return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
                  }

                  var7 = NullConstant.INSTANCE;
               }

               return new MethodDelegationBinder.ParameterBinding.Anonymous((StackManipulation)var7);
            }
         }
      }

      public Class<DefaultCall> getHandledType() {
         return DefaultCall.class;
      }

      protected interface DefaultMethodLocator {
         Implementation.SpecialMethodInvocation resolve(Implementation.Target var1, MethodDescription var2);

         @HashCodeAndEqualsPlugin.Enhance
         public static class Explicit implements DefaultMethodLocator {
            private final TypeDescription typeDescription;

            public Explicit(TypeDescription var1) {
               this.typeDescription = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.typeDescription.equals(((Explicit)var1).typeDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }

            public Implementation.SpecialMethodInvocation resolve(Implementation.Target var1, MethodDescription var2) {
               if (this.typeDescription.isInterface()) {
                  return var1.invokeDefault(var2.asSignatureToken(), this.typeDescription);
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append(var2);
                  var3.append(" method carries default method call parameter on non-interface type");
                  throw new IllegalStateException(var3.toString());
               }
            }
         }

         public static enum Implicit implements DefaultMethodLocator {
            private static final Implicit[] $VALUES;
            INSTANCE;

            static {
               Implicit var0 = new Implicit("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Implicit[]{var0};
            }

            public Implementation.SpecialMethodInvocation resolve(Implementation.Target var1, MethodDescription var2) {
               return var1.invokeDefault(var2.asSignatureToken());
            }
         }
      }
   }
}
