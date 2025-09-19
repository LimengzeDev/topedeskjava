package io.netty.handler.logging;

import io.netty.util.internal.logging.InternalLogLevel;

public enum LogLevel {
   private static final LogLevel[] $VALUES;
   DEBUG,
   ERROR,
   INFO,
   TRACE,
   WARN;

   private final InternalLogLevel internalLevel;

   static {
      LogLevel var4 = new LogLevel("TRACE", 0, InternalLogLevel.TRACE);
      TRACE = var4;
      LogLevel var1 = new LogLevel("DEBUG", 1, InternalLogLevel.DEBUG);
      DEBUG = var1;
      LogLevel var0 = new LogLevel("INFO", 2, InternalLogLevel.INFO);
      INFO = var0;
      LogLevel var3 = new LogLevel("WARN", 3, InternalLogLevel.WARN);
      WARN = var3;
      LogLevel var2 = new LogLevel("ERROR", 4, InternalLogLevel.ERROR);
      ERROR = var2;
      $VALUES = new LogLevel[]{var4, var1, var0, var3, var2};
   }

   private LogLevel(InternalLogLevel var3) {
      this.internalLevel = var3;
   }

   public InternalLogLevel toInternalLevel() {
      return this.internalLevel;
   }
}
