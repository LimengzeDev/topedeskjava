package io.netty.channel.epoll;

import io.netty.channel.EventLoopGroup;
import io.netty.channel.SelectStrategy;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.IovArray;
import io.netty.util.IntSupplier;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.concurrent.RejectedExecutionHandler;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

final class EpollEventLoop extends SingleThreadEventLoop {
   static final boolean $assertionsDisabled = false;
   private static final AtomicIntegerFieldUpdater<EpollEventLoop> WAKEN_UP_UPDATER;
   private static final InternalLogger logger;
   private final boolean allowGrowing;
   private final IntObjectMap<AbstractEpollChannel> channels;
   private final FileDescriptor epollFd;
   private final FileDescriptor eventFd;
   private final EpollEventArray events;
   private volatile int ioRatio;
   private final IovArray iovArray;
   private final Callable<Integer> pendingTasksCallable;
   private final IntSupplier selectNowSupplier;
   private final SelectStrategy selectStrategy;
   private final FileDescriptor timerFd;
   private volatile int wakenUp;

   static {
      Class var0 = EpollEventLoop.class;
      logger = InternalLoggerFactory.getInstance(var0);
      WAKEN_UP_UPDATER = AtomicIntegerFieldUpdater.newUpdater(var0, "wakenUp");
      Epoll.ensureAvailability();
   }

   EpollEventLoop(EventLoopGroup param1, Executor param2, int param3, SelectStrategy param4, RejectedExecutionHandler param5) {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   static int access$000(EpollEventLoop var0) throws IOException {
      return var0.epollWaitNow();
   }

   // $FF: synthetic method
   static int access$101(EpollEventLoop var0) {
      return var0.pendingTasks();
   }

   private void closeAll() {
      try {
         this.epollWaitNow();
      } catch (IOException var3) {
      }

      ArrayList var2 = new ArrayList(this.channels.size());
      Iterator var1 = this.channels.values().iterator();

      while(var1.hasNext()) {
         var2.add((AbstractEpollChannel)var1.next());
      }

      Iterator var5 = var2.iterator();

      while(var5.hasNext()) {
         AbstractEpollChannel var4 = (AbstractEpollChannel)var5.next();
         var4.unsafe().close(var4.unsafe().voidPromise());
      }

   }

   private int epollWait(boolean var1) throws IOException {
      if (var1 && this.hasTasks()) {
         return this.epollWaitNow();
      } else {
         long var3 = this.delayNanos(System.nanoTime());
         int var2 = (int)Math.min(var3 / 1000000000L, 2147483647L);
         return Native.epollWait(this.epollFd, this.events, this.timerFd, var2, (int)Math.min(var3 - (long)var2 * 1000000000L, 2147483647L));
      }
   }

   private int epollWaitNow() throws IOException {
      return Native.epollWait(this.epollFd, this.events, this.timerFd, 0, 0);
   }

   private static void handleLoopException(Throwable var0) {
      logger.warn("Unexpected exception in the selector loop.", var0);

      try {
         Thread.sleep(1000L);
      } catch (InterruptedException var1) {
      }

   }

   private void processReady(EpollEventArray var1, int var2) {
      for(int var3 = 0; var3 < var2; ++var3) {
         int var4 = var1.fd(var3);
         if (var4 == this.eventFd.intValue()) {
            Native.eventFdRead(var4);
         } else if (var4 == this.timerFd.intValue()) {
            Native.timerFdRead(var4);
         } else {
            long var5 = (long)var1.events(var3);
            AbstractEpollChannel var7 = (AbstractEpollChannel)this.channels.get(var4);
            if (var7 != null) {
               AbstractEpollChannel.AbstractEpollUnsafe var9 = (AbstractEpollChannel.AbstractEpollUnsafe)var7.unsafe();
               if (((long)(Native.EPOLLERR | Native.EPOLLOUT) & var5) != 0L) {
                  var9.epollOutReady();
               }

               if (((long)(Native.EPOLLERR | Native.EPOLLIN) & var5) != 0L) {
                  var9.epollInReady();
               }

               if ((var5 & (long)Native.EPOLLRDHUP) != 0L) {
                  var9.epollRdHupReady();
               }
            } else {
               try {
                  Native.epollCtlDel(this.epollFd.intValue(), var4);
               } catch (IOException var8) {
               }
            }
         }
      }

   }

   void add(AbstractEpollChannel var1) throws IOException {
      int var2 = var1.socket.intValue();
      Native.epollCtlAdd(this.epollFd.intValue(), var2, var1.flags);
      this.channels.put(var2, var1);
   }

   IovArray cleanArray() {
      this.iovArray.clear();
      return this.iovArray;
   }

   protected void cleanup() {
      // $FF: Couldn't be decompiled
   }

   public int getIoRatio() {
      return this.ioRatio;
   }

   void modify(AbstractEpollChannel var1) throws IOException {
      Native.epollCtlMod(this.epollFd.intValue(), var1.socket.intValue(), var1.flags);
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
      return this.inEventLoop() ? super.pendingTasks() : (Integer)this.submit(this.pendingTasksCallable).syncUninterruptibly().getNow();
   }

   void remove(AbstractEpollChannel var1) throws IOException {
      if (var1.isOpen()) {
         int var2 = var1.socket.intValue();
         if (this.channels.remove(var2) != null) {
            Native.epollCtlDel(this.epollFd.intValue(), var1.fd().intValue());
         }
      }

   }

   protected void run() {
      while(true) {
         boolean var5;
         label1771: {
            Throwable var10000;
            while(true) {
               int var1;
               boolean var10001;
               try {
                  var1 = this.selectStrategy.calculateStrategy(this.selectNowSupplier, this.hasTasks());
               } catch (Throwable var228) {
                  var10000 = var228;
                  var10001 = false;
                  break;
               }

               if (var1 != -2) {
                  int var2;
                  if (var1 == -1) {
                     label1776: {
                        AtomicIntegerFieldUpdater var6;
                        try {
                           var6 = WAKEN_UP_UPDATER;
                        } catch (Throwable var225) {
                           var10000 = var225;
                           var10001 = false;
                           break;
                        }

                        var5 = false;

                        label1761: {
                           try {
                              if (var6.getAndSet(this, 0) != 1) {
                                 break label1761;
                              }
                           } catch (Throwable var227) {
                              var10000 = var227;
                              var10001 = false;
                              break;
                           }

                           var5 = true;
                        }

                        try {
                           var2 = this.epollWait(var5);
                        } catch (Throwable var224) {
                           var10000 = var224;
                           var10001 = false;
                           break;
                        }

                        var1 = var2;

                        try {
                           if (this.wakenUp != 1) {
                              break label1776;
                           }

                           Native.eventFdWrite(this.eventFd.intValue(), 1L);
                        } catch (Throwable var226) {
                           var10000 = var226;
                           var10001 = false;
                           break;
                        }

                        var1 = var2;
                     }
                  }

                  try {
                     var2 = this.ioRatio;
                  } catch (Throwable var223) {
                     var10000 = var223;
                     var10001 = false;
                     break;
                  }

                  if (var2 == 100) {
                     if (var1 > 0) {
                        try {
                           this.processReady(this.events, var1);
                        } finally {
                           try {
                              this.runAllTasks();
                           } catch (Throwable var217) {
                              var10000 = var217;
                              var10001 = false;
                              break;
                           }
                        }
                     }
                  } else {
                     long var3;
                     try {
                        var3 = System.nanoTime();
                     } catch (Throwable var221) {
                        var10000 = var221;
                        var10001 = false;
                        break;
                     }

                     if (var1 > 0) {
                        try {
                           this.processReady(this.events, var1);
                        } finally {
                           try {
                              this.runAllTasks((System.nanoTime() - var3) * (long)(100 - var2) / (long)var2);
                           } catch (Throwable var218) {
                              var10000 = var218;
                              var10001 = false;
                              break;
                           }
                        }
                     }
                  }

                  try {
                     if (this.allowGrowing && var1 == this.events.length()) {
                        this.events.increase();
                     }
                     break label1771;
                  } catch (Throwable var219) {
                     var10000 = var219;
                     var10001 = false;
                     break;
                  }
               }
            }

            Throwable var229 = var10000;
            handleLoopException(var229);
         }

         try {
            if (!this.isShuttingDown()) {
               continue;
            }

            this.closeAll();
            var5 = this.confirmShutdown();
         } catch (Throwable var216) {
            handleLoopException(var216);
            continue;
         }

         if (var5) {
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
         Native.eventFdWrite(this.eventFd.intValue(), 1L);
      }

   }
}
