package com.alibaba.sdk.android.oss.model;

public enum CannedAccessControlList {
   private static final CannedAccessControlList[] $VALUES;
   Default,
   Private,
   PublicRead,
   PublicReadWrite;

   private String ACLString;

   static {
      CannedAccessControlList var3 = new CannedAccessControlList("Private", 0, "private");
      Private = var3;
      CannedAccessControlList var0 = new CannedAccessControlList("PublicRead", 1, "public-read");
      PublicRead = var0;
      CannedAccessControlList var1 = new CannedAccessControlList("PublicReadWrite", 2, "public-read-write");
      PublicReadWrite = var1;
      CannedAccessControlList var2 = new CannedAccessControlList("Default", 3, "default");
      Default = var2;
      $VALUES = new CannedAccessControlList[]{var3, var0, var1, var2};
   }

   private CannedAccessControlList(String var3) {
      this.ACLString = var3;
   }

   public static CannedAccessControlList parseACL(String var0) {
      CannedAccessControlList[] var4 = values();
      int var2 = var4.length;
      int var1 = 0;

      CannedAccessControlList var5;
      while(true) {
         if (var1 >= var2) {
            var5 = null;
            break;
         }

         CannedAccessControlList var3 = var4[var1];
         if (var3.toString().equals(var0)) {
            var5 = var3;
            break;
         }

         ++var1;
      }

      return var5;
   }

   public String toString() {
      return this.ACLString;
   }
}
