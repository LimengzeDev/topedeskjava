package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import java.io.File;

@Deprecated
public final class ExternalCacheDiskCacheFactory extends DiskLruCacheFactory {
   public ExternalCacheDiskCacheFactory(Context var1) {
      this(var1, "image_manager_disk_cache", 262144000);
   }

   public ExternalCacheDiskCacheFactory(Context var1, int var2) {
      this(var1, "image_manager_disk_cache", var2);
   }

   public ExternalCacheDiskCacheFactory(Context var1, String var2, int var3) {
      super(new DiskLruCacheFactory.CacheDirectoryGetter(var1, var2) {
         final Context val$context;
         final String val$diskCacheName;

         {
            this.val$context = var1;
            this.val$diskCacheName = var2;
         }

         public File getCacheDirectory() {
            File var1 = this.val$context.getExternalCacheDir();
            if (var1 == null) {
               return null;
            } else {
               return this.val$diskCacheName != null ? new File(var1, this.val$diskCacheName) : var1;
            }
         }
      }, (long)var3);
   }
}
