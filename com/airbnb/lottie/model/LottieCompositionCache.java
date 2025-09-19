package com.airbnb.lottie.model;

import androidx.collection.LruCache;
import com.airbnb.lottie.LottieComposition;

public class LottieCompositionCache {
   private static final LottieCompositionCache INSTANCE = new LottieCompositionCache();
   private final LruCache<String, LottieComposition> cache = new LruCache(20);

   LottieCompositionCache() {
   }

   public static LottieCompositionCache getInstance() {
      return INSTANCE;
   }

   public void clear() {
      this.cache.evictAll();
   }

   public LottieComposition get(String var1) {
      return var1 == null ? null : (LottieComposition)this.cache.get(var1);
   }

   public void put(String var1, LottieComposition var2) {
      if (var1 != null) {
         this.cache.put(var1, var2);
      }
   }

   public void resize(int var1) {
      this.cache.resize(var1);
   }
}
