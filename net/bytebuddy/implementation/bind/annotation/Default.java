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
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.auxiliary.TypeProxy;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface Default {
   Class<?> proxyType() default void.class;

   boolean serializableProxy() default false;

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<Default> {
      private static final Binder[] $VALUES;
      INSTANCE;

      private static final MethodDescription.InDefinedShape PROXY_TYPE;
      private static final MethodDescription.InDefinedShape SERIALIZABLE_PROXY;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(Default.class).getDeclaredMethods();
         SERIALIZABLE_PROXY = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("serializableProxy"))).getOnly();
         PROXY_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("proxyType"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<Default> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         TypeDescription var7 = Default.Binder.TypeLocator.ForType.of((TypeDescription)var1.getValue(PROXY_TYPE).resolve(TypeDescription.class)).resolve(var3.getType());
         if (var7.isInterface()) {
            return (MethodDelegationBinder.ParameterBinding)(!var2.isStatic() && var4.getInstrumentedType().getInterfaces().asErasures().contains(var7) ? new MethodDelegationBinder.ParameterBinding.Anonymous(new TypeProxy.ForDefaultMethod(var7, var4, (Boolean)var1.getValue(SERIALIZABLE_PROXY).resolve(Boolean.class))) : MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE);
         } else {
            StringBuilder var8 = new StringBuilder();
            var8.append(var3);
            var8.append(" uses the @Default annotation on an invalid type");
            throw new IllegalStateException(var8.toString());
         }
      }

      public Class<Default> getHandledType() {
         return Default.class;
      }

      protected interface TypeLocator {
         TypeDescription resolve(TypeDescription.Generic var1);

         public static enum ForParameterType implements TypeLocator {
            private static final ForParameterType[] $VALUES;
            INSTANCE;

            static {
               ForParameterType var0 = new ForParameterType("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForParameterType[]{var0};
            }

            public TypeDescription resolve(TypeDescription.Generic var1) {
               return var1.asErasure();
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
                  return Default.Binder.TypeLocator.ForParameterType.INSTANCE;
               } else if (var0.isInterface()) {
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

            public TypeDescription resolve(TypeDescription.Generic var1) {
               if (this.typeDescription.isAssignableTo(var1.asErasure())) {
                  return this.typeDescription;
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Impossible to assign ");
                  var2.append(this.typeDescription);
                  var2.append(" to parameter of type ");
                  var2.append(var1);
                  throw new IllegalStateException(var2.toString());
               }
            }
         }
      }
   }
}
