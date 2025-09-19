package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public class LinkedListMultimap<K, V> extends AbstractMultimap<K, V> implements ListMultimap<K, V>, Serializable {
   private static final long serialVersionUID = 0L;
   @NullableDecl
   private transient Node<K, V> head;
   private transient Map<K, KeyList<K, V>> keyToKeyList;
   private transient int modCount;
   private transient int size;
   @NullableDecl
   private transient Node<K, V> tail;

   LinkedListMultimap() {
      this(12);
   }

   private LinkedListMultimap(int var1) {
      this.keyToKeyList = Platform.newHashMapWithExpectedSize(var1);
   }

   private LinkedListMultimap(Multimap<? extends K, ? extends V> var1) {
      this(var1.keySet().size());
      this.putAll(var1);
   }

   // $FF: synthetic method
   static int access$900(LinkedListMultimap var0) {
      return var0.size;
   }

   private Node<K, V> addNode(@NullableDecl K var1, @NullableDecl V var2, @NullableDecl Node<K, V> var3) {
      Node var6 = new Node(var1, var2);
      if (this.head == null) {
         this.tail = var6;
         this.head = var6;
         this.keyToKeyList.put(var1, new KeyList(var6));
         ++this.modCount;
      } else if (var3 == null) {
         this.tail.next = var6;
         var6.previous = this.tail;
         this.tail = var6;
         KeyList var7 = (KeyList)this.keyToKeyList.get(var1);
         if (var7 == null) {
            this.keyToKeyList.put(var1, new KeyList(var6));
            ++this.modCount;
         } else {
            ++var7.count;
            Node var5 = var7.tail;
            var5.nextSibling = var6;
            var6.previousSibling = var5;
            var7.tail = var6;
         }
      } else {
         KeyList var4 = (KeyList)this.keyToKeyList.get(var1);
         ++var4.count;
         var6.previous = var3.previous;
         var6.previousSibling = var3.previousSibling;
         var6.next = var3;
         var6.nextSibling = var3;
         if (var3.previousSibling == null) {
            ((KeyList)this.keyToKeyList.get(var1)).head = var6;
         } else {
            var3.previousSibling.nextSibling = var6;
         }

         if (var3.previous == null) {
            this.head = var6;
         } else {
            var3.previous.next = var6;
         }

         var3.previous = var6;
         var3.previousSibling = var6;
      }

      ++this.size;
      return var6;
   }

   private static void checkElement(@NullableDecl Object var0) {
      if (var0 == null) {
         throw new NoSuchElementException();
      }
   }

   public static <K, V> LinkedListMultimap<K, V> create() {
      return new LinkedListMultimap();
   }

   public static <K, V> LinkedListMultimap<K, V> create(int var0) {
      return new LinkedListMultimap(var0);
   }

   public static <K, V> LinkedListMultimap<K, V> create(Multimap<? extends K, ? extends V> var0) {
      return new LinkedListMultimap(var0);
   }

   private List<V> getCopy(@NullableDecl Object var1) {
      return Collections.unmodifiableList(Lists.newArrayList((Iterator)(new ValueForKeyIterator(this, var1))));
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      this.keyToKeyList = CompactLinkedHashMap.create();
      int var3 = var1.readInt();

      for(int var2 = 0; var2 < var3; ++var2) {
         this.put(var1.readObject(), var1.readObject());
      }

   }

   private void removeAllNodes(@NullableDecl Object var1) {
      Iterators.clear(new ValueForKeyIterator(this, var1));
   }

   private void removeNode(Node<K, V> var1) {
      if (var1.previous != null) {
         var1.previous.next = var1.next;
      } else {
         this.head = var1.next;
      }

      if (var1.next != null) {
         var1.next.previous = var1.previous;
      } else {
         this.tail = var1.previous;
      }

      if (var1.previousSibling == null && var1.nextSibling == null) {
         ((KeyList)this.keyToKeyList.remove(var1.key)).count = 0;
         ++this.modCount;
      } else {
         KeyList var2 = (KeyList)this.keyToKeyList.get(var1.key);
         --var2.count;
         if (var1.previousSibling == null) {
            var2.head = var1.nextSibling;
         } else {
            var1.previousSibling.nextSibling = var1.nextSibling;
         }

         if (var1.nextSibling == null) {
            var2.tail = var1.previousSibling;
         } else {
            var1.nextSibling.previousSibling = var1.previousSibling;
         }
      }

      --this.size;
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeInt(this.size());
      Iterator var2 = this.entries().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         var1.writeObject(var3.getKey());
         var1.writeObject(var3.getValue());
      }

   }

   public void clear() {
      this.head = null;
      this.tail = null;
      this.keyToKeyList.clear();
      this.size = 0;
      ++this.modCount;
   }

   public boolean containsKey(@NullableDecl Object var1) {
      return this.keyToKeyList.containsKey(var1);
   }

   public boolean containsValue(@NullableDecl Object var1) {
      return this.values().contains(var1);
   }

   Map<K, Collection<V>> createAsMap() {
      return new Multimaps.AsMap(this);
   }

   List<Map.Entry<K, V>> createEntries() {
      return new LinkedListMultimap$1EntriesImpl(this);
   }

   Set<K> createKeySet() {
      return new LinkedListMultimap$1KeySetImpl(this);
   }

   Multiset<K> createKeys() {
      return new Multimaps.Keys(this);
   }

   List<V> createValues() {
      return new LinkedListMultimap$1ValuesImpl(this);
   }

   public List<Map.Entry<K, V>> entries() {
      return (List)super.entries();
   }

   Iterator<Map.Entry<K, V>> entryIterator() {
      throw new AssertionError("should never be called");
   }

   public List<V> get(@NullableDecl K var1) {
      return new AbstractSequentialList<V>(this, var1) {
         final LinkedListMultimap this$0;
         final Object val$key;

         {
            this.this$0 = var1;
            this.val$key = var2;
         }

         public ListIterator<V> listIterator(int var1) {
            return this.this$0.new ValueForKeyIterator(this.this$0, this.val$key, var1);
         }

         public int size() {
            KeyList var2 = (KeyList)this.this$0.keyToKeyList.get(this.val$key);
            int var1;
            if (var2 == null) {
               var1 = 0;
            } else {
               var1 = var2.count;
            }

            return var1;
         }
      };
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.head == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean put(@NullableDecl K var1, @NullableDecl V var2) {
      this.addNode(var1, var2, (Node)null);
      return true;
   }

   public List<V> removeAll(@NullableDecl Object var1) {
      List var2 = this.getCopy(var1);
      this.removeAllNodes(var1);
      return var2;
   }

   public List<V> replaceValues(@NullableDecl K var1, Iterable<? extends V> var2) {
      List var3 = this.getCopy(var1);
      ValueForKeyIterator var4 = new ValueForKeyIterator(this, var1);
      Iterator var5 = var2.iterator();

      while(var4.hasNext() && var5.hasNext()) {
         var4.next();
         var4.set(var5.next());
      }

      while(var4.hasNext()) {
         var4.next();
         var4.remove();
      }

      while(var5.hasNext()) {
         var4.add(var5.next());
      }

      return var3;
   }

   public int size() {
      return this.size;
   }

   public List<V> values() {
      return (List)super.values();
   }

   private class DistinctKeyIterator implements Iterator<K> {
      @NullableDecl
      Node<K, V> current;
      int expectedModCount;
      Node<K, V> next;
      final Set<K> seenKeys;
      final LinkedListMultimap this$0;

      private DistinctKeyIterator(LinkedListMultimap var1) {
         this.this$0 = var1;
         this.seenKeys = Sets.newHashSetWithExpectedSize(var1.keySet().size());
         this.next = var1.head;
         this.expectedModCount = var1.modCount;
      }

      // $FF: synthetic method
      DistinctKeyIterator(LinkedListMultimap var1, Object var2) {
         this(var1);
      }

      private void checkForConcurrentModification() {
         if (this.this$0.modCount != this.expectedModCount) {
            throw new ConcurrentModificationException();
         }
      }

      public boolean hasNext() {
         this.checkForConcurrentModification();
         boolean var1;
         if (this.next != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public K next() {
         this.checkForConcurrentModification();
         LinkedListMultimap.checkElement(this.next);
         Node var1 = this.next;
         this.current = var1;
         this.seenKeys.add(var1.key);

         do {
            var1 = this.next.next;
            this.next = var1;
         } while(var1 != null && !this.seenKeys.add(var1.key));

         return this.current.key;
      }

      public void remove() {
         this.checkForConcurrentModification();
         boolean var1;
         if (this.current != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         CollectPreconditions.checkRemove(var1);
         this.this$0.removeAllNodes(this.current.key);
         this.current = null;
         this.expectedModCount = this.this$0.modCount;
      }
   }

   private static class KeyList<K, V> {
      int count;
      Node<K, V> head;
      Node<K, V> tail;

      KeyList(Node<K, V> var1) {
         this.head = var1;
         this.tail = var1;
         var1.previousSibling = null;
         var1.nextSibling = null;
         this.count = 1;
      }
   }

   private static final class Node<K, V> extends AbstractMapEntry<K, V> {
      @NullableDecl
      final K key;
      @NullableDecl
      Node<K, V> next;
      @NullableDecl
      Node<K, V> nextSibling;
      @NullableDecl
      Node<K, V> previous;
      @NullableDecl
      Node<K, V> previousSibling;
      @NullableDecl
      V value;

      Node(@NullableDecl K var1, @NullableDecl V var2) {
         this.key = var1;
         this.value = var2;
      }

      public K getKey() {
         return this.key;
      }

      public V getValue() {
         return this.value;
      }

      public V setValue(@NullableDecl V var1) {
         Object var2 = this.value;
         this.value = var1;
         return var2;
      }
   }

   private class NodeIterator implements ListIterator<Map.Entry<K, V>> {
      @NullableDecl
      Node<K, V> current;
      int expectedModCount;
      @NullableDecl
      Node<K, V> next;
      int nextIndex;
      @NullableDecl
      Node<K, V> previous;
      final LinkedListMultimap this$0;

      NodeIterator(LinkedListMultimap var1, int var2) {
         this.this$0 = var1;
         this.expectedModCount = var1.modCount;
         int var3 = var1.size();
         Preconditions.checkPositionIndex(var2, var3);
         if (var2 >= var3 / 2) {
            this.previous = var1.tail;

            for(this.nextIndex = var3; var2 < var3; ++var2) {
               this.previous();
            }
         } else {
            for(this.next = var1.head; var2 > 0; --var2) {
               this.next();
            }
         }

         this.current = null;
      }

      private void checkForConcurrentModification() {
         if (this.this$0.modCount != this.expectedModCount) {
            throw new ConcurrentModificationException();
         }
      }

      public void add(Map.Entry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      public boolean hasNext() {
         this.checkForConcurrentModification();
         boolean var1;
         if (this.next != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasPrevious() {
         this.checkForConcurrentModification();
         boolean var1;
         if (this.previous != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Node<K, V> next() {
         this.checkForConcurrentModification();
         LinkedListMultimap.checkElement(this.next);
         Node var1 = this.next;
         this.current = var1;
         this.previous = var1;
         this.next = var1.next;
         ++this.nextIndex;
         return this.current;
      }

      public int nextIndex() {
         return this.nextIndex;
      }

      public Node<K, V> previous() {
         this.checkForConcurrentModification();
         LinkedListMultimap.checkElement(this.previous);
         Node var1 = this.previous;
         this.current = var1;
         this.next = var1;
         this.previous = var1.previous;
         --this.nextIndex;
         return this.current;
      }

      public int previousIndex() {
         return this.nextIndex - 1;
      }

      public void remove() {
         this.checkForConcurrentModification();
         boolean var1;
         if (this.current != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         CollectPreconditions.checkRemove(var1);
         Node var2 = this.current;
         if (var2 != this.next) {
            this.previous = var2.previous;
            --this.nextIndex;
         } else {
            this.next = var2.next;
         }

         this.this$0.removeNode(this.current);
         this.current = null;
         this.expectedModCount = this.this$0.modCount;
      }

      public void set(Map.Entry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      void setValue(V var1) {
         boolean var2;
         if (this.current != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkState(var2);
         this.current.value = var1;
      }
   }

   private class ValueForKeyIterator implements ListIterator<V> {
      @NullableDecl
      Node<K, V> current;
      @NullableDecl
      final Object key;
      @NullableDecl
      Node<K, V> next;
      int nextIndex;
      @NullableDecl
      Node<K, V> previous;
      final LinkedListMultimap this$0;

      ValueForKeyIterator(@NullableDecl LinkedListMultimap var1, Object var2) {
         this.this$0 = var1;
         this.key = var2;
         KeyList var3 = (KeyList)var1.keyToKeyList.get(var2);
         Node var4;
         if (var3 == null) {
            var4 = null;
         } else {
            var4 = var3.head;
         }

         this.next = var4;
      }

      public ValueForKeyIterator(@NullableDecl LinkedListMultimap var1, Object var2, int var3) {
         this.this$0 = var1;
         KeyList var5 = (KeyList)var1.keyToKeyList.get(var2);
         int var4;
         if (var5 == null) {
            var4 = 0;
         } else {
            var4 = var5.count;
         }

         Preconditions.checkPositionIndex(var3, var4);
         Node var6;
         if (var3 >= var4 / 2) {
            if (var5 == null) {
               var6 = null;
            } else {
               var6 = var5.tail;
            }

            this.previous = var6;

            for(this.nextIndex = var4; var3 < var4; ++var3) {
               this.previous();
            }
         } else {
            if (var5 == null) {
               var6 = null;
            } else {
               var6 = var5.head;
            }

            for(this.next = var6; var3 > 0; --var3) {
               this.next();
            }
         }

         this.key = var2;
         this.current = null;
      }

      public void add(V var1) {
         this.previous = this.this$0.addNode(this.key, var1, this.next);
         ++this.nextIndex;
         this.current = null;
      }

      public boolean hasNext() {
         boolean var1;
         if (this.next != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasPrevious() {
         boolean var1;
         if (this.previous != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public V next() {
         LinkedListMultimap.checkElement(this.next);
         Node var1 = this.next;
         this.current = var1;
         this.previous = var1;
         this.next = var1.nextSibling;
         ++this.nextIndex;
         return this.current.value;
      }

      public int nextIndex() {
         return this.nextIndex;
      }

      public V previous() {
         LinkedListMultimap.checkElement(this.previous);
         Node var1 = this.previous;
         this.current = var1;
         this.next = var1;
         this.previous = var1.previousSibling;
         --this.nextIndex;
         return this.current.value;
      }

      public int previousIndex() {
         return this.nextIndex - 1;
      }

      public void remove() {
         boolean var1;
         if (this.current != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         CollectPreconditions.checkRemove(var1);
         Node var2 = this.current;
         if (var2 != this.next) {
            this.previous = var2.previousSibling;
            --this.nextIndex;
         } else {
            this.next = var2.nextSibling;
         }

         this.this$0.removeNode(this.current);
         this.current = null;
      }

      public void set(V var1) {
         boolean var2;
         if (this.current != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkState(var2);
         this.current.value = var1;
      }
   }
}
