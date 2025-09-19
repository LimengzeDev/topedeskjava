package com.alivc.conan.log;

import com.alivc.conan.AlivcConanBusinessType;

public class AlivcLogConfig {
   private AlivcLogUploadStrategy a;
   private AlivcConanBusinessType b;
   private boolean c;
   private String d;
   private String e;
   private String f;
   private String g;
   private String h;
   private String i;

   public String getAccessKey() {
      return this.f;
   }

   public String getBucket() {
      return this.e;
   }

   public AlivcConanBusinessType getBusinessType() {
      AlivcConanBusinessType var2 = this.b;
      AlivcConanBusinessType var1 = var2;
      if (var2 == null) {
         var1 = AlivcConanBusinessType.AlivcConanBusinessNone;
      }

      return var1;
   }

   public String getEndPoint() {
      return this.d;
   }

   public String getExpireTime() {
      return this.i;
   }

   public String getSecretKey() {
      return this.g;
   }

   public String getSecurityToken() {
      return this.h;
   }

   public AlivcLogUploadStrategy getStrategy() {
      return this.a;
   }

   public boolean isUseExternalAuth() {
      return this.c;
   }

   public void setAccessKey(String var1) {
      this.f = var1;
   }

   public void setBucket(String var1) {
      this.e = var1;
   }

   public void setBusinessType(AlivcConanBusinessType var1) {
      this.b = var1;
   }

   public void setEndPoint(String var1) {
      this.d = var1;
   }

   public void setExpireTime(String var1) {
      this.i = var1;
   }

   public void setSecretKey(String var1) {
      this.g = var1;
   }

   public void setSecurityToken(String var1) {
      this.h = var1;
   }

   public void setStrategy(AlivcLogUploadStrategy var1) {
      this.a = var1;
   }

   public void setUseExternalAuth(boolean var1) {
      this.c = var1;
   }
}
