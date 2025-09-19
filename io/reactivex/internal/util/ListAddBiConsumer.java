package io.reactivex.internal.util;

import io.reactivex.functions.BiFunction;
import java.util.List;

public enum ListAddBiConsumer implements BiFunction<List, Object, List> {
   private static final ListAddBiConsumer[] $VALUES;
   INSTANCE;

   static {
      ListAddBiConsumer var0 = new ListAddBiConsumer("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new ListAddBiConsumer[]{var0};
   }

   public static <T> BiFunction<List<T>, T, List<T>> instance() {
      return INSTANCE;
   }

   public List apply(List var1, Object var2) throws Exception {
      var1.add(var2);
      return var1;
   }
}
