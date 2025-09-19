package com.bumptech.glide.annotation.ksp;

import com.squareup.kotlinpoet.AnnotationSpec;
import com.squareup.kotlinpoet.ClassName;
import com.squareup.kotlinpoet.CodeBlock;
import com.squareup.kotlinpoet.FileSpec;
import com.squareup.kotlinpoet.FunSpec;
import com.squareup.kotlinpoet.KModifier;
import com.squareup.kotlinpoet.ParameterSpec;
import com.squareup.kotlinpoet.TypeName;
import com.squareup.kotlinpoet.TypeSpec;
import com.squareup.kotlinpoet.FunSpec.Builder;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\r\u001a\u00020\u000bH\u0002J\u0016\u0010\u000e\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/bumptech/glide/annotation/ksp/AppGlideModuleGenerator;", "", "appGlideModuleData", "Lcom/bumptech/glide/annotation/ksp/AppGlideModuleData;", "(Lcom/bumptech/glide/annotation/ksp/AppGlideModuleData;)V", "generateAppGlideModule", "Lcom/squareup/kotlinpoet/FileSpec;", "generateAppGlideModuleClass", "Lcom/squareup/kotlinpoet/TypeSpec;", "data", "generateApplyOptions", "Lcom/squareup/kotlinpoet/FunSpec;", "generateConstructor", "generateManifestParsingDisabled", "generateRegisterComponents", "allowedGlideModuleNames", "", "", "javalib"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AppGlideModuleGenerator {
   private final AppGlideModuleData appGlideModuleData;

   public AppGlideModuleGenerator(AppGlideModuleData var1) {
      Intrinsics.checkNotNullParameter(var1, "appGlideModuleData");
      super();
      this.appGlideModuleData = var1;
   }

   private final TypeSpec generateAppGlideModuleClass(AppGlideModuleData var1) {
      return TypeSpec.Companion.classBuilder("GeneratedAppGlideModuleImpl").superclass((TypeName)(new ClassName("com.bumptech.glide", new String[]{"GeneratedAppGlideModule"}))).addModifiers(new KModifier[]{KModifier.INTERNAL}).addProperty("appGlideModule", (TypeName)var1.getName(), new KModifier[]{KModifier.PRIVATE}).primaryConstructor(this.generateConstructor(var1)).addFunction(this.generateRegisterComponents(var1.getAllowedLibraryGlideModuleNames())).addFunction(this.generateApplyOptions()).addFunction(this.generateManifestParsingDisabled()).build();
   }

   private final FunSpec generateApplyOptions() {
      return FunSpec.Companion.builder("applyOptions").addModifiers(new KModifier[]{KModifier.PUBLIC, KModifier.OVERRIDE}).addParameter("context", (TypeName)AppGlideModuleConstants.INSTANCE.getCONTEXT_CLASS_NAME$javalib(), new KModifier[0]).addParameter("builder", (TypeName)(new ClassName("com.bumptech.glide", new String[]{"GlideBuilder"})), new KModifier[0]).addStatement("appGlideModule.applyOptions(context, builder)", new Object[0]).build();
   }

   private final FunSpec generateConstructor(AppGlideModuleData var1) {
      ParameterSpec.Companion var3 = ParameterSpec.Companion;
      TypeName var4 = (TypeName)AppGlideModuleConstants.INSTANCE.getCONTEXT_CLASS_NAME$javalib();
      String var2 = "context";
      ParameterSpec.Builder var5 = var3.builder("context", var4, new KModifier[0]);
      if (!var1.getConstructor().getHasContext()) {
         var5.addAnnotation(AnnotationSpec.Companion.builder(new ClassName("kotlin", new String[]{"Suppress"})).addMember("%S", new Object[]{"UNUSED_PARAMETER"}).build());
      }

      FunSpec.Builder var6 = FunSpec.Companion.constructorBuilder().addParameter(var5.build());
      StringBuilder var7 = new StringBuilder();
      var7.append("appGlideModule = %T(");
      if (!var1.getConstructor().getHasContext()) {
         var2 = "";
      }

      var7.append(var2);
      var7.append(')');
      return var6.addStatement(var7.toString(), new Object[]{var1.getName()}).build();
   }

   private final FunSpec generateManifestParsingDisabled() {
      return Builder.returns$default(FunSpec.Companion.builder("isManifestParsingEnabled").addModifiers(new KModifier[]{KModifier.PUBLIC, KModifier.OVERRIDE}), Reflection.getOrCreateKotlinClass(Boolean.TYPE), (CodeBlock)null, 2, (Object)null).addStatement("return false", new Object[0]).build();
   }

   private final FunSpec generateRegisterComponents(List<String> var1) {
      FunSpec.Builder var2 = FunSpec.Companion.builder("registerComponents").addModifiers(new KModifier[]{KModifier.PUBLIC, KModifier.OVERRIDE}).addParameter("context", (TypeName)AppGlideModuleConstants.INSTANCE.getCONTEXT_CLASS_NAME$javalib(), new KModifier[0]).addParameter("glide", (TypeName)(new ClassName("com.bumptech.glide", new String[]{"Glide"})), new KModifier[0]).addParameter("registry", (TypeName)(new ClassName("com.bumptech.glide", new String[]{"Registry"})), new KModifier[0]);
      Iterator var3 = ((Iterable)var1).iterator();

      while(var3.hasNext()) {
         String var4 = (String)var3.next();
         var2.addStatement("%T().registerComponents(context, glide, registry)", new Object[]{ClassName.Companion.bestGuess(var4)});
      }

      return var2.addStatement("appGlideModule.registerComponents(context, glide, registry)", new Object[0]).build();
   }

   public final FileSpec generateAppGlideModule() {
      TypeSpec var1 = this.generateAppGlideModuleClass(this.appGlideModuleData);
      return FileSpec.Companion.builder("com.bumptech.glide", "GeneratedAppGlideModuleImpl").addType(var1).build();
   }
}
