package com.google.common.reflect;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ForwardingMap;
import com.google.common.collect.ForwardingMapEntry;
import com.google.common.collect.ForwardingSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class MutableTypeToInstanceMap<B> extends ForwardingMap<TypeToken<? extends B>, B> implements TypeToInstanceMap<B> {
   private final Map<TypeToken<? extends B>, B> backingMap = Maps.newHashMap();

   @NullableDecl
   private <T extends B> T trustedGet(TypeToken<T> var1) {
      return this.backingMap.get(var1);
   }

   @NullableDecl
   private <T extends B> T trustedPut(TypeToken<T> var1, @NullableDecl T var2) {
      return this.backingMap.put(var1, var2);
   }

   protected Map<TypeToken<? extends B>, B> delegate() {
      return this.backingMap;
   }

   public Set<Map.Entry<TypeToken<? extends B>, B>> entrySet() {
      return MutableTypeToInstanceMap.UnmodifiableEntry.transformEntries(super.entrySet());
   }

   @NullableDecl
   public <T extends B> T getInstance(TypeToken<T> var1) {
      return this.trustedGet(var1.rejectTypeVariables());
   }

   @NullableDecl
   public <T extends B> T getInstance(Class<T> var1) {
      return this.trustedGet(TypeToken.of(var1));
   }

   @Deprecated
   public B put(TypeToken<? extends B> var1, B var2) {
      throw new UnsupportedOperationException("Please use putInstance() instead.");
   }

   @Deprecated
   public void putAll(Map<? extends TypeToken<? extends B>, ? extends B> var1) {
      throw new UnsupportedOperationException("Please use putInstance() instead.");
   }

   @NullableDecl
   public <T extends B> T putInstance(TypeToken<T> var1, @NullableDecl T var2) {
      return this.trustedPut(var1.rejectTypeVariables(), var2);
   }

   @NullableDecl
   public <T extends B> T putInstance(Class<T> var1, @NullableDecl T var2) {
      return this.trustedPut(TypeToken.of(var1), var2);
   }

   private static final class UnmodifiableEntry<K, V> extends ForwardingMapEntry<K, V> {
      private final Map.Entry<K, V> delegate;

      private UnmodifiableEntry(Map.Entry<K, V> var1) {
         this.delegate = (Map.Entry)Preconditions.checkNotNull(var1);
      }

      // $FF: synthetic method
      UnmodifiableEntry(Map.Entry var1, Object var2) {
         this(var1);
      }

      private static <K, V> Iterator<Map.Entry<K, V>> transformEntries(Iterator<Map.Entry<K, V>> var0) {
         return Iterators.transform(var0, new Function<Map.Entry<K, V>, Map.Entry<K, V>>() {
            public Map.Entry<K, V> apply(Map.Entry<K, V> var1) {
               return new UnmodifiableEntry(var1);
            }
         });
      }

      static <K, V> Set<Map.Entry<K, V>> transformEntries(Set<Map.Entry<K, V>> var0) {
         return new ForwardingSet<Map.Entry<K, V>>(var0) {
            final Set val$entries;

            {
               this.val$entries = var1;
            }

            protected Set<Map.Entry<K, V>> delegate() {
               return this.val$entries;
            }

            public Iterator<Map.Entry<K, V>> iterator() {
               return MutableTypeToInstanceMap.UnmodifiableEntry.transformEntries(super.iterator());
            }

            public Object[] toArray() {
               return this.standardToArray();
            }

            public <T> T[] toArray(T[] var1) {
               return this.standardToArray(var1);
            }
         };
      }

      protected Map.Entry<K, V> delegate() {
         return this.delegate;
      }

      public V setValue(V var1) {
         throw new UnsupportedOperationException();
      }
   }
}
