package com.bumptech.glide.annotation.ksp;

import com.squareup.kotlinpoet.ClassName;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"},
   d2 = {"Lcom/bumptech/glide/annotation/ksp/AppGlideModuleConstants;", "", "()V", "CONTEXT_CLASS_NAME", "Lcom/squareup/kotlinpoet/ClassName;", "getCONTEXT_CLASS_NAME$javalib", "()Lcom/squareup/kotlinpoet/ClassName;", "CONTEXT_NAME", "", "CONTEXT_PACKAGE", "CONTEXT_QUALIFIED_NAME", "GENERATED_ROOT_MODULE_PACKAGE_NAME", "GLIDE_PACKAGE_NAME", "INVALID_EXCLUDES_ANNOTATION_MESSAGE", "INVALID_MODULE_MESSAGE", "javalib"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AppGlideModuleConstants {
   private static final ClassName CONTEXT_CLASS_NAME = new ClassName("android.content", new String[]{"Context"});
   private static final String CONTEXT_NAME = "Context";
   private static final String CONTEXT_PACKAGE = "android.content";
   public static final String CONTEXT_QUALIFIED_NAME = "android.content.Context";
   public static final String GENERATED_ROOT_MODULE_PACKAGE_NAME = "com.bumptech.glide";
   public static final String GLIDE_PACKAGE_NAME = "com.bumptech.glide";
   public static final AppGlideModuleConstants INSTANCE = new AppGlideModuleConstants();
   public static final String INVALID_EXCLUDES_ANNOTATION_MESSAGE = "\n     @Excludes on %s is invalid. The value argument of your @Excludes annotation must be set to \n     either a single LibraryGlideModule class or a non-empty list of LibraryGlideModule classes. \n     Remove the annotation if you do not wish to exclude any LibraryGlideModules. Include each \n     LibraryGlideModule you do wish to exclude exactly once. Do not put types other than \n     LibraryGlideModules in the argument list";
   public static final String INVALID_MODULE_MESSAGE = "Your AppGlideModule must have at least one constructor that has either no parameters or accepts only a Context.";

   private AppGlideModuleConstants() {
   }

   public final ClassName getCONTEXT_CLASS_NAME$javalib() {
      return CONTEXT_CLASS_NAME;
   }
}
