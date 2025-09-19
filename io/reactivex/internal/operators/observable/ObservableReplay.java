package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableReplay<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>, ResettableConnectable {
   static final BufferSupplier DEFAULT_UNBOUNDED_FACTORY = new UnBoundedFactory();
   final BufferSupplier<T> bufferFactory;
   final AtomicReference<ReplayObserver<T>> current;
   final ObservableSource<T> onSubscribe;
   final ObservableSource<T> source;

   private ObservableReplay(ObservableSource<T> var1, ObservableSource<T> var2, AtomicReference<ReplayObserver<T>> var3, BufferSupplier<T> var4) {
      this.onSubscribe = var1;
      this.source = var2;
      this.current = var3;
      this.bufferFactory = var4;
   }

   public static <T> ConnectableObservable<T> create(ObservableSource<T> var0, int var1) {
      return var1 == Integer.MAX_VALUE ? createFrom(var0) : create(var0, new ReplayBufferSupplier(var1));
   }

   public static <T> ConnectableObservable<T> create(ObservableSource<T> var0, long var1, TimeUnit var3, Scheduler var4) {
      return create(var0, var1, var3, var4, Integer.MAX_VALUE);
   }

   public static <T> ConnectableObservable<T> create(ObservableSource<T> var0, long var1, TimeUnit var3, Scheduler var4, int var5) {
      return create(var0, new ScheduledReplaySupplier(var5, var1, var3, var4));
   }

   static <T> ConnectableObservable<T> create(ObservableSource<T> var0, BufferSupplier<T> var1) {
      AtomicReference var2 = new AtomicReference();
      return RxJavaPlugins.onAssembly((ConnectableObservable)(new ObservableReplay(new ReplaySource(var2, var1), var0, var2, var1)));
   }

   public static <T> ConnectableObservable<T> createFrom(ObservableSource<? extends T> var0) {
      return create(var0, DEFAULT_UNBOUNDED_FACTORY);
   }

   public static <U, R> Observable<R> multicastSelector(Callable<? extends ConnectableObservable<U>> var0, Function<? super Observable<U>, ? extends ObservableSource<R>> var1) {
      return RxJavaPlugins.onAssembly((Observable)(new MulticastReplay(var0, var1)));
   }

   public static <T> ConnectableObservable<T> observeOn(ConnectableObservable<T> var0, Scheduler var1) {
      return RxJavaPlugins.onAssembly((ConnectableObservable)(new Replay(var0, var0.observeOn(var1))));
   }

   public void connect(Consumer<? super Disposable> var1) {
      ReplayObserver var3;
      ReplayObserver var4;
      do {
         var4 = (ReplayObserver)this.current.get();
         if (var4 != null) {
            var3 = var4;
            if (!var4.isDisposed()) {
               break;
            }
         }

         var3 = new ReplayObserver(this.bufferFactory.call());
      } while(!this.current.compareAndSet(var4, var3));

      boolean var2;
      if (!var3.shouldConnect.get() && var3.shouldConnect.compareAndSet(false, true)) {
         var2 = true;
      } else {
         var2 = false;
      }

      try {
         var1.accept(var3);
      } catch (Throwable var6) {
         if (var2) {
            var3.shouldConnect.compareAndSet(true, false);
         }

         Exceptions.throwIfFatal(var6);
         throw ExceptionHelper.wrapOrThrow(var6);
      }

      if (var2) {
         this.source.subscribe(var3);
      }

   }

   public void resetIf(Disposable var1) {
      this.current.compareAndSet((ReplayObserver)var1, (Object)null);
   }

   public ObservableSource<T> source() {
      return this.source;
   }

   protected void subscribeActual(Observer<? super T> var1) {
      this.onSubscribe.subscribe(var1);
   }

   abstract static class BoundedReplayBuffer<T> extends AtomicReference<Node> implements ReplayBuffer<T> {
      private static final long serialVersionUID = 2346567790059478686L;
      int size;
      Node tail;

      BoundedReplayBuffer() {
         Node var1 = new Node((Object)null);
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
         this.addLast(new Node(this.enterTransform(NotificationLite.complete())));
         this.truncateFinal();
      }

      Object enterTransform(Object var1) {
         return var1;
      }

      public final void error(Throwable var1) {
         this.addLast(new Node(this.enterTransform(NotificationLite.error(var1))));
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
         this.addLast(new Node(this.enterTransform(NotificationLite.next(var1))));
         this.truncate();
      }

      final void removeFirst() {
         Node var1 = (Node)((Node)this.get()).get();
         --this.size;
         this.setFirst(var1);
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

      public final void replay(InnerDisposable<T> var1) {
         if (var1.getAndIncrement() == 0) {
            int var2 = 1;

            int var3;
            label31:
            do {
               Node var5 = (Node)var1.index();
               Node var4 = var5;
               if (var5 == null) {
                  var4 = this.getHead();
                  var1.index = var4;
               }

               while(!var1.isDisposed()) {
                  var5 = (Node)var4.get();
                  if (var5 == null) {
                     var1.index = var4;
                     var3 = var1.addAndGet(-var2);
                     var2 = var3;
                     continue label31;
                  }

                  if (NotificationLite.accept(this.leaveTransform(var5.value), var1.child)) {
                     var1.index = null;
                     return;
                  }

                  var4 = var5;
               }

               var1.index = null;
               return;
            } while(var3 != 0);

         }
      }

      final void setFirst(Node var1) {
         this.set(var1);
      }

      final void trimHead() {
         Node var2 = (Node)this.get();
         if (var2.value != null) {
            Node var1 = new Node((Object)null);
            var1.lazySet(var2.get());
            this.set(var1);
         }

      }

      abstract void truncate();

      void truncateFinal() {
         this.trimHead();
      }
   }

   interface BufferSupplier<T> {
      ReplayBuffer<T> call();
   }

   static final class DisposeConsumer<R> implements Consumer<Disposable> {
      private final ObserverResourceWrapper<R> srw;

      DisposeConsumer(ObserverResourceWrapper<R> var1) {
         this.srw = var1;
      }

      public void accept(Disposable var1) {
         this.srw.setResource(var1);
      }
   }

   static final class InnerDisposable<T> extends AtomicInteger implements Disposable {
      private static final long serialVersionUID = 2728361546769921047L;
      volatile boolean cancelled;
      final Observer<? super T> child;
      Object index;
      final ReplayObserver<T> parent;

      InnerDisposable(ReplayObserver<T> var1, Observer<? super T> var2) {
         this.parent = var1;
         this.child = var2;
      }

      public void dispose() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.parent.remove(this);
            this.index = null;
         }

      }

      <U> U index() {
         return this.index;
      }

      public boolean isDisposed() {
         return this.cancelled;
      }
   }

   static final class MulticastReplay<R, U> extends Observable<R> {
      private final Callable<? extends ConnectableObservable<U>> connectableFactory;
      private final Function<? super Observable<U>, ? extends ObservableSource<R>> selector;

      MulticastReplay(Callable<? extends ConnectableObservable<U>> var1, Function<? super Observable<U>, ? extends ObservableSource<R>> var2) {
         this.connectableFactory = var1;
         this.selector = var2;
      }

      protected void subscribeActual(Observer<? super R> var1) {
         ObservableSource var2;
         ConnectableObservable var3;
         try {
            var3 = (ConnectableObservable)ObjectHelper.requireNonNull(this.connectableFactory.call(), "The connectableFactory returned a null ConnectableObservable");
            var2 = (ObservableSource)ObjectHelper.requireNonNull(this.selector.apply(var3), "The selector returned a null ObservableSource");
         } catch (Throwable var5) {
            Exceptions.throwIfFatal(var5);
            EmptyDisposable.error(var5, var1);
            return;
         }

         ObserverResourceWrapper var6 = new ObserverResourceWrapper(var1);
         var2.subscribe(var6);
         var3.connect(new DisposeConsumer(var6));
      }
   }

   static final class Node extends AtomicReference<Node> {
      private static final long serialVersionUID = 245354315435971818L;
      final Object value;

      Node(Object var1) {
         this.value = var1;
      }
   }

   static final class Replay<T> extends ConnectableObservable<T> {
      private final ConnectableObservable<T> co;
      private final Observable<T> observable;

      Replay(ConnectableObservable<T> var1, Observable<T> var2) {
         this.co = var1;
         this.observable = var2;
      }

      public void connect(Consumer<? super Disposable> var1) {
         this.co.connect(var1);
      }

      protected void subscribeActual(Observer<? super T> var1) {
         this.observable.subscribe(var1);
      }
   }

   interface ReplayBuffer<T> {
      void complete();

      void error(Throwable var1);

      void next(T var1);

      void replay(InnerDisposable<T> var1);
   }

   static final class ReplayBufferSupplier<T> implements BufferSupplier<T> {
      private final int bufferSize;

      ReplayBufferSupplier(int var1) {
         this.bufferSize = var1;
      }

      public ReplayBuffer<T> call() {
         return new SizeBoundReplayBuffer(this.bufferSize);
      }
   }

   static final class ReplayObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {
      static final InnerDisposable[] EMPTY = new InnerDisposable[0];
      static final InnerDisposable[] TERMINATED = new InnerDisposable[0];
      private static final long serialVersionUID = -533785617179540163L;
      final ReplayBuffer<T> buffer;
      boolean done;
      final AtomicReference<InnerDisposable[]> observers;
      final AtomicBoolean shouldConnect;

      ReplayObserver(ReplayBuffer<T> var1) {
         this.buffer = var1;
         this.observers = new AtomicReference(EMPTY);
         this.shouldConnect = new AtomicBoolean();
      }

      boolean add(InnerDisposable<T> var1) {
         InnerDisposable[] var3;
         InnerDisposable[] var4;
         do {
            var4 = (InnerDisposable[])this.observers.get();
            if (var4 == TERMINATED) {
               return false;
            }

            int var2 = var4.length;
            var3 = new InnerDisposable[var2 + 1];
            System.arraycopy(var4, 0, var3, 0, var2);
            var3[var2] = var1;
         } while(!this.observers.compareAndSet(var4, var3));

         return true;
      }

      public void dispose() {
         this.observers.set(TERMINATED);
         DisposableHelper.dispose(this);
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.observers.get() == TERMINATED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onComplete() {
         if (!this.done) {
            this.done = true;
            this.buffer.complete();
            this.replayFinal();
         }

      }

      public void onError(Throwable var1) {
         if (!this.done) {
            this.done = true;
            this.buffer.error(var1);
            this.replayFinal();
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         if (!this.done) {
            this.buffer.next(var1);
            this.replay();
         }

      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.setOnce(this, var1)) {
            this.replay();
         }

      }

      void remove(InnerDisposable<T> var1) {
         InnerDisposable[] var6;
         InnerDisposable[] var7;
         do {
            var7 = (InnerDisposable[])this.observers.get();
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
               var6 = new InnerDisposable[var5 - 1];
               System.arraycopy(var7, 0, var6, 0, var3);
               System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
            }
         } while(!this.observers.compareAndSet(var7, var6));

      }

      void replay() {
         InnerDisposable[] var4 = (InnerDisposable[])this.observers.get();
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            InnerDisposable var3 = var4[var1];
            this.buffer.replay(var3);
         }

      }

      void replayFinal() {
         InnerDisposable[] var3 = (InnerDisposable[])this.observers.getAndSet(TERMINATED);
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            InnerDisposable var4 = var3[var1];
            this.buffer.replay(var4);
         }

      }
   }

   static final class ReplaySource<T> implements ObservableSource<T> {
      private final BufferSupplier<T> bufferFactory;
      private final AtomicReference<ReplayObserver<T>> curr;

      ReplaySource(AtomicReference<ReplayObserver<T>> var1, BufferSupplier<T> var2) {
         this.curr = var1;
         this.bufferFactory = var2;
      }

      public void subscribe(Observer<? super T> var1) {
         while(true) {
            ReplayObserver var3 = (ReplayObserver)this.curr.get();
            ReplayObserver var2 = var3;
            if (var3 == null) {
               var2 = new ReplayObserver(this.bufferFactory.call());
               if (!this.curr.compareAndSet((Object)null, var2)) {
                  continue;
               }
            }

            InnerDisposable var4 = new InnerDisposable(var2, var1);
            var1.onSubscribe(var4);
            var2.add(var4);
            if (var4.isDisposed()) {
               var2.remove(var4);
               return;
            }

            var2.buffer.replay(var4);
            return;
         }
      }
   }

   static final class ScheduledReplaySupplier<T> implements BufferSupplier<T> {
      private final int bufferSize;
      private final long maxAge;
      private final Scheduler scheduler;
      private final TimeUnit unit;

      ScheduledReplaySupplier(int var1, long var2, TimeUnit var4, Scheduler var5) {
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
         long var1 = this.scheduler.now(this.unit);
         long var3 = this.maxAge;
         Node var6 = (Node)this.get();

         Node var8;
         for(Node var5 = (Node)var6.get(); var5 != null; var5 = var8) {
            Timed var7 = (Timed)var5.value;
            if (NotificationLite.isComplete(var7.value()) || NotificationLite.isError(var7.value()) || var7.time() > var1 - var3) {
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
         long var2 = this.scheduler.now(this.unit);
         long var4 = this.maxAge;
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
               if (((Timed)var6.value).time() > var2 - var4) {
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

   static final class UnBoundedFactory implements BufferSupplier<Object> {
      public ReplayBuffer<Object> call() {
         return new UnboundedReplayBuffer(16);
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

      public void replay(InnerDisposable<T> var1) {
         if (var1.getAndIncrement() == 0) {
            Observer var5 = var1.child;
            int var3 = 1;

            int var2;
            do {
               if (var1.isDisposed()) {
                  return;
               }

               int var4 = this.size;
               Integer var6 = (Integer)var1.index();
               if (var6 != null) {
                  var2 = var6;
               } else {
                  var2 = 0;
               }

               while(var2 < var4) {
                  if (NotificationLite.accept(this.get(var2), var5)) {
                     return;
                  }

                  if (var1.isDisposed()) {
                     return;
                  }

                  ++var2;
               }

               var1.index = var2;
               var2 = var1.addAndGet(-var3);
               var3 = var2;
            } while(var2 != 0);

         }
      }
   }
}
