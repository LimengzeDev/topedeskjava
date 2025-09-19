package ren.yale.android.cachewebviewlib;

public enum CacheType {
   private static final CacheType[] $VALUES;
   FORCE,
   NORMAL;

   static {
      CacheType var0 = new CacheType("NORMAL", 0);
      NORMAL = var0;
      CacheType var1 = new CacheType("FORCE", 1);
      FORCE = var1;
      $VALUES = new CacheType[]{var0, var1};
   }
}
