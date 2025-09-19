package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.Processor;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.utils.SerialExecutor;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.WorkTimer;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SystemAlarmDispatcher implements ExecutionListener {
   private static final int DEFAULT_START_ID = 0;
   private static final String KEY_START_ID = "KEY_START_ID";
   private static final String PROCESS_COMMAND_TAG = "ProcessCommand";
   static final String TAG = Logger.tagWithPrefix("SystemAlarmDispatcher");
   final CommandHandler mCommandHandler;
   private CommandsCompletedListener mCompletedListener;
   final Context mContext;
   Intent mCurrentIntent;
   final List<Intent> mIntents;
   private final Handler mMainHandler;
   private final Processor mProcessor;
   private final TaskExecutor mTaskExecutor;
   private final WorkManagerImpl mWorkManager;
   private final WorkTimer mWorkTimer;

   SystemAlarmDispatcher(Context var1) {
      this(var1, (Processor)null, (WorkManagerImpl)null);
   }

   SystemAlarmDispatcher(Context var1, Processor var2, WorkManagerImpl var3) {
      Context var4 = var1.getApplicationContext();
      this.mContext = var4;
      this.mCommandHandler = new CommandHandler(var4);
      this.mWorkTimer = new WorkTimer();
      if (var3 == null) {
         var3 = WorkManagerImpl.getInstance(var1);
      }

      this.mWorkManager = var3;
      if (var2 == null) {
         var2 = var3.getProcessor();
      }

      this.mProcessor = var2;
      this.mTaskExecutor = var3.getWorkTaskExecutor();
      var2.addExecutionListener(this);
      this.mIntents = new ArrayList();
      this.mCurrentIntent = null;
      this.mMainHandler = new Handler(Looper.getMainLooper());
   }

   private void assertMainThread() {
      if (this.mMainHandler.getLooper().getThread() != Thread.currentThread()) {
         throw new IllegalStateException("Needs to be invoked on the main thread.");
      }
   }

   private boolean hasIntentWithAction(String var1) {
      this.assertMainThread();
      List var2 = this.mIntents;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label202: {
         Iterator var3;
         try {
            var3 = this.mIntents.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label202;
         }

         try {
            while(var3.hasNext()) {
               if (var1.equals(((Intent)var3.next()).getAction())) {
                  return true;
               }
            }
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label202;
         }

         label192:
         try {
            return false;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label192;
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   private void processCommand() {
      this.assertMainThread();
      PowerManager.WakeLock var1 = WakeLocks.newWakeLock(this.mContext, "ProcessCommand");

      try {
         var1.acquire();
         TaskExecutor var2 = this.mWorkManager.getWorkTaskExecutor();
         Runnable var3 = new Runnable(this) {
            final SystemAlarmDispatcher this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
               // $FF: Couldn't be decompiled
            }
         };
         var2.executeOnBackgroundThread(var3);
      } finally {
         var1.release();
      }

   }

   public boolean add(Intent var1, int var2) {
      Logger var5 = Logger.get();
      String var4 = TAG;
      boolean var3 = false;
      var5.debug(var4, String.format("Adding command %s (%s)", var1, var2));
      this.assertMainThread();
      String var39 = var1.getAction();
      if (TextUtils.isEmpty(var39)) {
         Logger.get().warning(var4, "Unknown command. Ignoring");
         return false;
      } else if ("ACTION_CONSTRAINTS_CHANGED".equals(var39) && this.hasIntentWithAction("ACTION_CONSTRAINTS_CHANGED")) {
         return false;
      } else {
         var1.putExtra("KEY_START_ID", var2);
         List var38 = this.mIntents;
         synchronized(var38){}
         boolean var37 = var3;

         Throwable var10000;
         boolean var10001;
         label325: {
            label317: {
               try {
                  if (this.mIntents.isEmpty()) {
                     break label317;
                  }
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break label325;
               }

               var37 = true;
            }

            try {
               this.mIntents.add(var1);
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label325;
            }

            if (!var37) {
               try {
                  this.processCommand();
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label325;
               }
            }

            label305:
            try {
               return true;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label305;
            }
         }

         while(true) {
            Throwable var36 = var10000;

            try {
               throw var36;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               continue;
            }
         }
      }
   }

   void dequeueAndCheckForCompletion() {
      Logger var1 = Logger.get();
      String var2 = TAG;
      var1.debug(var2, "Checking if commands are complete.");
      this.assertMainThread();
      List var60 = this.mIntents;
      synchronized(var60){}

      Throwable var10000;
      boolean var10001;
      label591: {
         label598: {
            try {
               if (this.mCurrentIntent != null) {
                  Logger.get().debug(var2, String.format("Removing command %s", this.mCurrentIntent));
                  if (!((Intent)this.mIntents.remove(0)).equals(this.mCurrentIntent)) {
                     break label598;
                  }

                  this.mCurrentIntent = null;
               }
            } catch (Throwable var59) {
               var10000 = var59;
               var10001 = false;
               break label591;
            }

            label579: {
               label578: {
                  CommandsCompletedListener var61;
                  try {
                     SerialExecutor var3 = this.mTaskExecutor.getBackgroundExecutor();
                     if (this.mCommandHandler.hasPendingCommands() || !this.mIntents.isEmpty() || var3.hasPendingTasks()) {
                        break label578;
                     }

                     Logger.get().debug(var2, "No more commands & intents.");
                     var61 = this.mCompletedListener;
                  } catch (Throwable var58) {
                     var10000 = var58;
                     var10001 = false;
                     break label591;
                  }

                  if (var61 != null) {
                     try {
                        var61.onAllCommandsCompleted();
                     } catch (Throwable var57) {
                        var10000 = var57;
                        var10001 = false;
                        break label591;
                     }
                  }
                  break label579;
               }

               try {
                  if (!this.mIntents.isEmpty()) {
                     this.processCommand();
                  }
               } catch (Throwable var56) {
                  var10000 = var56;
                  var10001 = false;
                  break label591;
               }
            }

            try {
               return;
            } catch (Throwable var55) {
               var10000 = var55;
               var10001 = false;
               break label591;
            }
         }

         label561:
         try {
            IllegalStateException var63 = new IllegalStateException("Dequeue-d command is not the first.");
            throw var63;
         } catch (Throwable var54) {
            var10000 = var54;
            var10001 = false;
            break label561;
         }
      }

      while(true) {
         Throwable var62 = var10000;

         try {
            throw var62;
         } catch (Throwable var53) {
            var10000 = var53;
            var10001 = false;
            continue;
         }
      }
   }

   Processor getProcessor() {
      return this.mProcessor;
   }

   TaskExecutor getTaskExecutor() {
      return this.mTaskExecutor;
   }

   WorkManagerImpl getWorkManager() {
      return this.mWorkManager;
   }

   WorkTimer getWorkTimer() {
      return this.mWorkTimer;
   }

   void onDestroy() {
      Logger.get().debug(TAG, "Destroying SystemAlarmDispatcher");
      this.mProcessor.removeExecutionListener(this);
      this.mWorkTimer.onDestroy();
      this.mCompletedListener = null;
   }

   public void onExecuted(String var1, boolean var2) {
      this.postOnMainThread(new AddRunnable(this, CommandHandler.createExecutionCompletedIntent(this.mContext, var1, var2), 0));
   }

   void postOnMainThread(Runnable var1) {
      this.mMainHandler.post(var1);
   }

   void setCompletedListener(CommandsCompletedListener var1) {
      if (this.mCompletedListener != null) {
         Logger.get().error(TAG, "A completion listener for SystemAlarmDispatcher already exists.");
      } else {
         this.mCompletedListener = var1;
      }
   }

   static class AddRunnable implements Runnable {
      private final SystemAlarmDispatcher mDispatcher;
      private final Intent mIntent;
      private final int mStartId;

      AddRunnable(SystemAlarmDispatcher var1, Intent var2, int var3) {
         this.mDispatcher = var1;
         this.mIntent = var2;
         this.mStartId = var3;
      }

      public void run() {
         this.mDispatcher.add(this.mIntent, this.mStartId);
      }
   }

   interface CommandsCompletedListener {
      void onAllCommandsCompleted();
   }

   static class DequeueAndCheckForCompletion implements Runnable {
      private final SystemAlarmDispatcher mDispatcher;

      DequeueAndCheckForCompletion(SystemAlarmDispatcher var1) {
         this.mDispatcher = var1;
      }

      public void run() {
         this.mDispatcher.dequeueAndCheckForCompletion();
      }
   }
}
