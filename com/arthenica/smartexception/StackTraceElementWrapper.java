package com.arthenica.smartexception;

public class StackTraceElementWrapper {
   private final StackTraceElement stackTraceElement;

   public StackTraceElementWrapper(StackTraceElement var1) {
      this.stackTraceElement = var1;
   }

   public StackTraceElement getStackTraceElement() {
      return this.stackTraceElement;
   }
}
