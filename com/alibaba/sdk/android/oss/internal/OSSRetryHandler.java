package com.alibaba.sdk.android.oss.internal;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.common.OSSLog;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

public class OSSRetryHandler {
   private int maxRetryCount = 2;

   public OSSRetryHandler(int var1) {
      this.setMaxRetryCount(var1);
   }

   public void setMaxRetryCount(int var1) {
      this.maxRetryCount = var1;
   }

   public OSSRetryType shouldRetry(Exception var1, int var2) {
      if (var2 >= this.maxRetryCount) {
         return OSSRetryType.OSSRetryTypeShouldNotRetry;
      } else if (var1 instanceof ClientException) {
         if (((ClientException)var1).isCanceledException()) {
            return OSSRetryType.OSSRetryTypeShouldNotRetry;
         } else {
            Exception var3 = (Exception)var1.getCause();
            if (var3 instanceof InterruptedIOException && !(var3 instanceof SocketTimeoutException)) {
               OSSLog.logError("[shouldRetry] - is interrupted!");
               return OSSRetryType.OSSRetryTypeShouldNotRetry;
            } else if (var3 instanceof IllegalArgumentException) {
               return OSSRetryType.OSSRetryTypeShouldNotRetry;
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("shouldRetry - ");
               var5.append(var1.toString());
               OSSLog.logDebug(var5.toString());
               var1.getCause().printStackTrace();
               return OSSRetryType.OSSRetryTypeShouldRetry;
            }
         }
      } else if (var1 instanceof ServiceException) {
         ServiceException var4 = (ServiceException)var1;
         if (var4.getErrorCode() != null && var4.getErrorCode().equalsIgnoreCase("RequestTimeTooSkewed")) {
            return OSSRetryType.OSSRetryTypeShouldFixedTimeSkewedAndRetry;
         } else {
            return var4.getStatusCode() >= 500 ? OSSRetryType.OSSRetryTypeShouldRetry : OSSRetryType.OSSRetryTypeShouldNotRetry;
         }
      } else {
         return OSSRetryType.OSSRetryTypeShouldNotRetry;
      }
   }

   public long timeInterval(int var1, OSSRetryType var2) {
      return null.$SwitchMap$com$alibaba$sdk$android$oss$internal$OSSRetryType[var2.ordinal()] != 1 ? 0L : (long)Math.pow(2.0, (double)var1) * 200L;
   }
}
