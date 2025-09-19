package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelMapTry<T, R> extends ParallelFlowable<R> {
   final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler;
   final Function<? super T, ? extends R> mapper;
   final ParallelFlowable<T> source;

   public ParallelMapTry(ParallelFlowable<T> var1, Function<? super T, ? extends R> var2, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> var3) {
      this.source = var1;
      this.mapper = var2;
      this.errorHandler = var3;
   }

   public int parallelism() {
      return this.source.parallelism();
   }

   public void subscribe(Subscriber<? super R>[] var1) {
      if (this.validate(var1)) {
         int var3 = var1.length;
         Subscriber[] var5 = new Subscriber[var3];

         for(int var2 = 0; var2 < var3; ++var2) {
            Subscriber var4 = var1[var2];
            if (var4 instanceof ConditionalSubscriber) {
               var5[var2] = new ParallelMapTryConditionalSubscriber((ConditionalSubscriber)var4, this.mapper, this.errorHandler);
            } else {
               var5[var2] = new ParallelMapTrySubscriber(var4, this.mapper, this.errorHandler);
            }
         }

         this.source.subscribe(var5);
      }
   }

   static final class ParallelMapTryConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, Subscription {
      boolean done;
      final ConditionalSubscriber<? super R> downstream;
      final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler;
      final Function<? super T, ? extends R> mapper;
      Subscription upstream;

      ParallelMapTryConditionalSubscriber(ConditionalSubscriber<? super R> var1, Function<? super T, ? extends R> var2, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> var3) {
         this.downstream = var1;
         this.mapper = var2;
         this.errorHandler = var3;
      }

      public void cancel() {
         this.upstream.cancel();
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            this.downstream.onComplete();
         }
      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.done = true;
            this.downstream.onError(var1);
         }
      }

      public void onNext(T var1) {
         if (!this.tryOnNext(var1) && !this.done) {
            this.upstream.request(1L);
         }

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

      public boolean tryOnNext(T var1) {
         if (this.done) {
            return false;
         } else {
            long var3 = 0L;

            while(true) {
               try {
                  Object var20 = ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null value");
                  return this.downstream.tryOnNext(var20);
               } catch (Throwable var18) {
                  Throwable var5 = var18;
                  Exceptions.throwIfFatal(var18);

                  ParallelFailureHandling var21;
                  label179: {
                     Throwable var10000;
                     label188: {
                        BiFunction var6;
                        boolean var10001;
                        try {
                           var6 = this.errorHandler;
                        } catch (Throwable var17) {
                           var10000 = var17;
                           var10001 = false;
                           break label188;
                        }

                        ++var3;

                        label174:
                        try {
                           var21 = (ParallelFailureHandling)ObjectHelper.requireNonNull(var6.apply(var3, var5), "The errorHandler returned a null item");
                           break label179;
                        } catch (Throwable var16) {
                           var10000 = var16;
                           var10001 = false;
                           break label174;
                        }
                     }

                     Throwable var19 = var10000;
                     Exceptions.throwIfFatal(var19);
                     this.cancel();
                     this.onError(new CompositeException(new Throwable[]{var18, var19}));
                     return false;
                  }

                  int var2 = null.$SwitchMap$io$reactivex$parallel$ParallelFailureHandling[var21.ordinal()];
                  if (var2 != 1) {
                     if (var2 != 2) {
                        if (var2 != 3) {
                           this.cancel();
                           this.onError(var18);
                           return false;
                        }

                        this.cancel();
                        this.onComplete();
                     }

                     return false;
                  }
                  continue;
               }
            }
         }
      }
   }

   static final class ParallelMapTrySubscriber<T, R> implements ConditionalSubscriber<T>, Subscription {
      boolean done;
      final Subscriber<? super R> downstream;
      final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler;
      final Function<? super T, ? extends R> mapper;
      Subscription upstream;

      ParallelMapTrySubscriber(Subscriber<? super R> var1, Function<? super T, ? extends R> var2, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> var3) {
         this.downstream = var1;
         this.mapper = var2;
         this.errorHandler = var3;
      }

      public void cancel() {
         this.upstream.cancel();
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            this.downstream.onComplete();
         }
      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.done = true;
            this.downstream.onError(var1);
         }
      }

      public void onNext(T var1) {
         if (!this.tryOnNext(var1) && !this.done) {
            this.upstream.request(1L);
         }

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

      public boolean tryOnNext(T var1) {
         if (this.done) {
            return false;
         } else {
            long var3 = 0L;

            Object var20;
            while(true) {
               try {
                  var20 = ObjectHelper.requireNonNull(this.mapper.apply(var1), "The mapper returned a null value");
                  break;
               } catch (Throwable var18) {
                  Throwable var5 = var18;
                  Exceptions.throwIfFatal(var18);

                  ParallelFailureHandling var21;
                  label179: {
                     Throwable var10000;
                     label188: {
                        BiFunction var6;
                        boolean var10001;
                        try {
                           var6 = this.errorHandler;
                        } catch (Throwable var17) {
                           var10000 = var17;
                           var10001 = false;
                           break label188;
                        }

                        ++var3;

                        label174:
                        try {
                           var21 = (ParallelFailureHandling)ObjectHelper.requireNonNull(var6.apply(var3, var5), "The errorHandler returned a null item");
                           break label179;
                        } catch (Throwable var16) {
                           var10000 = var16;
                           var10001 = false;
                           break label174;
                        }
                     }

                     Throwable var19 = var10000;
                     Exceptions.throwIfFatal(var19);
                     this.cancel();
                     this.onError(new CompositeException(new Throwable[]{var18, var19}));
                     return false;
                  }

                  int var2 = null.$SwitchMap$io$reactivex$parallel$ParallelFailureHandling[var21.ordinal()];
                  if (var2 != 1) {
                     if (var2 != 2) {
                        if (var2 != 3) {
                           this.cancel();
                           this.onError(var18);
                           return false;
                        }

                        this.cancel();
                        this.onComplete();
                     }

                     return false;
                  }
                  continue;
               }
            }

            this.downstream.onNext(var20);
            return true;
         }
      }
   }
}
