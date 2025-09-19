package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.ImageViewTargetFactory;
import com.bumptech.glide.request.target.ViewTarget;
import com.bumptech.glide.util.GlideSuppliers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class GlideContext extends ContextWrapper {
   static final TransitionOptions<?, ?> DEFAULT_TRANSITION_OPTIONS = new GenericTransitionOptions();
   private final ArrayPool arrayPool;
   private final List<RequestListener<Object>> defaultRequestListeners;
   private RequestOptions defaultRequestOptions;
   private final Glide.RequestOptionsFactory defaultRequestOptionsFactory;
   private final Map<Class<?>, TransitionOptions<?, ?>> defaultTransitionOptions;
   private final Engine engine;
   private final GlideExperiments experiments;
   private final ImageViewTargetFactory imageViewTargetFactory;
   private final int logLevel;
   private final GlideSuppliers.GlideSupplier<Registry> registry;

   public GlideContext(Context var1, ArrayPool var2, GlideSuppliers.GlideSupplier<Registry> var3, ImageViewTargetFactory var4, Glide.RequestOptionsFactory var5, Map<Class<?>, TransitionOptions<?, ?>> var6, List<RequestListener<Object>> var7, Engine var8, GlideExperiments var9, int var10) {
      super(var1.getApplicationContext());
      this.arrayPool = var2;
      this.imageViewTargetFactory = var4;
      this.defaultRequestOptionsFactory = var5;
      this.defaultRequestListeners = var7;
      this.defaultTransitionOptions = var6;
      this.engine = var8;
      this.experiments = var9;
      this.logLevel = var10;
      this.registry = GlideSuppliers.memorize(var3);
   }

   public <X> ViewTarget<ImageView, X> buildImageViewTarget(ImageView var1, Class<X> var2) {
      return this.imageViewTargetFactory.buildTarget(var1, var2);
   }

   public ArrayPool getArrayPool() {
      return this.arrayPool;
   }

   public List<RequestListener<Object>> getDefaultRequestListeners() {
      return this.defaultRequestListeners;
   }

   public RequestOptions getDefaultRequestOptions() {
      synchronized(this){}

      RequestOptions var1;
      try {
         if (this.defaultRequestOptions == null) {
            this.defaultRequestOptions = (RequestOptions)this.defaultRequestOptionsFactory.build().lock();
         }

         var1 = this.defaultRequestOptions;
      } finally {
         ;
      }

      return var1;
   }

   public <T> TransitionOptions<?, T> getDefaultTransitionOptions(Class<T> var1) {
      TransitionOptions var3 = (TransitionOptions)this.defaultTransitionOptions.get(var1);
      TransitionOptions var2 = var3;
      if (var3 == null) {
         Iterator var4 = this.defaultTransitionOptions.entrySet().iterator();

         while(true) {
            var2 = var3;
            if (!var4.hasNext()) {
               break;
            }

            Map.Entry var6 = (Map.Entry)var4.next();
            if (((Class)var6.getKey()).isAssignableFrom(var1)) {
               var3 = (TransitionOptions)var6.getValue();
            }
         }
      }

      TransitionOptions var5 = var2;
      if (var2 == null) {
         var5 = DEFAULT_TRANSITION_OPTIONS;
      }

      return var5;
   }

   public Engine getEngine() {
      return this.engine;
   }

   public GlideExperiments getExperiments() {
      return this.experiments;
   }

   public int getLogLevel() {
      return this.logLevel;
   }

   public Registry getRegistry() {
      return (Registry)this.registry.get();
   }
}
