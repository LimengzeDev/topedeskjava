package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Response;

final class BodyObservable<T> extends Observable<T> {
   private final Observable<Response<T>> upstream;

   BodyObservable(Observable<Response<T>> var1) {
      this.upstream = var1;
   }

   protected void subscribeActual(Observer<? super T> var1) {
      this.upstream.subscribe(new BodyObserver(var1));
   }

   private static class BodyObserver<R> implements Observer<Response<R>> {
      private final Observer<? super R> observer;
      private boolean terminated;

      BodyObserver(Observer<? super R> var1) {
         this.observer = var1;
      }

      public void onComplete() {
         if (!this.terminated) {
            this.observer.onComplete();
         }

      }

      public void onError(Throwable var1) {
         if (!this.terminated) {
            this.observer.onError(var1);
         } else {
            AssertionError var2 = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            var2.initCause(var1);
            RxJavaPlugins.onError(var2);
         }

      }

      public void onNext(Response<R> var1) {
         if (var1.isSuccessful()) {
            this.observer.onNext(var1.body());
         } else {
            this.terminated = true;
            HttpException var2 = new HttpException(var1);

            try {
               this.observer.onError(var2);
            } catch (Throwable var4) {
               Exceptions.throwIfFatal(var4);
               RxJavaPlugins.onError(new CompositeException(new Throwable[]{var2, var4}));
               return;
            }
         }

      }

      public void onSubscribe(Disposable var1) {
         this.observer.onSubscribe(var1);
      }
   }
}
