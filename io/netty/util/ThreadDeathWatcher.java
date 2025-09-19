package io.netty.util;

import io.netty.util.concurrent.DefaultThreadFactory;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

@Deprecated
public final class ThreadDeathWatcher {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(ThreadDeathWatcher.class);
   private static final Queue<Entry> pendingEntries = new ConcurrentLinkedQueue();
   private static final AtomicBoolean started = new AtomicBoolean();
   static final ThreadFactory threadFactory;
   private static final Watcher watcher = new Watcher();
   private static volatile Thread watcherThread;

   static {
      String var2 = SystemPropertyUtil.get("io.netty.serviceThreadPrefix");
      boolean var0 = StringUtil.isNullOrEmpty(var2);
      String var1 = "threadDeathWatcher";
      if (!var0) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var2);
         var3.append("threadDeathWatcher");
         var1 = var3.toString();
      }

      threadFactory = new DefaultThreadFactory(var1, true, 1, (ThreadGroup)null);
   }

   private ThreadDeathWatcher() {
   }

   public static boolean awaitInactivity(long var0, TimeUnit var2) throws InterruptedException {
      Objects.requireNonNull(var2, "unit");
      Thread var3 = watcherThread;
      if (var3 != null) {
         var3.join(var2.toMillis(var0));
         return var3.isAlive() ^ true;
      } else {
         return true;
      }
   }

   private static void schedule(Thread var0, Runnable var1, boolean var2) {
      pendingEntries.add(new Entry(var0, var1, var2));
      if (started.compareAndSet(false, true)) {
         var0 = threadFactory.newThread(watcher);
         AccessController.doPrivileged(new PrivilegedAction<Void>(var0) {
            final Thread val$watcherThread;

            {
               this.val$watcherThread = var1;
            }

            public Void run() {
               this.val$watcherThread.setContextClassLoader((ClassLoader)null);
               return null;
            }
         });
         var0.start();
         watcherThread = var0;
      }

   }

   public static void unwatch(Thread var0, Runnable var1) {
      Objects.requireNonNull(var0, "thread");
      Objects.requireNonNull(var1, "task");
      schedule(var0, var1, false);
   }

   public static void watch(Thread var0, Runnable var1) {
      Objects.requireNonNull(var0, "thread");
      Objects.requireNonNull(var1, "task");
      if (var0.isAlive()) {
         schedule(var0, var1, true);
      } else {
         throw new IllegalArgumentException("thread must be alive.");
      }
   }

   private static final class Entry {
      final boolean isWatch;
      final Runnable task;
      final Thread thread;

      Entry(Thread var1, Runnable var2, boolean var3) {
         this.thread = var1;
         this.task = var2;
         this.isWatch = var3;
      }

      public boolean equals(Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof Entry)) {
            return false;
         } else {
            Entry var3 = (Entry)var1;
            if (this.thread != var3.thread || this.task != var3.task) {
               var2 = false;
            }

            return var2;
         }
      }

      public int hashCode() {
         return this.thread.hashCode() ^ this.task.hashCode();
      }
   }

   private static final class Watcher implements Runnable {
      static final boolean $assertionsDisabled = false;
      private final List<Entry> watchees;

      private Watcher() {
         this.watchees = new ArrayList();
      }

      // $FF: synthetic method
      Watcher(Object var1) {
         this();
      }

      private void fetchWatchees() {
         while(true) {
            Entry var1 = (Entry)ThreadDeathWatcher.pendingEntries.poll();
            if (var1 == null) {
               return;
            }

            if (var1.isWatch) {
               this.watchees.add(var1);
            } else {
               this.watchees.remove(var1);
            }
         }
      }

      private void notifyWatchees() {
         List var2 = this.watchees;
         int var1 = 0;

         while(true) {
            while(var1 < var2.size()) {
               Entry var3 = (Entry)var2.get(var1);
               if (!var3.thread.isAlive()) {
                  var2.remove(var1);

                  try {
                     var3.task.run();
                  } catch (Throwable var5) {
                     ThreadDeathWatcher.logger.warn("Thread death watcher task raised an exception:", var5);
                     continue;
                  }
               } else {
                  ++var1;
               }
            }

            return;
         }
      }

      public void run() {
         while(true) {
            this.fetchWatchees();
            this.notifyWatchees();
            this.fetchWatchees();
            this.notifyWatchees();

            try {
               Thread.sleep(1000L);
            } catch (InterruptedException var2) {
            }

            if (this.watchees.isEmpty() && ThreadDeathWatcher.pendingEntries.isEmpty()) {
               ThreadDeathWatcher.started.compareAndSet(true, false);
               if (ThreadDeathWatcher.pendingEntries.isEmpty() || !ThreadDeathWatcher.started.compareAndSet(false, true)) {
                  return;
               }
            }
         }
      }
   }
}
