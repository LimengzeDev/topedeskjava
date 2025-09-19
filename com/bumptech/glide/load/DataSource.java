package com.bumptech.glide.load;

public enum DataSource {
   private static final DataSource[] $VALUES;
   DATA_DISK_CACHE,
   LOCAL,
   MEMORY_CACHE,
   REMOTE,
   RESOURCE_DISK_CACHE;

   static {
      DataSource var3 = new DataSource("LOCAL", 0);
      LOCAL = var3;
      DataSource var0 = new DataSource("REMOTE", 1);
      REMOTE = var0;
      DataSource var1 = new DataSource("DATA_DISK_CACHE", 2);
      DATA_DISK_CACHE = var1;
      DataSource var2 = new DataSource("RESOURCE_DISK_CACHE", 3);
      RESOURCE_DISK_CACHE = var2;
      DataSource var4 = new DataSource("MEMORY_CACHE", 4);
      MEMORY_CACHE = var4;
      $VALUES = new DataSource[]{var3, var0, var1, var2, var4};
   }
}
