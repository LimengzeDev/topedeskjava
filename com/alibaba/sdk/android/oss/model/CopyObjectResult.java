package com.alibaba.sdk.android.oss.model;

import java.util.Date;

public class CopyObjectResult extends OSSResult {
   private String etag;
   private Date lastModified;

   public String getETag() {
      return this.etag;
   }

   public Date getLastModified() {
      return this.lastModified;
   }

   public void setEtag(String var1) {
      this.etag = var1;
   }

   public void setLastModified(Date var1) {
      this.lastModified = var1;
   }
}
