package com.alibaba.android.arouter.facade.template;

public interface ILogger {
   String defaultTag = "ARouter::";
   boolean isShowLog = false;
   boolean isShowStackTrace = false;

   void debug(String var1, String var2);

   void error(String var1, String var2);

   String getDefaultTag();

   void info(String var1, String var2);

   boolean isMonitorMode();

   void monitor(String var1);

   void showLog(boolean var1);

   void showStackTrace(boolean var1);

   void warning(String var1, String var2);
}
