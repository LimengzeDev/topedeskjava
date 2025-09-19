package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;

public final class VisibilityUtilKt {
   public static final CallableMemberDescriptor findMemberWithMaxVisibility(Collection<? extends CallableMemberDescriptor> var0) {
      Intrinsics.checkNotNullParameter(var0, "descriptors");
      var0.isEmpty();
      CallableMemberDescriptor var1 = null;
      Iterator var2 = var0.iterator();
      CallableMemberDescriptor var4 = var1;

      while(true) {
         Integer var3;
         do {
            if (!var2.hasNext()) {
               Intrinsics.checkNotNull(var4);
               return var4;
            }

            var1 = (CallableMemberDescriptor)var2.next();
            if (var4 == null) {
               break;
            }

            var3 = DescriptorVisibilities.compare(var4.getVisibility(), var1.getVisibility());
         } while(var3 == null || var3 >= 0);

         var4 = var1;
      }
   }
}
