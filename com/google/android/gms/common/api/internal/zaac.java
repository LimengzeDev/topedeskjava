package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;

final class zaac implements PendingResult.StatusListener {
   private final BasePendingResult zafm;
   private final zaab zafn;

   zaac(zaab var1, BasePendingResult var2) {
      this.zafn = var1;
      this.zafm = var2;
   }

   public final void onComplete(Status var1) {
      zaab.zaa(this.zafn).remove(this.zafm);
   }
}
