package com.bumptech.glide;

import androidx.core.util.Pools;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.data.DataRewinderRegistry;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.LoadPath;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.model.ModelLoader;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.model.ModelLoaderRegistry;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.load.resource.transcode.TranscoderRegistry;
import com.bumptech.glide.provider.EncoderRegistry;
import com.bumptech.glide.provider.ImageHeaderParserRegistry;
import com.bumptech.glide.provider.LoadPathCache;
import com.bumptech.glide.provider.ModelToResourceClassCache;
import com.bumptech.glide.provider.ResourceDecoderRegistry;
import com.bumptech.glide.provider.ResourceEncoderRegistry;
import com.bumptech.glide.util.pool.FactoryPools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Registry {
   public static final String BUCKET_ANIMATION = "Animation";
   private static final String BUCKET_APPEND_ALL = "legacy_append";
   public static final String BUCKET_BITMAP = "Bitmap";
   public static final String BUCKET_BITMAP_DRAWABLE = "BitmapDrawable";
   @Deprecated
   public static final String BUCKET_GIF = "Animation";
   private static final String BUCKET_PREPEND_ALL = "legacy_prepend_all";
   private final DataRewinderRegistry dataRewinderRegistry;
   private final ResourceDecoderRegistry decoderRegistry;
   private final EncoderRegistry encoderRegistry;
   private final ImageHeaderParserRegistry imageHeaderParserRegistry;
   private final LoadPathCache loadPathCache = new LoadPathCache();
   private final ModelLoaderRegistry modelLoaderRegistry;
   private final ModelToResourceClassCache modelToResourceClassCache = new ModelToResourceClassCache();
   private final ResourceEncoderRegistry resourceEncoderRegistry;
   private final Pools.Pool<List<Throwable>> throwableListPool;
   private final TranscoderRegistry transcoderRegistry;

   public Registry() {
      Pools.Pool var1 = FactoryPools.threadSafeList();
      this.throwableListPool = var1;
      this.modelLoaderRegistry = new ModelLoaderRegistry(var1);
      this.encoderRegistry = new EncoderRegistry();
      this.decoderRegistry = new ResourceDecoderRegistry();
      this.resourceEncoderRegistry = new ResourceEncoderRegistry();
      this.dataRewinderRegistry = new DataRewinderRegistry();
      this.transcoderRegistry = new TranscoderRegistry();
      this.imageHeaderParserRegistry = new ImageHeaderParserRegistry();
      this.setResourceDecoderBucketPriorityList(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
   }

   private <Data, TResource, Transcode> List<DecodePath<Data, TResource, Transcode>> getDecodePaths(Class<Data> var1, Class<TResource> var2, Class<Transcode> var3) {
      ArrayList var4 = new ArrayList();
      Iterator var5 = this.decoderRegistry.getResourceClasses(var1, var2).iterator();

      while(var5.hasNext()) {
         Class var7 = (Class)var5.next();
         Iterator var8 = this.transcoderRegistry.getTranscodeClasses(var7, var3).iterator();

         while(var8.hasNext()) {
            Class var6 = (Class)var8.next();
            var4.add(new DecodePath(var1, var7, var6, this.decoderRegistry.getDecoders(var1, var7), this.transcoderRegistry.get(var7, var6), this.throwableListPool));
         }
      }

      return var4;
   }

   public <Data> Registry append(Class<Data> var1, Encoder<Data> var2) {
      this.encoderRegistry.append(var1, var2);
      return this;
   }

   public <TResource> Registry append(Class<TResource> var1, ResourceEncoder<TResource> var2) {
      this.resourceEncoderRegistry.append(var1, var2);
      return this;
   }

   public <Data, TResource> Registry append(Class<Data> var1, Class<TResource> var2, ResourceDecoder<Data, TResource> var3) {
      this.append("legacy_append", var1, var2, var3);
      return this;
   }

   public <Model, Data> Registry append(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<Model, Data> var3) {
      this.modelLoaderRegistry.append(var1, var2, var3);
      return this;
   }

   public <Data, TResource> Registry append(String var1, Class<Data> var2, Class<TResource> var3, ResourceDecoder<Data, TResource> var4) {
      this.decoderRegistry.append(var1, var4, var2, var3);
      return this;
   }

   public List<ImageHeaderParser> getImageHeaderParsers() {
      List var1 = this.imageHeaderParserRegistry.getParsers();
      if (!var1.isEmpty()) {
         return var1;
      } else {
         throw new NoImageHeaderParserException();
      }
   }

   public <Data, TResource, Transcode> LoadPath<Data, TResource, Transcode> getLoadPath(Class<Data> var1, Class<TResource> var2, Class<Transcode> var3) {
      LoadPath var5 = this.loadPathCache.get(var1, var2, var3);
      if (this.loadPathCache.isEmptyLoadPath(var5)) {
         return null;
      } else {
         LoadPath var4 = var5;
         if (var5 == null) {
            List var6 = this.getDecodePaths(var1, var2, var3);
            if (var6.isEmpty()) {
               var4 = null;
            } else {
               var4 = new LoadPath(var1, var2, var3, var6, this.throwableListPool);
            }

            this.loadPathCache.put(var1, var2, var3, var4);
         }

         return var4;
      }
   }

   public <Model> List<ModelLoader<Model, ?>> getModelLoaders(Model var1) {
      return this.modelLoaderRegistry.getModelLoaders(var1);
   }

   public <Model, TResource, Transcode> List<Class<?>> getRegisteredResourceClasses(Class<Model> var1, Class<TResource> var2, Class<Transcode> var3) {
      List var5 = this.modelToResourceClassCache.get(var1, var2, var3);
      Object var4 = var5;
      if (var5 == null) {
         var4 = new ArrayList();
         Iterator var8 = this.modelLoaderRegistry.getDataClasses(var1).iterator();

         while(var8.hasNext()) {
            Class var6 = (Class)var8.next();
            Iterator var7 = this.decoderRegistry.getResourceClasses(var6, var2).iterator();

            while(var7.hasNext()) {
               var6 = (Class)var7.next();
               if (!this.transcoderRegistry.getTranscodeClasses(var6, var3).isEmpty() && !((List)var4).contains(var6)) {
                  ((List)var4).add(var6);
               }
            }
         }

         this.modelToResourceClassCache.put(var1, var2, var3, Collections.unmodifiableList((List)var4));
      }

      return (List)var4;
   }

   public <X> ResourceEncoder<X> getResultEncoder(Resource<X> var1) throws NoResultEncoderAvailableException {
      ResourceEncoder var2 = this.resourceEncoderRegistry.get(var1.getResourceClass());
      if (var2 != null) {
         return var2;
      } else {
         throw new NoResultEncoderAvailableException(var1.getResourceClass());
      }
   }

   public <X> DataRewinder<X> getRewinder(X var1) {
      return this.dataRewinderRegistry.build(var1);
   }

   public <X> Encoder<X> getSourceEncoder(X var1) throws NoSourceEncoderAvailableException {
      Encoder var2 = this.encoderRegistry.getEncoder(var1.getClass());
      if (var2 != null) {
         return var2;
      } else {
         throw new NoSourceEncoderAvailableException(var1.getClass());
      }
   }

   public boolean isResourceEncoderAvailable(Resource<?> var1) {
      boolean var2;
      if (this.resourceEncoderRegistry.get(var1.getResourceClass()) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public <Data> Registry prepend(Class<Data> var1, Encoder<Data> var2) {
      this.encoderRegistry.prepend(var1, var2);
      return this;
   }

   public <TResource> Registry prepend(Class<TResource> var1, ResourceEncoder<TResource> var2) {
      this.resourceEncoderRegistry.prepend(var1, var2);
      return this;
   }

   public <Data, TResource> Registry prepend(Class<Data> var1, Class<TResource> var2, ResourceDecoder<Data, TResource> var3) {
      this.prepend("legacy_prepend_all", var1, var2, var3);
      return this;
   }

   public <Model, Data> Registry prepend(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<Model, Data> var3) {
      this.modelLoaderRegistry.prepend(var1, var2, var3);
      return this;
   }

   public <Data, TResource> Registry prepend(String var1, Class<Data> var2, Class<TResource> var3, ResourceDecoder<Data, TResource> var4) {
      this.decoderRegistry.prepend(var1, var4, var2, var3);
      return this;
   }

   public Registry register(ImageHeaderParser var1) {
      this.imageHeaderParserRegistry.add(var1);
      return this;
   }

   public Registry register(DataRewinder.Factory<?> var1) {
      this.dataRewinderRegistry.register(var1);
      return this;
   }

   @Deprecated
   public <Data> Registry register(Class<Data> var1, Encoder<Data> var2) {
      return this.append(var1, var2);
   }

   @Deprecated
   public <TResource> Registry register(Class<TResource> var1, ResourceEncoder<TResource> var2) {
      return this.append(var1, var2);
   }

   public <TResource, Transcode> Registry register(Class<TResource> var1, Class<Transcode> var2, ResourceTranscoder<TResource, Transcode> var3) {
      this.transcoderRegistry.register(var1, var2, var3);
      return this;
   }

   public <Model, Data> Registry replace(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
      this.modelLoaderRegistry.replace(var1, var2, var3);
      return this;
   }

   public final Registry setResourceDecoderBucketPriorityList(List<String> var1) {
      ArrayList var2 = new ArrayList(var1.size());
      var2.add("legacy_prepend_all");
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         var2.add((String)var3.next());
      }

      var2.add("legacy_append");
      this.decoderRegistry.setBucketPriorityList(var2);
      return this;
   }

   public static class MissingComponentException extends RuntimeException {
      public MissingComponentException(String var1) {
         super(var1);
      }
   }

   public static final class NoImageHeaderParserException extends MissingComponentException {
      public NoImageHeaderParserException() {
         super("Failed to find image header parser.");
      }
   }

   public static class NoModelLoaderAvailableException extends MissingComponentException {
      public NoModelLoaderAvailableException(Class<?> var1, Class<?> var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Failed to find any ModelLoaders for model: ");
         var3.append(var1);
         var3.append(" and data: ");
         var3.append(var2);
         super(var3.toString());
      }

      public NoModelLoaderAvailableException(Object var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Failed to find any ModelLoaders registered for model class: ");
         var2.append(var1.getClass());
         super(var2.toString());
      }

      public <M> NoModelLoaderAvailableException(M var1, List<ModelLoader<M, ?>> var2) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Found ModelLoaders for model class: ");
         var3.append(var2);
         var3.append(", but none that handle this specific model instance: ");
         var3.append(var1);
         super(var3.toString());
      }
   }

   public static class NoResultEncoderAvailableException extends MissingComponentException {
      public NoResultEncoderAvailableException(Class<?> var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Failed to find result encoder for resource class: ");
         var2.append(var1);
         var2.append(", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
         super(var2.toString());
      }
   }

   public static class NoSourceEncoderAvailableException extends MissingComponentException {
      public NoSourceEncoderAvailableException(Class<?> var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Failed to find source encoder for data class: ");
         var2.append(var1);
         super(var2.toString());
      }
   }
}
