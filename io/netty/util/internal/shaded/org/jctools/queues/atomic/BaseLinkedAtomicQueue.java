package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;
import java.util.Iterator;

abstract class BaseLinkedAtomicQueue<E> extends BaseLinkedAtomicQueuePad2<E> {
   public int capacity() {
      return -1;
   }

   public int drain(MessagePassingQueue.Consumer<E> var1) {
      long var3 = 0L;

      long var5;
      do {
         int var2 = this.drain(var1, 4096);
         var5 = var3 + (long)var2;
         if (var2 != 4096) {
            break;
         }

         var3 = var5;
      } while(var5 <= 2147479551L);

      return (int)var5;
   }

   public int drain(MessagePassingQueue.Consumer<E> var1, int var2) {
      LinkedQueueAtomicNode var4 = this.consumerNode;

      LinkedQueueAtomicNode var5;
      for(int var3 = 0; var3 < var2; var4 = var5) {
         var5 = var4.lvNext();
         if (var5 == null) {
            return var3;
         }

         var1.accept(this.getSingleConsumerNodeValue(var4, var5));
         ++var3;
      }

      return var2;
   }

   public void drain(MessagePassingQueue.Consumer<E> var1, MessagePassingQueue.WaitStrategy var2, MessagePassingQueue.ExitCondition var3) {
      LinkedQueueAtomicNode var8 = this.consumerNode;
      int var4 = 0;

      while(var3.keepRunning()) {
         int var5 = 0;
         int var6 = var4;
         LinkedQueueAtomicNode var7 = var8;

         while(true) {
            var8 = var7;
            var4 = var6;
            if (var5 >= 4096) {
               break;
            }

            var8 = var7.lvNext();
            if (var8 == null) {
               var4 = var2.idle(var6);
            } else {
               var1.accept(this.getSingleConsumerNodeValue(var7, var8));
               var7 = var8;
               var4 = 0;
            }

            ++var5;
            var6 = var4;
         }
      }

   }

   protected E getSingleConsumerNodeValue(LinkedQueueAtomicNode<E> var1, LinkedQueueAtomicNode<E> var2) {
      Object var3 = var2.getAndNullValue();
      var1.soNext(var1);
      this.spConsumerNode(var2);
      return var3;
   }

   public final boolean isEmpty() {
      boolean var1;
      if (this.lvConsumerNode() == this.lvProducerNode()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final Iterator<E> iterator() {
      throw new UnsupportedOperationException();
   }

   protected final LinkedQueueAtomicNode<E> newNode() {
      return new LinkedQueueAtomicNode();
   }

   protected final LinkedQueueAtomicNode<E> newNode(E var1) {
      return new LinkedQueueAtomicNode(var1);
   }

   public boolean relaxedOffer(E var1) {
      return this.offer(var1);
   }

   public E relaxedPeek() {
      LinkedQueueAtomicNode var1 = this.lpConsumerNode().lvNext();
      return var1 != null ? var1.lpValue() : null;
   }

   public E relaxedPoll() {
      LinkedQueueAtomicNode var2 = this.lpConsumerNode();
      LinkedQueueAtomicNode var1 = var2.lvNext();
      return var1 != null ? this.getSingleConsumerNodeValue(var2, var1) : null;
   }

   public final int size() {
      LinkedQueueAtomicNode var2 = this.lvConsumerNode();
      LinkedQueueAtomicNode var4 = this.lvProducerNode();

      int var1;
      LinkedQueueAtomicNode var3;
      for(var1 = 0; var2 != var4 && var2 != null && var1 < Integer.MAX_VALUE; var2 = var3) {
         var3 = var2.lvNext();
         if (var3 == var2) {
            return var1;
         }

         ++var1;
      }

      return var1;
   }

   public String toString() {
      return this.getClass().getName();
   }
}
