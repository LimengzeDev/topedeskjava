package com.tpln.network.entity;

public class OSSAuthMode {
   private String accessKeyId;
   private String accessKeySecret;
   private String bucket;
   private String defaultPath;
   private String endpoint;
   private String securityToken;

   public String getAccessKeyId() {
      return this.accessKeyId;
   }

   public String getAccessKeySecret() {
      return this.accessKeySecret;
   }

   public String getBucket() {
      return this.bucket;
   }

   public String getDefaultPath() {
      return this.defaultPath;
   }

   public String getEndpoint() {
      return this.endpoint;
   }

   public String getSecurityToken() {
      return this.securityToken;
   }

   public void setAccessKeyId(String var1) {
      this.accessKeyId = var1;
   }

   public void setAccessKeySecret(String var1) {
      this.accessKeySecret = var1;
   }

   public void setBucket(String var1) {
      this.bucket = var1;
   }

   public void setDefaultPath(String var1) {
      this.defaultPath = var1;
   }

   public void setEndpoint(String var1) {
      this.endpoint = var1;
   }

   public void setSecurityToken(String var1) {
      this.securityToken = var1;
   }
}
