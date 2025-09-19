package org.mockito.internal.util.concurrent;

import java.util.Iterator;
import java.util.Map;

public class WeakConcurrentSet<V> implements Runnable, Iterable<V> {
   final WeakConcurrentMap<V, Boolean> target;

   public WeakConcurrentSet(Cleaner var1) {
      int var2 = null.$SwitchMap$org$mockito$internal$util$concurrent$WeakConcurrentSet$Cleaner[var1.ordinal()];
      boolean var3 = true;
      if (var2 != 1) {
         if (var2 != 2 && var2 != 3) {
            throw new AssertionError();
         }

         if (var1 != WeakConcurrentSet.Cleaner.THREAD) {
            var3 = false;
         }

         this.target = new WeakConcurrentMap(var3);
      } else {
         this.target = new WeakConcurrentMap.WithInlinedExpunction();
      }

   }

   public boolean add(V var1) {
      boolean var2;
      if (this.target.put(var1, Boolean.TRUE) == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public int approximateSize() {
      return this.target.approximateSize();
   }

   public void clear() {
      this.target.clear();
   }

   public boolean contains(V var1) {
      return this.target.containsKey(var1);
   }

   public void expungeStaleEntries() {
      this.target.expungeStaleEntries();
   }

   public Thread getCleanerThread() {
      return this.target.getCleanerThread();
   }

   public Iterator<V> iterator() {
      return new ReducingIterator(this.target.iterator(), (WeakConcurrentSet$ReducingIterator-IA)null);
   }

   public boolean remove(V var1) {
      boolean var2;
      if (this.target.remove(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void run() {
      this.target.run();
   }

   public static enum Cleaner {
      private static final Cleaner[] $VALUES;
      INLINE,
      MANUAL,
      THREAD;

      static {
         Cleaner var1 = new Cleaner("THREAD", 0);
         THREAD = var1;
         Cleaner var2 = new Cleaner("INLINE", 1);
         INLINE = var2;
         Cleaner var0 = new Cleaner("MANUAL", 2);
         MANUAL = var0;
         $VALUES = new Cleaner[]{var1, var2, var0};
      }
   }

   private static class ReducingIterator<V> implements Iterator<V> {
      private final Iterator<Map.Entry<V, Boolean>> iterator;

      private ReducingIterator(Iterator<Map.Entry<V, Boolean>> var1) {
         this.iterator = var1;
      }

      // $FF: synthetic method
      ReducingIterator(Iterator var1, WeakConcurrentSet$ReducingIterator-IA var2) {
         this(var1);
      }

      public boolean hasNext() {
         return this.iterator.hasNext();
      }

      public V next() {
         return ((Map.Entry)this.iterator.next()).getKey();
      }

      public void remove() {
         this.iterator.remove();
      }
   }
}
