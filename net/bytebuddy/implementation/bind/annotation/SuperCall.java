package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.concurrent.Callable;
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

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface SuperCall {
   boolean fallbackToDefault() default true;

   boolean nullIfImpossible() default false;

   boolean serializableProxy() default false;

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<SuperCall> {
      private static final Binder[] $VALUES;
      private static final MethodDescription.InDefinedShape FALLBACK_TO_DEFAULT;
      INSTANCE;

      private static final MethodDescription.InDefinedShape NULL_IF_IMPOSSIBLE;
      private static final MethodDescription.InDefinedShape SERIALIZABLE_PROXY;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(SuperCall.class).getDeclaredMethods();
         SERIALIZABLE_PROXY = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("serializableProxy"))).getOnly();
         FALLBACK_TO_DEFAULT = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("fallbackToDefault"))).getOnly();
         NULL_IF_IMPOSSIBLE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("nullIfImpossible"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<SuperCall> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         TypeDescription var11 = var3.getType().asErasure();
         if (!var11.represents(Runnable.class) && !var11.represents(Callable.class) && !var11.represents(Object.class)) {
            StringBuilder var9 = new StringBuilder();
            var9.append("A super method call proxy can only be assigned to Runnable or Callable types: ");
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
               Implementation.SpecialMethodInvocation var10;
               if ((Boolean)var1.getValue(FALLBACK_TO_DEFAULT).resolve(Boolean.class)) {
                  var10 = var4.invokeDominant(var2.asSignatureToken());
               } else {
                  var10 = var4.invokeSuper(var2.asSignatureToken());
               }

               Implementation.SpecialMethodInvocation var8 = var10.withCheckedCompatibilityTo(var2.asTypeToken());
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

      public Class<SuperCall> getHandledType() {
         return SuperCall.class;
      }
   }
}
