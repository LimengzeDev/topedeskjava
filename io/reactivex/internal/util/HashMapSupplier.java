package io.reactivex.internal.util;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

public enum HashMapSupplier implements Callable<Map<Object, Object>> {
   private static final HashMapSupplier[] $VALUES;
   INSTANCE;

   static {
      HashMapSupplier var0 = new HashMapSupplier("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new HashMapSupplier[]{var0};
   }

   public static <K, V> Callable<Map<K, V>> asCallable() {
      return INSTANCE;
   }

   public Map<Object, Object> call() throws Exception {
      return new HashMap();
   }
}
