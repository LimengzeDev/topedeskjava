package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;

public class zabu extends zal {
   private TaskCompletionSource<Void> zajp = new TaskCompletionSource();

   private zabu(LifecycleFragment var1) {
      super(var1);
      this.mLifecycleFragment.addCallback("GmsAvailabilityHelper", this);
   }

   public static zabu zac(Activity var0) {
      LifecycleFragment var1 = getFragment(var0);
      zabu var2 = (zabu)var1.getCallbackOrNull("GmsAvailabilityHelper", zabu.class);
      if (var2 != null) {
         if (var2.zajp.getTask().isComplete()) {
            var2.zajp = new TaskCompletionSource();
         }

         return var2;
      } else {
         return new zabu(var1);
      }
   }

   public final Task<Void> getTask() {
      return this.zajp.getTask();
   }

   public void onDestroy() {
      super.onDestroy();
      this.zajp.trySetException(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
   }

   protected final void zaa(ConnectionResult var1, int var2) {
      this.zajp.setException(ApiExceptionUtil.fromStatus(new Status(var1.getErrorCode(), var1.getErrorMessage(), var1.getResolution())));
   }

   protected final void zao() {
      int var1 = this.zacd.isGooglePlayServicesAvailable(this.mLifecycleFragment.getLifecycleActivity());
      if (var1 == 0) {
         this.zajp.setResult((Object)null);
      } else {
         if (!this.zajp.getTask().isComplete()) {
            this.zab(new ConnectionResult(var1, (PendingIntent)null), 0);
         }

      }
   }
}
