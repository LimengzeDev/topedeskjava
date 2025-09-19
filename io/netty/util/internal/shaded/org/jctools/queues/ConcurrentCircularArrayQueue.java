package io.netty.util.internal.shaded.org.jctools.queues;

import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.util.Iterator;

public abstract class ConcurrentCircularArrayQueue<E> extends ConcurrentCircularArrayQueueL0Pad<E> {
   protected final E[] buffer;
   protected final long mask;

   public ConcurrentCircularArrayQueue(int var1) {
      var1 = Pow2.roundToPowerOfTwo(var1);
      this.mask = (long)(var1 - 1);
      this.buffer = CircularArrayOffsetCalculator.allocate(var1);
   }

   protected static long calcElementOffset(long var0, long var2) {
      return CircularArrayOffsetCalculator.calcElementOffset(var0, var2);
   }

   protected final long calcElementOffset(long var1) {
      return calcElementOffset(var1, this.mask);
   }

   public int capacity() {
      return (int)(this.mask + 1L);
   }

   public void clear() {
      while(this.poll() != null) {
      }

   }

   public final long currentConsumerIndex() {
      return this.lvConsumerIndex();
   }

   public final long currentProducerIndex() {
      return this.lvProducerIndex();
   }

   public final boolean isEmpty() {
      return IndexedQueueSizeUtil.isEmpty(this);
   }

   public Iterator<E> iterator() {
      throw new UnsupportedOperationException();
   }

   public final int size() {
      return IndexedQueueSizeUtil.size(this);
   }

   public String toString() {
      return this.getClass().getName();
   }
}
