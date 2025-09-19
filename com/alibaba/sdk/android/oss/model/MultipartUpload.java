package com.alibaba.sdk.android.oss.model;

import java.util.Date;

public class MultipartUpload {
   private Date initiated;
   private String key;
   private String storageClass;
   private String uploadId;

   public Date getInitiated() {
      return this.initiated;
   }

   public String getKey() {
      return this.key;
   }

   public String getStorageClass() {
      return this.storageClass;
   }

   public String getUploadId() {
      return this.uploadId;
   }

   public void setInitiated(Date var1) {
      this.initiated = var1;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public void setStorageClass(String var1) {
      this.storageClass = var1;
   }

   public void setUploadId(String var1) {
      this.uploadId = var1;
   }
}
