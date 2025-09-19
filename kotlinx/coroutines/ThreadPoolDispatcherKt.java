package kotlinx.coroutines;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007\u001a\u0010\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0007"},
   d2 = {"newFixedThreadPoolContext", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "nThreads", "", "name", "", "newSingleThreadContext", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class ThreadPoolDispatcherKt {
   // $FF: synthetic method
   public static Thread $r8$lambda$IYX_93i18CF3E6e1K_suGGxRFcI/* $FF was: $r8$lambda$IYX-93i18CF3E6e1K_suGGxRFcI*/(int var0, String var1, AtomicInteger var2, Runnable var3) {
      return newFixedThreadPoolContext$lambda-1(var0, var1, var2, var3);
   }

   public static final ExecutorCoroutineDispatcher newFixedThreadPoolContext(int var0, String var1) {
      boolean var2 = true;
      if (var0 < 1) {
         var2 = false;
      }

      if (var2) {
         return ExecutorsKt.from((ExecutorService)Executors.newScheduledThreadPool(var0, new ThreadPoolDispatcherKt$$ExternalSyntheticLambda0(var0, var1, new AtomicInteger())));
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Expected at least one thread, but ");
         var3.append(var0);
         var3.append(" specified");
         throw new IllegalArgumentException(var3.toString().toString());
      }
   }

   private static final Thread newFixedThreadPoolContext$lambda_1/* $FF was: newFixedThreadPoolContext$lambda-1*/(int var0, String var1, AtomicInteger var2, Runnable var3) {
      if (var0 != 1) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append('-');
         var4.append(var2.incrementAndGet());
         var1 = var4.toString();
      }

      Thread var5 = new Thread(var3, var1);
      var5.setDaemon(true);
      return var5;
   }

   public static final ExecutorCoroutineDispatcher newSingleThreadContext(String var0) {
      return newFixedThreadPoolContext(1, var0);
   }
}
