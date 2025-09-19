package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

public interface ModuleVisibilityHelper {
   boolean isInFriendModule(DeclarationDescriptor var1, DeclarationDescriptor var2);

   public static final class EMPTY implements ModuleVisibilityHelper {
      public static final EMPTY INSTANCE = new EMPTY();

      private EMPTY() {
      }

      public boolean isInFriendModule(DeclarationDescriptor var1, DeclarationDescriptor var2) {
         Intrinsics.checkNotNullParameter(var1, "what");
         Intrinsics.checkNotNullParameter(var2, "from");
         return true;
      }
   }
}
