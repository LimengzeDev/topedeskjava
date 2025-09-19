package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.annotation.GlideExtension;
import com.bumptech.glide.annotation.GlideOption;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Strings;
import com.google.common.collect.FluentIterable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.CodeBlock;
import com.squareup.javapoet.FieldSpec;
import com.squareup.javapoet.MethodSpec;
import com.squareup.javapoet.ParameterSpec;
import com.squareup.javapoet.TypeName;
import com.squareup.javapoet.TypeSpec;
import com.squareup.javapoet.TypeVariableName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import javax.annotation.processing.ProcessingEnvironment;
import javax.lang.model.element.ExecutableElement;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;
import javax.lang.model.element.TypeParameterElement;
import javax.lang.model.element.VariableElement;

final class RequestOptionsGenerator {
   static final String BASE_REQUEST_OPTIONS_QUALIFIED_NAME = "com.bumptech.glide.request.BaseRequestOptions";
   static final String BASE_REQUEST_OPTIONS_SIMPLE_NAME = "BaseRequestOptions";
   private static final String GENERATED_REQUEST_OPTIONS_SIMPLE_NAME = "GlideOptions";
   static final String REQUEST_OPTIONS_PACKAGE_NAME = "com.bumptech.glide.request";
   static final String REQUEST_OPTIONS_QUALIFIED_NAME = "com.bumptech.glide.request.RequestOptions";
   private static final String REQUEST_OPTIONS_SIMPLE_NAME = "RequestOptions";
   private ClassName glideOptionsName;
   private int nextFieldId;
   private final ProcessorUtil processorUtil;
   private final ClassName requestOptionsName;
   private final RequestOptionsOverrideGenerator requestOptionsOverrideGenerator;
   private final TypeElement requestOptionsType;

   RequestOptionsGenerator(ProcessingEnvironment var1, ProcessorUtil var2) {
      this.processorUtil = var2;
      this.requestOptionsName = ClassName.get("com.bumptech.glide.request", "RequestOptions", new String[0]);
      this.requestOptionsType = var1.getElementUtils().getTypeElement("com.bumptech.glide.request.RequestOptions");
      this.requestOptionsOverrideGenerator = new RequestOptionsOverrideGenerator(var1, var2);
   }

   private StringBuilder createNewOptionAndCall(boolean var1, MethodSpec.Builder var2, String var3, List<ParameterSpec> var4) {
      StringBuilder var5 = new StringBuilder(var3);
      StringBuilder var7 = var5;
      if (!var4.isEmpty()) {
         var2.addParameters(var4);

         for(Iterator var6 = var4.iterator(); var6.hasNext(); var5.append(", ")) {
            ParameterSpec var8 = (ParameterSpec)var6.next();
            var5.append(var8.name);
            if (var1 && this.isAndroidContext(var8)) {
               var5.append(".getApplicationContext()");
            }
         }

         var7 = new StringBuilder(var5.substring(0, var5.length() - 2));
      }

      var7.append(")");
      return var7;
   }

   private CodeBlock generateClassJavadoc(Set<String> var1) {
      CodeBlock.Builder var2 = CodeBlock.builder().add("Automatically generated from {@link $T} annotated classes.\n", new Object[]{GlideExtension.class}).add("\n", new Object[0]).add("@see $T\n", new Object[]{this.requestOptionsName});
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         var2.add("@see $T\n", new Object[]{ClassName.bestGuess((String)var3.next())});
      }

      return var2.build();
   }

   private MethodAndStaticVar generateStaticMethodEquivalentForExtensionMethod(ExecutableElement var1) {
      String var5 = getStaticMethodName(var1);
      String var6 = var1.getSimpleName().toString();
      String var4 = var5;
      StringBuilder var12;
      if (Strings.isNullOrEmpty(var5)) {
         if (var6.startsWith("dont")) {
            var12 = new StringBuilder();
            var12.append("no");
            var12.append(var6.replace("dont", ""));
            var4 = var12.toString();
         } else {
            var12 = new StringBuilder();
            var12.append(var6);
            var12.append("Of");
            var4 = var12.toString();
         }
      }

      boolean var3 = memoizeStaticMethodFromAnnotation(var1);
      Preconditions.checkNotNull(var4);
      MethodSpec.Builder var7 = MethodSpec.methodBuilder(var4).addModifiers(new Modifier[]{Modifier.PUBLIC, Modifier.STATIC}).addJavadoc(this.processorUtil.generateSeeMethodJavadoc(var1)).varargs(var1.isVarArgs()).returns(this.glideOptionsName);
      List var13 = var1.getParameters();
      if (var13.isEmpty()) {
         var12 = new StringBuilder();
         var12.append("Expected non-empty parameters for: ");
         var12.append(var1);
         throw new IllegalArgumentException(var12.toString());
      } else {
         var13 = var13.subList(1, var13.size());
         StringBuilder var8 = this.createNewOptionAndCall(var3, var7, "new $T().$L(", this.processorUtil.getParameters(var13));
         var5 = null;
         FieldSpec var14;
         if (var3) {
            StringBuilder var15 = new StringBuilder();
            var15.append(var4);
            int var2 = this.nextFieldId++;
            var15.append(var2);
            var5 = var15.toString();
            var14 = FieldSpec.builder(this.glideOptionsName, var5, new Modifier[0]).addModifiers(new Modifier[]{Modifier.PRIVATE, Modifier.STATIC}).build();
            MethodSpec.Builder var9 = var7.beginControlFlow("if ($T.$N == null)", new Object[]{this.glideOptionsName, var5});
            StringBuilder var10 = new StringBuilder();
            var10.append("$T.$N =\n");
            var10.append(var8);
            var10.append(".$N");
            String var16 = var10.toString();
            ClassName var17 = this.glideOptionsName;
            var9.addStatement(var16, new Object[]{var17, var5, var17, var6, "autoClone()"}).endControlFlow().addStatement("return $T.$N", new Object[]{this.glideOptionsName, var5});
         } else {
            var12 = new StringBuilder();
            var12.append("return ");
            var12.append(var8);
            var7.addStatement(var12.toString(), new Object[]{this.glideOptionsName, var6});
            var14 = var5;
         }

         Iterator var11 = var1.getTypeParameters().iterator();

         while(var11.hasNext()) {
            var7.addTypeVariable(TypeVariableName.get(((TypeParameterElement)var11.next()).getSimpleName().toString()));
         }

         var7.addAnnotation(this.processorUtil.checkResult());
         return new MethodAndStaticVar(var7.build(), var14);
      }
   }

   private MethodAndStaticVar generateStaticMethodEquivalentForRequestOptionsStaticMethod(ExecutableElement var1) {
      boolean var3 = memoizeStaticMethodFromArguments(var1);
      String var8 = var1.getSimpleName().toString();
      String var6 = getInstanceMethodNameFromStaticMethodName(var8);
      MethodSpec.Builder var5 = MethodSpec.methodBuilder(var8).addModifiers(new Modifier[]{Modifier.PUBLIC, Modifier.STATIC}).addJavadoc(this.processorUtil.generateSeeMethodJavadoc(var1)).returns(this.glideOptionsName);
      StringBuilder var7 = this.createNewOptionAndCall(var3, var5, "new $T().$N(", this.processorUtil.getParameters(var1));
      StringBuilder var4;
      FieldSpec var12;
      if (var3) {
         var4 = new StringBuilder();
         var4.append(var8);
         int var2 = this.nextFieldId++;
         var4.append(var2);
         String var9 = var4.toString();
         var12 = FieldSpec.builder(this.glideOptionsName, var9, new Modifier[0]).addModifiers(new Modifier[]{Modifier.PRIVATE, Modifier.STATIC}).build();
         MethodSpec.Builder var14 = var5.beginControlFlow("if ($T.$N == null)", new Object[]{this.glideOptionsName, var9});
         StringBuilder var10 = new StringBuilder();
         var10.append("$T.$N =\n");
         var10.append(var7);
         var10.append(".$N");
         String var15 = var10.toString();
         ClassName var13 = this.glideOptionsName;
         var14.addStatement(var15, new Object[]{var13, var9, var13, var6, "autoClone()"}).endControlFlow().addStatement("return $T.$N", new Object[]{this.glideOptionsName, var9});
      } else {
         var4 = new StringBuilder();
         var4.append("return ");
         var4.append(var7);
         var5.addStatement(var4.toString(), new Object[]{this.glideOptionsName, var6});
         var12 = null;
      }

      Iterator var11 = var1.getTypeParameters().iterator();

      while(var11.hasNext()) {
         var5.addTypeVariable(TypeVariableName.get(((TypeParameterElement)var11.next()).getSimpleName().toString()));
      }

      var5.addAnnotation(this.processorUtil.checkResult()).addAnnotation(this.processorUtil.nonNull());
      return new MethodAndStaticVar(var5.build(), var12);
   }

   private List<MethodAndStaticVar> generateStaticMethodOverridesForRequestOptions() {
      ProcessorUtil var2 = this.processorUtil;
      TypeElement var1 = this.requestOptionsType;
      List var5 = var2.findStaticMethodsReturning(var1, var1);
      ArrayList var4 = new ArrayList();
      Iterator var3 = var5.iterator();

      while(var3.hasNext()) {
         ExecutableElement var6 = (ExecutableElement)var3.next();
         if (var6.getAnnotation(Deprecated.class) == null) {
            var4.add(this.generateStaticMethodEquivalentForRequestOptionsStaticMethod(var6));
         }
      }

      return var4;
   }

   private static String getInstanceMethodNameFromStaticMethodName(String var0) {
      if ("bitmapTransform".equals(var0)) {
         var0 = "transform";
      } else if ("decodeTypeOf".equals(var0)) {
         var0 = "decode";
      } else if (var0.endsWith("Transform")) {
         var0 = var0.substring(0, var0.length() - 9);
      } else if (var0.endsWith("Of")) {
         var0 = var0.substring(0, var0.length() - 2);
      } else if ("noTransformation".equals(var0)) {
         var0 = "dontTransform";
      } else if ("noAnimation".equals(var0)) {
         var0 = "dontAnimate";
      } else {
         if (!var0.equals("option")) {
            StringBuilder var1 = new StringBuilder();
            var1.append("Unrecognized static method name: ");
            var1.append(var0);
            throw new IllegalArgumentException(var1.toString());
         }

         var0 = "set";
      }

      return var0;
   }

   @Nullable
   private static String getStaticMethodName(ExecutableElement var0) {
      GlideOption var1 = (GlideOption)var0.getAnnotation(GlideOption.class);
      String var2;
      if (var1 != null) {
         var2 = var1.staticMethodName();
      } else {
         var2 = null;
      }

      return Strings.emptyToNull(var2);
   }

   private boolean isAndroidContext(ParameterSpec var1) {
      return var1.type.toString().equals("android.content.Context");
   }

   private static boolean memoizeStaticMethodFromAnnotation(ExecutableElement var0) {
      GlideOption var2 = (GlideOption)var0.getAnnotation(GlideOption.class);
      boolean var1;
      if (var2 != null && var2.memoizeStaticMethod()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean memoizeStaticMethodFromArguments(ExecutableElement var0) {
      boolean var1 = var0.getParameters().isEmpty();
      boolean var2 = false;
      if (!var1) {
         var1 = var2;
         if (var0.getParameters().size() != 1) {
            return var1;
         }

         var1 = var2;
         if (!((VariableElement)var0.getParameters().get(0)).getSimpleName().toString().equals("android.content.Context")) {
            return var1;
         }
      }

      var1 = true;
      return var1;
   }

   private static boolean skipStaticMethod(ExecutableElement var0) {
      GlideOption var2 = (GlideOption)var0.getAnnotation(GlideOption.class);
      boolean var1;
      if (var2 != null && var2.skipStaticMethod()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   TypeSpec generate(String var1, Set<String> var2) {
      ClassName var8 = ClassName.get(var1, "GlideOptions", new String[0]);
      this.glideOptionsName = var8;
      RequestOptionsExtensionGenerator var9 = new RequestOptionsExtensionGenerator(var8, this.processorUtil);
      ImmutableList var3 = FluentIterable.from(var9.generateInstanceMethodsForExtensions(var2)).transform(new Function<MethodSpec, MethodAndStaticVar>(this) {
         final RequestOptionsGenerator this$0;

         {
            this.this$0 = var1;
         }

         public MethodAndStaticVar apply(MethodSpec var1) {
            return new MethodAndStaticVar(var1);
         }
      }).toList();
      ImmutableList var4 = FluentIterable.from(var9.getRequestOptionExtensionMethods(var2)).filter(new Predicate<ExecutableElement>(this) {
         final RequestOptionsGenerator this$0;

         {
            this.this$0 = var1;
         }

         public boolean apply(ExecutableElement var1) {
            return RequestOptionsGenerator.skipStaticMethod(var1) ^ true;
         }
      }).transform(new Function<ExecutableElement, MethodAndStaticVar>(this) {
         final RequestOptionsGenerator this$0;

         {
            this.this$0 = var1;
         }

         public MethodAndStaticVar apply(ExecutableElement var1) {
            return this.this$0.generateStaticMethodEquivalentForExtensionMethod(var1);
         }
      }).toList();
      ArrayList var10 = new ArrayList();
      var10.addAll(var3);
      var10.addAll(var4);
      ImmutableSet var15 = ImmutableSet.copyOf(Iterables.transform(var10, new Function<MethodAndStaticVar, MethodSignature>(this) {
         final RequestOptionsGenerator this$0;

         {
            this.this$0 = var1;
         }

         public MethodSignature apply(MethodAndStaticVar var1) {
            return new MethodSignature(var1.method);
         }
      }));
      List var6 = this.generateStaticMethodOverridesForRequestOptions();
      List var5 = this.requestOptionsOverrideGenerator.generateInstanceMethodOverridesForRequestOptions(this.glideOptionsName);
      ArrayList var13 = new ArrayList();
      Iterator var17 = var6.iterator();

      while(var17.hasNext()) {
         MethodAndStaticVar var7 = (MethodAndStaticVar)var17.next();
         if (!var15.contains(new MethodSignature(var7.method))) {
            var13.add(var7);
         }
      }

      Iterator var16 = var5.iterator();

      while(var16.hasNext()) {
         MethodSpec var18 = (MethodSpec)var16.next();
         if (!var15.contains(new MethodSignature(var18))) {
            var13.add(new MethodAndStaticVar(var18));
         }
      }

      var13.addAll(var10);
      TypeSpec.Builder var11 = TypeSpec.classBuilder("GlideOptions").addAnnotation(AnnotationSpec.builder(SuppressWarnings.class).addMember("value", "$S", new Object[]{"deprecation"}).build()).addJavadoc(this.generateClassJavadoc(var2)).addModifiers(new Modifier[]{Modifier.FINAL}).addModifiers(new Modifier[]{Modifier.PUBLIC}).addSuperinterface(Cloneable.class).superclass(this.requestOptionsName);
      Iterator var14 = var13.iterator();

      while(var14.hasNext()) {
         MethodAndStaticVar var12 = (MethodAndStaticVar)var14.next();
         if (var12.method != null) {
            var11.addMethod(var12.method);
         }

         if (var12.staticField != null) {
            var11.addField(var12.staticField);
         }
      }

      return var11.build();
   }

   private static final class MethodAndStaticVar {
      @Nullable
      final MethodSpec method;
      @Nullable
      final FieldSpec staticField;

      MethodAndStaticVar(@Nullable MethodSpec var1) {
         this(var1, (FieldSpec)null);
      }

      MethodAndStaticVar(@Nullable MethodSpec var1, @Nullable FieldSpec var2) {
         this.method = var1;
         this.staticField = var2;
      }
   }

   private static final class MethodSignature {
      private final boolean isStatic;
      private final String name;
      private final List<TypeName> parameterTypes;
      private final TypeName returnType;

      MethodSignature(MethodSpec var1) {
         this.name = var1.name;
         this.isStatic = var1.modifiers.contains(Modifier.STATIC);
         this.returnType = var1.returnType;
         this.parameterTypes = Lists.transform(var1.parameters, new Function<ParameterSpec, TypeName>(this) {
            final MethodSignature this$0;

            {
               this.this$0 = var1;
            }

            @Nullable
            public TypeName apply(ParameterSpec var1) {
               return var1.type;
            }
         });
      }

      public boolean equals(Object var1) {
         boolean var4 = var1 instanceof MethodSignature;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            MethodSignature var5 = (MethodSignature)var1;
            var2 = var3;
            if (this.name.equals(var5.name)) {
               var2 = var3;
               if (this.returnType.equals(var5.returnType)) {
                  var2 = var3;
                  if (this.parameterTypes.equals(var5.parameterTypes)) {
                     var2 = var3;
                     if (this.isStatic == var5.isStatic) {
                        var2 = true;
                     }
                  }
               }
            }
         }

         return var2;
      }

      public int hashCode() {
         return Objects.hashCode(this.name, this.returnType, this.parameterTypes, this.isStatic);
      }
   }
}
