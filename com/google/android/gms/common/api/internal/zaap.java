package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

final class zaap extends zabf {
   private final BaseGmsClient.ConnectionProgressReportCallbacks zago;

   zaap(zaan var1, zabd var2, BaseGmsClient.ConnectionProgressReportCallbacks var3) {
      super(var2);
      this.zago = var3;
   }

   public final void zaan() {
      this.zago.onReportServiceBinding(new ConnectionResult(16, (PendingIntent)null));
   }
}
