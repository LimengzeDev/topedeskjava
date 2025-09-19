package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.FileRegion;
import io.netty.handler.codec.MessageToMessageEncoder;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.StringUtil;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public abstract class HttpObjectEncoder<H extends HttpMessage> extends MessageToMessageEncoder<Object> {
   private static final ByteBuf CRLF_BUF;
   static final int CRLF_SHORT = 3338;
   private static final float HEADERS_WEIGHT_HISTORICAL = 0.8F;
   private static final float HEADERS_WEIGHT_NEW = 0.2F;
   private static final int ST_CONTENT_ALWAYS_EMPTY = 3;
   private static final int ST_CONTENT_CHUNK = 2;
   private static final int ST_CONTENT_NON_CHUNK = 1;
   private static final int ST_INIT = 0;
   private static final float TRAILERS_WEIGHT_HISTORICAL = 0.8F;
   private static final float TRAILERS_WEIGHT_NEW = 0.2F;
   private static final byte[] ZERO_CRLF_CRLF;
   private static final ByteBuf ZERO_CRLF_CRLF_BUF;
   private static final int ZERO_CRLF_MEDIUM = 3149066;
   private float headersEncodedSizeAccumulator = 256.0F;
   private int state = 0;
   private float trailersEncodedSizeAccumulator = 256.0F;

   static {
      byte[] var0 = new byte[]{48, 13, 10, 13, 10};
      ZERO_CRLF_CRLF = var0;
      CRLF_BUF = Unpooled.unreleasableBuffer(Unpooled.directBuffer(2).writeByte(13).writeByte(10));
      ZERO_CRLF_CRLF_BUF = Unpooled.unreleasableBuffer(Unpooled.directBuffer(var0.length).writeBytes(var0));
   }

   private static long contentLength(Object var0) {
      if (var0 instanceof HttpContent) {
         return (long)((HttpContent)var0).content().readableBytes();
      } else if (var0 instanceof ByteBuf) {
         return (long)((ByteBuf)var0).readableBytes();
      } else if (var0 instanceof FileRegion) {
         return ((FileRegion)var0).count();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("unexpected message type: ");
         var1.append(StringUtil.simpleClassName(var0));
         throw new IllegalStateException(var1.toString());
      }
   }

   private static Object encodeAndRetain(Object var0) {
      if (var0 instanceof ByteBuf) {
         return ((ByteBuf)var0).retain();
      } else if (var0 instanceof HttpContent) {
         return ((HttpContent)var0).content().retain();
      } else if (var0 instanceof FileRegion) {
         return ((FileRegion)var0).retain();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("unexpected message type: ");
         var1.append(StringUtil.simpleClassName(var0));
         throw new IllegalStateException(var1.toString());
      }
   }

   @Deprecated
   protected static void encodeAscii(String var0, ByteBuf var1) {
      var1.writeCharSequence(var0, CharsetUtil.US_ASCII);
   }

   private void encodeChunkedContent(ChannelHandlerContext var1, Object var2, long var3, List<Object> var5) {
      long var11;
      int var6 = (var11 = var3 - 0L) == 0L ? 0 : (var11 < 0L ? -1 : 1);
      if (var6 > 0) {
         String var7 = Long.toHexString(var3);
         ByteBuf var8 = var1.alloc().buffer(var7.length() + 2);
         var8.writeCharSequence(var7, CharsetUtil.US_ASCII);
         ByteBufUtil.writeShortBE(var8, 3338);
         var5.add(var8);
         var5.add(encodeAndRetain(var2));
         var5.add(CRLF_BUF.duplicate());
      }

      if (var2 instanceof LastHttpContent) {
         HttpHeaders var10 = ((LastHttpContent)var2).trailingHeaders();
         if (var10.isEmpty()) {
            var5.add(ZERO_CRLF_CRLF_BUF.duplicate());
         } else {
            ByteBuf var9 = var1.alloc().buffer((int)this.trailersEncodedSizeAccumulator);
            ByteBufUtil.writeMediumBE(var9, 3149066);
            this.encodeHeaders(var10, var9);
            ByteBufUtil.writeShortBE(var9, 3338);
            this.trailersEncodedSizeAccumulator = (float)padSizeForAccumulation(var9.readableBytes()) * 0.2F + this.trailersEncodedSizeAccumulator * 0.8F;
            var5.add(var9);
         }
      } else if (var6 == 0) {
         var5.add(encodeAndRetain(var2));
      }

   }

   private static int padSizeForAccumulation(int var0) {
      return (var0 << 2) / 3;
   }

   public boolean acceptOutboundMessage(Object var1) throws Exception {
      boolean var2;
      if (!(var1 instanceof HttpObject) && !(var1 instanceof ByteBuf) && !(var1 instanceof FileRegion)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   protected void encode(ChannelHandlerContext var1, Object var2, List<Object> var3) throws Exception {
      int var4;
      boolean var5;
      ByteBuf var9;
      StringBuilder var11;
      if (var2 instanceof HttpMessage) {
         if (this.state != 0) {
            var11 = new StringBuilder();
            var11.append("unexpected message type: ");
            var11.append(StringUtil.simpleClassName(var2));
            throw new IllegalStateException(var11.toString());
         }

         HttpMessage var10 = (HttpMessage)var2;
         var9 = var1.alloc().buffer((int)this.headersEncodedSizeAccumulator);
         this.encodeInitialLine(var9, var10);
         if (this.isContentAlwaysEmpty(var10)) {
            var4 = 3;
         } else if (HttpUtil.isTransferEncodingChunked(var10)) {
            var4 = 2;
         } else {
            var4 = 1;
         }

         this.state = var4;
         if (var4 == 3) {
            var5 = true;
         } else {
            var5 = false;
         }

         this.sanitizeHeadersBeforeEncode(var10, var5);
         this.encodeHeaders(var10.headers(), var9);
         ByteBufUtil.writeShortBE(var9, 3338);
         this.headersEncodedSizeAccumulator = (float)padSizeForAccumulation(var9.readableBytes()) * 0.2F + this.headersEncodedSizeAccumulator * 0.8F;
      } else {
         var9 = null;
      }

      var5 = var2 instanceof ByteBuf;
      if (var5) {
         ByteBuf var12 = (ByteBuf)var2;
         if (!var12.isReadable()) {
            var3.add(var12.retain());
            return;
         }
      }

      boolean var6 = var2 instanceof HttpContent;
      if (!var6 && !var5 && !(var2 instanceof FileRegion)) {
         if (var9 != null) {
            var3.add(var9);
         }
      } else {
         var4 = this.state;
         if (var4 == 0) {
            var11 = new StringBuilder();
            var11.append("unexpected message type: ");
            var11.append(StringUtil.simpleClassName(var2));
            throw new IllegalStateException(var11.toString());
         }

         label84: {
            if (var4 != 1) {
               if (var4 == 2) {
                  if (var9 != null) {
                     var3.add(var9);
                  }

                  this.encodeChunkedContent(var1, var2, contentLength(var2), var3);
                  break label84;
               }

               if (var4 != 3) {
                  throw new Error();
               }
            } else {
               long var7 = contentLength(var2);
               if (var7 > 0L) {
                  if (var9 != null && (long)var9.writableBytes() >= var7 && var6) {
                     var9.writeBytes(((HttpContent)var2).content());
                     var3.add(var9);
                  } else {
                     if (var9 != null) {
                        var3.add(var9);
                     }

                     var3.add(encodeAndRetain(var2));
                  }

                  if (var2 instanceof LastHttpContent) {
                     this.state = 0;
                  }
                  break label84;
               }
            }

            if (var9 != null) {
               var3.add(var9);
            } else {
               var3.add(Unpooled.EMPTY_BUFFER);
            }
         }

         if (var2 instanceof LastHttpContent) {
            this.state = 0;
         }
      }

   }

   protected void encodeHeaders(HttpHeaders var1, ByteBuf var2) {
      Iterator var4 = var1.iteratorCharSequence();

      while(var4.hasNext()) {
         Map.Entry var3 = (Map.Entry)var4.next();
         HttpHeadersEncoder.encoderHeader((CharSequence)var3.getKey(), (CharSequence)var3.getValue(), var2);
      }

   }

   protected abstract void encodeInitialLine(ByteBuf var1, H var2) throws Exception;

   protected boolean isContentAlwaysEmpty(H var1) {
      return false;
   }

   protected void sanitizeHeadersBeforeEncode(H var1, boolean var2) {
   }
}
