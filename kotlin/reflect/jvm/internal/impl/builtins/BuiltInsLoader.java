package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public interface BuiltInsLoader {
   Companion Companion = BuiltInsLoader.Companion.$$INSTANCE;

   PackageFragmentProvider createPackageFragmentProvider(StorageManager var1, ModuleDescriptor var2, Iterable<? extends ClassDescriptorFactory> var3, PlatformDependentDeclarationFilter var4, AdditionalClassPartsProvider var5, boolean var6);

   public static final class Companion {
      static final Companion $$INSTANCE = new Companion();
      private static final Lazy<BuiltInsLoader> Instance$delegate;

      static {
         Instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0)null.INSTANCE);
      }

      private Companion() {
      }

      public final BuiltInsLoader getInstance() {
         return (BuiltInsLoader)Instance$delegate.getValue();
      }
   }
}
