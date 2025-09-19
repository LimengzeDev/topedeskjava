package androidx.work.impl;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.core.content.ContextCompat;
import androidx.work.Configuration;
import androidx.work.ForegroundInfo;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.foreground.SystemForegroundDispatcher;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.impl.utils.WakeLocks;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

public class Processor implements ExecutionListener, ForegroundProcessor {
   private static final String FOREGROUND_WAKELOCK_TAG = "ProcessorForegroundLck";
   private static final String TAG = Logger.tagWithPrefix("Processor");
   private Context mAppContext;
   private Set<String> mCancelledIds;
   private Configuration mConfiguration;
   private Map<String, WorkerWrapper> mEnqueuedWorkMap;
   private PowerManager.WakeLock mForegroundLock;
   private Map<String, WorkerWrapper> mForegroundWorkMap;
   private final Object mLock;
   private final List<ExecutionListener> mOuterListeners;
   private List<Scheduler> mSchedulers;
   private WorkDatabase mWorkDatabase;
   private TaskExecutor mWorkTaskExecutor;

   public Processor(Context var1, Configuration var2, TaskExecutor var3, WorkDatabase var4, List<Scheduler> var5) {
      this.mAppContext = var1;
      this.mConfiguration = var2;
      this.mWorkTaskExecutor = var3;
      this.mWorkDatabase = var4;
      this.mEnqueuedWorkMap = new HashMap();
      this.mForegroundWorkMap = new HashMap();
      this.mSchedulers = var5;
      this.mCancelledIds = new HashSet();
      this.mOuterListeners = new ArrayList();
      this.mForegroundLock = null;
      this.mLock = new Object();
   }

   private static boolean interrupt(String var0, WorkerWrapper var1) {
      if (var1 != null) {
         var1.interrupt();
         Logger.get().debug(TAG, String.format("WorkerWrapper interrupted for %s", var0));
         return true;
      } else {
         Logger.get().debug(TAG, String.format("WorkerWrapper could not be found for %s", var0));
         return false;
      }
   }

   private void stopForegroundService() {
      Object var1 = this.mLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label421: {
         label425: {
            SystemForegroundService var2;
            try {
               if (this.mForegroundWorkMap.isEmpty() ^ true) {
                  break label425;
               }

               var2 = SystemForegroundService.getInstance();
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label421;
            }

            if (var2 != null) {
               try {
                  Logger.get().debug(TAG, "No more foreground work. Stopping SystemForegroundService");
                  var2.stopForegroundService();
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label421;
               }
            } else {
               try {
                  Logger.get().debug(TAG, "No more foreground work. SystemForegroundService is already stopped");
               } catch (Throwable var56) {
                  var10000 = var56;
                  var10001 = false;
                  break label421;
               }
            }

            PowerManager.WakeLock var59;
            try {
               var59 = this.mForegroundLock;
            } catch (Throwable var55) {
               var10000 = var55;
               var10001 = false;
               break label421;
            }

            if (var59 != null) {
               try {
                  var59.release();
                  this.mForegroundLock = null;
               } catch (Throwable var54) {
                  var10000 = var54;
                  var10001 = false;
                  break label421;
               }
            }
         }

         label405:
         try {
            return;
         } catch (Throwable var53) {
            var10000 = var53;
            var10001 = false;
            break label405;
         }
      }

      while(true) {
         Throwable var60 = var10000;

         try {
            throw var60;
         } catch (Throwable var52) {
            var10000 = var52;
            var10001 = false;
            continue;
         }
      }
   }

   public void addExecutionListener(ExecutionListener param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean hasWork() {
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label151: {
         boolean var1;
         label150: {
            label149: {
               try {
                  if (this.mEnqueuedWorkMap.isEmpty() && this.mForegroundWorkMap.isEmpty()) {
                     break label149;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label151;
               }

               var1 = true;
               break label150;
            }

            var1 = false;
         }

         label140:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label140;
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

   public boolean isCancelled(String param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean isEnqueued(String var1) {
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label151: {
         boolean var2;
         label150: {
            label149: {
               try {
                  if (!this.mEnqueuedWorkMap.containsKey(var1) && !this.mForegroundWorkMap.containsKey(var1)) {
                     break label149;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label151;
               }

               var2 = true;
               break label150;
            }

            var2 = false;
         }

         label140:
         try {
            return var2;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label140;
         }
      }

      while(true) {
         Throwable var16 = var10000;

         try {
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isEnqueuedInForeground(String param1) {
      // $FF: Couldn't be decompiled
   }

   public void onExecuted(String var1, boolean var2) {
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label198: {
         Iterator var4;
         try {
            this.mEnqueuedWorkMap.remove(var1);
            Logger.get().debug(TAG, String.format("%s %s executed; reschedule = %s", this.getClass().getSimpleName(), var1, var2));
            var4 = this.mOuterListeners.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label198;
         }

         while(true) {
            try {
               if (var4.hasNext()) {
                  ((ExecutionListener)var4.next()).onExecuted(var1, var2);
                  continue;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }

            try {
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public void removeExecutionListener(ExecutionListener param1) {
      // $FF: Couldn't be decompiled
   }

   public void startForeground(String var1, ForegroundInfo var2) {
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label259: {
         WorkerWrapper var4;
         try {
            Logger.get().info(TAG, String.format("Moving WorkSpec (%s) to the foreground", var1));
            var4 = (WorkerWrapper)this.mEnqueuedWorkMap.remove(var1);
         } catch (Throwable var35) {
            var10000 = var35;
            var10001 = false;
            break label259;
         }

         if (var4 != null) {
            try {
               if (this.mForegroundLock == null) {
                  PowerManager.WakeLock var5 = WakeLocks.newWakeLock(this.mAppContext, "ProcessorForegroundLck");
                  this.mForegroundLock = var5;
                  var5.acquire();
               }
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label259;
            }

            try {
               this.mForegroundWorkMap.put(var1, var4);
               Intent var36 = SystemForegroundDispatcher.createStartForegroundIntent(this.mAppContext, var1, var2);
               ContextCompat.startForegroundService(this.mAppContext, var36);
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label259;
            }
         }

         label243:
         try {
            return;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            break label243;
         }
      }

      while(true) {
         Throwable var37 = var10000;

         try {
            throw var37;
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean startWork(String var1) {
      return this.startWork(var1, (WorkerParameters.RuntimeExtras)null);
   }

   public boolean startWork(String var1, WorkerParameters.RuntimeExtras var2) {
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label137: {
         try {
            if (this.mEnqueuedWorkMap.containsKey(var1)) {
               Logger.get().debug(TAG, String.format("Work %s is already enqueued for processing", var1));
               return false;
            }
         } catch (Throwable var17) {
            var10000 = var17;
            var10001 = false;
            break label137;
         }

         WorkerWrapper var5;
         try {
            WorkerWrapper.Builder var4 = new WorkerWrapper.Builder(this.mAppContext, this.mConfiguration, this.mWorkTaskExecutor, this, this.mWorkDatabase, var1);
            var5 = var4.withSchedulers(this.mSchedulers).withRuntimeExtras(var2).build();
            ListenableFuture var19 = var5.getFuture();
            FutureListener var20 = new FutureListener(this, var1, var19);
            var19.addListener(var20, this.mWorkTaskExecutor.getMainThreadExecutor());
            this.mEnqueuedWorkMap.put(var1, var5);
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label137;
         }

         this.mWorkTaskExecutor.getBackgroundExecutor().execute(var5);
         Logger.get().debug(TAG, String.format("%s: processing %s", this.getClass().getSimpleName(), var1));
         return true;
      }

      while(true) {
         Throwable var18 = var10000;

         try {
            throw var18;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean stopAndCancelWork(String var1) {
      Object var6 = this.mLock;
      synchronized(var6){}

      Throwable var10000;
      boolean var10001;
      label466: {
         Logger var4;
         String var5;
         try {
            var4 = Logger.get();
            var5 = TAG;
         } catch (Throwable var62) {
            var10000 = var62;
            var10001 = false;
            break label466;
         }

         boolean var2 = true;

         WorkerWrapper var65;
         try {
            var4.debug(var5, String.format("Processor cancelling %s", var1));
            this.mCancelledIds.add(var1);
            var65 = (WorkerWrapper)this.mForegroundWorkMap.remove(var1);
         } catch (Throwable var61) {
            var10000 = var61;
            var10001 = false;
            break label466;
         }

         if (var65 == null) {
            var2 = false;
         }

         WorkerWrapper var64 = var65;
         if (var65 == null) {
            try {
               var64 = (WorkerWrapper)this.mEnqueuedWorkMap.remove(var1);
            } catch (Throwable var60) {
               var10000 = var60;
               var10001 = false;
               break label466;
            }
         }

         boolean var3;
         try {
            var3 = interrupt(var1, var64);
         } catch (Throwable var59) {
            var10000 = var59;
            var10001 = false;
            break label466;
         }

         if (var2) {
            try {
               this.stopForegroundService();
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label466;
            }
         }

         label443:
         try {
            return var3;
         } catch (Throwable var57) {
            var10000 = var57;
            var10001 = false;
            break label443;
         }
      }

      while(true) {
         Throwable var63 = var10000;

         try {
            throw var63;
         } catch (Throwable var56) {
            var10000 = var56;
            var10001 = false;
            continue;
         }
      }
   }

   public void stopForeground(String param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean stopForegroundWork(String param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean stopWork(String param1) {
      // $FF: Couldn't be decompiled
   }

   private static class FutureListener implements Runnable {
      private ExecutionListener mExecutionListener;
      private ListenableFuture<Boolean> mFuture;
      private String mWorkSpecId;

      FutureListener(ExecutionListener var1, String var2, ListenableFuture<Boolean> var3) {
         this.mExecutionListener = var1;
         this.mWorkSpecId = var2;
         this.mFuture = var3;
      }

      public void run() {
         boolean var1;
         try {
            var1 = (Boolean)this.mFuture.get();
         } catch (ExecutionException | InterruptedException var3) {
            var1 = true;
         }

         this.mExecutionListener.onExecuted(this.mWorkSpecId, var1);
      }
   }
}
