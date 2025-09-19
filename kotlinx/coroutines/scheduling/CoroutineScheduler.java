package kotlinx.coroutines.scheduling;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AbstractTimeSource;
import kotlinx.coroutines.AbstractTimeSourceKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.internal.ResizableAtomicArray;
import kotlinx.coroutines.internal.Symbol;

@Metadata(
   d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0000\u0018\u0000 X2\u00020\\2\u00020]:\u0003XYZB+\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0004H\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001d\u001a\u00020\n2\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b\u001f\u0010\u0011J\u0015\u0010!\u001a\b\u0018\u00010 R\u00020\u0000H\u0002¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0013H\u0082\b¢\u0006\u0004\b#\u0010\u0015J\u0010\u0010$\u001a\u00020\u0001H\u0082\b¢\u0006\u0004\b$\u0010\u0017J-\u0010&\u001a\u00020\u00132\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020\f¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u00020\u00132\n\u0010(\u001a\u00060\u0018j\u0002`\u0019H\u0016¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0001H\u0082\b¢\u0006\u0004\b-\u0010\u0017J\u001b\u0010/\u001a\u00020\u00012\n\u0010.\u001a\u00060 R\u00020\u0000H\u0002¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\b\u0018\u00010 R\u00020\u0000H\u0002¢\u0006\u0004\b1\u0010\"J\u0019\u00102\u001a\u00020\f2\n\u0010.\u001a\u00060 R\u00020\u0000¢\u0006\u0004\b2\u00103J)\u00106\u001a\u00020\u00132\n\u0010.\u001a\u00060 R\u00020\u00002\u0006\u00104\u001a\u00020\u00012\u0006\u00105\u001a\u00020\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0004H\u0082\b¢\u0006\u0004\b8\u0010,J\u0015\u00109\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\u00132\u0006\u0010;\u001a\u00020\u0004¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00132\u0006\u0010>\u001a\u00020\fH\u0002¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0013¢\u0006\u0004\bA\u0010\u0015J\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\fH\u0082\b¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010H\u001a\u00020\fH\u0002¢\u0006\u0004\bH\u0010EJ+\u0010I\u001a\u0004\u0018\u00010\n*\b\u0018\u00010 R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\bI\u0010JR\u0015\u0010\u0010\u001a\u00020\u00018Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bK\u0010\u0017R\u0014\u0010\u0002\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010LR\u0015\u0010\u001f\u001a\u00020\u00018Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010\u0017R\u0014\u0010O\u001a\u00020N8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010Q\u001a\u00020N8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bQ\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010RR\u0011\u0010S\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\bS\u0010ER\u0014\u0010\u0003\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010LR\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010TR\u001e\u0010V\u001a\f\u0012\b\u0012\u00060 R\u00020\u00000U8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bV\u0010W¨\u0006["},
   d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "Lkotlinx/coroutines/scheduling/Task;", "task", "", "addToGlobalQueue", "(Lkotlinx/coroutines/scheduling/Task;)Z", "state", "availableCpuPermits", "(J)I", "blockingTasks", "", "close", "()V", "createNewWorker", "()I", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lkotlinx/coroutines/scheduling/TaskContext;", "taskContext", "createTask", "(Ljava/lang/Runnable;Lkotlinx/coroutines/scheduling/TaskContext;)Lkotlinx/coroutines/scheduling/Task;", "createdWorkers", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "currentWorker", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "decrementBlockingTasks", "decrementCreatedWorkers", "tailDispatch", "dispatch", "(Ljava/lang/Runnable;Lkotlinx/coroutines/scheduling/TaskContext;Z)V", "command", "execute", "(Ljava/lang/Runnable;)V", "incrementBlockingTasks", "()J", "incrementCreatedWorkers", "worker", "parkedWorkersStackNextIndex", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;)I", "parkedWorkersStackPop", "parkedWorkersStackPush", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;)Z", "oldIndex", "newIndex", "parkedWorkersStackTopUpdate", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;II)V", "releaseCpuPermit", "runSafely", "(Lkotlinx/coroutines/scheduling/Task;)V", "timeout", "shutdown", "(J)V", "skipUnpark", "signalBlockingWork", "(Z)V", "signalCpuWork", "toString", "()Ljava/lang/String;", "tryAcquireCpuPermit", "()Z", "tryCreateWorker", "(J)Z", "tryUnpark", "submitToLocalQueue", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;Lkotlinx/coroutines/scheduling/Task;Z)Lkotlinx/coroutines/scheduling/Task;", "getAvailableCpuPermits", "I", "getCreatedWorkers", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "globalBlockingQueue", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "globalCpuQueue", "J", "isTerminated", "Ljava/lang/String;", "Lkotlinx/coroutines/internal/ResizableAtomicArray;", "workers", "Lkotlinx/coroutines/internal/ResizableAtomicArray;", "Companion", "Worker", "WorkerState", "kotlinx-coroutines-core", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CoroutineScheduler implements Executor, Closeable {
   private static final long BLOCKING_MASK = 4398044413952L;
   private static final int BLOCKING_SHIFT = 21;
   private static final int CLAIMED = 0;
   private static final long CPU_PERMITS_MASK = 9223367638808264704L;
   private static final int CPU_PERMITS_SHIFT = 42;
   private static final long CREATED_MASK = 2097151L;
   public static final Companion Companion;
   public static final int MAX_SUPPORTED_POOL_SIZE = 2097150;
   public static final int MIN_SUPPORTED_POOL_SIZE = 1;
   public static final Symbol NOT_IN_STACK;
   private static final int PARKED = -1;
   private static final long PARKED_INDEX_MASK = 2097151L;
   private static final long PARKED_VERSION_INC = 2097152L;
   private static final long PARKED_VERSION_MASK = -2097152L;
   private static final int TERMINATED = 1;
   private static final AtomicIntegerFieldUpdater _isTerminated$FU;
   static final AtomicLongFieldUpdater controlState$FU;
   private static final AtomicLongFieldUpdater parkedWorkersStack$FU;
   private volatile int _isTerminated;
   volatile long controlState;
   public final int corePoolSize;
   public final GlobalQueue globalBlockingQueue;
   public final GlobalQueue globalCpuQueue;
   public final long idleWorkerKeepAliveNs;
   public final int maxPoolSize;
   private volatile long parkedWorkersStack;
   public final String schedulerName;
   public final ResizableAtomicArray<Worker> workers;

   static {
      Class var0 = CoroutineScheduler.class;
      Companion = new Companion((DefaultConstructorMarker)null);
      NOT_IN_STACK = new Symbol("NOT_IN_STACK");
      parkedWorkersStack$FU = AtomicLongFieldUpdater.newUpdater(var0, "parkedWorkersStack");
      controlState$FU = AtomicLongFieldUpdater.newUpdater(var0, "controlState");
      _isTerminated$FU = AtomicIntegerFieldUpdater.newUpdater(var0, "_isTerminated");
   }

   public CoroutineScheduler(int var1, int var2, long var3, String var5) {
      this.corePoolSize = var1;
      this.maxPoolSize = var2;
      this.idleWorkerKeepAliveNs = var3;
      this.schedulerName = var5;
      boolean var7 = true;
      boolean var6;
      if (var1 >= 1) {
         var6 = true;
      } else {
         var6 = false;
      }

      StringBuilder var9;
      if (var6) {
         if (var2 >= var1) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (var6) {
            if (var2 <= 2097150) {
               var6 = true;
            } else {
               var6 = false;
            }

            if (var6) {
               boolean var8;
               if (var3 > 0L) {
                  var8 = var7;
               } else {
                  var8 = false;
               }

               if (var8) {
                  this.globalCpuQueue = new GlobalQueue();
                  this.globalBlockingQueue = new GlobalQueue();
                  this.parkedWorkersStack = 0L;
                  this.workers = new ResizableAtomicArray(var1 + 1);
                  this.controlState = (long)var1 << 42;
                  this._isTerminated = 0;
               } else {
                  var9 = new StringBuilder();
                  var9.append("Idle worker keep alive time ");
                  var9.append(var3);
                  var9.append(" must be positive");
                  throw new IllegalArgumentException(var9.toString().toString());
               }
            } else {
               var9 = new StringBuilder();
               var9.append("Max pool size ");
               var9.append(var2);
               var9.append(" should not exceed maximal supported number of threads 2097150");
               throw new IllegalArgumentException(var9.toString().toString());
            }
         } else {
            var9 = new StringBuilder();
            var9.append("Max pool size ");
            var9.append(var2);
            var9.append(" should be greater than or equals to core pool size ");
            var9.append(var1);
            throw new IllegalArgumentException(var9.toString().toString());
         }
      } else {
         var9 = new StringBuilder();
         var9.append("Core pool size ");
         var9.append(var1);
         var9.append(" should be at least 1");
         throw new IllegalArgumentException(var9.toString().toString());
      }
   }

   // $FF: synthetic method
   public CoroutineScheduler(int var1, int var2, long var3, String var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 4) != 0) {
         var3 = TasksKt.IDLE_WORKER_KEEP_ALIVE_NS;
      }

      if ((var6 & 8) != 0) {
         var5 = "DefaultDispatcher";
      }

      this(var1, var2, var3, var5);
   }

   private final boolean addToGlobalQueue(Task var1) {
      int var3 = var1.taskContext.getTaskMode();
      boolean var2 = true;
      if (var3 != 1) {
         var2 = false;
      }

      boolean var4;
      if (var2) {
         var4 = this.globalBlockingQueue.addLast(var1);
      } else {
         var4 = this.globalCpuQueue.addLast(var1);
      }

      return var4;
   }

   private final int blockingTasks(long var1) {
      return (int)((var1 & 4398044413952L) >> 21);
   }

   private final int createNewWorker() {
      ResizableAtomicArray var8 = this.workers;
      synchronized(var8){}

      Throwable var10000;
      label1187: {
         boolean var7;
         boolean var10001;
         try {
            var7 = this.isTerminated();
         } catch (Throwable var141) {
            var10000 = var141;
            var10001 = false;
            break label1187;
         }

         if (var7) {
            return -1;
         }

         long var5;
         try {
            var5 = this.controlState;
         } catch (Throwable var140) {
            var10000 = var140;
            var10001 = false;
            break label1187;
         }

         int var1 = (int)(var5 & 2097151L);
         int var3 = (int)((var5 & 4398044413952L) >> 21);
         boolean var2 = false;

         int var4;
         try {
            var3 = RangesKt.coerceAtLeast(var1 - var3, 0);
            var4 = this.corePoolSize;
         } catch (Throwable var139) {
            var10000 = var139;
            var10001 = false;
            break label1187;
         }

         if (var3 >= var4) {
            return 0;
         }

         try {
            var4 = this.maxPoolSize;
         } catch (Throwable var138) {
            var10000 = var138;
            var10001 = false;
            break label1187;
         }

         if (var1 >= var4) {
            return 0;
         }

         try {
            var4 = (int)(this.controlState & 2097151L) + 1;
         } catch (Throwable var137) {
            var10000 = var137;
            var10001 = false;
            break label1187;
         }

         boolean var142;
         label1160: {
            label1159: {
               if (var4 > 0) {
                  try {
                     if (this.workers.get(var4) == null) {
                        break label1159;
                     }
                  } catch (Throwable var136) {
                     var10000 = var136;
                     var10001 = false;
                     break label1187;
                  }
               }

               var142 = false;
               break label1160;
            }

            var142 = true;
         }

         IllegalArgumentException var143;
         if (var142) {
            label1188: {
               Worker var9;
               try {
                  var9 = new Worker(this, var4);
                  this.workers.setSynchronized(var4, var9);
               } catch (Throwable var134) {
                  var10000 = var134;
                  var10001 = false;
                  break label1188;
               }

               var142 = var2;

               label1144: {
                  try {
                     if (var4 != (int)(2097151L & controlState$FU.incrementAndGet(this))) {
                        break label1144;
                     }
                  } catch (Throwable var133) {
                     var10000 = var133;
                     var10001 = false;
                     break label1188;
                  }

                  var142 = true;
               }

               if (var142) {
                  label1136: {
                     try {
                        var9.start();
                     } catch (Throwable var131) {
                        var10000 = var131;
                        var10001 = false;
                        break label1136;
                     }

                     return var3 + 1;
                  }
               } else {
                  label1138:
                  try {
                     var143 = new IllegalArgumentException("Failed requirement.".toString());
                     throw var143;
                  } catch (Throwable var132) {
                     var10000 = var132;
                     var10001 = false;
                     break label1138;
                  }
               }
            }
         } else {
            label1151:
            try {
               var143 = new IllegalArgumentException("Failed requirement.".toString());
               throw var143;
            } catch (Throwable var135) {
               var10000 = var135;
               var10001 = false;
               break label1151;
            }
         }
      }

      Throwable var144 = var10000;
      throw var144;
   }

   private final int createdWorkers(long var1) {
      return (int)(var1 & 2097151L);
   }

   private final Worker currentWorker() {
      Thread var2 = Thread.currentThread();
      boolean var1 = var2 instanceof Worker;
      Worker var3 = null;
      Worker var4;
      if (var1) {
         var4 = (Worker)var2;
      } else {
         var4 = null;
      }

      if (var4 != null && Intrinsics.areEqual((Object)var4.this$0, (Object)this)) {
         var3 = var4;
      }

      return var3;
   }

   private final void decrementBlockingTasks() {
      controlState$FU.addAndGet(this, -2097152L);
   }

   private final int decrementCreatedWorkers() {
      return (int)(controlState$FU.getAndDecrement(this) & 2097151L);
   }

   // $FF: synthetic method
   public static void dispatch$default(CoroutineScheduler var0, Runnable var1, TaskContext var2, boolean var3, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = TasksKt.NonBlockingContext;
      }

      if ((var4 & 4) != 0) {
         var3 = false;
      }

      var0.dispatch(var1, var2, var3);
   }

   private final int getAvailableCpuPermits() {
      return (int)((this.controlState & 9223367638808264704L) >> 42);
   }

   private final int getCreatedWorkers() {
      return (int)(this.controlState & 2097151L);
   }

   private final long incrementBlockingTasks() {
      return controlState$FU.addAndGet(this, 2097152L);
   }

   private final int incrementCreatedWorkers() {
      return (int)(controlState$FU.incrementAndGet(this) & 2097151L);
   }

   private final int parkedWorkersStackNextIndex(Worker var1) {
      for(Object var3 = var1.getNextParkedWorker(); var3 != NOT_IN_STACK; var3 = var1.getNextParkedWorker()) {
         if (var3 == null) {
            return 0;
         }

         var1 = (Worker)var3;
         int var2 = var1.getIndexInArray();
         if (var2 != 0) {
            return var2;
         }
      }

      return -1;
   }

   private final Worker parkedWorkersStackPop() {
      int var1;
      long var2;
      Worker var4;
      do {
         var2 = this.parkedWorkersStack;
         var1 = (int)(2097151L & var2);
         var4 = (Worker)this.workers.get(var1);
         if (var4 == null) {
            return null;
         }

         var1 = this.parkedWorkersStackNextIndex(var4);
      } while(var1 < 0 || !parkedWorkersStack$FU.compareAndSet(this, var2, (long)var1 | 2097152L + var2 & -2097152L));

      var4.setNextParkedWorker(NOT_IN_STACK);
      return var4;
   }

   private final long releaseCpuPermit() {
      return controlState$FU.addAndGet(this, 4398046511104L);
   }

   private final void signalBlockingWork(boolean var1) {
      long var2 = controlState$FU.addAndGet(this, 2097152L);
      if (!var1) {
         if (!this.tryUnpark()) {
            if (!this.tryCreateWorker(var2)) {
               this.tryUnpark();
            }
         }
      }
   }

   private final Task submitToLocalQueue(Worker var1, Task var2, boolean var3) {
      if (var1 == null) {
         return var2;
      } else if (var1.state == CoroutineScheduler.WorkerState.TERMINATED) {
         return var2;
      } else if (var2.taskContext.getTaskMode() == 0 && var1.state == CoroutineScheduler.WorkerState.BLOCKING) {
         return var2;
      } else {
         var1.mayHaveLocalTasks = true;
         return var1.localQueue.add(var2, var3);
      }
   }

   private final boolean tryAcquireCpuPermit() {
      long var1;
      do {
         var1 = this.controlState;
         if ((int)((9223367638808264704L & var1) >> 42) == 0) {
            return false;
         }
      } while(!controlState$FU.compareAndSet(this, var1, var1 - 4398046511104L));

      return true;
   }

   private final boolean tryCreateWorker(long var1) {
      if (RangesKt.coerceAtLeast((int)(2097151L & var1) - (int)((var1 & 4398044413952L) >> 21), 0) < this.corePoolSize) {
         int var3 = this.createNewWorker();
         if (var3 == 1 && this.corePoolSize > 1) {
            this.createNewWorker();
         }

         if (var3 > 0) {
            return true;
         }
      }

      return false;
   }

   // $FF: synthetic method
   static boolean tryCreateWorker$default(CoroutineScheduler var0, long var1, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.controlState;
      }

      return var0.tryCreateWorker(var1);
   }

   private final boolean tryUnpark() {
      Worker var1;
      do {
         var1 = this.parkedWorkersStackPop();
         if (var1 == null) {
            return false;
         }
      } while(!CoroutineScheduler.Worker.workerCtl$FU.compareAndSet(var1, -1, 0));

      LockSupport.unpark((Thread)var1);
      return true;
   }

   public final int availableCpuPermits(long var1) {
      return (int)((var1 & 9223367638808264704L) >> 42);
   }

   public void close() {
      this.shutdown(10000L);
   }

   public final Task createTask(Runnable var1, TaskContext var2) {
      long var3 = TasksKt.schedulerTimeSource.nanoTime();
      if (var1 instanceof Task) {
         Task var5 = (Task)var1;
         var5.submissionTime = var3;
         var5.taskContext = var2;
         return var5;
      } else {
         return (Task)(new TaskImpl(var1, var3, var2));
      }
   }

   public final void dispatch(Runnable var1, TaskContext var2, boolean var3) {
      AbstractTimeSource var4 = AbstractTimeSourceKt.getTimeSource();
      if (var4 != null) {
         var4.trackTask();
      }

      Task var5 = this.createTask(var1, var2);
      Worker var6 = this.currentWorker();
      Task var7 = this.submitToLocalQueue(var6, var5, var3);
      if (var7 != null && !this.addToGlobalQueue(var7)) {
         throw new RejectedExecutionException(Intrinsics.stringPlus(this.schedulerName, " was terminated"));
      } else {
         if (var3 && var6 != null) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var5.taskContext.getTaskMode() == 0) {
            if (var3) {
               return;
            }

            this.signalCpuWork();
         } else {
            this.signalBlockingWork(var3);
         }

      }
   }

   public void execute(Runnable var1) {
      dispatch$default(this, var1, (TaskContext)null, false, 6, (Object)null);
   }

   public final boolean isTerminated() {
      return (boolean)this._isTerminated;
   }

   public final boolean parkedWorkersStackPush(Worker var1) {
      if (var1.getNextParkedWorker() != NOT_IN_STACK) {
         return false;
      } else {
         int var3;
         long var5;
         do {
            var5 = this.parkedWorkersStack;
            int var4 = (int)(2097151L & var5);
            var3 = var1.getIndexInArray();
            if (DebugKt.getASSERTIONS_ENABLED()) {
               boolean var2;
               if (var3 != 0) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (!var2) {
                  throw new AssertionError();
               }
            }

            var1.setNextParkedWorker(this.workers.get(var4));
         } while(!parkedWorkersStack$FU.compareAndSet(this, var5, (long)var3 | 2097152L + var5 & -2097152L));

         return true;
      }
   }

   public final void parkedWorkersStackTopUpdate(Worker var1, int var2, int var3) {
      int var4;
      long var6;
      do {
         var6 = this.parkedWorkersStack;
         int var5 = (int)(2097151L & var6);
         var4 = var5;
         if (var5 == var2) {
            if (var3 == 0) {
               var4 = this.parkedWorkersStackNextIndex(var1);
            } else {
               var4 = var3;
            }
         }
      } while(var4 < 0 || !parkedWorkersStack$FU.compareAndSet(this, var6, 2097152L + var6 & -2097152L | (long)var4));

   }

   public final void runSafely(Task var1) {
      AbstractTimeSource var11;
      label89: {
         AbstractTimeSource var12;
         try {
            var1.run();
         } catch (Throwable var9) {
            Throwable var10 = var9;
            boolean var5 = false;

            try {
               var5 = true;
               Thread var2 = Thread.currentThread();
               var2.getUncaughtExceptionHandler().uncaughtException(var2, var10);
               var5 = false;
            } finally {
               if (var5) {
                  var11 = AbstractTimeSourceKt.getTimeSource();
                  if (var11 != null) {
                     var11.unTrackTask();
                  }

               }
            }

            var12 = AbstractTimeSourceKt.getTimeSource();
            var11 = var12;
            if (var12 == null) {
               return;
            }
            break label89;
         }

         var12 = AbstractTimeSourceKt.getTimeSource();
         var11 = var12;
         if (var12 == null) {
            return;
         }
      }

      var11.unTrackTask();
   }

   public final void shutdown(long var1) {
      AtomicIntegerFieldUpdater var9 = _isTerminated$FU;
      boolean var5 = false;
      if (var9.compareAndSet(this, 0, 1)) {
         Worker var11 = this.currentWorker();
         ResizableAtomicArray var16 = this.workers;
         synchronized(var16){}
         boolean var13 = false;

         long var7;
         try {
            var13 = true;
            var7 = this.controlState;
            var13 = false;
         } finally {
            if (var13) {
               ;
            }
         }

         int var6 = (int)(var7 & 2097151L);
         if (1 <= var6) {
            int var3 = 1;

            while(true) {
               Object var17 = this.workers.get(var3);
               Intrinsics.checkNotNull(var17);
               Worker var10 = (Worker)var17;
               if (var10 != var11) {
                  while(var10.isAlive()) {
                     LockSupport.unpark((Thread)var10);
                     var10.join(var1);
                  }

                  WorkerState var18 = var10.state;
                  if (DebugKt.getASSERTIONS_ENABLED()) {
                     boolean var4;
                     if (var18 == CoroutineScheduler.WorkerState.TERMINATED) {
                        var4 = true;
                     } else {
                        var4 = false;
                     }

                     if (!var4) {
                        throw new AssertionError();
                     }
                  }

                  var10.localQueue.offloadAllWorkTo(this.globalBlockingQueue);
               }

               if (var3 == var6) {
                  break;
               }

               ++var3;
            }
         }

         this.globalBlockingQueue.close();
         this.globalCpuQueue.close();

         while(true) {
            Task var19;
            if (var11 == null) {
               var19 = null;
            } else {
               var19 = var11.findTask(true);
            }

            Task var20 = var19;
            if (var19 == null) {
               var19 = (Task)this.globalCpuQueue.removeFirstOrNull();
               var20 = var19;
               if (var19 == null) {
                  var19 = (Task)this.globalBlockingQueue.removeFirstOrNull();
                  var20 = var19;
                  if (var19 == null) {
                     if (var11 != null) {
                        var11.tryReleaseCpu(CoroutineScheduler.WorkerState.TERMINATED);
                     }

                     if (DebugKt.getASSERTIONS_ENABLED()) {
                        boolean var15 = var5;
                        if ((int)((this.controlState & 9223367638808264704L) >> 42) == this.corePoolSize) {
                           var15 = true;
                        }

                        if (!var15) {
                           throw new AssertionError();
                        }
                     }

                     this.parkedWorkersStack = 0L;
                     this.controlState = 0L;
                     return;
                  }
               }
            }

            this.runSafely(var20);
         }
      }
   }

   public final void signalCpuWork() {
      if (!this.tryUnpark()) {
         if (!tryCreateWorker$default(this, 0L, 1, (Object)null)) {
            this.tryUnpark();
         }
      }
   }

   public String toString() {
      ArrayList var16 = new ArrayList();
      int var12 = this.workers.currentLength();
      int var6 = 0;
      int var5 = 0;
      int var4 = 0;
      int var3 = 0;
      int var2 = 0;

      int var10;
      StringBuilder var21;
      for(int var1 = 1; var1 < var12; var2 = var10) {
         Worker var17 = (Worker)this.workers.get(var1);
         int var7;
         int var8;
         int var9;
         if (var17 == null) {
            var10 = var2;
            var9 = var4;
            var8 = var5;
            var7 = var6;
         } else {
            int var13 = var17.localQueue.getSize$kotlinx_coroutines_core();
            WorkerState var19 = var17.state;
            var7 = CoroutineScheduler.WhenMappings.$EnumSwitchMapping$0[var19.ordinal()];
            if (var7 != 1) {
               StringBuilder var18;
               Collection var20;
               if (var7 != 2) {
                  if (var7 != 3) {
                     if (var7 != 4) {
                        if (var7 != 5) {
                           var7 = var6;
                           var8 = var5;
                           var9 = var4;
                           var10 = var2;
                        } else {
                           var10 = var2 + 1;
                           var7 = var6;
                           var8 = var5;
                           var9 = var4;
                        }
                     } else {
                        int var11 = var3 + 1;
                        var7 = var6;
                        var8 = var5;
                        var9 = var4;
                        var3 = var11;
                        var10 = var2;
                        if (var13 > 0) {
                           var20 = (Collection)var16;
                           var18 = new StringBuilder();
                           var18.append(var13);
                           var18.append('d');
                           var20.add(var18.toString());
                           var7 = var6;
                           var8 = var5;
                           var9 = var4;
                           var3 = var11;
                           var10 = var2;
                        }
                     }
                  } else {
                     var7 = var6 + 1;
                     Collection var22 = (Collection)var16;
                     var21 = new StringBuilder();
                     var21.append(var13);
                     var21.append('c');
                     var22.add(var21.toString());
                     var8 = var5;
                     var9 = var4;
                     var10 = var2;
                  }
               } else {
                  var8 = var5 + 1;
                  var20 = (Collection)var16;
                  var18 = new StringBuilder();
                  var18.append(var13);
                  var18.append('b');
                  var20.add(var18.toString());
                  var7 = var6;
                  var9 = var4;
                  var10 = var2;
               }
            } else {
               var9 = var4 + 1;
               var7 = var6;
               var8 = var5;
               var10 = var2;
            }
         }

         ++var1;
         var6 = var7;
         var5 = var8;
         var4 = var9;
      }

      long var14 = this.controlState;
      var21 = new StringBuilder();
      var21.append(this.schedulerName);
      var21.append('@');
      var21.append(DebugStringsKt.getHexAddress(this));
      var21.append("[Pool Size {core = ");
      var21.append(this.corePoolSize);
      var21.append(", max = ");
      var21.append(this.maxPoolSize);
      var21.append("}, Worker States {CPU = ");
      var21.append(var6);
      var21.append(", blocking = ");
      var21.append(var5);
      var21.append(", parked = ");
      var21.append(var4);
      var21.append(", dormant = ");
      var21.append(var3);
      var21.append(", terminated = ");
      var21.append(var2);
      var21.append("}, running workers queues = ");
      var21.append(var16);
      var21.append(", global CPU queue size = ");
      var21.append(this.globalCpuQueue.getSize());
      var21.append(", global blocking queue size = ");
      var21.append(this.globalBlockingQueue.getSize());
      var21.append(", Control State {created workers= ");
      var21.append((int)(2097151L & var14));
      var21.append(", blocking tasks = ");
      var21.append((int)((4398044413952L & var14) >> 21));
      var21.append(", CPUs acquired = ");
      var21.append(this.corePoolSize - (int)((9223367638808264704L & var14) >> 42));
      var21.append("}]");
      return var21.toString();
   }

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"},
      d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Companion;", "", "()V", "BLOCKING_MASK", "", "BLOCKING_SHIFT", "", "CLAIMED", "CPU_PERMITS_MASK", "CPU_PERMITS_SHIFT", "CREATED_MASK", "MAX_SUPPORTED_POOL_SIZE", "MIN_SUPPORTED_POOL_SIZE", "NOT_IN_STACK", "Lkotlinx/coroutines/internal/Symbol;", "PARKED", "PARKED_INDEX_MASK", "PARKED_VERSION_INC", "PARKED_VERSION_MASK", "TERMINATED", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[CoroutineScheduler.WorkerState.values().length];
         var0[CoroutineScheduler.WorkerState.PARKING.ordinal()] = 1;
         var0[CoroutineScheduler.WorkerState.BLOCKING.ordinal()] = 2;
         var0[CoroutineScheduler.WorkerState.CPU_ACQUIRED.ordinal()] = 3;
         var0[CoroutineScheduler.WorkerState.DORMANT.ordinal()] = 4;
         var0[CoroutineScheduler.WorkerState.TERMINATED.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
      }
   }

   @Metadata(
      d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\b\u0080\u0004\u0018\u00002\u00020GB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0015\u0010\tJ\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u001cJ\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\u001cJ\u000f\u0010!\u001a\u00020\u000fH\u0002¢\u0006\u0004\b!\u0010\u0017J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u001cJ\u0015\u0010%\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u0004\u0018\u00010\u000b2\u0006\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010\u0012J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u001cR*\u0010*\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00018\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\tR\u0014\u00100\u001a\u00020/8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00102\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R$\u00108\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0016\u0010>\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010+R\u0012\u0010B\u001a\u00020?8Æ\u0002¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020#8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u00106¨\u0006F"},
      d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "", "index", "<init>", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;I)V", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;)V", "taskMode", "", "afterTask", "(I)V", "beforeTask", "Lkotlinx/coroutines/scheduling/Task;", "task", "executeTask", "(Lkotlinx/coroutines/scheduling/Task;)V", "", "scanLocalQueue", "findAnyTask", "(Z)Lkotlinx/coroutines/scheduling/Task;", "findTask", "mode", "idleReset", "inStack", "()Z", "upperBound", "nextInt", "(I)I", "park", "()V", "pollGlobalQueues", "()Lkotlinx/coroutines/scheduling/Task;", "run", "runWorker", "tryAcquireCpuPermit", "tryPark", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "newState", "tryReleaseCpu", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;)Z", "blockingOnly", "trySteal", "tryTerminateWorker", "indexInArray", "I", "getIndexInArray", "()I", "setIndexInArray", "Lkotlinx/coroutines/scheduling/WorkQueue;", "localQueue", "Lkotlinx/coroutines/scheduling/WorkQueue;", "mayHaveLocalTasks", "Z", "", "minDelayUntilStealableTaskNs", "J", "", "nextParkedWorker", "Ljava/lang/Object;", "getNextParkedWorker", "()Ljava/lang/Object;", "setNextParkedWorker", "(Ljava/lang/Object;)V", "rngState", "Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "getScheduler", "()Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "scheduler", "state", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "terminationDeadline", "kotlinx-coroutines-core", "Ljava/lang/Thread;"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class Worker extends Thread {
      static final AtomicIntegerFieldUpdater workerCtl$FU = AtomicIntegerFieldUpdater.newUpdater(Worker.class, "workerCtl");
      private volatile int indexInArray;
      public final WorkQueue localQueue;
      public boolean mayHaveLocalTasks;
      private long minDelayUntilStealableTaskNs;
      private volatile Object nextParkedWorker;
      private int rngState;
      public WorkerState state;
      private long terminationDeadline;
      final CoroutineScheduler this$0;
      volatile int workerCtl;

      private Worker(CoroutineScheduler var1) {
         this.this$0 = var1;
         this.setDaemon(true);
         this.localQueue = new WorkQueue();
         this.state = CoroutineScheduler.WorkerState.DORMANT;
         this.workerCtl = 0;
         this.nextParkedWorker = CoroutineScheduler.NOT_IN_STACK;
         this.rngState = Random.Default.nextInt();
      }

      public Worker(CoroutineScheduler var1, int var2) {
         this(var1);
         this.this$0 = var1;
         this.setIndexInArray(var2);
      }

      private final void afterTask(int var1) {
         if (var1 != 0) {
            CoroutineScheduler var2 = this.this$0;
            CoroutineScheduler.controlState$FU.addAndGet(var2, -2097152L);
            WorkerState var4 = this.state;
            if (var4 != CoroutineScheduler.WorkerState.TERMINATED) {
               if (DebugKt.getASSERTIONS_ENABLED()) {
                  boolean var3;
                  if (var4 == CoroutineScheduler.WorkerState.BLOCKING) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  if (!var3) {
                     throw new AssertionError();
                  }
               }

               this.state = CoroutineScheduler.WorkerState.DORMANT;
            }

         }
      }

      private final void beforeTask(int var1) {
         if (var1 != 0) {
            if (this.tryReleaseCpu(CoroutineScheduler.WorkerState.BLOCKING)) {
               this.this$0.signalCpuWork();
            }

         }
      }

      private final void executeTask(Task var1) {
         int var2 = var1.taskContext.getTaskMode();
         this.idleReset(var2);
         this.beforeTask(var2);
         this.this$0.runSafely(var1);
         this.afterTask(var2);
      }

      private final Task findAnyTask(boolean var1) {
         Task var3;
         if (var1) {
            boolean var2;
            if (this.nextInt(this.this$0.corePoolSize * 2) == 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2) {
               var3 = this.pollGlobalQueues();
               if (var3 != null) {
                  return var3;
               }
            }

            var3 = this.localQueue.poll();
            if (var3 != null) {
               return var3;
            }

            if (!var2) {
               var3 = this.pollGlobalQueues();
               if (var3 != null) {
                  return var3;
               }
            }
         } else {
            Task var4 = this.pollGlobalQueues();
            var3 = var4;
            if (var4 != null) {
               return var3;
            }
         }

         var3 = this.trySteal(false);
         return var3;
      }

      private final void idleReset(int var1) {
         this.terminationDeadline = 0L;
         if (this.state == CoroutineScheduler.WorkerState.PARKING) {
            if (DebugKt.getASSERTIONS_ENABLED()) {
               boolean var2 = true;
               boolean var3;
               if (var1 == 1) {
                  var3 = var2;
               } else {
                  var3 = false;
               }

               if (!var3) {
                  throw new AssertionError();
               }
            }

            this.state = CoroutineScheduler.WorkerState.BLOCKING;
         }

      }

      private final boolean inStack() {
         boolean var1;
         if (this.nextParkedWorker != CoroutineScheduler.NOT_IN_STACK) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private final void park() {
         if (this.terminationDeadline == 0L) {
            this.terminationDeadline = System.nanoTime() + this.this$0.idleWorkerKeepAliveNs;
         }

         LockSupport.parkNanos(this.this$0.idleWorkerKeepAliveNs);
         if (System.nanoTime() - this.terminationDeadline >= 0L) {
            this.terminationDeadline = 0L;
            this.tryTerminateWorker();
         }

      }

      private final Task pollGlobalQueues() {
         Task var1;
         Task var2;
         if (this.nextInt(2) == 0) {
            var2 = (Task)this.this$0.globalCpuQueue.removeFirstOrNull();
            var1 = var2;
            if (var2 == null) {
               var1 = (Task)this.this$0.globalBlockingQueue.removeFirstOrNull();
            }

            return var1;
         } else {
            var2 = (Task)this.this$0.globalBlockingQueue.removeFirstOrNull();
            var1 = var2;
            if (var2 == null) {
               var1 = (Task)this.this$0.globalCpuQueue.removeFirstOrNull();
            }

            return var1;
         }
      }

      private final void runWorker() {
         label28:
         while(true) {
            boolean var1 = false;

            while(!this.this$0.isTerminated() && this.state != CoroutineScheduler.WorkerState.TERMINATED) {
               Task var2 = this.findTask(this.mayHaveLocalTasks);
               if (var2 != null) {
                  this.minDelayUntilStealableTaskNs = 0L;
                  this.executeTask(var2);
                  continue label28;
               }

               this.mayHaveLocalTasks = false;
               if (this.minDelayUntilStealableTaskNs != 0L) {
                  if (var1) {
                     this.tryReleaseCpu(CoroutineScheduler.WorkerState.PARKING);
                     Thread.interrupted();
                     LockSupport.parkNanos(this.minDelayUntilStealableTaskNs);
                     this.minDelayUntilStealableTaskNs = 0L;
                     continue label28;
                  }

                  var1 = true;
               } else {
                  this.tryPark();
               }
            }

            this.tryReleaseCpu(CoroutineScheduler.WorkerState.TERMINATED);
            return;
         }
      }

      private final boolean tryAcquireCpuPermit() {
         WorkerState var6 = this.state;
         WorkerState var5 = CoroutineScheduler.WorkerState.CPU_ACQUIRED;
         boolean var2 = false;
         if (var6 != var5) {
            CoroutineScheduler var7 = this.this$0;

            boolean var1;
            while(true) {
               long var3 = var7.controlState;
               if ((int)((9223367638808264704L & var3) >> 42) == 0) {
                  var1 = false;
                  break;
               }

               if (CoroutineScheduler.controlState$FU.compareAndSet(var7, var3, var3 - 4398046511104L)) {
                  var1 = true;
                  break;
               }
            }

            if (!var1) {
               return var2;
            }

            this.state = CoroutineScheduler.WorkerState.CPU_ACQUIRED;
         }

         var2 = true;
         return var2;
      }

      private final void tryPark() {
         if (!this.inStack()) {
            this.this$0.parkedWorkersStackPush(this);
         } else {
            if (DebugKt.getASSERTIONS_ENABLED()) {
               boolean var1;
               if (this.localQueue.getSize$kotlinx_coroutines_core() == 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (!var1) {
                  throw new AssertionError();
               }
            }

            this.workerCtl = -1;

            while(this.inStack() && this.workerCtl == -1 && !this.this$0.isTerminated() && this.state != CoroutineScheduler.WorkerState.TERMINATED) {
               this.tryReleaseCpu(CoroutineScheduler.WorkerState.PARKING);
               Thread.interrupted();
               this.park();
            }

         }
      }

      private final Task trySteal(boolean var1) {
         if (DebugKt.getASSERTIONS_ENABLED()) {
            boolean var2;
            if (this.localQueue.getSize$kotlinx_coroutines_core() == 0) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var2) {
               throw new AssertionError();
            }
         }

         int var6 = (int)(this.this$0.controlState & 2097151L);
         if (var6 < 2) {
            return null;
         } else {
            int var4 = this.nextInt(var6);
            CoroutineScheduler var12 = this.this$0;
            long var7 = Long.MAX_VALUE;
            int var3 = 0;

            while(var3 < var6) {
               int var5 = var3 + 1;
               var3 = var4 + 1;
               int var13 = var3;
               if (var3 > var6) {
                  var13 = 1;
               }

               Worker var11 = (Worker)var12.workers.get(var13);
               var4 = var13;
               var3 = var5;
               if (var11 != null) {
                  var4 = var13;
                  var3 = var5;
                  if (var11 != this) {
                     if (DebugKt.getASSERTIONS_ENABLED()) {
                        boolean var14;
                        if (this.localQueue.getSize$kotlinx_coroutines_core() == 0) {
                           var14 = true;
                        } else {
                           var14 = false;
                        }

                        if (!var14) {
                           throw new AssertionError();
                        }
                     }

                     long var9;
                     if (var1) {
                        var9 = this.localQueue.tryStealBlockingFrom(var11.localQueue);
                     } else {
                        var9 = this.localQueue.tryStealFrom(var11.localQueue);
                     }

                     if (var9 == -1L) {
                        return this.localQueue.poll();
                     }

                     var4 = var13;
                     var3 = var5;
                     if (var9 > 0L) {
                        var7 = Math.min(var7, var9);
                        var4 = var13;
                        var3 = var5;
                     }
                  }
               }
            }

            if (var7 == Long.MAX_VALUE) {
               var7 = 0L;
            }

            this.minDelayUntilStealableTaskNs = var7;
            return null;
         }
      }

      private final void tryTerminateWorker() {
         ResizableAtomicArray var4 = this.this$0.workers;
         CoroutineScheduler var5 = this.this$0;
         synchronized(var4){}

         Throwable var10000;
         label392: {
            boolean var3;
            boolean var10001;
            try {
               var3 = var5.isTerminated();
            } catch (Throwable var48) {
               var10000 = var48;
               var10001 = false;
               break label392;
            }

            if (var3) {
               return;
            }

            int var1;
            int var2;
            try {
               var1 = (int)(var5.controlState & 2097151L);
               var2 = var5.corePoolSize;
            } catch (Throwable var47) {
               var10000 = var47;
               var10001 = false;
               break label392;
            }

            if (var1 <= var2) {
               return;
            }

            try {
               var3 = workerCtl$FU.compareAndSet(this, -1, 1);
            } catch (Throwable var46) {
               var10000 = var46;
               var10001 = false;
               break label392;
            }

            if (!var3) {
               return;
            }

            try {
               var1 = this.getIndexInArray();
               this.setIndexInArray(0);
               var5.parkedWorkersStackTopUpdate(this, var1, 0);
               var2 = (int)(CoroutineScheduler.controlState$FU.getAndDecrement(var5) & 2097151L);
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label392;
            }

            if (var2 != var1) {
               try {
                  Object var6 = var5.workers.get(var2);
                  Intrinsics.checkNotNull(var6);
                  Worker var51 = (Worker)var6;
                  var5.workers.setSynchronized(var1, var51);
                  var51.setIndexInArray(var1);
                  var5.parkedWorkersStackTopUpdate(var51, var2, var1);
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label392;
               }
            }

            try {
               var5.workers.setSynchronized(var2, (Object)null);
               Unit var50 = Unit.INSTANCE;
            } catch (Throwable var43) {
               var10000 = var43;
               var10001 = false;
               break label392;
            }

            this.state = CoroutineScheduler.WorkerState.TERMINATED;
            return;
         }

         Throwable var49 = var10000;
         throw var49;
      }

      public final Task findTask(boolean var1) {
         if (this.tryAcquireCpuPermit()) {
            return this.findAnyTask(var1);
         } else {
            Task var2;
            Task var3;
            if (var1) {
               var3 = this.localQueue.poll();
               var2 = var3;
               if (var3 == null) {
                  var2 = (Task)this.this$0.globalBlockingQueue.removeFirstOrNull();
               }
            } else {
               var2 = (Task)this.this$0.globalBlockingQueue.removeFirstOrNull();
            }

            var3 = var2;
            if (var2 == null) {
               var3 = this.trySteal(true);
            }

            return var3;
         }
      }

      public final int getIndexInArray() {
         return this.indexInArray;
      }

      public final Object getNextParkedWorker() {
         return this.nextParkedWorker;
      }

      public final CoroutineScheduler getScheduler() {
         return access$getThis$0$p(this);
      }

      public final int nextInt(int var1) {
         int var2 = this.rngState;
         var2 ^= var2 << 13;
         var2 ^= var2 >> 17;
         var2 ^= var2 << 5;
         this.rngState = var2;
         int var3 = var1 - 1;
         return (var3 & var1) == 0 ? var2 & var3 : (var2 & Integer.MAX_VALUE) % var1;
      }

      public void run() {
         this.runWorker();
      }

      public final void setIndexInArray(int var1) {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.this$0.schedulerName);
         var3.append("-worker-");
         String var2;
         if (var1 == 0) {
            var2 = "TERMINATED";
         } else {
            var2 = String.valueOf(var1);
         }

         var3.append(var2);
         this.setName(var3.toString());
         this.indexInArray = var1;
      }

      public final void setNextParkedWorker(Object var1) {
         this.nextParkedWorker = var1;
      }

      public final boolean tryReleaseCpu(WorkerState var1) {
         WorkerState var3 = this.state;
         boolean var2;
         if (var3 == CoroutineScheduler.WorkerState.CPU_ACQUIRED) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            CoroutineScheduler var4 = this.this$0;
            CoroutineScheduler.controlState$FU.addAndGet(var4, 4398046511104L);
         }

         if (var3 != var1) {
            this.state = var1;
         }

         return var2;
      }
   }

   @Metadata(
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"},
      d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "(Ljava/lang/String;I)V", "CPU_ACQUIRED", "BLOCKING", "PARKING", "DORMANT", "TERMINATED", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static enum WorkerState {
      private static final WorkerState[] $VALUES = $values();
      BLOCKING,
      CPU_ACQUIRED,
      DORMANT,
      PARKING,
      TERMINATED;

      // $FF: synthetic method
      private static final WorkerState[] $values() {
         return new WorkerState[]{CPU_ACQUIRED, BLOCKING, PARKING, DORMANT, TERMINATED};
      }
   }
}
