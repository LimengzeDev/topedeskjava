package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public interface ExternalOverridabilityCondition {
   Contract getContract();

   Result isOverridable(CallableDescriptor var1, CallableDescriptor var2, ClassDescriptor var3);

   public static enum Contract {
      private static final Contract[] $VALUES;
      BOTH,
      CONFLICTS_ONLY,
      SUCCESS_ONLY;

      static {
         Contract var0 = new Contract("CONFLICTS_ONLY", 0);
         CONFLICTS_ONLY = var0;
         Contract var1 = new Contract("SUCCESS_ONLY", 1);
         SUCCESS_ONLY = var1;
         Contract var2 = new Contract("BOTH", 2);
         BOTH = var2;
         $VALUES = new Contract[]{var0, var1, var2};
      }
   }

   public static enum Result {
      private static final Result[] $VALUES;
      CONFLICT,
      INCOMPATIBLE,
      OVERRIDABLE,
      UNKNOWN;

      static {
         Result var1 = new Result("OVERRIDABLE", 0);
         OVERRIDABLE = var1;
         Result var2 = new Result("CONFLICT", 1);
         CONFLICT = var2;
         Result var0 = new Result("INCOMPATIBLE", 2);
         INCOMPATIBLE = var0;
         Result var3 = new Result("UNKNOWN", 3);
         UNKNOWN = var3;
         $VALUES = new Result[]{var1, var2, var0, var3};
      }
   }
}
