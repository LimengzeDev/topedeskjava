package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowablePublishMulticast<T, R> extends AbstractFlowableWithUpstream<T, R> {
   final boolean delayError;
   final int prefetch;
   final Function<? super Flowable<T>, ? extends Publisher<? extends R>> selector;

   public FlowablePublishMulticast(Flowable<T> var1, Function<? super Flowable<T>, ? extends Publisher<? extends R>> var2, int var3, boolean var4) {
      super(var1);
      this.selector = var2;
      this.prefetch = var3;
      this.delayError = var4;
   }

   protected void subscribeActual(Subscriber<? super R> var1) {
      MulticastProcessor var2 = new MulticastProcessor(this.prefetch, this.delayError);

      Publisher var3;
      try {
         var3 = (Publisher)ObjectHelper.requireNonNull(this.selector.apply(var2), "selector returned a null Publisher");
      } catch (Throwable var5) {
         Exceptions.throwIfFatal(var5);
         EmptySubscription.error(var5, var1);
         return;
      }

      var3.subscribe(new OutputCanceller(var1, var2));
      this.source.subscribe((FlowableSubscriber)var2);
   }

   static final class MulticastProcessor<T> extends Flowable<T> implements FlowableSubscriber<T>, Disposable {
      static final MulticastSubscription[] EMPTY = new MulticastSubscription[0];
      static final MulticastSubscription[] TERMINATED = new MulticastSubscription[0];
      int consumed;
      final boolean delayError;
      volatile boolean done;
      Throwable error;
      final int limit;
      final int prefetch;
      volatile SimpleQueue<T> queue;
      int sourceMode;
      final AtomicReference<MulticastSubscription<T>[]> subscribers;
      final AtomicReference<Subscription> upstream;
      final AtomicInteger wip;

      MulticastProcessor(int var1, boolean var2) {
         this.prefetch = var1;
         this.limit = var1 - (var1 >> 2);
         this.delayError = var2;
         this.wip = new AtomicInteger();
         this.upstream = new AtomicReference();
         this.subscribers = new AtomicReference(EMPTY);
      }

      boolean add(MulticastSubscription<T> var1) {
         MulticastSubscription[] var3;
         MulticastSubscription[] var4;
         do {
            var4 = (MulticastSubscription[])this.subscribers.get();
            if (var4 == TERMINATED) {
               return false;
            }

            int var2 = var4.length;
            var3 = new MulticastSubscription[var2 + 1];
            System.arraycopy(var4, 0, var3, 0, var2);
            var3[var2] = var1;
         } while(!this.subscribers.compareAndSet(var4, var3));

         return true;
      }

      void completeAll() {
         MulticastSubscription[] var3 = (MulticastSubscription[])this.subscribers.getAndSet(TERMINATED);
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            MulticastSubscription var4 = var3[var1];
            if (var4.get() != Long.MIN_VALUE) {
               var4.downstream.onComplete();
            }
         }

      }

      public void dispose() {
         SubscriptionHelper.cancel(this.upstream);
         if (this.wip.getAndIncrement() == 0) {
            SimpleQueue var1 = this.queue;
            if (var1 != null) {
               var1.clear();
            }
         }

      }

      void drain() {
         if (this.wip.getAndIncrement() == 0) {
            SimpleQueue var17 = this.queue;
            int var1 = this.consumed;
            int var7 = this.limit;
            boolean var3;
            if (this.sourceMode != 1) {
               var3 = true;
            } else {
               var3 = false;
            }

            AtomicReference var16 = this.subscribers;
            MulticastSubscription[] var18 = (MulticastSubscription[])var16.get();
            int var4 = 1;

            while(true) {
               AtomicReference var26;
               SimpleQueue var32;
               label326: {
                  int var5 = var18.length;
                  AtomicReference var28;
                  MulticastSubscription[] var31;
                  if (var17 != null && var5 != 0) {
                     int var8 = var18.length;
                     long var9 = Long.MAX_VALUE;

                     int var2;
                     int var6;
                     long var11;
                     MulticastSubscription var19;
                     for(var2 = 0; var2 < var8; var9 = var11) {
                        var19 = var18[var2];
                        long var13 = var19.get() - var19.emitted;
                        if (var13 != Long.MIN_VALUE) {
                           var6 = var5;
                           var11 = var9;
                           if (var9 > var13) {
                              var11 = var13;
                              var6 = var5;
                           }
                        } else {
                           var6 = var5 - 1;
                           var11 = var9;
                        }

                        ++var2;
                        var5 = var6;
                     }

                     var2 = var1;
                     if (var5 == 0) {
                        var9 = 0L;
                        var2 = var1;
                     }

                     while(true) {
                        long var33;
                        var5 = (var33 = var9 - 0L) == 0L ? 0 : (var33 < 0L ? -1 : 1);
                        boolean var15;
                        Throwable var27;
                        if (var5 != 0) {
                           if (this.isDisposed()) {
                              var17.clear();
                              return;
                           }

                           var15 = this.done;
                           if (var15 && !this.delayError) {
                              Throwable var30 = this.error;
                              if (var30 != null) {
                                 this.errorAll(var30);
                                 return;
                              }
                           }

                           Object var20;
                           try {
                              var20 = var17.poll();
                           } catch (Throwable var22) {
                              Exceptions.throwIfFatal(var22);
                              SubscriptionHelper.cancel(this.upstream);
                              this.errorAll(var22);
                              return;
                           }

                           boolean var23;
                           if (var20 == null) {
                              var23 = true;
                           } else {
                              var23 = false;
                           }

                           if (var15 && var23) {
                              var27 = this.error;
                              if (var27 != null) {
                                 this.errorAll(var27);
                              } else {
                                 this.completeAll();
                              }

                              return;
                           }

                           if (!var23) {
                              var6 = var18.length;
                              var1 = 0;

                              boolean var24;
                              for(var24 = false; var1 < var6; ++var1) {
                                 var19 = var18[var1];
                                 var11 = var19.get();
                                 if (var11 != Long.MIN_VALUE) {
                                    if (var11 != Long.MAX_VALUE) {
                                       ++var19.emitted;
                                    }

                                    var19.downstream.onNext(var20);
                                 } else {
                                    var24 = true;
                                 }
                              }

                              --var9;
                              var1 = var2;
                              if (var3) {
                                 ++var2;
                                 var1 = var2;
                                 if (var2 == var7) {
                                    ((Subscription)this.upstream.get()).request((long)var7);
                                    var1 = 0;
                                 }
                              }

                              var31 = (MulticastSubscription[])var16.get();
                              if (var24 || var31 != var18) {
                                 var18 = var31;
                                 var32 = var17;
                                 var26 = var16;
                                 break label326;
                              }

                              var2 = var1;
                              continue;
                           }
                        }

                        var1 = var2;
                        var28 = var16;
                        if (var5 == 0) {
                           if (this.isDisposed()) {
                              var17.clear();
                              return;
                           }

                           var15 = this.done;
                           if (var15 && !this.delayError) {
                              Throwable var29 = this.error;
                              if (var29 != null) {
                                 this.errorAll(var29);
                                 return;
                              }
                           }

                           var1 = var2;
                           var28 = var16;
                           if (var15) {
                              var1 = var2;
                              var28 = var16;
                              if (var17.isEmpty()) {
                                 var27 = this.error;
                                 if (var27 != null) {
                                    this.errorAll(var27);
                                 } else {
                                    this.completeAll();
                                 }

                                 return;
                              }
                           }
                        }
                        break;
                     }
                  } else {
                     var28 = var16;
                  }

                  this.consumed = var1;
                  var4 = this.wip.addAndGet(-var4);
                  if (var4 == 0) {
                     return;
                  }

                  SimpleQueue var25 = var17;
                  if (var17 == null) {
                     var25 = this.queue;
                  }

                  var31 = (MulticastSubscription[])var28.get();
                  var26 = var28;
                  var18 = var31;
                  var32 = var25;
               }

               var16 = var26;
               var17 = var32;
            }
         }
      }

      void errorAll(Throwable var1) {
         MulticastSubscription[] var4 = (MulticastSubscription[])this.subscribers.getAndSet(TERMINATED);
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            MulticastSubscription var5 = var4[var2];
            if (var5.get() != Long.MIN_VALUE) {
               var5.downstream.onError(var1);
            }
         }

      }

      public boolean isDisposed() {
         boolean var1;
         if (this.upstream.get() == SubscriptionHelper.CANCELLED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            this.drain();
         }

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
         if (!this.done) {
            if (this.sourceMode == 0 && !this.queue.offer(var1)) {
               ((Subscription)this.upstream.get()).cancel();
               this.onError(new MissingBackpressureException());
            } else {
               this.drain();
            }
         }
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.setOnce(this.upstream, var1)) {
            if (var1 instanceof QueueSubscription) {
               QueueSubscription var3 = (QueueSubscription)var1;
               int var2 = var3.requestFusion(3);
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
                  QueueDrainHelper.request(var1, this.prefetch);
                  return;
               }
            }

            this.queue = QueueDrainHelper.createQueue(this.prefetch);
            QueueDrainHelper.request(var1, this.prefetch);
         }

      }

      void remove(MulticastSubscription<T> var1) {
         MulticastSubscription[] var6;
         MulticastSubscription[] var7;
         do {
            var7 = (MulticastSubscription[])this.subscribers.get();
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
               var6 = new MulticastSubscription[var5 - 1];
               System.arraycopy(var7, 0, var6, 0, var3);
               System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
            }
         } while(!this.subscribers.compareAndSet(var7, var6));

      }

      protected void subscribeActual(Subscriber<? super T> var1) {
         MulticastSubscription var2 = new MulticastSubscription(var1, this);
         var1.onSubscribe(var2);
         if (this.add(var2)) {
            if (var2.isCancelled()) {
               this.remove(var2);
               return;
            }

            this.drain();
         } else {
            Throwable var3 = this.error;
            if (var3 != null) {
               var1.onError(var3);
            } else {
               var1.onComplete();
            }
         }

      }
   }

   static final class MulticastSubscription<T> extends AtomicLong implements Subscription {
      private static final long serialVersionUID = 8664815189257569791L;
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
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.addCancel(this, var1);
            this.parent.drain();
         }

      }
   }

   static final class OutputCanceller<R> implements FlowableSubscriber<R>, Subscription {
      final Subscriber<? super R> downstream;
      final MulticastProcessor<?> processor;
      Subscription upstream;

      OutputCanceller(Subscriber<? super R> var1, MulticastProcessor<?> var2) {
         this.downstream = var1;
         this.processor = var2;
      }

      public void cancel() {
         this.upstream.cancel();
         this.processor.dispose();
      }

      public void onComplete() {
         this.downstream.onComplete();
         this.processor.dispose();
      }

      public void onError(Throwable var1) {
         this.downstream.onError(var1);
         this.processor.dispose();
      }

      public void onNext(R var1) {
         this.downstream.onNext(var1);
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      public void request(long var1) {
         this.upstream.request(var1);
      }
   }
}
