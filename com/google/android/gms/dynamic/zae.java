package com.google.android.gms.dynamic;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;

final class zae implements View.OnClickListener {
   private final Context val$context;
   private final Intent zaro;

   zae(Context var1, Intent var2) {
      this.val$context = var1;
      this.zaro = var2;
   }

   public final void onClick(View var1) {
      try {
         this.val$context.startActivity(this.zaro);
      } catch (ActivityNotFoundException var2) {
         Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", var2);
      }
   }
}
