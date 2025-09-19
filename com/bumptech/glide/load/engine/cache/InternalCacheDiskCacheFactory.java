package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import java.io.File;

public final class InternalCacheDiskCacheFactory extends DiskLruCacheFactory {
   public InternalCacheDiskCacheFactory(Context var1) {
      this(var1, "image_manager_disk_cache", 262144000L);
   }

   public InternalCacheDiskCacheFactory(Context var1, long var2) {
      this(var1, "image_manager_disk_cache", var2);
   }

   public InternalCacheDiskCacheFactory(Context var1, String var2, long var3) {
      super(new DiskLruCacheFactory.CacheDirectoryGetter(var1, var2) {
         final Context val$context;
         final String val$diskCacheName;

         {
            this.val$context = var1;
            this.val$diskCacheName = var2;
         }

         public File getCacheDirectory() {
            File var1 = this.val$context.getCacheDir();
            if (var1 == null) {
               return null;
            } else {
               return this.val$diskCacheName != null ? new File(var1, this.val$diskCacheName) : var1;
            }
         }
      }, var3);
   }
}
