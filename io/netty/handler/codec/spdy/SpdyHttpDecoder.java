package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.FullHttpResponse;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.util.ReferenceCountUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class SpdyHttpDecoder extends MessageToMessageDecoder<SpdyFrame> {
   private final int maxContentLength;
   private final Map<Integer, FullHttpMessage> messageMap;
   private final int spdyVersion;
   private final boolean validateHeaders;

   public SpdyHttpDecoder(SpdyVersion var1, int var2) {
      this(var1, var2, new HashMap(), true);
   }

   protected SpdyHttpDecoder(SpdyVersion var1, int var2, Map<Integer, FullHttpMessage> var3) {
      this(var1, var2, var3, true);
   }

   protected SpdyHttpDecoder(SpdyVersion var1, int var2, Map<Integer, FullHttpMessage> var3, boolean var4) {
      Objects.requireNonNull(var1, "version");
      if (var2 > 0) {
         this.spdyVersion = var1.getVersion();
         this.maxContentLength = var2;
         this.messageMap = var3;
         this.validateHeaders = var4;
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("maxContentLength must be a positive integer: ");
         var5.append(var2);
         throw new IllegalArgumentException(var5.toString());
      }
   }

   public SpdyHttpDecoder(SpdyVersion var1, int var2, boolean var3) {
      this(var1, var2, new HashMap(), var3);
   }

   private static FullHttpRequest createHttpRequest(SpdyHeadersFrame var0, ByteBufAllocator var1) throws Exception {
      SpdyHeaders var3 = var0.headers();
      HttpMethod var4 = HttpMethod.valueOf(var3.getAsString(SpdyHeaders.HttpNames.METHOD));
      String var5 = var3.getAsString(SpdyHeaders.HttpNames.PATH);
      HttpVersion var6 = HttpVersion.valueOf(var3.getAsString(SpdyHeaders.HttpNames.VERSION));
      var3.remove(SpdyHeaders.HttpNames.METHOD);
      var3.remove(SpdyHeaders.HttpNames.PATH);
      var3.remove(SpdyHeaders.HttpNames.VERSION);
      ByteBuf var21 = var1.buffer();

      Throwable var10000;
      label129: {
         DefaultFullHttpRequest var2;
         boolean var10001;
         Iterator var19;
         try {
            var2 = new DefaultFullHttpRequest(var6, var4, var5, var21);
            var3.remove(SpdyHeaders.HttpNames.SCHEME);
            CharSequence var23 = (CharSequence)var3.get(SpdyHeaders.HttpNames.HOST);
            var3.remove(SpdyHeaders.HttpNames.HOST);
            var2.headers().set((CharSequence)HttpHeaderNames.HOST, (Object)var23);
            var19 = var0.headers().iterator();
         } catch (Throwable var17) {
            var10000 = var17;
            var10001 = false;
            break label129;
         }

         while(true) {
            try {
               if (!var19.hasNext()) {
                  break;
               }

               Map.Entry var22 = (Map.Entry)var19.next();
               var2.headers().add((CharSequence)var22.getKey(), var22.getValue());
            } catch (Throwable var18) {
               var10000 = var18;
               var10001 = false;
               break label129;
            }
         }

         label114:
         try {
            HttpUtil.setKeepAlive(var2, true);
            var2.headers().remove((CharSequence)HttpHeaderNames.TRANSFER_ENCODING);
            return var2;
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label114;
         }
      }

      Throwable var20 = var10000;
      var21.release();
      throw var20;
   }

   private static FullHttpResponse createHttpResponse(SpdyHeadersFrame var0, ByteBufAllocator var1, boolean var2) throws Exception {
      SpdyHeaders var4 = var0.headers();
      HttpResponseStatus var5 = HttpResponseStatus.parseLine((CharSequence)var4.get(SpdyHeaders.HttpNames.STATUS));
      HttpVersion var3 = HttpVersion.valueOf(var4.getAsString(SpdyHeaders.HttpNames.VERSION));
      var4.remove(SpdyHeaders.HttpNames.STATUS);
      var4.remove(SpdyHeaders.HttpNames.VERSION);
      ByteBuf var20 = var1.buffer();

      Throwable var10000;
      label129: {
         boolean var10001;
         Iterator var18;
         DefaultFullHttpResponse var22;
         try {
            var22 = new DefaultFullHttpResponse(var3, var5, var20, var2);
            var18 = var0.headers().iterator();
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label129;
         }

         while(true) {
            try {
               if (!var18.hasNext()) {
                  break;
               }

               Map.Entry var21 = (Map.Entry)var18.next();
               var22.headers().add((CharSequence)var21.getKey(), var21.getValue());
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break label129;
            }
         }

         label114:
         try {
            HttpUtil.setKeepAlive(var22, true);
            var22.headers().remove((CharSequence)HttpHeaderNames.TRANSFER_ENCODING);
            var22.headers().remove((CharSequence)HttpHeaderNames.TRAILER);
            return var22;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label114;
         }
      }

      Throwable var19 = var10000;
      var20.release();
      throw var19;
   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      Iterator var2 = this.messageMap.entrySet().iterator();

      while(var2.hasNext()) {
         ReferenceCountUtil.safeRelease(((Map.Entry)var2.next()).getValue());
      }

      this.messageMap.clear();
      super.channelInactive(var1);
   }

   protected void decode(ChannelHandlerContext var1, SpdyFrame var2, List<Object> var3) throws Exception {
      int var4;
      int var5;
      if (var2 instanceof SpdySynStreamFrame) {
         SpdySynStreamFrame var35 = (SpdySynStreamFrame)var2;
         var5 = var35.streamId();
         FullHttpRequest var6;
         if (SpdyCodecUtil.isServerId(var5)) {
            var4 = var35.associatedStreamId();
            if (var4 == 0) {
               var1.writeAndFlush(new DefaultSpdyRstStreamFrame(var5, SpdyStreamStatus.INVALID_STREAM));
               return;
            }

            if (var35.isLast()) {
               var1.writeAndFlush(new DefaultSpdyRstStreamFrame(var5, SpdyStreamStatus.PROTOCOL_ERROR));
               return;
            }

            if (var35.isTruncated()) {
               var1.writeAndFlush(new DefaultSpdyRstStreamFrame(var5, SpdyStreamStatus.INTERNAL_ERROR));
               return;
            }

            boolean var27 = false;

            try {
               var27 = true;
               var6 = createHttpRequest(var35, var1.alloc());
               var6.headers().setInt(SpdyHttpHeaders.Names.STREAM_ID, var5);
               var6.headers().setInt(SpdyHttpHeaders.Names.ASSOCIATED_TO_STREAM_ID, var4);
               var6.headers().setInt(SpdyHttpHeaders.Names.PRIORITY, var35.priority());
               var3.add(var6);
               var27 = false;
            } finally {
               if (var27) {
                  var1.writeAndFlush(new DefaultSpdyRstStreamFrame(var5, SpdyStreamStatus.PROTOCOL_ERROR));
                  return;
               }
            }
         } else {
            if (var35.isTruncated()) {
               DefaultSpdySynReplyFrame var37 = new DefaultSpdySynReplyFrame(var5);
               var37.setLast(true);
               SpdyHeaders var41 = var37.headers();
               var41.setInt(SpdyHeaders.HttpNames.STATUS, HttpResponseStatus.REQUEST_HEADER_FIELDS_TOO_LARGE.code());
               var41.setObject(SpdyHeaders.HttpNames.VERSION, HttpVersion.HTTP_1_0);
               var1.writeAndFlush(var37);
               return;
            }

            boolean var22 = false;

            try {
               var22 = true;
               var6 = createHttpRequest(var35, var1.alloc());
               var6.headers().setInt(SpdyHttpHeaders.Names.STREAM_ID, var5);
               if (var35.isLast()) {
                  var3.add(var6);
                  var22 = false;
               } else {
                  this.putMessage(var5, var6);
                  var22 = false;
               }
            } finally {
               if (var22) {
                  DefaultSpdySynReplyFrame var39 = new DefaultSpdySynReplyFrame(var5);
                  var39.setLast(true);
                  SpdyHeaders var36 = var39.headers();
                  var36.setInt(SpdyHeaders.HttpNames.STATUS, HttpResponseStatus.BAD_REQUEST.code());
                  var36.setObject(SpdyHeaders.HttpNames.VERSION, HttpVersion.HTTP_1_0);
                  var1.writeAndFlush(var39);
                  return;
               }
            }
         }
      } else {
         FullHttpResponse var43;
         if (var2 instanceof SpdySynReplyFrame) {
            SpdySynReplyFrame var38 = (SpdySynReplyFrame)var2;
            var4 = var38.streamId();
            if (var38.isTruncated()) {
               var1.writeAndFlush(new DefaultSpdyRstStreamFrame(var4, SpdyStreamStatus.INTERNAL_ERROR));
               return;
            }

            boolean var17 = false;

            try {
               var17 = true;
               var43 = createHttpResponse(var38, var1.alloc(), this.validateHeaders);
               var43.headers().setInt(SpdyHttpHeaders.Names.STREAM_ID, var4);
               if (var38.isLast()) {
                  HttpUtil.setContentLength(var43, 0L);
                  var3.add(var43);
                  var17 = false;
               } else {
                  this.putMessage(var4, var43);
                  var17 = false;
               }
            } finally {
               if (var17) {
                  var1.writeAndFlush(new DefaultSpdyRstStreamFrame(var4, SpdyStreamStatus.PROTOCOL_ERROR));
                  return;
               }
            }
         } else {
            FullHttpMessage var44;
            if (var2 instanceof SpdyHeadersFrame) {
               SpdyHeadersFrame var40 = (SpdyHeadersFrame)var2;
               var4 = var40.streamId();
               var44 = this.getMessage(var4);
               if (var44 == null) {
                  if (SpdyCodecUtil.isServerId(var4)) {
                     if (var40.isTruncated()) {
                        var1.writeAndFlush(new DefaultSpdyRstStreamFrame(var4, SpdyStreamStatus.INTERNAL_ERROR));
                        return;
                     }

                     boolean var12 = false;

                     try {
                        var12 = true;
                        var43 = createHttpResponse(var40, var1.alloc(), this.validateHeaders);
                        var43.headers().setInt(SpdyHttpHeaders.Names.STREAM_ID, var4);
                        if (var40.isLast()) {
                           HttpUtil.setContentLength(var43, 0L);
                           var3.add(var43);
                           var12 = false;
                        } else {
                           this.putMessage(var4, var43);
                           var12 = false;
                        }
                     } finally {
                        if (var12) {
                           var1.writeAndFlush(new DefaultSpdyRstStreamFrame(var4, SpdyStreamStatus.PROTOCOL_ERROR));
                           return;
                        }
                     }
                  }

                  return;
               }

               if (!var40.isTruncated()) {
                  Iterator var32 = var40.headers().iterator();

                  while(var32.hasNext()) {
                     Map.Entry var7 = (Map.Entry)var32.next();
                     var44.headers().add((CharSequence)var7.getKey(), var7.getValue());
                  }
               }

               if (var40.isLast()) {
                  HttpUtil.setContentLength(var44, (long)var44.content().readableBytes());
                  this.removeMessage(var4);
                  var3.add(var44);
               }
            } else if (var2 instanceof SpdyDataFrame) {
               SpdyDataFrame var45 = (SpdyDataFrame)var2;
               var4 = var45.streamId();
               var44 = this.getMessage(var4);
               if (var44 == null) {
                  return;
               }

               ByteBuf var33 = var44.content();
               if (var33.readableBytes() > this.maxContentLength - var45.content().readableBytes()) {
                  this.removeMessage(var4);
                  StringBuilder var34 = new StringBuilder();
                  var34.append("HTTP content length exceeded ");
                  var34.append(this.maxContentLength);
                  var34.append(" bytes.");
                  throw new TooLongFrameException(var34.toString());
               }

               ByteBuf var42 = var45.content();
               var5 = var42.readableBytes();
               var33.writeBytes(var42, var42.readerIndex(), var5);
               if (var45.isLast()) {
                  HttpUtil.setContentLength(var44, (long)var33.readableBytes());
                  this.removeMessage(var4);
                  var3.add(var44);
               }
            } else if (var2 instanceof SpdyRstStreamFrame) {
               this.removeMessage(((SpdyRstStreamFrame)var2).streamId());
            }
         }
      }

   }

   protected FullHttpMessage getMessage(int var1) {
      return (FullHttpMessage)this.messageMap.get(var1);
   }

   protected FullHttpMessage putMessage(int var1, FullHttpMessage var2) {
      return (FullHttpMessage)this.messageMap.put(var1, var2);
   }

   protected FullHttpMessage removeMessage(int var1) {
      return (FullHttpMessage)this.messageMap.remove(var1);
   }
}
