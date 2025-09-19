package okhttp3.logging;

import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.GzipSource;
import okio.Source;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u0011\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\r\u0010\u000b\u001a\u00020\tH\u0007¢\u0006\u0002\b\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0007J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t@GX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\n\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "},
   d2 = {"Lokhttp3/logging/HttpLoggingInterceptor;", "Lokhttp3/Interceptor;", "logger", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "(Lokhttp3/logging/HttpLoggingInterceptor$Logger;)V", "headersToRedact", "", "", "<set-?>", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "level", "getLevel", "()Lokhttp3/logging/HttpLoggingInterceptor$Level;", "(Lokhttp3/logging/HttpLoggingInterceptor$Level;)V", "bodyHasUnknownEncoding", "", "headers", "Lokhttp3/Headers;", "-deprecated_level", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "logHeader", "", "i", "", "redactHeader", "name", "setLevel", "Level", "Logger", "okhttp-logging-interceptor"},
   k = 1,
   mv = {1, 4, 0}
)
public final class HttpLoggingInterceptor implements Interceptor {
   private volatile Set<String> headersToRedact;
   private volatile Level level;
   private final Logger logger;

   public HttpLoggingInterceptor() {
      this((Logger)null, 1, (DefaultConstructorMarker)null);
   }

   public HttpLoggingInterceptor(Logger var1) {
      Intrinsics.checkNotNullParameter(var1, "logger");
      super();
      this.logger = var1;
      this.headersToRedact = SetsKt.emptySet();
      this.level = HttpLoggingInterceptor.Level.NONE;
   }

   // $FF: synthetic method
   public HttpLoggingInterceptor(Logger var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = HttpLoggingInterceptor.Logger.DEFAULT;
      }

      this(var1);
   }

   private final boolean bodyHasUnknownEncoding(Headers var1) {
      String var4 = var1.get("Content-Encoding");
      boolean var3 = false;
      boolean var2 = var3;
      if (var4 != null) {
         var2 = var3;
         if (!StringsKt.equals(var4, "identity", true)) {
            var2 = var3;
            if (!StringsKt.equals(var4, "gzip", true)) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   private final void logHeader(Headers var1, int var2) {
      String var3;
      if (this.headersToRedact.contains(var1.name(var2))) {
         var3 = "██";
      } else {
         var3 = var1.value(var2);
      }

      Logger var5 = this.logger;
      StringBuilder var4 = new StringBuilder();
      var4.append(var1.name(var2));
      var4.append(": ");
      var4.append(var3);
      var5.log(var4.toString());
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "moved to var",
      replaceWith = @ReplaceWith(
   expression = "level",
   imports = {}
)
   )
   public final Level _deprecated_level/* $FF was: -deprecated_level*/() {
      return this.level;
   }

   public final Level getLevel() {
      return this.level;
   }

   public Response intercept(Interceptor.Chain var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "chain");
      Level var10 = this.level;
      Request var12 = var1.request();
      if (var10 == HttpLoggingInterceptor.Level.NONE) {
         return var1.proceed(var12);
      } else {
         boolean var2;
         if (var10 == HttpLoggingInterceptor.Level.BODY) {
            var2 = true;
         } else {
            var2 = false;
         }

         boolean var3;
         if (!var2 && var10 != HttpLoggingInterceptor.Level.HEADERS) {
            var3 = false;
         } else {
            var3 = true;
         }

         RequestBody var13 = var12.body();
         Connection var33 = var1.connection();
         StringBuilder var11 = new StringBuilder();
         var11.append("--> ");
         var11.append(var12.method());
         var11.append(' ');
         var11.append(var12.url());
         StringBuilder var14;
         String var34;
         if (var33 != null) {
            var14 = new StringBuilder();
            var14.append(" ");
            var14.append(var33.protocol());
            var34 = var14.toString();
         } else {
            var34 = "";
         }

         var11.append(var34);
         String var35 = var11.toString();
         var34 = var35;
         StringBuilder var38;
         if (!var3) {
            var34 = var35;
            if (var13 != null) {
               var38 = new StringBuilder();
               var38.append(var35);
               var38.append(" (");
               var38.append(var13.contentLength());
               var38.append("-byte body)");
               var34 = var38.toString();
            }
         }

         this.logger.log(var34);
         int var4;
         MediaType var36;
         Logger var37;
         Buffer var42;
         Logger var44;
         if (var3) {
            Headers var40 = var12.headers();
            if (var13 != null) {
               var36 = var13.contentType();
               if (var36 != null && var40.get("Content-Type") == null) {
                  Logger var45 = this.logger;
                  StringBuilder var15 = new StringBuilder();
                  var15.append("Content-Type: ");
                  var15.append(var36);
                  var45.log(var15.toString());
               }

               if (var13.contentLength() != -1L && var40.get("Content-Length") == null) {
                  var37 = this.logger;
                  var14 = new StringBuilder();
                  var14.append("Content-Length: ");
                  var14.append(var13.contentLength());
                  var37.log(var14.toString());
               }
            }

            int var5 = var40.size();

            for(var4 = 0; var4 < var5; ++var4) {
               this.logHeader(var40, var4);
            }

            if (var2 && var13 != null) {
               if (this.bodyHasUnknownEncoding(var12.headers())) {
                  var44 = this.logger;
                  var11 = new StringBuilder();
                  var11.append("--> END ");
                  var11.append(var12.method());
                  var11.append(" (encoded body omitted)");
                  var44.log(var11.toString());
               } else if (var13.isDuplex()) {
                  var44 = this.logger;
                  var11 = new StringBuilder();
                  var11.append("--> END ");
                  var11.append(var12.method());
                  var11.append(" (duplex request body omitted)");
                  var44.log(var11.toString());
               } else if (var13.isOneShot()) {
                  var44 = this.logger;
                  var11 = new StringBuilder();
                  var11.append("--> END ");
                  var11.append(var12.method());
                  var11.append(" (one-shot body omitted)");
                  var44.log(var11.toString());
               } else {
                  Charset var48;
                  label501: {
                     var42 = new Buffer();
                     var13.writeTo((BufferedSink)var42);
                     MediaType var46 = var13.contentType();
                     if (var46 != null) {
                        var48 = var46.charset(StandardCharsets.UTF_8);
                        if (var48 != null) {
                           break label501;
                        }
                     }

                     var48 = StandardCharsets.UTF_8;
                     Intrinsics.checkNotNullExpressionValue(var48, "UTF_8");
                  }

                  this.logger.log("");
                  if (Utf8Kt.isProbablyUtf8(var42)) {
                     this.logger.log(var42.readString(var48));
                     var44 = this.logger;
                     var11 = new StringBuilder();
                     var11.append("--> END ");
                     var11.append(var12.method());
                     var11.append(" (");
                     var11.append(var13.contentLength());
                     var11.append("-byte body)");
                     var44.log(var11.toString());
                  } else {
                     var37 = this.logger;
                     var38 = new StringBuilder();
                     var38.append("--> END ");
                     var38.append(var12.method());
                     var38.append(" (binary ");
                     var38.append(var13.contentLength());
                     var38.append("-byte body omitted)");
                     var37.log(var38.toString());
                  }
               }
            } else {
               var37 = this.logger;
               var38 = new StringBuilder();
               var38.append("--> END ");
               var38.append(var12.method());
               var37.log(var38.toString());
            }
         }

         long var6 = System.nanoTime();

         StringBuilder var25;
         Response var39;
         try {
            var39 = var1.proceed(var12);
         } catch (Exception var24) {
            var44 = this.logger;
            var25 = new StringBuilder();
            var25.append("<-- HTTP FAILED: ");
            var25.append(var24);
            var44.log(var25.toString());
            throw (Throwable)var24;
         }

         long var8 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - var6);
         ResponseBody var41 = var39.body();
         Intrinsics.checkNotNull(var41);
         var6 = var41.contentLength();
         String var26;
         if (var6 != -1L) {
            var25 = new StringBuilder();
            var25.append(var6);
            var25.append("-byte");
            var26 = var25.toString();
         } else {
            var26 = "unknown-length";
         }

         var37 = this.logger;
         var14 = new StringBuilder();
         var14.append("<-- ");
         var14.append(var39.code());
         boolean var30;
         if (((CharSequence)var39.message()).length() == 0) {
            var30 = true;
         } else {
            var30 = false;
         }

         if (var30) {
            var34 = "";
         } else {
            String var47 = var39.message();
            var38 = new StringBuilder();
            var38.append(String.valueOf(' '));
            var38.append(var47);
            var34 = var38.toString();
         }

         var14.append(var34);
         var14.append(' ');
         var14.append(var39.request().url());
         var14.append(" (");
         var14.append(var8);
         var14.append("ms");
         if (!var3) {
            var38 = new StringBuilder();
            var38.append(", ");
            var38.append(var26);
            var38.append(" body");
            var26 = var38.toString();
         } else {
            var26 = "";
         }

         var14.append(var26);
         var14.append(')');
         var37.log(var14.toString());
         if (var3) {
            Headers var49 = var39.headers();
            var4 = var49.size();

            for(int var27 = 0; var27 < var4; ++var27) {
               this.logHeader(var49, var27);
            }

            if (var2 && HttpHeaders.promisesBody(var39)) {
               if (this.bodyHasUnknownEncoding(var39.headers())) {
                  this.logger.log("<-- END HTTP (encoded body omitted)");
               } else {
                  BufferedSource var28 = var41.source();
                  var28.request(Long.MAX_VALUE);
                  var42 = var28.getBuffer();
                  Long var53 = null;
                  Long var29 = (Long)null;
                  Buffer var31 = var42;
                  if (StringsKt.equals("gzip", var49.get("Content-Encoding"), true)) {
                     var8 = var42.size();
                     Closeable var54 = (Closeable)(new GzipSource((Source)var42.clone()));
                     Throwable var32 = (Throwable)null;

                     try {
                        GzipSource var51 = (GzipSource)var54;
                        var31 = new Buffer();
                        var31.writeAll((Source)var51);
                     } catch (Throwable var23) {
                        Throwable var50 = var23;

                        try {
                           throw var50;
                        } finally {
                           CloseableKt.closeFinally(var54, var23);
                        }
                     }

                     CloseableKt.closeFinally(var54, (Throwable)null);
                     var53 = var8;
                  }

                  Charset var52;
                  label481: {
                     var36 = var41.contentType();
                     if (var36 != null) {
                        var52 = var36.charset(StandardCharsets.UTF_8);
                        if (var52 != null) {
                           break label481;
                        }
                     }

                     var52 = StandardCharsets.UTF_8;
                     Intrinsics.checkNotNullExpressionValue(var52, "UTF_8");
                  }

                  if (!Utf8Kt.isProbablyUtf8(var31)) {
                     this.logger.log("");
                     var44 = this.logger;
                     var11 = new StringBuilder();
                     var11.append("<-- END HTTP (binary ");
                     var11.append(var31.size());
                     var11.append("-byte body omitted)");
                     var44.log(var11.toString());
                     return var39;
                  }

                  if (var6 != 0L) {
                     this.logger.log("");
                     this.logger.log(var31.clone().readString(var52));
                  }

                  if (var53 != null) {
                     var37 = this.logger;
                     StringBuilder var43 = new StringBuilder();
                     var43.append("<-- END HTTP (");
                     var43.append(var31.size());
                     var43.append("-byte, ");
                     var43.append(var53);
                     var43.append("-gzipped-byte body)");
                     var37.log(var43.toString());
                  } else {
                     var44 = this.logger;
                     var11 = new StringBuilder();
                     var11.append("<-- END HTTP (");
                     var11.append(var31.size());
                     var11.append("-byte body)");
                     var44.log(var11.toString());
                  }
               }
            } else {
               this.logger.log("<-- END HTTP");
            }
         }

         return var39;
      }
   }

   public final void level(Level var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.level = var1;
   }

   public final void redactHeader(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      TreeSet var2 = new TreeSet(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
      Collection var3 = (Collection)var2;
      CollectionsKt.addAll(var3, (Iterable)this.headersToRedact);
      var3.add(var1);
      this.headersToRedact = (Set)var2;
   }

   public final HttpLoggingInterceptor setLevel(Level var1) {
      Intrinsics.checkNotNullParameter(var1, "level");
      HttpLoggingInterceptor var2 = (HttpLoggingInterceptor)this;
      this.level = var1;
      return this;
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"},
      d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Level;", "", "(Ljava/lang/String;I)V", "NONE", "BASIC", "HEADERS", "BODY", "okhttp-logging-interceptor"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static enum Level {
      private static final Level[] $VALUES;
      BASIC,
      BODY,
      HEADERS,
      NONE;

      static {
         Level var0 = new Level("NONE", 0);
         NONE = var0;
         Level var3 = new Level("BASIC", 1);
         BASIC = var3;
         Level var1 = new Level("HEADERS", 2);
         HEADERS = var1;
         Level var2 = new Level("BODY", 3);
         BODY = var2;
         $VALUES = new Level[]{var0, var3, var1, var2};
      }
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bæ\u0080\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"},
      d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "", "log", "", "message", "", "Companion", "okhttp-logging-interceptor"},
      k = 1,
      mv = {1, 4, 0}
   )
   public interface Logger {
      Companion Companion = new Companion((DefaultConstructorMarker)null);
      Logger DEFAULT = (Logger)(new Companion.DefaultLogger());

      void log(String var1);

      @Metadata(
         bv = {1, 0, 3},
         d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0002\n\u0000¨\u0006\u0001\u0082\u0002\u0007\n\u0005\b\u0091F0\u0001¨\u0006\u0006"},
         d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Logger$Companion;", "", "()V", "DEFAULT", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "DefaultLogger", "okhttp-logging-interceptor"},
         k = 1,
         mv = {1, 4, 0}
      )
      public static final class Companion {
         static final Companion $$INSTANCE;

         private Companion() {
         }

         // $FF: synthetic method
         public Companion(DefaultConstructorMarker var1) {
            this();
         }

         @Metadata(
            bv = {1, 0, 3},
            d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"},
            d2 = {"Lokhttp3/logging/HttpLoggingInterceptor$Logger$Companion$DefaultLogger;", "Lokhttp3/logging/HttpLoggingInterceptor$Logger;", "()V", "log", "", "message", "", "okhttp-logging-interceptor"},
            k = 1,
            mv = {1, 4, 0}
         )
         private static final class DefaultLogger implements Logger {
            public DefaultLogger() {
            }

            public void log(String var1) {
               Intrinsics.checkNotNullParameter(var1, "message");
               Platform.log$default(Platform.Companion.get(), var1, 0, (Throwable)null, 6, (Object)null);
            }
         }
      }
   }
}
