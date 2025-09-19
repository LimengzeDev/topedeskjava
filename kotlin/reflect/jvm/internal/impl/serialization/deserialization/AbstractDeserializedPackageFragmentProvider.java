package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

public abstract class AbstractDeserializedPackageFragmentProvider implements PackageFragmentProviderOptimized {
   protected DeserializationComponents components;
   private final KotlinMetadataFinder finder;
   private final MemoizedFunctionToNullable<FqName, PackageFragmentDescriptor> fragments;
   private final ModuleDescriptor moduleDescriptor;
   private final StorageManager storageManager;

   public AbstractDeserializedPackageFragmentProvider(StorageManager var1, KotlinMetadataFinder var2, ModuleDescriptor var3) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "finder");
      Intrinsics.checkNotNullParameter(var3, "moduleDescriptor");
      super();
      this.storageManager = var1;
      this.finder = var2;
      this.moduleDescriptor = var3;
      this.fragments = var1.createMemoizedFunctionWithNullableValues((Function1)(new Function1<FqName, PackageFragmentDescriptor>(this) {
         final AbstractDeserializedPackageFragmentProvider this$0;

         {
            this.this$0 = var1;
         }

         public final PackageFragmentDescriptor invoke(FqName var1) {
            Intrinsics.checkNotNullParameter(var1, "fqName");
            DeserializedPackageFragment var2 = this.this$0.findPackage(var1);
            if (var2 != null) {
               var2.initialize(this.this$0.getComponents());
            } else {
               var2 = null;
            }

            return (PackageFragmentDescriptor)var2;
         }
      }));
   }

   public void collectPackageFragments(FqName var1, Collection<PackageFragmentDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "packageFragments");
      CollectionsKt.addIfNotNull(var2, this.fragments.invoke(var1));
   }

   protected abstract DeserializedPackageFragment findPackage(FqName var1);

   protected final DeserializationComponents getComponents() {
      DeserializationComponents var1 = this.components;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("components");
         return null;
      }
   }

   protected final KotlinMetadataFinder getFinder() {
      return this.finder;
   }

   protected final ModuleDescriptor getModuleDescriptor() {
      return this.moduleDescriptor;
   }

   @Deprecated(
      message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)"
   )
   public List<PackageFragmentDescriptor> getPackageFragments(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return kotlin.collections.CollectionsKt.listOfNotNull(this.fragments.invoke(var1));
   }

   protected final StorageManager getStorageManager() {
      return this.storageManager;
   }

   public Collection<FqName> getSubPackagesOf(FqName var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      return (Collection)SetsKt.emptySet();
   }

   public boolean isEmpty(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      PackageFragmentDescriptor var3;
      if (this.fragments.isComputed(var1)) {
         var3 = (PackageFragmentDescriptor)this.fragments.invoke(var1);
      } else {
         var3 = (PackageFragmentDescriptor)this.findPackage(var1);
      }

      boolean var2;
      if (var3 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected final void setComponents(DeserializationComponents var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.components = var1;
   }
}
