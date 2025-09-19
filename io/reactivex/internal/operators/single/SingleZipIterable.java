package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class SingleZipIterable<T, R> extends Single<R> {
   final Iterable<? extends SingleSource<? extends T>> sources;
   final Function<? super Object[], ? extends R> zipper;

   public SingleZipIterable(Iterable<? extends SingleSource<? extends T>> var1, Function<? super Object[], ? extends R> var2) {
      this.sources = var1;
      this.zipper = var2;
   }

   protected void subscribeActual(SingleObserver<? super R> var1) {
      SingleSource[] var4 = new SingleSource[8];

      Throwable var10000;
      label347: {
         Iterator var6;
         boolean var10001;
         try {
            var6 = this.sources.iterator();
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label347;
         }

         int var3 = 0;
         int var2 = 0;

         while(true) {
            SingleSource var7;
            label352: {
               try {
                  if (var6.hasNext()) {
                     var7 = (SingleSource)var6.next();
                     break label352;
                  }
               } catch (Throwable var27) {
                  var10000 = var27;
                  var10001 = false;
                  break;
               }

               if (var2 == 0) {
                  EmptyDisposable.error(new NoSuchElementException(), (SingleObserver)var1);
                  return;
               }

               if (var2 == 1) {
                  var4[0].subscribe(new SingleMap.MapSingleObserver(var1, new SingletonArrayFunc(this)));
                  return;
               }

               SingleZipArray.ZipCoordinator var5 = new SingleZipArray.ZipCoordinator(var1, var2, this.zipper);
               var1.onSubscribe(var5);

               while(var3 < var2) {
                  if (var5.isDisposed()) {
                     return;
                  }

                  var4[var3].subscribe(var5.observers[var3]);
                  ++var3;
               }

               return;
            }

            if (var7 == null) {
               try {
                  NullPointerException var29 = new NullPointerException("One of the sources is null");
                  EmptyDisposable.error(var29, (SingleObserver)var1);
                  return;
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break;
               }
            }

            SingleSource[] var30 = var4;

            try {
               if (var2 == var4.length) {
                  var30 = (SingleSource[])Arrays.copyOf(var4, (var2 >> 2) + var2);
               }
            } catch (Throwable var26) {
               var10000 = var26;
               var10001 = false;
               break;
            }

            var30[var2] = var7;
            ++var2;
            var4 = var30;
         }
      }

      Throwable var28 = var10000;
      Exceptions.throwIfFatal(var28);
      EmptyDisposable.error(var28, var1);
   }

   final class SingletonArrayFunc implements Function<T, R> {
      final SingleZipIterable this$0;

      SingletonArrayFunc(SingleZipIterable var1) {
         this.this$0 = var1;
      }

      public R apply(T var1) throws Exception {
         return ObjectHelper.requireNonNull(this.this$0.zipper.apply(new Object[]{var1}), "The zipper returned a null value");
      }
   }
}
