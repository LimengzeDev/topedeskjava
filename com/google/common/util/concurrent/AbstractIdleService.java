package com.google.common.util.concurrent;

import com.google.common.base.Supplier;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public abstract class AbstractIdleService implements Service {
   private final Service delegate = new DelegateService(this);
   private final Supplier<String> threadNameSupplier = new ThreadNameSupplier(this);

   protected AbstractIdleService() {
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

   protected Executor executor() {
      return new Executor(this) {
         final AbstractIdleService this$0;

         {
            this.this$0 = var1;
         }

         public void execute(Runnable var1) {
            MoreExecutors.newThread((String)this.this$0.threadNameSupplier.get(), var1).start();
         }
      };
   }

   public final Throwable failureCause() {
      return this.delegate.failureCause();
   }

   public final boolean isRunning() {
      return this.delegate.isRunning();
   }

   protected String serviceName() {
      return this.getClass().getSimpleName();
   }

   protected abstract void shutDown() throws Exception;

   public final Service startAsync() {
      this.delegate.startAsync();
      return this;
   }

   protected abstract void startUp() throws Exception;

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

   private final class DelegateService extends AbstractService {
      final AbstractIdleService this$0;

      private DelegateService(AbstractIdleService var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      DelegateService(AbstractIdleService var1, Object var2) {
         this(var1);
      }

      protected final void doStart() {
         MoreExecutors.renamingDecorator(this.this$0.executor(), this.this$0.threadNameSupplier).execute(new Runnable(this) {
            final DelegateService this$1;

            {
               this.this$1 = var1;
            }

            public void run() {
               try {
                  this.this$1.this$0.startUp();
                  this.this$1.notifyStarted();
               } catch (Throwable var3) {
                  this.this$1.notifyFailed(var3);
                  return;
               }

            }
         });
      }

      protected final void doStop() {
         MoreExecutors.renamingDecorator(this.this$0.executor(), this.this$0.threadNameSupplier).execute(new Runnable(this) {
            final DelegateService this$1;

            {
               this.this$1 = var1;
            }

            public void run() {
               try {
                  this.this$1.this$0.shutDown();
                  this.this$1.notifyStopped();
               } catch (Throwable var3) {
                  this.this$1.notifyFailed(var3);
                  return;
               }

            }
         });
      }

      public String toString() {
         return this.this$0.toString();
      }
   }

   private final class ThreadNameSupplier implements Supplier<String> {
      final AbstractIdleService this$0;

      private ThreadNameSupplier(AbstractIdleService var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      ThreadNameSupplier(AbstractIdleService var1, Object var2) {
         this(var1);
      }

      public String get() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.this$0.serviceName());
         var1.append(" ");
         var1.append(this.this$0.state());
         return var1.toString();
      }
   }
}
