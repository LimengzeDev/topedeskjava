package kotlinx.coroutines;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.ranges.RangesKt;

@Metadata(
   d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0004J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u0011H\u0002J\u0014\u0010 \u001a\u00020\u001e2\n\u0010!\u001a\u00060\u0002j\u0002`\u0003H\u0016J\r\u0010\"\u001a\u00020\u001eH\u0000¢\u0006\u0002\b#J$\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\b2\n\u0010'\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010(\u001a\u00020)H\u0016J\b\u0010*\u001a\u00020\u0015H\u0002J\u0018\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\b2\u0006\u0010-\u001a\u00020.H\u0014J\b\u0010/\u001a\u00020\u001eH\u0016J\b\u00100\u001a\u00020\u001eH\u0016J\b\u00101\u001a\u00020\u001eH\u0002J\u000e\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u0012\u0010\u0004R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u00064"},
   d2 = {"Lkotlinx/coroutines/DefaultExecutor;", "Lkotlinx/coroutines/EventLoopImplBase;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "()V", "ACTIVE", "", "DEFAULT_KEEP_ALIVE_MS", "", "FRESH", "KEEP_ALIVE_NANOS", "SHUTDOWN", "SHUTDOWN_ACK", "SHUTDOWN_REQ", "THREAD_NAME", "", "_thread", "Ljava/lang/Thread;", "get_thread$annotations", "debugStatus", "isShutDown", "", "()Z", "isShutdownRequested", "isThreadPresent", "isThreadPresent$kotlinx_coroutines_core", "thread", "getThread", "()Ljava/lang/Thread;", "acknowledgeShutdownIfNeeded", "", "createThreadSync", "enqueue", "task", "ensureStarted", "ensureStarted$kotlinx_coroutines_core", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "block", "context", "Lkotlin/coroutines/CoroutineContext;", "notifyStartup", "reschedule", "now", "delayedTask", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "run", "shutdown", "shutdownError", "shutdownForTests", "timeout", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DefaultExecutor extends EventLoopImplBase implements Runnable {
   private static final int ACTIVE = 1;
   private static final long DEFAULT_KEEP_ALIVE_MS = 1000L;
   private static final int FRESH = 0;
   public static final DefaultExecutor INSTANCE;
   private static final long KEEP_ALIVE_NANOS;
   private static final int SHUTDOWN = 4;
   private static final int SHUTDOWN_ACK = 3;
   private static final int SHUTDOWN_REQ = 2;
   public static final String THREAD_NAME = "kotlinx.coroutines.DefaultExecutor";
   private static volatile Thread _thread;
   private static volatile int debugStatus;

   static {
      DefaultExecutor var0 = new DefaultExecutor();
      INSTANCE = var0;
      EventLoop.incrementUseCount$default((EventLoop)var0, false, 1, (Object)null);
      TimeUnit var1 = TimeUnit.MILLISECONDS;

      Long var3;
      try {
         var3 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
      } catch (SecurityException var2) {
         var3 = 1000L;
      }

      KEEP_ALIVE_NANOS = var1.toNanos(var3);
   }

   private DefaultExecutor() {
   }

   private final void acknowledgeShutdownIfNeeded() {
      synchronized(this){}

      Throwable var10000;
      label78: {
         boolean var1;
         boolean var10001;
         try {
            var1 = this.isShutdownRequested();
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         if (!var1) {
            return;
         }

         try {
            debugStatus = 3;
            this.resetAll();
            ((Object)this).notifyAll();
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label78;
         }

         return;
      }

      Throwable var2 = var10000;
      throw var2;
   }

   private final Thread createThreadSync() {
      synchronized(this){}

      Throwable var10000;
      label75: {
         boolean var10001;
         Thread var2;
         try {
            var2 = _thread;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label75;
         }

         Thread var1 = var2;
         if (var2 != null) {
            return var1;
         }

         label66:
         try {
            var1 = new Thread((Runnable)this, "kotlinx.coroutines.DefaultExecutor");
            _thread = var1;
            var1.setDaemon(true);
            var1.start();
            return var1;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label66;
         }
      }

      Throwable var9 = var10000;
      throw var9;
   }

   // $FF: synthetic method
   private static void get_thread$annotations() {
   }

   private final boolean isShutDown() {
      boolean var1;
      if (debugStatus == 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private final boolean isShutdownRequested() {
      int var1 = debugStatus;
      boolean var2;
      if (var1 != 2 && var1 != 3) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private final boolean notifyStartup() {
      synchronized(this){}

      Throwable var10000;
      label78: {
         boolean var1;
         boolean var10001;
         try {
            var1 = this.isShutdownRequested();
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         if (var1) {
            return false;
         }

         try {
            debugStatus = 1;
            ((Object)this).notifyAll();
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label78;
         }

         return true;
      }

      Throwable var2 = var10000;
      throw var2;
   }

   private final void shutdownError() {
      throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
   }

   public void enqueue(Runnable var1) {
      if (this.isShutDown()) {
         this.shutdownError();
      }

      super.enqueue(var1);
   }

   public final void ensureStarted$kotlinx_coroutines_core() {
      synchronized(this){}

      Throwable var10000;
      label784: {
         boolean var3;
         boolean var10001;
         try {
            var3 = DebugKt.getASSERTIONS_ENABLED();
         } catch (Throwable var76) {
            var10000 = var76;
            var10001 = false;
            break label784;
         }

         boolean var2 = true;
         boolean var1;
         AssertionError var4;
         if (var3) {
            label774: {
               label773: {
                  try {
                     if (_thread == null) {
                        break label773;
                     }
                  } catch (Throwable var75) {
                     var10000 = var75;
                     var10001 = false;
                     break label784;
                  }

                  var1 = false;
                  break label774;
               }

               var1 = true;
            }

            if (!var1) {
               try {
                  var4 = new AssertionError();
                  throw var4;
               } catch (Throwable var69) {
                  var10000 = var69;
                  var10001 = false;
                  break label784;
               }
            }
         }

         label785: {
            try {
               if (!DebugKt.getASSERTIONS_ENABLED()) {
                  break label785;
               }
            } catch (Throwable var74) {
               var10000 = var74;
               var10001 = false;
               break label784;
            }

            var1 = var2;

            label759: {
               label758: {
                  try {
                     if (debugStatus == 0) {
                        break label759;
                     }

                     if (debugStatus == 3) {
                        break label758;
                     }
                  } catch (Throwable var73) {
                     var10000 = var73;
                     var10001 = false;
                     break label784;
                  }

                  var1 = false;
                  break label759;
               }

               var1 = var2;
            }

            if (!var1) {
               try {
                  var4 = new AssertionError();
                  throw var4;
               } catch (Throwable var70) {
                  var10000 = var70;
                  var10001 = false;
                  break label784;
               }
            }
         }

         try {
            debugStatus = 0;
            this.createThreadSync();
         } catch (Throwable var72) {
            var10000 = var72;
            var10001 = false;
            break label784;
         }

         while(true) {
            try {
               if (debugStatus == 0) {
                  ((Object)this).wait();
                  continue;
               }
            } catch (Throwable var71) {
               var10000 = var71;
               var10001 = false;
               break;
            }

            return;
         }
      }

      Throwable var77 = var10000;
      throw var77;
   }

   protected Thread getThread() {
      Thread var2 = _thread;
      Thread var1 = var2;
      if (var2 == null) {
         var1 = this.createThreadSync();
      }

      return var1;
   }

   public DisposableHandle invokeOnTimeout(long var1, Runnable var3, CoroutineContext var4) {
      return this.scheduleInvokeOnTimeout(var1, var3);
   }

   public final boolean isThreadPresent$kotlinx_coroutines_core() {
      boolean var1;
      if (_thread != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected void reschedule(long var1, EventLoopImplBase.DelayedTask var3) {
      this.shutdownError();
   }

   public void run() {
      ThreadLocalEventLoop.INSTANCE.setEventLoop$kotlinx_coroutines_core((EventLoop)this);
      AbstractTimeSource var10 = AbstractTimeSourceKt.getTimeSource();
      if (var10 != null) {
         var10.registerTimeLoopThread();
      }

      Throwable var10000;
      label1770: {
         boolean var9;
         boolean var10001;
         try {
            var9 = this.notifyStartup();
         } catch (Throwable var167) {
            var10000 = var167;
            var10001 = false;
            break label1770;
         }

         if (!var9) {
            _thread = null;
            this.acknowledgeShutdownIfNeeded();
            var10 = AbstractTimeSourceKt.getTimeSource();
            if (var10 != null) {
               var10.unregisterTimeLoopThread();
            }

            if (!this.isEmpty()) {
               this.getThread();
            }

            return;
         }

         long var1 = Long.MAX_VALUE;

         while(true) {
            long var7;
            try {
               Thread.interrupted();
               var7 = this.processNextEvent();
            } catch (Throwable var166) {
               var10000 = var166;
               var10001 = false;
               break;
            }

            long var3;
            long var5;
            if (var7 == Long.MAX_VALUE) {
               try {
                  var10 = AbstractTimeSourceKt.getTimeSource();
               } catch (Throwable var165) {
                  var10000 = var165;
                  var10001 = false;
                  break;
               }

               Long var168;
               if (var10 == null) {
                  var168 = null;
               } else {
                  try {
                     var168 = var10.nanoTime();
                  } catch (Throwable var164) {
                     var10000 = var164;
                     var10001 = false;
                     break;
                  }
               }

               if (var168 == null) {
                  try {
                     var5 = System.nanoTime();
                  } catch (Throwable var163) {
                     var10000 = var163;
                     var10001 = false;
                     break;
                  }
               } else {
                  try {
                     var5 = var168;
                  } catch (Throwable var162) {
                     var10000 = var162;
                     var10001 = false;
                     break;
                  }
               }

               var3 = var1;
               if (var1 == Long.MAX_VALUE) {
                  try {
                     var1 = KEEP_ALIVE_NANOS;
                  } catch (Throwable var161) {
                     var10000 = var161;
                     var10001 = false;
                     break;
                  }

                  var3 = var1 + var5;
               }

               var1 = var3 - var5;
               if (var1 <= 0L) {
                  _thread = null;
                  this.acknowledgeShutdownIfNeeded();
                  var10 = AbstractTimeSourceKt.getTimeSource();
                  if (var10 != null) {
                     var10.unregisterTimeLoopThread();
                  }

                  if (!this.isEmpty()) {
                     this.getThread();
                  }

                  return;
               }

               try {
                  var5 = RangesKt.coerceAtMost(var7, var1);
               } catch (Throwable var160) {
                  var10000 = var160;
                  var10001 = false;
                  break;
               }
            } else {
               var3 = Long.MAX_VALUE;
               var5 = var7;
            }

            var1 = var3;
            if (var5 > 0L) {
               try {
                  var9 = this.isShutdownRequested();
               } catch (Throwable var159) {
                  var10000 = var159;
                  var10001 = false;
                  break;
               }

               if (var9) {
                  _thread = null;
                  this.acknowledgeShutdownIfNeeded();
                  var10 = AbstractTimeSourceKt.getTimeSource();
                  if (var10 != null) {
                     var10.unregisterTimeLoopThread();
                  }

                  if (!this.isEmpty()) {
                     this.getThread();
                  }

                  return;
               }

               try {
                  var10 = AbstractTimeSourceKt.getTimeSource();
               } catch (Throwable var158) {
                  var10000 = var158;
                  var10001 = false;
                  break;
               }

               Unit var169;
               if (var10 == null) {
                  var169 = null;
               } else {
                  try {
                     var10.parkNanos(this, var5);
                     var169 = Unit.INSTANCE;
                  } catch (Throwable var157) {
                     var10000 = var157;
                     var10001 = false;
                     break;
                  }
               }

               var1 = var3;
               if (var169 == null) {
                  try {
                     LockSupport.parkNanos(this, var5);
                  } catch (Throwable var156) {
                     var10000 = var156;
                     var10001 = false;
                     break;
                  }

                  var1 = var3;
               }
            }
         }
      }

      Throwable var11 = var10000;
      _thread = null;
      this.acknowledgeShutdownIfNeeded();
      var10 = AbstractTimeSourceKt.getTimeSource();
      if (var10 != null) {
         var10.unregisterTimeLoopThread();
      }

      if (!this.isEmpty()) {
         this.getThread();
      }

      throw var11;
   }

   public void shutdown() {
      debugStatus = 4;
      super.shutdown();
   }

   public final void shutdownForTests(long var1) {
      synchronized(this){}

      Throwable var10000;
      label666: {
         long var3;
         boolean var10001;
         try {
            var3 = System.currentTimeMillis();
            if (!this.isShutdownRequested()) {
               debugStatus = 2;
            }
         } catch (Throwable var72) {
            var10000 = var72;
            var10001 = false;
            break label666;
         }

         while(true) {
            Thread var6;
            try {
               if (debugStatus == 3 || _thread == null) {
                  break;
               }

               var6 = _thread;
            } catch (Throwable var77) {
               var10000 = var77;
               var10001 = false;
               break label666;
            }

            if (var6 != null) {
               AbstractTimeSource var5;
               try {
                  var5 = AbstractTimeSourceKt.getTimeSource();
               } catch (Throwable var76) {
                  var10000 = var76;
                  var10001 = false;
                  break label666;
               }

               Unit var79;
               if (var5 == null) {
                  var79 = null;
               } else {
                  try {
                     var5.unpark(var6);
                     var79 = Unit.INSTANCE;
                  } catch (Throwable var75) {
                     var10000 = var75;
                     var10001 = false;
                     break label666;
                  }
               }

               if (var79 == null) {
                  try {
                     LockSupport.unpark(var6);
                  } catch (Throwable var74) {
                     var10000 = var74;
                     var10001 = false;
                     break label666;
                  }
               }
            }

            try {
               if (var3 + var1 - System.currentTimeMillis() <= 0L) {
                  break;
               }
            } catch (Throwable var78) {
               var10000 = var78;
               var10001 = false;
               break label666;
            }

            try {
               ((Object)this).wait(var1);
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label666;
            }
         }

         label631:
         try {
            debugStatus = 0;
            return;
         } catch (Throwable var71) {
            var10000 = var71;
            var10001 = false;
            break label631;
         }
      }

      Throwable var80 = var10000;
      throw var80;
   }
}
