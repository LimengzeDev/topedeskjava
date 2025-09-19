package org.mockito.internal.junit;

public class DefaultTestFinishedEvent implements TestFinishedEvent {
   private final Object testClassInstance;
   private final Throwable testFailure;
   private final String testMethodName;

   public DefaultTestFinishedEvent(Object var1, String var2, Throwable var3) {
      this.testClassInstance = var1;
      this.testMethodName = var2;
      this.testFailure = var3;
   }

   public Throwable getFailure() {
      return this.testFailure;
   }

   public String getTestName() {
      String var2 = this.testClassInstance.getClass().getSimpleName();
      String var3 = this.testMethodName;
      StringBuilder var1 = new StringBuilder();
      var1.append(var2);
      var1.append(".");
      var1.append(var3);
      return var1.toString();
   }
}
