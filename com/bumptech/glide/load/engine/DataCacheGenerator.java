package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.util.pool.GlideTrace;
import java.io.File;
import java.util.List;

class DataCacheGenerator implements DataFetcherGenerator, DataFetcher.DataCallback<Object> {
   private File cacheFile;
   private final List<Key> cacheKeys;
   private final DataFetcherGenerator.FetcherReadyCallback cb;
   private final DecodeHelper<?> helper;
   private volatile ModelLoader.LoadData<?> loadData;
   private int modelLoaderIndex;
   private List<ModelLoader<File, ?>> modelLoaders;
   private int sourceIdIndex;
   private Key sourceKey;

   DataCacheGenerator(DecodeHelper<?> var1, DataFetcherGenerator.FetcherReadyCallback var2) {
      this(var1.getCacheKeys(), var1, var2);
   }

   DataCacheGenerator(List<Key> var1, DecodeHelper<?> var2, DataFetcherGenerator.FetcherReadyCallback var3) {
      this.sourceIdIndex = -1;
      this.cacheKeys = var1;
      this.helper = var2;
      this.cb = var3;
   }

   private boolean hasNextModelLoader() {
      boolean var1;
      if (this.modelLoaderIndex < this.modelLoaders.size()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void cancel() {
      ModelLoader.LoadData var1 = this.loadData;
      if (var1 != null) {
         var1.fetcher.cancel();
      }

   }

   public void onDataReady(Object var1) {
      this.cb.onDataFetcherReady(this.sourceKey, var1, this.loadData.fetcher, DataSource.DATA_DISK_CACHE, this.sourceKey);
   }

   public void onLoadFailed(Exception var1) {
      this.cb.onDataFetcherFailed(this.sourceKey, var1, this.loadData.fetcher, DataSource.DATA_DISK_CACHE);
   }

   public boolean startNext() {
      GlideTrace.beginSection("DataCacheGenerator.startNext");

      Throwable var10000;
      label650:
      while(true) {
         List var4;
         boolean var10001;
         try {
            var4 = this.modelLoaders;
         } catch (Throwable var61) {
            var10000 = var61;
            var10001 = false;
            break;
         }

         int var1;
         boolean var3;
         label655: {
            var3 = false;
            if (var4 != null) {
               try {
                  if (this.hasNextModelLoader()) {
                     break label655;
                  }
               } catch (Throwable var60) {
                  var10000 = var60;
                  var10001 = false;
                  break;
               }
            }

            int var2;
            try {
               var2 = this.sourceIdIndex + 1;
               this.sourceIdIndex = var2;
               var1 = this.cacheKeys.size();
            } catch (Throwable var59) {
               var10000 = var59;
               var10001 = false;
               break;
            }

            if (var2 >= var1) {
               GlideTrace.endSection();
               return false;
            }

            File var64;
            Key var62;
            try {
               var62 = (Key)this.cacheKeys.get(this.sourceIdIndex);
               DataCacheKey var5 = new DataCacheKey(var62, this.helper.getSignature());
               var64 = this.helper.getDiskCache().get(var5);
               this.cacheFile = var64;
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break;
            }

            if (var64 != null) {
               try {
                  this.sourceKey = var62;
                  this.modelLoaders = this.helper.getModelLoaders(var64);
                  this.modelLoaderIndex = 0;
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break;
               }
            }
            continue;
         }

         try {
            this.loadData = null;
         } catch (Throwable var56) {
            var10000 = var56;
            var10001 = false;
            break;
         }

         while(true) {
            while(true) {
               if (!var3) {
                  try {
                     if (this.hasNextModelLoader()) {
                        var4 = this.modelLoaders;
                        var1 = this.modelLoaderIndex++;
                        this.loadData = ((ModelLoader)var4.get(var1)).buildLoadData(this.cacheFile, this.helper.getWidth(), this.helper.getHeight(), this.helper.getOptions());
                        if (this.loadData == null || !this.helper.hasLoadPath(this.loadData.fetcher.getDataClass())) {
                           continue;
                        }

                        this.loadData.fetcher.loadData(this.helper.getPriority(), this);
                        break;
                     }
                  } catch (Throwable var55) {
                     var10000 = var55;
                     var10001 = false;
                     break label650;
                  }
               }

               GlideTrace.endSection();
               return var3;
            }

            var3 = true;
         }
      }

      Throwable var63 = var10000;
      GlideTrace.endSection();
      throw var63;
   }
}
