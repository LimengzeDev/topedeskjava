package com.orhanobut.logger;

public interface Printer {
   void addAdapter(LogAdapter var1);

   void clearLogAdapters();

   void d(Object var1);

   void d(String var1, Object... var2);

   void e(String var1, Object... var2);

   void e(Throwable var1, String var2, Object... var3);

   void i(String var1, Object... var2);

   void json(String var1);

   void log(int var1, String var2, String var3, Throwable var4);

   Printer t(String var1);

   void v(String var1, Object... var2);

   void w(String var1, Object... var2);

   void wtf(String var1, Object... var2);

   void xml(String var1);
}
