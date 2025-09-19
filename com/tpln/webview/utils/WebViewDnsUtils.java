package com.tpln.webview.utils;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.tpln.webview.WebDnsUtil;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"},
   d2 = {"Lcom/tpln/webview/utils/WebViewDnsUtils;", "", "()V", "dnsResponse", "Landroid/webkit/WebResourceResponse;", "request", "Landroid/webkit/WebResourceRequest;", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class WebViewDnsUtils {
   public static final WebViewDnsUtils INSTANCE = new WebViewDnsUtils();

   private WebViewDnsUtils() {
   }

   public final WebResourceResponse dnsResponse(WebResourceRequest var1) {
      Intrinsics.checkNotNullParameter(var1, "request");
      String var6 = var1.getUrl().getScheme();
      Intrinsics.checkNotNull(var6);
      CharSequence var32 = (CharSequence)var6;
      int var3 = var32.length() - 1;
      int var2 = 0;
      boolean var4 = false;

      while(var2 <= var3) {
         int var5;
         if (!var4) {
            var5 = var2;
         } else {
            var5 = var3;
         }

         boolean var31;
         if (Intrinsics.compare(var32.charAt(var5), 32) <= 0) {
            var31 = true;
         } else {
            var31 = false;
         }

         if (!var4) {
            if (!var31) {
               var4 = true;
            } else {
               ++var2;
            }
         } else {
            if (!var31) {
               break;
            }

            --var3;
         }
      }

      var6 = var32.subSequence(var2, var3 + 1).toString();
      String var10 = var1.getMethod();
      Map var8 = var1.getRequestHeaders();
      String var7 = var1.getUrl().toString();
      Intrinsics.checkNotNullExpressionValue(var7, "request.url.toString()");
      if ((StringsKt.equals(var6, "http", true) || StringsKt.equals(var6, "https", true) || StringsKt.equals(var6, "ws", true) || StringsKt.equals(var6, "wss", true)) && StringsKt.equals(var10, "get", true)) {
         StringBuilder var9 = new StringBuilder();
         var9.append("url = ");
         var9.append(var7);
         var9.append("  method = ");
         var9.append(var10);
         var9.append("  scheme = ");
         var9.append(var6);
         var9.append("  headerFields = ");
         var9.append(var8);
         var9.append("  url = ");
         var9.append(var7);
         var9.append("  request.url.host = ");
         var9.append(var1.getUrl().getHost());
         Log.e("tp-webview-dnsResponse", var9.toString());

         MalformedURLException var39;
         label147: {
            IOException var10000;
            label135: {
               boolean var10001;
               URLConnection var25;
               try {
                  var25 = WebDnsUtil.INSTANCE.recursiveRequest(var7, var8, (String)null);
               } catch (MalformedURLException var23) {
                  var39 = var23;
                  var10001 = false;
                  break label147;
               } catch (IOException var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label135;
               }

               if (var25 == null) {
                  return null;
               }

               HttpURLConnection var33;
               Set var35;
               String var37;
               try {
                  var6 = var25.getContentType();
                  var37 = WebDnsUtil.INSTANCE.getMime(var6);
                  var6 = WebDnsUtil.INSTANCE.getCharset(var6);
                  var33 = (HttpURLConnection)var25;
                  var2 = var33.getResponseCode();
                  var10 = var33.getResponseMessage();
                  var35 = var33.getHeaderFields().keySet();
                  if (TextUtils.isEmpty((CharSequence)var37)) {
                     return null;
                  }
               } catch (MalformedURLException var21) {
                  var39 = var21;
                  var10001 = false;
                  break label147;
               } catch (IOException var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label135;
               }

               String var26 = var6;

               label136: {
                  try {
                     if (WebDnsUtil.INSTANCE.isBinaryRes(var37)) {
                        break label136;
                     }
                  } catch (MalformedURLException var19) {
                     var39 = var19;
                     var10001 = false;
                     break label147;
                  } catch (IOException var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label135;
                  }

                  var26 = var6;

                  try {
                     if (TextUtils.isEmpty((CharSequence)var6)) {
                        var26 = Charset.defaultCharset().displayName();
                     }
                  } catch (MalformedURLException var17) {
                     var39 = var17;
                     var10001 = false;
                     break label147;
                  } catch (IOException var18) {
                     var10000 = var18;
                     var10001 = false;
                     break label135;
                  }
               }

               Map var28;
               WebResourceResponse var34;
               Iterator var38;
               try {
                  var34 = new WebResourceResponse(var37, var26, var33.getInputStream());
                  var34.setStatusCodeAndReasonPhrase(var2, var10);
                  HashMap var27 = new HashMap();
                  var28 = (Map)var27;
                  var38 = var35.iterator();
               } catch (MalformedURLException var13) {
                  var39 = var13;
                  var10001 = false;
                  break label147;
               } catch (IOException var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label135;
               }

               while(true) {
                  try {
                     if (!var38.hasNext()) {
                        break;
                     }

                     String var36 = (String)var38.next();
                     var10 = var33.getHeaderField(var36);
                     Intrinsics.checkNotNullExpressionValue(var10, "httpURLConnection.getHeaderField(key)");
                     var28.put(var36, var10);
                  } catch (MalformedURLException var15) {
                     var39 = var15;
                     var10001 = false;
                     break label147;
                  } catch (IOException var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label135;
                  }
               }

               try {
                  var34.setResponseHeaders(var28);
                  return var34;
               } catch (MalformedURLException var11) {
                  var39 = var11;
                  var10001 = false;
                  break label147;
               } catch (IOException var12) {
                  var10000 = var12;
                  var10001 = false;
               }
            }

            IOException var29 = var10000;
            var29.printStackTrace();
            return null;
         }

         MalformedURLException var30 = var39;
         var30.printStackTrace();
      }

      return null;
   }
}
