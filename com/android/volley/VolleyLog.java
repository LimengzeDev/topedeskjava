package com.android.volley;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

public class VolleyLog {
   private static final String CLASS_NAME = VolleyLog.class.getName();
   public static boolean DEBUG = Log.isLoggable("Volley", 2);
   public static String TAG;

   private static String buildMessage(String var0, Object... var1) {
      if (var1 != null) {
         var0 = String.format(Locale.US, var0, var1);
      }

      StackTraceElement[] var5 = (new Throwable()).fillInStackTrace().getStackTrace();
      int var2 = 2;

      String var6;
      while(true) {
         if (var2 >= var5.length) {
            var6 = "<unknown>";
            break;
         }

         if (!var5[var2].getClassName().equals(CLASS_NAME)) {
            String var3 = var5[var2].getClassName();
            var3 = var3.substring(var3.lastIndexOf(46) + 1);
            String var4 = var3.substring(var3.lastIndexOf(36) + 1);
            StringBuilder var7 = new StringBuilder();
            var7.append(var4);
            var7.append(".");
            var7.append(var5[var2].getMethodName());
            var6 = var7.toString();
            break;
         }

         ++var2;
      }

      return String.format(Locale.US, "[%d] %s: %s", Thread.currentThread().getId(), var6, var0);
   }

   public static void d(String var0, Object... var1) {
      Log.d(TAG, buildMessage(var0, var1));
   }

   public static void e(String var0, Object... var1) {
      Log.e(TAG, buildMessage(var0, var1));
   }

   public static void e(Throwable var0, String var1, Object... var2) {
      Log.e(TAG, buildMessage(var1, var2), var0);
   }

   public static void setTag(String var0) {
      d("Changing log tag to %s", var0);
      TAG = var0;
      DEBUG = Log.isLoggable(var0, 2);
   }

   public static void v(String var0, Object... var1) {
      if (DEBUG) {
         Log.v(TAG, buildMessage(var0, var1));
      }

   }

   public static void wtf(String var0, Object... var1) {
      Log.wtf(TAG, buildMessage(var0, var1));
   }

   public static void wtf(Throwable var0, String var1, Object... var2) {
      Log.wtf(TAG, buildMessage(var1, var2), var0);
   }

   static class MarkerLog {
      public static final boolean ENABLED;
      private static final long MIN_DURATION_FOR_LOGGING_MS = 0L;
      private boolean mFinished = false;
      private final List<Marker> mMarkers = new ArrayList();

      static {
         ENABLED = VolleyLog.DEBUG;
      }

      private long getTotalDuration() {
         if (this.mMarkers.size() == 0) {
            return 0L;
         } else {
            long var1 = ((Marker)this.mMarkers.get(0)).time;
            List var3 = this.mMarkers;
            return ((Marker)var3.get(var3.size() - 1)).time - var1;
         }
      }

      public void add(String var1, long var2) {
         synchronized(this){}

         try {
            if (this.mFinished) {
               IllegalStateException var8 = new IllegalStateException("Marker added to finished log");
               throw var8;
            }

            List var5 = this.mMarkers;
            Marker var4 = new Marker(var1, var2, SystemClock.elapsedRealtime());
            var5.add(var4);
         } finally {
            ;
         }

      }

      protected void finalize() throws Throwable {
         if (!this.mFinished) {
            this.finish("Request on the loose");
            VolleyLog.e("Marker log finalized without finish() - uncaught exit point for request");
         }

      }

      public void finish(String var1) {
         synchronized(this){}

         Throwable var10000;
         label156: {
            boolean var10001;
            long var4;
            try {
               this.mFinished = true;
               var4 = this.getTotalDuration();
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               break label156;
            }

            if (var4 <= 0L) {
               return;
            }

            long var2;
            Iterator var19;
            try {
               var2 = ((Marker)this.mMarkers.get(0)).time;
               VolleyLog.d("(%-4d ms) %s", var4, var1);
               var19 = this.mMarkers.iterator();
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break label156;
            }

            while(true) {
               label142: {
                  try {
                     if (var19.hasNext()) {
                        Marker var6 = (Marker)var19.next();
                        var4 = var6.time;
                        VolleyLog.d("(+%-4d) [%2d] %s", var4 - var2, var6.thread, var6.name);
                        break label142;
                     }
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break;
                  }

                  return;
               }

               var2 = var4;
            }
         }

         Throwable var20 = var10000;
         throw var20;
      }

      private static class Marker {
         public final String name;
         public final long thread;
         public final long time;

         public Marker(String var1, long var2, long var4) {
            this.name = var1;
            this.thread = var2;
            this.time = var4;
         }
      }
   }
}
