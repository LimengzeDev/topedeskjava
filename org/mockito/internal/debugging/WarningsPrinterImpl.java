package org.mockito.internal.debugging;

import java.util.List;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.invocation.Invocation;

public class WarningsPrinterImpl {
   private final WarningsFinder finder;
   private final boolean warnAboutUnstubbed;

   public WarningsPrinterImpl(List<Invocation> var1, List<InvocationMatcher> var2, boolean var3) {
      this(var3, new WarningsFinder(var1, var2));
   }

   WarningsPrinterImpl(boolean var1, WarningsFinder var2) {
      this.warnAboutUnstubbed = var1;
      this.finder = var2;
   }

   public String print() {
      LoggingListener var1 = new LoggingListener(this.warnAboutUnstubbed);
      this.finder.find(var1);
      return var1.getStubbingInfo();
   }
}
