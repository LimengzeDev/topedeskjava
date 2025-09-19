package com.tencent.mmkv;

public interface MMKVHandler {
   void mmkvLog(MMKVLogLevel var1, String var2, int var3, String var4, String var5);

   MMKVRecoverStrategic onMMKVCRCCheckFail(String var1);

   MMKVRecoverStrategic onMMKVFileLengthError(String var1);

   boolean wantLogRedirecting();
}
