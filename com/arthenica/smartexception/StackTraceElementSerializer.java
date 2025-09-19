package com.arthenica.smartexception;

public interface StackTraceElementSerializer {
   String getModuleName(StackTraceElement var1);

   String getNativeMethodDefinition();

   String getPackageInformation(StackTraceElement var1);

   String getUnknownSourceDefinition();

   String toString(StackTraceElement var1, boolean var2, boolean var3);
}
