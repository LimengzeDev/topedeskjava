package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.annotation.GlideExtension;
import com.bumptech.glide.annotation.GlideOption;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.CodeBlock;
import com.squareup.javapoet.JavaFile;
import com.squareup.javapoet.MethodSpec;
import com.squareup.javapoet.ParameterSpec;
import com.squareup.javapoet.TypeName;
import com.squareup.javapoet.TypeSpec;
import com.squareup.javapoet.TypeVariableName;
import com.sun.tools.javac.code.Attribute;
import com.sun.tools.javac.code.Type;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;
import javax.annotation.processing.Messager;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.AnnotationValue;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.type.TypeVariable;
import javax.lang.model.util.ElementFilter;
import javax.lang.model.util.Types;
import javax.tools.Diagnostic;
import javax.tools.Diagnostic.Kind;

final class ProcessorUtil {
   private static final ClassName ANDROIDX_CHECK_RESULT_ANNOTATION = ClassName.get("androidx.annotation", "CheckResult", new String[0]);
   private static final ClassName ANDROIDX_NONNULL_ANNOTATION = ClassName.get("androidx.annotation", "NonNull", new String[0]);
   private static final ClassName ANDROIDX_VISIBLE_FOR_TESTING = ClassName.get("androidx.annotation", "VisibleForTesting", new String[0]);
   private static final String APP_GLIDE_MODULE_QUALIFIED_NAME = "com.bumptech.glide.module.AppGlideModule";
   private static final String APP_GLIDE_MODULE_SIMPLE_NAME = "AppGlideModule";
   private static final String COMPILER_PACKAGE_NAME = GlideAnnotationProcessor.class.getPackage().getName();
   private static final String GLIDE_MODULE_PACKAGE_NAME = "com.bumptech.glide.module";
   private static final ClassName JETBRAINS_NOTNULL_ANNOTATION = ClassName.get("org.jetbrains.annotations", "NotNull", new String[0]);
   private static final String LIBRARY_GLIDE_MODULE_QUALIFIED_NAME = "com.bumptech.glide.module.LibraryGlideModule";
   private static final String LIBRARY_GLIDE_MODULE_SIMPLE_NAME = "LibraryGlideModule";
   private static final ClassName SUPPORT_CHECK_RESULT_ANNOTATION = ClassName.get("android.support.annotation", "CheckResult", new String[0]);
   private static final ClassName SUPPORT_NONNULL_ANNOTATION = ClassName.get("android.support.annotation", "NonNull", new String[0]);
   private static final ClassName SUPPORT_VISIBLE_FOR_TESTING = ClassName.get("android.support.annotation", "VisibleForTesting", new String[0]);
   private final TypeElement appGlideModuleType;
   private final TypeElement libraryGlideModuleType;
   private final ProcessingEnvironment processingEnv;
   private int round;

   ProcessorUtil(ProcessingEnvironment var1) {
      this.processingEnv = var1;
      this.appGlideModuleType = var1.getElementUtils().getTypeElement("com.bumptech.glide.module.AppGlideModule");
      this.libraryGlideModuleType = var1.getElementUtils().getTypeElement("com.bumptech.glide.module.LibraryGlideModule");
   }

   private static String applySmartParameterNameReplacements(String var0) {
      return var0.replace("[]", "s").replace("Class", "clazz").replace("Object", "o");
   }

   private static String computeParameterName(VariableElement var0, TypeName var1) {
      String var5 = var1.withoutAnnotations().toString();
      String var6;
      if (!var1.isPrimitive() && !var1.isBoxedPrimitive()) {
         var6 = var5;
         String var7;
         if (var5.contains("<")) {
            var6 = var5;
            if (var5.contains(">")) {
               var6 = var5.split("<")[0];
               String[] var12 = var5.split(">");
               var7 = var12[var12.length - 1];
               if (var12.length > 1) {
                  StringBuilder var13 = new StringBuilder();
                  var13.append(var6);
                  var13.append(var7);
                  var6 = var13.toString();
               }
            }
         }

         String[] var9 = var6.split("\\.");
         var6 = applySmartParameterNameReplacements(var9[var9.length - 1]);
         char[] var8 = var6.toCharArray();
         int var3 = var8.length;
         int var2 = 0;

         boolean var10;
         while(true) {
            if (var2 >= var3) {
               var10 = true;
               break;
            }

            if (Character.isLowerCase(var8[var2])) {
               var10 = false;
               break;
            }

            ++var2;
         }

         if (var10) {
            var6 = var6.toLowerCase();
         } else {
            var8 = var6.toCharArray();
            int var4 = var8.length;
            var2 = 0;

            for(var3 = 0; var2 < var4; ++var2) {
               if (Character.isUpperCase(var8[var2])) {
                  var3 = var2;
               }
            }

            var7 = var6.substring(var3, var6.length());
            StringBuilder var11 = new StringBuilder();
            var11.append(Character.toLowerCase(var7.charAt(0)));
            var11.append(var7.substring(1, var7.length()));
            var6 = var11.toString();
         }
      } else {
         var6 = getSmartPrimitiveParameterName(var0);
      }

      return var6;
   }

   private static List<ParameterSpec> dedupedParameters(List<ParameterSpec> var0) {
      HashSet var4 = new HashSet();
      Iterator var2 = var0.iterator();
      boolean var1 = false;

      while(var2.hasNext()) {
         String var3 = ((ParameterSpec)var2.next()).name;
         if (var4.contains(var3)) {
            var1 = true;
         } else {
            var4.add(var3);
         }
      }

      Object var7 = var0;
      if (var1) {
         var7 = new ArrayList();

         for(int var6 = 0; var6 < var0.size(); ++var6) {
            ParameterSpec var8 = (ParameterSpec)var0.get(var6);
            TypeName var9 = var8.type;
            StringBuilder var5 = new StringBuilder();
            var5.append(var8.name);
            var5.append(var6);
            ((List)var7).add(ParameterSpec.builder(var9, var5.toString(), new Modifier[0]).addModifiers(var8.modifiers).addAnnotations(var8.annotations).build());
         }
      }

      return (List)var7;
   }

   private ClassName findAnnotationClassName(ClassName var1, ClassName var2) {
      return this.processingEnv.getElementUtils().getTypeElement(var1.reflectionName()) != null ? var1 : var2;
   }

   static CodeBlock generateCastingSuperCall(TypeName var0, MethodSpec var1) {
      return CodeBlock.builder().add("return ($T) super.$N(", new Object[]{var0, var1.name}).add(FluentIterable.from(var1.parameters).transform(new Function<ParameterSpec, String>() {
         public String apply(ParameterSpec var1) {
            return var1.name;
         }
      }).join(Joiner.on(",")), new Object[0]).add(");\n", new Object[0]).build();
   }

   private CodeBlock generateSeeMethodJavadocInternal(TypeName var1, String var2, List<Object> var3) {
      StringBuilder var4 = new StringBuilder("@see $T#$L(");
      ArrayList var5 = new ArrayList();
      var5.add(var1);
      var5.add(var2);
      Iterator var6 = var3.iterator();

      while(var6.hasNext()) {
         Object var8 = var6.next();
         var4.append("$T, ");
         var5.add(var8);
      }

      StringBuilder var7 = var4;
      if (var5.size() > 2) {
         var7 = new StringBuilder(var4.substring(0, var4.length() - 2));
      }

      var7.append(")\n");
      return CodeBlock.of(var7.toString(), var5.toArray(new Object[0]));
   }

   private List<AnnotationSpec> getAnnotations(VariableElement var1) {
      ArrayList var2 = new ArrayList();
      Iterator var3 = var1.getAnnotationMirrors().iterator();

      while(var3.hasNext()) {
         var2.add(this.maybeConvertSupportLibraryAnnotation((AnnotationMirror)var3.next()));
      }

      return var2;
   }

   private static String getExcludedModuleClassFromAnnotationAttribute(Element var0, Object var1) {
      StringBuilder var8;
      if (!var1.getClass().getSimpleName().equals("UnresolvedClass")) {
         Method[] var4 = var1.getClass().getDeclaredMethods();
         StringBuilder var10;
         if (var4 != null && var4.length != 0) {
            int var3 = var4.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               Method var5 = var4[var2];
               if (var5.getName().equals("getValue")) {
                  try {
                     String var9 = var5.invoke(var1).toString();
                     return var9;
                  } catch (IllegalAccessException var6) {
                     var1 = var6;
                  } catch (InvocationTargetException var7) {
                     var1 = var7;
                  }

                  var10 = new StringBuilder();
                  var10.append("Failed to parse @Excludes for: ");
                  var10.append(var0);
                  throw new IllegalArgumentException(var10.toString(), (Throwable)var1);
               }
            }

            var8 = new StringBuilder();
            var8.append("Failed to parse @Excludes for: ");
            var8.append(var0);
            throw new IllegalArgumentException(var8.toString());
         } else {
            var10 = new StringBuilder();
            var10.append("Failed to parse @Excludes for: ");
            var10.append(var0);
            var10.append(", invalid exclude: ");
            var10.append(var1);
            throw new IllegalArgumentException(var10.toString());
         }
      } else {
         var8 = new StringBuilder();
         var8.append("Failed to parse @Excludes for: ");
         var8.append(var0);
         var8.append(", one or more excluded Modules could not be found at compile time. Ensure that allexcluded Modules are included in your classpath.");
         throw new IllegalArgumentException(var8.toString());
      }
   }

   private TypeName getJavadocSafeName(Element var1) {
      Types var3 = this.processingEnv.getTypeUtils();
      TypeMirror var2 = var1.asType();
      return (TypeName)(var3.asElement(var2) == null ? ClassName.get(var1.asType()) : ClassName.bestGuess(var3.asElement(var2).getSimpleName().toString()));
   }

   private ParameterSpec getParameter(VariableElement var1) {
      TypeName var2 = TypeName.get(var1.asType());
      return ParameterSpec.builder(var2, computeParameterName(var1, var2), new Modifier[0]).addModifiers(var1.getModifiers()).addAnnotations(this.getAnnotations(var1)).build();
   }

   private static String getSmartPrimitiveParameterName(VariableElement var0) {
      Iterator var1 = var0.getAnnotationMirrors().iterator();

      String var2;
      do {
         if (!var1.hasNext()) {
            return var0.getSimpleName().toString();
         }

         var2 = ((AnnotationMirror)var1.next()).getAnnotationType().toString().toUpperCase();
         if (var2.endsWith("RES")) {
            return "id";
         }
      } while(!var2.endsWith("RANGE"));

      return "value";
   }

   private boolean isReturnValueTypeMatching(ExecutableElement var1, TypeMirror var2) {
      return this.processingEnv.getTypeUtils().isAssignable(var1.getReturnType(), var2);
   }

   private AnnotationSpec maybeConvertSupportLibraryAnnotation(AnnotationMirror var1) {
      String var3 = var1.getAnnotationType().asElement().toString();
      ClassName var5 = this.visibleForTesting();
      ClassName var4 = ANDROIDX_VISIBLE_FOR_TESTING;
      boolean var2 = var5.equals(var4);
      ImmutableBiMap var7 = ImmutableBiMap.builder().put(SUPPORT_NONNULL_ANNOTATION, ANDROIDX_NONNULL_ANNOTATION).put(SUPPORT_CHECK_RESULT_ANNOTATION, ANDROIDX_CHECK_RESULT_ANNOTATION).put(SUPPORT_VISIBLE_FOR_TESTING, var4).build();
      ClassName var6;
      if (var2 && var3.startsWith("android.support.annotation")) {
         var6 = ClassName.get((TypeElement)var1.getAnnotationType().asElement());
      } else if (!var2 && var3.startsWith("androidx.annotation")) {
         var6 = ClassName.get((TypeElement)var1.getAnnotationType().asElement());
      } else {
         var6 = null;
      }

      return var6 != null && var7.containsKey(var6) ? AnnotationSpec.builder((ClassName)var7.get(var6)).build() : AnnotationSpec.get(var1);
   }

   static List<ClassName> nonNulls() {
      return ImmutableList.of(SUPPORT_NONNULL_ANNOTATION, JETBRAINS_NOTNULL_ANNOTATION, ANDROIDX_NONNULL_ANNOTATION);
   }

   ClassName checkResult() {
      return this.findAnnotationClassName(ANDROIDX_CHECK_RESULT_ANNOTATION, SUPPORT_CHECK_RESULT_ANNOTATION);
   }

   void debugLog(String var1) {
   }

   List<ExecutableElement> findAnnotatedElementsInClasses(Set<String> var1, Class<? extends Annotation> var2) {
      ArrayList var3 = new ArrayList();
      Iterator var6 = var1.iterator();

      while(var6.hasNext()) {
         String var4 = (String)var6.next();
         Iterator var7 = this.processingEnv.getElementUtils().getTypeElement(var4).getEnclosedElements().iterator();

         while(var7.hasNext()) {
            Element var5 = (Element)var7.next();
            if (var5.getAnnotation(var2) != null) {
               var3.add((ExecutableElement)var5);
            }
         }
      }

      return var3;
   }

   Set<String> findClassValuesFromAnnotationOnClassAsNames(Element var1, Class<? extends Annotation> var2) {
      String var4 = var2.getName();
      Iterator var5 = var1.getAnnotationMirrors().iterator();
      AnnotationValue var3 = null;

      do {
         AnnotationMirror var6;
         do {
            if (!var5.hasNext()) {
               if (var3 == null) {
                  return Collections.emptySet();
               }

               Object var8 = var3.getValue();
               if (!(var8 instanceof List)) {
                  return Collections.singleton(((Type.ClassType)var8).toString());
               }

               List var12 = (List)var8;
               HashSet var9 = new HashSet(var12.size());
               Iterator var13 = var12.iterator();

               while(var13.hasNext()) {
                  var9.add(getExcludedModuleClassFromAnnotationAttribute(var1, var13.next()));
               }

               return var9;
            }

            var6 = (AnnotationMirror)var5.next();
         } while(!var4.equals(var6.getAnnotationType().toString()));

         Set var10 = var6.getElementValues().entrySet();
         if (var10.size() != 1) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Expected single value, but found: ");
            var7.append(var10);
            throw new IllegalArgumentException(var7.toString());
         }

         var3 = (AnnotationValue)((Map.Entry)var10.iterator().next()).getValue();
      } while(var3 != null && !(var3 instanceof Attribute.UnresolvedClass));

      StringBuilder var11 = new StringBuilder();
      var11.append("Failed to find value for: ");
      var11.append(var2);
      var11.append(" from mirrors: ");
      var11.append(var1.getAnnotationMirrors());
      throw new IllegalArgumentException(var11.toString());
   }

   List<ExecutableElement> findInstanceMethodsReturning(TypeElement var1, TypeElement var2) {
      return FluentIterable.from(var1.getEnclosedElements()).filter(new FilterPublicMethods(this, var2, ProcessorUtil.MethodType.INSTANCE)).transform(new ToMethod()).toList();
   }

   List<ExecutableElement> findInstanceMethodsReturning(TypeElement var1, TypeMirror var2) {
      return FluentIterable.from(var1.getEnclosedElements()).filter(new FilterPublicMethods(this, var2, ProcessorUtil.MethodType.INSTANCE)).transform(new ToMethod()).toList();
   }

   List<ExecutableElement> findStaticMethods(TypeElement var1) {
      FluentIterable var2 = FluentIterable.from(var1.getEnclosedElements());
      TypeMirror var3 = (TypeMirror)null;
      return var2.filter(new FilterPublicMethods(this, (TypeMirror)null, ProcessorUtil.MethodType.STATIC)).transform(new ToMethod()).toList();
   }

   List<ExecutableElement> findStaticMethodsReturning(TypeElement var1, TypeElement var2) {
      return FluentIterable.from(var1.getEnclosedElements()).filter(new FilterPublicMethods(this, var2, ProcessorUtil.MethodType.STATIC)).transform(new ToMethod()).toList();
   }

   CodeBlock generateSeeMethodJavadoc(TypeName var1, MethodSpec var2) {
      return this.generateSeeMethodJavadocInternal(var1, var2.name, Lists.transform(var2.parameters, new Function<ParameterSpec, Object>(this) {
         final ProcessorUtil this$0;

         {
            this.this$0 = var1;
         }

         public Object apply(ParameterSpec var1) {
            return var1.type;
         }
      }));
   }

   CodeBlock generateSeeMethodJavadoc(TypeName var1, String var2, List<? extends VariableElement> var3) {
      return this.generateSeeMethodJavadocInternal(var1, var2, Lists.transform(var3, new Function<VariableElement, Object>(this) {
         final ProcessorUtil this$0;

         {
            this.this$0 = var1;
         }

         public Object apply(VariableElement var1) {
            return this.this$0.getJavadocSafeName(var1);
         }
      }));
   }

   CodeBlock generateSeeMethodJavadoc(ExecutableElement var1) {
      return this.generateSeeMethodJavadoc(this.getJavadocSafeName(var1.getEnclosingElement()), var1.getSimpleName().toString(), var1.getParameters());
   }

   List<TypeElement> getElementsFor(Class<? extends Annotation> var1, RoundEnvironment var2) {
      return ElementFilter.typesIn(var2.getElementsAnnotatedWith(var1));
   }

   int getOverrideType(ExecutableElement var1) {
      return ((GlideOption)var1.getAnnotation(GlideOption.class)).override();
   }

   List<ParameterSpec> getParameters(List<? extends VariableElement> var1) {
      ArrayList var2 = new ArrayList();
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         var2.add(this.getParameter((VariableElement)var3.next()));
      }

      return dedupedParameters(var2);
   }

   List<ParameterSpec> getParameters(ExecutableElement var1) {
      return this.getParameters(var1.getParameters());
   }

   void infoLog(String var1) {
      Messager var4 = this.processingEnv.getMessager();
      Diagnostic.Kind var2 = Kind.NOTE;
      StringBuilder var3 = new StringBuilder();
      var3.append("[");
      var3.append(this.round);
      var3.append("] ");
      var3.append(var1);
      var4.printMessage(var2, var3.toString());
   }

   boolean isAppGlideModule(TypeElement var1) {
      return this.processingEnv.getTypeUtils().isAssignable(var1.asType(), this.appGlideModuleType.asType());
   }

   boolean isExtension(TypeElement var1) {
      boolean var2;
      if (var1.getAnnotation(GlideExtension.class) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   boolean isLibraryGlideModule(TypeElement var1) {
      return this.processingEnv.getTypeUtils().isAssignable(var1.asType(), this.libraryGlideModuleType.asType());
   }

   boolean isReturnValueTypeMatching(ExecutableElement var1, TypeElement var2) {
      return this.isReturnValueTypeMatching(var1, var2.asType());
   }

   ClassName nonNull() {
      return this.findAnnotationClassName(ANDROIDX_NONNULL_ANNOTATION, SUPPORT_NONNULL_ANNOTATION);
   }

   MethodSpec.Builder overriding(ExecutableElement var1) {
      MethodSpec.Builder var3 = MethodSpec.methodBuilder(var1.getSimpleName().toString()).addAnnotation(Override.class);
      LinkedHashSet var4 = new LinkedHashSet(var1.getModifiers());
      var4.remove(Modifier.ABSTRACT);

      Modifier var2;
      try {
         var2 = Modifier.valueOf("DEFAULT");
      } catch (IllegalArgumentException var5) {
         var2 = null;
      }

      var4.remove(var2);
      MethodSpec.Builder var7 = var3.addModifiers(var4);

      Iterator var8;
      for(var8 = var1.getTypeParameters().iterator(); var8.hasNext(); var7 = var7.addTypeVariable(TypeVariableName.get((TypeVariable)((TypeParameterElement)var8.next()).asType()))) {
      }

      var7 = var7.returns(TypeName.get(var1.getReturnType())).addParameters(this.getParameters(var1)).varargs(var1.isVarArgs());
      var8 = var1.getThrownTypes().iterator();

      MethodSpec.Builder var6;
      for(var6 = var7; var8.hasNext(); var6 = var6.addException(TypeName.get((TypeMirror)var8.next()))) {
      }

      return var6;
   }

   void process() {
      ++this.round;
   }

   ClassName visibleForTesting() {
      return this.findAnnotationClassName(ANDROIDX_VISIBLE_FOR_TESTING, SUPPORT_VISIBLE_FOR_TESTING);
   }

   void writeClass(String var1, TypeSpec var2) {
      try {
         StringBuilder var3 = new StringBuilder();
         var3.append("Writing class:\n");
         var3.append(var2);
         this.debugLog(var3.toString());
         JavaFile.builder(var1, var2).skipJavaLangImports(true).build().writeTo(this.processingEnv.getFiler());
      } catch (Throwable var5) {
         throw new RuntimeException(var5);
      }
   }

   void writeIndexer(TypeSpec var1) {
      this.writeClass(COMPILER_PACKAGE_NAME, var1);
   }

   private final class FilterPublicMethods implements Predicate<Element> {
      private final MethodType methodType;
      @Nullable
      private final TypeMirror returnType;
      final ProcessorUtil this$0;

      FilterPublicMethods(@Nullable ProcessorUtil var1, TypeElement var2, MethodType var3) {
         TypeMirror var4;
         if (var2 != null) {
            var4 = var2.asType();
         } else {
            var4 = null;
         }

         this(var1, var4, var3);
      }

      FilterPublicMethods(@Nullable ProcessorUtil var1, TypeMirror var2, MethodType var3) {
         this.this$0 = var1;
         this.returnType = var2;
         this.methodType = var3;
      }

      public boolean apply(@Nullable Element var1) {
         boolean var3 = false;
         boolean var2 = var3;
         if (var1 != null) {
            var2 = var3;
            if (var1.getKind() == ElementKind.METHOD) {
               if (!var1.getModifiers().contains(Modifier.PUBLIC)) {
                  var2 = var3;
               } else {
                  var2 = var1.getModifiers().contains(Modifier.STATIC);
                  if (this.methodType == ProcessorUtil.MethodType.STATIC && !var2) {
                     return false;
                  }

                  if (this.methodType == ProcessorUtil.MethodType.INSTANCE && var2) {
                     return false;
                  }

                  ExecutableElement var5 = (ExecutableElement)var1;
                  TypeMirror var4 = this.returnType;
                  if (var4 != null) {
                     var2 = var3;
                     if (!this.this$0.isReturnValueTypeMatching(var5, var4)) {
                        return var2;
                     }
                  }

                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   private static enum MethodType {
      private static final MethodType[] $VALUES;
      INSTANCE,
      STATIC;

      static {
         MethodType var0 = new MethodType("STATIC", 0);
         STATIC = var0;
         MethodType var1 = new MethodType("INSTANCE", 1);
         INSTANCE = var1;
         $VALUES = new MethodType[]{var0, var1};
      }
   }

   private static final class ToMethod implements Function<Element, ExecutableElement> {
      private ToMethod() {
      }

      // $FF: synthetic method
      ToMethod(Object var1) {
         this();
      }

      @Nullable
      public ExecutableElement apply(@Nullable Element var1) {
         return (ExecutableElement)var1;
      }
   }
}
