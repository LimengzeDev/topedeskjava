package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowablePublish<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>, FlowablePublishClassic<T> {
   static final long CANCELLED = Long.MIN_VALUE;
   final int bufferSize;
   final AtomicReference<PublishSubscriber<T>> current;
   final Publisher<T> onSubscribe;
   final Flowable<T> source;

   private FlowablePublish(Publisher<T> var1, Flowable<T> var2, AtomicReference<PublishSubscriber<T>> var3, int var4) {
      this.onSubscribe = var1;
      this.source = var2;
      this.current = var3;
      this.bufferSize = var4;
   }

   public static <T> ConnectableFlowable<T> create(Flowable<T> var0, int var1) {
      AtomicReference var2 = new AtomicReference();
      return RxJavaPlugins.onAssembly((ConnectableFlowable)(new FlowablePublish(new FlowablePublisher(var2, var1), var0, var2, var1)));
   }

   public void connect(Consumer<? super Disposable> var1) {
      PublishSubscriber var4;
      PublishSubscriber var5;
      do {
         var5 = (PublishSubscriber)this.current.get();
         if (var5 != null) {
            var4 = var5;
            if (!var5.isDisposed()) {
               break;
            }
         }

         var4 = new PublishSubscriber(this.current, this.bufferSize);
      } while(!this.current.compareAndSet(var5, var4));

      boolean var3 = var4.shouldConnect.get();
      boolean var2 = true;
      if (var3 || !var4.shouldConnect.compareAndSet(false, true)) {
         var2 = false;
      }

      try {
         var1.accept(var4);
      } catch (Throwable var7) {
         Exceptions.throwIfFatal(var7);
         throw ExceptionHelper.wrapOrThrow(var7);
      }

      if (var2) {
         this.source.subscribe((FlowableSubscriber)var4);
      }

   }

   public int publishBufferSize() {
      return this.bufferSize;
   }

   public Publisher<T> publishSource() {
      return this.source;
   }

   public Publisher<T> source() {
      return this.source;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      this.onSubscribe.subscribe(var1);
   }

   static final class FlowablePublisher<T> implements Publisher<T> {
      private final int bufferSize;
      private final AtomicReference<PublishSubscriber<T>> curr;

      FlowablePublisher(AtomicReference<PublishSubscriber<T>> var1, int var2) {
         this.curr = var1;
         this.bufferSize = var2;
      }

      public void subscribe(Subscriber<? super T> var1) {
         InnerSubscriber var3 = new InnerSubscriber(var1);
         var1.onSubscribe(var3);

         PublishSubscriber var2;
         PublishSubscriber var4;
         do {
            do {
               var2 = (PublishSubscriber)this.curr.get();
               if (var2 != null) {
                  var4 = var2;
                  if (!var2.isDisposed()) {
                     break;
                  }
               }

               var4 = new PublishSubscriber(this.curr, this.bufferSize);
            } while(!this.curr.compareAndSet(var2, var4));
         } while(!var4.add(var3));

         if (var3.get() == Long.MIN_VALUE) {
            var4.remove(var3);
         } else {
            var3.parent = var4;
         }

         var4.dispatch();
      }
   }

   static final class InnerSubscriber<T> extends AtomicLong implements Subscription {
      private static final long serialVersionUID = -4453897557930727610L;
      final Subscriber<? super T> child;
      long emitted;
      volatile PublishSubscriber<T> parent;

      InnerSubscriber(Subscriber<? super T> var1) {
         this.child = var1;
      }

      public void cancel() {
         if (this.get() != Long.MIN_VALUE && this.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            PublishSubscriber var1 = this.parent;
            if (var1 != null) {
               var1.remove(this);
               var1.dispatch();
            }
         }

      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.addCancel(this, var1);
            PublishSubscriber var3 = this.parent;
            if (var3 != null) {
               var3.dispatch();
            }
         }

      }
   }

   static final class PublishSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Disposable {
      static final InnerSubscriber[] EMPTY = new InnerSubscriber[0];
      static final InnerSubscriber[] TERMINATED = new InnerSubscriber[0];
      private static final long serialVersionUID = -202316842419149694L;
      final int bufferSize;
      final AtomicReference<PublishSubscriber<T>> current;
      volatile SimpleQueue<T> queue;
      final AtomicBoolean shouldConnect;
      int sourceMode;
      final AtomicReference<InnerSubscriber<T>[]> subscribers;
      volatile Object terminalEvent;
      final AtomicReference<Subscription> upstream = new AtomicReference();

      PublishSubscriber(AtomicReference<PublishSubscriber<T>> var1, int var2) {
         this.subscribers = new AtomicReference(EMPTY);
         this.current = var1;
         this.shouldConnect = new AtomicBoolean();
         this.bufferSize = var2;
      }

      boolean add(InnerSubscriber<T> var1) {
         InnerSubscriber[] var3;
         InnerSubscriber[] var4;
         do {
            var3 = (InnerSubscriber[])this.subscribers.get();
            if (var3 == TERMINATED) {
               return false;
            }

            int var2 = var3.length;
            var4 = new InnerSubscriber[var2 + 1];
            System.arraycopy(var3, 0, var4, 0, var2);
            var4[var2] = var1;
         } while(!this.subscribers.compareAndSet(var3, var4));

         return true;
      }

      boolean checkTerminated(Object var1, boolean var2) {
         int var4 = 0;
         int var3 = 0;
         if (var1 != null) {
            if (!NotificationLite.isComplete(var1)) {
               Throwable var8 = NotificationLite.getError(var1);
               this.current.compareAndSet(this, (Object)null);
               InnerSubscriber[] var6 = (InnerSubscriber[])this.subscribers.getAndSet(TERMINATED);
               if (var6.length != 0) {
                  int var5 = var6.length;

                  for(var3 = var4; var3 < var5; ++var3) {
                     var6[var3].child.onError(var8);
                  }
               } else {
                  RxJavaPlugins.onError(var8);
               }

               return true;
            }

            if (var2) {
               this.current.compareAndSet(this, (Object)null);
               InnerSubscriber[] var7 = (InnerSubscriber[])this.subscribers.getAndSet(TERMINATED);

               for(var4 = var7.length; var3 < var4; ++var3) {
                  var7[var3].child.onComplete();
               }

               return true;
            }
         }

         return false;
      }

      void dispatch() {
         if (this.getAndIncrement() == 0) {
            AtomicReference var16 = this.subscribers;
            InnerSubscriber[] var12 = (InnerSubscriber[])var16.get();
            int var1 = 1;
            int var2 = 1;

            while(true) {
               label446:
               while(true) {
                  Object var14 = this.terminalEvent;
                  SimpleQueue var13 = this.queue;
                  boolean var7;
                  if (var13 != null && !var13.isEmpty()) {
                     var7 = false;
                  } else {
                     var7 = true;
                  }

                  if (this.checkTerminated(var14, var7)) {
                     return;
                  }

                  int var3 = var1;
                  if (!var7) {
                     int var5 = var12.length;
                     int var6 = var12.length;
                     var3 = 0;
                     int var4 = 0;

                     long var8;
                     long var10;
                     for(var8 = Long.MAX_VALUE; var3 < var6; ++var3) {
                        InnerSubscriber var26 = var12[var3];
                        var10 = var26.get();
                        if (var10 != Long.MIN_VALUE) {
                           var8 = Math.min(var8, var10 - var26.emitted);
                        } else {
                           ++var4;
                        }
                     }

                     Object var15;
                     if (var5 == var4) {
                        var15 = this.terminalEvent;

                        Object var25;
                        label451: {
                           try {
                              var14 = var13.poll();
                           } catch (Throwable var22) {
                              Exceptions.throwIfFatal(var22);
                              ((Subscription)this.upstream.get()).cancel();
                              var25 = NotificationLite.error(var22);
                              this.terminalEvent = var25;
                              var14 = null;
                              break label451;
                           }

                           var25 = var15;
                        }

                        if (var14 == null) {
                           var7 = true;
                        } else {
                           var7 = false;
                        }

                        if (this.checkTerminated(var25, var7)) {
                           return;
                        }

                        if (this.sourceMode != var1) {
                           ((Subscription)this.upstream.get()).request(1L);
                        }
                        continue;
                     }

                     var1 = 0;

                     while(true) {
                        var10 = (long)var1;
                        if (var10 < var8) {
                           var14 = this.terminalEvent;

                           label430:
                           try {
                              var15 = var13.poll();
                           } catch (Throwable var21) {
                              Exceptions.throwIfFatal(var21);
                              ((Subscription)this.upstream.get()).cancel();
                              var14 = NotificationLite.error(var21);
                              this.terminalEvent = var14;
                              var15 = null;
                              break label430;
                           }

                           if (var15 == null) {
                              var7 = true;
                           } else {
                              var7 = false;
                           }

                           if (this.checkTerminated(var14, var7)) {
                              return;
                           }

                           if (!var7) {
                              var14 = NotificationLite.getValue(var15);
                              var5 = var12.length;
                              var3 = 0;

                              boolean var24;
                              for(var24 = false; var3 < var5; ++var3) {
                                 InnerSubscriber var28 = var12[var3];
                                 var10 = var28.get();
                                 if (var10 != Long.MIN_VALUE) {
                                    if (var10 != Long.MAX_VALUE) {
                                       ++var28.emitted;
                                    }

                                    var28.child.onNext(var14);
                                 } else {
                                    var24 = true;
                                 }
                              }

                              ++var1;
                              InnerSubscriber[] var27 = (InnerSubscriber[])var16.get();
                              if (var24 || var27 != var12) {
                                 if (var1 != 0 && this.sourceMode != 1) {
                                    ((Subscription)this.upstream.get()).request((long)var1);
                                 }

                                 var12 = var27;
                                 var1 = 1;
                                 continue label446;
                              }
                              continue;
                           }
                        }

                        if (var1 != 0 && this.sourceMode != 1) {
                           ((Subscription)this.upstream.get()).request(var10);
                        }

                        byte var23 = 1;
                        var1 = 1;
                        var3 = var23;
                        if (var8 != 0L) {
                           var3 = var23;
                           if (!var7) {
                              continue label446;
                           }
                        }
                        break;
                     }
                  }

                  var2 = this.addAndGet(-var2);
                  if (var2 == 0) {
                     return;
                  }

                  var12 = (InnerSubscriber[])var16.get();
                  var1 = var3;
               }
            }
         }
      }

      public void dispose() {
         Object var1 = this.subscribers.get();
         InnerSubscriber[] var2 = TERMINATED;
         if (var1 != var2 && (InnerSubscriber[])this.subscribers.getAndSet(var2) != var2) {
            this.current.compareAndSet(this, (Object)null);
            SubscriptionHelper.cancel(this.upstream);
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
         if (this.terminalEvent == null) {
            this.terminalEvent = NotificationLite.complete();
            this.dispatch();
         }

      }

      public void onError(Throwable var1) {
         if (this.terminalEvent == null) {
            this.terminalEvent = NotificationLite.error(var1);
            this.dispatch();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         if (this.sourceMode == 0 && !this.queue.offer(var1)) {
            this.onError(new MissingBackpressureException("Prefetch queue is full?!"));
         } else {
            this.dispatch();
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
                  this.terminalEvent = NotificationLite.complete();
                  this.dispatch();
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

      void remove(InnerSubscriber<T> var1) {
         while(true) {
            InnerSubscriber[] var7 = (InnerSubscriber[])this.subscribers.get();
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

                  if (var7[var2].equals(var1)) {
                     var3 = var2;
                     break;
                  }

                  ++var2;
               }

               if (var3 < 0) {
                  return;
               }

               InnerSubscriber[] var6;
               if (var5 == 1) {
                  var6 = EMPTY;
               } else {
                  var6 = new InnerSubscriber[var5 - 1];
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
   }
}
