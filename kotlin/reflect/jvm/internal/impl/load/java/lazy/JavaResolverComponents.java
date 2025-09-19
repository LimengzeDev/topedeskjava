package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.load.java.AnnotationTypeQualifierResolver;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassesTracker;
import kotlin.reflect.jvm.internal.impl.load.java.JavaModuleAnnotationsProvider;
import kotlin.reflect.jvm.internal.impl.load.java.JavaTypeEnhancementState;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaPropertyInitializerEvaluator;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.components.SignaturePropagator;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinClassFinder;
import kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;

public final class JavaResolverComponents {
   private final AnnotationTypeQualifierResolver annotationTypeQualifierResolver;
   private final DeserializedDescriptorResolver deserializedDescriptorResolver;
   private final ErrorReporter errorReporter;
   private final JavaClassFinder finder;
   private final JavaClassesTracker javaClassesTracker;
   private final JavaModuleAnnotationsProvider javaModuleResolver;
   private final JavaPropertyInitializerEvaluator javaPropertyInitializerEvaluator;
   private final JavaResolverCache javaResolverCache;
   private final JavaTypeEnhancementState javaTypeEnhancementState;
   private final KotlinClassFinder kotlinClassFinder;
   private final NewKotlinTypeChecker kotlinTypeChecker;
   private final LookupTracker lookupTracker;
   private final ModuleDescriptor module;
   private final ModuleClassResolver moduleClassResolver;
   private final PackagePartProvider packagePartProvider;
   private final ReflectionTypes reflectionTypes;
   private final SamConversionResolver samConversionResolver;
   private final JavaResolverSettings settings;
   private final SignatureEnhancement signatureEnhancement;
   private final SignaturePropagator signaturePropagator;
   private final JavaSourceElementFactory sourceElementFactory;
   private final StorageManager storageManager;
   private final SupertypeLoopChecker supertypeLoopChecker;
   private final SyntheticJavaPartsProvider syntheticPartsProvider;

   public JavaResolverComponents(StorageManager var1, JavaClassFinder var2, KotlinClassFinder var3, DeserializedDescriptorResolver var4, SignaturePropagator var5, ErrorReporter var6, JavaResolverCache var7, JavaPropertyInitializerEvaluator var8, SamConversionResolver var9, JavaSourceElementFactory var10, ModuleClassResolver var11, PackagePartProvider var12, SupertypeLoopChecker var13, LookupTracker var14, ModuleDescriptor var15, ReflectionTypes var16, AnnotationTypeQualifierResolver var17, SignatureEnhancement var18, JavaClassesTracker var19, JavaResolverSettings var20, NewKotlinTypeChecker var21, JavaTypeEnhancementState var22, JavaModuleAnnotationsProvider var23, SyntheticJavaPartsProvider var24) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "finder");
      Intrinsics.checkNotNullParameter(var3, "kotlinClassFinder");
      Intrinsics.checkNotNullParameter(var4, "deserializedDescriptorResolver");
      Intrinsics.checkNotNullParameter(var5, "signaturePropagator");
      Intrinsics.checkNotNullParameter(var6, "errorReporter");
      Intrinsics.checkNotNullParameter(var7, "javaResolverCache");
      Intrinsics.checkNotNullParameter(var8, "javaPropertyInitializerEvaluator");
      Intrinsics.checkNotNullParameter(var9, "samConversionResolver");
      Intrinsics.checkNotNullParameter(var10, "sourceElementFactory");
      Intrinsics.checkNotNullParameter(var11, "moduleClassResolver");
      Intrinsics.checkNotNullParameter(var12, "packagePartProvider");
      Intrinsics.checkNotNullParameter(var13, "supertypeLoopChecker");
      Intrinsics.checkNotNullParameter(var14, "lookupTracker");
      Intrinsics.checkNotNullParameter(var15, "module");
      Intrinsics.checkNotNullParameter(var16, "reflectionTypes");
      Intrinsics.checkNotNullParameter(var17, "annotationTypeQualifierResolver");
      Intrinsics.checkNotNullParameter(var18, "signatureEnhancement");
      Intrinsics.checkNotNullParameter(var19, "javaClassesTracker");
      Intrinsics.checkNotNullParameter(var20, "settings");
      Intrinsics.checkNotNullParameter(var21, "kotlinTypeChecker");
      Intrinsics.checkNotNullParameter(var22, "javaTypeEnhancementState");
      Intrinsics.checkNotNullParameter(var23, "javaModuleResolver");
      Intrinsics.checkNotNullParameter(var24, "syntheticPartsProvider");
      super();
      this.storageManager = var1;
      this.finder = var2;
      this.kotlinClassFinder = var3;
      this.deserializedDescriptorResolver = var4;
      this.signaturePropagator = var5;
      this.errorReporter = var6;
      this.javaResolverCache = var7;
      this.javaPropertyInitializerEvaluator = var8;
      this.samConversionResolver = var9;
      this.sourceElementFactory = var10;
      this.moduleClassResolver = var11;
      this.packagePartProvider = var12;
      this.supertypeLoopChecker = var13;
      this.lookupTracker = var14;
      this.module = var15;
      this.reflectionTypes = var16;
      this.annotationTypeQualifierResolver = var17;
      this.signatureEnhancement = var18;
      this.javaClassesTracker = var19;
      this.settings = var20;
      this.kotlinTypeChecker = var21;
      this.javaTypeEnhancementState = var22;
      this.javaModuleResolver = var23;
      this.syntheticPartsProvider = var24;
   }

   // $FF: synthetic method
   public JavaResolverComponents(StorageManager var1, JavaClassFinder var2, KotlinClassFinder var3, DeserializedDescriptorResolver var4, SignaturePropagator var5, ErrorReporter var6, JavaResolverCache var7, JavaPropertyInitializerEvaluator var8, SamConversionResolver var9, JavaSourceElementFactory var10, ModuleClassResolver var11, PackagePartProvider var12, SupertypeLoopChecker var13, LookupTracker var14, ModuleDescriptor var15, ReflectionTypes var16, AnnotationTypeQualifierResolver var17, SignatureEnhancement var18, JavaClassesTracker var19, JavaResolverSettings var20, NewKotlinTypeChecker var21, JavaTypeEnhancementState var22, JavaModuleAnnotationsProvider var23, SyntheticJavaPartsProvider var24, int var25, DefaultConstructorMarker var26) {
      if ((var25 & 8388608) != 0) {
         var24 = (SyntheticJavaPartsProvider)SyntheticJavaPartsProvider.Companion.getEMPTY();
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20, var21, var22, var23, var24);
   }

   public final AnnotationTypeQualifierResolver getAnnotationTypeQualifierResolver() {
      return this.annotationTypeQualifierResolver;
   }

   public final DeserializedDescriptorResolver getDeserializedDescriptorResolver() {
      return this.deserializedDescriptorResolver;
   }

   public final ErrorReporter getErrorReporter() {
      return this.errorReporter;
   }

   public final JavaClassFinder getFinder() {
      return this.finder;
   }

   public final JavaClassesTracker getJavaClassesTracker() {
      return this.javaClassesTracker;
   }

   public final JavaModuleAnnotationsProvider getJavaModuleResolver() {
      return this.javaModuleResolver;
   }

   public final JavaPropertyInitializerEvaluator getJavaPropertyInitializerEvaluator() {
      return this.javaPropertyInitializerEvaluator;
   }

   public final JavaResolverCache getJavaResolverCache() {
      return this.javaResolverCache;
   }

   public final JavaTypeEnhancementState getJavaTypeEnhancementState() {
      return this.javaTypeEnhancementState;
   }

   public final KotlinClassFinder getKotlinClassFinder() {
      return this.kotlinClassFinder;
   }

   public final NewKotlinTypeChecker getKotlinTypeChecker() {
      return this.kotlinTypeChecker;
   }

   public final LookupTracker getLookupTracker() {
      return this.lookupTracker;
   }

   public final ModuleDescriptor getModule() {
      return this.module;
   }

   public final ModuleClassResolver getModuleClassResolver() {
      return this.moduleClassResolver;
   }

   public final PackagePartProvider getPackagePartProvider() {
      return this.packagePartProvider;
   }

   public final ReflectionTypes getReflectionTypes() {
      return this.reflectionTypes;
   }

   public final JavaResolverSettings getSettings() {
      return this.settings;
   }

   public final SignatureEnhancement getSignatureEnhancement() {
      return this.signatureEnhancement;
   }

   public final SignaturePropagator getSignaturePropagator() {
      return this.signaturePropagator;
   }

   public final JavaSourceElementFactory getSourceElementFactory() {
      return this.sourceElementFactory;
   }

   public final StorageManager getStorageManager() {
      return this.storageManager;
   }

   public final SupertypeLoopChecker getSupertypeLoopChecker() {
      return this.supertypeLoopChecker;
   }

   public final SyntheticJavaPartsProvider getSyntheticPartsProvider() {
      return this.syntheticPartsProvider;
   }

   public final JavaResolverComponents replace(JavaResolverCache var1) {
      Intrinsics.checkNotNullParameter(var1, "javaResolverCache");
      return new JavaResolverComponents(this.storageManager, this.finder, this.kotlinClassFinder, this.deserializedDescriptorResolver, this.signaturePropagator, this.errorReporter, var1, this.javaPropertyInitializerEvaluator, this.samConversionResolver, this.sourceElementFactory, this.moduleClassResolver, this.packagePartProvider, this.supertypeLoopChecker, this.lookupTracker, this.module, this.reflectionTypes, this.annotationTypeQualifierResolver, this.signatureEnhancement, this.javaClassesTracker, this.settings, this.kotlinTypeChecker, this.javaTypeEnhancementState, this.javaModuleResolver, (SyntheticJavaPartsProvider)null, 8388608, (DefaultConstructorMarker)null);
   }
}
