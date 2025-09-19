package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.Lock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

public interface SimpleLock {
   Companion Companion = SimpleLock.Companion.$$INSTANCE;

   void lock();

   void unlock();

   public static final class Companion {
      static final Companion $$INSTANCE = new Companion();

      private Companion() {
      }

      public final DefaultSimpleLock simpleLock(Runnable var1, Function1<? super InterruptedException, Unit> var2) {
         DefaultSimpleLock var3;
         if (var1 != null && var2 != null) {
            var3 = (DefaultSimpleLock)(new CancellableSimpleLock(var1, var2));
         } else {
            var3 = new DefaultSimpleLock((Lock)null, 1, (DefaultConstructorMarker)null);
         }

         return var3;
      }
   }
}
