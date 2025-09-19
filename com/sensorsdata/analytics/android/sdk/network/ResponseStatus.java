package com.sensorsdata.analytics.android.sdk.network;

public enum ResponseStatus {
   private static final ResponseStatus[] $VALUES;
   GET_PARAMS_FAILED,
   NO_QUERY,
   PARSE_ERROR,
   SUCCESS;

   static {
      ResponseStatus var1 = new ResponseStatus("SUCCESS", 0);
      SUCCESS = var1;
      ResponseStatus var0 = new ResponseStatus("PARSE_ERROR", 1);
      PARSE_ERROR = var0;
      ResponseStatus var2 = new ResponseStatus("NO_QUERY", 2);
      NO_QUERY = var2;
      ResponseStatus var3 = new ResponseStatus("GET_PARAMS_FAILED", 3);
      GET_PARAMS_FAILED = var3;
      $VALUES = new ResponseStatus[]{var1, var0, var2, var3};
   }
}
