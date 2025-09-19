package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.util.LogTime;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

class SourceGenerator implements DataFetcherGenerator, DataFetcherGenerator.FetcherReadyCallback {
   private static final String TAG = "SourceGenerator";
   private final DataFetcherGenerator.FetcherReadyCallback cb;
   private volatile Object dataToCache;
   private final DecodeHelper<?> helper;
   private volatile ModelLoader.LoadData<?> loadData;
   private volatile int loadDataListIndex;
   private volatile DataCacheKey originalKey;
   private volatile DataCacheGenerator sourceCacheGenerator;

   SourceGenerator(DecodeHelper<?> var1, DataFetcherGenerator.FetcherReadyCallback var2) {
      this.helper = var1;
      this.cb = var2;
   }

   private boolean cacheData(Object var1) throws IOException {
      long var4 = LogTime.getLogTime();
      boolean var2 = true;

      label330: {
         DataRewinder var6;
         label329: {
            label328: {
               Throwable var10000;
               label334: {
                  boolean var3;
                  Encoder var7;
                  DataCacheKey var10;
                  DiskCache var44;
                  boolean var10001;
                  try {
                     var6 = this.helper.getRewinder(var1);
                     Object var9 = var6.rewindAndGet();
                     var7 = this.helper.getSourceEncoder(var9);
                     DataCacheWriter var8 = new DataCacheWriter(var7, var9, this.helper.getOptions());
                     var10 = new DataCacheKey(this.loadData.sourceKey, this.helper.getSignature());
                     var44 = this.helper.getDiskCache();
                     var44.put(var10, var8);
                     var3 = Log.isLoggable("SourceGenerator", 2);
                  } catch (Throwable var39) {
                     var10000 = var39;
                     var10001 = false;
                     break label334;
                  }

                  if (var3) {
                     try {
                        StringBuilder var43 = new StringBuilder();
                        var43.append("Finished encoding source to cache, key: ");
                        var43.append(var10);
                        var43.append(", data: ");
                        var43.append(var1);
                        var43.append(", encoder: ");
                        var43.append(var7);
                        var43.append(", duration: ");
                        var43.append(LogTime.getElapsedMillis(var4));
                        Log.v("SourceGenerator", var43.toString());
                     } catch (Throwable var38) {
                        var10000 = var38;
                        var10001 = false;
                        break label334;
                     }
                  }

                  try {
                     if (var44.get(var10) != null) {
                        this.originalKey = var10;
                        DataCacheGenerator var41 = new DataCacheGenerator(Collections.singletonList(this.loadData.sourceKey), this.helper, this);
                        this.sourceCacheGenerator = var41;
                        break label328;
                     }
                  } catch (Throwable var40) {
                     var10000 = var40;
                     var10001 = false;
                     break label334;
                  }

                  label315:
                  try {
                     if (Log.isLoggable("SourceGenerator", 3)) {
                        StringBuilder var42 = new StringBuilder();
                        var42.append("Attempt to write: ");
                        var42.append(this.originalKey);
                        var42.append(", data: ");
                        var42.append(var1);
                        var42.append(" to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
                        Log.d("SourceGenerator", var42.toString());
                     }
                     break label329;
                  } catch (Throwable var37) {
                     var10000 = var37;
                     var10001 = false;
                     break label315;
                  }
               }

               var1 = var10000;
               var2 = false;
               break label330;
            }

            this.loadData.fetcher.cleanup();
            return true;
         }

         label310:
         try {
            this.cb.onDataFetcherReady(this.loadData.sourceKey, var6.rewindAndGet(), this.loadData.fetcher, this.loadData.fetcher.getDataSource(), this.loadData.sourceKey);
            return false;
         } finally {
            break label310;
         }
      }

      if (!var2) {
         this.loadData.fetcher.cleanup();
      }

      throw var1;
   }

   private boolean hasNextModelLoader() {
      boolean var1;
      if (this.loadDataListIndex < this.helper.getLoadData().size()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void startNextLoad(ModelLoader.LoadData<?> var1) {
      this.loadData.fetcher.loadData(this.helper.getPriority(), new DataFetcher.DataCallback<Object>(this, var1) {
         final SourceGenerator this$0;
         final ModelLoader.LoadData val$toStart;

         {
            this.this$0 = var1;
            this.val$toStart = var2;
         }

         public void onDataReady(Object var1) {
            if (this.this$0.isCurrentRequest(this.val$toStart)) {
               this.this$0.onDataReadyInternal(this.val$toStart, var1);
            }

         }

         public void onLoadFailed(Exception var1) {
            if (this.this$0.isCurrentRequest(this.val$toStart)) {
               this.this$0.onLoadFailedInternal(this.val$toStart, var1);
            }

         }
      });
   }

   public void cancel() {
      ModelLoader.LoadData var1 = this.loadData;
      if (var1 != null) {
         var1.fetcher.cancel();
      }

   }

   boolean isCurrentRequest(ModelLoader.LoadData<?> var1) {
      ModelLoader.LoadData var3 = this.loadData;
      boolean var2;
      if (var3 != null && var3 == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void onDataFetcherFailed(Key var1, Exception var2, DataFetcher<?> var3, DataSource var4) {
      this.cb.onDataFetcherFailed(var1, var2, var3, this.loadData.fetcher.getDataSource());
   }

   public void onDataFetcherReady(Key var1, Object var2, DataFetcher<?> var3, DataSource var4, Key var5) {
      this.cb.onDataFetcherReady(var1, var2, var3, this.loadData.fetcher.getDataSource(), var1);
   }

   void onDataReadyInternal(ModelLoader.LoadData<?> var1, Object var2) {
      DiskCacheStrategy var3 = this.helper.getDiskCacheStrategy();
      if (var2 != null && var3.isDataCacheable(var1.fetcher.getDataSource())) {
         this.dataToCache = var2;
         this.cb.reschedule();
      } else {
         this.cb.onDataFetcherReady(var1.sourceKey, var2, var1.fetcher, var1.fetcher.getDataSource(), this.originalKey);
      }

   }

   void onLoadFailedInternal(ModelLoader.LoadData<?> var1, Exception var2) {
      this.cb.onDataFetcherFailed(this.originalKey, var2, var1.fetcher, var1.fetcher.getDataSource());
   }

   public void reschedule() {
      throw new UnsupportedOperationException();
   }

   public boolean startNext() {
      boolean var2;
      if (this.dataToCache != null) {
         label51: {
            Object var3 = this.dataToCache;
            this.dataToCache = null;

            try {
               var2 = this.cacheData(var3);
            } catch (IOException var4) {
               if (Log.isLoggable("SourceGenerator", 3)) {
                  Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", var4);
               }
               break label51;
            }

            if (!var2) {
               return true;
            }
         }
      }

      if (this.sourceCacheGenerator != null && this.sourceCacheGenerator.startNext()) {
         return true;
      } else {
         this.sourceCacheGenerator = null;
         this.loadData = null;
         var2 = false;

         while(!var2 && this.hasNextModelLoader()) {
            List var5 = this.helper.getLoadData();
            int var1 = this.loadDataListIndex++;
            this.loadData = (ModelLoader.LoadData)var5.get(var1);
            if (this.loadData != null && (this.helper.getDiskCacheStrategy().isDataCacheable(this.loadData.fetcher.getDataSource()) || this.helper.hasLoadPath(this.loadData.fetcher.getDataClass()))) {
               this.startNextLoad(this.loadData);
               var2 = true;
            }
         }

         return var2;
      }
   }
}
