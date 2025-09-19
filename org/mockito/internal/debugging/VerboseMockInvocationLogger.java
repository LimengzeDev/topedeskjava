package org.mockito.internal.debugging;

import java.io.PrintStream;
import org.mockito.invocation.DescribedInvocation;
import org.mockito.invocation.Location;
import org.mockito.listeners.InvocationListener;
import org.mockito.listeners.MethodInvocationReport;

public class VerboseMockInvocationLogger implements InvocationListener {
   private int mockInvocationsCounter;
   final PrintStream printStream;

   public VerboseMockInvocationLogger() {
      this(System.out);
   }

   public VerboseMockInvocationLogger(PrintStream var1) {
      this.mockInvocationsCounter = 0;
      this.printStream = var1;
   }

   private void printFooter() {
      this.printStream.println();
   }

   private void printHeader() {
      int var1 = this.mockInvocationsCounter + 1;
      this.mockInvocationsCounter = var1;
      PrintStream var3 = this.printStream;
      StringBuilder var2 = new StringBuilder();
      var2.append("############ Logging method invocation #");
      var2.append(var1);
      var2.append(" on mock/spy ########");
      var3.println(var2.toString());
   }

   private void printInvocation(DescribedInvocation var1) {
      this.printStream.println(var1);
      Location var2 = var1.getLocation();
      StringBuilder var3 = new StringBuilder();
      var3.append("invoked: ");
      var3.append(var2);
      this.printlnIndented(var3.toString());
   }

   private void printReturnedValueOrThrowable(MethodInvocationReport var1) {
      boolean var2 = var1.threwException();
      String var3 = "";
      StringBuilder var4;
      StringBuilder var5;
      if (var2) {
         if (var1.getThrowable().getMessage() != null) {
            var3 = var1.getThrowable().getMessage();
            var4 = new StringBuilder();
            var4.append(" with message ");
            var4.append(var3);
            var3 = var4.toString();
         }

         Class var6 = var1.getThrowable().getClass();
         var5 = new StringBuilder();
         var5.append("has thrown: ");
         var5.append(var6);
         var5.append(var3);
         this.printlnIndented(var5.toString());
      } else {
         if (var1.getReturnedValue() != null) {
            var3 = var1.getReturnedValue().getClass().getName();
            var4 = new StringBuilder();
            var4.append(" (");
            var4.append(var3);
            var4.append(")");
            var3 = var4.toString();
         }

         Object var7 = var1.getReturnedValue();
         var5 = new StringBuilder();
         var5.append("has returned: \"");
         var5.append(var7);
         var5.append("\"");
         var5.append(var3);
         this.printlnIndented(var5.toString());
      }

   }

   private void printStubInfo(MethodInvocationReport var1) {
      if (var1.getLocationOfStubbing() != null) {
         String var3 = var1.getLocationOfStubbing();
         StringBuilder var2 = new StringBuilder();
         var2.append("stubbed: ");
         var2.append(var3);
         this.printlnIndented(var2.toString());
      }

   }

   private void printlnIndented(String var1) {
      PrintStream var2 = this.printStream;
      StringBuilder var3 = new StringBuilder();
      var3.append("   ");
      var3.append(var1);
      var2.println(var3.toString());
   }

   public void reportInvocation(MethodInvocationReport var1) {
      this.printHeader();
      this.printStubInfo(var1);
      this.printInvocation(var1.getInvocation());
      this.printReturnedValueOrThrowable(var1);
      this.printFooter();
   }
}
