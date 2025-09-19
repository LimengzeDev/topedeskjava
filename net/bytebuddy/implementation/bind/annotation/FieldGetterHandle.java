package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.JavaType;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface FieldGetterHandle {
   Class<?> declaringType() default void.class;

   String value() default "";

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldGetterHandle> {
      private static final Binder[] $VALUES;
      private static final MethodDescription.InDefinedShape DECLARING_TYPE;
      private static final MethodDescription.InDefinedShape FIELD_NAME;
      INSTANCE;

      private final TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldGetterHandle> delegate;

      static {
         Binder var0 = new Binder("INSTANCE", 0, new Delegate());
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(FieldGetterHandle.class).getDeclaredMethods();
         DECLARING_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("declaringType"))).getOnly();
         FIELD_NAME = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("value"))).getOnly();
      }

      private Binder(TargetMethodAnnotationDrivenBinder.ParameterBinder var3) {
         this.delegate = var3;
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<FieldGetterHandle> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         return this.delegate.bind(var1, var2, var3, var4, var5, var6);
      }

      public Class<FieldGetterHandle> getHandledType() {
         return this.delegate.getHandledType();
      }

      protected static class Delegate extends TargetMethodAnnotationDrivenBinder.ParameterBinder.ForFieldBinding<FieldGetterHandle> {
         protected MethodDelegationBinder.ParameterBinding<?> bind(FieldDescription var1, AnnotationDescription.Loadable<FieldGetterHandle> var2, MethodDescription var3, ParameterDescription var4, Implementation.Target var5, Assigner var6) {
            if (var4.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
               return var1.isStatic() ? new MethodDelegationBinder.ParameterBinding.Anonymous(JavaConstant.MethodHandle.ofGetter((FieldDescription.InDefinedShape)var1.asDefined()).toStackManipulation()) : new MethodDelegationBinder.ParameterBinding.Anonymous(new StackManipulation.Compound(new StackManipulation[]{JavaConstant.MethodHandle.ofGetter((FieldDescription.InDefinedShape)var1.asDefined()).toStackManipulation(), MethodVariableAccess.loadThis(), MethodInvocation.invoke((MethodDescription.InDefinedShape)(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), new TypeList.Generic.Explicit(new TypeDefinition[]{TypeDefinition.Sort.describe(Object.class)})))))}));
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append("Cannot assign method handle to ");
               var7.append(var4);
               throw new IllegalStateException(var7.toString());
            }
         }

         protected TypeDescription declaringType(AnnotationDescription.Loadable<FieldGetterHandle> var1) {
            return (TypeDescription)var1.getValue(FieldGetterHandle.Binder.DECLARING_TYPE).resolve(TypeDescription.class);
         }

         protected String fieldName(AnnotationDescription.Loadable<FieldGetterHandle> var1) {
            return (String)var1.getValue(FieldGetterHandle.Binder.FIELD_NAME).resolve(String.class);
         }

         public Class<FieldGetterHandle> getHandledType() {
            return FieldGetterHandle.class;
         }
      }
   }
}
