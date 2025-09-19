package org.mockito.internal.debugging;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.mockito.internal.invocation.InvocationMatcher;
import org.mockito.internal.util.StringUtil;
import org.mockito.invocation.Invocation;
import org.mockito.invocation.Location;

public class LoggingListener implements FindingsListener {
   private final List<String> argMismatchStubs = new LinkedList();
   private final List<String> unstubbedCalls = new LinkedList();
   private final List<String> unusedStubs = new LinkedList();
   private final boolean warnAboutUnstubbed;

   public LoggingListener(boolean var1) {
      this.warnAboutUnstubbed = var1;
   }

   private void addOrderedList(List<String> var1, List<String> var2) {
      Iterator var3 = var2.iterator();

      while(var3.hasNext()) {
         String var4 = (String)var3.next();
         StringBuilder var5 = new StringBuilder();
         var5.append("[Mockito] ");
         var5.append(var4);
         var1.add(var5.toString());
      }

   }

   static int indexOfNextPair(int var0) {
      return var0 / 2 + 1;
   }

   public void foundStubCalledWithDifferentArgs(Invocation var1, InvocationMatcher var2) {
      String var4 = Integer.toString(indexOfNextPair(this.argMismatchStubs.size()));
      String var3 = var4.replaceAll("\\d", " ");
      List var5 = this.argMismatchStubs;
      Location var6 = var1.getLocation();
      StringBuilder var7 = new StringBuilder();
      var7.append(var4);
      var7.append(". Stubbed ");
      var7.append(var6);
      var5.add(var7.toString());
      List var8 = this.argMismatchStubs;
      Location var9 = var2.getInvocation().getLocation();
      StringBuilder var10 = new StringBuilder();
      var10.append(var3);
      var10.append("  Invoked ");
      var10.append(var9);
      var8.add(var10.toString());
   }

   public void foundUnstubbed(InvocationMatcher var1) {
      if (this.warnAboutUnstubbed) {
         List var3 = this.unstubbedCalls;
         int var2 = var3.size();
         Location var4 = var1.getInvocation().getLocation();
         StringBuilder var5 = new StringBuilder();
         var5.append(var2 + 1);
         var5.append(". ");
         var5.append(var4);
         var3.add(var5.toString());
      }

   }

   public void foundUnusedStub(Invocation var1) {
      List var3 = this.unusedStubs;
      int var2 = var3.size();
      Location var5 = var1.getLocation();
      StringBuilder var4 = new StringBuilder();
      var4.append(var2 + 1);
      var4.append(". ");
      var4.append(var5);
      var3.add(var4.toString());
   }

   public String getStubbingInfo() {
      if (this.argMismatchStubs.isEmpty() && this.unusedStubs.isEmpty() && this.unstubbedCalls.isEmpty()) {
         return "";
      } else {
         LinkedList var1 = new LinkedList();
         var1.add("[Mockito] Additional stubbing information (see javadoc for StubbingInfo class):");
         if (!this.argMismatchStubs.isEmpty()) {
            var1.add("[Mockito]");
            var1.add("[Mockito] Argument mismatch between stubbing and actual invocation (is stubbing correct in the test?):");
            var1.add("[Mockito]");
            this.addOrderedList(var1, this.argMismatchStubs);
         }

         if (!this.unusedStubs.isEmpty()) {
            var1.add("[Mockito]");
            var1.add("[Mockito] Unused stubbing (perhaps can be removed from the test?):");
            var1.add("[Mockito]");
            this.addOrderedList(var1, this.unusedStubs);
         }

         if (!this.unstubbedCalls.isEmpty()) {
            var1.add("[Mockito]");
            var1.add("[Mockito] Un-stubbed method invocations (perhaps missing stubbing in the test?):");
            var1.add("[Mockito]");
            this.addOrderedList(var1, this.unstubbedCalls);
         }

         return StringUtil.join("", var1);
      }
   }
}
