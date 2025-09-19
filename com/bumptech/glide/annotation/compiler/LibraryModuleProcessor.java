package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.annotation.GlideModule;
import com.squareup.javapoet.TypeSpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.element.TypeElement;

final class LibraryModuleProcessor {
   private final IndexerGenerator indexerGenerator;
   private final ProcessorUtil processorUtil;

   LibraryModuleProcessor(ProcessorUtil var1, IndexerGenerator var2) {
      this.processorUtil = var1;
      this.indexerGenerator = var2;
   }

   Set<String> getSupportedAnnotationTypes() {
      return Collections.singleton(GlideModule.class.getName());
   }

   boolean processModules(RoundEnvironment var1) {
      ArrayList var2 = new ArrayList();
      Iterator var3 = this.processorUtil.getElementsFor(GlideModule.class, var1).iterator();

      while(var3.hasNext()) {
         TypeElement var4 = (TypeElement)var3.next();
         if (!this.processorUtil.isAppGlideModule(var4)) {
            if (!this.processorUtil.isLibraryGlideModule(var4)) {
               StringBuilder var7 = new StringBuilder();
               var7.append("@GlideModule can only be applied to LibraryGlideModule and AppGlideModule implementations, not: ");
               var7.append(var4);
               throw new IllegalStateException(var7.toString());
            }

            var2.add(var4);
         }
      }

      ProcessorUtil var5 = this.processorUtil;
      StringBuilder var8 = new StringBuilder();
      var8.append("got child modules: ");
      var8.append(var2);
      var5.debugLog(var8.toString());
      if (var2.isEmpty()) {
         return false;
      } else {
         TypeSpec var6 = this.indexerGenerator.generate(var2);
         this.processorUtil.writeIndexer(var6);
         this.processorUtil.debugLog("Wrote an Indexer this round, skipping the app module to ensure all indexers are found");
         return true;
      }
   }
}
