package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.math.IntMath;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class Sets {
   private Sets() {
   }

   public static <B> Set<List<B>> cartesianProduct(List<? extends Set<? extends B>> var0) {
      return Sets.CartesianSet.create(var0);
   }

   @SafeVarargs
   public static <B> Set<List<B>> cartesianProduct(Set<? extends B>... var0) {
      return cartesianProduct(Arrays.asList(var0));
   }

   public static <E> Set<Set<E>> combinations(Set<E> var0, int var1) {
      ImmutableMap var3 = Maps.indexMap(var0);
      CollectPreconditions.checkNonnegative(var1, "size");
      boolean var2;
      if (var1 <= var3.size()) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "size (%s) must be <= set.size() (%s)", var1, var3.size());
      if (var1 == 0) {
         return ImmutableSet.of(ImmutableSet.of());
      } else {
         return (Set)(var1 == var3.size() ? ImmutableSet.of(var3.keySet()) : new AbstractSet<Set<E>>(var1, var3) {
            final ImmutableMap val$index;
            final int val$size;

            {
               this.val$size = var1;
               this.val$index = var2;
            }

            public boolean contains(@NullableDecl Object var1) {
               boolean var4 = var1 instanceof Set;
               boolean var3 = false;
               boolean var2 = var3;
               if (var4) {
                  Set var5 = (Set)var1;
                  var2 = var3;
                  if (var5.size() == this.val$size) {
                     var2 = var3;
                     if (this.val$index.keySet().containsAll(var5)) {
                        var2 = true;
                     }
                  }
               }

               return var2;
            }

            public Iterator<Set<E>> iterator() {
               return new AbstractIterator<Set<E>>(this) {
                  final BitSet bits;
                  final <undefinedtype> this$0;

                  {
                     this.this$0 = var1;
                     this.bits = new BitSet(var1.val$index.size());
                  }

                  protected Set<E> computeNext() {
                     if (this.bits.isEmpty()) {
                        this.bits.set(0, this.this$0.val$size);
                     } else {
                        int var2 = this.bits.nextSetBit(0);
                        int var1 = this.bits.nextClearBit(var2);
                        if (var1 == this.this$0.val$index.size()) {
                           return (Set)this.endOfData();
                        }

                        BitSet var3 = this.bits;
                        var2 = var1 - var2 - 1;
                        var3.set(0, var2);
                        this.bits.clear(var2, var1);
                        this.bits.set(var1);
                     }

                     return new AbstractSet<E>(this, (BitSet)this.bits.clone()) {
                        final <undefinedtype> this$1;
                        final BitSet val$copy;

                        {
                           this.this$1 = var1;
                           this.val$copy = var2;
                        }

                        public boolean contains(@NullableDecl Object var1) {
                           Integer var3 = (Integer)this.this$1.this$0.val$index.get(var1);
                           boolean var2;
                           if (var3 != null && this.val$copy.get(var3)) {
                              var2 = true;
                           } else {
                              var2 = false;
                           }

                           return var2;
                        }

                        public Iterator<E> iterator() {
                           return new AbstractIterator<E>(this) {
                              int i;
                              final <undefinedtype> this$2;

                              {
                                 this.this$2 = var1;
                                 this.i = -1;
                              }

                              protected E computeNext() {
                                 int var1 = this.this$2.val$copy.nextSetBit(this.i + 1);
                                 this.i = var1;
                                 return var1 == -1 ? this.endOfData() : this.this$2.this$1.this$0.val$index.keySet().asList().get(this.i);
                              }
                           };
                        }

                        public int size() {
                           return this.this$1.this$0.val$size;
                        }
                     };
                  }
               };
            }

            public int size() {
               return IntMath.binomial(this.val$index.size(), this.val$size);
            }

            public String toString() {
               StringBuilder var1 = new StringBuilder();
               var1.append("Sets.combinations(");
               var1.append(this.val$index.keySet());
               var1.append(", ");
               var1.append(this.val$size);
               var1.append(")");
               return var1.toString();
            }
         });
      }
   }

   public static <E extends Enum<E>> EnumSet<E> complementOf(Collection<E> var0) {
      if (var0 instanceof EnumSet) {
         return EnumSet.complementOf((EnumSet)var0);
      } else {
         Preconditions.checkArgument(var0.isEmpty() ^ true, "collection is empty; use the other version of this method");
         return makeComplementByHand(var0, ((Enum)var0.iterator().next()).getDeclaringClass());
      }
   }

   public static <E extends Enum<E>> EnumSet<E> complementOf(Collection<E> var0, Class<E> var1) {
      Preconditions.checkNotNull(var0);
      EnumSet var2;
      if (var0 instanceof EnumSet) {
         var2 = EnumSet.complementOf((EnumSet)var0);
      } else {
         var2 = makeComplementByHand(var0, var1);
      }

      return var2;
   }

   public static <E> SetView<E> difference(Set<E> var0, Set<?> var1) {
      Preconditions.checkNotNull(var0, "set1");
      Preconditions.checkNotNull(var1, "set2");
      return new SetView<E>(var0, var1) {
         final Set val$set1;
         final Set val$set2;

         {
            this.val$set1 = var1;
            this.val$set2 = var2;
         }

         public boolean contains(Object var1) {
            boolean var2;
            if (this.val$set1.contains(var1) && !this.val$set2.contains(var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public boolean isEmpty() {
            return this.val$set2.containsAll(this.val$set1);
         }

         public UnmodifiableIterator<E> iterator() {
            return new AbstractIterator<E>(this) {
               final Iterator<E> itr;
               final <undefinedtype> this$0;

               {
                  this.this$0 = var1;
                  this.itr = var1.val$set1.iterator();
               }

               protected E computeNext() {
                  while(true) {
                     if (this.itr.hasNext()) {
                        Object var1 = this.itr.next();
                        if (this.this$0.val$set2.contains(var1)) {
                           continue;
                        }

                        return var1;
                     }

                     return this.endOfData();
                  }
               }
            };
         }

         public int size() {
            Iterator var2 = this.val$set1.iterator();
            int var1 = 0;

            while(var2.hasNext()) {
               Object var3 = var2.next();
               if (!this.val$set2.contains(var3)) {
                  ++var1;
               }
            }

            return var1;
         }
      };
   }

   static boolean equalsImpl(Set<?> var0, @NullableDecl Object var1) {
      boolean var2 = true;
      if (var0 == var1) {
         return true;
      } else if (var1 instanceof Set) {
         Set var5 = (Set)var1;

         label27: {
            boolean var3;
            try {
               if (var0.size() != var5.size()) {
                  break label27;
               }

               var3 = var0.containsAll(var5);
            } catch (ClassCastException | NullPointerException var4) {
               return false;
            }

            if (var3) {
               return var2;
            }
         }

         var2 = false;
         return var2;
      } else {
         return false;
      }
   }

   public static <E> NavigableSet<E> filter(NavigableSet<E> var0, Predicate<? super E> var1) {
      if (var0 instanceof FilteredSet) {
         FilteredSet var2 = (FilteredSet)var0;
         var1 = Predicates.and(var2.predicate, var1);
         return new FilteredNavigableSet((NavigableSet)var2.unfiltered, var1);
      } else {
         return new FilteredNavigableSet((NavigableSet)Preconditions.checkNotNull(var0), (Predicate)Preconditions.checkNotNull(var1));
      }
   }

   public static <E> Set<E> filter(Set<E> var0, Predicate<? super E> var1) {
      if (var0 instanceof SortedSet) {
         return filter((SortedSet)var0, var1);
      } else if (var0 instanceof FilteredSet) {
         FilteredSet var2 = (FilteredSet)var0;
         var1 = Predicates.and(var2.predicate, var1);
         return new FilteredSet((Set)var2.unfiltered, var1);
      } else {
         return new FilteredSet((Set)Preconditions.checkNotNull(var0), (Predicate)Preconditions.checkNotNull(var1));
      }
   }

   public static <E> SortedSet<E> filter(SortedSet<E> var0, Predicate<? super E> var1) {
      if (var0 instanceof FilteredSet) {
         FilteredSet var2 = (FilteredSet)var0;
         var1 = Predicates.and(var2.predicate, var1);
         return new FilteredSortedSet((SortedSet)var2.unfiltered, var1);
      } else {
         return new FilteredSortedSet((SortedSet)Preconditions.checkNotNull(var0), (Predicate)Preconditions.checkNotNull(var1));
      }
   }

   static int hashCodeImpl(Set<?> var0) {
      Iterator var4 = var0.iterator();

      int var1;
      int var2;
      for(var1 = 0; var4.hasNext(); var1 = ~(~(var1 + var2))) {
         Object var3 = var4.next();
         if (var3 != null) {
            var2 = var3.hashCode();
         } else {
            var2 = 0;
         }
      }

      return var1;
   }

   public static <E extends Enum<E>> ImmutableSet<E> immutableEnumSet(E var0, E... var1) {
      return ImmutableEnumSet.asImmutable(EnumSet.of(var0, var1));
   }

   public static <E extends Enum<E>> ImmutableSet<E> immutableEnumSet(Iterable<E> var0) {
      if (var0 instanceof ImmutableEnumSet) {
         return (ImmutableEnumSet)var0;
      } else if (var0 instanceof Collection) {
         Collection var3 = (Collection)var0;
         return var3.isEmpty() ? ImmutableSet.of() : ImmutableEnumSet.asImmutable(EnumSet.copyOf(var3));
      } else {
         Iterator var2 = var0.iterator();
         if (var2.hasNext()) {
            EnumSet var1 = EnumSet.of((Enum)var2.next());
            Iterators.addAll(var1, var2);
            return ImmutableEnumSet.asImmutable(var1);
         } else {
            return ImmutableSet.of();
         }
      }
   }

   public static <E> SetView<E> intersection(Set<E> var0, Set<?> var1) {
      Preconditions.checkNotNull(var0, "set1");
      Preconditions.checkNotNull(var1, "set2");
      return new SetView<E>(var0, var1) {
         final Set val$set1;
         final Set val$set2;

         {
            this.val$set1 = var1;
            this.val$set2 = var2;
         }

         public boolean contains(Object var1) {
            boolean var2;
            if (this.val$set1.contains(var1) && this.val$set2.contains(var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public boolean containsAll(Collection<?> var1) {
            boolean var2;
            if (this.val$set1.containsAll(var1) && this.val$set2.containsAll(var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         public boolean isEmpty() {
            return Collections.disjoint(this.val$set2, this.val$set1);
         }

         public UnmodifiableIterator<E> iterator() {
            return new AbstractIterator<E>(this) {
               final Iterator<E> itr;
               final <undefinedtype> this$0;

               {
                  this.this$0 = var1;
                  this.itr = var1.val$set1.iterator();
               }

               protected E computeNext() {
                  while(true) {
                     if (this.itr.hasNext()) {
                        Object var1 = this.itr.next();
                        if (!this.this$0.val$set2.contains(var1)) {
                           continue;
                        }

                        return var1;
                     }

                     return this.endOfData();
                  }
               }
            };
         }

         public int size() {
            Iterator var3 = this.val$set1.iterator();
            int var1 = 0;

            while(var3.hasNext()) {
               Object var2 = var3.next();
               if (this.val$set2.contains(var2)) {
                  ++var1;
               }
            }

            return var1;
         }
      };
   }

   private static <E extends Enum<E>> EnumSet<E> makeComplementByHand(Collection<E> var0, Class<E> var1) {
      EnumSet var2 = EnumSet.allOf(var1);
      var2.removeAll(var0);
      return var2;
   }

   public static <E> Set<E> newConcurrentHashSet() {
      return Collections.newSetFromMap(new ConcurrentHashMap());
   }

   public static <E> Set<E> newConcurrentHashSet(Iterable<? extends E> var0) {
      Set var1 = newConcurrentHashSet();
      Iterables.addAll(var1, var0);
      return var1;
   }

   public static <E> CopyOnWriteArraySet<E> newCopyOnWriteArraySet() {
      return new CopyOnWriteArraySet();
   }

   public static <E> CopyOnWriteArraySet<E> newCopyOnWriteArraySet(Iterable<? extends E> var0) {
      Object var1;
      if (var0 instanceof Collection) {
         var1 = Collections2.cast(var0);
      } else {
         var1 = Lists.newArrayList(var0);
      }

      return new CopyOnWriteArraySet((Collection)var1);
   }

   public static <E extends Enum<E>> EnumSet<E> newEnumSet(Iterable<E> var0, Class<E> var1) {
      EnumSet var2 = EnumSet.noneOf(var1);
      Iterables.addAll(var2, var0);
      return var2;
   }

   public static <E> HashSet<E> newHashSet() {
      return new HashSet();
   }

   public static <E> HashSet<E> newHashSet(Iterable<? extends E> var0) {
      HashSet var1;
      if (var0 instanceof Collection) {
         var1 = new HashSet(Collections2.cast(var0));
      } else {
         var1 = newHashSet(var0.iterator());
      }

      return var1;
   }

   public static <E> HashSet<E> newHashSet(Iterator<? extends E> var0) {
      HashSet var1 = newHashSet();
      Iterators.addAll(var1, var0);
      return var1;
   }

   public static <E> HashSet<E> newHashSet(E... var0) {
      HashSet var1 = newHashSetWithExpectedSize(var0.length);
      Collections.addAll(var1, var0);
      return var1;
   }

   public static <E> HashSet<E> newHashSetWithExpectedSize(int var0) {
      return new HashSet(Maps.capacity(var0));
   }

   public static <E> Set<E> newIdentityHashSet() {
      return Collections.newSetFromMap(Maps.newIdentityHashMap());
   }

   public static <E> LinkedHashSet<E> newLinkedHashSet() {
      return new LinkedHashSet();
   }

   public static <E> LinkedHashSet<E> newLinkedHashSet(Iterable<? extends E> var0) {
      if (var0 instanceof Collection) {
         return new LinkedHashSet(Collections2.cast(var0));
      } else {
         LinkedHashSet var1 = newLinkedHashSet();
         Iterables.addAll(var1, var0);
         return var1;
      }
   }

   public static <E> LinkedHashSet<E> newLinkedHashSetWithExpectedSize(int var0) {
      return new LinkedHashSet(Maps.capacity(var0));
   }

   @Deprecated
   public static <E> Set<E> newSetFromMap(Map<E, Boolean> var0) {
      return Collections.newSetFromMap(var0);
   }

   public static <E extends Comparable> TreeSet<E> newTreeSet() {
      return new TreeSet();
   }

   public static <E extends Comparable> TreeSet<E> newTreeSet(Iterable<? extends E> var0) {
      TreeSet var1 = newTreeSet();
      Iterables.addAll(var1, var0);
      return var1;
   }

   public static <E> TreeSet<E> newTreeSet(Comparator<? super E> var0) {
      return new TreeSet((Comparator)Preconditions.checkNotNull(var0));
   }

   public static <E> Set<Set<E>> powerSet(Set<E> var0) {
      return new PowerSet(var0);
   }

   static boolean removeAllImpl(Set<?> var0, Collection<?> var1) {
      Preconditions.checkNotNull(var1);
      Object var2 = var1;
      if (var1 instanceof Multiset) {
         var2 = ((Multiset)var1).elementSet();
      }

      return var2 instanceof Set && ((Collection)var2).size() > var0.size() ? Iterators.removeAll(var0.iterator(), (Collection)var2) : removeAllImpl(var0, ((Collection)var2).iterator());
   }

   static boolean removeAllImpl(Set<?> var0, Iterator<?> var1) {
      boolean var2;
      for(var2 = false; var1.hasNext(); var2 |= var0.remove(var1.next())) {
      }

      return var2;
   }

   public static <K extends Comparable<? super K>> NavigableSet<K> subSet(NavigableSet<K> var0, Range<K> var1) {
      Comparator var6 = var0.comparator();
      boolean var5 = true;
      boolean var4 = true;
      boolean var3 = true;
      boolean var2;
      if (var6 != null && var0.comparator() != Ordering.natural() && var1.hasLowerBound() && var1.hasUpperBound()) {
         if (var0.comparator().compare(var1.lowerEndpoint(), var1.upperEndpoint()) <= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "set is using a custom comparator which is inconsistent with the natural ordering.");
      }

      Comparable var8;
      if (var1.hasLowerBound() && var1.hasUpperBound()) {
         Comparable var7 = var1.lowerEndpoint();
         if (var1.lowerBoundType() == BoundType.CLOSED) {
            var2 = true;
         } else {
            var2 = false;
         }

         var8 = var1.upperEndpoint();
         if (var1.upperBoundType() != BoundType.CLOSED) {
            var3 = false;
         }

         return var0.subSet(var7, var2, var8, var3);
      } else if (var1.hasLowerBound()) {
         var8 = var1.lowerEndpoint();
         if (var1.lowerBoundType() == BoundType.CLOSED) {
            var2 = var5;
         } else {
            var2 = false;
         }

         return var0.tailSet(var8, var2);
      } else if (var1.hasUpperBound()) {
         var8 = var1.upperEndpoint();
         if (var1.upperBoundType() == BoundType.CLOSED) {
            var2 = var4;
         } else {
            var2 = false;
         }

         return var0.headSet(var8, var2);
      } else {
         return (NavigableSet)Preconditions.checkNotNull(var0);
      }
   }

   public static <E> SetView<E> symmetricDifference(Set<? extends E> var0, Set<? extends E> var1) {
      Preconditions.checkNotNull(var0, "set1");
      Preconditions.checkNotNull(var1, "set2");
      return new SetView<E>(var0, var1) {
         final Set val$set1;
         final Set val$set2;

         {
            this.val$set1 = var1;
            this.val$set2 = var2;
         }

         public boolean contains(Object var1) {
            boolean var2 = this.val$set1.contains(var1);
            return this.val$set2.contains(var1) ^ var2;
         }

         public boolean isEmpty() {
            return this.val$set1.equals(this.val$set2);
         }

         public UnmodifiableIterator<E> iterator() {
            return new AbstractIterator<E>(this, this.val$set1.iterator(), this.val$set2.iterator()) {
               final <undefinedtype> this$0;
               final Iterator val$itr1;
               final Iterator val$itr2;

               {
                  this.this$0 = var1;
                  this.val$itr1 = var2;
                  this.val$itr2 = var3;
               }

               public E computeNext() {
                  while(true) {
                     Object var1;
                     if (this.val$itr1.hasNext()) {
                        var1 = this.val$itr1.next();
                        if (this.this$0.val$set2.contains(var1)) {
                           continue;
                        }

                        return var1;
                     }

                     do {
                        if (!this.val$itr2.hasNext()) {
                           return this.endOfData();
                        }

                        var1 = this.val$itr2.next();
                     } while(this.this$0.val$set1.contains(var1));

                     return var1;
                  }
               }
            };
         }

         public int size() {
            Iterator var2 = this.val$set1.iterator();
            int var1 = 0;

            while(var2.hasNext()) {
               Object var3 = var2.next();
               if (!this.val$set2.contains(var3)) {
                  ++var1;
               }
            }

            Iterator var5 = this.val$set2.iterator();

            while(var5.hasNext()) {
               Object var4 = var5.next();
               if (!this.val$set1.contains(var4)) {
                  ++var1;
               }
            }

            return var1;
         }
      };
   }

   public static <E> NavigableSet<E> synchronizedNavigableSet(NavigableSet<E> var0) {
      return Synchronized.navigableSet(var0);
   }

   public static <E> SetView<E> union(Set<? extends E> var0, Set<? extends E> var1) {
      Preconditions.checkNotNull(var0, "set1");
      Preconditions.checkNotNull(var1, "set2");
      return new SetView<E>(var0, var1) {
         final Set val$set1;
         final Set val$set2;

         {
            this.val$set1 = var1;
            this.val$set2 = var2;
         }

         public boolean contains(Object var1) {
            boolean var2;
            if (!this.val$set1.contains(var1) && !this.val$set2.contains(var1)) {
               var2 = false;
            } else {
               var2 = true;
            }

            return var2;
         }

         public <S extends Set<E>> S copyInto(S var1) {
            var1.addAll(this.val$set1);
            var1.addAll(this.val$set2);
            return var1;
         }

         public ImmutableSet<E> immutableCopy() {
            return (new ImmutableSet.Builder()).addAll((Iterable)this.val$set1).addAll((Iterable)this.val$set2).build();
         }

         public boolean isEmpty() {
            boolean var1;
            if (this.val$set1.isEmpty() && this.val$set2.isEmpty()) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public UnmodifiableIterator<E> iterator() {
            return new AbstractIterator<E>(this) {
               final Iterator<? extends E> itr1;
               final Iterator<? extends E> itr2;
               final <undefinedtype> this$0;

               {
                  this.this$0 = var1;
                  this.itr1 = var1.val$set1.iterator();
                  this.itr2 = var1.val$set2.iterator();
               }

               protected E computeNext() {
                  if (this.itr1.hasNext()) {
                     return this.itr1.next();
                  } else {
                     Object var1;
                     do {
                        if (!this.itr2.hasNext()) {
                           return this.endOfData();
                        }

                        var1 = this.itr2.next();
                     } while(this.this$0.val$set1.contains(var1));

                     return var1;
                  }
               }
            };
         }

         public int size() {
            int var1 = this.val$set1.size();
            Iterator var3 = this.val$set2.iterator();

            while(var3.hasNext()) {
               Object var2 = var3.next();
               if (!this.val$set1.contains(var2)) {
                  ++var1;
               }
            }

            return var1;
         }
      };
   }

   public static <E> NavigableSet<E> unmodifiableNavigableSet(NavigableSet<E> var0) {
      return (NavigableSet)(!(var0 instanceof ImmutableCollection) && !(var0 instanceof UnmodifiableNavigableSet) ? new UnmodifiableNavigableSet(var0) : var0);
   }

   private static final class CartesianSet<E> extends ForwardingCollection<List<E>> implements Set<List<E>> {
      private final transient ImmutableList<ImmutableSet<E>> axes;
      private final transient CartesianList<E> delegate;

      private CartesianSet(ImmutableList<ImmutableSet<E>> var1, CartesianList<E> var2) {
         this.axes = var1;
         this.delegate = var2;
      }

      static <E> Set<List<E>> create(List<? extends Set<? extends E>> var0) {
         ImmutableList.Builder var1 = new ImmutableList.Builder(var0.size());
         Iterator var2 = var0.iterator();

         while(var2.hasNext()) {
            ImmutableSet var3 = ImmutableSet.copyOf((Collection)((Set)var2.next()));
            if (var3.isEmpty()) {
               return ImmutableSet.of();
            }

            var1.add((Object)var3);
         }

         ImmutableList var4 = var1.build();
         return new CartesianSet(var4, new CartesianList(new ImmutableList<List<E>>(var4) {
            final ImmutableList val$axes;

            {
               this.val$axes = var1;
            }

            public List<E> get(int var1) {
               return ((ImmutableSet)this.val$axes.get(var1)).asList();
            }

            boolean isPartialView() {
               return true;
            }

            public int size() {
               return this.val$axes.size();
            }
         }));
      }

      protected Collection<List<E>> delegate() {
         return this.delegate;
      }

      public boolean equals(@NullableDecl Object var1) {
         if (var1 instanceof CartesianSet) {
            CartesianSet var2 = (CartesianSet)var1;
            return this.axes.equals(var2.axes);
         } else {
            return super.equals(var1);
         }
      }

      public int hashCode() {
         int var1 = this.size();
         byte var3 = 1;
         --var1;

         int var2;
         for(var2 = 0; var2 < this.axes.size(); ++var2) {
            var1 = ~(~(var1 * 31));
         }

         UnmodifiableIterator var5 = this.axes.iterator();

         Set var4;
         for(var2 = var3; var5.hasNext(); var2 = ~(~(var2 * 31 + this.size() / var4.size() * var4.hashCode()))) {
            var4 = (Set)var5.next();
         }

         return ~(~(var2 + var1));
      }
   }

   static class DescendingSet<E> extends ForwardingNavigableSet<E> {
      private final NavigableSet<E> forward;

      DescendingSet(NavigableSet<E> var1) {
         this.forward = var1;
      }

      private static <T> Ordering<T> reverse(Comparator<T> var0) {
         return Ordering.from(var0).reverse();
      }

      public E ceiling(E var1) {
         return this.forward.floor(var1);
      }

      public Comparator<? super E> comparator() {
         Comparator var1 = this.forward.comparator();
         return var1 == null ? Ordering.natural().reverse() : reverse(var1);
      }

      protected NavigableSet<E> delegate() {
         return this.forward;
      }

      public Iterator<E> descendingIterator() {
         return this.forward.iterator();
      }

      public NavigableSet<E> descendingSet() {
         return this.forward;
      }

      public E first() {
         return this.forward.last();
      }

      public E floor(E var1) {
         return this.forward.ceiling(var1);
      }

      public NavigableSet<E> headSet(E var1, boolean var2) {
         return this.forward.tailSet(var1, var2).descendingSet();
      }

      public SortedSet<E> headSet(E var1) {
         return this.standardHeadSet(var1);
      }

      public E higher(E var1) {
         return this.forward.lower(var1);
      }

      public Iterator<E> iterator() {
         return this.forward.descendingIterator();
      }

      public E last() {
         return this.forward.first();
      }

      public E lower(E var1) {
         return this.forward.higher(var1);
      }

      public E pollFirst() {
         return this.forward.pollLast();
      }

      public E pollLast() {
         return this.forward.pollFirst();
      }

      public NavigableSet<E> subSet(E var1, boolean var2, E var3, boolean var4) {
         return this.forward.subSet(var3, var4, var1, var2).descendingSet();
      }

      public SortedSet<E> subSet(E var1, E var2) {
         return this.standardSubSet(var1, var2);
      }

      public NavigableSet<E> tailSet(E var1, boolean var2) {
         return this.forward.headSet(var1, var2).descendingSet();
      }

      public SortedSet<E> tailSet(E var1) {
         return this.standardTailSet(var1);
      }

      public Object[] toArray() {
         return this.standardToArray();
      }

      public <T> T[] toArray(T[] var1) {
         return this.standardToArray(var1);
      }

      public String toString() {
         return this.standardToString();
      }
   }

   private static class FilteredNavigableSet<E> extends FilteredSortedSet<E> implements NavigableSet<E> {
      FilteredNavigableSet(NavigableSet<E> var1, Predicate<? super E> var2) {
         super(var1, var2);
      }

      public E ceiling(E var1) {
         return Iterables.find(this.unfiltered().tailSet(var1, true), this.predicate, (Object)null);
      }

      public Iterator<E> descendingIterator() {
         return Iterators.filter(this.unfiltered().descendingIterator(), this.predicate);
      }

      public NavigableSet<E> descendingSet() {
         return Sets.filter(this.unfiltered().descendingSet(), this.predicate);
      }

      @NullableDecl
      public E floor(E var1) {
         return Iterators.find(this.unfiltered().headSet(var1, true).descendingIterator(), this.predicate, (Object)null);
      }

      public NavigableSet<E> headSet(E var1, boolean var2) {
         return Sets.filter(this.unfiltered().headSet(var1, var2), this.predicate);
      }

      public E higher(E var1) {
         return Iterables.find(this.unfiltered().tailSet(var1, false), this.predicate, (Object)null);
      }

      public E last() {
         return Iterators.find(this.unfiltered().descendingIterator(), this.predicate);
      }

      @NullableDecl
      public E lower(E var1) {
         return Iterators.find(this.unfiltered().headSet(var1, false).descendingIterator(), this.predicate, (Object)null);
      }

      public E pollFirst() {
         return Iterables.removeFirstMatching(this.unfiltered(), this.predicate);
      }

      public E pollLast() {
         return Iterables.removeFirstMatching(this.unfiltered().descendingSet(), this.predicate);
      }

      public NavigableSet<E> subSet(E var1, boolean var2, E var3, boolean var4) {
         return Sets.filter(this.unfiltered().subSet(var1, var2, var3, var4), this.predicate);
      }

      public NavigableSet<E> tailSet(E var1, boolean var2) {
         return Sets.filter(this.unfiltered().tailSet(var1, var2), this.predicate);
      }

      NavigableSet<E> unfiltered() {
         return (NavigableSet)this.unfiltered;
      }
   }

   private static class FilteredSet<E> extends Collections2.FilteredCollection<E> implements Set<E> {
      FilteredSet(Set<E> var1, Predicate<? super E> var2) {
         super(var1, var2);
      }

      public boolean equals(@NullableDecl Object var1) {
         return Sets.equalsImpl(this, var1);
      }

      public int hashCode() {
         return Sets.hashCodeImpl(this);
      }
   }

   private static class FilteredSortedSet<E> extends FilteredSet<E> implements SortedSet<E> {
      FilteredSortedSet(SortedSet<E> var1, Predicate<? super E> var2) {
         super(var1, var2);
      }

      public Comparator<? super E> comparator() {
         return ((SortedSet)this.unfiltered).comparator();
      }

      public E first() {
         return Iterators.find(this.unfiltered.iterator(), this.predicate);
      }

      public SortedSet<E> headSet(E var1) {
         return new FilteredSortedSet(((SortedSet)this.unfiltered).headSet(var1), this.predicate);
      }

      public E last() {
         SortedSet var1 = (SortedSet)this.unfiltered;

         while(true) {
            Object var2 = var1.last();
            if (this.predicate.apply(var2)) {
               return var2;
            }

            var1 = var1.headSet(var2);
         }
      }

      public SortedSet<E> subSet(E var1, E var2) {
         return new FilteredSortedSet(((SortedSet)this.unfiltered).subSet(var1, var2), this.predicate);
      }

      public SortedSet<E> tailSet(E var1) {
         return new FilteredSortedSet(((SortedSet)this.unfiltered).tailSet(var1), this.predicate);
      }
   }

   abstract static class ImprovedAbstractSet<E> extends AbstractSet<E> {
      public boolean removeAll(Collection<?> var1) {
         return Sets.removeAllImpl(this, (Collection)var1);
      }

      public boolean retainAll(Collection<?> var1) {
         return super.retainAll((Collection)Preconditions.checkNotNull(var1));
      }
   }

   private static final class PowerSet<E> extends AbstractSet<Set<E>> {
      final ImmutableMap<E, Integer> inputSet;

      PowerSet(Set<E> var1) {
         boolean var2;
         if (var1.size() <= 30) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "Too many elements to create power set: %s > 30", var1.size());
         this.inputSet = Maps.indexMap(var1);
      }

      public boolean contains(@NullableDecl Object var1) {
         if (var1 instanceof Set) {
            Set var2 = (Set)var1;
            return this.inputSet.keySet().containsAll(var2);
         } else {
            return false;
         }
      }

      public boolean equals(@NullableDecl Object var1) {
         if (var1 instanceof PowerSet) {
            PowerSet var2 = (PowerSet)var1;
            return this.inputSet.equals(var2.inputSet);
         } else {
            return super.equals(var1);
         }
      }

      public int hashCode() {
         return this.inputSet.keySet().hashCode() << this.inputSet.size() - 1;
      }

      public boolean isEmpty() {
         return false;
      }

      public Iterator<Set<E>> iterator() {
         return new AbstractIndexedListIterator<Set<E>>(this, this.size()) {
            final PowerSet this$0;

            {
               this.this$0 = var1;
            }

            protected Set<E> get(int var1) {
               return new SubSet(this.this$0.inputSet, var1);
            }
         };
      }

      public int size() {
         return 1 << this.inputSet.size();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("powerSet(");
         var1.append(this.inputSet);
         var1.append(")");
         return var1.toString();
      }
   }

   public abstract static class SetView<E> extends AbstractSet<E> {
      private SetView() {
      }

      // $FF: synthetic method
      SetView(Object var1) {
         this();
      }

      @Deprecated
      public final boolean add(E var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      public final boolean addAll(Collection<? extends E> var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      public final void clear() {
         throw new UnsupportedOperationException();
      }

      public <S extends Set<E>> S copyInto(S var1) {
         var1.addAll(this);
         return var1;
      }

      public ImmutableSet<E> immutableCopy() {
         return ImmutableSet.copyOf((Collection)this);
      }

      public abstract UnmodifiableIterator<E> iterator();

      @Deprecated
      public final boolean remove(Object var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      public final boolean removeAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }

      @Deprecated
      public final boolean retainAll(Collection<?> var1) {
         throw new UnsupportedOperationException();
      }
   }

   private static final class SubSet<E> extends AbstractSet<E> {
      private final ImmutableMap<E, Integer> inputSet;
      private final int mask;

      SubSet(ImmutableMap<E, Integer> var1, int var2) {
         this.inputSet = var1;
         this.mask = var2;
      }

      public boolean contains(@NullableDecl Object var1) {
         Integer var4 = (Integer)this.inputSet.get(var1);
         boolean var3 = true;
         if (var4 != null) {
            int var2 = this.mask;
            if ((1 << var4 & var2) != 0) {
               return var3;
            }
         }

         var3 = false;
         return var3;
      }

      public Iterator<E> iterator() {
         return new UnmodifiableIterator<E>(this) {
            final ImmutableList<E> elements;
            int remainingSetBits;
            final SubSet this$0;

            {
               this.this$0 = var1;
               this.elements = var1.inputSet.keySet().asList();
               this.remainingSetBits = var1.mask;
            }

            public boolean hasNext() {
               boolean var1;
               if (this.remainingSetBits != 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public E next() {
               int var1 = Integer.numberOfTrailingZeros(this.remainingSetBits);
               if (var1 != 32) {
                  this.remainingSetBits &= ~(1 << var1);
                  return this.elements.get(var1);
               } else {
                  throw new NoSuchElementException();
               }
            }
         };
      }

      public int size() {
         return Integer.bitCount(this.mask);
      }
   }

   static final class UnmodifiableNavigableSet<E> extends ForwardingSortedSet<E> implements NavigableSet<E>, Serializable {
      private static final long serialVersionUID = 0L;
      private final NavigableSet<E> delegate;
      @MonotonicNonNullDecl
      private transient UnmodifiableNavigableSet<E> descendingSet;
      private final SortedSet<E> unmodifiableDelegate;

      UnmodifiableNavigableSet(NavigableSet<E> var1) {
         this.delegate = (NavigableSet)Preconditions.checkNotNull(var1);
         this.unmodifiableDelegate = Collections.unmodifiableSortedSet(var1);
      }

      public E ceiling(E var1) {
         return this.delegate.ceiling(var1);
      }

      protected SortedSet<E> delegate() {
         return this.unmodifiableDelegate;
      }

      public Iterator<E> descendingIterator() {
         return Iterators.unmodifiableIterator(this.delegate.descendingIterator());
      }

      public NavigableSet<E> descendingSet() {
         UnmodifiableNavigableSet var2 = this.descendingSet;
         UnmodifiableNavigableSet var1 = var2;
         if (var2 == null) {
            var1 = new UnmodifiableNavigableSet(this.delegate.descendingSet());
            this.descendingSet = var1;
            var1.descendingSet = this;
         }

         return var1;
      }

      public E floor(E var1) {
         return this.delegate.floor(var1);
      }

      public NavigableSet<E> headSet(E var1, boolean var2) {
         return Sets.unmodifiableNavigableSet(this.delegate.headSet(var1, var2));
      }

      public E higher(E var1) {
         return this.delegate.higher(var1);
      }

      public E lower(E var1) {
         return this.delegate.lower(var1);
      }

      public E pollFirst() {
         throw new UnsupportedOperationException();
      }

      public E pollLast() {
         throw new UnsupportedOperationException();
      }

      public NavigableSet<E> subSet(E var1, boolean var2, E var3, boolean var4) {
         return Sets.unmodifiableNavigableSet(this.delegate.subSet(var1, var2, var3, var4));
      }

      public NavigableSet<E> tailSet(E var1, boolean var2) {
         return Sets.unmodifiableNavigableSet(this.delegate.tailSet(var1, var2));
      }
   }
}
