package com.googlecode.mp4parser.util;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class LazyList<E> extends AbstractList<E> {
   private static final Logger LOG = Logger.getLogger(LazyList.class);
   Iterator<E> elementSource;
   List<E> underlying;

   public LazyList(List<E> var1, Iterator<E> var2) {
      this.underlying = var1;
      this.elementSource = var2;
   }

   private void blowup() {
      LOG.logDebug("blowup running");

      while(this.elementSource.hasNext()) {
         this.underlying.add(this.elementSource.next());
      }

   }

   public E get(int var1) {
      if (this.underlying.size() > var1) {
         return this.underlying.get(var1);
      } else if (this.elementSource.hasNext()) {
         this.underlying.add(this.elementSource.next());
         return this.get(var1);
      } else {
         throw new NoSuchElementException();
      }
   }

   public List<E> getUnderlying() {
      return this.underlying;
   }

   public Iterator<E> iterator() {
      return new Iterator<E>(this) {
         int pos;
         final LazyList this$0;

         {
            this.this$0 = var1;
            this.pos = 0;
         }

         public boolean hasNext() {
            return this.pos < this.this$0.underlying.size() || this.this$0.elementSource.hasNext();
         }

         public E next() {
            if (this.pos < this.this$0.underlying.size()) {
               List var2 = this.this$0.underlying;
               int var1 = this.pos++;
               return var2.get(var1);
            } else {
               this.this$0.underlying.add(this.this$0.elementSource.next());
               return this.next();
            }
         }

         public void remove() {
            throw new UnsupportedOperationException();
         }
      };
   }

   public int size() {
      LOG.logDebug("potentially expensive size() call");
      this.blowup();
      return this.underlying.size();
   }
}
