package org.mockito.exceptions.stacktrace;

public interface StackTraceCleaner {
   boolean isIn(StackTraceElement var1);

   boolean isIn(StackFrameMetadata var1);

   public interface StackFrameMetadata {
      String getClassName();

      String getFileName();

      int getLineNumber();

      String getMethodName();
   }
}
