package com.tencent.mmkv;

public enum MMKVRecoverStrategic {
   private static final MMKVRecoverStrategic[] $VALUES;
   OnErrorDiscard,
   OnErrorRecover;

   static {
      MMKVRecoverStrategic var1 = new MMKVRecoverStrategic("OnErrorDiscard", 0);
      OnErrorDiscard = var1;
      MMKVRecoverStrategic var0 = new MMKVRecoverStrategic("OnErrorRecover", 1);
      OnErrorRecover = var0;
      $VALUES = new MMKVRecoverStrategic[]{var1, var0};
   }
}
