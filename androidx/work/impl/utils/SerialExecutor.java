package androidx.work.impl.utils;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

public class SerialExecutor implements Executor {
   private volatile Runnable mActive;
   private final Executor mExecutor;
   private final Object mLock;
   private final ArrayDeque<Task> mTasks;

   public SerialExecutor(Executor var1) {
      this.mExecutor = var1;
      this.mTasks = new ArrayDeque();
      this.mLock = new Object();
   }

   public void execute(Runnable var1) {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            ArrayDeque var4 = this.mTasks;
            Task var3 = new Task(this, var1);
            var4.add(var3);
            if (this.mActive == null) {
               this.scheduleNext();
            }
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var17 = var10000;

         try {
            throw var17;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            continue;
         }
      }
   }

   public Executor getDelegatedExecutor() {
      return this.mExecutor;
   }

   public boolean hasPendingTasks() {
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (!this.mTasks.isEmpty()) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   void scheduleNext() {
      Object var1 = this.mLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label176: {
         Runnable var2;
         try {
            var2 = (Runnable)this.mTasks.poll();
            this.mActive = var2;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label176;
         }

         if (var2 != null) {
            try {
               this.mExecutor.execute(this.mActive);
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label176;
            }
         }

         label165:
         try {
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label165;
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   static class Task implements Runnable {
      final Runnable mRunnable;
      final SerialExecutor mSerialExecutor;

      Task(SerialExecutor var1, Runnable var2) {
         this.mSerialExecutor = var1;
         this.mRunnable = var2;
      }

      public void run() {
         try {
            this.mRunnable.run();
         } finally {
            this.mSerialExecutor.scheduleNext();
         }

      }
   }
}
