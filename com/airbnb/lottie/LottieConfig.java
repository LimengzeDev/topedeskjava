package com.airbnb.lottie;

import com.airbnb.lottie.network.LottieNetworkCacheProvider;
import com.airbnb.lottie.network.LottieNetworkFetcher;
import java.io.File;

public class LottieConfig {
   final LottieNetworkCacheProvider cacheProvider;
   final boolean enableSystraceMarkers;
   final LottieNetworkFetcher networkFetcher;

   private LottieConfig(LottieNetworkFetcher var1, LottieNetworkCacheProvider var2, boolean var3) {
      this.networkFetcher = var1;
      this.cacheProvider = var2;
      this.enableSystraceMarkers = var3;
   }

   // $FF: synthetic method
   LottieConfig(LottieNetworkFetcher var1, LottieNetworkCacheProvider var2, boolean var3, Object var4) {
      this(var1, var2, var3);
   }

   public static final class Builder {
      private LottieNetworkCacheProvider cacheProvider;
      private boolean enableSystraceMarkers = false;
      private LottieNetworkFetcher networkFetcher;

      public LottieConfig build() {
         return new LottieConfig(this.networkFetcher, this.cacheProvider, this.enableSystraceMarkers);
      }

      public Builder setEnableSystraceMarkers(boolean var1) {
         this.enableSystraceMarkers = var1;
         return this;
      }

      public Builder setNetworkCacheDir(File var1) {
         if (this.cacheProvider == null) {
            this.cacheProvider = new LottieNetworkCacheProvider(this, var1) {
               final Builder this$0;
               final File val$file;

               {
                  this.this$0 = var1;
                  this.val$file = var2;
               }

               public File getCacheDir() {
                  if (this.val$file.isDirectory()) {
                     return this.val$file;
                  } else {
                     throw new IllegalArgumentException("cache file must be a directory");
                  }
               }
            };
            return this;
         } else {
            throw new IllegalStateException("There is already a cache provider!");
         }
      }

      public Builder setNetworkCacheProvider(LottieNetworkCacheProvider var1) {
         if (this.cacheProvider == null) {
            this.cacheProvider = new LottieNetworkCacheProvider(this, var1) {
               final Builder this$0;
               final LottieNetworkCacheProvider val$fileCacheProvider;

               {
                  this.this$0 = var1;
                  this.val$fileCacheProvider = var2;
               }

               public File getCacheDir() {
                  File var1 = this.val$fileCacheProvider.getCacheDir();
                  if (var1.isDirectory()) {
                     return var1;
                  } else {
                     throw new IllegalArgumentException("cache file must be a directory");
                  }
               }
            };
            return this;
         } else {
            throw new IllegalStateException("There is already a cache provider!");
         }
      }

      public Builder setNetworkFetcher(LottieNetworkFetcher var1) {
         this.networkFetcher = var1;
         return this;
      }
   }
}
