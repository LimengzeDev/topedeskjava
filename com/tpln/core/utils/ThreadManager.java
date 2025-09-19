package com.tpln.core.utils;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\rJ\u0010\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\u0018\u0010\u0011\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u000bR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"},
   d2 = {"Lcom/tpln/core/utils/ThreadManager;", "", "()V", "executorService", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "mHandler", "Landroid/os/Handler;", "scheduledExecutorService", "Ljava/util/concurrent/ScheduledExecutorService;", "mainThread", "", "doMainThread", "Lkotlin/Function0;", "setExecutors", "runnable", "Ljava/lang/Runnable;", "setRatExecutors", "milliseconds", "", "shutDown", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ThreadManager {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Lazy<ThreadManager> INSTANCE$delegate;
   private final ExecutorService executorService;
   private final Handler mHandler;
   private final ScheduledExecutorService scheduledExecutorService;

   // $FF: synthetic method
   public static void $r8$lambda$yRBjzj4d0mnJ7qrJfiEOxWTGHpI(Function0 var0) {
      mainThread$lambda-0(var0);
   }

   static {
      INSTANCE$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   private ThreadManager() {
      this.scheduledExecutorService = Executors.newSingleThreadScheduledExecutor();
      this.mHandler = new Handler(Looper.getMainLooper());
      this.executorService = Executors.newFixedThreadPool(3);
   }

   // $FF: synthetic method
   public ThreadManager(DefaultConstructorMarker var1) {
      this();
   }

   private static final void mainThread$lambda_0/* $FF was: mainThread$lambda-0*/(Function0 var0) {
      Intrinsics.checkNotNullParameter(var0, "$doMainThread");
      var0.invoke();
   }

   public final void mainThread(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "doMainThread");
      this.mHandler.post(new ThreadManager$$ExternalSyntheticLambda0(var1));
   }

   public final void setExecutors(Runnable var1) {
      ExecutorService var3 = this.executorService;
      boolean var2 = true;
      if (var3 == null || !var3.isShutdown()) {
         var2 = false;
      }

      if (!var2) {
         this.executorService.submit(var1);
      }

   }

   public final void setRatExecutors(Runnable var1, int var2) {
      ScheduledExecutorService var4 = this.scheduledExecutorService;
      boolean var3 = true;
      if (var4 == null || !var4.isShutdown()) {
         var3 = false;
      }

      if (!var3) {
         this.scheduledExecutorService.schedule(var1, (long)var2, TimeUnit.MILLISECONDS);
      }

   }

   public final void shutDown() {
      ExecutorService var1 = this.executorService;
      if (var1 != null) {
         var1.shutdownNow();
      }

      ScheduledExecutorService var2 = this.scheduledExecutorService;
      if (var2 != null) {
         var2.shutdownNow();
      }

   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"},
      d2 = {"Lcom/tpln/core/utils/ThreadManager$Companion;", "", "()V", "INSTANCE", "Lcom/tpln/core/utils/ThreadManager;", "getINSTANCE", "()Lcom/tpln/core/utils/ThreadManager;", "INSTANCE$delegate", "Lkotlin/Lazy;", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final ThreadManager getINSTANCE() {
         return (ThreadManager)ThreadManager.INSTANCE$delegate.getValue();
      }
   }
}
