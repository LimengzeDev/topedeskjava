package androidx.work.impl.constraints.controllers;

import android.content.Context;
import android.os.Build.VERSION;
import androidx.work.NetworkType;
import androidx.work.impl.constraints.NetworkState;
import androidx.work.impl.constraints.trackers.Trackers;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;

public class NetworkConnectedController extends ConstraintController<NetworkState> {
   public NetworkConnectedController(Context var1, TaskExecutor var2) {
      super(Trackers.getInstance(var1, var2).getNetworkStateTracker());
   }

   boolean hasConstraint(WorkSpec var1) {
      boolean var2;
      if (var1.constraints.getRequiredNetworkType() == NetworkType.CONNECTED) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   boolean isConstrained(NetworkState var1) {
      int var2 = VERSION.SDK_INT;
      boolean var4 = true;
      if (var2 >= 26) {
         boolean var3 = var4;
         if (var1.isConnected()) {
            if (!var1.isValidated()) {
               var3 = var4;
            } else {
               var3 = false;
            }
         }

         return var3;
      } else {
         return var1.isConnected() ^ true;
      }
   }
}
