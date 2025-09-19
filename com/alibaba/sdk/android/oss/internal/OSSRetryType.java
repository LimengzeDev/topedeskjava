package com.alibaba.sdk.android.oss.internal;

public enum OSSRetryType {
   private static final OSSRetryType[] $VALUES;
   OSSRetryTypeShouldFixedTimeSkewedAndRetry,
   OSSRetryTypeShouldNotRetry,
   OSSRetryTypeShouldRetry;

   static {
      OSSRetryType var0 = new OSSRetryType("OSSRetryTypeShouldNotRetry", 0);
      OSSRetryTypeShouldNotRetry = var0;
      OSSRetryType var2 = new OSSRetryType("OSSRetryTypeShouldRetry", 1);
      OSSRetryTypeShouldRetry = var2;
      OSSRetryType var1 = new OSSRetryType("OSSRetryTypeShouldFixedTimeSkewedAndRetry", 2);
      OSSRetryTypeShouldFixedTimeSkewedAndRetry = var1;
      $VALUES = new OSSRetryType[]{var0, var2, var1};
   }
}
