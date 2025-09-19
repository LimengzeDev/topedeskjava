package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.util.pool.GlideTrace;
import java.io.File;
import java.util.List;

class ResourceCacheGenerator implements DataFetcherGenerator, DataFetcher.DataCallback<Object> {
   private File cacheFile;
   private final DataFetcherGenerator.FetcherReadyCallback cb;
   private ResourceCacheKey currentKey;
   private final DecodeHelper<?> helper;
   private volatile ModelLoader.LoadData<?> loadData;
   private int modelLoaderIndex;
   private List<ModelLoader<File, ?>> modelLoaders;
   private int resourceClassIndex = -1;
   private int sourceIdIndex;
   private Key sourceKey;

   ResourceCacheGenerator(DecodeHelper<?> var1, DataFetcherGenerator.FetcherReadyCallback var2) {
      this.helper = var1;
      this.cb = var2;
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
      this.cb.onDataFetcherReady(this.sourceKey, var1, this.loadData.fetcher, DataSource.RESOURCE_DISK_CACHE, this.currentKey);
   }

   public void onLoadFailed(Exception var1) {
      this.cb.onDataFetcherFailed(this.currentKey, var1, this.loadData.fetcher, DataSource.RESOURCE_DISK_CACHE);
   }

   public boolean startNext() {
      GlideTrace.beginSection("ResourceCacheGenerator.startNext");

      Throwable var10000;
      label1229: {
         boolean var4;
         List var6;
         boolean var10001;
         try {
            var6 = this.helper.getCacheKeys();
            var4 = var6.isEmpty();
         } catch (Throwable var117) {
            var10000 = var117;
            var10001 = false;
            break label1229;
         }

         boolean var3 = false;
         if (var4) {
            GlideTrace.endSection();
            return false;
         }

         label1230: {
            List var7;
            try {
               var7 = this.helper.getRegisteredResourceClasses();
               if (var7.isEmpty()) {
                  var3 = File.class.equals(this.helper.getTranscodeClass());
                  break label1230;
               }
            } catch (Throwable var120) {
               var10000 = var120;
               var10001 = false;
               break label1229;
            }

            int var1;
            while(true) {
               try {
                  if (this.modelLoaders != null && this.hasNextModelLoader()) {
                     break;
                  }
               } catch (Throwable var119) {
                  var10000 = var119;
                  var10001 = false;
                  break label1229;
               }

               label1232: {
                  int var2;
                  try {
                     var1 = this.resourceClassIndex + 1;
                     this.resourceClassIndex = var1;
                     if (var1 < var7.size()) {
                        break label1232;
                     }

                     var1 = this.sourceIdIndex + 1;
                     this.sourceIdIndex = var1;
                     var2 = var6.size();
                  } catch (Throwable var118) {
                     var10000 = var118;
                     var10001 = false;
                     break label1229;
                  }

                  if (var1 >= var2) {
                     GlideTrace.endSection();
                     return false;
                  }

                  try {
                     this.resourceClassIndex = 0;
                  } catch (Throwable var116) {
                     var10000 = var116;
                     var10001 = false;
                     break label1229;
                  }
               }

               Key var5;
               File var125;
               try {
                  var5 = (Key)var6.get(this.sourceIdIndex);
                  Class var9 = (Class)var7.get(this.resourceClassIndex);
                  Transformation var8 = this.helper.getTransformation(var9);
                  ResourceCacheKey var10 = new ResourceCacheKey(this.helper.getArrayPool(), var5, this.helper.getSignature(), this.helper.getWidth(), this.helper.getHeight(), var8, var9, this.helper.getOptions());
                  this.currentKey = var10;
                  var125 = this.helper.getDiskCache().get(this.currentKey);
                  this.cacheFile = var125;
               } catch (Throwable var115) {
                  var10000 = var115;
                  var10001 = false;
                  break label1229;
               }

               if (var125 != null) {
                  try {
                     this.sourceKey = var5;
                     this.modelLoaders = this.helper.getModelLoaders(var125);
                     this.modelLoaderIndex = 0;
                  } catch (Throwable var114) {
                     var10000 = var114;
                     var10001 = false;
                     break label1229;
                  }
               }
            }

            try {
               this.loadData = null;
            } catch (Throwable var113) {
               var10000 = var113;
               var10001 = false;
               break label1229;
            }

            while(true) {
               while(true) {
                  if (!var3) {
                     try {
                        if (this.hasNextModelLoader()) {
                           List var121 = this.modelLoaders;
                           var1 = this.modelLoaderIndex++;
                           this.loadData = ((ModelLoader)var121.get(var1)).buildLoadData(this.cacheFile, this.helper.getWidth(), this.helper.getHeight(), this.helper.getOptions());
                           if (this.loadData == null || !this.helper.hasLoadPath(this.loadData.fetcher.getDataClass())) {
                              continue;
                           }

                           this.loadData.fetcher.loadData(this.helper.getPriority(), this);
                           break;
                        }
                     } catch (Throwable var112) {
                        var10000 = var112;
                        var10001 = false;
                        break label1229;
                     }
                  }

                  GlideTrace.endSection();
                  return var3;
               }

               var3 = true;
            }
         }

         if (var3) {
            GlideTrace.endSection();
            return false;
         }

         label1168:
         try {
            StringBuilder var123 = new StringBuilder();
            var123.append("Failed to find any load path from ");
            var123.append(this.helper.getModelClass());
            var123.append(" to ");
            var123.append(this.helper.getTranscodeClass());
            IllegalStateException var124 = new IllegalStateException(var123.toString());
            throw var124;
         } catch (Throwable var111) {
            var10000 = var111;
            var10001 = false;
            break label1168;
         }
      }

      Throwable var122 = var10000;
      GlideTrace.endSection();
      throw var122;
   }
}
