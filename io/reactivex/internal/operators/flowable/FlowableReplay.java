package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;
import io.reactivex.internal.subscribers.SubscriberResourceWrapper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableReplay<T> extends ConnectableFlowable<T> implements HasUpstreamPublisher<T>, ResettableConnectable {
   static final Callable DEFAULT_UNBOUNDED_FACTORY = new DefaultUnboundedFactory();
   final Callable<? extends ReplayBuffer<T>> bufferFactory;
   final AtomicReference<ReplaySubscriber<T>> current;
   final Publisher<T> onSubscribe;
   final Flowable<T> source;

   private FlowableReplay(Publisher<T> var1, Flowable<T> var2, AtomicReference<ReplaySubscriber<T>> var3, Callable<? extends ReplayBuffer<T>> var4) {
      this.onSubscribe = var1;
      this.source = var2;
      this.current = var3;
      this.bufferFactory = var4;
   }

   public static <T> ConnectableFlowable<T> create(Flowable<T> var0, int var1) {
      return var1 == Integer.MAX_VALUE ? createFrom(var0) : create(var0, new ReplayBufferTask(var1));
   }

   public static <T> ConnectableFlowable<T> create(Flowable<T> var0, long var1, TimeUnit var3, Scheduler var4) {
      return create(var0, var1, var3, var4, Integer.MAX_VALUE);
   }

   public static <T> ConnectableFlowable<T> create(Flowable<T> var0, long var1, TimeUnit var3, Scheduler var4, int var5) {
      return create(var0, new ScheduledReplayBufferTask(var5, var1, var3, var4));
   }

   static <T> ConnectableFlowable<T> create(Flowable<T> var0, Callable<? extends ReplayBuffer<T>> var1) {
      AtomicReference var2 = new AtomicReference();
      return RxJavaPlugins.onAssembly((ConnectableFlowable)(new FlowableReplay(new ReplayPublisher(var2, var1), var0, var2, var1)));
   }

   public static <T> ConnectableFlowable<T> createFrom(Flowable<? extends T> var0) {
      return create(var0, DEFAULT_UNBOUNDED_FACTORY);
   }

   public static <U, R> Flowable<R> multicastSelector(Callable<? extends ConnectableFlowable<U>> var0, Function<? super Flowable<U>, ? extends Publisher<R>> var1) {
      return new MulticastFlowable(var0, var1);
   }

   public static <T> ConnectableFlowable<T> observeOn(ConnectableFlowable<T> var0, Scheduler var1) {
      return RxJavaPlugins.onAssembly((ConnectableFlowable)(new ConnectableFlowableReplay(var0, var0.observeOn(var1))));
   }

   public void connect(Consumer<? super Disposable> var1) {
      ReplaySubscriber var3;
      ReplaySubscriber var4;
      do {
         var4 = (ReplaySubscriber)this.current.get();
         if (var4 != null) {
            var3 = var4;
            if (!var4.isDisposed()) {
               break;
            }
         }

         ReplayBuffer var11;
         try {
            var11 = (ReplayBuffer)this.bufferFactory.call();
         } catch (Throwable var9) {
            Exceptions.throwIfFatal(var9);
            throw ExceptionHelper.wrapOrThrow(var9);
         }

         var3 = new ReplaySubscriber(var11);
      } while(!this.current.compareAndSet(var4, var3));

      boolean var2;
      if (!var3.shouldConnect.get() && var3.shouldConnect.compareAndSet(false, true)) {
         var2 = true;
      } else {
         var2 = false;
      }

      try {
         var1.accept(var3);
      } catch (Throwable var10) {
         if (var2) {
            var3.shouldConnect.compareAndSet(true, false);
         }

         Exceptions.throwIfFatal(var10);
         throw ExceptionHelper.wrapOrThrow(var10);
      }

      if (var2) {
         this.source.subscribe((FlowableSubscriber)var3);
      }

   }

   public void resetIf(Disposable var1) {
      this.current.compareAndSet((ReplaySubscriber)var1, (Object)null);
   }

   public Publisher<T> source() {
      return this.source;
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      this.onSubscribe.subscribe(var1);
   }

   static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements ReplayBuffer<T> {
      private static final long serialVersionUID = 2346567790059478686L;
      long index;
      int size;
      Node tail;

      BoundedReplayBuffer() {
         Node var1 = new Node((Object)null, 0L);
         this.tail = var1;
         this.set(var1);
      }

      final void addLast(Node var1) {
         this.tail.set(var1);
         this.tail = var1;
         ++this.size;
      }

      final void collect(Collection<? super T> var1) {
         Node var2 = this.getHead();

         while(true) {
            var2 = (Node)var2.get();
            if (var2 == null) {
               break;
            }

            Object var3 = this.leaveTransform(var2.value);
            if (NotificationLite.isComplete(var3) || NotificationLite.isError(var3)) {
               break;
            }

            var1.add(NotificationLite.getValue(var3));
         }

      }

      public final void complete() {
         Object var3 = this.enterTransform(NotificationLite.complete());
         long var1 = this.index + 1L;
         this.index = var1;
         this.addLast(new Node(var3, var1));
         this.truncateFinal();
      }

      Object enterTransform(Object var1) {
         return var1;
      }

      public final void error(Throwable var1) {
         Object var4 = this.enterTransform(NotificationLite.error(var1));
         long var2 = this.index + 1L;
         this.index = var2;
         this.addLast(new Node(var4, var2));
         this.truncateFinal();
      }

      Node getHead() {
         return (Node)this.get();
      }

      boolean hasCompleted() {
         boolean var1;
         if (this.tail.value != null && NotificationLite.isComplete(this.leaveTransform(this.tail.value))) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      boolean hasError() {
         boolean var1;
         if (this.tail.value != null && NotificationLite.isError(this.leaveTransform(this.tail.value))) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      Object leaveTransform(Object var1) {
         return var1;
      }

      public final void next(T var1) {
         var1 = this.enterTransform(NotificationLite.next(var1));
         long var2 = this.index + 1L;
         this.index = var2;
         this.addLast(new Node(var1, var2));
         this.truncate();
      }

      final void removeFirst() {
         Node var1 = (Node)((Node)this.get()).get();
         if (var1 != null) {
            --this.size;
            this.setFirst(var1);
         } else {
            throw new IllegalStateException("Empty list!");
         }
      }

      final void removeSome(int var1) {
         Node var2;
         for(var2 = (Node)this.get(); var1 > 0; --this.size) {
            var2 = (Node)var2.get();
            --var1;
         }

         this.setFirst(var2);
         var2 = (Node)this.get();
         if (var2.get() == null) {
            this.tail = var2;
         }

      }

      public final void replay(InnerSubscription<T> var1) {
         synchronized(var1){}

         Throwable var7;
         Throwable var10000;
         boolean var10001;
         label935: {
            try {
               if (var1.emitting) {
                  var1.missed = true;
                  return;
               }
            } catch (Throwable var64) {
               var10000 = var64;
               var10001 = false;
               break label935;
            }

            try {
               var1.emitting = true;
            } catch (Throwable var63) {
               var10000 = var63;
               var10001 = false;
               break label935;
            }

            while(!var1.isDisposed()) {
               long var3 = var1.get();
               boolean var2;
               if (var3 == Long.MAX_VALUE) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               Node var8 = (Node)var1.index();
               Node var65 = var8;
               if (var8 == null) {
                  var65 = this.getHead();
                  var1.index = var65;
                  BackpressureHelper.add(var1.totalRequested, var65.index);
               }

               long var5 = 0L;

               while(true) {
                  if (var3 != 0L) {
                     var8 = (Node)var65.get();
                     if (var8 != null) {
                        Object var66 = this.leaveTransform(var8.value);

                        try {
                           if (NotificationLite.accept(var66, var1.child)) {
                              var1.index = null;
                              return;
                           }
                        } catch (Throwable var62) {
                           Exceptions.throwIfFatal(var62);
                           var1.index = null;
                           var1.dispose();
                           if (!NotificationLite.isError(var66) && !NotificationLite.isComplete(var66)) {
                              var1.child.onError(var62);
                           }

                           return;
                        }

                        ++var5;
                        --var3;
                        if (var1.isDisposed()) {
                           var1.index = null;
                           return;
                        }

                        var65 = var8;
                        continue;
                     }
                  }

                  if (var5 != 0L) {
                     var1.index = var65;
                     if (!var2) {
                        var1.produced(var5);
                     }
                  }

                  synchronized(var1){}

                  label897: {
                     try {
                        if (!var1.missed) {
                           var1.emitting = false;
                           return;
                        }
                     } catch (Throwable var61) {
                        var10000 = var61;
                        var10001 = false;
                        break label897;
                     }

                     label891:
                     try {
                        var1.missed = false;
                        break;
                     } catch (Throwable var60) {
                        var10000 = var60;
                        var10001 = false;
                        break label891;
                     }
                  }

                  while(true) {
                     var7 = var10000;

                     try {
                        throw var7;
                     } catch (Throwable var58) {
                        var10000 = var58;
                        var10001 = false;
                        continue;
                     }
                  }
               }
            }

            var1.index = null;
            return;
         }

         while(true) {
            var7 = var10000;

            try {
               throw var7;
            } catch (Throwable var59) {
               var10000 = var59;
               var10001 = false;
               continue;
            }
         }
      }

      final void setFirst(Node var1) {
         this.set(var1);
      }

      final void trimHead() {
         Node var1 = (Node)this.get();
         if (var1.value != null) {
            Node var2 = new Node((Object)null, 0L);
            var2.lazySet(var1.get());
            this.set(var2);
         }

      }

      void truncate() {
      }

      void truncateFinal() {
         this.trimHead();
      }
   }

   static final class ConnectableFlowableReplay<T> extends ConnectableFlowable<T> {
      private final ConnectableFlowable<T> cf;
      private final Flowable<T> flowable;

      ConnectableFlowableReplay(ConnectableFlowable<T> var1, Flowable<T> var2) {
         this.cf = var1;
         this.flowable = var2;
      }

      public void connect(Consumer<? super Disposable> var1) {
         this.cf.connect(var1);
      }

      protected void subscribeActual(Subscriber<? super T> var1) {
         this.flowable.subscribe(var1);
      }
   }

   static final class DefaultUnboundedFactory implements Callable<Object> {
      public Object call() {
         return new UnboundedReplayBuffer(16);
      }
   }

   static final class InnerSubscription<T> extends AtomicLong implements Subscription, Disposable {
      static final long CANCELLED = Long.MIN_VALUE;
      private static final long serialVersionUID = -4453897557930727610L;
      final Subscriber<? super T> child;
      boolean emitting;
      Object index;
      boolean missed;
      final ReplaySubscriber<T> parent;
      final AtomicLong totalRequested;

      InnerSubscription(ReplaySubscriber<T> var1, Subscriber<? super T> var2) {
         this.parent = var1;
         this.child = var2;
         this.totalRequested = new AtomicLong();
      }

      public void cancel() {
         this.dispose();
      }

      public void dispose() {
         if (this.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.parent.remove(this);
            this.parent.manageRequests();
            this.index = null;
         }

      }

      <U> U index() {
         return this.index;
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.get() == Long.MIN_VALUE) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public long produced(long var1) {
         return BackpressureHelper.producedCancel(this, var1);
      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1) && BackpressureHelper.addCancel(this, var1) != Long.MIN_VALUE) {
            BackpressureHelper.add(this.totalRequested, var1);
            this.parent.manageRequests();
            this.parent.buffer.replay(this);
         }

      }
   }

   static final class MulticastFlowable<R, U> extends Flowable<R> {
      private final Callable<? extends ConnectableFlowable<U>> connectableFactory;
      private final Function<? super Flowable<U>, ? extends Publisher<R>> selector;

      MulticastFlowable(Callable<? extends ConnectableFlowable<U>> var1, Function<? super Flowable<U>, ? extends Publisher<R>> var2) {
         this.connectableFactory = var1;
         this.selector = var2;
      }

      protected void subscribeActual(Subscriber<? super R> var1) {
         ConnectableFlowable var2;
         try {
            var2 = (ConnectableFlowable)ObjectHelper.requireNonNull(this.connectableFactory.call(), "The connectableFactory returned null");
         } catch (Throwable var9) {
            Exceptions.throwIfFatal(var9);
            EmptySubscription.error(var9, var1);
            return;
         }

         Publisher var3;
         try {
            var3 = (Publisher)ObjectHelper.requireNonNull(this.selector.apply(var2), "The selector returned a null Publisher");
         } catch (Throwable var8) {
            Exceptions.throwIfFatal(var8);
            EmptySubscription.error(var8, var1);
            return;
         }

         SubscriberResourceWrapper var10 = new SubscriberResourceWrapper(var1);
         var3.subscribe(var10);
         var2.connect(new DisposableConsumer(this, var10));
      }

      final class DisposableConsumer implements Consumer<Disposable> {
         private final SubscriberResourceWrapper<R> srw;
         final MulticastFlowable this$0;

         DisposableConsumer(MulticastFlowable var1, SubscriberResourceWrapper var2) {
            this.this$0 = var1;
            this.srw = var2;
         }

         public void accept(Disposable var1) {
            this.srw.setResource(var1);
         }
      }
   }

   static final class Node extends AtomicReference<Node> {
      private static final long serialVersionUID = 245354315435971818L;
      final long index;
      final Object value;

      Node(Object var1, long var2) {
         this.value = var1;
         this.index = var2;
      }
   }

   interface ReplayBuffer<T> {
      void complete();

      void error(Throwable var1);

      void next(T var1);

      void replay(InnerSubscription<T> var1);
   }

   static final class ReplayBufferTask<T> implements Callable<ReplayBuffer<T>> {
      private final int bufferSize;

      ReplayBufferTask(int var1) {
         this.bufferSize = var1;
      }

      public ReplayBuffer<T> call() {
         return new SizeBoundReplayBuffer(this.bufferSize);
      }
   }

   static final class ReplayPublisher<T> implements Publisher<T> {
      private final Callable<? extends ReplayBuffer<T>> bufferFactory;
      private final AtomicReference<ReplaySubscriber<T>> curr;

      ReplayPublisher(AtomicReference<ReplaySubscriber<T>> var1, Callable<? extends ReplayBuffer<T>> var2) {
         this.curr = var1;
         this.bufferFactory = var2;
      }

      public void subscribe(Subscriber<? super T> var1) {
         while(true) {
            ReplaySubscriber var3 = (ReplaySubscriber)this.curr.get();
            ReplaySubscriber var2 = var3;
            if (var3 == null) {
               ReplayBuffer var6;
               try {
                  var6 = (ReplayBuffer)this.bufferFactory.call();
               } catch (Throwable var5) {
                  Exceptions.throwIfFatal(var5);
                  EmptySubscription.error(var5, var1);
                  return;
               }

               var2 = new ReplaySubscriber(var6);
               if (!this.curr.compareAndSet((Object)null, var2)) {
                  continue;
               }
            }

            InnerSubscription var7 = new InnerSubscription(var2, var1);
            var1.onSubscribe(var7);
            var2.add(var7);
            if (var7.isDisposed()) {
               var2.remove(var7);
               return;
            }

            var2.manageRequests();
            var2.buffer.replay(var7);
            return;
         }
      }
   }

   static final class ReplaySubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T>, Disposable {
      static final InnerSubscription[] EMPTY = new InnerSubscription[0];
      static final InnerSubscription[] TERMINATED = new InnerSubscription[0];
      private static final long serialVersionUID = 7224554242710036740L;
      final ReplayBuffer<T> buffer;
      boolean done;
      final AtomicInteger management;
      long maxChildRequested;
      long maxUpstreamRequested;
      final AtomicBoolean shouldConnect;
      final AtomicReference<InnerSubscription<T>[]> subscribers;

      ReplaySubscriber(ReplayBuffer<T> var1) {
         this.buffer = var1;
         this.management = new AtomicInteger();
         this.subscribers = new AtomicReference(EMPTY);
         this.shouldConnect = new AtomicBoolean();
      }

      boolean add(InnerSubscription<T> var1) {
         Objects.requireNonNull(var1);

         InnerSubscription[] var3;
         InnerSubscription[] var4;
         do {
            var4 = (InnerSubscription[])this.subscribers.get();
            if (var4 == TERMINATED) {
               return false;
            }

            int var2 = var4.length;
            var3 = new InnerSubscription[var2 + 1];
            System.arraycopy(var4, 0, var3, 0, var2);
            var3[var2] = var1;
         } while(!this.subscribers.compareAndSet(var4, var3));

         return true;
      }

      public void dispose() {
         this.subscribers.set(TERMINATED);
         SubscriptionHelper.cancel(this);
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.subscribers.get() == TERMINATED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void manageRequests() {
         if (this.management.getAndIncrement() == 0) {
            int var1 = 1;

            int var2;
            do {
               if (this.isDisposed()) {
                  return;
               }

               InnerSubscription[] var10 = (InnerSubscription[])this.subscribers.get();
               long var6 = this.maxChildRequested;
               int var3 = var10.length;
               var2 = 0;

               long var4;
               for(var4 = var6; var2 < var3; ++var2) {
                  var4 = Math.max(var4, var10[var2].totalRequested.get());
               }

               long var8 = this.maxUpstreamRequested;
               Subscription var11 = (Subscription)this.get();
               var6 = var4 - var6;
               if (var6 != 0L) {
                  this.maxChildRequested = var4;
                  if (var11 != null) {
                     if (var8 != 0L) {
                        this.maxUpstreamRequested = 0L;
                        var11.request(var8 + var6);
                     } else {
                        var11.request(var6);
                     }
                  } else {
                     var6 += var8;
                     var4 = var6;
                     if (var6 < 0L) {
                        var4 = Long.MAX_VALUE;
                     }

                     this.maxUpstreamRequested = var4;
                  }
               } else if (var8 != 0L && var11 != null) {
                  this.maxUpstreamRequested = 0L;
                  var11.request(var8);
               }

               var2 = this.management.addAndGet(-var1);
               var1 = var2;
            } while(var2 != 0);

         }
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            this.buffer.complete();
            InnerSubscription[] var4 = (InnerSubscription[])this.subscribers.getAndSet(TERMINATED);
            int var2 = var4.length;

            for(int var1 = 0; var1 < var2; ++var1) {
               InnerSubscription var3 = var4[var1];
               this.buffer.replay(var3);
            }
         }

      }

      public void onError(Throwable var1) {
         if (!this.done) {
            this.done = true;
            this.buffer.error(var1);
            InnerSubscription[] var5 = (InnerSubscription[])this.subscribers.getAndSet(TERMINATED);
            int var3 = var5.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               InnerSubscription var4 = var5[var2];
               this.buffer.replay(var4);
            }
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         if (!this.done) {
            this.buffer.next(var1);
            InnerSubscription[] var5 = (InnerSubscription[])this.subscribers.get();
            int var3 = var5.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               InnerSubscription var4 = var5[var2];
               this.buffer.replay(var4);
            }
         }

      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.setOnce(this, var1)) {
            this.manageRequests();
            InnerSubscription[] var5 = (InnerSubscription[])this.subscribers.get();
            int var3 = var5.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               InnerSubscription var4 = var5[var2];
               this.buffer.replay(var4);
            }
         }

      }

      void remove(InnerSubscription<T> var1) {
         InnerSubscription[] var6;
         InnerSubscription[] var7;
         do {
            var7 = (InnerSubscription[])this.subscribers.get();
            int var5 = var7.length;
            if (var5 == 0) {
               return;
            }

            byte var4 = -1;
            int var2 = 0;

            int var3;
            while(true) {
               var3 = var4;
               if (var2 >= var5) {
                  break;
               }

               if (var7[var2].equals(var1)) {
                  var3 = var2;
                  break;
               }

               ++var2;
            }

            if (var3 < 0) {
               return;
            }

            if (var5 == 1) {
               var6 = EMPTY;
            } else {
               var6 = new InnerSubscription[var5 - 1];
               System.arraycopy(var7, 0, var6, 0, var3);
               System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
            }
         } while(!this.subscribers.compareAndSet(var7, var6));

      }
   }

   static final class ScheduledReplayBufferTask<T> implements Callable<ReplayBuffer<T>> {
      private final int bufferSize;
      private final long maxAge;
      private final Scheduler scheduler;
      private final TimeUnit unit;

      ScheduledReplayBufferTask(int var1, long var2, TimeUnit var4, Scheduler var5) {
         this.bufferSize = var1;
         this.maxAge = var2;
         this.unit = var4;
         this.scheduler = var5;
      }

      public ReplayBuffer<T> call() {
         return new SizeAndTimeBoundReplayBuffer(this.bufferSize, this.maxAge, this.unit, this.scheduler);
      }
   }

   static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
      private static final long serialVersionUID = 3457957419649567404L;
      final int limit;
      final long maxAge;
      final Scheduler scheduler;
      final TimeUnit unit;

      SizeAndTimeBoundReplayBuffer(int var1, long var2, TimeUnit var4, Scheduler var5) {
         this.scheduler = var5;
         this.limit = var1;
         this.maxAge = var2;
         this.unit = var4;
      }

      Object enterTransform(Object var1) {
         return new Timed(var1, this.scheduler.now(this.unit), this.unit);
      }

      Node getHead() {
         long var3 = this.scheduler.now(this.unit);
         long var1 = this.maxAge;
         Node var6 = (Node)this.get();

         Node var8;
         for(Node var5 = (Node)var6.get(); var5 != null; var5 = var8) {
            Timed var7 = (Timed)var5.value;
            if (NotificationLite.isComplete(var7.value()) || NotificationLite.isError(var7.value()) || var7.time() > var3 - var1) {
               break;
            }

            var8 = (Node)var5.get();
            var6 = var5;
         }

         return var6;
      }

      Object leaveTransform(Object var1) {
         return ((Timed)var1).value();
      }

      void truncate() {
         long var4 = this.scheduler.now(this.unit);
         long var2 = this.maxAge;
         Node var7 = (Node)this.get();
         Node var6 = (Node)var7.get();
         int var1 = 0;

         while(var6 != null) {
            Node var8;
            if (this.size > this.limit && this.size > 1) {
               ++var1;
               --this.size;
               var8 = (Node)var6.get();
               var7 = var6;
               var6 = var8;
            } else {
               if (((Timed)var6.value).time() > var4 - var2) {
                  break;
               }

               ++var1;
               --this.size;
               var8 = (Node)var6.get();
               var7 = var6;
               var6 = var8;
            }
         }

         if (var1 != 0) {
            this.setFirst(var7);
         }

      }

      void truncateFinal() {
         long var4 = this.scheduler.now(this.unit);
         long var2 = this.maxAge;
         Node var7 = (Node)this.get();
         Node var6 = (Node)var7.get();

         int var1;
         Node var8;
         for(var1 = 0; var6 != null && this.size > 1 && ((Timed)var6.value).time() <= var4 - var2; var6 = var8) {
            ++var1;
            --this.size;
            var8 = (Node)var6.get();
            var7 = var6;
         }

         if (var1 != 0) {
            this.setFirst(var7);
         }

      }
   }

   static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
      private static final long serialVersionUID = -5898283885385201806L;
      final int limit;

      SizeBoundReplayBuffer(int var1) {
         this.limit = var1;
      }

      void truncate() {
         if (this.size > this.limit) {
            this.removeFirst();
         }

      }
   }

   static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements ReplayBuffer<T> {
      private static final long serialVersionUID = 7063189396499112664L;
      volatile int size;

      UnboundedReplayBuffer(int var1) {
         super(var1);
      }

      public void complete() {
         this.add(NotificationLite.complete());
         ++this.size;
      }

      public void error(Throwable var1) {
         this.add(NotificationLite.error(var1));
         ++this.size;
      }

      public void next(T var1) {
         this.add(NotificationLite.next(var1));
         ++this.size;
      }

      public void replay(InnerSubscription<T> var1) {
         synchronized(var1){}

         Throwable var11;
         Throwable var10000;
         boolean var10001;
         label935: {
            try {
               if (var1.emitting) {
                  var1.missed = true;
                  return;
               }
            } catch (Throwable var69) {
               var10000 = var69;
               var10001 = false;
               break label935;
            }

            try {
               var1.emitting = true;
            } catch (Throwable var68) {
               var10000 = var68;
               var10001 = false;
               break label935;
            }

            Subscriber var70 = var1.child;

            while(!var1.isDisposed()) {
               int var3 = this.size;
               Integer var12 = (Integer)var1.index();
               int var2;
               if (var12 != null) {
                  var2 = var12;
               } else {
                  var2 = 0;
               }

               long var8 = var1.get();
               long var6 = var8;

               long var4;
               for(var4 = 0L; var6 != 0L && var2 < var3; ++var4) {
                  Object var71 = this.get(var2);

                  boolean var10;
                  try {
                     var10 = NotificationLite.accept(var71, var70);
                  } catch (Throwable var64) {
                     Exceptions.throwIfFatal(var64);
                     var1.dispose();
                     if (!NotificationLite.isError(var71) && !NotificationLite.isComplete(var71)) {
                        var70.onError(var64);
                     }

                     return;
                  }

                  if (var10) {
                     return;
                  }

                  if (var1.isDisposed()) {
                     return;
                  }

                  ++var2;
                  --var6;
               }

               if (var4 != 0L) {
                  var1.index = var2;
                  if (var8 != Long.MAX_VALUE) {
                     var1.produced(var4);
                  }
               }

               synchronized(var1){}

               label910: {
                  try {
                     if (!var1.missed) {
                        var1.emitting = false;
                        return;
                     }
                  } catch (Throwable var67) {
                     var10000 = var67;
                     var10001 = false;
                     break label910;
                  }

                  label904:
                  try {
                     var1.missed = false;
                     continue;
                  } catch (Throwable var66) {
                     var10000 = var66;
                     var10001 = false;
                     break label904;
                  }
               }

               while(true) {
                  var11 = var10000;

                  try {
                     throw var11;
                  } catch (Throwable var65) {
                     var10000 = var65;
                     var10001 = false;
                     continue;
                  }
               }
            }

            return;
         }

         while(true) {
            var11 = var10000;

            try {
               throw var11;
            } catch (Throwable var63) {
               var10000 = var63;
               var10001 = false;
               continue;
            }
         }
      }
   }
}
