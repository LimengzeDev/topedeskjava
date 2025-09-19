package com.arthenica.smartexception.java;

import com.arthenica.smartexception.AbstractExceptions;
import com.arthenica.smartexception.StackTraceElementSerializer;

public class JavaStackTraceElementSerializer implements StackTraceElementSerializer {
   public String getModuleName(StackTraceElement var1) {
      return "";
   }

   public String getNativeMethodDefinition() {
      return "(Native Method)";
   }

   public String getPackageInformation(StackTraceElement var1) {
      StringBuilder var2 = new StringBuilder();
      String var4 = var1.getClassName();
      Class var3 = Exceptions.classLoader.loadClass(var4);
      if (var3 != null) {
         var2.append(AbstractExceptions.packageInformation(AbstractExceptions.libraryName(var3), AbstractExceptions.version(Exceptions.packageLoader, var3, AbstractExceptions.packageName(var4))));
      }

      return var2.toString();
   }

   public String getUnknownSourceDefinition() {
      return "(Unknown Source)";
   }

   public String toString(StackTraceElement var1, boolean var2, boolean var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append(var1.getClassName());
      var4.append(".");
      var4.append(var1.getMethodName());
      if (var1.isNativeMethod()) {
         var4.append(this.getNativeMethodDefinition());
      } else if (var1.getFileName() != null && var1.getFileName().length() > 0) {
         var4.append("(");
         var4.append(var1.getFileName());
         if (var1.getLineNumber() >= 0) {
            var4.append(":");
            var4.append(var1.getLineNumber());
         }

         var4.append(")");
      } else {
         var4.append(this.getUnknownSourceDefinition());
      }

      if (var3) {
         var4.append(this.getPackageInformation(var1));
      }

      return var4.toString();
   }
}
