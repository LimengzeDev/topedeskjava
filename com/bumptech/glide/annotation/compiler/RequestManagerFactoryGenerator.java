package com.bumptech.glide.annotation.compiler;

import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.MethodSpec;
import com.squareup.javapoet.ParameterSpec;
import com.squareup.javapoet.TypeSpec;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.util.Elements;

final class RequestManagerFactoryGenerator {
   private static final ClassName CONTEXT_CLASS_NAME = ClassName.get("android.content", "Context", new String[0]);
   static final String GENERATED_REQUEST_MANAGER_FACTORY_PACKAGE_NAME = "com.bumptech.glide";
   static final String GENERATED_REQUEST_MANAGER_FACTORY_SIMPLE_NAME = "GeneratedRequestManagerFactory";
   private static final String GLIDE_QUALIFIED_NAME = "com.bumptech.glide.Glide";
   private static final String LIFECYCLE_QUALIFIED_NAME = "com.bumptech.glide.manager.Lifecycle";
   private static final String REQUEST_MANAGER_FACTORY_QUALIFIED_NAME = "com.bumptech.glide.manager.RequestManagerRetriever.RequestManagerFactory";
   private static final String REQUEST_MANAGER_QUALIFIED_NAME = "com.bumptech.glide.RequestManager";
   private static final String REQUEST_MANAGER_TREE_NODE_QUALIFIED_NAME = "com.bumptech.glide.manager.RequestManagerTreeNode";
   private final TypeElement glideType;
   private final TypeElement lifecycleType;
   private final ProcessorUtil processorUtil;
   private final ClassName requestManagerClassName;
   private final TypeElement requestManagerFactoryInterface;
   private final TypeElement requestManagerTreeNodeType;

   RequestManagerFactoryGenerator(ProcessingEnvironment var1, ProcessorUtil var2) {
      this.processorUtil = var2;
      Elements var3 = var1.getElementUtils();
      this.glideType = var3.getTypeElement("com.bumptech.glide.Glide");
      this.lifecycleType = var3.getTypeElement("com.bumptech.glide.manager.Lifecycle");
      this.requestManagerTreeNodeType = var3.getTypeElement("com.bumptech.glide.manager.RequestManagerTreeNode");
      this.requestManagerFactoryInterface = var3.getTypeElement("com.bumptech.glide.manager.RequestManagerRetriever.RequestManagerFactory");
      this.requestManagerClassName = ClassName.get(var3.getTypeElement("com.bumptech.glide.RequestManager"));
   }

   TypeSpec generate(String var1, TypeSpec var2) {
      return TypeSpec.classBuilder("GeneratedRequestManagerFactory").addModifiers(new Modifier[]{Modifier.FINAL}).addSuperinterface(ClassName.get(this.requestManagerFactoryInterface)).addJavadoc("Generated code, do not modify\n", new Object[0]).addMethod(MethodSpec.methodBuilder("build").addModifiers(new Modifier[]{Modifier.PUBLIC}).addAnnotation(Override.class).addAnnotation(this.processorUtil.nonNull()).returns(this.requestManagerClassName).addParameter(ParameterSpec.builder(ClassName.get(this.glideType), "glide", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(ClassName.get(this.lifecycleType), "lifecycle", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(ClassName.get(this.requestManagerTreeNodeType), "treeNode", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(CONTEXT_CLASS_NAME, "context", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addStatement("return new $T(glide, lifecycle, treeNode, context)", new Object[]{ClassName.get(var1, var2.name, new String[0])}).build()).build();
   }
}
