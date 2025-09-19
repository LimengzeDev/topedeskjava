package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Unit;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\bH\u0004R\u0012\u0010\u0003\u001a\u00020\u0004X¤\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"},
   d2 = {"Lkotlinx/coroutines/EventLoopImplPlatform;", "Lkotlinx/coroutines/EventLoop;", "()V", "thread", "Ljava/lang/Thread;", "getThread", "()Ljava/lang/Thread;", "reschedule", "", "now", "", "delayedTask", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "unpark", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class EventLoopImplPlatform extends EventLoop {
   protected abstract Thread getThread();

   protected void reschedule(long var1, EventLoopImplBase.DelayedTask var3) {
      DefaultExecutor.INSTANCE.schedule(var1, var3);
   }

   protected final void unpark() {
      Thread var2 = this.getThread();
      if (Thread.currentThread() != var2) {
         AbstractTimeSource var1 = AbstractTimeSourceKt.getTimeSource();
         Unit var3;
         if (var1 == null) {
            var3 = null;
         } else {
            var1.unpark(var2);
            var3 = Unit.INSTANCE;
         }

         if (var3 == null) {
            LockSupport.unpark(var2);
         }
      }

   }
}
