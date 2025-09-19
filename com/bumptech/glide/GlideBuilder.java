package com.bumptech.glide;

import android.content.Context;
import android.os.Build.VERSION;
import androidx.collection.ArrayMap;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPoolAdapter;
import com.bumptech.glide.load.engine.bitmap_recycle.LruArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.InternalCacheDiskCacheFactory;
import com.bumptech.glide.load.engine.cache.LruResourceCache;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.DefaultConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import com.bumptech.glide.module.AppGlideModule;
import com.bumptech.glide.module.GlideModule;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class GlideBuilder {
   private GlideExecutor animationExecutor;
   private ArrayPool arrayPool;
   private BitmapPool bitmapPool;
   private ConnectivityMonitorFactory connectivityMonitorFactory;
   private List<RequestListener<Object>> defaultRequestListeners;
   private Glide.RequestOptionsFactory defaultRequestOptionsFactory = new Glide.RequestOptionsFactory(this) {
      final GlideBuilder this$0;

      {
         this.this$0 = var1;
      }

      public RequestOptions build() {
         return new RequestOptions();
      }
   };
   private final Map<Class<?>, TransitionOptions<?, ?>> defaultTransitionOptions = new ArrayMap();
   private GlideExecutor diskCacheExecutor;
   private DiskCache.Factory diskCacheFactory;
   private Engine engine;
   private final GlideExperiments.Builder glideExperimentsBuilder = new GlideExperiments.Builder();
   private boolean isActiveResourceRetentionAllowed;
   private int logLevel = 4;
   private MemoryCache memoryCache;
   private MemorySizeCalculator memorySizeCalculator;
   private RequestManagerRetriever.RequestManagerFactory requestManagerFactory;
   private GlideExecutor sourceExecutor;

   public GlideBuilder addGlobalRequestListener(RequestListener<Object> var1) {
      if (this.defaultRequestListeners == null) {
         this.defaultRequestListeners = new ArrayList();
      }

      this.defaultRequestListeners.add(var1);
      return this;
   }

   Glide build(Context var1, List<GlideModule> var2, AppGlideModule var3) {
      if (this.sourceExecutor == null) {
         this.sourceExecutor = GlideExecutor.newSourceExecutor();
      }

      if (this.diskCacheExecutor == null) {
         this.diskCacheExecutor = GlideExecutor.newDiskCacheExecutor();
      }

      if (this.animationExecutor == null) {
         this.animationExecutor = GlideExecutor.newAnimationExecutor();
      }

      if (this.memorySizeCalculator == null) {
         this.memorySizeCalculator = (new MemorySizeCalculator.Builder(var1)).build();
      }

      if (this.connectivityMonitorFactory == null) {
         this.connectivityMonitorFactory = new DefaultConnectivityMonitorFactory();
      }

      if (this.bitmapPool == null) {
         int var4 = this.memorySizeCalculator.getBitmapPoolSize();
         if (var4 > 0) {
            this.bitmapPool = new LruBitmapPool((long)var4);
         } else {
            this.bitmapPool = new BitmapPoolAdapter();
         }
      }

      if (this.arrayPool == null) {
         this.arrayPool = new LruArrayPool(this.memorySizeCalculator.getArrayPoolSizeInBytes());
      }

      if (this.memoryCache == null) {
         this.memoryCache = new LruResourceCache((long)this.memorySizeCalculator.getMemoryCacheSize());
      }

      if (this.diskCacheFactory == null) {
         this.diskCacheFactory = new InternalCacheDiskCacheFactory(var1);
      }

      if (this.engine == null) {
         this.engine = new Engine(this.memoryCache, this.diskCacheFactory, this.diskCacheExecutor, this.sourceExecutor, GlideExecutor.newUnlimitedSourceExecutor(), this.animationExecutor, this.isActiveResourceRetentionAllowed);
      }

      List var5 = this.defaultRequestListeners;
      if (var5 == null) {
         this.defaultRequestListeners = Collections.emptyList();
      } else {
         this.defaultRequestListeners = Collections.unmodifiableList(var5);
      }

      GlideExperiments var6 = this.glideExperimentsBuilder.build();
      RequestManagerRetriever var7 = new RequestManagerRetriever(this.requestManagerFactory);
      return new Glide(var1, this.engine, this.memoryCache, this.bitmapPool, this.arrayPool, var7, this.connectivityMonitorFactory, this.logLevel, this.defaultRequestOptionsFactory, this.defaultTransitionOptions, this.defaultRequestListeners, var2, var3, var6);
   }

   public GlideBuilder setAnimationExecutor(GlideExecutor var1) {
      this.animationExecutor = var1;
      return this;
   }

   public GlideBuilder setArrayPool(ArrayPool var1) {
      this.arrayPool = var1;
      return this;
   }

   public GlideBuilder setBitmapPool(BitmapPool var1) {
      this.bitmapPool = var1;
      return this;
   }

   public GlideBuilder setConnectivityMonitorFactory(ConnectivityMonitorFactory var1) {
      this.connectivityMonitorFactory = var1;
      return this;
   }

   public GlideBuilder setDefaultRequestOptions(Glide.RequestOptionsFactory var1) {
      this.defaultRequestOptionsFactory = (Glide.RequestOptionsFactory)Preconditions.checkNotNull(var1);
      return this;
   }

   public GlideBuilder setDefaultRequestOptions(RequestOptions var1) {
      return this.setDefaultRequestOptions(new Glide.RequestOptionsFactory(this, var1) {
         final GlideBuilder this$0;
         final RequestOptions val$requestOptions;

         {
            this.this$0 = var1;
            this.val$requestOptions = var2;
         }

         public RequestOptions build() {
            RequestOptions var1 = this.val$requestOptions;
            if (var1 == null) {
               var1 = new RequestOptions();
            }

            return var1;
         }
      });
   }

   public <T> GlideBuilder setDefaultTransitionOptions(Class<T> var1, TransitionOptions<?, T> var2) {
      this.defaultTransitionOptions.put(var1, var2);
      return this;
   }

   @Deprecated
   public GlideBuilder setDisableHardwareBitmapsOnO(boolean var1) {
      return this;
   }

   public GlideBuilder setDiskCache(DiskCache.Factory var1) {
      this.diskCacheFactory = var1;
      return this;
   }

   public GlideBuilder setDiskCacheExecutor(GlideExecutor var1) {
      this.diskCacheExecutor = var1;
      return this;
   }

   @Deprecated
   public GlideBuilder setEnableHardwareGainmapFixOnU(boolean var1) {
      return this;
   }

   GlideBuilder setEngine(Engine var1) {
      this.engine = var1;
      return this;
   }

   public GlideBuilder setImageDecoderEnabledForBitmaps(boolean var1) {
      GlideExperiments.Builder var2 = this.glideExperimentsBuilder;
      EnableImageDecoderForBitmaps var3 = new EnableImageDecoderForBitmaps();
      if (var1 && VERSION.SDK_INT >= 29) {
         var1 = true;
      } else {
         var1 = false;
      }

      var2.update(var3, var1);
      return this;
   }

   public GlideBuilder setIsActiveResourceRetentionAllowed(boolean var1) {
      this.isActiveResourceRetentionAllowed = var1;
      return this;
   }

   public GlideBuilder setLogLevel(int var1) {
      if (var1 >= 2 && var1 <= 6) {
         this.logLevel = var1;
         return this;
      } else {
         throw new IllegalArgumentException("Log level must be one of Log.VERBOSE, Log.DEBUG, Log.INFO, Log.WARN, or Log.ERROR");
      }
   }

   public GlideBuilder setLogRequestOrigins(boolean var1) {
      this.glideExperimentsBuilder.update(new LogRequestOrigins(), var1);
      return this;
   }

   public GlideBuilder setMemoryCache(MemoryCache var1) {
      this.memoryCache = var1;
      return this;
   }

   public GlideBuilder setMemorySizeCalculator(MemorySizeCalculator.Builder var1) {
      return this.setMemorySizeCalculator(var1.build());
   }

   public GlideBuilder setMemorySizeCalculator(MemorySizeCalculator var1) {
      this.memorySizeCalculator = var1;
      return this;
   }

   @Deprecated
   public GlideBuilder setPreserveGainmapAndColorSpaceForTransformations(boolean var1) {
      return this;
   }

   void setRequestManagerFactory(RequestManagerRetriever.RequestManagerFactory var1) {
      this.requestManagerFactory = var1;
   }

   @Deprecated
   public GlideBuilder setResizeExecutor(GlideExecutor var1) {
      return this.setSourceExecutor(var1);
   }

   public GlideBuilder setSourceExecutor(GlideExecutor var1) {
      this.sourceExecutor = var1;
      return this;
   }

   static final class EnableImageDecoderForBitmaps implements GlideExperiments.Experiment {
   }

   public static final class LogRequestOrigins implements GlideExperiments.Experiment {
   }

   static final class ManualOverrideHardwareBitmapMaxFdCount implements GlideExperiments.Experiment {
      final int fdCount;

      ManualOverrideHardwareBitmapMaxFdCount(int var1) {
         this.fdCount = var1;
      }
   }
}
