package com.google.android.gms.common.data;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class DataBufferIterator<T> implements Iterator<T> {
   protected final DataBuffer<T> zalk;
   protected int zall;

   public DataBufferIterator(DataBuffer<T> var1) {
      this.zalk = (DataBuffer)Preconditions.checkNotNull(var1);
      this.zall = -1;
   }

   public boolean hasNext() {
      return this.zall < this.zalk.getCount() - 1;
   }

   public T next() {
      int var1;
      if (this.hasNext()) {
         DataBuffer var3 = this.zalk;
         var1 = this.zall + 1;
         this.zall = var1;
         return var3.get(var1);
      } else {
         var1 = this.zall;
         StringBuilder var2 = new StringBuilder(46);
         var2.append("Cannot advance the iterator beyond ");
         var2.append(var1);
         throw new NoSuchElementException(var2.toString());
      }
   }

   public void remove() {
      throw new UnsupportedOperationException("Cannot remove elements from a DataBufferIterator");
   }
}
