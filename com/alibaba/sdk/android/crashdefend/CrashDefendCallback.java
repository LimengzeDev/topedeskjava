package com.alibaba.sdk.android.crashdefend;

public interface CrashDefendCallback {
   void onSdkClosed(int var1);

   void onSdkStart(int var1, int var2, int var3);

   void onSdkStop(int var1, int var2, int var3, long var4);
}
