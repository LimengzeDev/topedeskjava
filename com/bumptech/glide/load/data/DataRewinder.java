package com.bumptech.glide.load.data;

import java.io.IOException;

public interface DataRewinder<T> {
   void cleanup();

   T rewindAndGet() throws IOException;

   public interface Factory<T> {
      DataRewinder<T> build(T var1);

      Class<T> getDataClass();
   }
}
