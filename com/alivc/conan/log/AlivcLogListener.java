package com.alivc.conan.log;

public interface AlivcLogListener {
   void onAlivcLogCreateLogFileSuccess(AlivcLog var1, String var2);

   void onAlivcLogInitComplete(AlivcLog var1);

   void onAlivcLogUploadLogFileSuccess(AlivcLog var1, String var2, String var3);

   void onAlivcLogUploadLogFilesFinish(AlivcLog var1);

   void onLogErrorOccur(AlivcLog var1, int var2);

   void onStsExpired(AlivcLog var1);

   void onStsWillExpireSoon(AlivcLog var1, long var2);
}
