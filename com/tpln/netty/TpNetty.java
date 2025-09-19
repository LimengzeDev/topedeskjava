package com.tpln.netty;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build.VERSION;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.netty.activity.LogActivity;
import com.tpln.netty.receiver.DuzeReceiver;
import com.tpln.netty.socket.NettyClient;
import com.tpln.netty.socket.NettyConnectListener;
import com.tpln.netty.socket.SocketResListener;
import com.tpln.netty.util.NetUti;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0011J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00020\fJ,\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\fJ\u000e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\fJ\u0006\u0010\u001e\u001a\u00020\u0011J\u000e\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!J\u0016\u0010\"\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014J.\u0010#\u001a\u00020\u00112\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0019J\u0010\u0010'\u001a\u00020\u00112\b\u0010(\u001a\u0004\u0018\u00010)J\u000e\u0010*\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006+"},
   d2 = {"Lcom/tpln/netty/TpNetty;", "", "()V", "dozeReceiver", "Lcom/tpln/netty/receiver/DuzeReceiver;", "isDeviceIdle", "", "()Z", "setDeviceIdle", "(Z)V", "tpNettyClientList", "", "", "Lcom/tpln/netty/socket/NettyClient;", "getTpNettyClientList", "()Ljava/util/Map;", "addRespListener", "", "messageSource", "listener", "Lcom/tpln/netty/socket/SocketResListener;", "checkAndReConnect", "getNettyClient", "init", "cluster", "", "callBack", "Lcom/tpln/netty/socket/NettyConnectListener;", "messageDest", "isConnectSuccess", "logOut", "registerDeviceIdleReceiver", "context", "Landroid/content/Context;", "removeRespListener", "sendMsg", "byteArray", "", "url", "startNettyLogActivity", "activity", "Landroid/app/Activity;", "unRegisterDeviceIdleReceiver", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TpNetty {
   public static final TpNetty INSTANCE = new TpNetty();
   private static final DuzeReceiver dozeReceiver = new DuzeReceiver();
   private static boolean isDeviceIdle;
   private static final Map<Integer, NettyClient> tpNettyClientList = (Map)(new LinkedHashMap());

   private TpNetty() {
   }

   // $FF: synthetic method
   public static void init$default(TpNetty var0, String var1, int var2, NettyConnectListener var3, int var4, int var5, Object var6) {
      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = 1;
      }

      var0.init(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static void sendMsg$default(TpNetty var0, byte[] var1, int var2, SocketResListener var3, String var4, int var5, Object var6) {
      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      var0.sendMsg(var1, var2, var3, var4);
   }

   public final void addRespListener(int var1, SocketResListener var2) {
      Intrinsics.checkNotNullParameter(var2, "listener");
      NettyClient var3 = (NettyClient)tpNettyClientList.get(var1);
      if (var3 != null) {
         var3.addRespListener(var2);
      }

   }

   public final void checkAndReConnect() {
      Iterator var1 = ((Iterable)tpNettyClientList.values()).iterator();

      while(var1.hasNext()) {
         ((NettyClient)var1.next()).updateReadAndWriteTime();
      }

      isDeviceIdle = false;
      NetUti.INSTANCE.nettLog("-----开始检查是否连接，未连接的话进行重连-----");
      Iterator var2 = ((Iterable)tpNettyClientList.values()).iterator();

      while(var2.hasNext()) {
         NettyClient var3 = (NettyClient)var2.next();
         if (!var3.isConnectedAndAuth()) {
            NetUti.INSTANCE.nettLog("-----未连接,进行连接-----");
            var3.connect();
         } else {
            NetUti.INSTANCE.nettLog("-----连接中,不做操作-----");
         }
      }

   }

   public final NettyClient getNettyClient(int var1) {
      return (NettyClient)tpNettyClientList.get(var1);
   }

   public final Map<Integer, NettyClient> getTpNettyClientList() {
      return tpNettyClientList;
   }

   public final void init(String var1, int var2, NettyConnectListener var3, int var4) {
      Intrinsics.checkNotNullParameter(var1, "cluster");
      boolean var5;
      if (((CharSequence)var1).length() == 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (!var5) {
         Map var6 = tpNettyClientList;
         NettyClient var7;
         if (!var6.containsKey(var2)) {
            var7 = NettyClient.Companion.getInstance$default(NettyClient.Companion, var1, var2, (NettyConnectListener)null, var4, 4, (Object)null);
            var7.setUserIsOnline(true);
            var7.requestHost(var3);
            var6.put(var2, var7);
         } else {
            var7 = this.getNettyClient(var2);
            if (var7 != null) {
               var7.setUserIsOnline(true);
            }

            var7 = this.getNettyClient(var2);
            if (var7 != null) {
               var7.requestHost(var3);
            }
         }

      } else {
         throw new Exception("集群不能为空");
      }
   }

   public final boolean isConnectSuccess(int var1) {
      NettyClient var3 = (NettyClient)tpNettyClientList.get(var1);
      boolean var2;
      if (var3 != null) {
         var2 = var3.isConnectedAndAuth();
      } else {
         var2 = false;
      }

      return var2;
   }

   public final boolean isDeviceIdle() {
      return isDeviceIdle;
   }

   public final void logOut() {
      Iterator var2 = ((Iterable)tpNettyClientList.keySet()).iterator();

      while(var2.hasNext()) {
         int var1 = ((Number)var2.next()).intValue();
         Map var3 = tpNettyClientList;
         NettyClient var4 = (NettyClient)var3.get(var1);
         if (var4 != null) {
            var4.setUserIsOnline(false);
         }

         NettyClient var5 = (NettyClient)var3.get(var1);
         if (var5 != null) {
            var5.clearListener();
         }
      }

      tpNettyClientList.clear();
   }

   public final void registerDeviceIdleReceiver(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      IntentFilter var2 = new IntentFilter();
      if (VERSION.SDK_INT >= 23) {
         var2.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
      }

      var1.registerReceiver((BroadcastReceiver)dozeReceiver, var2);
   }

   public final void removeRespListener(int var1, SocketResListener var2) {
      Intrinsics.checkNotNullParameter(var2, "listener");
      NettyClient var3 = (NettyClient)tpNettyClientList.get(var1);
      if (var3 != null) {
         var3.removeRespListener(var2);
      }

   }

   public final void sendMsg(byte[] var1, int var2, SocketResListener var3, String var4) {
      Intrinsics.checkNotNullParameter(var1, "byteArray");
      NettyClient var5 = (NettyClient)tpNettyClientList.get(var2);
      if (var5 != null) {
         var5.send(var1, var3, var4);
         Unit var6 = Unit.INSTANCE;
         if (var3 != null) {
            var3.onResponse(-1, (byte[])null);
         }
      }

   }

   public final void setDeviceIdle(boolean var1) {
      isDeviceIdle = var1;
   }

   public final void startNettyLogActivity(Activity var1) {
      if (var1 != null) {
         Intent var2 = new Intent((Context)var1, LogActivity.class);
         var2.addFlags(268435456);
         var1.startActivity(var2);
      } else {
         TpNetty var3 = (TpNetty)this;
         Intent var4 = new Intent((Context)AppManagerKt.getApplication(), LogActivity.class);
         var4.addFlags(268435456);
         Application var5 = AppManagerKt.getApplication();
         if (var5 != null) {
            var5.startActivity(var4);
         }
      }

   }

   public final void unRegisterDeviceIdleReceiver(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      if (VERSION.SDK_INT >= 23) {
         try {
            var1.unregisterReceiver((BroadcastReceiver)dozeReceiver);
         } catch (Exception var2) {
            var2.printStackTrace();
         }
      }

   }
}
