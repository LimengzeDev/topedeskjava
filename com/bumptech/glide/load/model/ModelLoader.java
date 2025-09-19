package com.bumptech.glide.load.model;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.util.Preconditions;
import java.util.Collections;
import java.util.List;

public interface ModelLoader<Model, Data> {
   LoadData<Data> buildLoadData(Model var1, int var2, int var3, Options var4);

   boolean handles(Model var1);

   public static class LoadData<Data> {
      public final List<Key> alternateKeys;
      public final DataFetcher<Data> fetcher;
      public final Key sourceKey;

      public LoadData(Key var1, DataFetcher<Data> var2) {
         this(var1, Collections.emptyList(), var2);
      }

      public LoadData(Key var1, List<Key> var2, DataFetcher<Data> var3) {
         this.sourceKey = (Key)Preconditions.checkNotNull(var1);
         this.alternateKeys = (List)Preconditions.checkNotNull(var2);
         this.fetcher = (DataFetcher)Preconditions.checkNotNull(var3);
      }
   }
}
