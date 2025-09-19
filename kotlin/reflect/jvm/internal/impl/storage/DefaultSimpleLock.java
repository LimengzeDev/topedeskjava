package kotlin.reflect.jvm.internal.impl.storage;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public class DefaultSimpleLock implements SimpleLock {
   private final Lock lock;

   public DefaultSimpleLock() {
      this((Lock)null, 1, (DefaultConstructorMarker)null);
   }

   public DefaultSimpleLock(Lock var1) {
      Intrinsics.checkNotNullParameter(var1, "lock");
      super();
      this.lock = var1;
   }

   // $FF: synthetic method
   public DefaultSimpleLock(Lock var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = (Lock)(new ReentrantLock());
      }

      this(var1);
   }

   protected final Lock getLock() {
      return this.lock;
   }

   public void lock() {
      this.lock.lock();
   }

   public void unlock() {
      this.lock.unlock();
   }
}
