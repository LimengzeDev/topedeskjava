package kotlin.reflect.jvm.internal.impl.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public final class CollectionsKt {
   public static final <T> void addIfNotNull(Collection<T> var0, T var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 != null) {
         var0.add(var1);
      }

   }

   private static final int capacity(int var0) {
      byte var1 = 3;
      if (var0 < 3) {
         var0 = var1;
      } else {
         var0 = var0 + var0 / 3 + 1;
      }

      return var0;
   }

   public static final <T> List<T> compact(ArrayList<T> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var1 = var0.size();
      List var2;
      if (var1 != 0) {
         if (var1 != 1) {
            var0.trimToSize();
            var2 = (List)var0;
         } else {
            var2 = kotlin.collections.CollectionsKt.listOf(kotlin.collections.CollectionsKt.first((List)var0));
         }
      } else {
         var2 = kotlin.collections.CollectionsKt.emptyList();
      }

      return var2;
   }

   public static final <K> Map<K, Integer> mapToIndex(Iterable<? extends K> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      LinkedHashMap var2 = new LinkedHashMap();
      Iterator var3 = var0.iterator();

      for(int var1 = 0; var3.hasNext(); ++var1) {
         Object var4 = var3.next();
         ((Map)var2).put(var4, var1);
      }

      return (Map)var2;
   }

   public static final <K, V> HashMap<K, V> newHashMapWithExpectedSize(int var0) {
      return new HashMap(capacity(var0));
   }

   public static final <E> HashSet<E> newHashSetWithExpectedSize(int var0) {
      return new HashSet(capacity(var0));
   }

   public static final <E> LinkedHashSet<E> newLinkedHashSetWithExpectedSize(int var0) {
      return new LinkedHashSet(capacity(var0));
   }
}
