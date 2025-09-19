package com.bumptech.glide.load.model;

import androidx.core.util.Pools;
import com.bumptech.glide.Registry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class ModelLoaderRegistry {
   private final ModelLoaderCache cache;
   private final MultiModelLoaderFactory multiModelLoaderFactory;

   public ModelLoaderRegistry(Pools.Pool<List<Throwable>> var1) {
      this(new MultiModelLoaderFactory(var1));
   }

   private ModelLoaderRegistry(MultiModelLoaderFactory var1) {
      this.cache = new ModelLoaderCache();
      this.multiModelLoaderFactory = var1;
   }

   private static <A> Class<A> getClass(A var0) {
      return var0.getClass();
   }

   private <A> List<ModelLoader<A, ?>> getModelLoadersForClass(Class<A> var1) {
      synchronized(this){}

      Throwable var10000;
      label75: {
         boolean var10001;
         List var3;
         try {
            var3 = this.cache.get(var1);
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label75;
         }

         List var2 = var3;
         if (var3 != null) {
            return var2;
         }

         label66:
         try {
            var2 = Collections.unmodifiableList(this.multiModelLoaderFactory.build(var1));
            this.cache.put(var1, var2);
            return var2;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label66;
         }
      }

      Throwable var10 = var10000;
      throw var10;
   }

   private <Model, Data> void tearDown(List<ModelLoaderFactory<? extends Model, ? extends Data>> var1) {
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         ((ModelLoaderFactory)var2.next()).teardown();
      }

   }

   public <Model, Data> void append(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
      synchronized(this){}

      try {
         this.multiModelLoaderFactory.append(var1, var2, var3);
         this.cache.clear();
      } finally {
         ;
      }

   }

   public <Model, Data> ModelLoader<Model, Data> build(Class<Model> var1, Class<Data> var2) {
      synchronized(this){}

      ModelLoader var5;
      try {
         var5 = this.multiModelLoaderFactory.build(var1, var2);
      } finally {
         ;
      }

      return var5;
   }

   public List<Class<?>> getDataClasses(Class<?> var1) {
      synchronized(this){}

      List var4;
      try {
         var4 = this.multiModelLoaderFactory.getDataClasses(var1);
      } finally {
         ;
      }

      return var4;
   }

   public <A> List<ModelLoader<A, ?>> getModelLoaders(A var1) {
      List var8 = this.getModelLoadersForClass(getClass(var1));
      if (!var8.isEmpty()) {
         int var5 = var8.size();
         Object var6 = Collections.emptyList();
         boolean var2 = true;

         boolean var3;
         for(int var4 = 0; var4 < var5; var2 = var3) {
            ModelLoader var9 = (ModelLoader)var8.get(var4);
            Object var7 = var6;
            var3 = var2;
            if (var9.handles(var1)) {
               var3 = var2;
               if (var2) {
                  var6 = new ArrayList(var5 - var4);
                  var3 = false;
               }

               ((List)var6).add(var9);
               var7 = var6;
            }

            ++var4;
            var6 = var7;
         }

         if (!((List)var6).isEmpty()) {
            return (List)var6;
         } else {
            throw new Registry.NoModelLoaderAvailableException(var1, var8);
         }
      } else {
         throw new Registry.NoModelLoaderAvailableException(var1);
      }
   }

   public <Model, Data> void prepend(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
      synchronized(this){}

      try {
         this.multiModelLoaderFactory.prepend(var1, var2, var3);
         this.cache.clear();
      } finally {
         ;
      }

   }

   public <Model, Data> void remove(Class<Model> var1, Class<Data> var2) {
      synchronized(this){}

      try {
         this.tearDown(this.multiModelLoaderFactory.remove(var1, var2));
         this.cache.clear();
      } finally {
         ;
      }

   }

   public <Model, Data> void replace(Class<Model> var1, Class<Data> var2, ModelLoaderFactory<? extends Model, ? extends Data> var3) {
      synchronized(this){}

      try {
         this.tearDown(this.multiModelLoaderFactory.replace(var1, var2, var3));
         this.cache.clear();
      } finally {
         ;
      }

   }

   private static class ModelLoaderCache {
      private final Map<Class<?>, Entry<?>> cachedModelLoaders = new HashMap();

      ModelLoaderCache() {
      }

      public void clear() {
         this.cachedModelLoaders.clear();
      }

      public <Model> List<ModelLoader<Model, ?>> get(Class<Model> var1) {
         Entry var2 = (Entry)this.cachedModelLoaders.get(var1);
         List var3;
         if (var2 == null) {
            var3 = null;
         } else {
            var3 = var2.loaders;
         }

         return var3;
      }

      public <Model> void put(Class<Model> var1, List<ModelLoader<Model, ?>> var2) {
         if ((Entry)this.cachedModelLoaders.put(var1, new Entry(var2)) != null) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Already cached loaders for model: ");
            var3.append(var1);
            throw new IllegalStateException(var3.toString());
         }
      }

      private static class Entry<Model> {
         final List<ModelLoader<Model, ?>> loaders;

         public Entry(List<ModelLoader<Model, ?>> var1) {
            this.loaders = var1;
         }
      }
   }
}
