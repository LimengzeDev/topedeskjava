package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.util.internal.ObjectUtil;

public class DefaultHttp2HeadersDecoder implements Http2HeadersDecoder, Http2HeadersDecoder.Configuration {
   private static final float HEADERS_COUNT_WEIGHT_HISTORICAL = 0.8F;
   private static final float HEADERS_COUNT_WEIGHT_NEW = 0.2F;
   private float headerArraySizeAccumulator;
   private final HpackDecoder hpackDecoder;
   private final boolean validateHeaders;

   public DefaultHttp2HeadersDecoder() {
      this(true);
   }

   public DefaultHttp2HeadersDecoder(boolean var1) {
      this(var1, 8192L);
   }

   public DefaultHttp2HeadersDecoder(boolean var1, long var2) {
      this(var1, var2, 32);
   }

   public DefaultHttp2HeadersDecoder(boolean var1, long var2, int var4) {
      this(var1, new HpackDecoder(var2, var4));
   }

   DefaultHttp2HeadersDecoder(boolean var1, HpackDecoder var2) {
      this.headerArraySizeAccumulator = 8.0F;
      this.hpackDecoder = (HpackDecoder)ObjectUtil.checkNotNull(var2, "hpackDecoder");
      this.validateHeaders = var1;
   }

   public Http2HeadersDecoder.Configuration configuration() {
      return this;
   }

   public Http2Headers decodeHeaders(int var1, ByteBuf var2) throws Http2Exception {
      Http2Exception var8;
      try {
         try {
            Http2Headers var3 = this.newHeaders();
            this.hpackDecoder.decode(var1, var2, var3, this.validateHeaders);
            this.headerArraySizeAccumulator = (float)var3.size() * 0.2F + this.headerArraySizeAccumulator * 0.8F;
            return var3;
         } catch (Http2Exception var6) {
            var8 = var6;
         }
      } catch (Throwable var7) {
         throw Http2Exception.connectionError(Http2Error.COMPRESSION_ERROR, var7, var7.getMessage());
      }

      throw var8;
   }

   public long maxHeaderListSize() {
      return this.hpackDecoder.getMaxHeaderListSize();
   }

   public void maxHeaderListSize(long var1, long var3) throws Http2Exception {
      this.hpackDecoder.setMaxHeaderListSize(var1, var3);
   }

   public long maxHeaderListSizeGoAway() {
      return this.hpackDecoder.getMaxHeaderListSizeGoAway();
   }

   public long maxHeaderTableSize() {
      return this.hpackDecoder.getMaxHeaderTableSize();
   }

   public void maxHeaderTableSize(long var1) throws Http2Exception {
      this.hpackDecoder.setMaxHeaderTableSize(var1);
   }

   protected Http2Headers newHeaders() {
      return new DefaultHttp2Headers(this.validateHeaders, (int)this.headerArraySizeAccumulator);
   }

   protected final int numberOfHeadersGuess() {
      return (int)this.headerArraySizeAccumulator;
   }

   protected final boolean validateHeaders() {
      return this.validateHeaders;
   }
}
