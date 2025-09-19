package com.tpln.view.widget.okgo;

public class OssFileInfo {
   private int code;
   private int currentTime;
   private DataBean data;
   private String message;

   public int getCode() {
      return this.code;
   }

   public int getCurrentTime() {
      return this.currentTime;
   }

   public DataBean getData() {
      return this.data;
   }

   public String getMessage() {
      return this.message;
   }

   public void setCode(int var1) {
      this.code = var1;
   }

   public void setCurrentTime(int var1) {
      this.currentTime = var1;
   }

   public void setData(DataBean var1) {
      this.data = var1;
   }

   public void setMessage(String var1) {
      this.message = var1;
   }

   public static class DataBean {
      private String cdnUrl;
      private String rawUrl;
      private String storedInfo;

      public String getCdnUrl() {
         return this.cdnUrl;
      }

      public String getRawUrl() {
         return this.rawUrl;
      }

      public String getStoredInfo() {
         return this.storedInfo;
      }

      public void setCdnUrl(String var1) {
         this.cdnUrl = var1;
      }

      public void setRawUrl(String var1) {
         this.rawUrl = var1;
      }

      public void setStoredInfo(String var1) {
         this.storedInfo = var1;
      }
   }
}
