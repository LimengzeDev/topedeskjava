package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceArray;

public class MpscAtomicArrayQueue<E> extends MpscAtomicArrayQueueL3Pad<E> {
   public MpscAtomicArrayQueue(int var1) {
      super(var1);
   }

   public int drain(MessagePassingQueue.Consumer<E> var1) {
      return this.drain(var1, this.capacity());
   }

   public int drain(MessagePassingQueue.Consumer<E> var1, int var2) {
      AtomicReferenceArray var11 = this.buffer;
      int var4 = this.mask;
      long var6 = this.lpConsumerIndex();

      for(int var3 = 0; var3 < var2; ++var3) {
         long var8 = (long)var3 + var6;
         int var5 = this.calcElementOffset(var8, var4);
         Object var10 = lvElement(var11, var5);
         if (var10 == null) {
            return var3;
         }

         spElement(var11, var5, (Object)null);
         this.soConsumerIndex(var8 + 1L);
         var1.accept(var10);
      }

      return var2;
   }

   public void drain(MessagePassingQueue.Consumer<E> var1, MessagePassingQueue.WaitStrategy var2, MessagePassingQueue.ExitCondition var3) {
      AtomicReferenceArray var12 = this.buffer;
      int var7 = this.mask;
      long var8 = this.lpConsumerIndex();
      int var6 = 0;

      while(var3.keepRunning()) {
         int var5 = 0;
         int var4 = var6;
         long var10 = var8;

         while(true) {
            var8 = var10;
            var6 = var4;
            if (var5 >= 4096) {
               break;
            }

            var6 = this.calcElementOffset(var10, var7);
            Object var13 = lvElement(var12, var6);
            if (var13 == null) {
               var4 = var2.idle(var4);
            } else {
               ++var10;
               spElement(var12, var6, (Object)null);
               this.soConsumerIndex(var10);
               var1.accept(var13);
               var4 = 0;
            }

            ++var5;
         }
      }

   }

   public final int failFastOffer(E var1) {
      Objects.requireNonNull(var1);
      int var2 = this.mask;
      long var5 = (long)(var2 + 1);
      long var3 = this.lvProducerIndex();
      if (var3 >= this.lvProducerLimit()) {
         var5 += this.lvConsumerIndex();
         if (var3 >= var5) {
            return 1;
         }

         this.soProducerLimit(var5);
      }

      if (!this.casProducerIndex(var3, 1L + var3)) {
         return -1;
      } else {
         var2 = this.calcElementOffset(var3, var2);
         soElement(this.buffer, var2, var1);
         return 0;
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
      int var4 = this.mask;
      long var12 = (long)(var4 + 1);
      long var8 = this.lvProducerLimit();

      byte var3;
      int var5;
      long var14;
      do {
         var14 = this.lvProducerIndex();
         long var10 = var8 - var14;
         var3 = 0;
         long var6 = var10;
         if (var10 <= 0L) {
            var8 = this.lvConsumerIndex() + var12;
            var6 = var8 - var14;
            if (var6 <= 0L) {
               return 0;
            }

            this.soProducerLimit(var8);
         }

         var5 = Math.min((int)var6, var2);
      } while(!this.casProducerIndex(var14, (long)var5 + var14));

      AtomicReferenceArray var16 = this.buffer;

      for(var2 = var3; var2 < var5; ++var2) {
         soElement(var16, this.calcElementOffset((long)var2 + var14, var4), var1.get());
      }

      return var5;
   }

   public void fill(MessagePassingQueue.Supplier<E> var1, MessagePassingQueue.WaitStrategy var2, MessagePassingQueue.ExitCondition var3) {
      label15:
      while(true) {
         for(int var4 = 0; var3.keepRunning(); var4 = var2.idle(var4)) {
            if (this.fill(var1, PortableJvmInfo.RECOMENDED_OFFER_BATCH) != 0) {
               continue label15;
            }
         }

         return;
      }
   }

   public boolean offer(E var1) {
      Objects.requireNonNull(var1);
      int var2 = this.mask;
      long var3 = this.lvProducerLimit();

      long var7;
      do {
         var7 = this.lvProducerIndex();
         long var5 = var3;
         if (var7 >= var3) {
            var5 = this.lvConsumerIndex() + (long)var2 + 1L;
            if (var7 >= var5) {
               return false;
            }

            this.soProducerLimit(var5);
         }

         var3 = var5;
      } while(!this.casProducerIndex(var7, 1L + var7));

      var2 = this.calcElementOffset(var7, var2);
      soElement(this.buffer, var2, var1);
      return true;
   }

   public boolean offerIfBelowThreshold(E var1, int var2) {
      Objects.requireNonNull(var1);
      int var3 = this.mask;
      long var8 = (long)(var3 + 1);
      long var4 = this.lvProducerLimit();

      long var10;
      do {
         var10 = this.lvProducerIndex();
         long var12 = (long)var2;
         long var6 = var4;
         if (var8 - (var4 - var10) >= var12) {
            var4 = this.lvConsumerIndex();
            if (var10 - var4 >= var12) {
               return false;
            }

            var6 = var4 + var8;
            this.soProducerLimit(var6);
         }

         var4 = var6;
      } while(!this.casProducerIndex(var10, 1L + var10));

      var2 = this.calcElementOffset(var10, var3);
      soElement(this.buffer, var2, var1);
      return true;
   }

   public E peek() {
      AtomicReferenceArray var6 = this.buffer;
      long var2 = this.lpConsumerIndex();
      int var1 = this.calcElementOffset(var2);
      Object var5 = lvElement(var6, var1);
      Object var4 = var5;
      if (var5 == null) {
         if (var2 == this.lvProducerIndex()) {
            return null;
         }

         do {
            var4 = lvElement(var6, var1);
         } while(var4 == null);
      }

      return var4;
   }

   public E poll() {
      long var2 = this.lpConsumerIndex();
      int var1 = this.calcElementOffset(var2);
      AtomicReferenceArray var6 = this.buffer;
      Object var5 = lvElement(var6, var1);
      Object var4 = var5;
      if (var5 == null) {
         if (var2 == this.lvProducerIndex()) {
            return null;
         }

         do {
            var4 = lvElement(var6, var1);
         } while(var4 == null);
      }

      spElement(var6, var1, (Object)null);
      this.soConsumerIndex(var2 + 1L);
      return var4;
   }

   public boolean relaxedOffer(E var1) {
      return this.offer(var1);
   }

   public E relaxedPeek() {
      AtomicReferenceArray var2 = this.buffer;
      int var1 = this.mask;
      return lvElement(var2, this.calcElementOffset(this.lpConsumerIndex(), var1));
   }

   public E relaxedPoll() {
      AtomicReferenceArray var4 = this.buffer;
      long var2 = this.lpConsumerIndex();
      int var1 = this.calcElementOffset(var2);
      Object var5 = lvElement(var4, var1);
      if (var5 == null) {
         return null;
      } else {
         spElement(var4, var1, (Object)null);
         this.soConsumerIndex(var2 + 1L);
         return var5;
      }
   }

   @Deprecated
   public int weakOffer(E var1) {
      return this.failFastOffer(var1);
   }
}
