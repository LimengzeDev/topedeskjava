package androidx.work.impl.utils;

import androidx.work.Operation;
import androidx.work.impl.OperationImpl;
import androidx.work.impl.WorkManagerImpl;

public class PruneWorkRunnable implements Runnable {
   private final OperationImpl mOperation;
   private final WorkManagerImpl mWorkManagerImpl;

   public PruneWorkRunnable(WorkManagerImpl var1) {
      this.mWorkManagerImpl = var1;
      this.mOperation = new OperationImpl();
   }

   public Operation getOperation() {
      return this.mOperation;
   }

   public void run() {
      try {
         this.mWorkManagerImpl.getWorkDatabase().workSpecDao().pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast();
         this.mOperation.setState(Operation.SUCCESS);
      } catch (Throwable var3) {
         this.mOperation.setState(new Operation.State.FAILURE(var3));
         return;
      }

   }
}
