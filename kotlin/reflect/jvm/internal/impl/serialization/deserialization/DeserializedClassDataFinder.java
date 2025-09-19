package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class DeserializedClassDataFinder implements ClassDataFinder {
   private final PackageFragmentProvider packageFragmentProvider;

   public DeserializedClassDataFinder(PackageFragmentProvider var1) {
      Intrinsics.checkNotNullParameter(var1, "packageFragmentProvider");
      super();
      this.packageFragmentProvider = var1;
   }

   public ClassData findClassData(ClassId var1) {
      Intrinsics.checkNotNullParameter(var1, "classId");
      PackageFragmentProvider var3 = this.packageFragmentProvider;
      FqName var2 = var1.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var2, "classId.packageFqName");
      Iterator var4 = PackageFragmentProviderKt.packageFragments(var3, var2).iterator();

      while(var4.hasNext()) {
         PackageFragmentDescriptor var5 = (PackageFragmentDescriptor)var4.next();
         if (var5 instanceof DeserializedPackageFragment) {
            ClassData var6 = ((DeserializedPackageFragment)var5).getClassDataFinder().findClassData(var1);
            if (var6 != null) {
               return var6;
            }
         }
      }

      return null;
   }
}
