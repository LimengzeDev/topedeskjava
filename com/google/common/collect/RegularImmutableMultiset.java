package com.google.common.collect;

import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {
   static final RegularImmutableMultiset<Object> EMPTY = new RegularImmutableMultiset(ObjectCountHashMap.create());
   final transient ObjectCountHashMap<E> contents;
   @LazyInit
   private transient ImmutableSet<E> elementSet;
   private final transient int size;

   RegularImmutableMultiset(ObjectCountHashMap<E> var1) {
      this.contents = var1;
      long var3 = 0L;

      for(int var2 = 0; var2 < var1.size(); ++var2) {
         var3 += (long)var1.getValue(var2);
      }

      this.size = Ints.saturatedCast(var3);
   }

   public int count(@NullableDecl Object var1) {
      return this.contents.get(var1);
   }

   public ImmutableSet<E> elementSet() {
      ImmutableSet var2 = this.elementSet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new ElementSet(this);
         this.elementSet = (ImmutableSet)var1;
      }

      return (ImmutableSet)var1;
   }

   Multiset.Entry<E> getEntry(int var1) {
      return this.contents.getEntry(var1);
   }

   boolean isPartialView() {
      return false;
   }

   public int size() {
      return this.size;
   }

   Object writeReplace() {
      return new SerializedForm(this);
   }

   private final class ElementSet extends IndexedImmutableSet<E> {
      final RegularImmutableMultiset this$0;

      private ElementSet(RegularImmutableMultiset var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ElementSet(RegularImmutableMultiset var1, Object var2) {
         this(var1);
      }

      public boolean contains(@NullableDecl Object var1) {
         return this.this$0.contains(var1);
      }

      E get(int var1) {
         return this.this$0.contents.getKey(var1);
      }

      boolean isPartialView() {
         return true;
      }

      public int size() {
         return this.this$0.contents.size();
      }
   }

   private static class SerializedForm implements Serializable {
      private static final long serialVersionUID = 0L;
      final int[] counts;
      final Object[] elements;

      SerializedForm(Multiset<?> var1) {
         int var2 = var1.entrySet().size();
         this.elements = new Object[var2];
         this.counts = new int[var2];
         Iterator var4 = var1.entrySet().iterator();

         for(var2 = 0; var4.hasNext(); ++var2) {
            Multiset.Entry var3 = (Multiset.Entry)var4.next();
            this.elements[var2] = var3.getElement();
            this.counts[var2] = var3.getCount();
         }

      }

      Object readResolve() {
         ImmutableMultiset.Builder var3 = new ImmutableMultiset.Builder(this.elements.length);
         int var1 = 0;

         while(true) {
            Object[] var2 = this.elements;
            if (var1 >= var2.length) {
               return var3.build();
            }

            var3.addCopies(var2[var1], this.counts[var1]);
            ++var1;
         }
      }
   }
}
