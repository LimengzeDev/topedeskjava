package com.alibaba.sdk.android.oss.model;

public enum StorageClass {
   private static final StorageClass[] $VALUES;
   Archive,
   IA,
   Standard,
   Unknown;

   private String storageClassString;

   static {
      StorageClass var1 = new StorageClass("Standard", 0, "Standard");
      Standard = var1;
      StorageClass var0 = new StorageClass("IA", 1, "IA");
      IA = var0;
      StorageClass var3 = new StorageClass("Archive", 2, "Archive");
      Archive = var3;
      StorageClass var2 = new StorageClass("Unknown", 3, "Unknown");
      Unknown = var2;
      $VALUES = new StorageClass[]{var1, var0, var3, var2};
   }

   private StorageClass(String var3) {
      this.storageClassString = var3;
   }

   public static StorageClass parse(String var0) {
      StorageClass[] var4 = values();
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         StorageClass var3 = var4[var1];
         if (var3.toString().equals(var0)) {
            return var3;
         }
      }

      StringBuilder var5 = new StringBuilder();
      var5.append("Unable to parse ");
      var5.append(var0);
      throw new IllegalArgumentException(var5.toString());
   }

   public String toString() {
      return this.storageClassString;
   }
}
