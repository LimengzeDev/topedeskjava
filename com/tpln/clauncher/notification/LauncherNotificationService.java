package com.tpln.clauncher.notification;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tpln.clauncher.bean.ClientSwitchNotification;
import com.tpln.clauncher.bean.EnumWeeklyMQttTypeCode;
import com.tpln.clauncher.bean.NotificationItemBean;
import com.tpln.clauncher.bean.ServerMsgBean;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MyUtilsKt;
import com.tpln.desktop_login.utils.BlackFuncUtil;
import com.tpln.desktop_login.utils.LoginUtils;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import org.eclipse.paho.android.service.MqttAndroidClient;
import org.eclipse.paho.client.mqttv3.IMqttActionListener;
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken;
import org.eclipse.paho.client.mqttv3.IMqttToken;
import org.eclipse.paho.client.mqttv3.MqttCallback;
import org.eclipse.paho.client.mqttv3.MqttConnectOptions;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttMessage;

@Metadata(
   d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 &2\u00020\u0001:\u0002&'B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0013\u001a\u00020\u0011H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0016J\b\u0010\u001b\u001a\u00020\u0011H\u0016J\"\u0010\u001c\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0016J\u001a\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\u0010\u0010$\u001a\u00020\u00112\b\b\u0002\u0010%\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("},
   d2 = {"Lcom/tpln/clauncher/notification/LauncherNotificationService;", "Landroid/app/Service;", "()V", "CHANNEL_ID", "", "NOTIFICATION_ID", "", "currUserId", "iMqttActionListener", "Lorg/eclipse/paho/client/mqttv3/IMqttActionListener;", "mMqttConnectOptions", "Lorg/eclipse/paho/client/mqttv3/MqttConnectOptions;", "mqttAndroidClient", "Lorg/eclipse/paho/android/service/MqttAndroidClient;", "mqttCallback", "Lorg/eclipse/paho/client/mqttv3/MqttCallback;", "doConnect", "", "getEnvironment", "initMqttClient", "isConnectIsNomarl", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "flags", "startId", "parseArrivedMqttMsg", "", "Lcom/tpln/clauncher/bean/ServerMsgBean;", "message", "Lorg/eclipse/paho/client/mqttv3/MqttMessage;", "publishChangePushSwitchMsg", "switchOn", "Companion", "MBinder", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LauncherNotificationService extends Service {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String PARAMS_SWITCH_NOTIFICATION = "params_switch_notification";
   private static final String TAG = String.valueOf(Reflection.getOrCreateKotlinClass(LauncherNotificationService.class).getSimpleName());
   private final String CHANNEL_ID = "launcher_notification_channel";
   private final int NOTIFICATION_ID = 1;
   private String currUserId = "";
   private final IMqttActionListener iMqttActionListener = (IMqttActionListener)(new IMqttActionListener(this) {
      final LauncherNotificationService this$0;

      {
         this.this$0 = var1;
      }

      public void onFailure(IMqttToken var1, Throwable var2) {
         L.el(LauncherNotificationService.Companion.getTAG(), "onFailure 连接失败，执行重连");
         String var3;
         if (var2 != null) {
            var3 = LauncherNotificationService.Companion.getTAG();
            StringBuilder var4 = new StringBuilder();
            var4.append("Exception message: ");
            var4.append(var2.getMessage());
            L.el(var3, var4.toString());
            var3 = LauncherNotificationService.Companion.getTAG();
            var4 = new StringBuilder();
            var4.append("Exception cause: ");
            var4.append(var2.getCause());
            L.el(var3, var4.toString());
            String var7 = LauncherNotificationService.Companion.getTAG();
            StringBuilder var6 = new StringBuilder();
            var6.append("Stack trace: ");
            var6.append(Log.getStackTraceString(var2));
            L.el(var7, var6.toString());
         }

         if (var1 != null) {
            var3 = LauncherNotificationService.Companion.getTAG();
            StringBuilder var5 = new StringBuilder();
            var5.append("Token client ID: ");
            var5.append(var1.getClient().getClientId());
            L.el(var3, var5.toString());
            var3 = LauncherNotificationService.Companion.getTAG();
            var5 = new StringBuilder();
            var5.append("Token user context: ");
            var5.append(var1.getUserContext());
            L.el(var3, var5.toString());
         }

      }

      public void onSuccess(IMqttToken var1) {
         L.dl(LauncherNotificationService.Companion.getTAG(), "mqtt connect success");

         IllegalArgumentException var26;
         label94: {
            MqttException var25;
            label95: {
               Exception var10000;
               label76: {
                  boolean var10001;
                  MqttAndroidClient var18;
                  try {
                     if (this.this$0.mqttAndroidClient == null) {
                        return;
                     }

                     var18 = this.this$0.mqttAndroidClient;
                  } catch (IllegalArgumentException var15) {
                     var26 = var15;
                     var10001 = false;
                     break label94;
                  } catch (MqttException var16) {
                     var25 = var16;
                     var10001 = false;
                     break label95;
                  } catch (Exception var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label76;
                  }

                  boolean var3 = false;
                  boolean var2 = var3;
                  if (var18 != null) {
                     label77: {
                        var2 = var3;

                        try {
                           if (!var18.isConnected()) {
                              break label77;
                           }
                        } catch (IllegalArgumentException var12) {
                           var26 = var12;
                           var10001 = false;
                           break label94;
                        } catch (MqttException var13) {
                           var25 = var13;
                           var10001 = false;
                           break label95;
                        } catch (Exception var14) {
                           var10000 = var14;
                           var10001 = false;
                           break label76;
                        }

                        var2 = true;
                     }
                  }

                  if (!var2) {
                     return;
                  }

                  String var4;
                  MqttAndroidClient var5;
                  try {
                     var4 = MqttConfigInstance.INSTANCE.getMqttReplyTopic(this.this$0.currUserId);
                     var5 = this.this$0.mqttAndroidClient;
                  } catch (IllegalArgumentException var9) {
                     var26 = var9;
                     var10001 = false;
                     break label94;
                  } catch (MqttException var10) {
                     var25 = var10;
                     var10001 = false;
                     break label95;
                  } catch (Exception var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label76;
                  }

                  if (var5 == null) {
                     return;
                  }

                  try {
                     IMqttActionListener var22 = new IMqttActionListener(this.this$0) {
                        final LauncherNotificationService this$0;

                        {
                           this.this$0 = var1;
                        }

                        public void onFailure(IMqttToken var1, Throwable var2) {
                           String var3 = LauncherNotificationService.Companion.getTAG();
                           StringBuilder var4 = new StringBuilder();
                           var4.append("mqtt subscribe fail ");
                           Unit var5;
                           if (var2 != null) {
                              var2.printStackTrace();
                              var5 = Unit.INSTANCE;
                           } else {
                              var5 = null;
                           }

                           var4.append(var5);
                           L.dl(var3, var4.toString());
                        }

                        public void onSuccess(IMqttToken var1) {
                           L.dl(LauncherNotificationService.Companion.getTAG(), "mqtt subscribe success");
                           LauncherNotificationService.publishChangePushSwitchMsg$default(this.this$0, false, 1, (Object)null);
                        }
                     };
                     var5.subscribe(var4, 1, (Object)null, (IMqttActionListener)var22);
                     return;
                  } catch (IllegalArgumentException var6) {
                     var26 = var6;
                     var10001 = false;
                     break label94;
                  } catch (MqttException var7) {
                     var25 = var7;
                     var10001 = false;
                     break label95;
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                  }
               }

               Exception var19 = var10000;
               var19.printStackTrace();
               return;
            }

            MqttException var20 = var25;
            var20.printStackTrace();
            return;
         }

         IllegalArgumentException var24 = var26;
         String var21 = LauncherNotificationService.Companion.getTAG();
         StringBuilder var23 = new StringBuilder();
         var23.append("mqtt subscribe fail ");
         var23.append(var24.getMessage());
         L.el(var21, var23.toString());
         var24.printStackTrace();
      }
   });
   private MqttConnectOptions mMqttConnectOptions;
   private MqttAndroidClient mqttAndroidClient;
   private final MqttCallback mqttCallback = (MqttCallback)(new MqttCallback(this) {
      final LauncherNotificationService this$0;

      {
         this.this$0 = var1;
      }

      public void connectionLost(Throwable var1) {
         Log.e(LauncherNotificationService.Companion.getTAG(), "connectionLost: Connection lost with MQTT broker", var1);
      }

      public void deliveryComplete(IMqttDeliveryToken var1) {
      }

      public void messageArrived(String var1, MqttMessage var2) {
         String var8 = LauncherNotificationService.Companion.getTAG();
         StringBuilder var9 = new StringBuilder();
         var9.append("mqtt messageArrived:topic: ");
         var9.append(var1);
         var9.append(" --msg: ");
         var9.append(var2);
         L.dl(var8, var9.toString());
         if (Intrinsics.areEqual(var1, MqttConfigInstance.INSTANCE.getMqttReplyTopic(this.this$0.currUserId))) {
            Exception var10000;
            label155: {
               int var4;
               boolean var10001;
               EnumWeeklyMQttTypeCode[] var28;
               List var30;
               Collection var40;
               try {
                  var30 = this.this$0.parseArrivedMqttMsg(var2);
                  var28 = EnumWeeklyMQttTypeCode.values();
                  ArrayList var39 = new ArrayList(var28.length);
                  var40 = (Collection)var39;
                  var4 = var28.length;
               } catch (Exception var27) {
                  var10000 = var27;
                  var10001 = false;
                  break label155;
               }

               for(int var3 = 0; var3 < var4; ++var3) {
                  try {
                     var40.add(var28[var3].getValue());
                  } catch (Exception var26) {
                     var10000 = var26;
                     var10001 = false;
                     break label155;
                  }
               }

               long var5;
               List var29;
               Activity var42;
               try {
                  var29 = (List)var40;
                  var42 = (Activity)MyUtilsKt.getMActivityList().getLast();
                  var5 = System.currentTimeMillis();
               } catch (Exception var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label155;
               }

               ArrayList var31;
               if (var30 != null) {
                  Iterator var10;
                  Collection var32;
                  try {
                     Iterable var41 = (Iterable)var30;
                     var31 = new ArrayList();
                     var32 = (Collection)var31;
                     var10 = var41.iterator();
                  } catch (Exception var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label155;
                  }

                  while(true) {
                     boolean var7;
                     ServerMsgBean var11;
                     Object var43;
                     try {
                        if (!var10.hasNext()) {
                           break;
                        }

                        var43 = var10.next();
                        var11 = (ServerMsgBean)var43;
                        var7 = var29.contains(var11.getTypeCode());
                     } catch (Exception var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label155;
                     }

                     boolean var35;
                     label129: {
                        boolean var37 = true;
                        if (var7) {
                           Long var46;
                           try {
                              var46 = var11.getDeadline();
                           } catch (Exception var21) {
                              var10000 = var21;
                              var10001 = false;
                              break label155;
                           }

                           label125: {
                              if (var46 != null) {
                                 label122: {
                                    label121: {
                                       try {
                                          if (var5 < ((Number)var46).longValue()) {
                                             break label121;
                                          }
                                       } catch (Exception var24) {
                                          var10000 = var24;
                                          var10001 = false;
                                          break label155;
                                       }

                                       var35 = false;
                                       break label122;
                                    }

                                    var35 = true;
                                 }

                                 if (var35) {
                                    var35 = true;
                                    break label125;
                                 }
                              }

                              var35 = false;
                           }

                           if (var35) {
                              var35 = var37;
                              break label129;
                           }
                        }

                        var35 = false;
                     }

                     if (var35) {
                        try {
                           var32.add(var43);
                        } catch (Exception var20) {
                           var10000 = var20;
                           var10001 = false;
                           break label155;
                        }
                     }
                  }

                  try {
                     var29 = (List)var32;
                  } catch (Exception var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label155;
                  }
               } else {
                  try {
                     var29 = CollectionsKt.emptyList();
                  } catch (Exception var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label155;
                  }
               }

               Collection var44;
               Iterator var47;
               try {
                  Iterable var33 = (Iterable)var29;
                  var31 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var33, 10));
                  var44 = (Collection)var31;
                  var47 = var33.iterator();
               } catch (Exception var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label155;
               }

               while(true) {
                  ServerMsgBean var12;
                  try {
                     if (!var47.hasNext()) {
                        break;
                     }

                     var12 = (ServerMsgBean)var47.next();
                     var8 = var12.getPlanName();
                  } catch (Exception var17) {
                     var10000 = var17;
                     var10001 = false;
                     break label155;
                  }

                  String var34 = "";
                  var1 = var8;
                  if (var8 == null) {
                     var1 = "";
                  }

                  try {
                     var8 = var12.getMessageContent();
                  } catch (Exception var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label155;
                  }

                  if (var8 != null) {
                     var34 = var8;
                  }

                  try {
                     EnumWeeklyMQttTypeCode var45 = EnumWeeklyMQttTypeCode.Companion.fromValue(var12.getTypeCode());
                     var5 = var12.getPlanId();
                     NotificationItemBean var48 = new NotificationItemBean(var34, var1, var45, String.valueOf(var5));
                     var44.add(var48);
                  } catch (Exception var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label155;
                  }
               }

               try {
                  var30 = (List)var44;
                  LauncherNotificationManager var38 = LauncherNotificationManager.INSTANCE;
                  Intrinsics.checkNotNullExpressionValue(var42, "lastActivity");
                  var38.showNotifications(var42, var30);
                  return;
               } catch (Exception var13) {
                  var10000 = var13;
                  var10001 = false;
               }
            }

            Exception var36 = var10000;
            L.el(LauncherNotificationService.Companion.getTAG(), var36.getMessage());
         }

      }
   });

   private final void doConnect() {
      L.dl(TAG, "mqtt 执行连接 doConnect");
      Companion var4 = Companion;
      Context var3 = this.getApplicationContext();
      Intrinsics.checkNotNullExpressionValue(var3, "applicationContext");
      if (var4.isServiceRunning(var3, LauncherNotificationService.class)) {
         StringBuilder var5;
         String var15;
         Exception var18;
         label78: {
            OutOfMemoryError var10000;
            label64: {
               MqttAndroidClient var14;
               boolean var10001;
               try {
                  var14 = this.mqttAndroidClient;
               } catch (Exception var12) {
                  var18 = var12;
                  var10001 = false;
                  break label78;
               } catch (OutOfMemoryError var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label64;
               }

               boolean var2 = false;
               boolean var1 = var2;
               if (var14 != null) {
                  label65: {
                     var1 = var2;

                     try {
                        if (var14.isConnected()) {
                           break label65;
                        }
                     } catch (Exception var10) {
                        var18 = var10;
                        var10001 = false;
                        break label78;
                     } catch (OutOfMemoryError var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label64;
                     }

                     var1 = true;
                  }
               }

               if (!var1) {
                  return;
               }

               try {
                  if (!this.isConnectIsNomarl()) {
                     return;
                  }

                  var14 = this.mqttAndroidClient;
               } catch (Exception var8) {
                  var18 = var8;
                  var10001 = false;
                  break label78;
               } catch (OutOfMemoryError var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label64;
               }

               if (var14 == null) {
                  return;
               }

               try {
                  var14.connect(this.mMqttConnectOptions, (Object)null, this.iMqttActionListener);
                  return;
               } catch (Exception var6) {
                  var18 = var6;
                  var10001 = false;
                  break label78;
               } catch (OutOfMemoryError var7) {
                  var10000 = var7;
                  var10001 = false;
               }
            }

            OutOfMemoryError var16 = var10000;
            var15 = TAG;
            var5 = new StringBuilder();
            var5.append("mqtt connect failed");
            var5.append(var16.getMessage());
            L.el(var15, var5.toString());
            var16.printStackTrace();
            return;
         }

         Exception var17 = var18;
         var15 = TAG;
         var5 = new StringBuilder();
         var5.append("mqtt connect failed");
         var5.append(var17.getMessage());
         L.el(var15, var5.toString());
         var17.printStackTrace();
      }

   }

   private final String getEnvironment() {
      String var1;
      try {
         ApplicationInfo var3 = this.getPackageManager().getApplicationInfo(this.getPackageName(), 128);
         Intrinsics.checkNotNullExpressionValue(var3, "packageManager.getApplic…ageManager.GET_META_DATA)");
         var1 = var3.metaData.getString("NETWORK_ENV");
      } catch (Exception var2) {
         var1 = "qa";
      }

      return var1;
   }

   private final void initMqttClient() {
      String var3 = MqttConfigInstance.INSTANCE.getMqttClientId(this.currUserId);
      String var4 = TAG;
      StringBuilder var2 = new StringBuilder();
      var2.append("currUserId: ");
      var2.append(this.currUserId);
      var2.append(" -- clientId: ");
      var2.append(var3);
      L.dl(var4, var2.toString());
      if (this.mqttAndroidClient == null) {
         String var6;
         if (Intrinsics.areEqual(this.getEnvironment(), "release")) {
            var6 = "tcp://prod-emqx.tope365.com:1883";
         } else {
            var6 = "tcp://qa-emqx.tope365.com:1883";
         }

         MqttAndroidClient var7 = new MqttAndroidClient((Context)this, var6, var3);
         var7.setCallback(this.mqttCallback);
         this.mqttAndroidClient = var7;
      }

      MqttConnectOptions var8 = this.mMqttConnectOptions;
      boolean var1 = true;
      if (var8 == null) {
         var8 = new MqttConnectOptions();
         var8.setAutomaticReconnect(true);
         var8.setCleanSession(true);
         var8.setConnectionTimeout(10);
         var8.setKeepAliveInterval(60);
         this.mMqttConnectOptions = var8;
      }

      var8 = this.mMqttConnectOptions;
      if (var8 != null) {
         StringBuilder var10 = new StringBuilder();
         var10.append("{\"terminal_uid\":\"");
         var10.append(var3);
         var10.append("\"}");
         var3 = var10.toString();

         try {
            byte[] var9 = var3.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(var9, "this as java.lang.String).getBytes(charset)");
            var8.setWill("MESSAGE_CENTER_WILL_TOPIC", var9, 1, true);
         } catch (Exception var5) {
            var1 = false;
         }

         if (var1) {
            this.doConnect();
         }
      }

   }

   private final boolean isConnectIsNomarl() {
      Object var2 = this.getSystemService("connectivity");
      Intrinsics.checkNotNull(var2, "null cannot be cast to non-null type android.net.ConnectivityManager");
      NetworkInfo var3 = ((ConnectivityManager)var2).getActiveNetworkInfo();
      boolean var1;
      if (var3 != null && var3.isAvailable()) {
         var3.getTypeName();
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private final List<ServerMsgBean> parseArrivedMqttMsg(MqttMessage var1) {
      String var2 = null;
      byte[] var3;
      if (var1 != null) {
         var3 = var1.getPayload();
      } else {
         var3 = null;
      }

      if (var3 != null) {
         var2 = new String(var3, Charsets.UTF_8);
      }

      Type var4 = (new TypeToken<List<ServerMsgBean>>() {
      }).getType();
      return (List)(new Gson()).fromJson(var2, var4);
   }

   // $FF: synthetic method
   public static void publishChangePushSwitchMsg$default(LauncherNotificationService var0, boolean var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = true;
      }

      var0.publishChangePushSwitchMsg(var1);
   }

   public IBinder onBind(Intent var1) {
      return (IBinder)(new MBinder(this));
   }

   public void onCreate() {
      super.onCreate();
      this.currUserId = LoginUtils.Companion.getNewChineseStuId();
      String var1 = TAG;
      StringBuilder var2 = new StringBuilder();
      var2.append("学生id");
      var2.append(this.currUserId);
      L.dl(var1, var2.toString());
      this.initMqttClient();
   }

   public void onDestroy() {
      // $FF: Couldn't be decompiled
   }

   public int onStartCommand(Intent var1, int var2, int var3) {
      if (VERSION.SDK_INT >= 26) {
         NotificationChannel var4 = new NotificationChannel(this.CHANNEL_ID, (CharSequence)"服务通知", 3);
         var4.setDescription("通知渠道描述");
         ((NotificationManager)this.getSystemService(NotificationManager.class)).createNotificationChannel(var4);
      }

      Notification var6 = (new NotificationCompat.Builder((Context)this, this.CHANNEL_ID)).setContentTitle((CharSequence)"服务运行中").setContentText((CharSequence)"您的服务正在前台运行").setSmallIcon(2131624000).setPriority(0).build();
      Intrinsics.checkNotNullExpressionValue(var6, "Builder(this, CHANNEL_ID…\n                .build()");
      this.startForeground(this.NOTIFICATION_ID, var6);
      Integer var5;
      if (var1 != null) {
         var5 = var1.getIntExtra("params_switch_notification", 1);
      } else {
         var5 = null;
      }

      if (var5 == null || var5 != 0) {
         if (var5 != null && var5 == 1) {
            this.publishChangePushSwitchMsg(true);
         } else if (var5 != null && var5 == 2) {
            this.publishChangePushSwitchMsg(false);
         }
      }

      return 1;
   }

   public final void publishChangePushSwitchMsg(boolean var1) {
      StringBuilder var11;
      MqttAndroidClient var12;
      String var14;
      Exception var10000;
      label38: {
         String var3;
         ClientSwitchNotification var4;
         String var5;
         boolean var10001;
         try {
            var3 = TAG;
            L.dl(var3, "发送消息");
            var4 = new ClientSwitchNotification;
            var5 = this.currUserId;
         } catch (Exception var8) {
            var10000 = var8;
            var10001 = false;
            break label38;
         }

         String var2;
         if (var1) {
            var2 = "1";
         } else {
            var2 = "0";
         }

         try {
            var4.<init>(var5, 6001, var2);
            Gson var9 = new Gson();
            var14 = var9.toJson((Object)var4);
            var11 = new StringBuilder();
            var11.append("发送开关推送消息 打开状态：");
            var11.append(var1);
            var11.append(" \n 消息体：");
            var11.append(var14);
            L.dl(var3, var11.toString());
            var12 = this.mqttAndroidClient;
         } catch (Exception var7) {
            var10000 = var7;
            var10001 = false;
            break label38;
         }

         if (var12 == null) {
            return;
         }

         try {
            Intrinsics.checkNotNullExpressionValue(var14, "messageJsonStr");
            byte[] var13 = var14.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(var13, "this as java.lang.String).getBytes(charset)");
            IMqttActionListener var15 = new IMqttActionListener(this, var1) {
               final boolean $switchOn;
               final LauncherNotificationService this$0;

               {
                  this.this$0 = var1;
                  this.$switchOn = var2;
               }

               public void onFailure(IMqttToken var1, Throwable var2) {
                  String var4 = LauncherNotificationService.Companion.getTAG();
                  StringBuilder var3 = new StringBuilder();
                  var3.append("MQTT publish failed ：");
                  String var5;
                  if (var2 != null) {
                     var5 = var2.getMessage();
                  } else {
                     var5 = null;
                  }

                  var3.append(var5);
                  L.el(var4, var3.toString());
                  MqttAndroidClient var6 = this.this$0.mqttAndroidClient;
                  if (var6 != null) {
                     var6.isConnected();
                  }

               }

               public void onSuccess(IMqttToken var1) {
                  L.dl(LauncherNotificationService.Companion.getTAG(), "MQTT publish success");
               }
            };
            var12.publish("MESSAGE_CENTER_MAIN_TOPIC", var13, 0, false, (Object)null, (IMqttActionListener)var15);
            return;
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      Exception var10 = var10000;
      var14 = TAG;
      var11 = new StringBuilder();
      var11.append("MQTT publish failed ：");
      var11.append(var10);
      L.el(var14, var11.toString());
      var12 = this.mqttAndroidClient;
      if (var12 != null) {
         var12.isConnected();
      }

   }

   @Metadata(
      d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0002J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\tJ&\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\b\b\u0002\u0010\u0010\u001a\u00020\tH\u0002J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"},
      d2 = {"Lcom/tpln/clauncher/notification/LauncherNotificationService$Companion;", "", "()V", "PARAMS_SWITCH_NOTIFICATION", "", "TAG", "getTAG", "()Ljava/lang/String;", "isServiceRunning", "", "context", "Landroid/content/Context;", "serviceClass", "Ljava/lang/Class;", "sendStartReceivePushMsg", "", "isOpenNotificationFlag", "startServiceIfNotRunning", "stopService", "stopServiceIfRunning", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      private final boolean isServiceRunning(Context var1, Class<?> var2) {
         Object var4 = var1.getSystemService("activity");
         Intrinsics.checkNotNull(var4, "null cannot be cast to non-null type android.app.ActivityManager");
         Iterator var5 = ((ActivityManager)var4).getRunningServices(Integer.MAX_VALUE).iterator();

         ActivityManager.RunningServiceInfo var3;
         do {
            if (!var5.hasNext()) {
               return false;
            }

            var3 = (ActivityManager.RunningServiceInfo)var5.next();
         } while(!Intrinsics.areEqual(var2.getName(), var3.service.getClassName()));

         return true;
      }

      // $FF: synthetic method
      public static void sendStartReceivePushMsg$default(Companion var0, Context var1, boolean var2, int var3, Object var4) {
         if ((var3 & 2) != 0) {
            var2 = true;
         }

         var0.sendStartReceivePushMsg(var1, var2);
      }

      private final void startServiceIfNotRunning(Context var1, Class<?> var2, boolean var3) {
         var1 = var1.getApplicationContext();
         L.dl(this.getTAG(), "Mqtt 服务启动 startServiceIfNotRunning");
         Intent var4;
         if (VERSION.SDK_INT >= 26) {
            if (var3) {
               Intrinsics.checkNotNullExpressionValue(var1, "applicationContext");
               if (!this.isServiceRunning(var1, var2)) {
                  var4 = new Intent(var1, var2);
                  var4.putExtra("params_switch_notification", 0);
                  var1.startForegroundService(var4);
               } else {
                  var4 = new Intent(var1, var2);
                  var4.putExtra("params_switch_notification", 1);
                  var1.startForegroundService(var4);
               }
            } else {
               Intrinsics.checkNotNullExpressionValue(var1, "applicationContext");
               if (this.isServiceRunning(var1, var2)) {
                  var4 = new Intent(var1, var2);
                  var4.putExtra("params_switch_notification", 2);
                  var1.startForegroundService(var4);
               }
            }
         } else if (var3) {
            Intrinsics.checkNotNullExpressionValue(var1, "applicationContext");
            if (!this.isServiceRunning(var1, var2)) {
               var4 = new Intent(var1, var2);
               var4.putExtra("params_switch_notification", 0);
               var1.startService(var4);
            } else {
               var4 = new Intent(var1, var2);
               var4.putExtra("params_switch_notification", 1);
               var1.startService(var4);
            }
         } else {
            Intrinsics.checkNotNullExpressionValue(var1, "applicationContext");
            if (this.isServiceRunning(var1, var2)) {
               var4 = new Intent(var1, var2);
               var4.putExtra("params_switch_notification", 2);
               var1.startService(var4);
            }
         }

      }

      // $FF: synthetic method
      static void startServiceIfNotRunning$default(Companion var0, Context var1, Class var2, boolean var3, int var4, Object var5) {
         if ((var4 & 4) != 0) {
            var3 = true;
         }

         var0.startServiceIfNotRunning(var1, var2, var3);
      }

      private final void stopServiceIfRunning(Context var1, Class<?> var2) {
         L.dl(this.getTAG(), "Mqtt 服务关闭 stopServiceIfRunning");
         var1 = var1.getApplicationContext();
         Intrinsics.checkNotNullExpressionValue(var1, "applicationContext");
         if (this.isServiceRunning(var1, var2)) {
            this.sendStartReceivePushMsg(var1, false);
            var1.stopService(new Intent(var1, var2));
         }

      }

      public final String getTAG() {
         return LauncherNotificationService.TAG;
      }

      public final void sendStartReceivePushMsg(Context var1, boolean var2) {
         Intrinsics.checkNotNullParameter(var1, "context");
         if (BlackFuncUtil.INSTANCE.getWeeklyPlan()) {
            CharSequence var4 = (CharSequence)LoginUtils.Companion.getNewChineseStuId();
            boolean var3;
            if (var4 != null && var4.length() != 0) {
               var3 = false;
            } else {
               var3 = true;
            }

            if (!var3) {
               this.startServiceIfNotRunning(var1, LauncherNotificationService.class, var2);
            }
         }
      }

      public final void stopService(Context var1) {
         Intrinsics.checkNotNullParameter(var1, "context");
         this.stopServiceIfRunning(var1, LauncherNotificationService.class);
      }
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"},
      d2 = {"Lcom/tpln/clauncher/notification/LauncherNotificationService$MBinder;", "Landroid/os/Binder;", "inquiryNotificationService", "Lcom/tpln/clauncher/notification/LauncherNotificationService;", "(Lcom/tpln/clauncher/notification/LauncherNotificationService;)V", "service", "getService", "()Lcom/tpln/clauncher/notification/LauncherNotificationService;", "serviceWeakReference", "Ljava/lang/ref/WeakReference;", "getServiceWeakReference", "()Ljava/lang/ref/WeakReference;", "serviceWeakReference$delegate", "Lkotlin/Lazy;", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class MBinder extends Binder {
      private final Lazy serviceWeakReference$delegate;

      public MBinder(LauncherNotificationService var1) {
         Intrinsics.checkNotNullParameter(var1, "inquiryNotificationService");
         super();
         this.serviceWeakReference$delegate = LazyKt.lazy((Function0)(new Function0<WeakReference<LauncherNotificationService>>(var1) {
            final LauncherNotificationService $inquiryNotificationService;

            {
               this.$inquiryNotificationService = var1;
            }

            public final WeakReference<LauncherNotificationService> invoke() {
               return new WeakReference(this.$inquiryNotificationService);
            }
         }));
      }

      private final WeakReference<LauncherNotificationService> getServiceWeakReference() {
         return (WeakReference)this.serviceWeakReference$delegate.getValue();
      }

      public final LauncherNotificationService getService() {
         return (LauncherNotificationService)this.getServiceWeakReference().get();
      }
   }
}
