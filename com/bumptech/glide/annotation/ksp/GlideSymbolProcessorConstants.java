package com.bumptech.glide.annotation.ksp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/bumptech/glide/annotation/ksp/GlideSymbolProcessorConstants;", "", "()V", "DUPLICATE_LIBRARY_MODULE_ERROR", "", "INVALID_ANNOTATED_CLASS", "JAVA_ANNOTATION_PACKAGE_NAME", "getJAVA_ANNOTATION_PACKAGE_NAME", "()Ljava/lang/String;", "PACKAGE_NAME", "getPACKAGE_NAME", "SINGLE_APP_MODULE_ERROR", "javalib"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class GlideSymbolProcessorConstants {
   public static final String DUPLICATE_LIBRARY_MODULE_ERROR = "LibraryGlideModules %s are included more than once, keeping only one!";
   public static final GlideSymbolProcessorConstants INSTANCE = new GlideSymbolProcessorConstants();
   public static final String INVALID_ANNOTATED_CLASS = "@GlideModule annotated classes must implement AppGlideModule or LibraryGlideModule: %s";
   private static final String JAVA_ANNOTATION_PACKAGE_NAME;
   private static final String PACKAGE_NAME;
   public static final String SINGLE_APP_MODULE_ERROR = "You can have at most one AppGlideModule, but found: %s";

   static {
      String var0 = GlideSymbolProcessor.class.getPackage().getName();
      Intrinsics.checkNotNullExpressionValue(var0, "GlideSymbolProcessor::class.java.`package`.name");
      PACKAGE_NAME = var0;
      JAVA_ANNOTATION_PACKAGE_NAME = "com.bumptech.glide.annotation.compiler";
   }

   private GlideSymbolProcessorConstants() {
   }

   public final String getJAVA_ANNOTATION_PACKAGE_NAME() {
      return JAVA_ANNOTATION_PACKAGE_NAME;
   }

   public final String getPACKAGE_NAME() {
      return PACKAGE_NAME;
   }
}
