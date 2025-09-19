package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observables.ConnectableObservable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservablePublishAlt<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>, ResettableConnectable {
   final AtomicReference<PublishConnection<T>> current;
   final ObservableSource<T> source;

   public ObservablePublishAlt(ObservableSource<T> var1) {
      this.source = var1;
      this.current = new AtomicReference();
   }

   public void connect(Consumer<? super Disposable> var1) {
      PublishConnection var4;
      PublishConnection var5;
      do {
         var5 = (PublishConnection)this.current.get();
         if (var5 != null) {
            var4 = var5;
            if (!var5.isDisposed()) {
               break;
            }
         }

         var4 = new PublishConnection(this.current);
      } while(!this.current.compareAndSet(var5, var4));

      boolean var3 = var4.connect.get();
      boolean var2 = true;
      if (var3 || !var4.connect.compareAndSet(false, true)) {
         var2 = false;
      }

      try {
         var1.accept(var4);
      } catch (Throwable var7) {
         Exceptions.throwIfFatal(var7);
         throw ExceptionHelper.wrapOrThrow(var7);
      }

      if (var2) {
         this.source.subscribe(var4);
      }

   }

   public void resetIf(Disposable var1) {
      this.current.compareAndSet((PublishConnection)var1, (Object)null);
   }

   public ObservableSource<T> source() {
      return this.source;
   }

   protected void subscribeActual(Observer<? super T> var1) {
      while(true) {
         PublishConnection var3 = (PublishConnection)this.current.get();
         PublishConnection var2 = var3;
         if (var3 == null) {
            var2 = new PublishConnection(this.current);
            if (!this.current.compareAndSet(var3, var2)) {
               continue;
            }
         }

         InnerDisposable var5 = new InnerDisposable(var1, var2);
         var1.onSubscribe(var5);
         if (var2.add(var5)) {
            if (var5.isDisposed()) {
               var2.remove(var5);
            }

            return;
         }

         Throwable var4 = var2.error;
         if (var4 != null) {
            var1.onError(var4);
         } else {
            var1.onComplete();
         }

         return;
      }
   }

   static final class InnerDisposable<T> extends AtomicReference<PublishConnection<T>> implements Disposable {
      private static final long serialVersionUID = 7463222674719692880L;
      final Observer<? super T> downstream;

      public InnerDisposable(Observer<? super T> var1, PublishConnection<T> var2) {
         this.downstream = var1;
         this.lazySet(var2);
      }

      public void dispose() {
         PublishConnection var1 = (PublishConnection)this.getAndSet((Object)null);
         if (var1 != null) {
            var1.remove(this);
         }

      }

      public boolean isDisposed() {
         boolean var1;
         if (this.get() == null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   static final class PublishConnection<T> extends AtomicReference<InnerDisposable<T>[]> implements Observer<T>, Disposable {
      static final InnerDisposable[] EMPTY = new InnerDisposable[0];
      static final InnerDisposable[] TERMINATED = new InnerDisposable[0];
      private static final long serialVersionUID = -3251430252873581268L;
      final AtomicBoolean connect = new AtomicBoolean();
      final AtomicReference<PublishConnection<T>> current;
      Throwable error;
      final AtomicReference<Disposable> upstream;

      public PublishConnection(AtomicReference<PublishConnection<T>> var1) {
         this.current = var1;
         this.upstream = new AtomicReference();
         this.lazySet(EMPTY);
      }

      public boolean add(InnerDisposable<T> var1) {
         InnerDisposable[] var3;
         InnerDisposable[] var4;
         do {
            var3 = (InnerDisposable[])this.get();
            if (var3 == TERMINATED) {
               return false;
            }

            int var2 = var3.length;
            var4 = new InnerDisposable[var2 + 1];
            System.arraycopy(var3, 0, var4, 0, var2);
            var4[var2] = var1;
         } while(!this.compareAndSet(var3, var4));

         return true;
      }

      public void dispose() {
         this.getAndSet(TERMINATED);
         this.current.compareAndSet(this, (Object)null);
         DisposableHelper.dispose(this.upstream);
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.get() == TERMINATED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onComplete() {
         this.upstream.lazySet(DisposableHelper.DISPOSED);
         InnerDisposable[] var3 = (InnerDisposable[])this.getAndSet(TERMINATED);
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].downstream.onComplete();
         }

      }

      public void onError(Throwable var1) {
         this.error = var1;
         this.upstream.lazySet(DisposableHelper.DISPOSED);
         InnerDisposable[] var4 = (InnerDisposable[])this.getAndSet(TERMINATED);
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4[var2].downstream.onError(var1);
         }

      }

      public void onNext(T var1) {
         InnerDisposable[] var4 = (InnerDisposable[])this.get();
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4[var2].downstream.onNext(var1);
         }

      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this.upstream, var1);
      }

      public void remove(InnerDisposable<T> var1) {
         InnerDisposable[] var6;
         InnerDisposable[] var7;
         do {
            var7 = (InnerDisposable[])this.get();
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

            var6 = EMPTY;
            if (var5 != 1) {
               var6 = new InnerDisposable[var5 - 1];
               System.arraycopy(var7, 0, var6, 0, var3);
               System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
            }
         } while(!this.compareAndSet(var7, var6));

      }
   }
}
