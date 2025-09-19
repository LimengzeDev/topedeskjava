package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public interface PackageViewDescriptorFactory {
   Companion Companion = PackageViewDescriptorFactory.Companion.$$INSTANCE;

   PackageViewDescriptor compute(ModuleDescriptorImpl var1, FqName var2, StorageManager var3);

   public static final class Companion {
      static final Companion $$INSTANCE = new Companion();
      private static final ModuleCapability<PackageViewDescriptorFactory> CAPABILITY = new ModuleCapability("PackageViewDescriptorFactory");

      private Companion() {
      }

      public final ModuleCapability<PackageViewDescriptorFactory> getCAPABILITY() {
         return CAPABILITY;
      }
   }

   public static final class Default implements PackageViewDescriptorFactory {
      public static final Default INSTANCE = new Default();

      private Default() {
      }

      public PackageViewDescriptor compute(ModuleDescriptorImpl var1, FqName var2, StorageManager var3) {
         Intrinsics.checkNotNullParameter(var1, "module");
         Intrinsics.checkNotNullParameter(var2, "fqName");
         Intrinsics.checkNotNullParameter(var3, "storageManager");
         return (PackageViewDescriptor)(new LazyPackageViewDescriptorImpl(var1, var2, var3));
      }
   }
}
