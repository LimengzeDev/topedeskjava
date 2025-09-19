package com.alibaba.sdk.android.crashdefend.a;

import com.alibaba.sdk.android.crashdefend.CrashDefendCallback;

public class b implements Cloneable {
   public String a;
   public String b;
   public int c;
   public int d;
   public int e;
   public long f;
   public long g;
   public int h = 0;
   public long i = 0L;
   public volatile boolean j = false;
   public CrashDefendCallback k = null;

   public Object clone() {
      b var1;
      try {
         var1 = (b)super.clone();
      } catch (CloneNotSupportedException var2) {
         com.alibaba.sdk.android.crashdefend.c.b.a("CrashSDK", "clone fail: ", var2);
         var1 = null;
      }

      return var1;
   }
}
