package com.alibaba.sdk.android.oss.model;

public class OSSRequest {
   private Enum CRC64;
   private boolean isAuthorizationRequired = true;

   public OSSRequest() {
      this.CRC64 = OSSRequest.CRC64Config.NULL;
   }

   public Enum getCRC64() {
      return this.CRC64;
   }

   public boolean isAuthorizationRequired() {
      return this.isAuthorizationRequired;
   }

   public void setCRC64(Enum var1) {
      this.CRC64 = var1;
   }

   public void setIsAuthorizationRequired(boolean var1) {
      this.isAuthorizationRequired = var1;
   }

   public static enum CRC64Config {
      private static final CRC64Config[] $VALUES;
      NO,
      NULL,
      YES;

      static {
         CRC64Config var2 = new CRC64Config("NULL", 0);
         NULL = var2;
         CRC64Config var0 = new CRC64Config("YES", 1);
         YES = var0;
         CRC64Config var1 = new CRC64Config("NO", 2);
         NO = var1;
         $VALUES = new CRC64Config[]{var2, var0, var1};
      }
   }
}
