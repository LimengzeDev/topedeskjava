package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MapField<K, V> implements MutabilityOracle {
   private final Converter<K, V> converter;
   private volatile boolean isMutable;
   private List<Message> listData;
   private MutatabilityAwareMap<K, V> mapData;
   private volatile StorageMode mode;

   private MapField(MapEntry<K, V> var1, StorageMode var2, Map<K, V> var3) {
      this((Converter)(new ImmutableMessageConverter(var1)), var2, var3);
   }

   private MapField(Converter<K, V> var1, StorageMode var2, Map<K, V> var3) {
      this.converter = var1;
      this.isMutable = true;
      this.mode = var2;
      this.mapData = new MutatabilityAwareMap(this, var3);
      this.listData = null;
   }

   private Message convertKeyAndValueToMessage(K var1, V var2) {
      return this.converter.convertKeyAndValueToMessage(var1, var2);
   }

   private MutatabilityAwareMap<K, V> convertListToMap(List<Message> var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         this.convertMessageToKeyAndValue((Message)var3.next(), var2);
      }

      return new MutatabilityAwareMap(this, var2);
   }

   private List<Message> convertMapToList(MutatabilityAwareMap<K, V> var1) {
      ArrayList var2 = new ArrayList();
      Iterator var4 = var1.entrySet().iterator();

      while(var4.hasNext()) {
         Map.Entry var3 = (Map.Entry)var4.next();
         var2.add(this.convertKeyAndValueToMessage(var3.getKey(), var3.getValue()));
      }

      return var2;
   }

   private void convertMessageToKeyAndValue(Message var1, Map<K, V> var2) {
      this.converter.convertMessageToKeyAndValue(var1, var2);
   }

   public static <K, V> MapField<K, V> emptyMapField(MapEntry<K, V> var0) {
      return new MapField(var0, MapField.StorageMode.MAP, Collections.emptyMap());
   }

   public static <K, V> MapField<K, V> newMapField(MapEntry<K, V> var0) {
      return new MapField(var0, MapField.StorageMode.MAP, new LinkedHashMap());
   }

   public void clear() {
      this.mapData = new MutatabilityAwareMap(this, new LinkedHashMap());
      this.mode = MapField.StorageMode.MAP;
   }

   public MapField<K, V> copy() {
      return new MapField(this.converter, MapField.StorageMode.MAP, MapFieldLite.copy(this.getMap()));
   }

   public void ensureMutable() {
      if (!this.isMutable()) {
         throw new UnsupportedOperationException();
      }
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof MapField)) {
         return false;
      } else {
         MapField var2 = (MapField)var1;
         return MapFieldLite.equals(this.getMap(), var2.getMap());
      }
   }

   List<Message> getList() {
      if (this.mode == MapField.StorageMode.MAP) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (this.mode == MapField.StorageMode.MAP) {
                  this.listData = this.convertMapToList(this.mapData);
                  this.mode = MapField.StorageMode.BOTH;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return Collections.unmodifiableList(this.listData);
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var1 = var10000;

            try {
               throw var1;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return Collections.unmodifiableList(this.listData);
      }
   }

   public Map<K, V> getMap() {
      if (this.mode == MapField.StorageMode.LIST) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (this.mode == MapField.StorageMode.LIST) {
                  this.mapData = this.convertListToMap(this.listData);
                  this.mode = MapField.StorageMode.BOTH;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return Collections.unmodifiableMap(this.mapData);
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var1 = var10000;

            try {
               throw var1;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return Collections.unmodifiableMap(this.mapData);
      }
   }

   Message getMapEntryMessageDefaultInstance() {
      return this.converter.getMessageDefaultInstance();
   }

   List<Message> getMutableList() {
      if (this.mode != MapField.StorageMode.LIST) {
         if (this.mode == MapField.StorageMode.MAP) {
            this.listData = this.convertMapToList(this.mapData);
         }

         this.mapData = null;
         this.mode = MapField.StorageMode.LIST;
      }

      return this.listData;
   }

   public Map<K, V> getMutableMap() {
      if (this.mode != MapField.StorageMode.MAP) {
         if (this.mode == MapField.StorageMode.LIST) {
            this.mapData = this.convertListToMap(this.listData);
         }

         this.listData = null;
         this.mode = MapField.StorageMode.MAP;
      }

      return this.mapData;
   }

   public int hashCode() {
      return MapFieldLite.calculateHashCodeForMap(this.getMap());
   }

   public boolean isMutable() {
      return this.isMutable;
   }

   public void makeImmutable() {
      this.isMutable = false;
   }

   public void mergeFrom(MapField<K, V> var1) {
      this.getMutableMap().putAll(MapFieldLite.copy(var1.getMap()));
   }

   private interface Converter<K, V> {
      Message convertKeyAndValueToMessage(K var1, V var2);

      void convertMessageToKeyAndValue(Message var1, Map<K, V> var2);

      Message getMessageDefaultInstance();
   }

   private static class ImmutableMessageConverter<K, V> implements Converter<K, V> {
      private final MapEntry<K, V> defaultEntry;

      public ImmutableMessageConverter(MapEntry<K, V> var1) {
         this.defaultEntry = var1;
      }

      public Message convertKeyAndValueToMessage(K var1, V var2) {
         return this.defaultEntry.newBuilderForType().setKey(var1).setValue(var2).buildPartial();
      }

      public void convertMessageToKeyAndValue(Message var1, Map<K, V> var2) {
         MapEntry var3 = (MapEntry)var1;
         var2.put(var3.getKey(), var3.getValue());
      }

      public Message getMessageDefaultInstance() {
         return this.defaultEntry;
      }
   }

   private static class MutatabilityAwareMap<K, V> implements Map<K, V> {
      private final Map<K, V> delegate;
      private final MutabilityOracle mutabilityOracle;

      MutatabilityAwareMap(MutabilityOracle var1, Map<K, V> var2) {
         this.mutabilityOracle = var1;
         this.delegate = var2;
      }

      public void clear() {
         this.mutabilityOracle.ensureMutable();
         this.delegate.clear();
      }

      public boolean containsKey(Object var1) {
         return this.delegate.containsKey(var1);
      }

      public boolean containsValue(Object var1) {
         return this.delegate.containsValue(var1);
      }

      public Set<Map.Entry<K, V>> entrySet() {
         return new MutatabilityAwareSet(this.mutabilityOracle, this.delegate.entrySet());
      }

      public boolean equals(Object var1) {
         return this.delegate.equals(var1);
      }

      public V get(Object var1) {
         return this.delegate.get(var1);
      }

      public int hashCode() {
         return this.delegate.hashCode();
      }

      public boolean isEmpty() {
         return this.delegate.isEmpty();
      }

      public Set<K> keySet() {
         return new MutatabilityAwareSet(this.mutabilityOracle, this.delegate.keySet());
      }

      public V put(K var1, V var2) {
         this.mutabilityOracle.ensureMutable();
         Internal.checkNotNull(var1);
         Internal.checkNotNull(var2);
         return this.delegate.put(var1, var2);
      }

      public void putAll(Map<? extends K, ? extends V> var1) {
         this.mutabilityOracle.ensureMutable();
         Iterator var2 = var1.keySet().iterator();

         while(var2.hasNext()) {
            Object var3 = var2.next();
            Internal.checkNotNull(var3);
            Internal.checkNotNull(var1.get(var3));
         }

         this.delegate.putAll(var1);
      }

      public V remove(Object var1) {
         this.mutabilityOracle.ensureMutable();
         return this.delegate.remove(var1);
      }

      public int size() {
         return this.delegate.size();
      }

      public String toString() {
         return this.delegate.toString();
      }

      public Collection<V> values() {
         return new MutatabilityAwareCollection(this.mutabilityOracle, this.delegate.values());
      }

      private static class MutatabilityAwareCollection<E> implements Collection<E> {
         private final Collection<E> delegate;
         private final MutabilityOracle mutabilityOracle;

         MutatabilityAwareCollection(MutabilityOracle var1, Collection<E> var2) {
            this.mutabilityOracle = var1;
            this.delegate = var2;
         }

         public boolean add(E var1) {
            throw new UnsupportedOperationException();
         }

         public boolean addAll(Collection<? extends E> var1) {
            throw new UnsupportedOperationException();
         }

         public void clear() {
            this.mutabilityOracle.ensureMutable();
            this.delegate.clear();
         }

         public boolean contains(Object var1) {
            return this.delegate.contains(var1);
         }

         public boolean containsAll(Collection<?> var1) {
            return this.delegate.containsAll(var1);
         }

         public boolean equals(Object var1) {
            return this.delegate.equals(var1);
         }

         public int hashCode() {
            return this.delegate.hashCode();
         }

         public boolean isEmpty() {
            return this.delegate.isEmpty();
         }

         public Iterator<E> iterator() {
            return new MutatabilityAwareIterator(this.mutabilityOracle, this.delegate.iterator());
         }

         public boolean remove(Object var1) {
            this.mutabilityOracle.ensureMutable();
            return this.delegate.remove(var1);
         }

         public boolean removeAll(Collection<?> var1) {
            this.mutabilityOracle.ensureMutable();
            return this.delegate.removeAll(var1);
         }

         public boolean retainAll(Collection<?> var1) {
            this.mutabilityOracle.ensureMutable();
            return this.delegate.retainAll(var1);
         }

         public int size() {
            return this.delegate.size();
         }

         public Object[] toArray() {
            return this.delegate.toArray();
         }

         public <T> T[] toArray(T[] var1) {
            return this.delegate.toArray(var1);
         }

         public String toString() {
            return this.delegate.toString();
         }
      }

      private static class MutatabilityAwareIterator<E> implements Iterator<E> {
         private final Iterator<E> delegate;
         private final MutabilityOracle mutabilityOracle;

         MutatabilityAwareIterator(MutabilityOracle var1, Iterator<E> var2) {
            this.mutabilityOracle = var1;
            this.delegate = var2;
         }

         public boolean equals(Object var1) {
            return this.delegate.equals(var1);
         }

         public boolean hasNext() {
            return this.delegate.hasNext();
         }

         public int hashCode() {
            return this.delegate.hashCode();
         }

         public E next() {
            return this.delegate.next();
         }

         public void remove() {
            this.mutabilityOracle.ensureMutable();
            this.delegate.remove();
         }

         public String toString() {
            return this.delegate.toString();
         }
      }

      private static class MutatabilityAwareSet<E> implements Set<E> {
         private final Set<E> delegate;
         private final MutabilityOracle mutabilityOracle;

         MutatabilityAwareSet(MutabilityOracle var1, Set<E> var2) {
            this.mutabilityOracle = var1;
            this.delegate = var2;
         }

         public boolean add(E var1) {
            this.mutabilityOracle.ensureMutable();
            return this.delegate.add(var1);
         }

         public boolean addAll(Collection<? extends E> var1) {
            this.mutabilityOracle.ensureMutable();
            return this.delegate.addAll(var1);
         }

         public void clear() {
            this.mutabilityOracle.ensureMutable();
            this.delegate.clear();
         }

         public boolean contains(Object var1) {
            return this.delegate.contains(var1);
         }

         public boolean containsAll(Collection<?> var1) {
            return this.delegate.containsAll(var1);
         }

         public boolean equals(Object var1) {
            return this.delegate.equals(var1);
         }

         public int hashCode() {
            return this.delegate.hashCode();
         }

         public boolean isEmpty() {
            return this.delegate.isEmpty();
         }

         public Iterator<E> iterator() {
            return new MutatabilityAwareIterator(this.mutabilityOracle, this.delegate.iterator());
         }

         public boolean remove(Object var1) {
            this.mutabilityOracle.ensureMutable();
            return this.delegate.remove(var1);
         }

         public boolean removeAll(Collection<?> var1) {
            this.mutabilityOracle.ensureMutable();
            return this.delegate.removeAll(var1);
         }

         public boolean retainAll(Collection<?> var1) {
            this.mutabilityOracle.ensureMutable();
            return this.delegate.retainAll(var1);
         }

         public int size() {
            return this.delegate.size();
         }

         public Object[] toArray() {
            return this.delegate.toArray();
         }

         public <T> T[] toArray(T[] var1) {
            return this.delegate.toArray(var1);
         }

         public String toString() {
            return this.delegate.toString();
         }
      }
   }

   private static enum StorageMode {
      private static final StorageMode[] $VALUES;
      BOTH,
      LIST,
      MAP;

      static {
         StorageMode var2 = new StorageMode("MAP", 0);
         MAP = var2;
         StorageMode var0 = new StorageMode("LIST", 1);
         LIST = var0;
         StorageMode var1 = new StorageMode("BOTH", 2);
         BOTH = var1;
         $VALUES = new StorageMode[]{var2, var0, var1};
      }
   }
}
