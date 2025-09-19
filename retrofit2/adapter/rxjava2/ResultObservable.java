package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

final class ResultObservable<T> extends Observable<Result<T>> {
   private final Observable<Response<T>> upstream;

   ResultObservable(Observable<Response<T>> var1) {
      this.upstream = var1;
   }

   protected void subscribeActual(Observer<? super Result<T>> var1) {
      this.upstream.subscribe(new ResultObserver(var1));
   }

   private static class ResultObserver<R> implements Observer<Response<R>> {
      private final Observer<? super Result<R>> observer;

      ResultObserver(Observer<? super Result<R>> var1) {
         this.observer = var1;
      }

      public void onComplete() {
         this.observer.onComplete();
      }

      public void onError(Throwable var1) {
         try {
            this.observer.onNext(Result.error(var1));
         } catch (Throwable var8) {
            Throwable var2 = var8;

            try {
               this.observer.onError(var2);
            } catch (Throwable var7) {
               Exceptions.throwIfFatal(var7);
               RxJavaPlugins.onError(new CompositeException(new Throwable[]{var8, var7}));
               return;
            }

            return;
         }

         this.observer.onComplete();
      }

      public void onNext(Response<R> var1) {
         this.observer.onNext(Result.response(var1));
      }

      public void onSubscribe(Disposable var1) {
         this.observer.onSubscribe(var1);
      }
   }
}
