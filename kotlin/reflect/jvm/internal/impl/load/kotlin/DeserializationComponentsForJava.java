package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentTypeTransformer;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.CompositePackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.components.JavaResolverCache;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ModuleClassResolver;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.SingleModuleClassResolver;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JavaDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.extensions.TypeAttributeTranslators;

public final class DeserializationComponentsForJava {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final DeserializationComponents components;

   public DeserializationComponentsForJava(StorageManager var1, ModuleDescriptor var2, DeserializationConfiguration var3, JavaClassDataFinder var4, BinaryClassAnnotationAndConstantLoaderImpl var5, LazyJavaPackageFragmentProvider var6, NotFoundClasses var7, ErrorReporter var8, LookupTracker var9, ContractDeserializer var10, NewKotlinTypeChecker var11, TypeAttributeTranslators var12) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "moduleDescriptor");
      Intrinsics.checkNotNullParameter(var3, "configuration");
      Intrinsics.checkNotNullParameter(var4, "classDataFinder");
      Intrinsics.checkNotNullParameter(var5, "annotationAndConstantLoader");
      Intrinsics.checkNotNullParameter(var6, "packageFragmentProvider");
      Intrinsics.checkNotNullParameter(var7, "notFoundClasses");
      Intrinsics.checkNotNullParameter(var8, "errorReporter");
      Intrinsics.checkNotNullParameter(var9, "lookupTracker");
      Intrinsics.checkNotNullParameter(var10, "contractDeserializer");
      Intrinsics.checkNotNullParameter(var11, "kotlinTypeChecker");
      Intrinsics.checkNotNullParameter(var12, "typeAttributeTranslators");
      super();
      KotlinBuiltIns var13 = var2.getBuiltIns();
      JvmBuiltIns var22;
      if (var13 instanceof JvmBuiltIns) {
         var22 = (JvmBuiltIns)var13;
      } else {
         var22 = null;
      }

      ClassDataFinder var14;
      LocalClassifierTypeSettings var15;
      PackageFragmentProvider var16;
      Iterable var17;
      Object var19;
      AnnotationAndConstantLoader var20;
      FlexibleTypeDeserializer var21;
      label25: {
         var14 = (ClassDataFinder)var4;
         var20 = (AnnotationAndConstantLoader)var5;
         var16 = (PackageFragmentProvider)var6;
         var15 = (LocalClassifierTypeSettings)LocalClassifierTypeSettings.Default.INSTANCE;
         var21 = (FlexibleTypeDeserializer)JavaFlexibleTypeDeserializer.INSTANCE;
         var17 = (Iterable)CollectionsKt.emptyList();
         if (var22 != null) {
            var19 = var22.getCustomizer();
            if (var19 != null) {
               break label25;
            }
         }

         var19 = AdditionalClassPartsProvider.None.INSTANCE;
      }

      AdditionalClassPartsProvider var18;
      label20: {
         var18 = (AdditionalClassPartsProvider)var19;
         if (var22 != null) {
            var19 = var22.getCustomizer();
            if (var19 != null) {
               break label20;
            }
         }

         var19 = PlatformDependentDeclarationFilter.NoPlatformDependent.INSTANCE;
      }

      this.components = new DeserializationComponents(var1, var2, var3, var14, var20, var16, var15, var8, var9, var21, var17, var7, var10, var18, (PlatformDependentDeclarationFilter)var19, JvmProtoBufUtil.INSTANCE.getEXTENSION_REGISTRY(), var11, (SamConversionResolver)(new SamConversionResolverImpl(var1, (Iterable)CollectionsKt.emptyList())), (PlatformDependentTypeTransformer)null, var12.getTranslators(), 262144, (DefaultConstructorMarker)null);
   }

   public final DeserializationComponents getComponents() {
      return this.components;
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final ModuleData createModuleData(KotlinClassFinder var1, KotlinClassFinder var2, JavaClassFinder var3, String var4, ErrorReporter var5, JavaSourceElementFactory var6) {
         Intrinsics.checkNotNullParameter(var1, "kotlinClassFinder");
         Intrinsics.checkNotNullParameter(var2, "jvmBuiltInsKotlinClassFinder");
         Intrinsics.checkNotNullParameter(var3, "javaClassFinder");
         Intrinsics.checkNotNullParameter(var4, "moduleName");
         Intrinsics.checkNotNullParameter(var5, "errorReporter");
         Intrinsics.checkNotNullParameter(var6, "javaSourceElementFactory");
         StorageManager var7 = (StorageManager)(new LockBasedStorageManager("DeserializationComponentsForJava.ModuleData"));
         JvmBuiltIns var8 = new JvmBuiltIns(var7, JvmBuiltIns.Kind.FROM_DEPENDENCIES);
         StringBuilder var9 = new StringBuilder();
         var9.append('<');
         var9.append(var4);
         var9.append('>');
         Name var19 = Name.special(var9.toString());
         Intrinsics.checkNotNullExpressionValue(var19, "special(\"<$moduleName>\")");
         ModuleDescriptorImpl var20 = new ModuleDescriptorImpl(var19, var7, (KotlinBuiltIns)var8, (TargetPlatform)null, (Map)null, (Name)null, 56, (DefaultConstructorMarker)null);
         var8.setBuiltInsModule(var20);
         ModuleDescriptor var10 = (ModuleDescriptor)var20;
         var8.initialize(var10, true);
         DeserializedDescriptorResolver var22 = new DeserializedDescriptorResolver();
         SingleModuleClassResolver var11 = new SingleModuleClassResolver();
         NotFoundClasses var12 = new NotFoundClasses(var7, var10);
         LazyJavaPackageFragmentProvider var16 = DeserializationComponentsForJavaKt.makeLazyJavaPackageFragmentProvider$default(var3, var10, var7, var12, var1, var22, var5, var6, (ModuleClassResolver)var11, (PackagePartProvider)null, 512, (Object)null);
         DeserializationComponentsForJava var13 = DeserializationComponentsForJavaKt.makeDeserializationComponentsForJava(var10, var7, var12, var16, var1, var22, var5);
         var22.setComponents(var13);
         JavaResolverCache var21 = JavaResolverCache.EMPTY;
         Intrinsics.checkNotNullExpressionValue(var21, "EMPTY");
         JavaDescriptorResolver var17 = new JavaDescriptorResolver(var16, var21);
         var11.setResolver(var17);
         JvmBuiltInsPackageFragmentProvider var14 = new JvmBuiltInsPackageFragmentProvider(var7, var2, var10, var12, (AdditionalClassPartsProvider)var8.getCustomizer(), (PlatformDependentDeclarationFilter)var8.getCustomizer(), (DeserializationConfiguration)DeserializationConfiguration.Default.INSTANCE, (NewKotlinTypeChecker)NewKotlinTypeChecker.Companion.getDefault(), (SamConversionResolver)(new SamConversionResolverImpl(var7, (Iterable)CollectionsKt.emptyList())));
         var20.setDependencies(var20);
         List var18 = CollectionsKt.listOf(new PackageFragmentProviderOptimized[]{(PackageFragmentProviderOptimized)var17.getPackageFragmentProvider(), (PackageFragmentProviderOptimized)var14});
         StringBuilder var15 = new StringBuilder();
         var15.append("CompositeProvider@RuntimeModuleData for ");
         var15.append(var20);
         var20.initialize((PackageFragmentProvider)(new CompositePackageFragmentProvider(var18, var15.toString())));
         return new ModuleData(var13, var22);
      }

      public static final class ModuleData {
         private final DeserializationComponentsForJava deserializationComponentsForJava;
         private final DeserializedDescriptorResolver deserializedDescriptorResolver;

         public ModuleData(DeserializationComponentsForJava var1, DeserializedDescriptorResolver var2) {
            Intrinsics.checkNotNullParameter(var1, "deserializationComponentsForJava");
            Intrinsics.checkNotNullParameter(var2, "deserializedDescriptorResolver");
            super();
            this.deserializationComponentsForJava = var1;
            this.deserializedDescriptorResolver = var2;
         }

         public final DeserializationComponentsForJava getDeserializationComponentsForJava() {
            return this.deserializationComponentsForJava;
         }

         public final DeserializedDescriptorResolver getDeserializedDescriptorResolver() {
            return this.deserializedDescriptorResolver;
         }
      }
   }
}
