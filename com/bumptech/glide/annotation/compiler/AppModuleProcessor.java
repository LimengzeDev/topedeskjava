package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.annotation.GlideModule;
import com.squareup.javapoet.TypeSpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.element.Element;
import javax.lang.model.element.PackageElement;
import javax.lang.model.element.TypeElement;

final class AppModuleProcessor {
   private static final String COMPILER_PACKAGE_NAME = GlideAnnotationProcessor.class.getPackage().getName();
   private final List<TypeElement> appGlideModules = new ArrayList();
   private final AppModuleGenerator appModuleGenerator;
   private final GlideGenerator glideGenerator;
   private final ProcessingEnvironment processingEnv;
   private final ProcessorUtil processorUtil;
   private final RequestBuilderGenerator requestBuilderGenerator;
   private final RequestManagerFactoryGenerator requestManagerFactoryGenerator;
   private final RequestManagerGenerator requestManagerGenerator;
   private final RequestOptionsGenerator requestOptionsGenerator;

   AppModuleProcessor(ProcessingEnvironment var1, ProcessorUtil var2) {
      this.processingEnv = var1;
      this.processorUtil = var2;
      this.appModuleGenerator = new AppModuleGenerator(var1, var2);
      this.requestOptionsGenerator = new RequestOptionsGenerator(var1, var2);
      this.requestManagerGenerator = new RequestManagerGenerator(var1, var2);
      this.requestManagerFactoryGenerator = new RequestManagerFactoryGenerator(var1, var2);
      this.glideGenerator = new GlideGenerator(var1, var2);
      this.requestBuilderGenerator = new RequestBuilderGenerator(var1, var2);
   }

   private String getGlideName(TypeElement var1) {
      return ((GlideModule)var1.getAnnotation(GlideModule.class)).glideName();
   }

   private FoundIndexedClassNames getIndexedClassNames(PackageElement var1) {
      HashSet var3 = new HashSet();
      HashSet var2 = new HashSet();
      Iterator var5 = var1.getEnclosedElements().iterator();

      while(var5.hasNext()) {
         Index var4 = (Index)((Element)var5.next()).getAnnotation(Index.class);
         if (var4 != null) {
            Collections.addAll(var3, var4.modules());
            Collections.addAll(var2, var4.extensions());
         }
      }

      ProcessorUtil var6 = this.processorUtil;
      StringBuilder var7 = new StringBuilder();
      var7.append("Found GlideModules: ");
      var7.append(var3);
      var6.debugLog(var7.toString());
      return new FoundIndexedClassNames(var3, var2);
   }

   private void writeAppModule(TypeSpec var1) {
      this.processorUtil.writeClass("com.bumptech.glide", var1);
   }

   private void writeGlide(String var1, TypeSpec var2) {
      this.processorUtil.writeClass(var1, var2);
   }

   private void writeRequestBuilder(String var1, TypeSpec var2) {
      this.processorUtil.writeClass(var1, var2);
   }

   private void writeRequestManager(String var1, TypeSpec var2) {
      this.processorUtil.writeClass(var1, var2);
   }

   private void writeRequestManagerFactory(TypeSpec var1) {
      this.processorUtil.writeClass("com.bumptech.glide", var1);
   }

   private void writeRequestOptions(String var1, TypeSpec var2) {
      this.processorUtil.writeClass(var1, var2);
   }

   boolean maybeWriteAppModule() {
      if (this.appGlideModules.isEmpty()) {
         return false;
      } else {
         TypeElement var1 = (TypeElement)this.appGlideModules.get(0);
         ProcessorUtil var3 = this.processorUtil;
         StringBuilder var2 = new StringBuilder();
         var2.append("Processing app module: ");
         var2.append(var1);
         var3.debugLog(var2.toString());
         FoundIndexedClassNames var7 = this.getIndexedClassNames(this.processingEnv.getElementUtils().getPackageElement(COMPILER_PACKAGE_NAME));
         String var8 = var1.getEnclosingElement().toString();
         TypeSpec var4 = this.requestOptionsGenerator.generate(var8, var7.extensions);
         this.writeRequestOptions(var8, var4);
         TypeSpec var5 = this.requestBuilderGenerator.generate(var8, var7.extensions, var4);
         this.writeRequestBuilder(var8, var5);
         var4 = this.requestManagerGenerator.generate(var8, var4, var5, var7.extensions);
         this.writeRequestManager(var8, var4);
         this.writeRequestManagerFactory(this.requestManagerFactoryGenerator.generate(var8, var4));
         this.writeGlide(var8, this.glideGenerator.generate(var8, this.getGlideName(var1), var4));
         this.writeAppModule(this.appModuleGenerator.generate(var1, var7.glideModules));
         var3 = this.processorUtil;
         StringBuilder var6 = new StringBuilder();
         var6.append("Wrote GeneratedAppGlideModule with: ");
         var6.append(var7.glideModules);
         var3.infoLog(var6.toString());
         return true;
      }
   }

   void processModules(Set<? extends TypeElement> var1, RoundEnvironment var2) {
      Iterator var3 = this.processorUtil.getElementsFor(GlideModule.class, var2).iterator();

      while(var3.hasNext()) {
         TypeElement var5 = (TypeElement)var3.next();
         if (this.processorUtil.isAppGlideModule(var5)) {
            this.appGlideModules.add(var5);
         }
      }

      ProcessorUtil var6 = this.processorUtil;
      StringBuilder var4 = new StringBuilder();
      var4.append("got app modules: ");
      var4.append(this.appGlideModules);
      var6.debugLog(var4.toString());
      if (this.appGlideModules.size() > 1) {
         var4 = new StringBuilder();
         var4.append("You cannot have more than one AppGlideModule, found: ");
         var4.append(this.appGlideModules);
         throw new IllegalStateException(var4.toString());
      }
   }

   private static final class FoundIndexedClassNames {
      private final Set<String> extensions;
      private final Set<String> glideModules;

      private FoundIndexedClassNames(Set<String> var1, Set<String> var2) {
         this.glideModules = var1;
         this.extensions = var2;
      }

      // $FF: synthetic method
      FoundIndexedClassNames(Set var1, Set var2, Object var3) {
         this(var1, var2);
      }
   }
}
