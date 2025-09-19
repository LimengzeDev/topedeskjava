package retrofit2.adapter.rxjava2;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import retrofit2.Call;
import retrofit2.Response;

final class CallExecuteObservable<T> extends Observable<Response<T>> {
   private final Call<T> originalCall;

   CallExecuteObservable(Call<T> var1) {
      this.originalCall = var1;
   }

   protected void subscribeActual(Observer<? super Response<T>> var1) {
      Call var4 = this.originalCall.clone();
      CallDisposable var5 = new CallDisposable(var4);
      var1.onSubscribe(var5);
      if (!var5.isDisposed()) {
         boolean var3;
         try {
            Response var19 = var4.execute();
            if (!var5.isDisposed()) {
               var1.onNext(var19);
            }

            var3 = var5.isDisposed();
         } catch (Throwable var17) {
            Throwable var18 = var17;
            boolean var2 = false;
            Exceptions.throwIfFatal(var17);
            if (var2) {
               RxJavaPlugins.onError(var17);
            } else if (!var5.isDisposed()) {
               try {
                  var1.onError(var18);
                  return;
               } catch (Throwable var16) {
                  Exceptions.throwIfFatal(var16);
                  RxJavaPlugins.onError(new CompositeException(new Throwable[]{var17, var16}));
                  return;
               }
            }

            return;
         }

         if (!var3) {
            try {
               var1.onComplete();
            } finally {
               ;
            }
         }

      }
   }

   private static final class CallDisposable implements Disposable {
      private final Call<?> call;
      private volatile boolean disposed;

      CallDisposable(Call<?> var1) {
         this.call = var1;
      }

      public void dispose() {
         this.disposed = true;
         this.call.cancel();
      }

      public boolean isDisposed() {
         return this.disposed;
      }
   }
}
