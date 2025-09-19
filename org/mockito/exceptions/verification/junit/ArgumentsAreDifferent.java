package org.mockito.exceptions.verification.junit;

import junit.framework.ComparisonFailure;
import org.mockito.internal.exceptions.stacktrace.ConditionalStackTraceFilter;
import org.mockito.internal.util.StringUtil;

public class ArgumentsAreDifferent extends ComparisonFailure {
   private static final long serialVersionUID = 1L;
   private final String message;
   private final StackTraceElement[] unfilteredStackTrace;

   public ArgumentsAreDifferent(String var1, String var2, String var3) {
      super(var1, var2, var3);
      this.message = var1;
      this.unfilteredStackTrace = this.getStackTrace();
      (new ConditionalStackTraceFilter()).filter(this);
   }

   public String getMessage() {
      return this.message;
   }

   public StackTraceElement[] getUnfilteredStackTrace() {
      return this.unfilteredStackTrace;
   }

   public String toString() {
      return StringUtil.removeFirstLine(super.toString());
   }
}
