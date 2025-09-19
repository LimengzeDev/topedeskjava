package okhttp3.internal.http;

import java.io.IOException;
import java.net.ProtocolException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okio.BufferedSink;
import okio.Okio;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"},
   d2 = {"Lokhttp3/internal/http/CallServerInterceptor;", "Lokhttp3/Interceptor;", "forWebSocket", "", "(Z)V", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "okhttp"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class CallServerInterceptor implements Interceptor {
   private final boolean forWebSocket;

   public CallServerInterceptor(boolean var1) {
      this.forWebSocket = var1;
   }

   public Response intercept(Interceptor.Chain var1) throws IOException {
      Intrinsics.checkNotNullParameter(var1, "chain");
      RealInterceptorChain var13 = (RealInterceptorChain)var1;
      Exchange var10 = var13.getExchange$okhttp();
      Intrinsics.checkNotNull(var10);
      Request var11 = var13.getRequest$okhttp();
      RequestBody var12 = var11.body();
      long var5 = System.currentTimeMillis();
      var10.writeRequestHeaders(var11);
      boolean var7 = HttpMethod.permitsRequestBody(var11.method());
      Object var9 = null;
      boolean var2;
      boolean var3;
      Response.Builder var8;
      Response.Builder var14;
      if (var7 && var12 != null) {
         if (StringsKt.equals("100-continue", var11.header("Expect"), true)) {
            var10.flushRequest();
            var14 = var10.readResponseHeaders(true);
            var10.responseHeadersStart();
            var3 = false;
         } else {
            var14 = null;
            var3 = true;
         }

         if (var14 == null) {
            if (var12.isDuplex()) {
               var10.flushRequest();
               var12.writeTo(Okio.buffer(var10.createRequestBody(var11, true)));
               var8 = var14;
               var2 = var3;
            } else {
               BufferedSink var19 = Okio.buffer(var10.createRequestBody(var11, false));
               var12.writeTo(var19);
               var19.close();
               var8 = var14;
               var2 = var3;
            }
         } else {
            var10.noRequestBody();
            var8 = var14;
            var2 = var3;
            if (!var10.getConnection$okhttp().isMultiplexed$okhttp()) {
               var10.noNewExchangesOnConnection();
               var8 = var14;
               var2 = var3;
            }
         }
      } else {
         var10.noRequestBody();
         var8 = null;
         var2 = true;
      }

      if (var12 == null || !var12.isDuplex()) {
         var10.finishRequest();
      }

      var14 = var8;
      var3 = var2;
      if (var8 == null) {
         var8 = var10.readResponseHeaders(false);
         Intrinsics.checkNotNull(var8);
         var14 = var8;
         var3 = var2;
         if (var2) {
            var10.responseHeadersStart();
            var3 = false;
            var14 = var8;
         }
      }

      Response var15 = var14.request(var11).handshake(var10.getConnection$okhttp().handshake()).sentRequestAtMillis(var5).receivedResponseAtMillis(System.currentTimeMillis()).build();
      int var4 = var15.code();
      int var16 = var4;
      if (var4 == 100) {
         var14 = var10.readResponseHeaders(false);
         Intrinsics.checkNotNull(var14);
         if (var3) {
            var10.responseHeadersStart();
         }

         var15 = var14.request(var11).handshake(var10.getConnection$okhttp().handshake()).sentRequestAtMillis(var5).receivedResponseAtMillis(System.currentTimeMillis()).build();
         var16 = var15.code();
      }

      var10.responseHeadersEnd(var15);
      if (this.forWebSocket && var16 == 101) {
         var15 = var15.newBuilder().body(Util.EMPTY_RESPONSE).build();
      } else {
         var15 = var15.newBuilder().body(var10.openResponseBody(var15)).build();
      }

      if (StringsKt.equals("close", var15.request().header("Connection"), true) || StringsKt.equals("close", Response.header$default(var15, "Connection", (String)null, 2, (Object)null), true)) {
         var10.noNewExchangesOnConnection();
      }

      if (var16 == 204 || var16 == 205) {
         ResponseBody var20 = var15.body();
         if (var20 == null) {
            var5 = -1L;
         } else {
            var5 = var20.contentLength();
         }

         if (var5 > 0L) {
            StringBuilder var21 = new StringBuilder();
            var21.append("HTTP ");
            var21.append(var16);
            var21.append(" had non-zero Content-Length: ");
            ResponseBody var17 = var15.body();
            Long var18;
            if (var17 == null) {
               var18 = (Long)var9;
            } else {
               var18 = var17.contentLength();
            }

            var21.append(var18);
            throw new ProtocolException(var21.toString());
         }
      }

      return var15;
   }
}
