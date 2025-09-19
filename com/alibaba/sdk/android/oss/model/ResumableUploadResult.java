package com.alibaba.sdk.android.oss.model;

public class ResumableUploadResult extends CompleteMultipartUploadResult {
   public ResumableUploadResult(CompleteMultipartUploadResult var1) {
      this.setRequestId(var1.getRequestId());
      this.setResponseHeader(var1.getResponseHeader());
      this.setStatusCode(var1.getStatusCode());
      this.setClientCRC(var1.getClientCRC());
      this.setServerCRC(var1.getServerCRC());
      this.setBucketName(var1.getBucketName());
      this.setObjectKey(var1.getObjectKey());
      this.setETag(var1.getETag());
      this.setLocation(var1.getLocation());
      this.setServerCallbackReturnBody(var1.getServerCallbackReturnBody());
   }
}
