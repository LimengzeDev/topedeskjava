package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.SortedMap;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public abstract class ImmutableMap<K, V> implements Map<K, V>, Serializable {
   static final Map.Entry<?, ?>[] EMPTY_ENTRY_ARRAY = new Map.Entry[0];
   @LazyInit
   private transient ImmutableSet<Map.Entry<K, V>> entrySet;
   @LazyInit
   private transient ImmutableSet<K> keySet;
   @LazyInit
   private transient ImmutableSetMultimap<K, V> multimapView;
   @LazyInit
   private transient ImmutableCollection<V> values;

   ImmutableMap() {
   }

   public static <K, V> Builder<K, V> builder() {
      return new Builder();
   }

   public static <K, V> Builder<K, V> builderWithExpectedSize(int var0) {
      CollectPreconditions.checkNonnegative(var0, "expectedSize");
      return new Builder(var0);
   }

   static void checkNoConflict(boolean var0, String var1, Map.Entry<?, ?> var2, Map.Entry<?, ?> var3) {
      if (!var0) {
         throw conflictException(var1, var2, var3);
      }
   }

   static IllegalArgumentException conflictException(String var0, Object var1, Object var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("Multiple entries with same ");
      var3.append(var0);
      var3.append(": ");
      var3.append(var1);
      var3.append(" and ");
      var3.append(var2);
      return new IllegalArgumentException(var3.toString());
   }

   public static <K, V> ImmutableMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> var0) {
      int var1;
      if (var0 instanceof Collection) {
         var1 = ((Collection)var0).size();
      } else {
         var1 = 4;
      }

      Builder var2 = new Builder(var1);
      var2.putAll(var0);
      return var2.build();
   }

   public static <K, V> ImmutableMap<K, V> copyOf(Map<? extends K, ? extends V> var0) {
      if (var0 instanceof ImmutableMap && !(var0 instanceof SortedMap)) {
         ImmutableMap var1 = (ImmutableMap)var0;
         if (!var1.isPartialView()) {
            return var1;
         }
      }

      return copyOf((Iterable)var0.entrySet());
   }

   static <K, V> Map.Entry<K, V> entryOf(K var0, V var1) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      return new AbstractMap.SimpleImmutableEntry(var0, var1);
   }

   public static <K, V> ImmutableMap<K, V> of() {
      return RegularImmutableMap.EMPTY;
   }

   public static <K, V> ImmutableMap<K, V> of(K var0, V var1) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      return RegularImmutableMap.create(1, new Object[]{var0, var1});
   }

   public static <K, V> ImmutableMap<K, V> of(K var0, V var1, K var2, V var3) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      return RegularImmutableMap.create(2, new Object[]{var0, var1, var2, var3});
   }

   public static <K, V> ImmutableMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      return RegularImmutableMap.create(3, new Object[]{var0, var1, var2, var3, var4, var5});
   }

   public static <K, V> ImmutableMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      return RegularImmutableMap.create(4, new Object[]{var0, var1, var2, var3, var4, var5, var6, var7});
   }

   public static <K, V> ImmutableMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      return RegularImmutableMap.create(5, new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9});
   }

   public ImmutableSetMultimap<K, V> asMultimap() {
      if (this.isEmpty()) {
         return ImmutableSetMultimap.of();
      } else {
         ImmutableSetMultimap var2 = this.multimapView;
         ImmutableSetMultimap var1 = var2;
         if (var2 == null) {
            var1 = new ImmutableSetMultimap(new MapViewOfValuesAsSingletonSets(this), this.size(), (Comparator)null);
            this.multimapView = var1;
         }

         return var1;
      }
   }

   @Deprecated
   public final void clear() {
      throw new UnsupportedOperationException();
   }

   public boolean containsKey(@NullableDecl Object var1) {
      boolean var2;
      if (this.get(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean containsValue(@NullableDecl Object var1) {
      return this.values().contains(var1);
   }

   abstract ImmutableSet<Map.Entry<K, V>> createEntrySet();

   abstract ImmutableSet<K> createKeySet();

   abstract ImmutableCollection<V> createValues();

   public ImmutableSet<Map.Entry<K, V>> entrySet() {
      ImmutableSet var2 = this.entrySet;
      ImmutableSet var1 = var2;
      if (var2 == null) {
         var1 = this.createEntrySet();
         this.entrySet = var1;
      }

      return var1;
   }

   public boolean equals(@NullableDecl Object var1) {
      return Maps.equalsImpl(this, var1);
   }

   public abstract V get(@NullableDecl Object var1);

   public final V getOrDefault(@NullableDecl Object var1, @NullableDecl V var2) {
      var1 = this.get(var1);
      if (var1 != null) {
         var2 = var1;
      }

      return var2;
   }

   public int hashCode() {
      return Sets.hashCodeImpl(this.entrySet());
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean isHashCodeFast() {
      return false;
   }

   abstract boolean isPartialView();

   UnmodifiableIterator<K> keyIterator() {
      return new UnmodifiableIterator<K>(this, this.entrySet().iterator()) {
         final ImmutableMap this$0;
         final UnmodifiableIterator val$entryIterator;

         {
            this.this$0 = var1;
            this.val$entryIterator = var2;
         }

         public boolean hasNext() {
            return this.val$entryIterator.hasNext();
         }

         public K next() {
            return ((Map.Entry)this.val$entryIterator.next()).getKey();
         }
      };
   }

   public ImmutableSet<K> keySet() {
      ImmutableSet var2 = this.keySet;
      ImmutableSet var1 = var2;
      if (var2 == null) {
         var1 = this.createKeySet();
         this.keySet = var1;
      }

      return var1;
   }

   @Deprecated
   public final V put(K var1, V var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public final void putAll(Map<? extends K, ? extends V> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public final V remove(Object var1) {
      throw new UnsupportedOperationException();
   }

   public String toString() {
      return Maps.toStringImpl(this);
   }

   public ImmutableCollection<V> values() {
      ImmutableCollection var2 = this.values;
      ImmutableCollection var1 = var2;
      if (var2 == null) {
         var1 = this.createValues();
         this.values = var1;
      }

      return var1;
   }

   Object writeReplace() {
      return new SerializedForm(this);
   }

   public static class Builder<K, V> {
      Object[] alternatingKeysAndValues;
      boolean entriesUsed;
      int size;
      @MonotonicNonNullDecl
      Comparator<? super V> valueComparator;

      public Builder() {
         this(4);
      }

      Builder(int var1) {
         this.alternatingKeysAndValues = new Object[var1 * 2];
         this.size = 0;
         this.entriesUsed = false;
      }

      private void ensureCapacity(int var1) {
         var1 *= 2;
         Object[] var2 = this.alternatingKeysAndValues;
         if (var1 > var2.length) {
            this.alternatingKeysAndValues = Arrays.copyOf(var2, ImmutableCollection.Builder.expandedCapacity(var2.length, var1));
            this.entriesUsed = false;
         }

      }

      public ImmutableMap<K, V> build() {
         this.sortEntries();
         this.entriesUsed = true;
         return RegularImmutableMap.create(this.size, this.alternatingKeysAndValues);
      }

      public Builder<K, V> orderEntriesByValue(Comparator<? super V> var1) {
         boolean var2;
         if (this.valueComparator == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkState(var2, "valueComparator was already set");
         this.valueComparator = (Comparator)Preconditions.checkNotNull(var1, "valueComparator");
         return this;
      }

      public Builder<K, V> put(K var1, V var2) {
         this.ensureCapacity(this.size + 1);
         CollectPreconditions.checkEntryNotNull(var1, var2);
         Object[] var4 = this.alternatingKeysAndValues;
         int var3 = this.size;
         var4[var3 * 2] = var1;
         var4[var3 * 2 + 1] = var2;
         this.size = var3 + 1;
         return this;
      }

      public Builder<K, V> put(Map.Entry<? extends K, ? extends V> var1) {
         return this.put(var1.getKey(), var1.getValue());
      }

      public Builder<K, V> putAll(Iterable<? extends Map.Entry<? extends K, ? extends V>> var1) {
         if (var1 instanceof Collection) {
            this.ensureCapacity(this.size + ((Collection)var1).size());
         }

         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            this.put((Map.Entry)var2.next());
         }

         return this;
      }

      public Builder<K, V> putAll(Map<? extends K, ? extends V> var1) {
         return this.putAll((Iterable)var1.entrySet());
      }

      void sortEntries() {
         if (this.valueComparator != null) {
            if (this.entriesUsed) {
               this.alternatingKeysAndValues = Arrays.copyOf(this.alternatingKeysAndValues, this.size * 2);
            }

            Map.Entry[] var4 = new Map.Entry[this.size];
            int var2 = 0;
            int var1 = 0;

            while(true) {
               int var3 = this.size;
               Object[] var5;
               if (var1 >= var3) {
                  Arrays.sort(var4, 0, var3, Ordering.from(this.valueComparator).onResultOf(Maps.valueFunction()));

                  for(var1 = var2; var1 < this.size; ++var1) {
                     var5 = this.alternatingKeysAndValues;
                     var2 = var1 * 2;
                     var5[var2] = var4[var1].getKey();
                     this.alternatingKeysAndValues[var2 + 1] = var4[var1].getValue();
                  }
                  break;
               }

               var5 = this.alternatingKeysAndValues;
               var3 = var1 * 2;
               var4[var1] = new AbstractMap.SimpleImmutableEntry(var5[var3], var5[var3 + 1]);
               ++var1;
            }
         }

      }
   }

   abstract static class IteratorBasedImmutableMap<K, V> extends ImmutableMap<K, V> {
      ImmutableSet<Map.Entry<K, V>> createEntrySet() {
         return new ImmutableMap$IteratorBasedImmutableMap$1EntrySetImpl(this);
      }

      ImmutableSet<K> createKeySet() {
         return new ImmutableMapKeySet(this);
      }

      ImmutableCollection<V> createValues() {
         return new ImmutableMapValues(this);
      }

      abstract UnmodifiableIterator<Map.Entry<K, V>> entryIterator();
   }

   private final class MapViewOfValuesAsSingletonSets extends IteratorBasedImmutableMap<K, ImmutableSet<V>> {
      final ImmutableMap this$0;

      private MapViewOfValuesAsSingletonSets(ImmutableMap var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      MapViewOfValuesAsSingletonSets(ImmutableMap var1, Object var2) {
         this(var1);
      }

      public boolean containsKey(@NullableDecl Object var1) {
         return this.this$0.containsKey(var1);
      }

      ImmutableSet<K> createKeySet() {
         return this.this$0.keySet();
      }

      UnmodifiableIterator<Map.Entry<K, ImmutableSet<V>>> entryIterator() {
         return new UnmodifiableIterator<Map.Entry<K, ImmutableSet<V>>>(this, this.this$0.entrySet().iterator()) {
            final MapViewOfValuesAsSingletonSets this$1;
            final Iterator val$backingIterator;

            {
               this.this$1 = var1;
               this.val$backingIterator = var2;
            }

            public boolean hasNext() {
               return this.val$backingIterator.hasNext();
            }

            public Map.Entry<K, ImmutableSet<V>> next() {
               return new AbstractMapEntry<K, ImmutableSet<V>>(this, (Map.Entry)this.val$backingIterator.next()) {
                  final <undefinedtype> this$2;
                  final Map.Entry val$backingEntry;

                  {
                     this.this$2 = var1;
                     this.val$backingEntry = var2;
                  }

                  public K getKey() {
                     return this.val$backingEntry.getKey();
                  }

                  public ImmutableSet<V> getValue() {
                     return ImmutableSet.of(this.val$backingEntry.getValue());
                  }
               };
            }
         };
      }

      public ImmutableSet<V> get(@NullableDecl Object var1) {
         var1 = this.this$0.get(var1);
         ImmutableSet var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = ImmutableSet.of(var1);
         }

         return var2;
      }

      public int hashCode() {
         return this.this$0.hashCode();
      }

      boolean isHashCodeFast() {
         return this.this$0.isHashCodeFast();
      }

      boolean isPartialView() {
         return this.this$0.isPartialView();
      }

      public int size() {
         return this.this$0.size();
      }
   }

   static class SerializedForm implements Serializable {
      private static final long serialVersionUID = 0L;
      private final Object[] keys;
      private final Object[] values;

      SerializedForm(ImmutableMap<?, ?> var1) {
         this.keys = new Object[var1.size()];
         this.values = new Object[var1.size()];
         UnmodifiableIterator var3 = var1.entrySet().iterator();

         for(int var2 = 0; var3.hasNext(); ++var2) {
            Map.Entry var4 = (Map.Entry)var3.next();
            this.keys[var2] = var4.getKey();
            this.values[var2] = var4.getValue();
         }

      }

      Object createMap(Builder<Object, Object> var1) {
         int var2 = 0;

         while(true) {
            Object[] var3 = this.keys;
            if (var2 >= var3.length) {
               return var1.build();
            }

            var1.put(var3[var2], this.values[var2]);
            ++var2;
         }
      }

      Object readResolve() {
         return this.createMap(new Builder(this.keys.length));
      }
   }
}
