package net.bytebuddy.dynamic.scaffold.inline;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.asm.AsmVisitorWrapper;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.type.RecordComponentDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeVariableToken;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.dynamic.Transformer;
import net.bytebuddy.dynamic.scaffold.ClassWriterStrategy;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.TypeWriter;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.LoadedTypeInitializer;
import net.bytebuddy.implementation.attribute.AnnotationRetention;
import net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import net.bytebuddy.implementation.attribute.TypeAttributeAppender;
import net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.matcher.LatentMatcher;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class DecoratingDynamicTypeBuilder<T> extends DynamicType.Builder.AbstractBase.UsingTypeWriter<T> {
   private final AnnotationRetention annotationRetention;
   private final AnnotationValueFilter.Factory annotationValueFilterFactory;
   private final AsmVisitorWrapper asmVisitorWrapper;
   private final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy;
   private final List<DynamicType> auxiliaryTypes;
   private final ClassFileLocator classFileLocator;
   private final ClassFileVersion classFileVersion;
   private final ClassWriterStrategy classWriterStrategy;
   private final LatentMatcher<? super MethodDescription> ignoredMethods;
   private final Implementation.Context.Factory implementationContextFactory;
   private final TypeDescription instrumentedType;
   private final MethodGraph.Compiler methodGraphCompiler;
   private final TypeAttributeAppender typeAttributeAppender;
   private final TypeValidation typeValidation;

   public DecoratingDynamicTypeBuilder(TypeDescription var1, ClassFileVersion var2, AuxiliaryType.NamingStrategy var3, AnnotationValueFilter.Factory var4, AnnotationRetention var5, Implementation.Context.Factory var6, MethodGraph.Compiler var7, TypeValidation var8, ClassWriterStrategy var9, LatentMatcher<? super MethodDescription> var10, ClassFileLocator var11) {
      Object var12;
      if (var5.isEnabled()) {
         var12 = new TypeAttributeAppender.ForInstrumentedType.Differentiating(var1);
      } else {
         var12 = TypeAttributeAppender.ForInstrumentedType.INSTANCE;
      }

      this(var1, (TypeAttributeAppender)var12, AsmVisitorWrapper.NoOp.INSTANCE, var2, var3, var4, var5, var6, var7, var8, var9, var10, Collections.emptyList(), var11);
   }

   protected DecoratingDynamicTypeBuilder(TypeDescription var1, TypeAttributeAppender var2, AsmVisitorWrapper var3, ClassFileVersion var4, AuxiliaryType.NamingStrategy var5, AnnotationValueFilter.Factory var6, AnnotationRetention var7, Implementation.Context.Factory var8, MethodGraph.Compiler var9, TypeValidation var10, ClassWriterStrategy var11, LatentMatcher<? super MethodDescription> var12, List<DynamicType> var13, ClassFileLocator var14) {
      this.instrumentedType = var1;
      this.typeAttributeAppender = var2;
      this.asmVisitorWrapper = var3;
      this.classFileVersion = var4;
      this.auxiliaryTypeNamingStrategy = var5;
      this.annotationValueFilterFactory = var6;
      this.annotationRetention = var7;
      this.implementationContextFactory = var8;
      this.methodGraphCompiler = var9;
      this.typeValidation = var10;
      this.classWriterStrategy = var11;
      this.ignoredMethods = var12;
      this.auxiliaryTypes = var13;
      this.classFileLocator = var14;
   }

   public DynamicType.Builder<T> annotateType(Collection<? extends AnnotationDescription> var1) {
      return this.attribute(new TypeAttributeAppender.Explicit(new ArrayList(var1)));
   }

   public DynamicType.Builder<T> attribute(TypeAttributeAppender var1) {
      return new DecoratingDynamicTypeBuilder(this.instrumentedType, new TypeAttributeAppender.Compound(new TypeAttributeAppender[]{this.typeAttributeAppender, var1}), this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes, this.classFileLocator);
   }

   public DynamicType.Builder<T> declaredTypes(Collection<? extends TypeDescription> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot change type declaration of decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder.MethodDefinition.ParameterDefinition.Initial<T> defineConstructor(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot define constructor for decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder.FieldDefinition.Optional.Valuable<T> defineField(String var1, TypeDefinition var2, int var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("Cannot define field for decorated type: ");
      var4.append(this.instrumentedType);
      throw new UnsupportedOperationException(var4.toString());
   }

   public DynamicType.Builder.MethodDefinition.ParameterDefinition.Initial<T> defineMethod(String var1, TypeDefinition var2, int var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("Cannot define method for decorated type: ");
      var4.append(this.instrumentedType);
      throw new UnsupportedOperationException(var4.toString());
   }

   public DynamicType.Builder.RecordComponentDefinition.Optional<T> defineRecordComponent(String var1, TypeDefinition var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("Cannot define record component for decorated type: ");
      var3.append(this.instrumentedType);
      throw new UnsupportedOperationException(var3.toString());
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
         DecoratingDynamicTypeBuilder var3 = (DecoratingDynamicTypeBuilder)var1;
         if (!var2.equals(var3.annotationRetention)) {
            return false;
         } else if (!this.typeValidation.equals(var3.typeValidation)) {
            return false;
         } else if (!this.instrumentedType.equals(var3.instrumentedType)) {
            return false;
         } else if (!this.typeAttributeAppender.equals(var3.typeAttributeAppender)) {
            return false;
         } else if (!this.asmVisitorWrapper.equals(var3.asmVisitorWrapper)) {
            return false;
         } else if (!this.classFileVersion.equals(var3.classFileVersion)) {
            return false;
         } else if (!this.auxiliaryTypeNamingStrategy.equals(var3.auxiliaryTypeNamingStrategy)) {
            return false;
         } else if (!this.annotationValueFilterFactory.equals(var3.annotationValueFilterFactory)) {
            return false;
         } else if (!this.implementationContextFactory.equals(var3.implementationContextFactory)) {
            return false;
         } else if (!this.methodGraphCompiler.equals(var3.methodGraphCompiler)) {
            return false;
         } else if (!this.classWriterStrategy.equals(var3.classWriterStrategy)) {
            return false;
         } else if (!this.ignoredMethods.equals(var3.ignoredMethods)) {
            return false;
         } else if (!this.auxiliaryTypes.equals(var3.auxiliaryTypes)) {
            return false;
         } else {
            return this.classFileLocator.equals(var3.classFileLocator);
         }
      }
   }

   public DynamicType.Builder.FieldDefinition.Valuable<T> field(LatentMatcher<? super FieldDescription> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot change field for decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public int hashCode() {
      return (((((((((((((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.typeAttributeAppender.hashCode()) * 31 + this.asmVisitorWrapper.hashCode()) * 31 + this.classFileVersion.hashCode()) * 31 + this.auxiliaryTypeNamingStrategy.hashCode()) * 31 + this.annotationValueFilterFactory.hashCode()) * 31 + this.annotationRetention.hashCode()) * 31 + this.implementationContextFactory.hashCode()) * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.typeValidation.hashCode()) * 31 + this.classWriterStrategy.hashCode()) * 31 + this.ignoredMethods.hashCode()) * 31 + this.auxiliaryTypes.hashCode()) * 31 + this.classFileLocator.hashCode();
   }

   public DynamicType.Builder<T> ignoreAlso(LatentMatcher<? super MethodDescription> var1) {
      return new DecoratingDynamicTypeBuilder(this.instrumentedType, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.classWriterStrategy, new LatentMatcher.Disjunction(new LatentMatcher[]{this.ignoredMethods, var1}), this.auxiliaryTypes, this.classFileLocator);
   }

   public DynamicType.Builder.MethodDefinition.ImplementationDefinition.Optional<T> implement(Collection<? extends TypeDefinition> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot implement interface for decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder<T> initializer(LoadedTypeInitializer var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot add initializer of decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder<T> initializer(ByteCodeAppender var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot add initializer of decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder.InnerTypeDefinition.ForType<T> innerTypeOf(TypeDescription var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot change type declaration of decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder.InnerTypeDefinition<T> innerTypeOf(MethodDescription.InDefinedShape var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot change type declaration of decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder.MethodDefinition.ImplementationDefinition<T> invokable(LatentMatcher<? super MethodDescription> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot intercept method for decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder<T> merge(Collection<? extends ModifierContributor.ForType> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot change modifiers of decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder<T> modifiers(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot change modifiers of decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder<T> name(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot change name of decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder<T> nestHost(TypeDescription var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot change type declaration of decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder<T> nestMembers(Collection<? extends TypeDescription> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot change type declaration of decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder<T> permittedSubclass(Collection<? extends TypeDescription> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot change permitted subclasses of decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder.RecordComponentDefinition<T> recordComponent(LatentMatcher<? super RecordComponentDescription> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot change record component for decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public DynamicType.Builder<T> require(Collection<DynamicType> var1) {
      return new DecoratingDynamicTypeBuilder(this.instrumentedType, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.classWriterStrategy, this.ignoredMethods, CompoundList.of((List)this.auxiliaryTypes, (List)(new ArrayList(var1))), this.classFileLocator);
   }

   public DynamicType.Builder<T> suffix(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Cannot change name of decorated type: ");
      var2.append(this.instrumentedType);
      throw new UnsupportedOperationException(var2.toString());
   }

   public TypeDescription toTypeDescription() {
      return this.instrumentedType;
   }

   protected TypeWriter<T> toTypeWriter() {
      return this.toTypeWriter(TypePool.Empty.INSTANCE);
   }

   protected TypeWriter<T> toTypeWriter(TypePool var1) {
      TypeDescription var2 = this.instrumentedType;
      return TypeWriter.Default.forDecoration(var2, this.classFileVersion, this.auxiliaryTypes, CompoundList.of((List)this.methodGraphCompiler.compile((TypeDefinition)var2).listNodes().asMethodList().filter(ElementMatchers.not(this.ignoredMethods.resolve(this.instrumentedType))), (List)this.instrumentedType.getDeclaredMethods().filter(ElementMatchers.not(ElementMatchers.isVirtual()))), this.typeAttributeAppender, this.asmVisitorWrapper, this.annotationValueFilterFactory, this.annotationRetention, this.auxiliaryTypeNamingStrategy, this.implementationContextFactory, this.typeValidation, this.classWriterStrategy, TypePool.Explicit.wrap(this.instrumentedType, this.auxiliaryTypes, var1), this.classFileLocator);
   }

   public DynamicType.Builder<T> topLevelType() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Cannot change type declaration of decorated type: ");
      var1.append(this.instrumentedType);
      throw new UnsupportedOperationException(var1.toString());
   }

   public DynamicType.Builder<T> transform(ElementMatcher<? super TypeDescription.Generic> var1, Transformer<TypeVariableToken> var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("Cannot transform decorated type: ");
      var3.append(this.instrumentedType);
      throw new UnsupportedOperationException(var3.toString());
   }

   public DynamicType.Builder.TypeVariableDefinition<T> typeVariable(String var1, Collection<? extends TypeDefinition> var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("Cannot add type variable to decorated type: ");
      var3.append(this.instrumentedType);
      throw new UnsupportedOperationException(var3.toString());
   }

   public DynamicType.Builder<T> unsealed() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Cannot unseal decorated type: ");
      var1.append(this.instrumentedType);
      throw new UnsupportedOperationException(var1.toString());
   }

   public DynamicType.Builder<T> visit(AsmVisitorWrapper var1) {
      return new DecoratingDynamicTypeBuilder(this.instrumentedType, this.typeAttributeAppender, new AsmVisitorWrapper.Compound(new AsmVisitorWrapper[]{this.asmVisitorWrapper, var1}), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes, this.classFileLocator);
   }
}
