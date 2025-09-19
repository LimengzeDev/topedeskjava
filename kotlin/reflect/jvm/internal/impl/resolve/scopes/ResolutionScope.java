package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

public interface ResolutionScope {
   ClassifierDescriptor getContributedClassifier(Name var1, LookupLocation var2);

   Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter var1, Function1<? super Name, Boolean> var2);

   Collection<? extends FunctionDescriptor> getContributedFunctions(Name var1, LookupLocation var2);

   void recordLookup(Name var1, LookupLocation var2);

   public static final class DefaultImpls {
      // $FF: synthetic method
      public static Collection getContributedDescriptors$default(ResolutionScope var0, DescriptorKindFilter var1, Function1 var2, int var3, Object var4) {
         if (var4 == null) {
            if ((var3 & 1) != 0) {
               var1 = DescriptorKindFilter.ALL;
            }

            if ((var3 & 2) != 0) {
               var2 = MemberScope.Companion.getALL_NAME_FILTER();
            }

            return var0.getContributedDescriptors(var1, var2);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
         }
      }

      public static void recordLookup(ResolutionScope var0, Name var1, LookupLocation var2) {
         Intrinsics.checkNotNullParameter(var1, "name");
         Intrinsics.checkNotNullParameter(var2, "location");
         var0.getContributedFunctions(var1, var2);
      }
   }
}
