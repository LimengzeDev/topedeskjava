package io.sentry.android.core;

import android.content.Context;
import io.sentry.ILogger;
import io.sentry.android.core.internal.util.ConnectivityChecker;
import io.sentry.transport.ITransportGate;

final class AndroidTransportGate implements ITransportGate {
   private final Context context;
   private final ILogger logger;

   AndroidTransportGate(Context var1, ILogger var2) {
      this.context = var1;
      this.logger = var2;
   }

   public boolean isConnected() {
      return this.isConnected(ConnectivityChecker.getConnectionStatus(this.context, this.logger));
   }

   boolean isConnected(ConnectivityChecker.Status var1) {
      int var2 = null.$SwitchMap$io$sentry$android$core$internal$util$ConnectivityChecker$Status[var1.ordinal()];
      return var2 == 1 || var2 == 2 || var2 == 3;
   }
}
