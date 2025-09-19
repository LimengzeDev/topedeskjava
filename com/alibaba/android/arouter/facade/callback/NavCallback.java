package com.alibaba.android.arouter.facade.callback;

import com.alibaba.android.arouter.facade.Postcard;

public abstract class NavCallback implements NavigationCallback {
   public abstract void onArrival(Postcard var1);

   public void onFound(Postcard var1) {
   }

   public void onInterrupt(Postcard var1) {
   }

   public void onLost(Postcard var1) {
   }
}
