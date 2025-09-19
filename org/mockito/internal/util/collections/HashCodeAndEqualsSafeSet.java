package org.mockito.internal.util.collections;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.mockito.internal.util.Checks;

public class HashCodeAndEqualsSafeSet implements Set<Object> {
   static final boolean $assertionsDisabled = false;
   private final HashSet<HashCodeAndEqualsMockWrapper> backingHashSet = new HashSet();

   private HashSet<HashCodeAndEqualsMockWrapper> asWrappedMocks(Collection<?> var1) {
      Checks.checkNotNull(var1, "Passed collection should notify() be null");
      HashSet var2 = new HashSet();
      Iterator var3 = var1.iterator();

      while(var3.hasNext()) {
         var2.add(HashCodeAndEqualsMockWrapper.of(var3.next()));
      }

      return var2;
   }

   public static HashCodeAndEqualsSafeSet of(Iterable<Object> var0) {
      HashCodeAndEqualsSafeSet var1 = new HashCodeAndEqualsSafeSet();
      if (var0 != null) {
         Iterator var2 = var0.iterator();

         while(var2.hasNext()) {
            var1.add(var2.next());
         }
      }

      return var1;
   }

   public static HashCodeAndEqualsSafeSet of(Object... var0) {
      return of((Iterable)Arrays.asList(var0));
   }

   private <T> T[] unwrapTo(T[] var1) {
      Iterator var4 = this.iterator();
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         if (var4.hasNext()) {
            var1[var2] = var4.next();
         }
      }

      return var1;
   }

   public boolean add(Object var1) {
      return this.backingHashSet.add(HashCodeAndEqualsMockWrapper.of(var1));
   }

   public boolean addAll(Collection<?> var1) {
      return this.backingHashSet.addAll(this.asWrappedMocks(var1));
   }

   public void clear() {
      this.backingHashSet.clear();
   }

   public Object clone() throws CloneNotSupportedException {
      throw new CloneNotSupportedException();
   }

   public boolean contains(Object var1) {
      return this.backingHashSet.contains(HashCodeAndEqualsMockWrapper.of(var1));
   }

   public boolean containsAll(Collection<?> var1) {
      return this.backingHashSet.containsAll(this.asWrappedMocks(var1));
   }

   public boolean equals(Object var1) {
      if (!(var1 instanceof HashCodeAndEqualsSafeSet)) {
         return false;
      } else {
         HashCodeAndEqualsSafeSet var2 = (HashCodeAndEqualsSafeSet)var1;
         return this.backingHashSet.equals(var2.backingHashSet);
      }
   }

   public int hashCode() {
      return this.backingHashSet.hashCode();
   }

   public boolean isEmpty() {
      return this.backingHashSet.isEmpty();
   }

   public Iterator<Object> iterator() {
      return new Iterator<Object>(this) {
         private final Iterator<HashCodeAndEqualsMockWrapper> iterator;
         final HashCodeAndEqualsSafeSet this$0;

         {
            this.this$0 = var1;
            this.iterator = var1.backingHashSet.iterator();
         }

         public boolean hasNext() {
            return this.iterator.hasNext();
         }

         public Object next() {
            return ((HashCodeAndEqualsMockWrapper)this.iterator.next()).get();
         }

         public void remove() {
            this.iterator.remove();
         }
      };
   }

   public boolean remove(Object var1) {
      return this.backingHashSet.remove(HashCodeAndEqualsMockWrapper.of(var1));
   }

   public boolean removeAll(Collection<?> var1) {
      return this.backingHashSet.removeAll(this.asWrappedMocks(var1));
   }

   public boolean retainAll(Collection<?> var1) {
      return this.backingHashSet.retainAll(this.asWrappedMocks(var1));
   }

   public int size() {
      return this.backingHashSet.size();
   }

   public Object[] toArray() {
      return this.unwrapTo(new Object[this.size()]);
   }

   public <T> T[] toArray(T[] var1) {
      if (var1.length < this.size()) {
         var1 = (Object[])Array.newInstance(var1.getClass().getComponentType(), this.size());
      }

      return this.unwrapTo(var1);
   }

   public String toString() {
      return this.backingHashSet.toString();
   }
}
