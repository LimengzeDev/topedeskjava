package com.google.common.collect;

import com.google.common.base.Converter;
import com.google.common.base.Equivalence;
import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Properties;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class Maps {
   private Maps() {
   }

   public static <A, B> Converter<A, B> asConverter(BiMap<A, B> var0) {
      return new BiMapConverter(var0);
   }

   static <K, V1, V2> Function<Map.Entry<K, V1>, Map.Entry<K, V2>> asEntryToEntryFunction(EntryTransformer<? super K, ? super V1, V2> var0) {
      Preconditions.checkNotNull(var0);
      return new Function<Map.Entry<K, V1>, Map.Entry<K, V2>>(var0) {
         final EntryTransformer val$transformer;

         {
            this.val$transformer = var1;
         }

         public Map.Entry<K, V2> apply(Map.Entry<K, V1> var1) {
            return Maps.transformEntry(this.val$transformer, var1);
         }
      };
   }

   static <K, V1, V2> Function<Map.Entry<K, V1>, V2> asEntryToValueFunction(EntryTransformer<? super K, ? super V1, V2> var0) {
      Preconditions.checkNotNull(var0);
      return new Function<Map.Entry<K, V1>, V2>(var0) {
         final EntryTransformer val$transformer;

         {
            this.val$transformer = var1;
         }

         public V2 apply(Map.Entry<K, V1> var1) {
            return this.val$transformer.transformEntry(var1.getKey(), var1.getValue());
         }
      };
   }

   static <K, V1, V2> EntryTransformer<K, V1, V2> asEntryTransformer(Function<? super V1, V2> var0) {
      Preconditions.checkNotNull(var0);
      return new EntryTransformer<K, V1, V2>(var0) {
         final Function val$function;

         {
            this.val$function = var1;
         }

         public V2 transformEntry(K var1, V1 var2) {
            return this.val$function.apply(var2);
         }
      };
   }

   public static <K, V> Map<K, V> asMap(Set<K> var0, Function<? super K, V> var1) {
      return new AsMapView(var0, var1);
   }

   public static <K, V> NavigableMap<K, V> asMap(NavigableSet<K> var0, Function<? super K, V> var1) {
      return new NavigableAsMapView(var0, var1);
   }

   public static <K, V> SortedMap<K, V> asMap(SortedSet<K> var0, Function<? super K, V> var1) {
      return new SortedAsMapView(var0, var1);
   }

   static <K, V> Iterator<Map.Entry<K, V>> asMapEntryIterator(Set<K> var0, Function<? super K, V> var1) {
      return new TransformedIterator<K, Map.Entry<K, V>>(var0.iterator(), var1) {
         final Function val$function;

         {
            this.val$function = var2;
         }

         Map.Entry<K, V> transform(K var1) {
            return Maps.immutableEntry(var1, this.val$function.apply(var1));
         }
      };
   }

   static <K, V1, V2> Function<V1, V2> asValueToValueFunction(EntryTransformer<? super K, V1, V2> var0, K var1) {
      Preconditions.checkNotNull(var0);
      return new Function<V1, V2>(var0, var1) {
         final Object val$key;
         final EntryTransformer val$transformer;

         {
            this.val$transformer = var1;
            this.val$key = var2;
         }

         public V2 apply(@NullableDecl V1 var1) {
            return this.val$transformer.transformEntry(this.val$key, var1);
         }
      };
   }

   static int capacity(int var0) {
      if (var0 < 3) {
         CollectPreconditions.checkNonnegative(var0, "expectedSize");
         return var0 + 1;
      } else {
         return var0 < 1073741824 ? (int)((float)var0 / 0.75F + 1.0F) : Integer.MAX_VALUE;
      }
   }

   static <K, V> boolean containsEntryImpl(Collection<Map.Entry<K, V>> var0, Object var1) {
      return !(var1 instanceof Map.Entry) ? false : var0.contains(unmodifiableEntry((Map.Entry)var1));
   }

   static boolean containsKeyImpl(Map<?, ?> var0, @NullableDecl Object var1) {
      return Iterators.contains(keyIterator(var0.entrySet().iterator()), var1);
   }

   static boolean containsValueImpl(Map<?, ?> var0, @NullableDecl Object var1) {
      return Iterators.contains(valueIterator(var0.entrySet().iterator()), var1);
   }

   public static <K, V> MapDifference<K, V> difference(Map<? extends K, ? extends V> var0, Map<? extends K, ? extends V> var1) {
      return (MapDifference)(var0 instanceof SortedMap ? difference((SortedMap)var0, var1) : difference(var0, var1, Equivalence.equals()));
   }

   public static <K, V> MapDifference<K, V> difference(Map<? extends K, ? extends V> var0, Map<? extends K, ? extends V> var1, Equivalence<? super V> var2) {
      Preconditions.checkNotNull(var2);
      LinkedHashMap var3 = newLinkedHashMap();
      LinkedHashMap var5 = new LinkedHashMap(var1);
      LinkedHashMap var4 = newLinkedHashMap();
      LinkedHashMap var6 = newLinkedHashMap();
      doDifference(var0, var1, var2, var3, var5, var4, var6);
      return new MapDifferenceImpl(var3, var5, var4, var6);
   }

   public static <K, V> SortedMapDifference<K, V> difference(SortedMap<K, ? extends V> var0, Map<? extends K, ? extends V> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      Comparator var5 = orNaturalOrder(var0.comparator());
      TreeMap var2 = newTreeMap(var5);
      TreeMap var3 = newTreeMap(var5);
      var3.putAll(var1);
      TreeMap var4 = newTreeMap(var5);
      TreeMap var6 = newTreeMap(var5);
      doDifference(var0, var1, Equivalence.equals(), var2, var3, var4, var6);
      return new SortedMapDifferenceImpl(var2, var3, var4, var6);
   }

   private static <K, V> void doDifference(Map<? extends K, ? extends V> var0, Map<? extends K, ? extends V> var1, Equivalence<? super V> var2, Map<K, V> var3, Map<K, V> var4, Map<K, V> var5, Map<K, MapDifference.ValueDifference<V>> var6) {
      Iterator var7 = var0.entrySet().iterator();

      while(var7.hasNext()) {
         Map.Entry var8 = (Map.Entry)var7.next();
         Object var10 = var8.getKey();
         Object var11 = var8.getValue();
         if (var1.containsKey(var10)) {
            Object var9 = var4.remove(var10);
            if (var2.equivalent(var11, var9)) {
               var5.put(var10, var11);
            } else {
               var6.put(var10, Maps.ValueDifferenceImpl.create(var11, var9));
            }
         } else {
            var3.put(var10, var11);
         }
      }

   }

   static boolean equalsImpl(Map<?, ?> var0, Object var1) {
      if (var0 == var1) {
         return true;
      } else if (var1 instanceof Map) {
         Map var2 = (Map)var1;
         return var0.entrySet().equals(var2.entrySet());
      } else {
         return false;
      }
   }

   public static <K, V> BiMap<K, V> filterEntries(BiMap<K, V> var0, Predicate<? super Map.Entry<K, V>> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      Object var2;
      if (var0 instanceof FilteredEntryBiMap) {
         var2 = filterFiltered((FilteredEntryBiMap)var0, var1);
      } else {
         var2 = new FilteredEntryBiMap(var0, var1);
      }

      return (BiMap)var2;
   }

   public static <K, V> Map<K, V> filterEntries(Map<K, V> var0, Predicate<? super Map.Entry<K, V>> var1) {
      Preconditions.checkNotNull(var1);
      Object var2;
      if (var0 instanceof AbstractFilteredMap) {
         var2 = filterFiltered((AbstractFilteredMap)var0, var1);
      } else {
         var2 = new FilteredEntryMap((Map)Preconditions.checkNotNull(var0), var1);
      }

      return (Map)var2;
   }

   public static <K, V> NavigableMap<K, V> filterEntries(NavigableMap<K, V> var0, Predicate<? super Map.Entry<K, V>> var1) {
      Preconditions.checkNotNull(var1);
      Object var2;
      if (var0 instanceof FilteredEntryNavigableMap) {
         var2 = filterFiltered((FilteredEntryNavigableMap)var0, var1);
      } else {
         var2 = new FilteredEntryNavigableMap((NavigableMap)Preconditions.checkNotNull(var0), var1);
      }

      return (NavigableMap)var2;
   }

   public static <K, V> SortedMap<K, V> filterEntries(SortedMap<K, V> var0, Predicate<? super Map.Entry<K, V>> var1) {
      Preconditions.checkNotNull(var1);
      Object var2;
      if (var0 instanceof FilteredEntrySortedMap) {
         var2 = filterFiltered((FilteredEntrySortedMap)var0, var1);
      } else {
         var2 = new FilteredEntrySortedMap((SortedMap)Preconditions.checkNotNull(var0), var1);
      }

      return (SortedMap)var2;
   }

   private static <K, V> BiMap<K, V> filterFiltered(FilteredEntryBiMap<K, V> var0, Predicate<? super Map.Entry<K, V>> var1) {
      var1 = Predicates.and(var0.predicate, var1);
      return new FilteredEntryBiMap(var0.unfiltered(), var1);
   }

   private static <K, V> Map<K, V> filterFiltered(AbstractFilteredMap<K, V> var0, Predicate<? super Map.Entry<K, V>> var1) {
      return new FilteredEntryMap(var0.unfiltered, Predicates.and(var0.predicate, var1));
   }

   private static <K, V> NavigableMap<K, V> filterFiltered(FilteredEntryNavigableMap<K, V> var0, Predicate<? super Map.Entry<K, V>> var1) {
      var1 = Predicates.and(var0.entryPredicate, var1);
      return new FilteredEntryNavigableMap(var0.unfiltered, var1);
   }

   private static <K, V> SortedMap<K, V> filterFiltered(FilteredEntrySortedMap<K, V> var0, Predicate<? super Map.Entry<K, V>> var1) {
      var1 = Predicates.and(var0.predicate, var1);
      return new FilteredEntrySortedMap(var0.sortedMap(), var1);
   }

   public static <K, V> BiMap<K, V> filterKeys(BiMap<K, V> var0, Predicate<? super K> var1) {
      Preconditions.checkNotNull(var1);
      return filterEntries(var0, keyPredicateOnEntries(var1));
   }

   public static <K, V> Map<K, V> filterKeys(Map<K, V> var0, Predicate<? super K> var1) {
      Preconditions.checkNotNull(var1);
      Predicate var2 = keyPredicateOnEntries(var1);
      Object var3;
      if (var0 instanceof AbstractFilteredMap) {
         var3 = filterFiltered((AbstractFilteredMap)var0, var2);
      } else {
         var3 = new FilteredKeyMap((Map)Preconditions.checkNotNull(var0), var1, var2);
      }

      return (Map)var3;
   }

   public static <K, V> NavigableMap<K, V> filterKeys(NavigableMap<K, V> var0, Predicate<? super K> var1) {
      return filterEntries(var0, keyPredicateOnEntries(var1));
   }

   public static <K, V> SortedMap<K, V> filterKeys(SortedMap<K, V> var0, Predicate<? super K> var1) {
      return filterEntries(var0, keyPredicateOnEntries(var1));
   }

   public static <K, V> BiMap<K, V> filterValues(BiMap<K, V> var0, Predicate<? super V> var1) {
      return filterEntries(var0, valuePredicateOnEntries(var1));
   }

   public static <K, V> Map<K, V> filterValues(Map<K, V> var0, Predicate<? super V> var1) {
      return filterEntries(var0, valuePredicateOnEntries(var1));
   }

   public static <K, V> NavigableMap<K, V> filterValues(NavigableMap<K, V> var0, Predicate<? super V> var1) {
      return filterEntries(var0, valuePredicateOnEntries(var1));
   }

   public static <K, V> SortedMap<K, V> filterValues(SortedMap<K, V> var0, Predicate<? super V> var1) {
      return filterEntries(var0, valuePredicateOnEntries(var1));
   }

   public static ImmutableMap<String, String> fromProperties(Properties var0) {
      ImmutableMap.Builder var3 = ImmutableMap.builder();
      Enumeration var1 = var0.propertyNames();

      while(var1.hasMoreElements()) {
         String var2 = (String)var1.nextElement();
         var3.put(var2, var0.getProperty(var2));
      }

      return var3.build();
   }

   public static <K, V> Map.Entry<K, V> immutableEntry(@NullableDecl K var0, @NullableDecl V var1) {
      return new ImmutableEntry(var0, var1);
   }

   public static <K extends Enum<K>, V> ImmutableMap<K, V> immutableEnumMap(Map<K, ? extends V> var0) {
      if (var0 instanceof ImmutableEnumMap) {
         return (ImmutableEnumMap)var0;
      } else {
         Iterator var4 = var0.entrySet().iterator();
         if (!var4.hasNext()) {
            return ImmutableMap.of();
         } else {
            Map.Entry var1 = (Map.Entry)var4.next();
            Enum var2 = (Enum)var1.getKey();
            Object var3 = var1.getValue();
            CollectPreconditions.checkEntryNotNull(var2, var3);
            EnumMap var5 = new EnumMap(var2.getDeclaringClass());
            var5.put(var2, var3);

            while(var4.hasNext()) {
               Map.Entry var6 = (Map.Entry)var4.next();
               var2 = (Enum)var6.getKey();
               var3 = var6.getValue();
               CollectPreconditions.checkEntryNotNull(var2, var3);
               var5.put(var2, var3);
            }

            return ImmutableEnumMap.asImmutable(var5);
         }
      }
   }

   static <E> ImmutableMap<E, Integer> indexMap(Collection<E> var0) {
      ImmutableMap.Builder var2 = new ImmutableMap.Builder(var0.size());
      Iterator var3 = var0.iterator();

      for(int var1 = 0; var3.hasNext(); ++var1) {
         var2.put(var3.next(), var1);
      }

      return var2.build();
   }

   static <K> Function<Map.Entry<K, ?>, K> keyFunction() {
      return Maps.EntryFunction.KEY;
   }

   static <K, V> Iterator<K> keyIterator(Iterator<Map.Entry<K, V>> var0) {
      return new TransformedIterator<Map.Entry<K, V>, K>(var0) {
         K transform(Map.Entry<K, V> var1) {
            return var1.getKey();
         }
      };
   }

   @NullableDecl
   static <K> K keyOrNull(@NullableDecl Map.Entry<K, ?> var0) {
      Object var1;
      if (var0 == null) {
         var1 = null;
      } else {
         var1 = var0.getKey();
      }

      return var1;
   }

   static <K> Predicate<Map.Entry<K, ?>> keyPredicateOnEntries(Predicate<? super K> var0) {
      return Predicates.compose(var0, keyFunction());
   }

   public static <K, V> ConcurrentMap<K, V> newConcurrentMap() {
      return new ConcurrentHashMap();
   }

   public static <K extends Enum<K>, V> EnumMap<K, V> newEnumMap(Class<K> var0) {
      return new EnumMap((Class)Preconditions.checkNotNull(var0));
   }

   public static <K extends Enum<K>, V> EnumMap<K, V> newEnumMap(Map<K, ? extends V> var0) {
      return new EnumMap(var0);
   }

   public static <K, V> HashMap<K, V> newHashMap() {
      return new HashMap();
   }

   public static <K, V> HashMap<K, V> newHashMap(Map<? extends K, ? extends V> var0) {
      return new HashMap(var0);
   }

   public static <K, V> HashMap<K, V> newHashMapWithExpectedSize(int var0) {
      return new HashMap(capacity(var0));
   }

   public static <K, V> IdentityHashMap<K, V> newIdentityHashMap() {
      return new IdentityHashMap();
   }

   public static <K, V> LinkedHashMap<K, V> newLinkedHashMap() {
      return new LinkedHashMap();
   }

   public static <K, V> LinkedHashMap<K, V> newLinkedHashMap(Map<? extends K, ? extends V> var0) {
      return new LinkedHashMap(var0);
   }

   public static <K, V> LinkedHashMap<K, V> newLinkedHashMapWithExpectedSize(int var0) {
      return new LinkedHashMap(capacity(var0));
   }

   public static <K extends Comparable, V> TreeMap<K, V> newTreeMap() {
      return new TreeMap();
   }

   public static <C, K extends C, V> TreeMap<K, V> newTreeMap(@NullableDecl Comparator<C> var0) {
      return new TreeMap(var0);
   }

   public static <K, V> TreeMap<K, V> newTreeMap(SortedMap<K, ? extends V> var0) {
      return new TreeMap(var0);
   }

   static <E> Comparator<? super E> orNaturalOrder(@NullableDecl Comparator<? super E> var0) {
      return (Comparator)(var0 != null ? var0 : Ordering.natural());
   }

   static <K, V> void putAllImpl(Map<K, V> var0, Map<? extends K, ? extends V> var1) {
      Iterator var3 = var1.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var2 = (Map.Entry)var3.next();
         var0.put(var2.getKey(), var2.getValue());
      }

   }

   static <K, V> boolean removeEntryImpl(Collection<Map.Entry<K, V>> var0, Object var1) {
      return !(var1 instanceof Map.Entry) ? false : var0.remove(unmodifiableEntry((Map.Entry)var1));
   }

   private static <E> NavigableSet<E> removeOnlyNavigableSet(NavigableSet<E> var0) {
      return new ForwardingNavigableSet<E>(var0) {
         final NavigableSet val$set;

         {
            this.val$set = var1;
         }

         public boolean add(E var1) {
            throw new UnsupportedOperationException();
         }

         public boolean addAll(Collection<? extends E> var1) {
            throw new UnsupportedOperationException();
         }

         protected NavigableSet<E> delegate() {
            return this.val$set;
         }

         public NavigableSet<E> descendingSet() {
            return Maps.removeOnlyNavigableSet(super.descendingSet());
         }

         public NavigableSet<E> headSet(E var1, boolean var2) {
            return Maps.removeOnlyNavigableSet(super.headSet(var1, var2));
         }

         public SortedSet<E> headSet(E var1) {
            return Maps.removeOnlySortedSet(super.headSet(var1));
         }

         public NavigableSet<E> subSet(E var1, boolean var2, E var3, boolean var4) {
            return Maps.removeOnlyNavigableSet(super.subSet(var1, var2, var3, var4));
         }

         public SortedSet<E> subSet(E var1, E var2) {
            return Maps.removeOnlySortedSet(super.subSet(var1, var2));
         }

         public NavigableSet<E> tailSet(E var1, boolean var2) {
            return Maps.removeOnlyNavigableSet(super.tailSet(var1, var2));
         }

         public SortedSet<E> tailSet(E var1) {
            return Maps.removeOnlySortedSet(super.tailSet(var1));
         }
      };
   }

   private static <E> Set<E> removeOnlySet(Set<E> var0) {
      return new ForwardingSet<E>(var0) {
         final Set val$set;

         {
            this.val$set = var1;
         }

         public boolean add(E var1) {
            throw new UnsupportedOperationException();
         }

         public boolean addAll(Collection<? extends E> var1) {
            throw new UnsupportedOperationException();
         }

         protected Set<E> delegate() {
            return this.val$set;
         }
      };
   }

   private static <E> SortedSet<E> removeOnlySortedSet(SortedSet<E> var0) {
      return new ForwardingSortedSet<E>(var0) {
         final SortedSet val$set;

         {
            this.val$set = var1;
         }

         public boolean add(E var1) {
            throw new UnsupportedOperationException();
         }

         public boolean addAll(Collection<? extends E> var1) {
            throw new UnsupportedOperationException();
         }

         protected SortedSet<E> delegate() {
            return this.val$set;
         }

         public SortedSet<E> headSet(E var1) {
            return Maps.removeOnlySortedSet(super.headSet(var1));
         }

         public SortedSet<E> subSet(E var1, E var2) {
            return Maps.removeOnlySortedSet(super.subSet(var1, var2));
         }

         public SortedSet<E> tailSet(E var1) {
            return Maps.removeOnlySortedSet(super.tailSet(var1));
         }
      };
   }

   static boolean safeContainsKey(Map<?, ?> var0, Object var1) {
      Preconditions.checkNotNull(var0);

      try {
         boolean var2 = var0.containsKey(var1);
         return var2;
      } catch (NullPointerException | ClassCastException var3) {
         return false;
      }
   }

   static <V> V safeGet(Map<?, V> var0, @NullableDecl Object var1) {
      Preconditions.checkNotNull(var0);

      try {
         Object var3 = var0.get(var1);
         return var3;
      } catch (NullPointerException | ClassCastException var2) {
         return null;
      }
   }

   static <V> V safeRemove(Map<?, V> var0, Object var1) {
      Preconditions.checkNotNull(var0);

      try {
         Object var3 = var0.remove(var1);
         return var3;
      } catch (NullPointerException | ClassCastException var2) {
         return null;
      }
   }

   public static <K extends Comparable<? super K>, V> NavigableMap<K, V> subMap(NavigableMap<K, V> var0, Range<K> var1) {
      Comparator var6 = var0.comparator();
      boolean var4 = true;
      boolean var5 = true;
      boolean var3 = true;
      boolean var2;
      if (var6 != null && var0.comparator() != Ordering.natural() && var1.hasLowerBound() && var1.hasUpperBound()) {
         if (var0.comparator().compare(var1.lowerEndpoint(), var1.upperEndpoint()) <= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "map is using a custom comparator which is inconsistent with the natural ordering.");
      }

      Comparable var8;
      if (var1.hasLowerBound() && var1.hasUpperBound()) {
         var8 = var1.lowerEndpoint();
         if (var1.lowerBoundType() == BoundType.CLOSED) {
            var2 = true;
         } else {
            var2 = false;
         }

         Comparable var7 = var1.upperEndpoint();
         if (var1.upperBoundType() != BoundType.CLOSED) {
            var3 = false;
         }

         return var0.subMap(var8, var2, var7, var3);
      } else if (var1.hasLowerBound()) {
         var8 = var1.lowerEndpoint();
         if (var1.lowerBoundType() == BoundType.CLOSED) {
            var2 = var4;
         } else {
            var2 = false;
         }

         return var0.tailMap(var8, var2);
      } else if (var1.hasUpperBound()) {
         var8 = var1.upperEndpoint();
         if (var1.upperBoundType() == BoundType.CLOSED) {
            var2 = var5;
         } else {
            var2 = false;
         }

         return var0.headMap(var8, var2);
      } else {
         return (NavigableMap)Preconditions.checkNotNull(var0);
      }
   }

   public static <K, V> BiMap<K, V> synchronizedBiMap(BiMap<K, V> var0) {
      return Synchronized.biMap(var0, (Object)null);
   }

   public static <K, V> NavigableMap<K, V> synchronizedNavigableMap(NavigableMap<K, V> var0) {
      return Synchronized.navigableMap(var0);
   }

   public static <K, V> ImmutableMap<K, V> toMap(Iterable<K> var0, Function<? super K, V> var1) {
      return toMap(var0.iterator(), var1);
   }

   public static <K, V> ImmutableMap<K, V> toMap(Iterator<K> var0, Function<? super K, V> var1) {
      Preconditions.checkNotNull(var1);
      LinkedHashMap var2 = newLinkedHashMap();

      while(var0.hasNext()) {
         Object var3 = var0.next();
         var2.put(var3, var1.apply(var3));
      }

      return ImmutableMap.copyOf((Map)var2);
   }

   static String toStringImpl(Map<?, ?> var0) {
      StringBuilder var2 = Collections2.newStringBuilderForCollection(var0.size());
      var2.append('{');
      Iterator var4 = var0.entrySet().iterator();
      boolean var1 = true;

      while(var4.hasNext()) {
         Map.Entry var3 = (Map.Entry)var4.next();
         if (!var1) {
            var2.append(", ");
         }

         var1 = false;
         var2.append(var3.getKey());
         var2.append('=');
         var2.append(var3.getValue());
      }

      var2.append('}');
      return var2.toString();
   }

   public static <K, V1, V2> Map<K, V2> transformEntries(Map<K, V1> var0, EntryTransformer<? super K, ? super V1, V2> var1) {
      return new TransformedEntriesMap(var0, var1);
   }

   public static <K, V1, V2> NavigableMap<K, V2> transformEntries(NavigableMap<K, V1> var0, EntryTransformer<? super K, ? super V1, V2> var1) {
      return new TransformedEntriesNavigableMap(var0, var1);
   }

   public static <K, V1, V2> SortedMap<K, V2> transformEntries(SortedMap<K, V1> var0, EntryTransformer<? super K, ? super V1, V2> var1) {
      return new TransformedEntriesSortedMap(var0, var1);
   }

   static <V2, K, V1> Map.Entry<K, V2> transformEntry(EntryTransformer<? super K, ? super V1, V2> var0, Map.Entry<K, V1> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new AbstractMapEntry<K, V2>(var1, var0) {
         final Map.Entry val$entry;
         final EntryTransformer val$transformer;

         {
            this.val$entry = var1;
            this.val$transformer = var2;
         }

         public K getKey() {
            return this.val$entry.getKey();
         }

         public V2 getValue() {
            return this.val$transformer.transformEntry(this.val$entry.getKey(), this.val$entry.getValue());
         }
      };
   }

   public static <K, V1, V2> Map<K, V2> transformValues(Map<K, V1> var0, Function<? super V1, V2> var1) {
      return transformEntries(var0, asEntryTransformer(var1));
   }

   public static <K, V1, V2> NavigableMap<K, V2> transformValues(NavigableMap<K, V1> var0, Function<? super V1, V2> var1) {
      return transformEntries(var0, asEntryTransformer(var1));
   }

   public static <K, V1, V2> SortedMap<K, V2> transformValues(SortedMap<K, V1> var0, Function<? super V1, V2> var1) {
      return transformEntries(var0, asEntryTransformer(var1));
   }

   public static <K, V> ImmutableMap<K, V> uniqueIndex(Iterable<V> var0, Function<? super V, K> var1) {
      return uniqueIndex(var0.iterator(), var1);
   }

   public static <K, V> ImmutableMap<K, V> uniqueIndex(Iterator<V> var0, Function<? super V, K> var1) {
      Preconditions.checkNotNull(var1);
      ImmutableMap.Builder var3 = ImmutableMap.builder();

      while(var0.hasNext()) {
         Object var2 = var0.next();
         var3.put(var1.apply(var2), var2);
      }

      try {
         ImmutableMap var6 = var3.build();
         return var6;
      } catch (IllegalArgumentException var4) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var4.getMessage());
         var5.append(". To index multiple values under a key, use Multimaps.index.");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public static <K, V> BiMap<K, V> unmodifiableBiMap(BiMap<? extends K, ? extends V> var0) {
      return new UnmodifiableBiMap(var0, (BiMap)null);
   }

   static <K, V> Map.Entry<K, V> unmodifiableEntry(Map.Entry<? extends K, ? extends V> var0) {
      Preconditions.checkNotNull(var0);
      return new AbstractMapEntry<K, V>(var0) {
         final Map.Entry val$entry;

         {
            this.val$entry = var1;
         }

         public K getKey() {
            return this.val$entry.getKey();
         }

         public V getValue() {
            return this.val$entry.getValue();
         }
      };
   }

   static <K, V> UnmodifiableIterator<Map.Entry<K, V>> unmodifiableEntryIterator(Iterator<Map.Entry<K, V>> var0) {
      return new UnmodifiableIterator<Map.Entry<K, V>>(var0) {
         final Iterator val$entryIterator;

         {
            this.val$entryIterator = var1;
         }

         public boolean hasNext() {
            return this.val$entryIterator.hasNext();
         }

         public Map.Entry<K, V> next() {
            return Maps.unmodifiableEntry((Map.Entry)this.val$entryIterator.next());
         }
      };
   }

   static <K, V> Set<Map.Entry<K, V>> unmodifiableEntrySet(Set<Map.Entry<K, V>> var0) {
      return new UnmodifiableEntrySet(Collections.unmodifiableSet(var0));
   }

   private static <K, V> Map<K, V> unmodifiableMap(Map<K, ? extends V> var0) {
      return (Map)(var0 instanceof SortedMap ? Collections.unmodifiableSortedMap((SortedMap)var0) : Collections.unmodifiableMap(var0));
   }

   public static <K, V> NavigableMap<K, V> unmodifiableNavigableMap(NavigableMap<K, ? extends V> var0) {
      Preconditions.checkNotNull(var0);
      return (NavigableMap)(var0 instanceof UnmodifiableNavigableMap ? var0 : new UnmodifiableNavigableMap(var0));
   }

   @NullableDecl
   private static <K, V> Map.Entry<K, V> unmodifiableOrNull(@NullableDecl Map.Entry<K, ? extends V> var0) {
      if (var0 == null) {
         var0 = null;
      } else {
         var0 = unmodifiableEntry(var0);
      }

      return var0;
   }

   static <V> Function<Map.Entry<?, V>, V> valueFunction() {
      return Maps.EntryFunction.VALUE;
   }

   static <K, V> Iterator<V> valueIterator(Iterator<Map.Entry<K, V>> var0) {
      return new TransformedIterator<Map.Entry<K, V>, V>(var0) {
         V transform(Map.Entry<K, V> var1) {
            return var1.getValue();
         }
      };
   }

   @NullableDecl
   static <V> V valueOrNull(@NullableDecl Map.Entry<?, V> var0) {
      Object var1;
      if (var0 == null) {
         var1 = null;
      } else {
         var1 = var0.getValue();
      }

      return var1;
   }

   static <V> Predicate<Map.Entry<?, V>> valuePredicateOnEntries(Predicate<? super V> var0) {
      return Predicates.compose(var0, valueFunction());
   }

   private abstract static class AbstractFilteredMap<K, V> extends ViewCachingAbstractMap<K, V> {
      final Predicate<? super Map.Entry<K, V>> predicate;
      final Map<K, V> unfiltered;

      AbstractFilteredMap(Map<K, V> var1, Predicate<? super Map.Entry<K, V>> var2) {
         this.unfiltered = var1;
         this.predicate = var2;
      }

      boolean apply(@NullableDecl Object var1, @NullableDecl V var2) {
         return this.predicate.apply(Maps.immutableEntry(var1, var2));
      }

      public boolean containsKey(Object var1) {
         boolean var2;
         if (this.unfiltered.containsKey(var1) && this.apply(var1, this.unfiltered.get(var1))) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      Collection<V> createValues() {
         return new FilteredMapValues(this, this.unfiltered, this.predicate);
      }

      public V get(Object var1) {
         Object var2 = this.unfiltered.get(var1);
         if (var2 != null && this.apply(var1, var2)) {
            var1 = var2;
         } else {
            var1 = null;
         }

         return var1;
      }

      public boolean isEmpty() {
         return this.entrySet().isEmpty();
      }

      public V put(K var1, V var2) {
         Preconditions.checkArgument(this.apply(var1, var2));
         return this.unfiltered.put(var1, var2);
      }

      public void putAll(Map<? extends K, ? extends V> var1) {
         Iterator var2 = var1.entrySet().iterator();

         while(var2.hasNext()) {
            Map.Entry var3 = (Map.Entry)var2.next();
            Preconditions.checkArgument(this.apply(var3.getKey(), var3.getValue()));
         }

         this.unfiltered.putAll(var1);
      }

      public V remove(Object var1) {
         if (this.containsKey(var1)) {
            var1 = this.unfiltered.remove(var1);
         } else {
            var1 = null;
         }

         return var1;
      }
   }

   private static class AsMapView<K, V> extends ViewCachingAbstractMap<K, V> {
      final Function<? super K, V> function;
      private final Set<K> set;

      AsMapView(Set<K> var1, Function<? super K, V> var2) {
         this.set = (Set)Preconditions.checkNotNull(var1);
         this.function = (Function)Preconditions.checkNotNull(var2);
      }

      Set<K> backingSet() {
         return this.set;
      }

      public void clear() {
         this.backingSet().clear();
      }

      public boolean containsKey(@NullableDecl Object var1) {
         return this.backingSet().contains(var1);
      }

      protected Set<Map.Entry<K, V>> createEntrySet() {
         return new Maps$AsMapView$1EntrySetImpl(this);
      }

      public Set<K> createKeySet() {
         return Maps.removeOnlySet(this.backingSet());
      }

      Collection<V> createValues() {
         return Collections2.transform(this.set, this.function);
      }

      public V get(@NullableDecl Object var1) {
         return Collections2.safeContains(this.backingSet(), var1) ? this.function.apply(var1) : null;
      }

      public V remove(@NullableDecl Object var1) {
         return this.backingSet().remove(var1) ? this.function.apply(var1) : null;
      }

      public int size() {
         return this.backingSet().size();
      }
   }

   private static final class BiMapConverter<A, B> extends Converter<A, B> implements Serializable {
      private static final long serialVersionUID = 0L;
      private final BiMap<A, B> bimap;

      BiMapConverter(BiMap<A, B> var1) {
         this.bimap = (BiMap)Preconditions.checkNotNull(var1);
      }

      private static <X, Y> Y convert(BiMap<X, Y> var0, X var1) {
         Object var3 = var0.get(var1);
         boolean var2;
         if (var3 != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "No non-null mapping present for input: %s", var1);
         return var3;
      }

      protected A doBackward(B var1) {
         return convert(this.bimap.inverse(), var1);
      }

      protected B doForward(A var1) {
         return convert(this.bimap, var1);
      }

      public boolean equals(@NullableDecl Object var1) {
         if (var1 instanceof BiMapConverter) {
            BiMapConverter var2 = (BiMapConverter)var1;
            return this.bimap.equals(var2.bimap);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.bimap.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Maps.asConverter(");
         var1.append(this.bimap);
         var1.append(")");
         return var1.toString();
      }
   }

   abstract static class DescendingMap<K, V> extends ForwardingMap<K, V> implements NavigableMap<K, V> {
      @MonotonicNonNullDecl
      private transient Comparator<? super K> comparator;
      @MonotonicNonNullDecl
      private transient Set<Map.Entry<K, V>> entrySet;
      @MonotonicNonNullDecl
      private transient NavigableSet<K> navigableKeySet;

      private static <T> Ordering<T> reverse(Comparator<T> var0) {
         return Ordering.from(var0).reverse();
      }

      public Map.Entry<K, V> ceilingEntry(K var1) {
         return this.forward().floorEntry(var1);
      }

      public K ceilingKey(K var1) {
         return this.forward().floorKey(var1);
      }

      public Comparator<? super K> comparator() {
         Comparator var2 = this.comparator;
         Object var1 = var2;
         if (var2 == null) {
            var2 = this.forward().comparator();
            var1 = var2;
            if (var2 == null) {
               var1 = Ordering.natural();
            }

            var1 = reverse((Comparator)var1);
            this.comparator = (Comparator)var1;
         }

         return (Comparator)var1;
      }

      Set<Map.Entry<K, V>> createEntrySet() {
         return new Maps$DescendingMap$1EntrySetImpl(this);
      }

      protected final Map<K, V> delegate() {
         return this.forward();
      }

      public NavigableSet<K> descendingKeySet() {
         return this.forward().navigableKeySet();
      }

      public NavigableMap<K, V> descendingMap() {
         return this.forward();
      }

      abstract Iterator<Map.Entry<K, V>> entryIterator();

      public Set<Map.Entry<K, V>> entrySet() {
         Set var2 = this.entrySet;
         Set var1 = var2;
         if (var2 == null) {
            var1 = this.createEntrySet();
            this.entrySet = var1;
         }

         return var1;
      }

      public Map.Entry<K, V> firstEntry() {
         return this.forward().lastEntry();
      }

      public K firstKey() {
         return this.forward().lastKey();
      }

      public Map.Entry<K, V> floorEntry(K var1) {
         return this.forward().ceilingEntry(var1);
      }

      public K floorKey(K var1) {
         return this.forward().ceilingKey(var1);
      }

      abstract NavigableMap<K, V> forward();

      public NavigableMap<K, V> headMap(K var1, boolean var2) {
         return this.forward().tailMap(var1, var2).descendingMap();
      }

      public SortedMap<K, V> headMap(K var1) {
         return this.headMap(var1, false);
      }

      public Map.Entry<K, V> higherEntry(K var1) {
         return this.forward().lowerEntry(var1);
      }

      public K higherKey(K var1) {
         return this.forward().lowerKey(var1);
      }

      public Set<K> keySet() {
         return this.navigableKeySet();
      }

      public Map.Entry<K, V> lastEntry() {
         return this.forward().firstEntry();
      }

      public K lastKey() {
         return this.forward().firstKey();
      }

      public Map.Entry<K, V> lowerEntry(K var1) {
         return this.forward().higherEntry(var1);
      }

      public K lowerKey(K var1) {
         return this.forward().higherKey(var1);
      }

      public NavigableSet<K> navigableKeySet() {
         NavigableSet var2 = this.navigableKeySet;
         Object var1 = var2;
         if (var2 == null) {
            var1 = new NavigableKeySet(this);
            this.navigableKeySet = (NavigableSet)var1;
         }

         return (NavigableSet)var1;
      }

      public Map.Entry<K, V> pollFirstEntry() {
         return this.forward().pollLastEntry();
      }

      public Map.Entry<K, V> pollLastEntry() {
         return this.forward().pollFirstEntry();
      }

      public NavigableMap<K, V> subMap(K var1, boolean var2, K var3, boolean var4) {
         return this.forward().subMap(var3, var4, var1, var2).descendingMap();
      }

      public SortedMap<K, V> subMap(K var1, K var2) {
         return this.subMap(var1, true, var2, false);
      }

      public NavigableMap<K, V> tailMap(K var1, boolean var2) {
         return this.forward().headMap(var1, var2).descendingMap();
      }

      public SortedMap<K, V> tailMap(K var1) {
         return this.tailMap(var1, true);
      }

      public String toString() {
         return this.standardToString();
      }

      public Collection<V> values() {
         return new Values(this);
      }
   }

   private static enum EntryFunction implements Function<Map.Entry<?, ?>, Object> {
      private static final EntryFunction[] $VALUES;
      KEY,
      VALUE;

      static {
         EntryFunction var1 = new EntryFunction("KEY", 0) {
            @NullableDecl
            public Object apply(Map.Entry<?, ?> var1) {
               return var1.getKey();
            }
         };
         KEY = var1;
         EntryFunction var0 = new EntryFunction("VALUE", 1) {
            @NullableDecl
            public Object apply(Map.Entry<?, ?> var1) {
               return var1.getValue();
            }
         };
         VALUE = var0;
         $VALUES = new EntryFunction[]{var1, var0};
      }

      private EntryFunction() {
      }

      // $FF: synthetic method
      EntryFunction(Object var3) {
         this();
      }
   }

   abstract static class EntrySet<K, V> extends Sets.ImprovedAbstractSet<Map.Entry<K, V>> {
      public void clear() {
         this.map().clear();
      }

      public boolean contains(Object var1) {
         boolean var4 = var1 instanceof Map.Entry;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            Map.Entry var7 = (Map.Entry)var1;
            Object var5 = var7.getKey();
            Object var6 = Maps.safeGet(this.map(), var5);
            var2 = var3;
            if (Objects.equal(var6, var7.getValue())) {
               if (var6 == null) {
                  var2 = var3;
                  if (!this.map().containsKey(var5)) {
                     return var2;
                  }
               }

               var2 = true;
            }
         }

         return var2;
      }

      public boolean isEmpty() {
         return this.map().isEmpty();
      }

      abstract Map<K, V> map();

      public boolean remove(Object var1) {
         if (this.contains(var1)) {
            Map.Entry var2 = (Map.Entry)var1;
            return this.map().keySet().remove(var2.getKey());
         } else {
            return false;
         }
      }

      public boolean removeAll(Collection<?> var1) {
         try {
            boolean var2 = super.removeAll((Collection)Preconditions.checkNotNull(var1));
            return var2;
         } catch (UnsupportedOperationException var4) {
            return Sets.removeAllImpl(this, (Iterator)var1.iterator());
         }
      }

      public boolean retainAll(Collection<?> var1) {
         try {
            boolean var2 = super.retainAll((Collection)Preconditions.checkNotNull(var1));
            return var2;
         } catch (UnsupportedOperationException var5) {
            HashSet var3 = Sets.newHashSetWithExpectedSize(var1.size());
            Iterator var6 = var1.iterator();

            while(var6.hasNext()) {
               Object var4 = var6.next();
               if (this.contains(var4)) {
                  var3.add(((Map.Entry)var4).getKey());
               }
            }

            return this.map().keySet().retainAll(var3);
         }
      }

      public int size() {
         return this.map().size();
      }
   }

   public interface EntryTransformer<K, V1, V2> {
      V2 transformEntry(@NullableDecl K var1, @NullableDecl V1 var2);
   }

   static final class FilteredEntryBiMap<K, V> extends FilteredEntryMap<K, V> implements BiMap<K, V> {
      private final BiMap<V, K> inverse;

      FilteredEntryBiMap(BiMap<K, V> var1, Predicate<? super Map.Entry<K, V>> var2) {
         super(var1, var2);
         this.inverse = new FilteredEntryBiMap(var1.inverse(), inversePredicate(var2), this);
      }

      private FilteredEntryBiMap(BiMap<K, V> var1, Predicate<? super Map.Entry<K, V>> var2, BiMap<V, K> var3) {
         super(var1, var2);
         this.inverse = var3;
      }

      private static <K, V> Predicate<Map.Entry<V, K>> inversePredicate(Predicate<? super Map.Entry<K, V>> var0) {
         return new Predicate<Map.Entry<V, K>>(var0) {
            final Predicate val$forwardPredicate;

            {
               this.val$forwardPredicate = var1;
            }

            public boolean apply(Map.Entry<V, K> var1) {
               return this.val$forwardPredicate.apply(Maps.immutableEntry(var1.getValue(), var1.getKey()));
            }
         };
      }

      public V forcePut(@NullableDecl K var1, @NullableDecl V var2) {
         Preconditions.checkArgument(this.apply(var1, var2));
         return this.unfiltered().forcePut(var1, var2);
      }

      public BiMap<V, K> inverse() {
         return this.inverse;
      }

      BiMap<K, V> unfiltered() {
         return (BiMap)this.unfiltered;
      }

      public Set<V> values() {
         return this.inverse.keySet();
      }
   }

   static class FilteredEntryMap<K, V> extends AbstractFilteredMap<K, V> {
      final Set<Map.Entry<K, V>> filteredEntrySet;

      FilteredEntryMap(Map<K, V> var1, Predicate<? super Map.Entry<K, V>> var2) {
         super(var1, var2);
         this.filteredEntrySet = Sets.filter(var1.entrySet(), this.predicate);
      }

      static <K, V> boolean removeAllKeys(Map<K, V> var0, Predicate<? super Map.Entry<K, V>> var1, Collection<?> var2) {
         Iterator var5 = var0.entrySet().iterator();
         boolean var3 = false;

         while(var5.hasNext()) {
            Map.Entry var4 = (Map.Entry)var5.next();
            if (var1.apply(var4) && var2.contains(var4.getKey())) {
               var5.remove();
               var3 = true;
            }
         }

         return var3;
      }

      static <K, V> boolean retainAllKeys(Map<K, V> var0, Predicate<? super Map.Entry<K, V>> var1, Collection<?> var2) {
         Iterator var5 = var0.entrySet().iterator();
         boolean var3 = false;

         while(var5.hasNext()) {
            Map.Entry var4 = (Map.Entry)var5.next();
            if (var1.apply(var4) && !var2.contains(var4.getKey())) {
               var5.remove();
               var3 = true;
            }
         }

         return var3;
      }

      protected Set<Map.Entry<K, V>> createEntrySet() {
         return new EntrySet(this);
      }

      Set<K> createKeySet() {
         return new KeySet(this);
      }

      private class EntrySet extends ForwardingSet<Map.Entry<K, V>> {
         final FilteredEntryMap this$0;

         private EntrySet(FilteredEntryMap var1) {
            this.this$0 = var1;
         }

         // $FF: synthetic method
         EntrySet(FilteredEntryMap var1, Object var2) {
            this(var1);
         }

         protected Set<Map.Entry<K, V>> delegate() {
            return this.this$0.filteredEntrySet;
         }

         public Iterator<Map.Entry<K, V>> iterator() {
            return new TransformedIterator<Map.Entry<K, V>, Map.Entry<K, V>>(this, this.this$0.filteredEntrySet.iterator()) {
               final EntrySet this$1;

               {
                  this.this$1 = var1;
               }

               Map.Entry<K, V> transform(Map.Entry<K, V> var1) {
                  return new ForwardingMapEntry<K, V>(this, var1) {
                     final <undefinedtype> this$2;
                     final Map.Entry val$entry;

                     {
                        this.this$2 = var1;
                        this.val$entry = var2;
                     }

                     protected Map.Entry<K, V> delegate() {
                        return this.val$entry;
                     }

                     public V setValue(V var1) {
                        Preconditions.checkArgument(this.this$2.this$1.this$0.apply(this.getKey(), var1));
                        return super.setValue(var1);
                     }
                  };
               }
            };
         }
      }

      class KeySet extends KeySet<K, V> {
         final FilteredEntryMap this$0;

         KeySet(FilteredEntryMap var1) {
            super(var1);
            this.this$0 = var1;
         }

         public boolean remove(Object var1) {
            if (this.this$0.containsKey(var1)) {
               this.this$0.unfiltered.remove(var1);
               return true;
            } else {
               return false;
            }
         }

         public boolean removeAll(Collection<?> var1) {
            return Maps.FilteredEntryMap.removeAllKeys(this.this$0.unfiltered, this.this$0.predicate, var1);
         }

         public boolean retainAll(Collection<?> var1) {
            return Maps.FilteredEntryMap.retainAllKeys(this.this$0.unfiltered, this.this$0.predicate, var1);
         }

         public Object[] toArray() {
            return Lists.newArrayList(this.iterator()).toArray();
         }

         public <T> T[] toArray(T[] var1) {
            return Lists.newArrayList(this.iterator()).toArray(var1);
         }
      }
   }

   private static class FilteredEntryNavigableMap<K, V> extends AbstractNavigableMap<K, V> {
      private final Predicate<? super Map.Entry<K, V>> entryPredicate;
      private final Map<K, V> filteredDelegate;
      private final NavigableMap<K, V> unfiltered;

      FilteredEntryNavigableMap(NavigableMap<K, V> var1, Predicate<? super Map.Entry<K, V>> var2) {
         this.unfiltered = (NavigableMap)Preconditions.checkNotNull(var1);
         this.entryPredicate = var2;
         this.filteredDelegate = new FilteredEntryMap(var1, var2);
      }

      public void clear() {
         this.filteredDelegate.clear();
      }

      public Comparator<? super K> comparator() {
         return this.unfiltered.comparator();
      }

      public boolean containsKey(@NullableDecl Object var1) {
         return this.filteredDelegate.containsKey(var1);
      }

      Iterator<Map.Entry<K, V>> descendingEntryIterator() {
         return Iterators.filter(this.unfiltered.descendingMap().entrySet().iterator(), this.entryPredicate);
      }

      public NavigableMap<K, V> descendingMap() {
         return Maps.filterEntries(this.unfiltered.descendingMap(), this.entryPredicate);
      }

      Iterator<Map.Entry<K, V>> entryIterator() {
         return Iterators.filter(this.unfiltered.entrySet().iterator(), this.entryPredicate);
      }

      public Set<Map.Entry<K, V>> entrySet() {
         return this.filteredDelegate.entrySet();
      }

      @NullableDecl
      public V get(@NullableDecl Object var1) {
         return this.filteredDelegate.get(var1);
      }

      public NavigableMap<K, V> headMap(K var1, boolean var2) {
         return Maps.filterEntries(this.unfiltered.headMap(var1, var2), this.entryPredicate);
      }

      public boolean isEmpty() {
         return Iterables.any(this.unfiltered.entrySet(), this.entryPredicate) ^ true;
      }

      public NavigableSet<K> navigableKeySet() {
         return new NavigableKeySet<K, V>(this, this) {
            final FilteredEntryNavigableMap this$0;

            {
               this.this$0 = var1;
            }

            public boolean removeAll(Collection<?> var1) {
               return Maps.FilteredEntryMap.removeAllKeys(this.this$0.unfiltered, this.this$0.entryPredicate, var1);
            }

            public boolean retainAll(Collection<?> var1) {
               return Maps.FilteredEntryMap.retainAllKeys(this.this$0.unfiltered, this.this$0.entryPredicate, var1);
            }
         };
      }

      public Map.Entry<K, V> pollFirstEntry() {
         return (Map.Entry)Iterables.removeFirstMatching(this.unfiltered.entrySet(), this.entryPredicate);
      }

      public Map.Entry<K, V> pollLastEntry() {
         return (Map.Entry)Iterables.removeFirstMatching(this.unfiltered.descendingMap().entrySet(), this.entryPredicate);
      }

      public V put(K var1, V var2) {
         return this.filteredDelegate.put(var1, var2);
      }

      public void putAll(Map<? extends K, ? extends V> var1) {
         this.filteredDelegate.putAll(var1);
      }

      public V remove(@NullableDecl Object var1) {
         return this.filteredDelegate.remove(var1);
      }

      public int size() {
         return this.filteredDelegate.size();
      }

      public NavigableMap<K, V> subMap(K var1, boolean var2, K var3, boolean var4) {
         return Maps.filterEntries(this.unfiltered.subMap(var1, var2, var3, var4), this.entryPredicate);
      }

      public NavigableMap<K, V> tailMap(K var1, boolean var2) {
         return Maps.filterEntries(this.unfiltered.tailMap(var1, var2), this.entryPredicate);
      }

      public Collection<V> values() {
         return new FilteredMapValues(this, this.unfiltered, this.entryPredicate);
      }
   }

   private static class FilteredEntrySortedMap<K, V> extends FilteredEntryMap<K, V> implements SortedMap<K, V> {
      FilteredEntrySortedMap(SortedMap<K, V> var1, Predicate<? super Map.Entry<K, V>> var2) {
         super(var1, var2);
      }

      public Comparator<? super K> comparator() {
         return this.sortedMap().comparator();
      }

      SortedSet<K> createKeySet() {
         return new SortedKeySet(this);
      }

      public K firstKey() {
         return this.keySet().iterator().next();
      }

      public SortedMap<K, V> headMap(K var1) {
         return new FilteredEntrySortedMap(this.sortedMap().headMap(var1), this.predicate);
      }

      public SortedSet<K> keySet() {
         return (SortedSet)super.keySet();
      }

      public K lastKey() {
         SortedMap var1 = this.sortedMap();

         while(true) {
            Object var2 = var1.lastKey();
            if (this.apply(var2, this.unfiltered.get(var2))) {
               return var2;
            }

            var1 = this.sortedMap().headMap(var2);
         }
      }

      SortedMap<K, V> sortedMap() {
         return (SortedMap)this.unfiltered;
      }

      public SortedMap<K, V> subMap(K var1, K var2) {
         return new FilteredEntrySortedMap(this.sortedMap().subMap(var1, var2), this.predicate);
      }

      public SortedMap<K, V> tailMap(K var1) {
         return new FilteredEntrySortedMap(this.sortedMap().tailMap(var1), this.predicate);
      }

      class SortedKeySet extends FilteredEntryMap<K, V>.KeySet implements SortedSet<K> {
         final FilteredEntrySortedMap this$0;

         SortedKeySet(FilteredEntrySortedMap var1) {
            super(var1);
            this.this$0 = var1;
         }

         public Comparator<? super K> comparator() {
            return this.this$0.sortedMap().comparator();
         }

         public K first() {
            return this.this$0.firstKey();
         }

         public SortedSet<K> headSet(K var1) {
            return (SortedSet)this.this$0.headMap(var1).keySet();
         }

         public K last() {
            return this.this$0.lastKey();
         }

         public SortedSet<K> subSet(K var1, K var2) {
            return (SortedSet)this.this$0.subMap(var1, var2).keySet();
         }

         public SortedSet<K> tailSet(K var1) {
            return (SortedSet)this.this$0.tailMap(var1).keySet();
         }
      }
   }

   private static class FilteredKeyMap<K, V> extends AbstractFilteredMap<K, V> {
      final Predicate<? super K> keyPredicate;

      FilteredKeyMap(Map<K, V> var1, Predicate<? super K> var2, Predicate<? super Map.Entry<K, V>> var3) {
         super(var1, var3);
         this.keyPredicate = var2;
      }

      public boolean containsKey(Object var1) {
         boolean var2;
         if (this.unfiltered.containsKey(var1) && this.keyPredicate.apply(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      protected Set<Map.Entry<K, V>> createEntrySet() {
         return Sets.filter(this.unfiltered.entrySet(), this.predicate);
      }

      Set<K> createKeySet() {
         return Sets.filter(this.unfiltered.keySet(), this.keyPredicate);
      }
   }

   private static final class FilteredMapValues<K, V> extends Values<K, V> {
      final Predicate<? super Map.Entry<K, V>> predicate;
      final Map<K, V> unfiltered;

      FilteredMapValues(Map<K, V> var1, Map<K, V> var2, Predicate<? super Map.Entry<K, V>> var3) {
         super(var1);
         this.unfiltered = var2;
         this.predicate = var3;
      }

      public boolean remove(Object var1) {
         Iterator var3 = this.unfiltered.entrySet().iterator();

         Map.Entry var2;
         do {
            if (!var3.hasNext()) {
               return false;
            }

            var2 = (Map.Entry)var3.next();
         } while(!this.predicate.apply(var2) || !Objects.equal(var2.getValue(), var1));

         var3.remove();
         return true;
      }

      public boolean removeAll(Collection<?> var1) {
         Iterator var3 = this.unfiltered.entrySet().iterator();
         boolean var2 = false;

         while(var3.hasNext()) {
            Map.Entry var4 = (Map.Entry)var3.next();
            if (this.predicate.apply(var4) && var1.contains(var4.getValue())) {
               var3.remove();
               var2 = true;
            }
         }

         return var2;
      }

      public boolean retainAll(Collection<?> var1) {
         Iterator var4 = this.unfiltered.entrySet().iterator();
         boolean var2 = false;

         while(var4.hasNext()) {
            Map.Entry var3 = (Map.Entry)var4.next();
            if (this.predicate.apply(var3) && !var1.contains(var3.getValue())) {
               var4.remove();
               var2 = true;
            }
         }

         return var2;
      }

      public Object[] toArray() {
         return Lists.newArrayList(this.iterator()).toArray();
      }

      public <T> T[] toArray(T[] var1) {
         return Lists.newArrayList(this.iterator()).toArray(var1);
      }
   }

   abstract static class IteratorBasedAbstractMap<K, V> extends AbstractMap<K, V> {
      public void clear() {
         Iterators.clear(this.entryIterator());
      }

      abstract Iterator<Map.Entry<K, V>> entryIterator();

      public Set<Map.Entry<K, V>> entrySet() {
         return new EntrySet<K, V>(this) {
            final IteratorBasedAbstractMap this$0;

            {
               this.this$0 = var1;
            }

            public Iterator<Map.Entry<K, V>> iterator() {
               return this.this$0.entryIterator();
            }

            Map<K, V> map() {
               return this.this$0;
            }
         };
      }

      public abstract int size();
   }

   static class KeySet<K, V> extends Sets.ImprovedAbstractSet<K> {
      final Map<K, V> map;

      KeySet(Map<K, V> var1) {
         this.map = (Map)Preconditions.checkNotNull(var1);
      }

      public void clear() {
         this.map().clear();
      }

      public boolean contains(Object var1) {
         return this.map().containsKey(var1);
      }

      public boolean isEmpty() {
         return this.map().isEmpty();
      }

      public Iterator<K> iterator() {
         return Maps.keyIterator(this.map().entrySet().iterator());
      }

      Map<K, V> map() {
         return this.map;
      }

      public boolean remove(Object var1) {
         if (this.contains(var1)) {
            this.map().remove(var1);
            return true;
         } else {
            return false;
         }
      }

      public int size() {
         return this.map().size();
      }
   }

   static class MapDifferenceImpl<K, V> implements MapDifference<K, V> {
      final Map<K, MapDifference.ValueDifference<V>> differences;
      final Map<K, V> onBoth;
      final Map<K, V> onlyOnLeft;
      final Map<K, V> onlyOnRight;

      MapDifferenceImpl(Map<K, V> var1, Map<K, V> var2, Map<K, V> var3, Map<K, MapDifference.ValueDifference<V>> var4) {
         this.onlyOnLeft = Maps.unmodifiableMap(var1);
         this.onlyOnRight = Maps.unmodifiableMap(var2);
         this.onBoth = Maps.unmodifiableMap(var3);
         this.differences = Maps.unmodifiableMap(var4);
      }

      public boolean areEqual() {
         boolean var1;
         if (this.onlyOnLeft.isEmpty() && this.onlyOnRight.isEmpty() && this.differences.isEmpty()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Map<K, MapDifference.ValueDifference<V>> entriesDiffering() {
         return this.differences;
      }

      public Map<K, V> entriesInCommon() {
         return this.onBoth;
      }

      public Map<K, V> entriesOnlyOnLeft() {
         return this.onlyOnLeft;
      }

      public Map<K, V> entriesOnlyOnRight() {
         return this.onlyOnRight;
      }

      public boolean equals(Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof MapDifference)) {
            return false;
         } else {
            MapDifference var3 = (MapDifference)var1;
            if (!this.entriesOnlyOnLeft().equals(var3.entriesOnlyOnLeft()) || !this.entriesOnlyOnRight().equals(var3.entriesOnlyOnRight()) || !this.entriesInCommon().equals(var3.entriesInCommon()) || !this.entriesDiffering().equals(var3.entriesDiffering())) {
               var2 = false;
            }

            return var2;
         }
      }

      public int hashCode() {
         return Objects.hashCode(new Object[]{this.entriesOnlyOnLeft(), this.entriesOnlyOnRight(), this.entriesInCommon(), this.entriesDiffering()});
      }

      public String toString() {
         if (this.areEqual()) {
            return "equal";
         } else {
            StringBuilder var1 = new StringBuilder("not equal");
            if (!this.onlyOnLeft.isEmpty()) {
               var1.append(": only on left=");
               var1.append(this.onlyOnLeft);
            }

            if (!this.onlyOnRight.isEmpty()) {
               var1.append(": only on right=");
               var1.append(this.onlyOnRight);
            }

            if (!this.differences.isEmpty()) {
               var1.append(": value differences=");
               var1.append(this.differences);
            }

            return var1.toString();
         }
      }
   }

   private static final class NavigableAsMapView<K, V> extends AbstractNavigableMap<K, V> {
      private final Function<? super K, V> function;
      private final NavigableSet<K> set;

      NavigableAsMapView(NavigableSet<K> var1, Function<? super K, V> var2) {
         this.set = (NavigableSet)Preconditions.checkNotNull(var1);
         this.function = (Function)Preconditions.checkNotNull(var2);
      }

      public void clear() {
         this.set.clear();
      }

      public Comparator<? super K> comparator() {
         return this.set.comparator();
      }

      Iterator<Map.Entry<K, V>> descendingEntryIterator() {
         return this.descendingMap().entrySet().iterator();
      }

      public NavigableMap<K, V> descendingMap() {
         return Maps.asMap(this.set.descendingSet(), this.function);
      }

      Iterator<Map.Entry<K, V>> entryIterator() {
         return Maps.asMapEntryIterator(this.set, this.function);
      }

      @NullableDecl
      public V get(@NullableDecl Object var1) {
         return Collections2.safeContains(this.set, var1) ? this.function.apply(var1) : null;
      }

      public NavigableMap<K, V> headMap(K var1, boolean var2) {
         return Maps.asMap(this.set.headSet(var1, var2), this.function);
      }

      public NavigableSet<K> navigableKeySet() {
         return Maps.removeOnlyNavigableSet(this.set);
      }

      public int size() {
         return this.set.size();
      }

      public NavigableMap<K, V> subMap(K var1, boolean var2, K var3, boolean var4) {
         return Maps.asMap(this.set.subSet(var1, var2, var3, var4), this.function);
      }

      public NavigableMap<K, V> tailMap(K var1, boolean var2) {
         return Maps.asMap(this.set.tailSet(var1, var2), this.function);
      }
   }

   static class NavigableKeySet<K, V> extends SortedKeySet<K, V> implements NavigableSet<K> {
      NavigableKeySet(NavigableMap<K, V> var1) {
         super(var1);
      }

      public K ceiling(K var1) {
         return this.map().ceilingKey(var1);
      }

      public Iterator<K> descendingIterator() {
         return this.descendingSet().iterator();
      }

      public NavigableSet<K> descendingSet() {
         return this.map().descendingKeySet();
      }

      public K floor(K var1) {
         return this.map().floorKey(var1);
      }

      public NavigableSet<K> headSet(K var1, boolean var2) {
         return this.map().headMap(var1, var2).navigableKeySet();
      }

      public SortedSet<K> headSet(K var1) {
         return this.headSet(var1, false);
      }

      public K higher(K var1) {
         return this.map().higherKey(var1);
      }

      public K lower(K var1) {
         return this.map().lowerKey(var1);
      }

      NavigableMap<K, V> map() {
         return (NavigableMap)this.map;
      }

      public K pollFirst() {
         return Maps.keyOrNull(this.map().pollFirstEntry());
      }

      public K pollLast() {
         return Maps.keyOrNull(this.map().pollLastEntry());
      }

      public NavigableSet<K> subSet(K var1, boolean var2, K var3, boolean var4) {
         return this.map().subMap(var1, var2, var3, var4).navigableKeySet();
      }

      public SortedSet<K> subSet(K var1, K var2) {
         return this.subSet(var1, true, var2, false);
      }

      public NavigableSet<K> tailSet(K var1, boolean var2) {
         return this.map().tailMap(var1, var2).navigableKeySet();
      }

      public SortedSet<K> tailSet(K var1) {
         return this.tailSet(var1, true);
      }
   }

   private static class SortedAsMapView<K, V> extends AsMapView<K, V> implements SortedMap<K, V> {
      SortedAsMapView(SortedSet<K> var1, Function<? super K, V> var2) {
         super(var1, var2);
      }

      SortedSet<K> backingSet() {
         return (SortedSet)super.backingSet();
      }

      public Comparator<? super K> comparator() {
         return this.backingSet().comparator();
      }

      public K firstKey() {
         return this.backingSet().first();
      }

      public SortedMap<K, V> headMap(K var1) {
         return Maps.asMap(this.backingSet().headSet(var1), this.function);
      }

      public Set<K> keySet() {
         return Maps.removeOnlySortedSet(this.backingSet());
      }

      public K lastKey() {
         return this.backingSet().last();
      }

      public SortedMap<K, V> subMap(K var1, K var2) {
         return Maps.asMap(this.backingSet().subSet(var1, var2), this.function);
      }

      public SortedMap<K, V> tailMap(K var1) {
         return Maps.asMap(this.backingSet().tailSet(var1), this.function);
      }
   }

   static class SortedKeySet<K, V> extends KeySet<K, V> implements SortedSet<K> {
      SortedKeySet(SortedMap<K, V> var1) {
         super(var1);
      }

      public Comparator<? super K> comparator() {
         return this.map().comparator();
      }

      public K first() {
         return this.map().firstKey();
      }

      public SortedSet<K> headSet(K var1) {
         return new SortedKeySet(this.map().headMap(var1));
      }

      public K last() {
         return this.map().lastKey();
      }

      SortedMap<K, V> map() {
         return (SortedMap)super.map();
      }

      public SortedSet<K> subSet(K var1, K var2) {
         return new SortedKeySet(this.map().subMap(var1, var2));
      }

      public SortedSet<K> tailSet(K var1) {
         return new SortedKeySet(this.map().tailMap(var1));
      }
   }

   static class SortedMapDifferenceImpl<K, V> extends MapDifferenceImpl<K, V> implements SortedMapDifference<K, V> {
      SortedMapDifferenceImpl(SortedMap<K, V> var1, SortedMap<K, V> var2, SortedMap<K, V> var3, SortedMap<K, MapDifference.ValueDifference<V>> var4) {
         super(var1, var2, var3, var4);
      }

      public SortedMap<K, MapDifference.ValueDifference<V>> entriesDiffering() {
         return (SortedMap)super.entriesDiffering();
      }

      public SortedMap<K, V> entriesInCommon() {
         return (SortedMap)super.entriesInCommon();
      }

      public SortedMap<K, V> entriesOnlyOnLeft() {
         return (SortedMap)super.entriesOnlyOnLeft();
      }

      public SortedMap<K, V> entriesOnlyOnRight() {
         return (SortedMap)super.entriesOnlyOnRight();
      }
   }

   static class TransformedEntriesMap<K, V1, V2> extends IteratorBasedAbstractMap<K, V2> {
      final Map<K, V1> fromMap;
      final EntryTransformer<? super K, ? super V1, V2> transformer;

      TransformedEntriesMap(Map<K, V1> var1, EntryTransformer<? super K, ? super V1, V2> var2) {
         this.fromMap = (Map)Preconditions.checkNotNull(var1);
         this.transformer = (EntryTransformer)Preconditions.checkNotNull(var2);
      }

      public void clear() {
         this.fromMap.clear();
      }

      public boolean containsKey(Object var1) {
         return this.fromMap.containsKey(var1);
      }

      Iterator<Map.Entry<K, V2>> entryIterator() {
         return Iterators.transform(this.fromMap.entrySet().iterator(), Maps.asEntryToEntryFunction(this.transformer));
      }

      public V2 get(Object var1) {
         Object var2 = this.fromMap.get(var1);
         if (var2 == null && !this.fromMap.containsKey(var1)) {
            var1 = null;
         } else {
            var1 = this.transformer.transformEntry(var1, var2);
         }

         return var1;
      }

      public Set<K> keySet() {
         return this.fromMap.keySet();
      }

      public V2 remove(Object var1) {
         if (this.fromMap.containsKey(var1)) {
            var1 = this.transformer.transformEntry(var1, this.fromMap.remove(var1));
         } else {
            var1 = null;
         }

         return var1;
      }

      public int size() {
         return this.fromMap.size();
      }

      public Collection<V2> values() {
         return new Values(this);
      }
   }

   private static class TransformedEntriesNavigableMap<K, V1, V2> extends TransformedEntriesSortedMap<K, V1, V2> implements NavigableMap<K, V2> {
      TransformedEntriesNavigableMap(NavigableMap<K, V1> var1, EntryTransformer<? super K, ? super V1, V2> var2) {
         super(var1, var2);
      }

      @NullableDecl
      private Map.Entry<K, V2> transformEntry(@NullableDecl Map.Entry<K, V1> var1) {
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = Maps.transformEntry(this.transformer, var1);
         }

         return var1;
      }

      public Map.Entry<K, V2> ceilingEntry(K var1) {
         return this.transformEntry(this.fromMap().ceilingEntry(var1));
      }

      public K ceilingKey(K var1) {
         return this.fromMap().ceilingKey(var1);
      }

      public NavigableSet<K> descendingKeySet() {
         return this.fromMap().descendingKeySet();
      }

      public NavigableMap<K, V2> descendingMap() {
         return Maps.transformEntries(this.fromMap().descendingMap(), this.transformer);
      }

      public Map.Entry<K, V2> firstEntry() {
         return this.transformEntry(this.fromMap().firstEntry());
      }

      public Map.Entry<K, V2> floorEntry(K var1) {
         return this.transformEntry(this.fromMap().floorEntry(var1));
      }

      public K floorKey(K var1) {
         return this.fromMap().floorKey(var1);
      }

      protected NavigableMap<K, V1> fromMap() {
         return (NavigableMap)super.fromMap();
      }

      public NavigableMap<K, V2> headMap(K var1) {
         return this.headMap(var1, false);
      }

      public NavigableMap<K, V2> headMap(K var1, boolean var2) {
         return Maps.transformEntries(this.fromMap().headMap(var1, var2), this.transformer);
      }

      public Map.Entry<K, V2> higherEntry(K var1) {
         return this.transformEntry(this.fromMap().higherEntry(var1));
      }

      public K higherKey(K var1) {
         return this.fromMap().higherKey(var1);
      }

      public Map.Entry<K, V2> lastEntry() {
         return this.transformEntry(this.fromMap().lastEntry());
      }

      public Map.Entry<K, V2> lowerEntry(K var1) {
         return this.transformEntry(this.fromMap().lowerEntry(var1));
      }

      public K lowerKey(K var1) {
         return this.fromMap().lowerKey(var1);
      }

      public NavigableSet<K> navigableKeySet() {
         return this.fromMap().navigableKeySet();
      }

      public Map.Entry<K, V2> pollFirstEntry() {
         return this.transformEntry(this.fromMap().pollFirstEntry());
      }

      public Map.Entry<K, V2> pollLastEntry() {
         return this.transformEntry(this.fromMap().pollLastEntry());
      }

      public NavigableMap<K, V2> subMap(K var1, K var2) {
         return this.subMap(var1, true, var2, false);
      }

      public NavigableMap<K, V2> subMap(K var1, boolean var2, K var3, boolean var4) {
         return Maps.transformEntries(this.fromMap().subMap(var1, var2, var3, var4), this.transformer);
      }

      public NavigableMap<K, V2> tailMap(K var1) {
         return this.tailMap(var1, true);
      }

      public NavigableMap<K, V2> tailMap(K var1, boolean var2) {
         return Maps.transformEntries(this.fromMap().tailMap(var1, var2), this.transformer);
      }
   }

   static class TransformedEntriesSortedMap<K, V1, V2> extends TransformedEntriesMap<K, V1, V2> implements SortedMap<K, V2> {
      TransformedEntriesSortedMap(SortedMap<K, V1> var1, EntryTransformer<? super K, ? super V1, V2> var2) {
         super(var1, var2);
      }

      public Comparator<? super K> comparator() {
         return this.fromMap().comparator();
      }

      public K firstKey() {
         return this.fromMap().firstKey();
      }

      protected SortedMap<K, V1> fromMap() {
         return (SortedMap)this.fromMap;
      }

      public SortedMap<K, V2> headMap(K var1) {
         return Maps.transformEntries(this.fromMap().headMap(var1), this.transformer);
      }

      public K lastKey() {
         return this.fromMap().lastKey();
      }

      public SortedMap<K, V2> subMap(K var1, K var2) {
         return Maps.transformEntries(this.fromMap().subMap(var1, var2), this.transformer);
      }

      public SortedMap<K, V2> tailMap(K var1) {
         return Maps.transformEntries(this.fromMap().tailMap(var1), this.transformer);
      }
   }

   private static class UnmodifiableBiMap<K, V> extends ForwardingMap<K, V> implements BiMap<K, V>, Serializable {
      private static final long serialVersionUID = 0L;
      final BiMap<? extends K, ? extends V> delegate;
      @MonotonicNonNullDecl
      BiMap<V, K> inverse;
      final Map<K, V> unmodifiableMap;
      @MonotonicNonNullDecl
      transient Set<V> values;

      UnmodifiableBiMap(BiMap<? extends K, ? extends V> var1, @NullableDecl BiMap<V, K> var2) {
         this.unmodifiableMap = Collections.unmodifiableMap(var1);
         this.delegate = var1;
         this.inverse = var2;
      }

      protected Map<K, V> delegate() {
         return this.unmodifiableMap;
      }

      public V forcePut(K var1, V var2) {
         throw new UnsupportedOperationException();
      }

      public BiMap<V, K> inverse() {
         BiMap var2 = this.inverse;
         Object var1 = var2;
         if (var2 == null) {
            var1 = new UnmodifiableBiMap(this.delegate.inverse(), this);
            this.inverse = (BiMap)var1;
         }

         return (BiMap)var1;
      }

      public Set<V> values() {
         Set var2 = this.values;
         Set var1 = var2;
         if (var2 == null) {
            var1 = Collections.unmodifiableSet(this.delegate.values());
            this.values = var1;
         }

         return var1;
      }
   }

   static class UnmodifiableEntries<K, V> extends ForwardingCollection<Map.Entry<K, V>> {
      private final Collection<Map.Entry<K, V>> entries;

      UnmodifiableEntries(Collection<Map.Entry<K, V>> var1) {
         this.entries = var1;
      }

      protected Collection<Map.Entry<K, V>> delegate() {
         return this.entries;
      }

      public Iterator<Map.Entry<K, V>> iterator() {
         return Maps.unmodifiableEntryIterator(this.entries.iterator());
      }

      public Object[] toArray() {
         return this.standardToArray();
      }

      public <T> T[] toArray(T[] var1) {
         return this.standardToArray(var1);
      }
   }

   static class UnmodifiableEntrySet<K, V> extends UnmodifiableEntries<K, V> implements Set<Map.Entry<K, V>> {
      UnmodifiableEntrySet(Set<Map.Entry<K, V>> var1) {
         super(var1);
      }

      public boolean equals(@NullableDecl Object var1) {
         return Sets.equalsImpl(this, var1);
      }

      public int hashCode() {
         return Sets.hashCodeImpl(this);
      }
   }

   static class UnmodifiableNavigableMap<K, V> extends ForwardingSortedMap<K, V> implements NavigableMap<K, V>, Serializable {
      private final NavigableMap<K, ? extends V> delegate;
      @MonotonicNonNullDecl
      private transient UnmodifiableNavigableMap<K, V> descendingMap;

      UnmodifiableNavigableMap(NavigableMap<K, ? extends V> var1) {
         this.delegate = var1;
      }

      UnmodifiableNavigableMap(NavigableMap<K, ? extends V> var1, UnmodifiableNavigableMap<K, V> var2) {
         this.delegate = var1;
         this.descendingMap = var2;
      }

      public Map.Entry<K, V> ceilingEntry(K var1) {
         return Maps.unmodifiableOrNull(this.delegate.ceilingEntry(var1));
      }

      public K ceilingKey(K var1) {
         return this.delegate.ceilingKey(var1);
      }

      protected SortedMap<K, V> delegate() {
         return Collections.unmodifiableSortedMap(this.delegate);
      }

      public NavigableSet<K> descendingKeySet() {
         return Sets.unmodifiableNavigableSet(this.delegate.descendingKeySet());
      }

      public NavigableMap<K, V> descendingMap() {
         UnmodifiableNavigableMap var2 = this.descendingMap;
         UnmodifiableNavigableMap var1 = var2;
         if (var2 == null) {
            var1 = new UnmodifiableNavigableMap(this.delegate.descendingMap(), this);
            this.descendingMap = var1;
         }

         return var1;
      }

      public Map.Entry<K, V> firstEntry() {
         return Maps.unmodifiableOrNull(this.delegate.firstEntry());
      }

      public Map.Entry<K, V> floorEntry(K var1) {
         return Maps.unmodifiableOrNull(this.delegate.floorEntry(var1));
      }

      public K floorKey(K var1) {
         return this.delegate.floorKey(var1);
      }

      public NavigableMap<K, V> headMap(K var1, boolean var2) {
         return Maps.unmodifiableNavigableMap(this.delegate.headMap(var1, var2));
      }

      public SortedMap<K, V> headMap(K var1) {
         return this.headMap(var1, false);
      }

      public Map.Entry<K, V> higherEntry(K var1) {
         return Maps.unmodifiableOrNull(this.delegate.higherEntry(var1));
      }

      public K higherKey(K var1) {
         return this.delegate.higherKey(var1);
      }

      public Set<K> keySet() {
         return this.navigableKeySet();
      }

      public Map.Entry<K, V> lastEntry() {
         return Maps.unmodifiableOrNull(this.delegate.lastEntry());
      }

      public Map.Entry<K, V> lowerEntry(K var1) {
         return Maps.unmodifiableOrNull(this.delegate.lowerEntry(var1));
      }

      public K lowerKey(K var1) {
         return this.delegate.lowerKey(var1);
      }

      public NavigableSet<K> navigableKeySet() {
         return Sets.unmodifiableNavigableSet(this.delegate.navigableKeySet());
      }

      public final Map.Entry<K, V> pollFirstEntry() {
         throw new UnsupportedOperationException();
      }

      public final Map.Entry<K, V> pollLastEntry() {
         throw new UnsupportedOperationException();
      }

      public NavigableMap<K, V> subMap(K var1, boolean var2, K var3, boolean var4) {
         return Maps.unmodifiableNavigableMap(this.delegate.subMap(var1, var2, var3, var4));
      }

      public SortedMap<K, V> subMap(K var1, K var2) {
         return this.subMap(var1, true, var2, false);
      }

      public NavigableMap<K, V> tailMap(K var1, boolean var2) {
         return Maps.unmodifiableNavigableMap(this.delegate.tailMap(var1, var2));
      }

      public SortedMap<K, V> tailMap(K var1) {
         return this.tailMap(var1, true);
      }
   }

   static class ValueDifferenceImpl<V> implements MapDifference.ValueDifference<V> {
      @NullableDecl
      private final V left;
      @NullableDecl
      private final V right;

      private ValueDifferenceImpl(@NullableDecl V var1, @NullableDecl V var2) {
         this.left = var1;
         this.right = var2;
      }

      static <V> MapDifference.ValueDifference<V> create(@NullableDecl V var0, @NullableDecl V var1) {
         return new ValueDifferenceImpl(var0, var1);
      }

      public boolean equals(@NullableDecl Object var1) {
         boolean var4 = var1 instanceof MapDifference.ValueDifference;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            MapDifference.ValueDifference var5 = (MapDifference.ValueDifference)var1;
            var2 = var3;
            if (Objects.equal(this.left, var5.leftValue())) {
               var2 = var3;
               if (Objects.equal(this.right, var5.rightValue())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      public int hashCode() {
         return Objects.hashCode(new Object[]{this.left, this.right});
      }

      public V leftValue() {
         return this.left;
      }

      public V rightValue() {
         return this.right;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("(");
         var1.append(this.left);
         var1.append(", ");
         var1.append(this.right);
         var1.append(")");
         return var1.toString();
      }
   }

   static class Values<K, V> extends AbstractCollection<V> {
      final Map<K, V> map;

      Values(Map<K, V> var1) {
         this.map = (Map)Preconditions.checkNotNull(var1);
      }

      public void clear() {
         this.map().clear();
      }

      public boolean contains(@NullableDecl Object var1) {
         return this.map().containsValue(var1);
      }

      public boolean isEmpty() {
         return this.map().isEmpty();
      }

      public Iterator<V> iterator() {
         return Maps.valueIterator(this.map().entrySet().iterator());
      }

      final Map<K, V> map() {
         return this.map;
      }

      public boolean remove(Object var1) {
         try {
            boolean var2 = super.remove(var1);
            return var2;
         } catch (UnsupportedOperationException var5) {
            Iterator var3 = this.map().entrySet().iterator();

            Map.Entry var4;
            do {
               if (!var3.hasNext()) {
                  return false;
               }

               var4 = (Map.Entry)var3.next();
            } while(!Objects.equal(var1, var4.getValue()));

            this.map().remove(var4.getKey());
            return true;
         }
      }

      public boolean removeAll(Collection<?> var1) {
         try {
            boolean var2 = super.removeAll((Collection)Preconditions.checkNotNull(var1));
            return var2;
         } catch (UnsupportedOperationException var6) {
            HashSet var3 = Sets.newHashSet();
            Iterator var4 = this.map().entrySet().iterator();

            while(var4.hasNext()) {
               Map.Entry var5 = (Map.Entry)var4.next();
               if (var1.contains(var5.getValue())) {
                  var3.add(var5.getKey());
               }
            }

            return this.map().keySet().removeAll(var3);
         }
      }

      public boolean retainAll(Collection<?> var1) {
         try {
            boolean var2 = super.retainAll((Collection)Preconditions.checkNotNull(var1));
            return var2;
         } catch (UnsupportedOperationException var6) {
            HashSet var5 = Sets.newHashSet();
            Iterator var3 = this.map().entrySet().iterator();

            while(var3.hasNext()) {
               Map.Entry var4 = (Map.Entry)var3.next();
               if (var1.contains(var4.getValue())) {
                  var5.add(var4.getKey());
               }
            }

            return this.map().keySet().retainAll(var5);
         }
      }

      public int size() {
         return this.map().size();
      }
   }

   abstract static class ViewCachingAbstractMap<K, V> extends AbstractMap<K, V> {
      @MonotonicNonNullDecl
      private transient Set<Map.Entry<K, V>> entrySet;
      @MonotonicNonNullDecl
      private transient Set<K> keySet;
      @MonotonicNonNullDecl
      private transient Collection<V> values;

      abstract Set<Map.Entry<K, V>> createEntrySet();

      Set<K> createKeySet() {
         return new KeySet(this);
      }

      Collection<V> createValues() {
         return new Values(this);
      }

      public Set<Map.Entry<K, V>> entrySet() {
         Set var2 = this.entrySet;
         Set var1 = var2;
         if (var2 == null) {
            var1 = this.createEntrySet();
            this.entrySet = var1;
         }

         return var1;
      }

      public Set<K> keySet() {
         Set var2 = this.keySet;
         Set var1 = var2;
         if (var2 == null) {
            var1 = this.createKeySet();
            this.keySet = var1;
         }

         return var1;
      }

      public Collection<V> values() {
         Collection var2 = this.values;
         Collection var1 = var2;
         if (var2 == null) {
            var1 = this.createValues();
            this.values = var1;
         }

         return var1;
      }
   }
}
