package com.alibaba.sdk.android.logger;

public enum LogLevel {
   private static final LogLevel[] $VALUES;
   DEBUG,
   ERROR,
   INFO,
   WARN;

   static {
      LogLevel var3 = new LogLevel("DEBUG", 0);
      DEBUG = var3;
      LogLevel var1 = new LogLevel("INFO", 1);
      INFO = var1;
      LogLevel var0 = new LogLevel("WARN", 2);
      WARN = var0;
      LogLevel var2 = new LogLevel("ERROR", 3);
      ERROR = var2;
      $VALUES = new LogLevel[]{var3, var1, var0, var2};
   }
}
