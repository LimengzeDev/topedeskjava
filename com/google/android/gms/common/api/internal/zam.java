package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.Preconditions;

final class zam {
   private final int zadh;
   private final ConnectionResult zadi;

   zam(ConnectionResult var1, int var2) {
      Preconditions.checkNotNull(var1);
      this.zadi = var1;
      this.zadh = var2;
   }

   final ConnectionResult getConnectionResult() {
      return this.zadi;
   }

   final int zar() {
      return this.zadh;
   }
}
