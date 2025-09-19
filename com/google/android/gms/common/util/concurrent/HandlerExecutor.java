package com.google.android.gms.common.util.concurrent;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.common.zze;
import java.util.concurrent.Executor;

public class HandlerExecutor implements Executor {
   private final Handler handler;

   public HandlerExecutor(Looper var1) {
      this.handler = new zze(var1);
   }

   public void execute(Runnable var1) {
      this.handler.post(var1);
   }
}
