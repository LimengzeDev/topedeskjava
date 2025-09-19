package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableWindowTimed<T> extends AbstractObservableWithUpstream<T, Observable<T>> {
   final int bufferSize;
   final long maxSize;
   final boolean restartTimerOnMaxSize;
   final Scheduler scheduler;
   final long timeskip;
   final long timespan;
   final TimeUnit unit;

   public ObservableWindowTimed(ObservableSource<T> var1, long var2, long var4, TimeUnit var6, Scheduler var7, long var8, int var10, boolean var11) {
      super(var1);
      this.timespan = var2;
      this.timeskip = var4;
      this.unit = var6;
      this.scheduler = var7;
      this.maxSize = var8;
      this.bufferSize = var10;
      this.restartTimerOnMaxSize = var11;
   }

   public void subscribeActual(Observer<? super Observable<T>> var1) {
      SerializedObserver var2 = new SerializedObserver(var1);
      if (this.timespan == this.timeskip) {
         if (this.maxSize == Long.MAX_VALUE) {
            this.source.subscribe(new WindowExactUnboundedObserver(var2, this.timespan, this.unit, this.scheduler, this.bufferSize));
         } else {
            this.source.subscribe(new WindowExactBoundedObserver(var2, this.timespan, this.unit, this.scheduler, this.bufferSize, this.maxSize, this.restartTimerOnMaxSize));
         }
      } else {
         this.source.subscribe(new WindowSkipObserver(var2, this.timespan, this.timeskip, this.unit, this.scheduler.createWorker(), this.bufferSize));
      }
   }

   static final class WindowExactBoundedObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable {
      final int bufferSize;
      long count;
      final long maxSize;
      long producerIndex;
      final boolean restartTimerOnMaxSize;
      final Scheduler scheduler;
      volatile boolean terminated;
      final AtomicReference<Disposable> timer = new AtomicReference();
      final long timespan;
      final TimeUnit unit;
      Disposable upstream;
      UnicastSubject<T> window;
      final Scheduler.Worker worker;

      WindowExactBoundedObserver(Observer<? super Observable<T>> var1, long var2, TimeUnit var4, Scheduler var5, int var6, long var7, boolean var9) {
         super(var1, new MpscLinkedQueue());
         this.timespan = var2;
         this.unit = var4;
         this.scheduler = var5;
         this.bufferSize = var6;
         this.maxSize = var7;
         this.restartTimerOnMaxSize = var9;
         if (var9) {
            this.worker = var5.createWorker();
         } else {
            this.worker = null;
         }

      }

      public void dispose() {
         this.cancelled = true;
      }

      void disposeTimer() {
         DisposableHelper.dispose(this.timer);
         Scheduler.Worker var1 = this.worker;
         if (var1 != null) {
            var1.dispose();
         }

      }

      void drainLoop() {
         MpscLinkedQueue var9 = (MpscLinkedQueue)this.queue;
         Observer var10 = this.downstream;
         UnicastSubject var7 = this.window;
         int var1 = 1;

         while(!this.terminated) {
            boolean var3 = this.done;
            Object var8 = var9.poll();
            boolean var2;
            if (var8 == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            boolean var4 = var8 instanceof ConsumerIndexHolder;
            if (var3 && (var2 || var4)) {
               this.window = null;
               var9.clear();
               this.disposeTimer();
               Throwable var17 = this.error;
               if (var17 != null) {
                  var7.onError(var17);
               } else {
                  var7.onComplete();
               }

               return;
            }

            if (var2) {
               int var13 = this.leave(-var1);
               var1 = var13;
               if (var13 == 0) {
                  return;
               }
            } else if (var4) {
               ConsumerIndexHolder var16 = (ConsumerIndexHolder)var8;
               if (this.restartTimerOnMaxSize || this.producerIndex == var16.index) {
                  var7.onComplete();
                  this.count = 0L;
                  var7 = UnicastSubject.create(this.bufferSize);
                  this.window = var7;
                  var10.onNext(var7);
               }
            } else {
               var7.onNext(NotificationLite.getValue(var8));
               long var5 = this.count + 1L;
               if (var5 >= this.maxSize) {
                  ++this.producerIndex;
                  this.count = 0L;
                  var7.onComplete();
                  UnicastSubject var15 = UnicastSubject.create(this.bufferSize);
                  this.window = var15;
                  this.downstream.onNext(var15);
                  var7 = var15;
                  if (this.restartTimerOnMaxSize) {
                     Disposable var11 = (Disposable)this.timer.get();
                     var11.dispose();
                     Scheduler.Worker var14 = this.worker;
                     ConsumerIndexHolder var12 = new ConsumerIndexHolder(this.producerIndex, this);
                     var5 = this.timespan;
                     Disposable var18 = var14.schedulePeriodically(var12, var5, var5, this.unit);
                     var7 = var15;
                     if (!this.timer.compareAndSet(var11, var18)) {
                        var18.dispose();
                        var7 = var15;
                     }
                  }
               } else {
                  this.count = var5;
               }
            }
         }

         this.upstream.dispose();
         var9.clear();
         this.disposeTimer();
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      public void onComplete() {
         this.done = true;
         if (this.enter()) {
            this.drainLoop();
         }

         this.downstream.onComplete();
         this.disposeTimer();
      }

      public void onError(Throwable var1) {
         this.error = var1;
         this.done = true;
         if (this.enter()) {
            this.drainLoop();
         }

         this.downstream.onError(var1);
         this.disposeTimer();
      }

      public void onNext(T var1) {
         if (!this.terminated) {
            if (this.fastEnter()) {
               UnicastSubject var4 = this.window;
               var4.onNext(var1);
               long var2 = this.count + 1L;
               if (var2 >= this.maxSize) {
                  ++this.producerIndex;
                  this.count = 0L;
                  var4.onComplete();
                  UnicastSubject var5 = UnicastSubject.create(this.bufferSize);
                  this.window = var5;
                  this.downstream.onNext(var5);
                  if (this.restartTimerOnMaxSize) {
                     ((Disposable)this.timer.get()).dispose();
                     Scheduler.Worker var6 = this.worker;
                     ConsumerIndexHolder var8 = new ConsumerIndexHolder(this.producerIndex, this);
                     var2 = this.timespan;
                     Disposable var7 = var6.schedulePeriodically(var8, var2, var2, this.unit);
                     DisposableHelper.replace(this.timer, var7);
                  }
               } else {
                  this.count = var2;
               }

               if (this.leave(-1) == 0) {
                  return;
               }
            } else {
               this.queue.offer(NotificationLite.next(var1));
               if (!this.enter()) {
                  return;
               }
            }

            this.drainLoop();
         }
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            Observer var4 = this.downstream;
            var4.onSubscribe(this);
            if (this.cancelled) {
               return;
            }

            UnicastSubject var5 = UnicastSubject.create(this.bufferSize);
            this.window = var5;
            var4.onNext(var5);
            ConsumerIndexHolder var6 = new ConsumerIndexHolder(this.producerIndex, this);
            long var2;
            if (this.restartTimerOnMaxSize) {
               Scheduler.Worker var7 = this.worker;
               var2 = this.timespan;
               var1 = var7.schedulePeriodically(var6, var2, var2, this.unit);
            } else {
               Scheduler var8 = this.scheduler;
               var2 = this.timespan;
               var1 = var8.schedulePeriodicallyDirect(var6, var2, var2, this.unit);
            }

            DisposableHelper.replace(this.timer, var1);
         }

      }

      static final class ConsumerIndexHolder implements Runnable {
         final long index;
         final WindowExactBoundedObserver<?> parent;

         ConsumerIndexHolder(long var1, WindowExactBoundedObserver<?> var3) {
            this.index = var1;
            this.parent = var3;
         }

         public void run() {
            WindowExactBoundedObserver var1 = this.parent;
            if (!var1.cancelled) {
               var1.queue.offer(this);
            } else {
               var1.terminated = true;
               var1.disposeTimer();
            }

            if (var1.enter()) {
               var1.drainLoop();
            }

         }
      }
   }

   static final class WindowExactUnboundedObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Observer<T>, Disposable, Runnable {
      static final Object NEXT = new Object();
      final int bufferSize;
      final Scheduler scheduler;
      volatile boolean terminated;
      final AtomicReference<Disposable> timer = new AtomicReference();
      final long timespan;
      final TimeUnit unit;
      Disposable upstream;
      UnicastSubject<T> window;

      WindowExactUnboundedObserver(Observer<? super Observable<T>> var1, long var2, TimeUnit var4, Scheduler var5, int var6) {
         super(var1, new MpscLinkedQueue());
         this.timespan = var2;
         this.unit = var4;
         this.scheduler = var5;
         this.bufferSize = var6;
      }

      public void dispose() {
         this.cancelled = true;
      }

      void disposeTimer() {
         DisposableHelper.dispose(this.timer);
      }

      void drainLoop() {
         MpscLinkedQueue var7 = (MpscLinkedQueue)this.queue;
         Observer var6 = this.downstream;
         UnicastSubject var5 = this.window;
         int var1 = 1;

         while(true) {
            boolean var4 = this.terminated;
            boolean var3 = this.done;
            Object var8 = var7.poll();
            if (var3 && (var8 == null || var8 == NEXT)) {
               this.window = null;
               var7.clear();
               this.disposeTimer();
               Throwable var9 = this.error;
               if (var9 != null) {
                  var5.onError(var9);
               } else {
                  var5.onComplete();
               }

               return;
            }

            if (var8 == null) {
               int var2 = this.leave(-var1);
               var1 = var2;
               if (var2 == 0) {
                  return;
               }
            } else if (var8 == NEXT) {
               var5.onComplete();
               if (!var4) {
                  var5 = UnicastSubject.create(this.bufferSize);
                  this.window = var5;
                  var6.onNext(var5);
               } else {
                  this.upstream.dispose();
               }
            } else {
               var5.onNext(NotificationLite.getValue(var8));
            }
         }
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      public void onComplete() {
         this.done = true;
         if (this.enter()) {
            this.drainLoop();
         }

         this.disposeTimer();
         this.downstream.onComplete();
      }

      public void onError(Throwable var1) {
         this.error = var1;
         this.done = true;
         if (this.enter()) {
            this.drainLoop();
         }

         this.disposeTimer();
         this.downstream.onError(var1);
      }

      public void onNext(T var1) {
         if (!this.terminated) {
            if (this.fastEnter()) {
               this.window.onNext(var1);
               if (this.leave(-1) == 0) {
                  return;
               }
            } else {
               this.queue.offer(NotificationLite.next(var1));
               if (!this.enter()) {
                  return;
               }
            }

            this.drainLoop();
         }
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.window = UnicastSubject.create(this.bufferSize);
            Observer var4 = this.downstream;
            var4.onSubscribe(this);
            var4.onNext(this.window);
            if (!this.cancelled) {
               Scheduler var5 = this.scheduler;
               long var2 = this.timespan;
               var1 = var5.schedulePeriodicallyDirect(this, var2, var2, this.unit);
               DisposableHelper.replace(this.timer, var1);
            }
         }

      }

      public void run() {
         if (this.cancelled) {
            this.terminated = true;
            this.disposeTimer();
         }

         this.queue.offer(NEXT);
         if (this.enter()) {
            this.drainLoop();
         }

      }
   }

   static final class WindowSkipObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable, Runnable {
      final int bufferSize;
      volatile boolean terminated;
      final long timeskip;
      final long timespan;
      final TimeUnit unit;
      Disposable upstream;
      final List<UnicastSubject<T>> windows;
      final Scheduler.Worker worker;

      WindowSkipObserver(Observer<? super Observable<T>> var1, long var2, long var4, TimeUnit var6, Scheduler.Worker var7, int var8) {
         super(var1, new MpscLinkedQueue());
         this.timespan = var2;
         this.timeskip = var4;
         this.unit = var6;
         this.worker = var7;
         this.bufferSize = var8;
         this.windows = new LinkedList();
      }

      void complete(UnicastSubject<T> var1) {
         this.queue.offer(new SubjectWork(var1, false));
         if (this.enter()) {
            this.drainLoop();
         }

      }

      public void dispose() {
         this.cancelled = true;
      }

      void disposeWorker() {
         this.worker.dispose();
      }

      void drainLoop() {
         MpscLinkedQueue var6 = (MpscLinkedQueue)this.queue;
         Observer var7 = this.downstream;
         List var5 = this.windows;
         int var1 = 1;

         label73:
         while(!this.terminated) {
            boolean var3 = this.done;
            Object var8 = var6.poll();
            boolean var2;
            if (var8 == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            boolean var4 = var8 instanceof SubjectWork;
            if (!var3 || !var2 && !var4) {
               if (var2) {
                  int var10 = this.leave(-var1);
                  var1 = var10;
                  if (var10 == 0) {
                     return;
                  }
                  continue;
               }

               if (var4) {
                  SubjectWork var13 = (SubjectWork)var8;
                  if (var13.open) {
                     if (!this.cancelled) {
                        UnicastSubject var14 = UnicastSubject.create(this.bufferSize);
                        var5.add(var14);
                        var7.onNext(var14);
                        this.worker.schedule(new CompletionTask(this, var14), this.timespan, this.unit);
                     }
                  } else {
                     var5.remove(var13.w);
                     var13.w.onComplete();
                     if (var5.isEmpty() && this.cancelled) {
                        this.terminated = true;
                     }
                  }
                  continue;
               }

               Iterator var9 = var5.iterator();

               while(true) {
                  if (!var9.hasNext()) {
                     continue label73;
                  }

                  ((UnicastSubject)var9.next()).onNext(var8);
               }
            }

            var6.clear();
            Throwable var12 = this.error;
            Iterator var11;
            if (var12 != null) {
               var11 = var5.iterator();

               while(var11.hasNext()) {
                  ((UnicastSubject)var11.next()).onError(var12);
               }
            } else {
               var11 = var5.iterator();

               while(var11.hasNext()) {
                  ((UnicastSubject)var11.next()).onComplete();
               }
            }

            this.disposeWorker();
            var5.clear();
            return;
         }

         this.upstream.dispose();
         this.disposeWorker();
         var6.clear();
         var5.clear();
      }

      public boolean isDisposed() {
         return this.cancelled;
      }

      public void onComplete() {
         this.done = true;
         if (this.enter()) {
            this.drainLoop();
         }

         this.downstream.onComplete();
         this.disposeWorker();
      }

      public void onError(Throwable var1) {
         this.error = var1;
         this.done = true;
         if (this.enter()) {
            this.drainLoop();
         }

         this.downstream.onError(var1);
         this.disposeWorker();
      }

      public void onNext(T var1) {
         if (this.fastEnter()) {
            Iterator var2 = this.windows.iterator();

            while(var2.hasNext()) {
               ((UnicastSubject)var2.next()).onNext(var1);
            }

            if (this.leave(-1) == 0) {
               return;
            }
         } else {
            this.queue.offer(var1);
            if (!this.enter()) {
               return;
            }
         }

         this.drainLoop();
      }

      public void onSubscribe(Disposable var1) {
         if (DisposableHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
            if (this.cancelled) {
               return;
            }

            UnicastSubject var4 = UnicastSubject.create(this.bufferSize);
            this.windows.add(var4);
            this.downstream.onNext(var4);
            this.worker.schedule(new CompletionTask(this, var4), this.timespan, this.unit);
            Scheduler.Worker var5 = this.worker;
            long var2 = this.timeskip;
            var5.schedulePeriodically(this, var2, var2, this.unit);
         }

      }

      public void run() {
         SubjectWork var1 = new SubjectWork(UnicastSubject.create(this.bufferSize), true);
         if (!this.cancelled) {
            this.queue.offer(var1);
         }

         if (this.enter()) {
            this.drainLoop();
         }

      }

      final class CompletionTask implements Runnable {
         final WindowSkipObserver this$0;
         private final UnicastSubject<T> w;

         CompletionTask(WindowSkipObserver var1, UnicastSubject var2) {
            this.this$0 = var1;
            this.w = var2;
         }

         public void run() {
            this.this$0.complete(this.w);
         }
      }

      static final class SubjectWork<T> {
         final boolean open;
         final UnicastSubject<T> w;

         SubjectWork(UnicastSubject<T> var1, boolean var2) {
            this.w = var1;
            this.open = var2;
         }
      }
   }
}
