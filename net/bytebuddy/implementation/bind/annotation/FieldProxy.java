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
import net.bytebuddy.implementation.ExceptionMethod;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodAccessorFactory;
import net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import net.bytebuddy.implementation.bind.MethodDelegationBinder;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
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
public @interface FieldProxy {
   Class<?> declaringType() default void.class;

   boolean serializableProxy() default false;

   String value() default "";

   @HashCodeAndEqualsPlugin.Enhance
   public static class Binder extends TargetMethodAnnotationDrivenBinder.ParameterBinder.ForFieldBinding<FieldProxy> {
      private static final MethodDescription.InDefinedShape DECLARING_TYPE;
      private static final MethodDescription.InDefinedShape FIELD_NAME;
      private static final MethodDescription.InDefinedShape SERIALIZABLE_PROXY;
      private final FieldResolver.Factory fieldResolverFactory;

      static {
         MethodList var0 = TypeDescription.ForLoadedType.of(FieldProxy.class).getDeclaredMethods();
         DECLARING_TYPE = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("declaringType"))).getOnly();
         FIELD_NAME = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("value"))).getOnly();
         SERIALIZABLE_PROXY = (MethodDescription.InDefinedShape)((MethodList)var0.filter(ElementMatchers.named("serializableProxy"))).getOnly();
      }

      protected Binder(MethodDescription.InDefinedShape var1, MethodDescription.InDefinedShape var2) {
         this(new FieldResolver.Factory.Simplex(var1, var2));
      }

      protected Binder(TypeDescription var1, MethodDescription.InDefinedShape var2, MethodDescription.InDefinedShape var3) {
         this(new FieldResolver.Factory.Duplex(var1, var2, var3));
      }

      protected Binder(FieldResolver.Factory var1) {
         this.fieldResolverFactory = var1;
      }

      public static TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldProxy> install(Class<?> var0) {
         return install(TypeDescription.ForLoadedType.of(var0));
      }

      public static TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldProxy> install(Class<?> var0, Class<?> var1) {
         return install(TypeDescription.ForLoadedType.of(var0), TypeDescription.ForLoadedType.of(var1));
      }

      public static TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldProxy> install(TypeDescription var0) {
         StringBuilder var1;
         if (var0.isInterface()) {
            if (var0.getInterfaces().isEmpty()) {
               if (var0.isPublic()) {
                  MethodList var2 = (MethodList)var0.getDeclaredMethods().filter(ElementMatchers.isAbstract());
                  if (var2.size() == 2) {
                     MethodList var3 = (MethodList)var2.filter(ElementMatchers.isGetter(Object.class));
                     if (var3.size() == 1) {
                        var2 = (MethodList)var2.filter(ElementMatchers.isSetter(Object.class));
                        if (var2.size() == 1) {
                           return new Binder(var0, (MethodDescription.InDefinedShape)var3.getOnly(), (MethodDescription.InDefinedShape)var2.getOnly());
                        } else {
                           var1 = new StringBuilder();
                           var1.append(var0);
                           var1.append(" does not declare a setter with an Object type");
                           throw new IllegalArgumentException(var1.toString());
                        }
                     } else {
                        var1 = new StringBuilder();
                        var1.append(var0);
                        var1.append(" does not declare a getter with an Object type");
                        throw new IllegalArgumentException(var1.toString());
                     }
                  } else {
                     var1 = new StringBuilder();
                     var1.append(var0);
                     var1.append(" does not declare exactly two non-abstract methods");
                     throw new IllegalArgumentException(var1.toString());
                  }
               } else {
                  var1 = new StringBuilder();
                  var1.append(var0);
                  var1.append(" is not public");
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

      public static TargetMethodAnnotationDrivenBinder.ParameterBinder<FieldProxy> install(TypeDescription var0, TypeDescription var1) {
         MethodDescription.InDefinedShape var2 = onlyMethod(var0);
         StringBuilder var4;
         if (var2.getReturnType().asErasure().represents(Object.class)) {
            if (var2.getParameters().size() == 0) {
               MethodDescription.InDefinedShape var5 = onlyMethod(var1);
               StringBuilder var3;
               if (var5.getReturnType().asErasure().represents(Void.TYPE)) {
                  if (var5.getParameters().size() == 1 && ((ParameterDescription.InDefinedShape)var5.getParameters().get(0)).getType().asErasure().represents(Object.class)) {
                     return new Binder(var2, var5);
                  } else {
                     var3 = new StringBuilder();
                     var3.append(var5);
                     var3.append(" must declare a single Object-typed parameters");
                     throw new IllegalArgumentException(var3.toString());
                  }
               } else {
                  var3 = new StringBuilder();
                  var3.append(var5);
                  var3.append(" must return void");
                  throw new IllegalArgumentException(var3.toString());
               }
            } else {
               var4 = new StringBuilder();
               var4.append(var2);
               var4.append(" must not declare parameters");
               throw new IllegalArgumentException(var4.toString());
            }
         } else {
            var4 = new StringBuilder();
            var4.append(var2);
            var4.append(" must take a single Object-typed parameter");
            throw new IllegalArgumentException(var4.toString());
         }
      }

      private static MethodDescription.InDefinedShape onlyMethod(TypeDescription var0) {
         StringBuilder var1;
         if (var0.isInterface()) {
            if (var0.getInterfaces().isEmpty()) {
               if (var0.isPublic()) {
                  MethodList var2 = (MethodList)var0.getDeclaredMethods().filter(ElementMatchers.isAbstract());
                  if (var2.size() == 1) {
                     return (MethodDescription.InDefinedShape)var2.getOnly();
                  } else {
                     var1 = new StringBuilder();
                     var1.append(var0);
                     var1.append(" must declare exactly one abstract method");
                     throw new IllegalArgumentException(var1.toString());
                  }
               } else {
                  var1 = new StringBuilder();
                  var1.append(var0);
                  var1.append(" is not public");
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

      protected MethodDelegationBinder.ParameterBinding<?> bind(FieldDescription var1, AnnotationDescription.Loadable<FieldProxy> var2, MethodDescription var3, ParameterDescription var4, Implementation.Target var5, Assigner var6) {
         FieldResolver var7 = this.fieldResolverFactory.resolve(var4.getType().asErasure(), var1);
         return (MethodDelegationBinder.ParameterBinding)(var7.isResolved() ? new MethodDelegationBinder.ParameterBinding.Anonymous(new AccessorProxy(var1, var5.getInstrumentedType(), var7, var6, (Boolean)var2.getValue(SERIALIZABLE_PROXY).resolve(Boolean.class))) : MethodDelegationBinder.ParameterBinding.Illegal.INSTANCE);
      }

      protected TypeDescription declaringType(AnnotationDescription.Loadable<FieldProxy> var1) {
         return (TypeDescription)var1.getValue(DECLARING_TYPE).resolve(TypeDescription.class);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.fieldResolverFactory.equals(((Binder)var1).fieldResolverFactory);
         }
      }

      protected String fieldName(AnnotationDescription.Loadable<FieldProxy> var1) {
         return (String)var1.getValue(FIELD_NAME).resolve(String.class);
      }

      public Class<FieldProxy> getHandledType() {
         return FieldProxy.class;
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.fieldResolverFactory.hashCode();
      }

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected static class AccessorProxy extends StackManipulation.AbstractBase implements AuxiliaryType {
         protected static final String FIELD_NAME = "instance";
         private final Assigner assigner;
         private final FieldDescription fieldDescription;
         private final FieldResolver fieldResolver;
         private final TypeDescription instrumentedType;
         private final boolean serializableProxy;

         protected AccessorProxy(FieldDescription var1, TypeDescription var2, FieldResolver var3, Assigner var4, boolean var5) {
            this.fieldDescription = var1;
            this.instrumentedType = var2;
            this.fieldResolver = var3;
            this.assigner = var4;
            this.serializableProxy = var5;
         }

         public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
            TypeDescription var4 = var2.register(this);
            StackManipulation var5 = TypeCreation.of(var4);
            Duplication var6 = Duplication.SINGLE;
            Object var3;
            if (this.fieldDescription.isStatic()) {
               var3 = StackManipulation.Trivial.INSTANCE;
            } else {
               var3 = MethodVariableAccess.loadThis();
            }

            return (new StackManipulation.Compound(new StackManipulation[]{var5, var6, (StackManipulation)var3, MethodInvocation.invoke((MethodDescription.InDefinedShape)((MethodList)var4.getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly())})).apply(var1, var2);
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
               AccessorProxy var3 = (AccessorProxy)var1;
               if (var2 != var3.serializableProxy) {
                  return false;
               } else if (!this.fieldDescription.equals(var3.fieldDescription)) {
                  return false;
               } else if (!this.instrumentedType.equals(var3.instrumentedType)) {
                  return false;
               } else if (!this.fieldResolver.equals(var3.fieldResolver)) {
                  return false;
               } else {
                  return this.assigner.equals(var3.assigner);
               }
            }
         }

         public String getSuffix() {
            StringBuilder var2 = new StringBuilder();
            var2.append(RandomString.hashOf(this.fieldDescription.hashCode()));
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
            return ((((this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.instrumentedType.hashCode()) * 31 + this.fieldResolver.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.serializableProxy;
         }

         public DynamicType make(String var1, ClassFileVersion var2, MethodAccessorFactory var3) {
            FieldResolver var4 = this.fieldResolver;
            DynamicType.Builder var6 = (new ByteBuddy(var2)).with(TypeValidation.DISABLED).subclass(this.fieldResolver.getProxyType(), ConstructorStrategy.Default.NO_CONSTRUCTORS).name(var1).modifiers(DEFAULT_TYPE_MODIFIER);
            Class[] var5;
            if (this.serializableProxy) {
               var5 = new Class[]{Serializable.class};
            } else {
               var5 = new Class[0];
            }

            DynamicType.Builder.MethodDefinition.ParameterDefinition.Initial var8 = var6.implement((Type[])var5).defineConstructor(new ModifierContributor.ForMethod[0]);
            List var7;
            if (this.fieldDescription.isStatic()) {
               var7 = Collections.emptyList();
            } else {
               var7 = Collections.singletonList(this.instrumentedType);
            }

            DynamicType.Builder.MethodDefinition.ExceptionDefinition var9 = var8.withParameters((Collection)var7);
            Object var10;
            if (this.fieldDescription.isStatic()) {
               var10 = FieldProxy.Binder.StaticFieldConstructor.INSTANCE;
            } else {
               var10 = new InstanceFieldConstructor(this.instrumentedType);
            }

            return var4.apply(var9.intercept((Implementation)var10), this.fieldDescription, this.assigner, var3).make();
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class FieldGetter implements Implementation {
         private final Assigner assigner;
         private final FieldDescription fieldDescription;
         private final MethodAccessorFactory methodAccessorFactory;

         protected FieldGetter(FieldDescription var1, Assigner var2, MethodAccessorFactory var3) {
            this.fieldDescription = var1;
            this.assigner = var2;
            this.methodAccessorFactory = var3;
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
               FieldDescription var2 = this.fieldDescription;
               FieldGetter var3 = (FieldGetter)var1;
               if (!var2.equals(var3.fieldDescription)) {
                  return false;
               } else if (!this.assigner.equals(var3.assigner)) {
                  return false;
               } else {
                  return this.methodAccessorFactory.equals(var3.methodAccessorFactory);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.methodAccessorFactory.hashCode();
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }

         @HashCodeAndEqualsPlugin.Enhance(
            includeSyntheticFields = true
         )
         protected class Appender implements ByteCodeAppender {
            final FieldGetter this$0;
            private final TypeDescription typeDescription;

            protected Appender(FieldGetter var1, Implementation.Target var2) {
               this.this$0 = var1;
               this.typeDescription = var2.getInstrumentedType();
            }

            public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
               MethodDescription.InDefinedShape var5 = this.this$0.methodAccessorFactory.registerGetterFor(this.this$0.fieldDescription, MethodAccessorFactory.AccessType.DEFAULT);
               Object var4;
               if (this.this$0.fieldDescription.isStatic()) {
                  var4 = StackManipulation.Trivial.INSTANCE;
               } else {
                  var4 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)((FieldList)this.typeDescription.getDeclaredFields().filter(ElementMatchers.named("instance"))).getOnly()).read()});
               }

               return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var4, MethodInvocation.invoke((MethodDescription)var5), this.this$0.assigner.assign(var5.getReturnType(), var3.getReturnType(), Assigner.Typing.DYNAMIC), MethodReturn.of(var3.getReturnType().asErasure())})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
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

      protected interface FieldResolver {
         DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, FieldDescription var2, Assigner var3, MethodAccessorFactory var4);

         TypeDescription getProxyType();

         boolean isResolved();

         public interface Factory {
            FieldResolver resolve(TypeDescription var1, FieldDescription var2);

            @HashCodeAndEqualsPlugin.Enhance
            public static class Duplex implements Factory {
               private final MethodDescription.InDefinedShape getterMethod;
               private final TypeDescription proxyType;
               private final MethodDescription.InDefinedShape setterMethod;

               protected Duplex(TypeDescription var1, MethodDescription.InDefinedShape var2, MethodDescription.InDefinedShape var3) {
                  this.proxyType = var1;
                  this.getterMethod = var2;
                  this.setterMethod = var3;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     TypeDescription var2 = this.proxyType;
                     Duplex var3 = (Duplex)var1;
                     if (!var2.equals(var3.proxyType)) {
                        return false;
                     } else if (!this.getterMethod.equals(var3.getterMethod)) {
                        return false;
                     } else {
                        return this.setterMethod.equals(var3.setterMethod);
                     }
                  }
               }

               public int hashCode() {
                  return ((this.getClass().hashCode() * 31 + this.proxyType.hashCode()) * 31 + this.getterMethod.hashCode()) * 31 + this.setterMethod.hashCode();
               }

               public FieldResolver resolve(TypeDescription var1, FieldDescription var2) {
                  if (var1.equals(this.proxyType)) {
                     return new ForGetterSetterPair(this.proxyType, this.getterMethod, this.setterMethod);
                  } else {
                     throw new IllegalStateException("Cannot use @FieldProxy on a non-installed type");
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class Simplex implements Factory {
               private final MethodDescription.InDefinedShape getterMethod;
               private final MethodDescription.InDefinedShape setterMethod;

               protected Simplex(MethodDescription.InDefinedShape var1, MethodDescription.InDefinedShape var2) {
                  this.getterMethod = var1;
                  this.setterMethod = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     MethodDescription.InDefinedShape var2 = this.getterMethod;
                     Simplex var3 = (Simplex)var1;
                     if (!var2.equals(var3.getterMethod)) {
                        return false;
                     } else {
                        return this.setterMethod.equals(var3.setterMethod);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.getterMethod.hashCode()) * 31 + this.setterMethod.hashCode();
               }

               public FieldResolver resolve(TypeDescription var1, FieldDescription var2) {
                  if (var1.equals(this.getterMethod.getDeclaringType())) {
                     return new ForGetter(this.getterMethod);
                  } else if (var1.equals(this.setterMethod.getDeclaringType())) {
                     Object var3;
                     if (var2.isFinal()) {
                        var3 = FieldProxy.Binder.FieldResolver.Unresolved.INSTANCE;
                     } else {
                        var3 = new ForSetter(this.setterMethod);
                     }

                     return (FieldResolver)var3;
                  } else {
                     throw new IllegalStateException("Cannot use @FieldProxy on a non-installed type");
                  }
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForGetter implements FieldResolver {
            private final MethodDescription.InDefinedShape getterMethod;

            protected ForGetter(MethodDescription.InDefinedShape var1) {
               this.getterMethod = var1;
            }

            public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, FieldDescription var2, Assigner var3, MethodAccessorFactory var4) {
               return var1.method(ElementMatchers.definedMethod(ElementMatchers.is(this.getterMethod))).intercept(new FieldGetter(var2, var3, var4));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.getterMethod.equals(((ForGetter)var1).getterMethod);
               }
            }

            public TypeDescription getProxyType() {
               return this.getterMethod.getDeclaringType();
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.getterMethod.hashCode();
            }

            public boolean isResolved() {
               return true;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForGetterSetterPair implements FieldResolver {
            private final MethodDescription.InDefinedShape getterMethod;
            private final TypeDescription proxyType;
            private final MethodDescription.InDefinedShape setterMethod;

            protected ForGetterSetterPair(TypeDescription var1, MethodDescription.InDefinedShape var2, MethodDescription.InDefinedShape var3) {
               this.proxyType = var1;
               this.getterMethod = var2;
               this.setterMethod = var3;
            }

            public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, FieldDescription var2, Assigner var3, MethodAccessorFactory var4) {
               DynamicType.Builder.MethodDefinition.ImplementationDefinition var5 = var1.method(ElementMatchers.is(this.getterMethod)).intercept(new FieldGetter(var2, var3, var4)).method(ElementMatchers.is(this.setterMethod));
               Object var7;
               if (var2.isFinal()) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Cannot set final field ");
                  var6.append(var2);
                  var7 = ExceptionMethod.throwing(UnsupportedOperationException.class, var6.toString());
               } else {
                  var7 = new FieldSetter(var2, var3, var4);
               }

               return var5.intercept((Implementation)var7);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  TypeDescription var2 = this.proxyType;
                  ForGetterSetterPair var3 = (ForGetterSetterPair)var1;
                  if (!var2.equals(var3.proxyType)) {
                     return false;
                  } else if (!this.getterMethod.equals(var3.getterMethod)) {
                     return false;
                  } else {
                     return this.setterMethod.equals(var3.setterMethod);
                  }
               }
            }

            public TypeDescription getProxyType() {
               return this.proxyType;
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.proxyType.hashCode()) * 31 + this.getterMethod.hashCode()) * 31 + this.setterMethod.hashCode();
            }

            public boolean isResolved() {
               return true;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForSetter implements FieldResolver {
            private final MethodDescription.InDefinedShape setterMethod;

            protected ForSetter(MethodDescription.InDefinedShape var1) {
               this.setterMethod = var1;
            }

            public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, FieldDescription var2, Assigner var3, MethodAccessorFactory var4) {
               return var1.method(ElementMatchers.is(this.setterMethod)).intercept(new FieldSetter(var2, var3, var4));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.setterMethod.equals(((ForSetter)var1).setterMethod);
               }
            }

            public TypeDescription getProxyType() {
               return this.setterMethod.getDeclaringType();
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.setterMethod.hashCode();
            }

            public boolean isResolved() {
               return true;
            }
         }

         public static enum Unresolved implements FieldResolver {
            private static final Unresolved[] $VALUES;
            INSTANCE;

            static {
               Unresolved var0 = new Unresolved("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Unresolved[]{var0};
            }

            public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, FieldDescription var2, Assigner var3, MethodAccessorFactory var4) {
               throw new IllegalStateException("Cannot apply unresolved field resolver");
            }

            public TypeDescription getProxyType() {
               throw new IllegalStateException("Cannot read type for unresolved field resolver");
            }

            public boolean isResolved() {
               return false;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class FieldSetter implements Implementation {
         private final Assigner assigner;
         private final FieldDescription fieldDescription;
         private final MethodAccessorFactory methodAccessorFactory;

         protected FieldSetter(FieldDescription var1, Assigner var2, MethodAccessorFactory var3) {
            this.fieldDescription = var1;
            this.assigner = var2;
            this.methodAccessorFactory = var3;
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
               FieldDescription var2 = this.fieldDescription;
               FieldSetter var3 = (FieldSetter)var1;
               if (!var2.equals(var3.fieldDescription)) {
                  return false;
               } else if (!this.assigner.equals(var3.assigner)) {
                  return false;
               } else {
                  return this.methodAccessorFactory.equals(var3.methodAccessorFactory);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.methodAccessorFactory.hashCode();
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }

         @HashCodeAndEqualsPlugin.Enhance(
            includeSyntheticFields = true
         )
         protected class Appender implements ByteCodeAppender {
            final FieldSetter this$0;
            private final TypeDescription typeDescription;

            protected Appender(FieldSetter var1, Implementation.Target var2) {
               this.this$0 = var1;
               this.typeDescription = var2.getInstrumentedType();
            }

            public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
               TypeDescription.Generic var5 = ((ParameterDescription)var3.getParameters().get(0)).getType();
               MethodDescription.InDefinedShape var6 = this.this$0.methodAccessorFactory.registerSetterFor(this.this$0.fieldDescription, MethodAccessorFactory.AccessType.DEFAULT);
               Object var4;
               if (this.this$0.fieldDescription.isStatic()) {
                  var4 = StackManipulation.Trivial.INSTANCE;
               } else {
                  var4 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)((FieldList)this.typeDescription.getDeclaredFields().filter(ElementMatchers.named("instance"))).getOnly()).read()});
               }

               return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var4, MethodVariableAccess.of(var5).loadFrom(1), this.this$0.assigner.assign(var5, ((ParameterDescription)var6.getParameters().get(0)).getType(), Assigner.Typing.DYNAMIC), MethodInvocation.invoke((MethodDescription)var6), MethodReturn.VOID})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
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
            return var1.withField(new FieldDescription.Token("instance", 18, this.instrumentedType.asGenericType()));
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Appender implements ByteCodeAppender {
            private final FieldDescription fieldDescription;

            protected Appender(Implementation.Target var1) {
               this.fieldDescription = (FieldDescription)((FieldList)var1.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.named("instance"))).getOnly();
            }

            public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
               return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), MethodInvocation.invoke(FieldProxy.Binder.StaticFieldConstructor.INSTANCE.objectTypeDefaultConstructor), MethodVariableAccess.allArgumentsOf((MethodDescription)var3.asDefined()).prependThisReference(), FieldAccess.forField(this.fieldDescription).write(), MethodReturn.VOID})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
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
