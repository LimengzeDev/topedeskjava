package io.netty.util.internal.shaded.org.jctools.queues;

import java.util.Objects;

public class SpscLinkedQueue<E> extends BaseLinkedQueue<E> {
   public SpscLinkedQueue() {
      LinkedQueueNode var1 = this.newNode();
      this.spProducerNode(var1);
      this.spConsumerNode(var1);
      var1.soNext((LinkedQueueNode)null);
   }

   public int fill(MessagePassingQueue.Supplier<E> var1) {
      long var2 = 0L;

      long var4;
      do {
         this.fill(var1, 4096);
         var4 = var2 + 4096L;
         var2 = var4;
      } while(var4 <= 2147479551L);

      return (int)var4;
   }

   public int fill(MessagePassingQueue.Supplier<E> var1, int var2) {
      if (var2 == 0) {
         return 0;
      } else {
         LinkedQueueNode var5 = this.newNode(var1.get());
         int var3 = 1;

         LinkedQueueNode var4;
         LinkedQueueNode var6;
         for(var4 = var5; var3 < var2; var4 = var6) {
            var6 = this.newNode(var1.get());
            var4.soNext(var6);
            ++var3;
         }

         this.lpProducerNode().soNext(var5);
         this.spProducerNode(var4);
         return var2;
      }
   }

   public void fill(MessagePassingQueue.Supplier<E> var1, MessagePassingQueue.WaitStrategy var2, MessagePassingQueue.ExitCondition var3) {
      LinkedQueueNode var5 = this.producerNode;

      while(var3.keepRunning()) {
         int var4 = 0;
         LinkedQueueNode var6 = var5;

         while(true) {
            var5 = var6;
            if (var4 >= 4096) {
               break;
            }

            var5 = this.newNode(var1.get());
            var6.soNext(var5);
            this.producerNode = var5;
            ++var4;
            var6 = var5;
         }
      }

   }

   public boolean offer(E var1) {
      Objects.requireNonNull(var1);
      LinkedQueueNode var2 = this.newNode(var1);
      this.lpProducerNode().soNext(var2);
      this.spProducerNode(var2);
      return true;
   }

   public E peek() {
      return this.relaxedPeek();
   }

   public E poll() {
      return this.relaxedPoll();
   }
}
