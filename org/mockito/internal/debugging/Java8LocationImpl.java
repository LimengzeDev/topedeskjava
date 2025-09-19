package org.mockito.internal.debugging;

import java.io.Serializable;
import org.mockito.internal.exceptions.stacktrace.StackTraceFilter;
import org.mockito.invocation.Location;

class Java8LocationImpl implements Location, Serializable {
   private static final long serialVersionUID = -9054861157390980624L;
   private static final StackTraceFilter stackTraceFilter = new StackTraceFilter();
   private String sourceFile;
   private String stackTraceLine;

   public Java8LocationImpl(Throwable var1, boolean var2) {
      this(stackTraceFilter, var1, var2);
   }

   private Java8LocationImpl(StackTraceFilter var1, Throwable var2, boolean var3) {
      this.computeStackTraceInformation(var1, var2, var3);
   }

   private void computeStackTraceInformation(StackTraceFilter var1, Throwable var2, boolean var3) {
      StackTraceElement var4 = var1.filterFirst(var2, var3);
      if (var4 == null) {
         this.stackTraceLine = "-> at <<unknown line>>";
         this.sourceFile = "<unknown source file>";
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("-> at ");
         var5.append(var4);
         this.stackTraceLine = var5.toString();
         this.sourceFile = var4.getFileName();
      }

   }

   public String getSourceFile() {
      return this.sourceFile;
   }

   public String toString() {
      return this.stackTraceLine;
   }
}
