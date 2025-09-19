package com.google.android.gms.common.api;

import android.app.Activity;
import android.content.IntentSender;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;

public abstract class ResolvingResultCallbacks<R extends Result> extends ResultCallbacks<R> {
   private final Activity mActivity;
   private final int zzao;

   protected ResolvingResultCallbacks(Activity var1, int var2) {
      this.mActivity = (Activity)Preconditions.checkNotNull(var1, "Activity must not be null");
      this.zzao = var2;
   }

   public final void onFailure(Status var1) {
      if (var1.hasResolution()) {
         try {
            var1.startResolutionForResult(this.mActivity, this.zzao);
         } catch (IntentSender.SendIntentException var2) {
            Log.e("ResolvingResultCallback", "Failed to start resolution", var2);
            this.onUnresolvableFailure(new Status(8));
         }
      } else {
         this.onUnresolvableFailure(var1);
      }
   }

   public abstract void onSuccess(R var1);

   public abstract void onUnresolvableFailure(Status var1);
}
