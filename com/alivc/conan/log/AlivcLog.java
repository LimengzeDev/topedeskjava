package com.alivc.conan.log;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alivc.conan.AlivcConan;
import com.alivc.conan.a;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class AlivcLog extends AlivcConan {
   private static String a;
   private static final Map<Long, AlivcLog> b;
   private Context c;
   private long d;
   private boolean e;
   private AlivcLogListener f;
   private Handler g = new Handler(Looper.getMainLooper());
   private BroadcastReceiver h = new BroadcastReceiver(this) {
      final AlivcLog a;

      {
         this.a = var1;
      }

      public void onReceive(Context var1, Intent var2) {
         this.a.a(var1);
      }
   };
   private String mAccessKey;
   private String mBucket;
   private int mBusinessType;
   private String mClientID;
   private String mDeviceModel;
   private String mEndPoint;
   private String mExpireTime;
   private long mNativeCallback = 0L;
   private long mNativeHandler = 0L;
   private String mSecretKey;
   private String mSecurityToken;
   private String mTerminalType;
   private boolean mUseExternalAuth;

   static {
      a = (new File(com.alivc.conan.a.a, "log")).getAbsolutePath();
      b = new HashMap();
   }

   public AlivcLog(AlivcLogConfig var1) {
      Context var4 = com.alivc.conan.a.a();
      this.c = var4;
      if (var4 == null) {
         throw new IllegalArgumentException("Context must NOT null, check setSDKContext");
      } else if (var1 != null) {
         boolean var10001;
         try {
            this.e = true;
            this.mClientID = com.alivc.conan.a.b();
            this.mBusinessType = var1.getBusinessType().getBizType();
            this.mTerminalType = com.alivc.conan.a.c();
            this.mDeviceModel = com.alivc.conan.a.n();
            this.mUseExternalAuth = var1.isUseExternalAuth();
            this.mEndPoint = var1.getEndPoint();
            this.mBucket = var1.getBucket();
            this.mAccessKey = var1.getAccessKey();
            this.mSecretKey = var1.getSecretKey();
            this.mSecurityToken = var1.getSecurityToken();
            this.mExpireTime = var1.getExpireTime();
            if (!com.alivc.conan.a.q()) {
               File var25 = new File(this.c.getExternalCacheDir(), "AlivcData");
               a = var25.getAbsolutePath();
            }
         } catch (Throwable var24) {
            var10001 = false;
            return;
         }

         long var2;
         try {
            this.initNative();
            this.setAppIdNative(com.alivc.conan.a.a().getPackageName());
            this.setOSVersionNative(com.alivc.conan.a.o());
            if (this.mNativeHandler == 0L) {
               return;
            }

            var2 = this.getLogId();
         } catch (Throwable var23) {
            var10001 = false;
            return;
         }

         if (var2 != -1L) {
            try {
               this.d = var2;
               b.put(var2, this);
            } catch (Throwable var22) {
               var10001 = false;
               return;
            }
         }

         try {
            this.setLogFileCachePathNative(a);
            this.a(this.c);
            this.a();
         } catch (Throwable var21) {
            var10001 = false;
            return;
         }

      } else {
         throw new IllegalArgumentException("Unable to initialize the AlivcLog with empty configuration!");
      }
   }

   private void a() {
      if (this.c != null) {
         IntentFilter var1 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
         this.c.registerReceiver(this.h, var1);
      }

   }

   private void a(Context var1) {
      if (var1 != null) {
         boolean var10001;
         boolean var5;
         ConnectivityManager var63;
         try {
            var63 = (ConnectivityManager)var1.getSystemService("connectivity");
            var5 = com.alivc.conan.a.r();
         } catch (Throwable var62) {
            var10001 = false;
            return;
         }

         boolean var2;
         byte var4;
         label608: {
            label607: {
               var4 = 1;
               if (var5) {
                  NetworkInfo var6;
                  try {
                     var6 = var63.getNetworkInfo(1);
                  } catch (Throwable var60) {
                     var10001 = false;
                     return;
                  }

                  if (var6 != null) {
                     try {
                        if (var6.isConnected()) {
                           break label607;
                        }
                     } catch (Throwable var61) {
                        var10001 = false;
                        return;
                     }
                  }
               }

               var2 = false;
               break label608;
            }

            var2 = true;
         }

         boolean var3;
         label596: {
            label595: {
               label594: {
                  NetworkInfo var64;
                  try {
                     if (!com.alivc.conan.a.r()) {
                        break label594;
                     }

                     var64 = var63.getNetworkInfo(0);
                  } catch (Throwable var59) {
                     var10001 = false;
                     return;
                  }

                  if (var64 != null) {
                     try {
                        if (var64.isConnected()) {
                           break label595;
                        }
                     } catch (Throwable var58) {
                        var10001 = false;
                        return;
                     }
                  }
               }

               var3 = false;
               break label596;
            }

            var3 = true;
         }

         try {
            if (this.mNativeHandler == 0L) {
               return;
            }
         } catch (Throwable var57) {
            var10001 = false;
            return;
         }

         byte var65;
         if (var2) {
            var65 = 2;
         } else if (var3) {
            var65 = var4;
         } else {
            var65 = 0;
         }

         try {
            this.setNetworkTypeNative(var65);
         } catch (Throwable var56) {
            var10001 = false;
            return;
         }
      }

   }

   private void b() {
      Context var1 = this.c;
      if (var1 != null) {
         var1.unregisterReceiver(this.h);
      }

   }

   private native void destoryNative();

   private native void disableLogNative();

   private native long getLogIdNative();

   public static AlivcLog getLogInstanceById(long var0) {
      return (AlivcLog)b.get(var0);
   }

   private native void initNative();

   private native int logMessageNative(int var1, String var2);

   private native int logMessageTagNative(int var1, String var2, String var3);

   private void onCreateLogFileSuccess(String var1) {
      this.g.post(new Runnable(this, var1) {
         final String a;
         final AlivcLog b;

         {
            this.b = var1;
            this.a = var2;
         }

         public void run() {
            if (this.b.f != null) {
               this.b.f.onAlivcLogCreateLogFileSuccess(this.b, this.a);
            }

         }
      });
   }

   private void onInitComplete() {
      this.g.post(new Runnable(this) {
         final AlivcLog a;

         {
            this.a = var1;
         }

         public void run() {
            if (this.a.f != null) {
               this.a.f.onAlivcLogInitComplete(this.a);
            }

         }
      });
   }

   private void onLogErrorOccur(int var1) {
      this.g.post(new Runnable(this, var1) {
         final int a;
         final AlivcLog b;

         {
            this.b = var1;
            this.a = var2;
         }

         public void run() {
            if (this.b.f != null) {
               this.b.f.onLogErrorOccur(this.b, this.a);
            }

         }
      });
   }

   private void onStsExpired() {
      this.g.post(new Runnable(this) {
         final AlivcLog a;

         {
            this.a = var1;
         }

         public void run() {
            if (this.a.f != null) {
               this.a.f.onStsExpired(this.a);
            }

         }
      });
   }

   private void onStsWillExpireSoon(long var1) {
      this.g.post(new Runnable(this, var1) {
         final long a;
         final AlivcLog b;

         {
            this.b = var1;
            this.a = var2;
         }

         public void run() {
            if (this.b.f != null) {
               this.b.f.onStsWillExpireSoon(this.b, this.a);
            }

         }
      });
   }

   private void onUploadFileSuccess(String var1, String var2) {
      this.g.post(new Runnable(this, var1, var2) {
         final String a;
         final String b;
         final AlivcLog c;

         {
            this.c = var1;
            this.a = var2;
            this.b = var3;
         }

         public void run() {
            if (this.c.f != null) {
               this.c.f.onAlivcLogUploadLogFileSuccess(this.c, this.a, this.b);
            }

         }
      });
   }

   private void onUploadFilesFinish() {
      this.g.post(new Runnable(this) {
         final AlivcLog a;

         {
            this.a = var1;
         }

         public void run() {
            if (this.a.f != null) {
               this.a.f.onAlivcLogUploadLogFilesFinish(this.a);
            }

         }
      });
   }

   private native void removeLogFileAfterUploadNative(boolean var1);

   private native int resetAcessTokenInfoNative();

   private native int saveCrashInfoToLogFileNative(String var1, String var2);

   private native void setAppIdNative(String var1);

   private native void setAutoReleaseAfterUploadNative(boolean var1);

   private native void setLogFileCachePathNative(String var1);

   private native void setLogLevelNative(int var1);

   private native void setLogModeNative(int var1);

   private native void setMaxFileSizeNative(long var1);

   private native void setNetworkTypeNative(int var1);

   private native void setOSVersionNative(String var1);

   private native void setSDKVersionNative(String var1);

   private native void setSubModuleNative(String var1);

   private native void setTraceIdNative(String var1);

   private native void setUploadLogStrategyNative(int var1);

   private native int uploadLogFileNative(String var1, String var2);

   public int debug(String var1) {
      int var2;
      if (this.e && this.mNativeHandler != 0L) {
         var2 = this.logMessageNative(AlivcLogLevel.AlivcLogLevelDebug.getLevel(), var1);
      } else {
         var2 = -1;
      }

      return var2;
   }

   public int debug(String var1, String var2) {
      int var3;
      if (this.e && this.mNativeHandler != 0L) {
         var3 = this.logMessageTagNative(AlivcLogLevel.AlivcLogLevelDebug.getLevel(), var1, var2);
      } else {
         var3 = -1;
      }

      return var3;
   }

   public void destory() {
      if (this.mNativeHandler != 0L) {
         this.b();
         this.destoryNative();
         b.remove(this.d);
         this.c = null;
         this.f = null;
         this.mNativeHandler = 0L;
      }

   }

   public void disableDebug() {
      if (this.mNativeHandler != 0L) {
         this.e = false;
         this.disableLogNative();
      }

   }

   public int error(String var1) {
      boolean var3 = this.e;
      int var2 = -1;
      if (!var3) {
         return -1;
      } else {
         if (this.mNativeHandler != 0L) {
            var2 = this.logMessageNative(AlivcLogLevel.AlivcLogLevelError.getLevel(), var1);
         }

         return var2;
      }
   }

   public int error(String var1, String var2) {
      boolean var4 = this.e;
      int var3 = -1;
      if (!var4) {
         return -1;
      } else {
         if (this.mNativeHandler != 0L) {
            var3 = this.logMessageTagNative(AlivcLogLevel.AlivcLogLevelError.getLevel(), var1, var2);
         }

         return var3;
      }
   }

   public long getLogId() {
      long var1;
      if (this.mNativeHandler != 0L) {
         var1 = this.getLogIdNative();
      } else {
         var1 = -1L;
      }

      return var1;
   }

   public int info(String var1) {
      int var2;
      if (this.e && this.mNativeHandler != 0L) {
         var2 = this.logMessageNative(AlivcLogLevel.AlivcLogLevelInfo.getLevel(), var1);
      } else {
         var2 = -1;
      }

      return var2;
   }

   public int info(String var1, String var2) {
      int var3;
      if (this.e && this.mNativeHandler != 0L) {
         var3 = this.logMessageTagNative(AlivcLogLevel.AlivcLogLevelInfo.getLevel(), var1, var2);
      } else {
         var3 = -1;
      }

      return var3;
   }

   public void removeLogFileAfterUpload(boolean var1) {
      if (this.mNativeHandler != 0L) {
         this.removeLogFileAfterUploadNative(var1);
      }

   }

   public int resetAcessTokenInfoWithKey(String var1, String var2, String var3, String var4) {
      if (this.mNativeHandler != 0L) {
         this.mAccessKey = var1;
         this.mSecretKey = var2;
         this.mSecurityToken = var3;
         this.mExpireTime = var4;
         return this.resetAcessTokenInfoNative();
      } else {
         return -1;
      }
   }

   public void saveCrashInfoToLog(String var1, String var2) {
      if (this.mNativeHandler != 0L) {
         this.saveCrashInfoToLogFileNative(var1, var2);
      }

   }

   public void setAlivcLogListener(AlivcLogListener var1) {
      this.f = var1;
   }

   public void setAutoReleaseAfterUpload(boolean var1) {
      if (this.mNativeHandler != 0L) {
         this.setAutoReleaseAfterUploadNative(var1);
      }

   }

   public void setFileMaxSize(int var1) {
      if (this.mNativeHandler != 0L) {
         this.setMaxFileSizeNative((long)var1);
      }

   }

   public void setFilePath(String var1) {
      if (this.mNativeHandler != 0L) {
         this.setLogFileCachePathNative(var1);
      }

   }

   public void setLogLevel(AlivcLogLevel var1) {
      if (this.mNativeHandler != 0L && var1 != null) {
         this.setLogLevelNative(var1.getLevel());
      }

   }

   public void setLogMode(AlivcLogMode var1) {
      if (this.mNativeHandler != 0L && var1 != null) {
         this.setLogModeNative(var1.getMode());
      }

   }

   public void setSDKVersion(String var1) {
      if (this.mNativeHandler != 0L) {
         this.setSDKVersionNative(var1);
      }

   }

   public void setSubModuleName(String var1) {
      if (this.mNativeHandler != 0L) {
         this.setSubModuleNative(var1);
      }

   }

   public void setTraceId(String var1) {
      if (this.mNativeHandler != 0L) {
         this.setTraceIdNative(var1);
      }

   }

   public void uploadDefaultFile() {
      if (this.mNativeHandler != 0L) {
         this.uploadLogFileNative(a, "");
      }

   }

   public void uploadFile(String var1, String var2) {
      if (this.mNativeHandler != 0L) {
         String var3 = var1;
         if (TextUtils.isEmpty(var1)) {
            var3 = a;
         }

         var1 = var2;
         if (var2 == null) {
            var1 = "";
         }

         this.uploadLogFileNative(var3, var1);
      }

   }

   public int warn(String var1) {
      int var2;
      if (this.e && this.mNativeHandler != 0L) {
         var2 = this.logMessageNative(AlivcLogLevel.AlivcLogLevelWarn.getLevel(), var1);
      } else {
         var2 = -1;
      }

      return var2;
   }

   public int warn(String var1, String var2) {
      int var3;
      if (this.e && this.mNativeHandler != 0L) {
         var3 = this.logMessageTagNative(AlivcLogLevel.AlivcLogLevelWarn.getLevel(), var1, var2);
      } else {
         var3 = -1;
      }

      return var3;
   }
}
