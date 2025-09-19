package net.bytebuddy.implementation.bind.annotation;

import java.io.Serializable;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodAccessorFactory;
import net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.collection.ArrayAccess;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.PARAMETER})
public @interface Morph {
   boolean defaultMethod() default false;

   Class<?> defaultTarget() default void.class;

   boolean serializableProxy() default false;

   @HashCodeAndEqualsPlugin.Enhance
   public static class Binder implements TargetMethodAnnotationDrivenBinder.ParameterBinder<Morph> {
      private static final MethodDescription.InDefinedShape DEFAULT_METHOD;
      private static final MethodDescription.InDefinedShape DEFAULT_TARGET;
      private static final MethodDescription.InDefinedShape SERIALIZABLE_PROXY;
      private final MethodDescription forwardingMethod;

      static {
         MethodList var0 = TypeDescription.ForLoadedType.of(Morph.class).getDeclaredMethods();
         SERIALIZABLE_PROXY = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("serializableProxy"))).getOnly();
         DEFAULT_METHOD = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("defaultMethod"))).getOnly();
         DEFAULT_TARGET = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("defaultTarget"))).getOnly();
      }

      protected Binder(MethodDescription var1) {
         this.forwardingMethod = var1;
      }

      public static TargetMethodAnnotationDrivenBinder.ParameterBinder<Morph> install(Class<?> var0) {
         return install(TypeDescription.ForLoadedType.of(var0));
      }

      public static TargetMethodAnnotationDrivenBinder.ParameterBinder<Morph> install(TypeDescription var0) {
         return new Binder(onlyMethod(var0));
      }

      private static MethodDescription onlyMethod(TypeDescription var0) {
         StringBuilder var1;
         if (var0.isInterface()) {
            if (var0.getInterfaces().isEmpty()) {
               if (var0.isPublic()) {
                  MethodList var3 = (MethodList)var0.getDeclaredMethods().filter(ElementMatchers.isAbstract());
                  if (var3.size() == 1) {
                     MethodDescription var2 = (MethodDescription)var3.getOnly();
                     if (var2.getReturnType().asErasure().represents(Object.class)) {
                        if (var2.getParameters().size() == 1 && ((ParameterDescription)var2.getParameters().get(0)).getType().asErasure().represents(Object[].class)) {
                           return var2;
                        } else {
                           var1 = new StringBuilder();
                           var1.append(var2);
                           var1.append(" does not take a single argument of type Object[]");
                           throw new IllegalArgumentException(var1.toString());
                        }
                     } else {
                        var1 = new StringBuilder();
                        var1.append(var2);
                        var1.append(" does not return an Object-type");
                        throw new IllegalArgumentException(var1.toString());
                     }
                  } else {
                     var1 = new StringBuilder();
                     var1.append(var0);
                     var1.append(" must declare exactly one abstract method");
                     throw new IllegalArgumentException(var1.toString());
                  }
               } else {
                  var1 = new StringBuilder();
                  var1.append(var0);
                  var1.append(" is mot public");
                  throw new IllegalArgumentException(var1.toString());
               }
            } else {
               var1 = new StringBuilder();
               var1.append(var0);
               var1.append(" must not extend other interfaces");
               throw new IllegalArgumentException(var1.toString());
            }
         } else {
            var1 = new StringBuilder();
            var1.append(var0);
            var1.append(" is not an interface");
            throw new IllegalArgumentException(var1.toString());
         }
      }

      public MethodDelegationBinder.ParameterBinding<?> bind(AnnotationDescription.Loadable<Morph> var1, MethodDescription var2, ParameterDescription var3, Implementation.Target var4, Assigner var5, Assigner.Typing var6) {
         if (!var3.getType().asErasure().equals(this.forwardingMethod.getDeclaringType())) {
            StringBuilder var8 = new StringBuilder();
            var8.append("Illegal use of @Morph for ");
            var8.append(var3);
            var8.append(" which was installed for ");
            var8.append(this.forwardingMethod.getDeclaringType());
            throw new IllegalStateException(var8.toString());
         } else {
            TypeDescription var10 = (TypeDescription)var1.getValue(DEFAULT_TARGET).resolve(TypeDescription.class);
            Implementation.SpecialMethodInvocation var9;
            if (var10.represents(Void.TYPE) && !(Boolean)var1.getValue(DEFAULT_METHOD).resolve(Boolean.class)) {
               var9 = var4.invokeSuper(var2.asSignatureToken()).withCheckedCompatibilityTo(var2.asTypeToken());
            } else {
               Object var11;
               if (var10.represents(Void.TYPE)) {
                  var11 = Morph.Binder.DefaultMethodLocator.Implicit.INSTANCE;
               } else {
                  var11 = new DefaultMethodLocator.Explicit(var10);
               }

               var9 = ((DefaultMethodLocator)var11).resolve(var4, var2);
            }

            Object var7;
            if (var9.isValid()) {
               var7 = new MethodDelegationBinder.ParameterBinding.Anonymous(new RedirectionProxy(this.forwardingMethod.getDeclaringType().asErasure(), var4.getInstrumentedType(), var9, var5, (Boolean)var1.getValue(SERIALIZABLE_PROXY).resolve(Boolean.class)));
            } else {
               var7 = MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE;
            }

            return (MethodDelegationBinder.ParameterBinding)var7;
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
            return this.forwardingMethod.equals(((Binder)var1).forwardingMethod);
         }
      }

      public Class<Morph> getHandledType() {
         return Morph.class;
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.forwardingMethod.hashCode();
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
                  return var1.invokeDefault(var2.asSignatureToken(), this.typeDescription).withCheckedCompatibilityTo(var2.asTypeToken());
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
               return var1.invokeDefault(var2.asSignatureToken()).withCheckedCompatibilityTo(var2.asTypeToken());
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class RedirectionProxy extends StackManipulation.AbstractBase implements AuxiliaryType {
         protected static final String FIELD_NAME = "target";
         private final Assigner assigner;
         private final TypeDescription instrumentedType;
         private final TypeDescription morphingType;
         private final boolean serializableProxy;
         private final Implementation.SpecialMethodInvocation specialMethodInvocation;

         protected RedirectionProxy(TypeDescription var1, TypeDescription var2, Implementation.SpecialMethodInvocation var3, Assigner var4, boolean var5) {
            this.morphingType = var1;
            this.instrumentedType = var2;
            this.specialMethodInvocation = var3;
            this.assigner = var4;
            this.serializableProxy = var5;
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            TypeDescription var4 = var2.register(this);
            StackManipulation var6 = TypeCreation.of(var4);
            Duplication var5 = Duplication.SINGLE;
            Object var3;
            if (this.specialMethodInvocation.getMethodDescription().isStatic()) {
               var3 = StackManipulation.Trivial.INSTANCE;
            } else {
               var3 = MethodVariableAccess.loadThis();
            }

            return (new StackManipulation.Compound(new StackManipulation[]{var6, var5, (StackManipulation)var3, MethodInvocation.invoke((MethodDescription.InDefinedShape)((MethodList)var4.getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly())})).apply(var1, var2);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               boolean var2 = this.serializableProxy;
               RedirectionProxy var3 = (RedirectionProxy)var1;
               if (var2 != var3.serializableProxy) {
                  return false;
               } else if (!this.morphingType.equals(var3.morphingType)) {
                  return false;
               } else if (!this.instrumentedType.equals(var3.instrumentedType)) {
                  return false;
               } else if (!this.specialMethodInvocation.equals(var3.specialMethodInvocation)) {
                  return false;
               } else {
                  return this.assigner.equals(var3.assigner);
               }
            }
         }

         public String getSuffix() {
            StringBuilder var2 = new StringBuilder();
            var2.append(RandomString.hashOf(this.morphingType.hashCode()));
            String var1;
            if (this.serializableProxy) {
               var1 = "S";
            } else {
               var1 = "0";
            }

            var2.append(var1);
            return var2.toString();
         }

         public int hashCode() {
            return ((((this.getClass().hashCode() * 31 + this.morphingType.hashCode()) * 31 + this.instrumentedType.hashCode()) * 31 + this.specialMethodInvocation.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.serializableProxy;
         }

         public DynamicType make(String var1, ClassFileVersion var2, MethodAccessorFactory var3) {
            DynamicType.Builder var5 = (new ByteBuddy(var2)).with(TypeValidation.DISABLED).subclass(this.morphingType, ConstructorStrategy.Default.NO_CONSTRUCTORS).name(var1).modifiers(DEFAULT_TYPE_MODIFIER);
            Class[] var4;
            if (this.serializableProxy) {
               var4 = new Class[]{Serializable.class};
            } else {
               var4 = new Class[0];
            }

            DynamicType.Builder.MethodDefinition.ParameterDefinition.Initial var7 = var5.implement((Type[])var4).defineConstructor(new ModifierContributor.ForMethod[0]);
            List var6;
            if (this.specialMethodInvocation.getMethodDescription().isStatic()) {
               var6 = Collections.emptyList();
            } else {
               var6 = Collections.singletonList(this.instrumentedType);
            }

            DynamicType.Builder.MethodDefinition.ExceptionDefinition var8 = var7.withParameters((Collection)var6);
            Object var9;
            if (this.specialMethodInvocation.getMethodDescription().isStatic()) {
               var9 = Morph.Binder.RedirectionProxy.StaticFieldConstructor.INSTANCE;
            } else {
               var9 = new InstanceFieldConstructor(this.instrumentedType);
            }

            return var8.intercept((Implementation)var9).method(ElementMatchers.isAbstract().and(ElementMatchers.isDeclaredBy(this.morphingType))).intercept(new MethodCall(var3.registerAccessorFor(this.specialMethodInvocation, MethodAccessorFactory.AccessType.DEFAULT), this.assigner)).make();
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class InstanceFieldConstructor implements Implementation {
            private final TypeDescription instrumentedType;

            protected InstanceFieldConstructor(TypeDescription var1) {
               this.instrumentedType = var1;
            }

            public ByteCodeAppender appender(Implementation.Target var1) {
               return new Appender(var1);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.instrumentedType.equals(((InstanceFieldConstructor)var1).instrumentedType);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1.withField(new FieldDescription.Token("target", 18, this.instrumentedType.asGenericType()));
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class Appender implements ByteCodeAppender {
               private final FieldDescription fieldDescription;

               protected Appender(Implementation.Target var1) {
                  this.fieldDescription = (FieldDescription)((FieldList)var1.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.named("target"))).getOnly();
               }

               public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
                  return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), MethodInvocation.invoke(Morph.Binder.RedirectionProxy.StaticFieldConstructor.INSTANCE.objectTypeDefaultConstructor), MethodVariableAccess.allArgumentsOf(var3).prependThisReference(), FieldAccess.forField(this.fieldDescription).write(), MethodReturn.VOID})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.fieldDescription.equals(((Appender)var1).fieldDescription);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class MethodCall implements Implementation {
            private final MethodDescription accessorMethod;
            private final Assigner assigner;

            protected MethodCall(MethodDescription var1, Assigner var2) {
               this.accessorMethod = var1;
               this.assigner = var2;
            }

            public ByteCodeAppender appender(Implementation.Target var1) {
               return new Appender(this, var1);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  MethodDescription var2 = this.accessorMethod;
                  MethodCall var3 = (MethodCall)var1;
                  if (!var2.equals(var3.accessorMethod)) {
                     return false;
                  } else {
                     return this.assigner.equals(var3.assigner);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.accessorMethod.hashCode()) * 31 + this.assigner.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class Appender implements ByteCodeAppender {
               final MethodCall this$0;
               private final TypeDescription typeDescription;

               protected Appender(MethodCall var1, Implementation.Target var2) {
                  this.this$0 = var1;
                  this.typeDescription = var2.getInstrumentedType();
               }

               public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
                  StackManipulation var5 = MethodVariableAccess.REFERENCE.loadFrom(1);
                  StackManipulation[] var6 = new StackManipulation[this.this$0.accessorMethod.getParameters().size()];
                  Iterator var7 = this.this$0.accessorMethod.getParameters().asTypeList().iterator();

                  for(int var4 = 0; var7.hasNext(); ++var4) {
                     TypeDescription.Generic var8 = (TypeDescription.Generic)var7.next();
                     var6[var4] = new StackManipulation.Compound(new StackManipulation[]{var5, IntegerConstant.forValue(var4), ArrayAccess.REFERENCE.load(), this.this$0.assigner.assign(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), var8, Assigner.Typing.DYNAMIC)});
                  }

                  Object var9;
                  if (this.this$0.accessorMethod.isStatic()) {
                     var9 = StackManipulation.Trivial.INSTANCE;
                  } else {
                     var9 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)((FieldList)this.typeDescription.getDeclaredFields().filter(ElementMatchers.named("target"))).getOnly()).read()});
                  }

                  return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var9, new StackManipulation.Compound(var6), MethodInvocation.invoke(this.this$0.accessorMethod), this.this$0.assigner.assign(this.this$0.accessorMethod.getReturnType(), var3.getReturnType(), Assigner.Typing.DYNAMIC), MethodReturn.REFERENCE})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     TypeDescription var2 = this.typeDescription;
                     Appender var3 = (Appender)var1;
                     if (!var2.equals(var3.typeDescription)) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.this$0.hashCode();
               }
            }
         }

         protected static enum StaticFieldConstructor implements Implementation {
            private static final StaticFieldConstructor[] $VALUES;
            INSTANCE;

            private final MethodDescription objectTypeDefaultConstructor = (MethodDescription)((MethodList)TypeDescription.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly();

            static {
               StaticFieldConstructor var0 = new StaticFieldConstructor("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new StaticFieldConstructor[]{var0};
            }

            public ByteCodeAppender appender(Implementation.Target var1) {
               return new ByteCodeAppender.Simple(new StackManipulation[]{MethodVariableAccess.loadThis(), MethodInvocation.invoke(this.objectTypeDefaultConstructor), MethodReturn.VOID});
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }
         }
      }
   }
}
