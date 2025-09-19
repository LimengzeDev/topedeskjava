package com.tpln.verification.network;

import android.content.Context;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.tpln.core.utils.L;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"},
   d2 = {"Lcom/tpln/verification/network/CommonInterceptor;", "Lokhttp3/Interceptor;", "cx", "Landroid/content/Context;", "(Landroid/content/Context;)V", "utf8", "Ljava/nio/charset/Charset;", "kotlin.jvm.PlatformType", "getParamContent", "", "body", "Lokhttp3/RequestBody;", "intercept", "Lokhttp3/Response;", "chain", "Lokhttp3/Interceptor$Chain;", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class CommonInterceptor implements Interceptor {
   private final Context cx;
   private final Charset utf8;

   public CommonInterceptor(Context var1) {
      Intrinsics.checkNotNullParameter(var1, "cx");
      super();
      this.cx = var1;
      this.utf8 = Charset.forName("UTF-8");
   }

   private final String getParamContent(RequestBody var1) throws IOException {
      Buffer var2 = new Buffer();
      var1.writeTo((BufferedSink)var2);
      return var2.readUtf8();
   }

   public Response intercept(Interceptor.Chain var1) {
      Intrinsics.checkNotNullParameter(var1, "chain");
      Request var2 = var1.request();
      JsonParser var3 = new JsonParser();
      RequestBody var4 = var2.body();
      Intrinsics.checkNotNull(var4);
      JsonElement var5 = var3.parse(this.getParamContent(var4));
      L.d(Intrinsics.stringPlus("请求参数", var5));
      RequestBody.Companion var16 = RequestBody.Companion;
      var4 = var2.body();
      Intrinsics.checkNotNull(var4);
      MediaType var20 = var4.contentType();
      String var22 = var5.toString();
      Intrinsics.checkNotNullExpressionValue(var22, "originalJsonElement.toString()");
      RequestBody var18 = var16.create(var20, var22);
      Response var6 = var1.proceed(var2.newBuilder().header("Accept-Language", "zh-cn,zh").method(var2.method(), var18).build());
      ResponseBody var21 = var6.body();
      var5 = null;
      Long var12;
      if (var21 == null) {
         var12 = null;
      } else {
         var12 = var21.contentLength();
      }

      BufferedSource var13;
      if (var21 == null) {
         var13 = null;
      } else {
         var13 = var21.source();
      }

      if (var13 != null) {
         var13.request(Long.MAX_VALUE);
      }

      Buffer var17;
      if (var13 == null) {
         var17 = null;
      } else {
         var17 = var13.buffer();
      }

      Charset var19 = this.utf8;
      if (var21 == null) {
         var20 = null;
      } else {
         var20 = var21.contentType();
      }

      if (var20 != null) {
         var19 = var20.charset(this.utf8);
      }

      if (var12 != null && var12 == 0L) {
         return var6;
      } else {
         boolean var10001;
         JSONObject var23;
         try {
            var23 = new JSONObject;
         } catch (JSONException var11) {
            var10001 = false;
            return var6;
         }

         String var14;
         if (var17 == null) {
            var14 = var5;
         } else {
            Buffer var15;
            try {
               var15 = var17.clone();
            } catch (JSONException var10) {
               var10001 = false;
               return var6;
            }

            if (var15 == null) {
               var14 = var5;
            } else {
               try {
                  Intrinsics.checkNotNull(var19);
                  var14 = var15.readString(var19);
               } catch (JSONException var9) {
                  var10001 = false;
                  return var6;
               }
            }
         }

         try {
            var23.<init>(var14);
         } catch (JSONException var8) {
            var10001 = false;
            return var6;
         }

         try {
            Intrinsics.checkNotNullExpressionValue(var23.getString("code"), "jsonObject.getString(\"code\")");
            Intrinsics.checkNotNullExpressionValue(var23.getString("message"), "jsonObject.getString(\"message\")");
         } catch (Exception var7) {
            var10001 = false;
         }

         return var6;
      }
   }
}
