package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageFragmentDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public abstract class DeserializedPackageFragment extends PackageFragmentDescriptorImpl {
   private final StorageManager storageManager;

   public DeserializedPackageFragment(FqName var1, StorageManager var2, ModuleDescriptor var3) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "storageManager");
      Intrinsics.checkNotNullParameter(var3, "module");
      super(var3, var1);
      this.storageManager = var2;
   }

   public abstract ClassDataFinder getClassDataFinder();

   public boolean hasTopLevelClass(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      MemberScope var3 = this.getMemberScope();
      boolean var2;
      if (var3 instanceof DeserializedMemberScope && ((DeserializedMemberScope)var3).getClassNames$deserialization().contains(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public abstract void initialize(DeserializationComponents var1);
}
