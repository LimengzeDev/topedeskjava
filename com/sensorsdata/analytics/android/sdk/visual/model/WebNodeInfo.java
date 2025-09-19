package com.sensorsdata.analytics.android.sdk.visual.model;

import java.util.List;

public class WebNodeInfo {
   private List<AlertInfo> alertInfos;
   private Status status;
   private String title;
   private String url;
   private List<WebNode> webNodes;

   private WebNodeInfo(List<WebNode> var1, List<AlertInfo> var2, String var3, String var4, Status var5) {
      this.webNodes = var1;
      this.alertInfos = var2;
      this.title = var3;
      this.url = var4;
      this.status = var5;
   }

   // $FF: synthetic method
   WebNodeInfo(List var1, List var2, String var3, String var4, Status var5, Object var6) {
      this(var1, var2, var3, var4, var5);
   }

   public static WebNodeInfo createPageInfo(String var0, String var1) {
      return (new Builder()).setTitle(var0).setUrl(var1).create();
   }

   public static WebNodeInfo createWebAlertInfo(List<AlertInfo> var0) {
      return (new Builder()).setAlertInfo(var0).setStatus(WebNodeInfo.Status.FAILURE).create();
   }

   public static WebNodeInfo createWebNodesInfo(List<WebNode> var0) {
      return (new Builder()).setWebNodes(var0).setStatus(WebNodeInfo.Status.SUCCESS).create();
   }

   public List<AlertInfo> getAlertInfos() {
      return this.alertInfos;
   }

   public Status getStatus() {
      return this.status;
   }

   public String getTitle() {
      return this.title;
   }

   public String getUrl() {
      return this.url;
   }

   public List<WebNode> getWebNodes() {
      return this.webNodes;
   }

   public static class AlertInfo {
      public String linkText;
      public String linkUrl;
      public String message;
      public String title;

      public AlertInfo(String var1, String var2, String var3, String var4) {
         this.title = var1;
         this.message = var2;
         this.linkText = var3;
         this.linkUrl = var4;
      }
   }

   public static class Builder {
      private List<AlertInfo> alertInfos;
      private Status status;
      private String title;
      private String url;
      private List<WebNode> webNodes;

      WebNodeInfo create() {
         return new WebNodeInfo(this.webNodes, this.alertInfos, this.title, this.url, this.status);
      }

      Builder setAlertInfo(List<AlertInfo> var1) {
         this.alertInfos = var1;
         return this;
      }

      Builder setStatus(Status var1) {
         this.status = var1;
         return this;
      }

      Builder setTitle(String var1) {
         this.title = var1;
         return this;
      }

      Builder setUrl(String var1) {
         this.url = var1;
         return this;
      }

      Builder setWebNodes(List<WebNode> var1) {
         this.webNodes = var1;
         return this;
      }
   }

   public static enum Status {
      private static final Status[] $VALUES;
      FAILURE,
      SUCCESS;

      static {
         Status var0 = new Status("SUCCESS", 0);
         SUCCESS = var0;
         Status var1 = new Status("FAILURE", 1);
         FAILURE = var1;
         $VALUES = new Status[]{var0, var1};
      }
   }
}
