package io.netty.util.internal;

import java.util.Iterator;
import java.util.Objects;

public final class ReadOnlyIterator<T> implements Iterator<T> {
   private final Iterator<? extends T> iterator;

   public ReadOnlyIterator(Iterator<? extends T> var1) {
      Objects.requireNonNull(var1, "iterator");
      this.iterator = var1;
   }

   public boolean hasNext() {
      return this.iterator.hasNext();
   }

   public T next() {
      return this.iterator.next();
   }

   public void remove() {
      throw new UnsupportedOperationException("read-only");
   }
}
