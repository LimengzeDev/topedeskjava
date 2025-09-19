package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractFlowableWithUpstream<TLeft, R> {
   final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
   final Publisher<? extends TRight> other;
   final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector;
   final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;

   public FlowableJoin(Flowable<TLeft> var1, Publisher<? extends TRight> var2, Function<? super TLeft, ? extends Publisher<TLeftEnd>> var3, Function<? super TRight, ? extends Publisher<TRightEnd>> var4, BiFunction<? super TLeft, ? super TRight, ? extends R> var5) {
      super(var1);
      this.other = var2;
      this.leftEnd = var3;
      this.rightEnd = var4;
      this.resultSelector = var5;
   }

   protected void subscribeActual(Subscriber<? super R> var1) {
      JoinSubscription var2 = new JoinSubscription(var1, this.leftEnd, this.rightEnd, this.resultSelector);
      var1.onSubscribe(var2);
      FlowableGroupJoin.LeftRightSubscriber var4 = new FlowableGroupJoin.LeftRightSubscriber(var2, true);
      var2.disposables.add(var4);
      FlowableGroupJoin.LeftRightSubscriber var3 = new FlowableGroupJoin.LeftRightSubscriber(var2, false);
      var2.disposables.add(var3);
      this.source.subscribe((FlowableSubscriber)var4);
      this.other.subscribe(var3);
   }

   static final class JoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Subscription, FlowableGroupJoin.JoinSupport {
      static final Integer LEFT_CLOSE = 3;
      static final Integer LEFT_VALUE = 1;
      static final Integer RIGHT_CLOSE = 4;
      static final Integer RIGHT_VALUE = 2;
      private static final long serialVersionUID = -6071216598687999801L;
      final AtomicInteger active;
      volatile boolean cancelled;
      final CompositeDisposable disposables;
      final Subscriber<? super R> downstream;
      final AtomicReference<Throwable> error;
      final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
      int leftIndex;
      final Map<Integer, TLeft> lefts;
      final SpscLinkedArrayQueue<Object> queue;
      final AtomicLong requested;
      final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector;
      final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;
      int rightIndex;
      final Map<Integer, TRight> rights;

      JoinSubscription(Subscriber<? super R> var1, Function<? super TLeft, ? extends Publisher<TLeftEnd>> var2, Function<? super TRight, ? extends Publisher<TRightEnd>> var3, BiFunction<? super TLeft, ? super TRight, ? extends R> var4) {
         this.downstream = var1;
         this.requested = new AtomicLong();
         this.disposables = new CompositeDisposable();
         this.queue = new SpscLinkedArrayQueue(Flowable.bufferSize());
         this.lefts = new LinkedHashMap();
         this.rights = new LinkedHashMap();
         this.error = new AtomicReference();
         this.leftEnd = var2;
         this.rightEnd = var3;
         this.resultSelector = var4;
         this.active = new AtomicInteger(2);
      }

      public void cancel() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.cancelAll();
            if (this.getAndIncrement() == 0) {
               this.queue.clear();
            }

         }
      }

      void cancelAll() {
         this.disposables.dispose();
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            SpscLinkedArrayQueue var9 = this.queue;
            Subscriber var8 = this.downstream;
            int var1 = 1;

            while(!this.cancelled) {
               if ((Throwable)this.error.get() != null) {
                  var9.clear();
                  this.cancelAll();
                  this.errorAll(var8);
                  return;
               }

               boolean var2;
               if (this.active.get() == 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               Integer var11 = (Integer)var9.poll();
               boolean var3;
               if (var11 == null) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var2 && var3) {
                  this.lefts.clear();
                  this.rights.clear();
                  this.disposables.dispose();
                  var8.onComplete();
                  return;
               }

               int var33;
               if (var3) {
                  var33 = this.addAndGet(-var1);
                  var1 = var33;
                  if (var33 == 0) {
                     return;
                  }
               } else {
                  Object var10 = var9.poll();
                  Iterator var36;
                  long var4;
                  long var6;
                  Object var38;
                  if (var11 == LEFT_VALUE) {
                     var33 = this.leftIndex++;
                     this.lefts.put(var33, var10);

                     Publisher var39;
                     try {
                        var39 = (Publisher)ObjectHelper.requireNonNull(this.leftEnd.apply(var10), "The leftEnd returned a null Publisher");
                     } catch (Throwable var32) {
                        this.fail(var32, var8, var9);
                        return;
                     }

                     FlowableGroupJoin.LeftRightEndSubscriber var37 = new FlowableGroupJoin.LeftRightEndSubscriber(this, true, var33);
                     this.disposables.add(var37);
                     var39.subscribe(var37);
                     if ((Throwable)this.error.get() != null) {
                        var9.clear();
                        this.cancelAll();
                        this.errorAll(var8);
                        return;
                     }

                     var6 = this.requested.get();
                     var36 = this.rights.values().iterator();

                     for(var4 = 0L; var36.hasNext(); ++var4) {
                        var38 = var36.next();

                        try {
                           var38 = ObjectHelper.requireNonNull(this.resultSelector.apply(var10, var38), "The resultSelector returned a null value");
                        } catch (Throwable var31) {
                           this.fail(var31, var8, var9);
                           return;
                        }

                        if (var4 == var6) {
                           ExceptionHelper.addThrowable(this.error, new MissingBackpressureException("Could not emit value due to lack of requests"));
                           var9.clear();
                           this.cancelAll();
                           this.errorAll(var8);
                           return;
                        }

                        var8.onNext(var38);
                     }

                     if (var4 != 0L) {
                        BackpressureHelper.produced(this.requested, var4);
                     }
                  } else if (var11 != RIGHT_VALUE) {
                     FlowableGroupJoin.LeftRightEndSubscriber var34;
                     if (var11 == LEFT_CLOSE) {
                        var34 = (FlowableGroupJoin.LeftRightEndSubscriber)var10;
                        this.lefts.remove(var34.index);
                        this.disposables.remove(var34);
                     } else if (var11 == RIGHT_CLOSE) {
                        var34 = (FlowableGroupJoin.LeftRightEndSubscriber)var10;
                        this.rights.remove(var34.index);
                        this.disposables.remove(var34);
                     }
                  } else {
                     var33 = this.rightIndex++;
                     this.rights.put(var33, var10);

                     Publisher var35;
                     try {
                        var35 = (Publisher)ObjectHelper.requireNonNull(this.rightEnd.apply(var10), "The rightEnd returned a null Publisher");
                     } catch (Throwable var30) {
                        this.fail(var30, var8, var9);
                        return;
                     }

                     FlowableGroupJoin.LeftRightEndSubscriber var12 = new FlowableGroupJoin.LeftRightEndSubscriber(this, false, var33);
                     this.disposables.add(var12);
                     var35.subscribe(var12);
                     if ((Throwable)this.error.get() != null) {
                        var9.clear();
                        this.cancelAll();
                        this.errorAll(var8);
                        return;
                     }

                     var6 = this.requested.get();
                     var36 = this.lefts.values().iterator();

                     for(var4 = 0L; var36.hasNext(); ++var4) {
                        var38 = var36.next();

                        try {
                           var38 = ObjectHelper.requireNonNull(this.resultSelector.apply(var38, var10), "The resultSelector returned a null value");
                        } catch (Throwable var29) {
                           this.fail(var29, var8, var9);
                           return;
                        }

                        if (var4 == var6) {
                           ExceptionHelper.addThrowable(this.error, new MissingBackpressureException("Could not emit value due to lack of requests"));
                           var9.clear();
                           this.cancelAll();
                           this.errorAll(var8);
                           return;
                        }

                        var8.onNext(var38);
                     }

                     if (var4 != 0L) {
                        BackpressureHelper.produced(this.requested, var4);
                     }
                  }
               }
            }

            var9.clear();
         }
      }

      void errorAll(Subscriber<?> var1) {
         Throwable var2 = ExceptionHelper.terminate(this.error);
         this.lefts.clear();
         this.rights.clear();
         var1.onError(var2);
      }

      void fail(Throwable var1, Subscriber<?> var2, SimpleQueue<?> var3) {
         Exceptions.throwIfFatal(var1);
         ExceptionHelper.addThrowable(this.error, var1);
         var3.clear();
         this.cancelAll();
         this.errorAll(var2);
      }

      public void innerClose(boolean var1, FlowableGroupJoin.LeftRightEndSubscriber var2) {
         synchronized(this){}

         label257: {
            Throwable var10000;
            boolean var10001;
            label258: {
               SpscLinkedArrayQueue var4;
               try {
                  var4 = this.queue;
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label258;
               }

               Integer var3;
               if (var1) {
                  try {
                     var3 = LEFT_CLOSE;
                  } catch (Throwable var33) {
                     var10000 = var33;
                     var10001 = false;
                     break label258;
                  }
               } else {
                  try {
                     var3 = RIGHT_CLOSE;
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break label258;
                  }
               }

               label243:
               try {
                  var4.offer(var3, var2);
                  break label257;
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label243;
               }
            }

            while(true) {
               Throwable var35 = var10000;

               try {
                  throw var35;
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  continue;
               }
            }
         }

         this.drain();
      }

      public void innerCloseError(Throwable var1) {
         if (ExceptionHelper.addThrowable(this.error, var1)) {
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void innerComplete(FlowableGroupJoin.LeftRightSubscriber var1) {
         this.disposables.delete(var1);
         this.active.decrementAndGet();
         this.drain();
      }

      public void innerError(Throwable var1) {
         if (ExceptionHelper.addThrowable(this.error, var1)) {
            this.active.decrementAndGet();
            this.drain();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void innerValue(boolean var1, Object var2) {
         synchronized(this){}

         label257: {
            Throwable var10000;
            boolean var10001;
            label258: {
               SpscLinkedArrayQueue var4;
               try {
                  var4 = this.queue;
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label258;
               }

               Integer var3;
               if (var1) {
                  try {
                     var3 = LEFT_VALUE;
                  } catch (Throwable var33) {
                     var10000 = var33;
                     var10001 = false;
                     break label258;
                  }
               } else {
                  try {
                     var3 = RIGHT_VALUE;
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break label258;
                  }
               }

               label243:
               try {
                  var4.offer(var3, var2);
                  break label257;
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label243;
               }
            }

            while(true) {
               Throwable var35 = var10000;

               try {
                  throw var35;
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  continue;
               }
            }
         }

         this.drain();
      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
         }

      }
   }
}
