package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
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
import net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.nullability.MaybeNull;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface DefaultCallHandle {
   boolean nullIfImpossible() default false;

   Class<?> targetType() default void.class;

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<DefaultCallHandle> {
      private static final Binder[] $VALUES;
      INSTANCE;

      private static final MethodDescription.InDefinedShape NULL_IF_IMPOSSIBLE;
      private static final MethodDescription.InDefinedShape TARGET_TYPE;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(DefaultCallHandle.class).getDeclaredMethods();
         TARGET_TYPE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("targetType"))).getOnly();
         NULL_IF_IMPOSSIBLE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("nullIfImpossible"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<DefaultCallHandle> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         if (!var3.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
            StringBuilder var13 = new StringBuilder();
            var13.append("Cannot assign MethodHandle type to ");
            var13.append(var3);
            throw new IllegalStateException(var13.toString());
         } else {
            Object var8;
            if (var2.isConstructor()) {
               if ((Boolean)var1.getValue(NULL_IF_IMPOSSIBLE).resolve(Boolean.class)) {
                  var8 = new MethodDelegationBinder.ParameterBinding.Anonymous(NullConstant.INSTANCE);
               } else {
                  var8 = MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
               }

               return (MethodDelegationBinder.ParameterBinding)var8;
            } else {
               TypeDescription var10 = (TypeDescription)var1.getValue(TARGET_TYPE).resolve(TypeDescription.class);
               Object var11;
               if (var10.represents(Void.TYPE)) {
                  var11 = DefaultCallHandle.Binder.DefaultMethodLocator.Implicit.INSTANCE;
               } else {
                  var11 = new DefaultMethodLocator.Explicit(var10);
               }

               Implementation.SpecialMethodInvocation var12 = ((DefaultMethodLocator)var11).resolve(var4, var2).withCheckedCompatibilityTo(var2.asTypeToken());
               if (var12.isValid()) {
                  ArrayList var14 = new ArrayList(var2.getParameters().size() * 3 + 3);
                  var14.add(var12.toMethodHandle().toStackManipulation());
                  var14.add(MethodVariableAccess.loadThis());
                  var14.add(MethodInvocation.invoke((MethodDescription.InDefinedShape)(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), new TypeList.Generic.Explicit(new TypeDefinition[]{TypeDefinition.Sort.describe(Object.class)}))))));
                  if (!var2.getParameters().isEmpty()) {
                     ArrayList var15 = new ArrayList(var2.getParameters().size());

                     for(Iterator var9 = var2.getParameters().iterator(); var9.hasNext(); var15.add(var8)) {
                        ParameterDescription var7 = (ParameterDescription)var9.next();
                        if (var7.getType().isPrimitive()) {
                           var8 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.load(var7), var5.assign(var7.getType(), var7.getType().asErasure().asBoxed().asGenericType(), var6)});
                        } else {
                           var8 = MethodVariableAccess.load(var7);
                        }
                     }

                     var14.add(IntegerConstant.forValue(0));
                     var14.add(ArrayFactory.forType(TypeDescription.ForLoadedType.of(Object.class).asGenericType()).withValues(var15));
                     var14.add(MethodInvocation.invoke((MethodDescription.InDefinedShape)(new MethodDescription.Latent(JavaType.METHOD_HANDLES.getTypeStub(), new MethodDescription.Token("insertArguments", 9, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), new TypeList.Generic.Explicit(new TypeDefinition[]{JavaType.METHOD_HANDLE.getTypeStub(), TypeDefinition.Sort.describe(Integer.TYPE), TypeDefinition.Sort.describe(Object[].class)}))))));
                  }

                  var8 = new StackManipulation.Compound(var14);
               } else {
                  if (!(Boolean)var1.getValue(NULL_IF_IMPOSSIBLE).resolve(Boolean.class)) {
                     return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
                  }

                  var8 = NullConstant.INSTANCE;
               }

               return new MethodDelegationBinder.ParameterBinding.Anonymous((StackManipulation)var8);
            }
         }
      }

      public Class<DefaultCallHandle> getHandledType() {
         return DefaultCallHandle.class;
      }

      protected interface DefaultMethodLocator {
         Implementation.SpecialMethodInvocation resolve(Implementation.Target var1, MethodDescription var2);

         @HashCodeAndEqualsPlugin.Enhance
         public static class Explicit implements DefaultMethodLocator {
            private final TypeDescription typeDescription;

            public Explicit(TypeDescription var1) {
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
                  return this.typeDescription.equals(((Explicit)var1).typeDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }

            public Implementation.SpecialMethodInvocation resolve(Implementation.Target var1, MethodDescription var2) {
               if (this.typeDescription.isInterface()) {
                  return var1.invokeDefault(var2.asSignatureToken(), this.typeDescription);
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append(var2);
                  var3.append(" method carries default method call parameter on non-interface type");
                  throw new IllegalStateException(var3.toString());
               }
            }
         }

         public static enum Implicit implements DefaultMethodLocator {
            private static final Implicit[] $VALUES;
            INSTANCE;

            static {
               Implicit var0 = new Implicit("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Implicit[]{var0};
            }

            public Implementation.SpecialMethodInvocation resolve(Implementation.Target var1, MethodDescription var2) {
               return var1.invokeDefault(var2.asSignatureToken());
            }
         }
      }
   }
}
