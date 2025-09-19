package androidx.work.impl;

import androidx.work.impl.model.WorkSpec;

public interface Scheduler {
   int MAX_SCHEDULER_LIMIT = 50;

   void cancel(String var1);

   void schedule(WorkSpec... var1);
}
