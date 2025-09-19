package org.mp4parser.aspectj.lang;

import java.io.PrintStream;
import java.io.PrintWriter;

public class SoftException extends RuntimeException {
   private static final boolean HAVE_JAVA_14;
   Throwable inner;

   static {
      try {
         Class.forName("java.nio.Buffer");
      } finally {
         ;
      }

      boolean var0 = true;
      HAVE_JAVA_14 = var0;
   }

   public SoftException(Throwable var1) {
      this.inner = var1;
   }

   public Throwable getCause() {
      return this.inner;
   }

   public Throwable getWrappedThrowable() {
      return this.inner;
   }

   public void printStackTrace() {
      this.printStackTrace(System.err);
   }

   public void printStackTrace(PrintStream var1) {
      super.printStackTrace(var1);
      Throwable var2 = this.inner;
      if (!HAVE_JAVA_14 && var2 != null) {
         var1.print("Caused by: ");
         var2.printStackTrace(var1);
      }

   }

   public void printStackTrace(PrintWriter var1) {
      super.printStackTrace(var1);
      Throwable var2 = this.inner;
      if (!HAVE_JAVA_14 && var2 != null) {
         var1.print("Caused by: ");
         var2.printStackTrace(var1);
      }

   }
}
