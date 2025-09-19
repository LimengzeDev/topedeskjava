package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class ConcurrentHashMultiset<E> extends AbstractMultiset<E> implements Serializable {
   private static final long serialVersionUID = 1L;
   private final transient ConcurrentMap<E, AtomicInteger> countMap;

   ConcurrentHashMultiset(ConcurrentMap<E, AtomicInteger> var1) {
      Preconditions.checkArgument(var1.isEmpty(), "the backing map (%s) must be empty", var1);
      this.countMap = var1;
   }

   public static <E> ConcurrentHashMultiset<E> create() {
      return new ConcurrentHashMultiset(new ConcurrentHashMap());
   }

   public static <E> ConcurrentHashMultiset<E> create(Iterable<? extends E> var0) {
      ConcurrentHashMultiset var1 = create();
      Iterables.addAll(var1, var0);
      return var1;
   }

   public static <E> ConcurrentHashMultiset<E> create(ConcurrentMap<E, AtomicInteger> var0) {
      return new ConcurrentHashMultiset(var0);
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      ConcurrentMap var2 = (ConcurrentMap)var1.readObject();
      ConcurrentHashMultiset.FieldSettersHolder.COUNT_MAP_FIELD_SETTER.set(this, var2);
   }

   private List<E> snapshot() {
      ArrayList var5 = Lists.newArrayListWithExpectedSize(this.size());
      Iterator var3 = this.entrySet().iterator();

      while(var3.hasNext()) {
         Multiset.Entry var4 = (Multiset.Entry)var3.next();
         Object var2 = var4.getElement();

         for(int var1 = var4.getCount(); var1 > 0; --var1) {
            var5.add(var2);
         }
      }

      return var5;
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeObject(this.countMap);
   }

   public int add(E var1, int var2) {
      Preconditions.checkNotNull(var1);
      if (var2 == 0) {
         return this.count(var1);
      } else {
         CollectPreconditions.checkPositive(var2, "occurences");

         AtomicInteger var5;
         AtomicInteger var6;
         label37:
         do {
            var6 = (AtomicInteger)Maps.safeGet(this.countMap, var1);
            var5 = var6;
            if (var6 == null) {
               var6 = (AtomicInteger)this.countMap.putIfAbsent(var1, new AtomicInteger(var2));
               var5 = var6;
               if (var6 == null) {
                  return 0;
               }
            }

            int var3;
            boolean var4;
            do {
               var3 = var5.get();
               if (var3 == 0) {
                  var6 = new AtomicInteger(var2);
                  continue label37;
               }

               try {
                  var4 = var5.compareAndSet(var3, IntMath.checkedAdd(var3, var2));
               } catch (ArithmeticException var7) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("Overflow adding ");
                  var8.append(var2);
                  var8.append(" occurrences to a count of ");
                  var8.append(var3);
                  throw new IllegalArgumentException(var8.toString());
               }
            } while(!var4);

            return var3;
         } while(this.countMap.putIfAbsent(var1, var6) != null && !this.countMap.replace(var1, var5, var6));

         return 0;
      }
   }

   public void clear() {
      this.countMap.clear();
   }

   public int count(@NullableDecl Object var1) {
      AtomicInteger var3 = (AtomicInteger)Maps.safeGet(this.countMap, var1);
      int var2;
      if (var3 == null) {
         var2 = 0;
      } else {
         var2 = var3.get();
      }

      return var2;
   }

   Set<E> createElementSet() {
      return new ForwardingSet<E>(this, this.countMap.keySet()) {
         final ConcurrentHashMultiset this$0;
         final Set val$delegate;

         {
            this.this$0 = var1;
            this.val$delegate = var2;
         }

         public boolean contains(@NullableDecl Object var1) {
            boolean var2;
            if (var1 != null && Collections2.safeContains(this.val$delegate, var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public boolean containsAll(Collection<?> var1) {
            return this.standardContainsAll(var1);
         }

         protected Set<E> delegate() {
            return this.val$delegate;
         }

         public boolean remove(Object var1) {
            boolean var2;
            if (var1 != null && Collections2.safeRemove(this.val$delegate, var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public boolean removeAll(Collection<?> var1) {
            return this.standardRemoveAll(var1);
         }
      };
   }

   @Deprecated
   public Set<Multiset.Entry<E>> createEntrySet() {
      return new EntrySet(this);
   }

   int distinctElements() {
      return this.countMap.size();
   }

   Iterator<E> elementIterator() {
      throw new AssertionError("should never be called");
   }

   Iterator<Multiset.Entry<E>> entryIterator() {
      return new ForwardingIterator<Multiset.Entry<E>>(this, new AbstractIterator<Multiset.Entry<E>>(this) {
         private final Iterator<Map.Entry<E, AtomicInteger>> mapEntries;
         final ConcurrentHashMultiset this$0;

         {
            this.this$0 = var1;
            this.mapEntries = var1.countMap.entrySet().iterator();
         }

         protected Multiset.Entry<E> computeNext() {
            int var1;
            Map.Entry var2;
            do {
               if (!this.mapEntries.hasNext()) {
                  return (Multiset.Entry)this.endOfData();
               }

               var2 = (Map.Entry)this.mapEntries.next();
               var1 = ((AtomicInteger)var2.getValue()).get();
            } while(var1 == 0);

            return Multisets.immutableEntry(var2.getKey(), var1);
         }
      }) {
         @NullableDecl
         private Multiset.Entry<E> last;
         final ConcurrentHashMultiset this$0;
         final Iterator val$readOnlyIterator;

         {
            this.this$0 = var1;
            this.val$readOnlyIterator = var2;
         }

         protected Iterator<Multiset.Entry<E>> delegate() {
            return this.val$readOnlyIterator;
         }

         public Multiset.Entry<E> next() {
            Multiset.Entry var1 = (Multiset.Entry)super.next();
            this.last = var1;
            return var1;
         }

         public void remove() {
            boolean var1;
            if (this.last != null) {
               var1 = true;
            } else {
               var1 = false;
            }

            CollectPreconditions.checkRemove(var1);
            this.this$0.setCount(this.last.getElement(), 0);
            this.last = null;
         }
      };
   }

   public boolean isEmpty() {
      return this.countMap.isEmpty();
   }

   public Iterator<E> iterator() {
      return Multisets.iteratorImpl(this);
   }

   public int remove(@NullableDecl Object var1, int var2) {
      if (var2 == 0) {
         return this.count(var1);
      } else {
         CollectPreconditions.checkPositive(var2, "occurences");
         AtomicInteger var5 = (AtomicInteger)Maps.safeGet(this.countMap, var1);
         if (var5 == null) {
            return 0;
         } else {
            int var3;
            int var4;
            do {
               var4 = var5.get();
               if (var4 == 0) {
                  return 0;
               }

               var3 = Math.max(0, var4 - var2);
            } while(!var5.compareAndSet(var4, var3));

            if (var3 == 0) {
               this.countMap.remove(var1, var5);
            }

            return var4;
         }
      }
   }

   public boolean removeExactly(@NullableDecl Object var1, int var2) {
      if (var2 == 0) {
         return true;
      } else {
         CollectPreconditions.checkPositive(var2, "occurences");
         AtomicInteger var5 = (AtomicInteger)Maps.safeGet(this.countMap, var1);
         if (var5 == null) {
            return false;
         } else {
            int var3;
            int var4;
            do {
               var3 = var5.get();
               if (var3 < var2) {
                  return false;
               }

               var4 = var3 - var2;
            } while(!var5.compareAndSet(var3, var4));

            if (var4 == 0) {
               this.countMap.remove(var1, var5);
            }

            return true;
         }
      }
   }

   public int setCount(E var1, int var2) {
      Preconditions.checkNotNull(var1);
      CollectPreconditions.checkNonnegative(var2, "count");

      AtomicInteger var4;
      AtomicInteger var5;
      label39:
      do {
         var5 = (AtomicInteger)Maps.safeGet(this.countMap, var1);
         var4 = var5;
         if (var5 == null) {
            if (var2 == 0) {
               return 0;
            }

            var5 = (AtomicInteger)this.countMap.putIfAbsent(var1, new AtomicInteger(var2));
            var4 = var5;
            if (var5 == null) {
               return 0;
            }
         }

         int var3;
         do {
            var3 = var4.get();
            if (var3 == 0) {
               if (var2 == 0) {
                  return 0;
               }

               var5 = new AtomicInteger(var2);
               continue label39;
            }
         } while(!var4.compareAndSet(var3, var2));

         if (var2 == 0) {
            this.countMap.remove(var1, var4);
         }

         return var3;
      } while(this.countMap.putIfAbsent(var1, var5) != null && !this.countMap.replace(var1, var4, var5));

      return 0;
   }

   public boolean setCount(E var1, int var2, int var3) {
      Preconditions.checkNotNull(var1);
      CollectPreconditions.checkNonnegative(var2, "oldCount");
      CollectPreconditions.checkNonnegative(var3, "newCount");
      AtomicInteger var7 = (AtomicInteger)Maps.safeGet(this.countMap, var1);
      boolean var5 = false;
      boolean var6 = false;
      if (var7 == null) {
         if (var2 != 0) {
            return false;
         } else if (var3 == 0) {
            return true;
         } else {
            var5 = var6;
            if (this.countMap.putIfAbsent(var1, new AtomicInteger(var3)) == null) {
               var5 = true;
            }

            return var5;
         }
      } else {
         int var4 = var7.get();
         if (var4 == var2) {
            if (var4 == 0) {
               if (var3 == 0) {
                  this.countMap.remove(var1, var7);
                  return true;
               }

               AtomicInteger var8 = new AtomicInteger(var3);
               if (this.countMap.putIfAbsent(var1, var8) == null || this.countMap.replace(var1, var7, var8)) {
                  var5 = true;
               }

               return var5;
            }

            if (var7.compareAndSet(var4, var3)) {
               if (var3 == 0) {
                  this.countMap.remove(var1, var7);
               }

               return true;
            }
         }

         return false;
      }
   }

   public int size() {
      Iterator var3 = this.countMap.values().iterator();

      long var1;
      for(var1 = 0L; var3.hasNext(); var1 += (long)((AtomicInteger)var3.next()).get()) {
      }

      return Ints.saturatedCast(var1);
   }

   public Object[] toArray() {
      return this.snapshot().toArray();
   }

   public <T> T[] toArray(T[] var1) {
      return this.snapshot().toArray(var1);
   }

   private class EntrySet extends AbstractMultiset<E>.EntrySet {
      final ConcurrentHashMultiset this$0;

      private EntrySet(ConcurrentHashMultiset var1) {
         super();
         this.this$0 = var1;
      }

      // $FF: synthetic method
      EntrySet(ConcurrentHashMultiset var1, Object var2) {
         this(var1);
      }

      private List<Multiset.Entry<E>> snapshot() {
         ArrayList var1 = Lists.newArrayListWithExpectedSize(this.size());
         Iterators.addAll(var1, this.iterator());
         return var1;
      }

      ConcurrentHashMultiset<E> multiset() {
         return this.this$0;
      }

      public Object[] toArray() {
         return this.snapshot().toArray();
      }

      public <T> T[] toArray(T[] var1) {
         return this.snapshot().toArray(var1);
      }
   }

   private static class FieldSettersHolder {
      static final Serialization.FieldSetter<ConcurrentHashMultiset> COUNT_MAP_FIELD_SETTER = Serialization.getFieldSetter(ConcurrentHashMultiset.class, "countMap");
   }
}
