package com.bumptech.glide.integration.sqljournaldiskcache;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.SafeKeyGenerator;
import com.bumptech.glide.util.Util;
import java.io.File;

public final class GlideJournaledLruDiskCacheWrapper implements DiskCache {
   public static final String DEFAULT_CACHE_DIR = "glide_cache";
   private static final long DEFAULT_GLIDE_CACHE_SIZE_BYTES = 524288000L;
   public static final String KEY_VALUE_STORE_PREFIX = "com.google.android.apps.photos.diskcache.GlideJournaledLruDiskCacheWrapper";
   private final JournaledLruDiskCache diskCache;
   private final DiskCacheDbHelper diskCacheDbHelper;
   private final SafeKeyGenerator safeKeyGenerator;

   private GlideJournaledLruDiskCacheWrapper(File var1, DiskCacheDbHelper var2, long var3, Clock var5) {
      this.diskCacheDbHelper = var2;
      this.safeKeyGenerator = new SafeKeyGenerator();
      this.diskCache = new JournaledLruDiskCache(var1, var2, 524288000L, var3, var5);
   }

   public static GlideJournaledLruDiskCacheWrapper newInstance(Context var0, File var1) {
      return newInstance(var0, var1, Long.MAX_VALUE, new DefaultClock());
   }

   public static GlideJournaledLruDiskCacheWrapper newInstance(Context var0, File var1, long var2, Clock var4) {
      return new GlideJournaledLruDiskCacheWrapper(var1, DiskCacheDbHelper.forProd(var0), var2, var4);
   }

   public void clear() {
      this.diskCache.clear();
   }

   public void delete(Key var1) {
      String var2 = this.safeKeyGenerator.getSafeKey(var1);
      this.diskCache.delete(var2);
   }

   public File get(Key var1) {
      String var2 = this.safeKeyGenerator.getSafeKey(var1);
      return this.diskCache.get(var2);
   }

   public long getCurrentSizeBytes() {
      return this.diskCache.getCurrentSizeBytes();
   }

   @Deprecated
   public SQLiteDatabase getWritableDatabase() {
      return this.diskCacheDbHelper.getWritableDatabase();
   }

   public void put(Key var1, DiskCache.Writer var2) {
      String var6 = this.safeKeyGenerator.getSafeKey(var1);
      File var3 = this.diskCache.beginPut(var6);
      if (var3 != null) {
         try {
            if (var2.write(var3)) {
               this.diskCache.commitPut(var6, var3);
            }
         } finally {
            this.diskCache.abortPutIfNotCommitted(var6, var3);
         }
      }

   }

   public void setMaximumSizeBytes(long var1) {
      Util.assertBackgroundThread();
      this.diskCache.setMaximumSizeBytes(var1);
   }
}
