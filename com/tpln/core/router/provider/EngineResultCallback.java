package com.tpln.core.router.provider;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\"\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\tH&¨\u0006\u000f"},
   d2 = {"Lcom/tpln/core/router/provider/EngineResultCallback;", "", "onBackVadTimeOut", "", "onBegin", "onFrontVadTimeOut", "onRecordStop", "onResult", "score", "", "code", "result", "", "onUpdateVolume", "p0", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface EngineResultCallback {
   void onBackVadTimeOut();

   void onBegin();

   void onFrontVadTimeOut();

   void onRecordStop();

   void onResult(int var1, int var2, String var3);

   void onUpdateVolume(int var1);
}
