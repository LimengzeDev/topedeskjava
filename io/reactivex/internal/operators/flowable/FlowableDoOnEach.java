package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;

public final class FlowableDoOnEach<T> extends AbstractFlowableWithUpstream<T, T> {
   final Action onAfterTerminate;
   final Action onComplete;
   final Consumer<? super Throwable> onError;
   final Consumer<? super T> onNext;

   public FlowableDoOnEach(Flowable<T> var1, Consumer<? super T> var2, Consumer<? super Throwable> var3, Action var4, Action var5) {
      super(var1);
      this.onNext = var2;
      this.onError = var3;
      this.onComplete = var4;
      this.onAfterTerminate = var5;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      if (var1 instanceof ConditionalSubscriber) {
         this.source.subscribe((FlowableSubscriber)(new DoOnEachConditionalSubscriber((ConditionalSubscriber)var1, this.onNext, this.onError, this.onComplete, this.onAfterTerminate)));
      } else {
         this.source.subscribe((FlowableSubscriber)(new DoOnEachSubscriber(var1, this.onNext, this.onError, this.onComplete, this.onAfterTerminate)));
      }

   }

   static final class DoOnEachConditionalSubscriber<T> extends BasicFuseableConditionalSubscriber<T, T> {
      final Action onAfterTerminate;
      final Action onComplete;
      final Consumer<? super Throwable> onError;
      final Consumer<? super T> onNext;

      DoOnEachConditionalSubscriber(ConditionalSubscriber<? super T> var1, Consumer<? super T> var2, Consumer<? super Throwable> var3, Action var4, Action var5) {
         super(var1);
         this.onNext = var2;
         this.onError = var3;
         this.onComplete = var4;
         this.onAfterTerminate = var5;
      }

      public void onComplete() {
         if (!this.done) {
            try {
               this.onComplete.run();
            } catch (Throwable var6) {
               this.fail(var6);
               return;
            }

            this.done = true;
            this.downstream.onComplete();

            try {
               this.onAfterTerminate.run();
            } catch (Throwable var7) {
               Exceptions.throwIfFatal(var7);
               RxJavaPlugins.onError(var7);
               return;
            }

         }
      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            boolean var2 = true;
            this.done = true;

            label75:
            try {
               this.onError.accept(var1);
            } catch (Throwable var9) {
               Exceptions.throwIfFatal(var9);
               this.downstream.onError(new CompositeException(new Throwable[]{var1, var9}));
               var2 = false;
               break label75;
            }

            if (var2) {
               this.downstream.onError(var1);
            }

            try {
               this.onAfterTerminate.run();
            } catch (Throwable var8) {
               Exceptions.throwIfFatal(var8);
               RxJavaPlugins.onError(var8);
               return;
            }

         }
      }

      public void onNext(T var1) {
         if (!this.done) {
            if (this.sourceMode != 0) {
               this.downstream.onNext((Object)null);
            } else {
               try {
                  this.onNext.accept(var1);
               } catch (Throwable var3) {
                  this.fail(var3);
                  return;
               }

               this.downstream.onNext(var1);
            }
         }
      }

      public T poll() throws Exception {
         Throwable var1;
         Object var60;
         try {
            var60 = this.qs.poll();
         } catch (Throwable var54) {
            var1 = var54;
            Exceptions.throwIfFatal(var54);

            try {
               this.onError.accept(var1);
            } catch (Throwable var53) {
               throw new CompositeException(new Throwable[]{var54, var53});
            }

            throw ExceptionHelper.throwIfThrowable(var54);
         }

         if (var60 != null) {
            try {
               this.onNext.accept(var60);
            } catch (Throwable var59) {
               Throwable var2 = var59;

               Throwable var10000;
               label424: {
                  boolean var10001;
                  try {
                     Exceptions.throwIfFatal(var2);
                  } catch (Throwable var58) {
                     var10000 = var58;
                     var10001 = false;
                     break label424;
                  }

                  try {
                     this.onError.accept(var2);
                  } catch (Throwable var57) {
                     Throwable var3 = var57;

                     try {
                        CompositeException var61 = new CompositeException(new Throwable[]{var2, var3});
                        throw var61;
                     } catch (Throwable var55) {
                        var10000 = var55;
                        var10001 = false;
                        break label424;
                     }
                  }

                  label407:
                  try {
                     throw ExceptionHelper.throwIfThrowable(var2);
                  } catch (Throwable var56) {
                     var10000 = var56;
                     var10001 = false;
                     break label407;
                  }
               }

               var1 = var10000;
               this.onAfterTerminate.run();
               throw var1;
            }

            this.onAfterTerminate.run();
         } else if (this.sourceMode == 1) {
            this.onComplete.run();
            this.onAfterTerminate.run();
         }

         return var60;
      }

      public int requestFusion(int var1) {
         return this.transitiveBoundaryFusion(var1);
      }

      public boolean tryOnNext(T var1) {
         if (this.done) {
            return false;
         } else {
            try {
               this.onNext.accept(var1);
            } catch (Throwable var3) {
               this.fail(var3);
               return false;
            }

            return this.downstream.tryOnNext(var1);
         }
      }
   }

   static final class DoOnEachSubscriber<T> extends BasicFuseableSubscriber<T, T> {
      final Action onAfterTerminate;
      final Action onComplete;
      final Consumer<? super Throwable> onError;
      final Consumer<? super T> onNext;

      DoOnEachSubscriber(Subscriber<? super T> var1, Consumer<? super T> var2, Consumer<? super Throwable> var3, Action var4, Action var5) {
         super(var1);
         this.onNext = var2;
         this.onError = var3;
         this.onComplete = var4;
         this.onAfterTerminate = var5;
      }

      public void onComplete() {
         if (!this.done) {
            try {
               this.onComplete.run();
            } catch (Throwable var6) {
               this.fail(var6);
               return;
            }

            this.done = true;
            this.downstream.onComplete();

            try {
               this.onAfterTerminate.run();
            } catch (Throwable var7) {
               Exceptions.throwIfFatal(var7);
               RxJavaPlugins.onError(var7);
               return;
            }

         }
      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            boolean var2 = true;
            this.done = true;

            label75:
            try {
               this.onError.accept(var1);
            } catch (Throwable var9) {
               Exceptions.throwIfFatal(var9);
               this.downstream.onError(new CompositeException(new Throwable[]{var1, var9}));
               var2 = false;
               break label75;
            }

            if (var2) {
               this.downstream.onError(var1);
            }

            try {
               this.onAfterTerminate.run();
            } catch (Throwable var8) {
               Exceptions.throwIfFatal(var8);
               RxJavaPlugins.onError(var8);
               return;
            }

         }
      }

      public void onNext(T var1) {
         if (!this.done) {
            if (this.sourceMode != 0) {
               this.downstream.onNext((Object)null);
            } else {
               try {
                  this.onNext.accept(var1);
               } catch (Throwable var3) {
                  this.fail(var3);
                  return;
               }

               this.downstream.onNext(var1);
            }
         }
      }

      public T poll() throws Exception {
         Throwable var1;
         Object var60;
         try {
            var60 = this.qs.poll();
         } catch (Throwable var54) {
            var1 = var54;
            Exceptions.throwIfFatal(var54);

            try {
               this.onError.accept(var1);
            } catch (Throwable var53) {
               throw new CompositeException(new Throwable[]{var54, var53});
            }

            throw ExceptionHelper.throwIfThrowable(var54);
         }

         if (var60 != null) {
            try {
               this.onNext.accept(var60);
            } catch (Throwable var59) {
               var1 = var59;

               Throwable var10000;
               label424: {
                  boolean var10001;
                  try {
                     Exceptions.throwIfFatal(var1);
                  } catch (Throwable var58) {
                     var10000 = var58;
                     var10001 = false;
                     break label424;
                  }

                  try {
                     this.onError.accept(var1);
                  } catch (Throwable var57) {
                     Throwable var2 = var57;

                     try {
                        CompositeException var3 = new CompositeException(new Throwable[]{var1, var2});
                        throw var3;
                     } catch (Throwable var55) {
                        var10000 = var55;
                        var10001 = false;
                        break label424;
                     }
                  }

                  label407:
                  try {
                     throw ExceptionHelper.throwIfThrowable(var1);
                  } catch (Throwable var56) {
                     var10000 = var56;
                     var10001 = false;
                     break label407;
                  }
               }

               var1 = var10000;
               this.onAfterTerminate.run();
               throw var1;
            }

            this.onAfterTerminate.run();
         } else if (this.sourceMode == 1) {
            this.onComplete.run();
            this.onAfterTerminate.run();
         }

         return var60;
      }

      public int requestFusion(int var1) {
         return this.transitiveBoundaryFusion(var1);
      }
   }
}
