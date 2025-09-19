package net.bytebuddy.implementation.bind.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;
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

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface SuperCallHandle {
   boolean fallbackToDefault() default true;

   boolean nullIfImpossible() default false;

   public static enum Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<SuperCallHandle> {
      private static final Binder[] $VALUES;
      private static final MethodDescription.InDefinedShape FALLBACK_TO_DEFAULT;
      INSTANCE;

      private static final MethodDescription.InDefinedShape NULL_IF_IMPOSSIBLE;

      static {
         Binder var0 = new Binder("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new Binder[]{var0};
         MethodList var1 = TypeDescription.ForLoadedType.of(SuperCallHandle.class).getDeclaredMethods();
         FALLBACK_TO_DEFAULT = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("fallbackToDefault"))).getOnly();
         NULL_IF_IMPOSSIBLE = (MethodDescription.InDefinedShape)((MethodList)var1.filter(ElementMatchers.named("nullIfImpossible"))).getOnly();
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<SuperCallHandle> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         if (!var3.getType().asErasure().isAssignableFrom(JavaType.METHOD_HANDLE.getTypeStub())) {
            StringBuilder var14 = new StringBuilder();
            var14.append("A method handle for a super method invocation cannot be assigned to ");
            var14.append(var3);
            throw new IllegalStateException(var14.toString());
         } else {
            Object var9;
            if (var2.isConstructor()) {
               if ((Boolean)var1.getValue(NULL_IF_IMPOSSIBLE).resolve(Boolean.class)) {
                  var9 = new MethodDelegationBinder.ParameterBinding.Anonymous(NullConstant.INSTANCE);
               } else {
                  var9 = MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
               }

               return (MethodDelegationBinder.ParameterBinding)var9;
            } else {
               Implementation.SpecialMethodInvocation var11;
               if ((Boolean)var1.getValue(FALLBACK_TO_DEFAULT).resolve(Boolean.class)) {
                  var11 = var4.invokeDominant(var2.asSignatureToken());
               } else {
                  var11 = var4.invokeSuper(var2.asSignatureToken());
               }

               Implementation.SpecialMethodInvocation var12 = var11.withCheckedCompatibilityTo(var2.asTypeToken());
               if (var12.isValid()) {
                  byte var7;
                  if (var2.isStatic()) {
                     var7 = 0;
                  } else {
                     var7 = 2;
                  }

                  ArrayList var13 = new ArrayList(var7 + 1 + var2.getParameters().size() * 3);
                  var13.add(var12.toMethodHandle().toStackManipulation());
                  if (!var2.isStatic()) {
                     var13.add(MethodVariableAccess.loadThis());
                     var13.add(MethodInvocation.invoke((MethodDescription.InDefinedShape)(new MethodDescription.Latent(JavaType.METHOD_HANDLE.getTypeStub(), new MethodDescription.Token("bindTo", 1, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), new TypeList.Generic.Explicit(new TypeDefinition[]{TypeDefinition.Sort.describe(Object.class)}))))));
                  }

                  if (!var2.getParameters().isEmpty()) {
                     ArrayList var15 = new ArrayList(var2.getParameters().size());

                     for(Iterator var10 = var2.getParameters().iterator(); var10.hasNext(); var15.add(var9)) {
                        ParameterDescription var8 = (ParameterDescription)var10.next();
                        if (var8.getType().isPrimitive()) {
                           var9 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.load(var8), var5.assign(var8.getType(), var8.getType().asErasure().asBoxed().asGenericType(), var6)});
                        } else {
                           var9 = MethodVariableAccess.load(var8);
                        }
                     }

                     var13.add(IntegerConstant.forValue(0));
                     var13.add(ArrayFactory.forType(TypeDescription.ForLoadedType.of(Object.class).asGenericType()).withValues(var15));
                     var13.add(MethodInvocation.invoke((MethodDescription.InDefinedShape)(new MethodDescription.Latent(JavaType.METHOD_HANDLES.getTypeStub(), new MethodDescription.Token("insertArguments", 9, JavaType.METHOD_HANDLE.getTypeStub().asGenericType(), new TypeList.Generic.Explicit(new TypeDefinition[]{JavaType.METHOD_HANDLE.getTypeStub(), TypeDefinition.Sort.describe(Integer.TYPE), TypeDefinition.Sort.describe(Object[].class)}))))));
                  }

                  var9 = new StackManipulation.Compound(var13);
               } else {
                  if (!(Boolean)var1.getValue(NULL_IF_IMPOSSIBLE).resolve(Boolean.class)) {
                     return MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
                  }

                  var9 = NullConstant.INSTANCE;
               }

               return new MethodDelegationBinder.ParameterBinding.Anonymous((StackManipulation)var9);
            }
         }
      }

      public Class<SuperCallHandle> getHandledType() {
         return SuperCallHandle.class;
      }
   }
}
