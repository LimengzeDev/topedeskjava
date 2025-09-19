package com.trello.rxlifecycle3;

import com.trello.rxlifecycle3.internal.Preconditions;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nonnull;

public class RxLifecycle {
   private RxLifecycle() {
      throw new AssertionError("No instances");
   }

   @CheckReturnValue
   @Nonnull
   public static <T, R> LifecycleTransformer<T> bind(@Nonnull Observable<R> var0) {
      return new LifecycleTransformer(var0);
   }

   @CheckReturnValue
   @Nonnull
   public static <T, R> LifecycleTransformer<T> bind(@Nonnull Observable<R> var0, @Nonnull Function<R, R> var1) {
      Preconditions.checkNotNull(var0, "lifecycle == null");
      Preconditions.checkNotNull(var1, "correspondingEvents == null");
      return bind(takeUntilCorrespondingEvent(var0.share(), var1));
   }

   @CheckReturnValue
   @Nonnull
   public static <T, R> LifecycleTransformer<T> bindUntilEvent(@Nonnull Observable<R> var0, @Nonnull R var1) {
      Preconditions.checkNotNull(var0, "lifecycle == null");
      Preconditions.checkNotNull(var1, "event == null");
      return bind(takeUntilEvent(var0, var1));
   }

   private static <R> Observable<Boolean> takeUntilCorrespondingEvent(Observable<R> var0, Function<R, R> var1) {
      return Observable.combineLatest(var0.take(1L).map(var1), var0.skip(1L), new BiFunction<R, R, Boolean>() {
         public Boolean apply(R var1, R var2) throws Exception {
            return var2.equals(var1);
         }
      }).onErrorReturn(Functions.RESUME_FUNCTION).filter(Functions.SHOULD_COMPLETE);
   }

   private static <R> Observable<R> takeUntilEvent(Observable<R> var0, R var1) {
      return var0.filter(new Predicate<R>(var1) {
         final Object val$event;

         {
            this.val$event = var1;
         }

         public boolean test(R var1) throws Exception {
            return var1.equals(this.val$event);
         }
      });
   }
}
