package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;

public class Http2InboundFrameLogger implements Http2FrameReader {
   private final Http2FrameLogger logger;
   private final Http2FrameReader reader;

   public Http2InboundFrameLogger(Http2FrameReader var1, Http2FrameLogger var2) {
      this.reader = (Http2FrameReader)ObjectUtil.checkNotNull(var1, "reader");
      this.logger = (Http2FrameLogger)ObjectUtil.checkNotNull(var2, "logger");
   }

   public void close() {
      this.reader.close();
   }

   public Http2FrameReader.Configuration configuration() {
      return this.reader.configuration();
   }

   public void readFrame(ChannelHandlerContext var1, ByteBuf var2, Http2FrameListener var3) throws Http2Exception {
      this.reader.readFrame(var1, var2, new Http2FrameListener(this, var3) {
         final Http2InboundFrameLogger this$0;
         final Http2FrameListener val$listener;

         {
            this.this$0 = var1;
            this.val$listener = var2;
         }

         public int onDataRead(ChannelHandlerContext var1, int var2, ByteBuf var3, int var4, boolean var5) throws Http2Exception {
            this.this$0.logger.logData(Http2FrameLogger.Direction.INBOUND, var1, var2, var3, var4, var5);
            return this.val$listener.onDataRead(var1, var2, var3, var4, var5);
         }

         public void onGoAwayRead(ChannelHandlerContext var1, int var2, long var3, ByteBuf var5) throws Http2Exception {
            this.this$0.logger.logGoAway(Http2FrameLogger.Direction.INBOUND, var1, var2, var3, var5);
            this.val$listener.onGoAwayRead(var1, var2, var3, var5);
         }

         public void onHeadersRead(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, short var5, boolean var6, int var7, boolean var8) throws Http2Exception {
            this.this$0.logger.logHeaders(Http2FrameLogger.Direction.INBOUND, var1, var2, var3, var4, var5, var6, var7, var8);
            this.val$listener.onHeadersRead(var1, var2, var3, var4, var5, var6, var7, var8);
         }

         public void onHeadersRead(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, boolean var5) throws Http2Exception {
            this.this$0.logger.logHeaders(Http2FrameLogger.Direction.INBOUND, var1, var2, var3, var4, var5);
            this.val$listener.onHeadersRead(var1, var2, var3, var4, var5);
         }

         public void onPingAckRead(ChannelHandlerContext var1, long var2) throws Http2Exception {
            this.this$0.logger.logPingAck(Http2FrameLogger.Direction.INBOUND, var1, var2);
            this.val$listener.onPingAckRead(var1, var2);
         }

         public void onPingRead(ChannelHandlerContext var1, long var2) throws Http2Exception {
            this.this$0.logger.logPing(Http2FrameLogger.Direction.INBOUND, var1, var2);
            this.val$listener.onPingRead(var1, var2);
         }

         public void onPriorityRead(ChannelHandlerContext var1, int var2, int var3, short var4, boolean var5) throws Http2Exception {
            this.this$0.logger.logPriority(Http2FrameLogger.Direction.INBOUND, var1, var2, var3, var4, var5);
            this.val$listener.onPriorityRead(var1, var2, var3, var4, var5);
         }

         public void onPushPromiseRead(ChannelHandlerContext var1, int var2, int var3, Http2Headers var4, int var5) throws Http2Exception {
            this.this$0.logger.logPushPromise(Http2FrameLogger.Direction.INBOUND, var1, var2, var3, var4, var5);
            this.val$listener.onPushPromiseRead(var1, var2, var3, var4, var5);
         }

         public void onRstStreamRead(ChannelHandlerContext var1, int var2, long var3) throws Http2Exception {
            this.this$0.logger.logRstStream(Http2FrameLogger.Direction.INBOUND, var1, var2, var3);
            this.val$listener.onRstStreamRead(var1, var2, var3);
         }

         public void onSettingsAckRead(ChannelHandlerContext var1) throws Http2Exception {
            this.this$0.logger.logSettingsAck(Http2FrameLogger.Direction.INBOUND, var1);
            this.val$listener.onSettingsAckRead(var1);
         }

         public void onSettingsRead(ChannelHandlerContext var1, Http2Settings var2) throws Http2Exception {
            this.this$0.logger.logSettings(Http2FrameLogger.Direction.INBOUND, var1, var2);
            this.val$listener.onSettingsRead(var1, var2);
         }

         public void onUnknownFrame(ChannelHandlerContext var1, byte var2, int var3, Http2Flags var4, ByteBuf var5) throws Http2Exception {
            this.this$0.logger.logUnknownFrame(Http2FrameLogger.Direction.INBOUND, var1, var2, var3, var4, var5);
            this.val$listener.onUnknownFrame(var1, var2, var3, var4, var5);
         }

         public void onWindowUpdateRead(ChannelHandlerContext var1, int var2, int var3) throws Http2Exception {
            this.this$0.logger.logWindowsUpdate(Http2FrameLogger.Direction.INBOUND, var1, var2, var3);
            this.val$listener.onWindowUpdateRead(var1, var2, var3);
         }
      });
   }
}
