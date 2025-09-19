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
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.JavaType;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface SuperMethodHandle {
   boolean fallbackToDefault() default true;

   boolean nullIfImpossible() default false;

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<SuperMethodHandle> {
      private static final Binder[] $VALUES;
      private static final MethodDescription.InDefinedShape FALLBACK_TO_DEFAULT;
      INSTANCE;

      private static final MethodDescription.InDefinedShape NULL_IF_IMPOSSIBLE;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(SuperMethodHandle.class).getDeclaredMethods();
         FALLBACK_TO_DEFAULT = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("fallbackToDefault"))).getOnly();
         NULL_IF_IMPOSSIBLE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("nullIfImpossible"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<SuperMethodHandle> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         if (var3.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
            if (var2.isMethod()) {
               Implementation.SpecialMethodInvocation var9;
               if ((Boolean)var1.getValue(FALLBACK_TO_DEFAULT).resolve(Boolean.class)) {
                  var9 = var4.invokeDominant(var2.asSignatureToken());
               } else {
                  var9 = var4.invokeSuper(var2.asSignatureToken());
               }

               Implementation.SpecialMethodInvocation var8 = var9.withCheckedCompatibilityTo(var2.asTypeToken());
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

      public Class<SuperMethodHandle> getHandledType() {
         return SuperMethodHandle.class;
      }
   }
}
