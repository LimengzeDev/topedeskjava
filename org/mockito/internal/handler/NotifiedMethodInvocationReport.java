package org.mockito.internal.handler;

import org.mockito.internal.matchers.Equality;
import org.mockito.invocation.DescribedInvocation;
import org.mockito.invocation.Invocation;
import org.mockito.listeners.MethodInvocationReport;

public class NotifiedMethodInvocationReport implements MethodInvocationReport {
   private final Invocation invocation;
   private final Object returnedValue;
   private final Throwable throwable;

   public NotifiedMethodInvocationReport(Invocation var1, Object var2) {
      this.invocation = var1;
      this.returnedValue = var2;
      this.throwable = null;
   }

   public NotifiedMethodInvocationReport(Invocation var1, Throwable var2) {
      this.invocation = var1;
      this.returnedValue = null;
      this.throwable = var2;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         NotifiedMethodInvocationReport var3 = (NotifiedMethodInvocationReport)var1;
         if (!Equality.areEqual(this.invocation, var3.invocation) || !Equality.areEqual(this.returnedValue, var3.returnedValue) || !Equality.areEqual(this.throwable, var3.throwable)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public DescribedInvocation getInvocation() {
      return this.invocation;
   }

   public String getLocationOfStubbing() {
      String var1;
      if (this.invocation.stubInfo() == null) {
         var1 = null;
      } else {
         var1 = this.invocation.stubInfo().stubbedAt().toString();
      }

      return var1;
   }

   public Object getReturnedValue() {
      return this.returnedValue;
   }

   public Throwable getThrowable() {
      return this.throwable;
   }

   public int hashCode() {
      Invocation var4 = this.invocation;
      int var3 = 0;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      Object var5 = this.returnedValue;
      int var2;
      if (var5 != null) {
         var2 = var5.hashCode();
      } else {
         var2 = 0;
      }

      Throwable var6 = this.throwable;
      if (var6 != null) {
         var3 = var6.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }

   public boolean threwException() {
      boolean var1;
      if (this.throwable != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
