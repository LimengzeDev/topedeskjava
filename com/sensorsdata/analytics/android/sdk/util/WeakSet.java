package com.sensorsdata.analytics.android.sdk.util;

import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

public class WeakSet<T> implements Set<T> {
   private static final Object PRESENT = new Object();
   private transient WeakHashMap<T, Object> map;

   public boolean add(T var1) {
      if (var1 != null) {
         if (this.map == null) {
            this.map = new WeakHashMap();
         }

         boolean var2;
         if (this.map.put(var1, PRESENT) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      } else {
         throw new IllegalArgumentException("The argument t can't be null");
      }
   }

   public boolean addAll(Collection<? extends T> var1) {
      throw new UnsupportedOperationException("method addAll not supported now");
   }

   public void clear() {
      WeakHashMap var1 = this.map;
      if (var1 != null) {
         var1.clear();
      }

   }

   public boolean contains(Object var1) {
      return !this.isEmpty() && var1 != null ? this.map.containsKey(var1) : false;
   }

   public boolean containsAll(Collection<?> var1) {
      throw new UnsupportedOperationException("method containsAll not supported");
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

   public Iterator<T> iterator() {
      return (Iterator)(this.isEmpty() ? WeakSet.EmptyIterator.EMPTY_ITERATOR : this.map.keySet().iterator());
   }

   public boolean remove(Object var1) {
      return !this.isEmpty() && var1 != null && this.map.remove(var1) == PRESENT;
   }

   public boolean removeAll(Collection<?> var1) {
      throw new UnsupportedOperationException("method removeAll not supported now");
   }

   public boolean retainAll(Collection<?> var1) {
      throw new UnsupportedOperationException("method retainAll not supported now");
   }

   public int size() {
      WeakHashMap var1 = this.map;
      return var1 == null ? 0 : var1.size();
   }

   public Object[] toArray() {
      throw new UnsupportedOperationException("method toArray() not supported");
   }

   public <T1> T1[] toArray(T1[] var1) {
      throw new UnsupportedOperationException("method toArray(T[] a) not supported");
   }

   private static class EmptyIterator<E> implements Iterator<E> {
      private static EmptyIterator EMPTY_ITERATOR = new EmptyIterator();

      public boolean hasNext() {
         return false;
      }

      public E next() {
         throw new UnsupportedOperationException("EmptyIterator should not call this method directly");
      }
   }

   private static class NonEmptyIterator<E> implements Iterator<E> {
      private final Iterator<WeakReference<E>> iterator;

      private NonEmptyIterator(Iterator<WeakReference<E>> var1) {
         this.iterator = var1;
      }

      public boolean hasNext() {
         return this.iterator.hasNext();
      }

      public E next() {
         return ((WeakReference)this.iterator.next()).get();
      }
   }
}
