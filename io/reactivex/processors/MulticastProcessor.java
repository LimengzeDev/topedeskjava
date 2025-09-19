package io.reactivex.processors;

import io.reactivex.annotations.BackpressureKind;
import io.reactivex.annotations.BackpressureSupport;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

@BackpressureSupport(BackpressureKind.FULL)
@SchedulerSupport("none")
public final class MulticastProcessor<T> extends FlowableProcessor<T> {
   static final MulticastSubscription[] EMPTY = new MulticastSubscription[0];
   static final MulticastSubscription[] TERMINATED = new MulticastSubscription[0];
   final int bufferSize;
   int consumed;
   volatile boolean done;
   volatile Throwable error;
   int fusionMode;
   final int limit;
   final AtomicBoolean once;
   volatile SimpleQueue<T> queue;
   final boolean refcount;
   final AtomicReference<MulticastSubscription<T>[]> subscribers;
   final AtomicReference<Subscription> upstream;
   final AtomicInteger wip;

   MulticastProcessor(int var1, boolean var2) {
      ObjectHelper.verifyPositive(var1, "bufferSize");
      this.bufferSize = var1;
      this.limit = var1 - (var1 >> 2);
      this.wip = new AtomicInteger();
      this.subscribers = new AtomicReference(EMPTY);
      this.upstream = new AtomicReference();
      this.refcount = var2;
      this.once = new AtomicBoolean();
   }

   @CheckReturnValue
   public static <T> MulticastProcessor<T> create() {
      return new MulticastProcessor(bufferSize(), false);
   }

   @CheckReturnValue
   public static <T> MulticastProcessor<T> create(int var0) {
      return new MulticastProcessor(var0, false);
   }

   @CheckReturnValue
   public static <T> MulticastProcessor<T> create(int var0, boolean var1) {
      return new MulticastProcessor(var0, var1);
   }

   @CheckReturnValue
   public static <T> MulticastProcessor<T> create(boolean var0) {
      return new MulticastProcessor(bufferSize(), var0);
   }

   boolean add(MulticastSubscription<T> var1) {
      MulticastSubscription[] var3;
      MulticastSubscription[] var4;
      do {
         var3 = (MulticastSubscription[])this.subscribers.get();
         if (var3 == TERMINATED) {
            return false;
         }

         int var2 = var3.length;
         var4 = new MulticastSubscription[var2 + 1];
         System.arraycopy(var3, 0, var4, 0, var2);
         var4[var2] = var1;
      } while(!this.subscribers.compareAndSet(var3, var4));

      return true;
   }

   void drain() {
      if (this.wip.getAndIncrement() == 0) {
         AtomicReference var15 = this.subscribers;
         int var1 = this.consumed;
         int var6 = this.limit;
         int var5 = this.fusionMode;
         int var2 = 1;

         int var4;
         do {
            int var3;
            label288:
            while(true) {
               SimpleQueue var16 = this.queue;
               var3 = var1;
               if (var16 == null) {
                  break;
               }

               MulticastSubscription[] var17 = (MulticastSubscription[])var15.get();
               var3 = var1;
               if (var17.length == 0) {
                  break;
               }

               var4 = var17.length;
               long var10 = -1L;

               long var8;
               for(var3 = 0; var3 < var4; var10 = var8) {
                  MulticastSubscription var14 = var17[var3];
                  long var12 = var14.get();
                  var8 = var10;
                  if (var12 >= 0L) {
                     if (var10 == -1L) {
                        var8 = var12 - var14.emitted;
                     } else {
                        var8 = Math.min(var10, var12 - var14.emitted);
                     }
                  }

                  ++var3;
               }

               MulticastSubscription[] var22;
               while(true) {
                  long var27;
                  var4 = (var27 = var10 - 0L) == 0L ? 0 : (var27 < 0L ? -1 : 1);
                  if (var4 <= 0) {
                     break;
                  }

                  var22 = (MulticastSubscription[])var15.get();
                  if (var22 == TERMINATED) {
                     var16.clear();
                     return;
                  }

                  if (var17 != var22) {
                     continue label288;
                  }

                  boolean var7 = this.done;

                  Object var23;
                  label277:
                  try {
                     var23 = var16.poll();
                  } catch (Throwable var20) {
                     Exceptions.throwIfFatal(var20);
                     SubscriptionHelper.cancel(this.upstream);
                     this.error = var20;
                     this.done = true;
                     var23 = null;
                     var7 = true;
                     break label277;
                  }

                  boolean var21;
                  if (var23 == null) {
                     var21 = true;
                  } else {
                     var21 = false;
                  }

                  if (var7 && var21) {
                     Throwable var25 = this.error;
                     if (var25 != null) {
                        MulticastSubscription[] var24 = (MulticastSubscription[])var15.getAndSet(TERMINATED);
                        var2 = var24.length;

                        for(var1 = 0; var1 < var2; ++var1) {
                           var24[var1].onError(var25);
                        }
                     } else {
                        var22 = (MulticastSubscription[])var15.getAndSet(TERMINATED);
                        var2 = var22.length;

                        for(var1 = 0; var1 < var2; ++var1) {
                           var22[var1].onComplete();
                        }
                     }

                     return;
                  }

                  if (var21) {
                     break;
                  }

                  var4 = var17.length;

                  for(var3 = 0; var3 < var4; ++var3) {
                     var17[var3].onNext(var23);
                  }

                  var8 = var10 - 1L;
                  var10 = var8;
                  if (var5 != 1) {
                     var3 = var1 + 1;
                     var1 = var3;
                     var10 = var8;
                     if (var3 == var6) {
                        ((Subscription)this.upstream.get()).request((long)var6);
                        var1 = 0;
                        var10 = var8;
                     }
                  }
               }

               if (var4 == 0) {
                  MulticastSubscription[] var18 = (MulticastSubscription[])var15.get();
                  var22 = TERMINATED;
                  if (var18 == var22) {
                     var16.clear();
                     return;
                  }

                  if (var17 != var18) {
                     continue;
                  }

                  if (this.done && var16.isEmpty()) {
                     Throwable var26 = this.error;
                     if (var26 != null) {
                        var22 = (MulticastSubscription[])var15.getAndSet(var22);
                        var2 = var22.length;

                        for(var1 = 0; var1 < var2; ++var1) {
                           var22[var1].onError(var26);
                        }
                     } else {
                        var22 = (MulticastSubscription[])var15.getAndSet(var22);
                        var2 = var22.length;

                        for(var1 = 0; var1 < var2; ++var1) {
                           var22[var1].onComplete();
                        }
                     }

                     return;
                  }
               }

               var3 = var1;
               break;
            }

            var4 = this.wip.addAndGet(-var2);
            var1 = var3;
            var2 = var4;
         } while(var4 != 0);

      }
   }

   public Throwable getThrowable() {
      Throwable var1;
      if (this.once.get()) {
         var1 = this.error;
      } else {
         var1 = null;
      }

      return var1;
   }

   public boolean hasComplete() {
      boolean var1;
      if (this.once.get() && this.error == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasSubscribers() {
      boolean var1;
      if (((MulticastSubscription[])this.subscribers.get()).length != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasThrowable() {
      boolean var1;
      if (this.once.get() && this.error != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean offer(T var1) {
      if (this.once.get()) {
         return false;
      } else {
         ObjectHelper.requireNonNull(var1, "offer called with null. Null values are generally not allowed in 2.x operators and sources.");
         if (this.fusionMode == 0 && this.queue.offer(var1)) {
            this.drain();
            return true;
         } else {
            return false;
         }
      }
   }

   public void onComplete() {
      if (this.once.compareAndSet(false, true)) {
         this.done = true;
         this.drain();
      }

   }

   public void onError(Throwable var1) {
      ObjectHelper.requireNonNull(var1, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
      if (this.once.compareAndSet(false, true)) {
         this.error = var1;
         this.done = true;
         this.drain();
      } else {
         RxJavaPlugins.onError(var1);
      }

   }

   public void onNext(T var1) {
      if (!this.once.get()) {
         if (this.fusionMode == 0) {
            ObjectHelper.requireNonNull(var1, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            if (!this.queue.offer(var1)) {
               SubscriptionHelper.cancel(this.upstream);
               this.onError(new MissingBackpressureException());
               return;
            }
         }

         this.drain();
      }
   }

   public void onSubscribe(Subscription var1) {
      if (SubscriptionHelper.setOnce(this.upstream, var1)) {
         if (var1 instanceof QueueSubscription) {
            QueueSubscription var3 = (QueueSubscription)var1;
            int var2 = var3.requestFusion(3);
            if (var2 == 1) {
               this.fusionMode = var2;
               this.queue = var3;
               this.done = true;
               this.drain();
               return;
            }

            if (var2 == 2) {
               this.fusionMode = var2;
               this.queue = var3;
               var1.request((long)this.bufferSize);
               return;
            }
         }

         this.queue = new SpscArrayQueue(this.bufferSize);
         var1.request((long)this.bufferSize);
      }

   }

   void remove(MulticastSubscription<T> var1) {
      while(true) {
         MulticastSubscription[] var7 = (MulticastSubscription[])this.subscribers.get();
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

         if (var3 >= 0) {
            if (var5 == 1) {
               if (this.refcount) {
                  if (!this.subscribers.compareAndSet(var7, TERMINATED)) {
                     continue;
                  }

                  SubscriptionHelper.cancel(this.upstream);
                  this.once.set(true);
               } else if (!this.subscribers.compareAndSet(var7, EMPTY)) {
                  continue;
               }
            } else {
               MulticastSubscription[] var6 = new MulticastSubscription[var5 - 1];
               System.arraycopy(var7, 0, var6, 0, var3);
               System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
               if (!this.subscribers.compareAndSet(var7, var6)) {
                  continue;
               }
            }
         }

         return;
      }
   }

   public void start() {
      if (SubscriptionHelper.setOnce(this.upstream, EmptySubscription.INSTANCE)) {
         this.queue = new SpscArrayQueue(this.bufferSize);
      }

   }

   public void startUnbounded() {
      if (SubscriptionHelper.setOnce(this.upstream, EmptySubscription.INSTANCE)) {
         this.queue = new SpscLinkedArrayQueue(this.bufferSize);
      }

   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      MulticastSubscription var2 = new MulticastSubscription(var1, this);
      var1.onSubscribe(var2);
      if (this.add(var2)) {
         if (var2.get() == Long.MIN_VALUE) {
            this.remove(var2);
         } else {
            this.drain();
         }
      } else {
         if (this.once.get() || !this.refcount) {
            Throwable var3 = this.error;
            if (var3 != null) {
               var1.onError(var3);
               return;
            }
         }

         var1.onComplete();
      }

   }

   static final class MulticastSubscription<T> extends AtomicLong implements Subscription {
      private static final long serialVersionUID = -363282618957264509L;
      final Subscriber<? super T> downstream;
      long emitted;
      final MulticastProcessor<T> parent;

      MulticastSubscription(Subscriber<? super T> var1, MulticastProcessor<T> var2) {
         this.downstream = var1;
         this.parent = var2;
      }

      public void cancel() {
         if (this.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.parent.remove(this);
         }

      }

      void onComplete() {
         if (this.get() != Long.MIN_VALUE) {
            this.downstream.onComplete();
         }

      }

      void onError(Throwable var1) {
         if (this.get() != Long.MIN_VALUE) {
            this.downstream.onError(var1);
         }

      }

      void onNext(T var1) {
         if (this.get() != Long.MIN_VALUE) {
            ++this.emitted;
            this.downstream.onNext(var1);
         }

      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            while(true) {
               long var7 = this.get();
               if (var7 == Long.MIN_VALUE) {
                  break;
               }

               long var3 = Long.MAX_VALUE;
               if (var7 == Long.MAX_VALUE) {
                  break;
               }

               long var5 = var7 + var1;
               if (var5 >= 0L) {
                  var3 = var5;
               }

               if (this.compareAndSet(var7, var3)) {
                  this.parent.drain();
                  break;
               }
            }
         }

      }
   }
}
