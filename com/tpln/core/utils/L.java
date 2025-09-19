package com.tpln.core.utils;

import android.util.Log;
import com.orhanobut.logger.AndroidLogAdapter;
import com.orhanobut.logger.LogAdapter;
import com.orhanobut.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0007J\u0014\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\u001e\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\u0014\u0010\r\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\u001e\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\u0014\u0010\u000f\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\u001e\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\u0014\u0010\u0011\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\u001e\u0010\u0012\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\u0014\u0010\u0013\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007J\u001e\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"},
   d2 = {"Lcom/tpln/core/utils/L;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "isDebug", "", "d", "", "msg", "dl", "tag", "e", "el", "i", "il", "v", "vl", "w", "wl", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class L {
   public static final L INSTANCE;
   private static final String TAG;
   private static final boolean isDebug;

   static {
      L var2 = new L();
      INSTANCE = var2;
      int var0 = AppManagerKt.getLoggerEnable();
      boolean var1 = true;
      if (var0 != 1) {
         var1 = false;
      }

      isDebug = var1;
      TAG = var2.getClass().getName();
      Logger.addLogAdapter((LogAdapter)(new AndroidLogAdapter()));
   }

   private L() {
   }

   @JvmStatic
   public static final void d(Object var0) {
      if (isDebug && var0 != null) {
         Log.d(TAG, var0.toString());
      }

   }

   @JvmStatic
   public static final void d(String var0) {
      String var1 = TAG;
      Intrinsics.checkNotNullExpressionValue(var1, "TAG");
      dl(var1, var0);
   }

   // $FF: synthetic method
   public static void d$default(Object var0, int var1, Object var2) {
      if ((var1 & 1) != 0) {
         var0 = null;
      }

      d(var0);
   }

   // $FF: synthetic method
   public static void d$default(String var0, int var1, Object var2) {
      if ((var1 & 1) != 0) {
         var0 = null;
      }

      d(var0);
   }

   @JvmStatic
   public static final void dl(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "tag");
      if (isDebug && var1 != null) {
         Log.d(var0, var1);
      }

   }

   // $FF: synthetic method
   public static void dl$default(String var0, String var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var0 = TAG;
         Intrinsics.checkNotNullExpressionValue(var0, "TAG");
      }

      if ((var2 & 2) != 0) {
         var1 = null;
      }

      dl(var0, var1);
   }

   @JvmStatic
   public static final void e(String var0) {
      if (isDebug && var0 != null) {
         Logger.e(var0, new Object[0]);
      }

   }

   // $FF: synthetic method
   public static void e$default(String var0, int var1, Object var2) {
      if ((var1 & 1) != 0) {
         var0 = null;
      }

      e(var0);
   }

   @JvmStatic
   public static final void el(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "tag");
      if (isDebug && var1 != null) {
         Log.e(var0, var1);
      }

   }

   // $FF: synthetic method
   public static void el$default(String var0, String var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var0 = TAG;
         Intrinsics.checkNotNullExpressionValue(var0, "TAG");
      }

      if ((var2 & 2) != 0) {
         var1 = null;
      }

      el(var0, var1);
   }

   @JvmStatic
   public static final void i(String var0) {
      if (isDebug && var0 != null) {
         Logger.i(var0, new Object[0]);
      }

   }

   // $FF: synthetic method
   public static void i$default(String var0, int var1, Object var2) {
      if ((var1 & 1) != 0) {
         var0 = null;
      }

      i(var0);
   }

   @JvmStatic
   public static final void il(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "tag");
      if (isDebug && var1 != null) {
         Log.i(var0, var1);
      }

   }

   // $FF: synthetic method
   public static void il$default(String var0, String var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var0 = TAG;
         Intrinsics.checkNotNullExpressionValue(var0, "TAG");
      }

      if ((var2 & 2) != 0) {
         var1 = null;
      }

      il(var0, var1);
   }

   @JvmStatic
   public static final void v(String var0) {
      if (isDebug && var0 != null) {
         Log.v(TAG, var0);
      }

   }

   // $FF: synthetic method
   public static void v$default(String var0, int var1, Object var2) {
      if ((var1 & 1) != 0) {
         var0 = null;
      }

      v(var0);
   }

   @JvmStatic
   public static final void vl(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "tag");
      if (isDebug && var1 != null) {
         Log.v(var0, var1);
      }

   }

   // $FF: synthetic method
   public static void vl$default(String var0, String var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var0 = TAG;
         Intrinsics.checkNotNullExpressionValue(var0, "TAG");
      }

      if ((var2 & 2) != 0) {
         var1 = null;
      }

      vl(var0, var1);
   }

   @JvmStatic
   public static final void w(String var0) {
      if (isDebug && var0 != null) {
         Logger.i(var0, new Object[0]);
      }

   }

   // $FF: synthetic method
   public static void w$default(String var0, int var1, Object var2) {
      if ((var1 & 1) != 0) {
         var0 = null;
      }

      w(var0);
   }

   @JvmStatic
   public static final void wl(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "tag");
      if (isDebug && var1 != null) {
         Log.w(var0, var1);
      }

   }

   // $FF: synthetic method
   public static void wl$default(String var0, String var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var0 = TAG;
         Intrinsics.checkNotNullExpressionValue(var0, "TAG");
      }

      if ((var2 & 2) != 0) {
         var1 = null;
      }

      wl(var0, var1);
   }
}
