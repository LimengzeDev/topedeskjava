package com.orhanobut.logger;

public interface LogAdapter {
   boolean isLoggable(int var1, String var2);

   void log(int var1, String var2, String var3);
}
