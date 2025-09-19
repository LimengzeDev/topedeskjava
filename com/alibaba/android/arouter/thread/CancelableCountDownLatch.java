package com.alibaba.android.arouter.thread;

import java.util.concurrent.CountDownLatch;

public class CancelableCountDownLatch extends CountDownLatch {
   public CancelableCountDownLatch(int var1) {
      super(var1);
   }

   public void cancel() {
      while(this.getCount() > 0L) {
         this.countDown();
      }

   }
}
