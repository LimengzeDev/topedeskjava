package io.netty.handler.codec.http2;

import io.netty.util.internal.ObjectUtil;

public class Http2FrameCodecBuilder extends AbstractHttp2ConnectionHandlerBuilder<Http2FrameCodec, Http2FrameCodecBuilder> {
   private Http2FrameWriter frameWriter;

   Http2FrameCodecBuilder(boolean var1) {
      this.server(var1);
   }

   public static Http2FrameCodecBuilder forClient() {
      return new Http2FrameCodecBuilder(false);
   }

   public static Http2FrameCodecBuilder forServer() {
      return new Http2FrameCodecBuilder(true);
   }

   public Http2FrameCodec build() {
      Http2FrameWriter var3 = this.frameWriter;
      if (var3 != null) {
         DefaultHttp2Connection var5 = new DefaultHttp2Connection(this.isServer(), this.maxReservedStreams());
         Long var1 = this.initialSettings().maxHeaderListSize();
         DefaultHttp2HeadersDecoder var6;
         if (var1 == null) {
            var6 = new DefaultHttp2HeadersDecoder(true);
         } else {
            var6 = new DefaultHttp2HeadersDecoder(true, var1);
         }

         DefaultHttp2FrameReader var4 = new DefaultHttp2FrameReader(var6);
         Object var2 = var3;
         Object var7 = var4;
         if (this.frameLogger() != null) {
            var2 = new Http2OutboundFrameLogger(var3, this.frameLogger());
            var7 = new Http2InboundFrameLogger(var4, this.frameLogger());
         }

         DefaultHttp2ConnectionEncoder var8 = new DefaultHttp2ConnectionEncoder(var5, (Http2FrameWriter)var2);
         var2 = var8;
         if (this.encoderEnforceMaxConcurrentStreams()) {
            var2 = new StreamBufferingEncoder(var8);
         }

         return this.build(new DefaultHttp2ConnectionDecoder(var5, (Http2ConnectionEncoder)var2, (Http2FrameReader)var7), (Http2ConnectionEncoder)var2, this.initialSettings());
      } else {
         return (Http2FrameCodec)super.build();
      }
   }

   protected Http2FrameCodec build(Http2ConnectionDecoder var1, Http2ConnectionEncoder var2, Http2Settings var3) {
      return new Http2FrameCodec(var2, var1, var3);
   }

   public Http2FrameCodecBuilder encoderEnforceMaxConcurrentStreams(boolean var1) {
      return (Http2FrameCodecBuilder)super.encoderEnforceMaxConcurrentStreams(var1);
   }

   public boolean encoderEnforceMaxConcurrentStreams() {
      return super.encoderEnforceMaxConcurrentStreams();
   }

   public Http2FrameCodecBuilder encoderIgnoreMaxHeaderListSize(boolean var1) {
      return (Http2FrameCodecBuilder)super.encoderIgnoreMaxHeaderListSize(var1);
   }

   public Http2FrameCodecBuilder frameLogger(Http2FrameLogger var1) {
      return (Http2FrameCodecBuilder)super.frameLogger(var1);
   }

   public Http2FrameLogger frameLogger() {
      return super.frameLogger();
   }

   Http2FrameCodecBuilder frameWriter(Http2FrameWriter var1) {
      this.frameWriter = (Http2FrameWriter)ObjectUtil.checkNotNull(var1, "frameWriter");
      return this;
   }

   public long gracefulShutdownTimeoutMillis() {
      return super.gracefulShutdownTimeoutMillis();
   }

   public Http2FrameCodecBuilder gracefulShutdownTimeoutMillis(long var1) {
      return (Http2FrameCodecBuilder)super.gracefulShutdownTimeoutMillis(var1);
   }

   public Http2FrameCodecBuilder headerSensitivityDetector(Http2HeadersEncoder.SensitivityDetector var1) {
      return (Http2FrameCodecBuilder)super.headerSensitivityDetector(var1);
   }

   public Http2HeadersEncoder.SensitivityDetector headerSensitivityDetector() {
      return super.headerSensitivityDetector();
   }

   public Http2FrameCodecBuilder initialHuffmanDecodeCapacity(int var1) {
      return (Http2FrameCodecBuilder)super.initialHuffmanDecodeCapacity(var1);
   }

   public Http2FrameCodecBuilder initialSettings(Http2Settings var1) {
      return (Http2FrameCodecBuilder)super.initialSettings(var1);
   }

   public Http2Settings initialSettings() {
      return super.initialSettings();
   }

   public boolean isServer() {
      return super.isServer();
   }

   public boolean isValidateHeaders() {
      return super.isValidateHeaders();
   }

   public int maxReservedStreams() {
      return super.maxReservedStreams();
   }

   public Http2FrameCodecBuilder maxReservedStreams(int var1) {
      return (Http2FrameCodecBuilder)super.maxReservedStreams(var1);
   }

   public Http2FrameCodecBuilder validateHeaders(boolean var1) {
      return (Http2FrameCodecBuilder)super.validateHeaders(var1);
   }
}
