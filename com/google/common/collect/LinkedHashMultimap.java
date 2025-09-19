package com.google.common.collect;

import com.google.common.base.Objects;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class LinkedHashMultimap<K, V> extends LinkedHashMultimapGwtSerializationDependencies<K, V> {
   private static final int DEFAULT_KEY_CAPACITY = 16;
   private static final int DEFAULT_VALUE_SET_CAPACITY = 2;
   static final double VALUE_SET_LOAD_FACTOR = 1.0;
   private static final long serialVersionUID = 1L;
   private transient ValueEntry<K, V> multimapHeaderEntry;
   transient int valueSetCapacity = 2;

   private LinkedHashMultimap(int var1, int var2) {
      super(Platform.newLinkedHashMapWithExpectedSize(var1));
      CollectPreconditions.checkNonnegative(var2, "expectedValuesPerKey");
      this.valueSetCapacity = var2;
      ValueEntry var3 = new ValueEntry((Object)null, (Object)null, 0, (ValueEntry)null);
      this.multimapHeaderEntry = var3;
      succeedsInMultimap(var3, var3);
   }

   public static <K, V> LinkedHashMultimap<K, V> create() {
      return new LinkedHashMultimap(16, 2);
   }

   public static <K, V> LinkedHashMultimap<K, V> create(int var0, int var1) {
      return new LinkedHashMultimap(Maps.capacity(var0), Maps.capacity(var1));
   }

   public static <K, V> LinkedHashMultimap<K, V> create(Multimap<? extends K, ? extends V> var0) {
      LinkedHashMultimap var1 = create(var0.keySet().size(), 2);
      var1.putAll(var0);
      return var1;
   }

   private static <K, V> void deleteFromMultimap(ValueEntry<K, V> var0) {
      succeedsInMultimap(var0.getPredecessorInMultimap(), var0.getSuccessorInMultimap());
   }

   private static <K, V> void deleteFromValueSet(ValueSetLink<K, V> var0) {
      succeedsInValueSet(var0.getPredecessorInValueSet(), var0.getSuccessorInValueSet());
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      byte var3 = 0;
      ValueEntry var5 = new ValueEntry((Object)null, (Object)null, 0, (ValueEntry)null);
      this.multimapHeaderEntry = var5;
      succeedsInMultimap(var5, var5);
      this.valueSetCapacity = 2;
      int var4 = var1.readInt();
      Map var8 = Platform.newLinkedHashMapWithExpectedSize(12);

      int var2;
      Object var6;
      for(var2 = 0; var2 < var4; ++var2) {
         var6 = var1.readObject();
         var8.put(var6, this.createCollection(var6));
      }

      var4 = var1.readInt();

      for(var2 = var3; var2 < var4; ++var2) {
         Object var7 = var1.readObject();
         var6 = var1.readObject();
         ((Collection)var8.get(var7)).add(var6);
      }

      this.setMap(var8);
   }

   private static <K, V> void succeedsInMultimap(ValueEntry<K, V> var0, ValueEntry<K, V> var1) {
      var0.setSuccessorInMultimap(var1);
      var1.setPredecessorInMultimap(var0);
   }

   private static <K, V> void succeedsInValueSet(ValueSetLink<K, V> var0, ValueSetLink<K, V> var1) {
      var0.setSuccessorInValueSet(var1);
      var1.setPredecessorInValueSet(var0);
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeInt(this.keySet().size());
      Iterator var2 = this.keySet().iterator();

      while(var2.hasNext()) {
         var1.writeObject(var2.next());
      }

      var1.writeInt(this.size());
      var2 = this.entries().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         var1.writeObject(var3.getKey());
         var1.writeObject(var3.getValue());
      }

   }

   public void clear() {
      super.clear();
      ValueEntry var1 = this.multimapHeaderEntry;
      succeedsInMultimap(var1, var1);
   }

   Collection<V> createCollection(K var1) {
      return new ValueSet(this, var1, this.valueSetCapacity);
   }

   Set<V> createCollection() {
      return Platform.newLinkedHashSetWithExpectedSize(this.valueSetCapacity);
   }

   public Set<Map.Entry<K, V>> entries() {
      return super.entries();
   }

   Iterator<Map.Entry<K, V>> entryIterator() {
      return new Iterator<Map.Entry<K, V>>(this) {
         ValueEntry<K, V> nextEntry;
         final LinkedHashMultimap this$0;
         @NullableDecl
         ValueEntry<K, V> toRemove;

         {
            this.this$0 = var1;
            this.nextEntry = var1.multimapHeaderEntry.successorInMultimap;
         }

         public boolean hasNext() {
            boolean var1;
            if (this.nextEntry != this.this$0.multimapHeaderEntry) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public Map.Entry<K, V> next() {
            if (this.hasNext()) {
               ValueEntry var1 = this.nextEntry;
               this.toRemove = var1;
               this.nextEntry = var1.successorInMultimap;
               return var1;
            } else {
               throw new NoSuchElementException();
            }
         }

         public void remove() {
            boolean var1;
            if (this.toRemove != null) {
               var1 = true;
            } else {
               var1 = false;
            }

            CollectPreconditions.checkRemove(var1);
            this.this$0.remove(this.toRemove.getKey(), this.toRemove.getValue());
            this.toRemove = null;
         }
      };
   }

   public Set<K> keySet() {
      return super.keySet();
   }

   public Set<V> replaceValues(@NullableDecl K var1, Iterable<? extends V> var2) {
      return super.replaceValues(var1, var2);
   }

   Iterator<V> valueIterator() {
      return Maps.valueIterator(this.entryIterator());
   }

   public Collection<V> values() {
      return super.values();
   }

   static final class ValueEntry<K, V> extends ImmutableEntry<K, V> implements ValueSetLink<K, V> {
      @NullableDecl
      ValueEntry<K, V> nextInValueBucket;
      @NullableDecl
      ValueEntry<K, V> predecessorInMultimap;
      @NullableDecl
      ValueSetLink<K, V> predecessorInValueSet;
      final int smearedValueHash;
      @NullableDecl
      ValueEntry<K, V> successorInMultimap;
      @NullableDecl
      ValueSetLink<K, V> successorInValueSet;

      ValueEntry(@NullableDecl K var1, @NullableDecl V var2, int var3, @NullableDecl ValueEntry<K, V> var4) {
         super(var1, var2);
         this.smearedValueHash = var3;
         this.nextInValueBucket = var4;
      }

      public ValueEntry<K, V> getPredecessorInMultimap() {
         return this.predecessorInMultimap;
      }

      public ValueSetLink<K, V> getPredecessorInValueSet() {
         return this.predecessorInValueSet;
      }

      public ValueEntry<K, V> getSuccessorInMultimap() {
         return this.successorInMultimap;
      }

      public ValueSetLink<K, V> getSuccessorInValueSet() {
         return this.successorInValueSet;
      }

      boolean matchesValue(@NullableDecl Object var1, int var2) {
         boolean var3;
         if (this.smearedValueHash == var2 && Objects.equal(this.getValue(), var1)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public void setPredecessorInMultimap(ValueEntry<K, V> var1) {
         this.predecessorInMultimap = var1;
      }

      public void setPredecessorInValueSet(ValueSetLink<K, V> var1) {
         this.predecessorInValueSet = var1;
      }

      public void setSuccessorInMultimap(ValueEntry<K, V> var1) {
         this.successorInMultimap = var1;
      }

      public void setSuccessorInValueSet(ValueSetLink<K, V> var1) {
         this.successorInValueSet = var1;
      }
   }

   final class ValueSet extends Sets.ImprovedAbstractSet<V> implements ValueSetLink<K, V> {
      private ValueSetLink<K, V> firstEntry;
      ValueEntry<K, V>[] hashTable;
      private final K key;
      private ValueSetLink<K, V> lastEntry;
      private int modCount;
      private int size;
      final LinkedHashMultimap this$0;

      ValueSet(LinkedHashMultimap var1, Object var2, int var3) {
         this.this$0 = var1;
         this.size = 0;
         this.modCount = 0;
         this.key = var2;
         this.firstEntry = this;
         this.lastEntry = this;
         this.hashTable = new ValueEntry[Hashing.closedTableSize(var3, 1.0)];
      }

      private int mask() {
         return this.hashTable.length - 1;
      }

      private void rehashIfNecessary() {
         if (Hashing.needsResizing(this.size, this.hashTable.length, 1.0)) {
            int var1 = this.hashTable.length * 2;
            ValueEntry[] var4 = new ValueEntry[var1];
            this.hashTable = var4;

            for(ValueSetLink var3 = this.firstEntry; var3 != this; var3 = var3.getSuccessorInValueSet()) {
               ValueEntry var5 = (ValueEntry)var3;
               int var2 = var5.smearedValueHash & var1 - 1;
               var5.nextInValueBucket = var4[var2];
               var4[var2] = var5;
            }
         }

      }

      public boolean add(@NullableDecl V var1) {
         int var2 = Hashing.smearedHash(var1);
         int var3 = this.mask() & var2;
         ValueEntry var5 = this.hashTable[var3];

         for(ValueEntry var4 = var5; var4 != null; var4 = var4.nextInValueBucket) {
            if (var4.matchesValue(var1, var2)) {
               return false;
            }
         }

         ValueEntry var6 = new ValueEntry(this.key, var1, var2, var5);
         LinkedHashMultimap.succeedsInValueSet(this.lastEntry, var6);
         LinkedHashMultimap.succeedsInValueSet(var6, this);
         LinkedHashMultimap.succeedsInMultimap(this.this$0.multimapHeaderEntry.getPredecessorInMultimap(), var6);
         LinkedHashMultimap.succeedsInMultimap(var6, this.this$0.multimapHeaderEntry);
         this.hashTable[var3] = var6;
         ++this.size;
         ++this.modCount;
         this.rehashIfNecessary();
         return true;
      }

      public void clear() {
         Arrays.fill(this.hashTable, (Object)null);
         this.size = 0;

         for(ValueSetLink var1 = this.firstEntry; var1 != this; var1 = var1.getSuccessorInValueSet()) {
            LinkedHashMultimap.deleteFromMultimap((ValueEntry)var1);
         }

         LinkedHashMultimap.succeedsInValueSet(this, this);
         ++this.modCount;
      }

      public boolean contains(@NullableDecl Object var1) {
         int var2 = Hashing.smearedHash(var1);

         for(ValueEntry var3 = this.hashTable[this.mask() & var2]; var3 != null; var3 = var3.nextInValueBucket) {
            if (var3.matchesValue(var1, var2)) {
               return true;
            }
         }

         return false;
      }

      public ValueSetLink<K, V> getPredecessorInValueSet() {
         return this.lastEntry;
      }

      public ValueSetLink<K, V> getSuccessorInValueSet() {
         return this.firstEntry;
      }

      public Iterator<V> iterator() {
         return new Iterator<V>(this) {
            int expectedModCount;
            ValueSetLink<K, V> nextEntry;
            final ValueSet this$1;
            @NullableDecl
            ValueEntry<K, V> toRemove;

            {
               this.this$1 = var1;
               this.nextEntry = var1.firstEntry;
               this.expectedModCount = var1.modCount;
            }

            private void checkForComodification() {
               if (this.this$1.modCount != this.expectedModCount) {
                  throw new ConcurrentModificationException();
               }
            }

            public boolean hasNext() {
               this.checkForComodification();
               boolean var1;
               if (this.nextEntry != this.this$1) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public V next() {
               if (this.hasNext()) {
                  ValueEntry var1 = (ValueEntry)this.nextEntry;
                  Object var2 = var1.getValue();
                  this.toRemove = var1;
                  this.nextEntry = var1.getSuccessorInValueSet();
                  return var2;
               } else {
                  throw new NoSuchElementException();
               }
            }

            public void remove() {
               this.checkForComodification();
               boolean var1;
               if (this.toRemove != null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               CollectPreconditions.checkRemove(var1);
               this.this$1.remove(this.toRemove.getValue());
               this.expectedModCount = this.this$1.modCount;
               this.toRemove = null;
            }
         };
      }

      public boolean remove(@NullableDecl Object var1) {
         int var3 = Hashing.smearedHash(var1);
         int var2 = this.mask() & var3;
         ValueEntry var4 = this.hashTable[var2];

         ValueEntry var6;
         for(ValueEntry var5 = null; var4 != null; var4 = var6) {
            if (var4.matchesValue(var1, var3)) {
               if (var5 == null) {
                  this.hashTable[var2] = var4.nextInValueBucket;
               } else {
                  var5.nextInValueBucket = var4.nextInValueBucket;
               }

               LinkedHashMultimap.deleteFromValueSet(var4);
               LinkedHashMultimap.deleteFromMultimap(var4);
               --this.size;
               ++this.modCount;
               return true;
            }

            var6 = var4.nextInValueBucket;
            var5 = var4;
         }

         return false;
      }

      public void setPredecessorInValueSet(ValueSetLink<K, V> var1) {
         this.lastEntry = var1;
      }

      public void setSuccessorInValueSet(ValueSetLink<K, V> var1) {
         this.firstEntry = var1;
      }

      public int size() {
         return this.size;
      }
   }

   private interface ValueSetLink<K, V> {
      ValueSetLink<K, V> getPredecessorInValueSet();

      ValueSetLink<K, V> getSuccessorInValueSet();

      void setPredecessorInValueSet(ValueSetLink<K, V> var1);

      void setSuccessorInValueSet(ValueSetLink<K, V> var1);
   }
}
