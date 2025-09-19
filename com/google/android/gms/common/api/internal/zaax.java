package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.GmsClientEventManager;

final class zaax implements GmsClientEventManager.GmsClientEventState {
   private final zaaw zahh;

   zaax(zaaw var1) {
      this.zahh = var1;
   }

   public final Bundle getConnectionHint() {
      return null;
   }

   public final boolean isConnected() {
      return this.zahh.isConnected();
   }
}
