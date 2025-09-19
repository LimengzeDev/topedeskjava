package io.netty.util.internal.logging;

public enum InternalLogLevel {
   private static final InternalLogLevel[] $VALUES;
   DEBUG,
   ERROR,
   INFO,
   TRACE,
   WARN;

   static {
      InternalLogLevel var0 = new InternalLogLevel("TRACE", 0);
      TRACE = var0;
      InternalLogLevel var4 = new InternalLogLevel("DEBUG", 1);
      DEBUG = var4;
      InternalLogLevel var1 = new InternalLogLevel("INFO", 2);
      INFO = var1;
      InternalLogLevel var2 = new InternalLogLevel("WARN", 3);
      WARN = var2;
      InternalLogLevel var3 = new InternalLogLevel("ERROR", 4);
      ERROR = var3;
      $VALUES = new InternalLogLevel[]{var0, var4, var1, var2, var3};
   }
}
