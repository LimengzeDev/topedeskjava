package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ObservablePublish<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>, ObservablePublishClassic<T> {
   final AtomicReference<PublishObserver<T>> current;
   final ObservableSource<T> onSubscribe;
   final ObservableSource<T> source;

   private ObservablePublish(ObservableSource<T> var1, ObservableSource<T> var2, AtomicReference<PublishObserver<T>> var3) {
      this.onSubscribe = var1;
      this.source = var2;
      this.current = var3;
   }

   public static <T> ConnectableObservable<T> create(ObservableSource<T> var0) {
      AtomicReference var1 = new AtomicReference();
      return RxJavaPlugins.onAssembly((ConnectableObservable)(new ObservablePublish(new PublishSource(var1), var0, var1)));
   }

   public void connect(Consumer<? super Disposable> var1) {
      PublishObserver var4;
      PublishObserver var5;
      do {
         var5 = (PublishObserver)this.current.get();
         if (var5 != null) {
            var4 = var5;
            if (!var5.isDisposed()) {
               break;
            }
         }

         var4 = new PublishObserver(this.current);
      } while(!this.current.compareAndSet(var5, var4));

      boolean var3 = var4.shouldConnect.get();
      boolean var2 = true;
      if (var3 || !var4.shouldConnect.compareAndSet(false, true)) {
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

   public ObservableSource<T> publishSource() {
      return this.source;
   }

   public ObservableSource<T> source() {
      return this.source;
   }

   protected void subscribeActual(Observer<? super T> var1) {
      this.onSubscribe.subscribe(var1);
   }

   static final class InnerDisposable<T> extends AtomicReference<Object> implements Disposable {
      private static final long serialVersionUID = -1100270633763673112L;
      final Observer<? super T> child;

      InnerDisposable(Observer<? super T> var1) {
         this.child = var1;
      }

      public void dispose() {
         Object var1 = this.getAndSet(this);
         if (var1 != null && var1 != this) {
            ((PublishObserver)var1).remove(this);
         }

      }

      public boolean isDisposed() {
         boolean var1;
         if (this.get() == this) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void setParent(PublishObserver<T> var1) {
         if (!this.compareAndSet((Object)null, var1)) {
            var1.remove(this);
         }

      }
   }

   static final class PublishObserver<T> implements Observer<T>, Disposable {
      static final InnerDisposable[] EMPTY = new InnerDisposable[0];
      static final InnerDisposable[] TERMINATED = new InnerDisposable[0];
      final AtomicReference<PublishObserver<T>> current;
      final AtomicReference<InnerDisposable<T>[]> observers;
      final AtomicBoolean shouldConnect;
      final AtomicReference<Disposable> upstream = new AtomicReference();

      PublishObserver(AtomicReference<PublishObserver<T>> var1) {
         this.observers = new AtomicReference(EMPTY);
         this.current = var1;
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
         AtomicReference var1 = this.observers;
         InnerDisposable[] var2 = TERMINATED;
         if ((InnerDisposable[])var1.getAndSet(var2) != var2) {
            this.current.compareAndSet(this, (Object)null);
            DisposableHelper.dispose(this.upstream);
         }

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
         this.current.compareAndSet(this, (Object)null);
         InnerDisposable[] var3 = (InnerDisposable[])this.observers.getAndSet(TERMINATED);
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3[var1].child.onComplete();
         }

      }

      public void onError(Throwable var1) {
         this.current.compareAndSet(this, (Object)null);
         InnerDisposable[] var4 = (InnerDisposable[])this.observers.getAndSet(TERMINATED);
         if (var4.length != 0) {
            int var3 = var4.length;

            for(int var2 = 0; var2 < var3; ++var2) {
               var4[var2].child.onError(var1);
            }
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(T var1) {
         InnerDisposable[] var4 = (InnerDisposable[])this.observers.get();
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4[var2].child.onNext(var1);
         }

      }

      public void onSubscribe(Disposable var1) {
         DisposableHelper.setOnce(this.upstream, var1);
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
   }

   static final class PublishSource<T> implements ObservableSource<T> {
      private final AtomicReference<PublishObserver<T>> curr;

      PublishSource(AtomicReference<PublishObserver<T>> var1) {
         this.curr = var1;
      }

      public void subscribe(Observer<? super T> var1) {
         InnerDisposable var3 = new InnerDisposable(var1);
         var1.onSubscribe(var3);

         PublishObserver var2;
         PublishObserver var4;
         do {
            do {
               var2 = (PublishObserver)this.curr.get();
               if (var2 != null) {
                  var4 = var2;
                  if (!var2.isDisposed()) {
                     break;
                  }
               }

               var4 = new PublishObserver(this.curr);
            } while(!this.curr.compareAndSet(var2, var4));
         } while(!var4.add(var3));

         var3.setParent(var4);
      }
   }
}
