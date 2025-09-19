package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.annotation.GlideExtension;
import com.squareup.javapoet.TypeSpec;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.annotation.processing.ProcessingEnvironment;
import javax.annotation.processing.RoundEnvironment;
import javax.lang.model.element.TypeElement;

final class ExtensionProcessor {
   private final GlideExtensionValidator extensionValidator;
   private final IndexerGenerator indexerGenerator;
   private final ProcessorUtil processorUtil;

   ExtensionProcessor(ProcessingEnvironment var1, ProcessorUtil var2, IndexerGenerator var3) {
      this.processorUtil = var2;
      this.indexerGenerator = var3;
      this.extensionValidator = new GlideExtensionValidator(var1, var2);
   }

   Set<String> getSupportedAnnotationTypes() {
      return Collections.singleton(GlideExtension.class.getName());
   }

   boolean processExtensions(RoundEnvironment var1) {
      List var6 = this.processorUtil.getElementsFor(GlideExtension.class, var1);
      ProcessorUtil var3 = this.processorUtil;
      StringBuilder var2 = new StringBuilder();
      var2.append("Processing types : ");
      var2.append(var6);
      var3.debugLog(var2.toString());
      Iterator var9 = var6.iterator();

      while(var9.hasNext()) {
         TypeElement var5 = (TypeElement)var9.next();
         this.extensionValidator.validateExtension(var5);
         ProcessorUtil var8 = this.processorUtil;
         StringBuilder var4 = new StringBuilder();
         var4.append("Processing elements: ");
         var4.append(var5.getEnclosedElements());
         var8.debugLog(var4.toString());
      }

      if (var6.isEmpty()) {
         return false;
      } else {
         TypeSpec var7 = this.indexerGenerator.generate(var6);
         this.processorUtil.writeIndexer(var7);
         return true;
      }
   }
}
