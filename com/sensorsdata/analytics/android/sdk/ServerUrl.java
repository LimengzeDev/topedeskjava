package com.sensorsdata.analytics.android.sdk;

import android.net.Uri;
import android.text.TextUtils;

public class ServerUrl {
   private String baseUrl;
   private String host;
   private String project;
   private String token;
   private String url;

   private ServerUrl() {
   }

   public ServerUrl(String var1) {
      this.url = var1;
      if (!TextUtils.isEmpty(var1)) {
         this.baseUrl = this.getBaseUrl(var1);
         Uri var6 = Uri.parse(var1);

         try {
            this.host = var6.getHost();
            this.token = var6.getQueryParameter("token");
            this.project = var6.getQueryParameter("project");
         } catch (Exception var4) {
            SALog.printStackTrace(var4);
         } finally {
            if (TextUtils.isEmpty(this.host)) {
               this.host = "";
            }

            if (TextUtils.isEmpty(this.project)) {
               this.project = "default";
            }

            if (TextUtils.isEmpty(this.token)) {
               this.token = "";
            }

         }
      }

   }

   public boolean check(ServerUrl var1) {
      if (var1 != null) {
         boolean var2;
         try {
            if (!this.getHost().equals(var1.getHost())) {
               return false;
            }

            var2 = this.getProject().equals(var1.getProject());
         } catch (Exception var3) {
            SALog.printStackTrace(var3);
            return false;
         }

         if (var2) {
            return true;
         }
      }

      return false;
   }

   public String getBaseUrl() {
      return this.baseUrl;
   }

   public String getBaseUrl(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         int var2 = var1.lastIndexOf("/");
         if (var2 != -1) {
            return var1.substring(0, var2);
         }
      }

      return "";
   }

   public String getHost() {
      return this.host;
   }

   public String getProject() {
      return this.project;
   }

   public String getToken() {
      return this.token;
   }

   public String getUrl() {
      return this.url;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("url=");
      var1.append(this.url);
      var1.append(",baseUrl");
      var1.append(this.baseUrl);
      var1.append(",host=");
      var1.append(this.host);
      var1.append(",project=");
      var1.append(this.project);
      var1.append(",token=");
      var1.append(this.token);
      return var1.toString();
   }
}
