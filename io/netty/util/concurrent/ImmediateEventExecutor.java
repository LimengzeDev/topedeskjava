package io.netty.util.concurrent;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

public final class ImmediateEventExecutor extends AbstractEventExecutor {
   private static final FastThreadLocal<Queue<Runnable>> DELAYED_RUNNABLES = new FastThreadLocal<Queue<Runnable>>() {
      protected Queue<Runnable> initialValue() throws Exception {
         return new ArrayDeque();
      }
   };
   public static final ImmediateEventExecutor INSTANCE = new ImmediateEventExecutor();
   private static final FastThreadLocal<Boolean> RUNNING = new FastThreadLocal<Boolean>() {
      protected Boolean initialValue() throws Exception {
         return false;
      }
   };
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(ImmediateEventExecutor.class);
   private final Future<?> terminationFuture;

   private ImmediateEventExecutor() {
      this.terminationFuture = new FailedFuture(GlobalEventExecutor.INSTANCE, new UnsupportedOperationException());
   }

   public boolean awaitTermination(long var1, TimeUnit var3) {
      return false;
   }

   public void execute(Runnable var1) {
      Objects.requireNonNull(var1, "command");
      FastThreadLocal var2 = RUNNING;
      if (!(Boolean)var2.get()) {
         var2.set(true);

         label349: {
            Queue var3;
            try {
               var1.run();
            } catch (Throwable var34) {
               Throwable var36 = var34;
               boolean var25 = false;

               try {
                  var25 = true;
                  logger.info("Throwable caught while executing Runnable {}", var1, var36);
                  var25 = false;
               } finally {
                  if (var25) {
                     Queue var37 = (Queue)DELAYED_RUNNABLES.get();

                     while(true) {
                        Runnable var4 = (Runnable)var37.poll();
                        if (var4 == null) {
                           RUNNING.set(false);
                        } else {
                           try {
                              var4.run();
                           } catch (Throwable var31) {
                              logger.info("Throwable caught while executing Runnable {}", var4, var31);
                              continue;
                           }
                        }
                     }
                  }
               }

               var3 = (Queue)DELAYED_RUNNABLES.get();

               while(true) {
                  var1 = (Runnable)var3.poll();
                  if (var1 == null) {
                     break label349;
                  }

                  try {
                     var1.run();
                  } catch (Throwable var33) {
                     logger.info("Throwable caught while executing Runnable {}", var1, var33);
                     continue;
                  }
               }
            }

            var3 = (Queue)DELAYED_RUNNABLES.get();

            while(true) {
               var1 = (Runnable)var3.poll();
               if (var1 == null) {
                  break;
               }

               try {
                  var1.run();
               } catch (Throwable var35) {
                  logger.info("Throwable caught while executing Runnable {}", var1, var35);
                  continue;
               }
            }
         }

         RUNNING.set(false);
      } else {
         ((Queue)DELAYED_RUNNABLES.get()).add(var1);
      }

   }

   public boolean inEventLoop() {
      return true;
   }

   public boolean inEventLoop(Thread var1) {
      return true;
   }

   public boolean isShutdown() {
      return false;
   }

   public boolean isShuttingDown() {
      return false;
   }

   public boolean isTerminated() {
      return false;
   }

   public <V> ProgressivePromise<V> newProgressivePromise() {
      return new ImmediateProgressivePromise(this);
   }

   public <V> Promise<V> newPromise() {
      return new ImmediatePromise(this);
   }

   @Deprecated
   public void shutdown() {
   }

   public Future<?> shutdownGracefully(long var1, long var3, TimeUnit var5) {
      return this.terminationFuture();
   }

   public Future<?> terminationFuture() {
      return this.terminationFuture;
   }

   static class ImmediateProgressivePromise<V> extends DefaultProgressivePromise<V> {
      ImmediateProgressivePromise(EventExecutor var1) {
         super(var1);
      }

      protected void checkDeadLock() {
      }
   }

   static class ImmediatePromise<V> extends DefaultPromise<V> {
      ImmediatePromise(EventExecutor var1) {
         super(var1);
      }

      protected void checkDeadLock() {
      }
   }
}
