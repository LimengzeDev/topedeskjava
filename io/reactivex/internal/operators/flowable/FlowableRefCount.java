package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableRefCount<T> extends Flowable<T> {
   RefConnection connection;
   final int n;
   final Scheduler scheduler;
   final ConnectableFlowable<T> source;
   final long timeout;
   final TimeUnit unit;

   public FlowableRefCount(ConnectableFlowable<T> var1) {
      this(var1, 1, 0L, TimeUnit.NANOSECONDS, (Scheduler)null);
   }

   public FlowableRefCount(ConnectableFlowable<T> var1, int var2, long var3, TimeUnit var5, Scheduler var6) {
      this.source = var1;
      this.n = var2;
      this.timeout = var3;
      this.unit = var5;
      this.scheduler = var6;
   }

   void cancel(RefConnection var1) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label642: {
         RefConnection var4;
         try {
            var4 = this.connection;
         } catch (Throwable var74) {
            var10000 = var74;
            var10001 = false;
            break label642;
         }

         if (var4 != null && var4 == var1) {
            label648: {
               long var2;
               try {
                  var2 = var1.subscriberCount - 1L;
                  var1.subscriberCount = var2;
               } catch (Throwable var73) {
                  var10000 = var73;
                  var10001 = false;
                  break label648;
               }

               if (var2 == 0L) {
                  label647: {
                     try {
                        if (!var1.connected) {
                           break label647;
                        }
                     } catch (Throwable var76) {
                        var10000 = var76;
                        var10001 = false;
                        break label648;
                     }

                     try {
                        if (this.timeout == 0L) {
                           this.timeout(var1);
                           return;
                        }
                     } catch (Throwable var75) {
                        var10000 = var75;
                        var10001 = false;
                        break label648;
                     }

                     SequentialDisposable var78;
                     try {
                        var78 = new SequentialDisposable();
                        var1.timer = var78;
                     } catch (Throwable var70) {
                        var10000 = var70;
                        var10001 = false;
                        break label648;
                     }

                     var78.replace(this.scheduler.scheduleDirect(var1, this.timeout, this.unit));
                     return;
                  }
               }

               label611:
               try {
                  return;
               } catch (Throwable var71) {
                  var10000 = var71;
                  var10001 = false;
                  break label611;
               }
            }
         } else {
            label613:
            try {
               return;
            } catch (Throwable var72) {
               var10000 = var72;
               var10001 = false;
               break label613;
            }
         }
      }

      while(true) {
         Throwable var77 = var10000;

         try {
            throw var77;
         } catch (Throwable var69) {
            var10000 = var69;
            var10001 = false;
            continue;
         }
      }
   }

   void clearTimer(RefConnection var1) {
      if (var1.timer != null) {
         var1.timer.dispose();
         var1.timer = null;
      }

   }

   void reset(RefConnection var1) {
      ConnectableFlowable var2 = this.source;
      if (var2 instanceof Disposable) {
         ((Disposable)var2).dispose();
      } else if (var2 instanceof ResettableConnectable) {
         ((ResettableConnectable)var2).resetIf((Disposable)var1.get());
      }

   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      synchronized(this){}

      boolean var2;
      RefConnection var6;
      label701: {
         Throwable var10000;
         boolean var10001;
         label703: {
            RefConnection var7;
            try {
               var7 = this.connection;
            } catch (Throwable var79) {
               var10000 = var79;
               var10001 = false;
               break label703;
            }

            var6 = var7;
            if (var7 == null) {
               try {
                  var6 = new RefConnection(this);
                  this.connection = var6;
               } catch (Throwable var78) {
                  var10000 = var78;
                  var10001 = false;
                  break label703;
               }
            }

            long var4;
            try {
               var4 = var6.subscriberCount;
            } catch (Throwable var77) {
               var10000 = var77;
               var10001 = false;
               break label703;
            }

            if (var4 == 0L) {
               try {
                  if (var6.timer != null) {
                     var6.timer.dispose();
                  }
               } catch (Throwable var76) {
                  var10000 = var76;
                  var10001 = false;
                  break label703;
               }
            }

            ++var4;

            boolean var3;
            try {
               var6.subscriberCount = var4;
               var3 = var6.connected;
            } catch (Throwable var75) {
               var10000 = var75;
               var10001 = false;
               break label703;
            }

            label676: {
               var2 = true;
               if (!var3) {
                  try {
                     if (var4 == (long)this.n) {
                        var6.connected = true;
                        break label676;
                     }
                  } catch (Throwable var74) {
                     var10000 = var74;
                     var10001 = false;
                     break label703;
                  }
               }

               var2 = false;
            }

            label669:
            try {
               break label701;
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label669;
            }
         }

         while(true) {
            Throwable var80 = var10000;

            try {
               throw var80;
            } catch (Throwable var72) {
               var10000 = var72;
               var10001 = false;
               continue;
            }
         }
      }

      this.source.subscribe(new RefCountSubscriber(var1, this, var6));
      if (var2) {
         this.source.connect(var6);
      }

   }

   void terminated(RefConnection var1) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label721: {
         label725: {
            long var2;
            RefConnection var4;
            label726: {
               try {
                  if (!(this.source instanceof FlowablePublishClassic)) {
                     break label726;
                  }

                  var4 = this.connection;
               } catch (Throwable var94) {
                  var10000 = var94;
                  var10001 = false;
                  break label721;
               }

               if (var4 != null && var4 == var1) {
                  try {
                     this.connection = null;
                     this.clearTimer(var1);
                  } catch (Throwable var93) {
                     var10000 = var93;
                     var10001 = false;
                     break label721;
                  }
               }

               try {
                  var2 = var1.subscriberCount - 1L;
                  var1.subscriberCount = var2;
               } catch (Throwable var92) {
                  var10000 = var92;
                  var10001 = false;
                  break label721;
               }

               if (var2 == 0L) {
                  try {
                     this.reset(var1);
                  } catch (Throwable var91) {
                     var10000 = var91;
                     var10001 = false;
                     break label721;
                  }
               }
               break label725;
            }

            try {
               var4 = this.connection;
            } catch (Throwable var90) {
               var10000 = var90;
               var10001 = false;
               break label721;
            }

            if (var4 != null && var4 == var1) {
               try {
                  this.clearTimer(var1);
                  var2 = var1.subscriberCount - 1L;
                  var1.subscriberCount = var2;
               } catch (Throwable var89) {
                  var10000 = var89;
                  var10001 = false;
                  break label721;
               }

               if (var2 == 0L) {
                  try {
                     this.connection = null;
                     this.reset(var1);
                  } catch (Throwable var88) {
                     var10000 = var88;
                     var10001 = false;
                     break label721;
                  }
               }
            }
         }

         label695:
         try {
            return;
         } catch (Throwable var87) {
            var10000 = var87;
            var10001 = false;
            break label695;
         }
      }

      while(true) {
         Throwable var95 = var10000;

         try {
            throw var95;
         } catch (Throwable var86) {
            var10000 = var86;
            var10001 = false;
            continue;
         }
      }
   }

   void timeout(RefConnection var1) {
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label412: {
         label410: {
            ConnectableFlowable var2;
            Disposable var3;
            try {
               if (var1.subscriberCount != 0L || var1 != this.connection) {
                  break label410;
               }

               this.connection = null;
               var3 = (Disposable)var1.get();
               DisposableHelper.dispose(var1);
               var2 = this.source;
               if (var2 instanceof Disposable) {
                  ((Disposable)var2).dispose();
                  break label410;
               }
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label412;
            }

            try {
               if (!(var2 instanceof ResettableConnectable)) {
                  break label410;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label412;
            }

            if (var3 == null) {
               try {
                  var1.disconnectedEarly = true;
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label412;
               }
            } else {
               try {
                  ((ResettableConnectable)var2).resetIf(var3);
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label412;
               }
            }
         }

         label385:
         try {
            return;
         } catch (Throwable var41) {
            var10000 = var41;
            var10001 = false;
            break label385;
         }
      }

      while(true) {
         Throwable var46 = var10000;

         try {
            throw var46;
         } catch (Throwable var40) {
            var10000 = var40;
            var10001 = false;
            continue;
         }
      }
   }

   static final class RefConnection extends AtomicReference<Disposable> implements Runnable, Consumer<Disposable> {
      private static final long serialVersionUID = -4552101107598366241L;
      boolean connected;
      boolean disconnectedEarly;
      final FlowableRefCount<?> parent;
      long subscriberCount;
      Disposable timer;

      RefConnection(FlowableRefCount<?> var1) {
         this.parent = var1;
      }

      public void accept(Disposable var1) throws Exception {
         DisposableHelper.replace(this, var1);
         FlowableRefCount var2 = this.parent;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (this.disconnectedEarly) {
                  ((ResettableConnectable)this.parent.source).resetIf(var1);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      public void run() {
         this.parent.timeout(this);
      }
   }

   static final class RefCountSubscriber<T> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription {
      private static final long serialVersionUID = -7419642935409022375L;
      final RefConnection connection;
      final Subscriber<? super T> downstream;
      final FlowableRefCount<T> parent;
      Subscription upstream;

      RefCountSubscriber(Subscriber<? super T> var1, FlowableRefCount<T> var2, RefConnection var3) {
         this.downstream = var1;
         this.parent = var2;
         this.connection = var3;
      }

      public void cancel() {
         this.upstream.cancel();
         if (this.compareAndSet(false, true)) {
            this.parent.cancel(this.connection);
         }

      }

      public void onComplete() {
         if (this.compareAndSet(false, true)) {
            this.parent.terminated(this.connection);
            this.downstream.onComplete();
         }

      }

      public void onError(Throwable var1) {
         if (this.compareAndSet(false, true)) {
            this.parent.terminated(this.connection);
            this.downstream.onError(var1);
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         this.downstream.onNext(var1);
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
   }
}
