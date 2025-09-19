package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.codec.UnsupportedValueConverter;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.DefaultHttpRequest;
import io.netty.handler.codec.http.DefaultHttpResponse;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpScheme;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.URI;
import java.util.Iterator;
import java.util.Map;

public final class HttpConversionUtil {
   private static final AsciiString EMPTY_REQUEST_PATH;
   private static final CharSequenceMap<AsciiString> HTTP_TO_HTTP2_HEADER_BLACKLIST;
   public static final HttpMethod OUT_OF_MESSAGE_SEQUENCE_METHOD;
   public static final String OUT_OF_MESSAGE_SEQUENCE_PATH = "";
   public static final HttpResponseStatus OUT_OF_MESSAGE_SEQUENCE_RETURN_CODE;

   static {
      CharSequenceMap var0 = new CharSequenceMap();
      HTTP_TO_HTTP2_HEADER_BLACKLIST = var0;
      var0.add(HttpHeaderNames.CONNECTION, AsciiString.EMPTY_STRING);
      var0.add(HttpHeaderNames.KEEP_ALIVE, AsciiString.EMPTY_STRING);
      var0.add(HttpHeaderNames.PROXY_CONNECTION, AsciiString.EMPTY_STRING);
      var0.add(HttpHeaderNames.TRANSFER_ENCODING, AsciiString.EMPTY_STRING);
      var0.add(HttpHeaderNames.HOST, AsciiString.EMPTY_STRING);
      var0.add(HttpHeaderNames.UPGRADE, AsciiString.EMPTY_STRING);
      var0.add(HttpConversionUtil.ExtensionHeaderNames.STREAM_ID.text(), AsciiString.EMPTY_STRING);
      var0.add(HttpConversionUtil.ExtensionHeaderNames.SCHEME.text(), AsciiString.EMPTY_STRING);
      var0.add(HttpConversionUtil.ExtensionHeaderNames.PATH.text(), AsciiString.EMPTY_STRING);
      OUT_OF_MESSAGE_SEQUENCE_METHOD = HttpMethod.OPTIONS;
      OUT_OF_MESSAGE_SEQUENCE_RETURN_CODE = HttpResponseStatus.OK;
      EMPTY_REQUEST_PATH = AsciiString.cached("/");
   }

   private HttpConversionUtil() {
   }

   public static void addHttp2ToHttpHeaders(int var0, Http2Headers var1, FullHttpMessage var2, boolean var3) throws Http2Exception {
      HttpHeaders var4;
      if (var3) {
         var4 = var2.trailingHeaders();
      } else {
         var4 = var2.headers();
      }

      addHttp2ToHttpHeaders(var0, var1, var4, var2.protocolVersion(), var3, var2 instanceof HttpRequest);
   }

   public static void addHttp2ToHttpHeaders(int param0, Http2Headers param1, HttpHeaders param2, HttpVersion param3, boolean param4, boolean param5) throws Http2Exception {
      // $FF: Couldn't be decompiled
   }

   public static HttpResponseStatus parseStatus(CharSequence var0) throws Http2Exception {
      Http2Exception var6;
      try {
         try {
            HttpResponseStatus var1 = HttpResponseStatus.parseLine(var0);
            if (var1 != HttpResponseStatus.SWITCHING_PROTOCOLS) {
               return var1;
            }

            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Invalid HTTP/2 status code '%d'", var1.code());
         } catch (Http2Exception var4) {
            var6 = var4;
         }
      } catch (Throwable var5) {
         throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, var5, "Unrecognized HTTP status code '%s' encountered in translation to HTTP/1.x", var0);
      }

      throw var6;
   }

   static void setHttp2Authority(String var0, Http2Headers var1) {
      if (var0 != null) {
         if (var0.isEmpty()) {
            var1.authority(AsciiString.EMPTY_STRING);
         } else {
            int var2 = var0.indexOf(64) + 1;
            int var3 = var0.length() - var2;
            if (var3 == 0) {
               StringBuilder var4 = new StringBuilder();
               var4.append("authority: ");
               var4.append(var0);
               throw new IllegalArgumentException(var4.toString());
            }

            var1.authority(new AsciiString(var0, var2, var3));
         }
      }

   }

   private static void setHttp2Scheme(HttpHeaders var0, URI var1, Http2Headers var2) {
      String var3 = var1.getScheme();
      if (var3 != null) {
         var2.scheme(new AsciiString(var3));
      } else {
         String var4 = var0.get((CharSequence)HttpConversionUtil.ExtensionHeaderNames.SCHEME.text());
         if (var4 != null) {
            var2.scheme(AsciiString.of(var4));
         } else {
            if (var1.getPort() == HttpScheme.HTTPS.port()) {
               var2.scheme(HttpScheme.HTTPS.name());
            } else {
               if (var1.getPort() != HttpScheme.HTTP.port()) {
                  throw new IllegalArgumentException(":scheme must be specified. see https://tools.ietf.org/html/rfc7540#section-8.1.2.3");
               }

               var2.scheme(HttpScheme.HTTP.name());
            }

         }
      }
   }

   public static FullHttpRequest toFullHttpRequest(int var0, Http2Headers var1, ByteBufAllocator var2, boolean var3) throws Http2Exception {
      CharSequence var5 = (CharSequence)ObjectUtil.checkNotNull(var1.method(), "method header cannot be null in conversion to HTTP/1.x");
      CharSequence var4 = (CharSequence)ObjectUtil.checkNotNull(var1.path(), "path header cannot be null in conversion to HTTP/1.x");
      DefaultFullHttpRequest var11 = new DefaultFullHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.valueOf(var5.toString()), var4.toString(), var2.buffer(), var3);

      Http2Exception var10;
      try {
         try {
            addHttp2ToHttpHeaders(var0, var1, var11, false);
            return var11;
         } catch (Http2Exception var8) {
            var10 = var8;
         }
      } catch (Throwable var9) {
         var11.release();
         throw Http2Exception.streamError(var0, Http2Error.PROTOCOL_ERROR, var9, "HTTP/2 to HTTP/1.x headers conversion error");
      }

      var11.release();
      throw var10;
   }

   public static FullHttpResponse toFullHttpResponse(int var0, Http2Headers var1, ByteBufAllocator var2, boolean var3) throws Http2Exception {
      HttpResponseStatus var4 = parseStatus(var1.status());
      DefaultFullHttpResponse var10 = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, var4, var2.buffer(), var3);

      Http2Exception var9;
      try {
         try {
            addHttp2ToHttpHeaders(var0, var1, var10, false);
            return var10;
         } catch (Http2Exception var7) {
            var9 = var7;
         }
      } catch (Throwable var8) {
         var10.release();
         throw Http2Exception.streamError(var0, Http2Error.PROTOCOL_ERROR, var8, "HTTP/2 to HTTP/1.x headers conversion error");
      }

      var10.release();
      throw var9;
   }

   public static Http2Headers toHttp2Headers(HttpHeaders var0, boolean var1) {
      if (var0.isEmpty()) {
         return EmptyHttp2Headers.INSTANCE;
      } else {
         DefaultHttp2Headers var2 = new DefaultHttp2Headers(var1, var0.size());
         toHttp2Headers(var0, var2);
         return var2;
      }
   }

   public static Http2Headers toHttp2Headers(HttpMessage var0, boolean var1) {
      HttpHeaders var4 = var0.headers();
      DefaultHttp2Headers var3 = new DefaultHttp2Headers(var1, var4.size());
      if (var0 instanceof HttpRequest) {
         HttpRequest var6 = (HttpRequest)var0;
         URI var5 = URI.create(var6.uri());
         var3.path(toHttp2Path(var5));
         var3.method(var6.method().asciiName());
         setHttp2Scheme(var4, var5, var3);
         if (!HttpUtil.isOriginForm(var5) && !HttpUtil.isAsteriskForm(var5)) {
            String var7;
            label18: {
               String var2 = var4.getAsString(HttpHeaderNames.HOST);
               if (var2 != null) {
                  var7 = var2;
                  if (!var2.isEmpty()) {
                     break label18;
                  }
               }

               var7 = var5.getAuthority();
            }

            setHttp2Authority(var7, var3);
         }
      } else if (var0 instanceof HttpResponse) {
         var3.status(((HttpResponse)var0).status().codeAsText());
      }

      toHttp2Headers(var4, var3);
      return var3;
   }

   public static void toHttp2Headers(HttpHeaders var0, Http2Headers var1) {
      Iterator var6 = var0.iteratorCharSequence();
      CharSequenceMap var7 = toLowercaseMap(var0.valueCharSequenceIterator(HttpHeaderNames.CONNECTION), 8);

      while(true) {
         while(true) {
            while(true) {
               AsciiString var8;
               Map.Entry var15;
               do {
                  do {
                     if (!var6.hasNext()) {
                        return;
                     }

                     var15 = (Map.Entry)var6.next();
                     var8 = AsciiString.of((CharSequence)var15.getKey()).toLowerCase();
                  } while(HTTP_TO_HTTP2_HEADER_BLACKLIST.contains(var8));
               } while(var7.contains(var8));

               if (!var8.contentEqualsIgnoreCase(HttpHeaderNames.TE)) {
                  if (var8.contentEqualsIgnoreCase(HttpHeaderNames.COOKIE)) {
                     AsciiString var16 = AsciiString.of((CharSequence)var15.getValue());

                     Exception var10000;
                     label98: {
                        int var3;
                        boolean var10001;
                        try {
                           var3 = var16.forEachByte(ByteProcessor.FIND_SEMI_COLON);
                        } catch (Exception var12) {
                           var10000 = var12;
                           var10001 = false;
                           break label98;
                        }

                        if (var3 == -1) {
                           try {
                              var1.add(HttpHeaderNames.COOKIE, var16);
                              continue;
                           } catch (Exception var10) {
                              var10000 = var10;
                              var10001 = false;
                           }
                        } else {
                           label100: {
                              int var2 = 0;

                              int var4;
                              int var5;
                              do {
                                 try {
                                    var1.add(HttpHeaderNames.COOKIE, var16.subSequence(var2, var3, false));
                                 } catch (Exception var11) {
                                    var10000 = var11;
                                    var10001 = false;
                                    break label100;
                                 }

                                 var4 = var3 + 2;

                                 try {
                                    if (var4 >= var16.length()) {
                                       break;
                                    }

                                    var5 = var16.forEachByte(var4, var16.length() - var4, ByteProcessor.FIND_SEMI_COLON);
                                 } catch (Exception var14) {
                                    var10000 = var14;
                                    var10001 = false;
                                    break label100;
                                 }

                                 var3 = var5;
                                 var2 = var4;
                              } while(var5 != -1);

                              try {
                                 if (var4 < var16.length()) {
                                    var1.add(HttpHeaderNames.COOKIE, var16.subSequence(var4, var16.length(), false));
                                    continue;
                                 }
                              } catch (Exception var13) {
                                 var10000 = var13;
                                 var10001 = false;
                                 break label100;
                              }

                              try {
                                 StringBuilder var19 = new StringBuilder();
                                 var19.append("cookie value is of unexpected format: ");
                                 var19.append(var16);
                                 IllegalArgumentException var18 = new IllegalArgumentException(var19.toString());
                                 throw var18;
                              } catch (Exception var9) {
                                 var10000 = var9;
                                 var10001 = false;
                              }
                           }
                        }
                     }

                     Exception var17 = var10000;
                     throw new IllegalStateException(var17);
                  } else {
                     var1.add(var8, var15.getValue());
                  }
               } else {
                  toHttp2HeadersFilterTE(var15, var1);
               }
            }
         }
      }
   }

   private static void toHttp2HeadersFilterTE(Map.Entry<CharSequence, CharSequence> var0, Http2Headers var1) {
      if (AsciiString.indexOf((CharSequence)var0.getValue(), ',', 0) == -1) {
         if (AsciiString.contentEqualsIgnoreCase(AsciiString.trim((CharSequence)var0.getValue()), HttpHeaderValues.TRAILERS)) {
            var1.add(HttpHeaderNames.TE, HttpHeaderValues.TRAILERS);
         }
      } else {
         Iterator var2 = StringUtil.unescapeCsvFields((CharSequence)var0.getValue()).iterator();

         while(var2.hasNext()) {
            if (AsciiString.contentEqualsIgnoreCase(AsciiString.trim((CharSequence)var2.next()), HttpHeaderValues.TRAILERS)) {
               var1.add(HttpHeaderNames.TE, HttpHeaderValues.TRAILERS);
               break;
            }
         }
      }

   }

   private static AsciiString toHttp2Path(URI var0) {
      StringBuilder var1 = new StringBuilder(StringUtil.length(var0.getRawPath()) + StringUtil.length(var0.getRawQuery()) + StringUtil.length(var0.getRawFragment()) + 2);
      if (!StringUtil.isNullOrEmpty(var0.getRawPath())) {
         var1.append(var0.getRawPath());
      }

      if (!StringUtil.isNullOrEmpty(var0.getRawQuery())) {
         var1.append('?');
         var1.append(var0.getRawQuery());
      }

      if (!StringUtil.isNullOrEmpty(var0.getRawFragment())) {
         var1.append('#');
         var1.append(var0.getRawFragment());
      }

      String var2 = var1.toString();
      AsciiString var3;
      if (var2.isEmpty()) {
         var3 = EMPTY_REQUEST_PATH;
      } else {
         var3 = new AsciiString(var2);
      }

      return var3;
   }

   public static HttpRequest toHttpRequest(int var0, Http2Headers var1, boolean var2) throws Http2Exception {
      CharSequence var4 = (CharSequence)ObjectUtil.checkNotNull(var1.method(), "method header cannot be null in conversion to HTTP/1.x");
      CharSequence var3 = (CharSequence)ObjectUtil.checkNotNull(var1.path(), "path header cannot be null in conversion to HTTP/1.x");
      DefaultHttpRequest var10 = new DefaultHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.valueOf(var4.toString()), var3.toString(), var2);

      Http2Exception var9;
      try {
         try {
            addHttp2ToHttpHeaders(var0, var1, var10.headers(), var10.protocolVersion(), false, true);
            return var10;
         } catch (Http2Exception var7) {
            var9 = var7;
         }
      } catch (Throwable var8) {
         throw Http2Exception.streamError(var0, Http2Error.PROTOCOL_ERROR, var8, "HTTP/2 to HTTP/1.x headers conversion error");
      }

      throw var9;
   }

   public static HttpResponse toHttpResponse(int var0, Http2Headers var1, boolean var2) throws Http2Exception {
      HttpResponseStatus var3 = parseStatus(var1.status());
      DefaultHttpResponse var9 = new DefaultHttpResponse(HttpVersion.HTTP_1_1, var3, var2);

      Http2Exception var8;
      try {
         try {
            addHttp2ToHttpHeaders(var0, var1, var9.headers(), var9.protocolVersion(), false, true);
            return var9;
         } catch (Http2Exception var6) {
            var8 = var6;
         }
      } catch (Throwable var7) {
         throw Http2Exception.streamError(var0, Http2Error.PROTOCOL_ERROR, var7, "HTTP/2 to HTTP/1.x headers conversion error");
      }

      throw var8;
   }

   private static CharSequenceMap<AsciiString> toLowercaseMap(Iterator<? extends CharSequence> var0, int var1) {
      CharSequenceMap var5 = new CharSequenceMap(true, UnsupportedValueConverter.instance(), var1);

      while(var0.hasNext()) {
         AsciiString var6 = AsciiString.of((CharSequence)var0.next()).toLowerCase();

         Exception var10000;
         label56: {
            int var2;
            boolean var10001;
            try {
               var2 = var6.forEachByte(ByteProcessor.FIND_COMMA);
            } catch (Exception var11) {
               var10000 = var11;
               var10001 = false;
               break label56;
            }

            if (var2 != -1) {
               label64: {
                  var1 = 0;

                  int var3;
                  int var4;
                  do {
                     try {
                        var5.add(var6.subSequence(var1, var2, false).trim(), AsciiString.EMPTY_STRING);
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label64;
                     }

                     var4 = var2 + 1;

                     try {
                        if (var4 >= var6.length()) {
                           break;
                        }

                        var3 = var6.forEachByte(var4, var6.length() - var4, ByteProcessor.FIND_COMMA);
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label64;
                     }

                     var2 = var3;
                     var1 = var4;
                  } while(var3 != -1);

                  try {
                     var5.add(var6.subSequence(var4, var6.length(), false).trim(), AsciiString.EMPTY_STRING);
                     continue;
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                  }
               }
            } else {
               try {
                  var5.add(var6.trim(), AsciiString.EMPTY_STRING);
                  continue;
               } catch (Exception var10) {
                  var10000 = var10;
                  var10001 = false;
               }
            }
         }

         Exception var12 = var10000;
         throw new IllegalStateException(var12);
      }

      return var5;
   }

   public static enum ExtensionHeaderNames {
      private static final ExtensionHeaderNames[] $VALUES;
      PATH,
      SCHEME,
      STREAM_DEPENDENCY_ID,
      STREAM_ID,
      STREAM_PROMISE_ID,
      STREAM_WEIGHT;

      private final AsciiString text;

      static {
         ExtensionHeaderNames var0 = new ExtensionHeaderNames("STREAM_ID", 0, "x-http2-stream-id");
         STREAM_ID = var0;
         ExtensionHeaderNames var4 = new ExtensionHeaderNames("SCHEME", 1, "x-http2-scheme");
         SCHEME = var4;
         ExtensionHeaderNames var5 = new ExtensionHeaderNames("PATH", 2, "x-http2-path");
         PATH = var5;
         ExtensionHeaderNames var1 = new ExtensionHeaderNames("STREAM_PROMISE_ID", 3, "x-http2-stream-promise-id");
         STREAM_PROMISE_ID = var1;
         ExtensionHeaderNames var2 = new ExtensionHeaderNames("STREAM_DEPENDENCY_ID", 4, "x-http2-stream-dependency-id");
         STREAM_DEPENDENCY_ID = var2;
         ExtensionHeaderNames var3 = new ExtensionHeaderNames("STREAM_WEIGHT", 5, "x-http2-stream-weight");
         STREAM_WEIGHT = var3;
         $VALUES = new ExtensionHeaderNames[]{var0, var4, var5, var1, var2, var3};
      }

      private ExtensionHeaderNames(String var3) {
         this.text = AsciiString.cached(var3);
      }

      public AsciiString text() {
         return this.text;
      }
   }

   private static final class Http2ToHttpHeaderTranslator {
      private static final CharSequenceMap<AsciiString> REQUEST_HEADER_TRANSLATIONS;
      private static final CharSequenceMap<AsciiString> RESPONSE_HEADER_TRANSLATIONS;
      private final HttpHeaders output;
      private final int streamId;
      private final CharSequenceMap<AsciiString> translations;

      static {
         CharSequenceMap var0 = new CharSequenceMap();
         REQUEST_HEADER_TRANSLATIONS = var0;
         CharSequenceMap var1 = new CharSequenceMap();
         RESPONSE_HEADER_TRANSLATIONS = var1;
         var1.add(Http2Headers.PseudoHeaderName.AUTHORITY.value(), HttpHeaderNames.HOST);
         var1.add(Http2Headers.PseudoHeaderName.SCHEME.value(), HttpConversionUtil.ExtensionHeaderNames.SCHEME.text());
         var0.add(var1);
         var1.add(Http2Headers.PseudoHeaderName.PATH.value(), HttpConversionUtil.ExtensionHeaderNames.PATH.text());
      }

      Http2ToHttpHeaderTranslator(int var1, HttpHeaders var2, boolean var3) {
         this.streamId = var1;
         this.output = var2;
         CharSequenceMap var4;
         if (var3) {
            var4 = REQUEST_HEADER_TRANSLATIONS;
         } else {
            var4 = RESPONSE_HEADER_TRANSLATIONS;
         }

         this.translations = var4;
      }

      public void translate(Map.Entry<CharSequence, CharSequence> var1) throws Http2Exception {
         CharSequence var3 = (CharSequence)var1.getKey();
         CharSequence var2 = (CharSequence)var1.getValue();
         AsciiString var6 = (AsciiString)this.translations.get(var3);
         if (var6 != null) {
            this.output.add((CharSequence)var6, (Object)AsciiString.of(var2));
         } else if (!Http2Headers.PseudoHeaderName.isPseudoHeader(var3)) {
            if (var3.length() == 0 || var3.charAt(0) == ':') {
               throw Http2Exception.streamError(this.streamId, Http2Error.PROTOCOL_ERROR, "Invalid HTTP/2 header '%s' encountered in translation to HTTP/1.x", var3);
            }

            if (HttpHeaderNames.COOKIE.equals(var3)) {
               String var5 = this.output.get((CharSequence)HttpHeaderNames.COOKIE);
               HttpHeaders var9 = this.output;
               AsciiString var4 = HttpHeaderNames.COOKIE;
               Object var7 = var2;
               if (var5 != null) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append(var5);
                  var8.append("; ");
                  var8.append(var2);
                  var7 = var8.toString();
               }

               var9.set((CharSequence)var4, (Object)var7);
            } else {
               this.output.add((CharSequence)var3, (Object)var2);
            }
         }

      }
   }
}
