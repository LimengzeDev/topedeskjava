package io.netty.util.internal.shaded.org.jctools.queues;

import io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo;
import io.netty.util.internal.shaded.org.jctools.util.UnsafeRefArrayAccess;
import java.util.Objects;

public class MpscArrayQueue<E> extends MpscArrayQueueL3Pad<E> {
   public MpscArrayQueue(int var1) {
      super(var1);
   }

   public int drain(MessagePassingQueue.Consumer<E> var1) {
      return this.drain(var1, this.capacity());
   }

   public int drain(MessagePassingQueue.Consumer<E> var1, int var2) {
      Object[] var13 = this.buffer;
      long var6 = this.mask;
      long var4 = this.lpConsumerIndex();

      for(int var3 = 0; var3 < var2; ++var3) {
         long var10 = (long)var3 + var4;
         long var8 = calcElementOffset(var10, var6);
         Object var12 = UnsafeRefArrayAccess.lvElement(var13, var8);
         if (var12 == null) {
            return var3;
         }

         UnsafeRefArrayAccess.spElement(var13, var8, (Object)null);
         this.soConsumerIndex(var10 + 1L);
         var1.accept(var12);
      }

      return var2;
   }

   public void drain(MessagePassingQueue.Consumer<E> var1, MessagePassingQueue.WaitStrategy var2, MessagePassingQueue.ExitCondition var3) {
      Object[] var13 = this.buffer;
      long var8 = this.mask;
      long var6 = this.lpConsumerIndex();
      int var4 = 0;

      while(var3.keepRunning()) {
         for(int var5 = 0; var5 < 4096; ++var5) {
            long var10 = calcElementOffset(var6, var8);
            Object var12 = UnsafeRefArrayAccess.lvElement(var13, var10);
            if (var12 == null) {
               var4 = var2.idle(var4);
            } else {
               ++var6;
               UnsafeRefArrayAccess.spElement(var13, var10, (Object)null);
               this.soConsumerIndex(var6);
               var1.accept(var12);
               var4 = 0;
            }
         }
      }

   }

   public final int failFastOffer(E var1) {
      Objects.requireNonNull(var1);
      long var2 = this.mask;
      long var6 = this.lvProducerIndex();
      if (var6 >= this.lvProducerLimit()) {
         long var4 = this.lvConsumerIndex() + var2 + 1L;
         if (var6 >= var4) {
            return 1;
         }

         this.soProducerLimit(var4);
      }

      if (!this.casProducerIndex(var6, 1L + var6)) {
         return -1;
      } else {
         var2 = calcElementOffset(var6, var2);
         UnsafeRefArrayAccess.soElement(this.buffer, var2, var1);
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
      long var11 = this.mask;
      long var7 = this.lvProducerLimit();

      byte var3;
      int var4;
      long var13;
      do {
         var13 = this.lvProducerIndex();
         long var9 = var7 - var13;
         var3 = 0;
         long var5 = var9;
         if (var9 <= 0L) {
            var7 = this.lvConsumerIndex() + 1L + var11;
            var5 = var7 - var13;
            if (var5 <= 0L) {
               return 0;
            }

            this.soProducerLimit(var7);
         }

         var4 = Math.min((int)var5, var2);
      } while(!this.casProducerIndex(var13, (long)var4 + var13));

      Object[] var15 = this.buffer;

      for(var2 = var3; var2 < var4; ++var2) {
         UnsafeRefArrayAccess.soElement(var15, calcElementOffset((long)var2 + var13, var11), var1.get());
      }

      return var4;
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
      long var6 = this.mask;
      long var2 = this.lvProducerLimit();

      long var8;
      do {
         var8 = this.lvProducerIndex();
         long var4 = var2;
         if (var8 >= var2) {
            var4 = this.lvConsumerIndex() + var6 + 1L;
            if (var8 >= var4) {
               return false;
            }

            this.soProducerLimit(var4);
         }

         var2 = var4;
      } while(!this.casProducerIndex(var8, 1L + var8));

      var2 = calcElementOffset(var8, var6);
      UnsafeRefArrayAccess.soElement(this.buffer, var2, var1);
      return true;
   }

   public boolean offerIfBelowThreshold(E var1, int var2) {
      Objects.requireNonNull(var1);
      long var7 = this.mask;
      long var9 = var7 + 1L;
      long var5 = this.lvProducerLimit();

      while(true) {
         long var11 = this.lvProducerIndex();
         long var13 = (long)var2;
         long var3 = var5;
         if (var9 - (var5 - var11) >= var13) {
            var3 = this.lvConsumerIndex();
            if (var11 - var3 >= var13) {
               return false;
            }

            var3 += var9;
            this.soProducerLimit(var3);
         }

         if (this.casProducerIndex(var11, var11 + 1L)) {
            var3 = calcElementOffset(var11, var7);
            UnsafeRefArrayAccess.soElement(this.buffer, var3, var1);
            return true;
         }

         var5 = var3;
      }
   }

   public E peek() {
      Object[] var7 = this.buffer;
      long var3 = this.lpConsumerIndex();
      long var1 = this.calcElementOffset(var3);
      Object var6 = UnsafeRefArrayAccess.lvElement(var7, var1);
      Object var5 = var6;
      if (var6 == null) {
         if (var3 == this.lvProducerIndex()) {
            return null;
         }

         do {
            var5 = UnsafeRefArrayAccess.lvElement(var7, var1);
         } while(var5 == null);
      }

      return var5;
   }

   public E poll() {
      long var1 = this.lpConsumerIndex();
      long var3 = this.calcElementOffset(var1);
      Object[] var7 = this.buffer;
      Object var6 = UnsafeRefArrayAccess.lvElement(var7, var3);
      Object var5 = var6;
      if (var6 == null) {
         if (var1 == this.lvProducerIndex()) {
            return null;
         }

         do {
            var5 = UnsafeRefArrayAccess.lvElement(var7, var3);
         } while(var5 == null);
      }

      UnsafeRefArrayAccess.spElement(var7, var3, (Object)null);
      this.soConsumerIndex(var1 + 1L);
      return var5;
   }

   public boolean relaxedOffer(E var1) {
      return this.offer(var1);
   }

   public E relaxedPeek() {
      Object[] var3 = this.buffer;
      long var1 = this.mask;
      return UnsafeRefArrayAccess.lvElement(var3, calcElementOffset(this.lpConsumerIndex(), var1));
   }

   public E relaxedPoll() {
      Object[] var6 = this.buffer;
      long var1 = this.lpConsumerIndex();
      long var3 = this.calcElementOffset(var1);
      Object var5 = UnsafeRefArrayAccess.lvElement(var6, var3);
      if (var5 == null) {
         return null;
      } else {
         UnsafeRefArrayAccess.spElement(var6, var3, (Object)null);
         this.soConsumerIndex(var1 + 1L);
         return var5;
      }
   }
}
