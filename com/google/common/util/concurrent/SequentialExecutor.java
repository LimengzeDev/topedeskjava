package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

final class SequentialExecutor implements Executor {
   private static final Logger log = Logger.getLogger(SequentialExecutor.class.getName());
   private final Executor executor;
   private final Deque<Runnable> queue = new ArrayDeque();
   private final QueueWorker worker;
   private long workerRunCount;
   private WorkerRunningState workerRunningState;

   SequentialExecutor(Executor var1) {
      this.workerRunningState = SequentialExecutor.WorkerRunningState.IDLE;
      this.workerRunCount = 0L;
      this.worker = new QueueWorker(this);
      this.executor = (Executor)Preconditions.checkNotNull(var1);
   }

   // $FF: synthetic method
   static Deque access$100(SequentialExecutor var0) {
      return var0.queue;
   }

   // $FF: synthetic method
   static WorkerRunningState access$200(SequentialExecutor var0) {
      return var0.workerRunningState;
   }

   // $FF: synthetic method
   static WorkerRunningState access$202(SequentialExecutor var0, WorkerRunningState var1) {
      var0.workerRunningState = var1;
      return var1;
   }

   // $FF: synthetic method
   static long access$308(SequentialExecutor var0) {
      long var1 = (long)(var0.workerRunCount++);
      return var1;
   }

   // $FF: synthetic method
   static Logger access$400() {
      return log;
   }

   public void execute(Runnable var1) {
      Preconditions.checkNotNull(var1);
      Deque var7 = this.queue;
      synchronized(var7){}

      Throwable var10000;
      boolean var10001;
      Throwable var218;
      label1992: {
         label1995: {
            try {
               if (this.workerRunningState != SequentialExecutor.WorkerRunningState.RUNNING && this.workerRunningState != SequentialExecutor.WorkerRunningState.QUEUED) {
                  break label1995;
               }
            } catch (Throwable var217) {
               var10000 = var217;
               var10001 = false;
               break label1992;
            }

            try {
               this.queue.add(var1);
               return;
            } catch (Throwable var216) {
               var10000 = var216;
               var10001 = false;
               break label1992;
            }
         }

         long var4;
         Runnable var6;
         try {
            var4 = this.workerRunCount;
            var6 = new Runnable(this, var1) {
               final SequentialExecutor this$0;
               final Runnable val$task;

               {
                  this.this$0 = var1;
                  this.val$task = var2;
               }

               public void run() {
                  this.val$task.run();
               }
            };
            this.queue.add(var6);
            this.workerRunningState = SequentialExecutor.WorkerRunningState.QUEUING;
         } catch (Throwable var215) {
            var10000 = var215;
            var10001 = false;
            break label1992;
         }

         boolean var3 = true;
         boolean var2 = true;

         label1993: {
            Object var219;
            try {
               this.executor.execute(this.worker);
               break label1993;
            } catch (RuntimeException var213) {
               var219 = var213;
            } catch (Error var214) {
               var219 = var214;
            }

            var7 = this.queue;
            synchronized(var7){}

            label1994: {
               label1950: {
                  label1949: {
                     label1948: {
                        try {
                           if (this.workerRunningState != SequentialExecutor.WorkerRunningState.IDLE && this.workerRunningState != SequentialExecutor.WorkerRunningState.QUEUING) {
                              break label1948;
                           }
                        } catch (Throwable var210) {
                           var10000 = var210;
                           var10001 = false;
                           break label1994;
                        }

                        try {
                           if (this.queue.removeLastOccurrence(var6)) {
                              break label1949;
                           }
                        } catch (Throwable var209) {
                           var10000 = var209;
                           var10001 = false;
                           break label1994;
                        }
                     }

                     var2 = false;
                     break label1950;
                  }

                  var2 = var3;
               }

               label1935: {
                  try {
                     if (!(var219 instanceof RejectedExecutionException)) {
                        break label1935;
                     }
                  } catch (Throwable var208) {
                     var10000 = var208;
                     var10001 = false;
                     break label1994;
                  }

                  if (!var2) {
                     try {
                        return;
                     } catch (Throwable var206) {
                        var10000 = var206;
                        var10001 = false;
                        break label1994;
                     }
                  }
               }

               label1929:
               try {
                  throw var219;
               } catch (Throwable var207) {
                  var10000 = var207;
                  var10001 = false;
                  break label1929;
               }
            }

            while(true) {
               var218 = var10000;

               try {
                  throw var218;
               } catch (Throwable var205) {
                  var10000 = var205;
                  var10001 = false;
                  continue;
               }
            }
         }

         if (this.workerRunningState == SequentialExecutor.WorkerRunningState.QUEUING) {
            var2 = false;
         }

         if (var2) {
            return;
         }

         Deque var220 = this.queue;
         synchronized(var220){}

         label1962: {
            try {
               if (this.workerRunCount == var4 && this.workerRunningState == SequentialExecutor.WorkerRunningState.QUEUING) {
                  this.workerRunningState = SequentialExecutor.WorkerRunningState.QUEUED;
               }
            } catch (Throwable var212) {
               var10000 = var212;
               var10001 = false;
               break label1962;
            }

            label1959:
            try {
               return;
            } catch (Throwable var211) {
               var10000 = var211;
               var10001 = false;
               break label1959;
            }
         }

         while(true) {
            var218 = var10000;

            try {
               throw var218;
            } catch (Throwable var203) {
               var10000 = var203;
               var10001 = false;
               continue;
            }
         }
      }

      while(true) {
         var218 = var10000;

         try {
            throw var218;
         } catch (Throwable var204) {
            var10000 = var204;
            var10001 = false;
            continue;
         }
      }
   }

   private final class QueueWorker implements Runnable {
      final SequentialExecutor this$0;

      private QueueWorker(SequentialExecutor var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      QueueWorker(SequentialExecutor var1, Object var2) {
         this(var1);
      }

      private void workOnQueue() {
         // $FF: Couldn't be decompiled
      }

      public void run() {
         // $FF: Couldn't be decompiled
      }
   }

   static enum WorkerRunningState {
      private static final WorkerRunningState[] $VALUES;
      IDLE,
      QUEUED,
      QUEUING,
      RUNNING;

      static {
         WorkerRunningState var3 = new WorkerRunningState("IDLE", 0);
         IDLE = var3;
         WorkerRunningState var0 = new WorkerRunningState("QUEUING", 1);
         QUEUING = var0;
         WorkerRunningState var1 = new WorkerRunningState("QUEUED", 2);
         QUEUED = var1;
         WorkerRunningState var2 = new WorkerRunningState("RUNNING", 3);
         RUNNING = var2;
         $VALUES = new WorkerRunningState[]{var3, var0, var1, var2};
      }
   }
}
