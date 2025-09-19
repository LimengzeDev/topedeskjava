package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractObservableWithUpstream<TLeft, R> {
   final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd;
   final ObservableSource<? extends TRight> other;
   final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector;
   final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd;

   public ObservableJoin(ObservableSource<TLeft> var1, ObservableSource<? extends TRight> var2, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> var3, Function<? super TRight, ? extends ObservableSource<TRightEnd>> var4, BiFunction<? super TLeft, ? super TRight, ? extends R> var5) {
      super(var1);
      this.other = var2;
      this.leftEnd = var3;
      this.rightEnd = var4;
      this.resultSelector = var5;
   }

   protected void subscribeActual(Observer<? super R> var1) {
      JoinDisposable var2 = new JoinDisposable(var1, this.leftEnd, this.rightEnd, this.resultSelector);
      var1.onSubscribe(var2);
      ObservableGroupJoin.LeftRightObserver var3 = new ObservableGroupJoin.LeftRightObserver(var2, true);
      var2.disposables.add(var3);
      ObservableGroupJoin.LeftRightObserver var4 = new ObservableGroupJoin.LeftRightObserver(var2, false);
      var2.disposables.add(var4);
      this.source.subscribe(var3);
      this.other.subscribe(var4);
   }

   static final class JoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Disposable, ObservableGroupJoin.JoinSupport {
      static final Integer LEFT_CLOSE = 3;
      static final Integer LEFT_VALUE = 1;
      static final Integer RIGHT_CLOSE = 4;
      static final Integer RIGHT_VALUE = 2;
      private static final long serialVersionUID = -6071216598687999801L;
      final AtomicInteger active;
      volatile boolean cancelled;
      final CompositeDisposable disposables;
      final Observer<? super R> downstream;
      final AtomicReference<Throwable> error;
      final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd;
      int leftIndex;
      final Map<Integer, TLeft> lefts;
      final SpscLinkedArrayQueue<Object> queue;
      final BiFunction<? super TLeft, ? super TRight, ? extends R> resultSelector;
      final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd;
      int rightIndex;
      final Map<Integer, TRight> rights;

      JoinDisposable(Observer<? super R> var1, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> var2, Function<? super TRight, ? extends ObservableSource<TRightEnd>> var3, BiFunction<? super TLeft, ? super TRight, ? extends R> var4) {
         this.downstream = var1;
         this.disposables = new CompositeDisposable();
         this.queue = new SpscLinkedArrayQueue(Observable.bufferSize());
         this.lefts = new LinkedHashMap();
         this.rights = new LinkedHashMap();
         this.error = new AtomicReference();
         this.leftEnd = var2;
         this.rightEnd = var3;
         this.resultSelector = var4;
         this.active = new AtomicInteger(2);
      }

      void cancelAll() {
         this.disposables.dispose();
      }

      public void dispose() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.cancelAll();
            if (this.getAndIncrement() == 0) {
               this.queue.clear();
            }
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            SpscLinkedArrayQueue var5 = this.queue;
            Observer var4 = this.downstream;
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
                  this.lefts.clear();
                  this.rights.clear();
                  this.disposables.dispose();
                  var4.onComplete();
                  return;
               }

               int var29;
               if (var3) {
                  var29 = this.addAndGet(-var1);
                  var1 = var29;
                  if (var29 == 0) {
                     return;
                  }
               } else {
                  Object var6 = var5.poll();
                  Iterator var32;
                  Object var33;
                  ObservableGroupJoin.LeftRightEndObserver var8;
                  ObservableSource var31;
                  if (var7 == LEFT_VALUE) {
                     var29 = this.leftIndex++;
                     this.lefts.put(var29, var6);

                     try {
                        var31 = (ObservableSource)ObjectHelper.requireNonNull(this.leftEnd.apply(var6), "The leftEnd returned a null ObservableSource");
                     } catch (Throwable var28) {
                        this.fail(var28, var4, var5);
                        return;
                     }

                     var8 = new ObservableGroupJoin.LeftRightEndObserver(this, true, var29);
                     this.disposables.add(var8);
                     var31.subscribe(var8);
                     if ((Throwable)this.error.get() != null) {
                        var5.clear();
                        this.cancelAll();
                        this.errorAll(var4);
                        return;
                     }

                     for(var32 = this.rights.values().iterator(); var32.hasNext(); var4.onNext(var33)) {
                        var33 = var32.next();

                        try {
                           var33 = ObjectHelper.requireNonNull(this.resultSelector.apply(var6, var33), "The resultSelector returned a null value");
                        } catch (Throwable var27) {
                           this.fail(var27, var4, var5);
                           return;
                        }
                     }
                  } else if (var7 == RIGHT_VALUE) {
                     var29 = this.rightIndex++;
                     this.rights.put(var29, var6);

                     try {
                        var31 = (ObservableSource)ObjectHelper.requireNonNull(this.rightEnd.apply(var6), "The rightEnd returned a null ObservableSource");
                     } catch (Throwable var26) {
                        this.fail(var26, var4, var5);
                        return;
                     }

                     var8 = new ObservableGroupJoin.LeftRightEndObserver(this, false, var29);
                     this.disposables.add(var8);
                     var31.subscribe(var8);
                     if ((Throwable)this.error.get() != null) {
                        var5.clear();
                        this.cancelAll();
                        this.errorAll(var4);
                        return;
                     }

                     for(var32 = this.lefts.values().iterator(); var32.hasNext(); var4.onNext(var33)) {
                        var33 = var32.next();

                        try {
                           var33 = ObjectHelper.requireNonNull(this.resultSelector.apply(var33, var6), "The resultSelector returned a null value");
                        } catch (Throwable var25) {
                           this.fail(var25, var4, var5);
                           return;
                        }
                     }
                  } else {
                     ObservableGroupJoin.LeftRightEndObserver var30;
                     if (var7 == LEFT_CLOSE) {
                        var30 = (ObservableGroupJoin.LeftRightEndObserver)var6;
                        this.lefts.remove(var30.index);
                        this.disposables.remove(var30);
                     } else {
                        var30 = (ObservableGroupJoin.LeftRightEndObserver)var6;
                        this.rights.remove(var30.index);
                        this.disposables.remove(var30);
                     }
                  }
               }
            }

            var5.clear();
         }
      }

      void errorAll(Observer<?> var1) {
         Throwable var2 = ExceptionHelper.terminate(this.error);
         this.lefts.clear();
         this.rights.clear();
         var1.onError(var2);
      }

      void fail(Throwable var1, Observer<?> var2, SpscLinkedArrayQueue<?> var3) {
         Exceptions.throwIfFatal(var1);
         ExceptionHelper.addThrowable(this.error, var1);
         var3.clear();
         this.cancelAll();
         this.errorAll(var2);
      }

      public void innerClose(boolean var1, ObservableGroupJoin.LeftRightEndObserver var2) {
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

      public void innerComplete(ObservableGroupJoin.LeftRightObserver var1) {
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

      public boolean isDisposed() {
         return this.cancelled;
      }
   }
}
