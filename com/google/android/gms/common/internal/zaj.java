package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.TimeUnit;

final class zaj implements PendingResult.StatusListener {
   private final PendingResult zaov;
   private final TaskCompletionSource zaow;
   private final PendingResultUtil.ResultConverter zaox;
   private final PendingResultUtil.zaa zaoy;

   zaj(PendingResult var1, TaskCompletionSource var2, PendingResultUtil.ResultConverter var3, PendingResultUtil.zaa var4) {
      this.zaov = var1;
      this.zaow = var2;
      this.zaox = var3;
      this.zaoy = var4;
   }

   public final void onComplete(Status var1) {
      if (var1.isSuccess()) {
         Result var2 = this.zaov.await(0L, TimeUnit.MILLISECONDS);
         this.zaow.setResult(this.zaox.convert(var2));
      } else {
         this.zaow.setException(this.zaoy.zaf(var1));
      }
   }
}
