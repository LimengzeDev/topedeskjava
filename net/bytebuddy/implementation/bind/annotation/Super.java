package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.TargetType;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.auxiliary.TypeProxy;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface Super {
   Class<?>[] constructorParameters() default {};

   boolean ignoreFinalizer() default true;

   Class<?> proxyType() default void.class;

   boolean serializableProxy() default false;

   Instantiation strategy() default Super.Instantiation.CONSTRUCTOR;

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<Super> {
      private static final Binder[] $VALUES;
      INSTANCE;

      private static final MethodDescription.InDefinedShape PROXY_TYPE;
      private static final MethodDescription.InDefinedShape STRATEGY;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(Super.class).getDeclaredMethods();
         STRATEGY = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("strategy"))).getOnly();
         PROXY_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("proxyType"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<Super> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         StringBuilder var7;
         if (!var3.getType().isPrimitive() && !var3.getType().isArray()) {
            TypeDescription var8 = Super.Binder.TypeLocator.ForType.of((TypeDescription)var1.getValue(PROXY_TYPE).resolve(TypeDescription.class)).resolve(var4.getInstrumentedType(), var3.getType());
            if (!var8.isFinal()) {
               return (MethodDelegationBinder.ParameterBinding)(!var2.isStatic() && var4.getInstrumentedType().isAssignableTo(var8) ? new MethodDelegationBinder.ParameterBinding.Anonymous(((Instantiation)((EnumerationDescription)var1.getValue(STRATEGY).resolve(EnumerationDescription.class)).load(Instantiation.class)).proxyFor(var8, var4, var1)) : MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE);
            } else {
               var7 = new StringBuilder();
               var7.append("Cannot extend final type as @Super proxy: ");
               var7.append(var8);
               throw new IllegalStateException(var7.toString());
            }
         } else {
            var7 = new StringBuilder();
            var7.append(var3);
            var7.append(" uses the @Super annotation on an invalid type");
            throw new IllegalStateException(var7.toString());
         }
      }

      public Class<Super> getHandledType() {
         return Super.class;
      }

      protected interface TypeLocator {
         TypeDescription resolve(TypeDescription var1, TypeDescription.Generic var2);

         public static enum ForInstrumentedType implements TypeLocator {
            private static final ForInstrumentedType[] $VALUES;
            INSTANCE;

            static {
               ForInstrumentedType var0 = new ForInstrumentedType("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForInstrumentedType[]{var0};
            }

            public TypeDescription resolve(TypeDescription var1, TypeDescription.Generic var2) {
               return var1;
            }
         }

         public static enum ForParameterType implements TypeLocator {
            private static final ForParameterType[] $VALUES;
            INSTANCE;

            static {
               ForParameterType var0 = new ForParameterType("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForParameterType[]{var0};
            }

            public TypeDescription resolve(TypeDescription var1, TypeDescription.Generic var2) {
               TypeDescription var3 = var2.asErasure();
               if (!var3.equals(var1)) {
                  var1 = var3;
               }

               return var1;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForType implements TypeLocator {
            private final TypeDescription typeDescription;

            protected ForType(TypeDescription var1) {
               this.typeDescription = var1;
            }

            protected static TypeLocator of(TypeDescription var0) {
               if (var0.represents(Void.TYPE)) {
                  return Super.Binder.TypeLocator.ForParameterType.INSTANCE;
               } else if (var0.represents(TargetType.class)) {
                  return Super.Binder.TypeLocator.ForInstrumentedType.INSTANCE;
               } else if (!var0.isPrimitive() && !var0.isArray()) {
                  return new ForType(var0);
               } else {
                  StringBuilder var1 = new StringBuilder();
                  var1.append("Cannot assign proxy to ");
                  var1.append(var0);
                  throw new IllegalStateException(var1.toString());
               }
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.typeDescription.equals(((ForType)var1).typeDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }

            public TypeDescription resolve(TypeDescription var1, TypeDescription.Generic var2) {
               if (this.typeDescription.isAssignableTo(var2.asErasure())) {
                  return this.typeDescription;
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Impossible to assign ");
                  var3.append(this.typeDescription);
                  var3.append(" to parameter of type ");
                  var3.append(var2);
                  throw new IllegalStateException(var3.toString());
               }
            }
         }
      }
   }

   public static enum Instantiation {
      private static final Instantiation[] $VALUES;
      CONSTRUCTOR;

      private static final MethodDescription.InDefinedShape CONSTRUCTOR_PARAMETERS;
      private static final MethodDescription.InDefinedShape IGNORE_FINALIZER;
      private static final MethodDescription.InDefinedShape SERIALIZABLE_PROXY;
      UNSAFE;

      static {
         Instantiation var0 = new Instantiation("CONSTRUCTOR", 0) {
            protected StackManipulation proxyFor(TypeDescription var1, Implementation.Target var2, AnnotationDescription.Loadable<Super> var3) {
               return new TypeProxy.ForSuperMethodByConstructor(var1, var2, Arrays.asList((Object[])var3.getValue(Super.Instantiation.CONSTRUCTOR_PARAMETERS).resolve(TypeDescription[].class)), (Boolean)var3.getValue(Super.Instantiation.IGNORE_FINALIZER).resolve(Boolean.class), (Boolean)var3.getValue(Super.Instantiation.SERIALIZABLE_PROXY).resolve(Boolean.class));
            }
         };
         CONSTRUCTOR = var0;
         Instantiation var1 = new Instantiation("UNSAFE", 1) {
            protected StackManipulation proxyFor(TypeDescription var1, Implementation.Target var2, AnnotationDescription.Loadable<Super> var3) {
               return new TypeProxy.ForSuperMethodByReflectionFactory(var1, var2, (Boolean)var3.getValue(Super.Instantiation.IGNORE_FINALIZER).resolve(Boolean.class), (Boolean)var3.getValue(Super.Instantiation.SERIALIZABLE_PROXY).resolve(Boolean.class));
            }
         };
         UNSAFE = var1;
         $VALUES = new Instantiation[]{var0, var1};
         MethodList var2 = TypeDescription.ForLoadedType.of(Super.class).getDeclaredMethods();
         IGNORE_FINALIZER = (MethodDescription.InDefinedShape)((MethodList)var2.filter(ElementMatchers.named("ignoreFinalizer"))).getOnly();
         SERIALIZABLE_PROXY = (MethodDescription.InDefinedShape)((MethodList)var2.filter(ElementMatchers.named("serializableProxy"))).getOnly();
         CONSTRUCTOR_PARAMETERS = (MethodDescription.InDefinedShape)((MethodList)var2.filter(ElementMatchers.named("constructorParameters"))).getOnly();
      }

      private Instantiation() {
      }

      // $FF: synthetic method
      Instantiation(Object var3) {
         this();
      }

      protected abstract StackManipulation proxyFor(TypeDescription var1, Implementation.Target var2, AnnotationDescription.Loadable<Super> var3);
   }
}
