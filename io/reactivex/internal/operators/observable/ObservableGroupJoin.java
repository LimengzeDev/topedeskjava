package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableGroupJoin<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AbstractObservableWithUpstream<TLeft, R> {
   final Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> leftEnd;
   final ObservableSource<? extends TRight> other;
   final BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> resultSelector;
   final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd;

   public ObservableGroupJoin(ObservableSource<TLeft> var1, ObservableSource<? extends TRight> var2, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> var3, Function<? super TRight, ? extends ObservableSource<TRightEnd>> var4, BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> var5) {
      super(var1);
      this.other = var2;
      this.leftEnd = var3;
      this.rightEnd = var4;
      this.resultSelector = var5;
   }

   protected void subscribeActual(Observer<? super R> var1) {
      GroupJoinDisposable var2 = new GroupJoinDisposable(var1, this.leftEnd, this.rightEnd, this.resultSelector);
      var1.onSubscribe(var2);
      LeftRightObserver var3 = new LeftRightObserver(var2, true);
      var2.disposables.add(var3);
      LeftRightObserver var4 = new LeftRightObserver(var2, false);
      var2.disposables.add(var4);
      this.source.subscribe(var3);
      this.other.subscribe(var4);
   }

   static final class GroupJoinDisposable<TLeft, TRight, TLeftEnd, TRightEnd, R> extends AtomicInteger implements Disposable, JoinSupport {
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
      final Map<Integer, UnicastSubject<TRight>> lefts;
      final SpscLinkedArrayQueue<Object> queue;
      final BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> resultSelector;
      final Function<? super TRight, ? extends ObservableSource<TRightEnd>> rightEnd;
      int rightIndex;
      final Map<Integer, TRight> rights;

      GroupJoinDisposable(Observer<? super R> var1, Function<? super TLeft, ? extends ObservableSource<TLeftEnd>> var2, Function<? super TRight, ? extends ObservableSource<TRightEnd>> var3, BiFunction<? super TLeft, ? super Observable<TRight>, ? extends R> var4) {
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
                  Iterator var23 = this.lefts.values().iterator();

                  while(var23.hasNext()) {
                     ((UnicastSubject)var23.next()).onComplete();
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
                     UnicastSubject var30 = UnicastSubject.create();
                     var22 = this.leftIndex++;
                     this.lefts.put(var22, var30);

                     ObservableSource var31;
                     try {
                        var31 = (ObservableSource)ObjectHelper.requireNonNull(this.leftEnd.apply(var6), "The leftEnd returned a null ObservableSource");
                     } catch (Throwable var19) {
                        this.fail(var19, var4, var5);
                        return;
                     }

                     LeftRightEndObserver var9 = new LeftRightEndObserver(this, true, var22);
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

                     var4.onNext(var6);
                     Iterator var27 = this.rights.values().iterator();

                     while(var27.hasNext()) {
                        var30.onNext(var27.next());
                     }
                  } else if (var7 == RIGHT_VALUE) {
                     var22 = this.rightIndex++;
                     this.rights.put(var22, var6);

                     ObservableSource var28;
                     try {
                        var28 = (ObservableSource)ObjectHelper.requireNonNull(this.rightEnd.apply(var6), "The rightEnd returned a null ObservableSource");
                     } catch (Throwable var20) {
                        this.fail(var20, var4, var5);
                        return;
                     }

                     LeftRightEndObserver var8 = new LeftRightEndObserver(this, false, var22);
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
                        ((UnicastSubject)var29.next()).onNext(var6);
                     }
                  } else if (var7 == LEFT_CLOSE) {
                     LeftRightEndObserver var26 = (LeftRightEndObserver)var6;
                     UnicastSubject var24 = (UnicastSubject)this.lefts.remove(var26.index);
                     this.disposables.remove(var26);
                     if (var24 != null) {
                        var24.onComplete();
                     }
                  } else if (var7 == RIGHT_CLOSE) {
                     LeftRightEndObserver var25 = (LeftRightEndObserver)var6;
                     this.rights.remove(var25.index);
                     this.disposables.remove(var25);
                  }
               }
            }

            var5.clear();
         }
      }

      void errorAll(Observer<?> var1) {
         Throwable var2 = ExceptionHelper.terminate(this.error);
         Iterator var3 = this.lefts.values().iterator();

         while(var3.hasNext()) {
            ((UnicastSubject)var3.next()).onError(var2);
         }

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

      public void innerClose(boolean var1, LeftRightEndObserver var2) {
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

      public void innerComplete(LeftRightObserver var1) {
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

   interface JoinSupport {
      void innerClose(boolean var1, LeftRightEndObserver var2);

      void innerCloseError(Throwable var1);

      void innerComplete(LeftRightObserver var1);

      void innerError(Throwable var1);

      void innerValue(boolean var1, Object var2);
   }

   static final class LeftRightEndObserver extends AtomicReference<Disposable> implements Observer<Object>, Disposable {
      private static final long serialVersionUID = 1883890389173668373L;
      final int index;
      final boolean isLeft;
      final JoinSupport parent;

      LeftRightEndObserver(JoinSupport var1, boolean var2, int var3) {
         this.parent = var1;
         this.isLeft = var2;
         this.index = var3;
      }

      public void dispose() {
         DisposableHelper.dispose(this);
      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.get());
      }

      public void onComplete() {
         this.parent.innerClose(this.isLeft, this);
      }

      public void onError(Throwable var1) {
         this.parent.innerCloseError(var1);
      }

      public void onNext(Object var1) {
         if (DisposableHelper.dispose(this)) {
            this.parent.innerClose(this.isLeft, this);
         }

      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this, var1);
      }
   }

   static final class LeftRightObserver extends AtomicReference<Disposable> implements Observer<Object>, Disposable {
      private static final long serialVersionUID = 1883890389173668373L;
      final boolean isLeft;
      final JoinSupport parent;

      LeftRightObserver(JoinSupport var1, boolean var2) {
         this.parent = var1;
         this.isLeft = var2;
      }

      public void dispose() {
         DisposableHelper.dispose(this);
      }

      public boolean isDisposed() {
         return DisposableHelper.isDisposed((Disposable)this.get());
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

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this, var1);
      }
   }
}
