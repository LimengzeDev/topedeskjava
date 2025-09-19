package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableCombineLatest<T, R> extends Observable<R> {
   final int bufferSize;
   final Function<? super Object[], ? extends R> combiner;
   final boolean delayError;
   final ObservableSource<? extends T>[] sources;
   final Iterable<? extends ObservableSource<? extends T>> sourcesIterable;

   public ObservableCombineLatest(ObservableSource<? extends T>[] var1, Iterable<? extends ObservableSource<? extends T>> var2, Function<? super Object[], ? extends R> var3, int var4, boolean var5) {
      this.sources = var1;
      this.sourcesIterable = var2;
      this.combiner = var3;
      this.bufferSize = var4;
      this.delayError = var5;
   }

   public void subscribeActual(Observer<? super R> var1) {
      Object var5 = this.sources;
      int var3;
      if (var5 == null) {
         Object var4 = new Observable[8];
         Iterator var6 = this.sourcesIterable.iterator();
         int var2 = 0;

         while(true) {
            var5 = var4;
            var3 = var2;
            if (!var6.hasNext()) {
               break;
            }

            ObservableSource var7 = (ObservableSource)var6.next();
            var5 = var4;
            if (var2 == ((Object[])var4).length) {
               var5 = new ObservableSource[(var2 >> 2) + var2];
               System.arraycopy(var4, 0, var5, 0, var2);
            }

            ((Object[])var5)[var2] = var7;
            ++var2;
            var4 = var5;
         }
      } else {
         var3 = ((Object[])var5).length;
      }

      if (var3 == 0) {
         EmptyDisposable.complete(var1);
      } else {
         (new LatestCoordinator(var1, this.combiner, var3, this.bufferSize, this.delayError)).subscribe((ObservableSource[])var5);
      }
   }

   static final class CombinerObserver<T, R> extends AtomicReference<Disposable> implements Observer<T> {
      private static final long serialVersionUID = -4823716997131257941L;
      final int index;
      final LatestCoordinator<T, R> parent;

      CombinerObserver(LatestCoordinator<T, R> var1, int var2) {
         this.parent = var1;
         this.index = var2;
      }

      public void dispose() {
         DisposableHelper.dispose(this);
      }

      public void onComplete() {
         this.parent.innerComplete(this.index);
      }

      public void onError(Throwable var1) {
         this.parent.innerError(this.index, var1);
      }

      public void onNext(T var1) {
         this.parent.innerNext(this.index, var1);
      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this, var1);
      }
   }

   static final class LatestCoordinator<T, R> extends AtomicInteger implements Disposable {
      private static final long serialVersionUID = 8567835998786448817L;
      int active;
      volatile boolean cancelled;
      final Function<? super Object[], ? extends R> combiner;
      int complete;
      final boolean delayError;
      volatile boolean done;
      final Observer<? super R> downstream;
      final AtomicThrowable errors = new AtomicThrowable();
      Object[] latest;
      final CombinerObserver<T, R>[] observers;
      final SpscLinkedArrayQueue<Object[]> queue;

      LatestCoordinator(Observer<? super R> var1, Function<? super Object[], ? extends R> var2, int var3, int var4, boolean var5) {
         this.downstream = var1;
         this.combiner = var2;
         this.delayError = var5;
         this.latest = new Object[var3];
         CombinerObserver[] var7 = new CombinerObserver[var3];

         for(int var6 = 0; var6 < var3; ++var6) {
            var7[var6] = new CombinerObserver(this, var6);
         }

         this.observers = var7;
         this.queue = new SpscLinkedArrayQueue(var4);
      }

      void cancelSources() {
         CombinerObserver[] var3 = this.observers;
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].dispose();
         }

      }

      void clear(SpscLinkedArrayQueue<?> param1) {
         // $FF: Couldn't be decompiled
      }

      public void dispose() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.cancelSources();
            if (this.getAndIncrement() == 0) {
               this.clear(this.queue);
            }
         }

      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            SpscLinkedArrayQueue var6 = this.queue;
            Observer var5 = this.downstream;
            boolean var3 = this.delayError;
            int var1 = 1;

            while(!this.cancelled) {
               if (!var3 && this.errors.get() != null) {
                  this.cancelSources();
                  this.clear(var6);
                  var5.onError(this.errors.terminate());
                  return;
               }

               boolean var4 = this.done;
               Object[] var7 = (Object[])var6.poll();
               boolean var2;
               if (var7 == null) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var4 && var2) {
                  this.clear(var6);
                  Throwable var11 = this.errors.terminate();
                  if (var11 == null) {
                     var5.onComplete();
                  } else {
                     var5.onError(var11);
                  }

                  return;
               }

               if (var2) {
                  int var10 = this.addAndGet(-var1);
                  var1 = var10;
                  if (var10 == 0) {
                     return;
                  }
               } else {
                  Object var12;
                  try {
                     var12 = ObjectHelper.requireNonNull(this.combiner.apply(var7), "The combiner returned a null value");
                  } catch (Throwable var9) {
                     Exceptions.throwIfFatal(var9);
                     this.errors.addThrowable(var9);
                     this.cancelSources();
                     this.clear(var6);
                     var5.onError(this.errors.terminate());
                     return;
                  }

                  var5.onNext(var12);
               }
            }

            this.clear(var6);
         }
      }

      void innerComplete(int var1) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label403: {
            Object[] var3;
            try {
               var3 = this.latest;
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label403;
            }

            if (var3 == null) {
               label387:
               try {
                  return;
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label387;
               }
            } else {
               label407: {
                  boolean var46;
                  if (var3[var1] == null) {
                     var46 = true;
                  } else {
                     var46 = false;
                  }

                  label397: {
                     if (!var46) {
                        try {
                           int var2 = this.complete + 1;
                           this.complete = var2;
                           if (var2 != var3.length) {
                              break label397;
                           }
                        } catch (Throwable var44) {
                           var10000 = var44;
                           var10001 = false;
                           break label407;
                        }
                     }

                     try {
                        this.done = true;
                     } catch (Throwable var43) {
                        var10000 = var43;
                        var10001 = false;
                        break label407;
                     }
                  }

                  try {
                     ;
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label407;
                  }

                  if (var46) {
                     this.cancelSources();
                  }

                  this.drain();
                  return;
               }
            }
         }

         while(true) {
            Throwable var47 = var10000;

            try {
               throw var47;
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               continue;
            }
         }
      }

      void innerError(int var1, Throwable var2) {
         if (!this.errors.addThrowable(var2)) {
            RxJavaPlugins.onError(var2);
         } else {
            boolean var4 = this.delayError;
            boolean var3 = true;
            if (var4) {
               label508: {
                  synchronized(this){}

                  Throwable var10000;
                  boolean var10001;
                  label497: {
                     Object[] var48;
                     try {
                        var48 = this.latest;
                     } catch (Throwable var46) {
                        var10000 = var46;
                        var10001 = false;
                        break label497;
                     }

                     if (var48 == null) {
                        label475:
                        try {
                           return;
                        } catch (Throwable var42) {
                           var10000 = var42;
                           var10001 = false;
                           break label475;
                        }
                     } else {
                        label506: {
                           boolean var47;
                           if (var48[var1] == null) {
                              var47 = true;
                           } else {
                              var47 = false;
                           }

                           label491: {
                              if (!var47) {
                                 try {
                                    int var49 = this.complete + 1;
                                    this.complete = var49;
                                    if (var49 != var48.length) {
                                       break label491;
                                    }
                                 } catch (Throwable var45) {
                                    var10000 = var45;
                                    var10001 = false;
                                    break label506;
                                 }
                              }

                              try {
                                 this.done = true;
                              } catch (Throwable var44) {
                                 var10000 = var44;
                                 var10001 = false;
                                 break label506;
                              }
                           }

                           try {
                              ;
                           } catch (Throwable var43) {
                              var10000 = var43;
                              var10001 = false;
                              break label506;
                           }

                           var3 = var47;
                           break label508;
                        }
                     }
                  }

                  while(true) {
                     var2 = var10000;

                     try {
                        throw var2;
                     } catch (Throwable var41) {
                        var10000 = var41;
                        var10001 = false;
                        continue;
                     }
                  }
               }
            }

            if (var3) {
               this.cancelSources();
            }

            this.drain();
         }

      }

      void innerNext(int var1, T var2) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label581: {
            Object[] var6;
            try {
               var6 = this.latest;
            } catch (Throwable var62) {
               var10000 = var62;
               var10001 = false;
               break label581;
            }

            if (var6 == null) {
               label554:
               try {
                  return;
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label554;
               }
            } else {
               label585: {
                  Object var5 = var6[var1];

                  int var4;
                  try {
                     var4 = this.active;
                  } catch (Throwable var61) {
                     var10000 = var61;
                     var10001 = false;
                     break label585;
                  }

                  int var3 = var4;
                  if (var5 == null) {
                     var3 = var4 + 1;

                     try {
                        this.active = var3;
                     } catch (Throwable var60) {
                        var10000 = var60;
                        var10001 = false;
                        break label585;
                     }
                  }

                  var6[var1] = var2;

                  boolean var63;
                  label566: {
                     label565: {
                        try {
                           if (var3 == var6.length) {
                              this.queue.offer(var6.clone());
                              break label565;
                           }
                        } catch (Throwable var59) {
                           var10000 = var59;
                           var10001 = false;
                           break label585;
                        }

                        var63 = false;
                        break label566;
                     }

                     var63 = true;
                  }

                  try {
                     ;
                  } catch (Throwable var58) {
                     var10000 = var58;
                     var10001 = false;
                     break label585;
                  }

                  if (var63) {
                     this.drain();
                  }

                  return;
               }
            }
         }

         while(true) {
            Throwable var64 = var10000;

            try {
               throw var64;
            } catch (Throwable var56) {
               var10000 = var56;
               var10001 = false;
               continue;
            }
         }
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      public void subscribe(ObservableSource<? extends T>[] var1) {
         CombinerObserver[] var4 = this.observers;
         int var3 = var4.length;
         this.downstream.onSubscribe(this);

         for(int var2 = 0; var2 < var3 && !this.done && !this.cancelled; ++var2) {
            var1[var2].subscribe(var4[var2]);
         }

      }
   }
}
