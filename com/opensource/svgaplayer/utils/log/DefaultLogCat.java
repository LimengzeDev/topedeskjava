package com.opensource.svgaplayer.utils.log;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J \u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\r"},
   d2 = {"Lcom/opensource/svgaplayer/utils/log/DefaultLogCat;", "Lcom/opensource/svgaplayer/utils/log/ILogger;", "()V", "debug", "", "tag", "", "msg", "error", "", "info", "verbose", "warn", "view_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DefaultLogCat implements ILogger {
   public void debug(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "msg");
      Log.d(var1, var2);
   }

   public void error(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "msg");
      Log.e(var1, var2);
   }

   public void error(String var1, String var2, Throwable var3) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "msg");
      Intrinsics.checkNotNullParameter(var3, "error");
      Log.e(var1, var2, var3);
   }

   public void error(String var1, Throwable var2) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "error");
      Log.e(var1, "", var2);
   }

   public void info(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "msg");
      Log.i(var1, var2);
   }

   public void verbose(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "msg");
      Log.v(var1, var2);
   }

   public void warn(String var1, String var2) {
      Intrinsics.checkNotNullParameter(var1, "tag");
      Intrinsics.checkNotNullParameter(var2, "msg");
      Log.w(var1, var2);
   }
}
