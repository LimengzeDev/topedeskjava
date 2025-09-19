package io.reactivex.internal.queue;

import io.reactivex.internal.fuseable.SimplePlainQueue;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public final class MpscLinkedQueue<T> implements SimplePlainQueue<T> {
   private final AtomicReference<LinkedQueueNode<T>> consumerNode = new AtomicReference();
   private final AtomicReference<LinkedQueueNode<T>> producerNode = new AtomicReference();

   public MpscLinkedQueue() {
      LinkedQueueNode var1 = new LinkedQueueNode();
      this.spConsumerNode(var1);
      this.xchgProducerNode(var1);
   }

   public void clear() {
      while(this.poll() != null && !this.isEmpty()) {
      }

   }

   public boolean isEmpty() {
      boolean var1;
      if (this.lvConsumerNode() == this.lvProducerNode()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   LinkedQueueNode<T> lpConsumerNode() {
      return (LinkedQueueNode)this.consumerNode.get();
   }

   LinkedQueueNode<T> lvConsumerNode() {
      return (LinkedQueueNode)this.consumerNode.get();
   }

   LinkedQueueNode<T> lvProducerNode() {
      return (LinkedQueueNode)this.producerNode.get();
   }

   public boolean offer(T var1) {
      Objects.requireNonNull(var1, "Null is not a valid element");
      LinkedQueueNode var2 = new LinkedQueueNode(var1);
      this.xchgProducerNode(var2).soNext(var2);
      return true;
   }

   public boolean offer(T var1, T var2) {
      this.offer(var1);
      this.offer(var2);
      return true;
   }

   public T poll() {
      LinkedQueueNode var2 = this.lpConsumerNode();
      LinkedQueueNode var1 = var2.lvNext();
      Object var3;
      if (var1 != null) {
         var3 = var1.getAndNullValue();
         this.spConsumerNode(var1);
         return var3;
      } else if (var2 == this.lvProducerNode()) {
         return null;
      } else {
         do {
            var1 = var2.lvNext();
         } while(var1 == null);

         var3 = var1.getAndNullValue();
         this.spConsumerNode(var1);
         return var3;
      }
   }

   void spConsumerNode(LinkedQueueNode<T> var1) {
      this.consumerNode.lazySet(var1);
   }

   LinkedQueueNode<T> xchgProducerNode(LinkedQueueNode<T> var1) {
      return (LinkedQueueNode)this.producerNode.getAndSet(var1);
   }

   static final class LinkedQueueNode<E> extends AtomicReference<LinkedQueueNode<E>> {
      private static final long serialVersionUID = 2404266111789071508L;
      private E value;

      LinkedQueueNode() {
      }

      LinkedQueueNode(E var1) {
         this.spValue(var1);
      }

      public E getAndNullValue() {
         Object var1 = this.lpValue();
         this.spValue((Object)null);
         return var1;
      }

      public E lpValue() {
         return this.value;
      }

      public LinkedQueueNode<E> lvNext() {
         return (LinkedQueueNode)this.get();
      }

      public void soNext(LinkedQueueNode<E> var1) {
         this.lazySet(var1);
      }

      public void spValue(E var1) {
         this.value = var1;
      }
   }
}
