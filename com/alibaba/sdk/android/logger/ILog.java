package com.alibaba.sdk.android.logger;

public interface ILog {
   void d(String var1);

   void d(Object... var1);

   void e(String var1);

   void e(String var1, Throwable var2);

   void e(Object... var1);

   void i(String var1);

   void i(Object... var1);

   void w(String var1);

   void w(String var1, Throwable var2);

   void w(Object... var1);
}
