package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

final class CallEnqueueObservable<T> extends Observable<Response<T>> {
   private final Call<T> originalCall;

   CallEnqueueObservable(Call<T> var1) {
      this.originalCall = var1;
   }

   protected void subscribeActual(Observer<? super Response<T>> var1) {
      Call var2 = this.originalCall.clone();
      CallCallback var3 = new CallCallback(var2, var1);
      var1.onSubscribe(var3);
      if (!var3.isDisposed()) {
         var2.enqueue(var3);
      }

   }

   private static final class CallCallback<T> implements Disposable, Callback<T> {
      private final Call<?> call;
      private volatile boolean disposed;
      private final Observer<? super Response<T>> observer;
      boolean terminated = false;

      CallCallback(Call<?> var1, Observer<? super Response<T>> var2) {
         this.call = var1;
         this.observer = var2;
      }

      public void dispose() {
         this.disposed = true;
         this.call.cancel();
      }

      public boolean isDisposed() {
         return this.disposed;
      }

      public void onFailure(Call<T> var1, Throwable var2) {
         if (!var1.isCanceled()) {
            try {
               this.observer.onError(var2);
            } catch (Throwable var4) {
               Exceptions.throwIfFatal(var4);
               RxJavaPlugins.onError(new CompositeException(new Throwable[]{var2, var4}));
               return;
            }

         }
      }

      public void onResponse(Call<T> var1, Response<T> var2) {
         if (!this.disposed) {
            label79:
            try {
               this.observer.onNext(var2);
               if (!this.disposed) {
                  this.terminated = true;
                  this.observer.onComplete();
               }
            } catch (Throwable var8) {
               Throwable var9 = var8;
               Exceptions.throwIfFatal(var8);
               if (this.terminated) {
                  RxJavaPlugins.onError(var8);
               } else if (!this.disposed) {
                  try {
                     this.observer.onError(var9);
                  } catch (Throwable var7) {
                     Exceptions.throwIfFatal(var7);
                     RxJavaPlugins.onError(new CompositeException(new Throwable[]{var8, var7}));
                     return;
                  }
               }
               break label79;
            }

         }
      }
   }
}
