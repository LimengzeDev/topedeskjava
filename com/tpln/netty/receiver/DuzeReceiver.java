package com.tpln.netty.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.os.Build.VERSION;
import com.tpln.netty.TpNetty;
import com.tpln.netty.util.NetUti;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"},
   d2 = {"Lcom/tpln/netty/receiver/DuzeReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DuzeReceiver extends BroadcastReceiver {
   public void onReceive(Context var1, Intent var2) {
      Object var4 = null;
      String var6;
      if (var2 != null) {
         var6 = var2.getAction();
      } else {
         var6 = null;
      }

      if (Intrinsics.areEqual(var6, "android.os.action.DEVICE_IDLE_MODE_CHANGED")) {
         if (VERSION.SDK_INT >= 23) {
            Object var7 = var4;
            if (var1 != null) {
               var7 = var1.getSystemService("power");
            }

            PowerManager var5 = (PowerManager)var7;
            boolean var3;
            if (var5 != null) {
               var3 = var5.isDeviceIdleMode();
            } else {
               var3 = false;
            }

            if (var3) {
               TpNetty.INSTANCE.setDeviceIdle(true);
               NetUti.INSTANCE.nettLog("------------------设备进入休眠省电模式------------------");
            } else {
               TpNetty.INSTANCE.setDeviceIdle(false);
               NetUti.INSTANCE.nettLog("------------------设备退出休眠省电模式------------------");
               TpNetty.INSTANCE.checkAndReConnect();
            }
         } else {
            TpNetty.INSTANCE.setDeviceIdle(false);
            NetUti.INSTANCE.nettLog("------------------设备不支持休眠模式------------------");
         }
      }

   }
}
