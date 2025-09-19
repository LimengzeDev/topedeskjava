package kotlin.reflect.jvm.internal.impl.util;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

public abstract class AbstractModifierChecks {
   public final CheckResult check(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      Iterator var2 = this.getChecks$descriptors().iterator();

      Checks var3;
      do {
         if (!var2.hasNext()) {
            return (CheckResult)CheckResult.IllegalFunctionName.INSTANCE;
         }

         var3 = (Checks)var2.next();
      } while(!var3.isApplicable(var1));

      return var3.checkAll(var1);
   }

   public abstract List<Checks> getChecks$descriptors();
}
