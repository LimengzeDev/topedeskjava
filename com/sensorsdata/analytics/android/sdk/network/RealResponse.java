package com.sensorsdata.analytics.android.sdk.network;

import java.util.Locale;

public class RealResponse {
   public int code;
   public long contentLength;
   public String errorMsg;
   public Exception exception;
   public String location;
   public String result;

   public String toString() {
      Locale var4 = Locale.getDefault();
      int var1 = this.code;
      String var3 = this.result;
      String var6 = this.location;
      String var5 = this.errorMsg;
      Exception var2 = this.exception;
      String var7;
      if (var2 == null) {
         var7 = "";
      } else {
         var7 = var2.getMessage();
      }

      return String.format(var4, "code:%d\nresult:%s\nlocation:%s\nerrorMsg:%s\nexception:%s", var1, var3, var6, var5, var7);
   }
}
