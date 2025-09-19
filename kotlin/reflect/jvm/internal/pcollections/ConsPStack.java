package kotlin.reflect.jvm.internal.pcollections;

import java.util.Iterator;
import java.util.NoSuchElementException;

final class ConsPStack<E> implements Iterable<E> {
   private static final ConsPStack<Object> EMPTY = new ConsPStack();
   final E first;
   final ConsPStack<E> rest;
   private final int size;

   private ConsPStack() {
      this.size = 0;
      this.first = null;
      this.rest = null;
   }

   private ConsPStack(E var1, ConsPStack<E> var2) {
      this.first = var1;
      this.rest = var2;
      this.size = var2.size + 1;
   }

   public static <E> ConsPStack<E> empty() {
      return EMPTY;
   }

   private Iterator<E> iterator(int var1) {
      return new Itr(this.subList(var1));
   }

   private ConsPStack<E> minus(Object var1) {
      if (this.size == 0) {
         return this;
      } else if (this.first.equals(var1)) {
         return this.rest;
      } else {
         ConsPStack var2 = this.rest.minus(var1);
         return var2 == this.rest ? this : new ConsPStack(this.first, var2);
      }
   }

   private ConsPStack<E> subList(int var1) {
      if (var1 >= 0 && var1 <= this.size) {
         return var1 == 0 ? this : this.rest.subList(var1 - 1);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public E get(int var1) {
      if (var1 >= 0 && var1 <= this.size) {
         try {
            Object var4 = this.iterator(var1).next();
            return var4;
         } catch (NoSuchElementException var3) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Index: ");
            var2.append(var1);
            throw new IndexOutOfBoundsException(var2.toString());
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public Iterator<E> iterator() {
      return this.iterator(0);
   }

   public ConsPStack<E> minus(int var1) {
      return this.minus(this.get(var1));
   }

   public ConsPStack<E> plus(E var1) {
      return new ConsPStack(var1, this);
   }

   public int size() {
      return this.size;
   }

   private static class Itr<E> implements Iterator<E> {
      private ConsPStack<E> next;

      public Itr(ConsPStack<E> var1) {
         this.next = var1;
      }

      public boolean hasNext() {
         boolean var1;
         if (this.next.size > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public E next() {
         Object var1 = this.next.first;
         this.next = this.next.rest;
         return var1;
      }

      public void remove() {
         throw new UnsupportedOperationException();
      }
   }
}
