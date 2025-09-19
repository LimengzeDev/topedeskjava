package androidx.work.impl.constraints;

import android.content.Context;
import androidx.work.Logger;
import androidx.work.impl.constraints.controllers.BatteryChargingController;
import androidx.work.impl.constraints.controllers.BatteryNotLowController;
import androidx.work.impl.constraints.controllers.ConstraintController;
import androidx.work.impl.constraints.controllers.NetworkConnectedController;
import androidx.work.impl.constraints.controllers.NetworkMeteredController;
import androidx.work.impl.constraints.controllers.NetworkNotRoamingController;
import androidx.work.impl.constraints.controllers.NetworkUnmeteredController;
import androidx.work.impl.constraints.controllers.StorageNotLowController;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class WorkConstraintsTracker implements ConstraintController.OnConstraintUpdatedCallback {
   private static final String TAG = Logger.tagWithPrefix("WorkConstraintsTracker");
   private final WorkConstraintsCallback mCallback;
   private final ConstraintController<?>[] mConstraintControllers;
   private final Object mLock;

   public WorkConstraintsTracker(Context var1, TaskExecutor var2, WorkConstraintsCallback var3) {
      var1 = var1.getApplicationContext();
      this.mCallback = var3;
      this.mConstraintControllers = new ConstraintController[]{new BatteryChargingController(var1, var2), new BatteryNotLowController(var1, var2), new StorageNotLowController(var1, var2), new NetworkConnectedController(var1, var2), new NetworkUnmeteredController(var1, var2), new NetworkNotRoamingController(var1, var2), new NetworkMeteredController(var1, var2)};
      this.mLock = new Object();
   }

   WorkConstraintsTracker(WorkConstraintsCallback var1, ConstraintController<?>[] var2) {
      this.mCallback = var1;
      this.mConstraintControllers = var2;
      this.mLock = new Object();
   }

   public boolean areAllConstraintsMet(String var1) {
      Object var4 = this.mLock;
      synchronized(var4){}

      Throwable var10000;
      boolean var10001;
      label241: {
         int var3;
         ConstraintController[] var5;
         try {
            var5 = this.mConstraintControllers;
            var3 = var5.length;
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label241;
         }

         int var2 = 0;

         while(true) {
            if (var2 >= var3) {
               try {
                  return true;
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break;
               }
            }

            ConstraintController var6 = var5[var2];

            try {
               if (var6.isWorkSpecConstrained(var1)) {
                  Logger.get().debug(TAG, String.format("Work %s constrained by %s", var1, var6.getClass().getSimpleName()));
                  return false;
               }
            } catch (Throwable var26) {
               var10000 = var26;
               var10001 = false;
               break;
            }

            ++var2;
         }
      }

      while(true) {
         Throwable var27 = var10000;

         try {
            throw var27;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            continue;
         }
      }
   }

   public void onConstraintMet(List<String> var1) {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label402: {
         ArrayList var3;
         Iterator var47;
         try {
            var3 = new ArrayList();
            var47 = var1.iterator();
         } catch (Throwable var45) {
            var10000 = var45;
            var10001 = false;
            break label402;
         }

         while(true) {
            try {
               if (!var47.hasNext()) {
                  break;
               }

               String var4 = (String)var47.next();
               if (this.areAllConstraintsMet(var4)) {
                  Logger.get().debug(TAG, String.format("Constraints met for %s", var4));
                  var3.add(var4);
               }
            } catch (Throwable var46) {
               var10000 = var46;
               var10001 = false;
               break label402;
            }
         }

         WorkConstraintsCallback var48;
         try {
            var48 = this.mCallback;
         } catch (Throwable var44) {
            var10000 = var44;
            var10001 = false;
            break label402;
         }

         if (var48 != null) {
            try {
               var48.onAllConstraintsMet(var3);
            } catch (Throwable var43) {
               var10000 = var43;
               var10001 = false;
               break label402;
            }
         }

         label378:
         try {
            return;
         } catch (Throwable var42) {
            var10000 = var42;
            var10001 = false;
            break label378;
         }
      }

      while(true) {
         Throwable var49 = var10000;

         try {
            throw var49;
         } catch (Throwable var41) {
            var10000 = var41;
            var10001 = false;
            continue;
         }
      }
   }

   public void onConstraintNotMet(List<String> var1) {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label176: {
         WorkConstraintsCallback var3;
         try {
            var3 = this.mCallback;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label176;
         }

         if (var3 != null) {
            try {
               var3.onAllConstraintsNotMet(var1);
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label176;
            }
         }

         label165:
         try {
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label165;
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

   public void replace(Iterable<WorkSpec> var1) {
      Object var5 = this.mLock;
      synchronized(var5){}

      Throwable var10000;
      boolean var10001;
      label745: {
         int var4;
         ConstraintController[] var6;
         try {
            var6 = this.mConstraintControllers;
            var4 = var6.length;
         } catch (Throwable var78) {
            var10000 = var78;
            var10001 = false;
            break label745;
         }

         byte var3 = 0;

         int var2;
         for(var2 = 0; var2 < var4; ++var2) {
            try {
               var6[var2].setCallback((ConstraintController.OnConstraintUpdatedCallback)null);
            } catch (Throwable var77) {
               var10000 = var77;
               var10001 = false;
               break label745;
            }
         }

         try {
            var6 = this.mConstraintControllers;
            var4 = var6.length;
         } catch (Throwable var76) {
            var10000 = var76;
            var10001 = false;
            break label745;
         }

         for(var2 = 0; var2 < var4; ++var2) {
            try {
               var6[var2].replace(var1);
            } catch (Throwable var75) {
               var10000 = var75;
               var10001 = false;
               break label745;
            }
         }

         ConstraintController[] var79;
         try {
            var79 = this.mConstraintControllers;
            var4 = var79.length;
         } catch (Throwable var74) {
            var10000 = var74;
            var10001 = false;
            break label745;
         }

         for(var2 = var3; var2 < var4; ++var2) {
            try {
               var79[var2].setCallback(this);
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label745;
            }
         }

         label705:
         try {
            return;
         } catch (Throwable var72) {
            var10000 = var72;
            var10001 = false;
            break label705;
         }
      }

      while(true) {
         Throwable var80 = var10000;

         try {
            throw var80;
         } catch (Throwable var71) {
            var10000 = var71;
            var10001 = false;
            continue;
         }
      }
   }

   public void reset() {
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label215: {
         int var2;
         ConstraintController[] var4;
         try {
            var4 = this.mConstraintControllers;
            var2 = var4.length;
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label215;
         }

         for(int var1 = 0; var1 < var2; ++var1) {
            try {
               var4[var1].reset();
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label215;
            }
         }

         label199:
         try {
            return;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label199;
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
}
