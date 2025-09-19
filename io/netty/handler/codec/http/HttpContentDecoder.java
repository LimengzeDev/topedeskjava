package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.CodecException;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.util.ReferenceCountUtil;
import java.util.List;

public abstract class HttpContentDecoder extends MessageToMessageDecoder<HttpObject> {
   static final String IDENTITY;
   private boolean continueResponse;
   protected ChannelHandlerContext ctx;
   private EmbeddedChannel decoder;

   static {
      IDENTITY = HttpHeaderValues.IDENTITY.toString();
   }

   private void cleanup() {
      EmbeddedChannel var1 = this.decoder;
      if (var1 != null) {
         var1.finishAndReleaseAll();
         this.decoder = null;
      }

   }

   private void cleanupSafely(ChannelHandlerContext var1) {
      try {
         this.cleanup();
      } catch (Throwable var4) {
         var1.fireExceptionCaught(var4);
         return;
      }

   }

   private void decode(ByteBuf var1, List<Object> var2) {
      this.decoder.writeInbound(var1.retain());
      this.fetchDecoderOutput(var2);
   }

   private void decodeContent(HttpContent var1, List<Object> var2) {
      this.decode(var1.content(), var2);
      if (var1 instanceof LastHttpContent) {
         this.finishDecode(var2);
         HttpHeaders var3 = ((LastHttpContent)var1).trailingHeaders();
         if (var3.isEmpty()) {
            var2.add(LastHttpContent.EMPTY_LAST_CONTENT);
         } else {
            var2.add(new ComposedLastHttpContent(var3));
         }
      }

   }

   private void fetchDecoderOutput(List<Object> var1) {
      while(true) {
         ByteBuf var2 = (ByteBuf)this.decoder.readInbound();
         if (var2 == null) {
            return;
         }

         if (!var2.isReadable()) {
            var2.release();
         } else {
            var1.add(new DefaultHttpContent(var2));
         }
      }
   }

   private void finishDecode(List<Object> var1) {
      if (this.decoder.finish()) {
         this.fetchDecoderOutput(var1);
      }

      this.decoder = null;
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      this.cleanupSafely(var1);
      super.channelInactive(var1);
   }

   protected void decode(ChannelHandlerContext var1, HttpObject var2, List<Object> var3) throws Exception {
      if (var2 instanceof HttpResponse && ((HttpResponse)var2).status().code() == 100) {
         if (!(var2 instanceof LastHttpContent)) {
            this.continueResponse = true;
         }

         var3.add(ReferenceCountUtil.retain(var2));
      } else if (this.continueResponse) {
         if (var2 instanceof LastHttpContent) {
            this.continueResponse = false;
         }

         var3.add(ReferenceCountUtil.retain(var2));
      } else {
         if (var2 instanceof HttpMessage) {
            this.cleanup();
            HttpMessage var4 = (HttpMessage)var2;
            HttpHeaders var5 = var4.headers();
            String var7 = var5.get((CharSequence)HttpHeaderNames.CONTENT_ENCODING);
            if (var7 != null) {
               var7 = var7.trim();
            } else {
               var7 = IDENTITY;
            }

            EmbeddedChannel var6 = this.newContentDecoder(var7);
            this.decoder = var6;
            if (var6 == null) {
               if (var4 instanceof HttpContent) {
                  ((HttpContent)var4).retain();
               }

               var3.add(var4);
               return;
            }

            if (var5.contains((CharSequence)HttpHeaderNames.CONTENT_LENGTH)) {
               var5.remove((CharSequence)HttpHeaderNames.CONTENT_LENGTH);
               var5.set((CharSequence)HttpHeaderNames.TRANSFER_ENCODING, (Object)HttpHeaderValues.CHUNKED);
            }

            var7 = this.getTargetContentEncoding(var7);
            if (HttpHeaderValues.IDENTITY.contentEquals(var7)) {
               var5.remove((CharSequence)HttpHeaderNames.CONTENT_ENCODING);
            } else {
               var5.set((CharSequence)HttpHeaderNames.CONTENT_ENCODING, (Object)var7);
            }

            if (var4 instanceof HttpContent) {
               Object var9;
               if (var4 instanceof HttpRequest) {
                  HttpRequest var8 = (HttpRequest)var4;
                  var9 = new DefaultHttpRequest(var8.protocolVersion(), var8.method(), var8.uri());
               } else {
                  if (!(var4 instanceof HttpResponse)) {
                     StringBuilder var11 = new StringBuilder();
                     var11.append("Object of class ");
                     var11.append(var4.getClass().getName());
                     var11.append(" is not a HttpRequest or HttpResponse");
                     throw new CodecException(var11.toString());
                  }

                  HttpResponse var10 = (HttpResponse)var4;
                  var9 = new DefaultHttpResponse(var10.protocolVersion(), var10.status());
               }

               ((HttpMessage)var9).headers().set(var4.headers());
               ((HttpMessage)var9).setDecoderResult(var4.decoderResult());
               var3.add(var9);
            } else {
               var3.add(var4);
            }
         }

         if (var2 instanceof HttpContent) {
            HttpContent var12 = (HttpContent)var2;
            if (this.decoder == null) {
               var3.add(var12.retain());
            } else {
               this.decodeContent(var12, var3);
            }
         }

      }
   }

   protected String getTargetContentEncoding(String var1) throws Exception {
      return IDENTITY;
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.ctx = var1;
      super.handlerAdded(var1);
   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      this.cleanupSafely(var1);
      super.handlerRemoved(var1);
   }

   protected abstract EmbeddedChannel newContentDecoder(String var1) throws Exception;
}
