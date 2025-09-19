package com.tencent.mmkv;

public enum MMKVLogLevel {
   private static final MMKVLogLevel[] $VALUES;
   LevelDebug,
   LevelError,
   LevelInfo,
   LevelNone,
   LevelWarning;

   static {
      MMKVLogLevel var0 = new MMKVLogLevel("LevelDebug", 0);
      LevelDebug = var0;
      MMKVLogLevel var3 = new MMKVLogLevel("LevelInfo", 1);
      LevelInfo = var3;
      MMKVLogLevel var4 = new MMKVLogLevel("LevelWarning", 2);
      LevelWarning = var4;
      MMKVLogLevel var1 = new MMKVLogLevel("LevelError", 3);
      LevelError = var1;
      MMKVLogLevel var2 = new MMKVLogLevel("LevelNone", 4);
      LevelNone = var2;
      $VALUES = new MMKVLogLevel[]{var0, var3, var4, var1, var2};
   }
}
