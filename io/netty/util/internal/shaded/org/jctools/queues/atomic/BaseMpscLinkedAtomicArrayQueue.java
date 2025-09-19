package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.queues.QueueProgressIndicators;
import io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import io.netty.util.internal.shaded.org.jctools.util.RangeUtil;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceArray;

public abstract class BaseMpscLinkedAtomicArrayQueue<E> extends BaseMpscLinkedAtomicArrayQueueColdProducerFields<E> implements MessagePassingQueue<E>, QueueProgressIndicators {
   private static final Object JUMP = new Object();

   public BaseMpscLinkedAtomicArrayQueue(int var1) {
      RangeUtil.checkGreaterThanOrEqual(var1, 2, "initialCapacity");
      var1 = Pow2.roundToPowerOfTwo(var1);
      long var2 = (long)(var1 - 1 << 1);
      AtomicReferenceArray var4 = LinkedAtomicArrayQueueUtil.allocate(var1 + 1);
      this.producerBuffer = var4;
      this.producerMask = var2;
      this.consumerBuffer = var4;
      this.consumerMask = var2;
      this.soProducerLimit(var2);
   }

   private AtomicReferenceArray<E> getNextBuffer(AtomicReferenceArray<E> var1, long var2) {
      int var4 = this.nextArrayOffset(var2);
      AtomicReferenceArray var5 = (AtomicReferenceArray)LinkedAtomicArrayQueueUtil.lvElement(var1, var4);
      LinkedAtomicArrayQueueUtil.soElement(var1, var4, (Object)null);
      return var5;
   }

   private int newBufferAndOffset(AtomicReferenceArray<E> var1, long var2) {
      this.consumerBuffer = var1;
      this.consumerMask = (long)(LinkedAtomicArrayQueueUtil.length(var1) - 2 << 1);
      return LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(var2, this.consumerMask);
   }

   private E newBufferPeek(AtomicReferenceArray<E> var1, long var2) {
      Object var4 = LinkedAtomicArrayQueueUtil.lvElement(var1, this.newBufferAndOffset(var1, var2));
      if (var4 != null) {
         return var4;
      } else {
         throw new IllegalStateException("new buffer must have at least one element");
      }
   }

   private E newBufferPoll(AtomicReferenceArray<E> var1, long var2) {
      int var4 = this.newBufferAndOffset(var1, var2);
      Object var5 = LinkedAtomicArrayQueueUtil.lvElement(var1, var4);
      if (var5 != null) {
         LinkedAtomicArrayQueueUtil.soElement(var1, var4, (Object)null);
         this.soConsumerIndex(var2 + 2L);
         return var5;
      } else {
         throw new IllegalStateException("new buffer must have at least one element");
      }
   }

   private int nextArrayOffset(long var1) {
      return LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(var1 + 2L, Long.MAX_VALUE);
   }

   private int offerSlowPath(long var1, long var3, long var5) {
      long var8 = this.lvConsumerIndex();
      var1 = this.getCurrentBufferCapacity(var1) + var8;
      byte var7 = 1;
      if (var1 > var3) {
         if (this.casProducerLimit(var5, var1)) {
            var7 = 0;
         }
      } else if (this.availableInQueue(var3, var8) <= 0L) {
         var7 = 2;
      } else if (this.casProducerIndex(var3, 1L + var3)) {
         var7 = 3;
      }

      return var7;
   }

   private void resize(long var1, AtomicReferenceArray<E> var3, long var4, E var6) {
      int var7 = this.getNextBufferSize(var3);
      AtomicReferenceArray var10 = LinkedAtomicArrayQueueUtil.allocate(var7);
      this.producerBuffer = var10;
      long var8 = (long)(var7 - 2 << 1);
      this.producerMask = var8;
      var7 = LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(var4, var1);
      LinkedAtomicArrayQueueUtil.soElement(var10, LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(var4, var8), var6);
      LinkedAtomicArrayQueueUtil.soElement(var3, this.nextArrayOffset(var1), var10);
      var1 = this.availableInQueue(var4, this.lvConsumerIndex());
      RangeUtil.checkPositive(var1, "availableInQueue");
      this.soProducerLimit(Math.min(var8, var1) + var4);
      this.soProducerIndex(var4 + 2L);
      LinkedAtomicArrayQueueUtil.soElement(var3, var7, JUMP);
   }

   protected abstract long availableInQueue(long var1, long var3);

   public abstract int capacity();

   public long currentConsumerIndex() {
      return this.lvConsumerIndex() / 2L;
   }

   public long currentProducerIndex() {
      return this.lvProducerIndex() / 2L;
   }

   public int drain(MessagePassingQueue.Consumer<E> var1) {
      return this.drain(var1, this.capacity());
   }

   public int drain(MessagePassingQueue.Consumer<E> var1, int var2) {
      int var3;
      for(var3 = 0; var3 < var2; ++var3) {
         Object var4 = this.relaxedPoll();
         if (var4 == null) {
            break;
         }

         var1.accept(var4);
      }

      return var3;
   }

   public void drain(MessagePassingQueue.Consumer<E> var1, MessagePassingQueue.WaitStrategy var2, MessagePassingQueue.ExitCondition var3) {
      label16:
      while(true) {
         for(int var4 = 0; var3.keepRunning(); var4 = var2.idle(var4)) {
            Object var5 = this.relaxedPoll();
            if (var5 != null) {
               var1.accept(var5);
               continue label16;
            }
         }

         return;
      }
   }

   public int fill(MessagePassingQueue.Supplier<E> var1) {
      int var3 = this.capacity();
      long var4 = 0L;

      long var6;
      do {
         int var2 = this.fill(var1, PortableJvmInfo.RECOMENDED_OFFER_BATCH);
         if (var2 == 0) {
            return (int)var4;
         }

         var6 = var4 + (long)var2;
         var4 = var6;
      } while(var6 <= (long)var3);

      return (int)var6;
   }

   public int fill(MessagePassingQueue.Supplier<E> var1, int var2) {
      while(true) {
         long var6 = this.lvProducerLimit();
         long var8 = this.lvProducerIndex();
         if ((var8 & 1L) != 1L) {
            long var10 = this.producerMask;
            AtomicReferenceArray var12 = this.producerBuffer;
            long var4 = Math.min(var6, (long)(var2 * 2) + var8);
            int var3;
            if (var8 == var6 || var6 < var4) {
               var3 = this.offerSlowPath(var10, var8, var6);
               if (var3 == 1) {
                  continue;
               }

               if (var3 == 2) {
                  return 0;
               }

               if (var3 == 3) {
                  this.resize(var10, var12, var8, var1.get());
                  return 1;
               }
            }

            if (this.casProducerIndex(var8, var4)) {
               var3 = (int)((var4 - var8) / 2L);

               for(var2 = 0; var2 < var3; ++var2) {
                  LinkedAtomicArrayQueueUtil.soElement(var12, LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset((long)(var2 * 2) + var8, var10), var1.get());
               }

               return var3;
            }
         }
      }
   }

   public void fill(MessagePassingQueue.Supplier<E> var1, MessagePassingQueue.WaitStrategy var2, MessagePassingQueue.ExitCondition var3) {
      while(var3.keepRunning()) {
         while(this.fill(var1, PortableJvmInfo.RECOMENDED_OFFER_BATCH) != 0 && var3.keepRunning()) {
         }

         for(int var4 = 0; var3.keepRunning() && this.fill(var1, PortableJvmInfo.RECOMENDED_OFFER_BATCH) == 0; var4 = var2.idle(var4)) {
         }
      }

   }

   protected abstract long getCurrentBufferCapacity(long var1);

   protected abstract int getNextBufferSize(AtomicReferenceArray<E> var1);

   public final boolean isEmpty() {
      boolean var1;
      if (this.lvConsumerIndex() == this.lvProducerIndex()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final Iterator<E> iterator() {
      throw new UnsupportedOperationException();
   }

   public boolean offer(E var1) {
      Objects.requireNonNull(var1);

      long var5;
      long var7;
      AtomicReferenceArray var9;
      label31:
      do {
         int var2;
         do {
            long var3;
            do {
               var3 = this.lvProducerLimit();
               var7 = this.lvProducerIndex();
            } while((var7 & 1L) == 1L);

            var5 = this.producerMask;
            var9 = this.producerBuffer;
            if (var3 > var7) {
               continue label31;
            }

            var2 = this.offerSlowPath(var5, var7, var3);
         } while(var2 == 1);

         if (var2 == 2) {
            return false;
         }

         if (var2 == 3) {
            this.resize(var5, var9, var7, var1);
            return true;
         }
      } while(!this.casProducerIndex(var7, 2L + var7));

      LinkedAtomicArrayQueueUtil.soElement(var9, LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(var7, var5), var1);
      return true;
   }

   public E peek() {
      AtomicReferenceArray var8 = this.consumerBuffer;
      long var2 = this.consumerIndex;
      long var4 = this.consumerMask;
      int var1 = LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(var2, var4);
      Object var7 = LinkedAtomicArrayQueueUtil.lvElement(var8, var1);
      Object var6 = var7;
      if (var7 == null) {
         var6 = var7;
         if (var2 != this.lvProducerIndex()) {
            while(true) {
               var7 = LinkedAtomicArrayQueueUtil.lvElement(var8, var1);
               var6 = var7;
               if (var7 == null) {
                  continue;
               }
            }
         }
      }

      return var6 == JUMP ? this.newBufferPeek(this.getNextBuffer(var8, var4), var2) : var6;
   }

   public E poll() {
      AtomicReferenceArray var8 = this.consumerBuffer;
      long var2 = this.consumerIndex;
      long var4 = this.consumerMask;
      int var1 = LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(var2, var4);
      Object var7 = LinkedAtomicArrayQueueUtil.lvElement(var8, var1);
      Object var6 = var7;
      if (var7 == null) {
         if (var2 == this.lvProducerIndex()) {
            return null;
         }

         do {
            var6 = LinkedAtomicArrayQueueUtil.lvElement(var8, var1);
         } while(var6 == null);
      }

      if (var6 == JUMP) {
         return this.newBufferPoll(this.getNextBuffer(var8, var4), var2);
      } else {
         LinkedAtomicArrayQueueUtil.soElement(var8, var1, (Object)null);
         this.soConsumerIndex(var2 + 2L);
         return var6;
      }
   }

   public boolean relaxedOffer(E var1) {
      return this.offer(var1);
   }

   public E relaxedPeek() {
      AtomicReferenceArray var6 = this.consumerBuffer;
      long var3 = this.consumerIndex;
      long var1 = this.consumerMask;
      Object var5 = LinkedAtomicArrayQueueUtil.lvElement(var6, LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(var3, var1));
      return var5 == JUMP ? this.newBufferPeek(this.getNextBuffer(var6, var1), var3) : var5;
   }

   public E relaxedPoll() {
      AtomicReferenceArray var7 = this.consumerBuffer;
      long var2 = this.consumerIndex;
      long var4 = this.consumerMask;
      int var1 = LinkedAtomicArrayQueueUtil.modifiedCalcElementOffset(var2, var4);
      Object var6 = LinkedAtomicArrayQueueUtil.lvElement(var7, var1);
      if (var6 == null) {
         return null;
      } else if (var6 == JUMP) {
         return this.newBufferPoll(this.getNextBuffer(var7, var4), var2);
      } else {
         LinkedAtomicArrayQueueUtil.soElement(var7, var1, (Object)null);
         this.soConsumerIndex(var2 + 2L);
         return var6;
      }
   }

   public final int size() {
      long var1 = this.lvConsumerIndex();

      while(true) {
         long var5 = this.lvProducerIndex();
         long var3 = this.lvConsumerIndex();
         if (var1 == var3) {
            var1 = var5 - var3 >> 1;
            return var1 > 2147483647L ? Integer.MAX_VALUE : (int)var1;
         }

         var1 = var3;
      }
   }

   public String toString() {
      return this.getClass().getName();
   }
}
