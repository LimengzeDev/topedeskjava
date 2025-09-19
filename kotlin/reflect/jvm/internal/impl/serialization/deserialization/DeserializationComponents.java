package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentTypeTransformer;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.DefaultTypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;

public final class DeserializationComponents {
   private final AdditionalClassPartsProvider additionalClassPartsProvider;
   private final AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> annotationAndConstantLoader;
   private final ClassDataFinder classDataFinder;
   private final ClassDeserializer classDeserializer;
   private final DeserializationConfiguration configuration;
   private final ContractDeserializer contractDeserializer;
   private final ErrorReporter errorReporter;
   private final ExtensionRegistryLite extensionRegistryLite;
   private final Iterable<ClassDescriptorFactory> fictitiousClassDescriptorFactories;
   private final FlexibleTypeDeserializer flexibleTypeDeserializer;
   private final NewKotlinTypeChecker kotlinTypeChecker;
   private final LocalClassifierTypeSettings localClassifierTypeSettings;
   private final LookupTracker lookupTracker;
   private final ModuleDescriptor moduleDescriptor;
   private final NotFoundClasses notFoundClasses;
   private final PackageFragmentProvider packageFragmentProvider;
   private final PlatformDependentDeclarationFilter platformDependentDeclarationFilter;
   private final PlatformDependentTypeTransformer platformDependentTypeTransformer;
   private final SamConversionResolver samConversionResolver;
   private final StorageManager storageManager;
   private final List<TypeAttributeTranslator> typeAttributeTranslators;

   public DeserializationComponents(StorageManager var1, ModuleDescriptor var2, DeserializationConfiguration var3, ClassDataFinder var4, AnnotationAndConstantLoader<? extends AnnotationDescriptor, ? extends ConstantValue<?>> var5, PackageFragmentProvider var6, LocalClassifierTypeSettings var7, ErrorReporter var8, LookupTracker var9, FlexibleTypeDeserializer var10, Iterable<? extends ClassDescriptorFactory> var11, NotFoundClasses var12, ContractDeserializer var13, AdditionalClassPartsProvider var14, PlatformDependentDeclarationFilter var15, ExtensionRegistryLite var16, NewKotlinTypeChecker var17, SamConversionResolver var18, PlatformDependentTypeTransformer var19, List<? extends TypeAttributeTranslator> var20) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "moduleDescriptor");
      Intrinsics.checkNotNullParameter(var3, "configuration");
      Intrinsics.checkNotNullParameter(var4, "classDataFinder");
      Intrinsics.checkNotNullParameter(var5, "annotationAndConstantLoader");
      Intrinsics.checkNotNullParameter(var6, "packageFragmentProvider");
      Intrinsics.checkNotNullParameter(var7, "localClassifierTypeSettings");
      Intrinsics.checkNotNullParameter(var8, "errorReporter");
      Intrinsics.checkNotNullParameter(var9, "lookupTracker");
      Intrinsics.checkNotNullParameter(var10, "flexibleTypeDeserializer");
      Intrinsics.checkNotNullParameter(var11, "fictitiousClassDescriptorFactories");
      Intrinsics.checkNotNullParameter(var12, "notFoundClasses");
      Intrinsics.checkNotNullParameter(var13, "contractDeserializer");
      Intrinsics.checkNotNullParameter(var14, "additionalClassPartsProvider");
      Intrinsics.checkNotNullParameter(var15, "platformDependentDeclarationFilter");
      Intrinsics.checkNotNullParameter(var16, "extensionRegistryLite");
      Intrinsics.checkNotNullParameter(var17, "kotlinTypeChecker");
      Intrinsics.checkNotNullParameter(var18, "samConversionResolver");
      Intrinsics.checkNotNullParameter(var19, "platformDependentTypeTransformer");
      Intrinsics.checkNotNullParameter(var20, "typeAttributeTranslators");
      super();
      this.storageManager = var1;
      this.moduleDescriptor = var2;
      this.configuration = var3;
      this.classDataFinder = var4;
      this.annotationAndConstantLoader = var5;
      this.packageFragmentProvider = var6;
      this.localClassifierTypeSettings = var7;
      this.errorReporter = var8;
      this.lookupTracker = var9;
      this.flexibleTypeDeserializer = var10;
      this.fictitiousClassDescriptorFactories = var11;
      this.notFoundClasses = var12;
      this.contractDeserializer = var13;
      this.additionalClassPartsProvider = var14;
      this.platformDependentDeclarationFilter = var15;
      this.extensionRegistryLite = var16;
      this.kotlinTypeChecker = var17;
      this.samConversionResolver = var18;
      this.platformDependentTypeTransformer = var19;
      this.typeAttributeTranslators = var20;
      this.classDeserializer = new ClassDeserializer(this);
   }

   // $FF: synthetic method
   public DeserializationComponents(StorageManager var1, ModuleDescriptor var2, DeserializationConfiguration var3, ClassDataFinder var4, AnnotationAndConstantLoader var5, PackageFragmentProvider var6, LocalClassifierTypeSettings var7, ErrorReporter var8, LookupTracker var9, FlexibleTypeDeserializer var10, Iterable var11, NotFoundClasses var12, ContractDeserializer var13, AdditionalClassPartsProvider var14, PlatformDependentDeclarationFilter var15, ExtensionRegistryLite var16, NewKotlinTypeChecker var17, SamConversionResolver var18, PlatformDependentTypeTransformer var19, List var20, int var21, DefaultConstructorMarker var22) {
      if ((var21 & 8192) != 0) {
         var14 = (AdditionalClassPartsProvider)AdditionalClassPartsProvider.None.INSTANCE;
      }

      if ((var21 & 16384) != 0) {
         var15 = (PlatformDependentDeclarationFilter)PlatformDependentDeclarationFilter.All.INSTANCE;
      }

      if ((65536 & var21) != 0) {
         var17 = (NewKotlinTypeChecker)NewKotlinTypeChecker.Companion.getDefault();
      }

      if ((262144 & var21) != 0) {
         var19 = (PlatformDependentTypeTransformer)PlatformDependentTypeTransformer.None.INSTANCE;
      }

      if ((var21 & 524288) != 0) {
         var20 = CollectionsKt.listOf(DefaultTypeAttributeTranslator.INSTANCE);
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19, var20);
   }

   public final DeserializationContext createContext(PackageFragmentDescriptor var1, NameResolver var2, TypeTable var3, VersionRequirementTable var4, BinaryVersion var5, DeserializedContainerSource var6) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      Intrinsics.checkNotNullParameter(var2, "nameResolver");
      Intrinsics.checkNotNullParameter(var3, "typeTable");
      Intrinsics.checkNotNullParameter(var4, "versionRequirementTable");
      Intrinsics.checkNotNullParameter(var5, "metadataVersion");
      return new DeserializationContext(this, var2, (DeclarationDescriptor)var1, var3, var4, var5, var6, (TypeDeserializer)null, CollectionsKt.emptyList());
   }

   public final ClassDescriptor deserializeClass(ClassId var1) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      return ClassDeserializer.deserializeClass$default(this.classDeserializer, var1, (ClassData)null, 2, (Object)null);
   }

   public final AdditionalClassPartsProvider getAdditionalClassPartsProvider() {
      return this.additionalClassPartsProvider;
   }

   public final AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> getAnnotationAndConstantLoader() {
      return this.annotationAndConstantLoader;
   }

   public final ClassDataFinder getClassDataFinder() {
      return this.classDataFinder;
   }

   public final ClassDeserializer getClassDeserializer() {
      return this.classDeserializer;
   }

   public final DeserializationConfiguration getConfiguration() {
      return this.configuration;
   }

   public final ContractDeserializer getContractDeserializer() {
      return this.contractDeserializer;
   }

   public final ErrorReporter getErrorReporter() {
      return this.errorReporter;
   }

   public final ExtensionRegistryLite getExtensionRegistryLite() {
      return this.extensionRegistryLite;
   }

   public final Iterable<ClassDescriptorFactory> getFictitiousClassDescriptorFactories() {
      return this.fictitiousClassDescriptorFactories;
   }

   public final FlexibleTypeDeserializer getFlexibleTypeDeserializer() {
      return this.flexibleTypeDeserializer;
   }

   public final NewKotlinTypeChecker getKotlinTypeChecker() {
      return this.kotlinTypeChecker;
   }

   public final LocalClassifierTypeSettings getLocalClassifierTypeSettings() {
      return this.localClassifierTypeSettings;
   }

   public final LookupTracker getLookupTracker() {
      return this.lookupTracker;
   }

   public final ModuleDescriptor getModuleDescriptor() {
      return this.moduleDescriptor;
   }

   public final NotFoundClasses getNotFoundClasses() {
      return this.notFoundClasses;
   }

   public final PackageFragmentProvider getPackageFragmentProvider() {
      return this.packageFragmentProvider;
   }

   public final PlatformDependentDeclarationFilter getPlatformDependentDeclarationFilter() {
      return this.platformDependentDeclarationFilter;
   }

   public final PlatformDependentTypeTransformer getPlatformDependentTypeTransformer() {
      return this.platformDependentTypeTransformer;
   }

   public final StorageManager getStorageManager() {
      return this.storageManager;
   }

   public final List<TypeAttributeTranslator> getTypeAttributeTranslators() {
      return this.typeAttributeTranslators;
   }
}
