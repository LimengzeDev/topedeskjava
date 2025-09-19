package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.ObservableQueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;

public abstract class QueueDrainObserver<T, U, V> extends QueueDrainSubscriberPad2 implements Observer<T>, ObservableQueueDrain<U, V> {
   protected volatile boolean cancelled;
   protected volatile boolean done;
   protected final Observer<? super V> downstream;
   protected Throwable error;
   protected final SimplePlainQueue<U> queue;

   public QueueDrainObserver(Observer<? super V> var1, SimplePlainQueue<U> var2) {
      this.downstream = var1;
      this.queue = var2;
   }

   public void accept(Observer<? super V> var1, U var2) {
   }

   public final boolean cancelled() {
      return this.cancelled;
   }

   public final boolean done() {
      return this.done;
   }

   public final boolean enter() {
      boolean var1;
      if (this.wip.getAndIncrement() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final Throwable error() {
      return this.error;
   }

   public final boolean fastEnter() {
      int var1 = this.wip.get();
      boolean var2 = true;
      if (var1 != 0 || !this.wip.compareAndSet(0, 1)) {
         var2 = false;
      }

      return var2;
   }

   protected final void fastPathEmit(U var1, boolean var2, Disposable var3) {
      Observer var5 = this.downstream;
      SimplePlainQueue var4 = this.queue;
      if (this.wip.get() == 0 && this.wip.compareAndSet(0, 1)) {
         this.accept(var5, var1);
         if (this.leave(-1) == 0) {
            return;
         }
      } else {
         var4.offer(var1);
         if (!this.enter()) {
            return;
         }
      }

      QueueDrainHelper.drainLoop(var4, var5, var2, var3, this);
   }

   protected final void fastPathOrderedEmit(U var1, boolean var2, Disposable var3) {
      Observer var5 = this.downstream;
      SimplePlainQueue var4 = this.queue;
      if (this.wip.get() == 0 && this.wip.compareAndSet(0, 1)) {
         if (var4.isEmpty()) {
            this.accept(var5, var1);
            if (this.leave(-1) == 0) {
               return;
            }
         } else {
            var4.offer(var1);
         }
      } else {
         var4.offer(var1);
         if (!this.enter()) {
            return;
         }
      }

      QueueDrainHelper.drainLoop(var4, var5, var2, var3, this);
   }

   public final int leave(int var1) {
      return this.wip.addAndGet(var1);
   }
}
