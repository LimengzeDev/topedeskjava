package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentTypeTransformer;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupTracker;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolver;
import kotlin.reflect.jvm.internal.impl.resolve.sam.SamConversionResolverImpl;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoaderImpl;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassDataFinder;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ContractDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationConfiguration;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedClassDataFinder;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.FlexibleTypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.LocalClassifierTypeSettings;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.checker.NewKotlinTypeChecker;

public final class BuiltInsLoaderImpl implements BuiltInsLoader {
   private final BuiltInsResourceLoader resourceLoader = new BuiltInsResourceLoader();

   // $FF: synthetic method
   public static PackageFragmentProvider createBuiltInPackageFragmentProvider$default(BuiltInsLoaderImpl var0, StorageManager var1, ModuleDescriptor var2, Set var3, Iterable var4, PlatformDependentDeclarationFilter var5, AdditionalClassPartsProvider var6, boolean var7, Function1 var8, int var9, Object var10) {
      if ((var9 & 32) != 0) {
         var6 = (AdditionalClassPartsProvider)AdditionalClassPartsProvider.None.INSTANCE;
      }

      return var0.createBuiltInPackageFragmentProvider(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public final PackageFragmentProvider createBuiltInPackageFragmentProvider(StorageManager var1, ModuleDescriptor var2, Set<FqName> var3, Iterable<? extends ClassDescriptorFactory> var4, PlatformDependentDeclarationFilter var5, AdditionalClassPartsProvider var6, boolean var7, Function1<? super String, ? extends InputStream> var8) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "module");
      Intrinsics.checkNotNullParameter(var3, "packageFqNames");
      Intrinsics.checkNotNullParameter(var4, "classDescriptorFactories");
      Intrinsics.checkNotNullParameter(var5, "platformDependentDeclarationFilter");
      Intrinsics.checkNotNullParameter(var6, "additionalClassPartsProvider");
      Intrinsics.checkNotNullParameter(var8, "loadResource");
      Iterable var9 = (Iterable)var3;
      Collection var18 = (Collection)(new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10)));
      Iterator var10 = var9.iterator();

      while(var10.hasNext()) {
         FqName var11 = (FqName)var10.next();
         String var22 = BuiltInSerializerProtocol.INSTANCE.getBuiltInsFilePath(var11);
         InputStream var12 = (InputStream)var8.invoke(var22);
         if (var12 == null) {
            StringBuilder var15 = new StringBuilder();
            var15.append("Resource not found in classpath: ");
            var15.append(var22);
            throw new IllegalStateException(var15.toString());
         }

         var18.add(BuiltInsPackageFragmentImpl.Companion.create(var11, var1, var2, var12, var7));
      }

      List var19 = (List)var18;
      PackageFragmentProviderImpl var20 = new PackageFragmentProviderImpl((Collection)var19);
      NotFoundClasses var23 = new NotFoundClasses(var1, var2);
      DeserializationConfiguration var24 = (DeserializationConfiguration)DeserializationConfiguration.Default.INSTANCE;
      PackageFragmentProvider var21 = (PackageFragmentProvider)var20;
      ClassDataFinder var26 = (ClassDataFinder)(new DeserializedClassDataFinder(var21));
      AnnotationAndConstantLoader var13 = (AnnotationAndConstantLoader)(new AnnotationAndConstantLoaderImpl(var2, var23, (SerializerExtensionProtocol)BuiltInSerializerProtocol.INSTANCE));
      LocalClassifierTypeSettings var25 = (LocalClassifierTypeSettings)LocalClassifierTypeSettings.Default.INSTANCE;
      ErrorReporter var14 = ErrorReporter.DO_NOTHING;
      Intrinsics.checkNotNullExpressionValue(var14, "DO_NOTHING");
      DeserializationComponents var16 = new DeserializationComponents(var1, var2, var24, var26, var13, var21, var25, var14, (LookupTracker)LookupTracker.DO_NOTHING.INSTANCE, (FlexibleTypeDeserializer)FlexibleTypeDeserializer.ThrowException.INSTANCE, var4, var23, ContractDeserializer.Companion.getDEFAULT(), var6, var5, BuiltInSerializerProtocol.INSTANCE.getExtensionRegistry(), (NewKotlinTypeChecker)null, (SamConversionResolver)(new SamConversionResolverImpl(var1, (Iterable)CollectionsKt.emptyList())), (PlatformDependentTypeTransformer)null, (List)null, 851968, (DefaultConstructorMarker)null);
      Iterator var17 = var19.iterator();

      while(var17.hasNext()) {
         ((BuiltInsPackageFragmentImpl)var17.next()).initialize(var16);
      }

      return var21;
   }

   public PackageFragmentProvider createPackageFragmentProvider(StorageManager var1, ModuleDescriptor var2, Iterable<? extends ClassDescriptorFactory> var3, PlatformDependentDeclarationFilter var4, AdditionalClassPartsProvider var5, boolean var6) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "builtInsModule");
      Intrinsics.checkNotNullParameter(var3, "classDescriptorFactories");
      Intrinsics.checkNotNullParameter(var4, "platformDependentDeclarationFilter");
      Intrinsics.checkNotNullParameter(var5, "additionalClassPartsProvider");
      return this.createBuiltInPackageFragmentProvider(var1, var2, StandardNames.BUILT_INS_PACKAGE_FQ_NAMES, var3, var4, var5, var6, (Function1)(new Function1<String, InputStream>(this.resourceLoader) {
         public final String getName() {
            return "loadResource";
         }

         public final KDeclarationContainer getOwner() {
            return (KDeclarationContainer)Reflection.getOrCreateKotlinClass(BuiltInsResourceLoader.class);
         }

         public final String getSignature() {
            return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
         }

         public final InputStream invoke(String var1) {
            Intrinsics.checkNotNullParameter(var1, "p0");
            return ((BuiltInsResourceLoader)this.receiver).loadResource(var1);
         }
      }));
   }
}
