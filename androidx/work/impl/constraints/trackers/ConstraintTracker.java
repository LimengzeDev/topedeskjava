package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.work.Logger;
import androidx.work.impl.constraints.ConstraintListener;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

public abstract class ConstraintTracker<T> {
   private static final String TAG = Logger.tagWithPrefix("ConstraintTracker");
   protected final Context mAppContext;
   T mCurrentState;
   private final Set<ConstraintListener<T>> mListeners = new LinkedHashSet();
   private final Object mLock = new Object();
   protected final TaskExecutor mTaskExecutor;

   ConstraintTracker(Context var1, TaskExecutor var2) {
      this.mAppContext = var1.getApplicationContext();
      this.mTaskExecutor = var2;
   }

   public void addListener(ConstraintListener<T> var1) {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label197: {
         label196: {
            try {
               if (!this.mListeners.add(var1)) {
                  break label196;
               }

               if (this.mListeners.size() == 1) {
                  this.mCurrentState = this.getInitialState();
                  Logger.get().debug(TAG, String.format("%s: initial state = %s", this.getClass().getSimpleName(), this.mCurrentState));
                  this.startTracking();
               }
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label197;
            }

            try {
               var1.onConstraintChanged(this.mCurrentState);
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label197;
            }
         }

         label189:
         try {
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            break label189;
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

   public abstract T getInitialState();

   public void removeListener(ConstraintListener<T> var1) {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label130: {
         try {
            if (this.mListeners.remove(var1) && this.mListeners.isEmpty()) {
               this.stopTracking();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label130;
         }

         label127:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label127;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public void setState(T var1) {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label291: {
         Object var3;
         try {
            var3 = this.mCurrentState;
         } catch (Throwable var34) {
            var10000 = var34;
            var10001 = false;
            break label291;
         }

         label283: {
            if (var3 != var1) {
               if (var3 == null) {
                  break label283;
               }

               try {
                  if (!var3.equals(var1)) {
                     break label283;
                  }
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label291;
               }
            }

            try {
               return;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label291;
            }
         }

         label272:
         try {
            this.mCurrentState = var1;
            ArrayList var37 = new ArrayList(this.mListeners);
            Executor var4 = this.mTaskExecutor.getMainThreadExecutor();
            Runnable var36 = new Runnable(this, var37) {
               final ConstraintTracker this$0;
               final List val$listenersList;

               {
                  this.this$0 = var1;
                  this.val$listenersList = var2;
               }

               public void run() {
                  Iterator var1 = this.val$listenersList.iterator();

                  while(var1.hasNext()) {
                     ((ConstraintListener)var1.next()).onConstraintChanged(this.this$0.mCurrentState);
                  }

               }
            };
            var4.execute(var36);
            return;
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            break label272;
         }
      }

      while(true) {
         Throwable var35 = var10000;

         try {
            throw var35;
         } catch (Throwable var30) {
            var10000 = var30;
            var10001 = false;
            continue;
         }
      }
   }

   public abstract void startTracking();

   public abstract void stopTracking();
}
