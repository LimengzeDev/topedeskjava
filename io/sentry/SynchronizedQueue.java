package io.sentry;

import java.util.Queue;

final class SynchronizedQueue<E> extends SynchronizedCollection<E> implements Queue<E> {
   private static final long serialVersionUID = 1L;

   private SynchronizedQueue(Queue<E> var1) {
      super(var1);
   }

   protected SynchronizedQueue(Queue<E> var1, Object var2) {
      super(var1, var2);
   }

   static <E> SynchronizedQueue<E> synchronizedQueue(Queue<E> var0) {
      return new SynchronizedQueue(var0);
   }

   protected Queue<E> decorated() {
      return (Queue)super.decorated();
   }

   public E element() {
      // $FF: Couldn't be decompiled
   }

   public boolean equals(Object param1) {
      // $FF: Couldn't be decompiled
   }

   public int hashCode() {
      // $FF: Couldn't be decompiled
   }

   public boolean offer(E param1) {
      // $FF: Couldn't be decompiled
   }

   public E peek() {
      // $FF: Couldn't be decompiled
   }

   public E poll() {
      // $FF: Couldn't be decompiled
   }

   public E remove() {
      // $FF: Couldn't be decompiled
   }
}
