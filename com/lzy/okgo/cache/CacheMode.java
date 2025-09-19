package com.lzy.okgo.cache;

public enum CacheMode {
   private static final CacheMode[] $VALUES;
   DEFAULT,
   FIRST_CACHE_THEN_REQUEST,
   IF_NONE_CACHE_REQUEST,
   NO_CACHE,
   REQUEST_FAILED_READ_CACHE;

   static {
      CacheMode var2 = new CacheMode("DEFAULT", 0);
      DEFAULT = var2;
      CacheMode var3 = new CacheMode("NO_CACHE", 1);
      NO_CACHE = var3;
      CacheMode var0 = new CacheMode("REQUEST_FAILED_READ_CACHE", 2);
      REQUEST_FAILED_READ_CACHE = var0;
      CacheMode var4 = new CacheMode("IF_NONE_CACHE_REQUEST", 3);
      IF_NONE_CACHE_REQUEST = var4;
      CacheMode var1 = new CacheMode("FIRST_CACHE_THEN_REQUEST", 4);
      FIRST_CACHE_THEN_REQUEST = var1;
      $VALUES = new CacheMode[]{var2, var3, var0, var4, var1};
   }
}
