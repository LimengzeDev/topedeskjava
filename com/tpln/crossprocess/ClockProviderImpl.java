package com.tpln.crossprocess;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import com.android.deskclock.Callback;
import com.android.deskclock.Clock;
import com.android.deskclock.Clock.Stub;
import com.android.deskclock.provider.Alarm;
import com.android.deskclock.provider.Ringtone;
import com.tpln.core.router.provider.ConnectionCallback;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.PadType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0010*\u0002\f\u0011\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004H\u0017J\u001a\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u001b\u001a\u00020\u0014H\u0016J\u001a\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u001a\u0010!\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u0012\u0010#\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\u000e\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%H\u0016J\u0010\u0010'\u001a\u00020\u00142\u0006\u0010(\u001a\u00020\nH\u0016J\u0012\u0010)\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010*\u001a\u00020\nH\u0002J\u0010\u0010+\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\nH\u0016J\u0012\u0010,\u001a\u00020\u00142\b\u0010-\u001a\u0004\u0018\u00010.H\u0016J\u0012\u0010/\u001a\u00020\u00142\b\u00100\u001a\u0004\u0018\u00010.H\u0016J\u0010\u00101\u001a\u00020\u00142\u0006\u00102\u001a\u00020\u0004H\u0016J\u0012\u00103\u001a\u00020\u00142\b\u00104\u001a\u0004\u0018\u00010.H\u0016J\u0010\u00105\u001a\u00020\u00142\u0006\u00106\u001a\u00020\nH\u0016J\u0010\u00107\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u00108\u001a\u00020\u00142\u0006\u00109\u001a\u00020.H\u0016J\b\u0010:\u001a\u00020\u0014H\u0016J\b\u0010;\u001a\u00020\u0014H\u0016J\u0018\u0010<\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012¨\u0006>"},
   d2 = {"Lcom/tpln/crossprocess/ClockProviderImpl;", "Lcom/tpln/crossprocess/ClockProvider;", "()V", "bindHashCode", "", "mCallback", "Lcom/tpln/core/router/provider/ConnectionCallback;", "mClock", "Lcom/android/deskclock/Clock;", "mConnected", "", "mConnection", "com/tpln/crossprocess/ClockProviderImpl$mConnection$1", "Lcom/tpln/crossprocess/ClockProviderImpl$mConnection$1;", "mContext", "Landroid/content/Context;", "mDeathRecipient", "com/tpln/crossprocess/ClockProviderImpl$mDeathRecipient$1", "Lcom/tpln/crossprocess/ClockProviderImpl$mDeathRecipient$1;", "addAlarm", "", "alarm", "Lcom/android/deskclock/provider/Alarm;", "day", "bind", "context", "connection", "checkVersion", "deleteAlarm", "id", "", "callback", "Lcom/android/deskclock/Callback;", "deleteAlarmByType", "type", "deleteAlarms", "getRingtone", "", "Lcom/android/deskclock/provider/Ringtone;", "ignoreScreenOffShowLearnClockDialog", "ignore", "init", "isAlive", "isLogin", "setAppId", "appId", "", "setImei", "imei", "setSnoozeLength", "minute", "setToken", "token", "showLearnClockDialog", "show", "skipAlarm", "startPlayingRingtone", "uri", "stopPlayingRingtone", "unbind", "updateAlarm", "Companion", "crossprocess_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ClockProviderImpl implements ClockProvider {
   public static final String CLS = "com.android.deskclock.alarms.ClockService";
   public static final String CLS_EMPTY_ACT = "com.tpln.protection.EmptyActivity";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String PKG = "com.tpln.protection";
   public static final String TAG = "ClockProviderImpl";
   private int bindHashCode;
   private ConnectionCallback mCallback;
   private Clock mClock;
   private boolean mConnected;
   private final <undefinedtype> mConnection = new ServiceConnection(this) {
      final ClockProviderImpl this$0;

      {
         this.this$0 = var1;
      }

      public void onServiceConnected(ComponentName var1, IBinder var2) {
         this.this$0.mConnected = true;
         this.this$0.mClock = Stub.asInterface(var2);
         StringBuilder var3 = new StringBuilder();
         var3.append("ClockProviderImpl-------->onServiceConnected:  回调服务绑定成功   name=");
         var3.append(var1);
         var3.append("    service=");
         var3.append(var2);
         var3.append("   mClock=");
         var3.append(this.this$0.mClock);
         L.d(var3.toString());

         label40: {
            Exception var10000;
            label44: {
               Clock var7;
               boolean var10001;
               try {
                  if (this.this$0.mClock == null) {
                     break label40;
                  }

                  var7 = this.this$0.mClock;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label44;
               }

               if (var7 == null) {
                  break label40;
               }

               IBinder var8;
               try {
                  var8 = var7.asBinder();
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label44;
               }

               if (var8 == null) {
                  break label40;
               }

               try {
                  var8.linkToDeath((IBinder.DeathRecipient)this.this$0.mDeathRecipient, 0);
                  break label40;
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }

            Exception var9 = var10000;
            var9.printStackTrace();
            StringBuilder var10 = new StringBuilder();
            var10.append("ClockProviderImpl--------->binderDied: linkToDeath异常");
            var10.append(var9);
            L.e(var10.toString());
         }

         ConnectionCallback var11 = this.this$0.mCallback;
         if (var11 != null) {
            var11.onConnection();
         }

      }

      public void onServiceDisconnected(ComponentName var1) {
         L.d("ClockProviderImpl-------->onServiceDisconnected:  mConnected置空");
         this.this$0.mConnected = false;
         ConnectionCallback var2 = this.this$0.mCallback;
         if (var2 != null) {
            var2.onDisConnection();
         }

      }
   };
   private Context mContext;
   private final <undefinedtype> mDeathRecipient = new IBinder.DeathRecipient(this) {
      final ClockProviderImpl this$0;

      {
         this.this$0 = var1;
      }

      public void binderDied() {
         this.this$0.mConnected = false;
         StringBuilder var1 = new StringBuilder();
         var1.append("ClockProviderImpl--------->binderDied: mContext:");
         var1.append(this.this$0.mContext);
         var1.append("    mClock:");
         var1.append(this.this$0.mClock);
         L.e(var1.toString());

         label43: {
            Exception var10000;
            label47: {
               Clock var8;
               boolean var10001;
               try {
                  var8 = this.this$0.mClock;
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label47;
               }

               if (var8 != null) {
                  IBinder var9;
                  try {
                     var9 = var8.asBinder();
                  } catch (Exception var6) {
                     var10000 = var6;
                     var10001 = false;
                     break label47;
                  }

                  if (var9 != null) {
                     try {
                        var9.unlinkToDeath((IBinder.DeathRecipient)this, 0);
                     } catch (Exception var5) {
                        var10000 = var5;
                        var10001 = false;
                        break label47;
                     }
                  }
               }

               try {
                  this.this$0.mClock = null;
                  break label43;
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }

            Exception var2 = var10000;
            var2.printStackTrace();
            var1 = new StringBuilder();
            var1.append("ClockProviderImpl--------->binderDied: unlinkToDeath异常");
            var1.append(var2);
            L.e(var1.toString());
         }

         Context var3 = this.this$0.mContext;
         if (var3 != null) {
            ClockProviderImpl var10 = this.this$0;
            StringBuilder var11 = new StringBuilder();
            var11.append("ClockProviderImpl--------->binderDied: ");
            var11.append(var3);
            var11.append(" 不是空，重新bind一下");
            L.e(var11.toString());
            var10.bind(var3, var10.mCallback);
         } else {
            ConnectionCallback var12 = this.this$0.mCallback;
            if (var12 != null) {
               var12.onDisConnection();
            }
         }

      }
   };

   // $FF: synthetic method
   public static void $r8$lambda$mIhvb5XQFIvTTq1gwAPHlmQbeUw(ClockProviderImpl var0, Context var1) {
      bind$lambda-0(var0, var1);
   }

   private static final void bind$lambda_0/* $FF was: bind$lambda-0*/(ClockProviderImpl var0, Context var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$context");
      Intent var2 = new Intent();
      var2.setComponent(new ComponentName("com.tpln.protection", "com.android.deskclock.alarms.ClockService"));
      var0.mConnected = var1.bindService(var2, (ServiceConnection)var0.mConnection, 1);
      var0.bindHashCode = var0.mConnection.hashCode();
      StringBuilder var3 = new StringBuilder();
      var3.append("ClockProviderImpl-------->bind: mConnected=");
      var3.append(var0.mConnected);
      var3.append("   bindHashCode=");
      var3.append(var0.bindHashCode);
      L.d(var3.toString());
   }

   private final boolean isAlive() {
      boolean var2;
      boolean var3;
      StringBuilder var4;
      label36: {
         var4 = new StringBuilder();
         var4.append("ClockProviderImpl-------->isAlive: mConnected:");
         var4.append(this.mConnected);
         var4.append("  mClock:");
         var4.append(this.mClock);
         var4.append("  isBinderAlive:");
         Clock var5 = this.mClock;
         var3 = true;
         if (var5 != null) {
            IBinder var8 = var5.asBinder();
            if (var8 != null && var8.isBinderAlive()) {
               var2 = true;
               break label36;
            }
         }

         var2 = false;
      }

      var4.append(var2);
      L.d(var4.toString());
      if (this.mConnected) {
         Clock var6 = this.mClock;
         if (var6 != null) {
            boolean var1;
            label26: {
               if (var6 != null) {
                  IBinder var7 = var6.asBinder();
                  if (var7 != null && var7.isBinderAlive()) {
                     var1 = true;
                     break label26;
                  }
               }

               var1 = false;
            }

            if (var1) {
               var2 = var3;
               return var2;
            }
         }
      }

      var2 = false;
      return var2;
   }

   public void addAlarm(Alarm var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "alarm");
      StringBuilder var3 = new StringBuilder();
      var3.append("ClockProviderImpl-------->addAlarm: alarm=");
      var3.append(var1);
      var3.append("  day=");
      var3.append(var2);
      L.d(var3.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var7;
            try {
               var7 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label30;
            }

            if (var7 == null) {
               return;
            }

            try {
               var7.addAlarm(var1, var2);
               return;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var6 = var10000;
         var6.printStackTrace();
         var3 = new StringBuilder();
         var3.append("ClockProviderImpl-------->addAlarm: ");
         var3.append(this.isAlive());
         var3.append("  e:");
         var3.append(var6);
         L.e(var3.toString());
      }
   }

   public void bind(Context var1, ConnectionCallback var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      StringBuilder var3 = new StringBuilder();
      var3.append("ClockProviderImpl-------->bind: context=");
      var3.append(var1);
      var3.append("   mConnected=");
      var3.append(this.mConnected);
      L.d(var3.toString());
      if (!this.mConnected) {
         this.mContext = var1;
         this.mCallback = var2;
         if (AppManagerKt.getDeviceType() != PadType.I3 && AppManagerKt.getDeviceType() != PadType.I4 && AppManagerKt.getDeviceType() != PadType.QCH && AppManagerKt.getDeviceType() != PadType.P80 && AppManagerKt.getDeviceType() != PadType.I4IEnglish && AppManagerKt.getDeviceType() != PadType.I4IChinese && AppManagerKt.getDeviceType() != PadType.I4International) {
            try {
               Intent var8 = new Intent();
               ComponentName var7 = new ComponentName("com.tpln.protection", "com.tpln.protection.EmptyActivity");
               var8.setComponent(var7);
               var8.addFlags(268435456);
               var1.startActivity(var8);
            } catch (Exception var4) {
               var4.printStackTrace();
            }

            (new Handler(Looper.getMainLooper())).postDelayed(new ClockProviderImpl$$ExternalSyntheticLambda0(this, var1), 2000L);
         } else {
            Intent var6 = new Intent();
            var6.setComponent(new ComponentName("com.tpln.protection", "com.android.deskclock.alarms.ClockService"));
            this.mConnected = var1.bindService(var6, (ServiceConnection)this.mConnection, 1);
            this.bindHashCode = this.mConnection.hashCode();
            StringBuilder var5 = new StringBuilder();
            var5.append("ClockProviderImpl-------->bind: mConnected=");
            var5.append(this.mConnected);
            var5.append("   bindHashCode=");
            var5.append(this.bindHashCode);
            L.d(var5.toString());
         }
      } else if (var2 != null) {
         var2.onConnection();
      }

   }

   public void checkVersion() {
      L.d("ClockProviderImpl-------->checkVersion: ");
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            Clock var1;
            boolean var10001;
            try {
               var1 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label30;
            }

            if (var1 == null) {
               return;
            }

            try {
               var1.checkVersion();
               return;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         Exception var2 = var10000;
         var2.printStackTrace();
         StringBuilder var5 = new StringBuilder();
         var5.append("ClockProviderImpl-------->checkVersion: ");
         var5.append(this.isAlive());
         var5.append("  e:");
         var5.append(var2);
         L.e(var5.toString());
      }
   }

   public void deleteAlarm(long var1, Callback var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("ClockProviderImpl-------->deleteAlarm: id=");
      var4.append(var1);
      var4.append("  callback=");
      var4.append(var3);
      L.d(var4.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var8;
            try {
               var8 = this.mClock;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label30;
            }

            if (var8 == null) {
               return;
            }

            try {
               var8.deleteAlarm(var1, var3);
               return;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         var7.printStackTrace();
         var4 = new StringBuilder();
         var4.append("ClockProviderImpl-------->deleteAlarm: ");
         var4.append(this.isAlive());
         var4.append("  e:");
         var4.append(var7);
         L.e(var4.toString());
      }
   }

   public void deleteAlarmByType(int var1, Callback var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("ClockProviderImpl-------->deleteAlarmByType: type=");
      var3.append(var1);
      var3.append("  callback=");
      var3.append(var2);
      L.d(var3.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var7;
            try {
               var7 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label30;
            }

            if (var7 == null) {
               return;
            }

            try {
               var7.deleteAlarmByType(var1, var2);
               return;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var6 = var10000;
         var6.printStackTrace();
         var3 = new StringBuilder();
         var3.append("ClockProviderImpl-------->deleteAlarmByType: ");
         var3.append(this.isAlive());
         var3.append("  e:");
         var3.append(var6);
         L.e(var3.toString());
      }
   }

   public void deleteAlarms(Callback var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("ClockProviderImpl-------->deleteAlarms: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var6;
            try {
               var6 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.deleteAlarms(var1);
               return;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         Exception var5 = var10000;
         var5.printStackTrace();
         var2 = new StringBuilder();
         var2.append("ClockProviderImpl-------->deleteAlarms: ");
         var2.append(this.isAlive());
         var2.append("  e:");
         var2.append(var5);
         L.e(var2.toString());
      }
   }

   public List<Ringtone> getRingtone() {
      L.d("ClockProviderImpl-------->getRingtone: ");
      if (!this.isAlive()) {
         return (List)(new ArrayList());
      } else {
         List var2 = null;

         List var1;
         label30: {
            Exception var10000;
            label36: {
               boolean var10001;
               Clock var3;
               try {
                  var3 = this.mClock;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label36;
               }

               var1 = var2;
               if (var3 == null) {
                  break label30;
               }

               try {
                  var1 = var3.getRingtone();
                  break label30;
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
               }
            }

            Exception var7 = var10000;
            var7.printStackTrace();
            StringBuilder var6 = new StringBuilder();
            var6.append("ClockProviderImpl-------->getRingtone: ");
            var6.append(this.isAlive());
            var6.append("  e:");
            var6.append(var7);
            L.e(var6.toString());
            var1 = var2;
         }

         var2 = var1;
         if (var1 == null) {
            var2 = (List)(new ArrayList());
         }

         return var2;
      }
   }

   public void ignoreScreenOffShowLearnClockDialog(boolean var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("ClockProviderImpl-------->ignoreScreenOffShowLearnClockDialog: ignore=");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var6;
            try {
               var6 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.ignoreScreenOffShowLearnClockDialog(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var3 = var10000;
         var3.printStackTrace();
         var2 = new StringBuilder();
         var2.append("ClockProviderImpl-------->ignoreScreenOffShowLearnClockDialog: ");
         var2.append(this.isAlive());
         var2.append("  e:");
         var2.append(var3);
         L.e(var2.toString());
      }
   }

   public void init(Context var1) {
   }

   public void isLogin(boolean var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("ClockProviderImpl-------->isLogin: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var6;
            try {
               var6 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.isLogin(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         var7.printStackTrace();
         StringBuilder var3 = new StringBuilder();
         var3.append("ClockProviderImpl-------->isLogin: ");
         var3.append(this.isAlive());
         var3.append("  e:");
         var3.append(var7);
         L.e(var3.toString());
      }
   }

   public void setAppId(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("ClockProviderImpl-------->setAppId: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var6;
            try {
               var6 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.setAppId(var1);
               return;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         var7.printStackTrace();
         StringBuilder var5 = new StringBuilder();
         var5.append("ClockProviderImpl-------->setAppId: ");
         var5.append(this.isAlive());
         var5.append("  e:");
         var5.append(var7);
         L.e(var5.toString());
      }
   }

   public void setImei(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("ClockProviderImpl-------->setImei: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var6;
            try {
               var6 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.setImei(var1);
               return;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         var7.printStackTrace();
         StringBuilder var5 = new StringBuilder();
         var5.append("ClockProviderImpl-------->setImei: ");
         var5.append(this.isAlive());
         var5.append("  e:");
         var5.append(var7);
         L.e(var5.toString());
      }
   }

   public void setSnoozeLength(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("ClockProviderImpl-------->setSnoozeLength: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var6;
            try {
               var6 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.setSnoozeLength(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         var7.printStackTrace();
         StringBuilder var3 = new StringBuilder();
         var3.append("ClockProviderImpl-------->setSnoozeLength: ");
         var3.append(this.isAlive());
         var3.append("  e:");
         var3.append(var7);
         L.e(var3.toString());
      }
   }

   public void setToken(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("ClockProviderImpl-------->setToken: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var6;
            try {
               var6 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.setToken(var1);
               return;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         var7.printStackTrace();
         StringBuilder var5 = new StringBuilder();
         var5.append("ClockProviderImpl-------->setToken: ");
         var5.append(this.isAlive());
         var5.append("  e:");
         var5.append(var7);
         L.e(var5.toString());
      }
   }

   public void showLearnClockDialog(boolean var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("ClockProviderImpl-------->showLearnClockDialog: show=");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var6;
            try {
               var6 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.showLearnClockDialog(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         var7.printStackTrace();
         StringBuilder var3 = new StringBuilder();
         var3.append("ClockProviderImpl-------->showLearnClockDialog: ");
         var3.append(this.isAlive());
         var3.append("  e:");
         var3.append(var7);
         L.e(var3.toString());
      }
   }

   public void skipAlarm(long var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append("ClockProviderImpl-------->skipAlarm: ");
      var3.append(var1);
      L.d(var3.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var7;
            try {
               var7 = this.mClock;
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label30;
            }

            if (var7 == null) {
               return;
            }

            try {
               var7.skipAlarm(var1);
               return;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         Exception var8 = var10000;
         var8.printStackTrace();
         StringBuilder var4 = new StringBuilder();
         var4.append("ClockProviderImpl-------->skipAlarm: ");
         var4.append(this.isAlive());
         var4.append("  e:");
         var4.append(var8);
         L.e(var4.toString());
      }
   }

   public void startPlayingRingtone(String var1) {
      Intrinsics.checkNotNullParameter(var1, "uri");
      StringBuilder var2 = new StringBuilder();
      var2.append("ClockProviderImpl-------->startPlayingRingtone: ");
      var2.append(var1);
      L.d(var2.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var6;
            try {
               var6 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label30;
            }

            if (var6 == null) {
               return;
            }

            try {
               var6.startPlayingRingtone(var1);
               return;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         Exception var5 = var10000;
         var5.printStackTrace();
         var2 = new StringBuilder();
         var2.append("ClockProviderImpl-------->startPlayingRingtone: ");
         var2.append(this.isAlive());
         var2.append("  e:");
         var2.append(var5);
         L.e(var2.toString());
      }
   }

   public void stopPlayingRingtone() {
      L.d("ClockProviderImpl-------->stopPlayingRingtone: ");
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            Clock var1;
            boolean var10001;
            try {
               var1 = this.mClock;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label30;
            }

            if (var1 == null) {
               return;
            }

            try {
               var1.stopPlayingRingtone();
               return;
            } catch (Exception var3) {
               var10000 = var3;
               var10001 = false;
            }
         }

         Exception var2 = var10000;
         var2.printStackTrace();
         StringBuilder var5 = new StringBuilder();
         var5.append("ClockProviderImpl-------->stopPlayingRingtone: ");
         var5.append(this.isAlive());
         var5.append("  e:");
         var5.append(var2);
         L.e(var5.toString());
      }
   }

   public void unbind() {
      StringBuilder var2 = new StringBuilder();
      var2.append("ClockProviderImpl-------->unbind: mContext=");
      var2.append(this.mContext);
      var2.append("    mConnected=");
      var2.append(this.mConnected);
      var2.append("    bindHashCode=");
      boolean var1;
      if (this.bindHashCode == this.mConnection.hashCode()) {
         var1 = true;
      } else {
         var1 = false;
      }

      var2.append(var1);
      L.d(var2.toString());
      if (this.mConnected && this.bindHashCode == this.mConnection.hashCode()) {
         Context var3 = this.mContext;
         if (var3 != null) {
            var3.unbindService((ServiceConnection)this.mConnection);
         }

         Clock var4 = this.mClock;
         if (var4 != null) {
            IBinder var5 = var4.asBinder();
            if (var5 != null) {
               var5.unlinkToDeath((IBinder.DeathRecipient)this.mDeathRecipient, 0);
            }
         }

         this.mClock = null;
         this.mConnected = false;
         this.mCallback = null;
         this.mContext = null;
         this.bindHashCode = 0;
      }

   }

   public void updateAlarm(Alarm var1, int var2) {
      Intrinsics.checkNotNullParameter(var1, "alarm");
      StringBuilder var3 = new StringBuilder();
      var3.append("ClockProviderImpl-------->updateAlarm: alarm=");
      var3.append(var1);
      var3.append("  day=");
      var3.append(var2);
      L.d(var3.toString());
      if (this.isAlive()) {
         Exception var10000;
         label30: {
            boolean var10001;
            Clock var7;
            try {
               var7 = this.mClock;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label30;
            }

            if (var7 == null) {
               return;
            }

            try {
               var7.updateAlarm(var1, var2);
               return;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var8 = var10000;
         var8.printStackTrace();
         StringBuilder var6 = new StringBuilder();
         var6.append("ClockProviderImpl-------->updateAlarm: ");
         var6.append(this.isAlive());
         var6.append("  e:");
         var6.append(var8);
         L.e(var6.toString());
      }
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"},
      d2 = {"Lcom/tpln/crossprocess/ClockProviderImpl$Companion;", "", "()V", "CLS", "", "CLS_EMPTY_ACT", "PKG", "TAG", "crossprocess_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
