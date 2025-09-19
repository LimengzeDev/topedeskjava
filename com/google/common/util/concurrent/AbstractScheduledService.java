package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.MonotonicNonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public abstract class AbstractScheduledService implements Service {
   private static final Logger logger = Logger.getLogger(AbstractScheduledService.class.getName());
   private final AbstractService delegate = new ServiceDelegate(this);

   protected AbstractScheduledService() {
   }

   public final void addListener(Service.Listener var1, Executor var2) {
      this.delegate.addListener(var1, var2);
   }

   public final void awaitRunning() {
      this.delegate.awaitRunning();
   }

   public final void awaitRunning(long var1, TimeUnit var3) throws TimeoutException {
      this.delegate.awaitRunning(var1, var3);
   }

   public final void awaitTerminated() {
      this.delegate.awaitTerminated();
   }

   public final void awaitTerminated(long var1, TimeUnit var3) throws TimeoutException {
      this.delegate.awaitTerminated(var1, var3);
   }

   protected ScheduledExecutorService executor() {
      ScheduledExecutorService var1 = Executors.newSingleThreadScheduledExecutor(new AbstractScheduledService$1ThreadFactoryImpl(this));
      this.addListener(new Service.Listener(this, var1) {
         final AbstractScheduledService this$0;
         final ScheduledExecutorService val$executor;

         {
            this.this$0 = var1;
            this.val$executor = var2;
         }

         public void failed(Service.State var1, Throwable var2) {
            this.val$executor.shutdown();
         }

         public void terminated(Service.State var1) {
            this.val$executor.shutdown();
         }
      }, MoreExecutors.directExecutor());
      return var1;
   }

   public final Throwable failureCause() {
      return this.delegate.failureCause();
   }

   public final boolean isRunning() {
      return this.delegate.isRunning();
   }

   protected abstract void runOneIteration() throws Exception;

   protected abstract Scheduler scheduler();

   protected String serviceName() {
      return this.getClass().getSimpleName();
   }

   protected void shutDown() throws Exception {
   }

   public final Service startAsync() {
      this.delegate.startAsync();
      return this;
   }

   protected void startUp() throws Exception {
   }

   public final Service.State state() {
      return this.delegate.state();
   }

   public final Service stopAsync() {
      this.delegate.stopAsync();
      return this;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.serviceName());
      var1.append(" [");
      var1.append(this.state());
      var1.append("]");
      return var1.toString();
   }

   public abstract static class CustomScheduler extends Scheduler {
      public CustomScheduler() {
         super(null);
      }

      protected abstract Schedule getNextSchedule() throws Exception;

      final Future<?> schedule(AbstractService var1, ScheduledExecutorService var2, Runnable var3) {
         ReschedulableCallable var4 = new ReschedulableCallable(this, var1, var2, var3);
         var4.reschedule();
         return var4;
      }

      private class ReschedulableCallable extends ForwardingFuture<Void> implements Callable<Void> {
         @NullableDecl
         private Future<Void> currentFuture;
         private final ScheduledExecutorService executor;
         private final ReentrantLock lock;
         private final AbstractService service;
         final CustomScheduler this$0;
         private final Runnable wrappedRunnable;

         ReschedulableCallable(CustomScheduler var1, AbstractService var2, ScheduledExecutorService var3, Runnable var4) {
            this.this$0 = var1;
            this.lock = new ReentrantLock();
            this.wrappedRunnable = var4;
            this.executor = var3;
            this.service = var2;
         }

         public Void call() throws Exception {
            this.wrappedRunnable.run();
            this.reschedule();
            return null;
         }

         public boolean cancel(boolean var1) {
            this.lock.lock();

            try {
               var1 = this.currentFuture.cancel(var1);
            } finally {
               this.lock.unlock();
            }

            return var1;
         }

         protected Future<Void> delegate() {
            throw new UnsupportedOperationException("Only cancel and isCancelled is supported by this future");
         }

         public boolean isCancelled() {
            this.lock.lock();

            boolean var1;
            try {
               var1 = this.currentFuture.isCancelled();
            } finally {
               this.lock.unlock();
            }

            return var1;
         }

         public void reschedule() {
            Schedule var3;
            try {
               var3 = this.this$0.getNextSchedule();
            } catch (Throwable var21) {
               this.service.notifyFailed(var21);
               return;
            }

            Object var2 = null;
            this.lock.lock();

            Throwable var1;
            label211: {
               label210: {
                  Throwable var10000;
                  label215: {
                     boolean var10001;
                     Future var4;
                     try {
                        var4 = this.currentFuture;
                     } catch (Throwable var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label215;
                     }

                     if (var4 != null) {
                        var1 = (Throwable)var2;

                        try {
                           if (var4.isCancelled()) {
                              break label211;
                           }
                        } catch (Throwable var23) {
                           var10000 = var23;
                           var10001 = false;
                           break label215;
                        }
                     }

                     label201:
                     try {
                        this.currentFuture = this.executor.schedule(this, var3.delay, var3.unit);
                        break label210;
                     } catch (Throwable var22) {
                        var10000 = var22;
                        var10001 = false;
                        break label201;
                     }
                  }

                  var1 = var10000;
                  break label211;
               }

               var1 = (Throwable)var2;
            }

            this.lock.unlock();
            if (var1 != null) {
               this.service.notifyFailed(var1);
            }

         }
      }

      protected static final class Schedule {
         private final long delay;
         private final TimeUnit unit;

         public Schedule(long var1, TimeUnit var3) {
            this.delay = var1;
            this.unit = (TimeUnit)Preconditions.checkNotNull(var3);
         }
      }
   }

   public abstract static class Scheduler {
      private Scheduler() {
      }

      // $FF: synthetic method
      Scheduler(Object var1) {
         this();
      }

      public static Scheduler newFixedDelaySchedule(long var0, long var2, TimeUnit var4) {
         Preconditions.checkNotNull(var4);
         boolean var5;
         if (var2 > 0L) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "delay must be > 0, found %s", var2);
         return new Scheduler(var0, var2, var4) {
            final long val$delay;
            final long val$initialDelay;
            final TimeUnit val$unit;

            {
               this.val$initialDelay = var1;
               this.val$delay = var3;
               this.val$unit = var5;
            }

            public Future<?> schedule(AbstractService var1, ScheduledExecutorService var2, Runnable var3) {
               return var2.scheduleWithFixedDelay(var3, this.val$initialDelay, this.val$delay, this.val$unit);
            }
         };
      }

      public static Scheduler newFixedRateSchedule(long var0, long var2, TimeUnit var4) {
         Preconditions.checkNotNull(var4);
         boolean var5;
         if (var2 > 0L) {
            var5 = true;
         } else {
            var5 = false;
         }

         Preconditions.checkArgument(var5, "period must be > 0, found %s", var2);
         return new Scheduler(var0, var2, var4) {
            final long val$initialDelay;
            final long val$period;
            final TimeUnit val$unit;

            {
               this.val$initialDelay = var1;
               this.val$period = var3;
               this.val$unit = var5;
            }

            public Future<?> schedule(AbstractService var1, ScheduledExecutorService var2, Runnable var3) {
               return var2.scheduleAtFixedRate(var3, this.val$initialDelay, this.val$period, this.val$unit);
            }
         };
      }

      abstract Future<?> schedule(AbstractService var1, ScheduledExecutorService var2, Runnable var3);
   }

   private final class ServiceDelegate extends AbstractService {
      @MonotonicNonNullDecl
      private volatile ScheduledExecutorService executorService;
      private final ReentrantLock lock;
      @MonotonicNonNullDecl
      private volatile Future<?> runningTask;
      private final Runnable task;
      final AbstractScheduledService this$0;

      private ServiceDelegate(AbstractScheduledService var1) {
         this.this$0 = var1;
         this.lock = new ReentrantLock();
         this.task = new Task(this);
      }

      // $FF: synthetic method
      ServiceDelegate(AbstractScheduledService var1, Object var2) {
         this(var1);
      }

      protected final void doStart() {
         this.executorService = MoreExecutors.renamingDecorator(this.this$0.executor(), new Supplier<String>(this) {
            final ServiceDelegate this$1;

            {
               this.this$1 = var1;
            }

            public String get() {
               StringBuilder var1 = new StringBuilder();
               var1.append(this.this$1.this$0.serviceName());
               var1.append(" ");
               var1.append(this.this$1.state());
               return var1.toString();
            }
         });
         this.executorService.execute(new Runnable(this) {
            final ServiceDelegate this$1;

            {
               this.this$1 = var1;
            }

            public void run() {
               this.this$1.lock.lock();

               try {
                  this.this$1.this$0.startUp();
                  ServiceDelegate var8 = this.this$1;
                  var8.runningTask = var8.this$0.scheduler().schedule(this.this$1.this$0.delegate, this.this$1.executorService, this.this$1.task);
                  this.this$1.notifyStarted();
               } catch (Throwable var7) {
                  Throwable var1 = var7;

                  label52:
                  try {
                     this.this$1.notifyFailed(var1);
                     if (this.this$1.runningTask != null) {
                        this.this$1.runningTask.cancel(false);
                     }
                     break label52;
                  } finally {
                     this.this$1.lock.unlock();
                  }
               }

            }
         });
      }

      protected final void doStop() {
         this.runningTask.cancel(false);
         this.executorService.execute(new Runnable(this) {
            final ServiceDelegate this$1;

            {
               this.this$1 = var1;
            }

            public void run() {
               Throwable var10000;
               Throwable var45;
               label316: {
                  boolean var10001;
                  try {
                     this.this$1.lock.lock();
                  } catch (Throwable var44) {
                     var10000 = var44;
                     var10001 = false;
                     break label316;
                  }

                  label317: {
                     Service.State var1;
                     Service.State var2;
                     try {
                        var1 = this.this$1.state();
                        var2 = Service.State.STOPPING;
                     } catch (Throwable var43) {
                        var10000 = var43;
                        var10001 = false;
                        break label317;
                     }

                     if (var1 != var2) {
                        try {
                           this.this$1.lock.unlock();
                           return;
                        } catch (Throwable var39) {
                           var10000 = var39;
                           var10001 = false;
                           break label316;
                        }
                     }

                     try {
                        this.this$1.this$0.shutDown();
                     } catch (Throwable var42) {
                        var10000 = var42;
                        var10001 = false;
                        break label317;
                     }

                     try {
                        this.this$1.lock.unlock();
                        this.this$1.notifyStopped();
                        return;
                     } catch (Throwable var41) {
                        var10000 = var41;
                        var10001 = false;
                        break label316;
                     }
                  }

                  var45 = var10000;

                  label296:
                  try {
                     this.this$1.lock.unlock();
                     throw var45;
                  } catch (Throwable var40) {
                     var10000 = var40;
                     var10001 = false;
                     break label296;
                  }
               }

               var45 = var10000;
               this.this$1.notifyFailed(var45);
            }
         });
      }

      public String toString() {
         return this.this$0.toString();
      }

      class Task implements Runnable {
         final ServiceDelegate this$1;

         Task(ServiceDelegate var1) {
            this.this$1 = var1;
         }

         public void run() {
            this.this$1.lock.lock();

            label327: {
               Throwable var10000;
               boolean var10001;
               label328: {
                  boolean var1;
                  try {
                     var1 = this.this$1.runningTask.isCancelled();
                  } catch (Throwable var39) {
                     var10000 = var39;
                     var10001 = false;
                     break label328;
                  }

                  if (var1) {
                     this.this$1.lock.unlock();
                     return;
                  }

                  label317:
                  try {
                     this.this$1.this$0.runOneIteration();
                     break label327;
                  } catch (Throwable var38) {
                     var10000 = var38;
                     var10001 = false;
                     break label317;
                  }
               }

               Throwable var2 = var10000;

               label329: {
                  label311: {
                     Exception var3;
                     try {
                        try {
                           this.this$1.this$0.shutDown();
                           break label311;
                        } catch (Exception var36) {
                           var3 = var36;
                        }
                     } catch (Throwable var37) {
                        var10000 = var37;
                        var10001 = false;
                        break label329;
                     }

                     try {
                        AbstractScheduledService.logger.log(Level.WARNING, "Error while attempting to shut down the service after failure.", var3);
                     } catch (Throwable var35) {
                        var10000 = var35;
                        var10001 = false;
                        break label329;
                     }
                  }

                  label303:
                  try {
                     this.this$1.notifyFailed(var2);
                     this.this$1.runningTask.cancel(false);
                     break label327;
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label303;
                  }
               }

               var2 = var10000;
               this.this$1.lock.unlock();
               throw var2;
            }

            this.this$1.lock.unlock();
         }
      }
   }
}
