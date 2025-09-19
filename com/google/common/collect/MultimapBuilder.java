package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

public abstract class MultimapBuilder<K0, V0> {
   private static final int DEFAULT_EXPECTED_KEYS = 8;

   private MultimapBuilder() {
   }

   // $FF: synthetic method
   MultimapBuilder(Object var1) {
      this();
   }

   public static <K0 extends Enum<K0>> MultimapBuilderWithKeys<K0> enumKeys(Class<K0> var0) {
      Preconditions.checkNotNull(var0);
      return new MultimapBuilderWithKeys<K0>(var0) {
         final Class val$keyClass;

         {
            this.val$keyClass = var1;
         }

         <K extends K0, V> Map<K, Collection<V>> createMap() {
            return new EnumMap(this.val$keyClass);
         }
      };
   }

   public static MultimapBuilderWithKeys<Object> hashKeys() {
      return hashKeys(8);
   }

   public static MultimapBuilderWithKeys<Object> hashKeys(int var0) {
      CollectPreconditions.checkNonnegative(var0, "expectedKeys");
      return new MultimapBuilderWithKeys<Object>(var0) {
         final int val$expectedKeys;

         {
            this.val$expectedKeys = var1;
         }

         <K, V> Map<K, Collection<V>> createMap() {
            return Platform.newHashMapWithExpectedSize(this.val$expectedKeys);
         }
      };
   }

   public static MultimapBuilderWithKeys<Object> linkedHashKeys() {
      return linkedHashKeys(8);
   }

   public static MultimapBuilderWithKeys<Object> linkedHashKeys(int var0) {
      CollectPreconditions.checkNonnegative(var0, "expectedKeys");
      return new MultimapBuilderWithKeys<Object>(var0) {
         final int val$expectedKeys;

         {
            this.val$expectedKeys = var1;
         }

         <K, V> Map<K, Collection<V>> createMap() {
            return Platform.newLinkedHashMapWithExpectedSize(this.val$expectedKeys);
         }
      };
   }

   public static MultimapBuilderWithKeys<Comparable> treeKeys() {
      return treeKeys(Ordering.natural());
   }

   public static <K0> MultimapBuilderWithKeys<K0> treeKeys(Comparator<K0> var0) {
      Preconditions.checkNotNull(var0);
      return new MultimapBuilderWithKeys<K0>(var0) {
         final Comparator val$comparator;

         {
            this.val$comparator = var1;
         }

         <K extends K0, V> Map<K, Collection<V>> createMap() {
            return new TreeMap(this.val$comparator);
         }
      };
   }

   public abstract <K extends K0, V extends V0> Multimap<K, V> build();

   public <K extends K0, V extends V0> Multimap<K, V> build(Multimap<? extends K, ? extends V> var1) {
      Multimap var2 = this.build();
      var2.putAll(var1);
      return var2;
   }

   private static final class ArrayListSupplier<V> implements Supplier<List<V>>, Serializable {
      private final int expectedValuesPerKey;

      ArrayListSupplier(int var1) {
         this.expectedValuesPerKey = CollectPreconditions.checkNonnegative(var1, "expectedValuesPerKey");
      }

      public List<V> get() {
         return new ArrayList(this.expectedValuesPerKey);
      }
   }

   private static final class EnumSetSupplier<V extends Enum<V>> implements Supplier<Set<V>>, Serializable {
      private final Class<V> clazz;

      EnumSetSupplier(Class<V> var1) {
         this.clazz = (Class)Preconditions.checkNotNull(var1);
      }

      public Set<V> get() {
         return EnumSet.noneOf(this.clazz);
      }
   }

   private static final class HashSetSupplier<V> implements Supplier<Set<V>>, Serializable {
      private final int expectedValuesPerKey;

      HashSetSupplier(int var1) {
         this.expectedValuesPerKey = CollectPreconditions.checkNonnegative(var1, "expectedValuesPerKey");
      }

      public Set<V> get() {
         return Platform.newHashSetWithExpectedSize(this.expectedValuesPerKey);
      }
   }

   private static final class LinkedHashSetSupplier<V> implements Supplier<Set<V>>, Serializable {
      private final int expectedValuesPerKey;

      LinkedHashSetSupplier(int var1) {
         this.expectedValuesPerKey = CollectPreconditions.checkNonnegative(var1, "expectedValuesPerKey");
      }

      public Set<V> get() {
         return Platform.newLinkedHashSetWithExpectedSize(this.expectedValuesPerKey);
      }
   }

   private static enum LinkedListSupplier implements Supplier<List<Object>> {
      private static final LinkedListSupplier[] $VALUES;
      INSTANCE;

      static {
         LinkedListSupplier var0 = new LinkedListSupplier("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new LinkedListSupplier[]{var0};
      }

      public static <V> Supplier<List<V>> instance() {
         return INSTANCE;
      }

      public List<Object> get() {
         return new LinkedList();
      }
   }

   public abstract static class ListMultimapBuilder<K0, V0> extends MultimapBuilder<K0, V0> {
      ListMultimapBuilder() {
         super(null);
      }

      public abstract <K extends K0, V extends V0> ListMultimap<K, V> build();

      public <K extends K0, V extends V0> ListMultimap<K, V> build(Multimap<? extends K, ? extends V> var1) {
         return (ListMultimap)super.build(var1);
      }
   }

   public abstract static class MultimapBuilderWithKeys<K0> {
      private static final int DEFAULT_EXPECTED_VALUES_PER_KEY = 2;

      MultimapBuilderWithKeys() {
      }

      public ListMultimapBuilder<K0, Object> arrayListValues() {
         return this.arrayListValues(2);
      }

      public ListMultimapBuilder<K0, Object> arrayListValues(int var1) {
         CollectPreconditions.checkNonnegative(var1, "expectedValuesPerKey");
         return new ListMultimapBuilder<K0, Object>(this, var1) {
            final MultimapBuilderWithKeys this$0;
            final int val$expectedValuesPerKey;

            {
               this.this$0 = var1;
               this.val$expectedValuesPerKey = var2;
            }

            public <K extends K0, V> ListMultimap<K, V> build() {
               return Multimaps.newListMultimap(this.this$0.createMap(), new ArrayListSupplier(this.val$expectedValuesPerKey));
            }
         };
      }

      abstract <K extends K0, V> Map<K, Collection<V>> createMap();

      public <V0 extends Enum<V0>> SetMultimapBuilder<K0, V0> enumSetValues(Class<V0> var1) {
         Preconditions.checkNotNull(var1, "valueClass");
         return new SetMultimapBuilder<K0, V0>(this, var1) {
            final MultimapBuilderWithKeys this$0;
            final Class val$valueClass;

            {
               this.this$0 = var1;
               this.val$valueClass = var2;
            }

            public <K extends K0, V extends V0> SetMultimap<K, V> build() {
               EnumSetSupplier var1 = new EnumSetSupplier(this.val$valueClass);
               return Multimaps.newSetMultimap(this.this$0.createMap(), var1);
            }
         };
      }

      public SetMultimapBuilder<K0, Object> hashSetValues() {
         return this.hashSetValues(2);
      }

      public SetMultimapBuilder<K0, Object> hashSetValues(int var1) {
         CollectPreconditions.checkNonnegative(var1, "expectedValuesPerKey");
         return new SetMultimapBuilder<K0, Object>(this, var1) {
            final MultimapBuilderWithKeys this$0;
            final int val$expectedValuesPerKey;

            {
               this.this$0 = var1;
               this.val$expectedValuesPerKey = var2;
            }

            public <K extends K0, V> SetMultimap<K, V> build() {
               return Multimaps.newSetMultimap(this.this$0.createMap(), new HashSetSupplier(this.val$expectedValuesPerKey));
            }
         };
      }

      public SetMultimapBuilder<K0, Object> linkedHashSetValues() {
         return this.linkedHashSetValues(2);
      }

      public SetMultimapBuilder<K0, Object> linkedHashSetValues(int var1) {
         CollectPreconditions.checkNonnegative(var1, "expectedValuesPerKey");
         return new SetMultimapBuilder<K0, Object>(this, var1) {
            final MultimapBuilderWithKeys this$0;
            final int val$expectedValuesPerKey;

            {
               this.this$0 = var1;
               this.val$expectedValuesPerKey = var2;
            }

            public <K extends K0, V> SetMultimap<K, V> build() {
               return Multimaps.newSetMultimap(this.this$0.createMap(), new LinkedHashSetSupplier(this.val$expectedValuesPerKey));
            }
         };
      }

      public ListMultimapBuilder<K0, Object> linkedListValues() {
         return new ListMultimapBuilder<K0, Object>(this) {
            final MultimapBuilderWithKeys this$0;

            {
               this.this$0 = var1;
            }

            public <K extends K0, V> ListMultimap<K, V> build() {
               return Multimaps.newListMultimap(this.this$0.createMap(), MultimapBuilder.LinkedListSupplier.instance());
            }
         };
      }

      public SortedSetMultimapBuilder<K0, Comparable> treeSetValues() {
         return this.treeSetValues(Ordering.natural());
      }

      public <V0> SortedSetMultimapBuilder<K0, V0> treeSetValues(Comparator<V0> var1) {
         Preconditions.checkNotNull(var1, "comparator");
         return new SortedSetMultimapBuilder<K0, V0>(this, var1) {
            final MultimapBuilderWithKeys this$0;
            final Comparator val$comparator;

            {
               this.this$0 = var1;
               this.val$comparator = var2;
            }

            public <K extends K0, V extends V0> SortedSetMultimap<K, V> build() {
               return Multimaps.newSortedSetMultimap(this.this$0.createMap(), new TreeSetSupplier(this.val$comparator));
            }
         };
      }
   }

   public abstract static class SetMultimapBuilder<K0, V0> extends MultimapBuilder<K0, V0> {
      SetMultimapBuilder() {
         super(null);
      }

      public abstract <K extends K0, V extends V0> SetMultimap<K, V> build();

      public <K extends K0, V extends V0> SetMultimap<K, V> build(Multimap<? extends K, ? extends V> var1) {
         return (SetMultimap)super.build(var1);
      }
   }

   public abstract static class SortedSetMultimapBuilder<K0, V0> extends SetMultimapBuilder<K0, V0> {
      SortedSetMultimapBuilder() {
      }

      public abstract <K extends K0, V extends V0> SortedSetMultimap<K, V> build();

      public <K extends K0, V extends V0> SortedSetMultimap<K, V> build(Multimap<? extends K, ? extends V> var1) {
         return (SortedSetMultimap)super.build(var1);
      }
   }

   private static final class TreeSetSupplier<V> implements Supplier<SortedSet<V>>, Serializable {
      private final Comparator<? super V> comparator;

      TreeSetSupplier(Comparator<? super V> var1) {
         this.comparator = (Comparator)Preconditions.checkNotNull(var1);
      }

      public SortedSet<V> get() {
         return new TreeSet(this.comparator);
      }
   }
}
