package io.netty.channel.group;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

final class CombinedIterator<E> implements Iterator<E> {
   private Iterator<E> currentIterator;
   private final Iterator<E> i1;
   private final Iterator<E> i2;

   CombinedIterator(Iterator<E> var1, Iterator<E> var2) {
      Objects.requireNonNull(var1, "i1");
      Objects.requireNonNull(var2, "i2");
      this.i1 = var1;
      this.i2 = var2;
      this.currentIterator = var1;
   }

   public boolean hasNext() {
      while(!this.currentIterator.hasNext()) {
         if (this.currentIterator != this.i1) {
            return false;
         }

         this.currentIterator = this.i2;
      }

      return true;
   }

   public E next() {
      while(true) {
         try {
            Object var1 = this.currentIterator.next();
            return var1;
         } catch (NoSuchElementException var2) {
            if (this.currentIterator != this.i1) {
               throw var2;
            }

            this.currentIterator = this.i2;
         }
      }
   }

   public void remove() {
      this.currentIterator.remove();
   }
}
