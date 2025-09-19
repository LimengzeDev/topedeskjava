package com.alibaba.sdk.android.oss.common.auth;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;

public abstract class OSSFederationCredentialProvider implements OSSCredentialProvider {
   private volatile OSSFederationToken cachedToken;

   public OSSFederationToken getCachedToken() {
      return this.cachedToken;
   }

   public abstract OSSFederationToken getFederationToken() throws ClientException;

   public OSSFederationToken getValidFederationToken() throws ClientException {
      synchronized(this){}

      OSSFederationToken var4;
      try {
         if (this.cachedToken == null || DateUtil.getFixedSkewedTimeMillis() / 1000L > this.cachedToken.getExpiration() - 300L) {
            if (this.cachedToken != null) {
               StringBuilder var1 = new StringBuilder();
               var1.append("token expired! current time: ");
               var1.append(DateUtil.getFixedSkewedTimeMillis() / 1000L);
               var1.append(" token expired: ");
               var1.append(this.cachedToken.getExpiration());
               OSSLog.logDebug(var1.toString());
            }

            this.cachedToken = this.getFederationToken();
         }

         var4 = this.cachedToken;
      } finally {
         ;
      }

      return var4;
   }
}
