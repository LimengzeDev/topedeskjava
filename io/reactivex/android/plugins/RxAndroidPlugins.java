package io.reactivex.android.plugins;

import io.reactivex.Scheduler;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import java.util.Objects;
import java.util.concurrent.Callable;

public final class RxAndroidPlugins {
   private static volatile Function<Callable<Scheduler>, Scheduler> onInitMainThreadHandler;
   private static volatile Function<Scheduler, Scheduler> onMainThreadHandler;

   private RxAndroidPlugins() {
      throw new AssertionError("No instances.");
   }

   static <T, R> R apply(Function<T, R> var0, T var1) {
      try {
         Object var4 = var0.apply(var1);
         return var4;
      } catch (Throwable var3) {
         throw Exceptions.propagate(var3);
      }
   }

   static Scheduler applyRequireNonNull(Function<Callable<Scheduler>, Scheduler> var0, Callable<Scheduler> var1) {
      Scheduler var2 = (Scheduler)apply(var0, var1);
      Objects.requireNonNull(var2, "Scheduler Callable returned null");
      return var2;
   }

   static Scheduler callRequireNonNull(Callable<Scheduler> param0) {
      // $FF: Couldn't be decompiled
   }

   public static Function<Callable<Scheduler>, Scheduler> getInitMainThreadSchedulerHandler() {
      return onInitMainThreadHandler;
   }

   public static Function<Scheduler, Scheduler> getOnMainThreadSchedulerHandler() {
      return onMainThreadHandler;
   }

   public static Scheduler initMainThreadScheduler(Callable<Scheduler> var0) {
      Objects.requireNonNull(var0, "scheduler == null");
      Function var1 = onInitMainThreadHandler;
      return var1 == null ? callRequireNonNull(var0) : applyRequireNonNull(var1, var0);
   }

   public static Scheduler onMainThreadScheduler(Scheduler var0) {
      Objects.requireNonNull(var0, "scheduler == null");
      Function var1 = onMainThreadHandler;
      return var1 == null ? var0 : (Scheduler)apply(var1, var0);
   }

   public static void reset() {
      setInitMainThreadSchedulerHandler((Function)null);
      setMainThreadSchedulerHandler((Function)null);
   }

   public static void setInitMainThreadSchedulerHandler(Function<Callable<Scheduler>, Scheduler> var0) {
      onInitMainThreadHandler = var0;
   }

   public static void setMainThreadSchedulerHandler(Function<Scheduler, Scheduler> var0) {
      onMainThreadHandler = var0;
   }
}
