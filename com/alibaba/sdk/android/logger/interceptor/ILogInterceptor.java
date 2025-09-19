package com.alibaba.sdk.android.logger.interceptor;

import com.alibaba.sdk.android.logger.LogLevel;

public interface ILogInterceptor {
   void handle(InterceptorManager var1, int var2, LogLevel var3, String var4, Object[] var5);
}
