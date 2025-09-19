package io.netty.handler.codec.http2;

import io.netty.util.internal.ObjectUtil;

public abstract class AbstractHttp2ConnectionHandlerBuilder<T extends Http2ConnectionHandler, B extends AbstractHttp2ConnectionHandlerBuilder<T, B>> {
   static final boolean $assertionsDisabled = false;
   private static final Http2HeadersEncoder.SensitivityDetector DEFAULT_HEADER_SENSITIVITY_DETECTOR;
   private Http2Connection connection;
   private Http2ConnectionDecoder decoder;
   private Http2ConnectionEncoder encoder;
   private Boolean encoderEnforceMaxConcurrentStreams;
   private Boolean encoderIgnoreMaxHeaderListSize;
   private Http2FrameListener frameListener;
   private Http2FrameLogger frameLogger;
   private long gracefulShutdownTimeoutMillis;
   private Http2HeadersEncoder.SensitivityDetector headerSensitivityDetector;
   private int initialHuffmanDecodeCapacity;
   private Http2Settings initialSettings = Http2Settings.defaultSettings();
   private Boolean isServer;
   private Integer maxReservedStreams;
   private Boolean validateHeaders;

   static {
      DEFAULT_HEADER_SENSITIVITY_DETECTOR = Http2HeadersEncoder.NEVER_SENSITIVE;
   }

   public AbstractHttp2ConnectionHandlerBuilder() {
      this.gracefulShutdownTimeoutMillis = Http2CodecUtil.DEFAULT_GRACEFUL_SHUTDOWN_TIMEOUT_MILLIS;
      this.initialHuffmanDecodeCapacity = 32;
   }

   private T buildFromCodec(Http2ConnectionDecoder var1, Http2ConnectionEncoder var2) {
      Http2ConnectionHandler var3;
      try {
         var3 = this.build(var1, var2, this.initialSettings);
      } catch (Throwable var5) {
         var2.close();
         var1.close();
         throw new IllegalStateException("failed to build a Http2ConnectionHandler", var5);
      }

      var3.gracefulShutdownTimeoutMillis(this.gracefulShutdownTimeoutMillis);
      if (var3.decoder().frameListener() == null) {
         var3.decoder().frameListener(this.frameListener);
      }

      return var3;
   }

   private T buildFromConnection(Http2Connection var1) {
      Long var5 = this.initialSettings.maxHeaderListSize();
      boolean var4 = this.isValidateHeaders();
      long var2;
      if (var5 == null) {
         var2 = 8192L;
      } else {
         var2 = var5;
      }

      DefaultHttp2FrameReader var8 = new DefaultHttp2FrameReader(new DefaultHttp2HeadersDecoder(var4, var2, this.initialHuffmanDecodeCapacity));
      DefaultHttp2FrameWriter var11;
      if (this.encoderIgnoreMaxHeaderListSize == null) {
         var11 = new DefaultHttp2FrameWriter(this.headerSensitivityDetector());
      } else {
         var11 = new DefaultHttp2FrameWriter(this.headerSensitivityDetector(), this.encoderIgnoreMaxHeaderListSize);
      }

      Http2FrameLogger var9 = this.frameLogger;
      Object var7 = var11;
      Object var6 = var8;
      if (var9 != null) {
         var6 = new Http2InboundFrameLogger(var8, var9);
         var7 = new Http2OutboundFrameLogger(var11, this.frameLogger);
      }

      DefaultHttp2ConnectionEncoder var13 = new DefaultHttp2ConnectionEncoder(var1, (Http2FrameWriter)var7);
      var4 = this.encoderEnforceMaxConcurrentStreams();
      Object var12 = var13;
      if (var4) {
         if (var1.isServer()) {
            var13.close();
            ((Http2FrameReader)var6).close();
            StringBuilder var10 = new StringBuilder();
            var10.append("encoderEnforceMaxConcurrentStreams: ");
            var10.append(var4);
            var10.append(" not supported for server");
            throw new IllegalArgumentException(var10.toString());
         }

         var12 = new StreamBufferingEncoder(var13);
      }

      return this.buildFromCodec(new DefaultHttp2ConnectionDecoder(var1, (Http2ConnectionEncoder)var12, (Http2FrameReader)var6), (Http2ConnectionEncoder)var12);
   }

   private static void enforceConstraint(String var0, String var1, Object var2) {
      if (var2 != null) {
         StringBuilder var3 = new StringBuilder();
         var3.append(var0);
         var3.append("() cannot be called because ");
         var3.append(var1);
         var3.append("() has been called already.");
         throw new IllegalStateException(var3.toString());
      }
   }

   private void enforceNonCodecConstraints(String var1) {
      enforceConstraint(var1, "server/connection", this.decoder);
      enforceConstraint(var1, "server/connection", this.encoder);
   }

   protected T build() {
      Http2ConnectionEncoder var1 = this.encoder;
      if (var1 != null) {
         return this.buildFromCodec(this.decoder, var1);
      } else {
         Http2Connection var2 = this.connection;
         Object var3 = var2;
         if (var2 == null) {
            var3 = new DefaultHttp2Connection(this.isServer(), this.maxReservedStreams());
         }

         return this.buildFromConnection((Http2Connection)var3);
      }
   }

   protected abstract T build(Http2ConnectionDecoder var1, Http2ConnectionEncoder var2, Http2Settings var3) throws Exception;

   protected B codec(Http2ConnectionDecoder var1, Http2ConnectionEncoder var2) {
      enforceConstraint("codec", "server", this.isServer);
      enforceConstraint("codec", "maxReservedStreams", this.maxReservedStreams);
      enforceConstraint("codec", "connection", this.connection);
      enforceConstraint("codec", "frameLogger", this.frameLogger);
      enforceConstraint("codec", "validateHeaders", this.validateHeaders);
      enforceConstraint("codec", "headerSensitivityDetector", this.headerSensitivityDetector);
      enforceConstraint("codec", "encoderEnforceMaxConcurrentStreams", this.encoderEnforceMaxConcurrentStreams);
      ObjectUtil.checkNotNull(var1, "decoder");
      ObjectUtil.checkNotNull(var2, "encoder");
      if (var1.connection() == var2.connection()) {
         this.decoder = var1;
         this.encoder = var2;
         return this.self();
      } else {
         throw new IllegalArgumentException("The specified encoder and decoder have different connections.");
      }
   }

   protected B connection(Http2Connection var1) {
      enforceConstraint("connection", "maxReservedStreams", this.maxReservedStreams);
      enforceConstraint("connection", "server", this.isServer);
      enforceConstraint("connection", "codec", this.decoder);
      enforceConstraint("connection", "codec", this.encoder);
      this.connection = (Http2Connection)ObjectUtil.checkNotNull(var1, "connection");
      return this.self();
   }

   protected Http2Connection connection() {
      return this.connection;
   }

   protected Http2ConnectionDecoder decoder() {
      return this.decoder;
   }

   protected Http2ConnectionEncoder encoder() {
      return this.encoder;
   }

   protected B encoderEnforceMaxConcurrentStreams(boolean var1) {
      this.enforceNonCodecConstraints("encoderEnforceMaxConcurrentStreams");
      this.encoderEnforceMaxConcurrentStreams = var1;
      return this.self();
   }

   protected boolean encoderEnforceMaxConcurrentStreams() {
      Boolean var2 = this.encoderEnforceMaxConcurrentStreams;
      boolean var1;
      if (var2 != null) {
         var1 = var2;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected B encoderIgnoreMaxHeaderListSize(boolean var1) {
      this.enforceNonCodecConstraints("encoderIgnoreMaxHeaderListSize");
      this.encoderIgnoreMaxHeaderListSize = var1;
      return this.self();
   }

   protected B frameListener(Http2FrameListener var1) {
      this.frameListener = (Http2FrameListener)ObjectUtil.checkNotNull(var1, "frameListener");
      return this.self();
   }

   protected Http2FrameListener frameListener() {
      return this.frameListener;
   }

   protected B frameLogger(Http2FrameLogger var1) {
      this.enforceNonCodecConstraints("frameLogger");
      this.frameLogger = (Http2FrameLogger)ObjectUtil.checkNotNull(var1, "frameLogger");
      return this.self();
   }

   protected Http2FrameLogger frameLogger() {
      return this.frameLogger;
   }

   protected long gracefulShutdownTimeoutMillis() {
      return this.gracefulShutdownTimeoutMillis;
   }

   protected B gracefulShutdownTimeoutMillis(long var1) {
      if (var1 >= -1L) {
         this.gracefulShutdownTimeoutMillis = var1;
         return this.self();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("gracefulShutdownTimeoutMillis: ");
         var3.append(var1);
         var3.append(" (expected: -1 for indefinite or >= 0)");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   protected B headerSensitivityDetector(Http2HeadersEncoder.SensitivityDetector var1) {
      this.enforceNonCodecConstraints("headerSensitivityDetector");
      this.headerSensitivityDetector = (Http2HeadersEncoder.SensitivityDetector)ObjectUtil.checkNotNull(var1, "headerSensitivityDetector");
      return this.self();
   }

   protected Http2HeadersEncoder.SensitivityDetector headerSensitivityDetector() {
      Http2HeadersEncoder.SensitivityDetector var1 = this.headerSensitivityDetector;
      if (var1 == null) {
         var1 = DEFAULT_HEADER_SENSITIVITY_DETECTOR;
      }

      return var1;
   }

   protected B initialHuffmanDecodeCapacity(int var1) {
      this.enforceNonCodecConstraints("initialHuffmanDecodeCapacity");
      this.initialHuffmanDecodeCapacity = ObjectUtil.checkPositive(var1, "initialHuffmanDecodeCapacity");
      return this.self();
   }

   protected B initialSettings(Http2Settings var1) {
      this.initialSettings = (Http2Settings)ObjectUtil.checkNotNull(var1, "settings");
      return this.self();
   }

   protected Http2Settings initialSettings() {
      return this.initialSettings;
   }

   protected boolean isServer() {
      Boolean var2 = this.isServer;
      boolean var1;
      if (var2 != null) {
         var1 = var2;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected boolean isValidateHeaders() {
      Boolean var2 = this.validateHeaders;
      boolean var1;
      if (var2 != null) {
         var1 = var2;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected int maxReservedStreams() {
      Integer var2 = this.maxReservedStreams;
      int var1;
      if (var2 != null) {
         var1 = var2;
      } else {
         var1 = 100;
      }

      return var1;
   }

   protected B maxReservedStreams(int var1) {
      enforceConstraint("server", "connection", this.connection);
      enforceConstraint("server", "codec", this.decoder);
      enforceConstraint("server", "codec", this.encoder);
      this.maxReservedStreams = ObjectUtil.checkPositiveOrZero(var1, "maxReservedStreams");
      return this.self();
   }

   protected final B self() {
      return this;
   }

   protected B server(boolean var1) {
      enforceConstraint("server", "connection", this.connection);
      enforceConstraint("server", "codec", this.decoder);
      enforceConstraint("server", "codec", this.encoder);
      this.isServer = var1;
      return this.self();
   }

   protected B validateHeaders(boolean var1) {
      this.enforceNonCodecConstraints("validateHeaders");
      this.validateHeaders = var1;
      return this.self();
   }
}
