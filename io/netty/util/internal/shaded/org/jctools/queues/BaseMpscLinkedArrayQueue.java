package io.netty.util.internal.shaded.org.jctools.queues;

import io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import io.netty.util.internal.shaded.org.jctools.util.RangeUtil;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;
import java.util.Iterator;
import java.util.Objects;

public abstract class BaseMpscLinkedArrayQueue<E> extends BaseMpscLinkedArrayQueueColdProducerFields<E> implements MessagePassingQueue<E>, QueueProgressIndicators {
   private static final int CONTINUE_TO_P_INDEX_CAS = 0;
   private static final Object JUMP = new Object();
   private static final int QUEUE_FULL = 2;
   private static final int QUEUE_RESIZE = 3;
   private static final int RETRY = 1;

   public BaseMpscLinkedArrayQueue(int var1) {
      RangeUtil.checkGreaterThanOrEqual(var1, 2, "initialCapacity");
      var1 = Pow2.roundToPowerOfTwo(var1);
      long var2 = (long)(var1 - 1 << 1);
      Object[] var4 = CircularArrayOffsetCalculator.allocate(var1 + 1);
      this.producerBuffer = var4;
      this.producerMask = var2;
      this.consumerBuffer = var4;
      this.consumerMask = var2;
      this.soProducerLimit(var2);
   }

   private E[] getNextBuffer(E[] var1, long var2) {
      var2 = this.nextArrayOffset(var2);
      Object[] var4 = (Object[])UnsafeRefArrayAccess.lvElement(var1, var2);
      UnsafeRefArrayAccess.soElement(var1, var2, (Object)null);
      return var4;
   }

   private long newBufferAndOffset(E[] var1, long var2) {
      this.consumerBuffer = var1;
      this.consumerMask = (long)(LinkedArrayQueueUtil.length(var1) - 2 << 1);
      return LinkedArrayQueueUtil.modifiedCalcElementOffset(var2, this.consumerMask);
   }

   private E newBufferPeek(E[] var1, long var2) {
      Object var4 = UnsafeRefArrayAccess.lvElement(var1, this.newBufferAndOffset(var1, var2));
      if (var4 != null) {
         return var4;
      } else {
         throw new IllegalStateException("new buffer must have at least one element");
      }
   }

   private E newBufferPoll(E[] var1, long var2) {
      long var4 = this.newBufferAndOffset(var1, var2);
      Object var6 = UnsafeRefArrayAccess.lvElement(var1, var4);
      if (var6 != null) {
         UnsafeRefArrayAccess.soElement(var1, var4, (Object)null);
         this.soConsumerIndex(var2 + 2L);
         return var6;
      } else {
         throw new IllegalStateException("new buffer must have at least one element");
      }
   }

   private long nextArrayOffset(long var1) {
      return LinkedArrayQueueUtil.modifiedCalcElementOffset(var1 + 2L, Long.MAX_VALUE);
   }

   private int offerSlowPath(long var1, long var3, long var5) {
      long var7 = this.lvConsumerIndex();
      var1 = this.getCurrentBufferCapacity(var1) + var7;
      if (var1 > var3) {
         return !this.casProducerLimit(var5, var1) ? 1 : 0;
      } else if (this.availableInQueue(var3, var7) <= 0L) {
         return 2;
      } else {
         return this.casProducerIndex(var3, 1L + var3) ? 3 : 1;
      }
   }

   private void resize(long var1, E[] var3, long var4, E var6) {
      int var7 = this.getNextBufferSize(var3);
      Object[] var12 = CircularArrayOffsetCalculator.allocate(var7);
      this.producerBuffer = var12;
      long var8 = (long)(var7 - 2 << 1);
      this.producerMask = var8;
      long var10 = LinkedArrayQueueUtil.modifiedCalcElementOffset(var4, var1);
      UnsafeRefArrayAccess.soElement(var12, LinkedArrayQueueUtil.modifiedCalcElementOffset(var4, var8), var6);
      UnsafeRefArrayAccess.soElement(var3, this.nextArrayOffset(var1), var12);
      var1 = this.availableInQueue(var4, this.lvConsumerIndex());
      RangeUtil.checkPositive(var1, "availableInQueue");
      this.soProducerLimit(Math.min(var8, var1) + var4);
      this.soProducerIndex(var4 + 2L);
      UnsafeRefArrayAccess.soElement(var3, var10, JUMP);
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
         long var8 = this.lvProducerLimit();
         long var4 = this.lvProducerIndex();
         if ((var4 & 1L) != 1L) {
            long var10 = this.producerMask;
            Object[] var12 = this.producerBuffer;
            long var6 = Math.min(var8, (long)(var2 * 2) + var4);
            int var3;
            if (var4 >= var8 || var8 < var6) {
               var3 = this.offerSlowPath(var10, var4, var8);
               if (var3 == 0 || var3 == 1) {
                  continue;
               }

               if (var3 == 2) {
                  return 0;
               }

               if (var3 == 3) {
                  this.resize(var10, var12, var4, var1.get());
                  return 1;
               }
            }

            if (this.casProducerIndex(var4, var6)) {
               var3 = (int)((var6 - var4) / 2L);

               for(var2 = 0; var2 < var3; ++var2) {
                  UnsafeRefArrayAccess.soElement(var12, LinkedArrayQueueUtil.modifiedCalcElementOffset((long)(var2 * 2) + var4, var10), var1.get());
               }

               return var3;
            }
         }
      }
   }

   public void fill(MessagePassingQueue.Supplier<E> var1, MessagePassingQueue.WaitStrategy var2, MessagePassingQueue.ExitCondition var3) {
      label21:
      while(true) {
         if (var3.keepRunning()) {
            if (this.fill(var1, PortableJvmInfo.RECOMENDED_OFFER_BATCH) != 0) {
               continue;
            }

            int var4 = 0;

            while(true) {
               if (!var3.keepRunning() || this.fill(var1, PortableJvmInfo.RECOMENDED_OFFER_BATCH) != 0) {
                  continue label21;
               }

               var4 = var2.idle(var4);
            }
         }

         return;
      }
   }

   protected abstract long getCurrentBufferCapacity(long var1);

   protected abstract int getNextBufferSize(E[] var1);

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
      Object[] var9;
      label31:
      do {
         int var2;
         do {
            long var3;
            do {
               var3 = this.lvProducerLimit();
               var5 = this.lvProducerIndex();
            } while((var5 & 1L) == 1L);

            var7 = this.producerMask;
            var9 = this.producerBuffer;
            if (var3 > var5) {
               continue label31;
            }

            var2 = this.offerSlowPath(var7, var5, var3);
         } while(var2 == 1);

         if (var2 == 2) {
            return false;
         }

         if (var2 == 3) {
            this.resize(var7, var9, var5, var1);
            return true;
         }
      } while(!this.casProducerIndex(var5, 2L + var5));

      UnsafeRefArrayAccess.soElement(var9, LinkedArrayQueueUtil.modifiedCalcElementOffset(var5, var7), var1);
      return true;
   }

   public E peek() {
      Object[] var9 = this.consumerBuffer;
      long var1 = this.consumerIndex;
      long var5 = this.consumerMask;
      long var3 = LinkedArrayQueueUtil.modifiedCalcElementOffset(var1, var5);
      Object var8 = UnsafeRefArrayAccess.lvElement(var9, var3);
      Object var7 = var8;
      if (var8 == null) {
         var7 = var8;
         if (var1 != this.lvProducerIndex()) {
            do {
               var7 = UnsafeRefArrayAccess.lvElement(var9, var3);
            } while(var7 == null);
         }
      }

      return var7 == JUMP ? this.newBufferPeek(this.getNextBuffer(var9, var5), var1) : var7;
   }

   public E poll() {
      Object[] var9 = this.consumerBuffer;
      long var3 = this.consumerIndex;
      long var5 = this.consumerMask;
      long var1 = LinkedArrayQueueUtil.modifiedCalcElementOffset(var3, var5);
      Object var8 = UnsafeRefArrayAccess.lvElement(var9, var1);
      Object var7 = var8;
      if (var8 == null) {
         if (var3 == this.lvProducerIndex()) {
            return null;
         }

         do {
            var7 = UnsafeRefArrayAccess.lvElement(var9, var1);
         } while(var7 == null);
      }

      if (var7 == JUMP) {
         return this.newBufferPoll(this.getNextBuffer(var9, var5), var3);
      } else {
         UnsafeRefArrayAccess.soElement(var9, var1, (Object)null);
         this.soConsumerIndex(var3 + 2L);
         return var7;
      }
   }

   public boolean relaxedOffer(E var1) {
      return this.offer(var1);
   }

   public E relaxedPeek() {
      Object[] var5 = this.consumerBuffer;
      long var3 = this.consumerIndex;
      long var1 = this.consumerMask;
      Object var6 = UnsafeRefArrayAccess.lvElement(var5, LinkedArrayQueueUtil.modifiedCalcElementOffset(var3, var1));
      return var6 == JUMP ? this.newBufferPeek(this.getNextBuffer(var5, var1), var3) : var6;
   }

   public E relaxedPoll() {
      Object[] var7 = this.consumerBuffer;
      long var3 = this.consumerIndex;
      long var1 = this.consumerMask;
      long var5 = LinkedArrayQueueUtil.modifiedCalcElementOffset(var3, var1);
      Object var8 = UnsafeRefArrayAccess.lvElement(var7, var5);
      if (var8 == null) {
         return null;
      } else if (var8 == JUMP) {
         return this.newBufferPoll(this.getNextBuffer(var7, var1), var3);
      } else {
         UnsafeRefArrayAccess.soElement(var7, var5, (Object)null);
         this.soConsumerIndex(var3 + 2L);
         return var8;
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
