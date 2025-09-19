package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.implementation.bytecode.constant.MethodConstant;
import net.bytebuddy.implementation.bytecode.constant.TextConstant;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.JavaType;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface Origin {
   boolean cache() default true;

   boolean privileged() default false;

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<Origin> {
      private static final Binder[] $VALUES;
      private static final MethodDescription.InDefinedShape CACHE;
      INSTANCE;

      private static final MethodDescription.InDefinedShape PRIVILEGED;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(Origin.class).getDeclaredMethods();
         CACHE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("cache"))).getOnly();
         PRIVILEGED = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("privileged"))).getOnly();
      }

      private static StackManipulation methodConstant(AnnotationDescription.Loadable<Origin> var0, MethodDescription.InDefinedShape var1) {
         MethodConstant.CanCache var3;
         if ((Boolean)var0.getValue(PRIVILEGED).resolve(Boolean.class)) {
            var3 = MethodConstant.ofPrivileged(var1);
         } else {
            var3 = MethodConstant.of(var1);
         }

         Object var2 = var3;
         if ((Boolean)var0.getValue(CACHE).resolve(Boolean.class)) {
            var2 = var3.cached();
         }

         return (StackManipulation)var2;
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<Origin> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         TypeDescription var9 = var3.getType().asErasure();
         if (var9.represents(Class.class)) {
            return new MethodDelegationBinder.ParameterBinding.Anonymous(ClassConstant.of(var4.getOriginType().asErasure()));
         } else {
            Object var8;
            if (var9.represents(Method.class)) {
               if (var2.isMethod()) {
                  var8 = new MethodDelegationBinder.ParameterBinding.Anonymous(methodConstant(var1, (MethodDescription.InDefinedShape)var2.asDefined()));
               } else {
                  var8 = MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
               }

               return (MethodDelegationBinder.ParameterBinding)var8;
            } else if (var9.represents(Constructor.class)) {
               if (var2.isConstructor()) {
                  var8 = new MethodDelegationBinder.ParameterBinding.Anonymous(methodConstant(var1, (MethodDescription.InDefinedShape)var2.asDefined()));
               } else {
                  var8 = MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
               }

               return (MethodDelegationBinder.ParameterBinding)var8;
            } else if (JavaType.EXECUTABLE.getTypeStub().equals(var9)) {
               return new MethodDelegationBinder.ParameterBinding.Anonymous(methodConstant(var1, (MethodDescription.InDefinedShape)var2.asDefined()));
            } else if (var9.represents(String.class)) {
               return new MethodDelegationBinder.ParameterBinding.Anonymous(new TextConstant(var2.toString()));
            } else if (var9.represents(Integer.TYPE)) {
               return new MethodDelegationBinder.ParameterBinding.Anonymous(IntegerConstant.forValue(var2.getModifiers()));
            } else if (var9.equals(JavaType.METHOD_HANDLE.getTypeStub())) {
               return new MethodDelegationBinder.ParameterBinding.Anonymous(JavaConstant.MethodHandle.of((MethodDescription.InDefinedShape)var2.asDefined()).toStackManipulation());
            } else if (var9.equals(JavaType.METHOD_TYPE.getTypeStub())) {
               return new MethodDelegationBinder.ParameterBinding.Anonymous(JavaConstant.MethodType.of((MethodDescription)var2.asDefined()).toStackManipulation());
            } else if (var9.equals(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub())) {
               return new MethodDelegationBinder.ParameterBinding.Anonymous(MethodInvocation.lookup());
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append("The ");
               var7.append(var3);
               var7.append(" method's ");
               var7.append(var3.getIndex());
               var7.append(" parameter is annotated with a Origin annotation with an argument not representing a Class, Method, Constructor, String, int, MethodType or MethodHandle type");
               throw new IllegalStateException(var7.toString());
            }
         }
      }

      public Class<Origin> getHandledType() {
         return Origin.class;
      }
   }
}
