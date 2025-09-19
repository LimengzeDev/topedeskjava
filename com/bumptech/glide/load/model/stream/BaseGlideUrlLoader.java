package com.bumptech.glide.load.model.stream;

import android.text.TextUtils;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.Headers;
import com.bumptech.glide.load.model.ModelCache;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public abstract class BaseGlideUrlLoader<Model> implements ModelLoader<Model, InputStream> {
   private final ModelLoader<GlideUrl, InputStream> concreteLoader;
   private final ModelCache<Model, GlideUrl> modelCache;

   protected BaseGlideUrlLoader(ModelLoader<GlideUrl, InputStream> var1) {
      this(var1, (ModelCache)null);
   }

   protected BaseGlideUrlLoader(ModelLoader<GlideUrl, InputStream> var1, ModelCache<Model, GlideUrl> var2) {
      this.concreteLoader = var1;
      this.modelCache = var2;
   }

   private static List<Key> getAlternateKeys(Collection<String> var0) {
      ArrayList var1 = new ArrayList(var0.size());
      Iterator var2 = var0.iterator();

      while(var2.hasNext()) {
         var1.add(new GlideUrl((String)var2.next()));
      }

      return var1;
   }

   public ModelLoader.LoadData<InputStream> buildLoadData(Model var1, int var2, int var3, Options var4) {
      ModelCache var5 = this.modelCache;
      GlideUrl var9;
      if (var5 != null) {
         var9 = (GlideUrl)var5.get(var1, var2, var3);
      } else {
         var9 = null;
      }

      GlideUrl var6 = var9;
      if (var9 == null) {
         String var10 = this.getUrl(var1, var2, var3, var4);
         if (TextUtils.isEmpty(var10)) {
            return null;
         }

         var6 = new GlideUrl(var10, this.getHeaders(var1, var2, var3, var4));
         var5 = this.modelCache;
         if (var5 != null) {
            var5.put(var1, var2, var3, var6);
         }
      }

      List var7 = this.getAlternateUrls(var1, var2, var3, var4);
      ModelLoader.LoadData var8 = this.concreteLoader.buildLoadData(var6, var2, var3, var4);
      return var8 != null && !var7.isEmpty() ? new ModelLoader.LoadData(var8.sourceKey, getAlternateKeys(var7), var8.fetcher) : var8;
   }

   protected List<String> getAlternateUrls(Model var1, int var2, int var3, Options var4) {
      return Collections.emptyList();
   }

   protected Headers getHeaders(Model var1, int var2, int var3, Options var4) {
      return Headers.DEFAULT;
   }

   protected abstract String getUrl(Model var1, int var2, int var3, Options var4);
}
