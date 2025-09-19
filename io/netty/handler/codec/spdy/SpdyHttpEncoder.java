package io.netty.handler.codec.spdy;

import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.handler.codec.UnsupportedMessageTypeException;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.HttpContent;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.HttpObject;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.AsciiString;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class SpdyHttpEncoder extends MessageToMessageEncoder<HttpObject> {
   private int currentStreamId;
   private final boolean headersToLowerCase;
   private final boolean validateHeaders;

   public SpdyHttpEncoder(SpdyVersion var1) {
      this(var1, true, true);
   }

   public SpdyHttpEncoder(SpdyVersion var1, boolean var2, boolean var3) {
      Objects.requireNonNull(var1, "version");
      this.headersToLowerCase = var2;
      this.validateHeaders = var3;
   }

   private SpdyHeadersFrame createHeadersFrame(HttpResponse var1) throws Exception {
      HttpHeaders var4 = var1.headers();
      int var2 = var4.getInt(SpdyHttpHeaders.Names.STREAM_ID);
      var4.remove((CharSequence)SpdyHttpHeaders.Names.STREAM_ID);
      var4.remove((CharSequence)HttpHeaderNames.CONNECTION);
      var4.remove("Keep-Alive");
      var4.remove("Proxy-Connection");
      var4.remove((CharSequence)HttpHeaderNames.TRANSFER_ENCODING);
      Object var3;
      if (SpdyCodecUtil.isServerId(var2)) {
         var3 = new DefaultSpdyHeadersFrame(var2, this.validateHeaders);
      } else {
         var3 = new DefaultSpdySynReplyFrame(var2, this.validateHeaders);
      }

      SpdyHeaders var5 = ((SpdyHeadersFrame)var3).headers();
      var5.set(SpdyHeaders.HttpNames.STATUS, var1.status().codeAsText());
      var5.set(SpdyHeaders.HttpNames.VERSION, var1.protocolVersion().text());

      Map.Entry var7;
      Object var8;
      for(Iterator var6 = var4.iteratorCharSequence(); var6.hasNext(); ((SpdyHeadersFrame)var3).headers().add(var8, var7.getValue())) {
         var7 = (Map.Entry)var6.next();
         if (this.headersToLowerCase) {
            var8 = AsciiString.of((CharSequence)var7.getKey()).toLowerCase();
         } else {
            var8 = (CharSequence)var7.getKey();
         }
      }

      this.currentStreamId = var2;
      ((SpdyHeadersFrame)var3).setLast(isLast(var1));
      return (SpdyHeadersFrame)var3;
   }

   private SpdySynStreamFrame createSynStreamFrame(HttpRequest var1) throws Exception {
      HttpHeaders var9 = var1.headers();
      int var4 = var9.getInt(SpdyHttpHeaders.Names.STREAM_ID);
      int var3 = var9.getInt(SpdyHttpHeaders.Names.ASSOCIATED_TO_STREAM_ID, 0);
      byte var2 = (byte)var9.getInt(SpdyHttpHeaders.Names.PRIORITY, 0);
      String var6 = var9.get((CharSequence)SpdyHttpHeaders.Names.SCHEME);
      var9.remove((CharSequence)SpdyHttpHeaders.Names.STREAM_ID);
      var9.remove((CharSequence)SpdyHttpHeaders.Names.ASSOCIATED_TO_STREAM_ID);
      var9.remove((CharSequence)SpdyHttpHeaders.Names.PRIORITY);
      var9.remove((CharSequence)SpdyHttpHeaders.Names.SCHEME);
      var9.remove((CharSequence)HttpHeaderNames.CONNECTION);
      var9.remove("Keep-Alive");
      var9.remove("Proxy-Connection");
      var9.remove((CharSequence)HttpHeaderNames.TRANSFER_ENCODING);
      DefaultSpdySynStreamFrame var7 = new DefaultSpdySynStreamFrame(var4, var3, var2, this.validateHeaders);
      SpdyHeaders var8 = var7.headers();
      var8.set(SpdyHeaders.HttpNames.METHOD, var1.method().name());
      var8.set(SpdyHeaders.HttpNames.PATH, var1.uri());
      var8.set(SpdyHeaders.HttpNames.VERSION, var1.protocolVersion().text());
      String var5 = var9.get((CharSequence)HttpHeaderNames.HOST);
      var9.remove((CharSequence)HttpHeaderNames.HOST);
      var8.set(SpdyHeaders.HttpNames.HOST, var5);
      var5 = var6;
      if (var6 == null) {
         var5 = "https";
      }

      var8.set(SpdyHeaders.HttpNames.SCHEME, var5);

      Object var11;
      Map.Entry var12;
      for(Iterator var10 = var9.iteratorCharSequence(); var10.hasNext(); var8.add(var11, var12.getValue())) {
         var12 = (Map.Entry)var10.next();
         if (this.headersToLowerCase) {
            var11 = AsciiString.of((CharSequence)var12.getKey()).toLowerCase();
         } else {
            var11 = (CharSequence)var12.getKey();
         }
      }

      this.currentStreamId = var7.streamId();
      if (var3 == 0) {
         var7.setLast(isLast(var1));
      } else {
         var7.setUnidirectional(true);
      }

      return var7;
   }

   private static boolean isLast(HttpMessage var0) {
      if (var0 instanceof FullHttpMessage) {
         FullHttpMessage var1 = (FullHttpMessage)var0;
         if (var1.trailingHeaders().isEmpty() && !var1.content().isReadable()) {
            return true;
         }
      }

      return false;
   }

   protected void encode(ChannelHandlerContext var1, HttpObject var2, List<Object> var3) throws Exception {
      boolean var6 = var2 instanceof HttpRequest;
      boolean var5 = true;
      boolean var4;
      if (var6) {
         SpdySynStreamFrame var11 = this.createSynStreamFrame((HttpRequest)var2);
         var3.add(var11);
         if (!var11.isLast() && !var11.isUnidirectional()) {
            var6 = false;
         } else {
            var6 = true;
         }

         var4 = true;
      } else {
         var6 = false;
         var4 = false;
      }

      if (var2 instanceof HttpResponse) {
         SpdyHeadersFrame var12 = this.createHeadersFrame((HttpResponse)var2);
         var3.add(var12);
         var6 = var12.isLast();
         var4 = true;
      }

      if (var2 instanceof HttpContent && !var6) {
         HttpContent var13 = (HttpContent)var2;
         var13.content().retain();
         DefaultSpdyDataFrame var7 = new DefaultSpdyDataFrame(this.currentStreamId, var13.content());
         if (var13 instanceof LastHttpContent) {
            HttpHeaders var14 = ((LastHttpContent)var13).trailingHeaders();
            if (var14.isEmpty()) {
               var7.setLast(true);
               var3.add(var7);
               var4 = var5;
            } else {
               DefaultSpdyHeadersFrame var8 = new DefaultSpdyHeadersFrame(this.currentStreamId, this.validateHeaders);
               var8.setLast(true);

               Map.Entry var9;
               Object var15;
               for(Iterator var10 = var14.iteratorCharSequence(); var10.hasNext(); var8.headers().add(var15, var9.getValue())) {
                  var9 = (Map.Entry)var10.next();
                  if (this.headersToLowerCase) {
                     var15 = AsciiString.of((CharSequence)var9.getKey()).toLowerCase();
                  } else {
                     var15 = (CharSequence)var9.getKey();
                  }
               }

               var3.add(var7);
               var3.add(var8);
               var4 = var5;
            }
         } else {
            var3.add(var7);
            var4 = var5;
         }
      }

      if (!var4) {
         throw new UnsupportedMessageTypeException(var2, new Class[0]);
      }
   }
}
