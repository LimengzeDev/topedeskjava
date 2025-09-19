package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Unit;

@Metadata(
   d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\t\u0010\u0006\u001a\u00020\u0007H\u0081\b\u001a\t\u0010\b\u001a\u00020\u0007H\u0081\b\u001a\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007H\u0081\b\u001a\t\u0010\u000e\u001a\u00020\nH\u0081\b\u001a\t\u0010\u000f\u001a\u00020\nH\u0081\b\u001a\t\u0010\u0010\u001a\u00020\nH\u0081\b\u001a\u0011\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0013H\u0081\b\u001a\t\u0010\u0014\u001a\u00020\nH\u0081\b\u001a\u0019\u0010\u0015\u001a\u00060\u0016j\u0002`\u00172\n\u0010\u0018\u001a\u00060\u0016j\u0002`\u0017H\u0081\b\"\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u0001X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0004\b\u0004\u0010\u0005¨\u0006\u0019"},
   d2 = {"timeSource", "Lkotlinx/coroutines/AbstractTimeSource;", "getTimeSource", "()Lkotlinx/coroutines/AbstractTimeSource;", "setTimeSource", "(Lkotlinx/coroutines/AbstractTimeSource;)V", "currentTimeMillis", "", "nanoTime", "parkNanos", "", "blocker", "", "nanos", "registerTimeLoopThread", "trackTask", "unTrackTask", "unpark", "thread", "Ljava/lang/Thread;", "unregisterTimeLoopThread", "wrapTask", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class AbstractTimeSourceKt {
   private static AbstractTimeSource timeSource;

   private static final long currentTimeMillis() {
      AbstractTimeSource var2 = getTimeSource();
      Long var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.currentTimeMillis();
      }

      long var0;
      if (var3 == null) {
         var0 = System.currentTimeMillis();
      } else {
         var0 = var3;
      }

      return var0;
   }

   public static final AbstractTimeSource getTimeSource() {
      return timeSource;
   }

   private static final long nanoTime() {
      AbstractTimeSource var2 = getTimeSource();
      Long var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.nanoTime();
      }

      long var0;
      if (var3 == null) {
         var0 = System.nanoTime();
      } else {
         var0 = var3;
      }

      return var0;
   }

   private static final void parkNanos(Object var0, long var1) {
      AbstractTimeSource var3 = getTimeSource();
      Unit var4;
      if (var3 == null) {
         var4 = null;
      } else {
         var3.parkNanos(var0, var1);
         var4 = Unit.INSTANCE;
      }

      if (var4 == null) {
         LockSupport.parkNanos(var0, var1);
      }

   }

   private static final void registerTimeLoopThread() {
      AbstractTimeSource var0 = getTimeSource();
      if (var0 != null) {
         var0.registerTimeLoopThread();
      }

   }

   public static final void setTimeSource(AbstractTimeSource var0) {
      timeSource = var0;
   }

   private static final void trackTask() {
      AbstractTimeSource var0 = getTimeSource();
      if (var0 != null) {
         var0.trackTask();
      }

   }

   private static final void unTrackTask() {
      AbstractTimeSource var0 = getTimeSource();
      if (var0 != null) {
         var0.unTrackTask();
      }

   }

   private static final void unpark(Thread var0) {
      AbstractTimeSource var1 = getTimeSource();
      Unit var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var1.unpark(var0);
         var2 = Unit.INSTANCE;
      }

      if (var2 == null) {
         LockSupport.unpark(var0);
      }

   }

   private static final void unregisterTimeLoopThread() {
      AbstractTimeSource var0 = getTimeSource();
      if (var0 != null) {
         var0.unregisterTimeLoopThread();
      }

   }

   private static final Runnable wrapTask(Runnable var0) {
      AbstractTimeSource var1 = getTimeSource();
      if (var1 != null) {
         Runnable var2 = var1.wrapTask(var0);
         if (var2 != null) {
            var0 = var2;
         }
      }

      return var0;
   }
}
