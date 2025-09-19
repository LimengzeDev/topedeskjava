package net.bytebuddy.matcher;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import net.bytebuddy.ClassFileVersion;
import net.bytebuddy.description.ByteCodeElement;
import net.bytebuddy.description.ModifierReviewable;
import net.bytebuddy.description.NamedElement;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.annotation.AnnotationSource;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.field.FieldList;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.method.ParameterDescription;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.dynamic.loading.ClassLoadingStrategy;
import net.bytebuddy.utility.JavaModule;
import net.bytebuddy.utility.nullability.MaybeNull;

public final class ElementMatchers {
   private ElementMatchers() {
      throw new UnsupportedOperationException("This class is a utility class and not supposed to be instantiated");
   }

   public static <T extends AnnotationDescription> ElementMatcher.Junction<T> annotationType(Class<? extends Annotation> var0) {
      return annotationType(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends AnnotationDescription> ElementMatcher.Junction<T> annotationType(TypeDescription var0) {
      return annotationType((ElementMatcher)is((Object)var0));
   }

   public static <T extends AnnotationDescription> ElementMatcher.Junction<T> annotationType(ElementMatcher<? super TypeDescription> var0) {
      return new AnnotationTypeMatcher(var0);
   }

   public static <T> ElementMatcher.Junction<T> any() {
      return BooleanMatcher.of(true);
   }

   public static <T> ElementMatcher.Junction<T> anyOf(Iterable<?> var0) {
      Iterator var1 = var0.iterator();
      ElementMatcher.Junction var3 = null;

      while(var1.hasNext()) {
         Object var2 = var1.next();
         if (var3 == null) {
            var3 = is(var2);
         } else {
            var3 = var3.or(is(var2));
         }
      }

      ElementMatcher.Junction var4 = var3;
      if (var3 == null) {
         var4 = none();
      }

      return var4;
   }

   public static <T> ElementMatcher.Junction<T> anyOf(Object... var0) {
      return anyOf((Iterable)Arrays.asList(var0));
   }

   public static <T extends AnnotationDescription> ElementMatcher.Junction<T> anyOf(Annotation... var0) {
      return anyOf((Iterable)(new AnnotationList.ForLoadedAnnotations(var0)));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> anyOf(Constructor<?>... var0) {
      return definedMethod(anyOf((Iterable)(new MethodList.ForLoadedMethods(var0, new Method[0]))));
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> anyOf(Field... var0) {
      return definedField(anyOf((Iterable)(new FieldList.ForLoadedFields(var0))));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> anyOf(Method... var0) {
      return definedMethod(anyOf((Iterable)(new MethodList.ForLoadedMethods(new Constructor[0], var0))));
   }

   public static <T extends TypeDefinition> ElementMatcher.Junction<T> anyOf(Type... var0) {
      return anyOf((Iterable)(new TypeList.Generic.ForLoadedTypes(var0)));
   }

   public static <T> ElementMatcher.Junction<T> cached(ElementMatcher<? super T> var0, int var1) {
      if (var1 >= 1) {
         return new CachingMatcher.WithInlineEviction(var0, new ConcurrentHashMap(), var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Eviction size must be a positive number: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   public static <T> ElementMatcher.Junction<T> cached(ElementMatcher<? super T> var0, ConcurrentMap<? super T, Boolean> var1) {
      return new CachingMatcher(var0, var1);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> canThrow(Class<? extends Throwable> var0) {
      return canThrow(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> canThrow(TypeDescription var0) {
      ElementMatcher.Junction var1;
      if (!var0.isAssignableTo(RuntimeException.class) && !var0.isAssignableTo(Error.class)) {
         var1 = declaresGenericException((ElementMatcher)(new CollectionItemMatcher(erasure((ElementMatcher)isSuperTypeOf(var0)))));
      } else {
         var1 = BooleanMatcher.of(true);
      }

      return var1;
   }

   public static <T extends AnnotationSource> ElementMatcher.Junction<T> declaresAnnotation(ElementMatcher<? super AnnotationDescription> var0) {
      return new DeclaringAnnotationMatcher(new CollectionItemMatcher(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> declaresException(Class<? extends Throwable> var0) {
      return declaresException(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> declaresException(TypeDescription var0) {
      ElementMatcher.Junction var1;
      if (var0.isAssignableTo(Throwable.class)) {
         var1 = declaresGenericException((ElementMatcher)(new CollectionItemMatcher(erasure(var0))));
      } else {
         var1 = BooleanMatcher.of(false);
      }

      return var1;
   }

   public static <T extends TypeDefinition> ElementMatcher.Junction<T> declaresField(ElementMatcher<? super FieldDescription> var0) {
      return new DeclaringFieldMatcher(new CollectionItemMatcher(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> declaresGenericException(Type var0) {
      return declaresGenericException(TypeDefinition.Sort.describe(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> declaresGenericException(TypeDescription.Generic var0) {
      ElementMatcher.Junction var1;
      if (!var0.getSort().isWildcard() && var0.asErasure().isAssignableTo(Throwable.class)) {
         var1 = declaresGenericException((ElementMatcher)(new CollectionItemMatcher(is((Object)var0))));
      } else {
         var1 = BooleanMatcher.of(false);
      }

      return var1;
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> declaresGenericException(ElementMatcher<? super Iterable<? extends TypeDescription.Generic>> var0) {
      return new MethodExceptionTypeMatcher(var0);
   }

   public static <T extends TypeDefinition> ElementMatcher.Junction<T> declaresMethod(ElementMatcher<? super MethodDescription> var0) {
      return new DeclaringMethodMatcher(new CollectionItemMatcher(var0));
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> definedField(ElementMatcher<? super FieldDescription.InDefinedShape> var0) {
      return new DefinedShapeMatcher(var0);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> definedMethod(ElementMatcher<? super MethodDescription.InDefinedShape> var0) {
      return new DefinedShapeMatcher(var0);
   }

   public static <T extends ParameterDescription> ElementMatcher.Junction<T> definedParameter(ElementMatcher<? super ParameterDescription.InDefinedShape> var0) {
      return new DefinedShapeMatcher(var0);
   }

   public static <T extends TypeDescription.Generic> ElementMatcher.Junction<T> erasure(Class<?> var0) {
      return erasure((ElementMatcher)is((Type)var0));
   }

   public static <T extends TypeDescription.Generic> ElementMatcher.Junction<T> erasure(TypeDescription var0) {
      return erasure((ElementMatcher)is((Object)var0));
   }

   public static <T extends TypeDescription.Generic> ElementMatcher.Junction<T> erasure(ElementMatcher<? super TypeDescription> var0) {
      return new ErasureMatcher(var0);
   }

   public static <T extends Iterable<? extends TypeDescription.Generic>> ElementMatcher.Junction<T> erasures(Iterable<? extends TypeDescription> var0) {
      ArrayList var1 = new ArrayList();
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         var1.add(is((Object)((TypeDescription)var2.next())));
      }

      return erasures((ElementMatcher)(new CollectionOneToOneMatcher(var1)));
   }

   public static <T extends Iterable<? extends TypeDescription.Generic>> ElementMatcher.Junction<T> erasures(ElementMatcher<? super Iterable<? extends TypeDescription>> var0) {
      return new CollectionErasureMatcher(var0);
   }

   public static <T extends Iterable<? extends TypeDescription.Generic>> ElementMatcher.Junction<T> erasures(Class<?>... var0) {
      return erasures((Iterable)(new TypeList.ForLoadedTypes(var0)));
   }

   public static <T extends Iterable<? extends TypeDescription.Generic>> ElementMatcher.Junction<T> erasures(TypeDescription... var0) {
      return erasures((Iterable)Arrays.asList(var0));
   }

   public static <T> ElementMatcher.Junction<T> failSafe(ElementMatcher<? super T> var0) {
      return new FailSafeMatcher(var0, false);
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> fieldType(Class<?> var0) {
      return fieldType(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> fieldType(TypeDescription var0) {
      return fieldType((ElementMatcher)is((Object)var0));
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> fieldType(ElementMatcher<? super TypeDescription> var0) {
      return genericFieldType((ElementMatcher)erasure(var0));
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> genericFieldType(Type var0) {
      return genericFieldType(TypeDefinition.Sort.describe(var0));
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> genericFieldType(TypeDescription.Generic var0) {
      return genericFieldType((ElementMatcher)is((Object)var0));
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> genericFieldType(ElementMatcher<? super TypeDescription.Generic> var0) {
      return new FieldTypeMatcher(var0);
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> hasAnnotation(ElementMatcher<? super AnnotationDescription> var0) {
      return new InheritedAnnotationMatcher(new CollectionItemMatcher(var0));
   }

   public static <T extends ClassLoader> ElementMatcher.Junction<T> hasChild(ElementMatcher<? super ClassLoader> var0) {
      return new ClassLoaderHierarchyMatcher(var0);
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> hasClassFileVersionAtLeast(ClassFileVersion var0) {
      return new ClassFileVersionMatcher(var0, false);
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> hasClassFileVersionAtMost(ClassFileVersion var0) {
      return new ClassFileVersionMatcher(var0, true);
   }

   public static <T extends NamedElement.WithDescriptor> ElementMatcher.Junction<T> hasDescriptor(String var0) {
      return new DescriptorMatcher(new StringMatcher(var0, StringMatcher.Mode.EQUALS_FULLY));
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> hasGenericSuperClass(ElementMatcher<? super TypeDescription.Generic> var0) {
      return new HasSuperClassMatcher(var0);
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> hasGenericSuperType(ElementMatcher<? super TypeDescription.Generic> var0) {
      return new HasSuperTypeMatcher(var0);
   }

   public static <T extends ParameterDescription> ElementMatcher.Junction<T> hasGenericType(ElementMatcher<? super TypeDescription.Generic> var0) {
      return new MethodParameterTypeMatcher(var0);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> hasMethodName(String var0) {
      if ("<init>".equals(var0)) {
         return isConstructor();
      } else {
         return "<clinit>".equals(var0) ? isTypeInitializer() : named(var0);
      }
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> hasParameters(ElementMatcher<? super Iterable<? extends ParameterDescription>> var0) {
      return new MethodParametersMatcher(var0);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> hasSignature(MethodDescription.SignatureToken var0) {
      return new SignatureTokenMatcher(is((Object)var0));
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> hasSuperClass(ElementMatcher<? super TypeDescription> var0) {
      return hasGenericSuperClass(erasure(var0));
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> hasSuperType(ElementMatcher<? super TypeDescription> var0) {
      return hasGenericSuperType(erasure(var0));
   }

   public static <T extends ParameterDescription> ElementMatcher.Junction<T> hasType(ElementMatcher<? super TypeDescription> var0) {
      return hasGenericType(erasure(var0));
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> inheritsAnnotation(Class<?> var0) {
      return inheritsAnnotation(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> inheritsAnnotation(TypeDescription var0) {
      return inheritsAnnotation((ElementMatcher)is((Object)var0));
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> inheritsAnnotation(ElementMatcher<? super TypeDescription> var0) {
      return hasAnnotation(annotationType(var0));
   }

   public static <T> ElementMatcher.Junction<T> is(@MaybeNull Object var0) {
      if (var0 == null) {
         var0 = NullMatcher.make();
      } else {
         var0 = new EqualityMatcher(var0);
      }

      return (ElementMatcher.Junction)var0;
   }

   public static <T extends AnnotationDescription> ElementMatcher.Junction<T> is(Annotation var0) {
      return is((Object)AnnotationDescription.ForLoadedAnnotation.of(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> is(Constructor<?> var0) {
      return is((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedConstructor(var0)));
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> is(Field var0) {
      return is((FieldDescription.InDefinedShape)(new FieldDescription.ForLoadedField(var0)));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> is(Method var0) {
      return is((MethodDescription.InDefinedShape)(new MethodDescription.ForLoadedMethod(var0)));
   }

   public static <T extends TypeDefinition> ElementMatcher.Junction<T> is(Type var0) {
      return is((Object)TypeDefinition.Sort.describe(var0));
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> is(FieldDescription.InDefinedShape var0) {
      return definedField(new EqualityMatcher(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> is(MethodDescription.InDefinedShape var0) {
      return definedMethod(new EqualityMatcher(var0));
   }

   public static <T extends ParameterDescription> ElementMatcher.Junction<T> is(ParameterDescription.InDefinedShape var0) {
      return definedParameter(new EqualityMatcher(var0));
   }

   public static <T extends ModifierReviewable.OfAbstraction> ElementMatcher.Junction<T> isAbstract() {
      return ModifierMatcher.of(ModifierMatcher.Mode.ABSTRACT);
   }

   public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isAccessibleTo(Class<?> var0) {
      return isAccessibleTo(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isAccessibleTo(TypeDescription var0) {
      return new AccessibilityMatcher(var0);
   }

   public static <T extends AnnotationSource> ElementMatcher.Junction<T> isAnnotatedWith(Class<? extends Annotation> var0) {
      return isAnnotatedWith(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends AnnotationSource> ElementMatcher.Junction<T> isAnnotatedWith(TypeDescription var0) {
      return isAnnotatedWith((ElementMatcher)is((Object)var0));
   }

   public static <T extends AnnotationSource> ElementMatcher.Junction<T> isAnnotatedWith(ElementMatcher<? super TypeDescription> var0) {
      return declaresAnnotation(annotationType(var0));
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> isAnnotation() {
      return ModifierMatcher.of(ModifierMatcher.Mode.ANNOTATION);
   }

   public static <T extends TypeDefinition> ElementMatcher.Junction<T> isArray() {
      return new ArrayTypeMatcher();
   }

   public static <T extends ClassLoader> ElementMatcher.Junction<T> isBootstrapClassLoader() {
      return NullMatcher.make();
   }

   public static <T extends ModifierReviewable.ForMethodDescription> ElementMatcher.Junction<T> isBridge() {
      return ModifierMatcher.of(ModifierMatcher.Mode.BRIDGE);
   }

   public static <T extends ClassLoader> ElementMatcher.Junction<T> isChildOf(@MaybeNull ClassLoader var0) {
      ElementMatcher.Junction var1;
      if (var0 == ClassLoadingStrategy.BOOTSTRAP_LOADER) {
         var1 = BooleanMatcher.of(true);
      } else {
         var1 = hasChild(is((Object)var0));
      }

      return var1;
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isClone() {
      return named("clone").and(takesNoArguments());
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isConstructor() {
      return MethodSortMatcher.of(MethodSortMatcher.Sort.CONSTRUCTOR);
   }

   public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isDeclaredBy(Class<?> var0) {
      return isDeclaredBy(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isDeclaredBy(TypeDescription var0) {
      return isDeclaredBy((ElementMatcher)is((Object)var0));
   }

   public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isDeclaredBy(ElementMatcher<? super TypeDescription> var0) {
      return isDeclaredByGeneric((ElementMatcher)erasure(var0));
   }

   public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isDeclaredByGeneric(Type var0) {
      return isDeclaredByGeneric(TypeDefinition.Sort.describe(var0));
   }

   public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isDeclaredByGeneric(TypeDescription.Generic var0) {
      return isDeclaredByGeneric((ElementMatcher)is((Object)var0));
   }

   public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isDeclaredByGeneric(ElementMatcher<? super TypeDescription.Generic> var0) {
      return new DeclaringTypeMatcher(var0);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isDefaultConstructor() {
      return isConstructor().and(takesNoArguments());
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isDefaultFinalizer() {
      return isFinalizer().and(isDeclaredBy(TypeDescription.ForLoadedType.of(Object.class)));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isDefaultMethod() {
      return MethodSortMatcher.of(MethodSortMatcher.Sort.DEFAULT_METHOD);
   }

   public static <T extends ModifierReviewable.OfEnumeration> ElementMatcher.Junction<T> isEnum() {
      return ModifierMatcher.of(ModifierMatcher.Mode.ENUMERATION);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isEquals() {
      return named("equals").and(takesArguments(TypeDescription.ForLoadedType.of(Object.class))).and(returns(Boolean.TYPE));
   }

   public static <T extends ClassLoader> ElementMatcher.Junction<T> isExtensionClassLoader() {
      ClassLoader var0 = ClassLoader.getSystemClassLoader().getParent();
      Object var1;
      if (var0 == null) {
         var1 = none();
      } else {
         var1 = new EqualityMatcher(var0);
      }

      return (ElementMatcher.Junction)var1;
   }

   public static <T extends ModifierReviewable> ElementMatcher.Junction<T> isFinal() {
      return ModifierMatcher.of(ModifierMatcher.Mode.FINAL);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isFinalizer() {
      return named("finalize").and(takesNoArguments()).and(returns(TypeDescription.ForLoadedType.of(Void.TYPE)));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isGenericGetter(Type var0) {
      return isGenericGetter(TypeDefinition.Sort.describe(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isGenericGetter(TypeDescription.Generic var0) {
      return isGenericGetter((ElementMatcher)is((Object)var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isGenericGetter(ElementMatcher<? super TypeDescription.Generic> var0) {
      return isGetter().and(returnsGeneric(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isGenericSetter(Type var0) {
      return isGenericSetter(TypeDefinition.Sort.describe(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isGenericSetter(TypeDescription.Generic var0) {
      return isGenericSetter((ElementMatcher)is((Object)var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isGenericSetter(ElementMatcher<? super TypeDescription.Generic> var0) {
      return isSetter().and(takesGenericArguments((ElementMatcher)(new CollectionOneToOneMatcher(Collections.singletonList(var0)))));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isGetter() {
      return takesNoArguments().and(not(returns(TypeDescription.ForLoadedType.of(Void.TYPE)))).and(nameStartsWith("get").or(nameStartsWith("is").and(returnsGeneric((ElementMatcher)anyOf(Boolean.TYPE, Boolean.class)))));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isGetter(Class<?> var0) {
      return isGetter(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isGetter(String var0) {
      ElementMatcher.Junction var1 = isGetter();
      ElementMatcher.Junction var4;
      if (var0.length() == 0) {
         var4 = named("get").or(named("is"));
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("get");
         var2.append(Character.toUpperCase(var0.charAt(0)));
         var2.append(var0.substring(1));
         ElementMatcher.Junction var3 = named(var2.toString());
         var2 = new StringBuilder();
         var2.append("is");
         var2.append(Character.toUpperCase(var0.charAt(0)));
         var2.append(var0.substring(1));
         var4 = var3.or(named(var2.toString()));
      }

      return var1.and(var4);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isGetter(TypeDescription var0) {
      return isGetter((ElementMatcher)is((Object)var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isGetter(ElementMatcher<? super TypeDescription> var0) {
      return isGenericGetter((ElementMatcher)erasure(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isHashCode() {
      return named("hashCode").and(takesNoArguments()).and(returns(Integer.TYPE));
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> isInterface() {
      return ModifierMatcher.of(ModifierMatcher.Mode.INTERFACE);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isMain() {
      return named("main").and(takesArguments(String[].class)).and(returns(TypeDescription.ForLoadedType.of(Void.TYPE)).and(isStatic()).and(isPublic()));
   }

   public static <T extends ParameterDescription> ElementMatcher.Junction<T> isMandated() {
      return ModifierMatcher.of(ModifierMatcher.Mode.MANDATED);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isMethod() {
      return MethodSortMatcher.of(MethodSortMatcher.Sort.METHOD);
   }

   public static <T extends NamedElement.WithOptionalName> ElementMatcher.Junction<T> isNamed() {
      return new IsNamedMatcher();
   }

   public static <T extends ModifierReviewable.ForMethodDescription> ElementMatcher.Junction<T> isNative() {
      return ModifierMatcher.of(ModifierMatcher.Mode.NATIVE);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isOverriddenFrom(Class<?> var0) {
      return isOverriddenFrom(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isOverriddenFrom(TypeDescription var0) {
      return isOverriddenFrom((ElementMatcher)is((Object)var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isOverriddenFrom(ElementMatcher<? super TypeDescription> var0) {
      return isOverriddenFromGeneric((ElementMatcher)erasure(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isOverriddenFromGeneric(Type var0) {
      return isOverriddenFromGeneric(TypeDefinition.Sort.describe(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isOverriddenFromGeneric(TypeDescription.Generic var0) {
      return isOverriddenFromGeneric((ElementMatcher)is((Object)var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isOverriddenFromGeneric(ElementMatcher<? super TypeDescription.Generic> var0) {
      return new MethodOverrideMatcher(var0);
   }

   public static <T extends ModifierReviewable.OfByteCodeElement> ElementMatcher.Junction<T> isPackagePrivate() {
      return not(isPublic().or(isProtected()).or(isPrivate()));
   }

   public static <T extends ClassLoader> ElementMatcher.Junction<T> isParentOf(@MaybeNull ClassLoader var0) {
      Object var1;
      if (var0 == ClassLoadingStrategy.BOOTSTRAP_LOADER) {
         var1 = isBootstrapClassLoader();
      } else {
         var1 = new ClassLoaderParentMatcher(var0);
      }

      return (ElementMatcher.Junction)var1;
   }

   public static <T extends TypeDefinition> ElementMatcher.Junction<T> isPrimitive() {
      return new PrimitiveTypeMatcher();
   }

   public static <T extends ModifierReviewable.OfByteCodeElement> ElementMatcher.Junction<T> isPrivate() {
      return ModifierMatcher.of(ModifierMatcher.Mode.PRIVATE);
   }

   public static <T extends ModifierReviewable.OfByteCodeElement> ElementMatcher.Junction<T> isProtected() {
      return ModifierMatcher.of(ModifierMatcher.Mode.PROTECTED);
   }

   public static <T extends ModifierReviewable.OfByteCodeElement> ElementMatcher.Junction<T> isPublic() {
      return ModifierMatcher.of(ModifierMatcher.Mode.PUBLIC);
   }

   public static <T extends TypeDefinition> ElementMatcher.Junction<T> isRecord() {
      return new RecordMatcher();
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isSetter() {
      return nameStartsWith("set").and(takesArguments(1)).and(returns(TypeDescription.ForLoadedType.of(Void.TYPE)));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isSetter(Class<?> var0) {
      return isSetter(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isSetter(String var0) {
      ElementMatcher.Junction var1 = isSetter();
      ElementMatcher.Junction var3;
      if (var0.length() == 0) {
         var3 = named("set");
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("set");
         var2.append(Character.toUpperCase(var0.charAt(0)));
         var2.append(var0.substring(1));
         var3 = named(var2.toString());
      }

      return var1.and(var3);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isSetter(TypeDescription var0) {
      return isSetter((ElementMatcher)is((Object)var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isSetter(ElementMatcher<? super TypeDescription> var0) {
      return isGenericSetter((ElementMatcher)erasure(var0));
   }

   public static <T extends ModifierReviewable.OfByteCodeElement> ElementMatcher.Junction<T> isStatic() {
      return ModifierMatcher.of(ModifierMatcher.Mode.STATIC);
   }

   public static <T extends ModifierReviewable.ForMethodDescription> ElementMatcher.Junction<T> isStrict() {
      return ModifierMatcher.of(ModifierMatcher.Mode.STRICT);
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> isSubTypeOf(Class<?> var0) {
      return isSubTypeOf(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> isSubTypeOf(TypeDescription var0) {
      return new SubTypeMatcher(var0);
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> isSuperTypeOf(Class<?> var0) {
      return isSuperTypeOf(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends TypeDescription> ElementMatcher.Junction<T> isSuperTypeOf(TypeDescription var0) {
      return new SuperTypeMatcher(var0);
   }

   public static <T extends ModifierReviewable.ForMethodDescription> ElementMatcher.Junction<T> isSynchronized() {
      return ModifierMatcher.of(ModifierMatcher.Mode.SYNCHRONIZED);
   }

   public static <T extends ModifierReviewable> ElementMatcher.Junction<T> isSynthetic() {
      return ModifierMatcher.of(ModifierMatcher.Mode.SYNTHETIC);
   }

   public static <T extends ClassLoader> ElementMatcher.Junction<T> isSystemClassLoader() {
      return new EqualityMatcher(ClassLoader.getSystemClassLoader());
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isToString() {
      return named("toString").and(takesNoArguments()).and(returns(TypeDescription.ForLoadedType.of(String.class)));
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> isTransient() {
      return ModifierMatcher.of(ModifierMatcher.Mode.TRANSIENT);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isTypeInitializer() {
      return MethodSortMatcher.of(MethodSortMatcher.Sort.TYPE_INITIALIZER);
   }

   public static <T extends ModifierReviewable.ForMethodDescription> ElementMatcher.Junction<T> isVarArgs() {
      return ModifierMatcher.of(ModifierMatcher.Mode.VAR_ARGS);
   }

   public static <T extends TypeDefinition> ElementMatcher.Junction<T> isVariable(String var0) {
      return isVariable((ElementMatcher)named(var0));
   }

   public static <T extends TypeDefinition> ElementMatcher.Junction<T> isVariable(ElementMatcher<? super NamedElement> var0) {
      return (new TypeSortMatcher(anyOf(TypeDefinition.Sort.VARIABLE, TypeDefinition.Sort.VARIABLE_SYMBOLIC))).and(var0);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> isVirtual() {
      return MethodSortMatcher.of(MethodSortMatcher.Sort.VIRTUAL);
   }

   public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isVisibleTo(Class<?> var0) {
      return isVisibleTo(TypeDescription.ForLoadedType.of(var0));
   }

   public static <T extends ByteCodeElement> ElementMatcher.Junction<T> isVisibleTo(TypeDescription var0) {
      return new VisibilityMatcher(var0);
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> isVolatile() {
      return ModifierMatcher.of(ModifierMatcher.Mode.VOLATILE);
   }

   public static <T extends NamedElement> ElementMatcher.Junction<T> nameContains(String var0) {
      return new NameMatcher(new StringMatcher(var0, StringMatcher.Mode.CONTAINS));
   }

   public static <T extends NamedElement> ElementMatcher.Junction<T> nameContainsIgnoreCase(String var0) {
      return new NameMatcher(new StringMatcher(var0, StringMatcher.Mode.CONTAINS_IGNORE_CASE));
   }

   public static <T extends NamedElement> ElementMatcher.Junction<T> nameEndsWith(String var0) {
      return new NameMatcher(new StringMatcher(var0, StringMatcher.Mode.ENDS_WITH));
   }

   public static <T extends NamedElement> ElementMatcher.Junction<T> nameEndsWithIgnoreCase(String var0) {
      return new NameMatcher(new StringMatcher(var0, StringMatcher.Mode.ENDS_WITH_IGNORE_CASE));
   }

   public static <T extends NamedElement> ElementMatcher.Junction<T> nameMatches(String var0) {
      return new NameMatcher(new StringMatcher(var0, StringMatcher.Mode.MATCHES));
   }

   public static <T extends NamedElement> ElementMatcher.Junction<T> nameStartsWith(String var0) {
      return new NameMatcher(new StringMatcher(var0, StringMatcher.Mode.STARTS_WITH));
   }

   public static <T extends NamedElement> ElementMatcher.Junction<T> nameStartsWithIgnoreCase(String var0) {
      return new NameMatcher(new StringMatcher(var0, StringMatcher.Mode.STARTS_WITH_IGNORE_CASE));
   }

   public static <T extends NamedElement> ElementMatcher.Junction<T> named(String var0) {
      return new NameMatcher(new StringMatcher(var0, StringMatcher.Mode.EQUALS_FULLY));
   }

   public static <T extends NamedElement> ElementMatcher.Junction<T> namedIgnoreCase(String var0) {
      return new NameMatcher(new StringMatcher(var0, StringMatcher.Mode.EQUALS_FULLY_IGNORE_CASE));
   }

   public static <T extends NamedElement> ElementMatcher.Junction<T> namedOneOf(String... var0) {
      return new NameMatcher(new StringSetMatcher(new HashSet(Arrays.asList(var0))));
   }

   public static <T> ElementMatcher.Junction<T> none() {
      return BooleanMatcher.of(false);
   }

   public static <T> ElementMatcher.Junction<T> noneOf(Iterable<?> var0) {
      Iterator var1 = var0.iterator();
      ElementMatcher.Junction var3 = null;

      while(var1.hasNext()) {
         Object var2 = var1.next();
         if (var3 == null) {
            var3 = not(is(var2));
         } else {
            var3 = var3.and(not(is(var2)));
         }
      }

      ElementMatcher.Junction var4 = var3;
      if (var3 == null) {
         var4 = any();
      }

      return var4;
   }

   public static <T> ElementMatcher.Junction<T> noneOf(Object... var0) {
      return noneOf((Iterable)Arrays.asList(var0));
   }

   public static <T extends AnnotationDescription> ElementMatcher.Junction<T> noneOf(Annotation... var0) {
      return noneOf((Iterable)(new AnnotationList.ForLoadedAnnotations(var0)));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> noneOf(Constructor<?>... var0) {
      return definedMethod(noneOf((Iterable)(new MethodList.ForLoadedMethods(var0, new Method[0]))));
   }

   public static <T extends FieldDescription> ElementMatcher.Junction<T> noneOf(Field... var0) {
      return definedField(noneOf((Iterable)(new FieldList.ForLoadedFields(var0))));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> noneOf(Method... var0) {
      return definedMethod(noneOf((Iterable)(new MethodList.ForLoadedMethods(new Constructor[0], var0))));
   }

   public static <T extends TypeDefinition> ElementMatcher.Junction<T> noneOf(Type... var0) {
      return noneOf((Iterable)(new TypeList.Generic.ForLoadedTypes(var0)));
   }

   public static <T> ElementMatcher.Junction<T> not(ElementMatcher<? super T> var0) {
      return new NegatingMatcher(var0);
   }

   public static <T extends TypeDefinition> ElementMatcher.Junction<T> ofSort(TypeDefinition.Sort var0) {
      return ofSort((ElementMatcher)is((Object)var0));
   }

   public static <T extends TypeDefinition> ElementMatcher.Junction<T> ofSort(ElementMatcher<? super TypeDefinition.Sort> var0) {
      return new TypeSortMatcher(var0);
   }

   public static <T extends ClassLoader> ElementMatcher.Junction<T> ofType(ElementMatcher<? super TypeDescription> var0) {
      return new InstanceTypeMatcher(var0);
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> returns(Class<?> var0) {
      return returnsGeneric((ElementMatcher)erasure(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> returns(TypeDescription var0) {
      return returns((ElementMatcher)is((Object)var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> returns(ElementMatcher<? super TypeDescription> var0) {
      return returnsGeneric((ElementMatcher)erasure(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> returnsGeneric(Type var0) {
      return returnsGeneric(TypeDefinition.Sort.describe(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> returnsGeneric(TypeDescription.Generic var0) {
      return returnsGeneric((ElementMatcher)is((Object)var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> returnsGeneric(ElementMatcher<? super TypeDescription.Generic> var0) {
      return new MethodReturnTypeMatcher(var0);
   }

   public static <T extends JavaModule> ElementMatcher.Junction<T> supportsModules() {
      return not(NullMatcher.make());
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArgument(int var0, Class<?> var1) {
      return takesArgument(var0, TypeDescription.ForLoadedType.of(var1));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArgument(int var0, TypeDescription var1) {
      return takesArgument(var0, (ElementMatcher)is((Object)var1));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArgument(int var0, ElementMatcher<? super TypeDescription> var1) {
      return takesGenericArgument(var0, (ElementMatcher)erasure(var1));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArguments(int var0) {
      return new MethodParametersMatcher(new CollectionSizeMatcher(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArguments(Iterable<? extends TypeDescription> var0) {
      ArrayList var1 = new ArrayList();
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         var1.add(erasure((TypeDescription)var2.next()));
      }

      return takesGenericArguments((ElementMatcher)(new CollectionOneToOneMatcher(var1)));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArguments(ElementMatcher<? super Iterable<? extends TypeDescription>> var0) {
      return new MethodParametersMatcher(new MethodParameterTypesMatcher(erasures(var0)));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArguments(Class<?>... var0) {
      return takesGenericArguments((ElementMatcher)erasures(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesArguments(TypeDescription... var0) {
      return takesGenericArguments((ElementMatcher)erasures(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArgument(int var0, Type var1) {
      return takesGenericArgument(var0, TypeDefinition.Sort.describe(var1));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArgument(int var0, TypeDescription.Generic var1) {
      return takesGenericArgument(var0, (ElementMatcher)is((Object)var1));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArgument(int var0, ElementMatcher<? super TypeDescription.Generic> var1) {
      return takesGenericArguments((ElementMatcher)(new CollectionElementMatcher(var0, var1)));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArguments(List<? extends TypeDefinition> var0) {
      ArrayList var1 = new ArrayList();
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         var1.add(is((Object)((TypeDefinition)var2.next())));
      }

      return takesGenericArguments((ElementMatcher)(new CollectionOneToOneMatcher(var1)));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArguments(ElementMatcher<? super Iterable<? extends TypeDescription.Generic>> var0) {
      return new MethodParametersMatcher(new MethodParameterTypesMatcher(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArguments(Type... var0) {
      return takesGenericArguments((List)(new TypeList.Generic.ForLoadedTypes(var0)));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesGenericArguments(TypeDefinition... var0) {
      return takesGenericArguments(Arrays.asList(var0));
   }

   public static <T extends MethodDescription> ElementMatcher.Junction<T> takesNoArguments() {
      return takesArguments(0);
   }

   public static <T extends AnnotationDescription> ElementMatcher.Junction<T> targetsElement(ElementType var0) {
      return new AnnotationTargetMatcher(var0);
   }

   public static <T> ElementMatcher.Junction<Iterable<? extends T>> whereAny(ElementMatcher<? super T> var0) {
      return new CollectionItemMatcher(var0);
   }

   public static <T> ElementMatcher.Junction<Iterable<? extends T>> whereNone(ElementMatcher<? super T> var0) {
      return not(whereAny(var0));
   }
}
