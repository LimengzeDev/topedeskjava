package net.bytebuddy.implementation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.method.ParameterList;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.scaffold.FieldLocator;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.Removal;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.collection.ArrayAccess;
import net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.ConstantValue;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class MethodCall implements Implementation.Composable {
   protected final List<ArgumentLoader.Factory> argumentLoaders;
   protected final Assigner assigner;
   protected final MethodInvoker.Factory methodInvoker;
   protected final MethodLocator.Factory methodLocator;
   protected final TargetHandler.Factory targetHandler;
   protected final TerminationHandler.Factory terminationHandler;
   protected final Assigner.Typing typing;

   protected MethodCall(MethodLocator.Factory var1, TargetHandler.Factory var2, List<ArgumentLoader.Factory> var3, MethodInvoker.Factory var4, TerminationHandler.Factory var5, Assigner var6, Assigner.Typing var7) {
      this.methodLocator = var1;
      this.targetHandler = var2;
      this.argumentLoaders = var3;
      this.methodInvoker = var4;
      this.terminationHandler = var5;
      this.assigner = var6;
      this.typing = var7;
   }

   public static Implementation.Composable call(Callable<?> var0) {
      try {
         Implementation.Composable var2 = invoke(Callable.class.getMethod("call")).on((Object)var0, (Class)Callable.class).withAssigner(Assigner.DEFAULT, Assigner.Typing.DYNAMIC);
         return var2;
      } catch (NoSuchMethodException var1) {
         throw new IllegalStateException("Could not locate Callable::call method", var1);
      }
   }

   public static MethodCall construct(Constructor<?> var0) {
      return construct((MethodDescription)(new MethodDescription.ForLoadedConstructor(var0)));
   }

   public static MethodCall construct(MethodDescription var0) {
      if (var0.isConstructor()) {
         return new MethodCall(new MethodLocator.ForExplicitMethod(var0), MethodCall.TargetHandler.ForConstructingInvocation.Factory.INSTANCE, Collections.emptyList(), MethodCall.MethodInvoker.ForContextualInvocation.Factory.INSTANCE, MethodCall.TerminationHandler.Simple.RETURNING, Assigner.DEFAULT, Assigner.Typing.STATIC);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Not a constructor: ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public static WithoutSpecifiedTarget invoke(Constructor<?> var0) {
      return invoke((MethodDescription)(new MethodDescription.ForLoadedConstructor(var0)));
   }

   public static WithoutSpecifiedTarget invoke(Method var0) {
      return invoke((MethodDescription)(new MethodDescription.ForLoadedMethod(var0)));
   }

   public static WithoutSpecifiedTarget invoke(MethodDescription var0) {
      return invoke((MethodLocator.Factory)(new MethodLocator.ForExplicitMethod(var0)));
   }

   public static WithoutSpecifiedTarget invoke(MethodLocator.Factory var0) {
      return new WithoutSpecifiedTarget(var0);
   }

   public static WithoutSpecifiedTarget invoke(ElementMatcher<? super MethodDescription> var0) {
      return invoke(var0, MethodGraph.Compiler.DEFAULT);
   }

   public static WithoutSpecifiedTarget invoke(ElementMatcher<? super MethodDescription> var0, MethodGraph.Compiler var1) {
      return invoke((MethodLocator.Factory)(new MethodLocator.ForElementMatcher.Factory(var0, var1)));
   }

   public static WithoutSpecifiedTarget invokeSelf() {
      return new WithoutSpecifiedTarget(MethodCall.MethodLocator.ForInstrumentedMethod.INSTANCE);
   }

   public static MethodCall invokeSuper() {
      return invokeSelf().onSuper();
   }

   public static Implementation.Composable run(Runnable var0) {
      try {
         Implementation.Composable var2 = invoke(Runnable.class.getMethod("run")).on((Object)var0, (Class)Runnable.class).withAssigner(Assigner.DEFAULT, Assigner.Typing.DYNAMIC);
         return var2;
      } catch (NoSuchMethodException var1) {
         throw new IllegalStateException("Could not locate Runnable::run method", var1);
      }
   }

   public Implementation.Composable andThen(Implementation.Composable var1) {
      return new Implementation.Compound.Composable(new MethodCall(this.methodLocator, this.targetHandler, this.argumentLoaders, this.methodInvoker, MethodCall.TerminationHandler.Simple.DROPPING, this.assigner, this.typing), var1);
   }

   public Implementation andThen(Implementation var1) {
      return new Implementation.Compound(new Implementation[]{new MethodCall(this.methodLocator, this.targetHandler, this.argumentLoaders, this.methodInvoker, MethodCall.TerminationHandler.Simple.DROPPING, this.assigner, this.typing), var1});
   }

   public ByteCodeAppender appender(Implementation.Target var1) {
      return new Appender(this, var1, this.terminationHandler.make(var1.getInstrumentedType()));
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         Assigner.Typing var2 = this.typing;
         MethodCall var3 = (MethodCall)var1;
         if (!var2.equals(var3.typing)) {
            return false;
         } else if (!this.methodLocator.equals(var3.methodLocator)) {
            return false;
         } else if (!this.targetHandler.equals(var3.targetHandler)) {
            return false;
         } else if (!this.argumentLoaders.equals(var3.argumentLoaders)) {
            return false;
         } else if (!this.methodInvoker.equals(var3.methodInvoker)) {
            return false;
         } else if (!this.terminationHandler.equals(var3.terminationHandler)) {
            return false;
         } else {
            return this.assigner.equals(var3.assigner);
         }
      }
   }

   public int hashCode() {
      return ((((((this.getClass().hashCode() * 31 + this.methodLocator.hashCode()) * 31 + this.targetHandler.hashCode()) * 31 + this.argumentLoaders.hashCode()) * 31 + this.methodInvoker.hashCode()) * 31 + this.terminationHandler.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
   }

   public InstrumentedType prepare(InstrumentedType var1) {
      for(Iterator var2 = this.argumentLoaders.iterator(); var2.hasNext(); var1 = ((InstrumentedType.Prepareable)var2.next()).prepare(var1)) {
      }

      return this.targetHandler.prepare(var1);
   }

   public FieldSetting setsField(Field var1) {
      return this.setsField((FieldDescription)(new FieldDescription.ForLoadedField(var1)));
   }

   public FieldSetting setsField(FieldDescription var1) {
      return new FieldSetting(new MethodCall(this.methodLocator, this.targetHandler, this.argumentLoaders, this.methodInvoker, new TerminationHandler.FieldSetting.Explicit(var1), this.assigner, this.typing));
   }

   public FieldSetting setsField(ElementMatcher<? super FieldDescription> var1) {
      return new FieldSetting(new MethodCall(this.methodLocator, this.targetHandler, this.argumentLoaders, this.methodInvoker, new TerminationHandler.FieldSetting.Implicit(var1), this.assigner, this.typing));
   }

   public MethodCall with(List<? extends ArgumentLoader.Factory> var1) {
      return new MethodCall(this.methodLocator, this.targetHandler, CompoundList.of(this.argumentLoaders, var1), this.methodInvoker, this.terminationHandler, this.assigner, this.typing);
   }

   public MethodCall with(StackManipulation var1, Type var2) {
      return this.with(var1, (TypeDefinition)TypeDefinition.Sort.describe(var2));
   }

   public MethodCall with(StackManipulation var1, TypeDefinition var2) {
      return this.with(new ArgumentLoader.ForStackManipulation(var1, var2));
   }

   public MethodCall with(Object... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(MethodCall.ArgumentLoader.ForStackManipulation.of(var1[var2]));
      }

      return this.with((List)var4);
   }

   public MethodCall with(EnumerationDescription... var1) {
      ArrayList var5 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         EnumerationDescription var4 = var1[var2];
         var5.add(new ArgumentLoader.ForStackManipulation(FieldAccess.forEnumeration(var4), var4.getEnumerationType()));
      }

      return this.with((List)var5);
   }

   public MethodCall with(TypeDescription... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new ArgumentLoader.ForStackManipulation(ClassConstant.of(var1[var2]), Class.class));
      }

      return this.with((List)var4);
   }

   public MethodCall with(ArgumentLoader.Factory... var1) {
      return this.with(Arrays.asList(var1));
   }

   public MethodCall with(ConstantValue... var1) {
      ArrayList var5 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         ConstantValue var4 = var1[var2];
         var5.add(new ArgumentLoader.ForStackManipulation(var4.toStackManipulation(), var4.getTypeDescription()));
      }

      return this.with((List)var5);
   }

   public MethodCall with(JavaConstant... var1) {
      return this.with((ConstantValue[])var1);
   }

   public MethodCall withAllArguments() {
      return this.with(MethodCall.ArgumentLoader.ForMethodParameter.OfInstrumentedMethod.INSTANCE);
   }

   public MethodCall withArgument(int... var1) {
      ArrayList var5 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         int var4 = var1[var2];
         if (var4 < 0) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Negative index: ");
            var6.append(var4);
            throw new IllegalArgumentException(var6.toString());
         }

         var5.add(new ArgumentLoader.ForMethodParameter.Factory(var4));
      }

      return this.with((List)var5);
   }

   public MethodCall withArgumentArray() {
      return this.with(MethodCall.ArgumentLoader.ForMethodParameterArray.ForInstrumentedMethod.INSTANCE);
   }

   public MethodCall withArgumentArrayElements(int var1) {
      if (var1 >= 0) {
         return this.with(new ArgumentLoader.ForMethodParameterArrayElement.OfInvokedMethod(var1));
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("A parameter index cannot be negative: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public MethodCall withArgumentArrayElements(int var1, int var2) {
      return this.withArgumentArrayElements(var1, 0, var2);
   }

   public MethodCall withArgumentArrayElements(int var1, int var2, int var3) {
      StringBuilder var6;
      if (var1 < 0) {
         var6 = new StringBuilder();
         var6.append("A parameter index cannot be negative: ");
         var6.append(var1);
         throw new IllegalArgumentException(var6.toString());
      } else if (var2 < 0) {
         var6 = new StringBuilder();
         var6.append("An array index cannot be negative: ");
         var6.append(var2);
         throw new IllegalArgumentException(var6.toString());
      } else if (var3 == 0) {
         return this;
      } else if (var3 < 0) {
         var6 = new StringBuilder();
         var6.append("Size cannot be negative: ");
         var6.append(var3);
         throw new IllegalArgumentException(var6.toString());
      } else {
         ArrayList var5 = new ArrayList(var3);

         for(int var4 = 0; var4 < var3; ++var4) {
            var5.add(new ArgumentLoader.ForMethodParameterArrayElement.OfParameter(var1, var2 + var4));
         }

         return this.with((List)var5);
      }
   }

   public Implementation.Composable withAssigner(Assigner var1, Assigner.Typing var2) {
      return new MethodCall(this.methodLocator, this.targetHandler, this.argumentLoaders, this.methodInvoker, this.terminationHandler, var1, var2);
   }

   public MethodCall withField(FieldLocator.Factory var1, String... var2) {
      ArrayList var5 = new ArrayList(var2.length);
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         var5.add(new ArgumentLoader.ForField.Factory(var2[var3], var1));
      }

      return this.with((List)var5);
   }

   public MethodCall withField(String... var1) {
      return this.withField(FieldLocator.ForClassHierarchy.Factory.INSTANCE, var1);
   }

   public MethodCall withMethodCall(MethodCall var1) {
      return this.with(new ArgumentLoader.ForMethodCall.Factory(var1));
   }

   public MethodCall withOwnType() {
      return this.with(MethodCall.ArgumentLoader.ForInstrumentedType.Factory.INSTANCE);
   }

   public MethodCall withReference(Object... var1) {
      ArrayList var5 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         Object var4 = var1[var2];
         if (var4 == null) {
            var4 = MethodCall.ArgumentLoader.ForNullConstant.INSTANCE;
         } else {
            var4 = new ArgumentLoader.ForInstance.Factory(var4);
         }

         var5.add(var4);
      }

      return this.with((List)var5);
   }

   public MethodCall withThis() {
      return this.with(MethodCall.ArgumentLoader.ForThisReference.Factory.INSTANCE);
   }

   @HashCodeAndEqualsPlugin.Enhance(
      includeSyntheticFields = true
   )
   protected class Appender implements ByteCodeAppender {
      private final List<ArgumentLoader.ArgumentProvider> argumentProviders;
      private final Implementation.Target implementationTarget;
      private final MethodInvoker methodInvoker;
      private final MethodLocator methodLocator;
      private final TargetHandler targetHandler;
      private final TerminationHandler terminationHandler;
      final MethodCall this$0;

      protected Appender(MethodCall var1, Implementation.Target var2, TerminationHandler var3) {
         this.this$0 = var1;
         this.implementationTarget = var2;
         this.methodLocator = var1.methodLocator.make(var2.getInstrumentedType());
         this.argumentProviders = new ArrayList(var1.argumentLoaders.size());
         Iterator var4 = var1.argumentLoaders.iterator();

         while(var4.hasNext()) {
            ArgumentLoader.Factory var5 = (ArgumentLoader.Factory)var4.next();
            this.argumentProviders.add(var5.make(var2));
         }

         this.methodInvoker = var1.methodInvoker.make(var2.getInstrumentedType());
         this.targetHandler = var1.targetHandler.make(var2);
         this.terminationHandler = var3;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         TargetHandler.Resolved var4 = this.targetHandler.resolve(var3);
         return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{this.terminationHandler.prepare(), this.toStackManipulation(var3, this.toInvokedMethod(var3, var4), var4)})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            Implementation.Target var2 = this.implementationTarget;
            Appender var3 = (Appender)var1;
            if (!var2.equals(var3.implementationTarget)) {
               return false;
            } else if (!this.methodLocator.equals(var3.methodLocator)) {
               return false;
            } else if (!this.argumentProviders.equals(var3.argumentProviders)) {
               return false;
            } else if (!this.methodInvoker.equals(var3.methodInvoker)) {
               return false;
            } else if (!this.targetHandler.equals(var3.targetHandler)) {
               return false;
            } else if (!this.terminationHandler.equals(var3.terminationHandler)) {
               return false;
            } else {
               return this.this$0.equals(var3.this$0);
            }
         }
      }

      public int hashCode() {
         return ((((((this.getClass().hashCode() * 31 + this.implementationTarget.hashCode()) * 31 + this.methodLocator.hashCode()) * 31 + this.argumentProviders.hashCode()) * 31 + this.methodInvoker.hashCode()) * 31 + this.targetHandler.hashCode()) * 31 + this.terminationHandler.hashCode()) * 31 + this.this$0.hashCode();
      }

      protected MethodDescription toInvokedMethod(MethodDescription var1, TargetHandler.Resolved var2) {
         return this.methodLocator.resolve(var2.getTypeDescription(), var1);
      }

      protected StackManipulation toStackManipulation(MethodDescription var1, MethodDescription var2, TargetHandler.Resolved var3) {
         ArrayList var4 = new ArrayList();
         Iterator var5 = this.argumentProviders.iterator();

         while(var5.hasNext()) {
            var4.addAll(((ArgumentLoader.ArgumentProvider)var5.next()).resolve(var1, var2));
         }

         ParameterList var9 = var2.getParameters();
         if (var9.size() != var4.size()) {
            StringBuilder var7 = new StringBuilder();
            var7.append(var2);
            var7.append(" does not accept ");
            var7.append(var4.size());
            var7.append(" arguments");
            throw new IllegalStateException(var7.toString());
         } else {
            var5 = var9.iterator();
            ArrayList var6 = new ArrayList(var4.size());
            Iterator var8 = var4.iterator();

            while(var8.hasNext()) {
               var6.add(((ArgumentLoader)var8.next()).toStackManipulation((ParameterDescription)var5.next(), this.this$0.assigner, this.this$0.typing));
            }

            return new StackManipulation.Compound(new StackManipulation[]{var3.toStackManipulation(var2, this.this$0.assigner, this.this$0.typing), new StackManipulation.Compound(var6), this.methodInvoker.toStackManipulation(var2, this.implementationTarget), this.terminationHandler.toStackManipulation(var2, var1, this.this$0.assigner, this.this$0.typing)});
         }
      }
   }

   public interface ArgumentLoader {
      StackManipulation toStackManipulation(ParameterDescription var1, Assigner var2, Assigner.Typing var3);

      public interface ArgumentProvider {
         List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2);
      }

      public interface Factory extends InstrumentedType.Prepareable {
         ArgumentProvider make(Implementation.Target var1);
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForField implements ArgumentLoader {
         private final FieldDescription fieldDescription;
         private final MethodDescription instrumentedMethod;

         public ForField(FieldDescription var1, MethodDescription var2) {
            this.fieldDescription = var1;
            this.instrumentedMethod = var2;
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
               ForField var3 = (ForField)var1;
               if (!var2.equals(var3.fieldDescription)) {
                  return false;
               } else {
                  return this.instrumentedMethod.equals(var3.instrumentedMethod);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.fieldDescription.hashCode()) * 31 + this.instrumentedMethod.hashCode();
         }

         public StackManipulation toStackManipulation(ParameterDescription var1, Assigner var2, Assigner.Typing var3) {
            if (!this.fieldDescription.isStatic() && this.instrumentedMethod.isStatic()) {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot access non-static ");
               var5.append(this.fieldDescription);
               var5.append(" from ");
               var5.append(this.instrumentedMethod);
               throw new IllegalStateException(var5.toString());
            } else {
               Object var4;
               if (this.fieldDescription.isStatic()) {
                  var4 = StackManipulation.Trivial.INSTANCE;
               } else {
                  var4 = MethodVariableAccess.loadThis();
               }

               StackManipulation.Compound var6 = new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var4, FieldAccess.forField(this.fieldDescription).read(), var2.assign(this.fieldDescription.getType(), var1.getType(), var3)});
               if (var6.isValid()) {
                  return var6;
               } else {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Cannot assign ");
                  var7.append(this.fieldDescription);
                  var7.append(" to ");
                  var7.append(var1);
                  throw new IllegalStateException(var7.toString());
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class ArgumentProvider implements ArgumentProvider {
            private final FieldDescription fieldDescription;

            protected ArgumentProvider(FieldDescription var1) {
               this.fieldDescription = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.fieldDescription.equals(((ArgumentProvider)var1).fieldDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
            }

            public List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2) {
               return Collections.singletonList(new ForField(this.fieldDescription, var1));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Factory implements Factory {
            private final FieldLocator.Factory fieldLocatorFactory;
            private final String name;

            public Factory(String var1, FieldLocator.Factory var2) {
               this.name = var1;
               this.fieldLocatorFactory = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  String var2 = this.name;
                  Factory var3 = (Factory)var1;
                  if (!var2.equals(var3.name)) {
                     return false;
                  } else {
                     return this.fieldLocatorFactory.equals(var3.fieldLocatorFactory);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.fieldLocatorFactory.hashCode();
            }

            public ArgumentProvider make(Implementation.Target var1) {
               FieldLocator.Resolution var2 = this.fieldLocatorFactory.make(var1.getInstrumentedType()).locate(this.name);
               if (var2.isResolved()) {
                  return new ArgumentProvider(var2.getField());
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Could not locate field '");
                  var3.append(this.name);
                  var3.append("' on ");
                  var3.append(var1.getInstrumentedType());
                  throw new IllegalStateException(var3.toString());
               }
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForInstance implements ArgumentLoader, ArgumentProvider {
         private final FieldDescription fieldDescription;

         public ForInstance(FieldDescription var1) {
            this.fieldDescription = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.fieldDescription.equals(((ForInstance)var1).fieldDescription);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
         }

         public List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2) {
            return Collections.singletonList(this);
         }

         public StackManipulation toStackManipulation(ParameterDescription var1, Assigner var2, Assigner.Typing var3) {
            StackManipulation.Compound var4 = new StackManipulation.Compound(new StackManipulation[]{FieldAccess.forField(this.fieldDescription).read(), var2.assign(this.fieldDescription.getType(), var1.getType(), var3)});
            if (var4.isValid()) {
               return var4;
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot assign ");
               var5.append(this.fieldDescription.getType());
               var5.append(" to ");
               var5.append(var1);
               throw new IllegalStateException(var5.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Factory implements Factory {
            private static final String FIELD_PREFIX = "methodCall";
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
            private final String name;
            private final Object value;

            public Factory(Object var1) {
               this.value = var1;
               StringBuilder var2 = new StringBuilder();
               var2.append("methodCall$");
               var2.append(RandomString.hashOf(var1));
               this.name = var2.toString();
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.value.equals(((Factory)var1).value);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.value.hashCode();
            }

            public ArgumentProvider make(Implementation.Target var1) {
               return new ForInstance((FieldDescription)((FieldList)var1.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.named(this.name))).getOnly());
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1.withAuxiliaryField(new FieldDescription.Token(this.name, 4105, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(this.value.getClass())), this.value);
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForInstrumentedType implements ArgumentLoader, ArgumentProvider {
         private final TypeDescription instrumentedType;

         public ForInstrumentedType(TypeDescription var1) {
            this.instrumentedType = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.instrumentedType.equals(((ForInstrumentedType)var1).instrumentedType);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
         }

         public List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2) {
            return Collections.singletonList(this);
         }

         public StackManipulation toStackManipulation(ParameterDescription var1, Assigner var2, Assigner.Typing var3) {
            StackManipulation.Compound var4 = new StackManipulation.Compound(new StackManipulation[]{ClassConstant.of(this.instrumentedType), var2.assign(TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Class.class), var1.getType(), var3)});
            if (var4.isValid()) {
               return var4;
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot assign Class value to ");
               var5.append(var1);
               throw new IllegalStateException(var5.toString());
            }
         }

         public static enum Factory implements Factory {
            private static final Factory[] $VALUES;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
            }

            public ArgumentProvider make(Implementation.Target var1) {
               return new ForInstrumentedType(var1.getInstrumentedType());
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForMethodCall implements ArgumentLoader {
         private final Appender appender;
         private final MethodDescription instrumentedMethod;
         private final MethodDescription methodDescription;
         private final TargetHandler.Resolved targetHandler;

         public ForMethodCall(Appender var1, MethodDescription var2, MethodDescription var3, TargetHandler.Resolved var4) {
            this.appender = var1;
            this.methodDescription = var2;
            this.instrumentedMethod = var3;
            this.targetHandler = var4;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               Appender var2 = this.appender;
               ForMethodCall var3 = (ForMethodCall)var1;
               if (!var2.equals(var3.appender)) {
                  return false;
               } else if (!this.methodDescription.equals(var3.methodDescription)) {
                  return false;
               } else if (!this.instrumentedMethod.equals(var3.instrumentedMethod)) {
                  return false;
               } else {
                  return this.targetHandler.equals(var3.targetHandler);
               }
            }
         }

         public int hashCode() {
            return (((this.getClass().hashCode() * 31 + this.appender.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.instrumentedMethod.hashCode()) * 31 + this.targetHandler.hashCode();
         }

         public StackManipulation toStackManipulation(ParameterDescription var1, Assigner var2, Assigner.Typing var3) {
            StackManipulation var5 = this.appender.toStackManipulation(this.instrumentedMethod, this.methodDescription, this.targetHandler);
            TypeDescription.Generic var4;
            if (this.methodDescription.isConstructor()) {
               var4 = this.methodDescription.getDeclaringType().asGenericType();
            } else {
               var4 = this.methodDescription.getReturnType();
            }

            StackManipulation.Compound var6 = new StackManipulation.Compound(new StackManipulation[]{var5, var2.assign(var4, var1.getType(), var3)});
            if (var6.isValid()) {
               return var6;
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append("Cannot assign return type of ");
               var7.append(this.methodDescription);
               var7.append(" to ");
               var7.append(var1);
               throw new IllegalStateException(var7.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class ArgumentProvider implements ArgumentProvider {
            private final Appender appender;

            protected ArgumentProvider(Appender var1) {
               this.appender = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.appender.equals(((ArgumentProvider)var1).appender);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.appender.hashCode();
            }

            public List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2) {
               TargetHandler.Resolved var4 = this.appender.targetHandler.resolve(var1);
               Appender var3 = this.appender;
               return Collections.singletonList(new ForMethodCall(var3, var3.toInvokedMethod(var1, var4), var1, var4));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Factory implements Factory {
            private final MethodCall methodCall;

            public Factory(MethodCall var1) {
               this.methodCall = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.methodCall.equals(((Factory)var1).methodCall);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.methodCall.hashCode();
            }

            public ArgumentProvider make(Implementation.Target var1) {
               MethodCall var2 = this.methodCall;
               return new ArgumentProvider(var2.new Appender(var2, var1, MethodCall.TerminationHandler.Simple.IGNORING));
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return this.methodCall.prepare(var1);
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForMethodParameter implements ArgumentLoader {
         private final int index;
         private final MethodDescription instrumentedMethod;

         public ForMethodParameter(int var1, MethodDescription var2) {
            this.index = var1;
            this.instrumentedMethod = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               int var2 = this.index;
               ForMethodParameter var3 = (ForMethodParameter)var1;
               if (var2 != var3.index) {
                  return false;
               } else {
                  return this.instrumentedMethod.equals(var3.instrumentedMethod);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.index) * 31 + this.instrumentedMethod.hashCode();
         }

         public StackManipulation toStackManipulation(ParameterDescription var1, Assigner var2, Assigner.Typing var3) {
            ParameterDescription var4 = (ParameterDescription)this.instrumentedMethod.getParameters().get(this.index);
            StackManipulation.Compound var5 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.load(var4), var2.assign(var4.getType(), var1.getType(), var3)});
            if (var5.isValid()) {
               return var5;
            } else {
               StringBuilder var6 = new StringBuilder();
               var6.append("Cannot assign ");
               var6.append(var4);
               var6.append(" to ");
               var6.append(var1);
               var6.append(" for ");
               var6.append(this.instrumentedMethod);
               throw new IllegalStateException(var6.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Factory implements Factory, ArgumentProvider {
            private final int index;

            public Factory(int var1) {
               this.index = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.index == ((Factory)var1).index;
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.index;
            }

            public ArgumentProvider make(Implementation.Target var1) {
               return this;
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2) {
               if (this.index < var1.getParameters().size()) {
                  return Collections.singletonList(new ForMethodParameter(this.index, var1));
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append(var1);
                  var3.append(" does not have a parameter with index ");
                  var3.append(this.index);
                  var3.append(", ");
                  var3.append(var1.getParameters().size());
                  var3.append(" defined");
                  throw new IllegalStateException(var3.toString());
               }
            }
         }

         protected static enum OfInstrumentedMethod implements Factory, ArgumentProvider {
            private static final OfInstrumentedMethod[] $VALUES;
            INSTANCE;

            static {
               OfInstrumentedMethod var0 = new OfInstrumentedMethod("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new OfInstrumentedMethod[]{var0};
            }

            public ArgumentProvider make(Implementation.Target var1) {
               return this;
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2) {
               ArrayList var3 = new ArrayList(var1.getParameters().size());
               Iterator var4 = var1.getParameters().iterator();

               while(var4.hasNext()) {
                  var3.add(new ForMethodParameter(((ParameterDescription)var4.next()).getIndex(), var1));
               }

               return var3;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForMethodParameterArray implements ArgumentLoader {
         private final ParameterList<?> parameters;

         public ForMethodParameterArray(ParameterList<?> var1) {
            this.parameters = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.parameters.equals(((ForMethodParameterArray)var1).parameters);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.parameters.hashCode();
         }

         public StackManipulation toStackManipulation(ParameterDescription var1, Assigner var2, Assigner.Typing var3) {
            TypeDescription.Generic var8;
            StringBuilder var9;
            if (var1.getType().represents(Object.class)) {
               var8 = TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class);
            } else {
               if (!var1.getType().isArray()) {
                  var9 = new StringBuilder();
                  var9.append("Cannot set method parameter array for non-array type: ");
                  var9.append(var1);
                  throw new IllegalStateException(var9.toString());
               }

               var8 = var1.getType().getComponentType();
            }

            ArrayList var6 = new ArrayList(this.parameters.size());
            Iterator var7 = this.parameters.iterator();

            while(var7.hasNext()) {
               ParameterDescription var4 = (ParameterDescription)var7.next();
               StackManipulation.Compound var5 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.load(var4), var2.assign(var4.getType(), var8, var3)});
               if (!var5.isValid()) {
                  var9 = new StringBuilder();
                  var9.append("Cannot assign ");
                  var9.append(var4);
                  var9.append(" to ");
                  var9.append(var8);
                  throw new IllegalStateException(var9.toString());
               }

               var6.add(var5);
            }

            return new StackManipulation.Compound(new StackManipulation[]{ArrayFactory.forType(var8).withValues(var6)});
         }

         public static enum ForInstrumentedMethod implements Factory, ArgumentProvider {
            private static final ForInstrumentedMethod[] $VALUES;
            INSTANCE;

            static {
               ForInstrumentedMethod var0 = new ForInstrumentedMethod("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForInstrumentedMethod[]{var0};
            }

            public ArgumentProvider make(Implementation.Target var1) {
               return this;
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2) {
               return Collections.singletonList(new ForMethodParameterArray(var1.getParameters()));
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForMethodParameterArrayElement implements ArgumentLoader {
         private final int index;
         private final ParameterDescription parameterDescription;

         public ForMethodParameterArrayElement(ParameterDescription var1, int var2) {
            this.parameterDescription = var1;
            this.index = var2;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               int var2 = this.index;
               ForMethodParameterArrayElement var3 = (ForMethodParameterArrayElement)var1;
               if (var2 != var3.index) {
                  return false;
               } else {
                  return this.parameterDescription.equals(var3.parameterDescription);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.parameterDescription.hashCode()) * 31 + this.index;
         }

         public StackManipulation toStackManipulation(ParameterDescription var1, Assigner var2, Assigner.Typing var3) {
            StackManipulation.Compound var4 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.load(this.parameterDescription), IntegerConstant.forValue(this.index), ArrayAccess.of(this.parameterDescription.getType().getComponentType()).load(), var2.assign(this.parameterDescription.getType().getComponentType(), var1.getType(), var3)});
            if (var4.isValid()) {
               return var4;
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot assign ");
               var5.append(this.parameterDescription.getType().getComponentType());
               var5.append(" to ");
               var5.append(var1);
               throw new IllegalStateException(var5.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class OfInvokedMethod implements Factory, ArgumentProvider {
            private final int index;

            public OfInvokedMethod(int var1) {
               this.index = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.index == ((OfInvokedMethod)var1).index;
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.index;
            }

            public ArgumentProvider make(Implementation.Target var1) {
               return this;
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2) {
               StringBuilder var5;
               if (var1.getParameters().size() <= this.index) {
                  var5 = new StringBuilder();
                  var5.append(var1);
                  var5.append(" does not declare a parameter with index ");
                  var5.append(this.index);
                  var5.append(", ");
                  var5.append(var1.getParameters().size());
                  var5.append(" defined");
                  throw new IllegalStateException(var5.toString());
               } else if (!((ParameterDescription)var1.getParameters().get(this.index)).getType().isArray()) {
                  var5 = new StringBuilder();
                  var5.append("Cannot access an item from non-array parameter ");
                  var5.append(var1.getParameters().get(this.index));
                  var5.append(" at index ");
                  var5.append(this.index);
                  throw new IllegalStateException(var5.toString());
               } else {
                  ArrayList var4 = new ArrayList(var2.getParameters().size());

                  for(int var3 = 0; var3 < var2.getParameters().size(); ++var3) {
                     var4.add(new ForMethodParameterArrayElement((ParameterDescription)var1.getParameters().get(this.index), var3));
                  }

                  return var4;
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class OfParameter implements Factory, ArgumentProvider {
            private final int arrayIndex;
            private final int index;

            public OfParameter(int var1, int var2) {
               this.index = var1;
               this.arrayIndex = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  int var2 = this.index;
                  OfParameter var3 = (OfParameter)var1;
                  if (var2 != var3.index) {
                     return false;
                  } else {
                     return this.arrayIndex == var3.arrayIndex;
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.index) * 31 + this.arrayIndex;
            }

            public ArgumentProvider make(Implementation.Target var1) {
               return this;
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2) {
               StringBuilder var3;
               if (var1.getParameters().size() > this.index) {
                  if (((ParameterDescription)var1.getParameters().get(this.index)).getType().isArray()) {
                     return Collections.singletonList(new ForMethodParameterArrayElement((ParameterDescription)var1.getParameters().get(this.index), this.arrayIndex));
                  } else {
                     var3 = new StringBuilder();
                     var3.append("Cannot access an item from non-array parameter ");
                     var3.append(var1.getParameters().get(this.index));
                     var3.append(" at index ");
                     var3.append(this.index);
                     throw new IllegalStateException(var3.toString());
                  }
               } else {
                  var3 = new StringBuilder();
                  var3.append(var1);
                  var3.append(" does not declare a parameter with index ");
                  var3.append(this.index);
                  var3.append(", ");
                  var3.append(var1.getParameters().size());
                  var3.append(" defined");
                  throw new IllegalStateException(var3.toString());
               }
            }
         }
      }

      public static enum ForNullConstant implements ArgumentLoader, ArgumentProvider, Factory {
         private static final ForNullConstant[] $VALUES;
         INSTANCE;

         static {
            ForNullConstant var0 = new ForNullConstant("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForNullConstant[]{var0};
         }

         public ArgumentProvider make(Implementation.Target var1) {
            return this;
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }

         public List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2) {
            return Collections.singletonList(this);
         }

         public StackManipulation toStackManipulation(ParameterDescription var1, Assigner var2, Assigner.Typing var3) {
            if (!var1.getType().isPrimitive()) {
               return NullConstant.INSTANCE;
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Cannot assign null to ");
               var4.append(var1);
               throw new IllegalStateException(var4.toString());
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForStackManipulation implements ArgumentLoader, ArgumentProvider, Factory {
         private final StackManipulation stackManipulation;
         private final TypeDefinition typeDefinition;

         public ForStackManipulation(StackManipulation var1, Type var2) {
            this(var1, (TypeDefinition)TypeDefinition.Sort.describe(var2));
         }

         public ForStackManipulation(StackManipulation var1, TypeDefinition var2) {
            this.stackManipulation = var1;
            this.typeDefinition = var2;
         }

         public static Factory of(@MaybeNull Object var0) {
            if (var0 == null) {
               return MethodCall.ArgumentLoader.ForNullConstant.INSTANCE;
            } else {
               ConstantValue var1 = ConstantValue.Simple.wrapOrNull(var0);
               if (var1 == null) {
                  var0 = new ForInstance.Factory(var0);
               } else {
                  var0 = new ForStackManipulation(var1.toStackManipulation(), var1.getTypeDescription());
               }

               return (Factory)var0;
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
               StackManipulation var2 = this.stackManipulation;
               ForStackManipulation var3 = (ForStackManipulation)var1;
               if (!var2.equals(var3.stackManipulation)) {
                  return false;
               } else {
                  return this.typeDefinition.equals(var3.typeDefinition);
               }
            }
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDefinition.hashCode();
         }

         public ArgumentProvider make(Implementation.Target var1) {
            return this;
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }

         public List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2) {
            return Collections.singletonList(this);
         }

         public StackManipulation toStackManipulation(ParameterDescription var1, Assigner var2, Assigner.Typing var3) {
            StackManipulation var4 = var2.assign(this.typeDefinition.asGenericType(), var1.getType(), var3);
            if (var4.isValid()) {
               return new StackManipulation.Compound(new StackManipulation[]{this.stackManipulation, var4});
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot assign ");
               var5.append(var1);
               var5.append(" to ");
               var5.append(this.typeDefinition);
               throw new IllegalStateException(var5.toString());
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForThisReference implements ArgumentLoader, ArgumentProvider {
         private final TypeDescription instrumentedType;

         public ForThisReference(TypeDescription var1) {
            this.instrumentedType = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.instrumentedType.equals(((ForThisReference)var1).instrumentedType);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
         }

         public List<ArgumentLoader> resolve(MethodDescription var1, MethodDescription var2) {
            if (!var1.isStatic()) {
               return Collections.singletonList(this);
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append(var1);
               var3.append(" is static and cannot supply an invoker instance");
               throw new IllegalStateException(var3.toString());
            }
         }

         public StackManipulation toStackManipulation(ParameterDescription var1, Assigner var2, Assigner.Typing var3) {
            StackManipulation.Compound var4 = new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.loadThis(), var2.assign(this.instrumentedType.asGenericType(), var1.getType(), var3)});
            if (var4.isValid()) {
               return var4;
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot assign ");
               var5.append(this.instrumentedType);
               var5.append(" to ");
               var5.append(var1);
               throw new IllegalStateException(var5.toString());
            }
         }

         public static enum Factory implements Factory {
            private static final Factory[] $VALUES;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
            }

            public ArgumentProvider make(Implementation.Target var1) {
               return new ForThisReference(var1.getInstrumentedType());
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class FieldSetting implements Implementation.Composable {
      private final MethodCall methodCall;

      protected FieldSetting(MethodCall var1) {
         this.methodCall = var1;
      }

      public Implementation.Composable andThen(Implementation.Composable var1) {
         return new Implementation.Compound.Composable(this.methodCall, var1);
      }

      public Implementation andThen(Implementation var1) {
         return new Implementation.Compound(new Implementation[]{this.methodCall, var1});
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new ByteCodeAppender.Compound(new ByteCodeAppender[]{this.methodCall.appender(var1), MethodCall.FieldSetting.Appender.INSTANCE});
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.methodCall.equals(((FieldSetting)var1).methodCall);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.methodCall.hashCode();
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return this.methodCall.prepare(var1);
      }

      public Implementation.Composable withAssigner(Assigner var1, Assigner.Typing var2) {
         return new FieldSetting((MethodCall)this.methodCall.withAssigner(var1, var2));
      }

      protected static enum Appender implements ByteCodeAppender {
         private static final Appender[] $VALUES;
         INSTANCE;

         static {
            Appender var0 = new Appender("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new Appender[]{var0};
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            if (var3.getReturnType().represents(Void.TYPE)) {
               return new ByteCodeAppender.Size(MethodReturn.VOID.apply(var1, var2).getMaximalSize(), var3.getStackSize());
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Instrumented method ");
               var4.append(var3);
               var4.append(" does not return void for field setting method call");
               throw new IllegalStateException(var4.toString());
            }
         }
      }
   }

   protected interface MethodInvoker {
      StackManipulation toStackManipulation(MethodDescription var1, Implementation.Target var2);

      public interface Factory {
         MethodInvoker make(TypeDescription var1);
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForContextualInvocation implements MethodInvoker {
         private final TypeDescription instrumentedType;

         protected ForContextualInvocation(TypeDescription var1) {
            this.instrumentedType = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.instrumentedType.equals(((ForContextualInvocation)var1).instrumentedType);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
         }

         public StackManipulation toStackManipulation(MethodDescription var1, Implementation.Target var2) {
            if (var1.isVirtual() && !var1.isInvokableOn(this.instrumentedType)) {
               StringBuilder var4 = new StringBuilder();
               var4.append("Cannot invoke ");
               var4.append(var1);
               var4.append(" on ");
               var4.append(this.instrumentedType);
               throw new IllegalStateException(var4.toString());
            } else {
               Object var3;
               if (var1.isVirtual()) {
                  var3 = MethodInvocation.invoke(var1).virtual(this.instrumentedType);
               } else {
                  var3 = MethodInvocation.invoke(var1);
               }

               return (StackManipulation)var3;
            }
         }

         static enum Factory implements Factory {
            private static final Factory[] $VALUES;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
            }

            public MethodInvoker make(TypeDescription var1) {
               return new ForContextualInvocation(var1);
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForDefaultMethodInvocation implements MethodInvoker {
         private final TypeDescription instrumentedType;

         protected ForDefaultMethodInvocation(TypeDescription var1) {
            this.instrumentedType = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.instrumentedType.equals(((ForDefaultMethodInvocation)var1).instrumentedType);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
         }

         public StackManipulation toStackManipulation(MethodDescription var1, Implementation.Target var2) {
            StringBuilder var3;
            if (var1.isInvokableOn(this.instrumentedType)) {
               Implementation.SpecialMethodInvocation var4 = var2.invokeDefault(var1.asSignatureToken(), var1.getDeclaringType().asErasure()).withCheckedCompatibilityTo(var1.asTypeToken());
               if (var4.isValid()) {
                  return var4;
               } else {
                  var3 = new StringBuilder();
                  var3.append("Cannot invoke ");
                  var3.append(var1);
                  var3.append(" on ");
                  var3.append(this.instrumentedType);
                  throw new IllegalStateException(var3.toString());
               }
            } else {
               var3 = new StringBuilder();
               var3.append("Cannot invoke ");
               var3.append(var1);
               var3.append(" as default method of ");
               var3.append(this.instrumentedType);
               throw new IllegalStateException(var3.toString());
            }
         }

         static enum Factory implements Factory {
            private static final Factory[] $VALUES;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
            }

            public MethodInvoker make(TypeDescription var1) {
               return new ForDefaultMethodInvocation(var1);
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForSuperMethodInvocation implements MethodInvoker {
         private final TypeDescription instrumentedType;

         protected ForSuperMethodInvocation(TypeDescription var1) {
            this.instrumentedType = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.instrumentedType.equals(((ForSuperMethodInvocation)var1).instrumentedType);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
         }

         public StackManipulation toStackManipulation(MethodDescription var1, Implementation.Target var2) {
            StringBuilder var3;
            if (var1.isInvokableOn(var2.getOriginType().asErasure())) {
               Implementation.SpecialMethodInvocation var4 = var2.invokeDominant(var1.asSignatureToken()).withCheckedCompatibilityTo(var1.asTypeToken());
               if (var4.isValid()) {
                  return var4;
               } else {
                  var3 = new StringBuilder();
                  var3.append("Cannot invoke ");
                  var3.append(var1);
                  var3.append(" as a super method");
                  throw new IllegalStateException(var3.toString());
               }
            } else {
               var3 = new StringBuilder();
               var3.append("Cannot invoke ");
               var3.append(var1);
               var3.append(" as super method of ");
               var3.append(this.instrumentedType);
               throw new IllegalStateException(var3.toString());
            }
         }

         static enum Factory implements Factory {
            private static final Factory[] $VALUES;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
            }

            public MethodInvoker make(TypeDescription var1) {
               if (var1.getSuperClass() != null) {
                  return new ForSuperMethodInvocation(var1);
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Cannot invoke super method for ");
                  var2.append(var1);
                  throw new IllegalStateException(var2.toString());
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForVirtualInvocation implements MethodInvoker {
         private final TypeDescription typeDescription;

         protected ForVirtualInvocation(TypeDescription var1) {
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
               return this.typeDescription.equals(((ForVirtualInvocation)var1).typeDescription);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
         }

         public StackManipulation toStackManipulation(MethodDescription var1, Implementation.Target var2) {
            if (var1.isInvokableOn(this.typeDescription)) {
               return MethodInvocation.invoke(var1).virtual(this.typeDescription);
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append("Cannot invoke ");
               var3.append(var1);
               var3.append(" on ");
               var3.append(this.typeDescription);
               throw new IllegalStateException(var3.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Factory implements Factory {
            private final TypeDescription typeDescription;

            protected Factory(TypeDescription var1) {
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
                  return this.typeDescription.equals(((Factory)var1).typeDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }

            public MethodInvoker make(TypeDescription var1) {
               if (this.typeDescription.asErasure().isAccessibleTo(var1)) {
                  return new ForVirtualInvocation(this.typeDescription);
               } else {
                  StringBuilder var2 = new StringBuilder();
                  var2.append(this.typeDescription);
                  var2.append(" is not accessible to ");
                  var2.append(var1);
                  throw new IllegalStateException(var2.toString());
               }
            }
         }

         protected static enum WithImplicitType implements MethodInvoker, Factory {
            private static final WithImplicitType[] $VALUES;
            INSTANCE;

            static {
               WithImplicitType var0 = new WithImplicitType("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new WithImplicitType[]{var0};
            }

            public MethodInvoker make(TypeDescription var1) {
               return this;
            }

            public StackManipulation toStackManipulation(MethodDescription var1, Implementation.Target var2) {
               if (var1.isAccessibleTo(var2.getInstrumentedType()) && var1.isVirtual()) {
                  return MethodInvocation.invoke(var1);
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Cannot invoke ");
                  var3.append(var1);
                  var3.append(" virtually");
                  throw new IllegalStateException(var3.toString());
               }
            }
         }
      }
   }

   public interface MethodLocator {
      MethodDescription resolve(TypeDescription var1, MethodDescription var2);

      public interface Factory {
         MethodLocator make(TypeDescription var1);
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForElementMatcher implements MethodLocator {
         private final TypeDescription instrumentedType;
         private final ElementMatcher<? super MethodDescription> matcher;
         private final MethodGraph.Compiler methodGraphCompiler;

         protected ForElementMatcher(TypeDescription var1, ElementMatcher<? super MethodDescription> var2, MethodGraph.Compiler var3) {
            this.instrumentedType = var1;
            this.matcher = var2;
            this.methodGraphCompiler = var3;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               TypeDescription var2 = this.instrumentedType;
               ForElementMatcher var3 = (ForElementMatcher)var1;
               if (!var2.equals(var3.instrumentedType)) {
                  return false;
               } else if (!this.matcher.equals(var3.matcher)) {
                  return false;
               } else {
                  return this.methodGraphCompiler.equals(var3.methodGraphCompiler);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.matcher.hashCode()) * 31 + this.methodGraphCompiler.hashCode();
         }

         public MethodDescription resolve(TypeDescription var1, MethodDescription var2) {
            TypeDescription.Generic var4 = this.instrumentedType.getSuperClass();
            Object var5;
            if (var4 == null) {
               var5 = Collections.emptyList();
            } else {
               var5 = var4.getDeclaredMethods().filter(ElementMatchers.isConstructor().and(this.matcher));
            }

            List var6 = CompoundList.of((List)var5, this.instrumentedType.getDeclaredMethods().filter(ElementMatchers.not(ElementMatchers.isVirtual()).and(this.matcher)), this.methodGraphCompiler.compile((TypeDefinition)var1, this.instrumentedType).listNodes().asMethodList().filter(this.matcher));
            if (var6.size() == 1) {
               return (MethodDescription)var6.get(0);
            } else {
               StringBuilder var3 = new StringBuilder();
               var3.append(this.instrumentedType);
               var3.append(" does not define exactly one virtual method or constructor for ");
               var3.append(this.matcher);
               var3.append(" but contained ");
               var3.append(var6.size());
               var3.append(" candidates: ");
               var3.append(var6);
               throw new IllegalStateException(var3.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class Factory implements Factory {
            private final ElementMatcher<? super MethodDescription> matcher;
            private final MethodGraph.Compiler methodGraphCompiler;

            public Factory(ElementMatcher<? super MethodDescription> var1, MethodGraph.Compiler var2) {
               this.matcher = var1;
               this.methodGraphCompiler = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  ElementMatcher var2 = this.matcher;
                  Factory var3 = (Factory)var1;
                  if (!var2.equals(var3.matcher)) {
                     return false;
                  } else {
                     return this.methodGraphCompiler.equals(var3.methodGraphCompiler);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.methodGraphCompiler.hashCode();
            }

            public MethodLocator make(TypeDescription var1) {
               return new ForElementMatcher(var1, this.matcher, this.methodGraphCompiler);
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForExplicitMethod implements MethodLocator, Factory {
         private final MethodDescription methodDescription;

         protected ForExplicitMethod(MethodDescription var1) {
            this.methodDescription = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.methodDescription.equals(((ForExplicitMethod)var1).methodDescription);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.methodDescription.hashCode();
         }

         public MethodLocator make(TypeDescription var1) {
            return this;
         }

         public MethodDescription resolve(TypeDescription var1, MethodDescription var2) {
            return this.methodDescription;
         }
      }

      public static enum ForInstrumentedMethod implements MethodLocator, Factory {
         private static final ForInstrumentedMethod[] $VALUES;
         INSTANCE;

         static {
            ForInstrumentedMethod var0 = new ForInstrumentedMethod("INSTANCE", 0);
            INSTANCE = var0;
            $VALUES = new ForInstrumentedMethod[]{var0};
         }

         public MethodLocator make(TypeDescription var1) {
            return this;
         }

         public MethodDescription resolve(TypeDescription var1, MethodDescription var2) {
            return var2;
         }
      }
   }

   protected interface TargetHandler {
      Resolved resolve(MethodDescription var1);

      public interface Factory extends InstrumentedType.Prepareable {
         TargetHandler make(Implementation.Target var1);
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForConstructingInvocation implements TargetHandler, Resolved {
         private final TypeDescription instrumentedType;

         protected ForConstructingInvocation(TypeDescription var1) {
            this.instrumentedType = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.instrumentedType.equals(((ForConstructingInvocation)var1).instrumentedType);
            }
         }

         public TypeDescription getTypeDescription() {
            return this.instrumentedType;
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
         }

         public Resolved resolve(MethodDescription var1) {
            return this;
         }

         public StackManipulation toStackManipulation(MethodDescription var1, Assigner var2, Assigner.Typing var3) {
            return new StackManipulation.Compound(new StackManipulation[]{TypeCreation.of(var1.getDeclaringType().asErasure()), Duplication.SINGLE});
         }

         static enum Factory implements Factory {
            private static final Factory[] $VALUES;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
            }

            public TargetHandler make(Implementation.Target var1) {
               return new ForConstructingInvocation(var1.getInstrumentedType());
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForField implements TargetHandler, Resolved {
         private final FieldDescription fieldDescription;

         protected ForField(FieldDescription var1) {
            this.fieldDescription = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.fieldDescription.equals(((ForField)var1).fieldDescription);
            }
         }

         public TypeDescription getTypeDescription() {
            return this.fieldDescription.getType().asErasure();
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
         }

         public Resolved resolve(MethodDescription var1) {
            return this;
         }

         public StackManipulation toStackManipulation(MethodDescription var1, Assigner var2, Assigner.Typing var3) {
            StringBuilder var5;
            if (var1.isMethod() && var1.isVirtual() && var1.isVisibleTo(this.fieldDescription.getType().asErasure())) {
               StackManipulation var6 = var2.assign(this.fieldDescription.getType(), var1.getDeclaringType().asGenericType(), var3);
               if (!var6.isValid()) {
                  var5 = new StringBuilder();
                  var5.append("Cannot invoke ");
                  var5.append(var1);
                  var5.append(" on ");
                  var5.append(this.fieldDescription);
                  throw new IllegalStateException(var5.toString());
               } else {
                  Object var4;
                  if (!var1.isStatic() && !this.fieldDescription.isStatic()) {
                     var4 = MethodVariableAccess.loadThis();
                  } else {
                     var4 = StackManipulation.Trivial.INSTANCE;
                  }

                  return new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var4, FieldAccess.forField(this.fieldDescription).read(), var6});
               }
            } else {
               var5 = new StringBuilder();
               var5.append("Cannot invoke ");
               var5.append(var1);
               var5.append(" on ");
               var5.append(this.fieldDescription);
               throw new IllegalStateException(var5.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Factory implements Factory {
            private final Location location;

            protected Factory(Location var1) {
               this.location = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.location.equals(((Factory)var1).location);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.location.hashCode();
            }

            public TargetHandler make(Implementation.Target var1) {
               FieldDescription var2 = this.location.resolve(var1.getInstrumentedType());
               if (!var2.isStatic() && !var1.getInstrumentedType().isAssignableTo(var2.getDeclaringType().asErasure())) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Cannot access ");
                  var3.append(var2);
                  var3.append(" from ");
                  var3.append(var1.getInstrumentedType());
                  throw new IllegalStateException(var3.toString());
               } else {
                  return new ForField(var2);
               }
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }
         }

         protected interface Location {
            FieldDescription resolve(TypeDescription var1);

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForExplicitField implements Location {
               private final FieldDescription fieldDescription;

               protected ForExplicitField(FieldDescription var1) {
                  this.fieldDescription = var1;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.fieldDescription.equals(((ForExplicitField)var1).fieldDescription);
                  }
               }

               public int hashCode() {
                  return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
               }

               public FieldDescription resolve(TypeDescription var1) {
                  return this.fieldDescription;
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            public static class ForImplicitField implements Location {
               private final FieldLocator.Factory fieldLocatorFactory;
               private final String name;

               protected ForImplicitField(String var1, FieldLocator.Factory var2) {
                  this.name = var1;
                  this.fieldLocatorFactory = var2;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     String var2 = this.name;
                     ForImplicitField var3 = (ForImplicitField)var1;
                     if (!var2.equals(var3.name)) {
                        return false;
                     } else {
                        return this.fieldLocatorFactory.equals(var3.fieldLocatorFactory);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.name.hashCode()) * 31 + this.fieldLocatorFactory.hashCode();
               }

               public FieldDescription resolve(TypeDescription var1) {
                  FieldLocator.Resolution var2 = this.fieldLocatorFactory.make(var1).locate(this.name);
                  if (var2.isResolved()) {
                     return var2.getField();
                  } else {
                     StringBuilder var3 = new StringBuilder();
                     var3.append("Could not locate field name ");
                     var3.append(this.name);
                     var3.append(" on ");
                     var3.append(var1);
                     throw new IllegalStateException(var3.toString());
                  }
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForMethodCall implements TargetHandler {
         private final Appender appender;

         protected ForMethodCall(Appender var1) {
            this.appender = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.appender.equals(((ForMethodCall)var1).appender);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.appender.hashCode();
         }

         public Resolved resolve(MethodDescription var1) {
            Resolved var2 = this.appender.targetHandler.resolve(var1);
            Appender var3 = this.appender;
            return new Resolved(var3, var3.toInvokedMethod(var1, var2), var1, var2);
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Factory implements Factory {
            private final MethodCall methodCall;

            public Factory(MethodCall var1) {
               this.methodCall = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.methodCall.equals(((Factory)var1).methodCall);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.methodCall.hashCode();
            }

            public TargetHandler make(Implementation.Target var1) {
               MethodCall var2 = this.methodCall;
               return new ForMethodCall(var2.new Appender(var2, var1, MethodCall.TerminationHandler.Simple.IGNORING));
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return this.methodCall.prepare(var1);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Resolved implements Resolved {
            private final Appender appender;
            private final MethodDescription instrumentedMethod;
            private final MethodDescription methodDescription;
            private final Resolved targetHandler;

            protected Resolved(Appender var1, MethodDescription var2, MethodDescription var3, Resolved var4) {
               this.appender = var1;
               this.methodDescription = var2;
               this.instrumentedMethod = var3;
               this.targetHandler = var4;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Appender var2 = this.appender;
                  Resolved var3 = (Resolved)var1;
                  if (!var2.equals(var3.appender)) {
                     return false;
                  } else if (!this.methodDescription.equals(var3.methodDescription)) {
                     return false;
                  } else if (!this.instrumentedMethod.equals(var3.instrumentedMethod)) {
                     return false;
                  } else {
                     return this.targetHandler.equals(var3.targetHandler);
                  }
               }
            }

            public TypeDescription getTypeDescription() {
               TypeDescription var1;
               if (this.methodDescription.isConstructor()) {
                  var1 = this.methodDescription.getDeclaringType().asErasure();
               } else {
                  var1 = this.methodDescription.getReturnType().asErasure();
               }

               return var1;
            }

            public int hashCode() {
               return (((this.getClass().hashCode() * 31 + this.appender.hashCode()) * 31 + this.methodDescription.hashCode()) * 31 + this.instrumentedMethod.hashCode()) * 31 + this.targetHandler.hashCode();
            }

            public StackManipulation toStackManipulation(MethodDescription var1, Assigner var2, Assigner.Typing var3) {
               TypeDescription.Generic var4;
               if (this.methodDescription.isConstructor()) {
                  var4 = this.methodDescription.getDeclaringType().asGenericType();
               } else {
                  var4 = this.methodDescription.getReturnType();
               }

               StackManipulation var6 = var2.assign(var4, var1.getDeclaringType().asGenericType(), var3);
               if (!var6.isValid()) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Cannot invoke ");
                  var7.append(var1);
                  var7.append(" on ");
                  Object var5;
                  if (this.methodDescription.isConstructor()) {
                     var5 = this.methodDescription.getDeclaringType();
                  } else {
                     var5 = this.methodDescription.getReturnType();
                  }

                  var7.append(var5);
                  throw new IllegalStateException(var7.toString());
               } else {
                  return new StackManipulation.Compound(new StackManipulation[]{this.appender.toStackManipulation(this.instrumentedMethod, this.methodDescription, this.targetHandler), var6});
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForMethodParameter implements TargetHandler, Factory {
         private final int index;

         protected ForMethodParameter(int var1) {
            this.index = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.index == ((ForMethodParameter)var1).index;
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.index;
         }

         public TargetHandler make(Implementation.Target var1) {
            return this;
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }

         public Resolved resolve(MethodDescription var1) {
            if (this.index < var1.getParameters().size()) {
               return new Resolved((ParameterDescription)var1.getParameters().get(this.index));
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append(var1);
               var2.append(" does not have a parameter with index ");
               var2.append(this.index);
               throw new IllegalArgumentException(var2.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Resolved implements Resolved {
            private final ParameterDescription parameterDescription;

            protected Resolved(ParameterDescription var1) {
               this.parameterDescription = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.parameterDescription.equals(((Resolved)var1).parameterDescription);
               }
            }

            public TypeDescription getTypeDescription() {
               return this.parameterDescription.getType().asErasure();
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.parameterDescription.hashCode();
            }

            public StackManipulation toStackManipulation(MethodDescription var1, Assigner var2, Assigner.Typing var3) {
               StackManipulation var4 = var2.assign(this.parameterDescription.getType(), var1.getDeclaringType().asGenericType(), var3);
               if (var4.isValid()) {
                  return new StackManipulation.Compound(new StackManipulation[]{MethodVariableAccess.load(this.parameterDescription), var4});
               } else {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Cannot invoke ");
                  var5.append(var1);
                  var5.append(" on ");
                  var5.append(this.parameterDescription.getType());
                  throw new IllegalStateException(var5.toString());
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForSelfOrStaticInvocation implements TargetHandler {
         private final TypeDescription instrumentedType;

         protected ForSelfOrStaticInvocation(TypeDescription var1) {
            this.instrumentedType = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.instrumentedType.equals(((ForSelfOrStaticInvocation)var1).instrumentedType);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
         }

         public Resolved resolve(MethodDescription var1) {
            return new Resolved(this.instrumentedType, var1);
         }

         protected static enum Factory implements Factory {
            private static final Factory[] $VALUES;
            INSTANCE;

            static {
               Factory var0 = new Factory("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new Factory[]{var0};
            }

            public TargetHandler make(Implementation.Target var1) {
               return new ForSelfOrStaticInvocation(var1.getInstrumentedType());
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Resolved implements Resolved {
            private final MethodDescription instrumentedMethod;
            private final TypeDescription instrumentedType;

            protected Resolved(TypeDescription var1, MethodDescription var2) {
               this.instrumentedType = var1;
               this.instrumentedMethod = var2;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  TypeDescription var2 = this.instrumentedType;
                  Resolved var3 = (Resolved)var1;
                  if (!var2.equals(var3.instrumentedType)) {
                     return false;
                  } else {
                     return this.instrumentedMethod.equals(var3.instrumentedMethod);
                  }
               }
            }

            public TypeDescription getTypeDescription() {
               return this.instrumentedType;
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.instrumentedMethod.hashCode();
            }

            public StackManipulation toStackManipulation(MethodDescription var1, Assigner var2, Assigner.Typing var3) {
               StringBuilder var6;
               if (this.instrumentedMethod.isStatic() && !var1.isStatic() && !var1.isConstructor()) {
                  var6 = new StringBuilder();
                  var6.append("Cannot invoke ");
                  var6.append(var1);
                  var6.append(" from ");
                  var6.append(this.instrumentedMethod);
                  throw new IllegalStateException(var6.toString());
               } else if (var1.isConstructor() && (!this.instrumentedMethod.isConstructor() || !this.instrumentedType.equals(var1.getDeclaringType().asErasure()) && (this.instrumentedType.getSuperClass() == null || !this.instrumentedType.getSuperClass().asErasure().equals(var1.getDeclaringType().asErasure())))) {
                  var6 = new StringBuilder();
                  var6.append("Cannot invoke ");
                  var6.append(var1);
                  var6.append(" from ");
                  var6.append(this.instrumentedMethod);
                  var6.append(" in ");
                  var6.append(this.instrumentedType);
                  throw new IllegalStateException(var6.toString());
               } else {
                  Object var5;
                  if (var1.isStatic()) {
                     var5 = StackManipulation.Trivial.INSTANCE;
                  } else {
                     var5 = MethodVariableAccess.loadThis();
                  }

                  Object var4;
                  if (var1.isConstructor()) {
                     var4 = Duplication.SINGLE;
                  } else {
                     var4 = StackManipulation.Trivial.INSTANCE;
                  }

                  return new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var5, (StackManipulation)var4});
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class ForValue implements TargetHandler, Resolved {
         private final FieldDescription.InDefinedShape fieldDescription;

         protected ForValue(FieldDescription.InDefinedShape var1) {
            this.fieldDescription = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.fieldDescription.equals(((ForValue)var1).fieldDescription);
            }
         }

         public TypeDescription getTypeDescription() {
            return this.fieldDescription.getType().asErasure();
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
         }

         public Resolved resolve(MethodDescription var1) {
            return this;
         }

         public StackManipulation toStackManipulation(MethodDescription var1, Assigner var2, Assigner.Typing var3) {
            StackManipulation var4 = var2.assign(this.fieldDescription.getType(), var1.getDeclaringType().asGenericType(), var3);
            if (var4.isValid()) {
               return new StackManipulation.Compound(new StackManipulation[]{FieldAccess.forField(this.fieldDescription).read(), var4});
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("Cannot invoke ");
               var5.append(var1);
               var5.append(" on ");
               var5.append(this.fieldDescription);
               throw new IllegalStateException(var5.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Factory implements Factory {
            private static final String FIELD_PREFIX = "invocationTarget";
            private final TypeDescription.Generic fieldType;
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
            private final String name;
            private final Object target;

            protected Factory(Object var1, TypeDescription.Generic var2) {
               this.target = var1;
               this.fieldType = var2;
               StringBuilder var3 = new StringBuilder();
               var3.append("invocationTarget$");
               var3.append(RandomString.hashOf(var1));
               this.name = var3.toString();
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Object var2 = this.target;
                  Factory var3 = (Factory)var1;
                  if (!var2.equals(var3.target)) {
                     return false;
                  } else {
                     return this.fieldType.equals(var3.fieldType);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.target.hashCode()) * 31 + this.fieldType.hashCode();
            }

            public TargetHandler make(Implementation.Target var1) {
               return new ForValue((FieldDescription.InDefinedShape)((FieldList)var1.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.named(this.name))).getOnly());
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1.withAuxiliaryField(new FieldDescription.Token(this.name, 4169, this.fieldType), this.target);
            }
         }
      }

      public interface Resolved {
         TypeDescription getTypeDescription();

         StackManipulation toStackManipulation(MethodDescription var1, Assigner var2, Assigner.Typing var3);
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Simple implements TargetHandler, Factory, Resolved {
         private final StackManipulation stackManipulation;
         private final TypeDescription typeDescription;

         protected Simple(TypeDescription var1, StackManipulation var2) {
            this.typeDescription = var1;
            this.stackManipulation = var2;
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
               Simple var3 = (Simple)var1;
               if (!var2.equals(var3.typeDescription)) {
                  return false;
               } else {
                  return this.stackManipulation.equals(var3.stackManipulation);
               }
            }
         }

         public TypeDescription getTypeDescription() {
            return this.typeDescription;
         }

         public int hashCode() {
            return (this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + this.stackManipulation.hashCode();
         }

         public TargetHandler make(Implementation.Target var1) {
            return this;
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            return var1;
         }

         public Resolved resolve(MethodDescription var1) {
            return this;
         }

         public StackManipulation toStackManipulation(MethodDescription var1, Assigner var2, Assigner.Typing var3) {
            return this.stackManipulation;
         }
      }
   }

   protected interface TerminationHandler {
      StackManipulation prepare();

      StackManipulation toStackManipulation(MethodDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4);

      public interface Factory {
         TerminationHandler make(TypeDescription var1);
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class FieldSetting implements TerminationHandler {
         private final FieldDescription fieldDescription;

         protected FieldSetting(FieldDescription var1) {
            this.fieldDescription = var1;
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.fieldDescription.equals(((FieldSetting)var1).fieldDescription);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
         }

         public StackManipulation prepare() {
            Object var1;
            if (this.fieldDescription.isStatic()) {
               var1 = StackManipulation.Trivial.INSTANCE;
            } else {
               var1 = MethodVariableAccess.loadThis();
            }

            return (StackManipulation)var1;
         }

         public StackManipulation toStackManipulation(MethodDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
            TypeDescription.Generic var5;
            if (var1.isConstructor()) {
               var5 = var1.getDeclaringType().asGenericType();
            } else {
               var5 = var1.getReturnType();
            }

            StackManipulation var6 = var3.assign(var5, this.fieldDescription.getType(), var4);
            if (var6.isValid()) {
               return new StackManipulation.Compound(new StackManipulation[]{var6, FieldAccess.forField(this.fieldDescription).write()});
            } else {
               StringBuilder var7 = new StringBuilder();
               var7.append("Cannot assign result of ");
               var7.append(var1);
               var7.append(" to ");
               var7.append(this.fieldDescription);
               throw new IllegalStateException(var7.toString());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Explicit implements Factory {
            private final FieldDescription fieldDescription;

            protected Explicit(FieldDescription var1) {
               this.fieldDescription = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.fieldDescription.equals(((Explicit)var1).fieldDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.fieldDescription.hashCode();
            }

            public TerminationHandler make(TypeDescription var1) {
               StringBuilder var2;
               if (!this.fieldDescription.isStatic() && !var1.isAssignableTo(this.fieldDescription.getDeclaringType().asErasure())) {
                  var2 = new StringBuilder();
                  var2.append("Cannot set ");
                  var2.append(this.fieldDescription);
                  var2.append(" from ");
                  var2.append(var1);
                  throw new IllegalStateException(var2.toString());
               } else if (this.fieldDescription.isVisibleTo(var1)) {
                  return new FieldSetting(this.fieldDescription);
               } else {
                  var2 = new StringBuilder();
                  var2.append("Cannot access ");
                  var2.append(this.fieldDescription);
                  var2.append(" from ");
                  var2.append(var1);
                  throw new IllegalStateException(var2.toString());
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Implicit implements Factory {
            private final ElementMatcher<? super FieldDescription> matcher;

            protected Implicit(ElementMatcher<? super FieldDescription> var1) {
               this.matcher = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.matcher.equals(((Implicit)var1).matcher);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.matcher.hashCode();
            }

            public TerminationHandler make(TypeDescription var1) {
               Object var2 = var1;

               do {
                  FieldList var3 = (FieldList)((TypeDefinition)var2).getDeclaredFields().filter(ElementMatchers.isVisibleTo(var1).and(this.matcher));
                  if (var3.size() == 1) {
                     return new FieldSetting((FieldDescription)var3.getOnly());
                  }

                  if (var3.size() == 2) {
                     StringBuilder var4 = new StringBuilder();
                     var4.append(this.matcher);
                     var4.append(" is ambiguous and resolved: ");
                     var4.append(var3);
                     throw new IllegalStateException(var4.toString());
                  }

                  var2 = ((TypeDefinition)var2).getSuperClass();
               } while(var2 != null);

               StringBuilder var5 = new StringBuilder();
               var5.append(this.matcher);
               var5.append(" does not locate any accessible fields for ");
               var5.append(var1);
               throw new IllegalStateException(var5.toString());
            }
         }
      }

      public static enum Simple implements TerminationHandler, Factory {
         private static final Simple[] $VALUES;
         DROPPING,
         IGNORING,
         RETURNING;

         static {
            Simple var0 = new Simple("RETURNING", 0) {
               public StackManipulation toStackManipulation(MethodDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
                  TypeDescription.Generic var5;
                  if (var1.isConstructor()) {
                     var5 = var1.getDeclaringType().asGenericType();
                  } else {
                     var5 = var1.getReturnType();
                  }

                  StackManipulation var6 = var3.assign(var5, var2.getReturnType(), var4);
                  if (var6.isValid()) {
                     return new StackManipulation.Compound(new StackManipulation[]{var6, MethodReturn.of(var2.getReturnType())});
                  } else {
                     StringBuilder var7 = new StringBuilder();
                     var7.append("Cannot return ");
                     var7.append(var1.getReturnType());
                     var7.append(" from ");
                     var7.append(var2);
                     throw new IllegalStateException(var7.toString());
                  }
               }
            };
            RETURNING = var0;
            Simple var2 = new Simple("DROPPING", 1) {
               public StackManipulation toStackManipulation(MethodDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
                  Object var5;
                  if (var1.isConstructor()) {
                     var5 = var1.getDeclaringType();
                  } else {
                     var5 = var1.getReturnType();
                  }

                  return Removal.of((TypeDefinition)var5);
               }
            };
            DROPPING = var2;
            Simple var1 = new Simple("IGNORING", 2) {
               public StackManipulation toStackManipulation(MethodDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
                  return StackManipulation.Trivial.INSTANCE;
               }
            };
            IGNORING = var1;
            $VALUES = new Simple[]{var0, var2, var1};
         }

         private Simple() {
         }

         // $FF: synthetic method
         Simple(Object var3) {
            this();
         }

         public TerminationHandler make(TypeDescription var1) {
            return this;
         }

         public StackManipulation prepare() {
            return StackManipulation.Trivial.INSTANCE;
         }
      }
   }

   public static class WithoutSpecifiedTarget extends MethodCall {
      protected WithoutSpecifiedTarget(MethodLocator.Factory var1) {
         super(var1, MethodCall.TargetHandler.ForSelfOrStaticInvocation.Factory.INSTANCE, Collections.emptyList(), MethodCall.MethodInvoker.ForContextualInvocation.Factory.INSTANCE, MethodCall.TerminationHandler.Simple.RETURNING, Assigner.DEFAULT, Assigner.Typing.STATIC);
      }

      public MethodCall on(Object var1) {
         return this.on(var1, var1.getClass());
      }

      public <T> MethodCall on(T var1, Class<? super T> var2) {
         return new MethodCall(this.methodLocator, new TargetHandler.ForValue.Factory(var1, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(var2)), this.argumentLoaders, new MethodInvoker.ForVirtualInvocation.Factory(TypeDescription.ForLoadedType.of(var2)), this.terminationHandler, this.assigner, this.typing);
      }

      public MethodCall on(StackManipulation var1, Class<?> var2) {
         return this.on(var1, TypeDescription.ForLoadedType.of(var2));
      }

      public MethodCall on(StackManipulation var1, TypeDescription var2) {
         return new MethodCall(this.methodLocator, new TargetHandler.Simple(var2, var1), this.argumentLoaders, new MethodInvoker.ForVirtualInvocation.Factory(var2), this.terminationHandler, this.assigner, this.typing);
      }

      public MethodCall onArgument(int var1) {
         if (var1 >= 0) {
            return new MethodCall(this.methodLocator, new TargetHandler.ForMethodParameter(var1), this.argumentLoaders, MethodCall.MethodInvoker.ForVirtualInvocation.WithImplicitType.INSTANCE, this.terminationHandler, this.assigner, this.typing);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("An argument index cannot be negative: ");
            var2.append(var1);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      public MethodCall onDefault() {
         return new MethodCall(this.methodLocator, MethodCall.TargetHandler.ForSelfOrStaticInvocation.Factory.INSTANCE, this.argumentLoaders, MethodCall.MethodInvoker.ForDefaultMethodInvocation.Factory.INSTANCE, this.terminationHandler, this.assigner, this.typing);
      }

      public MethodCall onField(String var1) {
         return this.onField(var1, FieldLocator.ForClassHierarchy.Factory.INSTANCE);
      }

      public MethodCall onField(String var1, FieldLocator.Factory var2) {
         return new MethodCall(this.methodLocator, new TargetHandler.ForField.Factory(new TargetHandler.ForField.Location.ForImplicitField(var1, var2)), this.argumentLoaders, MethodCall.MethodInvoker.ForVirtualInvocation.WithImplicitType.INSTANCE, this.terminationHandler, this.assigner, this.typing);
      }

      public MethodCall onField(Field var1) {
         return this.onField((FieldDescription)(new FieldDescription.ForLoadedField(var1)));
      }

      public MethodCall onField(FieldDescription var1) {
         return new MethodCall(this.methodLocator, new TargetHandler.ForField.Factory(new TargetHandler.ForField.Location.ForExplicitField(var1)), this.argumentLoaders, MethodCall.MethodInvoker.ForVirtualInvocation.WithImplicitType.INSTANCE, this.terminationHandler, this.assigner, this.typing);
      }

      public MethodCall onMethodCall(MethodCall var1) {
         return new MethodCall(this.methodLocator, new TargetHandler.ForMethodCall.Factory(var1), this.argumentLoaders, MethodCall.MethodInvoker.ForVirtualInvocation.WithImplicitType.INSTANCE, this.terminationHandler, this.assigner, this.typing);
      }

      public MethodCall onSuper() {
         return new MethodCall(this.methodLocator, MethodCall.TargetHandler.ForSelfOrStaticInvocation.Factory.INSTANCE, this.argumentLoaders, MethodCall.MethodInvoker.ForSuperMethodInvocation.Factory.INSTANCE, this.terminationHandler, this.assigner, this.typing);
      }
   }
}
