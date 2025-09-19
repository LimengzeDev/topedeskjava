package net.bytebuddy;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.reflect.Type;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.bytebuddy.build.HashCodeAndEqualsPlugin.Enhance;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.modifier.EnumerationState;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Ownership;
import net.bytebuddy.description.modifier.TypeManifestation;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.modifier.ModifierContributor.Resolver;
import net.bytebuddy.description.type.PackageDescription;
import net.bytebuddy.description.type.RecordComponentDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.description.type.TypeDefinition.Sort;
import net.bytebuddy.description.type.TypeDescription.ArrayProjection;
import net.bytebuddy.description.type.TypeDescription.ForLoadedType;
import net.bytebuddy.description.type.TypeDescription.Generic;
import net.bytebuddy.description.type.TypeDescription.Generic.Builder;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.TargetType;
import net.bytebuddy.dynamic.VisibilityBridgeStrategy;
import net.bytebuddy.dynamic.ClassFileLocator.ForClassLoader;
import net.bytebuddy.dynamic.Transformer.NoOp;
import net.bytebuddy.dynamic.scaffold.ClassWriterStrategy;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.dynamic.scaffold.MethodRegistry;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.MethodGraph.Compiler;
import net.bytebuddy.dynamic.scaffold.inline.DecoratingDynamicTypeBuilder;
import net.bytebuddy.dynamic.scaffold.inline.MethodNameTransformer;
import net.bytebuddy.dynamic.scaffold.inline.RebaseDynamicTypeBuilder;
import net.bytebuddy.dynamic.scaffold.inline.RedefinitionDynamicTypeBuilder;
import net.bytebuddy.dynamic.scaffold.inline.MethodNameTransformer.Suffixing;
import net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy;
import net.bytebuddy.dynamic.scaffold.subclass.SubclassDynamicTypeBuilder;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.MethodCall;
import net.bytebuddy.implementation.SuperMethodCall;
import net.bytebuddy.implementation.Implementation.Context.Default.Factory;
import net.bytebuddy.implementation.attribute.AnnotationRetention;
import net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import net.bytebuddy.implementation.attribute.AnnotationValueFilter.Default;
import net.bytebuddy.implementation.attribute.MethodAttributeAppender.ForInstrumentedMethod;
import net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.implementation.bytecode.Duplication;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.TypeCreation;
import net.bytebuddy.implementation.bytecode.StackManipulation.Trivial;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.assign.TypeCasting;
import net.bytebuddy.implementation.bytecode.assign.Assigner.Typing;
import net.bytebuddy.implementation.bytecode.collection.ArrayFactory;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.implementation.bytecode.constant.TextConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.implementation.bytecode.member.MethodReturn;
import net.bytebuddy.implementation.bytecode.member.MethodVariableAccess;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.matcher.LatentMatcher;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.GraalImageCode;
import net.bytebuddy.utility.JavaType;
import net.bytebuddy.utility.RandomString;
import net.bytebuddy.utility.JavaConstant.MethodHandle;
import net.bytebuddy.utility.JavaConstant.Simple;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.privilege.GetSystemPropertyAction;

@Enhance
public class ByteBuddy {
   private static final boolean ACCESS_CONTROLLER;
   private static final String BYTE_BUDDY_DEFAULT_CONTEXT_NAME = "synthetic";
   private static final String BYTE_BUDDY_DEFAULT_PREFIX = "ByteBuddy";
   private static final String BYTE_BUDDY_DEFAULT_SUFFIX = "auxiliary";
   @MaybeNull
   private static final AuxiliaryType.NamingStrategy DEFAULT_AUXILIARY_NAMING_STRATEGY;
   @MaybeNull
   private static final Implementation.Context.Factory DEFAULT_IMPLEMENTATION_CONTEXT_FACTORY;
   public static final String DEFAULT_NAMING_PROPERTY = "net.bytebuddy.naming";
   @MaybeNull
   private static final NamingStrategy DEFAULT_NAMING_STRATEGY;
   protected final AnnotationRetention annotationRetention;
   protected final AnnotationValueFilter.Factory annotationValueFilterFactory;
   protected final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy;
   protected final ClassFileVersion classFileVersion;
   protected final ClassWriterStrategy classWriterStrategy;
   protected final LatentMatcher<? super MethodDescription> ignoredMethods;
   protected final Implementation.Context.Factory implementationContextFactory;
   protected final InstrumentedType.Factory instrumentedTypeFactory;
   protected final MethodGraph.Compiler methodGraphCompiler;
   protected final NamingStrategy namingStrategy;
   protected final TypeValidation typeValidation;
   protected final VisibilityBridgeStrategy visibilityBridgeStrategy;

   static {
      boolean var0 = false;
      Object var4 = null;

      label35: {
         try {
            Class.forName("java.security.AccessController", false, (ClassLoader)null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("net.bytebuddy.securitymanager", "true"));
            break label35;
         } catch (ClassNotFoundException var7) {
         } catch (SecurityException var8) {
            var0 = true;
         }

         ACCESS_CONTROLLER = var0;
      }

      String var3 = (String)doPrivileged(new GetSystemPropertyAction("net.bytebuddy.naming"));
      Implementation.Context.Default.Factory.WithFixedSuffix var5;
      AuxiliaryType.NamingStrategy.Suffixing var9;
      if (var3 == null) {
         if (GraalImageCode.getCurrent().isDefined()) {
            var4 = new NamingStrategy.Suffixing("ByteBuddy", new NamingStrategy.Suffixing.BaseNameResolver.WithCallerSuffix(NamingStrategy.Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE), "net.bytebuddy.renamed");
            var9 = new AuxiliaryType.NamingStrategy.Suffixing("auxiliary");
            var5 = new Implementation.Context.Default.Factory.WithFixedSuffix("synthetic");
         } else {
            var9 = null;
            var5 = null;
         }
      } else if (var3.equalsIgnoreCase("fixed")) {
         var4 = new NamingStrategy.Suffixing("ByteBuddy", NamingStrategy.Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE, "net.bytebuddy.renamed");
         var9 = new AuxiliaryType.NamingStrategy.Suffixing("auxiliary");
         var5 = new Implementation.Context.Default.Factory.WithFixedSuffix("synthetic");
      } else if (var3.equalsIgnoreCase("caller")) {
         var4 = new NamingStrategy.Suffixing("ByteBuddy", new NamingStrategy.Suffixing.BaseNameResolver.WithCallerSuffix(NamingStrategy.Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE), "net.bytebuddy.renamed");
         var9 = new AuxiliaryType.NamingStrategy.Suffixing("auxiliary");
         var5 = new Implementation.Context.Default.Factory.WithFixedSuffix("synthetic");
      } else {
         long var1;
         try {
            var1 = Long.parseLong(var3);
         } catch (Exception var6) {
            StringBuilder var10 = new StringBuilder();
            var10.append("'net.bytebuddy.naming' is set to an unknown, non-numeric value: ");
            var10.append(var3);
            throw new IllegalStateException(var10.toString());
         }

         var4 = new NamingStrategy.SuffixingRandom("ByteBuddy", NamingStrategy.Suffixing.BaseNameResolver.ForUnnamedType.INSTANCE, "net.bytebuddy.renamed", new RandomString(8, new Random(var1)));
         var9 = new AuxiliaryType.NamingStrategy.Suffixing("auxiliary");
         var5 = new Implementation.Context.Default.Factory.WithFixedSuffix("synthetic");
      }

      DEFAULT_NAMING_STRATEGY = (NamingStrategy)var4;
      DEFAULT_AUXILIARY_NAMING_STRATEGY = var9;
      DEFAULT_IMPLEMENTATION_CONTEXT_FACTORY = var5;
   }

   public ByteBuddy() {
      this(ClassFileVersion.ofThisVm(ClassFileVersion.JAVA_V5));
   }

   public ByteBuddy(ClassFileVersion var1) {
      NamingStrategy var3 = DEFAULT_NAMING_STRATEGY;
      Object var2 = var3;
      if (var3 == null) {
         var2 = new NamingStrategy.SuffixingRandom("ByteBuddy");
      }

      AuxiliaryType.NamingStrategy var4 = DEFAULT_AUXILIARY_NAMING_STRATEGY;
      Object var8 = var4;
      if (var4 == null) {
         var8 = new AuxiliaryType.NamingStrategy.SuffixingRandom("auxiliary");
      }

      AnnotationValueFilter.Default var7 = Default.APPEND_DEFAULTS;
      AnnotationRetention var6 = AnnotationRetention.ENABLED;
      Implementation.Context.Factory var5 = DEFAULT_IMPLEMENTATION_CONTEXT_FACTORY;
      Object var9 = var5;
      if (var5 == null) {
         var9 = Factory.INSTANCE;
      }

      this(var1, (NamingStrategy)var2, (AuxiliaryType.NamingStrategy)var8, var7, var6, (Implementation.Context.Factory)var9, Compiler.DEFAULT, net.bytebuddy.dynamic.scaffold.InstrumentedType.Factory.Default.MODIFIABLE, TypeValidation.ENABLED, net.bytebuddy.dynamic.VisibilityBridgeStrategy.Default.ALWAYS, net.bytebuddy.dynamic.scaffold.ClassWriterStrategy.Default.CONSTANT_POOL_RETAINING, new LatentMatcher.Resolved(ElementMatchers.isSynthetic().or(ElementMatchers.isDefaultFinalizer())));
   }

   protected ByteBuddy(ClassFileVersion var1, NamingStrategy var2, AuxiliaryType.NamingStrategy var3, AnnotationValueFilter.Factory var4, AnnotationRetention var5, Implementation.Context.Factory var6, MethodGraph.Compiler var7, InstrumentedType.Factory var8, TypeValidation var9, VisibilityBridgeStrategy var10, ClassWriterStrategy var11, LatentMatcher<? super MethodDescription> var12) {
      this.classFileVersion = var1;
      this.namingStrategy = var2;
      this.auxiliaryTypeNamingStrategy = var3;
      this.annotationValueFilterFactory = var4;
      this.annotationRetention = var5;
      this.implementationContextFactory = var6;
      this.methodGraphCompiler = var7;
      this.instrumentedTypeFactory = var8;
      this.typeValidation = var9;
      this.visibilityBridgeStrategy = var10;
      this.classWriterStrategy = var11;
      this.ignoredMethods = var12;
   }

   @net.bytebuddy.build.AccessControllerPlugin.Enhance
   @MaybeNull
   private static <T> T doPrivileged(PrivilegedAction<T> var0) {
      return ACCESS_CONTROLLER ? AccessController.doPrivileged(var0) : var0.run();
   }

   public <T> DynamicType.Builder<T> decorate(Class<T> var1) {
      return this.decorate(var1, ForClassLoader.of(var1.getClassLoader()));
   }

   public <T> DynamicType.Builder<T> decorate(Class<T> var1, ClassFileLocator var2) {
      return this.decorate(ForLoadedType.of(var1), var2);
   }

   public <T> DynamicType.Builder<T> decorate(TypeDescription var1, ClassFileLocator var2) {
      if (!var1.isArray() && !var1.isPrimitive()) {
         return new DecoratingDynamicTypeBuilder(var1, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.classWriterStrategy, this.ignoredMethods, var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot decorate array or primitive type: ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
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
         AnnotationRetention var2 = this.annotationRetention;
         ByteBuddy var3 = (ByteBuddy)var1;
         if (!var2.equals(var3.annotationRetention)) {
            return false;
         } else if (!this.typeValidation.equals(var3.typeValidation)) {
            return false;
         } else if (!this.classFileVersion.equals(var3.classFileVersion)) {
            return false;
         } else if (!this.namingStrategy.equals(var3.namingStrategy)) {
            return false;
         } else if (!this.auxiliaryTypeNamingStrategy.equals(var3.auxiliaryTypeNamingStrategy)) {
            return false;
         } else if (!this.annotationValueFilterFactory.equals(var3.annotationValueFilterFactory)) {
            return false;
         } else if (!this.implementationContextFactory.equals(var3.implementationContextFactory)) {
            return false;
         } else if (!this.methodGraphCompiler.equals(var3.methodGraphCompiler)) {
            return false;
         } else if (!this.instrumentedTypeFactory.equals(var3.instrumentedTypeFactory)) {
            return false;
         } else if (!this.ignoredMethods.equals(var3.ignoredMethods)) {
            return false;
         } else if (!this.visibilityBridgeStrategy.equals(var3.visibilityBridgeStrategy)) {
            return false;
         } else {
            return this.classWriterStrategy.equals(var3.classWriterStrategy);
         }
      }
   }

   public int hashCode() {
      return (((((((((((this.getClass().hashCode() * 31 + this.classFileVersion.hashCode()) * 31 + this.namingStrategy.hashCode()) * 31 + this.auxiliaryTypeNamingStrategy.hashCode()) * 31 + this.annotationValueFilterFactory.hashCode()) * 31 + this.annotationRetention.hashCode()) * 31 + this.implementationContextFactory.hashCode()) * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.instrumentedTypeFactory.hashCode()) * 31 + this.ignoredMethods.hashCode()) * 31 + this.typeValidation.hashCode()) * 31 + this.visibilityBridgeStrategy.hashCode()) * 31 + this.classWriterStrategy.hashCode();
   }

   public ByteBuddy ignore(ElementMatcher<? super MethodDescription> var1) {
      return this.ignore((LatentMatcher)(new LatentMatcher.Resolved(var1)));
   }

   public ByteBuddy ignore(LatentMatcher<? super MethodDescription> var1) {
      return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, var1);
   }

   public DynamicType.Builder<? extends Annotation> makeAnnotation() {
      return new SubclassDynamicTypeBuilder(this.instrumentedTypeFactory.subclass(this.namingStrategy.subclass(net.bytebuddy.description.type.TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Annotation.class)), Resolver.of(new ModifierContributor.ForType[]{Visibility.PUBLIC, TypeManifestation.ANNOTATION}).resolve(), net.bytebuddy.description.type.TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)).withInterfaces(new TypeList.Generic.Explicit(new TypeDefinition[]{net.bytebuddy.description.type.TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Annotation.class)})), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy.Default.NO_CONSTRUCTORS);
   }

   public DynamicType.Builder<? extends Enum<?>> makeEnumeration(Collection<? extends String> var1) {
      if (!var1.isEmpty()) {
         TypeDescription.Generic var2 = Builder.parameterizedType(Enum.class, new Type[]{TargetType.class}).build();
         return (new SubclassDynamicTypeBuilder(this.instrumentedTypeFactory.subclass(this.namingStrategy.subclass(var2), Resolver.of(new ModifierContributor.ForType[]{Visibility.PUBLIC, TypeManifestation.FINAL, EnumerationState.ENUMERATION}).resolve(), var2), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy.Default.NO_CONSTRUCTORS)).defineConstructor(new ModifierContributor.ForMethod[]{Visibility.PRIVATE}).withParameters(new Type[]{String.class, Integer.TYPE}).intercept(SuperMethodCall.INSTANCE).defineMethod("valueOf", TargetType.class, new ModifierContributor.ForMethod[]{Visibility.PUBLIC, Ownership.STATIC}).withParameters(new Type[]{String.class}).intercept(MethodCall.invoke((MethodDescription)((MethodList)var2.getDeclaredMethods().filter(ElementMatchers.named("valueOf").and(ElementMatchers.takesArguments(new Class[]{Class.class, String.class})))).getOnly()).withOwnType().withArgument(new int[]{0}).withAssigner(Assigner.DEFAULT, Typing.DYNAMIC)).defineMethod("values", TargetType[].class, new ModifierContributor.ForMethod[]{Visibility.PUBLIC, Ownership.STATIC}).intercept(new EnumerationImplementation(new ArrayList(var1)));
      } else {
         throw new IllegalArgumentException("Require at least one enumeration constant");
      }
   }

   public DynamicType.Builder<? extends Enum<?>> makeEnumeration(String... var1) {
      return this.makeEnumeration((Collection)Arrays.asList(var1));
   }

   public DynamicType.Builder<?> makeInterface() {
      return this.makeInterface((Collection)Collections.emptyList());
   }

   public <T> DynamicType.Builder<T> makeInterface(Class<T> var1) {
      return this.makeInterface(Collections.singletonList(var1));
   }

   public DynamicType.Builder<?> makeInterface(Collection<? extends TypeDefinition> var1) {
      return this.subclass((Class)Object.class, net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy.Default.NO_CONSTRUCTORS).implement(var1).modifiers(new ModifierContributor.ForType[]{TypeManifestation.INTERFACE, Visibility.PUBLIC});
   }

   public DynamicType.Builder<?> makeInterface(List<? extends Type> var1) {
      return this.makeInterface((Collection)(new TypeList.Generic.ForLoadedTypes(var1)));
   }

   public DynamicType.Builder<?> makeInterface(Type... var1) {
      return this.makeInterface(Arrays.asList(var1));
   }

   public DynamicType.Builder<?> makeInterface(TypeDefinition... var1) {
      return this.makeInterface((Collection)Arrays.asList(var1));
   }

   public DynamicType.Builder<?> makePackage(String var1) {
      InstrumentedType.Factory var2 = this.instrumentedTypeFactory;
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(".");
      var3.append("package-info");
      return new SubclassDynamicTypeBuilder(var2.subclass(var3.toString(), 5632, net.bytebuddy.description.type.TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy.Default.NO_CONSTRUCTORS);
   }

   public DynamicType.Builder<?> makeRecord() {
      TypeDescription.Generic var1 = net.bytebuddy.dynamic.scaffold.InstrumentedType.Default.of(JavaType.RECORD.getTypeStub().getName(), net.bytebuddy.description.type.TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), new ModifierContributor.ForType[]{Visibility.PUBLIC}).withMethod(new MethodDescription.Token(4)).withMethod(new MethodDescription.Token("hashCode", 1025, ForLoadedType.of(Integer.TYPE).asGenericType())).withMethod(new MethodDescription.Token("equals", 1025, ForLoadedType.of(Boolean.TYPE).asGenericType(), Collections.singletonList(net.bytebuddy.description.type.TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class)))).withMethod(new MethodDescription.Token("toString", 1025, ForLoadedType.of(String.class).asGenericType())).asGenericType();
      return (new SubclassDynamicTypeBuilder(this.instrumentedTypeFactory.subclass(this.namingStrategy.subclass(var1), 17, var1).withRecord(true), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, ByteBuddy.RecordConstructorStrategy.INSTANCE)).method(ElementMatchers.isHashCode()).intercept(ByteBuddy.RecordObjectMethod.HASH_CODE).method(ElementMatchers.isEquals()).intercept(ByteBuddy.RecordObjectMethod.EQUALS).method(ElementMatchers.isToString()).intercept(ByteBuddy.RecordObjectMethod.TO_STRING);
   }

   public <T> DynamicType.Builder<T> rebase(Class<T> var1) {
      return this.rebase(var1, ForClassLoader.of(var1.getClassLoader()));
   }

   public <T> DynamicType.Builder<T> rebase(Class<T> var1, ClassFileLocator var2) {
      return this.rebase(ForLoadedType.of(var1), var2);
   }

   public <T> DynamicType.Builder<T> rebase(Class<T> var1, ClassFileLocator var2, MethodNameTransformer var3) {
      return this.rebase(ForLoadedType.of(var1), var2, var3);
   }

   public DynamicType.Builder<?> rebase(Package var1, ClassFileLocator var2) {
      return this.rebase((PackageDescription)(new PackageDescription.ForLoadedPackage(var1)), var2);
   }

   public DynamicType.Builder<?> rebase(PackageDescription var1, ClassFileLocator var2) {
      return this.rebase((TypeDescription)(new TypeDescription.ForPackageDescription(var1)), var2);
   }

   public <T> DynamicType.Builder<T> rebase(TypeDescription var1, ClassFileLocator var2) {
      return this.rebase(var1, var2, Suffixing.withRandomSuffix());
   }

   public <T> DynamicType.Builder<T> rebase(TypeDescription var1, ClassFileLocator var2, MethodNameTransformer var3) {
      if (!var1.isArray() && !var1.isPrimitive()) {
         return new RebaseDynamicTypeBuilder(this.instrumentedTypeFactory.represent(var1), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, var1, var2, var3);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Cannot rebase array or primitive type: ");
         var4.append(var1);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public <T> DynamicType.Builder<T> redefine(Class<T> var1) {
      return this.redefine(var1, ForClassLoader.of(var1.getClassLoader()));
   }

   public <T> DynamicType.Builder<T> redefine(Class<T> var1, ClassFileLocator var2) {
      return this.redefine(ForLoadedType.of(var1), var2);
   }

   public <T> DynamicType.Builder<T> redefine(TypeDescription var1, ClassFileLocator var2) {
      if (!var1.isArray() && !var1.isPrimitive()) {
         return new RedefinitionDynamicTypeBuilder(this.instrumentedTypeFactory.represent(var1), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, var1, var2);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot redefine array or primitive type: ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public <T> DynamicType.Builder<T> subclass(Class<T> var1) {
      return this.subclass((TypeDefinition)ForLoadedType.of(var1));
   }

   public <T> DynamicType.Builder<T> subclass(Class<T> var1, ConstructorStrategy var2) {
      return this.subclass((TypeDefinition)ForLoadedType.of(var1), var2);
   }

   public DynamicType.Builder<?> subclass(Type var1) {
      return this.subclass((TypeDefinition)Sort.describe(var1));
   }

   public DynamicType.Builder<?> subclass(Type var1, ConstructorStrategy var2) {
      return this.subclass((TypeDefinition)Sort.describe(var1), var2);
   }

   public DynamicType.Builder<?> subclass(TypeDefinition var1) {
      return this.subclass((TypeDefinition)var1, net.bytebuddy.dynamic.scaffold.subclass.ConstructorStrategy.Default.IMITATE_SUPER_CLASS_OPENING);
   }

   public DynamicType.Builder<?> subclass(TypeDefinition var1, ConstructorStrategy var2) {
      if (!var1.isPrimitive() && !var1.isArray() && !var1.isFinal()) {
         Object var3;
         TypeDescription.Generic var4;
         if (var1.isInterface()) {
            var4 = net.bytebuddy.description.type.TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class);
            var3 = new TypeList.Generic.Explicit(new TypeDefinition[]{var1});
         } else {
            var4 = var1.asGenericType();
            var3 = new TypeList.Generic.Empty();
         }

         return new SubclassDynamicTypeBuilder(this.instrumentedTypeFactory.subclass(this.namingStrategy.subclass(var1.asGenericType()), Resolver.of(new ModifierContributor.ForType[]{Visibility.PUBLIC, TypeManifestation.PLAIN}).resolve(var1.getModifiers()), var4).withInterfaces((TypeList.Generic)var3), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, var2);
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("Cannot subclass primitive, array or final types: ");
         var5.append(var1);
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public ByteBuddy with(ClassFileVersion var1) {
      return new ByteBuddy(var1, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods);
   }

   public ByteBuddy with(NamingStrategy var1) {
      return new ByteBuddy(this.classFileVersion, var1, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods);
   }

   public ByteBuddy with(VisibilityBridgeStrategy var1) {
      return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, var1, this.classWriterStrategy, this.ignoredMethods);
   }

   public ByteBuddy with(ClassWriterStrategy var1) {
      return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, var1, this.ignoredMethods);
   }

   public ByteBuddy with(InstrumentedType.Factory var1) {
      return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, var1, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods);
   }

   public ByteBuddy with(MethodGraph.Compiler var1) {
      return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, var1, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods);
   }

   public ByteBuddy with(TypeValidation var1) {
      return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, var1, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods);
   }

   public ByteBuddy with(Implementation.Context.Factory var1) {
      return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, var1, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods);
   }

   public ByteBuddy with(AnnotationRetention var1) {
      return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, var1, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods);
   }

   public ByteBuddy with(AnnotationValueFilter.Factory var1) {
      return new ByteBuddy(this.classFileVersion, this.namingStrategy, this.auxiliaryTypeNamingStrategy, var1, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods);
   }

   public ByteBuddy with(AuxiliaryType.NamingStrategy var1) {
      return new ByteBuddy(this.classFileVersion, this.namingStrategy, var1, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.instrumentedTypeFactory, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods);
   }

   @Enhance
   protected static class EnumerationImplementation implements Implementation {
      protected static final String CLONE_METHOD_NAME = "clone";
      private static final int ENUM_FIELD_MODIFIERS = 25;
      private static final String ENUM_VALUES = "$VALUES";
      protected static final String ENUM_VALUES_METHOD_NAME = "values";
      protected static final String ENUM_VALUE_OF_METHOD_NAME = "valueOf";
      private final List<String> values;

      protected EnumerationImplementation(List<String> var1) {
         this.values = var1;
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new ValuesMethodAppender(var1.getInstrumentedType());
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.values.equals(((EnumerationImplementation)var1).values);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.values.hashCode();
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         for(Iterator var2 = this.values.iterator(); var2.hasNext(); var1 = var1.withField(new FieldDescription.Token((String)var2.next(), 16409, TargetType.DESCRIPTION.asGenericType()))) {
         }

         return var1.withField(new FieldDescription.Token("$VALUES", 4121, ArrayProjection.of(TargetType.DESCRIPTION).asGenericType())).withInitializer(new InitializationAppender(this.values));
      }

      @Enhance
      protected static class InitializationAppender implements ByteCodeAppender {
         private final List<String> values;

         protected InitializationAppender(List<String> var1) {
            this.values = var1;
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            TypeDescription var6 = var3.getDeclaringType().asErasure();
            MethodDescription var9 = (MethodDescription)((MethodList)var6.getDeclaredMethods().filter(ElementMatchers.isConstructor().and(ElementMatchers.takesArguments(new Class[]{String.class, Integer.TYPE})))).getOnly();
            Object var5 = Trivial.INSTANCE;
            ArrayList var7 = new ArrayList(this.values.size());
            Iterator var8 = this.values.iterator();

            for(int var4 = 0; var8.hasNext(); ++var4) {
               String var11 = (String)var8.next();
               FieldDescription var10 = (FieldDescription)((FieldList)var6.getDeclaredFields().filter(ElementMatchers.named(var11))).getOnly();
               var5 = new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var5, TypeCreation.of(var6), Duplication.SINGLE, new TextConstant(var11), IntegerConstant.forValue(var4), MethodInvocation.invoke(var9), FieldAccess.forField(var10).write()});
               var7.add(var10);
            }

            ArrayList var13 = new ArrayList(this.values.size());
            Iterator var12 = var7.iterator();

            while(var12.hasNext()) {
               var13.add(FieldAccess.forField((FieldDescription)var12.next()).read());
            }

            return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{(StackManipulation)var5, ArrayFactory.forType(var6.asGenericType()).withValues(var13), FieldAccess.forField((FieldDescription.InDefinedShape)((FieldList)var6.getDeclaredFields().filter(ElementMatchers.named("$VALUES"))).getOnly()).write()})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.values.equals(((InitializationAppender)var1).values);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.values.hashCode();
         }
      }

      @Enhance
      protected static class ValuesMethodAppender implements ByteCodeAppender {
         private final TypeDescription instrumentedType;

         protected ValuesMethodAppender(TypeDescription var1) {
            this.instrumentedType = var1;
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            FieldDescription var4 = (FieldDescription)((FieldList)this.instrumentedType.getDeclaredFields().filter(ElementMatchers.named("$VALUES"))).getOnly();
            MethodDescription var5 = (MethodDescription)((MethodList)net.bytebuddy.description.type.TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class).getDeclaredMethods().filter(ElementMatchers.named("clone"))).getOnly();
            return new ByteCodeAppender.Size((new StackManipulation.Compound(new StackManipulation[]{FieldAccess.forField(var4).read(), MethodInvocation.invoke(var5).virtual(var4.getType().asErasure()), TypeCasting.to(var4.getType().asErasure()), MethodReturn.REFERENCE})).apply(var1, var2).getMaximalSize(), var3.getStackSize());
         }

         public boolean equals(@MaybeNull Object var1) {
            if (this == var1) {
               return true;
            } else if (var1 == null) {
               return false;
            } else if (this.getClass() != var1.getClass()) {
               return false;
            } else {
               return this.instrumentedType.equals(((ValuesMethodAppender)var1).instrumentedType);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
         }
      }
   }

   @Enhance
   protected static enum RecordConstructorStrategy implements ConstructorStrategy, Implementation {
      private static final RecordConstructorStrategy[] $VALUES;
      INSTANCE;

      static {
         RecordConstructorStrategy var0 = new RecordConstructorStrategy("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new RecordConstructorStrategy[]{var0};
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         return new Appender(var1.getInstrumentedType());
      }

      public List<MethodDescription.Token> extractConstructors(TypeDescription var1) {
         ArrayList var2 = new ArrayList(var1.getRecordComponents().size());
         Iterator var3 = var1.getRecordComponents().iterator();

         while(var3.hasNext()) {
            RecordComponentDescription.InDefinedShape var4 = (RecordComponentDescription.InDefinedShape)var3.next();
            var2.add(new ParameterDescription.Token(var4.getType(), var4.getDeclaredAnnotations().filter(ElementMatchers.targetsElement(ElementType.CONSTRUCTOR)), var4.getActualName(), 0));
         }

         return Collections.singletonList(new MethodDescription.Token("<init>", 1, Collections.emptyList(), net.bytebuddy.description.type.TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Void.TYPE), var2, Collections.emptyList(), Collections.emptyList(), AnnotationValue.UNDEFINED, Generic.UNDEFINED));
      }

      public MethodRegistry inject(TypeDescription var1, MethodRegistry var2) {
         return var2.prepend(new LatentMatcher.Resolved(ElementMatchers.isConstructor().and(ElementMatchers.takesGenericArguments(var1.getRecordComponents().asTypeList()))), new MethodRegistry.Handler.ForImplementation(this), ForInstrumentedMethod.EXCLUDING_RECEIVER, NoOp.make());
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         RecordComponentDescription.InDefinedShape var3;
         for(Iterator var2 = var1.getRecordComponents().iterator(); var2.hasNext(); var1 = var1.withField(new FieldDescription.Token(var3.getActualName(), 18, var3.getType(), var3.getDeclaredAnnotations().filter(ElementMatchers.targetsElement(ElementType.FIELD)))).withMethod(new MethodDescription.Token(var3.getActualName(), 1, Collections.emptyList(), var3.getType(), Collections.emptyList(), Collections.emptyList(), var3.getDeclaredAnnotations().filter(ElementMatchers.targetsElement(ElementType.METHOD)), AnnotationValue.UNDEFINED, Generic.UNDEFINED))) {
            var3 = (RecordComponentDescription.InDefinedShape)var2.next();
         }

         return var1;
      }

      @Enhance
      protected static class Appender implements ByteCodeAppender {
         private final TypeDescription instrumentedType;

         protected Appender(TypeDescription var1) {
            this.instrumentedType = var1;
         }

         public ByteCodeAppender.Size apply(MethodVisitor var1, Implementation.Context var2, MethodDescription var3) {
            boolean var5 = var3.isMethod();
            int var4 = 1;
            if (var5) {
               return (new ByteCodeAppender.Simple(new StackManipulation[]{MethodVariableAccess.loadThis(), FieldAccess.forField((FieldDescription.InDefinedShape)((FieldList)this.instrumentedType.getDeclaredFields().filter(ElementMatchers.named(var3.getName()))).getOnly()).read(), MethodReturn.of(var3.getReturnType())})).apply(var1, var2, var3);
            } else {
               ArrayList var7 = new ArrayList(this.instrumentedType.getRecordComponents().size() * 3 + 2);
               var7.add(MethodVariableAccess.loadThis());
               var7.add(MethodInvocation.invoke(new MethodDescription.Latent(JavaType.RECORD.getTypeStub(), new MethodDescription.Token(1))));

               RecordComponentDescription.InDefinedShape var6;
               for(Iterator var8 = this.instrumentedType.getRecordComponents().iterator(); var8.hasNext(); var4 += var6.getType().getStackSize().getSize()) {
                  var6 = (RecordComponentDescription.InDefinedShape)var8.next();
                  var7.add(MethodVariableAccess.loadThis());
                  var7.add(MethodVariableAccess.of(var6.getType()).loadFrom(var4));
                  var7.add(FieldAccess.forField((FieldDescription.InDefinedShape)((FieldList)this.instrumentedType.getDeclaredFields().filter(ElementMatchers.named(var6.getActualName()))).getOnly()).write());
               }

               var7.add(MethodReturn.VOID);
               return (new ByteCodeAppender.Simple(var7)).apply(var1, var2, var3);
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
               return this.instrumentedType.equals(((Appender)var1).instrumentedType);
            }
         }

         public int hashCode() {
            return this.getClass().hashCode() * 31 + this.instrumentedType.hashCode();
         }
      }
   }

   @Enhance
   protected static enum RecordObjectMethod implements Implementation {
      private static final RecordObjectMethod[] $VALUES;
      EQUALS,
      HASH_CODE,
      TO_STRING;

      private final List<? extends TypeDescription> arguments;
      private final String name;
      private final TypeDescription returnType;
      private final StackManipulation stackManipulation;

      static {
         RecordObjectMethod var1 = new RecordObjectMethod("HASH_CODE", 0, "hashCode", Trivial.INSTANCE, Integer.TYPE, new Class[0]);
         HASH_CODE = var1;
         RecordObjectMethod var2 = new RecordObjectMethod("EQUALS", 1, "equals", MethodVariableAccess.REFERENCE.loadFrom(1), Boolean.TYPE, new Class[]{Object.class});
         EQUALS = var2;
         RecordObjectMethod var0 = new RecordObjectMethod("TO_STRING", 2, "toString", Trivial.INSTANCE, String.class, new Class[0]);
         TO_STRING = var0;
         $VALUES = new RecordObjectMethod[]{var1, var2, var0};
      }

      private RecordObjectMethod(String var3, StackManipulation var4, Class var5, Class... var6) {
         this.name = var3;
         this.stackManipulation = var4;
         this.returnType = ForLoadedType.of(var5);
         this.arguments = new TypeList.ForLoadedTypes(var6);
      }

      public ByteCodeAppender appender(Implementation.Target var1) {
         StringBuilder var2 = new StringBuilder();
         ArrayList var4 = new ArrayList(var1.getInstrumentedType().getRecordComponents().size());
         Iterator var3 = var1.getInstrumentedType().getRecordComponents().iterator();

         while(var3.hasNext()) {
            RecordComponentDescription.InDefinedShape var5 = (RecordComponentDescription.InDefinedShape)var3.next();
            if (var2.length() > 0) {
               var2.append(";");
            }

            var2.append(var5.getActualName());
            var4.add(MethodHandle.ofGetter((FieldDescription.InDefinedShape)((FieldList)var1.getInstrumentedType().getDeclaredFields().filter(ElementMatchers.named(var5.getActualName()))).getOnly()));
         }

         return new ByteCodeAppender.Simple(new StackManipulation[]{MethodVariableAccess.loadThis(), this.stackManipulation, MethodInvocation.invoke(new MethodDescription.Latent(JavaType.OBJECT_METHODS.getTypeStub(), new MethodDescription.Token("bootstrap", 9, net.bytebuddy.description.type.TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class), Arrays.asList(JavaType.METHOD_HANDLES_LOOKUP.getTypeStub().asGenericType(), ForLoadedType.of(String.class).asGenericType(), JavaType.TYPE_DESCRIPTOR.getTypeStub().asGenericType(), ForLoadedType.of(Class.class).asGenericType(), ForLoadedType.of(String.class).asGenericType(), ArrayProjection.of(JavaType.METHOD_HANDLE.getTypeStub()).asGenericType())))).dynamic(this.name, this.returnType, CompoundList.of(var1.getInstrumentedType(), this.arguments), CompoundList.of(Arrays.asList(Simple.of(var1.getInstrumentedType()), Simple.ofLoaded(var2.toString())), var4)), MethodReturn.of(this.returnType)});
      }

      public InstrumentedType prepare(InstrumentedType var1) {
         return var1;
      }
   }
}
