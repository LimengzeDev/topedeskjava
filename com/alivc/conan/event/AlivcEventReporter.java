package com.alivc.conan.event;

import android.text.TextUtils;
import com.alivc.conan.AlivcSDKEnvironment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class AlivcEventReporter {
   private static final Map<Long, AlivcEventReporter> a = new HashMap();
   private long b;
   private String c;
   private AlivcEventReporterListener d = null;
   private String mAccessKey;
   private int mBussinessType;
   private String mClientID;
   private String mDeviceModel;
   private String mEndPoint;
   private String mExpireTime;
   private String mLogStore;
   private long mNativeCallback = 0L;
   private long mNativeHandler = 0L;
   private String mProjectName;
   private String mSecretKey;
   private String mSecurityToken;
   private String mTerminalType;
   private boolean mUseExternalAuth;

   public AlivcEventReporter(AlivcEventReporterConfig var1) {
      if (com.alivc.conan.a.a() != null) {
         if (var1 == null) {
            throw new IllegalArgumentException("Unable to initialize the AlivcEventReporter with empty configuration!");
         } else {
            boolean var10001;
            long var2;
            try {
               this.mClientID = com.alivc.conan.a.b();
               this.mTerminalType = com.alivc.conan.a.c();
               this.mDeviceModel = com.alivc.conan.a.n();
               this.mBussinessType = var1.getBusinessType().getBizType();
               this.mUseExternalAuth = var1.isUseExternalAuth();
               this.mEndPoint = var1.getEndPoint();
               this.mProjectName = var1.getProjectName();
               this.mLogStore = var1.getLogStore();
               this.mAccessKey = var1.getAccessKey();
               this.mSecretKey = var1.getSecretKey();
               this.mSecurityToken = var1.getSecurityToken();
               this.mExpireTime = var1.getExpireTime();
               this.initNative();
               com.alivc.conan.event.a.a().b(var1.getApplicationName());
               com.alivc.conan.event.a.a().a(var1.getApplicationVersion());
               com.alivc.conan.event.a.a().a(var1.getSDKEnvironment());
               if (this.mNativeHandler == 0L) {
                  return;
               }

               var2 = this.getIdNative();
            } catch (Throwable var15) {
               var10001 = false;
               return;
            }

            if (var2 != -1L) {
               try {
                  this.b = var2;
                  a.put(var2, this);
               } catch (Throwable var14) {
                  var10001 = false;
                  return;
               }
            }

            try {
               this.setPublicParamNative(this.a(com.alivc.conan.event.a.a().c()));
            } catch (Throwable var13) {
               var10001 = false;
               return;
            }

         }
      } else {
         throw new IllegalArgumentException("Context must NOT null, check setSDKContext");
      }
   }

   private String a(Map<String, String> var1) {
      if (var1 != null && !var1.isEmpty()) {
         StringBuilder var3 = new StringBuilder();
         boolean var2 = true;

         boolean var10001;
         Iterator var4;
         try {
            var4 = var1.entrySet().iterator();
         } catch (Throwable var24) {
            var10001 = false;
            return var3.toString();
         }

         while(true) {
            Map.Entry var25;
            try {
               if (!var4.hasNext()) {
                  break;
               }

               var25 = (Map.Entry)var4.next();
            } catch (Throwable var23) {
               var10001 = false;
               break;
            }

            if (!var2) {
               try {
                  var3.append(" *||* ");
               } catch (Throwable var22) {
                  var10001 = false;
                  break;
               }
            }

            try {
               var3.append((String)var25.getKey());
               var3.append(" * ");
               var3.append((String)var25.getValue());
            } catch (Throwable var21) {
               var10001 = false;
               break;
            }

            var2 = false;
         }

         return var3.toString();
      } else {
         return "";
      }
   }

   private native void destoryNative();

   private native int flushEventNative(int var1, String var2);

   public static AlivcEventReporter getEventReporterById(long var0) {
      return (AlivcEventReporter)a.get(var0);
   }

   private native long getIdNative();

   private native void initNative();

   private void onEventReport(Map<String, String> var1) {
      AlivcEventReporterListener var2 = this.d;
      if (var2 != null) {
         var2.onEventReport(this, var1);
      }

   }

   private void onEventReportErrorOccur(int var1) {
      AlivcEventReporterListener var2 = this.d;
      if (var2 != null) {
         var2.onEventReportErrorOccur(this, var1);
      }

   }

   private void onStsExpired() {
      AlivcEventReporterListener var1 = this.d;
      if (var1 != null) {
         var1.OnStsExpired(this);
      }

   }

   private void onStsWillExpireSoon(long var1) {
      AlivcEventReporterListener var3 = this.d;
      if (var3 != null) {
         var3.onStsWillExpireSoon(this, var1);
      }

   }

   private native int resetAcessTokenInfoNative();

   private native int sendEventNative(int var1, String var2);

   private native int setPublicParamNative(String var1);

   private native int updatePublicParamNative(String var1, String var2);

   public void destory() {
      synchronized(this){}

      try {
         this.destoryNative();
         a.remove(this.b);
         this.d = null;
         this.mNativeHandler = 0L;
         this.mNativeCallback = 0L;
      } finally {
         ;
      }

   }

   public int flushEvent(int var1, Map<String, String> var2) {
      return this.mNativeHandler != 0L ? this.flushEventNative(var1, this.a(var2)) : -1;
   }

   public long getEventReporterId() {
      synchronized(this){}
      boolean var5 = false;

      long var1;
      try {
         var5 = true;
         if (this.mNativeHandler != 0L) {
            var1 = this.getIdNative();
            var5 = false;
            return var1;
         }

         var5 = false;
      } finally {
         if (var5) {
            ;
         }
      }

      var1 = -1L;
      return var1;
   }

   public String refreshSessionId() {
      String var1 = com.alivc.conan.a.d();
      this.setSessionId(var1);
      return var1;
   }

   public void resetAcessTokenInfoWithKey(String var1, String var2, String var3, String var4) {
      if (this.mNativeHandler != 0L) {
         this.mAccessKey = var1;
         this.mSecretKey = var2;
         this.mSecurityToken = var3;
         this.mExpireTime = var4;
         this.resetAcessTokenInfoNative();
      }

   }

   public void sendCodecInfoEvent() {
      // $FF: Couldn't be decompiled
   }

   public int sendCyclistEvent() {
      return this.mNativeHandler != 0L ? this.sendEventNative(6002, this.a(com.alivc.conan.event.a.a().b())) : -1;
   }

   public int sendEvent(int var1, Map<String, String> var2) {
      return this.mNativeHandler != 0L ? this.sendEventNative(var1, this.a(var2)) : -1;
   }

   public int sendOnceEvent() {
      if (this.mNativeHandler != 0L) {
         Map var1 = com.alivc.conan.event.a.a().d();
         if (!TextUtils.isEmpty(this.c)) {
            var1.put("bcid", this.c);
         }

         return this.sendEventNative(6001, this.a(var1));
      } else {
         return -1;
      }
   }

   public void setAlivcRole(String var1) {
      if (this.mNativeHandler != 0L && !TextUtils.isEmpty(var1)) {
         this.updatePublicParamNative("role", var1);
      }

   }

   public void setAliyunAppId(String var1) {
      if (this.mNativeHandler != 0L && !TextUtils.isEmpty(var1)) {
         this.updatePublicParamNative("ali_app_id", var1);
      }

   }

   public void setApplicationName(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         com.alivc.conan.event.a.a().b(var1);
      }

   }

   public void setBuildIdCommitIdString(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         this.c = var1;
      }

   }

   public void setEventReportListener(AlivcEventReporterListener var1) {
      this.d = var1;
   }

   public void setSDKEnvironment(AlivcSDKEnvironment var1) {
      if (this.mNativeHandler != 0L && var1 != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append("");
         var2.append(var1.getSDKEnv());
         this.updatePublicParamNative("se", var2.toString());
      }

   }

   public void setSDKVersion(String var1) {
      if (this.mNativeHandler != 0L && !TextUtils.isEmpty(var1)) {
         this.updatePublicParamNative("av", var1);
      }

   }

   public void setSessionId(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         this.updatePublicParamNative("ri", var1);
      }

   }

   public void setSubModuleName(String var1) {
      if (this.mNativeHandler != 0L && !TextUtils.isEmpty(var1)) {
         this.updatePublicParamNative("md", var1);
      }

   }

   public void updateRoomId(String var1) {
      if (this.mNativeHandler != 0L && !TextUtils.isEmpty(var1)) {
         this.updatePublicParamNative("rid", var1);
      }

   }

   public void updateTraceId(String var1) {
      if (this.mNativeHandler != 0L && !TextUtils.isEmpty(var1)) {
         this.updatePublicParamNative("ti", var1);
      }

   }

   public void updateUserId(String var1) {
      if (this.mNativeHandler != 0L && !TextUtils.isEmpty(var1)) {
         this.updatePublicParamNative("uid", var1);
      }

   }

   public void updateVideoType(String var1) {
      if (this.mNativeHandler != 0L && !TextUtils.isEmpty(var1)) {
         this.updatePublicParamNative("vt", var1);
      }

   }

   public void updateVideoUrl(String var1) {
      if (this.mNativeHandler != 0L && !TextUtils.isEmpty(var1)) {
         this.updatePublicParamNative("vu", var1);
      }

   }

   class a {
      final AlivcEventReporter a;
      private String b;
      private String c;
      private String d;
      private String e;
      private String f;
      private String g;
      private String h;
      private String i;
      private String j;
      private String k;
      private String l;
      private String m;
      private String n;
      private String o;
      private String p;
      private String q;

      a(AlivcEventReporter var1) {
         this.a = var1;
         this.p = "true";
      }

      public String a() {
         return this.q;
      }

      public void a(String var1) {
         this.q = var1;
      }

      public String b() {
         return this.p;
      }

      public void b(String var1) {
         this.p = var1;
      }

      public String c() {
         return this.b;
      }

      public void c(String var1) {
         this.b = var1;
      }

      public String d() {
         return this.c;
      }

      public void d(String var1) {
         this.c = var1;
      }

      public String e() {
         return this.d;
      }

      public void e(String var1) {
         this.d = var1;
      }

      public String f() {
         return this.e;
      }

      public void f(String var1) {
         this.e = var1;
      }

      public String g() {
         return this.f;
      }

      public void g(String var1) {
         this.f = var1;
      }

      public String h() {
         return this.g;
      }

      public void h(String var1) {
         this.g = var1;
      }

      public String i() {
         return this.h;
      }

      public void i(String var1) {
         this.h = var1;
      }

      public String j() {
         return this.i;
      }

      public void j(String var1) {
         this.i = var1;
      }

      public String k() {
         return this.j;
      }

      public void k(String var1) {
         this.j = var1;
      }

      public String l() {
         return this.k;
      }

      public void l(String var1) {
         this.k = var1;
      }

      public String m() {
         return this.l;
      }

      public void m(String var1) {
         this.l = var1;
      }

      public String n() {
         return this.m;
      }

      public void n(String var1) {
         this.m = var1;
      }

      public String o() {
         return this.n;
      }

      public void o(String var1) {
         this.n = var1;
      }

      public String p() {
         return this.o;
      }

      public void p(String var1) {
         this.o = var1;
      }
   }
}
