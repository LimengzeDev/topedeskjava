package com.google.common.collect;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements SetMultimap<K, V> {
   private static final long serialVersionUID = 0L;
   private final transient ImmutableSet<V> emptySet;
   @MonotonicNonNullDecl
   private transient ImmutableSet<Map.Entry<K, V>> entries;
   @LazyInit
   @MonotonicNonNullDecl
   private transient ImmutableSetMultimap<V, K> inverse;

   ImmutableSetMultimap(ImmutableMap<K, ImmutableSet<V>> var1, int var2, @NullableDecl Comparator<? super V> var3) {
      super(var1, var2);
      this.emptySet = emptySet(var3);
   }

   public static <K, V> Builder<K, V> builder() {
      return new Builder();
   }

   public static <K, V> ImmutableSetMultimap<K, V> copyOf(Multimap<? extends K, ? extends V> var0) {
      return copyOf(var0, (Comparator)null);
   }

   private static <K, V> ImmutableSetMultimap<K, V> copyOf(Multimap<? extends K, ? extends V> var0, Comparator<? super V> var1) {
      Preconditions.checkNotNull(var0);
      if (var0.isEmpty() && var1 == null) {
         return of();
      } else {
         if (var0 instanceof ImmutableSetMultimap) {
            ImmutableSetMultimap var2 = (ImmutableSetMultimap)var0;
            if (!var2.isPartialView()) {
               return var2;
            }
         }

         return fromMapEntries(var0.asMap().entrySet(), var1);
      }
   }

   public static <K, V> ImmutableSetMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> var0) {
      return (new Builder()).putAll(var0).build();
   }

   private static <V> ImmutableSet<V> emptySet(@NullableDecl Comparator<? super V> var0) {
      Object var1;
      if (var0 == null) {
         var1 = ImmutableSet.of();
      } else {
         var1 = ImmutableSortedSet.emptySet(var0);
      }

      return (ImmutableSet)var1;
   }

   static <K, V> ImmutableSetMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> var0, @NullableDecl Comparator<? super V> var1) {
      if (var0.isEmpty()) {
         return of();
      } else {
         ImmutableMap.Builder var3 = new ImmutableMap.Builder(var0.size());
         int var2 = 0;
         Iterator var7 = var0.iterator();

         while(var7.hasNext()) {
            Map.Entry var5 = (Map.Entry)var7.next();
            Object var4 = var5.getKey();
            ImmutableSet var6 = valueSet(var1, (Collection)var5.getValue());
            if (!var6.isEmpty()) {
               var3.put(var4, var6);
               var2 += var6.size();
            }
         }

         return new ImmutableSetMultimap(var3.build(), var2, var1);
      }
   }

   private ImmutableSetMultimap<V, K> invert() {
      Builder var3 = builder();
      UnmodifiableIterator var1 = this.entries().iterator();

      while(var1.hasNext()) {
         Map.Entry var2 = (Map.Entry)var1.next();
         var3.put(var2.getValue(), var2.getKey());
      }

      ImmutableSetMultimap var4 = var3.build();
      var4.inverse = this;
      return var4;
   }

   public static <K, V> ImmutableSetMultimap<K, V> of() {
      return EmptyImmutableSetMultimap.INSTANCE;
   }

   public static <K, V> ImmutableSetMultimap<K, V> of(K var0, V var1) {
      Builder var2 = builder();
      var2.put(var0, var1);
      return var2.build();
   }

   public static <K, V> ImmutableSetMultimap<K, V> of(K var0, V var1, K var2, V var3) {
      Builder var4 = builder();
      var4.put(var0, var1);
      var4.put(var2, var3);
      return var4.build();
   }

   public static <K, V> ImmutableSetMultimap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5) {
      Builder var6 = builder();
      var6.put(var0, var1);
      var6.put(var2, var3);
      var6.put(var4, var5);
      return var6.build();
   }

   public static <K, V> ImmutableSetMultimap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7) {
      Builder var8 = builder();
      var8.put(var0, var1);
      var8.put(var2, var3);
      var8.put(var4, var5);
      var8.put(var6, var7);
      return var8.build();
   }

   public static <K, V> ImmutableSetMultimap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9) {
      Builder var10 = builder();
      var10.put(var0, var1);
      var10.put(var2, var3);
      var10.put(var4, var5);
      var10.put(var6, var7);
      var10.put(var8, var9);
      return var10.build();
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      Comparator var7 = (Comparator)var1.readObject();
      int var5 = var1.readInt();
      StringBuilder var13;
      if (var5 < 0) {
         var13 = new StringBuilder();
         var13.append("Invalid key count ");
         var13.append(var5);
         throw new InvalidObjectException(var13.toString());
      } else {
         ImmutableMap.Builder var9 = ImmutableMap.builder();
         int var3 = 0;

         int var2;
         for(var2 = 0; var3 < var5; ++var3) {
            Object var8 = var1.readObject();
            int var6 = var1.readInt();
            if (var6 <= 0) {
               var13 = new StringBuilder();
               var13.append("Invalid value count ");
               var13.append(var6);
               throw new InvalidObjectException(var13.toString());
            }

            ImmutableSet.Builder var10 = valuesBuilder(var7);

            for(int var4 = 0; var4 < var6; ++var4) {
               var10.add(var1.readObject());
            }

            ImmutableSet var12 = var10.build();
            if (var12.size() != var6) {
               var13 = new StringBuilder();
               var13.append("Duplicate key-value pairs exist for key ");
               var13.append(var8);
               throw new InvalidObjectException(var13.toString());
            }

            var9.put(var8, var12);
            var2 += var6;
         }

         ImmutableMap var14;
         try {
            var14 = var9.build();
         } catch (IllegalArgumentException var11) {
            throw (InvalidObjectException)(new InvalidObjectException(var11.getMessage())).initCause(var11);
         }

         ImmutableMultimap.FieldSettersHolder.MAP_FIELD_SETTER.set(this, var14);
         ImmutableMultimap.FieldSettersHolder.SIZE_FIELD_SETTER.set(this, var2);
         ImmutableSetMultimap.SetFieldSettersHolder.EMPTY_SET_FIELD_SETTER.set(this, emptySet(var7));
      }
   }

   private static <V> ImmutableSet<V> valueSet(@NullableDecl Comparator<? super V> var0, Collection<? extends V> var1) {
      Object var2;
      if (var0 == null) {
         var2 = ImmutableSet.copyOf(var1);
      } else {
         var2 = ImmutableSortedSet.copyOf(var0, var1);
      }

      return (ImmutableSet)var2;
   }

   private static <V> ImmutableSet.Builder<V> valuesBuilder(@NullableDecl Comparator<? super V> var0) {
      Object var1;
      if (var0 == null) {
         var1 = new ImmutableSet.Builder();
      } else {
         var1 = new ImmutableSortedSet.Builder(var0);
      }

      return (ImmutableSet.Builder)var1;
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeObject(this.valueComparator());
      Serialization.writeMultimap(this, var1);
   }

   public ImmutableSet<Map.Entry<K, V>> entries() {
      ImmutableSet var2 = this.entries;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new EntrySet(this);
         this.entries = (ImmutableSet)var1;
      }

      return (ImmutableSet)var1;
   }

   public ImmutableSet<V> get(@NullableDecl K var1) {
      return (ImmutableSet)MoreObjects.firstNonNull((ImmutableSet)this.map.get(var1), this.emptySet);
   }

   public ImmutableSetMultimap<V, K> inverse() {
      ImmutableSetMultimap var2 = this.inverse;
      ImmutableSetMultimap var1 = var2;
      if (var2 == null) {
         var1 = this.invert();
         this.inverse = var1;
      }

      return var1;
   }

   @Deprecated
   public ImmutableSet<V> removeAll(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public ImmutableSet<V> replaceValues(K var1, Iterable<? extends V> var2) {
      throw new UnsupportedOperationException();
   }

   @NullableDecl
   Comparator<? super V> valueComparator() {
      ImmutableSet var1 = this.emptySet;
      Comparator var2;
      if (var1 instanceof ImmutableSortedSet) {
         var2 = ((ImmutableSortedSet)var1).comparator();
      } else {
         var2 = null;
      }

      return var2;
   }

   public static final class Builder<K, V> extends ImmutableMultimap.Builder<K, V> {
      public ImmutableSetMultimap<K, V> build() {
         Set var2 = this.builderMap.entrySet();
         Object var1 = var2;
         if (this.keyComparator != null) {
            var1 = Ordering.from(this.keyComparator).onKeys().immutableSortedCopy(var2);
         }

         return ImmutableSetMultimap.fromMapEntries((Collection)var1, this.valueComparator);
      }

      Collection<V> newMutableValueCollection() {
         return Platform.preservesInsertionOrderOnAddsSet();
      }

      public Builder<K, V> orderKeysBy(Comparator<? super K> var1) {
         super.orderKeysBy(var1);
         return this;
      }

      public Builder<K, V> orderValuesBy(Comparator<? super V> var1) {
         super.orderValuesBy(var1);
         return this;
      }

      public Builder<K, V> put(K var1, V var2) {
         super.put(var1, var2);
         return this;
      }

      public Builder<K, V> put(Map.Entry<? extends K, ? extends V> var1) {
         super.put(var1);
         return this;
      }

      public Builder<K, V> putAll(Multimap<? extends K, ? extends V> var1) {
         Iterator var2 = var1.asMap().entrySet().iterator();

         while(var2.hasNext()) {
            Map.Entry var3 = (Map.Entry)var2.next();
            this.putAll(var3.getKey(), (Iterable)var3.getValue());
         }

         return this;
      }

      public Builder<K, V> putAll(Iterable<? extends Map.Entry<? extends K, ? extends V>> var1) {
         super.putAll(var1);
         return this;
      }

      public Builder<K, V> putAll(K var1, Iterable<? extends V> var2) {
         super.putAll(var1, var2);
         return this;
      }

      public Builder<K, V> putAll(K var1, V... var2) {
         return this.putAll(var1, (Iterable)Arrays.asList(var2));
      }
   }

   private static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
      private final transient ImmutableSetMultimap<K, V> multimap;

      EntrySet(ImmutableSetMultimap<K, V> var1) {
         this.multimap = var1;
      }

      public boolean contains(@NullableDecl Object var1) {
         if (var1 instanceof Map.Entry) {
            Map.Entry var2 = (Map.Entry)var1;
            return this.multimap.containsEntry(var2.getKey(), var2.getValue());
         } else {
            return false;
         }
      }

      boolean isPartialView() {
         return false;
      }

      public UnmodifiableIterator<Map.Entry<K, V>> iterator() {
         return this.multimap.entryIterator();
      }

      public int size() {
         return this.multimap.size();
      }
   }

   private static final class SetFieldSettersHolder {
      static final Serialization.FieldSetter<ImmutableSetMultimap> EMPTY_SET_FIELD_SETTER = Serialization.getFieldSetter(ImmutableSetMultimap.class, "emptySet");
   }
}
