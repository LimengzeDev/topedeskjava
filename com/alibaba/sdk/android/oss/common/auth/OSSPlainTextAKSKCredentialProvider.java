package com.alibaba.sdk.android.oss.common.auth;

@Deprecated
public class OSSPlainTextAKSKCredentialProvider implements OSSCredentialProvider {
   private String accessKeyId;
   private String accessKeySecret;

   public OSSPlainTextAKSKCredentialProvider(String var1, String var2) {
      this.setAccessKeyId(var1.trim());
      this.setAccessKeySecret(var2.trim());
   }

   public String getAccessKeyId() {
      return this.accessKeyId;
   }

   public String getAccessKeySecret() {
      return this.accessKeySecret;
   }

   public OSSFederationToken getFederationToken() {
      return null;
   }

   public void setAccessKeyId(String var1) {
      this.accessKeyId = var1;
   }

   public void setAccessKeySecret(String var1) {
      this.accessKeySecret = var1;
   }
}
