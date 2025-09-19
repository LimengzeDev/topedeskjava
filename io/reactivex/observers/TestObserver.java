package io.reactivex.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class TestObserver<T> extends BaseTestConsumer<T, TestObserver<T>> implements Observer<T>, Disposable, MaybeObserver<T>, SingleObserver<T>, CompletableObserver {
   private final Observer<? super T> downstream;
   private QueueDisposable<T> qd;
   private final AtomicReference<Disposable> upstream;

   public TestObserver() {
      this(TestObserver.EmptyObserver.INSTANCE);
   }

   public TestObserver(Observer<? super T> var1) {
      this.upstream = new AtomicReference();
      this.downstream = var1;
   }

   public static <T> TestObserver<T> create() {
      return new TestObserver();
   }

   public static <T> TestObserver<T> create(Observer<? super T> var0) {
      return new TestObserver(var0);
   }

   static String fusionModeToString(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               StringBuilder var1 = new StringBuilder();
               var1.append("Unknown(");
               var1.append(var0);
               var1.append(")");
               return var1.toString();
            } else {
               return "ASYNC";
            }
         } else {
            return "SYNC";
         }
      } else {
         return "NONE";
      }
   }

   final TestObserver<T> assertFuseable() {
      if (this.qd != null) {
         return this;
      } else {
         throw new AssertionError("Upstream is not fuseable.");
      }
   }

   final TestObserver<T> assertFusionMode(int var1) {
      int var2 = this.establishedFusionMode;
      if (var2 != var1) {
         if (this.qd != null) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Fusion mode different. Expected: ");
            var3.append(fusionModeToString(var1));
            var3.append(", actual: ");
            var3.append(fusionModeToString(var2));
            throw new AssertionError(var3.toString());
         } else {
            throw this.fail("Upstream is not fuseable");
         }
      } else {
         return this;
      }
   }

   final TestObserver<T> assertNotFuseable() {
      if (this.qd == null) {
         return this;
      } else {
         throw new AssertionError("Upstream is fuseable.");
      }
   }

   public final TestObserver<T> assertNotSubscribed() {
      if (this.upstream.get() == null) {
         if (this.errors.isEmpty()) {
            return this;
         } else {
            throw this.fail("Not subscribed but errors found");
         }
      } else {
         throw this.fail("Subscribed!");
      }
   }

   public final TestObserver<T> assertOf(Consumer<? super TestObserver<T>> var1) {
      try {
         var1.accept(this);
         return this;
      } catch (Throwable var3) {
         throw ExceptionHelper.wrapOrThrow(var3);
      }
   }

   public final TestObserver<T> assertSubscribed() {
      if (this.upstream.get() != null) {
         return this;
      } else {
         throw this.fail("Not subscribed!");
      }
   }

   public final void cancel() {
      this.dispose();
   }

   public final void dispose() {
      DisposableHelper.dispose(this.upstream);
   }

   public final boolean hasSubscription() {
      boolean var1;
      if (this.upstream.get() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isCancelled() {
      return this.isDisposed();
   }

   public final boolean isDisposed() {
      return DisposableHelper.isDisposed((Disposable)this.upstream.get());
   }

   public void onComplete() {
      if (!this.checkSubscriptionOnce) {
         this.checkSubscriptionOnce = true;
         if (this.upstream.get() == null) {
            this.errors.add(new IllegalStateException("onSubscribe not called in proper order"));
         }
      }

      try {
         this.lastThread = Thread.currentThread();
         ++this.completions;
         this.downstream.onComplete();
      } finally {
         this.done.countDown();
      }

   }

   public void onError(Throwable var1) {
      if (!this.checkSubscriptionOnce) {
         this.checkSubscriptionOnce = true;
         if (this.upstream.get() == null) {
            this.errors.add(new IllegalStateException("onSubscribe not called in proper order"));
         }
      }

      label185: {
         Throwable var10000;
         label190: {
            boolean var10001;
            try {
               this.lastThread = Thread.currentThread();
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label190;
            }

            if (var1 == null) {
               try {
                  List var3 = this.errors;
                  NullPointerException var2 = new NullPointerException("onError received a null Throwable");
                  var3.add(var2);
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label190;
               }
            } else {
               try {
                  this.errors.add(var1);
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label190;
               }
            }

            label175:
            try {
               this.downstream.onError(var1);
               break label185;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label175;
            }
         }

         var1 = var10000;
         this.done.countDown();
         throw var1;
      }

      this.done.countDown();
   }

   public void onNext(T var1) {
      if (!this.checkSubscriptionOnce) {
         this.checkSubscriptionOnce = true;
         if (this.upstream.get() == null) {
            this.errors.add(new IllegalStateException("onSubscribe not called in proper order"));
         }
      }

      this.lastThread = Thread.currentThread();
      if (this.establishedFusionMode != 2) {
         this.values.add(var1);
         if (var1 == null) {
            this.errors.add(new NullPointerException("onNext received a null value"));
         }

         this.downstream.onNext(var1);
      } else {
         while(true) {
            Throwable var10000;
            label123: {
               boolean var10001;
               try {
                  var1 = this.qd.poll();
               } catch (Throwable var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label123;
               }

               if (var1 == null) {
                  break;
               }

               label112:
               try {
                  this.values.add(var1);
                  continue;
               } catch (Throwable var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label112;
               }
            }

            Throwable var8 = var10000;
            this.errors.add(var8);
            this.qd.dispose();
            break;
         }

      }
   }

   public void onSubscribe(Disposable var1) {
      this.lastThread = Thread.currentThread();
      if (var1 == null) {
         this.errors.add(new NullPointerException("onSubscribe received a null Subscription"));
      } else if (!this.upstream.compareAndSet((Object)null, var1)) {
         var1.dispose();
         if (this.upstream.get() != DisposableHelper.DISPOSED) {
            List var19 = this.errors;
            StringBuilder var4 = new StringBuilder();
            var4.append("onSubscribe received multiple subscriptions: ");
            var4.append(var1);
            var19.add(new IllegalStateException(var4.toString()));
         }

      } else {
         if (this.initialFusionMode != 0 && var1 instanceof QueueDisposable) {
            QueueDisposable var3 = (QueueDisposable)var1;
            this.qd = var3;
            int var2 = var3.requestFusion(this.initialFusionMode);
            this.establishedFusionMode = var2;
            if (var2 == 1) {
               this.checkSubscriptionOnce = true;
               this.lastThread = Thread.currentThread();

               Throwable var10000;
               while(true) {
                  Object var17;
                  boolean var10001;
                  try {
                     var17 = this.qd.poll();
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break;
                  }

                  if (var17 != null) {
                     try {
                        this.values.add(var17);
                     } catch (Throwable var14) {
                        var10000 = var14;
                        var10001 = false;
                        break;
                     }
                  } else {
                     try {
                        ++this.completions;
                        this.upstream.lazySet(DisposableHelper.DISPOSED);
                        return;
                     } catch (Throwable var15) {
                        var10000 = var15;
                        var10001 = false;
                        break;
                     }
                  }
               }

               Throwable var18 = var10000;
               this.errors.add(var18);
               return;
            }
         }

         this.downstream.onSubscribe(var1);
      }
   }

   public void onSuccess(T var1) {
      this.onNext(var1);
      this.onComplete();
   }

   final TestObserver<T> setInitialFusionMode(int var1) {
      this.initialFusionMode = var1;
      return this;
   }

   static enum EmptyObserver implements Observer<Object> {
      private static final EmptyObserver[] $VALUES;
      INSTANCE;

      static {
         EmptyObserver var0 = new EmptyObserver("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new EmptyObserver[]{var0};
      }

      public void onComplete() {
      }

      public void onError(Throwable var1) {
      }

      public void onNext(Object var1) {
      }

      public void onSubscribe(Disposable var1) {
      }
   }
}
