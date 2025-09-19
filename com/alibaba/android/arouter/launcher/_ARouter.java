package com.alibaba.android.arouter.launcher;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import com.alibaba.android.arouter.core.InstrumentationHook;
import com.alibaba.android.arouter.core.LogisticsCenter;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.exception.InitException;
import com.alibaba.android.arouter.exception.NoRouteFoundException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.service.DegradeService;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.service.PathReplaceService;
import com.alibaba.android.arouter.facade.service.PretreatmentService;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.alibaba.android.arouter.thread.DefaultPoolExecutor;
import com.alibaba.android.arouter.utils.DefaultLogger;
import com.alibaba.android.arouter.utils.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ThreadPoolExecutor;

final class _ARouter {
   private static volatile boolean autoInject = false;
   private static volatile boolean debuggable = false;
   private static volatile ThreadPoolExecutor executor = DefaultPoolExecutor.getInstance();
   private static volatile boolean hasInit = false;
   private static volatile _ARouter instance = null;
   private static InterceptorService interceptorService;
   static ILogger logger = new DefaultLogger("ARouter::");
   private static Context mContext;
   private static Handler mHandler;
   private static volatile boolean monitorMode = false;

   private _ARouter() {
   }

   private Object _navigation(Context var1, Postcard var2, int var3, NavigationCallback var4) {
      Context var6 = var1;
      if (var1 == null) {
         var6 = mContext;
      }

      int var5 = null.$SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType[var2.getType().ordinal()];
      if (var5 != 1) {
         if (var5 == 2) {
            return var2.getProvider();
         } else {
            if (var5 == 3 || var5 == 4 || var5 == 5) {
               Class var10 = var2.getDestination();

               try {
                  Object var11 = var10.getConstructor().newInstance();
                  if (var11 instanceof Fragment) {
                     ((Fragment)var11).setArguments(var2.getExtras());
                  } else if (var11 instanceof androidx.fragment.app.Fragment) {
                     ((androidx.fragment.app.Fragment)var11).setArguments(var2.getExtras());
                  }

                  return var11;
               } catch (Exception var8) {
                  ILogger var12 = logger;
                  StringBuilder var13 = new StringBuilder();
                  var13.append("Fetch fragment instance error, ");
                  var13.append(TextUtils.formatStackTrace(var8.getStackTrace()));
                  var12.error("ARouter::", var13.toString());
               }
            }

            return null;
         }
      } else {
         Intent var9 = new Intent(var6, var2.getDestination());
         var9.putExtras(var2.getExtras());
         var5 = var2.getFlags();
         if (-1 != var5) {
            var9.setFlags(var5);
         } else if (!(var6 instanceof Activity)) {
            var9.setFlags(268435456);
         }

         String var7 = var2.getAction();
         if (!TextUtils.isEmpty(var7)) {
            var9.setAction(var7);
         }

         this.runInMainThread(new Runnable(this, var3, var6, var9, var2, var4) {
            final _ARouter this$0;
            final NavigationCallback val$callback;
            final Context val$currentContext;
            final Intent val$intent;
            final Postcard val$postcard;
            final int val$requestCode;

            {
               this.this$0 = var1;
               this.val$requestCode = var2;
               this.val$currentContext = var3;
               this.val$intent = var4;
               this.val$postcard = var5;
               this.val$callback = var6;
            }

            public void run() {
               this.this$0.startActivity(this.val$requestCode, this.val$currentContext, this.val$intent, this.val$postcard, this.val$callback);
            }
         });
         return null;
      }
   }

   static void afterInit() {
      interceptorService = (InterceptorService)ARouter.getInstance().build("/arouter/service/interceptor").navigation();
   }

   @Deprecated
   static void attachBaseContext() {
      Log.i("ARouter::", "ARouter start attachBaseContext");

      try {
         Class var1 = Class.forName("android.app.ActivityThread");
         Method var4 = var1.getDeclaredMethod("currentActivityThread");
         var4.setAccessible(true);
         Object var5 = var4.invoke((Object)null);
         Field var2 = var1.getDeclaredField("mInstrumentation");
         var2.setAccessible(true);
         InstrumentationHook var6 = new InstrumentationHook();
         var2.set(var5, var6);
         Log.i("ARouter::", "ARouter hook instrumentation success!");
      } catch (Exception var3) {
         StringBuilder var0 = new StringBuilder();
         var0.append("ARouter hook instrumentation failed! [");
         var0.append(var3.getMessage());
         var0.append("]");
         Log.e("ARouter::", var0.toString());
      }

   }

   @Deprecated
   static boolean canAutoInject() {
      return autoInject;
   }

   static boolean debuggable() {
      return debuggable;
   }

   static void destroy() {
      Class var0 = _ARouter.class;
      synchronized(var0){}

      try {
         if (debuggable()) {
            hasInit = false;
            LogisticsCenter.suspend();
            logger.info("ARouter::", "ARouter destroy success!");
         } else {
            logger.error("ARouter::", "Destroy can be used in debug mode only!");
         }
      } finally {
         ;
      }

   }

   @Deprecated
   static void enableAutoInject() {
      Class var0 = _ARouter.class;
      synchronized(var0){}

      try {
         autoInject = true;
      } finally {
         ;
      }

   }

   private String extractGroup(String var1) {
      if (!TextUtils.isEmpty(var1) && var1.startsWith("/")) {
         try {
            var1 = var1.substring(1, var1.indexOf("/", 1));
            if (!TextUtils.isEmpty(var1)) {
               return var1;
            } else {
               HandlerException var5 = new HandlerException("ARouter::Extract the default group failed! There's nothing between 2 '/'!");
               throw var5;
            }
         } catch (Exception var4) {
            ILogger var3 = logger;
            StringBuilder var2 = new StringBuilder();
            var2.append("Failed to extract default group! ");
            var2.append(var4.getMessage());
            var3.warning("ARouter::", var2.toString());
            return null;
         }
      } else {
         throw new HandlerException("ARouter::Extract the default group failed, the path must be start with '/' and contain more than 2 '/'!");
      }
   }

   protected static _ARouter getInstance() {
      if (!hasInit) {
         throw new InitException("ARouterCore::Init::Invoke init(context) first!");
      } else if (instance == null) {
         Class var0 = _ARouter.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label162: {
            try {
               if (instance == null) {
                  _ARouter var1 = new _ARouter();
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

   protected static boolean init(Application var0) {
      Class var1 = _ARouter.class;
      synchronized(var1){}

      try {
         mContext = var0;
         LogisticsCenter.init(var0, executor);
         logger.info("ARouter::", "ARouter init success!");
         hasInit = true;
         Handler var4 = new Handler(Looper.getMainLooper());
         mHandler = var4;
      } finally {
         ;
      }

      return true;
   }

   static void inject(Object var0) {
      AutowiredService var1 = (AutowiredService)ARouter.getInstance().build("/arouter/service/autowired").navigation();
      if (var1 != null) {
         var1.autowire(var0);
      }

   }

   static boolean isMonitorMode() {
      return monitorMode;
   }

   static void monitorMode() {
      Class var0 = _ARouter.class;
      synchronized(var0){}

      try {
         monitorMode = true;
         logger.info("ARouter::", "ARouter monitorMode on");
      } finally {
         ;
      }

   }

   static void openDebug() {
      Class var1 = _ARouter.class;
      synchronized(var1){}

      try {
         debuggable = true;
         logger.info("ARouter::", "ARouter openDebug");
      } finally {
         ;
      }

   }

   static void openLog() {
      Class var1 = _ARouter.class;
      synchronized(var1){}

      try {
         logger.showLog(true);
         logger.info("ARouter::", "ARouter openLog");
      } finally {
         ;
      }

   }

   static void printStackTrace() {
      Class var0 = _ARouter.class;
      synchronized(var0){}

      try {
         logger.showStackTrace(true);
         logger.info("ARouter::", "ARouter printStackTrace");
      } finally {
         ;
      }

   }

   private void runInMainThread(Runnable var1) {
      if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
         mHandler.post(var1);
      } else {
         var1.run();
      }

   }

   static void setExecutor(ThreadPoolExecutor var0) {
      Class var1 = _ARouter.class;
      synchronized(var1){}

      try {
         executor = var0;
      } finally {
         ;
      }

   }

   static void setLogger(ILogger var0) {
      if (var0 != null) {
         logger = var0;
      }

   }

   private void startActivity(int var1, Context var2, Intent var3, Postcard var4, NavigationCallback var5) {
      if (var1 >= 0) {
         if (var2 instanceof Activity) {
            ActivityCompat.startActivityForResult((Activity)var2, var3, var1, var4.getOptionsBundle());
         } else {
            logger.warning("ARouter::", "Must use [navigation(activity, ...)] to support [startActivityForResult]");
         }
      } else {
         ActivityCompat.startActivity(var2, var3, var4.getOptionsBundle());
      }

      if (-1 != var4.getEnterAnim() && -1 != var4.getExitAnim() && var2 instanceof Activity) {
         ((Activity)var2).overridePendingTransition(var4.getEnterAnim(), var4.getExitAnim());
      }

      if (var5 != null) {
         var5.onArrival(var4);
      }

   }

   protected Postcard build(Uri var1) {
      if (var1 != null && !TextUtils.isEmpty(var1.toString())) {
         PathReplaceService var3 = (PathReplaceService)ARouter.getInstance().navigation(PathReplaceService.class);
         Uri var2 = var1;
         if (var3 != null) {
            var2 = var3.forUri(var1);
         }

         return new Postcard(var2.getPath(), this.extractGroup(var2.getPath()), var2, (Bundle)null);
      } else {
         throw new HandlerException("ARouter::Parameter invalid!");
      }
   }

   protected Postcard build(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         PathReplaceService var3 = (PathReplaceService)ARouter.getInstance().navigation(PathReplaceService.class);
         String var2 = var1;
         if (var3 != null) {
            var2 = var3.forString(var1);
         }

         return this.build(var2, this.extractGroup(var2));
      } else {
         throw new HandlerException("ARouter::Parameter is invalid!");
      }
   }

   protected Postcard build(String var1, String var2) {
      if (!TextUtils.isEmpty(var1) && !TextUtils.isEmpty(var2)) {
         PathReplaceService var4 = (PathReplaceService)ARouter.getInstance().navigation(PathReplaceService.class);
         String var3 = var1;
         if (var4 != null) {
            var3 = var4.forString(var1);
         }

         return new Postcard(var3, var2);
      } else {
         throw new HandlerException("ARouter::Parameter is invalid!");
      }
   }

   protected Object navigation(Context var1, Postcard var2, int var3, NavigationCallback var4) {
      PretreatmentService var5 = (PretreatmentService)ARouter.getInstance().navigation(PretreatmentService.class);
      if (var5 != null && !var5.onPretreatment(var1, var2)) {
         return null;
      } else {
         try {
            LogisticsCenter.completion(var2);
         } catch (NoRouteFoundException var6) {
            logger.warning("ARouter::", var6.getMessage());
            if (debuggable()) {
               this.runInMainThread(new Runnable(this, var2) {
                  final _ARouter this$0;
                  final Postcard val$postcard;

                  {
                     this.this$0 = var1;
                     this.val$postcard = var2;
                  }

                  public void run() {
                     Context var2 = _ARouter.mContext;
                     StringBuilder var1 = new StringBuilder();
                     var1.append("There's no route matched!\n Path = [");
                     var1.append(this.val$postcard.getPath());
                     var1.append("]\n Group = [");
                     var1.append(this.val$postcard.getGroup());
                     var1.append("]");
                     Toast.makeText(var2, var1.toString(), 1).show();
                  }
               });
            }

            if (var4 != null) {
               var4.onLost(var2);
            } else {
               DegradeService var7 = (DegradeService)ARouter.getInstance().navigation(DegradeService.class);
               if (var7 != null) {
                  var7.onLost(var1, var2);
               }
            }

            return null;
         }

         if (var4 != null) {
            var4.onFound(var2);
         }

         if (!var2.isGreenChannel()) {
            interceptorService.doInterceptions(var2, new InterceptorCallback(this, var1, var3, var4, var2) {
               final _ARouter this$0;
               final NavigationCallback val$callback;
               final Context val$context;
               final Postcard val$postcard;
               final int val$requestCode;

               {
                  this.this$0 = var1;
                  this.val$context = var2;
                  this.val$requestCode = var3;
                  this.val$callback = var4;
                  this.val$postcard = var5;
               }

               public void onContinue(Postcard var1) {
                  this.this$0._navigation(this.val$context, var1, this.val$requestCode, this.val$callback);
               }

               public void onInterrupt(Throwable var1) {
                  NavigationCallback var2 = this.val$callback;
                  if (var2 != null) {
                     var2.onInterrupt(this.val$postcard);
                  }

                  ILogger var3 = _ARouter.logger;
                  StringBuilder var4 = new StringBuilder();
                  var4.append("Navigation failed, termination by interceptor : ");
                  var4.append(var1.getMessage());
                  var3.info("ARouter::", var4.toString());
               }
            });
            return null;
         } else {
            return this._navigation(var1, var2, var3, var4);
         }
      }
   }

   protected <T> T navigation(Class<? extends T> var1) {
      NoRouteFoundException var10000;
      label31: {
         boolean var10001;
         Postcard var3;
         try {
            var3 = LogisticsCenter.buildProvider(var1.getName());
         } catch (NoRouteFoundException var6) {
            var10000 = var6;
            var10001 = false;
            break label31;
         }

         Postcard var2 = var3;
         if (var3 == null) {
            try {
               var2 = LogisticsCenter.buildProvider(var1.getSimpleName());
            } catch (NoRouteFoundException var5) {
               var10000 = var5;
               var10001 = false;
               break label31;
            }
         }

         if (var2 == null) {
            return null;
         }

         try {
            LogisticsCenter.completion(var2);
            IProvider var8 = var2.getProvider();
            return var8;
         } catch (NoRouteFoundException var4) {
            var10000 = var4;
            var10001 = false;
         }
      }

      NoRouteFoundException var7 = var10000;
      logger.warning("ARouter::", var7.getMessage());
      return null;
   }
}
