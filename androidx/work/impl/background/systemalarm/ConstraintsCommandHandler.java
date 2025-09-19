package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.work.Logger;
import androidx.work.impl.constraints.WorkConstraintsCallback;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class ConstraintsCommandHandler {
   private static final String TAG = Logger.tagWithPrefix("ConstraintsCmdHandler");
   private final Context mContext;
   private final SystemAlarmDispatcher mDispatcher;
   private final int mStartId;
   private final WorkConstraintsTracker mWorkConstraintsTracker;

   ConstraintsCommandHandler(Context var1, int var2, SystemAlarmDispatcher var3) {
      this.mContext = var1;
      this.mStartId = var2;
      this.mDispatcher = var3;
      this.mWorkConstraintsTracker = new WorkConstraintsTracker(var1, var3.getTaskExecutor(), (WorkConstraintsCallback)null);
   }

   void handleConstraintsChanged() {
      List var4 = this.mDispatcher.getWorkManager().getWorkDatabase().workSpecDao().getScheduledWork();
      ConstraintProxy.updateAll(this.mContext, var4);
      this.mWorkConstraintsTracker.replace(var4);
      ArrayList var3 = new ArrayList(var4.size());
      long var1 = System.currentTimeMillis();
      Iterator var8 = var4.iterator();

      while(true) {
         WorkSpec var5;
         String var6;
         do {
            do {
               if (!var8.hasNext()) {
                  Iterator var7 = var3.iterator();

                  while(var7.hasNext()) {
                     String var10 = ((WorkSpec)var7.next()).id;
                     Intent var9 = CommandHandler.createDelayMetIntent(this.mContext, var10);
                     Logger.get().debug(TAG, String.format("Creating a delay_met command for workSpec with id (%s)", var10));
                     SystemAlarmDispatcher var11 = this.mDispatcher;
                     var11.postOnMainThread(new SystemAlarmDispatcher.AddRunnable(var11, var9, this.mStartId));
                  }

                  this.mWorkConstraintsTracker.reset();
                  return;
               }

               var5 = (WorkSpec)var8.next();
               var6 = var5.id;
            } while(var1 < var5.calculateNextRunTime());
         } while(var5.hasConstraints() && !this.mWorkConstraintsTracker.areAllConstraintsMet(var6));

         var3.add(var5);
      }
   }
}
