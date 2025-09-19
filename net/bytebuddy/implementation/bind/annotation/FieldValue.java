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
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.matcher.ElementMatchers;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface FieldValue {
   Class<?> declaringType() default void.class;

   String value() default "";

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldValue> {
      private static final Binder[] $VALUES;
      private static final MethodDescription.InDefinedShape DECLARING_TYPE;
      private static final MethodDescription.InDefinedShape FIELD_NAME;
      INSTANCE;

      private final TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldValue> delegate;

      static {
         Binder var0 = new Binder("INSTANCE", 0, new Delegate());
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(FieldValue.class).getDeclaredMethods();
         DECLARING_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("declaringType"))).getOnly();
         FIELD_NAME = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("value"))).getOnly();
      }

      private Binder(TargetMethodAnnotationDrivenBinder.ParameterBinder var3) {
         this.delegate = var3;
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<FieldValue> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         return this.delegate.bind(var1, var2, var3, var4, var5, var6);
      }

      public Class<FieldValue> getHandledType() {
         return this.delegate.getHandledType();
      }

      protected static class Delegate extends TargetMethodAnnotationDrivenBinder.ParameterBinder.ForFieldBinding<FieldValue> {
         protected MethodDelegationBinder.ParameterBinding<?> bind(FieldDescription var1, AnnotationDescription.Loadable<FieldValue> var2, MethodDescription var3, ParameterDescription var4, Implementation.Target var5, Assigner var6) {
            Object var9;
            if (var1.isStatic()) {
               var9 = StackManipulation.Trivial.INSTANCE;
            } else {
               var9 = MethodVariableAccess.loadThis();
            }

            StackManipulation.Compound var7 = new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var9, FieldAccess.forField(var1).read(), var6.assign(var1.getType(), var4.getType(), RuntimeType.Verifier.check(var4))});
            Object var8;
            if (var7.isValid()) {
               var8 = new MethodDelegationBinder.ParameterBinding.Anonymous(var7);
            } else {
               var8 = MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
            }

            return (MethodDelegationBinder.ParameterBinding)var8;
         }

         protected TypeDescription declaringType(AnnotationDescription.Loadable<FieldValue> var1) {
            return (TypeDescription)var1.getValue(FieldValue.Binder.DECLARING_TYPE).resolve(TypeDescription.class);
         }

         protected String fieldName(AnnotationDescription.Loadable<FieldValue> var1) {
            return (String)var1.getValue(FieldValue.Binder.FIELD_NAME).resolve(String.class);
         }

         public Class<FieldValue> getHandledType() {
            return FieldValue.class;
         }
      }
   }
}
