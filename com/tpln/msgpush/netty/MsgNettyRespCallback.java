package com.tpln.msgpush.netty;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import android.provider.Settings;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.msgpush.utils.FloatWindowManager;
import com.tpln.netty.socket.SocketResListener;
import kotlin.Metadata;
import kotlin.text.Charsets;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"},
   d2 = {"Lcom/tpln/msgpush/netty/MsgNettyRespCallback;", "Lcom/tpln/netty/socket/SocketResListener;", "()V", "onResponse", "", "code", "", "data", "", "msgpush_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MsgNettyRespCallback extends SocketResListener {
   public MsgNettyRespCallback() {
      super("S2C_MathGame", 10001L, false);
   }

   public void onResponse(int var1, byte[] var2) {
      if (MsgConstants.INSTANCE.getNettySwitch()) {
         String var4;
         if (VERSION.SDK_INT >= 23 && !Settings.canDrawOverlays((Context)AppManagerKt.getApplication())) {
            StringBuilder var3 = new StringBuilder();
            var3.append("package:");
            Application var5 = AppManagerKt.getApplication();
            if (var5 != null) {
               var4 = var5.getPackageName();
            } else {
               var4 = null;
            }

            var3.append(var4);
            Intent var7 = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse(var3.toString()));
            Application var6 = AppManagerKt.getApplication();
            if (var6 != null) {
               var6.startActivity(var7);
            }
         } else if (var2 != null) {
            var4 = new String(var2, Charsets.UTF_8);
            FloatWindowManager.INSTANCE.receiveMsg(var4);
         }

         L.e("Netty收到消息通知,nettySwitch");
      } else {
         L.e("Netty收到消息通知");
      }

   }
}
