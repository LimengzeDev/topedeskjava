package com.bumptech.glide.annotation.ksp;

import com.squareup.kotlinpoet.AnnotationSpec;
import com.squareup.kotlinpoet.FileSpec;
import com.squareup.kotlinpoet.TypeSpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0016\u0010\r\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0002J\u0016\u0010\u0011\u001a\u00020\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0002J\"\u0010\u0012\u001a\u00020\u0013*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00042\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0002J\f\u0010\u0016\u001a\u00020\u0017*\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lcom/bumptech/glide/annotation/ksp/IndexGenerator;", "", "()V", "INDEXER_NAME_PREFIX", "", "INDEX_MODULES_NAME", "MAXIMUM_FILE_NAME_LENGTH", "", "generate", "Lcom/squareup/kotlinpoet/FileSpec;", "libraryModuleNames", "", "Lcom/bumptech/glide/annotation/ksp/LibraryGlideModuleData$LibraryModuleName;", "generateNameFromLibraryModules", "libraryModuleQualifiedNames", "generateShortUUIDBasedName", "glideModuleBasedName", "generateUniqueName", "addRepeatedMember", "Lcom/squareup/kotlinpoet/AnnotationSpec$Builder;", "name", "repeatedMember", "exceedsFileSystemMaxNameLength", "", "javalib"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class IndexGenerator {
   private static final String INDEXER_NAME_PREFIX = "GlideIndexer_";
   public static final String INDEX_MODULES_NAME = "modules";
   public static final IndexGenerator INSTANCE = new IndexGenerator();
   private static final int MAXIMUM_FILE_NAME_LENGTH = 255;

   private IndexGenerator() {
   }

   private final AnnotationSpec.Builder addRepeatedMember(AnnotationSpec.Builder var1, String var2, List<String> var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append(var2);
      var4.append(" = [\n");
      var4.append(StringsKt.repeat((CharSequence)"%S,\n", var3.size()));
      var4.append(']');
      var2 = var4.toString();
      Object[] var5 = ((Collection)var3).toArray(new String[0]);
      Intrinsics.checkNotNull(var5, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      String[] var6 = (String[])var5;
      return var1.addMember(var2, Arrays.copyOf(var6, var6.length));
   }

   private final boolean exceedsFileSystemMaxNameLength(String var1) {
      boolean var2;
      if (var1.length() >= 242) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private final String generateNameFromLibraryModules(List<String> var1) {
      return CollectionsKt.joinToString$default((Iterable)var1, (CharSequence)"_", (CharSequence)"GlideIndexer_GlideModule_", (CharSequence)null, 0, (CharSequence)null, (Function1)null.INSTANCE, 28, (Object)null);
   }

   private final String generateShortUUIDBasedName(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("GlideIndexer_");
      byte[] var3 = var1.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String).getBytes(charset)");
      var1 = UUID.nameUUIDFromBytes(var3).toString();
      Intrinsics.checkNotNullExpressionValue(var1, "nameUUIDFromBytes(glideM…toByteArray()).toString()");
      var2.append(StringsKt.replace$default(var1, "-", "_", false, 4, (Object)null));
      return var2.toString();
   }

   private final String generateUniqueName(List<String> var1) {
      String var2 = this.generateNameFromLibraryModules(var1);
      String var3 = var2;
      if (this.exceedsFileSystemMaxNameLength(var2)) {
         var3 = this.generateShortUUIDBasedName(var2);
      }

      return var3;
   }

   public final FileSpec generate(List<LibraryGlideModuleData.LibraryModuleName> var1) {
      Intrinsics.checkNotNullParameter(var1, "libraryModuleNames");
      Iterable var2 = (Iterable)var1;
      Collection var3 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10)));
      Iterator var5 = var2.iterator();

      while(var5.hasNext()) {
         var3.add(((LibraryGlideModuleData.LibraryModuleName)var5.next()).getQualifiedName());
      }

      List var6 = (List)var3;
      AnnotationSpec var4 = this.addRepeatedMember(AnnotationSpec.Companion.builder(Index.class), "modules", var6).build();
      String var7 = this.generateUniqueName(var6);
      return FileSpec.Companion.builder(GlideSymbolProcessorConstants.INSTANCE.getPACKAGE_NAME(), var7).addType(TypeSpec.Companion.classBuilder(var7).addAnnotation(var4).build()).build();
   }
}
