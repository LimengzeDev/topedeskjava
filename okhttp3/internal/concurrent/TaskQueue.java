package okhttp3.internal.concurrent;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;

@Metadata(
   d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u00013B\u0017\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010!\u001a\u00020\"J\r\u0010#\u001a\u00020\u000eH\u0000¢\u0006\u0002\b$J8\u0010%\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010&\u001a\u00020'2\b\b\u0002\u0010(\u001a\u00020\u000e2\u000e\b\u0004\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0*H\u0086\bø\u0001\u0000J\u0006\u0010+\u001a\u00020,J.\u0010-\u001a\u00020\"2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010&\u001a\u00020'2\u000e\b\u0004\u0010)\u001a\b\u0012\u0004\u0012\u00020'0*H\u0086\bø\u0001\u0000J\u0018\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020\b2\b\b\u0002\u0010&\u001a\u00020'J%\u0010/\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\b2\u0006\u0010&\u001a\u00020'2\u0006\u00100\u001a\u00020\u000eH\u0000¢\u0006\u0002\b1J\u0006\u0010\u001c\u001a\u00020\"J\b\u00102\u001a\u00020\u0005H\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0016R\u001a\u0010\u001c\u001a\u00020\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 \u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00064"},
   d2 = {"Lokhttp3/internal/concurrent/TaskQueue;", "", "taskRunner", "Lokhttp3/internal/concurrent/TaskRunner;", "name", "", "(Lokhttp3/internal/concurrent/TaskRunner;Ljava/lang/String;)V", "activeTask", "Lokhttp3/internal/concurrent/Task;", "getActiveTask$okhttp", "()Lokhttp3/internal/concurrent/Task;", "setActiveTask$okhttp", "(Lokhttp3/internal/concurrent/Task;)V", "cancelActiveTask", "", "getCancelActiveTask$okhttp", "()Z", "setCancelActiveTask$okhttp", "(Z)V", "futureTasks", "", "getFutureTasks$okhttp", "()Ljava/util/List;", "getName$okhttp", "()Ljava/lang/String;", "scheduledTasks", "", "getScheduledTasks", "shutdown", "getShutdown$okhttp", "setShutdown$okhttp", "getTaskRunner$okhttp", "()Lokhttp3/internal/concurrent/TaskRunner;", "cancelAll", "", "cancelAllAndDecide", "cancelAllAndDecide$okhttp", "execute", "delayNanos", "", "cancelable", "block", "Lkotlin/Function0;", "idleLatch", "Ljava/util/concurrent/CountDownLatch;", "schedule", "task", "scheduleAndDecide", "recurrence", "scheduleAndDecide$okhttp", "toString", "AwaitIdleTask", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TaskQueue {
   private Task activeTask;
   private boolean cancelActiveTask;
   private final List<Task> futureTasks;
   private final String name;
   private boolean shutdown;
   private final TaskRunner taskRunner;

   public TaskQueue(TaskRunner var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "taskRunner");
      Intrinsics.checkNotNullParameter(var2, "name");
      super();
      this.taskRunner = var1;
      this.name = var2;
      this.futureTasks = (List)(new ArrayList());
   }

   // $FF: synthetic method
   public static void execute$default(TaskQueue var0, String var1, long var2, boolean var4, Function0 var5, int var6, Object var7) {
      if ((var6 & 2) != 0) {
         var2 = 0L;
      }

      if ((var6 & 4) != 0) {
         var4 = true;
      }

      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var5, "block");
      var0.schedule((Task)(new Task(var1, var4, var5) {
         final Function0<Unit> $block;
         final boolean $cancelable;
         final String $name;

         public {
            this.$name = var1;
            this.$cancelable = var2;
            this.$block = var3;
         }

         public long runOnce() {
            this.$block.invoke();
            return -1L;
         }
      }), var2);
   }

   // $FF: synthetic method
   public static void schedule$default(TaskQueue var0, String var1, long var2, Function0 var4, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var2 = 0L;
      }

      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var4, "block");
      var0.schedule((Task)(new Task(var1, var4) {
         final Function0<Long> $block;
         final String $name;

         public {
            this.$name = var1;
            this.$block = var2;
         }

         public long runOnce() {
            return ((Number)this.$block.invoke()).longValue();
         }
      }), var2);
   }

   // $FF: synthetic method
   public static void schedule$default(TaskQueue var0, Task var1, long var2, int var4, Object var5) {
      if ((var4 & 2) != 0) {
         var2 = 0L;
      }

      var0.schedule(var1, var2);
   }

   public final void cancelAll() {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Thread ");
         var5.append(Thread.currentThread().getName());
         var5.append(" MUST NOT hold lock on ");
         var5.append(this);
         throw new AssertionError(var5.toString());
      } else {
         TaskRunner var1 = this.taskRunner;
         synchronized(var1){}

         try {
            if (this.cancelAllAndDecide$okhttp()) {
               this.getTaskRunner$okhttp().kickCoordinator$okhttp(this);
            }

            Unit var2 = Unit.INSTANCE;
         } finally {
            ;
         }

      }
   }

   public final boolean cancelAllAndDecide$okhttp() {
      Task var5 = this.activeTask;
      if (var5 != null) {
         Intrinsics.checkNotNull(var5);
         if (var5.getCancelable()) {
            this.cancelActiveTask = true;
         }
      }

      boolean var3 = false;
      boolean var4 = false;
      int var1 = this.futureTasks.size() - 1;
      if (var1 >= 0) {
         var3 = var4;

         while(true) {
            int var2 = var1 - 1;
            if (((Task)this.futureTasks.get(var1)).getCancelable()) {
               var5 = (Task)this.futureTasks.get(var1);
               if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
                  TaskLoggerKt.access$log(var5, this, "canceled");
               }

               this.futureTasks.remove(var1);
               var3 = true;
            }

            if (var2 < 0) {
               break;
            }

            var1 = var2;
         }
      }

      return var3;
   }

   public final void execute(String var1, long var2, boolean var4, Function0<Unit> var5) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var5, "block");
      this.schedule((Task)(new Task(var1, var4, var5) {
         final Function0<Unit> $block;
         final boolean $cancelable;
         final String $name;

         public {
            this.$name = var1;
            this.$cancelable = var2;
            this.$block = var3;
         }

         public long runOnce() {
            this.$block.invoke();
            return -1L;
         }
      }), var2);
   }

   public final Task getActiveTask$okhttp() {
      return this.activeTask;
   }

   public final boolean getCancelActiveTask$okhttp() {
      return this.cancelActiveTask;
   }

   public final List<Task> getFutureTasks$okhttp() {
      return this.futureTasks;
   }

   public final String getName$okhttp() {
      return this.name;
   }

   public final List<Task> getScheduledTasks() {
      TaskRunner var1 = this.taskRunner;
      synchronized(var1){}

      List var2;
      try {
         var2 = CollectionsKt.toList((Iterable)this.getFutureTasks$okhttp());
      } finally {
         ;
      }

      return var2;
   }

   public final boolean getShutdown$okhttp() {
      return this.shutdown;
   }

   public final TaskRunner getTaskRunner$okhttp() {
      return this.taskRunner;
   }

   public final CountDownLatch idleLatch() {
      TaskRunner var1 = this.taskRunner;
      synchronized(var1){}

      CountDownLatch var6;
      try {
         if (this.getActiveTask$okhttp() == null && this.getFutureTasks$okhttp().isEmpty()) {
            var6 = new CountDownLatch(0);
            return var6;
         }

         Task var2 = this.getActiveTask$okhttp();
         if (var2 instanceof AwaitIdleTask) {
            var6 = ((AwaitIdleTask)var2).getLatch();
            return var6;
         }

         Iterator var3 = this.getFutureTasks$okhttp().iterator();

         while(var3.hasNext()) {
            var2 = (Task)var3.next();
            if (var2 instanceof AwaitIdleTask) {
               var6 = ((AwaitIdleTask)var2).getLatch();
               return var6;
            }
         }

         AwaitIdleTask var7 = new AwaitIdleTask();
         if (this.scheduleAndDecide$okhttp((Task)var7, 0L, false)) {
            this.getTaskRunner$okhttp().kickCoordinator$okhttp(this);
         }

         var6 = var7.getLatch();
      } finally {
         ;
      }

      return var6;
   }

   public final void schedule(String var1, long var2, Function0<Long> var4) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var4, "block");
      this.schedule((Task)(new Task(var1, var4) {
         final Function0<Long> $block;
         final String $name;

         public {
            this.$name = var1;
            this.$block = var2;
         }

         public long runOnce() {
            return ((Number)this.$block.invoke()).longValue();
         }
      }), var2);
   }

   public final void schedule(Task var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, "task");
      TaskRunner var4 = this.taskRunner;
      synchronized(var4){}

      try {
         if (!this.getShutdown$okhttp()) {
            if (this.scheduleAndDecide$okhttp(var1, var2, false)) {
               this.getTaskRunner$okhttp().kickCoordinator$okhttp(this);
            }

            Unit var8 = Unit.INSTANCE;
            return;
         }

         if (!var1.getCancelable()) {
            if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
               TaskLoggerKt.access$log(var1, this, "schedule failed (queue is shutdown)");
            }

            RejectedExecutionException var7 = new RejectedExecutionException();
            throw var7;
         }

         if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
            TaskLoggerKt.access$log(var1, this, "schedule canceled (queue is shutdown)");
         }
      } finally {
         ;
      }

   }

   public final boolean scheduleAndDecide$okhttp(Task var1, long var2, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "task");
      var1.initQueue$okhttp(this);
      long var7 = this.taskRunner.getBackend().nanoTime();
      long var9 = var7 + var2;
      int var5 = this.futureTasks.indexOf(var1);
      boolean var11 = false;
      if (var5 != -1) {
         if (var1.getNextExecuteNanoTime$okhttp() <= var9) {
            if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
               TaskLoggerKt.access$log(var1, this, "already scheduled");
            }

            return false;
         }

         this.futureTasks.remove(var5);
      }

      var1.setNextExecuteNanoTime$okhttp(var9);
      if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
         String var12;
         if (var4) {
            var12 = Intrinsics.stringPlus("run again after ", TaskLoggerKt.formatDuration(var9 - var7));
         } else {
            var12 = Intrinsics.stringPlus("scheduled after ", TaskLoggerKt.formatDuration(var9 - var7));
         }

         TaskLoggerKt.access$log(var1, this, var12);
      }

      Iterator var14 = this.futureTasks.iterator();
      var5 = 0;

      while(true) {
         if (!var14.hasNext()) {
            var5 = -1;
            break;
         }

         boolean var6;
         if (((Task)var14.next()).getNextExecuteNanoTime$okhttp() - var7 > var2) {
            var6 = true;
         } else {
            var6 = false;
         }

         if (var6) {
            break;
         }

         ++var5;
      }

      int var13 = var5;
      if (var5 == -1) {
         var13 = this.futureTasks.size();
      }

      this.futureTasks.add(var13, var1);
      var4 = var11;
      if (var13 == 0) {
         var4 = true;
      }

      return var4;
   }

   public final void setActiveTask$okhttp(Task var1) {
      this.activeTask = var1;
   }

   public final void setCancelActiveTask$okhttp(boolean var1) {
      this.cancelActiveTask = var1;
   }

   public final void setShutdown$okhttp(boolean var1) {
      this.shutdown = var1;
   }

   public final void shutdown() {
      if (Util.assertionsEnabled && Thread.holdsLock(this)) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Thread ");
         var5.append(Thread.currentThread().getName());
         var5.append(" MUST NOT hold lock on ");
         var5.append(this);
         throw new AssertionError(var5.toString());
      } else {
         TaskRunner var1 = this.taskRunner;
         synchronized(var1){}

         try {
            this.setShutdown$okhttp(true);
            if (this.cancelAllAndDecide$okhttp()) {
               this.getTaskRunner$okhttp().kickCoordinator$okhttp(this);
            }

            Unit var2 = Unit.INSTANCE;
         } finally {
            ;
         }

      }
   }

   public String toString() {
      return this.name;
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"},
      d2 = {"Lokhttp3/internal/concurrent/TaskQueue$AwaitIdleTask;", "Lokhttp3/internal/concurrent/Task;", "()V", "latch", "Ljava/util/concurrent/CountDownLatch;", "getLatch", "()Ljava/util/concurrent/CountDownLatch;", "runOnce", "", "okhttp"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class AwaitIdleTask extends Task {
      private final CountDownLatch latch = new CountDownLatch(1);

      public AwaitIdleTask() {
         super(Intrinsics.stringPlus(Util.okHttpName, " awaitIdle"), false);
      }

      public final CountDownLatch getLatch() {
         return this.latch;
      }

      public long runOnce() {
         this.latch.countDown();
         return -1L;
      }
   }
}
