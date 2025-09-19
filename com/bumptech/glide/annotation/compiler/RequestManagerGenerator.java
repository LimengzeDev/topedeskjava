package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.annotation.GlideExtension;
import com.bumptech.glide.annotation.GlideType;
import com.google.common.base.Function;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.Lists;
import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.MethodSpec;
import com.squareup.javapoet.ParameterSpec;
import com.squareup.javapoet.ParameterizedTypeName;
import com.squareup.javapoet.TypeName;
import com.squareup.javapoet.TypeSpec;
import com.squareup.javapoet.TypeVariableName;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.AnnotationMirror;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.type.DeclaredType;
import javax.lang.model.type.TypeKind;
import javax.lang.model.type.TypeMirror;
import javax.lang.model.util.Elements;

final class RequestManagerGenerator {
   private static final ClassName CONTEXT_CLASS_NAME = ClassName.get("android.content", "Context", new String[0]);
   private static final String GENERATED_REQUEST_MANAGER_SIMPLE_NAME = "GlideRequests";
   private static final String GLIDE_QUALIFIED_NAME = "com.bumptech.glide.Glide";
   private static final String LIFECYCLE_QUALIFIED_NAME = "com.bumptech.glide.manager.Lifecycle";
   private static final String REQUEST_MANAGER_QUALIFIED_NAME = "com.bumptech.glide.RequestManager";
   private static final String REQUEST_MANAGER_TREE_NODE_QUALIFIED_NAME = "com.bumptech.glide.manager.RequestManagerTreeNode";
   private ClassName generatedRequestBuilderClassName;
   private final TypeElement glideType;
   private final TypeElement lifecycleType;
   private ProcessingEnvironment processingEnv;
   private final ProcessorUtil processorUtil;
   private final TypeElement requestBuilderType;
   private final ClassName requestManagerClassName;
   private final TypeElement requestManagerTreeNodeType;
   private final TypeElement requestManagerType;

   RequestManagerGenerator(ProcessingEnvironment var1, ProcessorUtil var2) {
      this.processingEnv = var1;
      this.processorUtil = var2;
      Elements var3 = var1.getElementUtils();
      TypeElement var4 = var3.getTypeElement("com.bumptech.glide.RequestManager");
      this.requestManagerType = var4;
      this.requestManagerClassName = ClassName.get(var4);
      this.lifecycleType = var3.getTypeElement("com.bumptech.glide.manager.Lifecycle");
      this.requestManagerTreeNodeType = var3.getTypeElement("com.bumptech.glide.manager.RequestManagerTreeNode");
      this.requestBuilderType = var3.getTypeElement("com.bumptech.glide.RequestBuilder");
      this.glideType = var3.getTypeElement("com.bumptech.glide.Glide");
   }

   private MethodSpec generateAdditionalRequestManagerMethod(ExecutableElement var1) {
      return var1.getReturnType().getKind() == TypeKind.VOID ? this.generateAdditionalRequestManagerMethodLegacy(var1) : this.generateAdditionalRequestManagerMethodNew(var1);
   }

   private MethodSpec generateAdditionalRequestManagerMethodLegacy(ExecutableElement var1) {
      ClassName var3 = ClassName.bestGuess((String)this.processorUtil.findClassValuesFromAnnotationOnClassAsNames(var1, GlideType.class).iterator().next());
      ParameterizedTypeName var2 = ParameterizedTypeName.get(this.generatedRequestBuilderClassName, new TypeName[]{var3});
      return MethodSpec.methodBuilder(var1.getSimpleName().toString()).addModifiers(new Modifier[]{Modifier.PUBLIC}).returns(var2).addJavadoc(this.processorUtil.generateSeeMethodJavadoc(var1)).addAnnotation(this.processorUtil.nonNull()).addAnnotation(this.processorUtil.checkResult()).addStatement("$T requestBuilder = this.as($T.class)", new Object[]{var2, var3}).addStatement("$T.$N(requestBuilder)", new Object[]{var1.getEnclosingElement(), var1.getSimpleName()}).addStatement("return requestBuilder", new Object[0]).build();
   }

   private MethodSpec generateAdditionalRequestManagerMethodNew(ExecutableElement var1) {
      ClassName var2 = ClassName.bestGuess((String)this.processorUtil.findClassValuesFromAnnotationOnClassAsNames(var1, GlideType.class).iterator().next());
      ParameterizedTypeName var3 = ParameterizedTypeName.get(this.generatedRequestBuilderClassName, new TypeName[]{var2});
      return MethodSpec.methodBuilder(var1.getSimpleName().toString()).addModifiers(new Modifier[]{Modifier.PUBLIC}).returns(var3).addJavadoc(this.processorUtil.generateSeeMethodJavadoc(var1)).addAnnotation(this.processorUtil.nonNull()).addAnnotation(this.processorUtil.checkResult()).addStatement("return ($T) $T.$N(this.as($T.class))", new Object[]{var3, var1.getEnclosingElement(), var1.getSimpleName(), var2}).build();
   }

   private MethodSpec generateAsMethod(String var1, TypeSpec var2) {
      TypeVariableName var4 = TypeVariableName.get("ResourceType");
      ParameterizedTypeName var3 = ParameterizedTypeName.get(ClassName.get(Class.class), new TypeName[]{var4});
      ParameterizedTypeName var5 = ParameterizedTypeName.get(ClassName.get(var1, var2.name, new String[0]), new TypeName[]{var4});
      return MethodSpec.methodBuilder("as").addModifiers(new Modifier[]{Modifier.PUBLIC}).addAnnotation(Override.class).addAnnotation(this.processorUtil.checkResult()).addAnnotation(this.processorUtil.nonNull()).addTypeVariable(TypeVariableName.get("ResourceType")).returns(var5).addParameter(var3.annotated(new AnnotationSpec[]{AnnotationSpec.builder(this.processorUtil.nonNull()).build()}), "resourceClass", new Modifier[0]).addStatement("return new $T<>(glide, this, resourceClass, context)", new Object[]{this.generatedRequestBuilderClassName}).build();
   }

   private MethodSpec generateCallSuperConstructor() {
      return MethodSpec.constructorBuilder().addModifiers(new Modifier[]{Modifier.PUBLIC}).addParameter(ParameterSpec.builder(ClassName.get(this.glideType), "glide", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(ClassName.get(this.lifecycleType), "lifecycle", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(ClassName.get(this.requestManagerTreeNodeType), "treeNode", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(CONTEXT_CLASS_NAME, "context", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addStatement("super(glide, lifecycle, treeNode, context)", new Object[0]).build();
   }

   private List<MethodSpec> generateExtensionRequestManagerMethods(Set<String> var1) {
      return Lists.transform(this.processorUtil.findAnnotatedElementsInClasses(var1, GlideType.class), new Function<ExecutableElement, MethodSpec>(this) {
         final RequestManagerGenerator this$0;

         {
            this.this$0 = var1;
         }

         public MethodSpec apply(ExecutableElement var1) {
            return this.this$0.generateAdditionalRequestManagerMethod(var1);
         }
      });
   }

   @Nullable
   private MethodSpec generateOverrideSetRequestOptions(String var1, @Nullable TypeSpec var2) {
      if (var2 == null) {
         return null;
      } else {
         TypeElement var3 = this.processingEnv.getElementUtils().getTypeElement("com.bumptech.glide.request.RequestOptions");
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append(".");
         var4.append(var2.name);
         var1 = var4.toString();
         return MethodSpec.methodBuilder("setRequestOptions").addAnnotation(Override.class).addModifiers(new Modifier[]{Modifier.PROTECTED}).addParameter(ParameterSpec.builder(ClassName.get(var3), "toSet", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).beginControlFlow("if ($N instanceof $L)", new Object[]{"toSet", var1}).addStatement("super.$N($N)", new Object[]{"setRequestOptions", "toSet"}).nextControlFlow("else", new Object[0]).addStatement("super.setRequestOptions(new $L().apply($N))", new Object[]{var1, "toSet"}).endControlFlow().build();
      }
   }

   private MethodSpec generateRequestManagerRequestBuilderMethodOverride(ExecutableElement var1) {
      TypeMirror var2 = (TypeMirror)((DeclaredType)var1.getReturnType()).getTypeArguments().get(0);
      ParameterizedTypeName var3 = ParameterizedTypeName.get(this.generatedRequestBuilderClassName, new TypeName[]{ClassName.get(var2)});
      MethodSpec.Builder var5 = this.processorUtil.overriding(var1).returns(var3);
      var5.addCode(ProcessorUtil.generateCastingSuperCall(var3, var5.build()));
      Iterator var4 = var1.getAnnotationMirrors().iterator();

      while(var4.hasNext()) {
         var5.addAnnotation(AnnotationSpec.get((AnnotationMirror)var4.next()));
      }

      return var5.build();
   }

   private List<MethodSpec> generateRequestManagerRequestBuilderMethodOverrides() {
      TypeMirror var1 = this.processingEnv.getTypeUtils().erasure(this.requestBuilderType.asType());
      return FluentIterable.from(this.processorUtil.findInstanceMethodsReturning(this.requestManagerType, var1)).filter(new Predicate<ExecutableElement>(this) {
         final RequestManagerGenerator this$0;

         {
            this.this$0 = var1;
         }

         public boolean apply(ExecutableElement var1) {
            return var1.getSimpleName().toString().equals("as") ^ true;
         }
      }).transform(new Function<ExecutableElement, MethodSpec>(this) {
         final RequestManagerGenerator this$0;

         {
            this.this$0 = var1;
         }

         public MethodSpec apply(ExecutableElement var1) {
            return this.this$0.generateRequestManagerRequestBuilderMethodOverride(var1);
         }
      }).toList();
   }

   private MethodSpec generateRequestManagerRequestManagerMethodOverride(String var1, ExecutableElement var2) {
      ClassName var3 = ClassName.get(var1, "GlideRequests", new String[0]);
      MethodSpec.Builder var4 = this.processorUtil.overriding(var2).addAnnotation(this.processorUtil.nonNull()).returns(var3);
      return var4.addCode(ProcessorUtil.generateCastingSuperCall(var3, var4.build())).build();
   }

   private List<MethodSpec> generateRequestManagerRequestManagerMethodOverrides(String var1) {
      ProcessorUtil var2 = this.processorUtil;
      TypeElement var3 = this.requestManagerType;
      return FluentIterable.from(var2.findInstanceMethodsReturning(var3, var3)).transform(new Function<ExecutableElement, MethodSpec>(this, var1) {
         final RequestManagerGenerator this$0;
         final String val$generatedPackageName;

         {
            this.this$0 = var1;
            this.val$generatedPackageName = var2;
         }

         public MethodSpec apply(@Nullable ExecutableElement var1) {
            return this.this$0.generateRequestManagerRequestManagerMethodOverride(this.val$generatedPackageName, var1);
         }
      }).toList();
   }

   TypeSpec generate(String var1, @Nullable TypeSpec var2, TypeSpec var3, Set<String> var4) {
      this.generatedRequestBuilderClassName = ClassName.get(var1, var3.name, new String[0]);
      return TypeSpec.classBuilder("GlideRequests").superclass(this.requestManagerClassName).addJavadoc("Includes all additions from methods in {@link $T}s\nannotated with {@link $T}\n\n<p>Generated code, do not modify\n", new Object[]{GlideExtension.class, GlideType.class}).addAnnotation(AnnotationSpec.builder(SuppressWarnings.class).addMember("value", "$S", new Object[]{"deprecation"}).build()).addModifiers(new Modifier[]{Modifier.PUBLIC}).addMethod(this.generateAsMethod(var1, var3)).addMethod(this.generateCallSuperConstructor()).addMethods(this.generateExtensionRequestManagerMethods(var4)).addMethods(this.generateRequestManagerRequestManagerMethodOverrides(var1)).addMethods(this.generateRequestManagerRequestBuilderMethodOverrides()).addMethods(FluentIterable.from(Collections.singletonList(this.generateOverrideSetRequestOptions(var1, var2))).filter(Predicates.notNull())).build();
   }
}
