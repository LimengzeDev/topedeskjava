package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.annotation.GlideExtension;
import com.bumptech.glide.annotation.GlideOption;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Predicate;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.CodeBlock;
import com.squareup.javapoet.MethodSpec;
import com.squareup.javapoet.ParameterSpec;
import com.squareup.javapoet.ParameterizedTypeName;
import com.squareup.javapoet.TypeName;
import com.squareup.javapoet.TypeSpec;
import com.squareup.javapoet.TypeVariableName;
import com.squareup.javapoet.WildcardTypeName;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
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
import javax.lang.model.type.TypeMirror;

final class RequestBuilderGenerator {
   private static final ImmutableSet<String> EXCLUDED_METHODS_FROM_BASE_REQUEST_OPTIONS = ImmutableSet.of("clone", "apply");
   private static final String GENERATED_REQUEST_BUILDER_SIMPLE_NAME = "GlideRequest";
   private static final String REQUEST_BUILDER_PACKAGE_NAME = "com.bumptech.glide";
   static final String REQUEST_BUILDER_QUALIFIED_NAME = "com.bumptech.glide.RequestBuilder";
   private static final String REQUEST_BUILDER_SIMPLE_NAME = "RequestBuilder";
   private static final String REQUEST_OPTIONS_PACKAGE_NAME = "com.bumptech.glide.request";
   private static final String REQUEST_OPTIONS_QUALIFIED_NAME = "com.bumptech.glide.request.RequestOptions";
   private static final String REQUEST_OPTIONS_SIMPLE_NAME = "RequestOptions";
   private static final String TRANSCODE_TYPE_NAME = "TranscodeType";
   private ClassName generatedRequestBuilderClassName;
   private ParameterizedTypeName generatedRequestBuilderOfTranscodeType;
   private final ProcessingEnvironment processingEnv;
   private final ProcessorUtil processorUtil;
   private final TypeElement requestBuilderType;
   private ClassName requestOptionsClassName;
   private final TypeElement requestOptionsType;
   private final TypeVariableName transcodeTypeName;

   RequestBuilderGenerator(ProcessingEnvironment var1, ProcessorUtil var2) {
      this.processingEnv = var1;
      this.processorUtil = var2;
      this.requestBuilderType = var1.getElementUtils().getTypeElement("com.bumptech.glide.RequestBuilder");
      this.transcodeTypeName = TypeVariableName.get("TranscodeType");
      this.requestOptionsType = var1.getElementUtils().getTypeElement("com.bumptech.glide.request.RequestOptions");
   }

   @Nullable
   private AnnotationSpec buildSuppressWarnings(MethodSpec var1) {
      HashSet var4 = new HashSet();
      if (var1.annotations.contains(AnnotationSpec.builder(SuppressWarnings.class).build())) {
         Iterator var3 = var1.annotations.iterator();

         while(var3.hasNext()) {
            AnnotationSpec var2 = (AnnotationSpec)var3.next();
            if (var2.type.equals(TypeName.get(SuppressWarnings.class))) {
               var4.addAll(FluentIterable.from((List)var2.members.get("value")).transform(new Function<CodeBlock, String>(this) {
                  final RequestBuilderGenerator this$0;

                  {
                     this.this$0 = var1;
                  }

                  public String apply(CodeBlock var1) {
                     return var1.toString();
                  }
               }).toSet());
            }
         }
      }

      if (var1.annotations.contains(AnnotationSpec.builder(SafeVarargs.class).build())) {
         var4.add("unchecked");
         var4.add("varargs");
      }

      if (var4.isEmpty()) {
         return null;
      } else {
         ArrayList var6 = new ArrayList(var4);
         Collections.sort(var6);
         AnnotationSpec.Builder var5 = AnnotationSpec.builder(SuppressWarnings.class);
         Iterator var7 = var6.iterator();

         while(var7.hasNext()) {
            var5.addMember("value", "$S", new Object[]{(String)var7.next()});
         }

         return var5.build();
      }
   }

   private List<MethodSpec> generateConstructors() {
      ParameterizedTypeName var1 = ParameterizedTypeName.get(ClassName.get(Class.class), new TypeName[]{this.transcodeTypeName});
      WildcardTypeName var2 = WildcardTypeName.subtypeOf(Object.class);
      ParameterizedTypeName var6 = ParameterizedTypeName.get(ClassName.get(this.requestBuilderType), new TypeName[]{var2});
      MethodSpec var7 = MethodSpec.constructorBuilder().addParameter(ParameterSpec.builder(var1, "transcodeClass", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(var6, "other", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addStatement("super($N, $N)", new Object[]{"transcodeClass", "other"}).build();
      ClassName var3 = ClassName.get("android.content", "Context", new String[0]);
      ClassName var4 = ClassName.get("com.bumptech.glide", "Glide", new String[0]);
      ClassName var5 = ClassName.get("com.bumptech.glide", "RequestManager", new String[0]);
      return ImmutableList.of(var7, MethodSpec.constructorBuilder().addParameter(ParameterSpec.builder(var4, "glide", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(var5, "requestManager", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(var1, "transcodeClass", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addParameter(ParameterSpec.builder(var3, "context", new Modifier[0]).addAnnotation(this.processorUtil.nonNull()).build()).addStatement("super($N, $N ,$N, $N)", new Object[]{"glide", "requestManager", "transcodeClass", "context"}).build());
   }

   private MethodSpec generateDownloadOnlyRequestMethod() {
      ParameterizedTypeName var1 = ParameterizedTypeName.get(this.generatedRequestBuilderClassName, new TypeName[]{ClassName.get(File.class)});
      return MethodSpec.methodBuilder("getDownloadOnlyRequest").addAnnotation(Override.class).addAnnotation(this.processorUtil.checkResult()).addAnnotation(this.processorUtil.nonNull()).returns(var1).addModifiers(new Modifier[]{Modifier.PROTECTED}).addStatement("return new $T<>($T.class, $N).apply($N)", new Object[]{this.generatedRequestBuilderClassName, File.class, "this", "DOWNLOAD_ONLY_OPTIONS"}).build();
   }

   private MethodSpec generateGeneratedRequestOptionEquivalent(MethodSpec var1) {
      CodeBlock var2 = CodeBlock.builder().add(".$N(", new Object[]{var1.name}).add(FluentIterable.from(var1.parameters).transform(new Function<ParameterSpec, String>(this) {
         final RequestBuilderGenerator this$0;

         {
            this.this$0 = var1;
         }

         public String apply(ParameterSpec var1) {
            return var1.name;
         }
      }).join(Joiner.on(", ")), new Object[0]).add(");\n", new Object[0]).build();
      MethodSpec.Builder var4 = MethodSpec.methodBuilder(var1.name).addJavadoc(this.processorUtil.generateSeeMethodJavadoc(this.requestOptionsClassName, var1)).addModifiers(new Modifier[]{Modifier.PUBLIC}).varargs(var1.varargs).addAnnotations(FluentIterable.from(var1.annotations).filter(new Predicate<AnnotationSpec>(this) {
         final RequestBuilderGenerator this$0;

         {
            this.this$0 = var1;
         }

         public boolean apply(AnnotationSpec var1) {
            boolean var2;
            if (!var1.type.equals(TypeName.get(Override.class)) && !var1.type.equals(TypeName.get(SafeVarargs.class)) && !var1.type.equals(TypeName.get(SuppressWarnings.class))) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }
      }).toList()).addTypeVariables(var1.typeVariables).addParameters(var1.parameters).returns(this.generatedRequestBuilderOfTranscodeType).addCode("return ($T) super", new Object[]{this.generatedRequestBuilderOfTranscodeType}).addCode(var2);
      AnnotationSpec var3 = this.buildSuppressWarnings(var1);
      if (var3 != null) {
         var4.addAnnotation(var3);
      }

      return var4.build();
   }

   private List<MethodSpec> generateGeneratedRequestOptionsEquivalents(List<MethodSpec> var1, @Nullable TypeSpec var2) {
      return (List)(var2 == null ? Collections.emptyList() : FluentIterable.from(var2.methodSpecs).filter(new Predicate<MethodSpec>(this, var1) {
         final RequestBuilderGenerator this$0;
         final List val$requestOptionsExtensionMethods;

         {
            this.this$0 = var1;
            this.val$requestOptionsExtensionMethods = var2;
         }

         public boolean apply(MethodSpec var1) {
            return this.this$0.isUsefulGeneratedRequestOption(this.val$requestOptionsExtensionMethods, var1);
         }
      }).transform(new Function<MethodSpec, MethodSpec>(this) {
         final RequestBuilderGenerator this$0;

         {
            this.this$0 = var1;
         }

         public MethodSpec apply(MethodSpec var1) {
            return this.this$0.generateGeneratedRequestOptionEquivalent(var1);
         }
      }).toList());
   }

   private MethodSpec generateRequestBuilderOverride(ExecutableElement var1) {
      TypeMirror var2 = (TypeMirror)((DeclaredType)var1.getReturnType()).getTypeArguments().get(0);
      ParameterizedTypeName var3 = ParameterizedTypeName.get(this.generatedRequestBuilderClassName, new TypeName[]{ClassName.get(var2)});
      MethodSpec.Builder var4 = this.processorUtil.overriding(var1).returns(var3);
      var4.addCode(CodeBlock.builder().add("return ($T) super.$N(", new Object[]{var3, var1.getSimpleName()}).add(FluentIterable.from(var4.build().parameters).transform(new Function<ParameterSpec, String>(this) {
         final RequestBuilderGenerator this$0;

         {
            this.this$0 = var1;
         }

         public String apply(ParameterSpec var1) {
            return var1.name;
         }
      }).join(Joiner.on(", ")), new Object[0]).add(");\n", new Object[0]).build());

      for(Iterator var5 = var1.getAnnotationMirrors().iterator(); var5.hasNext(); var4 = var4.addAnnotation(AnnotationSpec.get((AnnotationMirror)var5.next()))) {
      }

      MethodSpec.Builder var6 = var4;
      if (var1.isVarArgs()) {
         var6 = var4.addModifiers(new Modifier[]{Modifier.FINAL}).addAnnotation(SafeVarargs.class).addAnnotation(AnnotationSpec.builder(SuppressWarnings.class).addMember("value", "$S", new Object[]{"varargs"}).build());
      }

      return var6.build();
   }

   private List<MethodSpec> generateRequestBuilderOverrides() {
      TypeMirror var1 = this.processingEnv.getTypeUtils().erasure(this.requestBuilderType.asType());
      return Lists.transform(this.processorUtil.findInstanceMethodsReturning(this.requestBuilderType, var1), new Function<ExecutableElement, MethodSpec>(this) {
         final RequestBuilderGenerator this$0;

         {
            this.this$0 = var1;
         }

         public MethodSpec apply(ExecutableElement var1) {
            return this.this$0.generateRequestBuilderOverride(var1);
         }
      });
   }

   private boolean isExtensionMethod(List<MethodSpec> var1, MethodSpec var2) {
      return FluentIterable.from(var1).anyMatch(new Predicate<MethodSpec>(this, var2) {
         final RequestBuilderGenerator this$0;
         final MethodSpec val$requestOptionsMethod;

         {
            this.this$0 = var1;
            this.val$requestOptionsMethod = var2;
         }

         public boolean apply(MethodSpec var1) {
            boolean var2;
            if (var1.name.equals(this.val$requestOptionsMethod.name) && var1.parameters.equals(this.val$requestOptionsMethod.parameters)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }
      });
   }

   private boolean isUsefulGeneratedRequestOption(List<MethodSpec> var1, MethodSpec var2) {
      boolean var3;
      if (!EXCLUDED_METHODS_FROM_BASE_REQUEST_OPTIONS.contains(var2.name) && var2.hasModifier(Modifier.PUBLIC) && !var2.hasModifier(Modifier.STATIC) && var2.returnType.toString().equals(this.requestOptionsClassName.toString()) && !this.isExtensionMethod(var1, var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   TypeSpec generate(String var1, Set<String> var2, @Nullable TypeSpec var3) {
      if (var3 != null) {
         this.requestOptionsClassName = ClassName.get(var1, var3.name, new String[0]);
      } else {
         this.requestOptionsClassName = ClassName.get("com.bumptech.glide.request", "BaseRequestOptions", new String[0]);
      }

      ClassName var5 = ClassName.get(var1, "GlideRequest", new String[0]);
      this.generatedRequestBuilderClassName = var5;
      ParameterizedTypeName var6 = ParameterizedTypeName.get(var5, new TypeName[]{this.transcodeTypeName});
      this.generatedRequestBuilderOfTranscodeType = var6;
      RequestOptionsExtensionGenerator var4 = new RequestOptionsExtensionGenerator(var6, this.processorUtil);
      var6 = ParameterizedTypeName.get(ClassName.get("com.bumptech.glide", "RequestBuilder", new String[0]), new TypeName[]{this.transcodeTypeName});
      List var7 = var4.generateInstanceMethodsForExtensions(var2);
      return TypeSpec.classBuilder("GlideRequest").addJavadoc("Contains all public methods from {@link $T}, all options from\n", new Object[]{this.requestBuilderType}).addJavadoc("{@link $T} and all generated options from\n", new Object[]{this.requestOptionsType}).addJavadoc("{@link $T} in annotated methods in\n", new Object[]{GlideOption.class}).addJavadoc("{@link $T} annotated classes.\n", new Object[]{GlideExtension.class}).addJavadoc("\n", new Object[0]).addJavadoc("<p>Generated code, do not modify.\n", new Object[0]).addJavadoc("\n", new Object[0]).addJavadoc("@see $T\n", new Object[]{this.requestBuilderType}).addJavadoc("@see $T\n", new Object[]{this.requestOptionsType}).addAnnotation(AnnotationSpec.builder(SuppressWarnings.class).addMember("value", "$S", new Object[]{"unused"}).addMember("value", "$S", new Object[]{"deprecation"}).build()).addModifiers(new Modifier[]{Modifier.PUBLIC}).addTypeVariable(this.transcodeTypeName).superclass(var6).addSuperinterface(Cloneable.class).addMethods(this.generateConstructors()).addMethod(this.generateDownloadOnlyRequestMethod()).addMethods(this.generateGeneratedRequestOptionsEquivalents(var7, var3)).addMethods(this.generateRequestBuilderOverrides()).addMethods(var7).build();
   }
}
