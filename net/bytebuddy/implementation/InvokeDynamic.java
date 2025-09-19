package net.bytebuddy.implementation;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.method.ParameterList;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.scaffold.FieldLocator;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Removal;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import net.bytebuddy.implementation.bytecode.constant.DoubleConstant;
import net.bytebuddy.implementation.bytecode.constant.FloatConstant;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.implementation.bytecode.constant.LongConstant;
import net.bytebuddy.implementation.bytecode.constant.NullConstant;
import net.bytebuddy.implementation.bytecode.constant.TextConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.ConstantValue;
import net.bytebuddy.utility.JavaConstant;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class InvokeDynamic implements Implementation.Composable {
   protected final List<? extends JavaConstant> arguments;
   protected final Assigner assigner;
   protected final MethodDescription.InDefinedShape bootstrap;
   protected final InvocationProvider invocationProvider;
   protected final TerminationHandler terminationHandler;
   protected final Assigner.Typing typing;

   protected InvokeDynamic(MethodDescription.InDefinedShape var1, List<? extends JavaConstant> var2, InvocationProvider var3, TerminationHandler var4, Assigner var5, Assigner.Typing var6) {
      this.bootstrap = var1;
      this.arguments = var2;
      this.invocationProvider = var3;
      this.terminationHandler = var4;
      this.assigner = var5;
      this.typing = var6;
   }

   public static WithImplicitTarget bootstrap(Constructor<?> var0, List<?> var1) {
      return bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var0)), (List)var1);
   }

   public static WithImplicitTarget bootstrap(Constructor<?> var0, Object... var1) {
      return bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var0)), (Object[])var1);
   }

   public static WithImplicitTarget bootstrap(Method var0, List<?> var1) {
      return bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var0)), (List)var1);
   }

   public static WithImplicitTarget bootstrap(Method var0, Object... var1) {
      return bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var0)), (Object[])var1);
   }

   public static WithImplicitTarget bootstrap(MethodDescription.InDefinedShape var0, List<?> var1) {
      var1 = JavaConstant.Simple.wrap(var1);
      if (var0.isInvokeBootstrap(TypeList.Explicit.of(var1))) {
         return new WithImplicitTarget(var0, var1, new InvocationProvider.Default(), InvokeDynamic.TerminationHandler.RETURNING, Assigner.DEFAULT, Assigner.Typing.STATIC);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Not a valid bootstrap method ");
         var2.append(var0);
         var2.append(" for ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public static WithImplicitTarget bootstrap(MethodDescription.InDefinedShape var0, Object... var1) {
      return bootstrap(var0, Arrays.asList(var1));
   }

   public static WithImplicitArguments lambda(Method var0, Type var1) {
      return lambda((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var0)), (TypeDefinition)TypeDefinition.Sort.describe(var1));
   }

   public static WithImplicitArguments lambda(Method var0, Type var1, MethodGraph.Compiler var2) {
      return lambda((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var0)), (TypeDefinition)TypeDefinition.Sort.describe(var1), var2);
   }

   public static WithImplicitArguments lambda(MethodDescription.InDefinedShape var0, TypeDefinition var1) {
      return lambda(var0, var1, MethodGraph.Compiler.Default.forJavaHierarchy());
   }

   public static WithImplicitArguments lambda(MethodDescription.InDefinedShape var0, TypeDefinition var1, MethodGraph.Compiler var2) {
      StringBuilder var3;
      if (var1.isInterface()) {
         MethodList var4 = (MethodList)var2.compile(var1).listNodes().asMethodList().filter(ElementMatchers.isAbstract());
         if (var4.size() == 1) {
            return bootstrap((MethodDescription.InDefinedShape)(new MethodDescription.Latent(new TypeDescription.Latent("java.lang.invoke.LambdaMetafactory", 1, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), new TypeDescription.Generic[0]), "metafactory", 9, Collections.emptyList(), JavaType.CALL_SITE.getTypeStub().asGenericType(), Arrays.asList(new ParameterDescription.Token(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().asGenericType()), new ParameterDescription.Token(TypeDescription.ForLoadedType.of(String.class).asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_HANDLE.getTypeStub().asGenericType()), new ParameterDescription.Token(JavaType.METHOD_TYPE.getTypeStub().asGenericType())), Collections.emptyList(), Collections.emptyList(), AnnotationValue.UNDEFINED, TypeDescription.Generic.UNDEFINED)), (Object[])(JavaConstant.MethodType.ofSignature((MethodDescription)var4.asDefined().getOnly()), JavaConstant.MethodHandle.of(var0), JavaConstant.MethodType.ofSignature((MethodDescription)var4.getOnly()))).invoke(((MethodDescription.InDefinedShape)var4.asDefined().getOnly()).getInternalName());
         } else {
            var3 = new StringBuilder();
            var3.append(var1);
            var3.append(" does not define exactly one abstract method: ");
            var3.append(var4);
            throw new IllegalArgumentException(var3.toString());
         }
      } else {
         var3 = new StringBuilder();
         var3.append(var1);
         var3.append(" is not an interface type");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public Implementation.Composable andThen(Implementation.Composable var1) {
      return new Implementation.Compound.Composable(new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider, InvokeDynamic.TerminationHandler.DROPPING, this.assigner, this.typing), var1);
   }

   public Implementation andThen(Implementation var1) {
      return new Implementation.Compound(new Implementation[]{new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider, InvokeDynamic.TerminationHandler.DROPPING, this.assigner, this.typing), var1});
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
         TerminationHandler var2 = this.terminationHandler;
         InvokeDynamic var3 = (InvokeDynamic)var1;
         if (!var2.equals(var3.terminationHandler)) {
            return false;
         } else if (!this.typing.equals(var3.typing)) {
            return false;
         } else if (!this.bootstrap.equals(var3.bootstrap)) {
            return false;
         } else if (!this.arguments.equals(var3.arguments)) {
            return false;
         } else if (!this.invocationProvider.equals(var3.invocationProvider)) {
            return false;
         } else {
            return this.assigner.equals(var3.assigner);
         }
      }
   }

   public int hashCode() {
      return (((((this.getClass().hashCode() * 31 + this.bootstrap.hashCode()) * 31 + this.arguments.hashCode()) * 31 + this.invocationProvider.hashCode()) * 31 + this.terminationHandler.hashCode()) * 31 + this.assigner.hashCode()) * 31 + this.typing.hashCode();
   }

   public InstrumentedType prepare(InstrumentedType var1) {
      return this.invocationProvider.prepare(var1);
   }

   public WithImplicitType withArgument(int var1) {
      if (var1 >= 0) {
         return new WithImplicitType.OfArgument(this.bootstrap, this.arguments, this.invocationProvider, this.terminationHandler, this.assigner, this.typing, var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Method parameter indices cannot be negative: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public InvokeDynamic withArgument(int... var1) {
      ArrayList var5 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         int var4 = var1[var2];
         if (var4 < 0) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Method parameter indices cannot be negative: ");
            var6.append(var4);
            throw new IllegalArgumentException(var6.toString());
         }

         var5.add(new InvocationProvider.ArgumentProvider.ForMethodParameter(var4));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var5), this.terminationHandler, this.assigner, this.typing);
   }

   public Implementation.Composable withAssigner(Assigner var1, Assigner.Typing var2) {
      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider, this.terminationHandler, var1, var2);
   }

   public InvokeDynamic withBooleanValue(boolean... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new InvocationProvider.ArgumentProvider.ForBooleanConstant(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withByteValue(byte... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new InvocationProvider.ArgumentProvider.ForByteConstant(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withCharacterValue(char... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new InvocationProvider.ArgumentProvider.ForCharacterConstant(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withDoubleValue(double... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new InvocationProvider.ArgumentProvider.ForDoubleConstant(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withEnumeration(EnumerationDescription... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new InvocationProvider.ArgumentProvider.ForEnumerationValue(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public WithImplicitType withField(String var1) {
      return this.withField((String)var1, (FieldLocator.Factory)FieldLocator.ForClassHierarchy.Factory.INSTANCE);
   }

   public WithImplicitType withField(String var1, FieldLocator.Factory var2) {
      return new WithImplicitType.OfField(this.bootstrap, this.arguments, this.invocationProvider, this.terminationHandler, this.assigner, this.typing, var1, var2);
   }

   public InvokeDynamic withField(FieldLocator.Factory var1, String... var2) {
      ArrayList var5 = new ArrayList(var2.length);
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         var5.add(new InvocationProvider.ArgumentProvider.ForField(var2[var3], var1));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var5), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withField(String... var1) {
      return this.withField((FieldLocator.Factory)FieldLocator.ForClassHierarchy.Factory.INSTANCE, (String[])var1);
   }

   public InvokeDynamic withFloatValue(float... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new InvocationProvider.ArgumentProvider.ForFloatConstant(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withImplicitAndMethodArguments() {
      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(InvokeDynamic.InvocationProvider.ArgumentProvider.ForInterceptedMethodInstanceAndParameters.INSTANCE), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withInstance(ConstantValue... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new InvocationProvider.ArgumentProvider.ForJavaConstant(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withInstance(JavaConstant... var1) {
      return this.withInstance((ConstantValue[])var1);
   }

   public InvokeDynamic withIntegerValue(int... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new InvocationProvider.ArgumentProvider.ForIntegerConstant(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withLongValue(long... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new InvocationProvider.ArgumentProvider.ForLongConstant(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withMethodArguments() {
      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(InvokeDynamic.InvocationProvider.ArgumentProvider.ForInterceptedMethodParameters.INSTANCE), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withNullValue(Class<?>... var1) {
      return this.withNullValue((TypeDescription[])(new TypeList.ForLoadedTypes(var1)).toArray(new TypeDescription[0]));
   }

   public InvokeDynamic withNullValue(TypeDescription... var1) {
      ArrayList var5 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         TypeDescription var4 = var1[var2];
         if (var4.isPrimitive()) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Cannot assign null to primitive type: ");
            var6.append(var4);
            throw new IllegalArgumentException(var6.toString());
         }

         var5.add(new InvocationProvider.ArgumentProvider.ForNullValue(var4));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var5), this.terminationHandler, this.assigner, this.typing);
   }

   public WithImplicitType withReference(Object var1) {
      return new WithImplicitType.OfInstance(this.bootstrap, this.arguments, this.invocationProvider, this.terminationHandler, this.assigner, this.typing, var1);
   }

   public InvokeDynamic withReference(Object... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(InvokeDynamic.InvocationProvider.ArgumentProvider.ForInstance.of(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withShortValue(short... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new InvocationProvider.ArgumentProvider.ForShortConstant(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withThis(Class<?>... var1) {
      return this.withThis((TypeDescription[])(new TypeList.ForLoadedTypes(var1)).toArray(new TypeDescription[0]));
   }

   public InvokeDynamic withThis(TypeDescription... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new InvocationProvider.ArgumentProvider.ForThisInstance(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withType(TypeDescription... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(new InvocationProvider.ArgumentProvider.ForClassConstant(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   public InvokeDynamic withValue(Object... var1) {
      ArrayList var4 = new ArrayList(var1.length);
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         var4.add(InvokeDynamic.InvocationProvider.ArgumentProvider.ConstantPoolWrapper.of(var1[var2]));
      }

      return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArguments(var4), this.terminationHandler, this.assigner, this.typing);
   }

   protected abstract static class AbstractDelegator extends InvokeDynamic {
      protected AbstractDelegator(MethodDescription.InDefinedShape var1, List<? extends JavaConstant> var2, InvocationProvider var3, TerminationHandler var4, Assigner var5, Assigner.Typing var6) {
         super(var1, var2, var3, var4, var5, var6);
      }

      public Implementation andThen(Implementation var1) {
         return this.materialize().andThen(var1);
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return this.materialize().appender(var1);
      }

      protected abstract InvokeDynamic materialize();

      public InstrumentedType prepare(InstrumentedType var1) {
         return this.materialize().prepare(var1);
      }

      public WithImplicitType withArgument(int var1) {
         return this.materialize().withArgument(var1);
      }

      public InvokeDynamic withArgument(int... var1) {
         return this.materialize().withArgument(var1);
      }

      public Implementation.Composable withAssigner(Assigner var1, Assigner.Typing var2) {
         return this.materialize().withAssigner(var1, var2);
      }

      public InvokeDynamic withBooleanValue(boolean... var1) {
         return this.materialize().withBooleanValue(var1);
      }

      public InvokeDynamic withByteValue(byte... var1) {
         return this.materialize().withByteValue(var1);
      }

      public InvokeDynamic withCharacterValue(char... var1) {
         return this.materialize().withCharacterValue(var1);
      }

      public InvokeDynamic withDoubleValue(double... var1) {
         return this.materialize().withDoubleValue(var1);
      }

      public InvokeDynamic withEnumeration(EnumerationDescription... var1) {
         return this.materialize().withEnumeration(var1);
      }

      public WithImplicitType withField(String var1) {
         return this.materialize().withField(var1);
      }

      public WithImplicitType withField(String var1, FieldLocator.Factory var2) {
         return this.materialize().withField(var1, var2);
      }

      public InvokeDynamic withField(FieldLocator.Factory var1, String... var2) {
         return this.materialize().withField(var1, var2);
      }

      public InvokeDynamic withField(String... var1) {
         return this.materialize().withField(var1);
      }

      public InvokeDynamic withFloatValue(float... var1) {
         return this.materialize().withFloatValue(var1);
      }

      public InvokeDynamic withImplicitAndMethodArguments() {
         return this.materialize().withImplicitAndMethodArguments();
      }

      public InvokeDynamic withInstance(JavaConstant... var1) {
         return this.materialize().withInstance(var1);
      }

      public InvokeDynamic withIntegerValue(int... var1) {
         return this.materialize().withIntegerValue(var1);
      }

      public InvokeDynamic withLongValue(long... var1) {
         return this.materialize().withLongValue(var1);
      }

      public InvokeDynamic withMethodArguments() {
         return this.materialize().withMethodArguments();
      }

      public InvokeDynamic withNullValue(Class<?>... var1) {
         return this.materialize().withNullValue(var1);
      }

      public InvokeDynamic withNullValue(TypeDescription... var1) {
         return this.materialize().withNullValue(var1);
      }

      public WithImplicitType withReference(Object var1) {
         return this.materialize().withReference(var1);
      }

      public InvokeDynamic withReference(Object... var1) {
         return this.materialize().withReference(var1);
      }

      public InvokeDynamic withShortValue(short... var1) {
         return this.materialize().withShortValue(var1);
      }

      public InvokeDynamic withThis(Class<?>... var1) {
         return this.materialize().withThis(var1);
      }

      public InvokeDynamic withThis(TypeDescription... var1) {
         return this.materialize().withThis(var1);
      }

      public InvokeDynamic withType(TypeDescription... var1) {
         return this.materialize().withType(var1);
      }

      public InvokeDynamic withValue(Object... var1) {
         return this.materialize().withValue(var1);
      }
   }

   @HashCodeAndEqualsPlugin.Enhance(
      includeSyntheticFields = true
   )
   protected class Appender implements ByteCodeAppender {
      private final TypeDescription instrumentedType;
      final InvokeDynamic this$0;

      public Appender(InvokeDynamic var1, TypeDescription var2) {
         this.this$0 = var1;
         this.instrumentedType = var2;
      }

      public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
         InvocationProvider.Target.Resolved var4 = this.this$0.invocationProvider.make(var3).resolve(this.instrumentedType, this.this$0.assigner, this.this$0.typing);
         return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{var4.getStackManipulation(), MethodInvocation.invoke(this.this$0.bootstrap).dynamic(var4.getInternalName(), var4.getReturnType(), var4.getParameterTypes(), this.this$0.arguments), this.this$0.terminationHandler.resolve(var3, var4.getReturnType(), this.this$0.assigner, this.this$0.typing)})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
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
            Appender var3 = (Appender)var1;
            if (!var2.equals(var3.instrumentedType)) {
               return false;
            } else {
               return this.this$0.equals(var3.this$0);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.this$0.hashCode();
      }
   }

   protected interface InvocationProvider {
      InvocationProvider appendArgument(ArgumentProvider var1);

      InvocationProvider appendArguments(List<ArgumentProvider> var1);

      Target make(MethodDescription var1);

      InstrumentedType prepare(InstrumentedType var1);

      InvocationProvider withNameProvider(NameProvider var1);

      InvocationProvider withReturnTypeProvider(ReturnTypeProvider var1);

      InvocationProvider withoutArguments();

      public interface ArgumentProvider {
         InstrumentedType prepare(InstrumentedType var1);

         Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4);

         public static enum ConstantPoolWrapper {
            private static final ConstantPoolWrapper[] $VALUES;
            BOOLEAN,
            BYTE,
            CHARACTER,
            DOUBLE,
            FLOAT,
            INTEGER,
            LONG,
            SHORT;

            private final TypeDescription primitiveType;
            private final TypeDescription wrapperType;

            static {
               ConstantPoolWrapper var1 = new ConstantPoolWrapper("BOOLEAN", 0, Boolean.TYPE, Boolean.class) {
                  protected ArgumentProvider make(Object var1) {
                     return new WrappingArgumentProvider(this, IntegerConstant.forValue((Boolean)var1));
                  }
               };
               BOOLEAN = var1;
               ConstantPoolWrapper var4 = new ConstantPoolWrapper("BYTE", 1, Byte.TYPE, Byte.class) {
                  protected ArgumentProvider make(Object var1) {
                     return new WrappingArgumentProvider(this, IntegerConstant.forValue((Byte)var1));
                  }
               };
               BYTE = var4;
               ConstantPoolWrapper var2 = new ConstantPoolWrapper("SHORT", 2, Short.TYPE, Short.class) {
                  protected ArgumentProvider make(Object var1) {
                     return new WrappingArgumentProvider(this, IntegerConstant.forValue((Short)var1));
                  }
               };
               SHORT = var2;
               ConstantPoolWrapper var7 = new ConstantPoolWrapper("CHARACTER", 3, Character.TYPE, Character.class) {
                  protected ArgumentProvider make(Object var1) {
                     return new WrappingArgumentProvider(this, IntegerConstant.forValue((Character)var1));
                  }
               };
               CHARACTER = var7;
               ConstantPoolWrapper var5 = new ConstantPoolWrapper("INTEGER", 4, Integer.TYPE, Integer.class) {
                  protected ArgumentProvider make(Object var1) {
                     return new WrappingArgumentProvider(this, IntegerConstant.forValue((Integer)var1));
                  }
               };
               INTEGER = var5;
               ConstantPoolWrapper var6 = new ConstantPoolWrapper("LONG", 5, Long.TYPE, Long.class) {
                  protected ArgumentProvider make(Object var1) {
                     return new WrappingArgumentProvider(this, LongConstant.forValue((Long)var1));
                  }
               };
               LONG = var6;
               ConstantPoolWrapper var0 = new ConstantPoolWrapper("FLOAT", 6, Float.TYPE, Float.class) {
                  protected ArgumentProvider make(Object var1) {
                     return new WrappingArgumentProvider(this, FloatConstant.forValue((Float)var1));
                  }
               };
               FLOAT = var0;
               ConstantPoolWrapper var3 = new ConstantPoolWrapper("DOUBLE", 7, Double.TYPE, Double.class) {
                  protected ArgumentProvider make(Object var1) {
                     return new WrappingArgumentProvider(this, DoubleConstant.forValue((Double)var1));
                  }
               };
               DOUBLE = var3;
               $VALUES = new ConstantPoolWrapper[]{var1, var4, var2, var7, var5, var6, var0, var3};
            }

            private ConstantPoolWrapper(Class var3, Class var4) {
               this.primitiveType = TypeDescription.ForLoadedType.of(var3);
               this.wrapperType = TypeDescription.ForLoadedType.of(var4);
            }

            // $FF: synthetic method
            ConstantPoolWrapper(Class var3, Class var4, Object var5) {
               this(var3, var4);
            }

            public static ArgumentProvider of(Object var0) {
               if (var0 instanceof Boolean) {
                  return BOOLEAN.make(var0);
               } else if (var0 instanceof Byte) {
                  return BYTE.make(var0);
               } else if (var0 instanceof Short) {
                  return SHORT.make(var0);
               } else if (var0 instanceof Character) {
                  return CHARACTER.make(var0);
               } else if (var0 instanceof Integer) {
                  return INTEGER.make(var0);
               } else if (var0 instanceof Long) {
                  return LONG.make(var0);
               } else if (var0 instanceof Float) {
                  return FLOAT.make(var0);
               } else if (var0 instanceof Double) {
                  return DOUBLE.make(var0);
               } else if (var0 instanceof String) {
                  return new ForStringConstant((String)var0);
               } else if (var0 instanceof Class) {
                  return new ForClassConstant(TypeDescription.ForLoadedType.of((Class)var0));
               } else if (var0 instanceof TypeDescription) {
                  return new ForClassConstant((TypeDescription)var0);
               } else if (var0 instanceof Enum) {
                  return new ForEnumerationValue(new EnumerationDescription.ForLoadedEnumeration((Enum)var0));
               } else if (var0 instanceof EnumerationDescription) {
                  return new ForEnumerationValue((EnumerationDescription)var0);
               } else if (JavaType.METHOD_HANDLE.isInstance(var0)) {
                  return new ForJavaConstant(JavaConstant.MethodHandle.ofLoaded(var0));
               } else if (JavaType.METHOD_TYPE.isInstance(var0)) {
                  return new ForJavaConstant(JavaConstant.MethodType.ofLoaded(var0));
               } else {
                  return (ArgumentProvider)(var0 instanceof JavaConstant ? new ForJavaConstant((JavaConstant)var0) : InvokeDynamic.InvocationProvider.ArgumentProvider.ForInstance.of(var0));
               }
            }

            protected abstract ArgumentProvider make(Object var1);

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class WrappingArgumentProvider implements ArgumentProvider {
               private final StackManipulation stackManipulation;
               final ConstantPoolWrapper this$0;

               protected WrappingArgumentProvider(ConstantPoolWrapper var1, StackManipulation var2) {
                  this.this$0 = var1;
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
                     ConstantPoolWrapper var2 = this.this$0;
                     WrappingArgumentProvider var3 = (WrappingArgumentProvider)var1;
                     if (!var2.equals(var3.this$0)) {
                        return false;
                     } else {
                        return this.stackManipulation.equals(var3.stackManipulation);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.this$0.hashCode();
               }

               public InstrumentedType prepare(InstrumentedType var1) {
                  return var1;
               }

               public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
                  return new Resolved.Simple(new StackManipulation.Compound(new StackManipulation[]{this.stackManipulation, var3.assign(this.this$0.primitiveType.asGenericType(), this.this$0.wrapperType.asGenericType(), var4)}), this.this$0.wrapperType);
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForBooleanConstant implements ArgumentProvider {
            private final boolean value;

            protected ForBooleanConstant(boolean var1) {
               this.value = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.value == ((ForBooleanConstant)var1).value;
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.value;
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(IntegerConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Boolean.TYPE));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForByteConstant implements ArgumentProvider {
            private final byte value;

            protected ForByteConstant(byte var1) {
               this.value = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.value == ((ForByteConstant)var1).value;
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.value;
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(IntegerConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Byte.TYPE));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForCharacterConstant implements ArgumentProvider {
            private final char value;

            protected ForCharacterConstant(char var1) {
               this.value = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.value == ((ForCharacterConstant)var1).value;
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.value;
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(IntegerConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Character.TYPE));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForClassConstant implements ArgumentProvider {
            private final TypeDescription typeDescription;

            protected ForClassConstant(TypeDescription var1) {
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
                  return this.typeDescription.equals(((ForClassConstant)var1).typeDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(ClassConstant.of(this.typeDescription), TypeDescription.ForLoadedType.of(Class.class));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForDoubleConstant implements ArgumentProvider {
            private final double value;

            protected ForDoubleConstant(double var1) {
               this.value = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return Double.compare(this.value, ((ForDoubleConstant)var1).value) == 0;
               }
            }

            public int hashCode() {
               int var1 = this.getClass().hashCode();
               long var2 = Double.doubleToLongBits(this.value);
               return var1 * 31 + (int)(var2 ^ var2 >>> 32);
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(DoubleConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Double.TYPE));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForEnumerationValue implements ArgumentProvider {
            private final EnumerationDescription enumerationDescription;

            protected ForEnumerationValue(EnumerationDescription var1) {
               this.enumerationDescription = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.enumerationDescription.equals(((ForEnumerationValue)var1).enumerationDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.enumerationDescription.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(FieldAccess.forEnumeration(this.enumerationDescription), this.enumerationDescription.getEnumerationType());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForField implements ArgumentProvider {
            protected final FieldLocator.Factory fieldLocatorFactory;
            protected final String fieldName;

            protected ForField(String var1, FieldLocator.Factory var2) {
               this.fieldName = var1;
               this.fieldLocatorFactory = var2;
            }

            protected Resolved doResolve(StackManipulation var1, TypeDescription.Generic var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(var1, var2.asErasure());
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  String var2 = this.fieldName;
                  ForField var3 = (ForField)var1;
                  if (!var2.equals(var3.fieldName)) {
                     return false;
                  } else {
                     return this.fieldLocatorFactory.equals(var3.fieldLocatorFactory);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.fieldName.hashCode()) * 31 + this.fieldLocatorFactory.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               FieldLocator.Resolution var5 = this.fieldLocatorFactory.make(var1).locate(this.fieldName);
               if (var5.isResolved()) {
                  if (!var5.getField().isStatic() && var2.isStatic()) {
                     StringBuilder var8 = new StringBuilder();
                     var8.append("Cannot access non-static ");
                     var8.append(var5.getField());
                     var8.append(" from ");
                     var8.append(var2);
                     throw new IllegalStateException(var8.toString());
                  } else {
                     Object var6;
                     if (var5.getField().isStatic()) {
                        var6 = StackManipulation.Trivial.INSTANCE;
                     } else {
                        var6 = MethodVariableAccess.loadThis();
                     }

                     return this.doResolve(new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var6, FieldAccess.forField(var5.getField()).read()}), var5.getField().getType(), var3, var4);
                  }
               } else {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Cannot find a field ");
                  var7.append(this.fieldName);
                  var7.append(" for ");
                  var7.append(var1);
                  throw new IllegalStateException(var7.toString());
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class WithExplicitType extends ForField {
               private final TypeDescription typeDescription;

               protected WithExplicitType(String var1, FieldLocator.Factory var2, TypeDescription var3) {
                  super(var1, var2);
                  this.typeDescription = var3;
               }

               protected Resolved doResolve(StackManipulation var1, TypeDescription.Generic var2, Assigner var3, Assigner.Typing var4) {
                  StackManipulation var6 = var3.assign(var2, this.typeDescription.asGenericType(), var4);
                  if (var6.isValid()) {
                     return new Resolved.Simple(new StackManipulation.Compound(new StackManipulation[]{var1, var6}), this.typeDescription);
                  } else {
                     StringBuilder var5 = new StringBuilder();
                     var5.append("Cannot assign ");
                     var5.append(var2);
                     var5.append(" to ");
                     var5.append(this.typeDescription);
                     throw new IllegalStateException(var5.toString());
                  }
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (!super.equals(var1)) {
                     return false;
                  } else if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.typeDescription.equals(((WithExplicitType)var1).typeDescription);
                  }
               }

               public int hashCode() {
                  return super.hashCode() * 31 + this.typeDescription.hashCode();
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForFloatConstant implements ArgumentProvider {
            private final float value;

            protected ForFloatConstant(float var1) {
               this.value = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return Float.compare(this.value, ((ForFloatConstant)var1).value) == 0;
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + Float.floatToIntBits(this.value);
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(FloatConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Float.TYPE));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForInstance implements ArgumentProvider {
            private static final String FIELD_PREFIX = "invokeDynamic";
            private final TypeDescription fieldType;
            @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.IGNORE)
            private final String name;
            private final Object value;

            protected ForInstance(Object var1, TypeDescription var2) {
               this.value = var1;
               this.fieldType = var2;
               StringBuilder var3 = new StringBuilder();
               var3.append("invokeDynamic$");
               var3.append(RandomString.hashOf(var1));
               this.name = var3.toString();
            }

            protected static ArgumentProvider of(Object var0) {
               return new ForInstance(var0, TypeDescription.ForLoadedType.of(var0.getClass()));
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  Object var2 = this.value;
                  ForInstance var3 = (ForInstance)var1;
                  if (!var2.equals(var3.value)) {
                     return false;
                  } else {
                     return this.fieldType.equals(var3.fieldType);
                  }
               }
            }

            public int hashCode() {
               return (this.getClass().hashCode() * 31 + this.value.hashCode()) * 31 + this.fieldType.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1.withAuxiliaryField(new FieldDescription.Token(this.name, 4169, this.fieldType.asGenericType()), this.value);
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               FieldDescription var5 = (FieldDescription)((FieldList)var1.getDeclaredFields().filter(ElementMatchers.named(this.name))).getOnly();
               StackManipulation var6 = var3.assign(var5.getType(), this.fieldType.asGenericType(), var4);
               if (var6.isValid()) {
                  return new Resolved.Simple(new StackManipulation.Compound(new StackManipulation[]{FieldAccess.forField(var5).read(), var6}), var5.getType().asErasure());
               } else {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Cannot assign ");
                  var7.append(var5);
                  var7.append(" to ");
                  var7.append(this.fieldType);
                  throw new IllegalStateException(var7.toString());
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForIntegerConstant implements ArgumentProvider {
            private final int value;

            protected ForIntegerConstant(int var1) {
               this.value = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.value == ((ForIntegerConstant)var1).value;
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.value;
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(IntegerConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Integer.TYPE));
            }
         }

         public static enum ForInterceptedMethodInstanceAndParameters implements ArgumentProvider {
            private static final ForInterceptedMethodInstanceAndParameters[] $VALUES;
            INSTANCE;

            static {
               ForInterceptedMethodInstanceAndParameters var0 = new ForInterceptedMethodInstanceAndParameters("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForInterceptedMethodInstanceAndParameters[]{var0};
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               StackManipulation var6 = MethodVariableAccess.allArgumentsOf(var2).prependThisReference();
               Object var5;
               if (var2.isStatic()) {
                  var5 = var2.getParameters().asTypeList().asErasures();
               } else {
                  var5 = CompoundList.of((Object)var2.getDeclaringType().asErasure(), (List)var2.getParameters().asTypeList().asErasures());
               }

               return new Resolved.Simple(var6, (List)var5);
            }
         }

         public static enum ForInterceptedMethodParameters implements ArgumentProvider {
            private static final ForInterceptedMethodParameters[] $VALUES;
            INSTANCE;

            static {
               ForInterceptedMethodParameters var0 = new ForInterceptedMethodParameters("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForInterceptedMethodParameters[]{var0};
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(MethodVariableAccess.allArgumentsOf(var2), var2.getParameters().asTypeList().asErasures());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForJavaConstant implements ArgumentProvider {
            private final ConstantValue constant;

            protected ForJavaConstant(ConstantValue var1) {
               this.constant = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.constant.equals(((ForJavaConstant)var1).constant);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.constant.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(this.constant.toStackManipulation(), this.constant.getTypeDescription());
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForLongConstant implements ArgumentProvider {
            private final long value;

            protected ForLongConstant(long var1) {
               this.value = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.value == ((ForLongConstant)var1).value;
               }
            }

            public int hashCode() {
               int var1 = this.getClass().hashCode();
               long var2 = this.value;
               return var1 * 31 + (int)(var2 ^ var2 >>> 32);
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(LongConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Long.TYPE));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForMethodParameter implements ArgumentProvider {
            protected final int index;

            protected ForMethodParameter(int var1) {
               this.index = var1;
            }

            protected Resolved doResolve(StackManipulation var1, TypeDescription.Generic var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(var1, var2.asErasure());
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

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               ParameterList var5 = var2.getParameters();
               if (this.index < var5.size()) {
                  return this.doResolve(MethodVariableAccess.load((ParameterDescription)var5.get(this.index)), ((ParameterDescription)var5.get(this.index)).getType(), var3, var4);
               } else {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("No parameter ");
                  var6.append(this.index);
                  var6.append(" for ");
                  var6.append(var2);
                  throw new IllegalStateException(var6.toString());
               }
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected static class WithExplicitType extends ForMethodParameter {
               private final TypeDescription typeDescription;

               protected WithExplicitType(int var1, TypeDescription var2) {
                  super(var1);
                  this.typeDescription = var2;
               }

               protected Resolved doResolve(StackManipulation var1, TypeDescription.Generic var2, Assigner var3, Assigner.Typing var4) {
                  StackManipulation var6 = var3.assign(var2, this.typeDescription.asGenericType(), var4);
                  if (var6.isValid()) {
                     return new Resolved.Simple(new StackManipulation.Compound(new StackManipulation[]{var1, var6}), this.typeDescription);
                  } else {
                     StringBuilder var5 = new StringBuilder();
                     var5.append("Cannot assign ");
                     var5.append(var2);
                     var5.append(" to ");
                     var5.append(this.typeDescription);
                     throw new IllegalStateException(var5.toString());
                  }
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (!super.equals(var1)) {
                     return false;
                  } else if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     return this.typeDescription.equals(((WithExplicitType)var1).typeDescription);
                  }
               }

               public int hashCode() {
                  return super.hashCode() * 31 + this.typeDescription.hashCode();
               }
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForNullValue implements ArgumentProvider {
            private final TypeDescription typeDescription;

            protected ForNullValue(TypeDescription var1) {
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
                  return this.typeDescription.equals(((ForNullValue)var1).typeDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(NullConstant.INSTANCE, this.typeDescription);
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForShortConstant implements ArgumentProvider {
            private final short value;

            protected ForShortConstant(short var1) {
               this.value = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.value == ((ForShortConstant)var1).value;
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.value;
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(IntegerConstant.forValue(this.value), TypeDescription.ForLoadedType.of(Short.TYPE));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForStringConstant implements ArgumentProvider {
            private final String value;

            protected ForStringConstant(String var1) {
               this.value = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.value.equals(((ForStringConstant)var1).value);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.value.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               return new Resolved.Simple(new TextConstant(this.value), TypeDescription.ForLoadedType.of(String.class));
            }
         }

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForThisInstance implements ArgumentProvider {
            private final TypeDescription typeDescription;

            protected ForThisInstance(TypeDescription var1) {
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
                  return this.typeDescription.equals(((ForThisInstance)var1).typeDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }

            public InstrumentedType prepare(InstrumentedType var1) {
               return var1;
            }

            public Resolved resolve(TypeDescription var1, MethodDescription var2, Assigner var3, Assigner.Typing var4) {
               if (!var2.isStatic()) {
                  if (var1.isAssignableTo(this.typeDescription)) {
                     return new Resolved.Simple(MethodVariableAccess.loadThis(), this.typeDescription);
                  } else {
                     StringBuilder var6 = new StringBuilder();
                     var6.append(var1);
                     var6.append(" is not assignable to ");
                     var6.append(var1);
                     throw new IllegalStateException(var6.toString());
                  }
               } else {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Cannot get this instance from static method: ");
                  var5.append(var2);
                  throw new IllegalStateException(var5.toString());
               }
            }
         }

         public interface Resolved {
            StackManipulation getLoadInstruction();

            List<TypeDescription> getLoadedTypes();

            @HashCodeAndEqualsPlugin.Enhance
            public static class Simple implements Resolved {
               private final List<TypeDescription> loadedTypes;
               private final StackManipulation stackManipulation;

               public Simple(StackManipulation var1, List<TypeDescription> var2) {
                  this.stackManipulation = var1;
                  this.loadedTypes = var2;
               }

               public Simple(StackManipulation var1, TypeDescription var2) {
                  this(var1, Collections.singletonList(var2));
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
                     Simple var3 = (Simple)var1;
                     if (!var2.equals(var3.stackManipulation)) {
                        return false;
                     } else {
                        return this.loadedTypes.equals(var3.loadedTypes);
                     }
                  }
               }

               public StackManipulation getLoadInstruction() {
                  return this.stackManipulation;
               }

               public List<TypeDescription> getLoadedTypes() {
                  return this.loadedTypes;
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.loadedTypes.hashCode();
               }
            }
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Default implements InvocationProvider {
         private final List<ArgumentProvider> argumentProviders;
         private final NameProvider nameProvider;
         private final ReturnTypeProvider returnTypeProvider;

         protected Default() {
            this(InvokeDynamic.InvocationProvider.NameProvider.ForInterceptedMethod.INSTANCE, InvokeDynamic.InvocationProvider.ReturnTypeProvider.ForInterceptedMethod.INSTANCE, Collections.singletonList(InvokeDynamic.InvocationProvider.ArgumentProvider.ForInterceptedMethodInstanceAndParameters.INSTANCE));
         }

         protected Default(NameProvider var1, ReturnTypeProvider var2, List<ArgumentProvider> var3) {
            this.nameProvider = var1;
            this.returnTypeProvider = var2;
            this.argumentProviders = var3;
         }

         public InvocationProvider appendArgument(ArgumentProvider var1) {
            return new Default(this.nameProvider, this.returnTypeProvider, CompoundList.of((List)this.argumentProviders, (Object)var1));
         }

         public InvocationProvider appendArguments(List<ArgumentProvider> var1) {
            return new Default(this.nameProvider, this.returnTypeProvider, CompoundList.of(this.argumentProviders, var1));
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               NameProvider var2 = this.nameProvider;
               Default var3 = (Default)var1;
               if (!var2.equals(var3.nameProvider)) {
                  return false;
               } else if (!this.returnTypeProvider.equals(var3.returnTypeProvider)) {
                  return false;
               } else {
                  return this.argumentProviders.equals(var3.argumentProviders);
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.nameProvider.hashCode()) * 31 + this.returnTypeProvider.hashCode()) * 31 + this.argumentProviders.hashCode();
         }

         public Target make(MethodDescription var1) {
            return new Target(this.nameProvider.resolve(var1), this.returnTypeProvider.resolve(var1), this.argumentProviders, var1);
         }

         public InstrumentedType prepare(InstrumentedType var1) {
            for(Iterator var2 = this.argumentProviders.iterator(); var2.hasNext(); var1 = ((ArgumentProvider)var2.next()).prepare(var1)) {
            }

            return var1;
         }

         public InvocationProvider withNameProvider(NameProvider var1) {
            return new Default(var1, this.returnTypeProvider, this.argumentProviders);
         }

         public InvocationProvider withReturnTypeProvider(ReturnTypeProvider var1) {
            return new Default(this.nameProvider, var1, this.argumentProviders);
         }

         public InvocationProvider withoutArguments() {
            return new Default(this.nameProvider, this.returnTypeProvider, Collections.emptyList());
         }

         @HashCodeAndEqualsPlugin.Enhance
         protected static class Target implements Target {
            private final List<ArgumentProvider> argumentProviders;
            private final MethodDescription instrumentedMethod;
            private final String internalName;
            private final TypeDescription returnType;

            protected Target(String var1, TypeDescription var2, List<ArgumentProvider> var3, MethodDescription var4) {
               this.internalName = var1;
               this.returnType = var2;
               this.argumentProviders = var3;
               this.instrumentedMethod = var4;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  String var2 = this.internalName;
                  Target var3 = (Target)var1;
                  if (!var2.equals(var3.internalName)) {
                     return false;
                  } else if (!this.returnType.equals(var3.returnType)) {
                     return false;
                  } else if (!this.argumentProviders.equals(var3.argumentProviders)) {
                     return false;
                  } else {
                     return this.instrumentedMethod.equals(var3.instrumentedMethod);
                  }
               }
            }

            public int hashCode() {
               return (((this.getClass().hashCode() * 31 + this.internalName.hashCode()) * 31 + this.returnType.hashCode()) * 31 + this.argumentProviders.hashCode()) * 31 + this.instrumentedMethod.hashCode();
            }

            public Target.Resolved resolve(TypeDescription var1, Assigner var2, Assigner.Typing var3) {
               StackManipulation[] var8 = new StackManipulation[this.argumentProviders.size()];
               ArrayList var6 = new ArrayList();
               Iterator var7 = this.argumentProviders.iterator();

               for(int var4 = 0; var7.hasNext(); ++var4) {
                  ArgumentProvider.Resolved var5 = ((ArgumentProvider)var7.next()).resolve(var1, this.instrumentedMethod, var2, var3);
                  var6.addAll(var5.getLoadedTypes());
                  var8[var4] = var5.getLoadInstruction();
               }

               return new Target.Resolved.Simple(new StackManipulation.Compound(var8), this.internalName, this.returnType, var6);
            }
         }
      }

      public interface NameProvider {
         String resolve(MethodDescription var1);

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForExplicitName implements NameProvider {
            private final String internalName;

            protected ForExplicitName(String var1) {
               this.internalName = var1;
            }

            public boolean equals(@MaybeNull Object var1) {
               if (this == var1) {
                  return true;
               } else if (var1 == null) {
                  return false;
               } else if (this.getClass() != var1.getClass()) {
                  return false;
               } else {
                  return this.internalName.equals(((ForExplicitName)var1).internalName);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.internalName.hashCode();
            }

            public String resolve(MethodDescription var1) {
               return this.internalName;
            }
         }

         public static enum ForInterceptedMethod implements NameProvider {
            private static final ForInterceptedMethod[] $VALUES;
            INSTANCE;

            static {
               ForInterceptedMethod var0 = new ForInterceptedMethod("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForInterceptedMethod[]{var0};
            }

            public String resolve(MethodDescription var1) {
               return var1.getInternalName();
            }
         }
      }

      public interface ReturnTypeProvider {
         TypeDescription resolve(MethodDescription var1);

         @HashCodeAndEqualsPlugin.Enhance
         public static class ForExplicitType implements ReturnTypeProvider {
            private final TypeDescription typeDescription;

            protected ForExplicitType(TypeDescription var1) {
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
                  return this.typeDescription.equals(((ForExplicitType)var1).typeDescription);
               }
            }

            public int hashCode() {
               return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
            }

            public TypeDescription resolve(MethodDescription var1) {
               return this.typeDescription;
            }
         }

         public static enum ForInterceptedMethod implements ReturnTypeProvider {
            private static final ForInterceptedMethod[] $VALUES;
            INSTANCE;

            static {
               ForInterceptedMethod var0 = new ForInterceptedMethod("INSTANCE", 0);
               INSTANCE = var0;
               $VALUES = new ForInterceptedMethod[]{var0};
            }

            public TypeDescription resolve(MethodDescription var1) {
               return var1.getReturnType().asErasure();
            }
         }
      }

      public interface Target {
         Resolved resolve(TypeDescription var1, Assigner var2, Assigner.Typing var3);

         public interface Resolved {
            String getInternalName();

            List<TypeDescription> getParameterTypes();

            TypeDescription getReturnType();

            StackManipulation getStackManipulation();

            @HashCodeAndEqualsPlugin.Enhance
            public static class Simple implements Resolved {
               private final String internalName;
               private final List<TypeDescription> parameterTypes;
               private final TypeDescription returnType;
               private final StackManipulation stackManipulation;

               public Simple(StackManipulation var1, String var2, TypeDescription var3, List<TypeDescription> var4) {
                  this.stackManipulation = var1;
                  this.internalName = var2;
                  this.returnType = var3;
                  this.parameterTypes = var4;
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     String var2 = this.internalName;
                     Simple var3 = (Simple)var1;
                     if (!var2.equals(var3.internalName)) {
                        return false;
                     } else if (!this.stackManipulation.equals(var3.stackManipulation)) {
                        return false;
                     } else if (!this.returnType.equals(var3.returnType)) {
                        return false;
                     } else {
                        return this.parameterTypes.equals(var3.parameterTypes);
                     }
                  }
               }

               public String getInternalName() {
                  return this.internalName;
               }

               public List<TypeDescription> getParameterTypes() {
                  return this.parameterTypes;
               }

               public TypeDescription getReturnType() {
                  return this.returnType;
               }

               public StackManipulation getStackManipulation() {
                  return this.stackManipulation;
               }

               public int hashCode() {
                  return (((this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.internalName.hashCode()) * 31 + this.returnType.hashCode()) * 31 + this.parameterTypes.hashCode();
               }
            }
         }
      }
   }

   protected static enum TerminationHandler {
      private static final TerminationHandler[] $VALUES;
      DROPPING,
      RETURNING;

      static {
         TerminationHandler var0 = new TerminationHandler("RETURNING", 0) {
            protected StackManipulation resolve(MethodDescription var1, TypeDescription var2, Assigner var3, Assigner.Typing var4) {
               StackManipulation var5 = var3.assign(var2.asGenericType(), var1.getReturnType(), var4);
               if (var5.isValid()) {
                  return new StackManipulation.Compound(new StackManipulation[]{var5, MethodReturn.of(var1.getReturnType())});
               } else {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Cannot return ");
                  var6.append(var2);
                  var6.append(" from ");
                  var6.append(var1);
                  throw new IllegalStateException(var6.toString());
               }
            }
         };
         RETURNING = var0;
         TerminationHandler var1 = new TerminationHandler("DROPPING", 1) {
            protected StackManipulation resolve(MethodDescription var1, TypeDescription var2, Assigner var3, Assigner.Typing var4) {
               return Removal.of(var2);
            }
         };
         DROPPING = var1;
         $VALUES = new TerminationHandler[]{var0, var1};
      }

      private TerminationHandler() {
      }

      // $FF: synthetic method
      TerminationHandler(Object var3) {
         this();
      }

      protected abstract StackManipulation resolve(MethodDescription var1, TypeDescription var2, Assigner var3, Assigner.Typing var4);
   }

   public static class WithImplicitArguments extends AbstractDelegator {
      protected WithImplicitArguments(MethodDescription.InDefinedShape var1, List<? extends JavaConstant> var2, InvocationProvider var3, TerminationHandler var4, Assigner var5, Assigner.Typing var6) {
         super(var1, var2, var3, var4, var5, var6);
      }

      protected InvokeDynamic materialize() {
         return this.withoutArguments();
      }

      public WithImplicitArguments withAssigner(Assigner var1, Assigner.Typing var2) {
         return new WithImplicitArguments(this.bootstrap, this.arguments, this.invocationProvider, this.terminationHandler, var1, var2);
      }

      public InvokeDynamic withoutArguments() {
         return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.withoutArguments(), this.terminationHandler, this.assigner, this.typing);
      }
   }

   public static class WithImplicitTarget extends WithImplicitArguments {
      protected WithImplicitTarget(MethodDescription.InDefinedShape var1, List<? extends JavaConstant> var2, InvocationProvider var3, TerminationHandler var4, Assigner var5, Assigner.Typing var6) {
         super(var1, var2, var3, var4, var5, var6);
      }

      public WithImplicitArguments invoke(Class<?> var1) {
         return this.invoke(TypeDescription.ForLoadedType.of(var1));
      }

      public WithImplicitArguments invoke(String var1) {
         return new WithImplicitArguments(this.bootstrap, this.arguments, this.invocationProvider.withNameProvider(new InvocationProvider.NameProvider.ForExplicitName(var1)), this.terminationHandler, this.assigner, this.typing);
      }

      public WithImplicitArguments invoke(String var1, Class<?> var2) {
         return this.invoke(var1, TypeDescription.ForLoadedType.of(var2));
      }

      public WithImplicitArguments invoke(String var1, TypeDescription var2) {
         return new WithImplicitArguments(this.bootstrap, this.arguments, this.invocationProvider.withNameProvider(new InvocationProvider.NameProvider.ForExplicitName(var1)).withReturnTypeProvider(new InvocationProvider.ReturnTypeProvider.ForExplicitType(var2)), this.terminationHandler, this.assigner, this.typing);
      }

      public WithImplicitArguments invoke(TypeDescription var1) {
         return new WithImplicitArguments(this.bootstrap, this.arguments, this.invocationProvider.withReturnTypeProvider(new InvocationProvider.ReturnTypeProvider.ForExplicitType(var1)), this.terminationHandler, this.assigner, this.typing);
      }
   }

   public abstract static class WithImplicitType extends AbstractDelegator {
      protected WithImplicitType(MethodDescription.InDefinedShape var1, List<? extends JavaConstant> var2, InvocationProvider var3, TerminationHandler var4, Assigner var5, Assigner.Typing var6) {
         super(var1, var2, var3, var4, var5, var6);
      }

      public InvokeDynamic as(Class<?> var1) {
         return this.as(TypeDescription.ForLoadedType.of(var1));
      }

      public abstract InvokeDynamic as(TypeDescription var1);

      protected static class OfArgument extends WithImplicitType {
         private final int index;

         protected OfArgument(MethodDescription.InDefinedShape var1, List<? extends JavaConstant> var2, InvocationProvider var3, TerminationHandler var4, Assigner var5, Assigner.Typing var6, int var7) {
            super(var1, var2, var3, var4, var5, var6);
            this.index = var7;
         }

         public InvokeDynamic as(TypeDescription var1) {
            return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(new InvocationProvider.ArgumentProvider.ForMethodParameter.WithExplicitType(this.index, var1)), this.terminationHandler, this.assigner, this.typing);
         }

         protected InvokeDynamic materialize() {
            return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(new InvocationProvider.ArgumentProvider.ForMethodParameter(this.index)), this.terminationHandler, this.assigner, this.typing);
         }
      }

      protected static class OfField extends WithImplicitType {
         private final FieldLocator.Factory fieldLocatorFactory;
         private final String fieldName;

         protected OfField(MethodDescription.InDefinedShape var1, List<? extends JavaConstant> var2, InvocationProvider var3, TerminationHandler var4, Assigner var5, Assigner.Typing var6, String var7, FieldLocator.Factory var8) {
            super(var1, var2, var3, var4, var5, var6);
            this.fieldName = var7;
            this.fieldLocatorFactory = var8;
         }

         public InvokeDynamic as(TypeDescription var1) {
            return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(new InvocationProvider.ArgumentProvider.ForField.WithExplicitType(this.fieldName, this.fieldLocatorFactory, var1)), this.terminationHandler, this.assigner, this.typing);
         }

         protected InvokeDynamic materialize() {
            return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(new InvocationProvider.ArgumentProvider.ForField(this.fieldName, this.fieldLocatorFactory)), this.terminationHandler, this.assigner, this.typing);
         }
      }

      protected static class OfInstance extends WithImplicitType {
         private final InvocationProvider.ArgumentProvider argumentProvider;
         private final Object value;

         protected OfInstance(MethodDescription.InDefinedShape var1, List<? extends JavaConstant> var2, InvocationProvider var3, TerminationHandler var4, Assigner var5, Assigner.Typing var6, Object var7) {
            super(var1, var2, var3, var4, var5, var6);
            this.value = var7;
            this.argumentProvider = InvokeDynamic.InvocationProvider.ArgumentProvider.ForInstance.of(var7);
         }

         public InvokeDynamic as(TypeDescription var1) {
            if (var1.asBoxed().isInstance(this.value)) {
               return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(new InvocationProvider.ArgumentProvider.ForInstance(this.value, var1)), this.terminationHandler, this.assigner, this.typing);
            } else {
               StringBuilder var2 = new StringBuilder();
               var2.append(this.value);
               var2.append(" is not of type ");
               var2.append(var1);
               throw new IllegalArgumentException(var2.toString());
            }
         }

         protected InvokeDynamic materialize() {
            return new InvokeDynamic(this.bootstrap, this.arguments, this.invocationProvider.appendArgument(this.argumentProvider), this.terminationHandler, this.assigner, this.typing);
         }
      }
   }
}
