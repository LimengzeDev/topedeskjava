package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableZip<T, R> extends Flowable<R> {
   final int bufferSize;
   final boolean delayError;
   final Publisher<? extends T>[] sources;
   final Iterable<? extends Publisher<? extends T>> sourcesIterable;
   final Function<? super Object[], ? extends R> zipper;

   public FlowableZip(Publisher<? extends T>[] var1, Iterable<? extends Publisher<? extends T>> var2, Function<? super Object[], ? extends R> var3, int var4, boolean var5) {
      this.sources = var1;
      this.sourcesIterable = var2;
      this.zipper = var3;
      this.bufferSize = var4;
      this.delayError = var5;
   }

   public void subscribeActual(Subscriber<? super R> var1) {
      Publisher[] var5 = this.sources;
      int var3;
      if (var5 == null) {
         Publisher[] var4 = new Publisher[8];
         Iterator var6 = this.sourcesIterable.iterator();
         int var2 = 0;

         while(true) {
            var5 = var4;
            var3 = var2;
            if (!var6.hasNext()) {
               break;
            }

            Publisher var7 = (Publisher)var6.next();
            var5 = var4;
            if (var2 == var4.length) {
               var5 = new Publisher[(var2 >> 2) + var2];
               System.arraycopy(var4, 0, var5, 0, var2);
            }

            var5[var2] = var7;
            ++var2;
            var4 = var5;
         }
      } else {
         var3 = var5.length;
      }

      if (var3 == 0) {
         EmptySubscription.complete(var1);
      } else {
         ZipCoordinator var8 = new ZipCoordinator(var1, this.zipper, var3, this.bufferSize, this.delayError);
         var1.onSubscribe(var8);
         var8.subscribe(var5, var3);
      }
   }

   static final class ZipCoordinator<T, R> extends AtomicInteger implements Subscription {
      private static final long serialVersionUID = -2434867452883857743L;
      volatile boolean cancelled;
      final Object[] current;
      final boolean delayErrors;
      final Subscriber<? super R> downstream;
      final AtomicThrowable errors;
      final AtomicLong requested;
      final ZipSubscriber<T, R>[] subscribers;
      final Function<? super Object[], ? extends R> zipper;

      ZipCoordinator(Subscriber<? super R> var1, Function<? super Object[], ? extends R> var2, int var3, int var4, boolean var5) {
         this.downstream = var1;
         this.zipper = var2;
         this.delayErrors = var5;
         ZipSubscriber[] var7 = new ZipSubscriber[var3];

         for(int var6 = 0; var6 < var3; ++var6) {
            var7[var6] = new ZipSubscriber(this, var4);
         }

         this.current = new Object[var3];
         this.subscribers = var7;
         this.requested = new AtomicLong();
         this.errors = new AtomicThrowable();
      }

      public void cancel() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.cancelAll();
         }

      }

      void cancelAll() {
         ZipSubscriber[] var3 = this.subscribers;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].cancel();
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            Subscriber var13 = this.downstream;
            ZipSubscriber[] var15 = this.subscribers;
            int var5 = var15.length;
            Object[] var14 = this.current;
            int var1 = 1;

            int var2;
            do {
               long var10 = this.requested.get();
               long var8 = 0L;

               boolean var3;
               int var6;
               boolean var7;
               ZipSubscriber var12;
               Throwable var10000;
               boolean var10001;
               SimpleQueue var149;
               Object var150;
               Throwable var151;
               while(true) {
                  long var152;
                  var6 = (var152 = var10 - var8) == 0L ? 0 : (var152 < 0L ? -1 : 1);
                  if (var6 == 0) {
                     break;
                  }

                  if (this.cancelled) {
                     return;
                  }

                  if (!this.delayErrors && this.errors.get() != null) {
                     this.cancelAll();
                     var13.onError(this.errors.terminate());
                     return;
                  }

                  var3 = false;

                  boolean var4;
                  for(var2 = 0; var2 < var5; var3 = var4) {
                     var12 = var15[var2];
                     var4 = var3;
                     if (var14[var2] == null) {
                        label2441: {
                           label2440: {
                              label2464: {
                                 try {
                                    var7 = var12.done;
                                    var149 = var12.queue;
                                 } catch (Throwable var147) {
                                    var10000 = var147;
                                    var10001 = false;
                                    break label2464;
                                 }

                                 if (var149 != null) {
                                    try {
                                       var150 = var149.poll();
                                    } catch (Throwable var146) {
                                       var10000 = var146;
                                       var10001 = false;
                                       break label2464;
                                    }
                                 } else {
                                    var150 = null;
                                 }

                                 if (var150 == null) {
                                    var4 = true;
                                 } else {
                                    var4 = false;
                                 }

                                 if (!var7 || !var4) {
                                    if (!var4) {
                                       var14[var2] = var150;
                                       var4 = var3;
                                       break label2441;
                                    }
                                    break label2440;
                                 }

                                 label2428: {
                                    try {
                                       this.cancelAll();
                                       if ((Throwable)this.errors.get() != null) {
                                          var13.onError(this.errors.terminate());
                                          break label2428;
                                       }
                                    } catch (Throwable var145) {
                                       var10000 = var145;
                                       var10001 = false;
                                       break label2464;
                                    }

                                    try {
                                       var13.onComplete();
                                    } catch (Throwable var144) {
                                       var10000 = var144;
                                       var10001 = false;
                                       break label2464;
                                    }
                                 }

                                 label2417:
                                 try {
                                    return;
                                 } catch (Throwable var143) {
                                    var10000 = var143;
                                    var10001 = false;
                                    break label2417;
                                 }
                              }

                              var151 = var10000;
                              Exceptions.throwIfFatal(var151);
                              this.errors.addThrowable(var151);
                              if (!this.delayErrors) {
                                 this.cancelAll();
                                 var13.onError(this.errors.terminate());
                                 return;
                              }
                           }

                           var4 = true;
                        }
                     }

                     ++var2;
                  }

                  if (var3) {
                     break;
                  }

                  try {
                     var150 = ObjectHelper.requireNonNull(this.zipper.apply(var14.clone()), "The zipper returned a null value");
                  } catch (Throwable var137) {
                     Exceptions.throwIfFatal(var137);
                     this.cancelAll();
                     this.errors.addThrowable(var137);
                     var13.onError(this.errors.terminate());
                     return;
                  }

                  var13.onNext(var150);
                  ++var8;
                  Arrays.fill(var14, (Object)null);
               }

               if (var6 == 0) {
                  if (this.cancelled) {
                     return;
                  }

                  if (!this.delayErrors && this.errors.get() != null) {
                     this.cancelAll();
                     var13.onError(this.errors.terminate());
                     return;
                  }

                  for(var2 = 0; var2 < var5; ++var2) {
                     var12 = var15[var2];
                     if (var14[var2] == null) {
                        label2465: {
                           try {
                              var7 = var12.done;
                              var149 = var12.queue;
                           } catch (Throwable var142) {
                              var10000 = var142;
                              var10001 = false;
                              break label2465;
                           }

                           if (var149 != null) {
                              try {
                                 var150 = var149.poll();
                              } catch (Throwable var141) {
                                 var10000 = var141;
                                 var10001 = false;
                                 break label2465;
                              }
                           } else {
                              var150 = null;
                           }

                           if (var150 == null) {
                              var3 = true;
                           } else {
                              var3 = false;
                           }

                           if (!var7 || !var3) {
                              if (!var3) {
                                 var14[var2] = var150;
                              }
                              continue;
                           }

                           label2389: {
                              try {
                                 this.cancelAll();
                                 if ((Throwable)this.errors.get() != null) {
                                    var13.onError(this.errors.terminate());
                                    break label2389;
                                 }
                              } catch (Throwable var140) {
                                 var10000 = var140;
                                 var10001 = false;
                                 break label2465;
                              }

                              try {
                                 var13.onComplete();
                              } catch (Throwable var139) {
                                 var10000 = var139;
                                 var10001 = false;
                                 break label2465;
                              }
                           }

                           label2380:
                           try {
                              return;
                           } catch (Throwable var138) {
                              var10000 = var138;
                              var10001 = false;
                              break label2380;
                           }
                        }

                        var151 = var10000;
                        Exceptions.throwIfFatal(var151);
                        this.errors.addThrowable(var151);
                        if (!this.delayErrors) {
                           this.cancelAll();
                           var13.onError(this.errors.terminate());
                           return;
                        }
                     }
                  }
               }

               if (var8 != 0L) {
                  int var148 = var15.length;

                  for(var2 = 0; var2 < var148; ++var2) {
                     var15[var2].request(var8);
                  }

                  if (var10 != Long.MAX_VALUE) {
                     this.requested.addAndGet(-var8);
                  }
               }

               var2 = this.addAndGet(-var1);
               var1 = var2;
            } while(var2 != 0);

         }
      }

      void error(ZipSubscriber<T, R> var1, Throwable var2) {
         if (this.errors.addThrowable(var2)) {
            var1.done = true;
            this.drain();
         } else {
            RxJavaPlugins.onError(var2);
         }

      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
            this.drain();
         }

      }

      void subscribe(Publisher<? extends T>[] var1, int var2) {
         ZipSubscriber[] var4 = this.subscribers;

         for(int var3 = 0; var3 < var2 && !this.cancelled && (this.delayErrors || this.errors.get() == null); ++var3) {
            var1[var3].subscribe(var4[var3]);
         }

      }
   }

   static final class ZipSubscriber<T, R> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Subscription {
      private static final long serialVersionUID = -4627193790118206028L;
      volatile boolean done;
      final int limit;
      final ZipCoordinator<T, R> parent;
      final int prefetch;
      long produced;
      SimpleQueue<T> queue;
      int sourceMode;

      ZipSubscriber(ZipCoordinator<T, R> var1, int var2) {
         this.parent = var1;
         this.prefetch = var2;
         this.limit = var2 - (var2 >> 2);
      }

      public void cancel() {
         SubscriptionHelper.cancel(this);
      }

      public void onComplete() {
         this.done = true;
         this.parent.drain();
      }

      public void onError(Throwable var1) {
         this.parent.error(this, var1);
      }

      public void onNext(T var1) {
         if (this.sourceMode != 2) {
            this.queue.offer(var1);
         }

         this.parent.drain();
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.setOnce(this, var1)) {
            if (var1 instanceof QueueSubscription) {
               QueueSubscription var3 = (QueueSubscription)var1;
               int var2 = var3.requestFusion(7);
               if (var2 == 1) {
                  this.sourceMode = var2;
                  this.queue = var3;
                  this.done = true;
                  this.parent.drain();
                  return;
               }

               if (var2 == 2) {
                  this.sourceMode = var2;
                  this.queue = var3;
                  var1.request((long)this.prefetch);
                  return;
               }
            }

            this.queue = new SpscArrayQueue(this.prefetch);
            var1.request((long)this.prefetch);
         }

      }

      public void request(long var1) {
         if (this.sourceMode != 1) {
            var1 += this.produced;
            if (var1 >= (long)this.limit) {
               this.produced = 0L;
               ((Subscription)this.get()).request(var1);
            } else {
               this.produced = var1;
            }
         }

      }
   }
}
