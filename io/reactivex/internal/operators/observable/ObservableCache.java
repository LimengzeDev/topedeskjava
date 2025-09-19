package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservableCache<T> extends AbstractObservableWithUpstream<T, T> implements Observer<T> {
   static final CacheDisposable[] EMPTY = new CacheDisposable[0];
   static final CacheDisposable[] TERMINATED = new CacheDisposable[0];
   final int capacityHint;
   volatile boolean done;
   Throwable error;
   final Node<T> head;
   final AtomicReference<CacheDisposable<T>[]> observers;
   final AtomicBoolean once;
   volatile long size;
   Node<T> tail;
   int tailOffset;

   public ObservableCache(Observable<T> var1, int var2) {
      super(var1);
      this.capacityHint = var2;
      this.once = new AtomicBoolean();
      Node var3 = new Node(var2);
      this.head = var3;
      this.tail = var3;
      this.observers = new AtomicReference(EMPTY);
   }

   void add(CacheDisposable<T> var1) {
      CacheDisposable[] var3;
      CacheDisposable[] var4;
      do {
         var3 = (CacheDisposable[])this.observers.get();
         if (var3 == TERMINATED) {
            return;
         }

         int var2 = var3.length;
         var4 = new CacheDisposable[var2 + 1];
         System.arraycopy(var3, 0, var4, 0, var2);
         var4[var2] = var1;
      } while(!this.observers.compareAndSet(var3, var4));

   }

   long cachedEventCount() {
      return this.size;
   }

   boolean hasObservers() {
      boolean var1;
      if (((CacheDisposable[])this.observers.get()).length != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean isConnected() {
      return this.once.get();
   }

   public void onComplete() {
      this.done = true;
      CacheDisposable[] var3 = (CacheDisposable[])this.observers.getAndSet(TERMINATED);
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         this.replay(var3[var1]);
      }

   }

   public void onError(Throwable var1) {
      this.error = var1;
      this.done = true;
      CacheDisposable[] var4 = (CacheDisposable[])this.observers.getAndSet(TERMINATED);
      int var3 = var4.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         this.replay(var4[var2]);
      }

   }

   public void onNext(T var1) {
      int var4 = this.tailOffset;
      int var3 = this.capacityHint;
      int var2 = 0;
      if (var4 == var3) {
         Node var5 = new Node(var4);
         var5.values[0] = var1;
         this.tailOffset = 1;
         this.tail.next = var5;
         this.tail = var5;
      } else {
         this.tail.values[var4] = var1;
         this.tailOffset = var4 + 1;
      }

      ++this.size;
      CacheDisposable[] var6 = (CacheDisposable[])this.observers.get();

      for(var3 = var6.length; var2 < var3; ++var2) {
         this.replay(var6[var2]);
      }

   }

   public void onSubscribe(Disposable var1) {
   }

   void remove(CacheDisposable<T> var1) {
      CacheDisposable[] var6;
      CacheDisposable[] var7;
      do {
         var7 = (CacheDisposable[])this.observers.get();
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

            if (var7[var2] == var1) {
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
            var6 = new CacheDisposable[var5 - 1];
            System.arraycopy(var7, 0, var6, 0, var3);
            System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
         }
      } while(!this.observers.compareAndSet(var7, var6));

   }

   void replay(CacheDisposable<T> var1) {
      if (var1.getAndIncrement() == 0) {
         long var6 = var1.index;
         int var2 = var1.offset;
         Node var9 = var1.node;
         Observer var11 = var1.downstream;
         int var5 = this.capacityHint;
         int var3 = 1;

         while(!var1.disposed) {
            boolean var8 = this.done;
            boolean var4;
            if (this.size == var6) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var8 && var4) {
               var1.node = null;
               Throwable var12 = this.error;
               if (var12 != null) {
                  var11.onError(var12);
               } else {
                  var11.onComplete();
               }

               return;
            }

            int var13;
            if (!var4) {
               var13 = var2;
               Node var10 = var9;
               if (var2 == var5) {
                  var10 = var9.next;
                  var13 = 0;
               }

               var11.onNext(var10.values[var13]);
               var2 = var13 + 1;
               ++var6;
               var9 = var10;
            } else {
               var1.index = var6;
               var1.offset = var2;
               var1.node = var9;
               var13 = var1.addAndGet(-var3);
               var3 = var13;
               if (var13 == 0) {
                  return;
               }
            }
         }

         var1.node = null;
      }
   }

   protected void subscribeActual(Observer<? super T> var1) {
      CacheDisposable var2 = new CacheDisposable(var1, this);
      var1.onSubscribe(var2);
      this.add(var2);
      if (!this.once.get() && this.once.compareAndSet(false, true)) {
         this.source.subscribe(this);
      } else {
         this.replay(var2);
      }

   }

   static final class CacheDisposable<T> extends AtomicInteger implements Disposable {
      private static final long serialVersionUID = 6770240836423125754L;
      volatile boolean disposed;
      final Observer<? super T> downstream;
      long index;
      Node<T> node;
      int offset;
      final ObservableCache<T> parent;

      CacheDisposable(Observer<? super T> var1, ObservableCache<T> var2) {
         this.downstream = var1;
         this.parent = var2;
         this.node = var2.head;
      }

      public void dispose() {
         if (!this.disposed) {
            this.disposed = true;
            this.parent.remove(this);
         }

      }

      public boolean isDisposed() {
         return this.disposed;
      }
   }

   static final class Node<T> {
      volatile Node<T> next;
      final T[] values;

      Node(int var1) {
         this.values = (Object[])(new Object[var1]);
      }
   }
}
