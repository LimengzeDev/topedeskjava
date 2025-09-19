package androidx.work.impl.constraints.controllers;

import android.content.Context;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

public class BatteryChargingController extends ConstraintController<Boolean> {
   public BatteryChargingController(Context var1, TaskExecutor var2) {
      super(Trackers.getInstance(var1, var2).getBatteryChargingTracker());
   }

   boolean hasConstraint(WorkSpec var1) {
      return var1.constraints.requiresCharging();
   }

   boolean isConstrained(Boolean var1) {
      return var1 ^ true;
   }
}
