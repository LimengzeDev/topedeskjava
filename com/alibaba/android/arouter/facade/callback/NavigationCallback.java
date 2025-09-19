package com.alibaba.android.arouter.facade.callback;

import com.alibaba.android.arouter.facade.Postcard;

public interface NavigationCallback {
   void onArrival(Postcard var1);

   void onFound(Postcard var1);

   void onInterrupt(Postcard var1);

   void onLost(Postcard var1);
}
