package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;

public class DefaultHttp2FrameWriter implements Http2FrameWriter, Http2FrameSizePolicy, Http2FrameWriter.Configuration {
   private static final String STREAM_DEPENDENCY = "Stream Dependency";
   private static final String STREAM_ID = "Stream ID";
   private static final ByteBuf ZERO_BUFFER = Unpooled.unreleasableBuffer(Unpooled.directBuffer(255).writeZero(255)).asReadOnly();
   private final Http2HeadersEncoder headersEncoder;
   private int maxFrameSize;

   public DefaultHttp2FrameWriter() {
      this((Http2HeadersEncoder)(new DefaultHttp2HeadersEncoder()));
   }

   public DefaultHttp2FrameWriter(Http2HeadersEncoder.SensitivityDetector var1) {
      this((Http2HeadersEncoder)(new DefaultHttp2HeadersEncoder(var1)));
   }

   public DefaultHttp2FrameWriter(Http2HeadersEncoder.SensitivityDetector var1, boolean var2) {
      this((Http2HeadersEncoder)(new DefaultHttp2HeadersEncoder(var1, var2)));
   }

   public DefaultHttp2FrameWriter(Http2HeadersEncoder var1) {
      this.headersEncoder = var1;
      this.maxFrameSize = 16384;
   }

   private static int paddingBytes(int var0) {
      return var0 - 1;
   }

   private static void verifyErrorCode(long var0) {
      if (var0 < 0L || var0 > 4294967295L) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid errorCode: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private static void verifyPingPayload(ByteBuf var0) {
      if (var0 == null || var0.readableBytes() != 8) {
         throw new IllegalArgumentException("Opaque data must be 8 bytes");
      }
   }

   private static void verifyStreamId(int var0, String var1) {
      if (var0 <= 0) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append(" must be > 0");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private static void verifyStreamOrConnectionId(int var0, String var1) {
      if (var0 < 0) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append(" must be >= 0");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private static void verifyWeight(short var0) {
      if (var0 < 1 || var0 > 256) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Invalid weight: ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   private static void verifyWindowSizeIncrement(int var0) {
      if (var0 < 0) {
         throw new IllegalArgumentException("WindowSizeIncrement must be >= 0");
      }
   }

   private ChannelFuture writeContinuationFrames(ChannelHandlerContext var1, int var2, ByteBuf var3, int var4, Http2CodecUtil.SimpleChannelPromiseAggregator var5) {
      Http2Flags var9 = new Http2Flags();
      boolean var8;
      if (var4 > 0) {
         var8 = true;
      } else {
         var8 = false;
      }

      Http2Flags var10 = var9.paddingPresent(var8);
      int var6 = this.maxFrameSize - var4;
      if (var6 <= 0) {
         StringBuilder var12 = new StringBuilder();
         var12.append("Padding [");
         var12.append(var4);
         var12.append("] is too large for max frame size [");
         var12.append(this.maxFrameSize);
         var12.append("]");
         return var5.setFailure(new IllegalArgumentException(var12.toString()));
      } else {
         if (var3.isReadable()) {
            int var7 = Math.min(var3.readableBytes(), var6);
            ByteBuf var13 = var1.alloc().buffer(10);
            Http2CodecUtil.writeFrameHeaderInternal(var13, var7 + var4, (byte)9, var10, var2);
            writePaddingLength(var13, var4);

            do {
               var7 = Math.min(var3.readableBytes(), var6);
               ByteBuf var11 = var3.readRetainedSlice(var7);
               if (var3.isReadable()) {
                  var1.write(var13.retain(), var5.newPromise());
               } else {
                  var10 = var10.endOfHeaders(true);
                  var13.release();
                  var13 = var1.alloc().buffer(10);
                  Http2CodecUtil.writeFrameHeaderInternal(var13, var7 + var4, (byte)9, var10, var2);
                  writePaddingLength(var13, var4);
                  var1.write(var13, var5.newPromise());
               }

               var1.write(var11, var5.newPromise());
               if (paddingBytes(var4) > 0) {
                  var1.write(ZERO_BUFFER.slice(0, paddingBytes(var4)), var5.newPromise());
               }
            } while(var3.isReadable());
         }

         return var5;
      }
   }

   private ChannelFuture writeHeadersInternal(ChannelHandlerContext param1, int param2, Http2Headers param3, int param4, boolean param5, boolean param6, int param7, short param8, boolean param9, ChannelPromise param10) {
      // $FF: Couldn't be decompiled
   }

   private static void writePaddingLength(ByteBuf var0, int var1) {
      if (var1 > 0) {
         var0.writeByte(var1 - 1);
      }

   }

   public void close() {
   }

   public Http2FrameWriter.Configuration configuration() {
      return this;
   }

   public Http2FrameSizePolicy frameSizePolicy() {
      return this;
   }

   public Http2HeadersEncoder.Configuration headersConfiguration() {
      return this.headersEncoder.configuration();
   }

   public int maxFrameSize() {
      return this.maxFrameSize;
   }

   public void maxFrameSize(int var1) throws Http2Exception {
      if (Http2CodecUtil.isMaxFrameSizeValid(var1)) {
         this.maxFrameSize = var1;
      } else {
         throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Invalid MAX_FRAME_SIZE specified in sent settings: %d", var1);
      }
   }

   public ChannelFuture writeData(ChannelHandlerContext param1, int param2, ByteBuf param3, int param4, boolean param5, ChannelPromise param6) {
      // $FF: Couldn't be decompiled
   }

   public ChannelFuture writeFrame(ChannelHandlerContext var1, byte var2, int var3, Http2Flags var4, ByteBuf var5, ChannelPromise var6) {
      Http2CodecUtil.SimpleChannelPromiseAggregator var20 = new Http2CodecUtil.SimpleChannelPromiseAggregator(var6, var1.channel(), var1.executor());

      try {
         verifyStreamOrConnectionId(var3, "Stream ID");
         ByteBuf var7 = var1.alloc().buffer(9);
         Http2CodecUtil.writeFrameHeaderInternal(var7, var5.readableBytes(), var2, var4, var3);
         var1.write(var7, var20.newPromise());
      } catch (Throwable var18) {
         try {
            var5.release();
         } finally {
            var20.setFailure(var18);
            var20.doneAllocatingPromises();
         }

         return var20;
      }

      try {
         var1.write(var5, var20.newPromise());
      } catch (Throwable var19) {
         var20.setFailure(var19);
         return var20.doneAllocatingPromises();
      }

      return var20.doneAllocatingPromises();
   }

   public ChannelFuture writeGoAway(ChannelHandlerContext var1, int var2, long var3, ByteBuf var5, ChannelPromise var6) {
      Http2CodecUtil.SimpleChannelPromiseAggregator var22 = new Http2CodecUtil.SimpleChannelPromiseAggregator(var6, var1.channel(), var1.executor());

      try {
         verifyStreamOrConnectionId(var2, "Last Stream ID");
         verifyErrorCode(var3);
         int var7 = var5.readableBytes();
         ByteBuf var8 = var1.alloc().buffer(17);
         Http2Flags var9 = new Http2Flags();
         Http2CodecUtil.writeFrameHeaderInternal(var8, var7 + 8, (byte)7, var9, 0);
         var8.writeInt(var2);
         var8.writeInt((int)var3);
         var1.write(var8, var22.newPromise());
      } catch (Throwable var20) {
         try {
            var5.release();
         } finally {
            var22.setFailure(var20);
            var22.doneAllocatingPromises();
         }

         return var22;
      }

      try {
         var1.write(var5, var22.newPromise());
      } catch (Throwable var21) {
         var22.setFailure(var21);
         return var22.doneAllocatingPromises();
      }

      return var22.doneAllocatingPromises();
   }

   public ChannelFuture writeHeaders(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, short var5, boolean var6, int var7, boolean var8, ChannelPromise var9) {
      return this.writeHeadersInternal(var1, var2, var3, var7, var8, true, var4, var5, var6, var9);
   }

   public ChannelFuture writeHeaders(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, boolean var5, ChannelPromise var6) {
      return this.writeHeadersInternal(var1, var2, var3, var4, var5, false, 0, (short)0, false, var6);
   }

   public ChannelFuture writePing(ChannelHandlerContext var1, boolean var2, long var3, ChannelPromise var5) {
      Http2Flags var6;
      if (var2) {
         var6 = (new Http2Flags()).ack(true);
      } else {
         var6 = new Http2Flags();
      }

      ByteBuf var7 = var1.alloc().buffer(17);
      Http2CodecUtil.writeFrameHeaderInternal(var7, 8, (byte)6, var6, 0);
      var7.writeLong(var3);
      return var1.write(var7, var5);
   }

   public ChannelFuture writePriority(ChannelHandlerContext param1, int param2, int param3, short param4, boolean param5, ChannelPromise param6) {
      // $FF: Couldn't be decompiled
   }

   public ChannelFuture writePushPromise(ChannelHandlerContext param1, int param2, int param3, Http2Headers param4, int param5, ChannelPromise param6) {
      // $FF: Couldn't be decompiled
   }

   public ChannelFuture writeRstStream(ChannelHandlerContext var1, int var2, long var3, ChannelPromise var5) {
      try {
         verifyStreamId(var2, "Stream ID");
         verifyErrorCode(var3);
         ByteBuf var7 = var1.alloc().buffer(13);
         Http2Flags var6 = new Http2Flags();
         Http2CodecUtil.writeFrameHeaderInternal(var7, 4, (byte)3, var6, var2);
         var7.writeInt((int)var3);
         ChannelFuture var10 = var1.write(var7, var5);
         return var10;
      } catch (Throwable var9) {
         return var5.setFailure(var9);
      }
   }

   public ChannelFuture writeSettings(ChannelHandlerContext param1, Http2Settings param2, ChannelPromise param3) {
      // $FF: Couldn't be decompiled
   }

   public ChannelFuture writeSettingsAck(ChannelHandlerContext var1, ChannelPromise var2) {
      try {
         ByteBuf var4 = var1.alloc().buffer(9);
         Http2Flags var3 = new Http2Flags();
         Http2CodecUtil.writeFrameHeaderInternal(var4, 0, (byte)4, var3.ack(true), 0);
         ChannelFuture var7 = var1.write(var4, var2);
         return var7;
      } catch (Throwable var6) {
         return var2.setFailure(var6);
      }
   }

   public ChannelFuture writeWindowUpdate(ChannelHandlerContext var1, int var2, int var3, ChannelPromise var4) {
      try {
         verifyStreamOrConnectionId(var2, "Stream ID");
         verifyWindowSizeIncrement(var3);
         ByteBuf var5 = var1.alloc().buffer(13);
         Http2Flags var6 = new Http2Flags();
         Http2CodecUtil.writeFrameHeaderInternal(var5, 4, (byte)8, var6, var2);
         var5.writeInt(var3);
         ChannelFuture var9 = var1.write(var5, var4);
         return var9;
      } catch (Throwable var8) {
         return var4.setFailure(var8);
      }
   }
}
