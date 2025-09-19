package io.reactivex.subscribers;

import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.BaseTestConsumer;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public class TestSubscriber<T> extends BaseTestConsumer<T, TestSubscriber<T>> implements FlowableSubscriber<T>, Subscription, Disposable {
   private volatile boolean cancelled;
   private final Subscriber<? super T> downstream;
   private final AtomicLong missedRequested;
   private QueueSubscription<T> qs;
   private final AtomicReference<Subscription> upstream;

   public TestSubscriber() {
      this(TestSubscriber.EmptySubscriber.INSTANCE, Long.MAX_VALUE);
   }

   public TestSubscriber(long var1) {
      this(TestSubscriber.EmptySubscriber.INSTANCE, var1);
   }

   public TestSubscriber(Subscriber<? super T> var1) {
      this(var1, Long.MAX_VALUE);
   }

   public TestSubscriber(Subscriber<? super T> var1, long var2) {
      if (var2 >= 0L) {
         this.downstream = var1;
         this.upstream = new AtomicReference();
         this.missedRequested = new AtomicLong(var2);
      } else {
         throw new IllegalArgumentException("Negative initial request not allowed");
      }
   }

   public static <T> TestSubscriber<T> create() {
      return new TestSubscriber();
   }

   public static <T> TestSubscriber<T> create(long var0) {
      return new TestSubscriber(var0);
   }

   public static <T> TestSubscriber<T> create(Subscriber<? super T> var0) {
      return new TestSubscriber(var0);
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

   final TestSubscriber<T> assertFuseable() {
      if (this.qs != null) {
         return this;
      } else {
         throw new AssertionError("Upstream is not fuseable.");
      }
   }

   final TestSubscriber<T> assertFusionMode(int var1) {
      int var2 = this.establishedFusionMode;
      if (var2 != var1) {
         if (this.qs != null) {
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

   final TestSubscriber<T> assertNotFuseable() {
      if (this.qs == null) {
         return this;
      } else {
         throw new AssertionError("Upstream is fuseable.");
      }
   }

   public final TestSubscriber<T> assertNotSubscribed() {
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

   public final TestSubscriber<T> assertOf(Consumer<? super TestSubscriber<T>> var1) {
      try {
         var1.accept(this);
         return this;
      } catch (Throwable var3) {
         throw ExceptionHelper.wrapOrThrow(var3);
      }
   }

   public final TestSubscriber<T> assertSubscribed() {
      if (this.upstream.get() != null) {
         return this;
      } else {
         throw this.fail("Not subscribed!");
      }
   }

   public final void cancel() {
      if (!this.cancelled) {
         this.cancelled = true;
         SubscriptionHelper.cancel(this.upstream);
      }

   }

   public final void dispose() {
      this.cancel();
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
      return this.cancelled;
   }

   public final boolean isDisposed() {
      return this.cancelled;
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
            this.errors.add(new NullPointerException("onSubscribe not called in proper order"));
         }
      }

      label127: {
         Throwable var10000;
         label132: {
            boolean var10001;
            try {
               this.lastThread = Thread.currentThread();
               this.errors.add(var1);
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label132;
            }

            if (var1 == null) {
               try {
                  List var2 = this.errors;
                  IllegalStateException var3 = new IllegalStateException("onError received a null Throwable");
                  var2.add(var3);
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label132;
               }
            }

            label119:
            try {
               this.downstream.onError(var1);
               break label127;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label119;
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
                  var1 = this.qs.poll();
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
            this.qs.cancel();
            break;
         }

      }
   }

   protected void onStart() {
   }

   public void onSubscribe(Subscription var1) {
      this.lastThread = Thread.currentThread();
      if (var1 == null) {
         this.errors.add(new NullPointerException("onSubscribe received a null Subscription"));
      } else if (!this.upstream.compareAndSet((Object)null, var1)) {
         var1.cancel();
         if (this.upstream.get() != SubscriptionHelper.CANCELLED) {
            List var6 = this.errors;
            StringBuilder var21 = new StringBuilder();
            var21.append("onSubscribe received multiple subscriptions: ");
            var21.append(var1);
            var6.add(new IllegalStateException(var21.toString()));
         }

      } else {
         if (this.initialFusionMode != 0 && var1 instanceof QueueSubscription) {
            QueueSubscription var5 = (QueueSubscription)var1;
            this.qs = var5;
            int var2 = var5.requestFusion(this.initialFusionMode);
            this.establishedFusionMode = var2;
            if (var2 == 1) {
               this.checkSubscriptionOnce = true;
               this.lastThread = Thread.currentThread();

               Throwable var10000;
               while(true) {
                  boolean var10001;
                  Object var19;
                  try {
                     var19 = this.qs.poll();
                  } catch (Throwable var18) {
                     var10000 = var18;
                     var10001 = false;
                     break;
                  }

                  if (var19 != null) {
                     try {
                        this.values.add(var19);
                     } catch (Throwable var16) {
                        var10000 = var16;
                        var10001 = false;
                        break;
                     }
                  } else {
                     try {
                        ++this.completions;
                        return;
                     } catch (Throwable var17) {
                        var10000 = var17;
                        var10001 = false;
                        break;
                     }
                  }
               }

               Throwable var20 = var10000;
               this.errors.add(var20);
               return;
            }
         }

         this.downstream.onSubscribe(var1);
         long var3 = this.missedRequested.getAndSet(0L);
         if (var3 != 0L) {
            var1.request(var3);
         }

         this.onStart();
      }
   }

   public final void request(long var1) {
      SubscriptionHelper.deferredRequest(this.upstream, this.missedRequested, var1);
   }

   public final TestSubscriber<T> requestMore(long var1) {
      this.request(var1);
      return this;
   }

   final TestSubscriber<T> setInitialFusionMode(int var1) {
      this.initialFusionMode = var1;
      return this;
   }

   static enum EmptySubscriber implements FlowableSubscriber<Object> {
      private static final EmptySubscriber[] $VALUES;
      INSTANCE;

      static {
         EmptySubscriber var0 = new EmptySubscriber("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new EmptySubscriber[]{var0};
      }

      public void onComplete() {
      }

      public void onError(Throwable var1) {
      }

      public void onNext(Object var1) {
      }

      public void onSubscribe(Subscription var1) {
      }
   }
}
