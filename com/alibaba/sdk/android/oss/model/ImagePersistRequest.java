package com.alibaba.sdk.android.oss.model;

public class ImagePersistRequest extends OSSRequest {
   public String mAction;
   public String mFromBucket;
   public String mFromObjectkey;
   public String mToBucketName;
   public String mToObjectKey;

   public ImagePersistRequest(String var1, String var2, String var3, String var4, String var5) {
      this.mFromBucket = var1;
      this.mFromObjectkey = var2;
      this.mToBucketName = var3;
      this.mToObjectKey = var4;
      this.mAction = var5;
   }
}
