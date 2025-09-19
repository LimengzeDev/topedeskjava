package com.google.android.gms.common.api.internal;

final class zabi implements BackgroundDetector.BackgroundStateChangeListener {
   private final GoogleApiManager zaim;

   zabi(GoogleApiManager var1) {
      this.zaim = var1;
   }

   public final void onBackgroundStateChanged(boolean var1) {
      GoogleApiManager.zaa(this.zaim).sendMessage(GoogleApiManager.zaa(this.zaim).obtainMessage(1, var1));
   }
}
