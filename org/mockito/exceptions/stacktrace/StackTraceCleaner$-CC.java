package org.mockito.exceptions.stacktrace;

// $FF: synthetic class
public final class StackTraceCleaner$-CC {
   public static boolean $default$isIn(StackTraceCleaner var0, StackTraceCleaner.StackFrameMetadata var1) {
      return var0.isIn(new StackTraceElement(var1.getClassName(), var1.getMethodName(), var1.getFileName(), var1.getLineNumber()));
   }
}
