package com.google.devtools.ksp.processing;

import java.util.List;
import java.util.Map;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B3\b\u0016\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bBO\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0002\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"},
   d2 = {"Lcom/google/devtools/ksp/processing/SymbolProcessorEnvironment;", "", "options", "", "", "kotlinVersion", "Lkotlin/KotlinVersion;", "codeGenerator", "Lcom/google/devtools/ksp/processing/CodeGenerator;", "logger", "Lcom/google/devtools/ksp/processing/KSPLogger;", "(Ljava/util/Map;Lkotlin/KotlinVersion;Lcom/google/devtools/ksp/processing/CodeGenerator;Lcom/google/devtools/ksp/processing/KSPLogger;)V", "apiVersion", "compilerVersion", "platforms", "", "Lcom/google/devtools/ksp/processing/PlatformInfo;", "(Ljava/util/Map;Lkotlin/KotlinVersion;Lcom/google/devtools/ksp/processing/CodeGenerator;Lcom/google/devtools/ksp/processing/KSPLogger;Lkotlin/KotlinVersion;Lkotlin/KotlinVersion;Ljava/util/List;)V", "getApiVersion", "()Lkotlin/KotlinVersion;", "getCodeGenerator", "()Lcom/google/devtools/ksp/processing/CodeGenerator;", "getCompilerVersion", "getKotlinVersion", "getLogger", "()Lcom/google/devtools/ksp/processing/KSPLogger;", "getOptions", "()Ljava/util/Map;", "getPlatforms", "()Ljava/util/List;", "api"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SymbolProcessorEnvironment {
   private final KotlinVersion apiVersion;
   private final CodeGenerator codeGenerator;
   private final KotlinVersion compilerVersion;
   private final KotlinVersion kotlinVersion;
   private final KSPLogger logger;
   private final Map<String, String> options;
   private final List<PlatformInfo> platforms;

   public SymbolProcessorEnvironment(Map<String, String> var1, KotlinVersion var2, CodeGenerator var3, KSPLogger var4) {
      Intrinsics.checkNotNullParameter(var1, "options");
      Intrinsics.checkNotNullParameter(var2, "kotlinVersion");
      Intrinsics.checkNotNullParameter(var3, "codeGenerator");
      Intrinsics.checkNotNullParameter(var4, "logger");
      this(var1, var2, var3, var4, var2, var2, CollectionsKt.emptyList());
   }

   public SymbolProcessorEnvironment(Map<String, String> var1, KotlinVersion var2, CodeGenerator var3, KSPLogger var4, KotlinVersion var5, KotlinVersion var6, List<? extends PlatformInfo> var7) {
      Intrinsics.checkNotNullParameter(var1, "options");
      Intrinsics.checkNotNullParameter(var2, "kotlinVersion");
      Intrinsics.checkNotNullParameter(var3, "codeGenerator");
      Intrinsics.checkNotNullParameter(var4, "logger");
      Intrinsics.checkNotNullParameter(var5, "apiVersion");
      Intrinsics.checkNotNullParameter(var6, "compilerVersion");
      Intrinsics.checkNotNullParameter(var7, "platforms");
      super();
      this.options = var1;
      this.kotlinVersion = var2;
      this.codeGenerator = var3;
      this.logger = var4;
      this.apiVersion = var5;
      this.compilerVersion = var6;
      this.platforms = var7;
   }

   public final KotlinVersion getApiVersion() {
      return this.apiVersion;
   }

   public final CodeGenerator getCodeGenerator() {
      return this.codeGenerator;
   }

   public final KotlinVersion getCompilerVersion() {
      return this.compilerVersion;
   }

   public final KotlinVersion getKotlinVersion() {
      return this.kotlinVersion;
   }

   public final KSPLogger getLogger() {
      return this.logger;
   }

   public final Map<String, String> getOptions() {
      return this.options;
   }

   public final List<PlatformInfo> getPlatforms() {
      return this.platforms;
   }
}
