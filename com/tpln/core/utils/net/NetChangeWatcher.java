package com.tpln.core.utils.net;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.NetworkInfo.State;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0007J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/tpln/core/utils/net/NetChangeWatcher;", "", "()V", "isInterceptFirstChange", "", "isRegister", "mNetChangeListener", "Lcom/tpln/core/utils/net/NetChangeListener;", "mNetIntentFilter", "Landroid/content/IntentFilter;", "mReceiver", "Landroid/content/BroadcastReceiver;", "stopWatcher", "", "watcher", "netChangeListener", "isInterceptFirst", "NetType", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NetChangeWatcher {
   private boolean isInterceptFirstChange;
   private boolean isRegister;
   private NetChangeListener mNetChangeListener;
   private final IntentFilter mNetIntentFilter = new IntentFilter();
   private final BroadcastReceiver mReceiver = (BroadcastReceiver)(new BroadcastReceiver(this) {
      private NetType netType;
      final NetChangeWatcher this$0;

      {
         this.this$0 = var1;
         this.netType = var1.new NetType(var1);
      }

      public final NetType getNetType() {
         return this.netType;
      }

      public void onReceive(Context var1, Intent var2) {
         Intrinsics.checkNotNullParameter(var1, "context");
         Intrinsics.checkNotNullParameter(var2, "intent");

         Exception var10000;
         label188: {
            boolean var10001;
            Object var26;
            try {
               var26 = var1.getSystemService("connectivity");
            } catch (Exception var25) {
               var10000 = var25;
               var10001 = false;
               break label188;
            }

            if (var26 != null) {
               label199: {
                  ConnectivityManager var3;
                  NetworkInfo var4;
                  NetworkInfo.State var27;
                  NetworkInfo.State var28;
                  try {
                     var3 = (ConnectivityManager)var26;
                     var27 = State.UNKNOWN;
                     var28 = State.UNKNOWN;
                     var4 = var3.getNetworkInfo(1);
                  } catch (Exception var24) {
                     var10000 = var24;
                     var10001 = false;
                     break label199;
                  }

                  if (var4 != null) {
                     try {
                        var27 = var4.getState();
                        Intrinsics.checkNotNullExpressionValue(var27, "state");
                     } catch (Exception var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label199;
                     }
                  }

                  NetworkInfo var30;
                  try {
                     var30 = var3.getNetworkInfo(0);
                  } catch (Exception var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label199;
                  }

                  if (var30 != null) {
                     try {
                        var28 = var30.getState();
                        Intrinsics.checkNotNullExpressionValue(var28, "state");
                     } catch (Exception var21) {
                        var10000 = var21;
                        var10001 = false;
                        break label199;
                     }
                  }

                  NetworkInfo.State var31;
                  try {
                     var31 = State.CONNECTED;
                  } catch (Exception var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label199;
                  }

                  NetType var32;
                  if (var31 == var27) {
                     try {
                        var32 = this.netType;
                        var32.setCurrentStatus(var32.getWifi());
                     } catch (Exception var19) {
                        var10000 = var19;
                        var10001 = false;
                        break label199;
                     }
                  } else if (var31 == var28) {
                     try {
                        var32 = this.netType;
                        var32.setCurrentStatus(var32.getMobile());
                     } catch (Exception var18) {
                        var10000 = var18;
                        var10001 = false;
                        break label199;
                     }
                  } else {
                     try {
                        var32 = this.netType;
                        var32.setCurrentStatus(var32.getDisconnection());
                     } catch (Exception var17) {
                        var10000 = var17;
                        var10001 = false;
                        break label199;
                     }
                  }

                  try {
                     var31 = State.CONNECTED;
                  } catch (Exception var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label199;
                  }

                  NetChangeListener var29;
                  if (var31 != var27) {
                     label198: {
                        try {
                           if (State.CONNECTED != var28) {
                              break label198;
                           }

                           L.dl("VideoNetWatchdog", "onWifiTo4G()");
                           if (!this.netType.isChange()) {
                              return;
                           }

                           var29 = this.this$0.mNetChangeListener;
                        } catch (Exception var15) {
                           var10000 = var15;
                           var10001 = false;
                           break label199;
                        }

                        if (var29 != null) {
                           try {
                              var29.connected();
                           } catch (Exception var12) {
                              var10000 = var12;
                              var10001 = false;
                              break label199;
                           }
                        }

                        try {
                           var29 = this.this$0.mNetChangeListener;
                        } catch (Exception var11) {
                           var10000 = var11;
                           var10001 = false;
                           break label199;
                        }

                        if (var29 == null) {
                           return;
                        }

                        try {
                           var29.wifiToMobile();
                           return;
                        } catch (Exception var10) {
                           var10000 = var10;
                           var10001 = false;
                           break label199;
                        }
                     }
                  }

                  label196: {
                     try {
                        if (State.CONNECTED == var27 && State.CONNECTED != var28) {
                           L.dl("VideoNetWatchdog", "on4GToWifi()");
                           if (!this.netType.isChange()) {
                              return;
                           }

                           var29 = this.this$0.mNetChangeListener;
                           break label196;
                        }
                     } catch (Exception var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label199;
                     }

                     try {
                        if (State.CONNECTED == var27 || State.CONNECTED == var28) {
                           return;
                        }

                        L.dl("VideoNetWatchdog", "onNetDisconnected()");
                        if (!this.netType.isChange()) {
                           return;
                        }

                        var29 = this.this$0.mNetChangeListener;
                     } catch (Exception var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label199;
                     }

                     if (var29 == null) {
                        return;
                     }

                     try {
                        var29.disconnected();
                        return;
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label199;
                     }
                  }

                  if (var29 != null) {
                     try {
                        var29.connected();
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label199;
                     }
                  }

                  try {
                     var29 = this.this$0.mNetChangeListener;
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label199;
                  }

                  if (var29 == null) {
                     return;
                  }

                  try {
                     var29.mobileToWifi();
                     return;
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                  }
               }
            } else {
               try {
                  NullPointerException var34 = new NullPointerException("null cannot be cast to non-null type android.net.ConnectivityManager");
                  throw var34;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            }
         }

         Exception var33 = var10000;
         var33.printStackTrace();
      }

      public final void setNetType(NetType var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         this.netType = var1;
      }
   });

   // $FF: synthetic method
   public static void watcher$default(NetChangeWatcher var0, NetChangeListener var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }

      var0.watcher(var1, var2);
   }

   public final void stopWatcher() {
      if (this.isRegister) {
         Application var1 = AppManagerKt.getApplication();
         if (var1 != null) {
            var1.unregisterReceiver(this.mReceiver);
         }
      }

   }

   public final void watcher(NetChangeListener var1) {
      Intrinsics.checkNotNullParameter(var1, "netChangeListener");
      this.watcher(var1, false);
   }

   public final void watcher(NetChangeListener var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "netChangeListener");
      this.mNetChangeListener = var1;
      this.isInterceptFirstChange = var2;
      this.mNetIntentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
      Application var3 = AppManagerKt.getApplication();
      if (var3 != null) {
         var3.registerReceiver(this.mReceiver, this.mNetIntentFilter);
      }

      this.isRegister = true;
   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\rR$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007¨\u0006\u0012"},
      d2 = {"Lcom/tpln/core/utils/net/NetChangeWatcher$NetType;", "", "(Lcom/tpln/core/utils/net/NetChangeWatcher;)V", "value", "", "currentStatus", "getCurrentStatus", "()I", "setCurrentStatus", "(I)V", "disconnection", "getDisconnection", "isChange", "", "mobile", "getMobile", "wifi", "getWifi", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class NetType {
      private int currentStatus;
      private final int disconnection;
      private boolean isChange;
      private final int mobile;
      final NetChangeWatcher this$0;
      private final int wifi;

      public NetType(NetChangeWatcher var1) {
         this.this$0 = var1;
         this.wifi = 1;
         this.mobile = 2;
         this.disconnection = -1;
      }

      public final int getCurrentStatus() {
         return this.currentStatus;
      }

      public final int getDisconnection() {
         return this.disconnection;
      }

      public final int getMobile() {
         return this.mobile;
      }

      public final int getWifi() {
         return this.wifi;
      }

      public final boolean isChange() {
         boolean var1;
         if (this.this$0.isInterceptFirstChange && !this.isChange) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      public final void setCurrentStatus(int var1) {
         int var2 = this.currentStatus;
         if (var1 != var2 && var2 != 0) {
            this.isChange = true;
         }

         this.currentStatus = var1;
      }
   }
}
