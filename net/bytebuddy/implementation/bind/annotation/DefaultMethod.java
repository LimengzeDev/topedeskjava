package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.TargetType;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodAccessorFactory;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.MethodConstant;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface DefaultMethod {
   boolean cached() default true;

   boolean nullIfImpossible() default false;

   boolean privileged() default false;

   Class<?> targetType() default void.class;

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<DefaultMethod> {
      private static final Binder[] $VALUES;
      private static final MethodDescription.InDefinedShape CACHED;
      INSTANCE;

      private static final MethodDescription.InDefinedShape NULL_IF_IMPOSSIBLE;
      private static final MethodDescription.InDefinedShape PRIVILEGED;
      private static final MethodDescription.InDefinedShape TARGET_TYPE;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(DefaultMethod.class).getDeclaredMethods();
         CACHED = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("cached"))).getOnly();
         PRIVILEGED = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("privileged"))).getOnly();
         TARGET_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("targetType"))).getOnly();
         NULL_IF_IMPOSSIBLE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("nullIfImpossible"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<DefaultMethod> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         if (var3.getType().asErasure().isAssignableFrom(Method.class)) {
            if (var2.isMethod()) {
               TypeDescription var9 = (TypeDescription)var1.getValue(TARGET_TYPE).resolve(TypeDescription.class);
               Object var10;
               if (var9.represents(Void.TYPE)) {
                  var10 = DefaultMethod.Binder.MethodLocator.ForImplicitType.INSTANCE;
               } else {
                  var10 = new MethodLocator.ForExplicitType(var9);
               }

               Implementation.SpecialMethodInvocation var8 = ((MethodLocator)var10).resolve(var4, var2).withCheckedCompatibilityTo(var2.asTypeToken());
               if (var8.isValid()) {
                  return new MethodDelegationBinder.ParameterBinding.Anonymous(new DelegationMethod(var8, (Boolean)var1.getValue(CACHED).resolve(Boolean.class), (Boolean)var1.getValue(PRIVILEGED).resolve(Boolean.class)));
               } else {
                  return (MethodDelegationBinder.ParameterBinding)((Boolean)var1.getValue(NULL_IF_IMPOSSIBLE).resolve(Boolean.class) ? new MethodDelegationBinder.ParameterBinding.Anonymous(NullConstant.INSTANCE) : MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE);
               }
            } else {
               return (MethodDelegationBinder.ParameterBinding)((Boolean)var1.getValue(NULL_IF_IMPOSSIBLE).resolve(Boolean.class) ? new MethodDelegationBinder.ParameterBinding.Anonymous(NullConstant.INSTANCE) : MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE);
            }
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("Cannot assign Method type to ");
            var7.append(var3);
            throw new IllegalStateException(var7.toString());
         }
      }

      public Class<DefaultMethod> getHandledType() {
         return DefaultMethod.class;
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class DelegationMethod implements StackManipulation {
         private final boolean cached;
         private final boolean privileged;
         private final Implementation.SpecialMethodInvocation specialMethodInvocation;

         protected DelegationMethod(Implementation.SpecialMethodInvocation var1, boolean var2, boolean var3) {
            this.specialMethodInvocation = var1;
            this.cached = var2;
            this.privileged = var3;
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            MethodConstant.CanCache var3;
            if (this.privileged) {
               var3 = MethodConstant.ofPrivileged(var2.registerAccessorFor(this.specialMethodInvocation, MethodAccessorFactory.AccessType.PUBLIC));
            } else {
               var3 = MethodConstant.of(var2.registerAccessorFor(this.specialMethodInvocation, MethodAccessorFactory.AccessType.PUBLIC));
            }

            Object var4 = var3;
            if (this.cached) {
               var4 = FieldAccess.forField(var2.cache(var3, TypeDescription.ForLoadedType.of(Method.class))).read();
            }

            return ((StackManipulation)var4).apply(var1, var2);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.cached;
               DelegationMethod var3 = (DelegationMethod)var1;
               if (var2 != var3.cached) {
                  return false;
               } else if (this.privileged != var3.privileged) {
                  return false;
               } else {
                  return this.specialMethodInvocation.equals(var3.specialMethodInvocation);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.specialMethodInvocation.hashCode()) * 31 + this.cached) * 31 + this.privileged;
         }

         public boolean isValid() {
            return this.specialMethodInvocation.isValid();
         }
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
