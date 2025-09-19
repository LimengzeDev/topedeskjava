package com.sensorsdata.analytics.android.sdk;

import android.util.Log;

public class SALog {
   private static final int CHUNK_SIZE = 4000;
   private static boolean debug;
   private static boolean enableLog;

   public static void d(String var0, String var1) {
      if (debug) {
         info(var0, var1, (Throwable)null);
      }

   }

   public static void d(String var0, String var1, Throwable var2) {
      if (debug) {
         info(var0, var1, var2);
      }

   }

   public static void i(String var0, String var1) {
      if (enableLog) {
         info(var0, var1, (Throwable)null);
      }

   }

   public static void i(String var0, String var1, Throwable var2) {
      if (enableLog) {
         info(var0, var1, var2);
      }

   }

   public static void i(String var0, Throwable var1) {
      if (enableLog) {
         info(var0, "", var1);
      }

   }

   public static void info(String var0, String var1, Throwable var2) {
      Exception var10000;
      boolean var10001;
      if (var1 != null) {
         label60: {
            int var5;
            byte[] var7;
            try {
               var7 = var1.getBytes();
               var5 = var7.length;
            } catch (Exception var12) {
               var10000 = var12;
               var10001 = false;
               break label60;
            }

            if (var5 <= 4000) {
               try {
                  Log.i(var0, var1, var2);
                  return;
               } catch (Exception var8) {
                  var10000 = var8;
                  var10001 = false;
               }
            } else {
               label66: {
                  int var3 = 0;

                  while(var3 < var5 - 4000) {
                     int var4;
                     try {
                        var4 = lastIndexOfLF(var7, var3);
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label66;
                     }

                     int var6 = var4 - var3;

                     try {
                        var1 = new String(var7, var3, var6);
                        Log.i(var0, var1, (Throwable)null);
                     } catch (Exception var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label66;
                     }

                     var3 = var4;
                     if (var6 < 4000) {
                        var3 = var4 + 1;
                     }
                  }

                  if (var5 <= var3) {
                     return;
                  }

                  try {
                     var1 = new String(var7, var3, var5 - var3);
                     Log.i(var0, var1, var2);
                     return;
                  } catch (Exception var9) {
                     var10000 = var9;
                     var10001 = false;
                  }
               }
            }
         }
      } else {
         try {
            Log.i(var0, (String)null, var2);
            return;
         } catch (Exception var13) {
            var10000 = var13;
            var10001 = false;
         }
      }

      Exception var14 = var10000;
      printStackTrace(var14);
   }

   static boolean isLogEnabled() {
      return enableLog;
   }

   private static int lastIndexOfLF(byte[] var0, int var1) {
      int var2 = Math.min(var1 + 4000, var0.length - 1);

      for(var1 = var2; var1 > var2 - 4000; --var1) {
         if (var0[var1] == 10) {
            return var1;
         }
      }

      return var2;
   }

   public static void printStackTrace(Exception var0) {
      if (enableLog && var0 != null) {
         var0.printStackTrace();
      }

   }

   static void setDebug(boolean var0) {
      debug = var0;
   }

   static void setEnableLog(boolean var0) {
      enableLog = var0;
   }
}
