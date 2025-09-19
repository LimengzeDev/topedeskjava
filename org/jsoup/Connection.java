package org.jsoup;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Proxy;
import java.net.URL;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.net.ssl.SSLSocketFactory;
import org.jsoup.nodes.Document;
import org.jsoup.parser.Parser;

public interface Connection {
   Connection cookie(String var1, String var2);

   Connection cookies(Map<String, String> var1);

   KeyVal data(String var1);

   Connection data(String var1, String var2);

   Connection data(String var1, String var2, InputStream var3);

   Connection data(String var1, String var2, InputStream var3, String var4);

   Connection data(Collection<KeyVal> var1);

   Connection data(Map<String, String> var1);

   Connection data(String... var1);

   Response execute() throws IOException;

   Connection followRedirects(boolean var1);

   Document get() throws IOException;

   Connection header(String var1, String var2);

   Connection headers(Map<String, String> var1);

   Connection ignoreContentType(boolean var1);

   Connection ignoreHttpErrors(boolean var1);

   Connection maxBodySize(int var1);

   Connection method(Method var1);

   Connection parser(Parser var1);

   Document post() throws IOException;

   Connection postDataCharset(String var1);

   Connection proxy(String var1, int var2);

   Connection proxy(Proxy var1);

   Connection referrer(String var1);

   Request request();

   Connection request(Request var1);

   Connection requestBody(String var1);

   Response response();

   Connection response(Response var1);

   Connection sslSocketFactory(SSLSocketFactory var1);

   Connection timeout(int var1);

   Connection url(String var1);

   Connection url(URL var1);

   Connection userAgent(String var1);

   Connection validateTLSCertificates(boolean var1);

   public interface Base<T extends Base> {
      T addHeader(String var1, String var2);

      String cookie(String var1);

      T cookie(String var1, String var2);

      Map<String, String> cookies();

      boolean hasCookie(String var1);

      boolean hasHeader(String var1);

      boolean hasHeaderWithValue(String var1, String var2);

      String header(String var1);

      T header(String var1, String var2);

      List<String> headers(String var1);

      Map<String, String> headers();

      T method(Method var1);

      Method method();

      Map<String, List<String>> multiHeaders();

      T removeCookie(String var1);

      T removeHeader(String var1);

      URL url();

      T url(URL var1);
   }

   public interface KeyVal {
      String contentType();

      KeyVal contentType(String var1);

      boolean hasInputStream();

      InputStream inputStream();

      KeyVal inputStream(InputStream var1);

      String key();

      KeyVal key(String var1);

      String value();

      KeyVal value(String var1);
   }

   public static enum Method {
      private static final Method[] $VALUES;
      DELETE,
      GET,
      HEAD,
      OPTIONS,
      PATCH,
      POST,
      PUT,
      TRACE;

      private final boolean hasBody;

      static {
         Method var4 = new Method("GET", 0, false);
         GET = var4;
         Method var2 = new Method("POST", 1, true);
         POST = var2;
         Method var3 = new Method("PUT", 2, true);
         PUT = var3;
         Method var5 = new Method("DELETE", 3, false);
         DELETE = var5;
         Method var0 = new Method("PATCH", 4, true);
         PATCH = var0;
         Method var6 = new Method("HEAD", 5, false);
         HEAD = var6;
         Method var7 = new Method("OPTIONS", 6, false);
         OPTIONS = var7;
         Method var1 = new Method("TRACE", 7, false);
         TRACE = var1;
         $VALUES = new Method[]{var4, var2, var3, var5, var0, var6, var7, var1};
      }

      private Method(boolean var3) {
         this.hasBody = var3;
      }

      public final boolean hasBody() {
         return this.hasBody;
      }
   }

   public interface Request extends Base<Request> {
      Collection<KeyVal> data();

      Request data(KeyVal var1);

      Request followRedirects(boolean var1);

      boolean followRedirects();

      Request ignoreContentType(boolean var1);

      boolean ignoreContentType();

      Request ignoreHttpErrors(boolean var1);

      boolean ignoreHttpErrors();

      int maxBodySize();

      Request maxBodySize(int var1);

      Request parser(Parser var1);

      Parser parser();

      String postDataCharset();

      Request postDataCharset(String var1);

      Proxy proxy();

      Request proxy(String var1, int var2);

      Request proxy(Proxy var1);

      String requestBody();

      Request requestBody(String var1);

      SSLSocketFactory sslSocketFactory();

      void sslSocketFactory(SSLSocketFactory var1);

      int timeout();

      Request timeout(int var1);

      void validateTLSCertificates(boolean var1);

      boolean validateTLSCertificates();
   }

   public interface Response extends Base<Response> {
      String body();

      byte[] bodyAsBytes();

      BufferedInputStream bodyStream();

      Response bufferUp();

      String charset();

      Response charset(String var1);

      String contentType();

      Document parse() throws IOException;

      int statusCode();

      String statusMessage();
   }
}
