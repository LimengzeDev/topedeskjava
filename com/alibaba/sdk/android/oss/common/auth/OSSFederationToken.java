package com.alibaba.sdk.android.oss.common.auth;

import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

public class OSSFederationToken {
   private long expiration;
   private String securityToken;
   private String tempAk;
   private String tempSk;

   public OSSFederationToken(String var1, String var2, String var3, long var4) {
      this.setTempAk(var1);
      this.setTempSk(var2);
      this.setSecurityToken(var3);
      this.setExpiration(var4);
   }

   public OSSFederationToken(String var1, String var2, String var3, String var4) {
      this.setTempAk(var1);
      this.setTempSk(var2);
      this.setSecurityToken(var3);
      this.setExpirationInGMTFormat(var4);
   }

   public long getExpiration() {
      return this.expiration;
   }

   public String getSecurityToken() {
      return this.securityToken;
   }

   public String getTempAK() {
      return this.tempAk;
   }

   public String getTempSK() {
      return this.tempSk;
   }

   public void setExpiration(long var1) {
      this.expiration = var1;
   }

   public void setExpirationInGMTFormat(String var1) {
      try {
         SimpleDateFormat var2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
         var2.setTimeZone(TimeZone.getTimeZone("UTC"));
         this.expiration = var2.parse(var1).getTime() / 1000L;
      } catch (ParseException var3) {
         if (OSSLog.isEnableLog()) {
            var3.printStackTrace();
         }

         this.expiration = DateUtil.getFixedSkewedTimeMillis() / 1000L + 30L;
      }

   }

   public void setSecurityToken(String var1) {
      this.securityToken = var1;
   }

   public void setTempAk(String var1) {
      this.tempAk = var1;
   }

   public void setTempSk(String var1) {
      this.tempSk = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("OSSFederationToken [tempAk=");
      var1.append(this.tempAk);
      var1.append(", tempSk=");
      var1.append(this.tempSk);
      var1.append(", securityToken=");
      var1.append(this.securityToken);
      var1.append(", expiration=");
      var1.append(this.expiration);
      var1.append("]");
      return var1.toString();
   }
}
