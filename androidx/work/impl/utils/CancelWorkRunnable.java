package androidx.work.impl.utils;

import androidx.work.Operation;
import androidx.work.WorkInfo;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.Scheduler;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.model.DependencyDao;
import androidx.work.impl.model.WorkSpecDao;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

public abstract class CancelWorkRunnable implements Runnable {
   private final OperationImpl mOperation = new OperationImpl();

   public static CancelWorkRunnable forAll(WorkManagerImpl var0) {
      return new CancelWorkRunnable(var0) {
         final WorkManagerImpl val$workManagerImpl;

         {
            this.val$workManagerImpl = var1;
         }

         void runInternal() {
            WorkDatabase var1 = this.val$workManagerImpl.getWorkDatabase();
            var1.beginTransaction();

            label133: {
               Throwable var10000;
               label132: {
                  boolean var10001;
                  Iterator var2;
                  try {
                     var2 = var1.workSpecDao().getAllUnfinishedWork().iterator();
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label132;
                  }

                  while(true) {
                     try {
                        if (var2.hasNext()) {
                           String var3 = (String)var2.next();
                           this.cancel(this.val$workManagerImpl, var3);
                           continue;
                        }
                     } catch (Throwable var15) {
                        var10000 = var15;
                        var10001 = false;
                        break;
                     }

                     try {
                        PreferenceUtils var17 = new PreferenceUtils(this.val$workManagerImpl.getWorkDatabase());
                        var17.setLastCancelAllTimeMillis(System.currentTimeMillis());
                        var1.setTransactionSuccessful();
                        break label133;
                     } catch (Throwable var13) {
                        var10000 = var13;
                        var10001 = false;
                        break;
                     }
                  }
               }

               Throwable var16 = var10000;
               var1.endTransaction();
               throw var16;
            }

            var1.endTransaction();
         }
      };
   }

   public static CancelWorkRunnable forId(UUID var0, WorkManagerImpl var1) {
      return new CancelWorkRunnable(var1, var0) {
         final UUID val$id;
         final WorkManagerImpl val$workManagerImpl;

         {
            this.val$workManagerImpl = var1;
            this.val$id = var2;
         }

         void runInternal() {
            WorkDatabase var2 = this.val$workManagerImpl.getWorkDatabase();
            var2.beginTransaction();

            try {
               this.cancel(this.val$workManagerImpl, this.val$id.toString());
               var2.setTransactionSuccessful();
            } finally {
               var2.endTransaction();
            }

            this.reschedulePendingWorkers(this.val$workManagerImpl);
         }
      };
   }

   public static CancelWorkRunnable forName(String var0, WorkManagerImpl var1, boolean var2) {
      return new CancelWorkRunnable(var1, var0, var2) {
         final boolean val$allowReschedule;
         final String val$name;
         final WorkManagerImpl val$workManagerImpl;

         {
            this.val$workManagerImpl = var1;
            this.val$name = var2;
            this.val$allowReschedule = var3;
         }

         void runInternal() {
            WorkDatabase var1 = this.val$workManagerImpl.getWorkDatabase();
            var1.beginTransaction();

            label149: {
               Throwable var10000;
               label148: {
                  boolean var10001;
                  Iterator var2;
                  try {
                     var2 = var1.workSpecDao().getUnfinishedWorkWithName(this.val$name).iterator();
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label148;
                  }

                  while(true) {
                     try {
                        if (var2.hasNext()) {
                           String var3 = (String)var2.next();
                           this.cancel(this.val$workManagerImpl, var3);
                           continue;
                        }
                     } catch (Throwable var15) {
                        var10000 = var15;
                        var10001 = false;
                        break;
                     }

                     try {
                        var1.setTransactionSuccessful();
                        break label149;
                     } catch (Throwable var13) {
                        var10000 = var13;
                        var10001 = false;
                        break;
                     }
                  }
               }

               Throwable var16 = var10000;
               var1.endTransaction();
               throw var16;
            }

            var1.endTransaction();
            if (this.val$allowReschedule) {
               this.reschedulePendingWorkers(this.val$workManagerImpl);
            }

         }
      };
   }

   public static CancelWorkRunnable forTag(String var0, WorkManagerImpl var1) {
      return new CancelWorkRunnable(var1, var0) {
         final String val$tag;
         final WorkManagerImpl val$workManagerImpl;

         {
            this.val$workManagerImpl = var1;
            this.val$tag = var2;
         }

         void runInternal() {
            WorkDatabase var1 = this.val$workManagerImpl.getWorkDatabase();
            var1.beginTransaction();

            label133: {
               Throwable var10000;
               label132: {
                  boolean var10001;
                  Iterator var2;
                  try {
                     var2 = var1.workSpecDao().getUnfinishedWorkWithTag(this.val$tag).iterator();
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label132;
                  }

                  while(true) {
                     try {
                        if (var2.hasNext()) {
                           String var3 = (String)var2.next();
                           this.cancel(this.val$workManagerImpl, var3);
                           continue;
                        }
                     } catch (Throwable var15) {
                        var10000 = var15;
                        var10001 = false;
                        break;
                     }

                     try {
                        var1.setTransactionSuccessful();
                        break label133;
                     } catch (Throwable var13) {
                        var10000 = var13;
                        var10001 = false;
                        break;
                     }
                  }
               }

               Throwable var16 = var10000;
               var1.endTransaction();
               throw var16;
            }

            var1.endTransaction();
            this.reschedulePendingWorkers(this.val$workManagerImpl);
         }
      };
   }

   private void iterativelyCancelWorkAndDependents(WorkDatabase var1, String var2) {
      WorkSpecDao var3 = var1.workSpecDao();
      DependencyDao var4 = var1.dependencyDao();
      LinkedList var6 = new LinkedList();
      var6.add(var2);

      for(; !var6.isEmpty(); var6.addAll(var4.getDependentWorkIds(var2))) {
         var2 = (String)var6.remove();
         WorkInfo.State var5 = var3.getState(var2);
         if (var5 != WorkInfo.State.SUCCEEDED && var5 != WorkInfo.State.FAILED) {
            var3.setState(WorkInfo.State.CANCELLED, var2);
         }
      }

   }

   void cancel(WorkManagerImpl var1, String var2) {
      this.iterativelyCancelWorkAndDependents(var1.getWorkDatabase(), var2);
      var1.getProcessor().stopAndCancelWork(var2);
      Iterator var3 = var1.getSchedulers().iterator();

      while(var3.hasNext()) {
         ((Scheduler)var3.next()).cancel(var2);
      }

   }

   public Operation getOperation() {
      return this.mOperation;
   }

   void reschedulePendingWorkers(WorkManagerImpl var1) {
      Schedulers.schedule(var1.getConfiguration(), var1.getWorkDatabase(), var1.getSchedulers());
   }

   public void run() {
      try {
         this.runInternal();
         this.mOperation.setState(Operation.SUCCESS);
      } catch (Throwable var3) {
         this.mOperation.setState(new Operation.State.FAILURE(var3));
         return;
      }

   }

   abstract void runInternal();
}
