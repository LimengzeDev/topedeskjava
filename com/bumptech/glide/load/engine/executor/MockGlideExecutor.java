package com.bumptech.glide.load.engine.executor;

import android.os.StrictMode;
import com.google.common.util.concurrent.ForwardingExecutorService;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

public final class MockGlideExecutor {
   private MockGlideExecutor() {
   }

   public static GlideExecutor newMainThreadExecutor() {
      return newTestExecutor(new DirectExecutorService());
   }

   @Deprecated
   public static GlideExecutor newMainThreadUnlimitedExecutor() {
      return newMainThreadExecutor();
   }

   public static GlideExecutor newTestExecutor(ExecutorService var0) {
      return new GlideExecutor(var0);
   }

   private static final class DirectExecutorService extends ForwardingExecutorService {
      private static final StrictMode.ThreadPolicy THREAD_POLICY = (new StrictMode.ThreadPolicy.Builder()).detectNetwork().penaltyDeath().build();
      private final ExecutorService delegate = MoreExecutors.newDirectExecutorService();

      DirectExecutorService() {
      }

      private <T> Future<T> getUninterruptibly(Future<T> param1) {
         // $FF: Couldn't be decompiled
      }

      protected ExecutorService delegate() {
         return this.delegate;
      }

      public void execute(Runnable var1) {
         this.delegate.execute(new Runnable(this, var1) {
            final DirectExecutorService this$0;
            final Runnable val$command;

            {
               this.this$0 = var1;
               this.val$command = var2;
            }

            public void run() {
               StrictMode.ThreadPolicy var2 = StrictMode.getThreadPolicy();
               StrictMode.setThreadPolicy(MockGlideExecutor.DirectExecutorService.THREAD_POLICY);

               try {
                  this.val$command.run();
               } finally {
                  StrictMode.setThreadPolicy(var2);
               }

            }
         });
      }

      public Future<?> submit(Runnable var1) {
         return this.getUninterruptibly(super.submit(var1));
      }

      public <T> Future<T> submit(Runnable var1, T var2) {
         return this.getUninterruptibly(super.submit(var1, var2));
      }

      public <T> Future<T> submit(Callable<T> var1) {
         return this.getUninterruptibly(super.submit(var1));
      }
   }
}
