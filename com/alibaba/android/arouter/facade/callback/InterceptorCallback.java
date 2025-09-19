package com.alibaba.android.arouter.facade.callback;

import com.alibaba.android.arouter.facade.Postcard;

public interface InterceptorCallback {
   void onContinue(Postcard var1);

   void onInterrupt(Throwable var1);
}
