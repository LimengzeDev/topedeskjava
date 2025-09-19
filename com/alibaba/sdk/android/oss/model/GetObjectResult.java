package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.internal.CheckCRC64DownloadInputStream;
import java.io.InputStream;

public class GetObjectResult extends OSSResult {
   private long contentLength;
   private ObjectMetadata metadata = new ObjectMetadata();
   private InputStream objectContent;

   public Long getClientCRC() {
      InputStream var1 = this.objectContent;
      return var1 != null && var1 instanceof CheckCRC64DownloadInputStream ? ((CheckCRC64DownloadInputStream)var1).getClientCRC64() : super.getClientCRC();
   }

   public long getContentLength() {
      return this.contentLength;
   }

   public ObjectMetadata getMetadata() {
      return this.metadata;
   }

   public InputStream getObjectContent() {
      return this.objectContent;
   }

   public void setContentLength(long var1) {
      this.contentLength = var1;
   }

   public void setMetadata(ObjectMetadata var1) {
      this.metadata = var1;
   }

   public void setObjectContent(InputStream var1) {
      this.objectContent = var1;
   }
}
