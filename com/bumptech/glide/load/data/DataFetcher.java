package com.bumptech.glide.load.data;

import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;

public interface DataFetcher<T> {
   void cancel();

   void cleanup();

   Class<T> getDataClass();

   DataSource getDataSource();

   void loadData(Priority var1, DataCallback<? super T> var2);

   public interface DataCallback<T> {
      void onDataReady(T var1);

      void onLoadFailed(Exception var1);
   }
}
