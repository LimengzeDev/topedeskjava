package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.annotation.GlideExtension;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.Lists;
import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.MethodSpec;
import com.squareup.javapoet.ParameterSpec;
import com.squareup.javapoet.TypeSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.util.Elements;

final class GlideGenerator {
   private static final String GLIDE_QUALIFIED_NAME = "com.bumptech.glide.Glide";
   private static final String REQUEST_MANAGER_QUALIFIED_NAME = "com.bumptech.glide.RequestManager";
   private static final String SUPPRESS_LINT_CLASS_NAME = "SuppressLint";
   private static final String SUPPRESS_LINT_PACKAGE_NAME = "android.annotation";
   private final TypeElement glideType;
   private final ProcessingEnvironment processingEnv;
   private final ProcessorUtil processorUtil;
   private final TypeElement requestManagerType;

   GlideGenerator(ProcessingEnvironment var1, ProcessorUtil var2) {
      this.processingEnv = var1;
      this.processorUtil = var2;
      Elements var3 = var1.getElementUtils();
      this.requestManagerType = var3.getTypeElement("com.bumptech.glide.RequestManager");
      this.glideType = var3.getTypeElement("com.bumptech.glide.Glide");
   }

   private MethodSpec.Builder addReturnAnnotations(MethodSpec.Builder var1, ExecutableElement var2) {
      String var3 = this.processingEnv.getElementUtils().getTypeElement(this.processorUtil.visibleForTesting().reflectionName()).toString();
      Iterator var4 = var2.getAnnotationMirrors().iterator();

      while(var4.hasNext()) {
         AnnotationMirror var5 = (AnnotationMirror)var4.next();
         var1.addAnnotation(AnnotationSpec.get(var5));
         if (var5.getAnnotationType().toString().equals(var3)) {
            var1.addAnnotation(AnnotationSpec.builder(ClassName.get("android.annotation", "SuppressLint", new String[0])).addMember("value", "$S", new Object[]{"VisibleForTests"}).build());
         }
      }

      return var1;
   }

   private List<ExecutableElement> discoverGlideMethodsToOverride() {
      return this.processorUtil.findStaticMethods(this.glideType);
   }

   private List<MethodSpec> generateOverridesForGlideMethods(String var1, TypeSpec var2) {
      return Lists.transform(this.discoverGlideMethodsToOverride(), new Function<ExecutableElement, MethodSpec>(this, var1, var2) {
         final GlideGenerator this$0;
         final String val$generatedCodePackageName;
         final TypeSpec val$generatedRequestManager;

         {
            this.this$0 = var1;
            this.val$generatedCodePackageName = var2;
            this.val$generatedRequestManager = var3;
         }

         public MethodSpec apply(ExecutableElement var1) {
            return this.this$0.isGlideWithMethod(var1) ? this.this$0.overrideGlideWithMethod(this.val$generatedCodePackageName, this.val$generatedRequestManager, var1) : this.this$0.overrideGlideStaticMethod(var1);
         }
      });
   }

   private boolean isGlideWithMethod(ExecutableElement var1) {
      return this.processorUtil.isReturnValueTypeMatching(var1, this.requestManagerType);
   }

   private MethodSpec overrideGlideStaticMethod(ExecutableElement var1) {
      List var5 = this.processorUtil.getParameters(var1);
      TypeElement var3 = (TypeElement)this.processingEnv.getTypeUtils().asElement(var1.getReturnType());
      MethodSpec.Builder var6 = MethodSpec.methodBuilder(var1.getSimpleName().toString());
      Modifier var7 = Modifier.PUBLIC;
      Modifier var4 = Modifier.STATIC;
      boolean var2 = true;
      MethodSpec.Builder var11 = var6.addModifiers(new Modifier[]{var7, var4}).addJavadoc(this.processorUtil.generateSeeMethodJavadoc(var1)).addParameters(var5);
      this.addReturnAnnotations(var11, var1);
      if (var3 == null) {
         var2 = false;
      }

      if (var2) {
         var11.returns(ClassName.get(var3));
      }

      String var10;
      if (var2) {
         var10 = "return ";
      } else {
         var10 = "";
      }

      StringBuilder var12 = new StringBuilder(var10);
      var12.append("$T.$N(");
      ArrayList var14 = new ArrayList();
      var14.add(ClassName.get(this.glideType));
      var14.add(var1.getSimpleName());
      StringBuilder var8 = var12;
      if (!var5.isEmpty()) {
         Iterator var9 = var5.iterator();

         while(var9.hasNext()) {
            ParameterSpec var13 = (ParameterSpec)var9.next();
            var12.append("$L, ");
            var14.add(var13.name);
         }

         var8 = new StringBuilder(var12.substring(0, var12.length() - 2));
      }

      var8.append(")");
      var11.addStatement(var8.toString(), var14.toArray(new Object[0]));
      return var11.build();
   }

   private MethodSpec overrideGlideWithMethod(String var1, TypeSpec var2, ExecutableElement var3) {
      ClassName var5 = ClassName.get(var1, var2.name, new String[0]);
      List var6 = this.processorUtil.getParameters(var3);
      boolean var4;
      if (var6.size() == 1) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "Expected size of 1, but got %s", var3);
      ParameterSpec var7 = (ParameterSpec)var6.iterator().next();
      return this.addReturnAnnotations(MethodSpec.methodBuilder(var3.getSimpleName().toString()).addModifiers(new Modifier[]{Modifier.PUBLIC, Modifier.STATIC}).addJavadoc(this.processorUtil.generateSeeMethodJavadoc(var3)).addParameters(var6).returns(var5).addStatement("return ($T) $T.$N($L)", new Object[]{var5, this.glideType, var3.getSimpleName().toString(), var7.name}), var3).build();
   }

   TypeSpec generate(String var1, String var2, TypeSpec var3) {
      return TypeSpec.classBuilder(var2).addJavadoc("The entry point for interacting with Glide for Applications\n\n<p>Includes all generated APIs from all\n{@link $T}s in source and dependent libraries.\n\n<p>This class is generated and should not be modified\n@see $T\n", new Object[]{GlideExtension.class, this.glideType}).addModifiers(new Modifier[]{Modifier.PUBLIC, Modifier.FINAL}).addMethod(MethodSpec.constructorBuilder().addModifiers(new Modifier[]{Modifier.PRIVATE}).build()).addMethods(this.generateOverridesForGlideMethods(var1, var3)).build();
   }
}
