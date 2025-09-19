package com.bumptech.glide.annotation.compiler;

import java.util.HashSet;
import java.util.Set;
import javax.annotation.processing.AbstractProcessor;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.SourceVersion;
import javax.lang.model.element.TypeElement;

public final class GlideAnnotationProcessor extends AbstractProcessor {
   static final boolean DEBUG = false;
   private AppModuleProcessor appModuleProcessor;
   private ExtensionProcessor extensionProcessor;
   private boolean isGeneratedAppGlideModuleWritten;
   private LibraryModuleProcessor libraryModuleProcessor;
   private ProcessorUtil processorUtil;

   public Set<String> getSupportedAnnotationTypes() {
      HashSet var1 = new HashSet();
      var1.addAll(this.libraryModuleProcessor.getSupportedAnnotationTypes());
      var1.addAll(this.extensionProcessor.getSupportedAnnotationTypes());
      return var1;
   }

   public SourceVersion getSupportedSourceVersion() {
      return SourceVersion.latestSupported();
   }

   public void init(ProcessingEnvironment var1) {
      synchronized(this){}

      try {
         super.init(var1);
         ProcessorUtil var3 = new ProcessorUtil(var1);
         this.processorUtil = var3;
         IndexerGenerator var2 = new IndexerGenerator(var3);
         LibraryModuleProcessor var6 = new LibraryModuleProcessor(this.processorUtil, var2);
         this.libraryModuleProcessor = var6;
         AppModuleProcessor var7 = new AppModuleProcessor(var1, this.processorUtil);
         this.appModuleProcessor = var7;
         ExtensionProcessor var8 = new ExtensionProcessor(var1, this.processorUtil, var2);
         this.extensionProcessor = var8;
      } finally {
         ;
      }

   }

   public boolean process(Set<? extends TypeElement> var1, RoundEnvironment var2) {
      this.processorUtil.process();
      boolean var3 = this.libraryModuleProcessor.processModules(var2);
      boolean var4 = this.extensionProcessor.processExtensions(var2);
      this.appModuleProcessor.processModules(var1, var2);
      if (!var4 && !var3) {
         if (!this.isGeneratedAppGlideModuleWritten) {
            this.isGeneratedAppGlideModuleWritten = this.appModuleProcessor.maybeWriteAppModule();
         }

         return false;
      } else if (!this.isGeneratedAppGlideModuleWritten) {
         return false;
      } else {
         throw new IllegalStateException("Cannot process annotations after writing AppGlideModule");
      }
   }
}
