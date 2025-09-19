package com.alibaba.sdk.android.oss.common.auth;

public class OSSStsTokenCredentialProvider implements OSSCredentialProvider {
   private String accessKeyId;
   private String secretKeyId;
   private String securityToken;

   public OSSStsTokenCredentialProvider(OSSFederationToken var1) {
      this.setAccessKeyId(var1.getTempAK().trim());
      this.setSecretKeyId(var1.getTempSK().trim());
      this.setSecurityToken(var1.getSecurityToken().trim());
   }

   public OSSStsTokenCredentialProvider(String var1, String var2, String var3) {
      this.setAccessKeyId(var1.trim());
      this.setSecretKeyId(var2.trim());
      this.setSecurityToken(var3.trim());
   }

   public String getAccessKeyId() {
      return this.accessKeyId;
   }

   public OSSFederationToken getFederationToken() {
      return new OSSFederationToken(this.accessKeyId, this.secretKeyId, this.securityToken, Long.MAX_VALUE);
   }

   public String getSecretKeyId() {
      return this.secretKeyId;
   }

   public String getSecurityToken() {
      return this.securityToken;
   }

   public void setAccessKeyId(String var1) {
      this.accessKeyId = var1;
   }

   public void setSecretKeyId(String var1) {
      this.secretKeyId = var1;
   }

   public void setSecurityToken(String var1) {
      this.securityToken = var1;
   }
}
