package com.google.common.collect;

abstract class IndexedImmutableSet<E> extends ImmutableSet<E> {
   int copyIntoArray(Object[] var1, int var2) {
      return this.asList().copyIntoArray(var1, var2);
   }

   ImmutableList<E> createAsList() {
      return new ImmutableList<E>(this) {
         final IndexedImmutableSet this$0;

         {
            this.this$0 = var1;
         }

         public E get(int var1) {
            return this.this$0.get(var1);
         }

         boolean isPartialView() {
            return this.this$0.isPartialView();
         }

         public int size() {
            return this.this$0.size();
         }
      };
   }

   abstract E get(int var1);

   public UnmodifiableIterator<E> iterator() {
      return this.asList().iterator();
   }
}
