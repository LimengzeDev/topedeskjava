package com.bumptech.glide.annotation.compiler;

import com.bumptech.glide.annotation.GlideExtension;
import com.bumptech.glide.annotation.GlideModule;
import com.squareup.javapoet.AnnotationSpec;
import com.squareup.javapoet.ClassName;
import com.squareup.javapoet.TypeSpec;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.lang.model.element.Modifier;
import javax.lang.model.element.TypeElement;

final class IndexerGenerator {
   private static final String INDEXER_NAME_PREFIX = "GlideIndexer_";
   private static final int MAXIMUM_FILE_NAME_LENGTH = 255;
   private final ProcessorUtil processorUtil;

   IndexerGenerator(ProcessorUtil var1) {
      this.processorUtil = var1;
   }

   private TypeSpec generate(List<TypeElement> var1, Class<? extends Annotation> var2) {
      AnnotationSpec.Builder var3 = AnnotationSpec.builder(Index.class);
      String var4 = getAnnotationValue(var2);
      Iterator var5 = var1.iterator();

      while(var5.hasNext()) {
         var3.addMember(var4, "$S", new Object[]{ClassName.get((TypeElement)var5.next()).toString()});
      }

      StringBuilder var11 = new StringBuilder();
      var11.append("GlideIndexer_");
      var11.append(var2.getSimpleName());
      var11.append("_");
      StringBuilder var9 = new StringBuilder(var11.toString());
      Iterator var6 = var1.iterator();

      while(var6.hasNext()) {
         var9.append(((TypeElement)var6.next()).getQualifiedName().toString().replace(".", "_"));
         var9.append("_");
      }

      String var10 = var9.substring(0, var9.length() - 1);
      String var7 = var10;
      if (var10.length() >= 242) {
         StringBuilder var8 = new StringBuilder();
         var8.append("GlideIndexer_");
         var8.append(UUID.nameUUIDFromBytes(var10.getBytes()).toString().replace("-", "_"));
         var7 = var8.toString();
      }

      return TypeSpec.classBuilder(var7).addAnnotation(var3.build()).addModifiers(new Modifier[]{Modifier.PUBLIC}).build();
   }

   private static String getAnnotationValue(Class<? extends Annotation> var0) {
      if (var0 == GlideModule.class) {
         return "modules";
      } else if (var0 == GlideExtension.class) {
         return "extensions";
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Unrecognized annotation: ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   TypeSpec generate(List<TypeElement> var1) {
      ArrayList var3 = new ArrayList();
      ArrayList var2 = new ArrayList();
      Iterator var5 = var1.iterator();

      StringBuilder var6;
      while(var5.hasNext()) {
         TypeElement var4 = (TypeElement)var5.next();
         if (this.processorUtil.isExtension(var4)) {
            var2.add(var4);
         } else {
            if (!this.processorUtil.isLibraryGlideModule(var4)) {
               var6 = new StringBuilder();
               var6.append("Unrecognized type: ");
               var6.append(var4);
               throw new IllegalArgumentException(var6.toString());
            }

            var3.add(var4);
         }
      }

      if (!var3.isEmpty() && !var2.isEmpty()) {
         var6 = new StringBuilder();
         var6.append("Given both modules and extensions, expected one or the other. Modules: ");
         var6.append(var3);
         var6.append(" Extensions: ");
         var6.append(var2);
         throw new IllegalArgumentException(var6.toString());
      } else if (!var3.isEmpty()) {
         return this.generate(var1, GlideModule.class);
      } else {
         return this.generate(var1, GlideExtension.class);
      }
   }
}
