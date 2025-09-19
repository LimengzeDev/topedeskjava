package org.mockito.exceptions.base;

import org.mockito.internal.exceptions.stacktrace.ConditionalStackTraceFilter;

public class MockitoException extends RuntimeException {
   private static final long serialVersionUID = 1L;
   private StackTraceElement[] unfilteredStackTrace;

   public MockitoException(String var1) {
      super(var1);
      this.filterStackTrace();
   }

   public MockitoException(String var1, Throwable var2) {
      super(var1, var2);
      this.filterStackTrace();
   }

   private void filterStackTrace() {
      this.unfilteredStackTrace = this.getStackTrace();
      (new ConditionalStackTraceFilter()).filter(this);
   }

   public StackTraceElement[] getUnfilteredStackTrace() {
      return this.unfilteredStackTrace;
   }
}
