package com.sensorsdata.analytics.android.sdk.util;

import android.content.Context;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.CountDownLatch;

public class OaidHelper {
   private static final String TAG = "SA.DeviceUtils";
   private static Class<?> jLibrary;
   private static CountDownLatch mCountDownLatch;
   private static Class<?> mIdSupplier;
   private static Class<?> mIdentifyListener;
   private static Class<?> mMidSDKHelper;
   private static String mOAID;

   public static String getOAID(Context param0) {
      // $FF: Couldn't be decompiled
   }

   private static void getOAIDReflect(Context var0, int var1) {
      if (var1 != 0) {
         int var3 = var1;

         Exception var10000;
         label160: {
            Class var5;
            boolean var10001;
            try {
               var5 = jLibrary;
            } catch (Exception var23) {
               var10000 = var23;
               var10001 = false;
               break label160;
            }

            if (var5 != null) {
               var3 = var1;

               try {
                  var5.getDeclaredMethod("InitEntry", Context.class).invoke((Object)null, var0);
               } catch (Exception var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label160;
               }
            }

            var3 = var1;

            IdentifyListenerHandler var24;
            try {
               var24 = new IdentifyListenerHandler;
            } catch (Exception var21) {
               var10000 = var21;
               var10001 = false;
               break label160;
            }

            var3 = var1;

            try {
               var24.<init>();
            } catch (Exception var20) {
               var10000 = var20;
               var10001 = false;
               break label160;
            }

            var3 = var1;

            int var4;
            try {
               var4 = (Integer)mMidSDKHelper.getDeclaredMethod("InitSdk", Context.class, Boolean.TYPE, mIdentifyListener).invoke((Object)null, var0, true, Proxy.newProxyInstance(var0.getClassLoader(), new Class[]{mIdentifyListener}, var24));
            } catch (Exception var19) {
               var10000 = var19;
               var10001 = false;
               break label160;
            }

            var3 = var1;

            StringBuilder var25;
            try {
               var25 = new StringBuilder;
            } catch (Exception var18) {
               var10000 = var18;
               var10001 = false;
               break label160;
            }

            var3 = var1;

            try {
               var25.<init>();
            } catch (Exception var17) {
               var10000 = var17;
               var10001 = false;
               break label160;
            }

            var3 = var1;

            try {
               var25.append("MdidSdkHelper ErrorCode : ");
            } catch (Exception var16) {
               var10000 = var16;
               var10001 = false;
               break label160;
            }

            var3 = var1;

            try {
               var25.append(var4);
            } catch (Exception var15) {
               var10000 = var15;
               var10001 = false;
               break label160;
            }

            var3 = var1;

            try {
               SALog.d("SA.DeviceUtils", var25.toString());
            } catch (Exception var14) {
               var10000 = var14;
               var10001 = false;
               break label160;
            }

            int var2 = var1;
            if (var4 != 1008614) {
               --var1;
               var3 = var1;

               try {
                  getOAIDReflect(var0, var1);
               } catch (Exception var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label160;
               }

               var2 = var1;
               if (var1 == 0) {
                  var3 = var1;

                  try {
                     mCountDownLatch.countDown();
                  } catch (Exception var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label160;
                  }

                  var2 = var1;
               }
            }

            var3 = var2;

            Thread var26;
            try {
               var26 = new Thread;
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label160;
            }

            var3 = var2;

            Runnable var6;
            try {
               var6 = new Runnable() {
                  public void run() {
                     try {
                        Thread.sleep(2000L);
                     } catch (InterruptedException var2) {
                     }

                     OaidHelper.mCountDownLatch.countDown();
                  }
               };
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label160;
            }

            var3 = var2;

            try {
               var6.<init>();
            } catch (Exception var9) {
               var10000 = var9;
               var10001 = false;
               break label160;
            }

            var3 = var2;

            try {
               var26.<init>(var6);
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label160;
            }

            var3 = var2;

            try {
               var26.start();
               return;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         Exception var27 = var10000;
         SALog.printStackTrace(var27);
         var1 = var3 - 1;
         getOAIDReflect(var0, var1);
         if (var1 == 0) {
            mCountDownLatch.countDown();
         }

      }
   }

   private static void initInvokeListener() {
      try {
         mMidSDKHelper = Class.forName("com.bun.miitmdid.core.MdidSdkHelper");
      } catch (ClassNotFoundException var4) {
         SALog.printStackTrace(var4);
         return;
      }

      try {
         mIdentifyListener = Class.forName("com.bun.miitmdid.interfaces.IIdentifierListener");
         mIdSupplier = Class.forName("com.bun.miitmdid.interfaces.IdSupplier");
      } catch (Exception var3) {
         try {
            mIdentifyListener = Class.forName("com.bun.supplier.IIdentifierListener");
            mIdSupplier = Class.forName("com.bun.supplier.IdSupplier");
            jLibrary = Class.forName("com.bun.miitmdid.core.JLibrary");
         } catch (Exception var2) {
            try {
               mIdentifyListener = Class.forName("com.bun.miitmdid.core.IIdentifierListener");
               mIdSupplier = Class.forName("com.bun.miitmdid.supplier.IdSupplier");
               jLibrary = Class.forName("com.bun.miitmdid.core.JLibrary");
            } catch (Exception var1) {
            }

         }
      }
   }

   static class IdentifyListenerHandler implements InvocationHandler {
      public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
         try {
            if ("OnSupport".equals(var2.getName())) {
               if ((Boolean)var3[0]) {
                  OaidHelper.mOAID = (String)OaidHelper.mIdSupplier.getDeclaredMethod("getOAID").invoke(var3[1]);
                  StringBuilder var5 = new StringBuilder();
                  var5.append("oaid:");
                  var5.append(OaidHelper.mOAID);
                  SALog.d("SA.DeviceUtils", var5.toString());
               }

               OaidHelper.mCountDownLatch.countDown();
            }
         } catch (Exception var4) {
            OaidHelper.mCountDownLatch.countDown();
         }

         return null;
      }
   }
}
