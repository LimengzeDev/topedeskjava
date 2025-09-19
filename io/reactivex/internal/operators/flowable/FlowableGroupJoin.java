package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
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
import io.reactivex.processors.UnicastProcessor;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractFlowableWithUpstream<TLeft, R> {
   final Function<? super TLeft, ? extends Publisher<TLeftEnd>> leftEnd;
   final Publisher<? extends TRight> other;
   final BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> resultSelector;
   final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;

   public FlowableGroupJoin(Flowable<TLeft> var1, Publisher<? extends TRight> var2, Function<? super TLeft, ? extends Publisher<TLeftEnd>> var3, Function<? super TRight, ? extends Publisher<TRightEnd>> var4, BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> var5) {
      super(var1);
      this.other = var2;
      this.leftEnd = var3;
      this.rightEnd = var4;
      this.resultSelector = var5;
   }

   protected void subscribeActual(Subscriber<? super R> var1) {
      GroupJoinSubscription var2 = new GroupJoinSubscription(var1, this.leftEnd, this.rightEnd, this.resultSelector);
      var1.onSubscribe(var2);
      LeftRightSubscriber var4 = new LeftRightSubscriber(var2, true);
      var2.disposables.add(var4);
      LeftRightSubscriber var3 = new LeftRightSubscriber(var2, false);
      var2.disposables.add(var3);
      this.source.subscribe((FlowableSubscriber)var4);
      this.other.subscribe(var3);
   }

   static final class GroupJoinSubscription<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Subscription, JoinSupport {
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
      final Map<Integer, UnicastProcessor<TRight>> lefts;
      final SpscLinkedArrayQueue<Object> queue;
      final AtomicLong requested;
      final BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> resultSelector;
      final Function<? super TRight, ? extends Publisher<TRightEnd>> rightEnd;
      int rightIndex;
      final Map<Integer, TRight> rights;

      GroupJoinSubscription(Subscriber<? super R> var1, Function<? super TLeft, ? extends Publisher<TLeftEnd>> var2, Function<? super TRight, ? extends Publisher<TRightEnd>> var3, BiFunction<? super TLeft, ? super Flowable<TRight>, ? extends R> var4) {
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
            SpscLinkedArrayQueue var5 = this.queue;
            Subscriber var4 = this.downstream;
            int var1 = 1;

            while(!this.cancelled) {
               if ((Throwable)this.error.get() != null) {
                  var5.clear();
                  this.cancelAll();
                  this.errorAll(var4);
                  return;
               }

               boolean var2;
               if (this.active.get() == 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               Integer var7 = (Integer)var5.poll();
               boolean var3;
               if (var7 == null) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var2 && var3) {
                  Iterator var23 = this.lefts.values().iterator();

                  while(var23.hasNext()) {
                     ((UnicastProcessor)var23.next()).onComplete();
                  }

                  this.lefts.clear();
                  this.rights.clear();
                  this.disposables.dispose();
                  var4.onComplete();
                  return;
               }

               int var22;
               if (var3) {
                  var22 = this.addAndGet(-var1);
                  var1 = var22;
                  if (var22 == 0) {
                     return;
                  }
               } else {
                  Object var6 = var5.poll();
                  if (var7 == LEFT_VALUE) {
                     UnicastProcessor var30 = UnicastProcessor.create();
                     var22 = this.leftIndex++;
                     this.lefts.put(var22, var30);

                     Publisher var31;
                     try {
                        var31 = (Publisher)ObjectHelper.requireNonNull(this.leftEnd.apply(var6), "The leftEnd returned a null Publisher");
                     } catch (Throwable var19) {
                        this.fail(var19, var4, var5);
                        return;
                     }

                     LeftRightEndSubscriber var9 = new LeftRightEndSubscriber(this, true, var22);
                     this.disposables.add(var9);
                     var31.subscribe(var9);
                     if ((Throwable)this.error.get() != null) {
                        var5.clear();
                        this.cancelAll();
                        this.errorAll(var4);
                        return;
                     }

                     try {
                        var6 = ObjectHelper.requireNonNull(this.resultSelector.apply(var6, var30), "The resultSelector returned a null value");
                     } catch (Throwable var21) {
                        this.fail(var21, var4, var5);
                        return;
                     }

                     if (this.requested.get() == 0L) {
                        this.fail(new MissingBackpressureException("Could not emit value due to lack of requests"), var4, var5);
                        return;
                     }

                     var4.onNext(var6);
                     BackpressureHelper.produced(this.requested, 1L);
                     Iterator var27 = this.rights.values().iterator();

                     while(var27.hasNext()) {
                        var30.onNext(var27.next());
                     }
                  } else if (var7 == RIGHT_VALUE) {
                     var22 = this.rightIndex++;
                     this.rights.put(var22, var6);

                     Publisher var28;
                     try {
                        var28 = (Publisher)ObjectHelper.requireNonNull(this.rightEnd.apply(var6), "The rightEnd returned a null Publisher");
                     } catch (Throwable var20) {
                        this.fail(var20, var4, var5);
                        return;
                     }

                     LeftRightEndSubscriber var8 = new LeftRightEndSubscriber(this, false, var22);
                     this.disposables.add(var8);
                     var28.subscribe(var8);
                     if ((Throwable)this.error.get() != null) {
                        var5.clear();
                        this.cancelAll();
                        this.errorAll(var4);
                        return;
                     }

                     Iterator var29 = this.lefts.values().iterator();

                     while(var29.hasNext()) {
                        ((UnicastProcessor)var29.next()).onNext(var6);
                     }
                  } else if (var7 == LEFT_CLOSE) {
                     LeftRightEndSubscriber var26 = (LeftRightEndSubscriber)var6;
                     UnicastProcessor var24 = (UnicastProcessor)this.lefts.remove(var26.index);
                     this.disposables.remove(var26);
                     if (var24 != null) {
                        var24.onComplete();
                     }
                  } else if (var7 == RIGHT_CLOSE) {
                     LeftRightEndSubscriber var25 = (LeftRightEndSubscriber)var6;
                     this.rights.remove(var25.index);
                     this.disposables.remove(var25);
                  }
               }
            }

            var5.clear();
         }
      }

      void errorAll(Subscriber<?> var1) {
         Throwable var3 = ExceptionHelper.terminate(this.error);
         Iterator var2 = this.lefts.values().iterator();

         while(var2.hasNext()) {
            ((UnicastProcessor)var2.next()).onError(var3);
         }

         this.lefts.clear();
         this.rights.clear();
         var1.onError(var3);
      }

      void fail(Throwable var1, Subscriber<?> var2, SimpleQueue<?> var3) {
         Exceptions.throwIfFatal(var1);
         ExceptionHelper.addThrowable(this.error, var1);
         var3.clear();
         this.cancelAll();
         this.errorAll(var2);
      }

      public void innerClose(boolean var1, LeftRightEndSubscriber var2) {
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

      public void innerComplete(LeftRightSubscriber var1) {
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

   interface JoinSupport {
      void innerClose(boolean var1, LeftRightEndSubscriber var2);

      void innerCloseError(Throwable var1);

      void innerComplete(LeftRightSubscriber var1);

      void innerError(Throwable var1);

      void innerValue(boolean var1, Object var2);
   }

   static final class LeftRightEndSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {
      private static final long serialVersionUID = 1883890389173668373L;
      final int index;
      final boolean isLeft;
      final JoinSupport parent;

      LeftRightEndSubscriber(JoinSupport var1, boolean var2, int var3) {
         this.parent = var1;
         this.isLeft = var2;
         this.index = var3;
      }

      public void dispose() {
         SubscriptionHelper.cancel(this);
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.get() == SubscriptionHelper.CANCELLED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onComplete() {
         this.parent.innerClose(this.isLeft, this);
      }

      public void onError(Throwable var1) {
         this.parent.innerCloseError(var1);
      }

      public void onNext(Object var1) {
         if (SubscriptionHelper.cancel(this)) {
            this.parent.innerClose(this.isLeft, this);
         }

      }

      public void onSubscribe(Subscription var1) {
         SubscriptionHelper.setOnce(this, var1, Long.MAX_VALUE);
      }
   }

   static final class LeftRightSubscriber extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {
      private static final long serialVersionUID = 1883890389173668373L;
      final boolean isLeft;
      final JoinSupport parent;

      LeftRightSubscriber(JoinSupport var1, boolean var2) {
         this.parent = var1;
         this.isLeft = var2;
      }

      public void dispose() {
         SubscriptionHelper.cancel(this);
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.get() == SubscriptionHelper.CANCELLED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onComplete() {
         this.parent.innerComplete(this);
      }

      public void onError(Throwable var1) {
         this.parent.innerError(var1);
      }

      public void onNext(Object var1) {
         this.parent.innerValue(this.isLeft, var1);
      }

      public void onSubscribe(Subscription var1) {
         SubscriptionHelper.setOnce(this, var1, Long.MAX_VALUE);
      }
   }
}
