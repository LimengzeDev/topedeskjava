package io.reactivex.parallel;

import io.reactivex.functions.BiFunction;

public enum ParallelFailureHandling implements BiFunction<Long, Throwable, ParallelFailureHandling> {
   private static final ParallelFailureHandling[] $VALUES;
   ERROR,
   RETRY,
   SKIP,
   STOP;

   static {
      ParallelFailureHandling var0 = new ParallelFailureHandling("STOP", 0);
      STOP = var0;
      ParallelFailureHandling var2 = new ParallelFailureHandling("ERROR", 1);
      ERROR = var2;
      ParallelFailureHandling var3 = new ParallelFailureHandling("SKIP", 2);
      SKIP = var3;
      ParallelFailureHandling var1 = new ParallelFailureHandling("RETRY", 3);
      RETRY = var1;
      $VALUES = new ParallelFailureHandling[]{var0, var2, var3, var1};
   }

   public ParallelFailureHandling apply(Long var1, Throwable var2) {
      return this;
   }
}
