package androidx.room.guava;

import android.os.CancellationSignal;
import android.os.Build.VERSION;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteCompat;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public class GuavaRoom {
   private static Executor sDirectExecutor = new Executor() {
      public void execute(Runnable var1) {
         var1.run();
      }
   };

   private GuavaRoom() {
   }

   @Deprecated
   public static <T> ListenableFuture<T> createListenableFuture(RoomDatabase var0, Callable<T> var1) {
      return createListenableFuture(var0, false, var1);
   }

   @Deprecated
   public static <T> ListenableFuture<T> createListenableFuture(RoomDatabase var0, Callable<T> var1, RoomSQLiteQuery var2, boolean var3) {
      return createListenableFuture(var0.getQueryExecutor(), var1, var2, var3, (CancellationSignal)null);
   }

   public static <T> ListenableFuture<T> createListenableFuture(RoomDatabase var0, boolean var1, Callable<T> var2) {
      return createListenableFuture(getExecutor(var0, var1), var2);
   }

   public static <T> ListenableFuture<T> createListenableFuture(RoomDatabase var0, boolean var1, Callable<T> var2, RoomSQLiteQuery var3, boolean var4) {
      return createListenableFuture(getExecutor(var0, var1), var2, var3, var4, (CancellationSignal)null);
   }

   public static <T> ListenableFuture<T> createListenableFuture(RoomDatabase var0, boolean var1, Callable<T> var2, RoomSQLiteQuery var3, boolean var4, CancellationSignal var5) {
      return createListenableFuture(getExecutor(var0, var1), var2, var3, var4, var5);
   }

   @Deprecated
   public static <T> ListenableFuture<T> createListenableFuture(Callable<T> var0, RoomSQLiteQuery var1, boolean var2) {
      return createListenableFuture(ArchTaskExecutor.getIOThreadExecutor(), var0, var1, var2, (CancellationSignal)null);
   }

   private static <T> ListenableFuture<T> createListenableFuture(Executor var0, Callable<T> var1) {
      ResolvableFuture var2 = ResolvableFuture.create();
      var0.execute(new Runnable(var1, var2) {
         final Callable val$callable;
         final ResolvableFuture val$future;

         {
            this.val$callable = var1;
            this.val$future = var2;
         }

         public void run() {
            try {
               Object var1 = this.val$callable.call();
               this.val$future.set(var1);
            } catch (Throwable var3) {
               this.val$future.setException(var3);
               return;
            }

         }
      });
      return var2;
   }

   private static <T> ListenableFuture<T> createListenableFuture(Executor var0, Callable<T> var1, RoomSQLiteQuery var2, boolean var3, CancellationSignal var4) {
      ListenableFuture var5 = createListenableFuture(var0, var1);
      if (var4 != null && VERSION.SDK_INT >= 16) {
         var5.addListener(new Runnable(var5, var4) {
            final CancellationSignal val$cancellationSignal;
            final ListenableFuture val$future;

            {
               this.val$future = var1;
               this.val$cancellationSignal = var2;
            }

            public void run() {
               if (this.val$future.isCancelled()) {
                  SupportSQLiteCompat.Api16Impl.cancel(this.val$cancellationSignal);
               }

            }
         }, sDirectExecutor);
      }

      if (var3) {
         var5.addListener(new Runnable(var2) {
            final RoomSQLiteQuery val$query;

            {
               this.val$query = var1;
            }

            public void run() {
               this.val$query.release();
            }
         }, sDirectExecutor);
      }

      return var5;
   }

   private static Executor getExecutor(RoomDatabase var0, boolean var1) {
      return var1 ? var0.getTransactionExecutor() : var0.getQueryExecutor();
   }
}
