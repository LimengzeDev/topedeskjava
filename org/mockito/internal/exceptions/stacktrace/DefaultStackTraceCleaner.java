package org.mockito.internal.exceptions.stacktrace;

import org.mockito.exceptions.stacktrace.StackTraceCleaner;

public class DefaultStackTraceCleaner implements StackTraceCleaner {
   private static boolean isFromMockito(String var0) {
      return var0.startsWith("org.mockito.");
   }

   private static boolean isFromMockitoRule(String var0) {
      return var0.startsWith("org.mockito.internal.junit.JUnitRule");
   }

   private static boolean isFromMockitoRunner(String var0) {
      boolean var1;
      if (!var0.startsWith("org.mockito.internal.runners.") && !var0.startsWith("org.mockito.runners.") && !var0.startsWith("org.mockito.junit.")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean isIn(String var1) {
      if (!isFromMockitoRunner(var1) && !isFromMockitoRule(var1)) {
         return !isMockDispatcher(var1) && !isFromMockito(var1) && !isMethodHandle(var1);
      } else {
         return true;
      }
   }

   private static boolean isMethodHandle(String var0) {
      return var0.startsWith("java.lang.invoke.MethodHandle");
   }

   private static boolean isMockDispatcher(String var0) {
      boolean var1;
      if (!var0.contains("$$EnhancerByMockitoWithCGLIB$$") && !var0.contains("$MockitoMock$")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isIn(StackTraceElement var1) {
      return this.isIn(var1.getClassName());
   }

   public boolean isIn(StackTraceCleaner.StackFrameMetadata var1) {
      return this.isIn(var1.getClassName());
   }
}
