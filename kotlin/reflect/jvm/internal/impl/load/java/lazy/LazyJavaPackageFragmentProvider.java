package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.CacheWithNotNullValues;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

public final class LazyJavaPackageFragmentProvider implements PackageFragmentProviderOptimized {
   private final LazyJavaResolverContext c;
   private final CacheWithNotNullValues<FqName, LazyJavaPackageFragment> packageFragments;

   public LazyJavaPackageFragmentProvider(JavaResolverComponents var1) {
      Intrinsics.checkNotNullParameter(var1, "components");
      super();
      LazyJavaResolverContext var2 = new LazyJavaResolverContext(var1, (TypeParameterResolver)TypeParameterResolver.EMPTY.INSTANCE, LazyKt.lazyOf((Object)null));
      this.c = var2;
      this.packageFragments = var2.getStorageManager().createCacheWithNotNullValues();
   }

   private final LazyJavaPackageFragment getPackageFragment(FqName var1) {
      JavaPackage var2 = JavaClassFinder.DefaultImpls.findPackage$default(this.c.getComponents().getFinder(), var1, false, 2, (Object)null);
      return var2 == null ? null : (LazyJavaPackageFragment)this.packageFragments.computeIfAbsent(var1, (Function0)(new Function0<LazyJavaPackageFragment>(this, var2) {
         final JavaPackage $jPackage;
         final LazyJavaPackageFragmentProvider this$0;

         {
            this.this$0 = var1;
            this.$jPackage = var2;
         }

         public final LazyJavaPackageFragment invoke() {
            return new LazyJavaPackageFragment(this.this$0.c, this.$jPackage);
         }
      }));
   }

   public void collectPackageFragments(FqName var1, Collection<PackageFragmentDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "packageFragments");
      CollectionsKt.addIfNotNull(var2, this.getPackageFragment(var1));
   }

   @Deprecated(
      message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)"
   )
   public List<LazyJavaPackageFragment> getPackageFragments(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return kotlin.collections.CollectionsKt.listOfNotNull(this.getPackageFragment(var1));
   }

   public List<FqName> getSubPackagesOf(FqName var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      LazyJavaPackageFragment var3 = this.getPackageFragment(var1);
      List var4;
      if (var3 != null) {
         var4 = var3.getSubPackageFqNames$descriptors_jvm();
      } else {
         var4 = null;
      }

      List var5 = var4;
      if (var4 == null) {
         var5 = kotlin.collections.CollectionsKt.emptyList();
      }

      return var5;
   }

   public boolean isEmpty(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      JavaClassFinder var3 = this.c.getComponents().getFinder();
      boolean var2 = false;
      if (JavaClassFinder.DefaultImpls.findPackage$default(var3, var1, false, 2, (Object)null) == null) {
         var2 = true;
      }

      return var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("LazyJavaPackageFragmentProvider of module ");
      var1.append(this.c.getComponents().getModule());
      return var1.toString();
   }
}
