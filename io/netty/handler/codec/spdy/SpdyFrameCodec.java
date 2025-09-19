package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.UnsupportedMessageTypeException;
import java.net.SocketAddress;
import java.util.List;

public class SpdyFrameCodec extends ByteToMessageDecoder implements SpdyFrameDecoderDelegate, ChannelOutboundHandler {
   private static final SpdyProtocolException INVALID_FRAME = new SpdyProtocolException("Received invalid frame");
   private ChannelHandlerContext ctx;
   private boolean read;
   private final SpdyFrameDecoder spdyFrameDecoder;
   private final SpdyFrameEncoder spdyFrameEncoder;
   private final SpdyHeaderBlockDecoder spdyHeaderBlockDecoder;
   private final SpdyHeaderBlockEncoder spdyHeaderBlockEncoder;
   private SpdyHeadersFrame spdyHeadersFrame;
   private SpdySettingsFrame spdySettingsFrame;
   private final boolean validateHeaders;

   public SpdyFrameCodec(SpdyVersion var1) {
      this(var1, true);
   }

   public SpdyFrameCodec(SpdyVersion var1, int var2, int var3, int var4, int var5, int var6) {
      this(var1, var2, var3, var4, var5, var6, true);
   }

   public SpdyFrameCodec(SpdyVersion var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
      this(var1, var2, SpdyHeaderBlockDecoder.newInstance(var1, var3), SpdyHeaderBlockEncoder.newInstance(var1, var4, var5, var6), var7);
   }

   protected SpdyFrameCodec(SpdyVersion var1, int var2, SpdyHeaderBlockDecoder var3, SpdyHeaderBlockEncoder var4, boolean var5) {
      this.spdyFrameDecoder = new SpdyFrameDecoder(var1, this, var2);
      this.spdyFrameEncoder = new SpdyFrameEncoder(var1);
      this.spdyHeaderBlockDecoder = var3;
      this.spdyHeaderBlockEncoder = var4;
      this.validateHeaders = var5;
   }

   public SpdyFrameCodec(SpdyVersion var1, boolean var2) {
      this(var1, 8192, 16384, 6, 15, 8, var2);
   }

   public void bind(ChannelHandlerContext var1, SocketAddress var2, ChannelPromise var3) throws Exception {
      var1.bind(var2, var3);
   }

   public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
      if (!this.read && !var1.channel().config().isAutoRead()) {
         var1.read();
      }

      this.read = false;
      super.channelReadComplete(var1);
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      var1.close(var2);
   }

   public void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) throws Exception {
      var1.connect(var2, var3, var4);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      this.spdyFrameDecoder.decode(var2);
   }

   public void deregister(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      var1.deregister(var2);
   }

   public void disconnect(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      var1.disconnect(var2);
   }

   public void flush(ChannelHandlerContext var1) throws Exception {
      var1.flush();
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      super.handlerAdded(var1);
      this.ctx = var1;
      var1.channel().closeFuture().addListener(new ChannelFutureListener(this) {
         final SpdyFrameCodec this$0;

         {
            this.this$0 = var1;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            this.this$0.spdyHeaderBlockDecoder.end();
            this.this$0.spdyHeaderBlockEncoder.end();
         }
      });
   }

   public void read(ChannelHandlerContext var1) throws Exception {
      var1.read();
   }

   public void readDataFrame(int var1, boolean var2, ByteBuf var3) {
      this.read = true;
      DefaultSpdyDataFrame var4 = new DefaultSpdyDataFrame(var1, var3);
      var4.setLast(var2);
      this.ctx.fireChannelRead(var4);
   }

   public void readFrameError(String var1) {
      this.ctx.fireExceptionCaught(INVALID_FRAME);
   }

   public void readGoAwayFrame(int var1, int var2) {
      this.read = true;
      DefaultSpdyGoAwayFrame var3 = new DefaultSpdyGoAwayFrame(var1, var2);
      this.ctx.fireChannelRead(var3);
   }

   public void readHeaderBlock(ByteBuf var1) {
      try {
         this.spdyHeaderBlockDecoder.decode(this.ctx.alloc(), var1, this.spdyHeadersFrame);
      } catch (Exception var5) {
         this.ctx.fireExceptionCaught(var5);
      } finally {
         var1.release();
      }

   }

   public void readHeaderBlockEnd() {
      SpdyHeadersFrame var1;
      label24: {
         Exception var2;
         label23: {
            try {
               this.spdyHeaderBlockDecoder.endHeaderBlock(this.spdyHeadersFrame);
               var1 = this.spdyHeadersFrame;
            } catch (Exception var4) {
               var2 = var4;
               var1 = null;
               break label23;
            }

            try {
               this.spdyHeadersFrame = null;
               break label24;
            } catch (Exception var3) {
               var2 = var3;
            }
         }

         this.ctx.fireExceptionCaught(var2);
      }

      if (var1 != null) {
         this.read = true;
         this.ctx.fireChannelRead(var1);
      }

   }

   public void readHeadersFrame(int var1, boolean var2) {
      DefaultSpdyHeadersFrame var3 = new DefaultSpdyHeadersFrame(var1, this.validateHeaders);
      this.spdyHeadersFrame = var3;
      var3.setLast(var2);
   }

   public void readPingFrame(int var1) {
      this.read = true;
      DefaultSpdyPingFrame var2 = new DefaultSpdyPingFrame(var1);
      this.ctx.fireChannelRead(var2);
   }

   public void readRstStreamFrame(int var1, int var2) {
      this.read = true;
      DefaultSpdyRstStreamFrame var3 = new DefaultSpdyRstStreamFrame(var1, var2);
      this.ctx.fireChannelRead(var3);
   }

   public void readSetting(int var1, int var2, boolean var3, boolean var4) {
      this.spdySettingsFrame.setValue(var1, var2, var3, var4);
   }

   public void readSettingsEnd() {
      this.read = true;
      SpdySettingsFrame var1 = this.spdySettingsFrame;
      this.spdySettingsFrame = null;
      this.ctx.fireChannelRead(var1);
   }

   public void readSettingsFrame(boolean var1) {
      this.read = true;
      DefaultSpdySettingsFrame var2 = new DefaultSpdySettingsFrame();
      this.spdySettingsFrame = var2;
      var2.setClearPreviouslyPersistedSettings(var1);
   }

   public void readSynReplyFrame(int var1, boolean var2) {
      DefaultSpdySynReplyFrame var3 = new DefaultSpdySynReplyFrame(var1, this.validateHeaders);
      var3.setLast(var2);
      this.spdyHeadersFrame = var3;
   }

   public void readSynStreamFrame(int var1, int var2, byte var3, boolean var4, boolean var5) {
      DefaultSpdySynStreamFrame var6 = new DefaultSpdySynStreamFrame(var1, var2, var3, this.validateHeaders);
      var6.setLast(var4);
      var6.setUnidirectional(var5);
      this.spdyHeadersFrame = var6;
   }

   public void readWindowUpdateFrame(int var1, int var2) {
      this.read = true;
      DefaultSpdyWindowUpdateFrame var3 = new DefaultSpdyWindowUpdateFrame(var1, var2);
      this.ctx.fireChannelRead(var3);
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      ByteBuf var17;
      if (var2 instanceof SpdyDataFrame) {
         SpdyDataFrame var4 = (SpdyDataFrame)var2;
         var17 = this.spdyFrameEncoder.encodeDataFrame(var1.alloc(), var4.streamId(), var4.isLast(), var4.content());
         var4.release();
         var1.write(var17, var3);
      } else {
         ByteBuf var23;
         if (var2 instanceof SpdySynStreamFrame) {
            SpdySynStreamFrame var21 = (SpdySynStreamFrame)var2;
            var17 = this.spdyHeaderBlockEncoder.encode(var1.alloc(), var21);

            try {
               var23 = this.spdyFrameEncoder.encodeSynStreamFrame(var1.alloc(), var21.streamId(), var21.associatedStreamId(), var21.priority(), var21.isLast(), var21.isUnidirectional(), var17);
            } finally {
               var17.release();
            }

            var1.write(var23, var3);
         } else if (var2 instanceof SpdySynReplyFrame) {
            SpdySynReplyFrame var24 = (SpdySynReplyFrame)var2;
            var17 = this.spdyHeaderBlockEncoder.encode(var1.alloc(), var24);

            try {
               var23 = this.spdyFrameEncoder.encodeSynReplyFrame(var1.alloc(), var24.streamId(), var24.isLast(), var17);
            } finally {
               var17.release();
            }

            var1.write(var23, var3);
         } else if (var2 instanceof SpdyRstStreamFrame) {
            SpdyRstStreamFrame var18 = (SpdyRstStreamFrame)var2;
            var1.write(this.spdyFrameEncoder.encodeRstStreamFrame(var1.alloc(), var18.streamId(), var18.status().code()), var3);
         } else if (var2 instanceof SpdySettingsFrame) {
            SpdySettingsFrame var19 = (SpdySettingsFrame)var2;
            var1.write(this.spdyFrameEncoder.encodeSettingsFrame(var1.alloc(), var19), var3);
         } else if (var2 instanceof SpdyPingFrame) {
            SpdyPingFrame var20 = (SpdyPingFrame)var2;
            var1.write(this.spdyFrameEncoder.encodePingFrame(var1.alloc(), var20.id()), var3);
         } else if (var2 instanceof SpdyGoAwayFrame) {
            SpdyGoAwayFrame var22 = (SpdyGoAwayFrame)var2;
            var1.write(this.spdyFrameEncoder.encodeGoAwayFrame(var1.alloc(), var22.lastGoodStreamId(), var22.status().code()), var3);
         } else if (var2 instanceof SpdyHeadersFrame) {
            SpdyHeadersFrame var26 = (SpdyHeadersFrame)var2;
            var17 = this.spdyHeaderBlockEncoder.encode(var1.alloc(), var26);

            try {
               var23 = this.spdyFrameEncoder.encodeHeadersFrame(var1.alloc(), var26.streamId(), var26.isLast(), var17);
            } finally {
               var17.release();
            }

            var1.write(var23, var3);
         } else {
            if (!(var2 instanceof SpdyWindowUpdateFrame)) {
               throw new UnsupportedMessageTypeException(var2, new Class[0]);
            }

            SpdyWindowUpdateFrame var25 = (SpdyWindowUpdateFrame)var2;
            var1.write(this.spdyFrameEncoder.encodeWindowUpdateFrame(var1.alloc(), var25.streamId(), var25.deltaWindowSize()), var3);
         }
      }

   }
}
