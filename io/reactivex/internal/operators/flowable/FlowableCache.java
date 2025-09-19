package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableCache<T> extends AbstractFlowableWithUpstream<T, T> implements FlowableSubscriber<T> {
   static final CacheSubscription[] EMPTY = new CacheSubscription[0];
   static final CacheSubscription[] TERMINATED = new CacheSubscription[0];
   final int capacityHint;
   volatile boolean done;
   Throwable error;
   final Node<T> head;
   final AtomicBoolean once;
   volatile long size;
   final AtomicReference<CacheSubscription<T>[]> subscribers;
   Node<T> tail;
   int tailOffset;

   public FlowableCache(Flowable<T> var1, int var2) {
      super(var1);
      this.capacityHint = var2;
      this.once = new AtomicBoolean();
      Node var3 = new Node(var2);
      this.head = var3;
      this.tail = var3;
      this.subscribers = new AtomicReference(EMPTY);
   }

   void add(CacheSubscription<T> var1) {
      CacheSubscription[] var3;
      CacheSubscription[] var4;
      do {
         var3 = (CacheSubscription[])this.subscribers.get();
         if (var3 == TERMINATED) {
            return;
         }

         int var2 = var3.length;
         var4 = new CacheSubscription[var2 + 1];
         System.arraycopy(var3, 0, var4, 0, var2);
         var4[var2] = var1;
      } while(!this.subscribers.compareAndSet(var3, var4));

   }

   long cachedEventCount() {
      return this.size;
   }

   boolean hasSubscribers() {
      boolean var1;
      if (((CacheSubscription[])this.subscribers.get()).length != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean isConnected() {
      return this.once.get();
   }

   public void onComplete() {
      this.done = true;
      CacheSubscription[] var3 = (CacheSubscription[])this.subscribers.getAndSet(TERMINATED);
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         this.replay(var3[var1]);
      }

   }

   public void onError(Throwable var1) {
      if (this.done) {
         RxJavaPlugins.onError(var1);
      } else {
         this.error = var1;
         this.done = true;
         CacheSubscription[] var4 = (CacheSubscription[])this.subscribers.getAndSet(TERMINATED);
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            this.replay(var4[var2]);
         }

      }
   }

   public void onNext(T var1) {
      int var4 = this.tailOffset;
      int var3 = this.capacityHint;
      int var2 = 0;
      if (var4 == var3) {
         Node var5 = new Node(var4);
         var5.values[0] = var1;
         this.tailOffset = 1;
         this.tail.next = var5;
         this.tail = var5;
      } else {
         this.tail.values[var4] = var1;
         this.tailOffset = var4 + 1;
      }

      ++this.size;
      CacheSubscription[] var6 = (CacheSubscription[])this.subscribers.get();

      for(var3 = var6.length; var2 < var3; ++var2) {
         this.replay(var6[var2]);
      }

   }

   public void onSubscribe(Subscription var1) {
      var1.request(Long.MAX_VALUE);
   }

   void remove(CacheSubscription<T> var1) {
      CacheSubscription[] var6;
      CacheSubscription[] var7;
      do {
         var7 = (CacheSubscription[])this.subscribers.get();
         int var5 = var7.length;
         if (var5 == 0) {
            return;
         }

         byte var4 = -1;
         int var2 = 0;

         int var3;
         while(true) {
            var3 = var4;
            if (var2 >= var5) {
               break;
            }

            if (var7[var2] == var1) {
               var3 = var2;
               break;
            }

            ++var2;
         }

         if (var3 < 0) {
            return;
         }

         if (var5 == 1) {
            var6 = EMPTY;
         } else {
            var6 = new CacheSubscription[var5 - 1];
            System.arraycopy(var7, 0, var6, 0, var3);
            System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
         }
      } while(!this.subscribers.compareAndSet(var7, var6));

   }

   void replay(CacheSubscription<T> var1) {
      if (var1.getAndIncrement() == 0) {
         long var6 = var1.index;
         int var2 = var1.offset;
         Node var12 = var1.node;
         AtomicLong var14 = var1.requested;
         Subscriber var13 = var1.downstream;
         int var5 = this.capacityHint;
         int var3 = 1;

         while(true) {
            while(true) {
               boolean var10 = this.done;
               boolean var4;
               if (this.size == var6) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (var10 && var4) {
                  var1.node = null;
                  Throwable var15 = this.error;
                  if (var15 != null) {
                     var13.onError(var15);
                  } else {
                     var13.onComplete();
                  }

                  return;
               }

               int var16;
               if (!var4) {
                  long var8 = var14.get();
                  if (var8 == Long.MIN_VALUE) {
                     var1.node = null;
                     return;
                  }

                  if (var8 != var6) {
                     var16 = var2;
                     Node var11 = var12;
                     if (var2 == var5) {
                        var11 = var12.next;
                        var16 = 0;
                     }

                     var13.onNext(var11.values[var16]);
                     var2 = var16 + 1;
                     ++var6;
                     var12 = var11;
                     continue;
                  }
               }

               var1.index = var6;
               var1.offset = var2;
               var1.node = var12;
               var16 = var1.addAndGet(-var3);
               var3 = var16;
               if (var16 == 0) {
                  return;
               }
            }
         }
      }
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      CacheSubscription var2 = new CacheSubscription(var1, this);
      var1.onSubscribe(var2);
      this.add(var2);
      if (!this.once.get() && this.once.compareAndSet(false, true)) {
         this.source.subscribe((FlowableSubscriber)this);
      } else {
         this.replay(var2);
      }

   }

   static final class CacheSubscription<T> extends AtomicInteger implements Subscription {
      private static final long serialVersionUID = 6770240836423125754L;
      final Subscriber<? super T> downstream;
      long index;
      Node<T> node;
      int offset;
      final FlowableCache<T> parent;
      final AtomicLong requested;

      CacheSubscription(Subscriber<? super T> var1, FlowableCache<T> var2) {
         this.downstream = var1;
         this.parent = var2;
         this.node = var2.head;
         this.requested = new AtomicLong();
      }

      public void cancel() {
         if (this.requested.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.parent.remove(this);
         }

      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.addCancel(this.requested, var1);
            this.parent.replay(this);
         }

      }
   }

   static final class Node<T> {
      volatile Node<T> next;
      final T[] values;

      Node(int var1) {
         this.values = (Object[])(new Object[var1]);
      }
   }
}
