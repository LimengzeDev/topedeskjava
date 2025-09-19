package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.TargetType;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.nullability.MaybeNull;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface DefaultMethodHandle {
   boolean nullIfImpossible() default false;

   Class<?> targetType() default void.class;

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<DefaultMethodHandle> {
      private static final Binder[] $VALUES;
      INSTANCE;

      private static final MethodDescription.InDefinedShape NULL_IF_IMPOSSIBLE;
      private static final MethodDescription.InDefinedShape TARGET_TYPE;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(DefaultMethodHandle.class).getDeclaredMethods();
         TARGET_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("targetType"))).getOnly();
         NULL_IF_IMPOSSIBLE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("nullIfImpossible"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<DefaultMethodHandle> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         if (var3.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
            if (var2.isMethod()) {
               TypeDescription var9 = (TypeDescription)var1.getValue(TARGET_TYPE).resolve(TypeDescription.class);
               Object var10;
               if (var9.represents(Void.TYPE)) {
                  var10 = DefaultMethodHandle.Binder.MethodLocator.ForImplicitType.INSTANCE;
               } else {
                  var10 = new MethodLocator.ForExplicitType(var9);
               }

               Implementation.SpecialMethodInvocation var8 = ((MethodLocator)var10).resolve(var4, var2).withCheckedCompatibilityTo(var2.asTypeToken());
               if (var8.isValid()) {
                  return new MethodDelegationBinder.ParameterBinding.Anonymous(var8.toMethodHandle().toStackManipulation());
               } else {
                  return (MethodDelegationBinder.ParameterBinding)((Boolean)var1.getValue(NULL_IF_IMPOSSIBLE).resolve(Boolean.class) ? new MethodDelegationBinder.ParameterBinding.Anonymous(NullConstant.INSTANCE) : MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE);
               }
            } else {
               return (MethodDelegationBinder.ParameterBinding)((Boolean)var1.getValue(NULL_IF_IMPOSSIBLE).resolve(Boolean.class) ? new MethodDelegationBinder.ParameterBinding.Anonymous(NullConstant.INSTANCE) : MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE);
            }
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("Cannot assign MethodHandle type to ");
            var7.append(var3);
            throw new IllegalStateException(var7.toString());
         }
      }

      public Class<DefaultMethodHandle> getHandledType() {
         return DefaultMethodHandle.class;
      }

      protected interface MethodLocator {
         Implementation.SpecialMethodInvocation resolve(Implementation.Target var1, MethodDescription var2);

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForExplicitType implements MethodLocator {
            private final TypeDescription typeDescription;

            protected ForExplicitType(TypeDescription var1) {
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
                  return this.typeDescription.equals(((ForExplicitType)var1).typeDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }

            public Implementation.SpecialMethodInvocation resolve(Implementation.Target var1, MethodDescription var2) {
               if (this.typeDescription.isInterface()) {
                  return var1.invokeDefault(var2.asSignatureToken(), TargetType.resolve(this.typeDescription, var1.getInstrumentedType()));
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append(var2);
                  var3.append(" method carries default method call parameter on non-interface type");
                  throw new IllegalStateException(var3.toString());
               }
            }
         }

         public static enum ForImplicitType implements MethodLocator {
            private static final ForImplicitType[] $VALUES;
            INSTANCE;

            static {
               ForImplicitType var0 = new ForImplicitType("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForImplicitType[]{var0};
            }

            public Implementation.SpecialMethodInvocation resolve(Implementation.Target var1, MethodDescription var2) {
               return var1.invokeDefault(var2.asSignatureToken());
            }
         }
      }
   }
}
