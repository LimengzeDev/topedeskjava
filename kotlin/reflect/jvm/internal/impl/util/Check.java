package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

public interface Check {
   boolean check(FunctionDescriptor var1);

   String getDescription();

   String invoke(FunctionDescriptor var1);

   public static final class DefaultImpls {
      public static String invoke(Check var0, FunctionDescriptor var1) {
         Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
         String var2;
         if (!var0.check(var1)) {
            var2 = var0.getDescription();
         } else {
            var2 = null;
         }

         return var2;
      }
   }
}
