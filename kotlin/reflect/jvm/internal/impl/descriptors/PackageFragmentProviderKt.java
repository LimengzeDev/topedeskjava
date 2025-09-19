package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class PackageFragmentProviderKt {
   public static final void collectPackageFragmentsOptimizedIfPossible(PackageFragmentProvider var0, FqName var1, Collection<PackageFragmentDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "packageFragments");
      if (var0 instanceof PackageFragmentProviderOptimized) {
         ((PackageFragmentProviderOptimized)var0).collectPackageFragments(var1, var2);
      } else {
         var2.addAll((Collection)var0.getPackageFragments(var1));
      }

   }

   public static final boolean isEmpty(PackageFragmentProvider var0, FqName var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fqName");
      boolean var2;
      if (var0 instanceof PackageFragmentProviderOptimized) {
         var2 = ((PackageFragmentProviderOptimized)var0).isEmpty(var1);
      } else {
         var2 = packageFragments(var0, var1).isEmpty();
      }

      return var2;
   }

   public static final List<PackageFragmentDescriptor> packageFragments(PackageFragmentProvider var0, FqName var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fqName");
      List var2 = (List)(new ArrayList());
      collectPackageFragmentsOptimizedIfPossible(var0, var1, (Collection)var2);
      return var2;
   }
}
