package net.bytebuddy.implementation.auxiliary;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.ByteBuddy;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Ownership;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.TargetType;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodAccessorFactory;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.Throw;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class TypeProxy implements AuxiliaryType {
   public static final String INSTANCE_FIELD = "target";
   public static final String REFLECTION_METHOD = "make";
   private final boolean ignoreFinalizer;
   private final Implementation.Target implementationTarget;
   private final InvocationFactory invocationFactory;
   private final TypeDescription proxiedType;
   private final boolean serializableProxy;

   public TypeProxy(TypeDescription var1, Implementation.Target var2, InvocationFactory var3, boolean var4, boolean var5) {
      this.proxiedType = var1;
      this.implementationTarget = var2;
      this.invocationFactory = var3;
      this.ignoreFinalizer = var4;
      this.serializableProxy = var5;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         boolean var2 = this.ignoreFinalizer;
         TypeProxy var3 = (TypeProxy)var1;
         if (var2 != var3.ignoreFinalizer) {
            return false;
         } else if (this.serializableProxy != var3.serializableProxy) {
            return false;
         } else if (!this.proxiedType.equals(var3.proxiedType)) {
            return false;
         } else if (!this.implementationTarget.equals(var3.implementationTarget)) {
            return false;
         } else {
            return this.invocationFactory.equals(var3.invocationFactory);
         }
      }
   }

   public String getSuffix() {
      StringBuilder var4 = new StringBuilder();
      var4.append(RandomString.hashOf(this.proxiedType.hashCode()));
      boolean var1 = this.ignoreFinalizer;
      String var3 = "0";
      String var2;
      if (var1) {
         var2 = "I";
      } else {
         var2 = "0";
      }

      var4.append(var2);
      var2 = var3;
      if (this.serializableProxy) {
         var2 = "S";
      }

      var4.append(var2);
      return var4.toString();
   }

   public int hashCode() {
      return ((((this.getClass().hashCode() * 31 + this.proxiedType.hashCode()) * 31 + this.implementationTarget.hashCode()) * 31 + this.invocationFactory.hashCode()) * 31 + this.ignoreFinalizer) * 31 + this.serializableProxy;
   }

   public DynamicType make(String var1, ClassFileVersion var2, MethodAccessorFactory var3) {
      ByteBuddy var4 = (new ByteBuddy(var2)).with(TypeValidation.DISABLED);
      ElementMatcher.Junction var6;
      if (this.ignoreFinalizer) {
         var6 = ElementMatchers.isFinalizer();
      } else {
         var6 = ElementMatchers.none();
      }

      DynamicType.Builder var7 = var4.ignore(var6).subclass(this.proxiedType).name(var1).modifiers(DEFAULT_TYPE_MODIFIER);
      Class[] var5;
      if (this.serializableProxy) {
         var5 = new Class[]{Serializable.class};
      } else {
         var5 = new Class[0];
      }

      return var7.implement((Type[])var5).method(ElementMatchers.any()).intercept(new MethodCall(this, var3)).defineMethod("make", TargetType.class, new ModifierContributor.ForMethod[]{Ownership.STATIC}).intercept(TypeProxy.SilentConstruction.INSTANCE).make();
   }

   protected static enum AbstractMethodErrorThrow implements StackManipulation {
      private static final AbstractMethodErrorThrow[] $VALUES;
      INSTANCE;

      private final transient StackManipulation implementation;

      static {
         AbstractMethodErrorThrow var0 = new AbstractMethodErrorThrow("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new AbstractMethodErrorThrow[]{var0};
      }

      private AbstractMethodErrorThrow() {
         TypeDescription var4 = TypeDescription.ForLoadedType.of(AbstractMethodError.class);
         MethodDescription var3 = (MethodDescription)((MethodList)var4.getDeclaredMethods().filter(ElementMatchers.isConstructor().and(ElementMatchers.takesArguments(0)))).getOnly();
         this.implementation = new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(var4), Duplication.SINGLE, MethodInvocation.invoke(var3), Throw.INSTANCE});
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         return this.implementation.apply(var1, var2);
      }

      public boolean isValid() {
         return this.implementation.isValid();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForDefaultMethod extends StackManipulation.AbstractBase {
      private final Implementation.Target implementationTarget;
      private final TypeDescription proxiedType;
      private final boolean serializableProxy;

      public ForDefaultMethod(TypeDescription var1, Implementation.Target var2, boolean var3) {
         this.proxiedType = var1;
         this.implementationTarget = var2;
         this.serializableProxy = var3;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         TypeDescription var3 = var2.register(new TypeProxy(this.proxiedType, this.implementationTarget, TypeProxy.InvocationFactory.Default.DEFAULT_METHOD, true, this.serializableProxy));
         return (new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(var3), Duplication.SINGLE, MethodInvocation.invoke((MethodDescription.InDefinedShape)((MethodList)var3.getDeclaredMethods().filter(ElementMatchers.isConstructor())).getOnly()), Duplication.SINGLE, MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)((FieldList)var3.getDeclaredFields().filter(ElementMatchers.named("target"))).getOnly()).write()})).apply(var1, var2);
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
            ForDefaultMethod var3 = (ForDefaultMethod)var1;
            if (var2 != var3.serializableProxy) {
               return false;
            } else if (!this.proxiedType.equals(var3.proxiedType)) {
               return false;
            } else {
               return this.implementationTarget.equals(var3.implementationTarget);
            }
         }
      }

      public int hashCode() {
         return ((this.getClass().hashCode() * 31 + this.proxiedType.hashCode()) * 31 + this.implementationTarget.hashCode()) * 31 + this.serializableProxy;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForSuperMethodByConstructor extends StackManipulation.AbstractBase {
      private final List<TypeDescription> constructorParameters;
      private final boolean ignoreFinalizer;
      private final Implementation.Target implementationTarget;
      private final TypeDescription proxiedType;
      private final boolean serializableProxy;

      public ForSuperMethodByConstructor(TypeDescription var1, Implementation.Target var2, List<TypeDescription> var3, boolean var4, boolean var5) {
         this.proxiedType = var1;
         this.implementationTarget = var2;
         this.constructorParameters = var3;
         this.ignoreFinalizer = var4;
         this.serializableProxy = var5;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         TypeDescription var6 = var2.register(new TypeProxy(this.proxiedType, this.implementationTarget, TypeProxy.InvocationFactory.Default.SUPER_METHOD, this.ignoreFinalizer, this.serializableProxy));
         StackManipulation[] var4 = new StackManipulation[this.constructorParameters.size()];
         Iterator var5 = this.constructorParameters.iterator();

         for(int var3 = 0; var5.hasNext(); ++var3) {
            var4[var3] = DefaultValue.of((TypeDescription)var5.next());
         }

         return (new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(var6), Duplication.SINGLE, new StackManipulation.Compound(var4), MethodInvocation.invoke((MethodDescription.InDefinedShape)((MethodList)var6.getDeclaredMethods().filter(ElementMatchers.isConstructor().and(ElementMatchers.takesArguments((Iterable)this.constructorParameters)))).getOnly()), Duplication.SINGLE, MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)((FieldList)var6.getDeclaredFields().filter(ElementMatchers.named("target"))).getOnly()).write()})).apply(var1, var2);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            boolean var2 = this.ignoreFinalizer;
            ForSuperMethodByConstructor var3 = (ForSuperMethodByConstructor)var1;
            if (var2 != var3.ignoreFinalizer) {
               return false;
            } else if (this.serializableProxy != var3.serializableProxy) {
               return false;
            } else if (!this.proxiedType.equals(var3.proxiedType)) {
               return false;
            } else if (!this.implementationTarget.equals(var3.implementationTarget)) {
               return false;
            } else {
               return this.constructorParameters.equals(var3.constructorParameters);
            }
         }
      }

      public int hashCode() {
         return ((((this.getClass().hashCode() * 31 + this.proxiedType.hashCode()) * 31 + this.implementationTarget.hashCode()) * 31 + this.constructorParameters.hashCode()) * 31 + this.ignoreFinalizer) * 31 + this.serializableProxy;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class ForSuperMethodByReflectionFactory extends StackManipulation.AbstractBase {
      private final boolean ignoreFinalizer;
      private final Implementation.Target implementationTarget;
      private final TypeDescription proxiedType;
      private final boolean serializableProxy;

      public ForSuperMethodByReflectionFactory(TypeDescription var1, Implementation.Target var2, boolean var3, boolean var4) {
         this.proxiedType = var1;
         this.implementationTarget = var2;
         this.ignoreFinalizer = var3;
         this.serializableProxy = var4;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         TypeDescription var3 = var2.register(new TypeProxy(this.proxiedType, this.implementationTarget, TypeProxy.InvocationFactory.Default.SUPER_METHOD, this.ignoreFinalizer, this.serializableProxy));
         return (new StackManipulation.Compound(new StackManipulation[]{MethodInvocation.invoke((MethodDescription.InDefinedShape)((MethodList)var3.getDeclaredMethods().filter(ElementMatchers.named("make").and(ElementMatchers.takesArguments(0)))).getOnly()), Duplication.SINGLE, MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)((FieldList)var3.getDeclaredFields().filter(ElementMatchers.named("target"))).getOnly()).write()})).apply(var1, var2);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            boolean var2 = this.ignoreFinalizer;
            ForSuperMethodByReflectionFactory var3 = (ForSuperMethodByReflectionFactory)var1;
            if (var2 != var3.ignoreFinalizer) {
               return false;
            } else if (this.serializableProxy != var3.serializableProxy) {
               return false;
            } else if (!this.proxiedType.equals(var3.proxiedType)) {
               return false;
            } else {
               return this.implementationTarget.equals(var3.implementationTarget);
            }
         }
      }

      public int hashCode() {
         return (((this.getClass().hashCode() * 31 + this.proxiedType.hashCode()) * 31 + this.implementationTarget.hashCode()) * 31 + this.ignoreFinalizer) * 31 + this.serializableProxy;
      }
   }

   public interface InvocationFactory {
      Implementation.SpecialMethodInvocation invoke(Implementation.Target var1, TypeDescription var2, MethodDescription var3);

      public static enum Default implements InvocationFactory {
         private static final Default[] $VALUES;
         DEFAULT_METHOD,
         SUPER_METHOD;

         static {
            Default var0 = new Default("SUPER_METHOD", 0) {
               public Implementation.SpecialMethodInvocation invoke(Implementation.Target var1, TypeDescription var2, MethodDescription var3) {
                  return var1.invokeDominant(var3.asSignatureToken());
               }
            };
            SUPER_METHOD = var0;
            Default var1 = new Default("DEFAULT_METHOD", 1) {
               public Implementation.SpecialMethodInvocation invoke(Implementation.Target var1, TypeDescription var2, MethodDescription var3) {
                  return var1.invokeDefault(var3.asSignatureToken(), var2);
               }
            };
            DEFAULT_METHOD = var1;
            $VALUES = new Default[]{var0, var1};
         }

         private Default() {
         }

         // $FF: synthetic method
         Default(Object var3) {
            this();
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance(
      includeSyntheticFields = true
   )
   protected class MethodCall implements Implementation {
      private final MethodAccessorFactory methodAccessorFactory;
      final TypeProxy this$0;

      protected MethodCall(TypeProxy var1, MethodAccessorFactory var2) {
         this.this$0 = var1;
         this.methodAccessorFactory = var2;
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new Appender(this, var1.getInstrumentedType());
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            MethodAccessorFactory var2 = this.methodAccessorFactory;
            MethodCall var3 = (MethodCall)var1;
            if (!var2.equals(var3.methodAccessorFactory)) {
               return false;
            } else {
               return this.this$0.equals(var3.this$0);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.methodAccessorFactory.hashCode()) * 31 + this.this$0.hashCode();
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1.withField(new FieldDescription.Token("target", 65, this.this$0.implementationTarget.getInstrumentedType().asGenericType()));
      }

      @HashCodeAndEqualsPlugin.Enhance(
         includeSyntheticFields = true
      )
      protected class Appender implements ByteCodeAppender {
         private final StackManipulation fieldLoadingInstruction;
         final MethodCall this$1;

         protected Appender(MethodCall var1, TypeDescription var2) {
            this.this$1 = var1;
            this.fieldLoadingInstruction = FieldAccess.forField((FieldDescription.InDefinedShape)((FieldList)var2.getDeclaredFields().filter(ElementMatchers.named("target"))).getOnly()).read();
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            Implementation.SpecialMethodInvocation var4 = this.this$1.this$0.invocationFactory.invoke(this.this$1.this$0.implementationTarget, this.this$1.this$0.proxiedType, var3);
            Object var5;
            if (var4.isValid()) {
               var5 = new AccessorMethodInvocation(this, var3, var4);
            } else {
               var5 = TypeProxy.AbstractMethodErrorThrow.INSTANCE;
            }

            return new ByteCodeAppender.Size(((StackManipulation)var5).apply(var1, var2).getMaximalSize(), var3.getStackSize());
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               StackManipulation var2 = this.fieldLoadingInstruction;
               Appender var3 = (Appender)var1;
               if (!var2.equals(var3.fieldLoadingInstruction)) {
                  return false;
               } else {
                  return this.this$1.equals(var3.this$1);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.fieldLoadingInstruction.hashCode()) * 31 + this.this$1.hashCode();
         }

         @HashCodeAndEqualsPlugin.Enhance(
            includeSyntheticFields = true
         )
         protected class AccessorMethodInvocation implements StackManipulation {
            private final MethodDescription instrumentedMethod;
            private final Implementation.SpecialMethodInvocation specialMethodInvocation;
            final Appender this$2;

            protected AccessorMethodInvocation(Appender var1, MethodDescription var2, Implementation.SpecialMethodInvocation var3) {
               this.this$2 = var1;
               this.instrumentedMethod = var2;
               this.specialMethodInvocation = var3;
            }

            public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
               MethodDescription.InDefinedShape var3 = this.this$2.this$1.methodAccessorFactory.registerAccessorFor(this.specialMethodInvocation, MethodAccessorFactory.AccessType.DEFAULT);
               return (new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), this.this$2.fieldLoadingInstruction, MethodVariableAccess.allArgumentsOf(this.instrumentedMethod).asBridgeOf(var3), MethodInvocation.invoke(var3), MethodReturn.of(this.instrumentedMethod.getReturnType())})).apply(var1, var2);
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  MethodDescription var2 = this.instrumentedMethod;
                  AccessorMethodInvocation var3 = (AccessorMethodInvocation)var1;
                  if (!var2.equals(var3.instrumentedMethod)) {
                     return false;
                  } else if (!this.specialMethodInvocation.equals(var3.specialMethodInvocation)) {
                     return false;
                  } else {
                     return this.this$2.equals(var3.this$2);
                  }
               }
            }

            public int hashCode() {
               return ((this.getClass().hashCode() * 31 + this.instrumentedMethod.hashCode()) * 31 + this.specialMethodInvocation.hashCode()) * 31 + this.this$2.hashCode();
            }

            public boolean isValid() {
               return this.specialMethodInvocation.isValid();
            }
         }
      }
   }

   protected static enum SilentConstruction implements Implementation {
      private static final SilentConstruction[] $VALUES;
      INSTANCE;

      static {
         SilentConstruction var0 = new SilentConstruction("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new SilentConstruction[]{var0};
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new Appender(var1.getInstrumentedType());
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Appender implements ByteCodeAppender {
         public static final String GET_DECLARED_CONSTRUCTOR_METHOD_DESCRIPTOR = "([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;";
         public static final String GET_DECLARED_CONSTRUCTOR_METHOD_NAME = "getDeclaredConstructor";
         public static final String GET_REFLECTION_FACTORY_METHOD_DESCRIPTOR = "()Lsun/reflect/ReflectionFactory;";
         public static final String GET_REFLECTION_FACTORY_METHOD_NAME = "getReflectionFactory";
         public static final String JAVA_LANG_CLASS_INTERNAL_NAME = "java/lang/Class";
         public static final String JAVA_LANG_CONSTRUCTOR_INTERNAL_NAME = "java/lang/reflect/Constructor";
         public static final String JAVA_LANG_OBJECT_DESCRIPTOR = "Ljava/lang/Object;";
         public static final String JAVA_LANG_OBJECT_INTERNAL_NAME = "java/lang/Object";
         public static final String NEW_CONSTRUCTOR_FOR_SERIALIZATION_METHOD_DESCRIPTOR = "(Ljava/lang/Class;Ljava/lang/reflect/Constructor;)Ljava/lang/reflect/Constructor;";
         public static final String NEW_CONSTRUCTOR_FOR_SERIALIZATION_METHOD_NAME = "newConstructorForSerialization";
         public static final String NEW_INSTANCE_METHOD_DESCRIPTOR = "([Ljava/lang/Object;)Ljava/lang/Object;";
         public static final String NEW_INSTANCE_METHOD_NAME = "newInstance";
         public static final String REFLECTION_FACTORY_INTERNAL_NAME = "sun/reflect/ReflectionFactory";
         private final TypeDescription instrumentedType;

         private Appender(TypeDescription var1) {
            this.instrumentedType = var1;
         }

         // $FF: synthetic method
         Appender(TypeDescription var1, Object var2) {
            this(var1);
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            var1.visitMethodInsn(184, "sun/reflect/ReflectionFactory", "getReflectionFactory", "()Lsun/reflect/ReflectionFactory;", false);
            var1.visitLdcInsn(net.bytebuddy.jar.asm.Type.getType(this.instrumentedType.getDescriptor()));
            var1.visitLdcInsn(net.bytebuddy.jar.asm.Type.getType("Ljava/lang/Object;"));
            var1.visitInsn(3);
            var1.visitTypeInsn(189, "java/lang/Class");
            var1.visitMethodInsn(182, "java/lang/Class", "getDeclaredConstructor", "([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;", false);
            var1.visitMethodInsn(182, "sun/reflect/ReflectionFactory", "newConstructorForSerialization", "(Ljava/lang/Class;Ljava/lang/reflect/Constructor;)Ljava/lang/reflect/Constructor;", false);
            var1.visitInsn(3);
            var1.visitTypeInsn(189, "java/lang/Object");
            var1.visitMethodInsn(182, "java/lang/reflect/Constructor", "newInstance", "([Ljava/lang/Object;)Ljava/lang/Object;", false);
            var1.visitTypeInsn(192, this.instrumentedType.getInternalName());
            var1.visitInsn(176);
            return new ByteCodeAppender.Size(4, 0);
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.instrumentedType.equals(((Appender)var1).instrumentedType);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
         }
      }
   }
}
