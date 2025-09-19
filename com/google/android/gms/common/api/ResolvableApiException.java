package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;

public class ResolvableApiException extends ApiException {
   public ResolvableApiException(Status var1) {
      super(var1);
   }

   public PendingIntent getResolution() {
      return this.mStatus.getResolution();
   }

   public void startResolutionForResult(Activity var1, int var2) throws IntentSender.SendIntentException {
      this.mStatus.startResolutionForResult(var1, var2);
   }
}
