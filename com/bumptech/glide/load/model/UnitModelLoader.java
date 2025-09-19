package com.bumptech.glide.load.model;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.signature.ObjectKey;

public class UnitModelLoader<Model> implements ModelLoader<Model, Model> {
   private static final UnitModelLoader<?> INSTANCE = new UnitModelLoader();

   public static <T> UnitModelLoader<T> getInstance() {
      return INSTANCE;
   }

   public ModelLoader.LoadData<Model> buildLoadData(Model var1, int var2, int var3, Options var4) {
      return new ModelLoader.LoadData(new ObjectKey(var1), new UnitFetcher(var1));
   }

   public boolean handles(Model var1) {
      return true;
   }

   public static class Factory<Model> implements ModelLoaderFactory<Model, Model> {
      private static final Factory<?> FACTORY = new Factory();

      public static <T> Factory<T> getInstance() {
         return FACTORY;
      }

      public ModelLoader<Model, Model> build(MultiModelLoaderFactory var1) {
         return UnitModelLoader.getInstance();
      }

      public void teardown() {
      }
   }

   private static class UnitFetcher<Model> implements DataFetcher<Model> {
      private final Model resource;

      UnitFetcher(Model var1) {
         this.resource = var1;
      }

      public void cancel() {
      }

      public void cleanup() {
      }

      public Class<Model> getDataClass() {
         return this.resource.getClass();
      }

      public DataSource getDataSource() {
         return DataSource.LOCAL;
      }

      public void loadData(Priority var1, DataFetcher.DataCallback<? super Model> var2) {
         var2.onDataReady(this.resource);
      }
   }
}
