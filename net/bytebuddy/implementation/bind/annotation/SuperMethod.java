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
public @interface SuperMethod {
   boolean cached() default true;

   boolean fallbackToDefault() default true;

   boolean nullIfImpossible() default false;

   boolean privileged() default false;

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<SuperMethod> {
      private static final Binder[] $VALUES;
      private static final MethodDescription.InDefinedShape CACHED;
      private static final MethodDescription.InDefinedShape FALLBACK_TO_DEFAULT;
      INSTANCE;

      private static final MethodDescription.InDefinedShape NULL_IF_IMPOSSIBLE;
      private static final MethodDescription.InDefinedShape PRIVILEGED;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(SuperMethod.class).getDeclaredMethods();
         CACHED = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("cached"))).getOnly();
         PRIVILEGED = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("privileged"))).getOnly();
         FALLBACK_TO_DEFAULT = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("fallbackToDefault"))).getOnly();
         NULL_IF_IMPOSSIBLE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("nullIfImpossible"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<SuperMethod> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         if (var3.getType().asErasure().isAssignableFrom(Method.class)) {
            if (var2.isMethod()) {
               Implementation.SpecialMethodInvocation var9;
               if ((Boolean)var1.getValue(FALLBACK_TO_DEFAULT).resolve(Boolean.class)) {
                  var9 = var4.invokeDominant(var2.asSignatureToken());
               } else {
                  var9 = var4.invokeSuper(var2.asSignatureToken());
               }

               Implementation.SpecialMethodInvocation var8 = var9.withCheckedCompatibilityTo(var2.asTypeToken());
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

      public Class<SuperMethod> getHandledType() {
         return SuperMethod.class;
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
   }
}
