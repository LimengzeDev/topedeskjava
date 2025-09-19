package com.alibaba.sdk.android.oss.model;

public enum ObjectPermission {
   private static final ObjectPermission[] $VALUES;
   Default,
   Private,
   PublicRead,
   PublicReadWrite,
   Unknown;

   private String permissionString;

   static {
      ObjectPermission var4 = new ObjectPermission("Private", 0, "private");
      Private = var4;
      ObjectPermission var2 = new ObjectPermission("PublicRead", 1, "public-read");
      PublicRead = var2;
      ObjectPermission var3 = new ObjectPermission("PublicReadWrite", 2, "public-read-write");
      PublicReadWrite = var3;
      ObjectPermission var1 = new ObjectPermission("Default", 3, "default");
      Default = var1;
      ObjectPermission var0 = new ObjectPermission("Unknown", 4, "");
      Unknown = var0;
      $VALUES = new ObjectPermission[]{var4, var2, var3, var1, var0};
   }

   private ObjectPermission(String var3) {
      this.permissionString = var3;
   }

   public static ObjectPermission parsePermission(String var0) {
      ObjectPermission var4 = Private;
      int var1 = 0;
      ObjectPermission var3 = PublicRead;
      ObjectPermission var5 = PublicReadWrite;

      for(ObjectPermission var6 = Default; var1 < 4; ++var1) {
         ObjectPermission var2 = (new ObjectPermission[]{var4, var3, var5, var6})[var1];
         if (var2.permissionString.equals(var0)) {
            return var2;
         }
      }

      return Unknown;
   }

   public String toString() {
      return this.permissionString;
   }
}
