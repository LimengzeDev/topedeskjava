package com.bumptech.glide.load.model.stream;

import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.HttpUrlFetcher;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.ModelCache;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.MultiModelLoaderFactory;
import java.io.InputStream;

public class HttpGlideUrlLoader implements ModelLoader<GlideUrl, InputStream> {
   public static final Option<Integer> TIMEOUT = Option.memory("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 10000);
   private final ModelCache<GlideUrl, GlideUrl> modelCache;

   public HttpGlideUrlLoader() {
      this((ModelCache)null);
   }

   public HttpGlideUrlLoader(ModelCache<GlideUrl, GlideUrl> var1) {
      this.modelCache = var1;
   }

   public ModelLoader.LoadData<InputStream> buildLoadData(GlideUrl var1, int var2, int var3, Options var4) {
      ModelCache var6 = this.modelCache;
      GlideUrl var5 = var1;
      if (var6 != null) {
         var5 = (GlideUrl)var6.get(var1, 0, 0);
         if (var5 == null) {
            this.modelCache.put(var1, 0, 0, var1);
            var5 = var1;
         }
      }

      return new ModelLoader.LoadData(var5, new HttpUrlFetcher(var5, (Integer)var4.get(TIMEOUT)));
   }

   public boolean handles(GlideUrl var1) {
      return true;
   }

   public static class Factory implements ModelLoaderFactory<GlideUrl, InputStream> {
      private final ModelCache<GlideUrl, GlideUrl> modelCache = new ModelCache(500L);

      public ModelLoader<GlideUrl, InputStream> build(MultiModelLoaderFactory var1) {
         return new HttpGlideUrlLoader(this.modelCache);
      }

      public void teardown() {
      }
   }
}
