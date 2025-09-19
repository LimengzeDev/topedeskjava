package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.SequencesKt;

public final class PackageFragmentProviderImpl implements PackageFragmentProviderOptimized {
   private final Collection<PackageFragmentDescriptor> packageFragments;

   public PackageFragmentProviderImpl(Collection<? extends PackageFragmentDescriptor> var1) {
      Intrinsics.checkNotNullParameter(var1, "packageFragments");
      super();
      this.packageFragments = var1;
   }

   public void collectPackageFragments(FqName var1, Collection<PackageFragmentDescriptor> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "packageFragments");
      Iterator var4 = ((Iterable)this.packageFragments).iterator();

      while(var4.hasNext()) {
         Object var3 = var4.next();
         if (Intrinsics.areEqual(((PackageFragmentDescriptor)var3).getFqName(), var1)) {
            var2.add(var3);
         }
      }

   }

   @Deprecated(
      message = "for usages use #packageFragments(FqName) at final point, for impl use #collectPackageFragments(FqName, MutableCollection<PackageFragmentDescriptor>)"
   )
   public List<PackageFragmentDescriptor> getPackageFragments(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Iterable var3 = (Iterable)this.packageFragments;
      Collection var2 = (Collection)(new ArrayList());
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         Object var5 = var4.next();
         if (Intrinsics.areEqual(((PackageFragmentDescriptor)var5).getFqName(), var1)) {
            var2.add(var5);
         }
      }

      return (List)var2;
   }

   public Collection<FqName> getSubPackagesOf(FqName var1, Function1<? super Name, Boolean> var2) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "nameFilter");
      return (Collection)SequencesKt.toList(SequencesKt.filter(SequencesKt.map(CollectionsKt.asSequence((Iterable)this.packageFragments), (Function1)null.INSTANCE), (Function1)(new Function1<FqName, Boolean>(var1) {
         final FqName $fqName;

         {
            this.$fqName = var1;
         }

         public final Boolean invoke(FqName var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            boolean var2;
            if (!var1.isRoot() && Intrinsics.areEqual(var1.parent(), this.$fqName)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }
      })));
   }

   public boolean isEmpty(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Iterable var4 = (Iterable)this.packageFragments;
      boolean var2 = var4 instanceof Collection;
      boolean var3 = true;
      if (var2 && ((Collection)var4).isEmpty()) {
         var2 = var3;
      } else {
         Iterator var5 = var4.iterator();

         while(true) {
            var2 = var3;
            if (!var5.hasNext()) {
               break;
            }

            if (Intrinsics.areEqual(((PackageFragmentDescriptor)var5.next()).getFqName(), var1)) {
               var2 = false;
               break;
            }
         }
      }

      return var2;
   }
}
