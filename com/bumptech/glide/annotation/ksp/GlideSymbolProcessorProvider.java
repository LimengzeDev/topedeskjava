package com.bumptech.glide.annotation.ksp;

import com.google.devtools.ksp.processing.SymbolProcessor;
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment;
import com.google.devtools.ksp.processing.SymbolProcessorProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"},
   d2 = {"Lcom/bumptech/glide/annotation/ksp/GlideSymbolProcessorProvider;", "Lcom/google/devtools/ksp/processing/SymbolProcessorProvider;", "()V", "create", "Lcom/google/devtools/ksp/processing/SymbolProcessor;", "environment", "Lcom/google/devtools/ksp/processing/SymbolProcessorEnvironment;", "javalib"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class GlideSymbolProcessorProvider implements SymbolProcessorProvider {
   public SymbolProcessor create(SymbolProcessorEnvironment var1) {
      Intrinsics.checkNotNullParameter(var1, "environment");
      return (SymbolProcessor)(new GlideSymbolProcessor(var1));
   }
}
