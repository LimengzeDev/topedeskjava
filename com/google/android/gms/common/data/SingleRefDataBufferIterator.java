package com.google.android.gms.common.data;

import java.util.NoSuchElementException;

public class SingleRefDataBufferIterator<T> extends DataBufferIterator<T> {
   private T zamg;

   public SingleRefDataBufferIterator(DataBuffer<T> var1) {
      super(var1);
   }

   public T next() {
      StringBuilder var2;
      if (this.hasNext()) {
         ++this.zall;
         if (this.zall == 0) {
            Object var4 = this.zalk.get(0);
            this.zamg = var4;
            if (!(var4 instanceof DataBufferRef)) {
               String var3 = String.valueOf(this.zamg.getClass());
               var2 = new StringBuilder(String.valueOf(var3).length() + 44);
               var2.append("DataBuffer reference of type ");
               var2.append(var3);
               var2.append(" is not movable");
               throw new IllegalStateException(var2.toString());
            }
         } else {
            ((DataBufferRef)this.zamg).zag(this.zall);
         }

         return this.zamg;
      } else {
         int var1 = this.zall;
         var2 = new StringBuilder(46);
         var2.append("Cannot advance the iterator beyond ");
         var2.append(var1);
         throw new NoSuchElementException(var2.toString());
      }
   }
}
