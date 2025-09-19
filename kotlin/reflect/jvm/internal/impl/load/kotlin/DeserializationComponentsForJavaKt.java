package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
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
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverComponents;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.ModuleClassResolver;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.JavaTypeEnhancement;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.SyntheticJavaPartsProvider;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.DefaultTypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.extensions.TypeAttributeTranslators;

public final class DeserializationComponentsForJavaKt {
   public static final DeserializationComponentsForJava makeDeserializationComponentsForJava(ModuleDescriptor var0, StorageManager var1, NotFoundClasses var2, LazyJavaPackageFragmentProvider var3, KotlinClassFinder var4, DeserializedDescriptorResolver var5, ErrorReporter var6) {
      Intrinsics.checkNotNullParameter(var0, "module");
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "notFoundClasses");
      Intrinsics.checkNotNullParameter(var3, "lazyJavaPackageFragmentProvider");
      Intrinsics.checkNotNullParameter(var4, "reflectKotlinClassFinder");
      Intrinsics.checkNotNullParameter(var5, "deserializedDescriptorResolver");
      Intrinsics.checkNotNullParameter(var6, "errorReporter");
      JavaClassDataFinder var7 = new JavaClassDataFinder(var4, var5);
      BinaryClassAnnotationAndConstantLoaderImpl var8 = new BinaryClassAnnotationAndConstantLoaderImpl(var0, var2, var1, var4);
      return new DeserializationComponentsForJava(var1, var0, (DeserializationConfiguration)DeserializationConfiguration.Default.INSTANCE, var7, var8, var3, var2, var6, (LookupTracker)LookupTracker.DO_NOTHING.INSTANCE, ContractDeserializer.Companion.getDEFAULT(), (NewKotlinTypeChecker)NewKotlinTypeChecker.Companion.getDefault(), new TypeAttributeTranslators(CollectionsKt.listOf(DefaultTypeAttributeTranslator.INSTANCE)));
   }

   public static final LazyJavaPackageFragmentProvider makeLazyJavaPackageFragmentProvider(JavaClassFinder var0, ModuleDescriptor var1, StorageManager var2, NotFoundClasses var3, KotlinClassFinder var4, DeserializedDescriptorResolver var5, ErrorReporter var6, JavaSourceElementFactory var7, ModuleClassResolver var8, PackagePartProvider var9) {
      Intrinsics.checkNotNullParameter(var0, "javaClassFinder");
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "storageManager");
      Intrinsics.checkNotNullParameter(var3, "notFoundClasses");
      Intrinsics.checkNotNullParameter(var4, "reflectKotlinClassFinder");
      Intrinsics.checkNotNullParameter(var5, "deserializedDescriptorResolver");
      Intrinsics.checkNotNullParameter(var6, "errorReporter");
      Intrinsics.checkNotNullParameter(var7, "javaSourceElementFactory");
      Intrinsics.checkNotNullParameter(var8, "singleModuleClassResolver");
      Intrinsics.checkNotNullParameter(var9, "packagePartProvider");
      SignaturePropagator var10 = SignaturePropagator.DO_NOTHING;
      Intrinsics.checkNotNullExpressionValue(var10, "DO_NOTHING");
      JavaResolverCache var11 = JavaResolverCache.EMPTY;
      Intrinsics.checkNotNullExpressionValue(var11, "EMPTY");
      return new LazyJavaPackageFragmentProvider(new JavaResolverComponents(var2, var0, var4, var5, var10, var6, var11, (JavaPropertyInitializerEvaluator)JavaPropertyInitializerEvaluator.DoNothing.INSTANCE, (SamConversionResolver)(new SamConversionResolverImpl(var2, (Iterable)CollectionsKt.emptyList())), var7, var8, var9, (SupertypeLoopChecker)SupertypeLoopChecker.EMPTY.INSTANCE, (LookupTracker)LookupTracker.DO_NOTHING.INSTANCE, var1, new ReflectionTypes(var1, var3), new AnnotationTypeQualifierResolver(JavaTypeEnhancementState.Companion.getDEFAULT()), new SignatureEnhancement(new JavaTypeEnhancement((JavaResolverSettings)JavaResolverSettings.Default.INSTANCE)), (JavaClassesTracker)JavaClassesTracker.Default.INSTANCE, (JavaResolverSettings)JavaResolverSettings.Default.INSTANCE, (NewKotlinTypeChecker)NewKotlinTypeChecker.Companion.getDefault(), JavaTypeEnhancementState.Companion.getDEFAULT(), (JavaModuleAnnotationsProvider)(new JavaModuleAnnotationsProvider() {
         public List<JavaAnnotation> getAnnotationsForModuleOwnerOfClass(ClassId var1) {
            Intrinsics.checkNotNullParameter(var1, "classId");
            return null;
         }
      }), (SyntheticJavaPartsProvider)null, 8388608, (DefaultConstructorMarker)null));
   }

   // $FF: synthetic method
   public static LazyJavaPackageFragmentProvider makeLazyJavaPackageFragmentProvider$default(JavaClassFinder var0, ModuleDescriptor var1, StorageManager var2, NotFoundClasses var3, KotlinClassFinder var4, DeserializedDescriptorResolver var5, ErrorReporter var6, JavaSourceElementFactory var7, ModuleClassResolver var8, PackagePartProvider var9, int var10, Object var11) {
      if ((var10 & 512) != 0) {
         var9 = (PackagePartProvider)PackagePartProvider.Empty.INSTANCE;
      }

      return makeLazyJavaPackageFragmentProvider(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }
}
