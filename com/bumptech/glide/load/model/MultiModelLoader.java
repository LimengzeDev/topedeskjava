package com.bumptech.glide.load.model;

import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.util.Preconditions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

class MultiModelLoader<Model, Data> implements ModelLoader<Model, Data> {
   private final Pools.Pool<List<Throwable>> exceptionListPool;
   private final List<ModelLoader<Model, Data>> modelLoaders;

   MultiModelLoader(List<ModelLoader<Model, Data>> var1, Pools.Pool<List<Throwable>> var2) {
      this.modelLoaders = var1;
      this.exceptionListPool = var2;
   }

   public ModelLoader.LoadData<Data> buildLoadData(Model var1, int var2, int var3, Options var4) {
      int var6 = this.modelLoaders.size();
      ArrayList var10 = new ArrayList(var6);
      Object var9 = null;
      int var5 = 0;

      Key var7;
      Key var8;
      for(var7 = null; var5 < var6; var7 = var8) {
         ModelLoader var11 = (ModelLoader)this.modelLoaders.get(var5);
         var8 = var7;
         if (var11.handles(var1)) {
            ModelLoader.LoadData var12 = var11.buildLoadData(var1, var2, var3, var4);
            var8 = var7;
            if (var12 != null) {
               var8 = var12.sourceKey;
               var10.add(var12.fetcher);
            }
         }

         ++var5;
      }

      ModelLoader.LoadData var13 = (ModelLoader.LoadData)var9;
      if (!var10.isEmpty()) {
         var13 = (ModelLoader.LoadData)var9;
         if (var7 != null) {
            var13 = new ModelLoader.LoadData(var7, new MultiFetcher(var10, this.exceptionListPool));
         }
      }

      return var13;
   }

   public boolean handles(Model var1) {
      Iterator var2 = this.modelLoaders.iterator();

      do {
         if (!var2.hasNext()) {
            return false;
         }
      } while(!((ModelLoader)var2.next()).handles(var1));

      return true;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MultiModelLoader{modelLoaders=");
      var1.append(Arrays.toString(this.modelLoaders.toArray()));
      var1.append('}');
      return var1.toString();
   }

   static class MultiFetcher<Data> implements DataFetcher<Data>, DataFetcher.DataCallback<Data> {
      private DataFetcher.DataCallback<? super Data> callback;
      private int currentIndex;
      private List<Throwable> exceptions;
      private final List<DataFetcher<Data>> fetchers;
      private boolean isCancelled;
      private Priority priority;
      private final Pools.Pool<List<Throwable>> throwableListPool;

      MultiFetcher(List<DataFetcher<Data>> var1, Pools.Pool<List<Throwable>> var2) {
         this.throwableListPool = var2;
         Preconditions.checkNotEmpty((Collection)var1);
         this.fetchers = var1;
         this.currentIndex = 0;
      }

      private void startNextOrFail() {
         if (!this.isCancelled) {
            if (this.currentIndex < this.fetchers.size() - 1) {
               ++this.currentIndex;
               this.loadData(this.priority, this.callback);
            } else {
               Preconditions.checkNotNull(this.exceptions);
               this.callback.onLoadFailed(new GlideException("Fetch failed", new ArrayList(this.exceptions)));
            }

         }
      }

      public void cancel() {
         this.isCancelled = true;
         Iterator var1 = this.fetchers.iterator();

         while(var1.hasNext()) {
            ((DataFetcher)var1.next()).cancel();
         }

      }

      public void cleanup() {
         List var1 = this.exceptions;
         if (var1 != null) {
            this.throwableListPool.release(var1);
         }

         this.exceptions = null;
         Iterator var2 = this.fetchers.iterator();

         while(var2.hasNext()) {
            ((DataFetcher)var2.next()).cleanup();
         }

      }

      public Class<Data> getDataClass() {
         return ((DataFetcher)this.fetchers.get(0)).getDataClass();
      }

      public DataSource getDataSource() {
         return ((DataFetcher)this.fetchers.get(0)).getDataSource();
      }

      public void loadData(Priority var1, DataFetcher.DataCallback<? super Data> var2) {
         this.priority = var1;
         this.callback = var2;
         this.exceptions = (List)this.throwableListPool.acquire();
         ((DataFetcher)this.fetchers.get(this.currentIndex)).loadData(var1, this);
         if (this.isCancelled) {
            this.cancel();
         }

      }

      public void onDataReady(Data var1) {
         if (var1 != null) {
            this.callback.onDataReady(var1);
         } else {
            this.startNextOrFail();
         }

      }

      public void onLoadFailed(Exception var1) {
         ((List)Preconditions.checkNotNull(this.exceptions)).add(var1);
         this.startNextOrFail();
      }
   }
}
