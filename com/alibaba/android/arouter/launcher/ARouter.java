package com.alibaba.android.arouter.launcher;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.alibaba.android.arouter.exception.InitException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.template.ILogger;
import java.util.concurrent.ThreadPoolExecutor;

public final class ARouter {
   public static final String AUTO_INJECT = "wmHzgD4lOj5o4241";
   public static final String RAW_URI = "NTeRQWvye18AkPd6G";
   private static volatile boolean hasInit;
   private static volatile ARouter instance;
   public static ILogger logger;

   private ARouter() {
   }

   @Deprecated
   public static void attachBaseContext() {
      _ARouter.attachBaseContext();
   }

   @Deprecated
   public static boolean canAutoInject() {
      return _ARouter.canAutoInject();
   }

   public static boolean debuggable() {
      return _ARouter.debuggable();
   }

   @Deprecated
   public static void enableAutoInject() {
      Class var1 = ARouter.class;
      synchronized(var1){}

      try {
         _ARouter.enableAutoInject();
      } finally {
         ;
      }

   }

   public static ARouter getInstance() {
      if (!hasInit) {
         throw new InitException("ARouter::Init::Invoke init(context) first!");
      } else if (instance == null) {
         Class var0 = ARouter.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label162: {
            try {
               if (instance == null) {
                  ARouter var1 = new ARouter();
                  instance = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label162;
            }

            label159:
            try {
               return instance;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label159;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return instance;
      }
   }

   public static void init(Application var0) {
      if (!hasInit) {
         logger = _ARouter.logger;
         _ARouter.logger.info("ARouter::", "ARouter init start.");
         hasInit = _ARouter.init(var0);
         if (hasInit) {
            _ARouter.afterInit();
         }

         _ARouter.logger.info("ARouter::", "ARouter init over.");
      }

   }

   public static boolean isMonitorMode() {
      return _ARouter.isMonitorMode();
   }

   public static void monitorMode() {
      Class var0 = ARouter.class;
      synchronized(var0){}

      try {
         _ARouter.monitorMode();
      } finally {
         ;
      }

   }

   public static void openDebug() {
      Class var1 = ARouter.class;
      synchronized(var1){}

      try {
         _ARouter.openDebug();
      } finally {
         ;
      }

   }

   public static void openLog() {
      Class var0 = ARouter.class;
      synchronized(var0){}

      try {
         _ARouter.openLog();
      } finally {
         ;
      }

   }

   public static void printStackTrace() {
      Class var0 = ARouter.class;
      synchronized(var0){}

      try {
         _ARouter.printStackTrace();
      } finally {
         ;
      }

   }

   public static void setExecutor(ThreadPoolExecutor var0) {
      Class var1 = ARouter.class;
      synchronized(var1){}

      try {
         _ARouter.setExecutor(var0);
      } finally {
         ;
      }

   }

   public static void setLogger(ILogger var0) {
      _ARouter.setLogger(var0);
   }

   public Postcard build(Uri var1) {
      return _ARouter.getInstance().build(var1);
   }

   public Postcard build(String var1) {
      return _ARouter.getInstance().build(var1);
   }

   @Deprecated
   public Postcard build(String var1, String var2) {
      return _ARouter.getInstance().build(var1, var2);
   }

   public void destroy() {
      synchronized(this){}

      try {
         _ARouter.destroy();
         hasInit = false;
      } finally {
         ;
      }

   }

   public void inject(Object var1) {
      _ARouter.inject(var1);
   }

   public Object navigation(Context var1, Postcard var2, int var3, NavigationCallback var4) {
      return _ARouter.getInstance().navigation(var1, var2, var3, var4);
   }

   public <T> T navigation(Class<? extends T> var1) {
      return _ARouter.getInstance().navigation(var1);
   }
}
