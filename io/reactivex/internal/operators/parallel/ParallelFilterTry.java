package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class ParallelFilterTry<T> extends ParallelFlowable<T> {
   final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler;
   final Predicate<? super T> predicate;
   final ParallelFlowable<T> source;

   public ParallelFilterTry(ParallelFlowable<T> var1, Predicate<? super T> var2, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> var3) {
      this.source = var1;
      this.predicate = var2;
      this.errorHandler = var3;
   }

   public int parallelism() {
      return this.source.parallelism();
   }

   public void subscribe(Subscriber<? super T>[] var1) {
      if (this.validate(var1)) {
         int var3 = var1.length;
         Subscriber[] var5 = new Subscriber[var3];

         for(int var2 = 0; var2 < var3; ++var2) {
            Subscriber var4 = var1[var2];
            if (var4 instanceof ConditionalSubscriber) {
               var5[var2] = new ParallelFilterConditionalSubscriber((ConditionalSubscriber)var4, this.predicate, this.errorHandler);
            } else {
               var5[var2] = new ParallelFilterSubscriber(var4, this.predicate, this.errorHandler);
            }
         }

         this.source.subscribe(var5);
      }
   }

   abstract static class BaseFilterSubscriber<T> implements ConditionalSubscriber<T>, Subscription {
      boolean done;
      final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> errorHandler;
      final Predicate<? super T> predicate;
      Subscription upstream;

      BaseFilterSubscriber(Predicate<? super T> var1, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> var2) {
         this.predicate = var1;
         this.errorHandler = var2;
      }

      public final void cancel() {
         this.upstream.cancel();
      }

      public final void onNext(T var1) {
         if (!this.tryOnNext(var1) && !this.done) {
            this.upstream.request(1L);
         }

      }

      public final void request(long var1) {
         this.upstream.request(var1);
      }
   }

   static final class ParallelFilterConditionalSubscriber<T> extends BaseFilterSubscriber<T> {
      final ConditionalSubscriber<? super T> downstream;

      ParallelFilterConditionalSubscriber(ConditionalSubscriber<? super T> var1, Predicate<? super T> var2, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> var3) {
         super(var2, var3);
         this.downstream = var1;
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

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      public boolean tryOnNext(T var1) {
         boolean var3 = this.done;
         boolean var4 = false;
         if (!var3) {
            long var6 = 0L;

            while(true) {
               boolean var5;
               try {
                  var5 = this.predicate.test(var1);
               } catch (Throwable var21) {
                  Throwable var8 = var21;
                  Exceptions.throwIfFatal(var21);

                  ParallelFailureHandling var23;
                  label201: {
                     Throwable var10000;
                     label212: {
                        BiFunction var9;
                        boolean var10001;
                        try {
                           var9 = this.errorHandler;
                        } catch (Throwable var20) {
                           var10000 = var20;
                           var10001 = false;
                           break label212;
                        }

                        ++var6;

                        label196:
                        try {
                           var23 = (ParallelFailureHandling)ObjectHelper.requireNonNull(var9.apply(var6, var8), "The errorHandler returned a null item");
                           break label201;
                        } catch (Throwable var19) {
                           var10000 = var19;
                           var10001 = false;
                           break label196;
                        }
                     }

                     Throwable var22 = var10000;
                     Exceptions.throwIfFatal(var22);
                     this.cancel();
                     this.onError(new CompositeException(new Throwable[]{var21, var22}));
                     break;
                  }

                  int var2 = null.$SwitchMap$io$reactivex$parallel$ParallelFailureHandling[var23.ordinal()];
                  if (var2 != 1) {
                     if (var2 != 2) {
                        if (var2 != 3) {
                           this.cancel();
                           this.onError(var21);
                           return false;
                        }

                        this.cancel();
                        this.onComplete();
                     }

                     return false;
                  }
                  continue;
               }

               var3 = var4;
               if (var5) {
                  var3 = var4;
                  if (this.downstream.tryOnNext(var1)) {
                     var3 = true;
                  }
               }

               return var3;
            }
         }

         return false;
      }
   }

   static final class ParallelFilterSubscriber<T> extends BaseFilterSubscriber<T> {
      final Subscriber<? super T> downstream;

      ParallelFilterSubscriber(Subscriber<? super T> var1, Predicate<? super T> var2, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> var3) {
         super(var2, var3);
         this.downstream = var1;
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

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
         }

      }

      public boolean tryOnNext(T var1) {
         if (!this.done) {
            long var3 = 0L;

            while(true) {
               boolean var5;
               try {
                  var5 = this.predicate.test(var1);
               } catch (Throwable var19) {
                  Throwable var6 = var19;
                  Exceptions.throwIfFatal(var19);

                  ParallelFailureHandling var21;
                  label193: {
                     Throwable var10000;
                     label204: {
                        BiFunction var7;
                        boolean var10001;
                        try {
                           var7 = this.errorHandler;
                        } catch (Throwable var18) {
                           var10000 = var18;
                           var10001 = false;
                           break label204;
                        }

                        ++var3;

                        label188:
                        try {
                           var21 = (ParallelFailureHandling)ObjectHelper.requireNonNull(var7.apply(var3, var6), "The errorHandler returned a null item");
                           break label193;
                        } catch (Throwable var17) {
                           var10000 = var17;
                           var10001 = false;
                           break label188;
                        }
                     }

                     Throwable var20 = var10000;
                     Exceptions.throwIfFatal(var20);
                     this.cancel();
                     this.onError(new CompositeException(new Throwable[]{var19, var20}));
                     break;
                  }

                  int var2 = null.$SwitchMap$io$reactivex$parallel$ParallelFailureHandling[var21.ordinal()];
                  if (var2 != 1) {
                     if (var2 != 2) {
                        if (var2 != 3) {
                           this.cancel();
                           this.onError(var19);
                           return false;
                        }

                        this.cancel();
                        this.onComplete();
                     }

                     return false;
                  }
                  continue;
               }

               if (var5) {
                  this.downstream.onNext(var1);
                  return true;
               }

               return false;
            }
         }

         return false;
      }
   }
}
