package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscribers.InnerQueuedSubscriber;
import io.reactivex.internal.subscribers.InnerQueuedSubscriberSupport;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableConcatMapEager<T, R> extends AbstractFlowableWithUpstream<T, R> {
   final ErrorMode errorMode;
   final Function<? super T, ? extends Publisher<? extends R>> mapper;
   final int maxConcurrency;
   final int prefetch;

   public FlowableConcatMapEager(Flowable<T> var1, Function<? super T, ? extends Publisher<? extends R>> var2, int var3, int var4, ErrorMode var5) {
      super(var1);
      this.mapper = var2;
      this.maxConcurrency = var3;
      this.prefetch = var4;
      this.errorMode = var5;
   }

   protected void subscribeActual(Subscriber<? super R> var1) {
      this.source.subscribe((FlowableSubscriber)(new ConcatMapEagerDelayErrorSubscriber(var1, this.mapper, this.maxConcurrency, this.prefetch, this.errorMode)));
   }

   static final class ConcatMapEagerDelayErrorSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription, InnerQueuedSubscriberSupport<R> {
      private static final long serialVersionUID = -4255299542215038287L;
      volatile boolean cancelled;
      volatile InnerQueuedSubscriber<R> current;
      volatile boolean done;
      final Subscriber<? super R> downstream;
      final ErrorMode errorMode;
      final AtomicThrowable errors;
      final Function<? super T, ? extends Publisher<? extends R>> mapper;
      final int maxConcurrency;
      final int prefetch;
      final AtomicLong requested;
      final SpscLinkedArrayQueue<InnerQueuedSubscriber<R>> subscribers;
      Subscription upstream;

      ConcatMapEagerDelayErrorSubscriber(Subscriber<? super R> var1, Function<? super T, ? extends Publisher<? extends R>> var2, int var3, int var4, ErrorMode var5) {
         this.downstream = var1;
         this.mapper = var2;
         this.maxConcurrency = var3;
         this.prefetch = var4;
         this.errorMode = var5;
         this.subscribers = new SpscLinkedArrayQueue(Math.min(var4, var3));
         this.errors = new AtomicThrowable();
         this.requested = new AtomicLong();
      }

      public void cancel() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            this.drainAndCancel();
         }
      }

      void cancelAll() {
         InnerQueuedSubscriber var1 = this.current;
         this.current = null;
         if (var1 != null) {
            var1.cancel();
         }

         while(true) {
            var1 = (InnerQueuedSubscriber)this.subscribers.poll();
            if (var1 == null) {
               return;
            }

            var1.cancel();
         }
      }

      public void drain() {
         if (this.getAndIncrement() == 0) {
            InnerQueuedSubscriber var13 = this.current;
            Subscriber var15 = this.downstream;
            ErrorMode var16 = this.errorMode;
            int var1 = 1;

            while(true) {
               long var11 = this.requested.get();
               boolean var5;
               InnerQueuedSubscriber var14;
               if (var13 == null) {
                  if (var16 != ErrorMode.END && (Throwable)this.errors.get() != null) {
                     this.cancelAll();
                     var15.onError(this.errors.terminate());
                     return;
                  }

                  var5 = this.done;
                  var14 = (InnerQueuedSubscriber)this.subscribers.poll();
                  if (var5 && var14 == null) {
                     Throwable var21 = this.errors.terminate();
                     if (var21 != null) {
                        var15.onError(var21);
                     } else {
                        var15.onComplete();
                     }

                     return;
                  }

                  var13 = var14;
                  if (var14 != null) {
                     this.current = var14;
                     var13 = var14;
                  }
               }

               boolean var3;
               long var9;
               label223: {
                  if (var13 != null) {
                     SimpleQueue var17 = var13.queue();
                     if (var17 != null) {
                        long var7 = 0L;

                        boolean var2;
                        int var4;
                        while(true) {
                           long var22;
                           var4 = (var22 = var7 - var11) == 0L ? 0 : (var22 < 0L ? -1 : 1);
                           if (var4 != 0) {
                              if (this.cancelled) {
                                 this.cancelAll();
                                 return;
                              }

                              if (var16 == ErrorMode.IMMEDIATE && (Throwable)this.errors.get() != null) {
                                 this.current = null;
                                 var13.cancel();
                                 this.cancelAll();
                                 var15.onError(this.errors.terminate());
                                 return;
                              }

                              var5 = var13.isDone();

                              Object var20;
                              try {
                                 var20 = var17.poll();
                              } catch (Throwable var19) {
                                 Exceptions.throwIfFatal(var19);
                                 this.current = null;
                                 var13.cancel();
                                 this.cancelAll();
                                 var15.onError(var19);
                                 return;
                              }

                              if (var20 == null) {
                                 var2 = true;
                              } else {
                                 var2 = false;
                              }

                              if (var5 && var2) {
                                 this.current = null;
                                 this.upstream.request(1L);
                                 var14 = null;
                                 var2 = true;
                                 break;
                              }

                              if (!var2) {
                                 var15.onNext(var20);
                                 ++var7;
                                 var13.requestOne();
                                 continue;
                              }
                           }

                           var2 = false;
                           var14 = var13;
                           break;
                        }

                        var3 = var2;
                        var13 = var14;
                        var9 = var7;
                        if (var4 == 0) {
                           if (this.cancelled) {
                              this.cancelAll();
                              return;
                           }

                           if (var16 == ErrorMode.IMMEDIATE && (Throwable)this.errors.get() != null) {
                              this.current = null;
                              var14.cancel();
                              this.cancelAll();
                              var15.onError(this.errors.terminate());
                              return;
                           }

                           var5 = var14.isDone();
                           boolean var6 = var17.isEmpty();
                           var3 = var2;
                           var13 = var14;
                           var9 = var7;
                           if (var5) {
                              var3 = var2;
                              var13 = var14;
                              var9 = var7;
                              if (var6) {
                                 this.current = null;
                                 this.upstream.request(1L);
                                 var13 = null;
                                 var3 = true;
                                 var9 = var7;
                              }
                           }
                        }
                        break label223;
                     }
                  }

                  var9 = 0L;
                  var3 = false;
               }

               if (var9 != 0L && var11 != Long.MAX_VALUE) {
                  this.requested.addAndGet(-var9);
               }

               if (!var3) {
                  var1 = this.addAndGet(-var1);
                  if (var1 == 0) {
                     return;
                  }
               }
            }
         }
      }

      void drainAndCancel() {
         if (this.getAndIncrement() == 0) {
            do {
               this.cancelAll();
            } while(this.decrementAndGet() != 0);
         }

      }

      public void innerComplete(InnerQueuedSubscriber<R> var1) {
         var1.setDone();
         this.drain();
      }

      public void innerError(InnerQueuedSubscriber<R> var1, Throwable var2) {
         if (this.errors.addThrowable(var2)) {
            var1.setDone();
            if (this.errorMode != ErrorMode.END) {
               this.upstream.cancel();
            }

            this.drain();
         } else {
            RxJavaPlugins.onError(var2);
         }

      }

      public void innerNext(InnerQueuedSubscriber<R> var1, R var2) {
         if (var1.queue().offer(var2)) {
            this.drain();
         } else {
            var1.cancel();
            this.innerError(var1, new MissingBackpressureException());
         }

      }

      public void onComplete() {
         this.done = true;
         this.drain();
      }

      public void onError(Throwable var1) {
         if (this.errors.addThrowable(var1)) {
            this.done = true;
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         Publisher var2;
         try {
            var2 = (Publisher)ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null Publisher");
         } catch (Throwable var4) {
            Exceptions.throwIfFatal(var4);
            this.upstream.cancel();
            this.onError(var4);
            return;
         }

         InnerQueuedSubscriber var5 = new InnerQueuedSubscriber(this, this.prefetch);
         if (!this.cancelled) {
            this.subscribers.offer(var5);
            var2.subscribe(var5);
            if (this.cancelled) {
               var5.cancel();
               this.drainAndCancel();
            }

         }
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
            int var2 = this.maxConcurrency;
            long var3;
            if (var2 == Integer.MAX_VALUE) {
               var3 = Long.MAX_VALUE;
            } else {
               var3 = (long)var2;
            }

            var1.request(var3);
         }

      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
            this.drain();
         }

      }
   }
}
