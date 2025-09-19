package io.reactivex.internal.operators.flowable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowablePublishAlt<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>, ResettableConnectable {
   final int bufferSize;
   final AtomicReference<PublishConnection<T>> current;
   final Publisher<T> source;

   public FlowablePublishAlt(Publisher<T> var1, int var2) {
      this.source = var1;
      this.bufferSize = var2;
      this.current = new AtomicReference();
   }

   public void connect(Consumer<? super Disposable> var1) {
      PublishConnection var4;
      PublishConnection var5;
      do {
         var5 = (PublishConnection)this.current.get();
         if (var5 != null) {
            var4 = var5;
            if (!var5.isDisposed()) {
               break;
            }
         }

         var4 = new PublishConnection(this.current, this.bufferSize);
      } while(!this.current.compareAndSet(var5, var4));

      boolean var3 = var4.connect.get();
      boolean var2 = true;
      if (var3 || !var4.connect.compareAndSet(false, true)) {
         var2 = false;
      }

      try {
         var1.accept(var4);
      } catch (Throwable var7) {
         Exceptions.throwIfFatal(var7);
         throw ExceptionHelper.wrapOrThrow(var7);
      }

      if (var2) {
         this.source.subscribe(var4);
      }

   }

   public int publishBufferSize() {
      return this.bufferSize;
   }

   public void resetIf(Disposable var1) {
      this.current.compareAndSet((PublishConnection)var1, (Object)null);
   }

   public Publisher<T> source() {
      return this.source;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      while(true) {
         PublishConnection var3 = (PublishConnection)this.current.get();
         PublishConnection var2 = var3;
         if (var3 == null) {
            var2 = new PublishConnection(this.current, this.bufferSize);
            if (!this.current.compareAndSet(var3, var2)) {
               continue;
            }
         }

         InnerSubscription var5 = new InnerSubscription(var1, var2);
         var1.onSubscribe(var5);
         if (var2.add(var5)) {
            if (var5.isCancelled()) {
               var2.remove(var5);
            } else {
               var2.drain();
            }

            return;
         }

         Throwable var4 = var2.error;
         if (var4 != null) {
            var1.onError(var4);
         } else {
            var1.onComplete();
         }

         return;
      }
   }

   static final class InnerSubscription<T> extends AtomicLong implements Subscription {
      private static final long serialVersionUID = 2845000326761540265L;
      final Subscriber<? super T> downstream;
      long emitted;
      final PublishConnection<T> parent;

      InnerSubscription(Subscriber<? super T> var1, PublishConnection<T> var2) {
         this.downstream = var1;
         this.parent = var2;
      }

      public void cancel() {
         if (this.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.parent.remove(this);
            this.parent.drain();
         }

      }

      public boolean isCancelled() {
         boolean var1;
         if (this.get() == Long.MIN_VALUE) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void request(long var1) {
         BackpressureHelper.addCancel(this, var1);
         this.parent.drain();
      }
   }

   static final class PublishConnection<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {
      static final InnerSubscription[] EMPTY = new InnerSubscription[0];
      static final InnerSubscription[] TERMINATED = new InnerSubscription[0];
      private static final long serialVersionUID = -1672047311619175801L;
      final int bufferSize;
      final AtomicBoolean connect;
      int consumed;
      final AtomicReference<PublishConnection<T>> current;
      volatile boolean done;
      Throwable error;
      volatile SimpleQueue<T> queue;
      int sourceMode;
      final AtomicReference<InnerSubscription<T>[]> subscribers;
      final AtomicReference<Subscription> upstream;

      PublishConnection(AtomicReference<PublishConnection<T>> var1, int var2) {
         this.current = var1;
         this.upstream = new AtomicReference();
         this.connect = new AtomicBoolean();
         this.bufferSize = var2;
         this.subscribers = new AtomicReference(EMPTY);
      }

      boolean add(InnerSubscription<T> var1) {
         InnerSubscription[] var3;
         InnerSubscription[] var4;
         do {
            var3 = (InnerSubscription[])this.subscribers.get();
            if (var3 == TERMINATED) {
               return false;
            }

            int var2 = var3.length;
            var4 = new InnerSubscription[var2 + 1];
            System.arraycopy(var3, 0, var4, 0, var2);
            var4[var2] = var1;
         } while(!this.subscribers.compareAndSet(var3, var4));

         return true;
      }

      boolean checkTerminated(boolean var1, boolean var2) {
         int var3 = 0;
         if (var1 && var2) {
            Throwable var5 = this.error;
            if (var5 != null) {
               this.signalError(var5);
            } else {
               InnerSubscription[] var6 = (InnerSubscription[])this.subscribers.getAndSet(TERMINATED);

               for(int var4 = var6.length; var3 < var4; ++var3) {
                  InnerSubscription var7 = var6[var3];
                  if (!var7.isCancelled()) {
                     var7.downstream.onComplete();
                  }
               }
            }

            return true;
         } else {
            return false;
         }
      }

      public void dispose() {
         this.subscribers.getAndSet(TERMINATED);
         this.current.compareAndSet(this, (Object)null);
         SubscriptionHelper.cancel(this.upstream);
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            SimpleQueue var16 = this.queue;
            int var1 = this.consumed;
            int var2 = this.bufferSize;
            int var6 = var2 - (var2 >> 2);
            boolean var3;
            if (this.sourceMode != 1) {
               var3 = true;
            } else {
               var3 = false;
            }

            int var4 = 1;

            while(true) {
               int var22;
               label197:
               while(true) {
                  var2 = var1;
                  if (var16 == null) {
                     break;
                  }

                  long var10 = Long.MAX_VALUE;
                  InnerSubscription[] var17 = (InnerSubscription[])this.subscribers.get();
                  int var7 = var17.length;
                  var2 = 0;

                  boolean var5;
                  long var12;
                  for(var5 = false; var2 < var7; var10 = var12) {
                     InnerSubscription var18 = var17[var2];
                     long var14 = var18.get();
                     var12 = var10;
                     if (var14 != Long.MIN_VALUE) {
                        var12 = Math.min(var14 - var18.emitted, var10);
                        var5 = true;
                     }

                     ++var2;
                  }

                  var2 = var1;
                  if (!var5) {
                     var10 = 0L;
                     var2 = var1;
                  }

                  while(var10 != 0L) {
                     boolean var9 = this.done;

                     Object var23;
                     try {
                        var23 = var16.poll();
                     } catch (Throwable var21) {
                        Exceptions.throwIfFatal(var21);
                        ((Subscription)this.upstream.get()).cancel();
                        var16.clear();
                        this.done = true;
                        this.signalError(var21);
                        return;
                     }

                     boolean var8;
                     if (var23 == null) {
                        var8 = true;
                     } else {
                        var8 = false;
                     }

                     if (this.checkTerminated(var9, var8)) {
                        return;
                     }

                     if (var8) {
                        break;
                     }

                     var22 = var17.length;

                     for(var1 = 0; var1 < var22; ++var1) {
                        InnerSubscription var19 = var17[var1];
                        if (!var19.isCancelled()) {
                           var19.downstream.onNext(var23);
                           ++var19.emitted;
                        }
                     }

                     var1 = var2;
                     if (var3) {
                        ++var2;
                        var1 = var2;
                        if (var2 == var6) {
                           ((Subscription)this.upstream.get()).request((long)var6);
                           var1 = 0;
                        }
                     }

                     --var10;
                     if (var17 != this.subscribers.get()) {
                        continue label197;
                     }

                     var2 = var1;
                  }

                  if (this.checkTerminated(this.done, var16.isEmpty())) {
                     return;
                  }
                  break;
               }

               this.consumed = var2;
               var22 = this.addAndGet(-var4);
               if (var22 == 0) {
                  return;
               }

               var1 = var2;
               var4 = var22;
               if (var16 == null) {
                  var16 = this.queue;
                  var1 = var2;
                  var4 = var22;
               }
            }
         }
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.subscribers.get() == TERMINATED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onComplete() {
         this.done = true;
         this.drain();
      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.error = var1;
            this.done = true;
            this.drain();
         }

      }

      public void onNext(T var1) {
         if (this.sourceMode == 0 && !this.queue.offer(var1)) {
            this.onError(new MissingBackpressureException("Prefetch queue is full?!"));
         } else {
            this.drain();
         }
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.setOnce(this.upstream, var1)) {
            if (var1 instanceof QueueSubscription) {
               QueueSubscription var3 = (QueueSubscription)var1;
               int var2 = var3.requestFusion(7);
               if (var2 == 1) {
                  this.sourceMode = var2;
                  this.queue = var3;
                  this.done = true;
                  this.drain();
                  return;
               }

               if (var2 == 2) {
                  this.sourceMode = var2;
                  this.queue = var3;
                  var1.request((long)this.bufferSize);
                  return;
               }
            }

            this.queue = new SpscArrayQueue(this.bufferSize);
            var1.request((long)this.bufferSize);
         }

      }

      void remove(InnerSubscription<T> var1) {
         while(true) {
            InnerSubscription[] var7 = (InnerSubscription[])this.subscribers.get();
            int var5 = var7.length;
            if (var5 != 0) {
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

               InnerSubscription[] var6;
               if (var5 == 1) {
                  var6 = EMPTY;
               } else {
                  var6 = new InnerSubscription[var5 - 1];
                  System.arraycopy(var7, 0, var6, 0, var3);
                  System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
               }

               if (!this.subscribers.compareAndSet(var7, var6)) {
                  continue;
               }
            }

            return;
         }
      }

      void signalError(Throwable var1) {
         InnerSubscription[] var5 = (InnerSubscription[])this.subscribers.getAndSet(TERMINATED);
         int var3 = var5.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            InnerSubscription var4 = var5[var2];
            if (!var4.isCancelled()) {
               var4.downstream.onError(var1);
            }
         }

      }
   }
}
