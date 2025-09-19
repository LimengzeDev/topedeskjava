package retrofit2;

import java.io.IOException;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;

final class RequestBuilder {
   private static final char[] HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
   private static final String PATH_SEGMENT_ALWAYS_ENCODE_SET = " \"<>^`{}|\\?#";
   private static final Pattern PATH_TRAVERSAL = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");
   private final HttpUrl baseUrl;
   @Nullable
   private RequestBody body;
   @Nullable
   private MediaType contentType;
   @Nullable
   private FormBody.Builder formBuilder;
   private final boolean hasBody;
   private final Headers.Builder headersBuilder;
   private final String method;
   @Nullable
   private MultipartBody.Builder multipartBuilder;
   @Nullable
   private String relativeUrl;
   private final Request.Builder requestBuilder;
   @Nullable
   private HttpUrl.Builder urlBuilder;

   RequestBuilder(String var1, HttpUrl var2, @Nullable String var3, @Nullable Headers var4, @Nullable MediaType var5, boolean var6, boolean var7, boolean var8) {
      this.method = var1;
      this.baseUrl = var2;
      this.relativeUrl = var3;
      this.requestBuilder = new Request.Builder();
      this.contentType = var5;
      this.hasBody = var6;
      if (var4 != null) {
         this.headersBuilder = var4.newBuilder();
      } else {
         this.headersBuilder = new Headers.Builder();
      }

      if (var7) {
         this.formBuilder = new FormBody.Builder();
      } else if (var8) {
         MultipartBody.Builder var9 = new MultipartBody.Builder();
         this.multipartBuilder = var9;
         var9.setType(MultipartBody.FORM);
      }

   }

   private static String canonicalizeForPath(String var0, boolean var1) {
      int var3 = var0.length();
      int var2 = 0;

      String var5;
      while(true) {
         var5 = var0;
         if (var2 >= var3) {
            break;
         }

         int var4 = var0.codePointAt(var2);
         if (var4 < 32 || var4 >= 127 || " \"<>^`{}|\\?#".indexOf(var4) != -1 || !var1 && (var4 == 47 || var4 == 37)) {
            Buffer var6 = new Buffer();
            var6.writeUtf8(var0, 0, var2);
            canonicalizeForPath(var6, var0, var2, var3, var1);
            var5 = var6.readUtf8();
            break;
         }

         var2 += Character.charCount(var4);
      }

      return var5;
   }

   private static void canonicalizeForPath(Buffer var0, String var1, int var2, int var3, boolean var4) {
      Buffer var9;
      for(Buffer var8 = null; var2 < var3; var8 = var9) {
         int var6;
         label63: {
            var6 = var1.codePointAt(var2);
            if (var4) {
               var9 = var8;
               if (var6 == 9) {
                  break label63;
               }

               var9 = var8;
               if (var6 == 10) {
                  break label63;
               }

               var9 = var8;
               if (var6 == 12) {
                  break label63;
               }

               if (var6 == 13) {
                  var9 = var8;
                  break label63;
               }
            }

            if (var6 < 32 || var6 >= 127 || " \"<>^`{}|\\?#".indexOf(var6) != -1 || !var4 && (var6 == 47 || var6 == 37)) {
               Buffer var7 = var8;
               if (var8 == null) {
                  var7 = new Buffer();
               }

               var7.writeUtf8CodePoint(var6);

               while(true) {
                  var9 = var7;
                  if (var7.exhausted()) {
                     break;
                  }

                  int var5 = var7.readByte() & 255;
                  var0.writeByte(37);
                  char[] var10 = HEX_DIGITS;
                  var0.writeByte(var10[var5 >> 4 & 15]);
                  var0.writeByte(var10[var5 & 15]);
               }
            } else {
               var0.writeUtf8CodePoint(var6);
               var9 = var8;
            }
         }

         var2 += Character.charCount(var6);
      }

   }

   void addFormField(String var1, String var2, boolean var3) {
      if (var3) {
         this.formBuilder.addEncoded(var1, var2);
      } else {
         this.formBuilder.add(var1, var2);
      }

   }

   void addHeader(String var1, String var2) {
      if ("Content-Type".equalsIgnoreCase(var1)) {
         try {
            this.contentType = MediaType.get(var2);
         } catch (IllegalArgumentException var4) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Malformed content type: ");
            var5.append(var2);
            throw new IllegalArgumentException(var5.toString(), var4);
         }
      } else {
         this.headersBuilder.add(var1, var2);
      }

   }

   void addHeaders(Headers var1) {
      this.headersBuilder.addAll(var1);
   }

   void addPart(Headers var1, RequestBody var2) {
      this.multipartBuilder.addPart(var1, var2);
   }

   void addPart(MultipartBody.Part var1) {
      this.multipartBuilder.addPart(var1);
   }

   void addPathParam(String var1, String var2, boolean var3) {
      if (this.relativeUrl != null) {
         String var6 = canonicalizeForPath(var2, var3);
         String var4 = this.relativeUrl;
         StringBuilder var5 = new StringBuilder();
         var5.append("{");
         var5.append(var1);
         var5.append("}");
         var1 = var4.replace(var5.toString(), var6);
         if (!PATH_TRAVERSAL.matcher(var1).matches()) {
            this.relativeUrl = var1;
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("@Path parameters shouldn't perform path traversal ('.' or '..'): ");
            var7.append(var2);
            throw new IllegalArgumentException(var7.toString());
         }
      } else {
         throw new AssertionError();
      }
   }

   void addQueryParam(String var1, @Nullable String var2, boolean var3) {
      String var4 = this.relativeUrl;
      if (var4 != null) {
         HttpUrl.Builder var6 = this.baseUrl.newBuilder(var4);
         this.urlBuilder = var6;
         if (var6 == null) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Malformed URL. Base: ");
            var5.append(this.baseUrl);
            var5.append(", Relative: ");
            var5.append(this.relativeUrl);
            throw new IllegalArgumentException(var5.toString());
         }

         this.relativeUrl = null;
      }

      if (var3) {
         this.urlBuilder.addEncodedQueryParameter(var1, var2);
      } else {
         this.urlBuilder.addQueryParameter(var1, var2);
      }

   }

   <T> void addTag(Class<T> var1, @Nullable T var2) {
      this.requestBuilder.tag(var1, var2);
   }

   Request.Builder get() {
      HttpUrl.Builder var1 = this.urlBuilder;
      HttpUrl var2;
      if (var1 != null) {
         var2 = var1.build();
      } else {
         var2 = this.baseUrl.resolve(this.relativeUrl);
         if (var2 == null) {
            StringBuilder var9 = new StringBuilder();
            var9.append("Malformed URL. Base: ");
            var9.append(this.baseUrl);
            var9.append(", Relative: ");
            var9.append(this.relativeUrl);
            throw new IllegalArgumentException(var9.toString());
         }
      }

      RequestBody var3 = this.body;
      Object var5 = var3;
      if (var3 == null) {
         FormBody.Builder var6 = this.formBuilder;
         if (var6 != null) {
            var5 = var6.build();
         } else {
            MultipartBody.Builder var7 = this.multipartBuilder;
            if (var7 != null) {
               var5 = var7.build();
            } else {
               var5 = var3;
               if (this.hasBody) {
                  var5 = RequestBody.create((MediaType)null, (byte[])(new byte[0]));
               }
            }
         }
      }

      MediaType var4 = this.contentType;
      Object var8 = var5;
      if (var4 != null) {
         if (var5 != null) {
            var8 = new ContentTypeOverridingRequestBody((RequestBody)var5, var4);
         } else {
            this.headersBuilder.add("Content-Type", var4.toString());
            var8 = var5;
         }
      }

      return this.requestBuilder.url(var2).headers(this.headersBuilder.build()).method(this.method, (RequestBody)var8);
   }

   void setBody(RequestBody var1) {
      this.body = var1;
   }

   void setRelativeUrl(Object var1) {
      this.relativeUrl = var1.toString();
   }

   private static class ContentTypeOverridingRequestBody extends RequestBody {
      private final MediaType contentType;
      private final RequestBody delegate;

      ContentTypeOverridingRequestBody(RequestBody var1, MediaType var2) {
         this.delegate = var1;
         this.contentType = var2;
      }

      public long contentLength() throws IOException {
         return this.delegate.contentLength();
      }

      public MediaType contentType() {
         return this.contentType;
      }

      public void writeTo(BufferedSink var1) throws IOException {
         this.delegate.writeTo(var1);
      }
   }
}
