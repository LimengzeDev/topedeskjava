package io.reactivex.internal.operators.mixed;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.MaybeSource;
import io.reactivex.Observer;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.single.SingleToObservable;
import java.util.concurrent.Callable;

final class ScalarXMapZHelper {
   private ScalarXMapZHelper() {
      throw new IllegalStateException("No instances!");
   }

   static <T> boolean tryAsCompletable(Object var0, Function<? super T, ? extends CompletableSource> var1, CompletableObserver var2) {
      if (var0 instanceof Callable) {
         Callable var3 = (Callable)var0;
         CompletableSource var10 = null;

         label96: {
            Throwable var10000;
            label102: {
               boolean var10001;
               Object var12;
               try {
                  var12 = var3.call();
               } catch (Throwable var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label102;
               }

               if (var12 == null) {
                  break label96;
               }

               label91:
               try {
                  var10 = (CompletableSource)ObjectHelper.requireNonNull(var1.apply(var12), "The mapper returned a null CompletableSource");
                  break label96;
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label91;
               }
            }

            Throwable var11 = var10000;
            Exceptions.throwIfFatal(var11);
            EmptyDisposable.error(var11, var2);
            return true;
         }

         if (var10 == null) {
            EmptyDisposable.complete(var2);
         } else {
            var10.subscribe(var2);
         }

         return true;
      } else {
         return false;
      }
   }

   static <T, R> boolean tryAsMaybe(Object var0, Function<? super T, ? extends MaybeSource<? extends R>> var1, Observer<? super R> var2) {
      if (var0 instanceof Callable) {
         Callable var3 = (Callable)var0;
         MaybeSource var10 = null;

         label96: {
            Throwable var10000;
            label102: {
               boolean var10001;
               Object var12;
               try {
                  var12 = var3.call();
               } catch (Throwable var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label102;
               }

               if (var12 == null) {
                  break label96;
               }

               label91:
               try {
                  var10 = (MaybeSource)ObjectHelper.requireNonNull(var1.apply(var12), "The mapper returned a null MaybeSource");
                  break label96;
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label91;
               }
            }

            Throwable var11 = var10000;
            Exceptions.throwIfFatal(var11);
            EmptyDisposable.error(var11, var2);
            return true;
         }

         if (var10 == null) {
            EmptyDisposable.complete(var2);
         } else {
            var10.subscribe(MaybeToObservable.create(var2));
         }

         return true;
      } else {
         return false;
      }
   }

   static <T, R> boolean tryAsSingle(Object var0, Function<? super T, ? extends SingleSource<? extends R>> var1, Observer<? super R> var2) {
      if (var0 instanceof Callable) {
         Callable var3 = (Callable)var0;
         SingleSource var10 = null;

         label96: {
            Throwable var10000;
            label102: {
               boolean var10001;
               Object var12;
               try {
                  var12 = var3.call();
               } catch (Throwable var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label102;
               }

               if (var12 == null) {
                  break label96;
               }

               label91:
               try {
                  var10 = (SingleSource)ObjectHelper.requireNonNull(var1.apply(var12), "The mapper returned a null SingleSource");
                  break label96;
               } catch (Throwable var8) {
                  var10000 = var8;
                  var10001 = false;
                  break label91;
               }
            }

            Throwable var11 = var10000;
            Exceptions.throwIfFatal(var11);
            EmptyDisposable.error(var11, var2);
            return true;
         }

         if (var10 == null) {
            EmptyDisposable.complete(var2);
         } else {
            var10.subscribe(SingleToObservable.create(var2));
         }

         return true;
      } else {
         return false;
      }
   }
}
