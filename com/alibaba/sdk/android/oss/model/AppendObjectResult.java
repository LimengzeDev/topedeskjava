package com.alibaba.sdk.android.oss.model;

public class AppendObjectResult extends OSSResult {
   private long nextPosition;
   private String objectCRC64;

   public long getNextPosition() {
      return this.nextPosition;
   }

   public String getObjectCRC64() {
      return this.objectCRC64;
   }

   public void setNextPosition(Long var1) {
      this.nextPosition = var1;
   }

   public void setObjectCRC64(String var1) {
      this.objectCRC64 = var1;
   }
}
