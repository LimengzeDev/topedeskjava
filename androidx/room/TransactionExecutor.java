package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

class TransactionExecutor implements Executor {
   private Runnable mActive;
   private final Executor mExecutor;
   private final ArrayDeque<Runnable> mTasks = new ArrayDeque();

   TransactionExecutor(Executor var1) {
      this.mExecutor = var1;
   }

   public void execute(Runnable var1) {
      synchronized(this){}

      try {
         ArrayDeque var2 = this.mTasks;
         Runnable var3 = new Runnable(this, var1) {
            final TransactionExecutor this$0;
            final Runnable val$command;

            {
               this.this$0 = var1;
               this.val$command = var2;
            }

            public void run() {
               try {
                  this.val$command.run();
               } finally {
                  this.this$0.scheduleNext();
               }

            }
         };
         var2.offer(var3);
         if (this.mActive == null) {
            this.scheduleNext();
         }
      } finally {
         ;
      }

   }

   void scheduleNext() {
      synchronized(this){}

      Throwable var10000;
      label75: {
         Runnable var1;
         boolean var10001;
         try {
            var1 = (Runnable)this.mTasks.poll();
            this.mActive = var1;
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label75;
         }

         if (var1 == null) {
            return;
         }

         label66:
         try {
            this.mExecutor.execute(var1);
            return;
         } catch (Throwable var6) {
            var10000 = var6;
            var10001 = false;
            break label66;
         }
      }

      Throwable var8 = var10000;
      throw var8;
   }
}
