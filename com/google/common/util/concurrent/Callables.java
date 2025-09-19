package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.util.concurrent.Callable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class Callables {
   private Callables() {
   }

   public static <T> AsyncCallable<T> asAsyncCallable(Callable<T> var0, ListeningExecutorService var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new AsyncCallable<T>(var1, var0) {
         final Callable val$callable;
         final ListeningExecutorService val$listeningExecutorService;

         {
            this.val$listeningExecutorService = var1;
            this.val$callable = var2;
         }

         public ListenableFuture<T> call() throws Exception {
            return this.val$listeningExecutorService.submit(this.val$callable);
         }
      };
   }

   public static <T> Callable<T> returning(@NullableDecl T var0) {
      return new Callable<T>(var0) {
         final Object val$value;

         {
            this.val$value = var1;
         }

         public T call() {
            return this.val$value;
         }
      };
   }

   static Runnable threadRenaming(Runnable var0, Supplier<String> var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var0);
      return new Runnable(var1, var0) {
         final Supplier val$nameSupplier;
         final Runnable val$task;

         {
            this.val$nameSupplier = var1;
            this.val$task = var2;
         }

         public void run() {
            Thread var3 = Thread.currentThread();
            String var4 = var3.getName();
            boolean var1 = Callables.trySetName((String)this.val$nameSupplier.get(), var3);

            try {
               this.val$task.run();
            } finally {
               if (var1) {
                  Callables.trySetName(var4, var3);
               }

            }

         }
      };
   }

   static <T> Callable<T> threadRenaming(Callable<T> var0, Supplier<String> var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var0);
      return new Callable<T>(var1, var0) {
         final Callable val$callable;
         final Supplier val$nameSupplier;

         {
            this.val$nameSupplier = var1;
            this.val$callable = var2;
         }

         public T call() throws Exception {
            Thread var3 = Thread.currentThread();
            String var2 = var3.getName();
            boolean var1 = Callables.trySetName((String)this.val$nameSupplier.get(), var3);

            Object var4;
            try {
               var4 = this.val$callable.call();
            } finally {
               if (var1) {
                  Callables.trySetName(var2, var3);
               }

            }

            return var4;
         }
      };
   }

   private static boolean trySetName(String var0, Thread var1) {
      try {
         var1.setName(var0);
         return true;
      } catch (SecurityException var2) {
         return false;
      }
   }
}
