package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

class SmallSortedMap<K extends Comparable<K>, V> extends AbstractMap<K, V> {
   private List<SmallSortedMap<K, V>.Entry> entryList;
   private boolean isImmutable;
   private volatile SmallSortedMap<K, V>.EntrySet lazyEntrySet;
   private final int maxArraySize;
   private Map<K, V> overflowEntries;

   private SmallSortedMap(int var1) {
      this.maxArraySize = var1;
      this.entryList = Collections.emptyList();
      this.overflowEntries = Collections.emptyMap();
   }

   // $FF: synthetic method
   SmallSortedMap(int var1, Object var2) {
      this(var1);
   }

   private int binarySearchInArray(K var1) {
      int var3 = this.entryList.size() - 1;
      int var2;
      if (var3 >= 0) {
         var2 = var1.compareTo(((Entry)this.entryList.get(var3)).getKey());
         if (var2 > 0) {
            return -(var3 + 2);
         }

         if (var2 == 0) {
            return var3;
         }
      }

      var2 = 0;

      while(var2 <= var3) {
         int var5 = (var2 + var3) / 2;
         int var4 = var1.compareTo(((Entry)this.entryList.get(var5)).getKey());
         if (var4 < 0) {
            var3 = var5 - 1;
         } else {
            if (var4 <= 0) {
               return var5;
            }

            var2 = var5 + 1;
         }
      }

      return -(var2 + 1);
   }

   private void checkMutable() {
      if (this.isImmutable) {
         throw new UnsupportedOperationException();
      }
   }

   private void ensureEntryArrayMutable() {
      this.checkMutable();
      if (this.entryList.isEmpty() && !(this.entryList instanceof ArrayList)) {
         this.entryList = new ArrayList(this.maxArraySize);
      }

   }

   private SortedMap<K, V> getOverflowEntriesMutable() {
      this.checkMutable();
      if (this.overflowEntries.isEmpty() && !(this.overflowEntries instanceof TreeMap)) {
         this.overflowEntries = new TreeMap();
      }

      return (SortedMap)this.overflowEntries;
   }

   static <FieldDescriptorType extends FieldSet.FieldDescriptorLite<FieldDescriptorType>> SmallSortedMap<FieldDescriptorType, Object> newFieldMap(int var0) {
      return new SmallSortedMap<FieldDescriptorType, Object>(var0) {
         public void makeImmutable() {
            if (!this.isImmutable()) {
               Map.Entry var2;
               for(int var1 = 0; var1 < this.getNumArrayEntries(); ++var1) {
                  var2 = this.getArrayEntryAt(var1);
                  if (((FieldSet.FieldDescriptorLite)var2.getKey()).isRepeated()) {
                     var2.setValue(Collections.unmodifiableList((List)var2.getValue()));
                  }
               }

               Iterator var3 = this.getOverflowEntries().iterator();

               while(var3.hasNext()) {
                  var2 = (Map.Entry)var3.next();
                  if (((FieldSet.FieldDescriptorLite)var2.getKey()).isRepeated()) {
                     var2.setValue(Collections.unmodifiableList((List)var2.getValue()));
                  }
               }
            }

            super.makeImmutable();
         }
      };
   }

   private V removeArrayEntryAt(int var1) {
      this.checkMutable();
      Object var2 = ((Entry)this.entryList.remove(var1)).getValue();
      if (!this.overflowEntries.isEmpty()) {
         Iterator var3 = this.getOverflowEntriesMutable().entrySet().iterator();
         this.entryList.add(new Entry(this, (Map.Entry)var3.next()));
         var3.remove();
      }

      return var2;
   }

   public void clear() {
      this.checkMutable();
      if (!this.entryList.isEmpty()) {
         this.entryList.clear();
      }

      if (!this.overflowEntries.isEmpty()) {
         this.overflowEntries.clear();
      }

   }

   public boolean containsKey(Object var1) {
      Comparable var3 = (Comparable)var1;
      boolean var2;
      if (this.binarySearchInArray(var3) < 0 && !this.overflowEntries.containsKey(var3)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public Set<Map.Entry<K, V>> entrySet() {
      if (this.lazyEntrySet == null) {
         this.lazyEntrySet = new EntrySet(this);
      }

      return this.lazyEntrySet;
   }

   public V get(Object var1) {
      Comparable var3 = (Comparable)var1;
      int var2 = this.binarySearchInArray(var3);
      return var2 >= 0 ? ((Entry)this.entryList.get(var2)).getValue() : this.overflowEntries.get(var3);
   }

   public Map.Entry<K, V> getArrayEntryAt(int var1) {
      return (Map.Entry)this.entryList.get(var1);
   }

   public int getNumArrayEntries() {
      return this.entryList.size();
   }

   public Iterable<Map.Entry<K, V>> getOverflowEntries() {
      Object var1;
      if (this.overflowEntries.isEmpty()) {
         var1 = SmallSortedMap.EmptySet.iterable();
      } else {
         var1 = this.overflowEntries.entrySet();
      }

      return (Iterable)var1;
   }

   public boolean isImmutable() {
      return this.isImmutable;
   }

   public void makeImmutable() {
      if (!this.isImmutable) {
         Map var1;
         if (this.overflowEntries.isEmpty()) {
            var1 = Collections.emptyMap();
         } else {
            var1 = Collections.unmodifiableMap(this.overflowEntries);
         }

         this.overflowEntries = var1;
         this.isImmutable = true;
      }

   }

   public V put(K var1, V var2) {
      this.checkMutable();
      int var3 = this.binarySearchInArray(var1);
      if (var3 >= 0) {
         return ((Entry)this.entryList.get(var3)).setValue(var2);
      } else {
         this.ensureEntryArrayMutable();
         int var5 = -(var3 + 1);
         if (var5 >= this.maxArraySize) {
            return this.getOverflowEntriesMutable().put(var1, var2);
         } else {
            var3 = this.entryList.size();
            int var4 = this.maxArraySize;
            if (var3 == var4) {
               Entry var6 = (Entry)this.entryList.remove(var4 - 1);
               this.getOverflowEntriesMutable().put(var6.getKey(), var6.getValue());
            }

            this.entryList.add(var5, new Entry(this, var1, var2));
            return null;
         }
      }
   }

   public V remove(Object var1) {
      this.checkMutable();
      Comparable var3 = (Comparable)var1;
      int var2 = this.binarySearchInArray(var3);
      if (var2 >= 0) {
         return this.removeArrayEntryAt(var2);
      } else {
         return this.overflowEntries.isEmpty() ? null : this.overflowEntries.remove(var3);
      }
   }

   public int size() {
      return this.entryList.size() + this.overflowEntries.size();
   }

   private static class EmptySet {
      private static final Iterable<Object> ITERABLE = new Iterable<Object>() {
         public Iterator<Object> iterator() {
            return SmallSortedMap.EmptySet.ITERATOR;
         }
      };
      private static final Iterator<Object> ITERATOR = new Iterator<Object>() {
         public boolean hasNext() {
            return false;
         }

         public Object next() {
            throw new NoSuchElementException();
         }

         public void remove() {
            throw new UnsupportedOperationException();
         }
      };

      static <T> Iterable<T> iterable() {
         return ITERABLE;
      }
   }

   private class Entry implements Comparable<SmallSortedMap<K, V>.Entry>, Map.Entry<K, V> {
      private final K key;
      final SmallSortedMap this$0;
      private V value;

      Entry(SmallSortedMap var1, Comparable var2, Object var3) {
         this.this$0 = var1;
         this.key = var2;
         this.value = var3;
      }

      Entry(SmallSortedMap var1, Map.Entry var2) {
         this(var1, (Comparable)var2.getKey(), var2.getValue());
      }

      private boolean equals(Object var1, Object var2) {
         boolean var3;
         if (var1 == null) {
            if (var2 == null) {
               var3 = true;
            } else {
               var3 = false;
            }
         } else {
            var3 = var1.equals(var2);
         }

         return var3;
      }

      public int compareTo(SmallSortedMap<K, V>.Entry var1) {
         return this.getKey().compareTo(var1.getKey());
      }

      public boolean equals(Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof Map.Entry)) {
            return false;
         } else {
            Map.Entry var3 = (Map.Entry)var1;
            if (!this.equals(this.key, var3.getKey()) || !this.equals(this.value, var3.getValue())) {
               var2 = false;
            }

            return var2;
         }
      }

      public K getKey() {
         return this.key;
      }

      public V getValue() {
         return this.value;
      }

      public int hashCode() {
         Comparable var3 = this.key;
         int var2 = 0;
         int var1;
         if (var3 == null) {
            var1 = 0;
         } else {
            var1 = var3.hashCode();
         }

         Object var4 = this.value;
         if (var4 != null) {
            var2 = var4.hashCode();
         }

         return var1 ^ var2;
      }

      public V setValue(V var1) {
         this.this$0.checkMutable();
         Object var2 = this.value;
         this.value = var1;
         return var2;
      }

      public String toString() {
         String var2 = String.valueOf(String.valueOf(this.key));
         String var1 = String.valueOf(String.valueOf(this.value));
         StringBuilder var3 = new StringBuilder(var2.length() + 1 + var1.length());
         var3.append(var2);
         var3.append("=");
         var3.append(var1);
         return var3.toString();
      }
   }

   private class EntryIterator implements Iterator<Map.Entry<K, V>> {
      private Iterator<Map.Entry<K, V>> lazyOverflowIterator;
      private boolean nextCalledBeforeRemove;
      private int pos;
      final SmallSortedMap this$0;

      private EntryIterator(SmallSortedMap var1) {
         this.this$0 = var1;
         this.pos = -1;
      }

      // $FF: synthetic method
      EntryIterator(SmallSortedMap var1, Object var2) {
         this(var1);
      }

      private Iterator<Map.Entry<K, V>> getOverflowIterator() {
         if (this.lazyOverflowIterator == null) {
            this.lazyOverflowIterator = this.this$0.overflowEntries.entrySet().iterator();
         }

         return this.lazyOverflowIterator;
      }

      public boolean hasNext() {
         int var1 = this.pos;
         boolean var3 = true;
         boolean var2 = var3;
         if (var1 + 1 >= this.this$0.entryList.size()) {
            if (this.getOverflowIterator().hasNext()) {
               var2 = var3;
            } else {
               var2 = false;
            }
         }

         return var2;
      }

      public Map.Entry<K, V> next() {
         this.nextCalledBeforeRemove = true;
         int var1 = this.pos + 1;
         this.pos = var1;
         return var1 < this.this$0.entryList.size() ? (Map.Entry)this.this$0.entryList.get(this.pos) : (Map.Entry)this.getOverflowIterator().next();
      }

      public void remove() {
         if (this.nextCalledBeforeRemove) {
            this.nextCalledBeforeRemove = false;
            this.this$0.checkMutable();
            if (this.pos < this.this$0.entryList.size()) {
               SmallSortedMap var2 = this.this$0;
               int var1 = this.pos--;
               var2.removeArrayEntryAt(var1);
            } else {
               this.getOverflowIterator().remove();
            }

         } else {
            throw new IllegalStateException("remove() was called before next()");
         }
      }
   }

   private class EntrySet extends AbstractSet<Map.Entry<K, V>> {
      final SmallSortedMap this$0;

      private EntrySet(SmallSortedMap var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      EntrySet(SmallSortedMap var1, Object var2) {
         this(var1);
      }

      public boolean add(Map.Entry<K, V> var1) {
         if (!this.contains(var1)) {
            this.this$0.put((Comparable)var1.getKey(), var1.getValue());
            return true;
         } else {
            return false;
         }
      }

      public void clear() {
         this.this$0.clear();
      }

      public boolean contains(Object var1) {
         Map.Entry var3 = (Map.Entry)var1;
         var1 = this.this$0.get(var3.getKey());
         Object var4 = var3.getValue();
         boolean var2;
         if (var1 == var4 || var1 != null && var1.equals(var4)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public Iterator<Map.Entry<K, V>> iterator() {
         return this.this$0.new EntryIterator(this.this$0);
      }

      public boolean remove(Object var1) {
         Map.Entry var2 = (Map.Entry)var1;
         if (this.contains(var2)) {
            this.this$0.remove(var2.getKey());
            return true;
         } else {
            return false;
         }
      }

      public int size() {
         return this.this$0.size();
      }
   }
}
