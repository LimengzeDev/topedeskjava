package com.bumptech.glide.load.engine.bitmap_recycle;

public interface ArrayPool {
   int STANDARD_BUFFER_SIZE_BYTES = 65536;

   void clearMemory();

   <T> T get(int var1, Class<T> var2);

   <T> T getExact(int var1, Class<T> var2);

   <T> void put(T var1);

   @Deprecated
   <T> void put(T var1, Class<T> var2);

   void trimMemory(int var1);
}
