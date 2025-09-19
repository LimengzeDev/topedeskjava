package com.bumptech.glide.load.engine.cache;

import android.util.Log;
import com.bumptech.glide.disklrucache.DiskLruCache;
import com.bumptech.glide.load.Key;
import java.io.File;
import java.io.IOException;

public class DiskLruCacheWrapper implements DiskCache {
   private static final int APP_VERSION = 1;
   private static final String TAG = "DiskLruCacheWrapper";
   private static final int VALUE_COUNT = 1;
   private static DiskLruCacheWrapper wrapper;
   private final File directory;
   private DiskLruCache diskLruCache;
   private final long maxSize;
   private final SafeKeyGenerator safeKeyGenerator;
   private final DiskCacheWriteLocker writeLocker = new DiskCacheWriteLocker();

   @Deprecated
   protected DiskLruCacheWrapper(File var1, long var2) {
      this.directory = var1;
      this.maxSize = var2;
      this.safeKeyGenerator = new SafeKeyGenerator();
   }

   public static DiskCache create(File var0, long var1) {
      return new DiskLruCacheWrapper(var0, var1);
   }

   @Deprecated
   public static DiskCache get(File var0, long var1) {
      Class var3 = DiskLruCacheWrapper.class;
      synchronized(var3){}

      DiskLruCacheWrapper var7;
      try {
         if (wrapper == null) {
            DiskLruCacheWrapper var4 = new DiskLruCacheWrapper(var0, var1);
            wrapper = var4;
         }

         var7 = wrapper;
      } finally {
         ;
      }

      return var7;
   }

   private DiskLruCache getDiskCache() throws IOException {
      synchronized(this){}

      DiskLruCache var1;
      try {
         if (this.diskLruCache == null) {
            this.diskLruCache = DiskLruCache.open(this.directory, 1, 1, this.maxSize);
         }

         var1 = this.diskLruCache;
      } finally {
         ;
      }

      return var1;
   }

   private void resetDiskCache() {
      synchronized(this){}

      try {
         this.diskLruCache = null;
      } finally {
         ;
      }

   }

   public void clear() {
      synchronized(this){}

      Throwable var10000;
      Throwable var27;
      label203: {
         boolean var10001;
         label208: {
            label201: {
               IOException var1;
               try {
                  try {
                     this.getDiskCache().delete();
                     break label208;
                  } catch (IOException var25) {
                     var1 = var25;
                  }
               } catch (Throwable var26) {
                  var10000 = var26;
                  var10001 = false;
                  break label201;
               }

               label196:
               try {
                  if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                     Log.w("DiskLruCacheWrapper", "Unable to clear disk cache or disk cache cleared externally", var1);
                  }
                  break label208;
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label196;
               }
            }

            var27 = var10000;

            try {
               this.resetDiskCache();
               throw var27;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label203;
            }
         }

         label192:
         try {
            this.resetDiskCache();
            return;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label192;
         }
      }

      var27 = var10000;
      throw var27;
   }

   public void delete(Key var1) {
      String var3 = this.safeKeyGenerator.getSafeKey(var1);

      try {
         this.getDiskCache().remove(var3);
      } catch (IOException var2) {
         if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
            Log.w("DiskLruCacheWrapper", "Unable to delete from disk cache", var2);
         }
      }

   }

   public File get(Key var1) {
      String var3 = this.safeKeyGenerator.getSafeKey(var1);
      StringBuilder var2;
      if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
         var2 = new StringBuilder();
         var2.append("Get: Obtained: ");
         var2.append(var3);
         var2.append(" for for Key: ");
         var2.append(var1);
         Log.v("DiskLruCacheWrapper", var2.toString());
      }

      var2 = null;

      IOException var10000;
      File var6;
      label34: {
         boolean var10001;
         DiskLruCache.Value var7;
         try {
            var7 = this.getDiskCache().get(var3);
         } catch (IOException var5) {
            var10000 = var5;
            var10001 = false;
            break label34;
         }

         var6 = var2;
         if (var7 == null) {
            return var6;
         }

         try {
            var6 = var7.getFile(0);
            return var6;
         } catch (IOException var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      IOException var8 = var10000;
      var6 = var2;
      if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
         Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", var8);
         var6 = var2;
      }

      return var6;
   }

   public void put(Key param1, DiskCache.Writer param2) {
      // $FF: Couldn't be decompiled
   }
}
