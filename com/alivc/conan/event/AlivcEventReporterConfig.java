package com.alivc.conan.event;

import com.alivc.conan.AlivcConanBusinessType;
import com.alivc.conan.AlivcSDKEnvironment;

public class AlivcEventReporterConfig {
   private String a;
   private String b;
   private String c;
   private boolean d;
   private String e;
   private String f;
   private String g;
   private String h;
   private String i;
   private String j;
   private String k;
   private AlivcConanBusinessType l;
   private AlivcSDKEnvironment m;

   public String getAccessKey() {
      return this.f;
   }

   public String getApplicationName() {
      return this.j;
   }

   public String getApplicationVersion() {
      return this.k;
   }

   public AlivcConanBusinessType getBusinessType() {
      AlivcConanBusinessType var2 = this.l;
      AlivcConanBusinessType var1 = var2;
      if (var2 == null) {
         var1 = AlivcConanBusinessType.AlivcConanBusinessNone;
      }

      return var1;
   }

   public String getEndPoint() {
      return this.e;
   }

   public String getExpireTime() {
      return this.i;
   }

   public String getHost() {
      return this.a;
   }

   public String getLogStore() {
      return this.c;
   }

   public String getProjectName() {
      return this.b;
   }

   public AlivcSDKEnvironment getSDKEnvironment() {
      return this.m;
   }

   public String getSecretKey() {
      return this.g;
   }

   public String getSecurityToken() {
      return this.h;
   }

   public boolean isUseExternalAuth() {
      return this.d;
   }

   public void setAccessKey(String var1) {
      this.f = var1;
   }

   public void setApplicationName(String var1) {
      this.j = var1;
   }

   public void setApplicationVersion(String var1) {
      this.k = var1;
   }

   public void setBusinessType(AlivcConanBusinessType var1) {
      this.l = var1;
   }

   public void setEndPoint(String var1) {
      this.e = var1;
   }

   public void setExpireTime(String var1) {
      this.i = var1;
   }

   public void setHost(String var1) {
      this.a = var1;
   }

   public void setLogStore(String var1) {
      this.c = var1;
   }

   public void setProjectName(String var1) {
      this.b = var1;
   }

   public void setSDKEnvironment(AlivcSDKEnvironment var1) {
      this.m = var1;
   }

   public void setSecretKey(String var1) {
      this.g = var1;
   }

   public void setSecurityToken(String var1) {
      this.h = var1;
   }

   public void setUseExternalAuth(boolean var1) {
      this.d = var1;
   }
}
