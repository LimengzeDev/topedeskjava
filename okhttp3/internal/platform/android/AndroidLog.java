package okhttp3.internal.platform.android;

import android.util.Log;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http2.Http2;

@Metadata(
   d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J/\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0002\b\u0012J\u0006\u0010\u0013\u001a\u00020\fJ\u0018\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\nH\u0002J\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lokhttp3/internal/platform/android/AndroidLog;", "", "()V", "MAX_LOG_LENGTH", "", "configuredLoggers", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Ljava/util/logging/Logger;", "knownLoggers", "", "", "androidLog", "", "loggerName", "logLevel", "message", "t", "", "androidLog$okhttp", "enable", "enableLogging", "logger", "tag", "loggerTag", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AndroidLog {
   public static final AndroidLog INSTANCE = new AndroidLog();
   private static final int MAX_LOG_LENGTH = 4000;
   private static final CopyOnWriteArraySet<Logger> configuredLoggers = new CopyOnWriteArraySet();
   private static final Map<String, String> knownLoggers;

   static {
      LinkedHashMap var1 = new LinkedHashMap();
      Package var0 = OkHttpClient.class.getPackage();
      String var2;
      if (var0 == null) {
         var2 = null;
      } else {
         var2 = var0.getName();
      }

      if (var2 != null) {
         ((Map)var1).put(var2, "OkHttp");
      }

      Map var3 = (Map)var1;
      String var4 = OkHttpClient.class.getName();
      Intrinsics.checkNotNullExpressionValue(var4, "OkHttpClient::class.java.name");
      var3.put(var4, "okhttp.OkHttpClient");
      var4 = Http2.class.getName();
      Intrinsics.checkNotNullExpressionValue(var4, "Http2::class.java.name");
      var3.put(var4, "okhttp.Http2");
      var4 = TaskRunner.class.getName();
      Intrinsics.checkNotNullExpressionValue(var4, "TaskRunner::class.java.name");
      var3.put(var4, "okhttp.TaskRunner");
      var3.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
      knownLoggers = MapsKt.toMap(var3);
   }

   private AndroidLog() {
   }

   private final void enableLogging(String var1, String var2) {
      Logger var3 = Logger.getLogger(var1);
      if (configuredLoggers.add(var3)) {
         var3.setUseParentHandlers(false);
         Level var4;
         if (Log.isLoggable(var2, 3)) {
            var4 = Level.FINE;
         } else if (Log.isLoggable(var2, 4)) {
            var4 = Level.INFO;
         } else {
            var4 = Level.WARNING;
         }

         var3.setLevel(var4);
         var3.addHandler((Handler)AndroidLogHandler.INSTANCE);
      }

   }

   private final String loggerTag(String var1) {
      String var3 = (String)knownLoggers.get(var1);
      String var2 = var3;
      if (var3 == null) {
         var2 = StringsKt.take(var1, 23);
      }

      return var2;
   }

   public final void androidLog$okhttp(String var1, int var2, String var3, Throwable var4) {
      Intrinsics.checkNotNullParameter(var1, "loggerName");
      Intrinsics.checkNotNullParameter(var3, "message");
      String var9 = this.loggerTag(var1);
      if (Log.isLoggable(var9, var2)) {
         var1 = var3;
         if (var4 != null) {
            StringBuilder var10 = new StringBuilder();
            var10.append(var3);
            var10.append('\n');
            var10.append(Log.getStackTraceString(var4));
            var1 = var10.toString();
         }

         int var5 = 0;

         int var8;
         for(int var7 = var1.length(); var5 < var7; var5 = var8 + 1) {
            int var6 = StringsKt.indexOf$default((CharSequence)var1, '\n', var5, false, 4, (Object)null);
            if (var6 == -1) {
               var6 = var7;
            }

            while(true) {
               var8 = Math.min(var6, var5 + 4000);
               var3 = var1.substring(var5, var8);
               Intrinsics.checkNotNullExpressionValue(var3, "this as java.lang.String…ing(startIndex, endIndex)");
               Log.println(var2, var9, var3);
               if (var8 >= var6) {
                  break;
               }

               var5 = var8;
            }
         }
      }

   }

   public final void enable() {
      Iterator var1 = knownLoggers.entrySet().iterator();

      while(var1.hasNext()) {
         Map.Entry var2 = (Map.Entry)var1.next();
         this.enableLogging((String)var2.getKey(), (String)var2.getValue());
      }

   }
}
