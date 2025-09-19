package io.netty.channel.kqueue;

import io.netty.channel.EventLoopGroup;
import io.netty.channel.SelectStrategy;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.IovArray;
import io.netty.util.IntSupplier;
import io.netty.util.concurrent.RejectedExecutionHandler;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

final class KQueueEventLoop extends SingleThreadEventLoop {
   static final boolean $assertionsDisabled = false;
   private static final int KQUEUE_WAKE_UP_IDENT = 0;
   private static final AtomicIntegerFieldUpdater<KQueueEventLoop> WAKEN_UP_UPDATER;
   private static final InternalLogger logger;
   private final boolean allowGrowing;
   private final KQueueEventArray changeList;
   private final KQueueEventArray eventList;
   private volatile int ioRatio = 50;
   private final IovArray iovArray = new IovArray();
   private final NativeLongArray jniChannelPointers;
   private final FileDescriptor kqueueFd;
   private final Callable<Integer> pendingTasksCallable = new Callable<Integer>(this) {
      final KQueueEventLoop this$0;

      {
         this.this$0 = var1;
      }

      public Integer call() throws Exception {
         return this.this$0.pendingTasks();
      }
   };
   private final IntSupplier selectNowSupplier = new IntSupplier(this) {
      final KQueueEventLoop this$0;

      {
         this.this$0 = var1;
      }

      public int get() throws Exception {
         return this.this$0.kqueueWaitNow();
      }
   };
   private final SelectStrategy selectStrategy;
   private volatile int wakenUp;

   static {
      Class var0 = KQueueEventLoop.class;
      logger = InternalLoggerFactory.getInstance(var0);
      WAKEN_UP_UPDATER = AtomicIntegerFieldUpdater.newUpdater(var0, "wakenUp");
      KQueue.ensureAvailability();
   }

   KQueueEventLoop(EventLoopGroup var1, Executor var2, int var3, SelectStrategy var4, RejectedExecutionHandler var5) {
      super(var1, var2, false, DEFAULT_MAX_PENDING_TASKS, var5);
      this.selectStrategy = (SelectStrategy)ObjectUtil.checkNotNull(var4, "strategy");
      FileDescriptor var6 = Native.newKQueue();
      this.kqueueFd = var6;
      if (var3 == 0) {
         this.allowGrowing = true;
         var3 = 4096;
      } else {
         this.allowGrowing = false;
      }

      this.changeList = new KQueueEventArray(var3);
      this.eventList = new KQueueEventArray(var3);
      this.jniChannelPointers = new NativeLongArray(4096);
      var3 = Native.keventAddUserEvent(var6.intValue(), 0);
      if (var3 < 0) {
         this.cleanup();
         StringBuilder var7 = new StringBuilder();
         var7.append("kevent failed to add user event with errno: ");
         var7.append(-var3);
         throw new IllegalStateException(var7.toString());
      }
   }

   private void closeAll() {
      try {
         this.kqueueWaitNow();
      } catch (IOException var2) {
      }

   }

   private void deleteJniChannelPointers() {
      if (!this.jniChannelPointers.isEmpty()) {
         KQueueEventArray.deleteGlobalRefs(this.jniChannelPointers.memoryAddress(), this.jniChannelPointers.memoryAddressEnd());
         this.jniChannelPointers.clear();
      }

   }

   private static void handleLoopException(Throwable var0) {
      logger.warn("Unexpected exception in the selector loop.", var0);

      try {
         Thread.sleep(1000L);
      } catch (InterruptedException var1) {
      }

   }

   private int kqueueWait(int var1, int var2) throws IOException {
      this.deleteJniChannelPointers();
      var1 = Native.keventWait(this.kqueueFd.intValue(), this.changeList, this.eventList, var1, var2);
      this.changeList.clear();
      return var1;
   }

   private int kqueueWait(boolean var1) throws IOException {
      if (var1 && this.hasTasks()) {
         return this.kqueueWaitNow();
      } else {
         long var3 = this.delayNanos(System.nanoTime());
         int var2 = (int)Math.min(var3 / 1000000000L, 2147483647L);
         return this.kqueueWait(var2, (int)Math.min(var3 - (long)var2 * 1000000000L, 2147483647L));
      }
   }

   private int kqueueWaitNow() throws IOException {
      return this.kqueueWait(0, 0);
   }

   private void processReady(int var1) {
      for(int var3 = 0; var3 < var1; ++var3) {
         short var2 = this.eventList.filter(var3);
         short var4 = this.eventList.flags(var3);
         if (var2 != Native.EVFILT_USER && (Native.EV_ERROR & var4) == 0) {
            AbstractKQueueChannel var5 = this.eventList.channel(var3);
            if (var5 == null) {
               logger.warn("events[{}]=[{}, {}] had no channel!", var3, this.eventList.fd(var3), var2);
            } else {
               AbstractKQueueChannel.AbstractKQueueUnsafe var6 = (AbstractKQueueChannel.AbstractKQueueUnsafe)var5.unsafe();
               if (var2 == Native.EVFILT_WRITE) {
                  var6.writeReady();
               } else if (var2 == Native.EVFILT_READ) {
                  var6.readReady(this.eventList.data(var3));
               } else if (var2 == Native.EVFILT_SOCK && (this.eventList.fflags(var3) & Native.NOTE_RDHUP) != 0) {
                  var6.readEOF();
               }

               if ((Native.EV_EOF & var4) != 0) {
                  var6.readEOF();
               }
            }
         }
      }

   }

   private void wakeup() {
      Native.keventTriggerUserEvent(this.kqueueFd.intValue(), 0);
   }

   IovArray cleanArray() {
      this.iovArray.clear();
      return this.iovArray;
   }

   protected void cleanup() {
      try {
         this.kqueueFd.close();
      } catch (IOException var4) {
         logger.warn("Failed to close the kqueue fd.", (Throwable)var4);
      } finally {
         this.deleteJniChannelPointers();
         this.jniChannelPointers.free();
         this.changeList.free();
         this.eventList.free();
      }

   }

   void evSet(AbstractKQueueChannel var1, short var2, short var3, int var4) {
      this.changeList.evSet(var1, var2, var3, var4);
   }

   public int getIoRatio() {
      return this.ioRatio;
   }

   protected Queue<Runnable> newTaskQueue(int var1) {
      Queue var2;
      if (var1 == Integer.MAX_VALUE) {
         var2 = PlatformDependent.newMpscQueue();
      } else {
         var2 = PlatformDependent.newMpscQueue(var1);
      }

      return var2;
   }

   public int pendingTasks() {
      int var1;
      if (this.inEventLoop()) {
         var1 = super.pendingTasks();
      } else {
         var1 = (Integer)this.submit(this.pendingTasksCallable).syncUninterruptibly().getNow();
      }

      return var1;
   }

   void remove(AbstractKQueueChannel var1) throws IOException {
      if (var1.jniSelfPtr != 0L) {
         this.jniChannelPointers.add(var1.jniSelfPtr);
         var1.jniSelfPtr = 0L;
      }
   }

   protected void run() {
      while(true) {
         boolean var3;
         label1620: {
            Throwable var10000;
            while(true) {
               int var1;
               boolean var10001;
               try {
                  var1 = this.selectStrategy.calculateStrategy(this.selectNowSupplier, this.hasTasks());
               } catch (Throwable var200) {
                  var10000 = var200;
                  var10001 = false;
                  break;
               }

               if (var1 != -2) {
                  int var2;
                  if (var1 == -1) {
                     label1625: {
                        label1611: {
                           label1610: {
                              try {
                                 if (WAKEN_UP_UPDATER.getAndSet(this, 0) == 1) {
                                    break label1610;
                                 }
                              } catch (Throwable var199) {
                                 var10000 = var199;
                                 var10001 = false;
                                 break;
                              }

                              var3 = false;
                              break label1611;
                           }

                           var3 = true;
                        }

                        try {
                           var2 = this.kqueueWait(var3);
                        } catch (Throwable var197) {
                           var10000 = var197;
                           var10001 = false;
                           break;
                        }

                        var1 = var2;

                        try {
                           if (this.wakenUp != 1) {
                              break label1625;
                           }

                           this.wakeup();
                        } catch (Throwable var198) {
                           var10000 = var198;
                           var10001 = false;
                           break;
                        }

                        var1 = var2;
                     }
                  }

                  try {
                     var2 = this.ioRatio;
                  } catch (Throwable var196) {
                     var10000 = var196;
                     var10001 = false;
                     break;
                  }

                  if (var2 == 100) {
                     if (var1 > 0) {
                        try {
                           this.processReady(var1);
                        } finally {
                           try {
                              this.runAllTasks();
                           } catch (Throwable var190) {
                              var10000 = var190;
                              var10001 = false;
                              break;
                           }
                        }
                     }
                  } else {
                     long var4;
                     try {
                        var4 = System.nanoTime();
                     } catch (Throwable var194) {
                        var10000 = var194;
                        var10001 = false;
                        break;
                     }

                     if (var1 > 0) {
                        try {
                           this.processReady(var1);
                        } finally {
                           try {
                              this.runAllTasks((System.nanoTime() - var4) * (long)(100 - var2) / (long)var2);
                           } catch (Throwable var191) {
                              var10000 = var191;
                              var10001 = false;
                              break;
                           }
                        }
                     }
                  }

                  try {
                     if (this.allowGrowing && var1 == this.eventList.capacity()) {
                        this.eventList.realloc(false);
                     }
                     break label1620;
                  } catch (Throwable var192) {
                     var10000 = var192;
                     var10001 = false;
                     break;
                  }
               }
            }

            Throwable var6 = var10000;
            handleLoopException(var6);
         }

         try {
            if (!this.isShuttingDown()) {
               continue;
            }

            this.closeAll();
            var3 = this.confirmShutdown();
         } catch (Throwable var189) {
            handleLoopException(var189);
            continue;
         }

         if (var3) {
            return;
         }
      }
   }

   public void setIoRatio(int var1) {
      if (var1 > 0 && var1 <= 100) {
         this.ioRatio = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("ioRatio: ");
         var2.append(var1);
         var2.append(" (expected: 0 < ioRatio <= 100)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   protected void wakeup(boolean var1) {
      if (!var1 && WAKEN_UP_UPDATER.compareAndSet(this, 0, 1)) {
         this.wakeup();
      }

   }
}
