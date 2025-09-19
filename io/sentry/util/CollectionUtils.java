package io.sentry.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class CollectionUtils {
   private CollectionUtils() {
   }

   public static <K, V> Map<K, V> filterMapEntries(Map<K, V> var0, Predicate<Map.Entry<K, V>> var1) {
      HashMap var2 = new HashMap();
      Iterator var3 = var0.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var4 = (Map.Entry)var3.next();
         if (var1.test(var4)) {
            var2.put(var4.getKey(), var4.getValue());
         }
      }

      return var2;
   }

   public static <T, R> List<R> map(List<T> var0, Mapper<T, R> var1) {
      ArrayList var2 = new ArrayList();
      Iterator var3 = var0.iterator();

      while(var3.hasNext()) {
         var2.add(var1.map(var3.next()));
      }

      return var2;
   }

   public static <T> List<T> newArrayList(List<T> var0) {
      return var0 != null ? new ArrayList(var0) : null;
   }

   public static <K, V> Map<K, V> newConcurrentHashMap(Map<K, V> var0) {
      return var0 != null ? new ConcurrentHashMap(var0) : null;
   }

   public static <K, V> Map<K, V> newHashMap(Map<K, V> var0) {
      return var0 != null ? new HashMap(var0) : null;
   }

   public static int size(Iterable<?> var0) {
      if (var0 instanceof Collection) {
         return ((Collection)var0).size();
      } else {
         int var1 = 0;

         for(Iterator var2 = var0.iterator(); var2.hasNext(); ++var1) {
            var2.next();
         }

         return var1;
      }
   }

   public interface Mapper<T, R> {
      R map(T var1);
   }

   public interface Predicate<T> {
      boolean test(T var1);
   }
}
