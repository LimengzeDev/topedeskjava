package com.bumptech.glide.provider;

import androidx.collection.ArrayMap;
import com.bumptech.glide.util.MultiClassKey;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class ModelToResourceClassCache {
   private final ArrayMap<MultiClassKey, List<Class<?>>> registeredResourceClassCache = new ArrayMap();
   private final AtomicReference<MultiClassKey> resourceClassKeyRef = new AtomicReference();

   public void clear() {
      // $FF: Couldn't be decompiled
   }

   public List<Class<?>> get(Class<?> param1, Class<?> param2, Class<?> param3) {
      // $FF: Couldn't be decompiled
   }

   public void put(Class<?> param1, Class<?> param2, Class<?> param3, List<Class<?>> param4) {
      // $FF: Couldn't be decompiled
   }
}
