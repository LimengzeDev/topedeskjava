package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.annotation.Excludes;
import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.MethodSpec;
import com.squareup.javapoet.ParameterSpec;
import com.squareup.javapoet.ParameterizedTypeName;
import com.squareup.javapoet.TypeName;
import com.squareup.javapoet.TypeSpec;
import com.squareup.javapoet.WildcardTypeName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.Element;
import javax.lang.model.element.ElementKind;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.VariableElement;
import javax.lang.model.type.TypeMirror;

final class AppModuleGenerator {
   private static final String GENERATED_APP_MODULE_IMPL_SIMPLE_NAME = "GeneratedAppGlideModuleImpl";
   static final String GENERATED_ROOT_MODULE_PACKAGE_NAME = "com.bumptech.glide";
   private static final String GENERATED_ROOT_MODULE_SIMPLE_NAME = "GeneratedAppGlideModule";
   private static final String GLIDE_LOG_TAG = "Glide";
   private final ProcessingEnvironment processingEnv;
   private final ProcessorUtil processorUtil;

   AppModuleGenerator(ProcessingEnvironment var1, ProcessorUtil var2) {
      this.processingEnv = var1;
      this.processorUtil = var2;
   }

   private boolean doesAppGlideModuleConstructorAcceptContext(ClassName var1) {
      Iterator var2 = this.processingEnv.getElementUtils().getTypeElement(var1.reflectionName()).getEnclosedElements().iterator();

      Element var3;
      do {
         if (!var2.hasNext()) {
            return false;
         }

         var3 = (Element)var2.next();
      } while(var3.getKind() != ElementKind.CONSTRUCTOR);

      List var5 = ((ExecutableElement)var3).getParameters();
      if (var5.isEmpty()) {
         return false;
      } else {
         StringBuilder var6;
         if (var5.size() <= 1) {
            TypeMirror var4 = ((VariableElement)var5.get(0)).asType();
            TypeMirror var7 = this.processingEnv.getElementUtils().getTypeElement("android.content.Context").asType();
            if (this.processingEnv.getTypeUtils().isSameType(var4, var7)) {
               return true;
            } else {
               var6 = new StringBuilder();
               var6.append("Unrecognized type: ");
               var6.append(var4);
               throw new IllegalStateException(var6.toString());
            }
         } else {
            var6 = new StringBuilder();
            var6.append("Constructor for ");
            var6.append(var1);
            var6.append(" accepts too many parameters, it should accept no parameters, or a single Context");
            throw new IllegalStateException(var6.toString());
         }
      }
   }

   private MethodSpec generateConstructor(ClassName var1, Collection<String> var2, Collection<String> var3) {
      MethodSpec.Builder var4 = MethodSpec.constructorBuilder().addModifiers(new Modifier[]{Modifier.PUBLIC}).addParameter(ParameterSpec.builder(ClassName.get("android.content", "Context", new String[0]), "context", new Modifier[0]).build());
      if (this.doesAppGlideModuleConstructorAcceptContext(var1)) {
         var4.addStatement("appGlideModule = new $T(context)", new Object[]{var1});
      } else {
         var4.addStatement("appGlideModule = new $T()", new Object[]{var1});
      }

      ClassName var5 = ClassName.get("android.util", "Log", new String[0]);
      var4.beginControlFlow("if ($T.isLoggable($S, $T.DEBUG))", new Object[]{var5, "Glide", var5});
      StringBuilder var6 = new StringBuilder();
      var6.append("Discovered AppGlideModule from annotation: ");
      var6.append(var1);
      var4.addStatement("$T.d($S, $S)", new Object[]{var5, "Glide", var6.toString()});
      Iterator var8 = var2.iterator();

      while(var8.hasNext()) {
         String var7 = (String)var8.next();
         if (var3.contains(var7)) {
            var6 = new StringBuilder();
            var6.append("AppGlideModule excludes LibraryGlideModule from annotation: ");
            var6.append(var7);
            var4.addStatement("$T.d($S, $S)", new Object[]{var5, "Glide", var6.toString()});
         } else {
            var6 = new StringBuilder();
            var6.append("Discovered LibraryGlideModule from annotation: ");
            var6.append(var7);
            var4.addStatement("$T.d($S, $S)", new Object[]{var5, "Glide", var6.toString()});
         }
      }

      var4.endControlFlow();
      return var4.build();
   }

   private MethodSpec generateGetExcludedModuleClasses(Collection<String> var1) {
      WildcardTypeName var2 = WildcardTypeName.subtypeOf(Object.class);
      ParameterizedTypeName var3 = ParameterizedTypeName.get(ClassName.get(Class.class), new TypeName[]{var2});
      ParameterizedTypeName var6 = ParameterizedTypeName.get(ClassName.get(Set.class), new TypeName[]{var3});
      ParameterizedTypeName var4 = ParameterizedTypeName.get(ClassName.get(HashSet.class), new TypeName[]{var3});
      MethodSpec.Builder var7 = MethodSpec.methodBuilder("getExcludedModuleClasses").addModifiers(new Modifier[]{Modifier.PUBLIC}).addAnnotation(Override.class).addAnnotation(this.processorUtil.nonNull()).returns(var6);
      if (var1.isEmpty()) {
         var7.addStatement("return $T.emptySet()", new Object[]{Collections.class});
      } else {
         var7.addStatement("$T excludedClasses = new $T()", new Object[]{var6, var4});
         Iterator var5 = var1.iterator();

         while(var5.hasNext()) {
            var7.addStatement("excludedClasses.add($L.class)", new Object[]{(String)var5.next()});
         }

         var7.addStatement("return excludedClasses", new Object[0]);
      }

      return var7.build();
   }

   private MethodSpec generateRegisterComponents(Collection<String> var1, Collection<String> var2) {
      MethodSpec.Builder var3 = MethodSpec.methodBuilder("registerComponents").addModifiers(new Modifier[]{Modifier.PUBLIC}).addAnnotation(Override.class).addParameter(ParameterSpec.builder(ClassName.get("android.content", "Context", new String[0]), "context", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(ClassName.get("com.bumptech.glide", "Glide", new String[0]), "glide", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(ClassName.get("com.bumptech.glide", "Registry", new String[0]), "registry", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build());
      Iterator var5 = var1.iterator();

      while(var5.hasNext()) {
         String var4 = (String)var5.next();
         if (!var2.contains(var4)) {
            var3.addStatement("new $T().registerComponents(context, glide, registry)", new Object[]{ClassName.bestGuess(var4)});
         }
      }

      var3.addStatement("appGlideModule.registerComponents(context, glide, registry)", new Object[0]);
      return var3.build();
   }

   private List<String> getExcludedGlideModuleClassNames(TypeElement var1) {
      ArrayList var2 = new ArrayList(this.processorUtil.findClassValuesFromAnnotationOnClassAsNames(var1, Excludes.class));
      Collections.sort(var2);
      return var2;
   }

   TypeSpec generate(TypeElement var1, Set<String> var2) {
      ClassName var3 = ClassName.get(var1);
      List var5 = this.getExcludedGlideModuleClassNames(var1);
      ArrayList var4 = new ArrayList(var2);
      Collections.sort(var4);
      MethodSpec var9 = this.generateConstructor(var3, var4, var5);
      MethodSpec var11 = this.generateRegisterComponents(var4, var5);
      MethodSpec var12 = this.generateGetExcludedModuleClasses(var5);
      MethodSpec var6 = MethodSpec.methodBuilder("applyOptions").addModifiers(new Modifier[]{Modifier.PUBLIC}).addAnnotation(Override.class).addParameter(ParameterSpec.builder(ClassName.get("android.content", "Context", new String[0]), "context", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(ClassName.get("com.bumptech.glide", "GlideBuilder", new String[0]), "builder", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addStatement("appGlideModule.applyOptions(context, builder)", new Object[]{var1}).build();
      MethodSpec var7 = MethodSpec.methodBuilder("isManifestParsingEnabled").addModifiers(new Modifier[]{Modifier.PUBLIC}).addAnnotation(Override.class).returns(Boolean.TYPE).addStatement("return appGlideModule.isManifestParsingEnabled()", new Object[]{var1}).build();
      TypeSpec.Builder var8 = TypeSpec.classBuilder("GeneratedAppGlideModuleImpl").addModifiers(new Modifier[]{Modifier.FINAL}).addAnnotation(AnnotationSpec.builder(SuppressWarnings.class).addMember("value", "$S", new Object[]{"deprecation"}).build()).superclass(ClassName.get("com.bumptech.glide", "GeneratedAppGlideModule", new String[0])).addField(var3, "appGlideModule", new Modifier[]{Modifier.PRIVATE, Modifier.FINAL}).addMethod(var9).addMethod(var6).addMethod(var11).addMethod(var7).addMethod(var12);
      ClassName var10 = ClassName.get("com.bumptech.glide", "GeneratedRequestManagerFactory", new String[0]);
      var8.addMethod(MethodSpec.methodBuilder("getRequestManagerFactory").addAnnotation(Override.class).addAnnotation(this.processorUtil.nonNull()).returns(var10).addStatement("return new $T()", new Object[]{var10}).build());
      return var8.build();
   }
}
