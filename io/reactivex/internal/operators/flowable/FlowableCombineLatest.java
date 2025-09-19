package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableCombineLatest<T, R> extends Flowable<R> {
   final Publisher<? extends T>[] array;
   final int bufferSize;
   final Function<? super Object[], ? extends R> combiner;
   final boolean delayErrors;
   final Iterable<? extends Publisher<? extends T>> iterable;

   public FlowableCombineLatest(Iterable<? extends Publisher<? extends T>> var1, Function<? super Object[], ? extends R> var2, int var3, boolean var4) {
      this.array = null;
      this.iterable = var1;
      this.combiner = var2;
      this.bufferSize = var3;
      this.delayErrors = var4;
   }

   public FlowableCombineLatest(Publisher<? extends T>[] var1, Function<? super Object[], ? extends R> var2, int var3, boolean var4) {
      this.array = var1;
      this.iterable = null;
      this.combiner = var2;
      this.bufferSize = var3;
      this.delayErrors = var4;
   }

   public void subscribeActual(Subscriber<? super R> var1) {
      Publisher[] var4 = this.array;
      int var2;
      if (var4 == null) {
         var4 = new Publisher[8];

         Iterator var6;
         try {
            var6 = (Iterator)ObjectHelper.requireNonNull(this.iterable.iterator(), "The iterator returned is null");
         } catch (Throwable var19) {
            Exceptions.throwIfFatal(var19);
            EmptySubscription.error(var19, var1);
            return;
         }

         var2 = 0;

         while(true) {
            boolean var3;
            try {
               var3 = var6.hasNext();
            } catch (Throwable var17) {
               Exceptions.throwIfFatal(var17);
               EmptySubscription.error(var17, var1);
               return;
            }

            if (!var3) {
               break;
            }

            Publisher var7;
            try {
               var7 = (Publisher)ObjectHelper.requireNonNull(var6.next(), "The publisher returned by the iterator is null");
            } catch (Throwable var18) {
               Exceptions.throwIfFatal(var18);
               EmptySubscription.error(var18, var1);
               return;
            }

            Publisher[] var5 = var4;
            if (var2 == var4.length) {
               var5 = new Publisher[(var2 >> 2) + var2];
               System.arraycopy(var4, 0, var5, 0, var2);
            }

            var5[var2] = var7;
            ++var2;
            var4 = var5;
         }
      } else {
         var2 = var4.length;
      }

      if (var2 == 0) {
         EmptySubscription.complete(var1);
      } else if (var2 == 1) {
         var4[0].subscribe(new FlowableMap.MapSubscriber(var1, new SingletonArrayFunc(this)));
      } else {
         CombineLatestCoordinator var20 = new CombineLatestCoordinator(var1, this.combiner, var2, this.bufferSize, this.delayErrors);
         var1.onSubscribe(var20);
         var20.subscribe(var4, var2);
      }
   }

   static final class CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {
      private static final long serialVersionUID = -5082275438355852221L;
      volatile boolean cancelled;
      final Function<? super Object[], ? extends R> combiner;
      int completedSources;
      final boolean delayErrors;
      volatile boolean done;
      final Subscriber<? super R> downstream;
      final AtomicReference<Throwable> error;
      final Object[] latest;
      int nonEmptySources;
      boolean outputFused;
      final SpscLinkedArrayQueue<Object> queue;
      final AtomicLong requested;
      final CombineLatestInnerSubscriber<T>[] subscribers;

      CombineLatestCoordinator(Subscriber<? super R> var1, Function<? super Object[], ? extends R> var2, int var3, int var4, boolean var5) {
         this.downstream = var1;
         this.combiner = var2;
         CombineLatestInnerSubscriber[] var7 = new CombineLatestInnerSubscriber[var3];

         for(int var6 = 0; var6 < var3; ++var6) {
            var7[var6] = new CombineLatestInnerSubscriber(this, var6, var4);
         }

         this.subscribers = var7;
         this.latest = new Object[var3];
         this.queue = new SpscLinkedArrayQueue(var4);
         this.requested = new AtomicLong();
         this.error = new AtomicReference();
         this.delayErrors = var5;
      }

      public void cancel() {
         this.cancelled = true;
         this.cancelAll();
      }

      void cancelAll() {
         CombineLatestInnerSubscriber[] var3 = this.subscribers;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].cancel();
         }

      }

      boolean checkTerminated(boolean var1, boolean var2, Subscriber<?> var3, SpscLinkedArrayQueue<?> var4) {
         if (this.cancelled) {
            this.cancelAll();
            var4.clear();
            return true;
         } else {
            if (var1) {
               if (this.delayErrors) {
                  if (var2) {
                     this.cancelAll();
                     Throwable var6 = ExceptionHelper.terminate(this.error);
                     if (var6 != null && var6 != ExceptionHelper.TERMINATED) {
                        var3.onError(var6);
                     } else {
                        var3.onComplete();
                     }

                     return true;
                  }
               } else {
                  Throwable var5 = ExceptionHelper.terminate(this.error);
                  if (var5 != null && var5 != ExceptionHelper.TERMINATED) {
                     this.cancelAll();
                     var4.clear();
                     var3.onError(var5);
                     return true;
                  }

                  if (var2) {
                     this.cancelAll();
                     var3.onComplete();
                     return true;
                  }
               }
            }

            return false;
         }
      }

      public void clear() {
         this.queue.clear();
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            if (this.outputFused) {
               this.drainOutput();
            } else {
               this.drainAsync();
            }

         }
      }

      void drainAsync() {
         Subscriber var9 = this.downstream;
         SpscLinkedArrayQueue var11 = this.queue;
         int var1 = 1;

         int var2;
         do {
            long var7 = this.requested.get();
            long var5 = 0L;

            while(true) {
               long var16;
               var2 = (var16 = var5 - var7) == 0L ? 0 : (var16 < 0L ? -1 : 1);
               if (var2 == 0) {
                  break;
               }

               boolean var4 = this.done;
               Object var10 = var11.poll();
               boolean var3;
               if (var10 == null) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (this.checkTerminated(var4, var3, var9, var11)) {
                  return;
               }

               if (var3) {
                  break;
               }

               Object[] var12 = (Object[])var11.poll();

               Object var15;
               try {
                  var15 = ObjectHelper.requireNonNull(this.combiner.apply(var12), "The combiner returned a null value");
               } catch (Throwable var14) {
                  Exceptions.throwIfFatal(var14);
                  this.cancelAll();
                  ExceptionHelper.addThrowable(this.error, var14);
                  var9.onError(ExceptionHelper.terminate(this.error));
                  return;
               }

               var9.onNext(var15);
               ((CombineLatestInnerSubscriber)var10).requestOne();
               ++var5;
            }

            if (var2 == 0 && this.checkTerminated(this.done, var11.isEmpty(), var9, var11)) {
               return;
            }

            if (var5 != 0L && var7 != Long.MAX_VALUE) {
               this.requested.addAndGet(-var5);
            }

            var2 = this.addAndGet(-var1);
            var1 = var2;
         } while(var2 != 0);

      }

      void drainOutput() {
         Subscriber var7 = this.downstream;
         SpscLinkedArrayQueue var6 = this.queue;
         int var1 = 1;

         while(!this.cancelled) {
            Throwable var5 = (Throwable)this.error.get();
            if (var5 != null) {
               var6.clear();
               var7.onError(var5);
               return;
            }

            boolean var3 = this.done;
            boolean var4 = var6.isEmpty();
            if (!var4) {
               var7.onNext((Object)null);
            }

            if (var3 && var4) {
               var7.onComplete();
               return;
            }

            int var2 = this.addAndGet(-var1);
            var1 = var2;
            if (var2 == 0) {
               return;
            }
         }

         var6.clear();
      }

      void innerComplete(int var1) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label368: {
            Object[] var2;
            try {
               var2 = this.latest;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label368;
            }

            label369: {
               if (var2[var1] != null) {
                  try {
                     var1 = this.completedSources + 1;
                     if (var1 != var2.length) {
                        break label369;
                     }

                     this.done = true;
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break label368;
                  }
               } else {
                  try {
                     this.done = true;
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label368;
                  }
               }

               try {
                  ;
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label368;
               }

               this.drain();
               return;
            }

            label348:
            try {
               this.completedSources = var1;
               return;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               break label348;
            }
         }

         while(true) {
            Throwable var45 = var10000;

            try {
               throw var45;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               continue;
            }
         }
      }

      void innerError(int var1, Throwable var2) {
         if (ExceptionHelper.addThrowable(this.error, var2)) {
            if (!this.delayErrors) {
               this.cancelAll();
               this.done = true;
               this.drain();
            } else {
               this.innerComplete(var1);
            }
         } else {
            RxJavaPlugins.onError(var2);
         }

      }

      void innerValue(int var1, T var2) {
         synchronized(this){}

         boolean var37;
         label371: {
            Throwable var10000;
            boolean var10001;
            label372: {
               int var4;
               Object[] var5;
               try {
                  var5 = this.latest;
                  var4 = this.nonEmptySources;
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label372;
               }

               int var3 = var4;
               if (var5[var1] == null) {
                  var3 = var4 + 1;

                  try {
                     this.nonEmptySources = var3;
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label372;
                  }
               }

               var5[var1] = var2;

               label356: {
                  label355: {
                     try {
                        if (var5.length == var3) {
                           this.queue.offer(this.subscribers[var1], var5.clone());
                           break label355;
                        }
                     } catch (Throwable var33) {
                        var10000 = var33;
                        var10001 = false;
                        break label372;
                     }

                     var37 = true;
                     break label356;
                  }

                  var37 = false;
               }

               label347:
               try {
                  break label371;
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label347;
               }
            }

            while(true) {
               Throwable var36 = var10000;

               try {
                  throw var36;
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  continue;
               }
            }
         }

         if (var37) {
            this.subscribers[var1].requestOne();
         } else {
            this.drain();
         }

      }

      public boolean isEmpty() {
         return this.queue.isEmpty();
      }

      public R poll() throws Exception {
         Object var1 = this.queue.poll();
         if (var1 == null) {
            return null;
         } else {
            Object[] var2 = (Object[])this.queue.poll();
            Object var3 = ObjectHelper.requireNonNull(this.combiner.apply(var2), "The combiner returned a null value");
            ((CombineLatestInnerSubscriber)var1).requestOne();
            return var3;
         }
      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
            this.drain();
         }

      }

      public int requestFusion(int var1) {
         boolean var2 = false;
         if ((var1 & 4) != 0) {
            return 0;
         } else {
            var1 &= 2;
            if (var1 != 0) {
               var2 = true;
            }

            this.outputFused = var2;
            return var1;
         }
      }

      void subscribe(Publisher<? extends T>[] var1, int var2) {
         CombineLatestInnerSubscriber[] var4 = this.subscribers;

         for(int var3 = 0; var3 < var2 && !this.done && !this.cancelled; ++var3) {
            var1[var3].subscribe(var4[var3]);
         }

      }
   }

   static final class CombineLatestInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {
      private static final long serialVersionUID = -8730235182291002949L;
      final int index;
      final int limit;
      final CombineLatestCoordinator<T, ?> parent;
      final int prefetch;
      int produced;

      CombineLatestInnerSubscriber(CombineLatestCoordinator<T, ?> var1, int var2, int var3) {
         this.parent = var1;
         this.index = var2;
         this.prefetch = var3;
         this.limit = var3 - (var3 >> 2);
      }

      public void cancel() {
         SubscriptionHelper.cancel(this);
      }

      public void onComplete() {
         this.parent.innerComplete(this.index);
      }

      public void onError(Throwable var1) {
         this.parent.innerError(this.index, var1);
      }

      public void onNext(T var1) {
         this.parent.innerValue(this.index, var1);
      }

      public void onSubscribe(Subscription var1) {
         SubscriptionHelper.setOnce(this, var1, (long)this.prefetch);
      }

      public void requestOne() {
         int var1 = this.produced + 1;
         if (var1 == this.limit) {
            this.produced = 0;
            ((Subscription)this.get()).request((long)var1);
         } else {
            this.produced = var1;
         }

      }
   }

   final class SingletonArrayFunc implements Function<T, R> {
      final FlowableCombineLatest this$0;

      SingletonArrayFunc(FlowableCombineLatest var1) {
         this.this$0 = var1;
      }

      public R apply(T var1) throws Exception {
         return this.this$0.combiner.apply(new Object[]{var1});
      }
   }
}
