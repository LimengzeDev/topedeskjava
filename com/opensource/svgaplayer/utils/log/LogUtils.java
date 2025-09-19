package com.opensource.svgaplayer.utils.log;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004J\u0018\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004J \u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004J\u0018\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004J\u0018\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"Lcom/opensource/svgaplayer/utils/log/LogUtils;", "", "()V", "TAG", "", "debug", "", "tag", "msg", "error", "", "info", "verbose", "warn", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class LogUtils {
   public static final LogUtils INSTANCE = new LogUtils();
   private static final String TAG = "SVGALog";

   private LogUtils() {
   }

   // $FF: synthetic method
   public static void debug$default(LogUtils var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = "SVGALog";
      }

      var0.debug(var1, var2);
   }

   // $FF: synthetic method
   public static void error$default(LogUtils var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = "SVGALog";
      }

      var0.error(var1, var2);
   }

   // $FF: synthetic method
   public static void error$default(LogUtils var0, String var1, String var2, Throwable var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = "SVGALog";
      }

      var0.error(var1, var2, var3);
   }

   // $FF: synthetic method
   public static void info$default(LogUtils var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = "SVGALog";
      }

      var0.info(var1, var2);
   }

   // $FF: synthetic method
   public static void verbose$default(LogUtils var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = "SVGALog";
      }

      var0.verbose(var1, var2);
   }

   // $FF: synthetic method
   public static void warn$default(LogUtils var0, String var1, String var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = "SVGALog";
      }

      var0.warn(var1, var2);
   }

   public final void debug(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "msg");
      if (SVGALogger.INSTANCE.isLogEnabled()) {
         ILogger var3 = SVGALogger.INSTANCE.getSVGALogger();
         if (var3 != null) {
            var3.debug(var1, var2);
         }

      }
   }

   public final void error(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "msg");
      if (SVGALogger.INSTANCE.isLogEnabled()) {
         ILogger var3 = SVGALogger.INSTANCE.getSVGALogger();
         if (var3 != null) {
            var3.error(var1, var2);
         }

      }
   }

   public final void error(String var1, String var2, Throwable var3) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "msg");
      Intrinsics.checkNotNullParameter(var3, "error");
      if (SVGALogger.INSTANCE.isLogEnabled()) {
         ILogger var4 = SVGALogger.INSTANCE.getSVGALogger();
         if (var4 != null) {
            var4.error(var1, var2, var3);
         }

      }
   }

   public final void error(String var1, Throwable var2) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "error");
      if (SVGALogger.INSTANCE.isLogEnabled()) {
         ILogger var3 = SVGALogger.INSTANCE.getSVGALogger();
         if (var3 != null) {
            var3.error(var1, var2);
         }

      }
   }

   public final void info(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "msg");
      if (SVGALogger.INSTANCE.isLogEnabled()) {
         ILogger var3 = SVGALogger.INSTANCE.getSVGALogger();
         if (var3 != null) {
            var3.info(var1, var2);
         }

      }
   }

   public final void verbose(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "msg");
      if (SVGALogger.INSTANCE.isLogEnabled()) {
         ILogger var3 = SVGALogger.INSTANCE.getSVGALogger();
         if (var3 != null) {
            var3.verbose(var1, var2);
         }

      }
   }

   public final void warn(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "msg");
      if (SVGALogger.INSTANCE.isLogEnabled()) {
         ILogger var3 = SVGALogger.INSTANCE.getSVGALogger();
         if (var3 != null) {
            var3.warn(var1, var2);
         }

      }
   }
}
