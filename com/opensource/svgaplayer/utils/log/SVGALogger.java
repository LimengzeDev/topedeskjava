package com.opensource.svgaplayer.utils.log;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0006J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/opensource/svgaplayer/utils/log/SVGALogger;", "", "()V", "isLogEnabled", "", "mLogger", "Lcom/opensource/svgaplayer/utils/log/ILogger;", "getSVGALogger", "injectSVGALoggerImp", "logImp", "setLogEnabled", "isEnabled", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SVGALogger {
   public static final SVGALogger INSTANCE = new SVGALogger();
   private static boolean isLogEnabled;
   private static ILogger mLogger = (ILogger)(new DefaultLogCat());

   private SVGALogger() {
   }

   public final ILogger getSVGALogger() {
      return mLogger;
   }

   public final SVGALogger injectSVGALoggerImp(ILogger var1) {
      Intrinsics.checkNotNullParameter(var1, "logImp");
      mLogger = var1;
      return this;
   }

   public final boolean isLogEnabled() {
      return isLogEnabled;
   }

   public final SVGALogger setLogEnabled(boolean var1) {
      isLogEnabled = var1;
      return this;
   }
}
