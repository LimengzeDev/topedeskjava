package okhttp3.internal.http;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.ByteString;

@Metadata(
   d1 = {"\u0000R\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0000\u001a\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u001a\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u00020\n2\u0006\u0010\u000b\u001a\u00020\f\u001a\n\u0010\r\u001a\u00020\u0004*\u00020\u0006\u001a\u001a\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\u0012H\u0002\u001a\u000e\u0010\u0013\u001a\u0004\u0018\u00010\f*\u00020\u0010H\u0002\u001a\u000e\u0010\u0014\u001a\u0004\u0018\u00010\f*\u00020\u0010H\u0002\u001a\u001a\u0010\u0015\u001a\u00020\u000f*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\n\u001a\f\u0010\u001a\u001a\u00020\u0004*\u00020\u0010H\u0002\u001a\u0014\u0010\u001b\u001a\u00020\u0004*\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001dH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"},
   d2 = {"QUOTED_STRING_DELIMITERS", "Lokio/ByteString;", "TOKEN_DELIMITERS", "hasBody", "", "response", "Lokhttp3/Response;", "parseChallenges", "", "Lokhttp3/Challenge;", "Lokhttp3/Headers;", "headerName", "", "promisesBody", "readChallengeHeader", "", "Lokio/Buffer;", "result", "", "readQuotedString", "readToken", "receiveHeaders", "Lokhttp3/CookieJar;", "url", "Lokhttp3/HttpUrl;", "headers", "skipCommasAndWhitespace", "startsWith", "prefix", "", "okhttp"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class HttpHeaders {
   private static final ByteString QUOTED_STRING_DELIMITERS;
   private static final ByteString TOKEN_DELIMITERS;

   static {
      QUOTED_STRING_DELIMITERS = ByteString.Companion.encodeUtf8("\"\\");
      TOKEN_DELIMITERS = ByteString.Companion.encodeUtf8("\t ,=");
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "No longer supported",
      replaceWith = @ReplaceWith(
   expression = "response.promisesBody()",
   imports = {}
)
   )
   public static final boolean hasBody(Response var0) {
      Intrinsics.checkNotNullParameter(var0, "response");
      return promisesBody(var0);
   }

   public static final List<Challenge> parseChallenges(Headers var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "headerName");
      List var4 = (List)(new ArrayList());
      int var3 = var0.size();

      for(int var2 = 0; var2 < var3; ++var2) {
         if (StringsKt.equals(var1, var0.name(var2), true)) {
            Buffer var5 = (new Buffer()).writeUtf8(var0.value(var2));

            try {
               readChallengeHeader(var5, var4);
            } catch (EOFException var6) {
               Platform.Companion.get().log("Unable to parse challenge", 5, (Throwable)var6);
            }
         }
      }

      return var4;
   }

   public static final boolean promisesBody(Response var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (Intrinsics.areEqual(var0.request().method(), "HEAD")) {
         return false;
      } else {
         int var1 = var0.code();
         if ((var1 < 100 || var1 >= 200) && var1 != 204 && var1 != 304) {
            return true;
         } else {
            return Util.headersContentLength(var0) != -1L || StringsKt.equals("chunked", Response.header$default(var0, "Transfer-Encoding", (String)null, 2, (Object)null), true);
         }
      }
   }

   private static final void readChallengeHeader(Buffer var0, List<Challenge> var1) throws EOFException {
      while(true) {
         String var5 = null;

         while(true) {
            String var7 = var5;
            if (var5 == null) {
               skipCommasAndWhitespace(var0);
               var5 = readToken(var0);
               var7 = var5;
               if (var5 == null) {
                  return;
               }
            }

            boolean var3 = skipCommasAndWhitespace(var0);
            String var6 = readToken(var0);
            if (var6 == null) {
               if (!var0.exhausted()) {
                  return;
               }

               var1.add(new Challenge(var7, MapsKt.emptyMap()));
               return;
            }

            int var2 = Util.skipAll(var0, (byte)61);
            boolean var4 = skipCommasAndWhitespace(var0);
            if (!var3 && (var4 || var0.exhausted())) {
               Map var9 = Collections.singletonMap((Object)null, Intrinsics.stringPlus(var6, StringsKt.repeat((CharSequence)"=", var2)));
               Intrinsics.checkNotNullExpressionValue(var9, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
               var1.add(new Challenge(var7, var9));
               break;
            }

            Map var8 = (Map)(new LinkedHashMap());
            var2 += Util.skipAll(var0, (byte)61);

            while(true) {
               var5 = var6;
               if (var6 == null) {
                  var5 = readToken(var0);
                  if (skipCommasAndWhitespace(var0)) {
                     break;
                  }

                  var2 = Util.skipAll(var0, (byte)61);
               }

               if (var2 == 0) {
                  break;
               }

               if (var2 > 1) {
                  return;
               }

               if (skipCommasAndWhitespace(var0)) {
                  return;
               }

               if (startsWith(var0, (byte)34)) {
                  var6 = readQuotedString(var0);
               } else {
                  var6 = readToken(var0);
               }

               if (var6 == null) {
                  return;
               }

               if ((String)var8.put(var5, var6) != null) {
                  return;
               }

               if (!skipCommasAndWhitespace(var0) && !var0.exhausted()) {
                  return;
               }

               var6 = null;
            }

            var1.add(new Challenge(var7, var8));
         }
      }
   }

   private static final String readQuotedString(Buffer var0) throws EOFException {
      boolean var1;
      if (var0.readByte() == 34) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         Buffer var4 = new Buffer();

         while(true) {
            long var2 = var0.indexOfElement(QUOTED_STRING_DELIMITERS);
            if (var2 == -1L) {
               return null;
            }

            if (var0.getByte(var2) == 34) {
               var4.write(var0, var2);
               var0.readByte();
               return var4.readUtf8();
            }

            if (var0.size() == var2 + 1L) {
               return null;
            }

            var4.write(var0, var2);
            var0.readByte();
            var4.write(var0, 1L);
         }
      } else {
         throw new IllegalArgumentException("Failed requirement.".toString());
      }
   }

   private static final String readToken(Buffer var0) {
      long var3 = var0.indexOfElement(TOKEN_DELIMITERS);
      long var1 = var3;
      if (var3 == -1L) {
         var1 = var0.size();
      }

      String var5;
      if (var1 != 0L) {
         var5 = var0.readUtf8(var1);
      } else {
         var5 = null;
      }

      return var5;
   }

   public static final void receiveHeaders(CookieJar var0, HttpUrl var1, Headers var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "url");
      Intrinsics.checkNotNullParameter(var2, "headers");
      if (var0 != CookieJar.NO_COOKIES) {
         List var3 = Cookie.Companion.parseAll(var1, var2);
         if (!var3.isEmpty()) {
            var0.saveFromResponse(var1, var3);
         }
      }
   }

   private static final boolean skipCommasAndWhitespace(Buffer var0) {
      boolean var2 = false;

      while(!var0.exhausted()) {
         byte var1 = var0.getByte(0L);
         if (var1 == 44) {
            var0.readByte();
            var2 = true;
         } else {
            boolean var3;
            if (var1 != 32 && var1 != 9) {
               var3 = false;
            } else {
               var3 = true;
            }

            if (!var3) {
               break;
            }

            var0.readByte();
         }
      }

      return var2;
   }

   private static final boolean startsWith(Buffer var0, byte var1) {
      boolean var2;
      if (!var0.exhausted() && var0.getByte(0L) == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
