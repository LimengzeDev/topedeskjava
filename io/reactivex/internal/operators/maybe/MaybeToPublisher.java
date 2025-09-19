package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeSource;
import io.reactivex.functions.Function;
import org.reactivestreams.Publisher;

public enum MaybeToPublisher implements Function<MaybeSource<Object>, Publisher<Object>> {
   private static final MaybeToPublisher[] $VALUES;
   INSTANCE;

   static {
      MaybeToPublisher var0 = new MaybeToPublisher("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new MaybeToPublisher[]{var0};
   }

   public static <T> Function<MaybeSource<T>, Publisher<T>> instance() {
      return INSTANCE;
   }

   public Publisher<Object> apply(MaybeSource<Object> var1) throws Exception {
      return new MaybeToFlowable(var1);
   }
}
