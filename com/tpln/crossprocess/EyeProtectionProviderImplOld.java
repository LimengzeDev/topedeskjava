package com.tpln.crossprocess;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.tpln.core.router.provider.ConnectionCallback;
import com.tpln.core.router.provider.IEyeProtectionProvider;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.protection.lib.CountDownManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\f\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0019\u001a\u00020\nH\u0002J\u001a\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\nH\u0016J\u0010\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"},
   d2 = {"Lcom/tpln/crossprocess/EyeProtectionProviderImplOld;", "Lcom/tpln/core/router/provider/IEyeProtectionProvider;", "()V", "DEFAULT_FLAG", "", "PROTECTION_FROM", "bindHashCode", "mCallback", "Lcom/tpln/core/router/provider/ConnectionCallback;", "mConnected", "", "mConnection", "com/tpln/crossprocess/EyeProtectionProviderImplOld$mConnection$1", "Lcom/tpln/crossprocess/EyeProtectionProviderImplOld$mConnection$1;", "mContext", "Landroid/content/Context;", "mCountDownManager", "Lcom/tpln/protection/lib/CountDownManager;", "mDeathRecipient", "Landroid/os/IBinder$DeathRecipient;", "bindService", "", "context", "callback", "init", "isAlive", "show", "isShow", "className", "", "showDistanceAlert", "unbindService", "Companion", "crossprocess_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class EyeProtectionProviderImplOld implements IEyeProtectionProvider {
   public static final String CLS = "com.tpln.protection.lib.CountDownService";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String PKG = "com.tpln.protection";
   public static final String TAG = "EyeProtectionProviderImplOld";
   private final int DEFAULT_FLAG;
   private final int PROTECTION_FROM = 2;
   private int bindHashCode;
   private ConnectionCallback mCallback;
   private boolean mConnected;
   private final <undefinedtype> mConnection = new ServiceConnection(this) {
      final EyeProtectionProviderImplOld this$0;

      {
         this.this$0 = var1;
      }

      public void onServiceConnected(ComponentName var1, IBinder var2) {
         this.this$0.mConnected = true;
         this.this$0.mCountDownManager = CountDownManager.Stub.asInterface(var2);
         StringBuilder var9 = new StringBuilder();
         var9.append("EyeProtectionProviderImplOld-------->onServiceConnected:  回调服务绑定成功   name=");
         var9.append(var1);
         L.d(var9.toString());

         label37: {
            Exception var10000;
            label41: {
               CountDownManager var6;
               boolean var10001;
               try {
                  var6 = this.this$0.mCountDownManager;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break label41;
               }

               if (var6 == null) {
                  break label37;
               }

               IBinder var7;
               try {
                  var7 = var6.asBinder();
               } catch (Exception var4) {
                  var10000 = var4;
                  var10001 = false;
                  break label41;
               }

               if (var7 == null) {
                  break label37;
               }

               try {
                  var7.linkToDeath(this.this$0.mDeathRecipient, this.this$0.DEFAULT_FLAG);
                  break label37;
               } catch (Exception var3) {
                  var10000 = var3;
                  var10001 = false;
               }
            }

            Exception var8 = var10000;
            var8.printStackTrace();
         }

         StringBuilder var10 = new StringBuilder();
         var10.append("EyeProtectionProviderImplOld-------->onServiceConnected:  回调服务绑定成功   mCallback=");
         var10.append(this.this$0.mCallback);
         L.d(var10.toString());
         ConnectionCallback var11 = this.this$0.mCallback;
         if (var11 != null) {
            var11.onConnection();
         }

      }

      public void onServiceDisconnected(ComponentName var1) {
         L.d("EyeProtectionProviderImplOld-------->onServiceDisconnected:  mConnected置空");
         this.this$0.mConnected = false;
         ConnectionCallback var2 = this.this$0.mCallback;
         if (var2 != null) {
            var2.onDisConnection();
         }

      }
   };
   private Context mContext;
   private CountDownManager mCountDownManager;
   private final IBinder.DeathRecipient mDeathRecipient = (IBinder.DeathRecipient)(new IBinder.DeathRecipient(this) {
      final EyeProtectionProviderImplOld this$0;

      {
         this.this$0 = var1;
      }

      public void binderDied() {
         this.this$0.mConnected = false;

         label45: {
            Exception var10000;
            label49: {
               CountDownManager var1;
               boolean var10001;
               try {
                  var1 = this.this$0.mCountDownManager;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label49;
               }

               if (var1 != null) {
                  IBinder var7;
                  try {
                     var7 = var1.asBinder();
                  } catch (Exception var5) {
                     var10000 = var5;
                     var10001 = false;
                     break label49;
                  }

                  if (var7 != null) {
                     try {
                        var7.unlinkToDeath((IBinder.DeathRecipient)this, this.this$0.DEFAULT_FLAG);
                     } catch (Exception var4) {
                        var10000 = var4;
                        var10001 = false;
                        break label49;
                     }
                  }
               }

               try {
                  this.this$0.mCountDownManager = null;
                  break label45;
               } catch (Exception var3) {
                  var10000 = var3;
                  var10001 = false;
               }
            }

            Exception var2 = var10000;
            StringBuilder var8 = new StringBuilder();
            var8.append("EyeProtectionProviderImplOld--------->binderDied: unlinkToDeath异常");
            var8.append(var2);
            L.e(var8.toString());
         }

         if (this.this$0.mContext == null) {
            ConnectionCallback var9 = this.this$0.mCallback;
            if (var9 != null) {
               var9.onDisConnection();
            }
         } else {
            Context var10 = this.this$0.mContext;
            if (var10 != null) {
               EyeProtectionProviderImplOld var11 = this.this$0;
               var11.bindService(var10, var11.mCallback);
            }
         }

      }
   });

   private final boolean isAlive() {
      boolean var2;
      boolean var3;
      StringBuilder var4;
      label36: {
         var4 = new StringBuilder();
         var4.append("EyeProtectionProviderImplOld-------->isAlive: mConnected:");
         var4.append(this.mConnected);
         var4.append("  mCountDownManager:");
         var4.append(this.mCountDownManager);
         var4.append("  isBinderAlive:");
         CountDownManager var5 = this.mCountDownManager;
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
         CountDownManager var6 = this.mCountDownManager;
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

   public void bindService(Context var1, ConnectionCallback var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      StringBuilder var3 = new StringBuilder();
      var3.append("bindService: 调用了绑定服务    ");
      var3.append(this.mConnected);
      L.d(var3.toString());
      if (!this.mConnected) {
         this.mContext = var1;
         this.mCallback = var2;
         Intent var4 = new Intent();
         var4.putExtra("token", TPSKV.INSTANCE.getToken());
         var4.putExtra("age", TPSKV.INSTANCE.getAge());
         var4.putExtra("from", this.PROTECTION_FROM);
         var4.setType(String.valueOf((long)this.PROTECTION_FROM + System.currentTimeMillis()));
         var4.setComponent(new ComponentName("com.tpln.protection", "com.tpln.protection.lib.CountDownService"));
         this.bindHashCode = this.mConnection.hashCode();
         this.mConnected = var1.bindService(var4, (ServiceConnection)this.mConnection, 1);
      } else if (var2 != null) {
         var2.onConnection();
      }

   }

   public void init(Context var1) {
   }

   public void show(boolean var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("EyeProtectionProviderImplOld-------->show:  isShow=");
      var3.append(var1);
      L.d(var3.toString());
      if (this.isAlive()) {
         label27: {
            Exception var10000;
            label31: {
               boolean var10001;
               CountDownManager var7;
               try {
                  var3 = new StringBuilder();
                  var3.append("EyeProtectionProviderImplOld-------->show: mCountDownManager=");
                  var3.append(this.mCountDownManager);
                  var3.append("  isShow=");
                  var3.append(var1);
                  L.d(var3.toString());
                  var7 = this.mCountDownManager;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label31;
               }

               if (var7 == null) {
                  break label27;
               }

               try {
                  var7.show(var1);
                  break label27;
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
               }
            }

            Exception var4 = var10000;
            var4.printStackTrace();
            var3 = new StringBuilder();
            var3.append("EyeProtectionProviderImplOld-------->show: ");
            var3.append(this.isAlive());
            var3.append("  e:");
            var3.append(var4);
            L.e(var3.toString());
         }

         if (AppManagerKt.getDebugConfig()) {
            var3 = new StringBuilder();
            var3.append("当前页面是否为可中断页面：");
            var3.append(var1);
            var3.append(" \t ");
            var3.append(var2);
            L.d(var3.toString());
         }
      }

   }

   public void showDistanceAlert(boolean var1) {
      if (this.isAlive()) {
         Exception var10000;
         label27: {
            boolean var10001;
            CountDownManager var2;
            try {
               var2 = this.mCountDownManager;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
               break label27;
            }

            if (var2 == null) {
               return;
            }

            try {
               var2.showDistanceAlert(var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
            }
         }

         Exception var3 = var10000;
         var3.printStackTrace();
         StringBuilder var6 = new StringBuilder();
         var6.append("EyeProtectionProviderImplOld-------->show: ");
         var6.append(this.isAlive());
         var6.append("  e:");
         var6.append(var3);
         L.e(var6.toString());
      }

   }

   public void unbindService(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "context");
      boolean var2 = this.mConnected;
      if (var2 && this.bindHashCode == EyeProtectionProviderImplOld$$ExternalSyntheticBackport0.m(var2)) {
         var1.unbindService((ServiceConnection)this.mConnection);
         this.mConnected = false;
      }

   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"},
      d2 = {"Lcom/tpln/crossprocess/EyeProtectionProviderImplOld$Companion;", "", "()V", "CLS", "", "PKG", "TAG", "crossprocess_release"},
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
