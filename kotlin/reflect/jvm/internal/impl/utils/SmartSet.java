package kotlin.reflect.jvm.internal.impl.utils;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

public final class SmartSet<T> extends AbstractSet<T> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private Object data;
   private int size;

   private SmartSet() {
   }

   // $FF: synthetic method
   public SmartSet(DefaultConstructorMarker var1) {
      this();
   }

   @JvmStatic
   public static final <T> SmartSet<T> create() {
      return Companion.create();
   }

   public boolean add(T var1) {
      if (this.size() == 0) {
         this.data = var1;
      } else if (this.size() == 1) {
         if (Intrinsics.areEqual(this.data, var1)) {
            return false;
         }

         this.data = new Object[]{this.data, var1};
      } else {
         Object var2;
         if (this.size() < 5) {
            var2 = this.data;
            Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            Object[] var3 = (Object[])var2;
            if (ArraysKt.contains(var3, var1)) {
               return false;
            }

            if (this.size() == 4) {
               LinkedHashSet var4 = SetsKt.linkedSetOf(Arrays.copyOf(var3, var3.length));
               var4.add(var1);
               var1 = var4;
            } else {
               var3 = Arrays.copyOf(var3, this.size() + 1);
               Intrinsics.checkNotNullExpressionValue(var3, "copyOf(this, newSize)");
               var3[var3.length - 1] = var1;
               var1 = var3;
            }

            this.data = var1;
         } else {
            var2 = this.data;
            Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            if (!TypeIntrinsics.asMutableSet(var2).add(var1)) {
               return false;
            }
         }
      }

      this.setSize(this.size() + 1);
      return true;
   }

   public void clear() {
      this.data = null;
      this.setSize(0);
   }

   public boolean contains(Object var1) {
      boolean var2;
      if (this.size() == 0) {
         var2 = false;
      } else if (this.size() == 1) {
         var2 = Intrinsics.areEqual(this.data, var1);
      } else {
         Object var3;
         if (this.size() < 5) {
            var3 = this.data;
            Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            var2 = ArraysKt.contains((Object[])var3, var1);
         } else {
            var3 = this.data;
            Intrinsics.checkNotNull(var3, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
            var2 = ((Set)var3).contains(var1);
         }
      }

      return var2;
   }

   public int getSize() {
      return this.size;
   }

   public Iterator<T> iterator() {
      Iterator var1;
      if (this.size() == 0) {
         var1 = Collections.emptySet().iterator();
      } else if (this.size() == 1) {
         var1 = (Iterator)(new SingletonIterator(this.data));
      } else {
         Object var2;
         if (this.size() < 5) {
            var2 = this.data;
            Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
            var1 = (Iterator)(new ArrayIterator((Object[])var2));
         } else {
            var2 = this.data;
            Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
            var1 = TypeIntrinsics.asMutableSet(var2).iterator();
         }
      }

      return var1;
   }

   public void setSize(int var1) {
      this.size = var1;
   }

   private static final class ArrayIterator<T> implements Iterator<T>, KMutableIterator {
      private final Iterator<T> arrayIterator;

      public ArrayIterator(T[] var1) {
         Intrinsics.checkNotNullParameter(var1, "array");
         super();
         this.arrayIterator = ArrayIteratorKt.iterator(var1);
      }

      public boolean hasNext() {
         return this.arrayIterator.hasNext();
      }

      public T next() {
         return this.arrayIterator.next();
      }

      public Void remove() {
         throw new UnsupportedOperationException();
      }
   }

   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      @JvmStatic
      public final <T> SmartSet<T> create() {
         return new SmartSet((DefaultConstructorMarker)null);
      }

      @JvmStatic
      public final <T> SmartSet<T> create(Collection<? extends T> var1) {
         Intrinsics.checkNotNullParameter(var1, "set");
         SmartSet var2 = new SmartSet((DefaultConstructorMarker)null);
         var2.addAll(var1);
         return var2;
      }
   }

   private static final class SingletonIterator<T> implements Iterator<T>, KMutableIterator {
      private final T element;
      private boolean hasNext;

      public SingletonIterator(T var1) {
         this.element = var1;
         this.hasNext = true;
      }

      public boolean hasNext() {
         return this.hasNext;
      }

      public T next() {
         if (this.hasNext) {
            this.hasNext = false;
            return this.element;
         } else {
            throw new NoSuchElementException();
         }
      }

      public Void remove() {
         throw new UnsupportedOperationException();
      }
   }
}
