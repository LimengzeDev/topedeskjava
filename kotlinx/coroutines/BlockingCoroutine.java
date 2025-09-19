package kotlinx.coroutines;

import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u000b\u0010\u0011\u001a\u00028\u0000¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\f¨\u0006\u0013"},
   d2 = {"Lkotlinx/coroutines/BlockingCoroutine;", "T", "Lkotlinx/coroutines/AbstractCoroutine;", "parentContext", "Lkotlin/coroutines/CoroutineContext;", "blockedThread", "Ljava/lang/Thread;", "eventLoop", "Lkotlinx/coroutines/EventLoop;", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Thread;Lkotlinx/coroutines/EventLoop;)V", "isScopedCoroutine", "", "()Z", "afterCompletion", "", "state", "", "joinBlocking", "()Ljava/lang/Object;", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
final class BlockingCoroutine<T> extends AbstractCoroutine<T> {
   private final Thread blockedThread;
   private final EventLoop eventLoop;

   public BlockingCoroutine(CoroutineContext var1, Thread var2, EventLoop var3) {
      super(var1, true, true);
      this.blockedThread = var2;
      this.eventLoop = var3;
   }

   protected void afterCompletion(Object var1) {
      if (!Intrinsics.areEqual(Thread.currentThread(), this.blockedThread)) {
         Thread var2 = this.blockedThread;
         AbstractTimeSource var3 = AbstractTimeSourceKt.getTimeSource();
         Unit var4;
         if (var3 == null) {
            var4 = null;
         } else {
            var3.unpark(var2);
            var4 = Unit.INSTANCE;
         }

         if (var4 == null) {
            LockSupport.unpark(var2);
         }
      }

   }

   protected boolean isScopedCoroutine() {
      return true;
   }

   public final T joinBlocking() {
      AbstractTimeSource var4 = AbstractTimeSourceKt.getTimeSource();
      if (var4 != null) {
         var4.registerTimeLoopThread();
      }

      Throwable var5;
      Throwable var10000;
      label1947: {
         boolean var10001;
         EventLoop var217;
         try {
            var217 = this.eventLoop;
         } catch (Throwable var216) {
            var10000 = var216;
            var10001 = false;
            break label1947;
         }

         var5 = null;
         if (var217 != null) {
            try {
               EventLoop.incrementUseCount$default(var217, false, 1, (Object)null);
            } catch (Throwable var209) {
               var10000 = var209;
               var10001 = false;
               break label1947;
            }
         }

         label1937: {
            while(true) {
               try {
                  if (Thread.interrupted()) {
                     break;
                  }

                  var217 = this.eventLoop;
               } catch (Throwable var215) {
                  var10000 = var215;
                  var10001 = false;
                  break label1937;
               }

               long var1;
               if (var217 == null) {
                  var1 = Long.MAX_VALUE;
               } else {
                  try {
                     var1 = var217.processNextEvent();
                  } catch (Throwable var214) {
                     var10000 = var214;
                     var10001 = false;
                     break label1937;
                  }
               }

               boolean var3;
               try {
                  var3 = this.isCompleted();
               } catch (Throwable var213) {
                  var10000 = var213;
                  var10001 = false;
                  break label1937;
               }

               if (var3) {
                  try {
                     var217 = this.eventLoop;
                  } catch (Throwable var207) {
                     var10000 = var207;
                     var10001 = false;
                     break label1947;
                  }

                  if (var217 != null) {
                     try {
                        EventLoop.decrementUseCount$default(var217, false, 1, (Object)null);
                     } catch (Throwable var206) {
                        var10000 = var206;
                        var10001 = false;
                        break label1947;
                     }
                  }

                  var4 = AbstractTimeSourceKt.getTimeSource();
                  if (var4 != null) {
                     var4.unregisterTimeLoopThread();
                  }

                  Object var6 = JobSupportKt.unboxState(this.getState$kotlinx_coroutines_core());
                  CompletedExceptionally var219 = var5;
                  if (var6 instanceof CompletedExceptionally) {
                     var219 = (CompletedExceptionally)var6;
                  }

                  if (var219 == null) {
                     return var6;
                  }

                  throw var219.cause;
               }

               try {
                  var4 = AbstractTimeSourceKt.getTimeSource();
               } catch (Throwable var212) {
                  var10000 = var212;
                  var10001 = false;
                  break label1937;
               }

               Unit var218;
               if (var4 == null) {
                  var218 = null;
               } else {
                  try {
                     var4.parkNanos(this, var1);
                     var218 = Unit.INSTANCE;
                  } catch (Throwable var211) {
                     var10000 = var211;
                     var10001 = false;
                     break label1937;
                  }
               }

               if (var218 == null) {
                  try {
                     LockSupport.parkNanos(this, var1);
                  } catch (Throwable var210) {
                     var10000 = var210;
                     var10001 = false;
                     break label1937;
                  }
               }
            }

            label1904:
            try {
               InterruptedException var220 = new InterruptedException();
               this.cancelCoroutine((Throwable)var220);
               throw (Throwable)var220;
            } catch (Throwable var208) {
               var10000 = var208;
               var10001 = false;
               break label1904;
            }
         }

         var5 = var10000;

         try {
            var217 = this.eventLoop;
         } catch (Throwable var205) {
            var10000 = var205;
            var10001 = false;
            break label1947;
         }

         if (var217 != null) {
            try {
               EventLoop.decrementUseCount$default(var217, false, 1, (Object)null);
            } catch (Throwable var204) {
               var10000 = var204;
               var10001 = false;
               break label1947;
            }
         }

         label1887:
         try {
            throw var5;
         } catch (Throwable var203) {
            var10000 = var203;
            var10001 = false;
            break label1887;
         }
      }

      var5 = var10000;
      var4 = AbstractTimeSourceKt.getTimeSource();
      if (var4 != null) {
         var4.unregisterTimeLoopThread();
      }

      throw var5;
   }
}
