package org.jsoup.helper;

import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.net.Proxy.Type;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.jsoup.Connection;
import org.jsoup.HttpStatusException;
import org.jsoup.UncheckedIOException;
import org.jsoup.UnsupportedMimeTypeException;
import org.jsoup.internal.ConstrainableInputStream;
import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Document;
import org.jsoup.parser.Parser;
import org.jsoup.parser.TokenQueue;

public class HttpConnection implements Connection {
   public static final String CONTENT_ENCODING = "Content-Encoding";
   private static final String CONTENT_TYPE = "Content-Type";
   public static final String DEFAULT_UA = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_11_6) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/53.0.2785.143 Safari/537.36";
   private static final String DefaultUploadType = "application/octet-stream";
   private static final String FORM_URL_ENCODED = "application/x-www-form-urlencoded";
   private static final int HTTP_TEMP_REDIR = 307;
   private static final String MULTIPART_FORM_DATA = "multipart/form-data";
   private static final String USER_AGENT = "User-Agent";
   private Connection.Request req = new Request();
   private Connection.Response res = new Response();

   private HttpConnection() {
   }

   public static Connection connect(String var0) {
      HttpConnection var1 = new HttpConnection();
      var1.url(var0);
      return var1;
   }

   public static Connection connect(URL var0) {
      HttpConnection var1 = new HttpConnection();
      var1.url(var0);
      return var1;
   }

   private static String encodeMimeName(String var0) {
      return var0 == null ? null : var0.replaceAll("\"", "%22");
   }

   private static String encodeUrl(String var0) {
      String var3;
      try {
         URL var1 = new URL(var0);
         var3 = encodeUrl(var1).toExternalForm();
      } catch (Exception var2) {
         return var0;
      }

      var0 = var3;
      return var0;
   }

   static URL encodeUrl(URL var0) {
      try {
         String var1 = var0.toExternalForm().replaceAll(" ", "%20");
         URI var2 = new URI(var1);
         URL var4 = new URL(var2.toASCIIString());
         return var4;
      } catch (Exception var3) {
         return var0;
      }
   }

   private static boolean needsMultipart(Connection.Request var0) {
      Iterator var2 = var0.data().iterator();

      boolean var1;
      while(true) {
         if (var2.hasNext()) {
            if (!((Connection.KeyVal)var2.next()).hasInputStream()) {
               continue;
            }

            var1 = true;
            break;
         }

         var1 = false;
         break;
      }

      return var1;
   }

   public Connection cookie(String var1, String var2) {
      this.req.cookie(var1, var2);
      return this;
   }

   public Connection cookies(Map<String, String> var1) {
      Validate.notNull(var1, "Cookie map must not be null");
      Iterator var2 = var1.entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         this.req.cookie((String)var3.getKey(), (String)var3.getValue());
      }

      return this;
   }

   public Connection.KeyVal data(String var1) {
      Validate.notEmpty(var1, "Data key must not be empty");
      Iterator var2 = this.request().data().iterator();

      Connection.KeyVal var3;
      do {
         if (!var2.hasNext()) {
            return null;
         }

         var3 = (Connection.KeyVal)var2.next();
      } while(!var3.key().equals(var1));

      return var3;
   }

   public Connection data(String var1, String var2) {
      this.req.data(HttpConnection.KeyVal.create(var1, var2));
      return this;
   }

   public Connection data(String var1, String var2, InputStream var3) {
      this.req.data(HttpConnection.KeyVal.create(var1, var2, var3));
      return this;
   }

   public Connection data(String var1, String var2, InputStream var3, String var4) {
      this.req.data(HttpConnection.KeyVal.create(var1, var2, var3).contentType(var4));
      return this;
   }

   public Connection data(Collection<Connection.KeyVal> var1) {
      Validate.notNull(var1, "Data collection must not be null");
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         Connection.KeyVal var3 = (Connection.KeyVal)var2.next();
         this.req.data(var3);
      }

      return this;
   }

   public Connection data(Map<String, String> var1) {
      Validate.notNull(var1, "Data map must not be null");
      Iterator var2 = var1.entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         this.req.data(HttpConnection.KeyVal.create((String)var3.getKey(), (String)var3.getValue()));
      }

      return this;
   }

   public Connection data(String... var1) {
      Validate.notNull(var1, "Data key value pairs must not be null");
      int var3 = var1.length;
      int var2 = 0;
      boolean var4;
      if (var3 % 2 == 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      Validate.isTrue(var4, "Must supply an even number of key value pairs");

      while(var2 < var1.length) {
         String var5 = var1[var2];
         String var6 = var1[var2 + 1];
         Validate.notEmpty(var5, "Data key must not be empty");
         Validate.notNull(var6, "Data value must not be null");
         this.req.data(HttpConnection.KeyVal.create(var5, var6));
         var2 += 2;
      }

      return this;
   }

   public Connection.Response execute() throws IOException {
      Response var1 = HttpConnection.Response.execute(this.req);
      this.res = var1;
      return var1;
   }

   public Connection followRedirects(boolean var1) {
      this.req.followRedirects(var1);
      return this;
   }

   public Document get() throws IOException {
      this.req.method(Connection.Method.GET);
      this.execute();
      return this.res.parse();
   }

   public Connection header(String var1, String var2) {
      this.req.header(var1, var2);
      return this;
   }

   public Connection headers(Map<String, String> var1) {
      Validate.notNull(var1, "Header map must not be null");
      Iterator var2 = var1.entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         this.req.header((String)var3.getKey(), (String)var3.getValue());
      }

      return this;
   }

   public Connection ignoreContentType(boolean var1) {
      this.req.ignoreContentType(var1);
      return this;
   }

   public Connection ignoreHttpErrors(boolean var1) {
      this.req.ignoreHttpErrors(var1);
      return this;
   }

   public Connection maxBodySize(int var1) {
      this.req.maxBodySize(var1);
      return this;
   }

   public Connection method(Connection.Method var1) {
      this.req.method(var1);
      return this;
   }

   public Connection parser(Parser var1) {
      this.req.parser(var1);
      return this;
   }

   public Document post() throws IOException {
      this.req.method(Connection.Method.POST);
      this.execute();
      return this.res.parse();
   }

   public Connection postDataCharset(String var1) {
      this.req.postDataCharset(var1);
      return this;
   }

   public Connection proxy(String var1, int var2) {
      this.req.proxy(var1, var2);
      return this;
   }

   public Connection proxy(Proxy var1) {
      this.req.proxy(var1);
      return this;
   }

   public Connection referrer(String var1) {
      Validate.notNull(var1, "Referrer must not be null");
      this.req.header("Referer", var1);
      return this;
   }

   public Connection.Request request() {
      return this.req;
   }

   public Connection request(Connection.Request var1) {
      this.req = var1;
      return this;
   }

   public Connection requestBody(String var1) {
      this.req.requestBody(var1);
      return this;
   }

   public Connection.Response response() {
      return this.res;
   }

   public Connection response(Connection.Response var1) {
      this.res = var1;
      return this;
   }

   public Connection sslSocketFactory(SSLSocketFactory var1) {
      this.req.sslSocketFactory(var1);
      return this;
   }

   public Connection timeout(int var1) {
      this.req.timeout(var1);
      return this;
   }

   public Connection url(String var1) {
      Validate.notEmpty(var1, "Must supply a valid URL");

      try {
         Connection.Request var5 = this.req;
         URL var2 = new URL(encodeUrl(var1));
         var5.url(var2);
         return this;
      } catch (MalformedURLException var4) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Malformed URL: ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString(), var4);
      }
   }

   public Connection url(URL var1) {
      this.req.url(var1);
      return this;
   }

   public Connection userAgent(String var1) {
      Validate.notNull(var1, "User agent must not be null");
      this.req.header("User-Agent", var1);
      return this;
   }

   public Connection validateTLSCertificates(boolean var1) {
      this.req.validateTLSCertificates(var1);
      return this;
   }

   private abstract static class Base<T extends Connection.Base> implements Connection.Base<T> {
      Map<String, String> cookies;
      Map<String, List<String>> headers;
      Connection.Method method;
      URL url;

      private Base() {
         this.headers = new LinkedHashMap();
         this.cookies = new LinkedHashMap();
      }

      // $FF: synthetic method
      Base(Object var1) {
         this();
      }

      private static String fixHeaderEncoding(String var0) {
         try {
            byte[] var1 = var0.getBytes("ISO-8859-1");
            if (!looksLikeUtf8(var1)) {
               return var0;
            } else {
               String var3 = new String(var1, "UTF-8");
               return var3;
            }
         } catch (UnsupportedEncodingException var2) {
            return var0;
         }
      }

      private List<String> getHeadersCaseInsensitive(String var1) {
         Validate.notNull(var1);
         Iterator var2 = this.headers.entrySet().iterator();

         Map.Entry var3;
         do {
            if (!var2.hasNext()) {
               return Collections.emptyList();
            }

            var3 = (Map.Entry)var2.next();
         } while(!var1.equalsIgnoreCase((String)var3.getKey()));

         return (List)var3.getValue();
      }

      private static boolean looksLikeUtf8(byte[] var0) {
         int var1;
         int var3;
         label56: {
            var1 = var0.length;
            var3 = 3;
            if (var1 >= 3 && (var0[0] & 255) == 239) {
               boolean var5;
               if ((var0[1] & 255) == 187) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               boolean var2;
               if ((var0[2] & 255) == 191) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (var5 & var2) {
                  var1 = var3;
                  break label56;
               }
            }

            var1 = 0;
         }

         label49:
         for(int var4 = var0.length; var1 < var4; var1 = var3 + 1) {
            int var6 = var0[var1];
            if ((var6 & 128) == 0) {
               var3 = var1;
            } else {
               if ((var6 & 224) == 192) {
                  var6 = var1 + 1;
               } else if ((var6 & 240) == 224) {
                  var6 = var1 + 2;
               } else {
                  if ((var6 & 248) != 240) {
                     return false;
                  }

                  var6 = var1 + 3;
               }

               do {
                  var3 = var1;
                  if (var1 >= var6) {
                     continue label49;
                  }

                  var3 = var1 + 1;
                  var1 = var3;
               } while((var0[var3] & 192) == 128);

               return false;
            }
         }

         return true;
      }

      private Map.Entry<String, List<String>> scanHeaders(String var1) {
         var1 = Normalizer.lowerCase(var1);
         Iterator var2 = this.headers.entrySet().iterator();

         Map.Entry var3;
         do {
            if (!var2.hasNext()) {
               return null;
            }

            var3 = (Map.Entry)var2.next();
         } while(!Normalizer.lowerCase((String)var3.getKey()).equals(var1));

         return var3;
      }

      public T addHeader(String var1, String var2) {
         Validate.notEmpty(var1);
         String var3 = var2;
         if (var2 == null) {
            var3 = "";
         }

         List var4 = this.headers(var1);
         Object var5 = var4;
         if (var4.isEmpty()) {
            var5 = new ArrayList();
            this.headers.put(var1, var5);
         }

         ((List)var5).add(fixHeaderEncoding(var3));
         return this;
      }

      public String cookie(String var1) {
         Validate.notEmpty(var1, "Cookie name must not be empty");
         return (String)this.cookies.get(var1);
      }

      public T cookie(String var1, String var2) {
         Validate.notEmpty(var1, "Cookie name must not be empty");
         Validate.notNull(var2, "Cookie value must not be null");
         this.cookies.put(var1, var2);
         return this;
      }

      public Map<String, String> cookies() {
         return this.cookies;
      }

      public boolean hasCookie(String var1) {
         Validate.notEmpty(var1, "Cookie name must not be empty");
         return this.cookies.containsKey(var1);
      }

      public boolean hasHeader(String var1) {
         Validate.notEmpty(var1, "Header name must not be empty");
         boolean var2;
         if (this.getHeadersCaseInsensitive(var1).size() != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public boolean hasHeaderWithValue(String var1, String var2) {
         Validate.notEmpty(var1);
         Validate.notEmpty(var2);
         Iterator var3 = this.headers(var1).iterator();

         do {
            if (!var3.hasNext()) {
               return false;
            }
         } while(!var2.equalsIgnoreCase((String)var3.next()));

         return true;
      }

      public String header(String var1) {
         Validate.notNull(var1, "Header name must not be null");
         List var2 = this.getHeadersCaseInsensitive(var1);
         return var2.size() > 0 ? StringUtil.join((Collection)var2, ", ") : null;
      }

      public T header(String var1, String var2) {
         Validate.notEmpty(var1, "Header name must not be empty");
         this.removeHeader(var1);
         this.addHeader(var1, var2);
         return this;
      }

      public List<String> headers(String var1) {
         Validate.notEmpty(var1);
         return this.getHeadersCaseInsensitive(var1);
      }

      public Map<String, String> headers() {
         LinkedHashMap var1 = new LinkedHashMap(this.headers.size());
         Iterator var2 = this.headers.entrySet().iterator();

         while(var2.hasNext()) {
            Map.Entry var4 = (Map.Entry)var2.next();
            String var3 = (String)var4.getKey();
            List var5 = (List)var4.getValue();
            if (var5.size() > 0) {
               var1.put(var3, var5.get(0));
            }
         }

         return var1;
      }

      public T method(Connection.Method var1) {
         Validate.notNull(var1, "Method must not be null");
         this.method = var1;
         return this;
      }

      public Connection.Method method() {
         return this.method;
      }

      public Map<String, List<String>> multiHeaders() {
         return this.headers;
      }

      public T removeCookie(String var1) {
         Validate.notEmpty(var1, "Cookie name must not be empty");
         this.cookies.remove(var1);
         return this;
      }

      public T removeHeader(String var1) {
         Validate.notEmpty(var1, "Header name must not be empty");
         Map.Entry var2 = this.scanHeaders(var1);
         if (var2 != null) {
            this.headers.remove(var2.getKey());
         }

         return this;
      }

      public URL url() {
         return this.url;
      }

      public T url(URL var1) {
         Validate.notNull(var1, "URL must not be null");
         this.url = var1;
         return this;
      }
   }

   public static class KeyVal implements Connection.KeyVal {
      private String contentType;
      private String key;
      private InputStream stream;
      private String value;

      private KeyVal() {
      }

      public static KeyVal create(String var0, String var1) {
         return (new KeyVal()).key(var0).value(var1);
      }

      public static KeyVal create(String var0, String var1, InputStream var2) {
         return (new KeyVal()).key(var0).value(var1).inputStream(var2);
      }

      public String contentType() {
         return this.contentType;
      }

      public Connection.KeyVal contentType(String var1) {
         Validate.notEmpty(var1);
         this.contentType = var1;
         return this;
      }

      public boolean hasInputStream() {
         boolean var1;
         if (this.stream != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public InputStream inputStream() {
         return this.stream;
      }

      public KeyVal inputStream(InputStream var1) {
         Validate.notNull(this.value, "Data input stream must not be null");
         this.stream = var1;
         return this;
      }

      public String key() {
         return this.key;
      }

      public KeyVal key(String var1) {
         Validate.notEmpty(var1, "Data key must not be empty");
         this.key = var1;
         return this;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.key);
         var1.append("=");
         var1.append(this.value);
         return var1.toString();
      }

      public String value() {
         return this.value;
      }

      public KeyVal value(String var1) {
         Validate.notNull(var1, "Data value must not be null");
         this.value = var1;
         return this;
      }
   }

   public static class Request extends Base<Connection.Request> implements Connection.Request {
      private String body = null;
      private Collection<Connection.KeyVal> data = new ArrayList();
      private boolean followRedirects = true;
      private boolean ignoreContentType = false;
      private boolean ignoreHttpErrors = false;
      private int maxBodySizeBytes = 1048576;
      private Parser parser;
      private boolean parserDefined = false;
      private String postDataCharset = "UTF-8";
      private Proxy proxy;
      private SSLSocketFactory sslSocketFactory;
      private int timeoutMilliseconds = 30000;
      private boolean validateTSLCertificates = true;

      Request() {
         super(null);
         this.method = Connection.Method.GET;
         this.addHeader("Accept-Encoding", "gzip");
         this.addHeader("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_11_6) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/53.0.2785.143 Safari/537.36");
         this.parser = Parser.htmlParser();
      }

      public Collection<Connection.KeyVal> data() {
         return this.data;
      }

      public Request data(Connection.KeyVal var1) {
         Validate.notNull(var1, "Key val must not be null");
         this.data.add(var1);
         return this;
      }

      public Connection.Request followRedirects(boolean var1) {
         this.followRedirects = var1;
         return this;
      }

      public boolean followRedirects() {
         return this.followRedirects;
      }

      public Connection.Request ignoreContentType(boolean var1) {
         this.ignoreContentType = var1;
         return this;
      }

      public boolean ignoreContentType() {
         return this.ignoreContentType;
      }

      public Connection.Request ignoreHttpErrors(boolean var1) {
         this.ignoreHttpErrors = var1;
         return this;
      }

      public boolean ignoreHttpErrors() {
         return this.ignoreHttpErrors;
      }

      public int maxBodySize() {
         return this.maxBodySizeBytes;
      }

      public Connection.Request maxBodySize(int var1) {
         boolean var2;
         if (var1 >= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Validate.isTrue(var2, "maxSize must be 0 (unlimited) or larger");
         this.maxBodySizeBytes = var1;
         return this;
      }

      public Request parser(Parser var1) {
         this.parser = var1;
         this.parserDefined = true;
         return this;
      }

      public Parser parser() {
         return this.parser;
      }

      public String postDataCharset() {
         return this.postDataCharset;
      }

      public Connection.Request postDataCharset(String var1) {
         Validate.notNull(var1, "Charset must not be null");
         if (Charset.isSupported(var1)) {
            this.postDataCharset = var1;
            return this;
         } else {
            throw new IllegalCharsetNameException(var1);
         }
      }

      public Proxy proxy() {
         return this.proxy;
      }

      public Request proxy(String var1, int var2) {
         this.proxy = new Proxy(Type.HTTP, InetSocketAddress.createUnresolved(var1, var2));
         return this;
      }

      public Request proxy(Proxy var1) {
         this.proxy = var1;
         return this;
      }

      public String requestBody() {
         return this.body;
      }

      public Connection.Request requestBody(String var1) {
         this.body = var1;
         return this;
      }

      public SSLSocketFactory sslSocketFactory() {
         return this.sslSocketFactory;
      }

      public void sslSocketFactory(SSLSocketFactory var1) {
         this.sslSocketFactory = var1;
      }

      public int timeout() {
         return this.timeoutMilliseconds;
      }

      public Request timeout(int var1) {
         boolean var2;
         if (var1 >= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Validate.isTrue(var2, "Timeout milliseconds must be 0 (infinite) or greater");
         this.timeoutMilliseconds = var1;
         return this;
      }

      public void validateTLSCertificates(boolean var1) {
         this.validateTSLCertificates = var1;
      }

      public boolean validateTLSCertificates() {
         return this.validateTSLCertificates;
      }
   }

   public static class Response extends Base<Connection.Response> implements Connection.Response {
      private static final String LOCATION = "Location";
      private static final int MAX_REDIRECTS = 20;
      private static SSLSocketFactory sslSocketFactory;
      private static final Pattern xmlContentTypeRxp = Pattern.compile("(application|text)/\\w*\\+?xml.*");
      private InputStream bodyStream;
      private ByteBuffer byteData;
      private String charset;
      private String contentType;
      private boolean executed = false;
      private boolean inputStreamRead = false;
      private int numRedirects = 0;
      private Connection.Request req;
      private int statusCode;
      private String statusMessage;

      Response() {
         super(null);
      }

      private Response(Response var1) throws IOException {
         super(null);
         if (var1 != null) {
            int var2 = var1.numRedirects + 1;
            this.numRedirects = var2;
            if (var2 >= 20) {
               throw new IOException(String.format("Too many redirects occurred trying to load URL %s", var1.url()));
            }
         }

      }

      private static HttpURLConnection createConnection(Connection.Request var0) throws IOException {
         URLConnection var1;
         if (var0.proxy() == null) {
            var1 = var0.url().openConnection();
         } else {
            var1 = var0.url().openConnection(var0.proxy());
         }

         HttpURLConnection var6 = (HttpURLConnection)var1;
         var6.setRequestMethod(var0.method().name());
         var6.setInstanceFollowRedirects(false);
         var6.setConnectTimeout(var0.timeout());
         var6.setReadTimeout(var0.timeout() / 2);
         if (var6 instanceof HttpsURLConnection) {
            SSLSocketFactory var2 = var0.sslSocketFactory();
            if (var2 != null) {
               ((HttpsURLConnection)var6).setSSLSocketFactory(var2);
            } else if (!var0.validateTLSCertificates()) {
               initUnSecureTSL();
               HttpsURLConnection var7 = (HttpsURLConnection)var6;
               var7.setSSLSocketFactory(sslSocketFactory);
               var7.setHostnameVerifier(getInsecureVerifier());
            }
         }

         if (var0.method().hasBody()) {
            var6.setDoOutput(true);
         }

         if (var0.cookies().size() > 0) {
            var6.addRequestProperty("Cookie", getRequestCookieString(var0));
         }

         Iterator var5 = var0.multiHeaders().entrySet().iterator();

         while(var5.hasNext()) {
            Map.Entry var8 = (Map.Entry)var5.next();
            Iterator var4 = ((List)var8.getValue()).iterator();

            while(var4.hasNext()) {
               String var3 = (String)var4.next();
               var6.addRequestProperty((String)var8.getKey(), var3);
            }
         }

         return var6;
      }

      private static LinkedHashMap<String, List<String>> createHeaderMap(HttpURLConnection var0) {
         LinkedHashMap var3 = new LinkedHashMap();
         int var1 = 0;

         while(true) {
            String var4 = var0.getHeaderFieldKey(var1);
            String var6 = var0.getHeaderField(var1);
            if (var4 == null && var6 == null) {
               return var3;
            }

            int var2 = var1 + 1;
            var1 = var2;
            if (var4 != null) {
               if (var6 == null) {
                  var1 = var2;
               } else if (var3.containsKey(var4)) {
                  ((List)var3.get(var4)).add(var6);
                  var1 = var2;
               } else {
                  ArrayList var5 = new ArrayList();
                  var5.add(var6);
                  var3.put(var4, var5);
                  var1 = var2;
               }
            }
         }
      }

      static Response execute(Connection.Request var0) throws IOException {
         return execute(var0, (Response)null);
      }

      static Response execute(Connection.Request var0, Response var1) throws IOException {
         Validate.notNull(var0, "Request must not be null");
         String var7 = var0.url().getProtocol();
         if (!var7.equals("http") && !var7.equals("https")) {
            throw new MalformedURLException("Only http & https protocols supported");
         } else {
            boolean var4 = var0.method().hasBody();
            boolean var3;
            if (var0.requestBody() != null) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (!var4) {
               StringBuilder var38 = new StringBuilder();
               var38.append("Cannot set a request body for HTTP method ");
               var38.append(var0.method());
               Validate.isFalse(var3, var38.toString());
            }

            label256: {
               if (var0.data().size() > 0 && (!var4 || var3)) {
                  serialiseRequestUrl(var0);
               } else if (var4) {
                  var7 = setOutputContentType(var0);
                  break label256;
               }

               var7 = null;
            }

            long var5 = System.nanoTime();
            HttpURLConnection var8 = createConnection(var0);

            IOException var10000;
            label255: {
               boolean var10001;
               try {
                  var8.connect();
                  if (var8.getDoOutput()) {
                     writePost(var0, var8.getOutputStream(), var7);
                  }
               } catch (IOException var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label255;
               }

               int var2;
               Response var9;
               String var33;
               label244: {
                  try {
                     var2 = var8.getResponseCode();
                     var9 = new Response(var1);
                     var9.setupFromConnection(var8, var1);
                     var9.req = var0;
                     if (!var9.hasHeader("Location") || !var0.followRedirects()) {
                        break label244;
                     }
                  } catch (IOException var30) {
                     var10000 = var30;
                     var10001 = false;
                     break label255;
                  }

                  if (var2 != 307) {
                     try {
                        var0.method(Connection.Method.GET);
                        var0.data().clear();
                        var0.requestBody((String)null);
                        var0.removeHeader("Content-Type");
                     } catch (IOException var17) {
                        var10000 = var17;
                        var10001 = false;
                        break label255;
                     }
                  }

                  try {
                     var7 = var9.header("Location");
                  } catch (IOException var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label255;
                  }

                  var33 = var7;
                  if (var7 != null) {
                     label245: {
                        var33 = var7;

                        try {
                           if (!var7.startsWith("http:/")) {
                              break label245;
                           }
                        } catch (IOException var15) {
                           var10000 = var15;
                           var10001 = false;
                           break label255;
                        }

                        var33 = var7;

                        try {
                           if (var7.charAt(6) != '/') {
                              var33 = var7.substring(6);
                           }
                        } catch (IOException var14) {
                           var10000 = var14;
                           var10001 = false;
                           break label255;
                        }
                     }
                  }

                  Iterator var39;
                  try {
                     var0.url(HttpConnection.encodeUrl(StringUtil.resolve(var0.url(), var33)));
                     var39 = var9.cookies.entrySet().iterator();
                  } catch (IOException var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label255;
                  }

                  while(true) {
                     try {
                        if (!var39.hasNext()) {
                           break;
                        }

                        Map.Entry var34 = (Map.Entry)var39.next();
                        var0.cookie((String)var34.getKey(), (String)var34.getValue());
                     } catch (IOException var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label255;
                     }
                  }

                  try {
                     return execute(var0, var9);
                  } catch (IOException var11) {
                     var10000 = var11;
                     var10001 = false;
                     break label255;
                  }
               }

               if (var2 < 200 || var2 >= 400) {
                  label254: {
                     try {
                        if (var0.ignoreHttpErrors()) {
                           break label254;
                        }
                     } catch (IOException var29) {
                        var10000 = var29;
                        var10001 = false;
                        break label255;
                     }

                     try {
                        HttpStatusException var35 = new HttpStatusException("HTTP error fetching URL", var2, var0.url().toString());
                        throw var35;
                     } catch (IOException var28) {
                        var10000 = var28;
                        var10001 = false;
                        break label255;
                     }
                  }
               }

               try {
                  var33 = var9.contentType();
               } catch (IOException var27) {
                  var10000 = var27;
                  var10001 = false;
                  break label255;
               }

               label247: {
                  if (var33 != null) {
                     try {
                        if (!var0.ignoreContentType() && !var33.startsWith("text/") && !xmlContentTypeRxp.matcher(var33).matches()) {
                           break label247;
                        }
                     } catch (IOException var26) {
                        var10000 = var26;
                        var10001 = false;
                        break label255;
                     }
                  }

                  if (var33 != null) {
                     try {
                        if (xmlContentTypeRxp.matcher(var33).matches() && var0 instanceof Request && !((Request)var0).parserDefined) {
                           var0.parser(Parser.xmlParser());
                        }
                     } catch (IOException var25) {
                        var10000 = var25;
                        var10001 = false;
                        break label255;
                     }
                  }

                  label250: {
                     InputStream var36;
                     label183: {
                        label257: {
                           try {
                              var9.charset = DataUtil.getCharsetFromContentType(var9.contentType);
                              if (var8.getContentLength() == 0 || var0.method() == Connection.Method.HEAD) {
                                 break label257;
                              }

                              var9.bodyStream = null;
                              if (var8.getErrorStream() != null) {
                                 var36 = var8.getErrorStream();
                                 break label183;
                              }
                           } catch (IOException var24) {
                              var10000 = var24;
                              var10001 = false;
                              break label255;
                           }

                           try {
                              var36 = var8.getInputStream();
                              break label183;
                           } catch (IOException var22) {
                              var10000 = var22;
                              var10001 = false;
                              break label255;
                           }
                        }

                        try {
                           var9.byteData = DataUtil.emptyByteBuffer();
                           break label250;
                        } catch (IOException var19) {
                           var10000 = var19;
                           var10001 = false;
                           break label255;
                        }
                     }

                     label167: {
                        try {
                           var9.bodyStream = var36;
                           if (var9.hasHeaderWithValue("Content-Encoding", "gzip")) {
                              GZIPInputStream var37 = new GZIPInputStream(var9.bodyStream);
                              var9.bodyStream = var37;
                              break label167;
                           }
                        } catch (IOException var23) {
                           var10000 = var23;
                           var10001 = false;
                           break label255;
                        }

                        try {
                           if (var9.hasHeaderWithValue("Content-Encoding", "deflate")) {
                              var36 = var9.bodyStream;
                              Inflater var40 = new Inflater(true);
                              InflaterInputStream var10 = new InflaterInputStream(var36, var40);
                              var9.bodyStream = var10;
                           }
                        } catch (IOException var21) {
                           var10000 = var21;
                           var10001 = false;
                           break label255;
                        }
                     }

                     try {
                        var9.bodyStream = ConstrainableInputStream.wrap(var9.bodyStream, 32768, var0.maxBodySize()).timeout(var5, (long)var0.timeout());
                     } catch (IOException var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label255;
                     }
                  }

                  var9.executed = true;
                  return var9;
               }

               try {
                  UnsupportedMimeTypeException var41 = new UnsupportedMimeTypeException("Unhandled content type. Must be text/*, application/xml, or application/xhtml+xml", var33, var0.url().toString());
                  throw var41;
               } catch (IOException var18) {
                  var10000 = var18;
                  var10001 = false;
               }
            }

            IOException var32 = var10000;
            var8.disconnect();
            throw var32;
         }
      }

      private static HostnameVerifier getInsecureVerifier() {
         return new HostnameVerifier() {
            public boolean verify(String var1, SSLSession var2) {
               return true;
            }
         };
      }

      private static String getRequestCookieString(Connection.Request var0) {
         StringBuilder var2 = StringUtil.stringBuilder();
         Iterator var4 = var0.cookies().entrySet().iterator();
         boolean var1 = true;

         while(var4.hasNext()) {
            Map.Entry var3 = (Map.Entry)var4.next();
            if (!var1) {
               var2.append("; ");
            } else {
               var1 = false;
            }

            var2.append((String)var3.getKey());
            var2.append('=');
            var2.append((String)var3.getValue());
         }

         return var2.toString();
      }

      private static void initUnSecureTSL() throws IOException {
         Class var0 = Response.class;
         synchronized(var0){}

         try {
            if (sslSocketFactory == null) {
               X509TrustManager var2 = new X509TrustManager() {
                  public void checkClientTrusted(X509Certificate[] var1, String var2) {
                  }

                  public void checkServerTrusted(X509Certificate[] var1, String var2) {
                  }

                  public X509Certificate[] getAcceptedIssuers() {
                     return null;
                  }
               };

               try {
                  SSLContext var8 = SSLContext.getInstance("SSL");
                  SecureRandom var3 = new SecureRandom();
                  var8.init((KeyManager[])null, new TrustManager[]{var2}, var3);
                  sslSocketFactory = var8.getSocketFactory();
               } catch (KeyManagementException | NoSuchAlgorithmException var6) {
                  IOException var1 = new IOException("Can't create unsecure trust manager");
                  throw var1;
               }
            }
         } finally {
            ;
         }

      }

      private void prepareByteData() {
         Validate.isTrue(this.executed, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
         if (this.byteData == null) {
            Validate.isFalse(this.inputStreamRead, "Request has already been read (with .parse())");

            try {
               this.byteData = DataUtil.readToByteBuffer(this.bodyStream, this.req.maxBodySize());
            } catch (IOException var5) {
               UncheckedIOException var2 = new UncheckedIOException(var5);
               throw var2;
            } finally {
               this.inputStreamRead = true;
               this.safeClose();
            }
         }

      }

      private void safeClose() {
         InputStream var1 = this.bodyStream;
         if (var1 != null) {
            try {
               var1.close();
            } catch (IOException var4) {
            } finally {
               this.bodyStream = null;
            }
         }

      }

      private static void serialiseRequestUrl(Connection.Request var0) throws IOException {
         URL var3 = var0.url();
         StringBuilder var2 = StringUtil.stringBuilder();
         var2.append(var3.getProtocol());
         var2.append("://");
         var2.append(var3.getAuthority());
         var2.append(var3.getPath());
         var2.append("?");
         boolean var1;
         if (var3.getQuery() != null) {
            var2.append(var3.getQuery());
            var1 = false;
         } else {
            var1 = true;
         }

         Iterator var5 = var0.data().iterator();

         while(var5.hasNext()) {
            Connection.KeyVal var4 = (Connection.KeyVal)var5.next();
            Validate.isFalse(var4.hasInputStream(), "InputStream data not supported in URL query string.");
            if (!var1) {
               var2.append('&');
            } else {
               var1 = false;
            }

            var2.append(URLEncoder.encode(var4.key(), "UTF-8"));
            var2.append('=');
            var2.append(URLEncoder.encode(var4.value(), "UTF-8"));
         }

         var0.url(new URL(var2.toString()));
         var0.data().clear();
      }

      private static String setOutputContentType(Connection.Request var0) {
         String var3;
         if (!var0.hasHeader("Content-Type")) {
            if (HttpConnection.needsMultipart(var0)) {
               String var4 = DataUtil.mimeBoundary();
               StringBuilder var2 = new StringBuilder();
               var2.append("multipart/form-data; boundary=");
               var2.append(var4);
               var0.header("Content-Type", var2.toString());
               var3 = var4;
               return var3;
            }

            StringBuilder var1 = new StringBuilder();
            var1.append("application/x-www-form-urlencoded; charset=");
            var1.append(var0.postDataCharset());
            var0.header("Content-Type", var1.toString());
         }

         var3 = null;
         return var3;
      }

      private void setupFromConnection(HttpURLConnection var1, Connection.Response var2) throws IOException {
         this.method = Connection.Method.valueOf(var1.getRequestMethod());
         this.url = var1.getURL();
         this.statusCode = var1.getResponseCode();
         this.statusMessage = var1.getResponseMessage();
         this.contentType = var1.getContentType();
         this.processResponseHeaders(createHeaderMap(var1));
         if (var2 != null) {
            Iterator var4 = var2.cookies().entrySet().iterator();

            while(var4.hasNext()) {
               Map.Entry var3 = (Map.Entry)var4.next();
               if (!this.hasCookie((String)var3.getKey())) {
                  this.cookie((String)var3.getKey(), (String)var3.getValue());
               }
            }
         }

      }

      private static void writePost(Connection.Request var0, OutputStream var1, String var2) throws IOException {
         Collection var5 = var0.data();
         BufferedWriter var4 = new BufferedWriter(new OutputStreamWriter(var1, var0.postDataCharset()));
         if (var2 != null) {
            for(Iterator var10 = var5.iterator(); var10.hasNext(); var4.write("\r\n")) {
               Connection.KeyVal var6 = (Connection.KeyVal)var10.next();
               var4.write("--");
               var4.write(var2);
               var4.write("\r\n");
               var4.write("Content-Disposition: form-data; name=\"");
               var4.write(HttpConnection.encodeMimeName(var6.key()));
               var4.write("\"");
               if (var6.hasInputStream()) {
                  var4.write("; filename=\"");
                  var4.write(HttpConnection.encodeMimeName(var6.value()));
                  var4.write("\"\r\nContent-Type: ");
                  String var7;
                  if (var6.contentType() != null) {
                     var7 = var6.contentType();
                  } else {
                     var7 = "application/octet-stream";
                  }

                  var4.write(var7);
                  var4.write("\r\n\r\n");
                  var4.flush();
                  DataUtil.crossStreams(var6.inputStream(), var1);
                  var1.flush();
               } else {
                  var4.write("\r\n\r\n");
                  var4.write(var6.value());
               }
            }

            var4.write("--");
            var4.write(var2);
            var4.write("--");
         } else if (var0.requestBody() != null) {
            var4.write(var0.requestBody());
         } else {
            boolean var3 = true;
            Iterator var8 = var5.iterator();

            while(var8.hasNext()) {
               Connection.KeyVal var9 = (Connection.KeyVal)var8.next();
               if (!var3) {
                  var4.append('&');
               } else {
                  var3 = false;
               }

               var4.write(URLEncoder.encode(var9.key(), var0.postDataCharset()));
               var4.write(61);
               var4.write(URLEncoder.encode(var9.value(), var0.postDataCharset()));
            }
         }

         var4.close();
      }

      public String body() {
         this.prepareByteData();
         String var1 = this.charset;
         if (var1 == null) {
            var1 = Charset.forName("UTF-8").decode(this.byteData).toString();
         } else {
            var1 = Charset.forName(var1).decode(this.byteData).toString();
         }

         this.byteData.rewind();
         return var1;
      }

      public byte[] bodyAsBytes() {
         this.prepareByteData();
         return this.byteData.array();
      }

      public BufferedInputStream bodyStream() {
         Validate.isTrue(this.executed, "Request must be executed (with .execute(), .get(), or .post() before getting response body");
         Validate.isFalse(this.inputStreamRead, "Request has already been read");
         this.inputStreamRead = true;
         return ConstrainableInputStream.wrap(this.bodyStream, 32768, this.req.maxBodySize());
      }

      public Connection.Response bufferUp() {
         this.prepareByteData();
         return this;
      }

      public String charset() {
         return this.charset;
      }

      public Response charset(String var1) {
         this.charset = var1;
         return this;
      }

      public String contentType() {
         return this.contentType;
      }

      public Document parse() throws IOException {
         Validate.isTrue(this.executed, "Request must be executed (with .execute(), .get(), or .post() before parsing response");
         if (this.byteData != null) {
            this.bodyStream = new ByteArrayInputStream(this.byteData.array());
            this.inputStreamRead = false;
         }

         Validate.isFalse(this.inputStreamRead, "Input stream already read and parsed, cannot re-read.");
         Document var1 = DataUtil.parseInputStream(this.bodyStream, this.charset, this.url.toExternalForm(), this.req.parser());
         this.charset = var1.outputSettings().charset().name();
         this.inputStreamRead = true;
         this.safeClose();
         return var1;
      }

      void processResponseHeaders(Map<String, List<String>> var1) {
         Iterator var7 = var1.entrySet().iterator();

         while(true) {
            String var2;
            Map.Entry var3;
            do {
               if (!var7.hasNext()) {
                  return;
               }

               var3 = (Map.Entry)var7.next();
               var2 = (String)var3.getKey();
            } while(var2 == null);

            List var8 = (List)var3.getValue();
            if (var2.equalsIgnoreCase("Set-Cookie")) {
               Iterator var4 = var8.iterator();

               while(var4.hasNext()) {
                  String var5 = (String)var4.next();
                  if (var5 != null) {
                     TokenQueue var6 = new TokenQueue(var5);
                     var5 = var6.chompTo("=").trim();
                     String var10 = var6.consumeTo(";").trim();
                     if (var5.length() > 0) {
                        this.cookie(var5, var10);
                     }
                  }
               }
            }

            Iterator var9 = var8.iterator();

            while(var9.hasNext()) {
               this.addHeader(var2, (String)var9.next());
            }
         }
      }

      public int statusCode() {
         return this.statusCode;
      }

      public String statusMessage() {
         return this.statusMessage;
      }
   }
}
