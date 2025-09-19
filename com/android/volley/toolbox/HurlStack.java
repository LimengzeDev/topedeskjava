package com.android.volley.toolbox;

import com.android.volley.AuthFailureError;
import com.android.volley.Header;
import com.android.volley.Request;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

public class HurlStack extends BaseHttpStack {
   private static final int HTTP_CONTINUE = 100;
   private final SSLSocketFactory mSslSocketFactory;
   private final UrlRewriter mUrlRewriter;

   public HurlStack() {
      this((UrlRewriter)null);
   }

   public HurlStack(UrlRewriter var1) {
      this(var1, (SSLSocketFactory)null);
   }

   public HurlStack(UrlRewriter var1, SSLSocketFactory var2) {
      this.mUrlRewriter = var1;
      this.mSslSocketFactory = var2;
   }

   private void addBody(HttpURLConnection var1, Request<?> var2, byte[] var3) throws IOException {
      var1.setDoOutput(true);
      if (!var1.getRequestProperties().containsKey("Content-Type")) {
         var1.setRequestProperty("Content-Type", var2.getBodyContentType());
      }

      DataOutputStream var4 = new DataOutputStream(this.createOutputStream(var2, var1, var3.length));
      var4.write(var3);
      var4.close();
   }

   private void addBodyIfExists(HttpURLConnection var1, Request<?> var2) throws IOException, AuthFailureError {
      byte[] var3 = var2.getBody();
      if (var3 != null) {
         this.addBody(var1, var2, var3);
      }

   }

   static List<Header> convertHeaders(Map<String, List<String>> var0) {
      ArrayList var1 = new ArrayList(var0.size());
      Iterator var4 = var0.entrySet().iterator();

      while(true) {
         Map.Entry var5;
         do {
            if (!var4.hasNext()) {
               return var1;
            }

            var5 = (Map.Entry)var4.next();
         } while(var5.getKey() == null);

         Iterator var2 = ((List)var5.getValue()).iterator();

         while(var2.hasNext()) {
            String var3 = (String)var2.next();
            var1.add(new Header((String)var5.getKey(), var3));
         }
      }
   }

   private static boolean hasResponseBody(int var0, int var1) {
      boolean var2;
      if (var0 != 4 && (100 > var1 || var1 >= 200) && var1 != 204 && var1 != 304) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static InputStream inputStreamFromConnection(HttpURLConnection var0) {
      InputStream var1;
      InputStream var3;
      try {
         var1 = var0.getInputStream();
      } catch (IOException var2) {
         var3 = var0.getErrorStream();
         return var3;
      }

      var3 = var1;
      return var3;
   }

   private HttpURLConnection openConnection(URL var1, Request<?> var2) throws IOException {
      HttpURLConnection var4 = this.createConnection(var1);
      int var3 = var2.getTimeoutMs();
      var4.setConnectTimeout(var3);
      var4.setReadTimeout(var3);
      var4.setUseCaches(false);
      var4.setDoInput(true);
      if ("https".equals(var1.getProtocol())) {
         SSLSocketFactory var5 = this.mSslSocketFactory;
         if (var5 != null) {
            ((HttpsURLConnection)var4).setSSLSocketFactory(var5);
         }
      }

      return var4;
   }

   protected HttpURLConnection createConnection(URL var1) throws IOException {
      HttpURLConnection var2 = (HttpURLConnection)var1.openConnection();
      var2.setInstanceFollowRedirects(HttpURLConnection.getFollowRedirects());
      return var2;
   }

   protected InputStream createInputStream(Request<?> var1, HttpURLConnection var2) {
      return new UrlConnectionInputStream(var2);
   }

   protected OutputStream createOutputStream(Request<?> var1, HttpURLConnection var2, int var3) throws IOException {
      return var2.getOutputStream();
   }

   public HttpResponse executeRequest(Request<?> var1, Map<String, String> var2) throws IOException, AuthFailureError {
      String var6 = var1.getUrl();
      HashMap var7 = new HashMap();
      var7.putAll(var2);
      var7.putAll(var1.getHeaders());
      UrlRewriter var8 = this.mUrlRewriter;
      String var168 = var6;
      if (var8 != null) {
         var168 = var8.rewriteUrl(var6);
         if (var168 == null) {
            StringBuilder var169 = new StringBuilder();
            var169.append("URL blocked by rewriter: ");
            var169.append(var6);
            throw new IOException(var169.toString());
         }
      }

      HttpURLConnection var170 = this.openConnection(new URL(var168), var1);
      boolean var4 = false;
      boolean var3 = var4;

      Throwable var10000;
      label1461: {
         boolean var10001;
         Iterator var171;
         try {
            var171 = var7.keySet().iterator();
         } catch (Throwable var163) {
            var10000 = var163;
            var10001 = false;
            break label1461;
         }

         while(true) {
            var3 = var4;

            label1468: {
               try {
                  if (!var171.hasNext()) {
                     break label1468;
                  }
               } catch (Throwable var164) {
                  var10000 = var164;
                  var10001 = false;
                  break;
               }

               var3 = var4;

               String var172;
               try {
                  var172 = (String)var171.next();
               } catch (Throwable var162) {
                  var10000 = var162;
                  var10001 = false;
                  break;
               }

               var3 = var4;

               try {
                  var170.setRequestProperty(var172, (String)var7.get(var172));
                  continue;
               } catch (Throwable var161) {
                  var10000 = var161;
                  var10001 = false;
                  break;
               }
            }

            var3 = var4;

            try {
               this.setConnectionParametersForRequest(var170, var1);
            } catch (Throwable var160) {
               var10000 = var160;
               var10001 = false;
               break;
            }

            var3 = var4;

            int var5;
            try {
               var5 = var170.getResponseCode();
            } catch (Throwable var159) {
               var10000 = var159;
               var10001 = false;
               break;
            }

            if (var5 != -1) {
               var3 = var4;

               label1470: {
                  try {
                     if (!hasResponseBody(var1.getMethod(), var5)) {
                        break label1470;
                     }
                  } catch (Throwable var155) {
                     var10000 = var155;
                     var10001 = false;
                     break;
                  }

                  var3 = true;

                  try {
                     return new HttpResponse(var5, convertHeaders(var170.getHeaderFields()), var170.getContentLength(), this.createInputStream(var1, var170));
                  } catch (Throwable var154) {
                     var10000 = var154;
                     var10001 = false;
                     break;
                  }
               }

               var3 = var4;

               HttpResponse var165;
               try {
                  var165 = new HttpResponse(var5, convertHeaders(var170.getHeaderFields()));
               } catch (Throwable var153) {
                  var10000 = var153;
                  var10001 = false;
                  break;
               }

               var170.disconnect();
               return var165;
            } else {
               var3 = var4;

               IOException var166;
               try {
                  var166 = new IOException;
               } catch (Throwable var158) {
                  var10000 = var158;
                  var10001 = false;
                  break;
               }

               var3 = var4;

               try {
                  var166.<init>("Could not retrieve response code from HttpUrlConnection.");
               } catch (Throwable var157) {
                  var10000 = var157;
                  var10001 = false;
                  break;
               }

               var3 = var4;

               try {
                  throw var166;
               } catch (Throwable var156) {
                  var10000 = var156;
                  var10001 = false;
                  break;
               }
            }
         }
      }

      Throwable var167 = var10000;
      if (!var3) {
         var170.disconnect();
      }

      throw var167;
   }

   void setConnectionParametersForRequest(HttpURLConnection var1, Request<?> var2) throws IOException, AuthFailureError {
      switch (var2.getMethod()) {
         case -1:
            byte[] var3 = var2.getPostBody();
            if (var3 != null) {
               var1.setRequestMethod("POST");
               this.addBody(var1, var2, var3);
            }
            break;
         case 0:
            var1.setRequestMethod("GET");
            break;
         case 1:
            var1.setRequestMethod("POST");
            this.addBodyIfExists(var1, var2);
            break;
         case 2:
            var1.setRequestMethod("PUT");
            this.addBodyIfExists(var1, var2);
            break;
         case 3:
            var1.setRequestMethod("DELETE");
            break;
         case 4:
            var1.setRequestMethod("HEAD");
            break;
         case 5:
            var1.setRequestMethod("OPTIONS");
            break;
         case 6:
            var1.setRequestMethod("TRACE");
            break;
         case 7:
            var1.setRequestMethod("PATCH");
            this.addBodyIfExists(var1, var2);
            break;
         default:
            throw new IllegalStateException("Unknown method type.");
      }

   }

   static class UrlConnectionInputStream extends FilterInputStream {
      private final HttpURLConnection mConnection;

      UrlConnectionInputStream(HttpURLConnection var1) {
         super(HurlStack.inputStreamFromConnection(var1));
         this.mConnection = var1;
      }

      public void close() throws IOException {
         super.close();
         this.mConnection.disconnect();
      }
   }

   public interface UrlRewriter extends com.android.volley.toolbox.UrlRewriter {
   }
}
