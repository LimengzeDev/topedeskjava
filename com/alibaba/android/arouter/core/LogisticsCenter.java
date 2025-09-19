package com.alibaba.android.arouter.core;

import android.content.Context;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.enums.TypeKind;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IInterceptorGroup;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.alibaba.android.arouter.launcher.ARouter;
import com.alibaba.android.arouter.utils.TextUtils;
import java.util.concurrent.ThreadPoolExecutor;

public class LogisticsCenter {
   static ThreadPoolExecutor executor;
   private static Context mContext;
   private static boolean registerByPlugin;

   public static Postcard buildProvider(String var0) {
      RouteMeta var1 = (RouteMeta)Warehouse.providersIndex.get(var0);
      return var1 == null ? null : new Postcard(var1.getPath(), var1.getGroup());
   }

   public static void completion(Postcard param0) {
      // $FF: Couldn't be decompiled
   }

   public static void init(Context param0, ThreadPoolExecutor param1) throws HandlerException {
      // $FF: Couldn't be decompiled
   }

   private static void loadRouterMap() {
      registerByPlugin = false;
   }

   private static void markRegisteredByPlugin() {
      if (!registerByPlugin) {
         registerByPlugin = true;
      }

   }

   private static void register(String var0) {
      if (!TextUtils.isEmpty(var0)) {
         try {
            Object var4 = Class.forName(var0).getConstructor().newInstance();
            if (var4 instanceof IRouteRoot) {
               registerRouteRoot((IRouteRoot)var4);
            } else if (var4 instanceof IProviderGroup) {
               registerProvider((IProviderGroup)var4);
            } else if (var4 instanceof IInterceptorGroup) {
               registerInterceptor((IInterceptorGroup)var4);
            } else {
               ILogger var6 = ARouter.logger;
               StringBuilder var5 = new StringBuilder();
               var5.append("register failed, class name: ");
               var5.append(var0);
               var5.append(" should implements one of IRouteRoot/IProviderGroup/IInterceptorGroup.");
               var6.info("ARouter::", var5.toString());
            }
         } catch (Exception var3) {
            ILogger var1 = ARouter.logger;
            StringBuilder var2 = new StringBuilder();
            var2.append("register class error:");
            var2.append(var0);
            var1.error("ARouter::", var2.toString());
         }
      }

   }

   private static void registerInterceptor(IInterceptorGroup var0) {
      markRegisteredByPlugin();
      if (var0 != null) {
         var0.loadInto(Warehouse.interceptorsIndex);
      }

   }

   private static void registerProvider(IProviderGroup var0) {
      markRegisteredByPlugin();
      if (var0 != null) {
         var0.loadInto(Warehouse.providersIndex);
      }

   }

   private static void registerRouteRoot(IRouteRoot var0) {
      markRegisteredByPlugin();
      if (var0 != null) {
         var0.loadInto(Warehouse.groupsIndex);
      }

   }

   private static void setValue(Postcard var0, Integer var1, String var2, String var3) {
      if (!TextUtils.isEmpty(var2) && !TextUtils.isEmpty(var3)) {
         Throwable var10000;
         boolean var10001;
         if (var1 != null) {
            label1313: {
               try {
                  if (var1 == TypeKind.BOOLEAN.ordinal()) {
                     var0.withBoolean(var2, Boolean.parseBoolean(var3));
                     return;
                  }
               } catch (Throwable var154) {
                  var10000 = var154;
                  var10001 = false;
                  break label1313;
               }

               try {
                  if (var1 == TypeKind.BYTE.ordinal()) {
                     var0.withByte(var2, Byte.valueOf(var3));
                     return;
                  }
               } catch (Throwable var159) {
                  var10000 = var159;
                  var10001 = false;
                  break label1313;
               }

               try {
                  if (var1 == TypeKind.SHORT.ordinal()) {
                     var0.withShort(var2, Short.valueOf(var3));
                     return;
                  }
               } catch (Throwable var153) {
                  var10000 = var153;
                  var10001 = false;
                  break label1313;
               }

               try {
                  if (var1 == TypeKind.INT.ordinal()) {
                     var0.withInt(var2, Integer.valueOf(var3));
                     return;
                  }
               } catch (Throwable var158) {
                  var10000 = var158;
                  var10001 = false;
                  break label1313;
               }

               try {
                  if (var1 == TypeKind.LONG.ordinal()) {
                     var0.withLong(var2, Long.valueOf(var3));
                     return;
                  }
               } catch (Throwable var152) {
                  var10000 = var152;
                  var10001 = false;
                  break label1313;
               }

               try {
                  if (var1 == TypeKind.FLOAT.ordinal()) {
                     var0.withFloat(var2, Float.valueOf(var3));
                     return;
                  }
               } catch (Throwable var157) {
                  var10000 = var157;
                  var10001 = false;
                  break label1313;
               }

               try {
                  if (var1 == TypeKind.DOUBLE.ordinal()) {
                     var0.withDouble(var2, Double.valueOf(var3));
                     return;
                  }
               } catch (Throwable var151) {
                  var10000 = var151;
                  var10001 = false;
                  break label1313;
               }

               try {
                  if (var1 == TypeKind.STRING.ordinal()) {
                     var0.withString(var2, var3);
                     return;
                  }
               } catch (Throwable var156) {
                  var10000 = var156;
                  var10001 = false;
                  break label1313;
               }

               try {
                  if (var1 == TypeKind.PARCELABLE.ordinal()) {
                     return;
                  }
               } catch (Throwable var150) {
                  var10000 = var150;
                  var10001 = false;
                  break label1313;
               }

               try {
                  if (var1 == TypeKind.OBJECT.ordinal()) {
                     var0.withString(var2, var3);
                     return;
                  }
               } catch (Throwable var155) {
                  var10000 = var155;
                  var10001 = false;
                  break label1313;
               }

               label1263:
               try {
                  var0.withString(var2, var3);
                  return;
               } catch (Throwable var148) {
                  var10000 = var148;
                  var10001 = false;
                  break label1263;
               }
            }
         } else {
            label1265:
            try {
               var0.withString(var2, var3);
               return;
            } catch (Throwable var149) {
               var10000 = var149;
               var10001 = false;
               break label1265;
            }
         }

         Throwable var160 = var10000;
         ILogger var161 = ARouter.logger;
         StringBuilder var162 = new StringBuilder();
         var162.append("LogisticsCenter setValue failed! ");
         var162.append(var160.getMessage());
         var161.warning("ARouter::", var162.toString());
      }

   }

   public static void suspend() {
      Warehouse.clear();
   }
}
