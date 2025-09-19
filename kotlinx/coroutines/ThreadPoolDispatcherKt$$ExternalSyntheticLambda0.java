package kotlinx.coroutines;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

// $FF: synthetic class
public final class ThreadPoolDispatcherKt$$ExternalSyntheticLambda0 implements ThreadFactory {
   public final int f$0;
   public final String f$1;
   public final AtomicInteger f$2;

   // $FF: synthetic method
   public ThreadPoolDispatcherKt$$ExternalSyntheticLambda0(int var1, String var2, AtomicInteger var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final Thread newThread(Runnable var1) {
      return ThreadPoolDispatcherKt.$r8$lambda$IYX-93i18CF3E6e1K_suGGxRFcI(this.f$0, this.f$1, this.f$2, var1);
   }
}
