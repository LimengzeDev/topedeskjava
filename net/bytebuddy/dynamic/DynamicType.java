package net.bytebuddy.dynamic;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;
import java.util.jar.JarOutputStream;
import java.util.jar.Manifest;
import java.util.jar.Attributes.Name;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.asm.AsmVisitorWrapper;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationValue;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.method.ParameterList;
import net.bytebuddy.description.modifier.FieldManifestation;
import net.bytebuddy.description.modifier.MethodManifestation;
import net.bytebuddy.description.modifier.ModifierContributor;
import net.bytebuddy.description.modifier.Ownership;
import net.bytebuddy.description.modifier.Visibility;
import net.bytebuddy.description.type.RecordComponentDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.description.type.TypeVariableToken;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.dynamic.loading.InjectionClassLoader;
import net.bytebuddy.dynamic.scaffold.ClassWriterStrategy;
import net.bytebuddy.dynamic.scaffold.FieldRegistry;
import net.bytebuddy.dynamic.scaffold.InstrumentedType;
import net.bytebuddy.dynamic.scaffold.MethodGraph;
import net.bytebuddy.dynamic.scaffold.MethodRegistry;
import net.bytebuddy.dynamic.scaffold.RecordComponentRegistry;
import net.bytebuddy.dynamic.scaffold.TypeValidation;
import net.bytebuddy.dynamic.scaffold.TypeWriter;
import net.bytebuddy.implementation.EqualsMethod;
import net.bytebuddy.implementation.FieldAccessor;
import net.bytebuddy.implementation.HashCodeMethod;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.LoadedTypeInitializer;
import net.bytebuddy.implementation.ToStringMethod;
import net.bytebuddy.implementation.attribute.AnnotationRetention;
import net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import net.bytebuddy.implementation.attribute.FieldAttributeAppender;
import net.bytebuddy.implementation.attribute.MethodAttributeAppender;
import net.bytebuddy.implementation.attribute.RecordComponentAttributeAppender;
import net.bytebuddy.implementation.attribute.TypeAttributeAppender;
import net.bytebuddy.implementation.auxiliary.AuxiliaryType;
import net.bytebuddy.implementation.bytecode.ByteCodeAppender;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.matcher.ElementMatcher;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.matcher.LatentMatcher;
import net.bytebuddy.pool.TypePool;
import net.bytebuddy.utility.CompoundList;
import net.bytebuddy.utility.FileSystem;
import net.bytebuddy.utility.nullability.MaybeNull;
import net.bytebuddy.utility.visitor.ContextClassVisitor;

public interface DynamicType extends ClassFileLocator {
   Map<TypeDescription, byte[]> getAllTypes();

   Map<TypeDescription, byte[]> getAuxiliaryTypes();

   byte[] getBytes();

   Map<TypeDescription, LoadedTypeInitializer> getLoadedTypeInitializers();

   TypeDescription getTypeDescription();

   boolean hasAliveLoadedTypeInitializers();

   File inject(File var1) throws IOException;

   File inject(File var1, File var2) throws IOException;

   Map<TypeDescription, File> saveIn(File var1) throws IOException;

   File toJar(File var1) throws IOException;

   File toJar(File var1, Manifest var2) throws IOException;

   public interface Builder<T> {
      Builder<T> annotateType(Collection<? extends AnnotationDescription> var1);

      Builder<T> annotateType(List<? extends Annotation> var1);

      Builder<T> annotateType(Annotation... var1);

      Builder<T> annotateType(AnnotationDescription... var1);

      Builder<T> attribute(TypeAttributeAppender var1);

      MethodDefinition.ImplementationDefinition<T> constructor(ElementMatcher<? super MethodDescription> var1);

      Builder<T> declaredTypes(Collection<? extends TypeDescription> var1);

      Builder<T> declaredTypes(List<? extends Class<?>> var1);

      Builder<T> declaredTypes(Class<?>... var1);

      Builder<T> declaredTypes(TypeDescription... var1);

      FieldDefinition.Optional.Valuable<T> define(Field var1);

      FieldDefinition.Optional.Valuable<T> define(FieldDescription var1);

      MethodDefinition.ImplementationDefinition<T> define(Constructor<?> var1);

      MethodDefinition.ImplementationDefinition<T> define(Method var1);

      MethodDefinition.ImplementationDefinition<T> define(MethodDescription var1);

      RecordComponentDefinition.Optional<T> define(RecordComponentDescription var1);

      MethodDefinition.ParameterDefinition.Initial<T> defineConstructor(int var1);

      MethodDefinition.ParameterDefinition.Initial<T> defineConstructor(Collection<? extends ModifierContributor.ForMethod> var1);

      MethodDefinition.ParameterDefinition.Initial<T> defineConstructor(ModifierContributor.ForMethod... var1);

      FieldDefinition.Optional.Valuable<T> defineField(String var1, Type var2, int var3);

      FieldDefinition.Optional.Valuable<T> defineField(String var1, Type var2, Collection<? extends ModifierContributor.ForField> var3);

      FieldDefinition.Optional.Valuable<T> defineField(String var1, Type var2, ModifierContributor.ForField... var3);

      FieldDefinition.Optional.Valuable<T> defineField(String var1, TypeDefinition var2, int var3);

      FieldDefinition.Optional.Valuable<T> defineField(String var1, TypeDefinition var2, Collection<? extends ModifierContributor.ForField> var3);

      FieldDefinition.Optional.Valuable<T> defineField(String var1, TypeDefinition var2, ModifierContributor.ForField... var3);

      MethodDefinition.ParameterDefinition.Initial<T> defineMethod(String var1, Type var2, int var3);

      MethodDefinition.ParameterDefinition.Initial<T> defineMethod(String var1, Type var2, Collection<? extends ModifierContributor.ForMethod> var3);

      MethodDefinition.ParameterDefinition.Initial<T> defineMethod(String var1, Type var2, ModifierContributor.ForMethod... var3);

      MethodDefinition.ParameterDefinition.Initial<T> defineMethod(String var1, TypeDefinition var2, int var3);

      MethodDefinition.ParameterDefinition.Initial<T> defineMethod(String var1, TypeDefinition var2, Collection<? extends ModifierContributor.ForMethod> var3);

      MethodDefinition.ParameterDefinition.Initial<T> defineMethod(String var1, TypeDefinition var2, ModifierContributor.ForMethod... var3);

      FieldDefinition.Optional<T> defineProperty(String var1, Type var2);

      FieldDefinition.Optional<T> defineProperty(String var1, Type var2, boolean var3);

      FieldDefinition.Optional<T> defineProperty(String var1, TypeDefinition var2);

      FieldDefinition.Optional<T> defineProperty(String var1, TypeDefinition var2, boolean var3);

      RecordComponentDefinition.Optional<T> defineRecordComponent(String var1, Type var2);

      RecordComponentDefinition.Optional<T> defineRecordComponent(String var1, TypeDefinition var2);

      FieldDefinition.Valuable<T> field(ElementMatcher<? super FieldDescription> var1);

      FieldDefinition.Valuable<T> field(LatentMatcher<? super FieldDescription> var1);

      Builder<T> ignoreAlso(ElementMatcher<? super MethodDescription> var1);

      Builder<T> ignoreAlso(LatentMatcher<? super MethodDescription> var1);

      MethodDefinition.ImplementationDefinition.Optional<T> implement(Collection<? extends TypeDefinition> var1);

      MethodDefinition.ImplementationDefinition.Optional<T> implement(List<? extends Type> var1);

      MethodDefinition.ImplementationDefinition.Optional<T> implement(Type... var1);

      MethodDefinition.ImplementationDefinition.Optional<T> implement(TypeDefinition... var1);

      Builder<T> initializer(LoadedTypeInitializer var1);

      Builder<T> initializer(ByteCodeAppender var1);

      InnerTypeDefinition.ForType<T> innerTypeOf(Class<?> var1);

      InnerTypeDefinition.ForType<T> innerTypeOf(TypeDescription var1);

      InnerTypeDefinition<T> innerTypeOf(Constructor<?> var1);

      InnerTypeDefinition<T> innerTypeOf(Method var1);

      InnerTypeDefinition<T> innerTypeOf(MethodDescription.InDefinedShape var1);

      MethodDefinition.ImplementationDefinition<T> invokable(ElementMatcher<? super MethodDescription> var1);

      MethodDefinition.ImplementationDefinition<T> invokable(LatentMatcher<? super MethodDescription> var1);

      Unloaded<T> make();

      Unloaded<T> make(TypeResolutionStrategy var1);

      Unloaded<T> make(TypeResolutionStrategy var1, TypePool var2);

      Unloaded<T> make(TypePool var1);

      Builder<T> merge(Collection<? extends ModifierContributor.ForType> var1);

      Builder<T> merge(ModifierContributor.ForType... var1);

      MethodDefinition.ImplementationDefinition<T> method(ElementMatcher<? super MethodDescription> var1);

      Builder<T> modifiers(int var1);

      Builder<T> modifiers(Collection<? extends ModifierContributor.ForType> var1);

      Builder<T> modifiers(ModifierContributor.ForType... var1);

      Builder<T> name(String var1);

      Builder<T> nestHost(Class<?> var1);

      Builder<T> nestHost(TypeDescription var1);

      Builder<T> nestMembers(Collection<? extends TypeDescription> var1);

      Builder<T> nestMembers(List<? extends Class<?>> var1);

      Builder<T> nestMembers(Class<?>... var1);

      Builder<T> nestMembers(TypeDescription... var1);

      Builder<T> noNestMate();

      Builder<T> permittedSubclass(Collection<? extends TypeDescription> var1);

      Builder<T> permittedSubclass(List<? extends Class<?>> var1);

      Builder<T> permittedSubclass(Class<?>... var1);

      Builder<T> permittedSubclass(TypeDescription... var1);

      RecordComponentDefinition<T> recordComponent(ElementMatcher<? super RecordComponentDescription> var1);

      RecordComponentDefinition<T> recordComponent(LatentMatcher<? super RecordComponentDescription> var1);

      Builder<T> require(Collection<DynamicType> var1);

      Builder<T> require(TypeDescription var1, byte[] var2);

      Builder<T> require(TypeDescription var1, byte[] var2, LoadedTypeInitializer var3);

      Builder<T> require(DynamicType... var1);

      FieldDefinition.Optional<T> serialVersionUid(long var1);

      Builder<T> suffix(String var1);

      TypeDescription toTypeDescription();

      Builder<T> topLevelType();

      Builder<T> transform(ElementMatcher<? super TypeDescription.Generic> var1, Transformer<TypeVariableToken> var2);

      TypeVariableDefinition<T> typeVariable(String var1);

      TypeVariableDefinition<T> typeVariable(String var1, Collection<? extends TypeDefinition> var2);

      TypeVariableDefinition<T> typeVariable(String var1, List<? extends Type> var2);

      TypeVariableDefinition<T> typeVariable(String var1, Type... var2);

      TypeVariableDefinition<T> typeVariable(String var1, TypeDefinition... var2);

      Builder<T> unsealed();

      Builder<T> visit(AsmVisitorWrapper var1);

      Builder<T> withHashCodeEquals();

      Builder<T> withToString();

      ContextClassVisitor wrap(ClassVisitor var1);

      ContextClassVisitor wrap(ClassVisitor var1, int var2, int var3);

      ContextClassVisitor wrap(ClassVisitor var1, TypePool var2);

      ContextClassVisitor wrap(ClassVisitor var1, TypePool var2, int var3, int var4);

      public abstract static class AbstractBase<S> implements Builder<S> {
         public Builder<S> annotateType(List<? extends Annotation> var1) {
            return this.annotateType((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
         }

         public Builder<S> annotateType(Annotation... var1) {
            return this.annotateType(Arrays.asList(var1));
         }

         public Builder<S> annotateType(AnnotationDescription... var1) {
            return this.annotateType((Collection)Arrays.asList(var1));
         }

         public MethodDefinition.ImplementationDefinition<S> constructor(ElementMatcher<? super MethodDescription> var1) {
            return this.invokable(ElementMatchers.isConstructor().and(var1));
         }

         public Builder<S> declaredTypes(List<? extends Class<?>> var1) {
            return this.declaredTypes((Collection)(new TypeList.ForLoadedTypes(var1)));
         }

         public Builder<S> declaredTypes(Class<?>... var1) {
            return this.declaredTypes(Arrays.asList(var1));
         }

         public Builder<S> declaredTypes(TypeDescription... var1) {
            return this.declaredTypes((Collection)Arrays.asList(var1));
         }

         public FieldDefinition.Optional.Valuable<S> define(Field var1) {
            return this.define((FieldDescription)(new FieldDescription.ForLoadedField(var1)));
         }

         public FieldDefinition.Optional.Valuable<S> define(FieldDescription var1) {
            return this.defineField(var1.getName(), var1.getType(), var1.getModifiers());
         }

         public MethodDefinition.ImplementationDefinition<S> define(Constructor<?> var1) {
            return this.define((MethodDescription)(new MethodDescription.ForLoadedConstructor(var1)));
         }

         public MethodDefinition.ImplementationDefinition<S> define(Method var1) {
            return this.define((MethodDescription)(new MethodDescription.ForLoadedMethod(var1)));
         }

         public MethodDefinition.ImplementationDefinition<S> define(MethodDescription var1) {
            Object var2;
            if (var1.isConstructor()) {
               var2 = this.defineConstructor(var1.getModifiers());
            } else {
               var2 = this.defineMethod(var1.getInternalName(), var1.getReturnType(), var1.getModifiers());
            }

            ParameterList var3 = var1.getParameters();
            Object var6;
            if (var3.hasExplicitMetaData()) {
               Iterator var4 = var3.iterator();

               while(true) {
                  var6 = var2;
                  if (!var4.hasNext()) {
                     break;
                  }

                  ParameterDescription var8 = (ParameterDescription)var4.next();
                  var2 = ((MethodDefinition.ParameterDefinition)var2).withParameter((TypeDefinition)var8.getType(), var8.getName(), var8.getModifiers());
               }
            } else {
               var6 = ((MethodDefinition.ParameterDefinition.Initial)var2).withParameters((Collection)var3.asTypeList());
            }

            MethodDefinition.ExceptionDefinition var7 = ((MethodDefinition.ExceptionDefinition)var6).throwing((Collection)var1.getExceptionTypes());
            Iterator var10 = var1.getTypeVariables().iterator();

            Object var5;
            TypeDescription.Generic var9;
            for(var5 = var7; var10.hasNext(); var5 = ((MethodDefinition.TypeVariableDefinition)var5).typeVariable(var9.getSymbol(), (Collection)var9.getUpperBounds())) {
               var9 = (TypeDescription.Generic)var10.next();
            }

            return (MethodDefinition.ImplementationDefinition)var5;
         }

         public RecordComponentDefinition.Optional<S> define(RecordComponentDescription var1) {
            return this.defineRecordComponent(var1.getActualName(), var1.getType());
         }

         public MethodDefinition.ParameterDefinition.Initial<S> defineConstructor(Collection<? extends ModifierContributor.ForMethod> var1) {
            return this.defineConstructor(ModifierContributor.Resolver.of(var1).resolve());
         }

         public MethodDefinition.ParameterDefinition.Initial<S> defineConstructor(ModifierContributor.ForMethod... var1) {
            return this.defineConstructor((Collection)Arrays.asList(var1));
         }

         public FieldDefinition.Optional.Valuable<S> defineField(String var1, Type var2, int var3) {
            return this.defineField(var1, TypeDefinition.Sort.describe(var2), var3);
         }

         public FieldDefinition.Optional.Valuable<S> defineField(String var1, Type var2, Collection<? extends ModifierContributor.ForField> var3) {
            return this.defineField(var1, var2, ModifierContributor.Resolver.of(var3).resolve());
         }

         public FieldDefinition.Optional.Valuable<S> defineField(String var1, Type var2, ModifierContributor.ForField... var3) {
            return this.defineField(var1, (Type)var2, (Collection)Arrays.asList(var3));
         }

         public FieldDefinition.Optional.Valuable<S> defineField(String var1, TypeDefinition var2, Collection<? extends ModifierContributor.ForField> var3) {
            return this.defineField(var1, var2, ModifierContributor.Resolver.of(var3).resolve());
         }

         public FieldDefinition.Optional.Valuable<S> defineField(String var1, TypeDefinition var2, ModifierContributor.ForField... var3) {
            return this.defineField(var1, (TypeDefinition)var2, (Collection)Arrays.asList(var3));
         }

         public MethodDefinition.ParameterDefinition.Initial<S> defineMethod(String var1, Type var2, int var3) {
            return this.defineMethod(var1, TypeDefinition.Sort.describe(var2), var3);
         }

         public MethodDefinition.ParameterDefinition.Initial<S> defineMethod(String var1, Type var2, Collection<? extends ModifierContributor.ForMethod> var3) {
            return this.defineMethod(var1, var2, ModifierContributor.Resolver.of(var3).resolve());
         }

         public MethodDefinition.ParameterDefinition.Initial<S> defineMethod(String var1, Type var2, ModifierContributor.ForMethod... var3) {
            return this.defineMethod(var1, (Type)var2, (Collection)Arrays.asList(var3));
         }

         public MethodDefinition.ParameterDefinition.Initial<S> defineMethod(String var1, TypeDefinition var2, Collection<? extends ModifierContributor.ForMethod> var3) {
            return this.defineMethod(var1, var2, ModifierContributor.Resolver.of(var3).resolve());
         }

         public MethodDefinition.ParameterDefinition.Initial<S> defineMethod(String var1, TypeDefinition var2, ModifierContributor.ForMethod... var3) {
            return this.defineMethod(var1, (TypeDefinition)var2, (Collection)Arrays.asList(var3));
         }

         public FieldDefinition.Optional<S> defineProperty(String var1, Type var2) {
            return this.defineProperty(var1, (TypeDefinition)TypeDefinition.Sort.describe(var2));
         }

         public FieldDefinition.Optional<S> defineProperty(String var1, Type var2, boolean var3) {
            return this.defineProperty(var1, (TypeDefinition)TypeDefinition.Sort.describe(var2), var3);
         }

         public FieldDefinition.Optional<S> defineProperty(String var1, TypeDefinition var2) {
            return this.defineProperty(var1, var2, false);
         }

         public FieldDefinition.Optional<S> defineProperty(String var1, TypeDefinition var2, boolean var3) {
            if (var1.length() != 0) {
               if (!var2.represents(Void.TYPE)) {
                  Object var5;
                  FieldManifestation var8;
                  if (!var3) {
                     StringBuilder var4 = new StringBuilder();
                     var4.append("set");
                     var4.append(Character.toUpperCase(var1.charAt(0)));
                     var4.append(var1.substring(1));
                     var5 = this.defineMethod(var4.toString(), (Type)Void.TYPE, (ModifierContributor.ForMethod[])(Visibility.PUBLIC)).withParameters(var2).intercept(FieldAccessor.ofField(var1));
                     var8 = FieldManifestation.PLAIN;
                  } else {
                     var8 = FieldManifestation.FINAL;
                     var5 = this;
                  }

                  StringBuilder var7 = new StringBuilder();
                  String var6;
                  if (var2.represents(Boolean.TYPE)) {
                     var6 = "is";
                  } else {
                     var6 = "get";
                  }

                  var7.append(var6);
                  var7.append(Character.toUpperCase(var1.charAt(0)));
                  var7.append(var1.substring(1));
                  return ((Builder)var5).defineMethod(var7.toString(), var2, Visibility.PUBLIC).intercept(FieldAccessor.ofField(var1)).defineField(var1, var2, new ModifierContributor.ForField[]{Visibility.PRIVATE, var8});
               } else {
                  throw new IllegalArgumentException("A bean property cannot have a void type");
               }
            } else {
               throw new IllegalArgumentException("A bean property cannot have an empty name");
            }
         }

         public RecordComponentDefinition.Optional<S> defineRecordComponent(String var1, Type var2) {
            return this.defineRecordComponent(var1, TypeDefinition.Sort.describe(var2));
         }

         public FieldDefinition.Valuable<S> field(ElementMatcher<? super FieldDescription> var1) {
            return this.field(new LatentMatcher.Resolved(var1));
         }

         public Builder<S> ignoreAlso(ElementMatcher<? super MethodDescription> var1) {
            return this.ignoreAlso(new LatentMatcher.Resolved(var1));
         }

         public MethodDefinition.ImplementationDefinition.Optional<S> implement(List<? extends Type> var1) {
            return this.implement((Collection)(new TypeList.Generic.ForLoadedTypes(var1)));
         }

         public MethodDefinition.ImplementationDefinition.Optional<S> implement(Type... var1) {
            return this.implement(Arrays.asList(var1));
         }

         public MethodDefinition.ImplementationDefinition.Optional<S> implement(TypeDefinition... var1) {
            return this.implement((Collection)Arrays.asList(var1));
         }

         public InnerTypeDefinition.ForType<S> innerTypeOf(Class<?> var1) {
            return this.innerTypeOf((TypeDescription)TypeDescription.ForLoadedType.of(var1));
         }

         public InnerTypeDefinition<S> innerTypeOf(Constructor<?> var1) {
            return this.innerTypeOf((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var1)));
         }

         public InnerTypeDefinition<S> innerTypeOf(Method var1) {
            return this.innerTypeOf((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var1)));
         }

         public MethodDefinition.ImplementationDefinition<S> invokable(ElementMatcher<? super MethodDescription> var1) {
            return this.invokable(new LatentMatcher.Resolved(var1));
         }

         public Unloaded<S> make() {
            return this.make(TypeResolutionStrategy.Passive.INSTANCE);
         }

         public Unloaded<S> make(TypePool var1) {
            return this.make(TypeResolutionStrategy.Passive.INSTANCE, var1);
         }

         public Builder<S> merge(ModifierContributor.ForType... var1) {
            return this.merge(Arrays.asList(var1));
         }

         public MethodDefinition.ImplementationDefinition<S> method(ElementMatcher<? super MethodDescription> var1) {
            return this.invokable(ElementMatchers.isMethod().and(var1));
         }

         public Builder<S> modifiers(Collection<? extends ModifierContributor.ForType> var1) {
            return this.modifiers(ModifierContributor.Resolver.of(var1).resolve());
         }

         public Builder<S> modifiers(ModifierContributor.ForType... var1) {
            return this.modifiers((Collection)Arrays.asList(var1));
         }

         public Builder<S> nestHost(Class<?> var1) {
            return this.nestHost(TypeDescription.ForLoadedType.of(var1));
         }

         public Builder<S> nestMembers(List<? extends Class<?>> var1) {
            return this.nestMembers((Collection)(new TypeList.ForLoadedTypes(var1)));
         }

         public Builder<S> nestMembers(Class<?>... var1) {
            return this.nestMembers(Arrays.asList(var1));
         }

         public Builder<S> nestMembers(TypeDescription... var1) {
            return this.nestMembers((Collection)Arrays.asList(var1));
         }

         public Builder<S> noNestMate() {
            return this.nestHost(TargetType.DESCRIPTION);
         }

         public Builder<S> permittedSubclass(List<? extends Class<?>> var1) {
            return this.permittedSubclass((Collection)(new TypeList.ForLoadedTypes(var1)));
         }

         public Builder<S> permittedSubclass(Class<?>... var1) {
            return this.permittedSubclass(Arrays.asList(var1));
         }

         public Builder<S> permittedSubclass(TypeDescription... var1) {
            return this.permittedSubclass((Collection)Arrays.asList(var1));
         }

         public RecordComponentDefinition<S> recordComponent(ElementMatcher<? super RecordComponentDescription> var1) {
            return this.recordComponent(new LatentMatcher.Resolved(var1));
         }

         public Builder<S> require(TypeDescription var1, byte[] var2) {
            return this.require(var1, var2, LoadedTypeInitializer.NoOp.INSTANCE);
         }

         public Builder<S> require(TypeDescription var1, byte[] var2, LoadedTypeInitializer var3) {
            return this.require(new Default(var1, var2, var3, Collections.emptyList()));
         }

         public Builder<S> require(DynamicType... var1) {
            return this.require(Arrays.asList(var1));
         }

         public FieldDefinition.Optional<S> serialVersionUid(long var1) {
            return this.defineField("serialVersionUID", (Type)Long.TYPE, (ModifierContributor.ForField[])(Visibility.PRIVATE, FieldManifestation.FINAL, Ownership.STATIC)).value(var1);
         }

         public TypeVariableDefinition<S> typeVariable(String var1) {
            return this.typeVariable(var1, TypeDescription.Generic.OfNonGenericType.ForLoadedType.of(Object.class));
         }

         public TypeVariableDefinition<S> typeVariable(String var1, List<? extends Type> var2) {
            return this.typeVariable(var1, (Collection)(new TypeList.Generic.ForLoadedTypes(var2)));
         }

         public TypeVariableDefinition<S> typeVariable(String var1, Type... var2) {
            return this.typeVariable(var1, Arrays.asList(var2));
         }

         public TypeVariableDefinition<S> typeVariable(String var1, TypeDefinition... var2) {
            return this.typeVariable(var1, (Collection)Arrays.asList(var2));
         }

         public Builder<S> withHashCodeEquals() {
            return this.method(ElementMatchers.isHashCode()).intercept(HashCodeMethod.usingDefaultOffset().withIgnoredFields(ElementMatchers.isSynthetic())).method(ElementMatchers.isEquals()).intercept(EqualsMethod.isolated().withIgnoredFields(ElementMatchers.isSynthetic()));
         }

         public Builder<S> withToString() {
            return this.method(ElementMatchers.isToString()).intercept(ToStringMethod.prefixedBySimpleClassName());
         }

         public ContextClassVisitor wrap(ClassVisitor var1) {
            return this.wrap(var1, 0, 0);
         }

         public ContextClassVisitor wrap(ClassVisitor var1, TypePool var2) {
            return this.wrap(var1, var2, 0, 0);
         }

         @HashCodeAndEqualsPlugin.Enhance
         public abstract static class Adapter<U> extends UsingTypeWriter<U> {
            protected final AnnotationRetention annotationRetention;
            protected final AnnotationValueFilter.Factory annotationValueFilterFactory;
            protected final AsmVisitorWrapper asmVisitorWrapper;
            protected final AuxiliaryType.NamingStrategy auxiliaryTypeNamingStrategy;
            protected final List<? extends DynamicType> auxiliaryTypes;
            protected final ClassFileVersion classFileVersion;
            protected final ClassWriterStrategy classWriterStrategy;
            protected final FieldRegistry fieldRegistry;
            protected final LatentMatcher<? super MethodDescription> ignoredMethods;
            protected final Implementation.Context.Factory implementationContextFactory;
            protected final InstrumentedType.WithFlexibleName instrumentedType;
            protected final MethodGraph.Compiler methodGraphCompiler;
            protected final MethodRegistry methodRegistry;
            protected final RecordComponentRegistry recordComponentRegistry;
            protected final TypeAttributeAppender typeAttributeAppender;
            protected final TypeValidation typeValidation;
            protected final VisibilityBridgeStrategy visibilityBridgeStrategy;

            protected Adapter(InstrumentedType.WithFlexibleName var1, FieldRegistry var2, MethodRegistry var3, RecordComponentRegistry var4, TypeAttributeAppender var5, AsmVisitorWrapper var6, ClassFileVersion var7, AuxiliaryType.NamingStrategy var8, AnnotationValueFilter.Factory var9, AnnotationRetention var10, Implementation.Context.Factory var11, MethodGraph.Compiler var12, TypeValidation var13, VisibilityBridgeStrategy var14, ClassWriterStrategy var15, LatentMatcher<? super MethodDescription> var16, List<? extends DynamicType> var17) {
               this.instrumentedType = var1;
               this.fieldRegistry = var2;
               this.methodRegistry = var3;
               this.recordComponentRegistry = var4;
               this.typeAttributeAppender = var5;
               this.asmVisitorWrapper = var6;
               this.classFileVersion = var7;
               this.auxiliaryTypeNamingStrategy = var8;
               this.annotationValueFilterFactory = var9;
               this.annotationRetention = var10;
               this.implementationContextFactory = var11;
               this.methodGraphCompiler = var12;
               this.typeValidation = var13;
               this.visibilityBridgeStrategy = var14;
               this.classWriterStrategy = var15;
               this.ignoredMethods = var16;
               this.auxiliaryTypes = var17;
            }

            public Builder<U> annotateType(Collection<? extends AnnotationDescription> var1) {
               return this.materialize(this.instrumentedType.withAnnotations(new ArrayList(var1)), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public Builder<U> attribute(TypeAttributeAppender var1) {
               return this.materialize(this.instrumentedType, this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, new TypeAttributeAppender.Compound(new TypeAttributeAppender[]{this.typeAttributeAppender, var1}), this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public Builder<U> declaredTypes(Collection<? extends TypeDescription> var1) {
               return this.materialize(this.instrumentedType.withDeclaredTypes(new TypeList.Explicit(new ArrayList(var1))), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public MethodDefinition.ParameterDefinition.Initial<U> defineConstructor(int var1) {
               return new MethodDefinitionAdapter(this, new MethodDescription.Token(var1));
            }

            public FieldDefinition.Optional.Valuable<U> defineField(String var1, TypeDefinition var2, int var3) {
               return new FieldDefinitionAdapter(this, new FieldDescription.Token(var1, var3, var2.asGenericType()));
            }

            public MethodDefinition.ParameterDefinition.Initial<U> defineMethod(String var1, TypeDefinition var2, int var3) {
               return new MethodDefinitionAdapter(this, new MethodDescription.Token(var1, var3, var2.asGenericType()));
            }

            public RecordComponentDefinition.Optional<U> defineRecordComponent(String var1, TypeDefinition var2) {
               return new RecordComponentDefinitionAdapter(this, new RecordComponentDescription.Token(var1, var2.asGenericType()));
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
                  Adapter var3 = (Adapter)var1;
                  if (!var2.equals(var3.annotationRetention)) {
                     return false;
                  } else if (!this.typeValidation.equals(var3.typeValidation)) {
                     return false;
                  } else if (!this.instrumentedType.equals(var3.instrumentedType)) {
                     return false;
                  } else if (!this.fieldRegistry.equals(var3.fieldRegistry)) {
                     return false;
                  } else if (!this.methodRegistry.equals(var3.methodRegistry)) {
                     return false;
                  } else if (!this.recordComponentRegistry.equals(var3.recordComponentRegistry)) {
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
                  } else if (!this.visibilityBridgeStrategy.equals(var3.visibilityBridgeStrategy)) {
                     return false;
                  } else if (!this.classWriterStrategy.equals(var3.classWriterStrategy)) {
                     return false;
                  } else if (!this.ignoredMethods.equals(var3.ignoredMethods)) {
                     return false;
                  } else {
                     return this.auxiliaryTypes.equals(var3.auxiliaryTypes);
                  }
               }
            }

            public FieldDefinition.Valuable<U> field(LatentMatcher<? super FieldDescription> var1) {
               return new FieldMatchAdapter(this, var1);
            }

            public int hashCode() {
               return ((((((((((((((((this.getClass().hashCode() * 31 + this.instrumentedType.hashCode()) * 31 + this.fieldRegistry.hashCode()) * 31 + this.methodRegistry.hashCode()) * 31 + this.recordComponentRegistry.hashCode()) * 31 + this.typeAttributeAppender.hashCode()) * 31 + this.asmVisitorWrapper.hashCode()) * 31 + this.classFileVersion.hashCode()) * 31 + this.auxiliaryTypeNamingStrategy.hashCode()) * 31 + this.annotationValueFilterFactory.hashCode()) * 31 + this.annotationRetention.hashCode()) * 31 + this.implementationContextFactory.hashCode()) * 31 + this.methodGraphCompiler.hashCode()) * 31 + this.typeValidation.hashCode()) * 31 + this.visibilityBridgeStrategy.hashCode()) * 31 + this.classWriterStrategy.hashCode()) * 31 + this.ignoredMethods.hashCode()) * 31 + this.auxiliaryTypes.hashCode();
            }

            public Builder<U> ignoreAlso(LatentMatcher<? super MethodDescription> var1) {
               return this.materialize(this.instrumentedType, this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, new LatentMatcher.Disjunction(new LatentMatcher[]{this.ignoredMethods, var1}), this.auxiliaryTypes);
            }

            public MethodDefinition.ImplementationDefinition.Optional<U> implement(Collection<? extends TypeDefinition> var1) {
               return new OptionalMethodMatchAdapter(this, new TypeList.Generic.Explicit(new ArrayList(var1)));
            }

            public Builder<U> initializer(LoadedTypeInitializer var1) {
               return this.materialize(this.instrumentedType.withInitializer(var1), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public Builder<U> initializer(ByteCodeAppender var1) {
               return this.materialize(this.instrumentedType.withInitializer(var1), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public InnerTypeDefinition.ForType<U> innerTypeOf(TypeDescription var1) {
               return new InnerTypeDefinitionForTypeAdapter(this, var1);
            }

            public InnerTypeDefinition<U> innerTypeOf(MethodDescription.InDefinedShape var1) {
               Object var2;
               if (var1.isTypeInitializer()) {
                  var2 = new InnerTypeDefinitionForTypeAdapter(this, var1.getDeclaringType());
               } else {
                  var2 = new InnerTypeDefinitionForMethodAdapter(this, var1);
               }

               return (InnerTypeDefinition)var2;
            }

            public MethodDefinition.ImplementationDefinition<U> invokable(LatentMatcher<? super MethodDescription> var1) {
               return new MethodMatchAdapter(this, var1);
            }

            protected abstract Builder<U> materialize(InstrumentedType.WithFlexibleName var1, FieldRegistry var2, MethodRegistry var3, RecordComponentRegistry var4, TypeAttributeAppender var5, AsmVisitorWrapper var6, ClassFileVersion var7, AuxiliaryType.NamingStrategy var8, AnnotationValueFilter.Factory var9, AnnotationRetention var10, Implementation.Context.Factory var11, MethodGraph.Compiler var12, TypeValidation var13, VisibilityBridgeStrategy var14, ClassWriterStrategy var15, LatentMatcher<? super MethodDescription> var16, List<? extends DynamicType> var17);

            public Builder<U> merge(Collection<? extends ModifierContributor.ForType> var1) {
               return this.materialize(this.instrumentedType.withModifiers(ModifierContributor.Resolver.of(var1).resolve(this.instrumentedType.getModifiers())), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public Builder<U> modifiers(int var1) {
               return this.materialize(this.instrumentedType.withModifiers(var1), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public Builder<U> name(String var1) {
               return this.materialize(this.instrumentedType.withName(var1), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public Builder<U> nestHost(TypeDescription var1) {
               return this.materialize(this.instrumentedType.withNestHost(var1), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public Builder<U> nestMembers(Collection<? extends TypeDescription> var1) {
               return this.materialize(this.instrumentedType.withNestMembers(new TypeList.Explicit(new ArrayList(var1))), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public Builder<U> permittedSubclass(Collection<? extends TypeDescription> var1) {
               return this.materialize(this.instrumentedType.withPermittedSubclasses(new TypeList.Explicit(new ArrayList(var1))), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public RecordComponentDefinition<U> recordComponent(LatentMatcher<? super RecordComponentDescription> var1) {
               return new RecordComponentMatchAdapter(this, var1);
            }

            public Builder<U> require(Collection<DynamicType> var1) {
               return this.materialize(this.instrumentedType, this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, CompoundList.of((List)this.auxiliaryTypes, (List)(new ArrayList(var1))));
            }

            public Builder<U> suffix(String var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append(this.instrumentedType.getName());
               var2.append("$");
               var2.append(var1);
               return this.name(var2.toString());
            }

            public TypeDescription toTypeDescription() {
               return this.instrumentedType;
            }

            public Builder<U> topLevelType() {
               return this.materialize(this.instrumentedType.withDeclaringType(TypeDescription.UNDEFINED).withEnclosingType(TypeDescription.UNDEFINED).withLocalClass(false), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public Builder<U> transform(ElementMatcher<? super TypeDescription.Generic> var1, Transformer<TypeVariableToken> var2) {
               return this.materialize(this.instrumentedType.withTypeVariables(var1, var2), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public TypeVariableDefinition<U> typeVariable(String var1, Collection<? extends TypeDefinition> var2) {
               return new TypeVariableDefinitionAdapter(this, new TypeVariableToken(var1, new TypeList.Generic.Explicit(new ArrayList(var2))));
            }

            public Builder<U> unsealed() {
               return this.materialize(this.instrumentedType.withPermittedSubclasses(TypeList.UNDEFINED), this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, this.asmVisitorWrapper, this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            public Builder<U> visit(AsmVisitorWrapper var1) {
               return this.materialize(this.instrumentedType, this.fieldRegistry, this.methodRegistry, this.recordComponentRegistry, this.typeAttributeAppender, new AsmVisitorWrapper.Compound(new AsmVisitorWrapper[]{this.asmVisitorWrapper, var1}), this.classFileVersion, this.auxiliaryTypeNamingStrategy, this.annotationValueFilterFactory, this.annotationRetention, this.implementationContextFactory, this.methodGraphCompiler, this.typeValidation, this.visibilityBridgeStrategy, this.classWriterStrategy, this.ignoredMethods, this.auxiliaryTypes);
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class FieldDefinitionAdapter extends FieldDefinition.Optional.Valuable.AbstractBase.Adapter<U> {
               final Adapter this$0;
               private final FieldDescription.Token token;

               protected FieldDefinitionAdapter(Adapter var1, FieldDescription.Token var2) {
                  this(var1, FieldAttributeAppender.ForInstrumentedField.INSTANCE, Transformer.NoOp.make(), FieldDescription.NO_DEFAULT_VALUE, var2);
               }

               protected FieldDefinitionAdapter(Adapter var1, FieldAttributeAppender.Factory var2, @MaybeNull Transformer var3, Object var4, FieldDescription.Token var5) {
                  super(var2, var3, var4);
                  this.this$0 = var1;
                  this.token = var5;
               }

               public FieldDefinition.Optional<U> annotateField(Collection<? extends AnnotationDescription> var1) {
                  return this.this$0.new FieldDefinitionAdapter(this.this$0, this.fieldAttributeAppenderFactory, this.transformer, this.defaultValue, new FieldDescription.Token(this.token.getName(), this.token.getModifiers(), this.token.getType(), CompoundList.of((List)this.token.getAnnotations(), (List)(new ArrayList(var1)))));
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
                     FieldDescription.Token var2 = this.token;
                     FieldDefinitionAdapter var3 = (FieldDefinitionAdapter)var1;
                     if (!var2.equals(var3.token)) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (super.hashCode() * 31 + this.token.hashCode()) * 31 + this.this$0.hashCode();
               }

               protected FieldDefinition.Optional<U> materialize(FieldAttributeAppender.Factory var1, Transformer<FieldDescription> var2, @MaybeNull Object var3) {
                  return this.this$0.new FieldDefinitionAdapter(this.this$0, var1, var2, var3, this.token);
               }

               protected Builder<U> materialize() {
                  Adapter var1 = this.this$0;
                  return var1.materialize(var1.instrumentedType.withField(this.token), this.this$0.fieldRegistry.prepend(new LatentMatcher.ForFieldToken(this.token), this.fieldAttributeAppenderFactory, this.defaultValue, this.transformer), this.this$0.methodRegistry, this.this$0.recordComponentRegistry, this.this$0.typeAttributeAppender, this.this$0.asmVisitorWrapper, this.this$0.classFileVersion, this.this$0.auxiliaryTypeNamingStrategy, this.this$0.annotationValueFilterFactory, this.this$0.annotationRetention, this.this$0.implementationContextFactory, this.this$0.methodGraphCompiler, this.this$0.typeValidation, this.this$0.visibilityBridgeStrategy, this.this$0.classWriterStrategy, this.this$0.ignoredMethods, this.this$0.auxiliaryTypes);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class FieldMatchAdapter extends FieldDefinition.Optional.Valuable.AbstractBase.Adapter<U> {
               private final LatentMatcher<? super FieldDescription> matcher;
               final Adapter this$0;

               protected FieldMatchAdapter(Adapter var1, FieldAttributeAppender.Factory var2, @MaybeNull Transformer var3, Object var4, LatentMatcher var5) {
                  super(var2, var3, var4);
                  this.this$0 = var1;
                  this.matcher = var5;
               }

               protected FieldMatchAdapter(Adapter var1, LatentMatcher var2) {
                  this(var1, FieldAttributeAppender.NoOp.INSTANCE, Transformer.NoOp.make(), FieldDescription.NO_DEFAULT_VALUE, var2);
               }

               public FieldDefinition.Optional<U> annotateField(Collection<? extends AnnotationDescription> var1) {
                  return this.attribute(new FieldAttributeAppender.Explicit(new ArrayList(var1)));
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
                     LatentMatcher var2 = this.matcher;
                     FieldMatchAdapter var3 = (FieldMatchAdapter)var1;
                     if (!var2.equals(var3.matcher)) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (super.hashCode() * 31 + this.matcher.hashCode()) * 31 + this.this$0.hashCode();
               }

               protected FieldDefinition.Optional<U> materialize(FieldAttributeAppender.Factory var1, Transformer<FieldDescription> var2, @MaybeNull Object var3) {
                  return this.this$0.new FieldMatchAdapter(this.this$0, var1, var2, var3, this.matcher);
               }

               protected Builder<U> materialize() {
                  Adapter var1 = this.this$0;
                  return var1.materialize(var1.instrumentedType, this.this$0.fieldRegistry.prepend(this.matcher, this.fieldAttributeAppenderFactory, this.defaultValue, this.transformer), this.this$0.methodRegistry, this.this$0.recordComponentRegistry, this.this$0.typeAttributeAppender, this.this$0.asmVisitorWrapper, this.this$0.classFileVersion, this.this$0.auxiliaryTypeNamingStrategy, this.this$0.annotationValueFilterFactory, this.this$0.annotationRetention, this.this$0.implementationContextFactory, this.this$0.methodGraphCompiler, this.this$0.typeValidation, this.this$0.visibilityBridgeStrategy, this.this$0.classWriterStrategy, this.this$0.ignoredMethods, this.this$0.auxiliaryTypes);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class InnerTypeDefinitionForMethodAdapter extends Delegator<U> implements InnerTypeDefinition<U> {
               private final MethodDescription.InDefinedShape methodDescription;
               final Adapter this$0;

               protected InnerTypeDefinitionForMethodAdapter(Adapter var1, MethodDescription.InDefinedShape var2) {
                  this.this$0 = var1;
                  this.methodDescription = var2;
               }

               public Builder<U> asAnonymousType() {
                  Adapter var1 = this.this$0;
                  return var1.materialize(var1.instrumentedType.withDeclaringType(TypeDescription.UNDEFINED).withEnclosingMethod(this.methodDescription).withAnonymousClass(true), this.this$0.fieldRegistry, this.this$0.methodRegistry, this.this$0.recordComponentRegistry, this.this$0.typeAttributeAppender, this.this$0.asmVisitorWrapper, this.this$0.classFileVersion, this.this$0.auxiliaryTypeNamingStrategy, this.this$0.annotationValueFilterFactory, this.this$0.annotationRetention, this.this$0.implementationContextFactory, this.this$0.methodGraphCompiler, this.this$0.typeValidation, this.this$0.visibilityBridgeStrategy, this.this$0.classWriterStrategy, this.this$0.ignoredMethods, this.this$0.auxiliaryTypes);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     MethodDescription.InDefinedShape var2 = this.methodDescription;
                     InnerTypeDefinitionForMethodAdapter var3 = (InnerTypeDefinitionForMethodAdapter)var1;
                     if (!var2.equals(var3.methodDescription)) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.methodDescription.hashCode()) * 31 + this.this$0.hashCode();
               }

               protected Builder<U> materialize() {
                  Adapter var1 = this.this$0;
                  return var1.materialize(var1.instrumentedType.withDeclaringType(TypeDescription.UNDEFINED).withEnclosingMethod(this.methodDescription).withLocalClass(true), this.this$0.fieldRegistry, this.this$0.methodRegistry, this.this$0.recordComponentRegistry, this.this$0.typeAttributeAppender, this.this$0.asmVisitorWrapper, this.this$0.classFileVersion, this.this$0.auxiliaryTypeNamingStrategy, this.this$0.annotationValueFilterFactory, this.this$0.annotationRetention, this.this$0.implementationContextFactory, this.this$0.methodGraphCompiler, this.this$0.typeValidation, this.this$0.visibilityBridgeStrategy, this.this$0.classWriterStrategy, this.this$0.ignoredMethods, this.this$0.auxiliaryTypes);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class InnerTypeDefinitionForTypeAdapter extends Delegator<U> implements InnerTypeDefinition.ForType<U> {
               final Adapter this$0;
               private final TypeDescription typeDescription;

               protected InnerTypeDefinitionForTypeAdapter(Adapter var1, TypeDescription var2) {
                  this.this$0 = var1;
                  this.typeDescription = var2;
               }

               public Builder<U> asAnonymousType() {
                  Adapter var1 = this.this$0;
                  return var1.materialize(var1.instrumentedType.withDeclaringType(TypeDescription.UNDEFINED).withEnclosingType(this.typeDescription).withAnonymousClass(true), this.this$0.fieldRegistry, this.this$0.methodRegistry, this.this$0.recordComponentRegistry, this.this$0.typeAttributeAppender, this.this$0.asmVisitorWrapper, this.this$0.classFileVersion, this.this$0.auxiliaryTypeNamingStrategy, this.this$0.annotationValueFilterFactory, this.this$0.annotationRetention, this.this$0.implementationContextFactory, this.this$0.methodGraphCompiler, this.this$0.typeValidation, this.this$0.visibilityBridgeStrategy, this.this$0.classWriterStrategy, this.this$0.ignoredMethods, this.this$0.auxiliaryTypes);
               }

               public Builder<U> asMemberType() {
                  Adapter var1 = this.this$0;
                  return var1.materialize(var1.instrumentedType.withDeclaringType(this.typeDescription).withEnclosingType(this.typeDescription).withAnonymousClass(false).withLocalClass(false), this.this$0.fieldRegistry, this.this$0.methodRegistry, this.this$0.recordComponentRegistry, this.this$0.typeAttributeAppender, this.this$0.asmVisitorWrapper, this.this$0.classFileVersion, this.this$0.auxiliaryTypeNamingStrategy, this.this$0.annotationValueFilterFactory, this.this$0.annotationRetention, this.this$0.implementationContextFactory, this.this$0.methodGraphCompiler, this.this$0.typeValidation, this.this$0.visibilityBridgeStrategy, this.this$0.classWriterStrategy, this.this$0.ignoredMethods, this.this$0.auxiliaryTypes);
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
                     InnerTypeDefinitionForTypeAdapter var3 = (InnerTypeDefinitionForTypeAdapter)var1;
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

               protected Builder<U> materialize() {
                  Adapter var1 = this.this$0;
                  return var1.materialize(var1.instrumentedType.withDeclaringType(TypeDescription.UNDEFINED).withEnclosingType(this.typeDescription).withLocalClass(true), this.this$0.fieldRegistry, this.this$0.methodRegistry, this.this$0.recordComponentRegistry, this.this$0.typeAttributeAppender, this.this$0.asmVisitorWrapper, this.this$0.classFileVersion, this.this$0.auxiliaryTypeNamingStrategy, this.this$0.annotationValueFilterFactory, this.this$0.annotationRetention, this.this$0.implementationContextFactory, this.this$0.methodGraphCompiler, this.this$0.typeValidation, this.this$0.visibilityBridgeStrategy, this.this$0.classWriterStrategy, this.this$0.ignoredMethods, this.this$0.auxiliaryTypes);
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class MethodDefinitionAdapter extends MethodDefinition.ParameterDefinition.Initial.AbstractBase<U> {
               final Adapter this$0;
               private final MethodDescription.Token token;

               protected MethodDefinitionAdapter(Adapter var1, MethodDescription.Token var2) {
                  this.this$0 = var1;
                  this.token = var2;
               }

               private MethodDefinition.ReceiverTypeDefinition<U> materialize(MethodRegistry.Handler var1) {
                  return new AnnotationAdapter(this, var1);
               }

               public MethodDefinition.ReceiverTypeDefinition<U> defaultValue(AnnotationValue<?, ?> var1) {
                  return (this.this$0.new MethodDefinitionAdapter(this.this$0, new MethodDescription.Token(this.token.getName(), ModifierContributor.Resolver.of(MethodManifestation.ABSTRACT).resolve(this.token.getModifiers()), this.token.getTypeVariableTokens(), this.token.getReturnType(), this.token.getParameterTokens(), this.token.getExceptionTypes(), this.token.getAnnotations(), var1, this.token.getReceiverType()))).materialize(new MethodRegistry.Handler.ForAnnotationValue(var1));
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     MethodDescription.Token var2 = this.token;
                     MethodDefinitionAdapter var3 = (MethodDefinitionAdapter)var1;
                     if (!var2.equals(var3.token)) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.token.hashCode()) * 31 + this.this$0.hashCode();
               }

               public MethodDefinition.ReceiverTypeDefinition<U> intercept(Implementation var1) {
                  return this.materialize(new MethodRegistry.Handler.ForImplementation(var1));
               }

               public MethodDefinition.ExceptionDefinition<U> throwing(Collection<? extends TypeDefinition> var1) {
                  return this.this$0.new MethodDefinitionAdapter(this.this$0, new MethodDescription.Token(this.token.getName(), this.token.getModifiers(), this.token.getTypeVariableTokens(), this.token.getReturnType(), this.token.getParameterTokens(), CompoundList.of((List)this.token.getExceptionTypes(), (List)(new TypeList.Generic.Explicit(new ArrayList(var1)))), this.token.getAnnotations(), this.token.getDefaultValue(), this.token.getReceiverType()));
               }

               public MethodDefinition.TypeVariableDefinition.Annotatable<U> typeVariable(String var1, Collection<? extends TypeDefinition> var2) {
                  return new TypeVariableAnnotationAdapter(this, new TypeVariableToken(var1, new TypeList.Generic.Explicit(new ArrayList(var2))));
               }

               public MethodDefinition.ParameterDefinition.Annotatable<U> withParameter(TypeDefinition var1, String var2, int var3) {
                  return new ParameterAnnotationAdapter(this, new ParameterDescription.Token(var1.asGenericType(), var2, var3));
               }

               public MethodDefinition.ParameterDefinition.Simple.Annotatable<U> withParameter(TypeDefinition var1) {
                  return new SimpleParameterAnnotationAdapter(this, new ParameterDescription.Token(var1.asGenericType()));
               }

               public MethodDefinition.ReceiverTypeDefinition<U> withoutCode() {
                  Adapter var3 = this.this$0;
                  String var2 = this.token.getName();
                  int var1;
                  if ((this.token.getModifiers() & 256) == 0) {
                     var1 = ModifierContributor.Resolver.of(MethodManifestation.ABSTRACT).resolve(this.token.getModifiers());
                  } else {
                     var1 = this.token.getModifiers();
                  }

                  return (var3.new MethodDefinitionAdapter(var3, new MethodDescription.Token(var2, var1, this.token.getTypeVariableTokens(), this.token.getReturnType(), this.token.getParameterTokens(), this.token.getExceptionTypes(), this.token.getAnnotations(), this.token.getDefaultValue(), this.token.getReceiverType()))).materialize(MethodRegistry.Handler.ForAbstractMethod.INSTANCE);
               }

               @HashCodeAndEqualsPlugin.Enhance(
                  includeSyntheticFields = true
               )
               protected class AnnotationAdapter extends MethodDefinition.AbstractBase.Adapter<U> {
                  final MethodDefinitionAdapter this$1;

                  protected AnnotationAdapter(MethodDefinitionAdapter var1, MethodRegistry.Handler var2) {
                     this(var1, var2, MethodAttributeAppender.ForInstrumentedMethod.INCLUDING_RECEIVER, Transformer.NoOp.make());
                  }

                  protected AnnotationAdapter(MethodDefinitionAdapter var1, MethodRegistry.Handler var2, MethodAttributeAppender.Factory var3, Transformer var4) {
                     super(var2, var3, var4);
                     this.this$1 = var1;
                  }

                  public MethodDefinition<U> annotateMethod(Collection<? extends AnnotationDescription> var1) {
                     return this.this$1.this$0.new MethodDefinitionAdapter(this.this$1.this$0, new MethodDescription.Token(this.this$1.token.getName(), this.this$1.token.getModifiers(), this.this$1.token.getTypeVariableTokens(), this.this$1.token.getReturnType(), this.this$1.token.getParameterTokens(), this.this$1.token.getExceptionTypes(), CompoundList.of((List)this.this$1.token.getAnnotations(), (List)(new ArrayList(var1))), this.this$1.token.getDefaultValue(), this.this$1.token.getReceiverType())).new AnnotationAdapter(this.this$1.this$0.new MethodDefinitionAdapter(this.this$1.this$0, new MethodDescription.Token(this.this$1.token.getName(), this.this$1.token.getModifiers(), this.this$1.token.getTypeVariableTokens(), this.this$1.token.getReturnType(), this.this$1.token.getParameterTokens(), this.this$1.token.getExceptionTypes(), CompoundList.of((List)this.this$1.token.getAnnotations(), (List)(new ArrayList(var1))), this.this$1.token.getDefaultValue(), this.this$1.token.getReceiverType())), this.handler, this.methodAttributeAppenderFactory, this.transformer);
                  }

                  public MethodDefinition<U> annotateParameter(int var1, Collection<? extends AnnotationDescription> var2) {
                     ArrayList var3 = new ArrayList(this.this$1.token.getParameterTokens());
                     var3.set(var1, new ParameterDescription.Token(((ParameterDescription.Token)this.this$1.token.getParameterTokens().get(var1)).getType(), CompoundList.of((List)((ParameterDescription.Token)this.this$1.token.getParameterTokens().get(var1)).getAnnotations(), (List)(new ArrayList(var2))), ((ParameterDescription.Token)this.this$1.token.getParameterTokens().get(var1)).getName(), ((ParameterDescription.Token)this.this$1.token.getParameterTokens().get(var1)).getModifiers()));
                     return this.this$1.this$0.new MethodDefinitionAdapter(this.this$1.this$0, new MethodDescription.Token(this.this$1.token.getName(), this.this$1.token.getModifiers(), this.this$1.token.getTypeVariableTokens(), this.this$1.token.getReturnType(), var3, this.this$1.token.getExceptionTypes(), this.this$1.token.getAnnotations(), this.this$1.token.getDefaultValue(), this.this$1.token.getReceiverType())).new AnnotationAdapter(this.this$1.this$0.new MethodDefinitionAdapter(this.this$1.this$0, new MethodDescription.Token(this.this$1.token.getName(), this.this$1.token.getModifiers(), this.this$1.token.getTypeVariableTokens(), this.this$1.token.getReturnType(), var3, this.this$1.token.getExceptionTypes(), this.this$1.token.getAnnotations(), this.this$1.token.getDefaultValue(), this.this$1.token.getReceiverType())), this.handler, this.methodAttributeAppenderFactory, this.transformer);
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
                        return this.this$1.equals(((AnnotationAdapter)var1).this$1);
                     }
                  }

                  public int hashCode() {
                     return super.hashCode() * 31 + this.this$1.hashCode();
                  }

                  protected MethodDefinition<U> materialize(MethodRegistry.Handler var1, MethodAttributeAppender.Factory var2, Transformer<MethodDescription> var3) {
                     return this.this$1.new AnnotationAdapter(this.this$1, var1, var2, var3);
                  }

                  protected Builder<U> materialize() {
                     return this.this$1.this$0.materialize(this.this$1.this$0.instrumentedType.withMethod(this.this$1.token), this.this$1.this$0.fieldRegistry, this.this$1.this$0.methodRegistry.prepend(new LatentMatcher.ForMethodToken(this.this$1.token), this.handler, this.methodAttributeAppenderFactory, this.transformer), this.this$1.this$0.recordComponentRegistry, this.this$1.this$0.typeAttributeAppender, this.this$1.this$0.asmVisitorWrapper, this.this$1.this$0.classFileVersion, this.this$1.this$0.auxiliaryTypeNamingStrategy, this.this$1.this$0.annotationValueFilterFactory, this.this$1.this$0.annotationRetention, this.this$1.this$0.implementationContextFactory, this.this$1.this$0.methodGraphCompiler, this.this$1.this$0.typeValidation, this.this$1.this$0.visibilityBridgeStrategy, this.this$1.this$0.classWriterStrategy, this.this$1.this$0.ignoredMethods, this.this$1.this$0.auxiliaryTypes);
                  }

                  public MethodDefinition<U> receiverType(TypeDescription.Generic var1) {
                     return this.this$1.this$0.new MethodDefinitionAdapter(this.this$1.this$0, new MethodDescription.Token(this.this$1.token.getName(), this.this$1.token.getModifiers(), this.this$1.token.getTypeVariableTokens(), this.this$1.token.getReturnType(), this.this$1.token.getParameterTokens(), this.this$1.token.getExceptionTypes(), this.this$1.token.getAnnotations(), this.this$1.token.getDefaultValue(), var1)).new AnnotationAdapter(this.this$1.this$0.new MethodDefinitionAdapter(this.this$1.this$0, new MethodDescription.Token(this.this$1.token.getName(), this.this$1.token.getModifiers(), this.this$1.token.getTypeVariableTokens(), this.this$1.token.getReturnType(), this.this$1.token.getParameterTokens(), this.this$1.token.getExceptionTypes(), this.this$1.token.getAnnotations(), this.this$1.token.getDefaultValue(), var1)), this.handler, this.methodAttributeAppenderFactory, this.transformer);
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance(
                  includeSyntheticFields = true
               )
               protected class ParameterAnnotationAdapter extends MethodDefinition.ParameterDefinition.Annotatable.AbstractBase.Adapter<U> {
                  final MethodDefinitionAdapter this$1;
                  private final ParameterDescription.Token token;

                  protected ParameterAnnotationAdapter(MethodDefinitionAdapter var1, ParameterDescription.Token var2) {
                     this.this$1 = var1;
                     this.token = var2;
                  }

                  public MethodDefinition.ParameterDefinition.Annotatable<U> annotateParameter(Collection<? extends AnnotationDescription> var1) {
                     return this.this$1.new ParameterAnnotationAdapter(this.this$1, new ParameterDescription.Token(this.token.getType(), CompoundList.of((List)this.token.getAnnotations(), (List)(new ArrayList(var1))), this.token.getName(), this.token.getModifiers()));
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        ParameterDescription.Token var2 = this.token;
                        ParameterAnnotationAdapter var3 = (ParameterAnnotationAdapter)var1;
                        if (!var2.equals(var3.token)) {
                           return false;
                        } else {
                           return this.this$1.equals(var3.this$1);
                        }
                     }
                  }

                  public int hashCode() {
                     return (this.getClass().hashCode() * 31 + this.token.hashCode()) * 31 + this.this$1.hashCode();
                  }

                  protected MethodDefinition.ParameterDefinition<U> materialize() {
                     return this.this$1.this$0.new MethodDefinitionAdapter(this.this$1.this$0, new MethodDescription.Token(this.this$1.token.getName(), this.this$1.token.getModifiers(), this.this$1.token.getTypeVariableTokens(), this.this$1.token.getReturnType(), CompoundList.of((List)this.this$1.token.getParameterTokens(), (Object)this.token), this.this$1.token.getExceptionTypes(), this.this$1.token.getAnnotations(), this.this$1.token.getDefaultValue(), this.this$1.token.getReceiverType()));
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance(
                  includeSyntheticFields = true
               )
               protected class SimpleParameterAnnotationAdapter extends MethodDefinition.ParameterDefinition.Simple.Annotatable.AbstractBase.Adapter<U> {
                  final MethodDefinitionAdapter this$1;
                  private final ParameterDescription.Token token;

                  protected SimpleParameterAnnotationAdapter(MethodDefinitionAdapter var1, ParameterDescription.Token var2) {
                     this.this$1 = var1;
                     this.token = var2;
                  }

                  public MethodDefinition.ParameterDefinition.Simple.Annotatable<U> annotateParameter(Collection<? extends AnnotationDescription> var1) {
                     return this.this$1.new SimpleParameterAnnotationAdapter(this.this$1, new ParameterDescription.Token(this.token.getType(), CompoundList.of((List)this.token.getAnnotations(), (List)(new ArrayList(var1))), this.token.getName(), this.token.getModifiers()));
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        ParameterDescription.Token var2 = this.token;
                        SimpleParameterAnnotationAdapter var3 = (SimpleParameterAnnotationAdapter)var1;
                        if (!var2.equals(var3.token)) {
                           return false;
                        } else {
                           return this.this$1.equals(var3.this$1);
                        }
                     }
                  }

                  public int hashCode() {
                     return (this.getClass().hashCode() * 31 + this.token.hashCode()) * 31 + this.this$1.hashCode();
                  }

                  protected MethodDefinition.ParameterDefinition.Simple<U> materialize() {
                     return this.this$1.this$0.new MethodDefinitionAdapter(this.this$1.this$0, new MethodDescription.Token(this.this$1.token.getName(), this.this$1.token.getModifiers(), this.this$1.token.getTypeVariableTokens(), this.this$1.token.getReturnType(), CompoundList.of((List)this.this$1.token.getParameterTokens(), (Object)this.token), this.this$1.token.getExceptionTypes(), this.this$1.token.getAnnotations(), this.this$1.token.getDefaultValue(), this.this$1.token.getReceiverType()));
                  }
               }

               @HashCodeAndEqualsPlugin.Enhance(
                  includeSyntheticFields = true
               )
               protected class TypeVariableAnnotationAdapter extends MethodDefinition.TypeVariableDefinition.Annotatable.AbstractBase.Adapter<U> {
                  final MethodDefinitionAdapter this$1;
                  private final TypeVariableToken token;

                  protected TypeVariableAnnotationAdapter(MethodDefinitionAdapter var1, TypeVariableToken var2) {
                     this.this$1 = var1;
                     this.token = var2;
                  }

                  public MethodDefinition.TypeVariableDefinition.Annotatable<U> annotateTypeVariable(Collection<? extends AnnotationDescription> var1) {
                     return this.this$1.new TypeVariableAnnotationAdapter(this.this$1, new TypeVariableToken(this.token.getSymbol(), this.token.getBounds(), CompoundList.of((List)this.token.getAnnotations(), (List)(new ArrayList(var1)))));
                  }

                  public boolean equals(@MaybeNull Object var1) {
                     if (this == var1) {
                        return true;
                     } else if (var1 == null) {
                        return false;
                     } else if (this.getClass() != var1.getClass()) {
                        return false;
                     } else {
                        TypeVariableToken var2 = this.token;
                        TypeVariableAnnotationAdapter var3 = (TypeVariableAnnotationAdapter)var1;
                        if (!var2.equals(var3.token)) {
                           return false;
                        } else {
                           return this.this$1.equals(var3.this$1);
                        }
                     }
                  }

                  public int hashCode() {
                     return (this.getClass().hashCode() * 31 + this.token.hashCode()) * 31 + this.this$1.hashCode();
                  }

                  protected MethodDefinition.ParameterDefinition<U> materialize() {
                     return this.this$1.this$0.new MethodDefinitionAdapter(this.this$1.this$0, new MethodDescription.Token(this.this$1.token.getName(), this.this$1.token.getModifiers(), CompoundList.of((List)this.this$1.token.getTypeVariableTokens(), (Object)this.token), this.this$1.token.getReturnType(), this.this$1.token.getParameterTokens(), this.this$1.token.getExceptionTypes(), this.this$1.token.getAnnotations(), this.this$1.token.getDefaultValue(), this.this$1.token.getReceiverType()));
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class MethodMatchAdapter extends MethodDefinition.ImplementationDefinition.AbstractBase<U> {
               private final LatentMatcher<? super MethodDescription> matcher;
               final Adapter this$0;

               protected MethodMatchAdapter(Adapter var1, LatentMatcher var2) {
                  this.this$0 = var1;
                  this.matcher = var2;
               }

               private MethodDefinition.ReceiverTypeDefinition<U> materialize(MethodRegistry.Handler var1) {
                  return new AnnotationAdapter(this, var1);
               }

               public MethodDefinition.ReceiverTypeDefinition<U> defaultValue(AnnotationValue<?, ?> var1) {
                  return this.materialize(new MethodRegistry.Handler.ForAnnotationValue(var1));
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     LatentMatcher var2 = this.matcher;
                     MethodMatchAdapter var3 = (MethodMatchAdapter)var1;
                     if (!var2.equals(var3.matcher)) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.matcher.hashCode()) * 31 + this.this$0.hashCode();
               }

               public MethodDefinition.ReceiverTypeDefinition<U> intercept(Implementation var1) {
                  return this.materialize(new MethodRegistry.Handler.ForImplementation(var1));
               }

               public MethodDefinition.ReceiverTypeDefinition<U> withoutCode() {
                  return this.materialize(MethodRegistry.Handler.ForAbstractMethod.INSTANCE);
               }

               @HashCodeAndEqualsPlugin.Enhance(
                  includeSyntheticFields = true
               )
               protected class AnnotationAdapter extends MethodDefinition.AbstractBase.Adapter<U> {
                  final MethodMatchAdapter this$1;

                  protected AnnotationAdapter(MethodMatchAdapter var1, MethodRegistry.Handler var2) {
                     this(var1, var2, MethodAttributeAppender.NoOp.INSTANCE, Transformer.NoOp.make());
                  }

                  protected AnnotationAdapter(MethodMatchAdapter var1, MethodRegistry.Handler var2, MethodAttributeAppender.Factory var3, Transformer var4) {
                     super(var2, var3, var4);
                     this.this$1 = var1;
                  }

                  public MethodDefinition<U> annotateMethod(Collection<? extends AnnotationDescription> var1) {
                     return this.this$1.new AnnotationAdapter(this.this$1, this.handler, new MethodAttributeAppender.Factory.Compound(new MethodAttributeAppender.Factory[]{this.methodAttributeAppenderFactory, new MethodAttributeAppender.Explicit(new ArrayList(var1))}), this.transformer);
                  }

                  public MethodDefinition<U> annotateParameter(int var1, Collection<? extends AnnotationDescription> var2) {
                     return this.this$1.new AnnotationAdapter(this.this$1, this.handler, new MethodAttributeAppender.Factory.Compound(new MethodAttributeAppender.Factory[]{this.methodAttributeAppenderFactory, new MethodAttributeAppender.Explicit(var1, new ArrayList(var2))}), this.transformer);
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
                        return this.this$1.equals(((AnnotationAdapter)var1).this$1);
                     }
                  }

                  public int hashCode() {
                     return super.hashCode() * 31 + this.this$1.hashCode();
                  }

                  protected MethodDefinition<U> materialize(MethodRegistry.Handler var1, MethodAttributeAppender.Factory var2, Transformer<MethodDescription> var3) {
                     return this.this$1.new AnnotationAdapter(this.this$1, var1, var2, var3);
                  }

                  protected Builder<U> materialize() {
                     return this.this$1.this$0.materialize(this.this$1.this$0.instrumentedType, this.this$1.this$0.fieldRegistry, this.this$1.this$0.methodRegistry.prepend(this.this$1.matcher, this.handler, this.methodAttributeAppenderFactory, this.transformer), this.this$1.this$0.recordComponentRegistry, this.this$1.this$0.typeAttributeAppender, this.this$1.this$0.asmVisitorWrapper, this.this$1.this$0.classFileVersion, this.this$1.this$0.auxiliaryTypeNamingStrategy, this.this$1.this$0.annotationValueFilterFactory, this.this$1.this$0.annotationRetention, this.this$1.this$0.implementationContextFactory, this.this$1.this$0.methodGraphCompiler, this.this$1.this$0.typeValidation, this.this$1.this$0.visibilityBridgeStrategy, this.this$1.this$0.classWriterStrategy, this.this$1.this$0.ignoredMethods, this.this$1.this$0.auxiliaryTypes);
                  }

                  public MethodDefinition<U> receiverType(TypeDescription.Generic var1) {
                     return this.this$1.new AnnotationAdapter(this.this$1, this.handler, new MethodAttributeAppender.Factory.Compound(new MethodAttributeAppender.Factory[]{this.methodAttributeAppenderFactory, new MethodAttributeAppender.ForReceiverType(var1)}), this.transformer);
                  }
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class OptionalMethodMatchAdapter extends Delegator<U> implements MethodDefinition.ImplementationDefinition.Optional<U> {
               private final TypeList.Generic interfaces;
               final Adapter this$0;

               protected OptionalMethodMatchAdapter(Adapter var1, TypeList.Generic var2) {
                  this.this$0 = var1;
                  this.interfaces = var2;
               }

               private MethodDefinition.ImplementationDefinition<U> interfaceType() {
                  ElementMatcher.Junction var1 = ElementMatchers.none();

                  for(Iterator var2 = this.interfaces.asErasures().iterator(); var2.hasNext(); var1 = var1.or(ElementMatchers.isSuperTypeOf((TypeDescription)var2.next()))) {
                  }

                  return this.materialize().invokable((ElementMatcher)ElementMatchers.isDeclaredBy((ElementMatcher)ElementMatchers.isInterface().and(var1)));
               }

               public <V> MethodDefinition.ReceiverTypeDefinition<U> defaultValue(V var1, Class<? extends V> var2) {
                  return this.interfaceType().defaultValue(var1, var2);
               }

               public MethodDefinition.ReceiverTypeDefinition<U> defaultValue(AnnotationValue<?, ?> var1) {
                  return this.interfaceType().defaultValue(var1);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     TypeList.Generic var2 = this.interfaces;
                     OptionalMethodMatchAdapter var3 = (OptionalMethodMatchAdapter)var1;
                     if (!var2.equals(var3.interfaces)) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.interfaces.hashCode()) * 31 + this.this$0.hashCode();
               }

               public MethodDefinition.ReceiverTypeDefinition<U> intercept(Implementation var1) {
                  return this.interfaceType().intercept(var1);
               }

               protected Builder<U> materialize() {
                  Adapter var1 = this.this$0;
                  return var1.materialize(var1.instrumentedType.withInterfaces(this.interfaces), this.this$0.fieldRegistry, this.this$0.methodRegistry, this.this$0.recordComponentRegistry, this.this$0.typeAttributeAppender, this.this$0.asmVisitorWrapper, this.this$0.classFileVersion, this.this$0.auxiliaryTypeNamingStrategy, this.this$0.annotationValueFilterFactory, this.this$0.annotationRetention, this.this$0.implementationContextFactory, this.this$0.methodGraphCompiler, this.this$0.typeValidation, this.this$0.visibilityBridgeStrategy, this.this$0.classWriterStrategy, this.this$0.ignoredMethods, this.this$0.auxiliaryTypes);
               }

               public MethodDefinition.ReceiverTypeDefinition<U> withoutCode() {
                  return this.interfaceType().withoutCode();
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class RecordComponentDefinitionAdapter extends RecordComponentDefinition.Optional.AbstractBase<U> {
               private final RecordComponentAttributeAppender.Factory recordComponentAttributeAppenderFactory;
               final Adapter this$0;
               private final RecordComponentDescription.Token token;
               private final Transformer<RecordComponentDescription> transformer;

               protected RecordComponentDefinitionAdapter(Adapter var1, RecordComponentDescription.Token var2) {
                  this(var1, RecordComponentAttributeAppender.ForInstrumentedRecordComponent.INSTANCE, Transformer.NoOp.make(), var2);
               }

               protected RecordComponentDefinitionAdapter(Adapter var1, RecordComponentAttributeAppender.Factory var2, Transformer var3, RecordComponentDescription.Token var4) {
                  this.this$0 = var1;
                  this.recordComponentAttributeAppenderFactory = var2;
                  this.transformer = var3;
                  this.token = var4;
               }

               public RecordComponentDefinition.Optional<U> annotateRecordComponent(Collection<? extends AnnotationDescription> var1) {
                  return this.this$0.new RecordComponentDefinitionAdapter(this.this$0, this.recordComponentAttributeAppenderFactory, this.transformer, new RecordComponentDescription.Token(this.token.getName(), this.token.getType(), CompoundList.of((List)this.token.getAnnotations(), (List)(new ArrayList(var1)))));
               }

               public RecordComponentDefinition.Optional<U> attribute(RecordComponentAttributeAppender.Factory var1) {
                  return this.this$0.new RecordComponentDefinitionAdapter(this.this$0, new RecordComponentAttributeAppender.Factory.Compound(new RecordComponentAttributeAppender.Factory[]{this.recordComponentAttributeAppenderFactory, var1}), this.transformer, this.token);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     RecordComponentAttributeAppender.Factory var2 = this.recordComponentAttributeAppenderFactory;
                     RecordComponentDefinitionAdapter var3 = (RecordComponentDefinitionAdapter)var1;
                     if (!var2.equals(var3.recordComponentAttributeAppenderFactory)) {
                        return false;
                     } else if (!this.token.equals(var3.token)) {
                        return false;
                     } else if (!this.transformer.equals(var3.transformer)) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (((this.getClass().hashCode() * 31 + this.recordComponentAttributeAppenderFactory.hashCode()) * 31 + this.token.hashCode()) * 31 + this.transformer.hashCode()) * 31 + this.this$0.hashCode();
               }

               protected Builder<U> materialize() {
                  Adapter var1 = this.this$0;
                  return var1.materialize(var1.instrumentedType.withRecordComponent(this.token), this.this$0.fieldRegistry, this.this$0.methodRegistry, this.this$0.recordComponentRegistry.prepend(new LatentMatcher.ForRecordComponentToken(this.token), this.recordComponentAttributeAppenderFactory, this.transformer), this.this$0.typeAttributeAppender, this.this$0.asmVisitorWrapper, this.this$0.classFileVersion, this.this$0.auxiliaryTypeNamingStrategy, this.this$0.annotationValueFilterFactory, this.this$0.annotationRetention, this.this$0.implementationContextFactory, this.this$0.methodGraphCompiler, this.this$0.typeValidation, this.this$0.visibilityBridgeStrategy, this.this$0.classWriterStrategy, this.this$0.ignoredMethods, this.this$0.auxiliaryTypes);
               }

               public RecordComponentDefinition.Optional<U> transform(Transformer<RecordComponentDescription> var1) {
                  return this.this$0.new RecordComponentDefinitionAdapter(this.this$0, this.recordComponentAttributeAppenderFactory, new Transformer.Compound(new Transformer[]{this.transformer, var1}), this.token);
               }
            }

            protected class RecordComponentMatchAdapter extends RecordComponentDefinition.Optional.AbstractBase<U> {
               private final LatentMatcher<? super RecordComponentDescription> matcher;
               private final RecordComponentAttributeAppender.Factory recordComponentAttributeAppenderFactory;
               final Adapter this$0;
               private final Transformer<RecordComponentDescription> transformer;

               protected RecordComponentMatchAdapter(Adapter var1, LatentMatcher var2) {
                  this(var1, var2, RecordComponentAttributeAppender.NoOp.INSTANCE, Transformer.NoOp.make());
               }

               protected RecordComponentMatchAdapter(Adapter var1, LatentMatcher var2, RecordComponentAttributeAppender.Factory var3, Transformer var4) {
                  this.this$0 = var1;
                  this.matcher = var2;
                  this.recordComponentAttributeAppenderFactory = var3;
                  this.transformer = var4;
               }

               public RecordComponentDefinition.Optional<U> annotateRecordComponent(Collection<? extends AnnotationDescription> var1) {
                  return this.attribute(new RecordComponentAttributeAppender.Explicit(new ArrayList(var1)));
               }

               public RecordComponentDefinition.Optional<U> attribute(RecordComponentAttributeAppender.Factory var1) {
                  return this.this$0.new RecordComponentMatchAdapter(this.this$0, this.matcher, new RecordComponentAttributeAppender.Factory.Compound(new RecordComponentAttributeAppender.Factory[]{this.recordComponentAttributeAppenderFactory, var1}), this.transformer);
               }

               protected Builder<U> materialize() {
                  Adapter var1 = this.this$0;
                  return var1.materialize(var1.instrumentedType, this.this$0.fieldRegistry, this.this$0.methodRegistry, this.this$0.recordComponentRegistry.prepend(this.matcher, this.recordComponentAttributeAppenderFactory, this.transformer), this.this$0.typeAttributeAppender, this.this$0.asmVisitorWrapper, this.this$0.classFileVersion, this.this$0.auxiliaryTypeNamingStrategy, this.this$0.annotationValueFilterFactory, this.this$0.annotationRetention, this.this$0.implementationContextFactory, this.this$0.methodGraphCompiler, this.this$0.typeValidation, this.this$0.visibilityBridgeStrategy, this.this$0.classWriterStrategy, this.this$0.ignoredMethods, this.this$0.auxiliaryTypes);
               }

               public RecordComponentDefinition.Optional<U> transform(Transformer<RecordComponentDescription> var1) {
                  return this.this$0.new RecordComponentMatchAdapter(this.this$0, this.matcher, this.recordComponentAttributeAppenderFactory, new Transformer.Compound(new Transformer[]{this.transformer, var1}));
               }
            }

            @HashCodeAndEqualsPlugin.Enhance(
               includeSyntheticFields = true
            )
            protected class TypeVariableDefinitionAdapter extends TypeVariableDefinition.AbstractBase<U> {
               final Adapter this$0;
               private final TypeVariableToken token;

               protected TypeVariableDefinitionAdapter(Adapter var1, TypeVariableToken var2) {
                  this.this$0 = var1;
                  this.token = var2;
               }

               public TypeVariableDefinition<U> annotateTypeVariable(Collection<? extends AnnotationDescription> var1) {
                  return this.this$0.new TypeVariableDefinitionAdapter(this.this$0, new TypeVariableToken(this.token.getSymbol(), this.token.getBounds(), CompoundList.of((List)this.token.getAnnotations(), (List)(new ArrayList(var1)))));
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     TypeVariableToken var2 = this.token;
                     TypeVariableDefinitionAdapter var3 = (TypeVariableDefinitionAdapter)var1;
                     if (!var2.equals(var3.token)) {
                        return false;
                     } else {
                        return this.this$0.equals(var3.this$0);
                     }
                  }
               }

               public int hashCode() {
                  return (this.getClass().hashCode() * 31 + this.token.hashCode()) * 31 + this.this$0.hashCode();
               }

               protected Builder<U> materialize() {
                  Adapter var1 = this.this$0;
                  return var1.materialize(var1.instrumentedType.withTypeVariable(this.token), this.this$0.fieldRegistry, this.this$0.methodRegistry, this.this$0.recordComponentRegistry, this.this$0.typeAttributeAppender, this.this$0.asmVisitorWrapper, this.this$0.classFileVersion, this.this$0.auxiliaryTypeNamingStrategy, this.this$0.annotationValueFilterFactory, this.this$0.annotationRetention, this.this$0.implementationContextFactory, this.this$0.methodGraphCompiler, this.this$0.typeValidation, this.this$0.visibilityBridgeStrategy, this.this$0.classWriterStrategy, this.this$0.ignoredMethods, this.this$0.auxiliaryTypes);
               }
            }
         }

         public abstract static class Delegator<U> extends AbstractBase<U> {
            public Builder<U> annotateType(Collection<? extends AnnotationDescription> var1) {
               return this.materialize().annotateType(var1);
            }

            public Builder<U> attribute(TypeAttributeAppender var1) {
               return this.materialize().attribute(var1);
            }

            public Builder<U> declaredTypes(Collection<? extends TypeDescription> var1) {
               return this.materialize().declaredTypes(var1);
            }

            public RecordComponentDefinition.Optional<U> define(RecordComponentDescription var1) {
               return this.materialize().define(var1);
            }

            public MethodDefinition.ParameterDefinition.Initial<U> defineConstructor(int var1) {
               return this.materialize().defineConstructor(var1);
            }

            public FieldDefinition.Optional.Valuable<U> defineField(String var1, TypeDefinition var2, int var3) {
               return this.materialize().defineField(var1, var2, var3);
            }

            public MethodDefinition.ParameterDefinition.Initial<U> defineMethod(String var1, TypeDefinition var2, int var3) {
               return this.materialize().defineMethod(var1, var2, var3);
            }

            public RecordComponentDefinition.Optional<U> defineRecordComponent(String var1, TypeDefinition var2) {
               return this.materialize().defineRecordComponent(var1, var2);
            }

            public FieldDefinition.Valuable<U> field(LatentMatcher<? super FieldDescription> var1) {
               return this.materialize().field(var1);
            }

            public Builder<U> ignoreAlso(ElementMatcher<? super MethodDescription> var1) {
               return this.materialize().ignoreAlso(var1);
            }

            public Builder<U> ignoreAlso(LatentMatcher<? super MethodDescription> var1) {
               return this.materialize().ignoreAlso(var1);
            }

            public MethodDefinition.ImplementationDefinition.Optional<U> implement(Collection<? extends TypeDefinition> var1) {
               return this.materialize().implement(var1);
            }

            public Builder<U> initializer(LoadedTypeInitializer var1) {
               return this.materialize().initializer(var1);
            }

            public Builder<U> initializer(ByteCodeAppender var1) {
               return this.materialize().initializer(var1);
            }

            public InnerTypeDefinition.ForType<U> innerTypeOf(TypeDescription var1) {
               return this.materialize().innerTypeOf(var1);
            }

            public InnerTypeDefinition<U> innerTypeOf(MethodDescription.InDefinedShape var1) {
               return this.materialize().innerTypeOf(var1);
            }

            public MethodDefinition.ImplementationDefinition<U> invokable(LatentMatcher<? super MethodDescription> var1) {
               return this.materialize().invokable(var1);
            }

            public Unloaded<U> make() {
               return this.materialize().make();
            }

            public Unloaded<U> make(TypeResolutionStrategy var1) {
               return this.materialize().make(var1);
            }

            public Unloaded<U> make(TypeResolutionStrategy var1, TypePool var2) {
               return this.materialize().make(var1, var2);
            }

            public Unloaded<U> make(TypePool var1) {
               return this.materialize().make(var1);
            }

            protected abstract Builder<U> materialize();

            public Builder<U> merge(Collection<? extends ModifierContributor.ForType> var1) {
               return this.materialize().merge(var1);
            }

            public Builder<U> modifiers(int var1) {
               return this.materialize().modifiers(var1);
            }

            public Builder<U> name(String var1) {
               return this.materialize().name(var1);
            }

            public Builder<U> nestHost(TypeDescription var1) {
               return this.materialize().nestHost(var1);
            }

            public Builder<U> nestMembers(Collection<? extends TypeDescription> var1) {
               return this.materialize().nestMembers(var1);
            }

            public Builder<U> permittedSubclass(Collection<? extends TypeDescription> var1) {
               return this.materialize().permittedSubclass(var1);
            }

            public RecordComponentDefinition<U> recordComponent(ElementMatcher<? super RecordComponentDescription> var1) {
               return this.materialize().recordComponent(var1);
            }

            public RecordComponentDefinition<U> recordComponent(LatentMatcher<? super RecordComponentDescription> var1) {
               return this.materialize().recordComponent(var1);
            }

            public Builder<U> require(Collection<DynamicType> var1) {
               return this.materialize().require(var1);
            }

            public Builder<U> suffix(String var1) {
               return this.materialize().suffix(var1);
            }

            public TypeDescription toTypeDescription() {
               return this.materialize().toTypeDescription();
            }

            public Builder<U> topLevelType() {
               return this.materialize().topLevelType();
            }

            public Builder<U> transform(ElementMatcher<? super TypeDescription.Generic> var1, Transformer<TypeVariableToken> var2) {
               return this.materialize().transform(var1, var2);
            }

            public TypeVariableDefinition<U> typeVariable(String var1, Collection<? extends TypeDefinition> var2) {
               return this.materialize().typeVariable(var1, var2);
            }

            public Builder<U> unsealed() {
               return this.materialize().unsealed();
            }

            public Builder<U> visit(AsmVisitorWrapper var1) {
               return this.materialize().visit(var1);
            }

            public ContextClassVisitor wrap(ClassVisitor var1, int var2, int var3) {
               return this.materialize().wrap(var1, var2, var3);
            }

            public ContextClassVisitor wrap(ClassVisitor var1, TypePool var2, int var3, int var4) {
               return this.materialize().wrap(var1, var2, var3, var4);
            }
         }

         public abstract static class UsingTypeWriter<U> extends AbstractBase<U> {
            public Unloaded<U> make(TypeResolutionStrategy var1) {
               return this.toTypeWriter().make(var1.resolve());
            }

            public Unloaded<U> make(TypeResolutionStrategy var1, TypePool var2) {
               return this.toTypeWriter(var2).make(var1.resolve());
            }

            protected abstract TypeWriter<U> toTypeWriter();

            protected abstract TypeWriter<U> toTypeWriter(TypePool var1);

            public ContextClassVisitor wrap(ClassVisitor var1, int var2, int var3) {
               return this.toTypeWriter().wrap(var1, var2, var3);
            }

            public ContextClassVisitor wrap(ClassVisitor var1, TypePool var2, int var3, int var4) {
               return this.toTypeWriter(var2).wrap(var1, var3, var4);
            }
         }
      }

      public interface FieldDefinition<S> {
         Optional<S> annotateField(Collection<? extends AnnotationDescription> var1);

         Optional<S> annotateField(List<? extends Annotation> var1);

         Optional<S> annotateField(Annotation... var1);

         Optional<S> annotateField(AnnotationDescription... var1);

         Optional<S> attribute(FieldAttributeAppender.Factory var1);

         Optional<S> transform(Transformer<FieldDescription> var1);

         public interface Optional<U> extends FieldDefinition<U>, Builder<U> {
            public abstract static class AbstractBase<U> extends AbstractBase.Delegator<U> implements Optional<U> {
               public Optional<U> annotateField(List<? extends Annotation> var1) {
                  return this.annotateField((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
               }

               public Optional<U> annotateField(Annotation... var1) {
                  return this.annotateField(Arrays.asList(var1));
               }

               public Optional<U> annotateField(AnnotationDescription... var1) {
                  return this.annotateField((Collection)Arrays.asList(var1));
               }
            }

            public interface Valuable<V> extends Valuable<V>, Optional<V> {
               public abstract static class AbstractBase<U> extends AbstractBase<U> implements Valuable<U> {
                  protected abstract Optional<U> defaultValue(Object var1);

                  public Optional<U> value(double var1) {
                     return this.defaultValue(var1);
                  }

                  public Optional<U> value(float var1) {
                     return this.defaultValue(var1);
                  }

                  public Optional<U> value(int var1) {
                     return this.defaultValue(var1);
                  }

                  public Optional<U> value(long var1) {
                     return this.defaultValue(var1);
                  }

                  public Optional<U> value(String var1) {
                     if (var1 != null) {
                        return this.defaultValue(var1);
                     } else {
                        throw new IllegalArgumentException("Cannot define 'null' as constant value");
                     }
                  }

                  public Optional<U> value(boolean var1) {
                     return this.defaultValue(Integer.valueOf(var1));
                  }

                  @HashCodeAndEqualsPlugin.Enhance
                  private abstract static class Adapter<V> extends AbstractBase<V> {
                     @HashCodeAndEqualsPlugin.ValueHandling(HashCodeAndEqualsPlugin.ValueHandling.Sort.REVERSE_NULLABILITY)
                     @MaybeNull
                     protected final Object defaultValue;
                     protected final FieldAttributeAppender.Factory fieldAttributeAppenderFactory;
                     protected final Transformer<FieldDescription> transformer;

                     protected Adapter(FieldAttributeAppender.Factory var1, Transformer<FieldDescription> var2, @MaybeNull Object var3) {
                        this.fieldAttributeAppenderFactory = var1;
                        this.transformer = var2;
                        this.defaultValue = var3;
                     }

                     public Optional<V> attribute(FieldAttributeAppender.Factory var1) {
                        return this.materialize(new FieldAttributeAppender.Factory.Compound(new FieldAttributeAppender.Factory[]{this.fieldAttributeAppenderFactory, var1}), this.transformer, this.defaultValue);
                     }

                     protected Optional<V> defaultValue(Object var1) {
                        return this.materialize(this.fieldAttributeAppenderFactory, this.transformer, var1);
                     }

                     public boolean equals(@MaybeNull Object var1) {
                        if (this == var1) {
                           return true;
                        } else if (var1 == null) {
                           return false;
                        } else if (this.getClass() != var1.getClass()) {
                           return false;
                        } else {
                           FieldAttributeAppender.Factory var2 = this.fieldAttributeAppenderFactory;
                           Adapter var3 = (Adapter)var1;
                           if (!var2.equals(var3.fieldAttributeAppenderFactory)) {
                              return false;
                           } else if (!this.transformer.equals(var3.transformer)) {
                              return false;
                           } else {
                              Object var4 = this.defaultValue;
                              var1 = var3.defaultValue;
                              if (var1 != null) {
                                 if (var4 == null) {
                                    return false;
                                 }

                                 if (!var4.equals(var1)) {
                                    return false;
                                 }
                              } else if (var4 != null) {
                                 return false;
                              }

                              return true;
                           }
                        }
                     }

                     public int hashCode() {
                        int var2 = ((this.getClass().hashCode() * 31 + this.fieldAttributeAppenderFactory.hashCode()) * 31 + this.transformer.hashCode()) * 31;
                        Object var3 = this.defaultValue;
                        int var1 = var2;
                        if (var3 != null) {
                           var1 = var2 + var3.hashCode();
                        }

                        return var1;
                     }

                     protected abstract Optional<V> materialize(FieldAttributeAppender.Factory var1, Transformer<FieldDescription> var2, @MaybeNull Object var3);

                     public Optional<V> transform(Transformer<FieldDescription> var1) {
                        return this.materialize(this.fieldAttributeAppenderFactory, new Transformer.Compound(new Transformer[]{this.transformer, var1}), this.defaultValue);
                     }
                  }
               }
            }
         }

         public interface Valuable<U> extends FieldDefinition<U> {
            Optional<U> value(double var1);

            Optional<U> value(float var1);

            Optional<U> value(int var1);

            Optional<U> value(long var1);

            Optional<U> value(String var1);

            Optional<U> value(boolean var1);
         }
      }

      public interface InnerTypeDefinition<S> extends Builder<S> {
         Builder<S> asAnonymousType();

         public interface ForType<U> extends InnerTypeDefinition<U> {
            Builder<U> asMemberType();
         }
      }

      public interface MethodDefinition<S> extends Builder<S> {
         MethodDefinition<S> annotateMethod(Collection<? extends AnnotationDescription> var1);

         MethodDefinition<S> annotateMethod(List<? extends Annotation> var1);

         MethodDefinition<S> annotateMethod(Annotation... var1);

         MethodDefinition<S> annotateMethod(AnnotationDescription... var1);

         MethodDefinition<S> annotateParameter(int var1, Collection<? extends AnnotationDescription> var2);

         MethodDefinition<S> annotateParameter(int var1, List<? extends Annotation> var2);

         MethodDefinition<S> annotateParameter(int var1, Annotation... var2);

         MethodDefinition<S> annotateParameter(int var1, AnnotationDescription... var2);

         MethodDefinition<S> attribute(MethodAttributeAppender.Factory var1);

         MethodDefinition<S> transform(Transformer<MethodDescription> var1);

         public abstract static class AbstractBase<U> extends AbstractBase.Delegator<U> implements MethodDefinition<U> {
            public MethodDefinition<U> annotateMethod(List<? extends Annotation> var1) {
               return this.annotateMethod((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
            }

            public MethodDefinition<U> annotateMethod(Annotation... var1) {
               return this.annotateMethod(Arrays.asList(var1));
            }

            public MethodDefinition<U> annotateMethod(AnnotationDescription... var1) {
               return this.annotateMethod((Collection)Arrays.asList(var1));
            }

            public MethodDefinition<U> annotateParameter(int var1, List<? extends Annotation> var2) {
               return this.annotateParameter(var1, (Collection)(new AnnotationList.ForLoadedAnnotations(var2)));
            }

            public MethodDefinition<U> annotateParameter(int var1, Annotation... var2) {
               return this.annotateParameter(var1, Arrays.asList(var2));
            }

            public MethodDefinition<U> annotateParameter(int var1, AnnotationDescription... var2) {
               return this.annotateParameter(var1, (Collection)Arrays.asList(var2));
            }

            @HashCodeAndEqualsPlugin.Enhance
            protected abstract static class Adapter<V> extends ReceiverTypeDefinition.AbstractBase<V> {
               protected final MethodRegistry.Handler handler;
               protected final MethodAttributeAppender.Factory methodAttributeAppenderFactory;
               protected final Transformer<MethodDescription> transformer;

               protected Adapter(MethodRegistry.Handler var1, MethodAttributeAppender.Factory var2, Transformer<MethodDescription> var3) {
                  this.handler = var1;
                  this.methodAttributeAppenderFactory = var2;
                  this.transformer = var3;
               }

               public MethodDefinition<V> attribute(MethodAttributeAppender.Factory var1) {
                  return this.materialize(this.handler, new MethodAttributeAppender.Factory.Compound(new MethodAttributeAppender.Factory[]{this.methodAttributeAppenderFactory, var1}), this.transformer);
               }

               public boolean equals(@MaybeNull Object var1) {
                  if (this == var1) {
                     return true;
                  } else if (var1 == null) {
                     return false;
                  } else if (this.getClass() != var1.getClass()) {
                     return false;
                  } else {
                     MethodRegistry.Handler var2 = this.handler;
                     Adapter var3 = (Adapter)var1;
                     if (!var2.equals(var3.handler)) {
                        return false;
                     } else if (!this.methodAttributeAppenderFactory.equals(var3.methodAttributeAppenderFactory)) {
                        return false;
                     } else {
                        return this.transformer.equals(var3.transformer);
                     }
                  }
               }

               public int hashCode() {
                  return ((this.getClass().hashCode() * 31 + this.handler.hashCode()) * 31 + this.methodAttributeAppenderFactory.hashCode()) * 31 + this.transformer.hashCode();
               }

               protected abstract MethodDefinition<V> materialize(MethodRegistry.Handler var1, MethodAttributeAppender.Factory var2, Transformer<MethodDescription> var3);

               public MethodDefinition<V> transform(Transformer<MethodDescription> var1) {
                  return this.materialize(this.handler, this.methodAttributeAppenderFactory, new Transformer.Compound(new Transformer[]{this.transformer, var1}));
               }
            }
         }

         public interface ExceptionDefinition<U> extends TypeVariableDefinition<U> {
            ExceptionDefinition<U> throwing(Collection<? extends TypeDefinition> var1);

            ExceptionDefinition<U> throwing(List<? extends Type> var1);

            ExceptionDefinition<U> throwing(Type... var1);

            ExceptionDefinition<U> throwing(TypeDefinition... var1);

            public abstract static class AbstractBase<V> extends TypeVariableDefinition.AbstractBase<V> implements ExceptionDefinition<V> {
               public ExceptionDefinition<V> throwing(List<? extends Type> var1) {
                  return this.throwing((Collection)(new TypeList.Generic.ForLoadedTypes(var1)));
               }

               public ExceptionDefinition<V> throwing(Type... var1) {
                  return this.throwing(Arrays.asList(var1));
               }

               public ExceptionDefinition<V> throwing(TypeDefinition... var1) {
                  return this.throwing((Collection)Arrays.asList(var1));
               }
            }
         }

         public interface ImplementationDefinition<U> {
            <W> ReceiverTypeDefinition<U> defaultValue(W var1, Class<? extends W> var2);

            ReceiverTypeDefinition<U> defaultValue(AnnotationValue<?, ?> var1);

            ReceiverTypeDefinition<U> intercept(Implementation var1);

            ReceiverTypeDefinition<U> withoutCode();

            public abstract static class AbstractBase<V> implements ImplementationDefinition<V> {
               public <W> ReceiverTypeDefinition<V> defaultValue(W var1, Class<? extends W> var2) {
                  return this.defaultValue(AnnotationDescription.ForLoadedAnnotation.asValue(var1, var2));
               }
            }

            public interface Optional<V> extends ImplementationDefinition<V>, Builder<V> {
            }
         }

         public interface ParameterDefinition<U> extends ExceptionDefinition<U> {
            Annotatable<U> withParameter(Type var1, String var2, int var3);

            Annotatable<U> withParameter(Type var1, String var2, Collection<? extends ModifierContributor.ForParameter> var3);

            Annotatable<U> withParameter(Type var1, String var2, ModifierContributor.ForParameter... var3);

            Annotatable<U> withParameter(TypeDefinition var1, String var2, int var3);

            Annotatable<U> withParameter(TypeDefinition var1, String var2, Collection<? extends ModifierContributor.ForParameter> var3);

            Annotatable<U> withParameter(TypeDefinition var1, String var2, ModifierContributor.ForParameter... var3);

            public abstract static class AbstractBase<V> extends ExceptionDefinition.AbstractBase<V> implements ParameterDefinition<V> {
               public Annotatable<V> withParameter(Type var1, String var2, int var3) {
                  return this.withParameter(TypeDefinition.Sort.describe(var1), var2, var3);
               }

               public Annotatable<V> withParameter(Type var1, String var2, Collection<? extends ModifierContributor.ForParameter> var3) {
                  return this.withParameter(var1, var2, ModifierContributor.Resolver.of(var3).resolve());
               }

               public Annotatable<V> withParameter(Type var1, String var2, ModifierContributor.ForParameter... var3) {
                  return this.withParameter((Type)var1, var2, (Collection)Arrays.asList(var3));
               }

               public Annotatable<V> withParameter(TypeDefinition var1, String var2, Collection<? extends ModifierContributor.ForParameter> var3) {
                  return this.withParameter(var1, var2, ModifierContributor.Resolver.of(var3).resolve());
               }

               public Annotatable<V> withParameter(TypeDefinition var1, String var2, ModifierContributor.ForParameter... var3) {
                  return this.withParameter((TypeDefinition)var1, var2, (Collection)Arrays.asList(var3));
               }
            }

            public interface Annotatable<V> extends ParameterDefinition<V> {
               Annotatable<V> annotateParameter(Collection<? extends AnnotationDescription> var1);

               Annotatable<V> annotateParameter(List<? extends Annotation> var1);

               Annotatable<V> annotateParameter(Annotation... var1);

               Annotatable<V> annotateParameter(AnnotationDescription... var1);

               public abstract static class AbstractBase<W> extends AbstractBase<W> implements Annotatable<W> {
                  public Annotatable<W> annotateParameter(List<? extends Annotation> var1) {
                     return this.annotateParameter((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
                  }

                  public Annotatable<W> annotateParameter(Annotation... var1) {
                     return this.annotateParameter(Arrays.asList(var1));
                  }

                  public Annotatable<W> annotateParameter(AnnotationDescription... var1) {
                     return this.annotateParameter((Collection)Arrays.asList(var1));
                  }

                  protected abstract static class Adapter<X> extends AbstractBase<X> {
                     public <V> ReceiverTypeDefinition<X> defaultValue(V var1, Class<? extends V> var2) {
                        return this.materialize().defaultValue(var1, var2);
                     }

                     public ReceiverTypeDefinition<X> defaultValue(AnnotationValue<?, ?> var1) {
                        return this.materialize().defaultValue(var1);
                     }

                     public ReceiverTypeDefinition<X> intercept(Implementation var1) {
                        return this.materialize().intercept(var1);
                     }

                     protected abstract ParameterDefinition<X> materialize();

                     public ExceptionDefinition<X> throwing(Collection<? extends TypeDefinition> var1) {
                        return this.materialize().throwing(var1);
                     }

                     public TypeVariableDefinition.Annotatable<X> typeVariable(String var1, Collection<? extends TypeDefinition> var2) {
                        return this.materialize().typeVariable(var1, var2);
                     }

                     public Annotatable<X> withParameter(TypeDefinition var1, String var2, int var3) {
                        return this.materialize().withParameter(var1, var2, var3);
                     }

                     public ReceiverTypeDefinition<X> withoutCode() {
                        return this.materialize().withoutCode();
                     }
                  }
               }
            }

            public interface Initial<V> extends ParameterDefinition<V>, Simple<V> {
               ExceptionDefinition<V> withParameters(Collection<? extends TypeDefinition> var1);

               ExceptionDefinition<V> withParameters(List<? extends Type> var1);

               ExceptionDefinition<V> withParameters(Type... var1);

               ExceptionDefinition<V> withParameters(TypeDefinition... var1);

               public abstract static class AbstractBase<W> extends AbstractBase<W> implements Initial<W> {
                  public Simple.Annotatable<W> withParameter(Type var1) {
                     return this.withParameter(TypeDefinition.Sort.describe(var1));
                  }

                  public ExceptionDefinition<W> withParameters(Collection<? extends TypeDefinition> var1) {
                     Iterator var2 = var1.iterator();

                     Object var3;
                     for(var3 = this; var2.hasNext(); var3 = ((Simple)var3).withParameter((TypeDefinition)var2.next())) {
                     }

                     return (ExceptionDefinition)var3;
                  }

                  public ExceptionDefinition<W> withParameters(List<? extends Type> var1) {
                     return this.withParameters((Collection)(new TypeList.Generic.ForLoadedTypes(var1)));
                  }

                  public ExceptionDefinition<W> withParameters(Type... var1) {
                     return this.withParameters(Arrays.asList(var1));
                  }

                  public ExceptionDefinition<W> withParameters(TypeDefinition... var1) {
                     return this.withParameters((Collection)Arrays.asList(var1));
                  }
               }
            }

            public interface Simple<V> extends ExceptionDefinition<V> {
               Annotatable<V> withParameter(Type var1);

               Annotatable<V> withParameter(TypeDefinition var1);

               public abstract static class AbstractBase<W> extends ExceptionDefinition.AbstractBase<W> implements Simple<W> {
                  public Annotatable<W> withParameter(Type var1) {
                     return this.withParameter(TypeDefinition.Sort.describe(var1));
                  }
               }

               public interface Annotatable<V> extends Simple<V> {
                  Annotatable<V> annotateParameter(Collection<? extends AnnotationDescription> var1);

                  Annotatable<V> annotateParameter(List<? extends Annotation> var1);

                  Annotatable<V> annotateParameter(Annotation... var1);

                  Annotatable<V> annotateParameter(AnnotationDescription... var1);

                  public abstract static class AbstractBase<W> extends AbstractBase<W> implements Annotatable<W> {
                     public Annotatable<W> annotateParameter(List<? extends Annotation> var1) {
                        return this.annotateParameter((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
                     }

                     public Annotatable<W> annotateParameter(Annotation... var1) {
                        return this.annotateParameter(Arrays.asList(var1));
                     }

                     public Annotatable<W> annotateParameter(AnnotationDescription... var1) {
                        return this.annotateParameter((Collection)Arrays.asList(var1));
                     }

                     protected abstract static class Adapter<X> extends AbstractBase<X> {
                        public <V> ReceiverTypeDefinition<X> defaultValue(V var1, Class<? extends V> var2) {
                           return this.materialize().defaultValue(var1, var2);
                        }

                        public ReceiverTypeDefinition<X> defaultValue(AnnotationValue<?, ?> var1) {
                           return this.materialize().defaultValue(var1);
                        }

                        public ReceiverTypeDefinition<X> intercept(Implementation var1) {
                           return this.materialize().intercept(var1);
                        }

                        protected abstract Simple<X> materialize();

                        public ExceptionDefinition<X> throwing(Collection<? extends TypeDefinition> var1) {
                           return this.materialize().throwing(var1);
                        }

                        public TypeVariableDefinition.Annotatable<X> typeVariable(String var1, Collection<? extends TypeDefinition> var2) {
                           return this.materialize().typeVariable(var1, var2);
                        }

                        public Annotatable<X> withParameter(TypeDefinition var1) {
                           return this.materialize().withParameter(var1);
                        }

                        public ReceiverTypeDefinition<X> withoutCode() {
                           return this.materialize().withoutCode();
                        }
                     }
                  }
               }
            }
         }

         public interface ReceiverTypeDefinition<U> extends MethodDefinition<U> {
            MethodDefinition<U> receiverType(AnnotatedElement var1);

            MethodDefinition<U> receiverType(TypeDescription.Generic var1);

            public abstract static class AbstractBase<V> extends AbstractBase<V> implements ReceiverTypeDefinition<V> {
               public MethodDefinition<V> receiverType(AnnotatedElement var1) {
                  return this.receiverType(TypeDefinition.Sort.describeAnnotated(var1));
               }
            }
         }

         public interface TypeVariableDefinition<U> extends ImplementationDefinition<U> {
            Annotatable<U> typeVariable(String var1);

            Annotatable<U> typeVariable(String var1, Collection<? extends TypeDefinition> var2);

            Annotatable<U> typeVariable(String var1, List<? extends Type> var2);

            Annotatable<U> typeVariable(String var1, Type... var2);

            Annotatable<U> typeVariable(String var1, TypeDefinition... var2);

            public abstract static class AbstractBase<V> extends ImplementationDefinition.AbstractBase<V> implements TypeVariableDefinition<V> {
               public Annotatable<V> typeVariable(String var1) {
                  return this.typeVariable(var1, Collections.singletonList(Object.class));
               }

               public Annotatable<V> typeVariable(String var1, List<? extends Type> var2) {
                  return this.typeVariable(var1, (Collection)(new TypeList.Generic.ForLoadedTypes(var2)));
               }

               public Annotatable<V> typeVariable(String var1, Type... var2) {
                  return this.typeVariable(var1, Arrays.asList(var2));
               }

               public Annotatable<V> typeVariable(String var1, TypeDefinition... var2) {
                  return this.typeVariable(var1, (Collection)Arrays.asList(var2));
               }
            }

            public interface Annotatable<V> extends TypeVariableDefinition<V> {
               Annotatable<V> annotateTypeVariable(Collection<? extends AnnotationDescription> var1);

               Annotatable<V> annotateTypeVariable(List<? extends Annotation> var1);

               Annotatable<V> annotateTypeVariable(Annotation... var1);

               Annotatable<V> annotateTypeVariable(AnnotationDescription... var1);

               public abstract static class AbstractBase<W> extends AbstractBase<W> implements Annotatable<W> {
                  public Annotatable<W> annotateTypeVariable(List<? extends Annotation> var1) {
                     return this.annotateTypeVariable((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
                  }

                  public Annotatable<W> annotateTypeVariable(Annotation... var1) {
                     return this.annotateTypeVariable(Arrays.asList(var1));
                  }

                  public Annotatable<W> annotateTypeVariable(AnnotationDescription... var1) {
                     return this.annotateTypeVariable((Collection)Arrays.asList(var1));
                  }

                  protected abstract static class Adapter<X> extends AbstractBase<X> {
                     public <V> ReceiverTypeDefinition<X> defaultValue(V var1, Class<? extends V> var2) {
                        return this.materialize().defaultValue(var1, var2);
                     }

                     public ReceiverTypeDefinition<X> defaultValue(AnnotationValue<?, ?> var1) {
                        return this.materialize().defaultValue(var1);
                     }

                     public ReceiverTypeDefinition<X> intercept(Implementation var1) {
                        return this.materialize().intercept(var1);
                     }

                     protected abstract ParameterDefinition<X> materialize();

                     public Annotatable<X> typeVariable(String var1, Collection<? extends TypeDefinition> var2) {
                        return this.materialize().typeVariable(var1, var2);
                     }

                     public ReceiverTypeDefinition<X> withoutCode() {
                        return this.materialize().withoutCode();
                     }
                  }
               }
            }
         }
      }

      public interface RecordComponentDefinition<S> {
         Optional<S> annotateRecordComponent(Collection<? extends AnnotationDescription> var1);

         Optional<S> annotateRecordComponent(List<? extends Annotation> var1);

         Optional<S> annotateRecordComponent(Annotation... var1);

         Optional<S> annotateRecordComponent(AnnotationDescription... var1);

         Optional<S> attribute(RecordComponentAttributeAppender.Factory var1);

         Optional<S> transform(Transformer<RecordComponentDescription> var1);

         public interface Optional<U> extends RecordComponentDefinition<U>, Builder<U> {
            public abstract static class AbstractBase<U> extends AbstractBase.Delegator<U> implements Optional<U> {
               public Optional<U> annotateRecordComponent(List<? extends Annotation> var1) {
                  return this.annotateRecordComponent((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
               }

               public Optional<U> annotateRecordComponent(Annotation... var1) {
                  return this.annotateRecordComponent(Arrays.asList(var1));
               }

               public Optional<U> annotateRecordComponent(AnnotationDescription... var1) {
                  return this.annotateRecordComponent((Collection)Arrays.asList(var1));
               }
            }
         }
      }

      public interface TypeVariableDefinition<S> extends Builder<S> {
         TypeVariableDefinition<S> annotateTypeVariable(Collection<? extends AnnotationDescription> var1);

         TypeVariableDefinition<S> annotateTypeVariable(List<? extends Annotation> var1);

         TypeVariableDefinition<S> annotateTypeVariable(Annotation... var1);

         TypeVariableDefinition<S> annotateTypeVariable(AnnotationDescription... var1);

         public abstract static class AbstractBase<U> extends AbstractBase.Delegator<U> implements TypeVariableDefinition<U> {
            public TypeVariableDefinition<U> annotateTypeVariable(List<? extends Annotation> var1) {
               return this.annotateTypeVariable((Collection)(new AnnotationList.ForLoadedAnnotations(var1)));
            }

            public TypeVariableDefinition<U> annotateTypeVariable(Annotation... var1) {
               return this.annotateTypeVariable(Arrays.asList(var1));
            }

            public TypeVariableDefinition<U> annotateTypeVariable(AnnotationDescription... var1) {
               return this.annotateTypeVariable((Collection)Arrays.asList(var1));
            }
         }
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Default implements DynamicType {
      private static final int BUFFER_SIZE = 1024;
      private static final String CLASS_FILE_EXTENSION = ".class";
      private static final int END_OF_FILE = -1;
      private static final int FROM_BEGINNING = 0;
      private static final String MANIFEST_VERSION = "1.0";
      private static final String TEMP_SUFFIX = "tmp";
      protected final List<? extends DynamicType> auxiliaryTypes;
      protected final byte[] binaryRepresentation;
      protected final LoadedTypeInitializer loadedTypeInitializer;
      protected final TypeDescription typeDescription;

      public Default(TypeDescription var1, byte[] var2, LoadedTypeInitializer var3, List<? extends DynamicType> var4) {
         this.typeDescription = var1;
         this.binaryRepresentation = var2;
         this.loadedTypeInitializer = var3;
         this.auxiliaryTypes = var4;
      }

      private File doInject(File var1, File var2) throws IOException {
         JarInputStream var5 = new JarInputStream(new FileInputStream(var1));

         Throwable var10000;
         label3062: {
            boolean var10001;
            label3068: {
               label3055:
               try {
                  if (!var2.isFile() && !var2.createNewFile()) {
                     break label3055;
                  }
                  break label3068;
               } catch (Throwable var429) {
                  var10000 = var429;
                  var10001 = false;
                  break label3062;
               }

               try {
                  StringBuilder var434 = new StringBuilder();
                  var434.append("Could not create file: ");
                  var434.append(var2);
                  IllegalArgumentException var438 = new IllegalArgumentException(var434.toString());
                  throw var438;
               } catch (Throwable var411) {
                  var10000 = var411;
                  var10001 = false;
                  break label3062;
               }
            }

            Manifest var6;
            try {
               var6 = var5.getManifest();
            } catch (Throwable var428) {
               var10000 = var428;
               var10001 = false;
               break label3062;
            }

            JarOutputStream var430;
            if (var6 == null) {
               try {
                  FileOutputStream var435 = new FileOutputStream(var2);
                  var430 = new JarOutputStream(var435);
               } catch (Throwable var427) {
                  var10000 = var427;
                  var10001 = false;
                  break label3062;
               }
            } else {
               try {
                  FileOutputStream var431 = new FileOutputStream(var2);
                  var430 = new JarOutputStream(var431, var6);
               } catch (Throwable var426) {
                  var10000 = var426;
                  var10001 = false;
                  break label3062;
               }
            }

            label3063: {
               label3038: {
                  Iterator var8;
                  HashMap var436;
                  try {
                     Map var7 = this.getAuxiliaryTypes();
                     var436 = new HashMap();
                     var8 = var7.entrySet().iterator();
                  } catch (Throwable var425) {
                     var10000 = var425;
                     var10001 = false;
                     break label3038;
                  }

                  label3036:
                  while(true) {
                     boolean var4;
                     try {
                        var4 = var8.hasNext();
                     } catch (Throwable var423) {
                        var10000 = var423;
                        var10001 = false;
                        break;
                     }

                     if (!var4) {
                        try {
                           StringBuilder var440 = new StringBuilder();
                           var440.append(this.typeDescription.getInternalName());
                           var440.append(".class");
                           var436.put(var440.toString(), this.binaryRepresentation);
                        } catch (Throwable var422) {
                           var10000 = var422;
                           var10001 = false;
                           break;
                        }

                        while(true) {
                           JarEntry var441;
                           try {
                              var441 = var5.getNextJarEntry();
                           } catch (Throwable var415) {
                              var10000 = var415;
                              var10001 = false;
                              break label3036;
                           }

                           if (var441 == null) {
                              Iterator var437;
                              try {
                                 var437 = var436.entrySet().iterator();
                              } catch (Throwable var414) {
                                 var10000 = var414;
                                 var10001 = false;
                                 break label3036;
                              }

                              while(true) {
                                 try {
                                    if (!var437.hasNext()) {
                                       break label3063;
                                    }

                                    Map.Entry var444 = (Map.Entry)var437.next();
                                    var441 = new JarEntry((String)var444.getKey());
                                    var430.putNextEntry(var441);
                                    var430.write((byte[])var444.getValue());
                                    var430.closeEntry();
                                 } catch (Throwable var413) {
                                    var10000 = var413;
                                    var10001 = false;
                                    break label3036;
                                 }
                              }
                           }

                           byte[] var442;
                           try {
                              var442 = (byte[])var436.remove(var441.getName());
                           } catch (Throwable var421) {
                              var10000 = var421;
                              var10001 = false;
                              break label3036;
                           }

                           if (var442 == null) {
                              byte[] var443;
                              try {
                                 var430.putNextEntry(var441);
                                 var443 = new byte[1024];
                              } catch (Throwable var420) {
                                 var10000 = var420;
                                 var10001 = false;
                                 break label3036;
                              }

                              while(true) {
                                 int var3;
                                 try {
                                    var3 = var5.read(var443);
                                 } catch (Throwable var418) {
                                    var10000 = var418;
                                    var10001 = false;
                                    break label3036;
                                 }

                                 if (var3 == -1) {
                                    break;
                                 }

                                 try {
                                    var430.write(var443, 0, var3);
                                 } catch (Throwable var419) {
                                    var10000 = var419;
                                    var10001 = false;
                                    break label3036;
                                 }
                              }
                           } else {
                              try {
                                 JarEntry var445 = new JarEntry(var441.getName());
                                 var430.putNextEntry(var445);
                                 var430.write(var442);
                              } catch (Throwable var417) {
                                 var10000 = var417;
                                 var10001 = false;
                                 break label3036;
                              }
                           }

                           try {
                              var5.closeEntry();
                              var430.closeEntry();
                           } catch (Throwable var416) {
                              var10000 = var416;
                              var10001 = false;
                              break label3036;
                           }
                        }
                     }

                     try {
                        Map.Entry var439 = (Map.Entry)var8.next();
                        StringBuilder var9 = new StringBuilder();
                        var9.append(((TypeDescription)var439.getKey()).getInternalName());
                        var9.append(".class");
                        var436.put(var9.toString(), var439.getValue());
                     } catch (Throwable var424) {
                        var10000 = var424;
                        var10001 = false;
                        break;
                     }
                  }
               }

               Throwable var432 = var10000;

               try {
                  var430.close();
                  throw var432;
               } catch (Throwable var410) {
                  var10000 = var410;
                  var10001 = false;
                  break label3062;
               }
            }

            try {
               var430.close();
            } catch (Throwable var412) {
               var10000 = var412;
               var10001 = false;
               break label3062;
            }

            var5.close();
            return var2;
         }

         Throwable var433 = var10000;
         var5.close();
         throw var433;
      }

      public void close() {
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
            Default var3 = (Default)var1;
            if (!var2.equals(var3.typeDescription)) {
               return false;
            } else if (!Arrays.equals(this.binaryRepresentation, var3.binaryRepresentation)) {
               return false;
            } else if (!this.loadedTypeInitializer.equals(var3.loadedTypeInitializer)) {
               return false;
            } else {
               return this.auxiliaryTypes.equals(var3.auxiliaryTypes);
            }
         }
      }

      public Map<TypeDescription, byte[]> getAllTypes() {
         LinkedHashMap var1 = new LinkedHashMap();
         var1.put(this.typeDescription, this.binaryRepresentation);
         Iterator var2 = this.auxiliaryTypes.iterator();

         while(var2.hasNext()) {
            var1.putAll(((DynamicType)var2.next()).getAllTypes());
         }

         return var1;
      }

      public Map<TypeDescription, byte[]> getAuxiliaryTypes() {
         HashMap var3 = new HashMap();
         Iterator var1 = this.auxiliaryTypes.iterator();

         while(var1.hasNext()) {
            DynamicType var2 = (DynamicType)var1.next();
            var3.put(var2.getTypeDescription(), var2.getBytes());
            var3.putAll(var2.getAuxiliaryTypes());
         }

         return var3;
      }

      public byte[] getBytes() {
         return this.binaryRepresentation;
      }

      public Map<TypeDescription, LoadedTypeInitializer> getLoadedTypeInitializers() {
         HashMap var2 = new HashMap();
         Iterator var1 = this.auxiliaryTypes.iterator();

         while(var1.hasNext()) {
            var2.putAll(((DynamicType)var1.next()).getLoadedTypeInitializers());
         }

         var2.put(this.typeDescription, this.loadedTypeInitializer);
         return var2;
      }

      public TypeDescription getTypeDescription() {
         return this.typeDescription;
      }

      public boolean hasAliveLoadedTypeInitializers() {
         Iterator var1 = this.getLoadedTypeInitializers().values().iterator();

         do {
            if (!var1.hasNext()) {
               return false;
            }
         } while(!((LoadedTypeInitializer)var1.next()).isAlive());

         return true;
      }

      public int hashCode() {
         return (((this.getClass().hashCode() * 31 + this.typeDescription.hashCode()) * 31 + Arrays.hashCode(this.binaryRepresentation)) * 31 + this.loadedTypeInitializer.hashCode()) * 31 + this.auxiliaryTypes.hashCode();
      }

      public File inject(File var1) throws IOException {
         FileSystem.getInstance().move(this.doInject(var1, File.createTempFile(var1.getName(), "tmp")), var1);
         return var1;
      }

      public File inject(File var1, File var2) throws IOException {
         if (var1.equals(var2)) {
            var1 = this.inject(var1);
         } else {
            var1 = this.doInject(var1, var2);
         }

         return var1;
      }

      public ClassFileLocator.Resolution locate(String var1) throws IOException {
         if (this.typeDescription.getName().equals(var1)) {
            return new ClassFileLocator.Resolution.Explicit(this.binaryRepresentation);
         } else {
            Iterator var3 = this.auxiliaryTypes.iterator();

            ClassFileLocator.Resolution var2;
            do {
               if (!var3.hasNext()) {
                  return new ClassFileLocator.Resolution.Illegal(var1);
               }

               var2 = ((DynamicType)var3.next()).locate(var1);
            } while(!var2.isResolved());

            return var2;
         }
      }

      public Map<TypeDescription, File> saveIn(File var1) throws IOException {
         HashMap var2 = new HashMap();
         StringBuilder var3 = new StringBuilder();
         var3.append(this.typeDescription.getName().replace('.', File.separatorChar));
         var3.append(".class");
         File var4 = new File(var1, var3.toString());
         if (var4.getParentFile() != null && !var4.getParentFile().isDirectory() && !var4.getParentFile().mkdirs()) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Could not create directory: ");
            var7.append(var4.getParentFile());
            throw new IllegalArgumentException(var7.toString());
         } else {
            FileOutputStream var8 = new FileOutputStream(var4);

            try {
               var8.write(this.binaryRepresentation);
            } finally {
               var8.close();
            }

            var2.put(this.typeDescription, var4);
            Iterator var9 = this.auxiliaryTypes.iterator();

            while(var9.hasNext()) {
               var2.putAll(((DynamicType)var9.next()).saveIn(var1));
            }

            return var2;
         }
      }

      public File toJar(File var1) throws IOException {
         Manifest var2 = new Manifest();
         var2.getMainAttributes().put(Name.MANIFEST_VERSION, "1.0");
         return this.toJar(var1, var2);
      }

      public File toJar(File var1, Manifest var2) throws IOException {
         if (!var1.isFile() && !var1.createNewFile()) {
            StringBuilder var30 = new StringBuilder();
            var30.append("Could not create file: ");
            var30.append(var1);
            throw new IllegalArgumentException(var30.toString());
         } else {
            JarOutputStream var29 = new JarOutputStream(new FileOutputStream(var1), var2);

            label200: {
               Throwable var10000;
               label199: {
                  Iterator var4;
                  boolean var10001;
                  try {
                     var4 = this.getAuxiliaryTypes().entrySet().iterator();
                  } catch (Throwable var27) {
                     var10000 = var27;
                     var10001 = false;
                     break label199;
                  }

                  while(true) {
                     boolean var3;
                     try {
                        var3 = var4.hasNext();
                     } catch (Throwable var25) {
                        var10000 = var25;
                        var10001 = false;
                        break;
                     }

                     if (!var3) {
                        try {
                           StringBuilder var32 = new StringBuilder();
                           var32.append(this.typeDescription.getInternalName());
                           var32.append(".class");
                           JarEntry var31 = new JarEntry(var32.toString());
                           var29.putNextEntry(var31);
                           var29.write(this.binaryRepresentation);
                           var29.closeEntry();
                           break label200;
                        } catch (Throwable var24) {
                           var10000 = var24;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        Map.Entry var7 = (Map.Entry)var4.next();
                        StringBuilder var6 = new StringBuilder();
                        var6.append(((TypeDescription)var7.getKey()).getInternalName());
                        var6.append(".class");
                        JarEntry var5 = new JarEntry(var6.toString());
                        var29.putNextEntry(var5);
                        var29.write((byte[])var7.getValue());
                        var29.closeEntry();
                     } catch (Throwable var26) {
                        var10000 = var26;
                        var10001 = false;
                        break;
                     }
                  }
               }

               Throwable var28 = var10000;
               var29.close();
               throw var28;
            }

            var29.close();
            return var1;
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      protected static class Loaded<T> extends Default implements Loaded<T> {
         private final Map<TypeDescription, Class<?>> loadedTypes;

         protected Loaded(TypeDescription var1, byte[] var2, LoadedTypeInitializer var3, List<? extends DynamicType> var4, Map<TypeDescription, Class<?>> var5) {
            super(var1, var2, var3, var4);
            this.loadedTypes = var5;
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
               return this.loadedTypes.equals(((Loaded)var1).loadedTypes);
            }
         }

         public Map<TypeDescription, Class<?>> getAllLoaded() {
            return new HashMap(this.loadedTypes);
         }

         public Class<? extends T> getLoaded() {
            return (Class)this.loadedTypes.get(this.typeDescription);
         }

         public Map<TypeDescription, Class<?>> getLoadedAuxiliaryTypes() {
            HashMap var1 = new HashMap(this.loadedTypes);
            var1.remove(this.typeDescription);
            return var1;
         }

         public int hashCode() {
            return super.hashCode() * 31 + this.loadedTypes.hashCode();
         }
      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Unloaded<T> extends Default implements Unloaded<T> {
         private final TypeResolutionStrategy.Resolved typeResolutionStrategy;

         public Unloaded(TypeDescription var1, byte[] var2, LoadedTypeInitializer var3, List<? extends DynamicType> var4, TypeResolutionStrategy.Resolved var5) {
            super(var1, var2, var3, var4);
            this.typeResolutionStrategy = var5;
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
               return this.typeResolutionStrategy.equals(((Unloaded)var1).typeResolutionStrategy);
            }
         }

         public int hashCode() {
            return super.hashCode() * 31 + this.typeResolutionStrategy.hashCode();
         }

         public Unloaded<T> include(List<? extends DynamicType> var1) {
            return new Unloaded(this.typeDescription, this.binaryRepresentation, this.loadedTypeInitializer, CompoundList.of(this.auxiliaryTypes, var1), this.typeResolutionStrategy);
         }

         public Unloaded<T> include(DynamicType... var1) {
            return this.include(Arrays.asList(var1));
         }

         public Loaded<T> load(@MaybeNull ClassLoader var1) {
            if (var1 instanceof InjectionClassLoader) {
               InjectionClassLoader var2 = (InjectionClassLoader)var1;
               if (!var2.isSealed()) {
                  return this.load(var2, InjectionClassLoader.Strategy.INSTANCE);
               }
            }

            return this.load(var1, ClassLoadingStrategy.Default.WRAPPER);
         }

         public <S extends ClassLoader> Loaded<T> load(@MaybeNull S var1, ClassLoadingStrategy<? super S> var2) {
            return new Loaded(this.typeDescription, this.binaryRepresentation, this.loadedTypeInitializer, this.auxiliaryTypes, this.typeResolutionStrategy.initialize(this, var1, var2));
         }
      }
   }

   public interface Loaded<T> extends DynamicType {
      Map<TypeDescription, Class<?>> getAllLoaded();

      Class<? extends T> getLoaded();

      Map<TypeDescription, Class<?>> getLoadedAuxiliaryTypes();
   }

   public interface Unloaded<T> extends DynamicType {
      Unloaded<T> include(List<? extends DynamicType> var1);

      Unloaded<T> include(DynamicType... var1);

      Loaded<T> load(@MaybeNull ClassLoader var1);

      <S extends ClassLoader> Loaded<T> load(@MaybeNull S var1, ClassLoadingStrategy<? super S> var2);
   }
}
