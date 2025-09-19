package com.tpln.msgpush.netty;

import android.content.Context;
import android.os.Build.VERSION;
import android.provider.Settings;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.msgpush.utils.FloatWindowManager;
import com.tpln.netty.socket.NettyConnectListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"},
   d2 = {"Lcom/tpln/msgpush/netty/CommonNettyConnectListener;", "Lcom/tpln/netty/socket/NettyConnectListener;", "()V", "onConnect", "", "isSuccess", "", "code", "", "msg", "", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CommonNettyConnectListener implements NettyConnectListener {
   public void onConnect(boolean var1, int var2, String var3) {
      Intrinsics.checkNotNullParameter(var3, "msg");
      if (var1) {
         L.e("Netty连接成功");
         if (!MsgConstants.INSTANCE.getNettySwitch()) {
            L.e("Netty连接成功,nettySwitch,not");
         } else {
            L.e("Netty连接成功,nettySwitch");
         }

         if (VERSION.SDK_INT < 23 || Settings.canDrawOverlays((Context)AppManagerKt.getApplication())) {
            FloatWindowManager.INSTANCE.showBell();
         }
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Netty连接失败，或断开连接, code = ");
         var4.append(var2);
         var4.append(", msg = ");
         var4.append(var3);
         L.e(var4.toString());
      }

   }
}
