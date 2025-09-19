package org.mockito.exceptions.base;

import org.mockito.internal.exceptions.stacktrace.ConditionalStackTraceFilter;

public class MockitoAssertionError extends AssertionError {
   private static final long serialVersionUID = 1L;
   private final StackTraceElement[] unfilteredStackTrace;

   public MockitoAssertionError(AssertionError var1, String var2) {
      String var4 = var1.getMessage();
      StringBuilder var3 = new StringBuilder();
      var3.append(var2);
      var3.append("\n");
      var3.append(var4);
      super(var3.toString());
      StackTraceElement[] var5 = var1.getStackTrace();
      this.unfilteredStackTrace = var5;
      super.setStackTrace(var5);
   }

   public MockitoAssertionError(String var1) {
      super(var1);
      this.unfilteredStackTrace = this.getStackTrace();
      (new ConditionalStackTraceFilter()).filter(this);
   }

   public MockitoAssertionError(MockitoAssertionError var1, String var2) {
      String var4 = var1.getMessage();
      StringBuilder var3 = new StringBuilder();
      var3.append(var2);
      var3.append("\n");
      var3.append(var4);
      super(var3.toString());
      super.setStackTrace(var1.getStackTrace());
      this.unfilteredStackTrace = var1.getUnfilteredStackTrace();
   }

   public StackTraceElement[] getUnfilteredStackTrace() {
      return this.unfilteredStackTrace;
   }
}
