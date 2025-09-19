package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class CancellableSimpleLock extends DefaultSimpleLock {
   private final Runnable checkCancelled;
   private final Function1<InterruptedException, Unit> interruptedExceptionHandler;

   public CancellableSimpleLock(Runnable var1, Function1<? super InterruptedException, Unit> var2) {
      Intrinsics.checkNotNullParameter(var1, "checkCancelled");
      Intrinsics.checkNotNullParameter(var2, "interruptedExceptionHandler");
      this((Lock)(new ReentrantLock()), var1, var2);
   }

   public CancellableSimpleLock(Lock var1, Runnable var2, Function1<? super InterruptedException, Unit> var3) {
      Intrinsics.checkNotNullParameter(var1, "lock");
      Intrinsics.checkNotNullParameter(var2, "checkCancelled");
      Intrinsics.checkNotNullParameter(var3, "interruptedExceptionHandler");
      super(var1);
      this.checkCancelled = var2;
      this.interruptedExceptionHandler = var3;
   }

   public void lock() {
      while(true) {
         try {
            if (!this.getLock().tryLock(50L, TimeUnit.MILLISECONDS)) {
               this.checkCancelled.run();
               continue;
            }
         } catch (InterruptedException var2) {
            this.interruptedExceptionHandler.invoke(var2);
         }

         return;
      }
   }
}
