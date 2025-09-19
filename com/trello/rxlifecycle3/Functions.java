package com.trello.rxlifecycle3;

import io.reactivex.Completable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.concurrent.CancellationException;

final class Functions {
   static final Function<Object, Completable> CANCEL_COMPLETABLE = new Function<Object, Completable>() {
      public Completable apply(Object var1) throws Exception {
         return Completable.error((Throwable)(new CancellationException()));
      }
   };
   static final Function<Throwable, Boolean> RESUME_FUNCTION = new Function<Throwable, Boolean>() {
      public Boolean apply(Throwable var1) throws Exception {
         if (var1 instanceof OutsideLifecycleException) {
            return true;
         } else {
            Exceptions.propagate(var1);
            return false;
         }
      }
   };
   static final Predicate<Boolean> SHOULD_COMPLETE = new Predicate<Boolean>() {
      public boolean test(Boolean var1) throws Exception {
         return var1;
      }
   };

   private Functions() {
      throw new AssertionError("No instances!");
   }
}
