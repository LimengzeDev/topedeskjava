package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

final class Synchronized {
   private Synchronized() {
   }

   // $FF: synthetic method
   static SortedSet access$100(SortedSet var0, Object var1) {
      return sortedSet(var0, var1);
   }

   // $FF: synthetic method
   static List access$200(List var0, Object var1) {
      return list(var0, var1);
   }

   // $FF: synthetic method
   static Map.Entry access$700(Map.Entry var0, Object var1) {
      return nullableSynchronizedEntry(var0, var1);
   }

   static <K, V> BiMap<K, V> biMap(BiMap<K, V> var0, @NullableDecl Object var1) {
      return (BiMap)(!(var0 instanceof SynchronizedBiMap) && !(var0 instanceof ImmutableBiMap) ? new SynchronizedBiMap(var0, var1, (BiMap)null) : var0);
   }

   private static <E> Collection<E> collection(Collection<E> var0, @NullableDecl Object var1) {
      return new SynchronizedCollection(var0, var1);
   }

   static <E> Deque<E> deque(Deque<E> var0, @NullableDecl Object var1) {
      return new SynchronizedDeque(var0, var1);
   }

   private static <E> List<E> list(List<E> var0, @NullableDecl Object var1) {
      Object var2;
      if (var0 instanceof RandomAccess) {
         var2 = new SynchronizedRandomAccessList(var0, var1);
      } else {
         var2 = new SynchronizedList(var0, var1);
      }

      return (List)var2;
   }

   static <K, V> ListMultimap<K, V> listMultimap(ListMultimap<K, V> var0, @NullableDecl Object var1) {
      return (ListMultimap)(!(var0 instanceof SynchronizedListMultimap) && !(var0 instanceof BaseImmutableMultimap) ? new SynchronizedListMultimap(var0, var1) : var0);
   }

   static <K, V> Map<K, V> map(Map<K, V> var0, @NullableDecl Object var1) {
      return new SynchronizedMap(var0, var1);
   }

   static <K, V> Multimap<K, V> multimap(Multimap<K, V> var0, @NullableDecl Object var1) {
      return (Multimap)(!(var0 instanceof SynchronizedMultimap) && !(var0 instanceof BaseImmutableMultimap) ? new SynchronizedMultimap(var0, var1) : var0);
   }

   static <E> Multiset<E> multiset(Multiset<E> var0, @NullableDecl Object var1) {
      return (Multiset)(!(var0 instanceof SynchronizedMultiset) && !(var0 instanceof ImmutableMultiset) ? new SynchronizedMultiset(var0, var1) : var0);
   }

   static <K, V> NavigableMap<K, V> navigableMap(NavigableMap<K, V> var0) {
      return navigableMap(var0, (Object)null);
   }

   static <K, V> NavigableMap<K, V> navigableMap(NavigableMap<K, V> var0, @NullableDecl Object var1) {
      return new SynchronizedNavigableMap(var0, var1);
   }

   static <E> NavigableSet<E> navigableSet(NavigableSet<E> var0) {
      return navigableSet(var0, (Object)null);
   }

   static <E> NavigableSet<E> navigableSet(NavigableSet<E> var0, @NullableDecl Object var1) {
      return new SynchronizedNavigableSet(var0, var1);
   }

   private static <K, V> Map.Entry<K, V> nullableSynchronizedEntry(@NullableDecl Map.Entry<K, V> var0, @NullableDecl Object var1) {
      return var0 == null ? null : new SynchronizedEntry(var0, var1);
   }

   static <E> Queue<E> queue(Queue<E> var0, @NullableDecl Object var1) {
      if (!(var0 instanceof SynchronizedQueue)) {
         var0 = new SynchronizedQueue((Queue)var0, var1);
      }

      return (Queue)var0;
   }

   static <E> Set<E> set(Set<E> var0, @NullableDecl Object var1) {
      return new SynchronizedSet(var0, var1);
   }

   static <K, V> SetMultimap<K, V> setMultimap(SetMultimap<K, V> var0, @NullableDecl Object var1) {
      return (SetMultimap)(!(var0 instanceof SynchronizedSetMultimap) && !(var0 instanceof BaseImmutableMultimap) ? new SynchronizedSetMultimap(var0, var1) : var0);
   }

   static <K, V> SortedMap<K, V> sortedMap(SortedMap<K, V> var0, @NullableDecl Object var1) {
      return new SynchronizedSortedMap(var0, var1);
   }

   private static <E> SortedSet<E> sortedSet(SortedSet<E> var0, @NullableDecl Object var1) {
      return new SynchronizedSortedSet(var0, var1);
   }

   static <K, V> SortedSetMultimap<K, V> sortedSetMultimap(SortedSetMultimap<K, V> var0, @NullableDecl Object var1) {
      return (SortedSetMultimap)(var0 instanceof SynchronizedSortedSetMultimap ? var0 : new SynchronizedSortedSetMultimap(var0, var1));
   }

   static <R, C, V> Table<R, C, V> table(Table<R, C, V> var0, Object var1) {
      return new SynchronizedTable(var0, var1);
   }

   private static <E> Collection<E> typePreservingCollection(Collection<E> var0, @NullableDecl Object var1) {
      if (var0 instanceof SortedSet) {
         return sortedSet((SortedSet)var0, var1);
      } else if (var0 instanceof Set) {
         return set((Set)var0, var1);
      } else {
         return (Collection)(var0 instanceof List ? list((List)var0, var1) : collection(var0, var1));
      }
   }

   private static <E> Set<E> typePreservingSet(Set<E> var0, @NullableDecl Object var1) {
      return (Set)(var0 instanceof SortedSet ? sortedSet((SortedSet)var0, var1) : set(var0, var1));
   }

   private static class SynchronizedAsMap<K, V> extends SynchronizedMap<K, Collection<V>> {
      private static final long serialVersionUID = 0L;
      @MonotonicNonNullDecl
      transient Set<Map.Entry<K, Collection<V>>> asMapEntrySet;
      @MonotonicNonNullDecl
      transient Collection<Collection<V>> asMapValues;

      SynchronizedAsMap(Map<K, Collection<V>> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      public boolean containsValue(Object var1) {
         return this.values().contains(var1);
      }

      public Set<Map.Entry<K, Collection<V>>> entrySet() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.asMapEntrySet == null) {
                  SynchronizedAsMapEntries var2 = new SynchronizedAsMapEntries(this.delegate().entrySet(), this.mutex);
                  this.asMapEntrySet = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Set var16 = this.asMapEntrySet;
               return var16;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public Collection<V> get(Object var1) {
         Object var2 = this.mutex;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label181: {
            Collection var23;
            try {
               var23 = (Collection)super.get(var1);
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label181;
            }

            if (var23 == null) {
               var23 = null;
            } else {
               try {
                  var23 = Synchronized.typePreservingCollection(var23, this.mutex);
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label181;
               }
            }

            label170:
            try {
               return var23;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label170;
            }
         }

         while(true) {
            Throwable var24 = var10000;

            try {
               throw var24;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      }

      public Collection<Collection<V>> values() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.asMapValues == null) {
                  SynchronizedAsMapValues var2 = new SynchronizedAsMapValues(this.delegate().values(), this.mutex);
                  this.asMapValues = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Collection var16 = this.asMapValues;
               return var16;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }
   }

   private static class SynchronizedAsMapEntries<K, V> extends SynchronizedSet<Map.Entry<K, Collection<V>>> {
      private static final long serialVersionUID = 0L;

      SynchronizedAsMapEntries(Set<Map.Entry<K, Collection<V>>> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      public boolean contains(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean containsAll(Collection<?> param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean equals(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public Iterator<Map.Entry<K, Collection<V>>> iterator() {
         return new TransformedIterator<Map.Entry<K, Collection<V>>, Map.Entry<K, Collection<V>>>(this, super.iterator()) {
            final SynchronizedAsMapEntries this$0;

            {
               this.this$0 = var1;
            }

            Map.Entry<K, Collection<V>> transform(Map.Entry<K, Collection<V>> var1) {
               return new ForwardingMapEntry<K, Collection<V>>(this, var1) {
                  final <undefinedtype> this$1;
                  final Map.Entry val$entry;

                  {
                     this.this$1 = var1;
                     this.val$entry = var2;
                  }

                  protected Map.Entry<K, Collection<V>> delegate() {
                     return this.val$entry;
                  }

                  public Collection<V> getValue() {
                     return Synchronized.typePreservingCollection((Collection)this.val$entry.getValue(), this.this$1.this$0.mutex);
                  }
               };
            }
         };
      }

      public boolean remove(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean removeAll(Collection<?> param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean retainAll(Collection<?> param1) {
         // $FF: Couldn't be decompiled
      }

      public Object[] toArray() {
         // $FF: Couldn't be decompiled
      }

      public <T> T[] toArray(T[] param1) {
         // $FF: Couldn't be decompiled
      }
   }

   private static class SynchronizedAsMapValues<V> extends SynchronizedCollection<Collection<V>> {
      private static final long serialVersionUID = 0L;

      SynchronizedAsMapValues(Collection<Collection<V>> var1, @NullableDecl Object var2) {
         super(var1, var2, null);
      }

      public Iterator<Collection<V>> iterator() {
         return new TransformedIterator<Collection<V>, Collection<V>>(this, super.iterator()) {
            final SynchronizedAsMapValues this$0;

            {
               this.this$0 = var1;
            }

            Collection<V> transform(Collection<V> var1) {
               return Synchronized.typePreservingCollection(var1, this.this$0.mutex);
            }
         };
      }
   }

   static class SynchronizedBiMap<K, V> extends SynchronizedMap<K, V> implements BiMap<K, V>, Serializable {
      private static final long serialVersionUID = 0L;
      @MonotonicNonNullDecl
      private transient BiMap<V, K> inverse;
      @MonotonicNonNullDecl
      private transient Set<V> valueSet;

      private SynchronizedBiMap(BiMap<K, V> var1, @NullableDecl Object var2, @NullableDecl BiMap<V, K> var3) {
         super(var1, var2);
         this.inverse = var3;
      }

      // $FF: synthetic method
      SynchronizedBiMap(BiMap var1, Object var2, BiMap var3, Object var4) {
         this(var1, var2, var3);
      }

      BiMap<K, V> delegate() {
         return (BiMap)super.delegate();
      }

      public V forcePut(K param1, V param2) {
         // $FF: Couldn't be decompiled
      }

      public BiMap<V, K> inverse() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.inverse == null) {
                  SynchronizedBiMap var2 = new SynchronizedBiMap(this.delegate().inverse(), this.mutex, this);
                  this.inverse = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               BiMap var16 = this.inverse;
               return var16;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public Set<V> values() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.valueSet == null) {
                  this.valueSet = Synchronized.set(this.delegate().values(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Set var15 = this.valueSet;
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }
   }

   static class SynchronizedCollection<E> extends SynchronizedObject implements Collection<E> {
      private static final long serialVersionUID = 0L;

      private SynchronizedCollection(Collection<E> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      // $FF: synthetic method
      SynchronizedCollection(Collection var1, Object var2, Object var3) {
         this(var1, var2);
      }

      public boolean add(E param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean addAll(Collection<? extends E> param1) {
         // $FF: Couldn't be decompiled
      }

      public void clear() {
         // $FF: Couldn't be decompiled
      }

      public boolean contains(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean containsAll(Collection<?> param1) {
         // $FF: Couldn't be decompiled
      }

      Collection<E> delegate() {
         return (Collection)super.delegate();
      }

      public boolean isEmpty() {
         // $FF: Couldn't be decompiled
      }

      public Iterator<E> iterator() {
         return this.delegate().iterator();
      }

      public boolean remove(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean removeAll(Collection<?> param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean retainAll(Collection<?> param1) {
         // $FF: Couldn't be decompiled
      }

      public int size() {
         // $FF: Couldn't be decompiled
      }

      public Object[] toArray() {
         // $FF: Couldn't be decompiled
      }

      public <T> T[] toArray(T[] param1) {
         // $FF: Couldn't be decompiled
      }
   }

   private static final class SynchronizedDeque<E> extends SynchronizedQueue<E> implements Deque<E> {
      private static final long serialVersionUID = 0L;

      SynchronizedDeque(Deque<E> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      public void addFirst(E param1) {
         // $FF: Couldn't be decompiled
      }

      public void addLast(E param1) {
         // $FF: Couldn't be decompiled
      }

      Deque<E> delegate() {
         return (Deque)super.delegate();
      }

      public Iterator<E> descendingIterator() {
         // $FF: Couldn't be decompiled
      }

      public E getFirst() {
         // $FF: Couldn't be decompiled
      }

      public E getLast() {
         // $FF: Couldn't be decompiled
      }

      public boolean offerFirst(E param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean offerLast(E param1) {
         // $FF: Couldn't be decompiled
      }

      public E peekFirst() {
         // $FF: Couldn't be decompiled
      }

      public E peekLast() {
         // $FF: Couldn't be decompiled
      }

      public E pollFirst() {
         // $FF: Couldn't be decompiled
      }

      public E pollLast() {
         // $FF: Couldn't be decompiled
      }

      public E pop() {
         // $FF: Couldn't be decompiled
      }

      public void push(E param1) {
         // $FF: Couldn't be decompiled
      }

      public E removeFirst() {
         // $FF: Couldn't be decompiled
      }

      public boolean removeFirstOccurrence(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public E removeLast() {
         // $FF: Couldn't be decompiled
      }

      public boolean removeLastOccurrence(Object param1) {
         // $FF: Couldn't be decompiled
      }
   }

   private static class SynchronizedEntry<K, V> extends SynchronizedObject implements Map.Entry<K, V> {
      private static final long serialVersionUID = 0L;

      SynchronizedEntry(Map.Entry<K, V> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      Map.Entry<K, V> delegate() {
         return (Map.Entry)super.delegate();
      }

      public boolean equals(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public K getKey() {
         // $FF: Couldn't be decompiled
      }

      public V getValue() {
         // $FF: Couldn't be decompiled
      }

      public int hashCode() {
         // $FF: Couldn't be decompiled
      }

      public V setValue(V param1) {
         // $FF: Couldn't be decompiled
      }
   }

   private static class SynchronizedList<E> extends SynchronizedCollection<E> implements List<E> {
      private static final long serialVersionUID = 0L;

      SynchronizedList(List<E> var1, @NullableDecl Object var2) {
         super(var1, var2, null);
      }

      public void add(int param1, E param2) {
         // $FF: Couldn't be decompiled
      }

      public boolean addAll(int param1, Collection<? extends E> param2) {
         // $FF: Couldn't be decompiled
      }

      List<E> delegate() {
         return (List)super.delegate();
      }

      public boolean equals(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public E get(int param1) {
         // $FF: Couldn't be decompiled
      }

      public int hashCode() {
         // $FF: Couldn't be decompiled
      }

      public int indexOf(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public int lastIndexOf(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public ListIterator<E> listIterator() {
         return this.delegate().listIterator();
      }

      public ListIterator<E> listIterator(int var1) {
         return this.delegate().listIterator(var1);
      }

      public E remove(int param1) {
         // $FF: Couldn't be decompiled
      }

      public E set(int param1, E param2) {
         // $FF: Couldn't be decompiled
      }

      public List<E> subList(int param1, int param2) {
         // $FF: Couldn't be decompiled
      }
   }

   private static class SynchronizedListMultimap<K, V> extends SynchronizedMultimap<K, V> implements ListMultimap<K, V> {
      private static final long serialVersionUID = 0L;

      SynchronizedListMultimap(ListMultimap<K, V> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      ListMultimap<K, V> delegate() {
         return (ListMultimap)super.delegate();
      }

      public List<V> get(K param1) {
         // $FF: Couldn't be decompiled
      }

      public List<V> removeAll(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public List<V> replaceValues(K param1, Iterable<? extends V> param2) {
         // $FF: Couldn't be decompiled
      }
   }

   private static class SynchronizedMap<K, V> extends SynchronizedObject implements Map<K, V> {
      private static final long serialVersionUID = 0L;
      @MonotonicNonNullDecl
      transient Set<Map.Entry<K, V>> entrySet;
      @MonotonicNonNullDecl
      transient Set<K> keySet;
      @MonotonicNonNullDecl
      transient Collection<V> values;

      SynchronizedMap(Map<K, V> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      public void clear() {
         // $FF: Couldn't be decompiled
      }

      public boolean containsKey(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean containsValue(Object param1) {
         // $FF: Couldn't be decompiled
      }

      Map<K, V> delegate() {
         return (Map)super.delegate();
      }

      public Set<Map.Entry<K, V>> entrySet() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.entrySet == null) {
                  this.entrySet = Synchronized.set(this.delegate().entrySet(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Set var15 = this.entrySet;
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public boolean equals(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public V get(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public int hashCode() {
         // $FF: Couldn't be decompiled
      }

      public boolean isEmpty() {
         // $FF: Couldn't be decompiled
      }

      public Set<K> keySet() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.keySet == null) {
                  this.keySet = Synchronized.set(this.delegate().keySet(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Set var15 = this.keySet;
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public V put(K param1, V param2) {
         // $FF: Couldn't be decompiled
      }

      public void putAll(Map<? extends K, ? extends V> param1) {
         // $FF: Couldn't be decompiled
      }

      public V remove(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public int size() {
         // $FF: Couldn't be decompiled
      }

      public Collection<V> values() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.values == null) {
                  this.values = Synchronized.collection(this.delegate().values(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Collection var15 = this.values;
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }
   }

   private static class SynchronizedMultimap<K, V> extends SynchronizedObject implements Multimap<K, V> {
      private static final long serialVersionUID = 0L;
      @MonotonicNonNullDecl
      transient Map<K, Collection<V>> asMap;
      @MonotonicNonNullDecl
      transient Collection<Map.Entry<K, V>> entries;
      @MonotonicNonNullDecl
      transient Set<K> keySet;
      @MonotonicNonNullDecl
      transient Multiset<K> keys;
      @MonotonicNonNullDecl
      transient Collection<V> valuesCollection;

      SynchronizedMultimap(Multimap<K, V> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      public Map<K, Collection<V>> asMap() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.asMap == null) {
                  SynchronizedAsMap var2 = new SynchronizedAsMap(this.delegate().asMap(), this.mutex);
                  this.asMap = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Map var16 = this.asMap;
               return var16;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public void clear() {
         // $FF: Couldn't be decompiled
      }

      public boolean containsEntry(Object param1, Object param2) {
         // $FF: Couldn't be decompiled
      }

      public boolean containsKey(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean containsValue(Object param1) {
         // $FF: Couldn't be decompiled
      }

      Multimap<K, V> delegate() {
         return (Multimap)super.delegate();
      }

      public Collection<Map.Entry<K, V>> entries() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.entries == null) {
                  this.entries = Synchronized.typePreservingCollection(this.delegate().entries(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Collection var15 = this.entries;
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public boolean equals(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public Collection<V> get(K param1) {
         // $FF: Couldn't be decompiled
      }

      public int hashCode() {
         // $FF: Couldn't be decompiled
      }

      public boolean isEmpty() {
         // $FF: Couldn't be decompiled
      }

      public Set<K> keySet() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.keySet == null) {
                  this.keySet = Synchronized.typePreservingSet(this.delegate().keySet(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Set var15 = this.keySet;
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public Multiset<K> keys() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.keys == null) {
                  this.keys = Synchronized.multiset(this.delegate().keys(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Multiset var15 = this.keys;
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public boolean put(K param1, V param2) {
         // $FF: Couldn't be decompiled
      }

      public boolean putAll(Multimap<? extends K, ? extends V> param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean putAll(K param1, Iterable<? extends V> param2) {
         // $FF: Couldn't be decompiled
      }

      public boolean remove(Object param1, Object param2) {
         // $FF: Couldn't be decompiled
      }

      public Collection<V> removeAll(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public Collection<V> replaceValues(K param1, Iterable<? extends V> param2) {
         // $FF: Couldn't be decompiled
      }

      public int size() {
         // $FF: Couldn't be decompiled
      }

      public Collection<V> values() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.valuesCollection == null) {
                  this.valuesCollection = Synchronized.collection(this.delegate().values(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Collection var15 = this.valuesCollection;
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }
   }

   private static class SynchronizedMultiset<E> extends SynchronizedCollection<E> implements Multiset<E> {
      private static final long serialVersionUID = 0L;
      @MonotonicNonNullDecl
      transient Set<E> elementSet;
      @MonotonicNonNullDecl
      transient Set<Multiset.Entry<E>> entrySet;

      SynchronizedMultiset(Multiset<E> var1, @NullableDecl Object var2) {
         super(var1, var2, null);
      }

      public int add(E param1, int param2) {
         // $FF: Couldn't be decompiled
      }

      public int count(Object param1) {
         // $FF: Couldn't be decompiled
      }

      Multiset<E> delegate() {
         return (Multiset)super.delegate();
      }

      public Set<E> elementSet() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.elementSet == null) {
                  this.elementSet = Synchronized.typePreservingSet(this.delegate().elementSet(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Set var15 = this.elementSet;
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public Set<Multiset.Entry<E>> entrySet() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.entrySet == null) {
                  this.entrySet = Synchronized.typePreservingSet(this.delegate().entrySet(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Set var15 = this.entrySet;
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public boolean equals(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public int hashCode() {
         // $FF: Couldn't be decompiled
      }

      public int remove(Object param1, int param2) {
         // $FF: Couldn't be decompiled
      }

      public int setCount(E param1, int param2) {
         // $FF: Couldn't be decompiled
      }

      public boolean setCount(E param1, int param2, int param3) {
         // $FF: Couldn't be decompiled
      }
   }

   static class SynchronizedNavigableMap<K, V> extends SynchronizedSortedMap<K, V> implements NavigableMap<K, V> {
      private static final long serialVersionUID = 0L;
      @MonotonicNonNullDecl
      transient NavigableSet<K> descendingKeySet;
      @MonotonicNonNullDecl
      transient NavigableMap<K, V> descendingMap;
      @MonotonicNonNullDecl
      transient NavigableSet<K> navigableKeySet;

      SynchronizedNavigableMap(NavigableMap<K, V> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      public Map.Entry<K, V> ceilingEntry(K param1) {
         // $FF: Couldn't be decompiled
      }

      public K ceilingKey(K param1) {
         // $FF: Couldn't be decompiled
      }

      NavigableMap<K, V> delegate() {
         return (NavigableMap)super.delegate();
      }

      public NavigableSet<K> descendingKeySet() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label164: {
            NavigableSet var2;
            try {
               var2 = this.descendingKeySet;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label164;
            }

            if (var2 == null) {
               label158:
               try {
                  var2 = Synchronized.navigableSet(this.delegate().descendingKeySet(), this.mutex);
                  this.descendingKeySet = var2;
                  return var2;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label158;
               }
            } else {
               label160:
               try {
                  return var2;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label160;
               }
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      }

      public NavigableMap<K, V> descendingMap() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label164: {
            NavigableMap var2;
            try {
               var2 = this.descendingMap;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label164;
            }

            if (var2 == null) {
               label158:
               try {
                  var2 = Synchronized.navigableMap(this.delegate().descendingMap(), this.mutex);
                  this.descendingMap = var2;
                  return var2;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label158;
               }
            } else {
               label160:
               try {
                  return var2;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label160;
               }
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      }

      public Map.Entry<K, V> firstEntry() {
         // $FF: Couldn't be decompiled
      }

      public Map.Entry<K, V> floorEntry(K param1) {
         // $FF: Couldn't be decompiled
      }

      public K floorKey(K param1) {
         // $FF: Couldn't be decompiled
      }

      public NavigableMap<K, V> headMap(K param1, boolean param2) {
         // $FF: Couldn't be decompiled
      }

      public SortedMap<K, V> headMap(K var1) {
         return this.headMap(var1, false);
      }

      public Map.Entry<K, V> higherEntry(K param1) {
         // $FF: Couldn't be decompiled
      }

      public K higherKey(K param1) {
         // $FF: Couldn't be decompiled
      }

      public Set<K> keySet() {
         return this.navigableKeySet();
      }

      public Map.Entry<K, V> lastEntry() {
         // $FF: Couldn't be decompiled
      }

      public Map.Entry<K, V> lowerEntry(K param1) {
         // $FF: Couldn't be decompiled
      }

      public K lowerKey(K param1) {
         // $FF: Couldn't be decompiled
      }

      public NavigableSet<K> navigableKeySet() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label164: {
            NavigableSet var2;
            try {
               var2 = this.navigableKeySet;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label164;
            }

            if (var2 == null) {
               label158:
               try {
                  var2 = Synchronized.navigableSet(this.delegate().navigableKeySet(), this.mutex);
                  this.navigableKeySet = var2;
                  return var2;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label158;
               }
            } else {
               label160:
               try {
                  return var2;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label160;
               }
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      }

      public Map.Entry<K, V> pollFirstEntry() {
         // $FF: Couldn't be decompiled
      }

      public Map.Entry<K, V> pollLastEntry() {
         // $FF: Couldn't be decompiled
      }

      public NavigableMap<K, V> subMap(K param1, boolean param2, K param3, boolean param4) {
         // $FF: Couldn't be decompiled
      }

      public SortedMap<K, V> subMap(K var1, K var2) {
         return this.subMap(var1, true, var2, false);
      }

      public NavigableMap<K, V> tailMap(K param1, boolean param2) {
         // $FF: Couldn't be decompiled
      }

      public SortedMap<K, V> tailMap(K var1) {
         return this.tailMap(var1, true);
      }
   }

   static class SynchronizedNavigableSet<E> extends SynchronizedSortedSet<E> implements NavigableSet<E> {
      private static final long serialVersionUID = 0L;
      @MonotonicNonNullDecl
      transient NavigableSet<E> descendingSet;

      SynchronizedNavigableSet(NavigableSet<E> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      public E ceiling(E param1) {
         // $FF: Couldn't be decompiled
      }

      NavigableSet<E> delegate() {
         return (NavigableSet)super.delegate();
      }

      public Iterator<E> descendingIterator() {
         return this.delegate().descendingIterator();
      }

      public NavigableSet<E> descendingSet() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label164: {
            NavigableSet var2;
            try {
               var2 = this.descendingSet;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label164;
            }

            if (var2 == null) {
               label158:
               try {
                  var2 = Synchronized.navigableSet(this.delegate().descendingSet(), this.mutex);
                  this.descendingSet = var2;
                  return var2;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label158;
               }
            } else {
               label160:
               try {
                  return var2;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label160;
               }
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               continue;
            }
         }
      }

      public E floor(E param1) {
         // $FF: Couldn't be decompiled
      }

      public NavigableSet<E> headSet(E param1, boolean param2) {
         // $FF: Couldn't be decompiled
      }

      public SortedSet<E> headSet(E var1) {
         return this.headSet(var1, false);
      }

      public E higher(E param1) {
         // $FF: Couldn't be decompiled
      }

      public E lower(E param1) {
         // $FF: Couldn't be decompiled
      }

      public E pollFirst() {
         // $FF: Couldn't be decompiled
      }

      public E pollLast() {
         // $FF: Couldn't be decompiled
      }

      public NavigableSet<E> subSet(E param1, boolean param2, E param3, boolean param4) {
         // $FF: Couldn't be decompiled
      }

      public SortedSet<E> subSet(E var1, E var2) {
         return this.subSet(var1, true, var2, false);
      }

      public NavigableSet<E> tailSet(E param1, boolean param2) {
         // $FF: Couldn't be decompiled
      }

      public SortedSet<E> tailSet(E var1) {
         return this.tailSet(var1, true);
      }
   }

   static class SynchronizedObject implements Serializable {
      private static final long serialVersionUID = 0L;
      final Object delegate;
      final Object mutex;

      SynchronizedObject(Object var1, @NullableDecl Object var2) {
         this.delegate = Preconditions.checkNotNull(var1);
         var1 = var2;
         if (var2 == null) {
            var1 = this;
         }

         this.mutex = var1;
      }

      private void writeObject(ObjectOutputStream param1) throws IOException {
         // $FF: Couldn't be decompiled
      }

      Object delegate() {
         return this.delegate;
      }

      public String toString() {
         // $FF: Couldn't be decompiled
      }
   }

   private static class SynchronizedQueue<E> extends SynchronizedCollection<E> implements Queue<E> {
      private static final long serialVersionUID = 0L;

      SynchronizedQueue(Queue<E> var1, @NullableDecl Object var2) {
         super(var1, var2, null);
      }

      Queue<E> delegate() {
         return (Queue)super.delegate();
      }

      public E element() {
         // $FF: Couldn't be decompiled
      }

      public boolean offer(E param1) {
         // $FF: Couldn't be decompiled
      }

      public E peek() {
         // $FF: Couldn't be decompiled
      }

      public E poll() {
         // $FF: Couldn't be decompiled
      }

      public E remove() {
         // $FF: Couldn't be decompiled
      }
   }

   private static class SynchronizedRandomAccessList<E> extends SynchronizedList<E> implements RandomAccess {
      private static final long serialVersionUID = 0L;

      SynchronizedRandomAccessList(List<E> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }
   }

   static class SynchronizedSet<E> extends SynchronizedCollection<E> implements Set<E> {
      private static final long serialVersionUID = 0L;

      SynchronizedSet(Set<E> var1, @NullableDecl Object var2) {
         super(var1, var2, null);
      }

      Set<E> delegate() {
         return (Set)super.delegate();
      }

      public boolean equals(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public int hashCode() {
         // $FF: Couldn't be decompiled
      }
   }

   private static class SynchronizedSetMultimap<K, V> extends SynchronizedMultimap<K, V> implements SetMultimap<K, V> {
      private static final long serialVersionUID = 0L;
      @MonotonicNonNullDecl
      transient Set<Map.Entry<K, V>> entrySet;

      SynchronizedSetMultimap(SetMultimap<K, V> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      SetMultimap<K, V> delegate() {
         return (SetMultimap)super.delegate();
      }

      public Set<Map.Entry<K, V>> entries() {
         Object var1 = this.mutex;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.entrySet == null) {
                  this.entrySet = Synchronized.set(this.delegate().entries(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               Set var15 = this.entrySet;
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var2 = var10000;

            try {
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public Set<V> get(K param1) {
         // $FF: Couldn't be decompiled
      }

      public Set<V> removeAll(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public Set<V> replaceValues(K param1, Iterable<? extends V> param2) {
         // $FF: Couldn't be decompiled
      }
   }

   static class SynchronizedSortedMap<K, V> extends SynchronizedMap<K, V> implements SortedMap<K, V> {
      private static final long serialVersionUID = 0L;

      SynchronizedSortedMap(SortedMap<K, V> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      public Comparator<? super K> comparator() {
         // $FF: Couldn't be decompiled
      }

      SortedMap<K, V> delegate() {
         return (SortedMap)super.delegate();
      }

      public K firstKey() {
         // $FF: Couldn't be decompiled
      }

      public SortedMap<K, V> headMap(K param1) {
         // $FF: Couldn't be decompiled
      }

      public K lastKey() {
         // $FF: Couldn't be decompiled
      }

      public SortedMap<K, V> subMap(K param1, K param2) {
         // $FF: Couldn't be decompiled
      }

      public SortedMap<K, V> tailMap(K param1) {
         // $FF: Couldn't be decompiled
      }
   }

   static class SynchronizedSortedSet<E> extends SynchronizedSet<E> implements SortedSet<E> {
      private static final long serialVersionUID = 0L;

      SynchronizedSortedSet(SortedSet<E> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      public Comparator<? super E> comparator() {
         // $FF: Couldn't be decompiled
      }

      SortedSet<E> delegate() {
         return (SortedSet)super.delegate();
      }

      public E first() {
         // $FF: Couldn't be decompiled
      }

      public SortedSet<E> headSet(E param1) {
         // $FF: Couldn't be decompiled
      }

      public E last() {
         // $FF: Couldn't be decompiled
      }

      public SortedSet<E> subSet(E param1, E param2) {
         // $FF: Couldn't be decompiled
      }

      public SortedSet<E> tailSet(E param1) {
         // $FF: Couldn't be decompiled
      }
   }

   private static class SynchronizedSortedSetMultimap<K, V> extends SynchronizedSetMultimap<K, V> implements SortedSetMultimap<K, V> {
      private static final long serialVersionUID = 0L;

      SynchronizedSortedSetMultimap(SortedSetMultimap<K, V> var1, @NullableDecl Object var2) {
         super(var1, var2);
      }

      SortedSetMultimap<K, V> delegate() {
         return (SortedSetMultimap)super.delegate();
      }

      public SortedSet<V> get(K param1) {
         // $FF: Couldn't be decompiled
      }

      public SortedSet<V> removeAll(Object param1) {
         // $FF: Couldn't be decompiled
      }

      public SortedSet<V> replaceValues(K param1, Iterable<? extends V> param2) {
         // $FF: Couldn't be decompiled
      }

      public Comparator<? super V> valueComparator() {
         // $FF: Couldn't be decompiled
      }
   }

   private static final class SynchronizedTable<R, C, V> extends SynchronizedObject implements Table<R, C, V> {
      SynchronizedTable(Table<R, C, V> var1, Object var2) {
         super(var1, var2);
      }

      public Set<Table.Cell<R, C, V>> cellSet() {
         // $FF: Couldn't be decompiled
      }

      public void clear() {
         // $FF: Couldn't be decompiled
      }

      public Map<R, V> column(@NullableDecl C param1) {
         // $FF: Couldn't be decompiled
      }

      public Set<C> columnKeySet() {
         // $FF: Couldn't be decompiled
      }

      public Map<C, Map<R, V>> columnMap() {
         // $FF: Couldn't be decompiled
      }

      public boolean contains(@NullableDecl Object param1, @NullableDecl Object param2) {
         // $FF: Couldn't be decompiled
      }

      public boolean containsColumn(@NullableDecl Object param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean containsRow(@NullableDecl Object param1) {
         // $FF: Couldn't be decompiled
      }

      public boolean containsValue(@NullableDecl Object param1) {
         // $FF: Couldn't be decompiled
      }

      Table<R, C, V> delegate() {
         return (Table)super.delegate();
      }

      public boolean equals(@NullableDecl Object param1) {
         // $FF: Couldn't be decompiled
      }

      public V get(@NullableDecl Object param1, @NullableDecl Object param2) {
         // $FF: Couldn't be decompiled
      }

      public int hashCode() {
         // $FF: Couldn't be decompiled
      }

      public boolean isEmpty() {
         // $FF: Couldn't be decompiled
      }

      public V put(@NullableDecl R param1, @NullableDecl C param2, @NullableDecl V param3) {
         // $FF: Couldn't be decompiled
      }

      public void putAll(Table<? extends R, ? extends C, ? extends V> param1) {
         // $FF: Couldn't be decompiled
      }

      public V remove(@NullableDecl Object param1, @NullableDecl Object param2) {
         // $FF: Couldn't be decompiled
      }

      public Map<C, V> row(@NullableDecl R param1) {
         // $FF: Couldn't be decompiled
      }

      public Set<R> rowKeySet() {
         // $FF: Couldn't be decompiled
      }

      public Map<R, Map<C, V>> rowMap() {
         // $FF: Couldn't be decompiled
      }

      public int size() {
         // $FF: Couldn't be decompiled
      }

      public Collection<V> values() {
         // $FF: Couldn't be decompiled
      }
   }
}
