package org.mockito.internal.util.concurrent;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

public class WeakConcurrentMap<K, V> extends ReferenceQueue<K> implements Runnable, Iterable<Map.Entry<K, V>> {
   private static final AtomicLong ID = new AtomicLong();
   public final ConcurrentMap<WeakKey<K>, V> target = new ConcurrentHashMap();
   private final Thread thread;

   public WeakConcurrentMap(boolean var1) {
      if (var1) {
         Thread var4 = new Thread(this);
         this.thread = var4;
         long var2 = ID.getAndIncrement();
         StringBuilder var5 = new StringBuilder();
         var5.append("weak-ref-cleaner-");
         var5.append(var2);
         var4.setName(var5.toString());
         var4.setPriority(1);
         var4.setDaemon(true);
         var4.start();
      } else {
         this.thread = null;
      }

   }

   public int approximateSize() {
      return this.target.size();
   }

   public void clear() {
      this.target.clear();
   }

   public boolean containsKey(K var1) {
      Objects.requireNonNull(var1);
      return this.target.containsKey(new LatentKey(var1));
   }

   protected V defaultValue(K var1) {
      return null;
   }

   public void expungeStaleEntries() {
      while(true) {
         Reference var1 = this.poll();
         if (var1 == null) {
            return;
         }

         this.target.remove(var1);
      }
   }

   public V get(K var1) {
      Objects.requireNonNull(var1);
      Object var3 = this.target.get(new LatentKey(var1));
      Object var2 = var3;
      if (var3 == null) {
         var3 = this.defaultValue(var1);
         var2 = var3;
         if (var3 != null) {
            var1 = this.target.putIfAbsent(new WeakKey(var1, this), var3);
            var2 = var3;
            if (var1 != null) {
               var2 = var1;
            }
         }
      }

      return var2;
   }

   public Thread getCleanerThread() {
      return this.thread;
   }

   public Iterator<Map.Entry<K, V>> iterator() {
      return new EntryIterator(this, this.target.entrySet().iterator(), (WeakConcurrentMap$EntryIterator-IA)null);
   }

   public V put(K var1, V var2) {
      if (var1 != null && var2 != null) {
         return this.target.put(new WeakKey(var1, this), var2);
      } else {
         throw null;
      }
   }

   public V remove(K var1) {
      Objects.requireNonNull(var1);
      return this.target.remove(new LatentKey(var1));
   }

   public void run() {
      while(true) {
         try {
            this.target.remove(this.remove());
         } catch (InterruptedException var2) {
            this.clear();
            return;
         }
      }
   }

   private class EntryIterator implements Iterator<Map.Entry<K, V>> {
      private final Iterator<Map.Entry<WeakKey<K>, V>> iterator;
      private Map.Entry<WeakKey<K>, V> nextEntry;
      private K nextKey;
      final WeakConcurrentMap this$0;

      private EntryIterator(WeakConcurrentMap var1, Iterator var2) {
         this.this$0 = var1;
         this.iterator = var2;
         this.findNext();
      }

      // $FF: synthetic method
      EntryIterator(WeakConcurrentMap var1, Iterator var2, WeakConcurrentMap$EntryIterator-IA var3) {
         this(var1, var2);
      }

      private void findNext() {
         while(true) {
            if (this.iterator.hasNext()) {
               Map.Entry var1 = (Map.Entry)this.iterator.next();
               this.nextEntry = var1;
               Object var2 = ((WeakKey)var1.getKey()).get();
               this.nextKey = var2;
               if (var2 == null) {
                  continue;
               }

               return;
            }

            this.nextEntry = null;
            this.nextKey = null;
            return;
         }
      }

      public boolean hasNext() {
         boolean var1;
         if (this.nextKey != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Map.Entry<K, V> next() {
         Object var1 = this.nextKey;
         if (var1 != null) {
            SimpleEntry var4;
            try {
               var4 = this.this$0.new SimpleEntry(this.this$0, var1, this.nextEntry, (WeakConcurrentMap$SimpleEntry-IA)null);
            } finally {
               this.findNext();
            }

            return var4;
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         throw new UnsupportedOperationException();
      }
   }

   private static class LatentKey<T> {
      private final int hashCode;
      final T key;

      LatentKey(T var1) {
         this.key = var1;
         this.hashCode = System.identityHashCode(var1);
      }

      public boolean equals(Object var1) {
         boolean var4 = var1 instanceof LatentKey;
         boolean var2 = true;
         boolean var3 = true;
         if (var4) {
            if (((LatentKey)var1).key == this.key) {
               var2 = var3;
            } else {
               var2 = false;
            }

            return var2;
         } else {
            if (((WeakKey)var1).get() != this.key) {
               var2 = false;
            }

            return var2;
         }
      }

      public int hashCode() {
         return this.hashCode;
      }
   }

   private class SimpleEntry implements Map.Entry<K, V> {
      final Map.Entry<WeakKey<K>, V> entry;
      private final K key;
      final WeakConcurrentMap this$0;

      private SimpleEntry(WeakConcurrentMap var1, Object var2, Map.Entry var3) {
         this.this$0 = var1;
         this.key = var2;
         this.entry = var3;
      }

      // $FF: synthetic method
      SimpleEntry(WeakConcurrentMap var1, Object var2, Map.Entry var3, WeakConcurrentMap$SimpleEntry-IA var4) {
         this(var1, var2, var3);
      }

      public K getKey() {
         return this.key;
      }

      public V getValue() {
         return this.entry.getValue();
      }

      public V setValue(V var1) {
         Objects.requireNonNull(var1);
         return this.entry.setValue(var1);
      }
   }

   private static class WeakKey<T> extends WeakReference<T> {
      private final int hashCode;

      WeakKey(T var1, ReferenceQueue<? super T> var2) {
         super(var1, var2);
         this.hashCode = System.identityHashCode(var1);
      }

      public boolean equals(Object var1) {
         boolean var4 = var1 instanceof LatentKey;
         boolean var3 = true;
         boolean var2 = true;
         if (var4) {
            if (((LatentKey)var1).key != this.get()) {
               var2 = false;
            }

            return var2;
         } else {
            if (((WeakKey)var1).get() == this.get()) {
               var2 = var3;
            } else {
               var2 = false;
            }

            return var2;
         }
      }

      public int hashCode() {
         return this.hashCode;
      }
   }

   public static class WithInlinedExpunction<K, V> extends WeakConcurrentMap<K, V> {
      public WithInlinedExpunction() {
         super(false);
      }

      public int approximateSize() {
         this.expungeStaleEntries();
         return super.approximateSize();
      }

      public boolean containsKey(K var1) {
         this.expungeStaleEntries();
         return super.containsKey(var1);
      }

      public V get(K var1) {
         this.expungeStaleEntries();
         return super.get(var1);
      }

      public Iterator<Map.Entry<K, V>> iterator() {
         this.expungeStaleEntries();
         return super.iterator();
      }

      public V put(K var1, V var2) {
         this.expungeStaleEntries();
         return super.put(var1, var2);
      }

      public V remove(K var1) {
         this.expungeStaleEntries();
         return super.remove(var1);
      }
   }
}
