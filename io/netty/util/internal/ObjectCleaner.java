package io.netty.util.internal;

import io.netty.util.concurrent.FastThreadLocalThread;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

public final class ObjectCleaner {
   private static final AtomicBoolean CLEANER_RUNNING;
   private static final Runnable CLEANER_TASK;
   static final String CLEANER_THREAD_NAME;
   private static final Set<AutomaticCleanerReference> LIVE_SET;
   private static final ReferenceQueue<Object> REFERENCE_QUEUE;
   private static final int REFERENCE_QUEUE_POLL_TIMEOUT_MS = Math.max(500, SystemPropertyUtil.getInt("io.netty.util.internal.ObjectCleaner.refQueuePollTimeout", 10000));

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append("ObjectCleaner");
      var0.append("Thread");
      CLEANER_THREAD_NAME = var0.toString();
      LIVE_SET = new ConcurrentSet();
      REFERENCE_QUEUE = new ReferenceQueue();
      CLEANER_RUNNING = new AtomicBoolean(false);
      CLEANER_TASK = new Runnable() {
         public void run() {
            boolean var1 = false;

            do {
               while(!ObjectCleaner.LIVE_SET.isEmpty()) {
                  AutomaticCleanerReference var3;
                  try {
                     var3 = (AutomaticCleanerReference)ObjectCleaner.REFERENCE_QUEUE.remove((long)ObjectCleaner.REFERENCE_QUEUE_POLL_TIMEOUT_MS);
                  } catch (InterruptedException var6) {
                     var1 = true;
                     continue;
                  }

                  if (var3 != null) {
                     label69:
                     try {
                        var3.cleanup();
                     } finally {
                        break label69;
                     }

                     ObjectCleaner.LIVE_SET.remove(var3);
                  }
               }

               ObjectCleaner.CLEANER_RUNNING.set(false);
            } while(!ObjectCleaner.LIVE_SET.isEmpty() && ObjectCleaner.CLEANER_RUNNING.compareAndSet(false, true));

            if (var1) {
               Thread.currentThread().interrupt();
            }

         }
      };
   }

   private ObjectCleaner() {
   }

   public static int getLiveSetCount() {
      return LIVE_SET.size();
   }

   public static void register(Object var0, Runnable var1) {
      AutomaticCleanerReference var2 = new AutomaticCleanerReference(var0, (Runnable)ObjectUtil.checkNotNull(var1, "cleanupTask"));
      LIVE_SET.add(var2);
      if (CLEANER_RUNNING.compareAndSet(false, true)) {
         FastThreadLocalThread var3 = new FastThreadLocalThread(CLEANER_TASK);
         var3.setPriority(1);
         AccessController.doPrivileged(new PrivilegedAction<Void>(var3) {
            final Thread val$cleanupThread;

            {
               this.val$cleanupThread = var1;
            }

            public Void run() {
               this.val$cleanupThread.setContextClassLoader((ClassLoader)null);
               return null;
            }
         });
         var3.setName(CLEANER_THREAD_NAME);
         var3.setDaemon(true);
         var3.start();
      }

   }

   private static final class AutomaticCleanerReference extends WeakReference<Object> {
      private final Runnable cleanupTask;

      AutomaticCleanerReference(Object var1, Runnable var2) {
         super(var1, ObjectCleaner.REFERENCE_QUEUE);
         this.cleanupTask = var2;
      }

      void cleanup() {
         this.cleanupTask.run();
      }

      public void clear() {
         ObjectCleaner.LIVE_SET.remove(this);
         super.clear();
      }

      public Thread get() {
         return null;
      }
   }
}
